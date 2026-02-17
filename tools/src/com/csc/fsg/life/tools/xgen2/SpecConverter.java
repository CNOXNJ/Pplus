package com.csc.fsg.life.tools.xgen2;

import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.transform.OutputKeys;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.apache.xerces.parsers.DOMParser;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;


/**
 *  Utility that will convert a single xml business specification or
 *  a directory of specifications into the latest format.
 */
public class SpecConverter
{     
    // Map of elements to remove from xml document 
    //   Key = Element name
    //   Value = Boolean that indicates whether or not to remove child nodes also
    public static Map<String,Boolean> elementsToRemove = new HashMap<String,Boolean>();
    
    /* Map of attributes to remove keyed by element */
    public static Map<String,List<String>> attributesToRemove = new HashMap<String,List<String>>();
    
    /* Statically build lists */
    static {
        // build elements to remove
        elementsToRemove.put("business.overview", new Boolean(true));
        elementsToRemove.put("fields.added", new Boolean(true));
        elementsToRemove.put("fields.removed", new Boolean(true));
        elementsToRemove.put("common.controls", new Boolean(true));
        elementsToRemove.put("tab", new Boolean(false));
        elementsToRemove.put("shortcuts", new Boolean(true));
        
        // usecase attributes to remove
        List <String> ucAttributes = new ArrayList<String>();
        ucAttributes.add("pagetrx");
        ucAttributes.add("business.event");
        ucAttributes.add("business.function");
        ucAttributes.add("functional.area");
        attributesToRemove.put("usecase", ucAttributes);
        
        // dev.details.uc attributes to remove
        List<String> dduAttributes = new ArrayList<String>();
        dduAttributes.add("eventid");
        dduAttributes.add("actionSuperClass");
        dduAttributes.add("trxActionSuperClass");
        dduAttributes.add("businesstype");
        dduAttributes.add("customTransClass");
        dduAttributes.add("jboSuperClass");
        dduAttributes.add("jboInterface");
        dduAttributes.add("jboPackage");
        dduAttributes.add("custom.jbo.creaet.code");
        dduAttributes.add("existingJbo");
        dduAttributes.add("adopt.handler");
        dduAttributes.add("custom.dc");
        dduAttributes.add("custom.wizard.builder");
        dduAttributes.add("custom.eff.date.trx");
        dduAttributes.add("custom.submit.code");
        attributesToRemove.put("dev.details.uc", dduAttributes);
        
        // dev.details.g attributes to remove
        List<String> gAttributes = new ArrayList<String>();
        gAttributes.add("tableModelSuperClass");
        gAttributes.add("jboSuperBizAttributeClass");
        gAttributes.add("jboSuperBizAttributeMethodId");
        attributesToRemove.put("dev.details.g", gAttributes);
        
        // allowable.values attributes to remove
        List<String> avAttributes = new ArrayList<String>();
        avAttributes.add("display");
        avAttributes.add("blank");
        attributesToRemove.put("allowable.values", avAttributes);
        
        // dev.details.f attributes to remove
        List<String> fieldDevAttributes = new ArrayList<String>();
        fieldDevAttributes.add("filler");
        fieldDevAttributes.add("attribute.id");
        fieldDevAttributes.add("alignment");
        fieldDevAttributes.add("axSuperFieldName");
        fieldDevAttributes.add("keyField");
        fieldDevAttributes.add("jboSuperFieldName");
        attributesToRemove.put("dev.details.f", fieldDevAttributes);
        
        // field attributes to remove
        List<String> fieldAttributes = new ArrayList<String>();
        fieldAttributes.add("v1label");
        fieldAttributes.add("controller");
        attributesToRemove.put("field", fieldAttributes);
        
        // presentation attributes to remove
        List<String> presAttributes = new ArrayList<String>();
        presAttributes.add("num.shortcuts.in.row");
        attributesToRemove.put("presentation", presAttributes);
        
        // pages attributes to remove
        List<String> pagesAttributes = new ArrayList<String>();
        pagesAttributes.add("wizard.template");
        attributesToRemove.put("pages", pagesAttributes);
        
        // page attributes to remove
        List<String> pageAttributes = new ArrayList<String>();
        pageAttributes.add("actionSuperClass");
        pageAttributes.add("mnemonic");
        attributesToRemove.put("page", pageAttributes);
        

    }
    
