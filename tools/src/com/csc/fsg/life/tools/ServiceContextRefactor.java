package com.csc.fsg.life.tools;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 * Utility class for refactoring services to use Spring 2.5 annotations
 * that allow them to be autodetected by Spring, thus removing the need
 * to register them in serviceContext.xml.
 */
public class ServiceContextRefactor {

	Map services = new HashMap();
	
	public static void main(String[] args) {
		
		if (args.length < 2) {
			System.out.println("ServiceContextRefacor <path_to_serviceContext.xml> <path_to_service_classes>");
			return;
		}
		
		String serviceContextFile = args[0];
		String serviceDirectory = args[1];
		
		try {
			new ServiceContextRefactor().refactor(serviceContextFile, serviceDirectory);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void refactor(String serviceContextFile, String serviceDirectory) throws Exception {
		Document doc = getDocument(new File(serviceContextFile));
		
		// get the root element
		Element root = doc.getDocumentElement();
		
		// get all the beans
		NodeList beansList = root.getElementsByTagName("bean");
		
		for (int i = 0; i < beansList.getLength(); i++) {
			Node beanNode = beansList.item(i);
			
			// make sure we are dealing with an element
			if (beanNode.getNodeType() == Node.ELEMENT_NODE) {
				Element beanElement = (Element)beanNode;
				
				String id = beanElement.getAttribute("id");
				
				if (id != null && id.trim().length() > 0) {
					String cls = beanElement.getAttribute("class");
					String singleton = beanElement.getAttribute("singleton");
					String eventId = getEventId(beanElement);
					
					ServiceInfo serviceInfo = new ServiceInfo(id, cls, singleton, eventId);
					services.put(cls, serviceInfo);
					//System.out.println("Id: " + id + ", Class: " + cls + ", Singleton: " + singleton);
				}
			}
		}
		
		// read in each service class and update with the proper annotation
		readFile(new File(serviceDirectory));
	}
	
	private String getEventId(Element beanElement) {
		NodeList propertyNodes = beanElement.getElementsByTagName("property");
		for (int i = 0; i < propertyNodes.getLength(); i++) {
			Node propertyNode = propertyNodes.item(i);
			
			if (propertyNode.getNodeType() == Node.ELEMENT_NODE) {
				Element propertyElement = (Element)propertyNode;
				
				String name = propertyElement.getAttribute("name");
				
				if (name.equalsIgnoreCase("eventId"))
					return propertyElement.getAttribute("value");
			}
		}
		
		return null;
	}

	public void readFile(File file) throws FileNotFoundException {
		
		// make sure file exists
		if (!file.exists())
			throw new FileNotFoundException(file.getAbsolutePath());

		if (!file.isDirectory())
			parseFile(file);
		else {
			File[] files = file.listFiles();

			for (int i = 0; i < files.length; i++) {
				if (files[i].isDirectory())
					readFile(files[i]);
				else
					parseFile(files[i]);
			}
		}
	}
	/**
	 * 
	 * @param file
	 */
	private void parseFile(File file) {
		
		// make sure we only deal with service implementations
		if (!file.getName().endsWith("ServiceImpl.java"))
			return;
		
		System.out.println("Reading file: " + file.getAbsolutePath());
		BufferedReader reader = null;

		// build the class name
		String cls = file.getAbsolutePath();
		cls = cls.substring(cls.indexOf("com"));
		cls = cls.replace("\\", ".");
		cls = cls.substring(0, cls.indexOf(".java"));
		
		ServiceInfo serviceInfo = (ServiceInfo)services.get(cls);
		if (serviceInfo == null)
			return;
		
		try {
			reader = new BufferedReader(new FileReader(file));

			StringBuffer code = new StringBuffer();
			String line = null;
			boolean firstBraceFound = false;
			boolean eventIdWritten = false;
			boolean packageFound = false;
			
			if (serviceInfo.eventId == null || serviceInfo.eventId.trim().length() == 0)
				eventIdWritten = true;
			
			while ((line = reader.readLine()) != null) {
				
				if (firstBraceFound && !eventIdWritten) {
					
//					code.append("\n\tprotected String eventId = \"" + serviceInfo.eventId +"\";\n\n");
//					
//					code.append("\t/**\n");
//					code.append("\t * Get the event id for this service.\n");
//					code.append("\t */\n");
//					code.append("\tpublic String getEventId() {\n");
//					code.append("\t\treturn eventId;\n");
//					code.append("\t}\n");
					
					String className = cls.substring(cls.lastIndexOf(".")+1);
					code.append("\n\tpublic " + className + "() {\n");
					code.append("\t\teventId = \"" + serviceInfo.eventId + "\";\n");
					code.append("\t}\n");
					
					eventIdWritten = true;
				} 
				
				if (!firstBraceFound && line.trim().contains("{"))
					firstBraceFound = true;
				
				if (line.trim().startsWith("package")) {
					packageFound = true;
					code.append(line + "\n");
				} else if (line.trim().startsWith("public class")) {
					
					if (!serviceInfo.singleton)
						code.append("@Scope(\"prototype\")\n");				
					
					code.append("@Service(\"");				
					code.append(serviceInfo.id);
					code.append("\")\n");
					
					code.append(line + "\n");				
				} else {
					if (packageFound) {
						if (!serviceInfo.singleton)
							code.append("\nimport org.springframework.context.annotation.Scope;");
						
						code.append("\nimport org.springframework.stereotype.Service;\n");
						packageFound = false;
					}
					code.append(line + "\n");
				}
			}

			writeFile(code.toString(), file.getAbsolutePath());

			System.out.println("Done\n");
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			// dispose all the resources after using them.
			try {
				reader.close();
			} catch (Exception e) {
			}
		}
	}

	private void writeFile(String contents, String path) {
		System.out.println("Writing file: " + path);
		Writer output = null;
		try {
			//System.out.println(contents);
			output = new BufferedWriter(new FileWriter(path));
			output.write(contents);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// flush and close both "output" and its underlying FileWriter
			try {
				output.flush();
				output.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
	
	/**
     * Gets the file as an XML Document.
     */
    protected Document getDocument(File file) throws Exception
    {
        // Parse the file.
		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder parser = dbf.newDocumentBuilder();
		Document doc = parser.parse(file);

        return doc;
    }
    
    class ServiceInfo {
    	String id = null;
    	String cls = null;
    	boolean singleton = true;
    	String eventId = null;
    	
    	ServiceInfo(String id, String cls, String singleton, String eventId) {
    		this.id = id;
    		this.cls = cls;
    		this.eventId = eventId;
    		
    		this.singleton = singleton != null && singleton.startsWith("f") ? false : true;
    	}
    }
}
