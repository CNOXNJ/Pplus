package com.csc.fsg.life.tools.copybook;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.apache.velocity.app.VelocityEngine;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.tools.FieldMetaData;
import com.csc.fsg.life.tools.copybook.model.ClassData;
import com.csc.fsg.life.tools.copybook.model.CopybookFieldGenInfo;
import com.csc.fsg.life.tools.copybook.model.CopybookInfo;
import com.csc.fsg.life.tools.copybook.model.EventInfo;
import com.csc.fsg.life.tools.copybook.model.GlobalFieldGenInfo;
import com.csc.fsg.life.tools.copybook.parser.CopybookInterpreter;
import com.csc.fsg.life.tools.meta.MetaDataParser;


public class CopyObjectGeneratorFromList
{
    private File copybookListPath;
    private String metadataFilename;
    private String rootDir;
    
    private VelocityEngine ve;
    
    // project properties
    private String project;
    private String sourceDestination;
    private String baseCodeDirectory;
    private String copyObjectMapCodeDirectory;
    private String usecaseCodeDirectory;
    private CopyBookToObjectTool copyBookToObjectTool;
    List<File> sourcePathList = new ArrayList<File>();
    private List<EventInfo> eventInfoList = new ArrayList<EventInfo>();
    private Map<String, FieldMetaData> metadataEventInfoMap;
    private HashMap<String, GlobalFieldGenInfo> globalFieldGenInfoMap = new HashMap<String, GlobalFieldGenInfo>();

    public static void main(String[] args)
            throws Exception
    {
        if (args.length < 4) {
            System.out.println("Usage <props-file> <xml copybook list> <xml metadata> <root directory>(4 Required) ");
            return;
        }
        PropertyLoader props = PropertyLoader.getInstance(args[0]);
        String copybookListFilename = args[1];
        String metadataFilename = args[2];
        String rootDir = args[3];
        CopyObjectGeneratorFromList gen = new CopyObjectGeneratorFromList(copybookListFilename,
                metadataFilename, rootDir);
        try {
        	gen.generate(props);
        } catch(Exception e) {
        	e.printStackTrace();
        	throw e;
        }
    }

    public CopyObjectGeneratorFromList(String copybookListFilename, String metadataFilename, String rootDir)
    {
        this.copybookListPath = new File(copybookListFilename);
        this.metadataFilename = metadataFilename;
        this.rootDir = rootDir;
    }

    public void generate(PropertyLoader props)
            throws Exception
    {
    	init(props);

        // if the given path is a directory, scan it for copybook list files, otherwise,
    	// parse the file and generate copy objects
    	if (copybookListPath.isDirectory()) {
        	System.out.println("No copybook list provided.  Searching in " + copybookListPath.getAbsolutePath());
        	
        	// look for copybook list files in this directory and any sub-directories
        	findCopybooklistFiles(copybookListPath);
        } else {
	        handleCopybookList(copybookListPath);
        }
    	
    	generateObjects();
    }

    /**
     * Initialize the Velocity Engine and the project properties.
     */
	private void init(PropertyLoader props) throws Exception {
		// VelocityTemplate can be a comma separated list of directories so
    	// we need to loop through and prepend the root directory to each
    	String velocityTemplate = props.getProperty("VelocityTemplate");
    	StringBuffer templateDirectories = new StringBuffer();
    	String[] directories = velocityTemplate.split(",");
    	if (directories.length > 0)
    		templateDirectories.append(rootDir + File.separator + directories[0].trim());
    	
    	for (int i = 1; i < directories.length; i++) {
    		templateDirectories.append(", ");
    		templateDirectories.append(rootDir + File.separator + directories[i].trim());
    	}

        ve = new VelocityEngine();
        ve.setProperty(VelocityEngine.FILE_RESOURCE_LOADER_PATH, templateDirectories.toString());
        ve.setProperty(VelocityEngine.FILE_RESOURCE_LOADER_CACHE, "true");
        ve.init();
        
        // Project
        project = props.getProperty("Project");
        
        // SourceDestination location
        sourceDestination = rootDir + File.separator + props.getProperty("SourceDestination");

        // base code location
        baseCodeDirectory = props.getProperty("BaseCodeDirectory");

        // CopyObjectMap location
        copyObjectMapCodeDirectory = rootDir + File.separator + props.getProperty("CopyObjectMapCodeDirectory");

        // DataSectionCode location
        usecaseCodeDirectory = rootDir + File.separator + props.getProperty("BizSpecsDirectory")
                                       + props.getProperty("UsecaseCodeDirectory");

        // Create instance of copyobjgen class.
        String copybookToObjectToolClass = props.getProperty("CopybookToObjectTool");
        Class copybookToObjectTool = Class.forName(copybookToObjectToolClass);
        copyBookToObjectTool = (CopyBookToObjectTool) copybookToObjectTool.newInstance();

        // build Event MetaData information
        metadataEventInfoMap = MetaDataParser.parse(metadataFilename);
	}