    public static void main(String[] args)
    {
        try {
            if (args.length < 2) {
                usage();
                return;
            }
            
            // make sure input file exists
            File xmlFile = new File(args[0]);
            if (!xmlFile.exists())
                throw new FileNotFoundException();
            
            // make sure the output directory specified is valid
            File outputDir = new File(args[1]);
            if (!outputDir.isDirectory()) {
                System.out.println("Must specify a valid output directory");
                return;
            }
            
            if (xmlFile.isDirectory()) {
                
                // only deal with xml files
                File[] files = xmlFile.listFiles(new FileFilter() {
                    public boolean accept(File file)
                    {
                        if (file.getName().endsWith(".xml"))
                            return true;
                        
                        return false;
                    }                  
                });
                
                // loop through files and transform each one
                for(int i = 0; i < files.length; i++) {
                    new SpecConverter().convert(files[i], outputDir);
                }
            } else
                new SpecConverter().convert(xmlFile, outputDir);            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Transforms a single xml specification into the latest format.
     * 
     * @param inputFile     the input file to convert
     * @param outputDir     the destination directory of the converted file
     */
    public void convert(File inputFile, File outputDir)
            throws Exception
    {
        System.out.println("Transforming " + inputFile + "...");
        Document doc = getDocument(inputFile);
        
        // get the document root
        Element docElement = doc.getDocumentElement();
        handleElement(docElement);
        
        // write the ouput file
        String outputFile = outputDir.getAbsolutePath() + File.separator + inputFile.getName();
        writeXmlFile(doc, outputFile);
        
        System.out.println("Transformed File: " + outputFile);
    }

    protected void handleChildren(Element docElement)
    {
        // loop through children
        NodeList childNodes = docElement.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            if (childNodes.item(i).getNodeType() == Node.ELEMENT_NODE) {
                Element childElement = (Element)childNodes.item(i);
                
                handleElement(childElement);
            }
        }
    }

    /**
     * Makes any necessary adjustments to the given DOM element.
     * 
     * @param element   the current element to handle
     */
    protected void handleElement(Element element)
    {
    	if (element.getNodeName().equalsIgnoreCase("usecase"))
            handleUsecase(element);
    	else if (element.getNodeName().equalsIgnoreCase("dev.details.uc"))
            handleDevDetailsUc(element);
        else if (element.getNodeName().equalsIgnoreCase("button"))
            handleButton(element);
        else if (element.getNodeName().equalsIgnoreCase("field"))     
            handleField(element);
        else if (element.getNodeName().equalsIgnoreCase("pgroup"))
            handlePgroup(element);
        
        // remove any elements marked for removal
        if (elementsToRemove.containsKey(element.getNodeName()))
            removeElement(element, (Boolean)elementsToRemove.get(element.getNodeName()));
        
        // remove any attributes marked for removal
        if (attributesToRemove.get(element.getNodeName()) != null) {
            List<String> attributeList = (List<String>)attributesToRemove.get(element.getNodeName());
            for (int i = 0; i < attributeList.size(); i++) {
                element.removeAttribute((String)attributeList.get(i));
            }
        }
        
        handleChildren(element);    
    }

    protected void handleUsecase(Element element)
    	throws DOMException
	{
		String product = element.getAttribute("productcode");
		if (product != null && product.equalsIgnoreCase("Blank"))
		    element.setAttribute("productcode", "Multiple");
	}
    
    protected void handlePgroup(Element element)
            throws DOMException
    {
        String border = element.getAttribute("border");
        if (border != null && border.equalsIgnoreCase("Y.InclLabel")) {
            element.setAttribute("border", "Y");
            element.setAttribute("heading", "Y");
        }
    }

    protected void handleField(Element element)
            throws DOMException
    {
        String name = element.getAttribute("name");
        String datatype = element.getAttribute("datatype");
        if (datatype == null) {
            System.out.println("No datatype defined for " + name);
            return;
        }
        
        // no longer support percent.currency as a single field
        if (datatype.equalsIgnoreCase("percent.currency") || 
                datatype.equalsIgnoreCase("percent.currency.unit")) {
            
            element.setAttribute("datatype", "currency");
            
            /*
            // deep clone this element and make an percent field
            Element clone = (Element)element.cloneNode(true);
            clone.setAttribute("name", name + "Pct");
            clone.setAttribute("datatype", "percent");
            element.getParentNode().insertBefore(clone, element);
            
            handleElement(clone);
            */
        }
    }

    protected void handleButton(Element element)
            throws DOMException
    {
        // all buttons must now have a type specified
        String type = element.getAttribute("type");
        if (type == null || type.trim().length() == 0)
            element.setAttribute("type", "other");
    }

    protected void handleDevDetailsUc(Element element)
            throws DOMException
    {
        // convert from single attribute "type" to flags for each
        // type of event
        String type = element.getAttribute("type");
        
        if (type.indexOf("add") >= 0)
            element.setAttribute("addeventtype", "Y");
        else
            element.setAttribute("addeventtype", "N");
        
        if (type.indexOf("change") >= 0)
            element.setAttribute("updateeventtype", "Y");
        else
            element.setAttribute("updateeventtype", "N");
        
        if (type.indexOf("inquiry") >= 0)
            element.setAttribute("inquiryeventtype", "Y");
        else
            element.setAttribute("inquiryeventtype", "N");
        
        if (type.indexOf("delete") >= 0)
            element.setAttribute("deleteeventtype", "Y");
        else
            element.setAttribute("deleteeventtype", "N");
        
        element.removeAttribute("type");
    }

    protected void removeElement(Element element, Boolean removeChildNodes)
    {        
        // Get the parent of the element
        Node parent = element.getParentNode();
        
        // Move all children of the element in front of the element
        if (!removeChildNodes.booleanValue() && element.hasChildNodes()) {
            for (int i = 0; i < element.getChildNodes().getLength(); i++) {
                Node childNode = element.getChildNodes().item(i);
                if (childNode != null &&
                        childNode.getNodeType() == Node.ELEMENT_NODE) {
                    parent.insertBefore(childNode, element);
                    handleElement((Element)childNode);
                }
            }
        }

        // Remove the element
        parent.removeChild(element);

        // Merge all text nodes under the parent
        //parent.normalize();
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
    
    protected void writeXmlFile(Document doc, String filename) {
        try {
            // Prepare the DOM document for writing
            Source source = new DOMSource(doc);
    
            // Prepare the output file
            File file = new File(filename);
            Result result = new StreamResult(file);
    
            // Write the DOM document to the file
            Transformer xformer = TransformerFactory.newInstance().newTransformer();
            xformer.setOutputProperty(OutputKeys.DOCTYPE_SYSTEM, doc.getDoctype().getSystemId());
            
            xformer.transform(source, result);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Make the first character of the given string lowercase.
     * @param s string to convert
     * @return
     */
    public static String lowerCaseFirstChar(String s)
    {
        StringBuffer sb = new StringBuffer(s);
        if (sb.length() > 0) {
            sb.setCharAt(0, Character.toLowerCase(sb.charAt(0)) );
        }
        return sb.toString();
    }
    
    public static void usage()
    {
        System.out.println("Usage: SpecConverter <xml_file_path> <output_directory_path>");
    }
}
