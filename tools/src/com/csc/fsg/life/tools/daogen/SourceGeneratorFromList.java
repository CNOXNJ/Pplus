package com.csc.fsg.life.tools.daogen;

import java.io.*;
import java.net.*;
import java.util.*;
import java.sql.*;

// xml
import org.w3c.dom.*;
import org.xml.sax.*;
import javax.xml.parsers.*;

import com.csc.fsg.life.tools.daogen.create.*;

public class SourceGeneratorFromList
{
    /* different types that can be generated */
    public static final String TYPE_TABLE = "table";
    public static final String TYPE_EXT = "ext";
    public static final String TYPE_SQL = "sql";
    public static final String TYPE_STORED_PROCEDURE = "proc";
    
    private String filename;
    
    public static void main(String[] args)
    {
        if (args.length < 2)
        {
            System.out.println("Usage: SourceGeneratorFromList <property file> <xml file name>");
            return;
        }

        try
        {
            PropertyLoader props = PropertyLoader.getInstance(args[0]);
            
            String filename = args[1];
            SourceGeneratorFromList gen = new SourceGeneratorFromList(filename);
            gen.generate(props);
        }
        catch(Exception e)
        {
            System.out.println("Generation failed: " + e);
            e.printStackTrace();
        }
        
    }
    
    public SourceGeneratorFromList(String filename)
    {
        this.filename = filename;
    }
    