	/**
	 * Scan the given directory and all sub-directories and load any "copybooklist.xml" files.
	 * 
	 * @param dir	Directory to scan for copybook list files
	 */
	private void findCopybooklistFiles(File dir) 
		throws Exception
	{ 
		File[] files = dir.listFiles();
		
		for (int i = 0; i < files.length; i++) {
			File file = files[i];
			
			if (file.isDirectory()) {
				findCopybooklistFiles(file);
			} else {
				String filename = file.getName();
				
				// is this a copybook list file?
				if (filename.startsWith("copybooklist") && filename.endsWith(".xml"))
					handleCopybookList(file);
			}
		}
	}
    
	/**
	 * Parse the given copybook list file and generate all necessary copyobjects
	 * 
	 * @param copybookListFile	File representing the copybook list
	 */
	private void handleCopybookList(File copybookListFile) 
		throws Exception
	{
		// parse the copybooklist file
		System.out.println("Loading copybook list: " + copybookListFile.getAbsolutePath());
		Document copybookListInfoDoc = getDocument(copybookListFile);
		
		// get the global element
		NodeList globalList = copybookListInfoDoc.getDocumentElement().getElementsByTagName("global");
		if (globalList != null && globalList.getLength() > 0) {
		    Element globalElement = (Element)globalList.item(0);
		    NodeList globalFieldGenInfoList = globalElement.getElementsByTagName("field.geninfo");
		    if (globalFieldGenInfoList != null) {
		        Element globalFieldGenInfoElement = (Element)globalFieldGenInfoList.item(0);
		        NodeList globalFieldGenInfos = globalFieldGenInfoElement.getChildNodes();
		        for (int i = 0; i < globalFieldGenInfos.getLength(); i++) {
		            if (globalFieldGenInfos.item(i).getNodeType() != Node.ELEMENT_NODE)
		                continue;
		            
		            Element ele = (Element) globalFieldGenInfos.item(i);
		            String fieldName = ele.getAttribute("name");
		            String justification = ele.getAttribute("justification");
		            String defaultValue = ele.getAttribute("default");
		            GlobalFieldGenInfo globalFieldGenInfo = new GlobalFieldGenInfo();
		            globalFieldGenInfo.setJustification(justification);
		            globalFieldGenInfo.setDefaultValue(defaultValue);
		            globalFieldGenInfoMap.put(fieldName, globalFieldGenInfo);
		        }
		    }
		}
		
		// Get sourcepath elements
		File dir = copybookListFile.getParentFile();
		NodeList sourcepathNodeList = 
		    copybookListInfoDoc.getDocumentElement().getElementsByTagName("dir");
		for(int sourceIdx = 0; sourceIdx < sourcepathNodeList.getLength(); sourceIdx++) {
			Element nextSource = (Element)sourcepathNodeList.item(sourceIdx);
			String path = nextSource.getAttribute("name");
			File pathFile = null;

			// If it is a relative path then it is relative to this copybooklist file
			if (path.startsWith("."))
				pathFile = new File(dir, path);
			else
				pathFile = new File(path);

			// Skip it if it doesn't exist.
			if (!pathFile.exists()) {
				System.out.println("Skipping source path: " + path + " it doesn't exist.");
				continue;
			}

			// Skip it if it isn't a directory
			if (!pathFile.isDirectory()) {
				System.out.println("Skipping source path: " + path + " it isn't a directory");
				continue;
			}

			sourcePathList.add(pathFile);
		}

		// get all event elements
		NodeList eventList = copybookListInfoDoc.getDocumentElement().getElementsByTagName("event");
		for (int i = 0; i < eventList.getLength(); i++) {
		    Element ele = (Element) eventList.item(i);	    
		    String eventName = ele.getAttribute("name");
			String eventInterfaces = ele.getAttribute("interfaces");

			// build EventInfo model
		    EventInfo event = new EventInfo();
		    event.setName(eventName);
		    event.setInterfaces(eventInterfaces);

			// For each copybook in the event, gather information and parse copybook.
		    NodeList copybookList = ele.getElementsByTagName("copybook");
		    for (int j = 0; j < copybookList.getLength(); j++) {
		        Element element = (Element) copybookList.item(j);
		        String name = element.getAttribute("name");
				String packageLocation = element.getAttribute("package");
		        if (packageLocation != null && packageLocation.trim().length() == 0)
		            packageLocation = null;
		        
		        // build this event's CopybookInfo model
		        CopybookInfo copybookInfo = new CopybookInfo();
		        copybookInfo.setName(name);
		        copybookInfo.setPkg(packageLocation);
		        event.setCopybookInfo(copybookInfo);

		        // check for field generation information element (assume only one)
		        NodeList fieldGenInfoElements = element.getElementsByTagName("field.geninfo");
		        if (fieldGenInfoElements != null && fieldGenInfoElements.getLength() > 0) {
		            Element fieldGenInfoElement = (Element) fieldGenInfoElements.item(0);
		            NodeList fieldGenInfoFields = fieldGenInfoElement.getChildNodes();
		            for (int k = 0; k < fieldGenInfoFields.getLength(); k++) {
		                if (fieldGenInfoFields.item(k).getNodeType() == Node.ELEMENT_NODE) {
		                    Element fieldInfo = (Element) fieldGenInfoFields.item(k);
		                    String fullQualName = fieldInfo.getAttribute("fullqualname");
		                    if (fullQualName != null && fullQualName.trim().length() != 0) {
		                        String bypassField = fieldInfo.getAttribute("bypassField");
		                        String generateGroupLevel = fieldInfo.getAttribute("generateGroupLevel");
		                        String genGrpLvlBypassField = fieldInfo.getAttribute("genGrpLvlBypassField");
		                        String externalGroup = fieldInfo.getAttribute("externalGroup");
								String interfaces = fieldInfo.getAttribute("interfaces");
		                        String treatAsDate = fieldInfo.getAttribute("treatAsDate");
		                        String treatAsBoolean = fieldInfo.getAttribute("treatAsBoolean");
		                        String treatAsBinary = fieldInfo.getAttribute("treatAsBinary");
		                        String stringValueOfTrue = fieldInfo.getAttribute("stringValueOfTrue");
		                        String stringValueOfFalse = fieldInfo.getAttribute("stringValueOfFalse");
		                        String flatten = fieldInfo.getAttribute("flatten");
		                        String aliasName = fieldInfo.getAttribute("aliasname").trim();
		                        
		                        // build FieldGenInfo model
		                        CopybookFieldGenInfo fieldGenInfo = 
		                        	new CopybookFieldGenInfo(bypassField,
									                         generateGroupLevel,
									                         genGrpLvlBypassField,
									                         externalGroup,
									                         interfaces,
									                         treatAsDate,
									                         treatAsBoolean,
									                         treatAsBinary,
									                         stringValueOfTrue,
									                         stringValueOfFalse,
									                         flatten,
									                         aliasName);
		                        
		                        copybookInfo.addFieldGenInfo(fullQualName, fieldGenInfo);
		                    }
		                }
		            }
		        }
		    }
		    eventInfoList.add(event);
		}
	}

