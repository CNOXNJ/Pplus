package com.csc.fsg.life.xg.treenodes.schema;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.swing.ImageIcon;

import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.XGObject;
import com.csc.fsg.life.xg.XGString;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treemodels.ITreeModel;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treemodels.schema.DOMTreeModel;
import com.csc.fsg.life.xg.treenodes.ITreeNode;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;

public class XMLNode extends XGTreeNode implements ITreeNode {

	private static final long serialVersionUID = -7004149957484891211L;

	private String userObjValue = "";

	private boolean isElement = false;

	// DOM cooresponding object.
	private Node object = null;

	private DOMTreeModel m_model;

	private String nameSpace = null;

	/**
	 **/
	public XMLNode(Element elem) {
		super();

		if (elem.getPrefix() != null) {
			String tagName = elem.getTagName();
			userObjValue = tagName.substring(tagName.indexOf(":") + 1);
		} else
			userObjValue = elem.getTagName();
		isElement = true;
		object = elem;
		Element docRoot = elem.getOwnerDocument().getDocumentElement();
		if (docRoot.getPrefix() != null) {
			elem.setPrefix(docRoot.getPrefix());
		}

		// Add all children eleemnts.
		NodeList children = elem.getChildNodes();
		int listSize = children.getLength();
		for (int i = 0; i < listSize; i++) {
			Node nextChild = children.item(i);
			short type = nextChild.getNodeType();
			if (type == Node.ELEMENT_NODE) {
				XMLNode nextChildNode = new XMLNode(((Element) nextChild));
				add(nextChildNode);
			}
		}

		// Add all attributes.
		NamedNodeMap attrs = elem.getAttributes();
		if (attrs != null) {
			listSize = attrs.getLength();
			for (int i = 0; i < listSize; i++) {
				Attr nextChild = (Attr) attrs.item(i);
				XMLNode nextChildNode = new XMLNode(nextChild);
				add(nextChildNode);
			}
		}
	}

	/**
	 **/
	public XMLNode(Attr attr) {
		super();
		if (attr.getPrefix() != null) {
			String tagName = attr.getName();
			userObjValue = tagName.substring(tagName.indexOf(":") + 1);
		} else
			userObjValue = "@" + attr.getName();
		isElement = false;
		object = attr;
	}

	public boolean isElement() {
		return isElement;
	}

	public String toString() {
		return userObjValue;
	}

	public Node getNode() {
		return object;
	}

	public Document getDocument() {
		XMLNode rootNode = ((XMLNode) getRoot());
		Node rootElement = rootNode.getNode();
		Document document = rootElement.getOwnerDocument();
		return document;
	}

	/**
	 * Adds a child attribute or element node.
	 */
	public XMLNode addNode(String tagName) throws XGException {
		XMLNode newXmlNode = null;
		String nameSpaceURI = getDocument().getDocumentElement().getNamespaceURI();

		// If this is an attribute throw an exception
		if (!isElement)
			throw new XGException("Nodes may only be added to attributes.");
		Element e = (Element) object;

		if (tagName.startsWith("@")) {
			Attr newAttr = getDocument().createAttribute(XGTreeModel.deleteOccuranceNumber(tagName.substring(1)));
			e.setAttributeNode(newAttr);
			newXmlNode = new XMLNode(newAttr);
		} else {
			Element newElement = getDocument().createElementNS(nameSpaceURI, XGTreeModel.deleteOccuranceNumber(tagName));
			e.appendChild(newElement);
			newXmlNode = new XMLNode(newElement);
		}

		// Add child.
		add(newXmlNode);

		return newXmlNode;
	}

	/**
	 * Removes empty attribute and element children.
	 */
	public void prune() {
		int childCount = getChildCount();
		if (childCount > 0) {
			List<XMLNode> childrenToBeRemoved = new ArrayList<XMLNode>();
			for (int i = 0; i < childCount; i++) {
				// Get the next child.
				XMLNode nextChild = (XMLNode) getChildAt(i);

				// Ask it to prune any empty children.
				nextChild.prune();

				// If it doesn't have any children now and
				// it doesn't have a value then prune it.
				try {
					if ((nextChild.getChildCount() == 0)
							&& (nextChild.hasValue() == false)) {
						// Remove from DOM parent.
						if (nextChild.isElement())
							object.removeChild(nextChild.getNode());
						else
							((Element) object).removeAttributeNode((Attr) nextChild.getNode());

						// Remove XMLNode
						childrenToBeRemoved.add(nextChild);
					}
				}
				// If hasValue() throws an exception, log and continue.
				catch (XGException xge) {
					xge.printStackTrace();
				}
			}

			// Now remove children XMLNodes.
			for (Iterator<XMLNode> itt = childrenToBeRemoved.iterator(); itt.hasNext();) {
				XMLNode nextChild = itt.next();
				remove(nextChild);
			}
		}

	}

	//
	// ITreeNode methods
	//

	public String getCompletePath() {
		return getCompletePath(Constants.TREE_PATH_DELIMTER);
	}

