package com.csc.fsg.life.tools.meta;

import java.util.*;
import java.io.*;
import org.w3c.dom.*;
import javax.xml.parsers.*;
import org.xml.sax.*;

import com.csc.fsg.life.tools.FieldMetaData;

/**
 * This class parses the meta data file created by the xgen2 tool
 * when generating the web application pages.
 */
public class MetaDataParser
{

	/**
	 * Build a DOM document from the specified file in the file system.
	 */
	static private Document getDocument(String filename)
		throws IOException,
			   ParserConfigurationException,
			   SAXException
	{
        // Locate the map file.
        File f = new File(filename);
        if (!f.exists()) {
            return null;
        }

        // Parse the file.
        InputSource input = new InputSource(new FileInputStream(filename));
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder docBuilder = dbf.newDocumentBuilder();
		Document document = docBuilder.parse(input);
		
		return document;
	}

	/**
	 * Parse the specified file into a meta data map.  
	 * Map is of eventName -> MetaData object.
	 */
	static public Map<String, FieldMetaData> parse(String metadataFilename)
		throws IOException,
			   ParserConfigurationException,
			   SAXException
	{
		// Map to return
        HashMap<String, FieldMetaData> metadataEventInfosMap = new HashMap<String, FieldMetaData>();

        // build Event MetaData information
        Document metadataDoc = getDocument(metadataFilename);
		
        if (metadataDoc == null) 
			return metadataEventInfosMap;

		// get all event elements
		NodeList metadataEventList = 
			metadataDoc.getDocumentElement().getElementsByTagName("event");

		for (int i = 0; i < metadataEventList.getLength(); i++) 
		{
			Element element = (Element) metadataEventList.item(i);
			String eventName = element.getAttribute("name");
			if (eventName == null || eventName.trim().length() == 0)
				throw new IOException("Event name must be specified for event element #" + (i+1));
			else
				eventName = eventName.trim();

			String eventPkg = element.getAttribute("package");
                
			// check for field metadata information element (assume only one)
			NodeList metadataInfoElements = element.getElementsByTagName("field.metadatainfo");
			if (metadataInfoElements != null && metadataInfoElements.getLength() > 0) 
			{
				Element fieldMetaDataInfoElement = (Element) metadataInfoElements.item(0);
				NodeList fieldMetaDataInfoFields = fieldMetaDataInfoElement.getChildNodes();
				for (int k = 0; k < fieldMetaDataInfoFields.getLength(); k++) 
				{
					if (fieldMetaDataInfoFields.item(k).getNodeType() == Node.ELEMENT_NODE) 
					{
						Element fieldMetaDataInfo = (Element) fieldMetaDataInfoFields.item(k);
						String fieldName = fieldMetaDataInfo.getAttribute("name");

						if (fieldName != null && fieldName.trim().length() != 0) 
						{
							String eventFieldQualName = eventPkg + "." + eventName + "." + fieldName;
							String isRequired = fieldMetaDataInfo.getAttribute("required");
							String avref = fieldMetaDataInfo.getAttribute("avref").trim();
							FieldMetaData mdEventFieldInfo = new FieldMetaData(isRequired, avref);
							metadataEventInfosMap.put(eventFieldQualName.toLowerCase(), mdEventFieldInfo);
						}
					}
				}
			}
        }

		return metadataEventInfosMap;
	}


	/**
	 * Builds a map for the sub-set of fields specific to the specified object.
	 */
	static public Map getSubMap(Map<String, FieldMetaData> fullMap, String packageName, String eventName)
	{
		Map subMap = new HashMap();
		Set entries = fullMap.entrySet();
		String eventNameLC = packageName.toLowerCase() + "." + eventName.toLowerCase();
		for(Iterator itt = entries.iterator(); itt.hasNext();)
		{
			Map.Entry nextEntry = (Map.Entry)itt.next();
			String key = (String)nextEntry.getKey();
			if (key.startsWith(eventNameLC))
			{
				System.out.println("  " + key);
				String fieldName = key.substring(eventNameLC.length() + 1);
				subMap.put(fieldName, nextEntry.getValue());
			}
		}

		return subMap;
	}
}