	private void generateObjects() 
		throws Exception
	{
		// parse the copybooklist file
		System.out.println("Generating Copy Objects for " + eventInfoList.size() + " events");
		
		// get all event elements
		Map copyObjectMap = new HashMap();
		for (int i = 0; i < eventInfoList.size(); i++) {
			EventInfo eventInfo = eventInfoList.get(i);
			
		    System.out.println((i + 1) + ". Generating copy objects for " + eventInfo.getName());
		    
		    // Build the copy book data structures.
		    CopybookInfo copybookInfo = eventInfo.getCopybookInfo();
		    File copybookFile = CopybookInterpreter.getCopybookFile(sourcePathList, copybookInfo.getName()); 
	        String copybookName = buildCopybookName(copybookFile);
	        String packageLocation = copybookInfo.getPkg();
	        
	        // parse the copybook and build object map
	        Map objectMap = copyBookToObjectTool.parseCopybook(copybookFile, copybookName,
	                eventInfo.getName(), packageLocation, copybookInfo.getFieldGenInfoMap(), metadataEventInfoMap, 
	                globalFieldGenInfoMap, sourcePathList);
		        
	        // Add interfaces to each root copybook.
	        Set keySet = objectMap.keySet();
			for (Iterator keyItt = keySet.iterator(); keyItt.hasNext();) {
				Integer key = (Integer) keyItt.next();
				ClassData val = (ClassData)objectMap.get(key);
				if (val.isRoot())
					val.setCustomInterfaces(eventInfo.getInterfaces());
			}
		        
			// All copybook objects in list.
		    copyObjectMap.put(copybookName, objectMap);

	        if (packageLocation == null || packageLocation.trim().length() == 0)
	            packageLocation = "arch";

	       	String copyObjectCodeDirectory = baseCodeDirectory + "/" + packageLocation +  "/copyobject";
	        String boCodeDirectory = baseCodeDirectory + "/" + packageLocation +  "/bo";
				
		    // create the copy objects
		    copyBookToObjectTool.createCopyObjects(ve, copybookName, objectMap, sourceDestination, 
		                                           copyObjectCodeDirectory, project);
		    // create the business objects
			copyBookToObjectTool.createBusinessObjects(ve, objectMap, sourceDestination, 
				                                       boCodeDirectory, project);

		    // create the business specification 
			//copyBookToObjectTool.createUsecases(ve, eventName, copyObjectMap, usecaseCodeDirectory);
		}
		
		// create the copy object map
		copyBookToObjectTool.createCopyObjectMap(ve, copyObjectMap, baseCodeDirectory, copyObjectMapCodeDirectory);
	}
	
	private String buildCopybookName(File copybookFile)
	{
		String copybookName = copybookFile.getName();
		int idx = copybookName.lastIndexOf(".");
		if (idx > 0)
			copybookName = copybookName.substring(0, idx);
		copybookName = copybookName.toUpperCase();
		return copybookName;
	}

    /**
     * Gets the file as an XML Document.
     */
    public Document getDocument(File file)
    	throws Exception
    {
        // Parse the file.
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder parser = dbf.newDocumentBuilder();
		Document doc = parser.parse(file);

        return doc;
    }	
}