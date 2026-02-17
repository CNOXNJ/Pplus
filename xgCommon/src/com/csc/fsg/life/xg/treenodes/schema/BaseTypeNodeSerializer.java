/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.treenodes.schema;

import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.exceptions.XGException;

/**
 * This class serializes/deserializes a tree of BaseTypeNode objects to/from
 * XML.
 */
public class BaseTypeNodeSerializer {

	private transient final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	
	public String serialize(BaseTypeNode node) {
		Map<Integer, StringBuffer> allNodes = new HashMap<Integer, StringBuffer>();
		serialize(node, allNodes);

		StringBuffer buf = new StringBuffer(allNodes.size() * 32);

		Set<Entry<Integer, StringBuffer>> nodeSet = allNodes.entrySet();
		buf.append("<schema>\n");
		for (Iterator<Entry<Integer, StringBuffer>> itt = nodeSet.iterator(); itt.hasNext();) {
			Entry<Integer, StringBuffer> nextEntry = itt.next();
			StringBuffer nextBuf = nextEntry.getValue();
			buf.append(nextBuf.toString());
		}
		buf.append("</schema>\n");
		return buf.toString();
	}

	public RootTypeNode parse(String schema) throws SAXException, IOException,
			ParserConfigurationException, XGException {
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();

		StringReader reader = new StringReader(schema);
		InputSource is = new InputSource(reader);
		Document doc = builder.parse(is);
		return parse(doc);
	}

	private RootTypeNode parse(Document doc) throws XGException {
		Element root = doc.getDocumentElement();

		// The root element is the schema that holds all of
		// the nodes. Build a map of node id to their element
		// object.
		Map<String, Object> nodes = new HashMap<String, Object>();
		String rootNodeId = null;
		NodeList children = root.getChildNodes();
		for (int i = 0; i < children.getLength(); i++) {
			Node nextChild = children.item(i);
			if (nextChild instanceof Element) {
				Element thisE = (Element) nextChild;
				String nodeid = thisE.getAttribute("nodeid");
				Object conflict = nodes.put(nodeid, nextChild);
				if (conflict != null)
					log.warn("BaseTypeNodeSerializer:  **** WARNING ****"
							+ " Conflict on nodeid: " + nodeid);
				String clz = thisE.getAttribute("nodetype");
				if (clz.equals(RootTypeNode.RTN_TYPE))
					rootNodeId = nodeid;
			}
		}

		// Fail if no root node.
		if (rootNodeId == null)
			throw new XGException(
					"BaseTypeNodeSerializer:  **** ERROR ****"
							+ "No root node found when parsing the serialized BaseTypeNode tree.");

		// Starting building nodes from the root.
		RootTypeNode rtn = (RootTypeNode) buildBaseTypeNode(rootNodeId, null, nodes);

		return rtn;
	}

