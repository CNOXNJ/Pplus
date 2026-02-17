package com.csc.fsg.life.tools.copybook;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/**
 *	Simple utility class that will scan the copybooks directory and log to 
 *	the console any copybooks that are not referenced in copybooklist.xml 
 *	or included by other copybooks.
 */
public class CopyObjectMonitor {
	
	int copybookCount = 0;

	public static void main(String[] args) {
		if (args.length < 1) {
			System.out.println("Must supply the path to copybooklist.xml");
			return;
		}

		try {
			File file = new File(args[0]);
			new CopyObjectMonitor().readFile(file);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void readFile(File file) throws Exception {
		
		// make sure file exists
		if (!file.exists())
			throw new FileNotFoundException(file.getAbsolutePath());
		
		String parentDirectory = file.getParent();
		
		// parse copybooklist and build list of referenced copybooks
		List<CopybookInfo> copybooks = new ArrayList<CopybookInfo>();
		Document document = getDocument(file);

		Element root = document.getDocumentElement();
		NodeList eventNodes = root.getElementsByTagName("event");
		for (int i = 0; i < eventNodes.getLength(); i++) {
			Node eventNode = eventNodes.item(i);
			
			// make sure we are dealing with an element
			if (eventNode.getNodeType() == Node.ELEMENT_NODE) {
				Element eventElem = (Element)eventNode;
				
				NodeList copybookNodes = eventElem.getElementsByTagName("copybook");
				for (int j = 0; j < copybookNodes.getLength(); j++) {
					Node copybookNode = copybookNodes.item(j);
					
					// make sure we are dealing with an element
					if (copybookNode.getNodeType() == Node.ELEMENT_NODE) {
						Element copybookElem = (Element)copybookNode;
						
						String copybookName = copybookElem.getAttribute("name");
						CopybookInfo copybookInfo = new CopybookInfo(copybookName, parentDirectory);
						
						parseCopybook(copybookInfo);
						
						copybooks.add(copybookInfo);
					}
				}
			}
		}
		
		System.out.println("Read " + copybookCount + " copybooks");
		System.out.println(" Scanning for unused copybooks...");
		
		File dir = new File(parentDirectory);
		if (!dir.exists())
			throw new FileNotFoundException("Directory does not exist: " + dir);
		
		File[] copybookFiles = dir.listFiles(new FilenameFilter() {
			public boolean accept(File directory, String filename) {
				return filename.endsWith(".CPY");
			}
		});
		
		for (int i = 0; i < copybookFiles.length; i++) {
			File copybookFile = copybookFiles[i];
			
			// look for the copybook name in the list of copybooks referenced
			// in copybooklist
			String name = copybookFile.getName();
			boolean found = isCopybookReferenced(copybooks, name);
			if (!found)
				System.out.println("  Copybook " + name + " not referenced.");
		}
	}

	private boolean isCopybookReferenced(List<CopybookInfo> copybooks, String name) {	
		for (CopybookInfo copybookInfo : copybooks) {
			if (name.equalsIgnoreCase(copybookInfo.name))
				return true;
			if (copybookInfo.includedCopybooks != null) {
				if (isCopybookReferenced(copybookInfo.includedCopybooks, name))
					return true;				
			}
		}
		
		return false;
	}
	
	private void parseCopybook(CopybookInfo copybookInfo) throws Exception {
		
		File file = copybookInfo.getFile();
		
		// make sure we only deal with copybook files
		if (!file.getAbsolutePath().endsWith(".CPY"))
			return;
		
		//System.out.println("Reading file: " + file.getAbsolutePath());
		
		String parentDirectory = file.getParent();
			
		BufferedReader reader = null;

		try {
			reader = new BufferedReader(new FileReader(file));

			StringBuffer code = new StringBuffer();

			String line = null;
			while ((line = reader.readLine()) != null) {
				String lineWithNoNumbers = line;
				
				if (line.trim().length() == 0)
					continue;
				
				// remove line numbers
				if (Character.isDigit(line.charAt(0)))
					lineWithNoNumbers = line.substring(6).trim();
				
				// ignore comments
				if (lineWithNoNumbers.startsWith("*"))
					continue;
				
				// check for copy statements
				int copyIndex = lineWithNoNumbers.indexOf("COPY ");
				if (copyIndex >= 0) {
					// load included copybook
					String copybookName = lineWithNoNumbers.substring(copyIndex+4).trim();
					copybookName = copybookName.substring(0, 8) + ".CPY";
					
					CopybookInfo includedCopybookInfo = new CopybookInfo(copybookName, parentDirectory);
					copybookInfo.addIncludedCopybook(includedCopybookInfo);
					
					parseCopybook(includedCopybookInfo);
				}
			}

			//System.out.println("Done\n");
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
	
	class CopybookInfo {
		String name = "";
		String directory = "";
		List includedCopybooks = null;
		
		CopybookInfo(String name, String directory) {
			this.name = name;
			this.directory = directory;
			copybookCount++;
		}
		
		void addIncludedCopybook(CopybookInfo copybookInfo) {
			if (includedCopybooks == null)
				includedCopybooks = new ArrayList();
			
			includedCopybooks.add(copybookInfo);
		}
		
		File getFile() {
			return new File(directory + File.separator + name);
		}
	}
}
