package com.csc.fsg.life.tools.database;

import java.io.*;

import javax.xml.parsers.*;
import org.w3c.dom.*;
import org.xml.sax.*;


import com.csc.fsg.life.common.util.TagHelper;
import com.csc.fsg.life.tools.database.model.TableDescriptor;
import com.csc.fsg.life.tools.database.model.ColumnDescriptor;

/**
 * @author bravat
 *
 */
public class GenerateSqlMapDataModelFromXml
	extends GenerateSqlMapAndDataModel
{

	private String xmlFile;
	
	/**
	 * 
	 */
	public GenerateSqlMapDataModelFromXml(String configFile, String metaFile, String xmlFile, String rootDir) 
	{
		super(configFile, metaFile, rootDir);
		this.xmlFile = xmlFile;
	}

	/**
	 * @param args
	 */
	public static void main(String[] args) 
	{
		if (args.length < 4) 
		{
			System.out.println("Usage <config-file> <meta-file> <xml-file> <root-directory>");
			System.exit(1);
		}

		try
		{
			GenerateSqlMapDataModelFromXml generator = 
				new GenerateSqlMapDataModelFromXml(args[0], args[1], args[2], args[3]);
			generator.generate();
		}
		catch(Throwable t)
		{
			System.exit(1);
		}

		// Success
		System.exit(0);
	}

	public void generate() 
		throws Exception 
	{

		Document doc = null;

		try {
			doc = getDocument(xmlFile);
		} catch (IOException e) {
			e.printStackTrace();
		} catch (SAXException e) {
			e.printStackTrace();
		}

		NodeList tableList = doc.getDocumentElement().getElementsByTagName("table");

		for (int i = 0; i < tableList.getLength(); i++)
		{
			if (tableList.item(i).getNodeType() == Node.ELEMENT_NODE)
			{
				Element element = (Element) tableList.item(i);

				String tableName = TagHelper.getRequiredValue(element, "name");
				String packageName = TagHelper.getOptionalValue(element, "package");
				String customInterface = TagHelper.getOptionalValue(element, "customInterface");				
				if(packageName == null || packageName.trim().length() == 0)
					packageName = "arch";
				
				TableDescriptor td = new TableDescriptor(tableName);
				td.setPackageName(packageName);
				td.setCustomInterfaceName(customInterface);
				
				// Get table attributes
				td.setGenInsert(TagHelper.getOptionalBooleanValue(element, "insert", false));
				td.setGenUpdate(TagHelper.getOptionalBooleanValue(element, "update", false));
				td.setGenDelete(TagHelper.getOptionalBooleanValue(element, "delete", false));
				td.setGenSelectAll(TagHelper.getOptionalBooleanValue(element, "select.all", false));

				// Gather children and look for column overrides.
				buildColumnDescriptors(element, td);
				
				// generate for each table
				generate(td);
			}
		}
	}

	private void buildColumnDescriptors(Element element, TableDescriptor td)
	{
		NodeList children = element.getChildNodes();
		for(int i = 0; i < children.getLength(); i++)
		{
			Node nextNode = children.item(i);
			
			// If it isn't an element tag then continue.
			if ( ! (nextNode instanceof Element) )
				continue;

			Element nextChild = (Element) nextNode;
			String name = nextChild.getTagName();
			if (name.equalsIgnoreCase("column"))
			{
				String colName = TagHelper.getRequiredValue(nextChild, "name");
				ColumnDescriptor cd = new ColumnDescriptor(colName);
				td.addColumnDescriptor(cd);
				
				String typeHandler = nextChild.getAttribute("type");
				if ((typeHandler != null) && (typeHandler.trim().length() > 0))
				{
					if (typeHandler.equalsIgnoreCase(ColumnDescriptor.DECIMAL_DATE))
					{
						cd.setTypeOverride("Date");
						cd.setTypeHandler("com.csc.fsg.life.dbutils.ibatis.DoubleDateTypeHandler");
					}
					else
					{
						System.out.println("WARNING: Unknown type handler type: " + typeHandler);
						cd.setTypeHandler(typeHandler);
					}
				}
				boolean treatAsBoolean = nextChild.getAttribute("treatAsBoolean").equals("true")?true:false;
				if (treatAsBoolean)
				{
					cd.setTypeOverride("Boolean");
					cd.setTypeHandler("com.csc.fsg.life.dbutils.ibatis.StringBooleanTypeHandler");					
				}
				
				cd.setRightJustified(TagHelper.getOptionalBooleanValue(nextChild, "right.justified", false));
				cd.setUpperCase(TagHelper.getOptionalBooleanValue(nextChild, "upper.case", false));
			}
		}
	}
	
	/**
	 * Gets the file as an XML Document.
	 */
	public Document getDocument(String file) 
		throws IOException,
			   ParserConfigurationException,
			   SAXException 
	{
		Document doc = null;

		// Locate the map file.
		File f = new File(file);
		if (f.exists() == false) {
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