    public void generate(PropertyLoader props)
        throws Exception
    {
        // Create valgen class.
        String valgenClass = props.getProperty("ValueObjectGenerator");
        Class vgClass = Class.forName(valgenClass);

        // Create daogen class.
        String daogenClass = props.getProperty("DAOGenerator");
        Class dgClass = Class.forName(daogenClass);
        
        Connection con = DBAccess.getConnection();
        
        Document doc = getDocument(filename);
        
        NodeList tableList = doc.getDocumentElement().getElementsByTagName("daomodel");
        
        for (int i = 0; i < tableList.getLength(); i++)
        {
            if (tableList.item(i).getNodeType() == Node.ELEMENT_NODE)
            {
                Element element = (Element)tableList.item(i);
                
                String type = element.getAttribute("type");
                String name = element.getAttribute("name");
                
                // generate toXml and fromXml methods?
                String genXml = element.getAttribute("generateXml");
                boolean generateXml = false;
                if (genXml != null && genXml.equalsIgnoreCase("true"))
                    generateXml = true;
                
                // make alphanumeric fields upper case on insert/update?
                String uc = element.getAttribute("upperCase");
                boolean upperCase = false;
                if (uc != null && uc.equalsIgnoreCase("true"))
                    upperCase = true;
                                
                // check for order element (assume only one)
                ArrayList<String> orderColumns = new ArrayList<String>();
                NodeList orderElements = element.getElementsByTagName("order");
                if (orderElements != null && orderElements.getLength() > 0)
                {
                    Element orderEle = (Element)orderElements.item(0);
                    NodeList cols = orderEle.getChildNodes();
                    for (int j = 0; j < cols.getLength(); j++)
                    {
                        if (cols.item(j).getNodeType() == Node.ELEMENT_NODE)
                        {
                            Element col = (Element)cols.item(j);
                            String orderColName = col.getAttribute("name");
                            if (orderColName != null && orderColName.trim().length() != 0)
                                orderColumns.add(orderColName);
                        }
                    }
                }

				// Check for an override package
				NodeList packageElement = element.getElementsByTagName("package");
				boolean modelPkgOverride = false;
				boolean daoPkgOverride = false;
				if (packageElement != null && packageElement.getLength() > 0)
				{
					Element packageEle = (Element)packageElement.item(0);
					String modelPkg = packageEle.getAttribute("model");
					String daoPkg = packageEle.getAttribute("dao");

					if (modelPkg != null && modelPkg.trim().length() > 0)
					{
						modelPkgOverride = true;
						props.setPropertyOverride("ModelPackageName", modelPkg);
					}
					if (daoPkg != null && daoPkg.trim().length() > 0)
					{
						daoPkgOverride = true;
						props.setPropertyOverride("DAOPackageName", daoPkg);
					}
				}
				
                // determine the type and generate appropriate dao/model
                if (type.equalsIgnoreCase(TYPE_TABLE))
                {
                    //Generate bean\model
                    ValueObjectGenerator valgen = (ValueObjectGenerator)vgClass.newInstance();
                    valgen.generateValueObject(name, name, generateXml);
                    
                    //Generate DAO
                    DAOGenerator daogen = (DAOGenerator)dgClass.newInstance();
                    daogen.generateDAO(name, name, orderColumns, upperCase);
                }
                else if (type.equalsIgnoreCase(TYPE_EXT))
                {
                    String tableName = element.getAttribute("tableName");
                    
                    // check for primary.keys element (assume only one)
                    ArrayList<String> keyColumns = new ArrayList<String>();
                    NodeList keyElements = element.getElementsByTagName("primary.keys");
                    if (keyElements != null && keyElements.getLength() > 0)
                    {
                        Element keyEle = (Element)keyElements.item(0);
                        NodeList keys = keyEle.getChildNodes();
                        for (int j = 0; j < keys.getLength(); j++)
                        {
                            if (keys.item(j).getNodeType() == Node.ELEMENT_NODE)
                            {
                                Element key = (Element)keys.item(j);
                                String keyName = key.getAttribute("name");
                                if (keyName != null && keyName.trim().length() != 0)
                                    keyColumns.add(keyName);
                            }
                        }
                    }
                    else
                    {
                        throw new Exception("EXT type specified, but no primary keys supplied.");
                    }
                    
                    DAOGenerator daogen = (DAOGenerator)dgClass.newInstance();
                    daogen.generateDAOExtension(tableName, name, keyColumns, orderColumns); 
                }
                else if (type.equalsIgnoreCase(TYPE_SQL))
                {
                    // get sql element (assume only one)
                    NodeList sqlElements = element.getElementsByTagName("sql");
                    if (sqlElements != null && sqlElements.getLength() > 0)
                    {
                        Element sqlEle = (Element)sqlElements.item(0);
                        Node ele = sqlEle.getFirstChild();
                        if (ele == null || ele.getNodeType() != Node.TEXT_NODE)
                            throw new Exception("The child of element 'SQL' must be a Text Node");
                        String sql = ele.getNodeValue();
                        if (sql.trim().length() == 0)
                            throw new Exception("SQL type specified, but no SQL supplied.");
                        
                        //Generate bean\model
                        ValueObjectGenerator valgen = (ValueObjectGenerator)vgClass.newInstance();
                        valgen.generateValueObjectFromSQL(sql, name);
                        
                        //Generate DAO
                        DAOGenerator daogen = (DAOGenerator)dgClass.newInstance();
                        daogen.generateDAOFromSQL(sql, name);
                    }
                    else
                    {
                        throw new Exception("SQL type specified, but no SQL supplied.");
                    }
                }
                else if (type.equalsIgnoreCase(TYPE_STORED_PROCEDURE))
                {
                    //Generate bean\model
                    ValueObjectGenerator valgen = (ValueObjectGenerator)vgClass.newInstance();
                    valgen.generateValueObjectStoredProcedure(name, name);
                    
                    //Generate DAO
                    DAOGenerator daogen = (DAOGenerator)dgClass.newInstance();
                    daogen.generateDAOStoredProcedure(name);
                }

				// Reset overrides
				if (modelPkgOverride)
					props.restoreProperty("ModelPackageName");
				if (daoPkgOverride)
					props.restoreProperty("DAOPackageName");
            }
        }

    }
    
    /**
	   Gets the file as an XML Document.
	**/
	public Document getDocument( String file )
		throws IOException,
			   ParserConfigurationException,
			   SAXException
	{
		Document doc = null;
		
        // Locate the map file.
		File f = new File(file);
		if (f.exists() == false)
		{	
			System.out.println("File doesn't exist: " + file);
			return null;
		}

		// Parse the file.
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder parser = dbf.newDocumentBuilder();
		InputSource input = new InputSource(new FileInputStream(file));
		doc = parser.parse(input);
        
		return doc;
	}
}
