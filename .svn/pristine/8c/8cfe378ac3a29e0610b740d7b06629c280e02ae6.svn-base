package com.csc.fsg.life.tools;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.xerces.parsers.DOMParser;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.csc.fsg.life.tools.xgen2.DtdFinder;

/**
 * Extract all field names from the given AVM import xml file.
 * @author glongo2
 */
public class FieldNameExtractor {
	
	public static void main(String[] args)
    {
        try {
            if (args.length < 1) {
                usage();
                return;
            }
            
            // make sure input file exists
            File xmlFile = new File(args[0]);
            if (!xmlFile.exists())
                throw new FileNotFoundException();
 
            new FieldNameExtractor().extract(xmlFile);            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	/**
     * Extracts all fieldNames from the given AVM import xml document.
     * 
     * @param inputFile     the input file to convert
     */
    public void extract(File inputFile)
    	throws Exception
    {
        System.out.println("Reading " + inputFile + "...");
        Document doc = getDocument(inputFile);
        
        // get the document root
        Element docElement = doc.getDocumentElement();
        
        NodeList dataNodes = docElement.getElementsByTagName("data");
        if (dataNodes == null || dataNodes.getLength() == 0)
        	throw new Exception("Invalid file format: no <data> element defined");
        
        // assume only one <data> element
        Element dataElement = (Element)dataNodes.item(0);
        NodeList fieldDataNodes = dataElement.getElementsByTagName("field-data");
        if (fieldDataNodes == null || fieldDataNodes.getLength() == 0)
        	throw new Exception("Invalid file format: no <field-data> element defined");
        
        // assume only one <field-data> element
        Element fieldDataElement = (Element)fieldDataNodes.item(0);
        NodeList fieldNodes = fieldDataElement.getElementsByTagName("field");
        
        for (int i = 0; i < fieldNodes.getLength(); i++) {
        	Node fieldNode = fieldNodes.item(i);
        	if (fieldNode.getNodeType() == Node.ELEMENT_NODE) {
        		Element fieldElement = (Element)fieldNode;
        		
        		NodeList avfldNodes = fieldElement.getElementsByTagName("com.csc.fsg.life.avm.arch.bo.AvfldModelImpl");
        		for (int j = 0; j < avfldNodes.getLength(); j++) {
        			Node avfldNode = avfldNodes.item(j);
        			if (avfldNode.getNodeType() == Node.ELEMENT_NODE) {
        				Element avfldElement = (Element)avfldNode;
        				System.out.println(avfldElement.getAttribute("fieldName"));
        			}
        		}
        	}
        }
        
        System.out.println("Done");
    }
    
	/**
     * Gets the file as an XML Document.
     */
    protected Document getDocument(File file)
            throws Exception
    {
        // Parse the file.
        DOMParser parser = new DOMParser();
        DtdFinder dtdFinder = new DtdFinder();

        parser.setEntityResolver(dtdFinder);
        InputSource input = new InputSource(new FileInputStream(file));
        parser.parse(input);
        Document doc = parser.getDocument();

        return doc;
    }
    
    public static void usage()
    {
        System.out.println("Usage: FieldNameExtractor <xml_file_path>");
    }
}