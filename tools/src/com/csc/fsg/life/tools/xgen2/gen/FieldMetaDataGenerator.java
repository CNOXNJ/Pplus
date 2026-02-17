package com.csc.fsg.life.tools.xgen2.gen;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

import javax.xml.parsers.*;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.common.MetaDataBoFieldInfo;
import com.csc.fsg.life.tools.xgen2.common.MetaDataBoInfo;
import com.csc.fsg.life.tools.xgen2.common.XGenProperties;
import com.csc.fsg.life.tools.xgen2.model.AllowableValuesSpec;
import com.csc.fsg.life.tools.xgen2.model.BusinessObjectSpec;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;

public class FieldMetaDataGenerator 
    extends AbstractCodeGenerator 
{
	private Map<MetaDataBoInfo, List> metaDataMap = null;
	
	public void generate(UseCaseSpec useCaseSpec, AbstractCodeGenerator genShell)
		throws GenException {

		genShell.bumpNumGenerateRequests();
		
		XGenProperties props = useCaseSpec.getProps();
    	String metadataFile = props.getMetaDataFileInfo();
		this.useCaseSpec = useCaseSpec;
		
		// build the map if it hasn't already been built
		buildMap(metadataFile);
		
        // Iterate over all fields of usecase
		Vector fields = useCaseSpec.getAllFields();
		Iterator fieldsIter = fields.iterator();
		while (fieldsIter.hasNext()) {
			FieldSpec fieldSpec = (FieldSpec)fieldsIter.next();
			boolean isRequired = fieldSpec.isRequired();
			AllowableValuesSpec avSpec = fieldSpec.getAllowableValuesSpec();
			String avRef = "";
			if (avSpec != null && avSpec.hasRef())
				avRef = avSpec.getRef();
            
            // only generate meta data for fields that are mapped to an object
            // using dot notation
			if (fieldSpec.isFullyQualified() && (isRequired || avRef != "")) {
				// get the fully qualified object path
                String objectPath = fieldSpec.getMetadataPrefix() + fieldSpec.getObjectPath();
                
                // get BO field metadata
				MetaDataBoFieldInfo mdBOFieldInfo = getMetaDataForBOField(metaDataMap, 
						                                                  objectPath, 
						                                                  fieldSpec);
				// if field doesn't exist, add new field to bo
				if (mdBOFieldInfo == null) {
					mdBOFieldInfo = new MetaDataBoFieldInfo(fieldSpec.getBOFieldName(),
							                                isRequired, 
							                                avRef);
					addMetaDataForBOField(metaDataMap, objectPath, mdBOFieldInfo);
				} else {
					// update field information
					updateMetaDataForBOField(isRequired, avRef, objectPath, mdBOFieldInfo);
				}
			}
		}

        if (isDebug())
            System.out.println("     " + metadataFile);
		genShell.bumpNumGenerated();
	}

    /**
     */
    protected void buildMap(String metadataFile)
    {
    	if (metaDataMap != null)
    		return;
    	
    	metaDataMap = new HashMap<MetaDataBoInfo, List>();
    	
        // if file doesn't exist, bail
    	File file = new File(metadataFile);
        if (!file.exists())
            return;

        InputSource input = null;
    	try {
            input = new InputSource(new FileInputStream(metadataFile));
        } catch (Exception e) {
            System.out.println("Could not obtain meta data file..." + e);
            return;
        }

        Document metadataDoc = null;
    	try {
    		if (input != null)
			{
				// setup xml parser
				DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
				DocumentBuilder parser = dbf.newDocumentBuilder();
    			metadataDoc = parser.parse(input);
			}
        } catch (Exception e) {
            System.out.println("Could not parse meta data document..." + e);
            return;
        }

        // get all event elements
        NodeList metadataEventList = metadataDoc.getDocumentElement().getElementsByTagName("event");
        for (int i = 0; i < metadataEventList.getLength(); i++) {
        	Element element = (Element)metadataEventList.item(i);
        	String eventName = element.getAttribute("name");
            String eventPkg = element.getAttribute("package");
        	List<MetaDataBoFieldInfo> fieldList = new ArrayList<MetaDataBoFieldInfo>();

        	// check for field metadata information element (assume only one)
            NodeList metadataInfoElements = element.getElementsByTagName("field.metadatainfo");
            if (metadataInfoElements != null
            &&  metadataInfoElements.getLength() > 0) {
                Element fieldMetaDataInfoElement = (Element)metadataInfoElements.item(0);
                NodeList fieldMetaDataInfoFields = fieldMetaDataInfoElement.getChildNodes();
                for (int k = 0; k < fieldMetaDataInfoFields.getLength(); k++) {
                    if (fieldMetaDataInfoFields.item(k).getNodeType() == Node.ELEMENT_NODE) {
                        Element fieldMetaDataInfo = (Element)fieldMetaDataInfoFields.item(k);
                        String fieldName = fieldMetaDataInfo.getAttribute("name");
                        if (fieldName != null
                        &&  fieldName.trim().length() != 0) {
                        	String isRequired = fieldMetaDataInfo.getAttribute("required");
                            String avref = fieldMetaDataInfo.getAttribute("avref").trim();
                            MetaDataBoFieldInfo mdBoFieldInfo = new MetaDataBoFieldInfo(fieldName,
                                                                                        isRequired,
                            	                                                        avref);
                            fieldList.add(mdBoFieldInfo);
                        }
                    }
                }
                metaDataMap.put(new MetaDataBoInfo(eventName, eventPkg), fieldList);
            }
        }
    }

    private MetaDataBoFieldInfo getMetaDataForBOField(Map<MetaDataBoInfo, List> metadataBOInfosMap,
                                                      String boName,
                                                      FieldSpec fieldSpec) 
    {
        MetaDataBoInfo boInfo = new MetaDataBoInfo(boName, getObjectPackage(boName));
        List boFieldList = metadataBOInfosMap.get(boInfo);
		if (boFieldList != null) {
            for (int i=0; i<boFieldList.size(); i++) {
                MetaDataBoFieldInfo mdBoFieldInfo = (MetaDataBoFieldInfo)boFieldList.get(i);
			    if (mdBoFieldInfo.getFieldName().equalsIgnoreCase(fieldSpec.getBOFieldName()))
			        return mdBoFieldInfo;
			}
		}
		return null;
	}
    
    private void addMetaDataForBOField(Map<MetaDataBoInfo, List> metadataBOInfosMap,
                                       String boName,
                                       MetaDataBoFieldInfo mdBoFieldInfo) 
    {
        String boPkg = getObjectPackage(boName);
        MetaDataBoInfo boInfo = new MetaDataBoInfo(boName, boPkg);
        List<MetaDataBoFieldInfo> boFieldList = metadataBOInfosMap.get(boInfo);
    	if (boFieldList == null) {
    		boFieldList = new ArrayList<MetaDataBoFieldInfo>();
    		boFieldList.add(mdBoFieldInfo);
    		metadataBOInfosMap.put(new MetaDataBoInfo(boName, boPkg), 
                                   boFieldList);
    	}
    	else {
    		boFieldList.add(mdBoFieldInfo);
    	}
	}
    
    private String getObjectPackage(String boName)
    {
        String name = boName;
        if (boName.indexOf(".") >= 0)
            name = getBOName(boName);
        BusinessObjectSpec boSpec = useCaseSpec.getBusinessObject(name);
        if (boSpec != null) {
            String pkg = boSpec.getPkg();
            if (pkg != null) {
                if (pkg.equalsIgnoreCase("np"))
                    return "arch";
                else
                    return pkg;
            } 
        }
        
        return useCaseSpec.getProductPkg();
    }
    
    private String getBOName(String name)
    {
        int boEndPointIndicator = name.indexOf(".");
        if (boEndPointIndicator == -1)
            return null;
        return name.substring(0, boEndPointIndicator);
    }
    
    private void updateMetaDataForBOField(boolean isRequired,
                                          String avRef,
                                          String boName,
                                          MetaDataBoFieldInfo mdBoFieldInfo)
    	throws GenException
    {
		XGenProperties props = useCaseSpec.getProps();
    	if (mdBoFieldInfo.isRequired() != isRequired) {
    		System.out.println("MetaData isRequired mismatch on " + boName + "." + mdBoFieldInfo.getFieldName());
    		if (props.isGenListRun())
    			throw new GenException("MetaData isRequired mismatch on " + boName + "." + mdBoFieldInfo.getFieldName());
    		mdBoFieldInfo.setIsRequired(isRequired);
    	}
    	
    	if (!mdBoFieldInfo.getAvRef().equalsIgnoreCase(avRef)) {
    		System.out.println("MetaData avRef mismatch on " + boName + "." + mdBoFieldInfo.getFieldName());
    		if (props.isGenListRun()) {
    			throw new GenException("MetaData avRef mismatch on " + boName + "." + mdBoFieldInfo.getFieldName());
    		}
       		mdBoFieldInfo.setAvRef(avRef);
     	}
	}
    
	/**
	 * This saves the map information to the file system. This should be called
	 * from the master CodeGenerator.finish()
	 */
    public void saveMap() throws IOException
    {
    	String metadataFile = m_props.getMetaDataFileInfo();
    	
        // create new file
        File mdFile =  new File(metadataFile);
        
        // make sure path exists
        if (mdFile.getParentFile() != null)
            mdFile.getParentFile().mkdirs();
        
        StringBuffer sb = new StringBuffer();
        sb.append("<?xml version=\"1.0\"?>\n");
        sb.append("<metadata>\n");
        
        Set<MetaDataBoInfo> metadataKeySet = metaDataMap.keySet();
        Iterator<MetaDataBoInfo> metadataBOIter = metadataKeySet.iterator();
        while (metadataBOIter.hasNext()) {
            MetaDataBoInfo bo = metadataBOIter.next();
        	sb.append("    <event name=\"" + bo.getName() + "\" package=\"" + bo.getPkg() + "\">\n");
        	sb.append("        <field.metadatainfo>\n");
        	List fieldMetaDataInfoList = (ArrayList)metaDataMap.get(bo);
        	for (int i=0; i<fieldMetaDataInfoList.size(); i++) {
        		MetaDataBoFieldInfo mdBoFieldInfo = (MetaDataBoFieldInfo)fieldMetaDataInfoList.get(i);
        		sb.append(getBOFieldMetaDataEntry(mdBoFieldInfo));
        	}
        	sb.append("        </field.metadatainfo>\n");
        	sb.append("    </event>\n");
        }
        
        sb.append("</metadata>");

        // create output stream and write file
        BufferedWriter out = new BufferedWriter(new FileWriter(mdFile.getAbsolutePath()));
        out.write(sb.toString());
        
        // flush and close the buffer
        out.flush();
        out.close();
    }
    
    private String getBOFieldMetaDataEntry(MetaDataBoFieldInfo mdBoFieldInfo)
    {
    	String fieldName = mdBoFieldInfo.getFieldName();
    	String required = "false";
    	if (mdBoFieldInfo.isRequired())
    	    required = "true";
    	String avRef = mdBoFieldInfo.getAvRef();
    	return "            <field name=\"" + fieldName + "\" required=\"" + required + "\" avref=\"" + avRef + "\"/>\n";
     }
}