	/**
	 * Builds a node and all of its attributes and all of its children
	 * recursively.
	 */
	private BaseTypeNode buildBaseTypeNode(String nodeid, BaseTypeNode parent,
			Map<String, Object> nodes) throws XGException {
		// Get the node from the map.
		Object nodeObj = nodes.get(nodeid);

		// If not found, fail.
		if (nodeObj == null)
			throw new XGException("BaseTypeNodeSerializer:  **** ERROR ****"
					+ "Referenced nodeid: " + nodeid
					+ " not found in the serialized file.");

		// If already built into a node just return it.
		if (nodeObj instanceof BaseTypeNode)
			return (BaseTypeNode) nodeObj;

		// Not built yet so build it.
		Element e = (Element) nodeObj;
		BaseTypeNode node = null;
		String clz = e.getAttribute("nodetype");
		String name = e.getAttribute("name");
		if (clz.equals(Constants.ELEMENT_NODE_TYPE)) {
			node = new ElementTypeNode(parent, name);
		} else if (clz.equals(Constants.ATTRIBUTE_NODE_TYPE)) {
			node = new AttributeTypeNode(parent);
			node.setName(name);
		} else if (clz.equals(GroupCompositorNode.GCN_TYPE)) {
			node = new GroupCompositorNode();
			node.setParent(parent);
		} else if (clz.equals(ChoiceCompositorNode.CCN_TYPE)) {
			node = new ChoiceCompositorNode();
			node.setParent(parent);
		} else if (clz.equals(RootTypeNode.RTN_TYPE)) {
			node = new RootTypeNode(name);
		}
		parseCommonAttributes(node, e);

		// Put the node in the map so it isn't built again.
		nodes.put(nodeid, node);

		// Build the enums, attrs, and children.
		NodeList children = e.getChildNodes();
		for (int i = 0; i < children.getLength(); i++) {
			Node nextChild = children.item(i);
			if (nextChild instanceof Element) {
				Element thisE = (Element) nextChild;

				String tag = thisE.getTagName();
				if (tag.equals("enums")) {
					buildEnums(nextChild, node);
				} else if (tag.equals("attrs")) {
					buildAttrs(nextChild, node, nodes);
				} else if (tag.equals("children")) {
					buildChildren(nextChild, node, nodes);
				}
			}
		}

		return node;
	}

	private void buildEnums(Node e, BaseTypeNode node) {
		ArrayList<String> l = new ArrayList<String>();

		NodeList children = e.getChildNodes();
		for (int i = 0; i < children.getLength(); i++) {
			Node nextChild = children.item(i);
			String value = getText(nextChild);
			l.add(value);
		}

		node.setEnumList(l);
	}

	private String getText(Node e) {
		NodeList children = e.getChildNodes();
		String value = "";
		for (int j = 0; j < children.getLength(); j++) {
			Node child = children.item(j);
			if (child.getNodeType() == Node.TEXT_NODE)
				value += child.getNodeValue();
			else if (child.getNodeType() == Node.ELEMENT_NODE)
				value += getText(child);
		}
		return value.trim();
	}

	/**
	 * Builds all of the attribute nodes for the specified node using the
	 * buildBaseTypeNode() method.
	 */
	private void buildAttrs(Node e, BaseTypeNode node, Map<String, Object> nodes)
			throws XGException {
		NodeList children = e.getChildNodes();
		ArrayList<BaseTypeNode> l = new ArrayList<BaseTypeNode>();
		for (int j = 0; j < children.getLength(); j++) {
			Element child = (Element) children.item(j);
			String nodeid = child.getAttribute("id");

			// Build the attribute
			BaseTypeNode childNode = buildBaseTypeNode(nodeid, node, nodes);

			l.add(childNode);
		}

		node.setAttrNodes(l);
	}

	/**
	 * Builds all of the children nodes for the specified node recursively using
	 * the buildBaseTypeNode() method.
	 */
	private void buildChildren(Node e, BaseTypeNode node,
			Map<String, Object> nodes) throws XGException {
		NodeList children = e.getChildNodes();
		ArrayList<BaseTypeNode> l = new ArrayList<BaseTypeNode>();
		for (int j = 0; j < children.getLength(); j++) {
			Element child = (Element) children.item(j);
			String nodeid = child.getAttribute("id");

			// Build the child
			BaseTypeNode childNode = buildBaseTypeNode(nodeid, node, nodes);

			l.add(childNode);
		}

		node.setChildNodes(l);
	}

	private void parseCommonAttributes(BaseTypeNode node, Element e) {
		String dt = e.getAttribute("datatype");
		if (dt != null)
			node.setDataType(dt);

		String mino = e.getAttribute("minoccurs");
		node.setMinOccurs(Integer.parseInt(mino));
		String maxo = e.getAttribute("maxoccurs");
		node.setMaxOccurs(Integer.parseInt(maxo));
		String fixed = e.getAttribute("fixed");
		if ((fixed != null) && (fixed.trim().length() > 0))
			node.setFixedValue(fixed);

		//boolean editable = Boolean.getBoolean(e.getAttribute("editable"));
		boolean required = Boolean.getBoolean(e.getAttribute("required"));
		node.setIsRequired(required);
	}

