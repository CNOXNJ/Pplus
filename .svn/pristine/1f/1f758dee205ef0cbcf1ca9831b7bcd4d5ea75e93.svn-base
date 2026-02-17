package com.csc.fsg.life.xg.engine.utils;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;

import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

//import org.jdom.input.SAXBuilder;
//import org.jdom.output.XMLOutputter;
import org.apache.commons.logging.*;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import com.csc.fsg.life.common.Constants;

/**
 * The Class DOMUtil.
 */
public class DOMUtil {

	private static final Log log = LogFactory.getLog(DOMUtil.class);
	private List<Node> elementList;
	private Element root;
	private int startptr;

	/**
	 * The Constructor.
	 * 
	 * @param doc the document
	 * @throws Exception the exception
	 */
	public DOMUtil(Document doc) throws Exception {

		elementList = null;
		root = null;
		startptr = 0;
		if (doc.getDocumentElement() == null) {
			throw new Exception("Please pass a valid document with a Root in it");
		}
		root = doc.getDocumentElement();
		elementList = new ArrayList<Node>();
		return;
	}

	/**
	 * Finds elements for the specified element path.
	 * 
	 * @param elementpath the elementpath
	 * @return the list of elements
	 * @throws Exception the exception
	 */
	public List<Node> findElements(String elementpath) throws Exception {

		// System.out.println("Search path "+elementpath);
		elementList.clear();
		int endptr = elementpath.indexOf(Constants.TREE_PATH_DELIMTER);
		startptr = endptr + 1;
		elementpath = elementpath.substring(startptr);
		startptr = 0;
		endptr = elementpath.indexOf(Constants.TREE_PATH_DELIMTER);
		if (getNodeName(root).equals(elementpath)) {
			elementList.add(root);
		} else {
			parsePath(elementpath, root, startptr, endptr);
		}
		return elementList;
	}

	/**
	 * Parses the path.
	 * 
	 * @param elementpath the elementpath
	 * @param parentelement the parentelement
	 * @param startPtr the start pointer
	 * @param endPtr the end pointer
	 */
	private void parsePath(String elementpath, Element parentelement,
	        int startPtr, int endPtr) {

		String elementname = null;
		if (endPtr != -1) {
			elementname = elementpath.substring(startPtr, endPtr);
			startPtr = endPtr + 1;
			elementpath = elementpath.substring(startPtr);
			startPtr = 0;
			endPtr = elementpath.indexOf(Constants.TREE_PATH_DELIMTER);
			List<Node> children = getChildElementNodes(parentelement, elementname);
			int childCount = children.size();
			if (childCount > 0) {
				Element listelement;
				for (int it = 0; it < childCount; it++) {
					listelement = (Element) children.get(it);
					parsePath(elementpath, listelement, startPtr, endPtr);
				}
			} else {
				elementList.add(parentelement);
			}
		} else {
			List<Node> clist = getChildElementNodes(parentelement, elementpath);
			for (int it = 0; it < clist.size(); it++) {
				elementList.add(clist.get(it));
			}
		}
	}

	/**
	 * Gets the child element nodes.
	 * 
	 * @param parent the parent
	 * @param childName the child name
	 * @return the child element nodes
	 */
	private List<Node> getChildElementNodes(Element parent, String childName) {

		List<Node> retValue = new ArrayList<Node>();
		NodeList nl = parent.getChildNodes();
		int listSize = nl.getLength();
		for (int i = 0; i < listSize; i++) {
			Node node = nl.item(i);
			if (node.getNodeType() == Node.ELEMENT_NODE) {
				if (getNodeName(node).equals(childName)) {
					retValue.add(node);
				}
			}
		}
		return retValue;
	}

	/**
	 * Visit.
	 * 
	 * @param node the node
	 * @param level the node level
	 */
	public static void visit(Node node, int level) {

		node.setPrefix(null);
		// If there are any children, visit each one
		NodeList list = node.getChildNodes();
		for (int i = 0; i < list.getLength(); i++) {
			// Get child node
			Node childNode = list.item(i);
			// Visit child node
			visit(childNode, level + 1);
		}
	}

	/**
	 * Gets the node name.
	 * 
	 * @param node the node
	 * @return the node name
	 */
	public static String getNodeName(Node node) {

		String retValue = null;
		if (node.getNodeType() == Node.ELEMENT_NODE) {
			Element elem = (Element) node;
			if (elem.getPrefix() != null) {
				String tagName = elem.getTagName();
				retValue = tagName.substring(tagName.indexOf(":") + 1);
			} else {
				retValue = elem.getTagName();
			}
		} else if (node.getNodeType() == Node.ATTRIBUTE_NODE) {
			Attr attr = (Attr) node;
			if (attr.getPrefix() != null) {
				String tagName = attr.getName();
				retValue = tagName.substring(tagName.indexOf(":") + 1);
			} else {
				retValue = "@" + attr.getName();
			}
		}
		return retValue;
	}

	/**
	 * Gets the document as buffer.
	 * 
	 * @param document the document
	 * @return the document as string buffer
	 */
	public static StringBuffer getDocumentAsBuffer(org.w3c.dom.Document document) {

		try {
			// Use a Transformer for output
			TransformerFactory tFactory = TransformerFactory.newInstance();
			Transformer transformer = tFactory.newTransformer();
			transformer.setOutputProperty("indent", "yes");
			DOMSource source = new DOMSource(document);

			StringWriter writer = new StringWriter();
			StreamResult result = new StreamResult(writer);
			transformer.transform(source, result);
			return writer.getBuffer();

		} catch (Exception te) {
			log.error("** Transformation error", te);
		}
		return null;
	}

	/**
	 * Prints the document.
	 * 
	 * @param document the document
	 */
	public static void printDocument(org.w3c.dom.Document document) {

		try {
			// Use a Transformer for output
			TransformerFactory tFactory = TransformerFactory.newInstance();
			Transformer transformer = tFactory.newTransformer();
			transformer.setOutputProperty("indent", "yes");
			DOMSource source = new DOMSource(document);

			StreamResult result = new StreamResult(System.out);
			transformer.transform(source, result);

		} catch (Exception te) {
			log.error("** Transformation error", te);
		}
	}

	public static void main(String[] args) {

		try {
			// SAXBuilder builder = new SAXBuilder();
			// FileReader fr = new FileReader(new File("C:/Import.xml"));
			// BufferedReader br = new BufferedReader(fr);
			// StringBuffer sb = new StringBuffer();
			// String line = br.readLine();
			// while(line != null){
			// sb.append(line);
			// line = br.readLine();
			// }
			// StringReader sr = new StringReader(sb.toString());
			// org.jdom.Document out = builder.build(sr);
			// System.out.println("DONE");
			//			
			// XMLOutputter op = new XMLOutputter("\t");
			// FileOutputStream fos = new FileOutputStream(new
			// File("C:\\apOut.xml"));
			// // op.output(out,System.out);
			// op.output(out,fos);
			//			

		} catch (Throwable e) {
			log.error("", e);
		}
	}
}