	public String getCompletePath(String delimter) {
		StringBuffer out = new StringBuffer();
		if (getParent() != null) {
			out.append(((XMLNode) getParent()).getCompletePath(delimter));
			out.append(delimter);
		}
		out.append(toString());
		return out.toString();
	}

	public int getDataType() {
		return 0;
	}

	public String getElementName() {
		return userObjValue;
	}

	public void setModel(DOMTreeModel m) {
		m_model = m;
	}

	public ITreeModel getModel() {
		if (m_model != null)
			return m_model;

		ITreeNode parent = (ITreeNode) getParent();
		if (parent != null)
			return parent.getModel();
		return null;
	}

	public String getNodeType() {
		return null;
	}

	public XGObject getNodeValue() throws XGException {

		if (isElement) {
			Element e = (Element) object;
			// if(e.getTagName().endsWith("Line2")){
			// int s = 0;
			// System.out.println("");
			// }
			Object o = e.getFirstChild();
			if (o instanceof Text) {
				Text t = (Text) o;
				if (t == null)
					return new XGObject("");
				return new XGString(t.getData());
			}
			return new XGObject("");
		}
		return new XGString(((Attr) object).getValue());
	}

	public boolean hasValue() throws XGException {
		String value = "" + getNodeValue();
		return (value.length() > 0);
	}

	public boolean isRequired() {
		return false;
	}

	public void setNodeValue(XGObject value) throws XGException {
		setValueApplied(true);
		if (isElement) {
			Element e = (Element) object;
			Text textValue = e.getOwnerDocument().createTextNode(value.toString());
			e.appendChild(textValue);
		} else {
			Attr thisAttr = ((Attr) object);
			thisAttr.setValue(value.toString());
		}
	}

	// following methods are not required as these nodes are
	// not used for display

	public ImageIcon getDraggedIcon() {
		return null;
	}

	public ImageIcon getDraggedNDroppedIcon() {
		return null;
	}

	public ImageIcon getDroppedIcon() {
		return null;
	}

	public ImageIcon getInitialIcon() {
		return null;
	}

	public String getTooltipText() {
		return null;
	}

	public boolean isDraggable() {
		return false;
	}

	public boolean isDroppable() {
		return false;
	}

	public boolean isEditable() {
		return false;
	}

	public int isValidDrop(ITreeNode srcNode) {
		return 0;
	}

	public int getAttrCount() {
		if (!isElement)
			return 0;
		return ((Element) object).getAttributes().getLength();
	}

	public int getChildCount(boolean includeAttrs) {
		if (!isElement)
			return 0;

		Element thisElem = (Element) object;
		int childCount = thisElem.getChildNodes().getLength();

		if (includeAttrs)
			return childCount + thisElem.getAttributes().getLength();
		return childCount;
	}

	public ArrayList<XMLNode> getChildren(boolean includeAttrs) {
		if (!isElement)
			return null;

		ArrayList<XMLNode> children = new ArrayList<XMLNode>();
		Element thisElem = (Element) object;

		NodeList childList = thisElem.getChildNodes();
		for (int i = 0; i < childList.getLength(); i++) {
			children.add(new XMLNode((Element) childList.item(i)));
		}

		if (includeAttrs) {
			NamedNodeMap attrList = thisElem.getAttributes();
			for (int i = 0; i < attrList.getLength(); i++) {
				children.add(new XMLNode((Attr) attrList.item(i)));
			}
		}

		return children;
	}

	public ArrayList<XMLNode> getAttributes() {
		if (!isElement)
			return null;

		ArrayList<XMLNode> children = new ArrayList<XMLNode>();
		Element thisElem = (Element) object;

		NamedNodeMap attrList = thisElem.getAttributes();
		for (int i = 0; i < attrList.getLength(); i++) {
			children.add(new XMLNode((Attr) attrList.item(i)));
		}

		return children;
	}

	public XMLNode getAttribute(String attrName) {
		if (!isElement)
			return null;

		Element thisElem = (Element) object;

		Attr attr = thisElem.getAttributeNode(attrName);

		if (attr != null)
			return new XMLNode(attr);

		return null;
	}

	public ArrayList<XMLNode> getChildNodes(String elemName) {

		if (!isElement)
			return null;

		ArrayList<XMLNode> childList = new ArrayList<XMLNode>();

		Element thisElem = (Element) object;

		NodeList list = thisElem.getElementsByTagName(elemName);

		for (int i = 0; i < list.getLength(); i++) {
			Node child = list.item(i);
			if (child.getNodeType() == Node.ELEMENT_NODE)
				childList.add(new XMLNode((Element) child));
		}
		if (childList.isEmpty())
			return null;

		return childList;
	}

	public String getNameSpace() {
		return nameSpace;
	}

	public void setNameSpace(String nameSpace) {
		this.nameSpace = nameSpace;
		if ((nameSpace != null) && isElement())
			((Element) object).setPrefix(nameSpace);
	}
}
