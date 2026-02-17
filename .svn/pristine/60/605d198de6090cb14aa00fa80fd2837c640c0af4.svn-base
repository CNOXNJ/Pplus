/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.treemodels.schema;

import java.io.*;
import java.util.*;

import javax.xml.transform.*;
import javax.xml.transform.dom.*;
import javax.xml.transform.stream.*;

import org.apache.commons.logging.*;
import org.w3c.dom.*;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.treemodels.*;
import com.csc.fsg.life.xg.treenodes.*;
import com.csc.fsg.life.xg.treenodes.schema.*;
import com.csc.fsg.life.xg.utils.*;

/**
 * The Class DOMTreeModel.
 */
public class DOMTreeModel extends XGTreeModel implements ITreeModel {

	private static final long serialVersionUID = 4672407637204511087L;
	private transient static Log log = LogFactory.getLog(LogConstants.COMMON_LOG);

	/**
	 * Instantiates a new dOM tree model.
	 * 
	 * @param arg0 the arg0
	 */
	public DOMTreeModel(XMLNode arg0) {
		super(arg0);

		arg0.setModel(this);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#isValidDrop(com.csc.fsg.life.xg.treenodes.ITreeNode,
	 *      com.csc.fsg.life.xg.treenodes.ITreeNode)
	 */
	public int isValidDrop(ITreeNode srcNode, ITreeNode trgNode) {
		return 0;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#getType()
	 */
	public String getType() {
		return null;
	}

	private final Node getMatchingNode(String path, int occurence, String value) {
		String[] allNodesInThePath = Converter.string2Array(path, Constants.TREE_PATH_DELIMTER);
		Node newNode = null;
		Node matchedNode = null;

		int occrParentIndex = getNearestOccuringParentIndex(allNodesInThePath);
		for (int i = allNodesInThePath.length - 1; i >= 0; i--) {
			ReturnNode retValue = findMatchingNode(path, occurence, occrParentIndex);
			matchedNode = retValue.getMatchedNode();
			if (matchedNode == null) {
				Node tempNode = createNewNode(deleteOccurenceIndex(allNodesInThePath[i]));
				if (newNode != null) {
					tempNode.appendChild(newNode);
				}
				if (i == allNodesInThePath.length - 1) {
					setValueForNewNode(tempNode, value);
				}
				if (tagContainsOccurenceIndex(allNodesInThePath[i]))
					occurence = 0;
				newNode = tempNode;
			} else {
				addNode(matchedNode, newNode);
				break;
			}
			path = path.substring(0, path.lastIndexOf(Constants.TREE_PATH_DELIMTER));
		}
		return matchedNode;
	}

	private final Node getMatchingNode_new(String path, int occurence,
			String value) {
		String[] allNodesInThePath = Converter.string2Array(path, Constants.TREE_PATH_DELIMTER);
		Node newNode = null;
		Node matchedNode = null;

		int occrParentIndex = getNearestOccuringParentIndex(allNodesInThePath);
		for (int i = allNodesInThePath.length - 1; i >= 0; i--) {
			ReturnNode retValue = findMatchingNode(path, occurence, occrParentIndex);
			matchedNode = retValue.getMatchedNode();
			if (matchedNode == null) {
				while ((retValue.getFailedIndex() - 1) != i) {
					Node tempNode = createNewNode(deleteOccurenceIndex(allNodesInThePath[i]));
					if (newNode != null) {
						addNode(tempNode, newNode);
					}
					if (i == allNodesInThePath.length - 1) {
						setValueForNewNode(tempNode, value);
					}
					if (tagContainsOccurenceIndex(allNodesInThePath[i]))
						occurence = 0;
					newNode = tempNode;
					--i;
					path = path.substring(0, path.lastIndexOf(Constants.TREE_PATH_DELIMTER));
				}
				addNode(retValue.getCurrentParent(), newNode);
				break;
			}
			addNode(matchedNode, newNode);
			break;
		}
		return matchedNode;
	}

	private final void addNode(Node currentParent, Node newNode) {
		if (newNode != null) {
			if (newNode instanceof Attr)
				((Element) currentParent).setAttributeNode((Attr) newNode);
			else
				currentParent.appendChild(newNode);
		}
	}

	private final ReturnNode findMatchingNode(String path, int occurence,
			int occrParentIndex) {
		// long time = System.currentTimeMillis();
		String[] allNodesInThePath = Converter.string2Array(path, Constants.TREE_PATH_DELIMTER);
		// buffTime+=System.currentTimeMillis()-time;
		return findMatchingNode(allNodesInThePath, occurence, occrParentIndex);
	}

	private final ReturnNode findMatchingNode(String[] allNodesInThePath,
			int occurence, int occrParentIndex) {

		// long time = System.currentTimeMillis();

		ReturnNode retNode = new ReturnNode();

		Node currentParent = getRootElement();

		for (int i = 1; i < allNodesInThePath.length; i++) {

			NodeList list = ((Element) currentParent).getElementsByTagName(deleteOccurenceIndex(allNodesInThePath[i]));

			if (list == null || list.getLength() == 0) {
				// findMethodTime+= System.currentTimeMillis()-time;
				retNode.setFailedIndex(i);
				retNode.setMatchedNode(null);
				retNode.setCurrentParent(currentParent);
				return retNode;
			}
			int tempIndex = (i == occrParentIndex) ? occurence : 0;
			int listSize = list.getLength();
			if (listSize >= 1 && tempIndex < listSize) {
				currentParent = list.item(tempIndex);
			} else if (listSize >= 1 && tempIndex >= listSize) {
				// findMethodTime+= System.currentTimeMillis()-time;
				retNode.setCurrentParent(currentParent);
				retNode.setFailedIndex(i);
				retNode.setMatchedNode(null);
				return retNode;
			}
		}
		// findMethodTime+= System.currentTimeMillis()-time;
		retNode.setMatchedNode(currentParent);
		return retNode;
	}

	/**
	 * Find node.
	 * 
	 * @param path the path
	 * @return the return node
	 */
	public final ReturnNode findNode(String path) {

		String[] allNodesInThePath = Converter.string2Array(path, Constants.TREE_PATH_DELIMTER);
		ReturnNode retNode = new ReturnNode();

		Node currentParent = getRootElement();

		for (int i = 1; i < allNodesInThePath.length; i++) {

			NodeList list = ((Element) currentParent).getElementsByTagName(deleteOccurenceIndex(allNodesInThePath[i]));

			if (list == null || list.getLength() == 0) {
				retNode.setFailedIndex(i);
				retNode.setMatchedNode(null);
				retNode.setCurrentParent(currentParent);
				return retNode;
			}
			int listSize = list.getLength();
			if (listSize >= 1) {
				currentParent = list.item(0);
			}
		}
		retNode.setMatchedNode(currentParent);
		return retNode;
	}

	/**
	 * Find element.
	 * 
	 * @param inputDoc the input doc
	 * @param path the path
	 * @return the element
	 */
	public static final Element findElement(Document inputDoc, String path) {

		String[] allNodesInThePath = Converter.string2Array(path, Constants.TREE_PATH_DELIMTER);
		Node currentParent = inputDoc.getDocumentElement();

		for (int i = 1; i < allNodesInThePath.length; i++) {

			NodeList list = ((Element) currentParent).getElementsByTagName(allNodesInThePath[i]);

			if (list == null || list.getLength() == 0) {
				return null;
			}
			int listSize = list.getLength();
			if (listSize >= 1) {
				currentParent = list.item(0);
			}
		}
		return (Element) currentParent;
	}

	/**
	 * Find elements.
	 * 
	 * @param inputDoc the input doc
	 * @param path the path
	 * @return the list< node>
	 */
	public static final List<Node> findElements(Document inputDoc, String path) {

		String[] allNodesInThePath = Converter.string2Array(path, Constants.TREE_PATH_DELIMTER);
		List<Node> retValue = new ArrayList<Node>();

		Node currentParent = inputDoc.getDocumentElement();

		for (int i = 1; i < allNodesInThePath.length; i++) {

			NodeList list = ((Element) currentParent).getElementsByTagName(allNodesInThePath[i]);

			if (list == null || list.getLength() == 0) {
				return null;
			}
			int listSize = list.getLength();
			if (listSize == 1) {
				currentParent = list.item(0);
			} else {
				// TEMPORARY
				for (int j = 0; j < listSize; j++) {
					retValue.add(list.item(j));
				}
			}
		}
		return retValue;
	}

	private final int getNearestOccuringParentIndex(String[] allNodesInThePath) {
		for (int i = allNodesInThePath.length - 1; i >= 0; i--) {
			if (tagContainsOccurenceIndex(allNodesInThePath[i]))
				return i;
		}
		return 0;
	}

	private final void setValueForNewNode(Node node, String value) {
		if (node instanceof Element) {
			Element thisElem = ((Element) node);
			Text textValue = getDocument().createTextNode(value);
			thisElem.appendChild(textValue);
		} else if (node instanceof Attr) {
			Attr thisAttr = ((Attr) node);
			thisAttr.setValue(value);
		}
	}

	private final Node createNewNode(String tagName) {
		Node retValue;
		if (tagName.startsWith("@")) {
			retValue = getDocument().createAttribute(deleteOccurenceIndex(tagName.substring(1)));
		} else {
			retValue = getDocument().createElement(deleteOccurenceIndex(tagName));
		}

		return retValue;
	}

	private final boolean tagContainsOccurenceIndex(String tagName) {
		if (tagName.indexOf("(") != -1)
			return true;

		return false;

		// FOLLOWING IS NOT NECESSARY ....COZ, XML TAG WILL NOT CONTAIN
		// ( or ) CHARACTERS...

		// int leftIndex = tagName.indexOf("(");
		// if( !tagName.endsWith(")") || leftIndex == -1 ){
		// return false;
		// }
		// int rightIndex = tagName.indexOf(")");
		// String occurenceIndex = tagName.substring(leftIndex+1,rightIndex);
		// try {
		// Integer.parseInt(occurenceIndex);
		// } catch (Exception e) {
		// return false;
		// }
		// return true;
	}

	private final String deleteOccurenceIndex(String tagName) {
		if (tagContainsOccurenceIndex(tagName)) {
			tagName = tagName.substring(0, tagName.length() - 3);
		}
		return tagName;
	}

	/**
	 * Prints the document.
	 * 
	 * @param document the document
	 */
	public static final void printDocument(org.w3c.dom.Document document) {
		printDocument(document, System.out);
	}

	/**
	 * Prints the document.
	 * 
	 * @param document the document
	 * @param out the out
	 */
	public static final void printDocument(org.w3c.dom.Document document,
			OutputStream out) {
		try {
			// Use a Transformer for output
			TransformerFactory tFactory = TransformerFactory.newInstance();
			Transformer transformer = tFactory.newTransformer();

			DOMSource source = new DOMSource(document);

			StreamResult result = new StreamResult(out);
			transformer.setOutputProperty("indent", "yes");
			transformer.transform(source, result);

		} catch (Exception e) {
			log.error("", e);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#getOutput()
	 */
	public Object getOutput() {
		// printDocument( getDocument() );
		return getDocument();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#getOccuranceCount(java.lang.String)
	 */
	public int getOccuranceCount(String srcPath) {
		return 0;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#getUserObject()
	 */
	public Object getUserObject() {
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#setUserObject(java.lang.Object)
	 */
	public void setUserObject(Object obj) {
	}

	/**
	 * Gets the document.
	 * 
	 * @return the document
	 */
	public Document getDocument() {
		XMLNode rootNode = ((XMLNode) getRoot());
		Node rootElement = rootNode.getNode();
		Document document = rootElement.getOwnerDocument();
		return document;
	}

	/**
	 * Gets the root element.
	 * 
	 * @return the root element
	 */
	public Element getRootElement() {
		Element rootElement = getDocument().getDocumentElement();
		return rootElement;
	}
	/**
	 * Reads object. Method gets called automatically by JVM when the object
	 * gets deserialized.
	 * 
	 * @param in the in
	 * 
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws ClassNotFoundException the class not found exception
	 */
	private void readObject(java.io.ObjectInputStream in) throws IOException,
			ClassNotFoundException {

		in.defaultReadObject();
		log = LogFactory.getLog(LogConstants.COMMON_LOG);
	}
}
