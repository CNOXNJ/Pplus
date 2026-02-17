package com.csc.fsg.life.tools.daogen;

import java.util.*;
import java.io.*;
import org.w3c.dom.*;

import javax.xml.parsers.*;


public class XMLReader 
{
    private String filename;
    private Document document;
    
    public XMLReader(String filename) 
    {
        this.filename = filename;
        readXML();
    }
    
    public void readXML() 
    {
		try
		{
			DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
			DocumentBuilder docBuilder = dbf.newDocumentBuilder();

            File file = new File (filename);
					
			document = docBuilder.parse(file);
        }
        catch (Exception e) {
            e.printStackTrace ();
        }
    }
    
    public ArrayList<Element> getElementList(Element startelem, String searchPattern) 
    {
        ArrayList<Element> retList = new ArrayList<Element> ();
        findElements (startelem, searchPattern, retList);
        return retList;
    }
    
    public ArrayList<Element> getTableList() 
    {
		return getElementList ( document.getDocumentElement(), "table");
    }
    
    public String getTableName(Element tableelement) 
    {
		return tableelement.getAttribute("name");
    }
    
    public String getGeneratedColumnName(Element tableelement) 
    {
		return tableelement.getAttribute("generatedcolumn");
    }
    
    public String getGenerationType(Element tableelement) 
    {
		return tableelement.getAttribute("generationtype");
    }
    
    public String getVirtualPrimaryColumns(Element tableelement) 
    {
		return tableelement.getAttribute("virtualprimarycolumns");
    }
    
    public String getSQLFileName(Element tableelement) 
    {
		return tableelement.getAttribute("sqlfilename");
    }
    
    public String getShallGenerateAudit(Element tableelement) 
    {
        return tableelement.getAttribute("auditgeneration");
    }
    
    public String getExtensionFileName(Element tableelement) 
    {
        return tableelement.getAttribute("extensionfilename");
    }
    
    public Element getTableByName(String name) 
    {
        ArrayList<Element> retList = getTableList();
        for (int i=0; i<retList.size(); i++ ) {
            Element section = retList.get(i);
            if (section.getAttribute ("name").equals(name)) {
                return section;
            }
        }
        
        return null;
    }
    
    
    private void findElements(Element  start, 
                              String searchpath, 
                              ArrayList<Element> returnList) 
    {
		NodeList children = start.getChildNodes();
		
		int size = children.getLength();
		if (size == 0)
			return;
		
		for (int i=0; i<size ; i++)
		{
			Node nextChild = children.item(i);
			if ( ! (nextChild instanceof Element) )
				continue;
			
			Element listVal = (Element)nextChild;
			
			if (listVal != null)
			{
				//System.out.println ( listVal.getName() );
				if (listVal.getNodeName().equals(searchpath))
				{
					returnList.add(listVal);
				}
				else
				{
					findElements(listVal, searchpath, returnList);
				}
			}
		}
    }
}