	private void serialize(BaseTypeNode node,
			Map<Integer, StringBuffer> allNodes) {
		// If this node has already been serialized then we are done.
		int id = node.getNodeID();
		Integer nodeID = Integer.valueOf(id);
		if (allNodes.get(nodeID) != null)
			return;

		// We need to serialize this node so ...
		Map<String, Comparable> nodeAttrs = buildAttrs(node);

		// Serialize the node
		StringBuffer buf = new StringBuffer();

		// Add the node to the map so we don't serialize
		// it again.
		allNodes.put(nodeID, buf);

		buf.append("<node ");
		buf.append(attrsToXML(nodeAttrs));
		buf.append(">\n");

		// Serialize the enum list
		if (node.hasEnumList()) {
			List<String> enumList = node.getEnumList();
			buf.append("<enums>");
			for (Iterator<String> itt = enumList.iterator(); itt.hasNext();) {
				String nextEnum = itt.next();
				buf.append("<enum>");
				buf.append(nextEnum);
				buf.append("</enum>");
			}
			buf.append("</enums>");
			buf.append("\n");
		}

		// Serialize the attributes
		if (node.hasAttributes()) {
			List<BaseTypeNode> attrs = node.getAttrNodes();
			buf.append("<attrs>");
			for (Iterator<BaseTypeNode> itt = attrs.iterator(); itt.hasNext();) {
				BaseTypeNode n = itt.next();
				buf.append("<attr id=\"" + n.getNodeID() + "\"/>");
				serialize(n, allNodes);
			}
			buf.append("</attrs>");
			buf.append("\n");
		}

		// Serialize children, if necessary.
		if (node.hasChildren()) {
			List<BaseTypeNode> children = node.getChildNodes();
			buf.append("<children>");
			for (Iterator<BaseTypeNode> itt = children.iterator(); itt.hasNext();) {
				BaseTypeNode n = itt.next();
				buf.append("<child id=\"" + n.getNodeID() + "\"/>");
				serialize(n, allNodes);
			}
			buf.append("</children>");
			buf.append("\n");
		}

		buf.append("</node>\n");
	}

	private Map<String, Comparable> buildAttrs(BaseTypeNode node) {
		Map<String, Comparable> attrs = new HashMap<String, Comparable>();
		attrs.put("nodetype", node.getNodeType());
		attrs.put("nodeid", Integer.valueOf(node.getNodeID()));

		// BaseTypeNode parent = node.getParent();
		// if (parent != null)
		// attrs.put("parent", new Integer(parent.getNodeID()));

		attrs.put("name", node.getName());
		attrs.put("datatype", node.getDataType());
		attrs.put("minoccurs", Integer.valueOf(node.getMinOccurs()));
		attrs.put("maxoccurs", Integer.valueOf(node.getMaxOccurs()));
		if (node.getFixedValue() != null)
			attrs.put("fixed", node.getFixedValue());
		attrs.put("required", Boolean.valueOf(node.getIsRequired()));

		return attrs;
	}

	private String attrsToXML(Map<String, Comparable> attrs) {
		StringBuffer buf = new StringBuffer();
		if (attrs != null) {
			Set<Entry<String, Comparable>> entries = attrs.entrySet();
			for (Iterator<Entry<String, Comparable>> itt = entries.iterator(); itt.hasNext();) {
				Entry<String, Comparable> n = itt.next();
				String key = n.getKey();
				Object v = n.getValue();
				if (v == null)
					continue;
				String value = v.toString();
				buf.append(" ");
				buf.append(key);
				buf.append("=\"");
				buf.append(value);
				buf.append("\"");
			}
		}
		return buf.toString();
	}
}
