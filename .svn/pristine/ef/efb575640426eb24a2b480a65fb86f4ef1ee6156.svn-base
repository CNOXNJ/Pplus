/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ui.mapper;

import java.util.*;

import javax.swing.tree.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.*;
import javax.xml.transform.stream.*;

import org.apache.commons.logging.*;
import org.w3c.dom.*;

import com.csc.fsg.life.common.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.treemodels.*;
import com.csc.fsg.life.xg.treemodels.schema.*;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;
import com.csc.fsg.life.xg.treenodes.schema.*;
import com.csc.fsg.life.xg.ui.*;
import com.csc.fsg.life.xg.ui.rulesnfunctions.RuleFunctionUtil;
import com.csc.fsg.life.xg.utils.Converter;

public class GenerateTestXML {

	private static final Log log = LogFactory.getLog(LogConstants.APPLET_LOG);
	
	private DNDFrame frame;

	public GenerateTestXML(XGApplet applet) {
		this.frame = applet.getDNDFrame();
	}

	public String process() throws Exception {
		if (getSchemaTreeModel() == null)
			return "\n\n\t\tCan only be used with the Map having XML as the source";
		DNDFrameMapManager mapManager = frame.getMapManager();
		XGMap map = mapManager.getMap();
		map.setLabel(mapManager.getMapName());

		String vRoot = getActualPath(mapManager.getVirtualRoot());
		map.setVirtualRoot(vRoot);
		mapManager.setVirtualRoot(vRoot);

		map.setSrcDataSources(frame.getSelectionPanel().getSrcDataList());
		map.setTrgDataSources(frame.getSelectionPanel().getTrgDataList());

		List<XGTreeNode> droppedNodes = getAllDroppedNodes();
		addMapElements(droppedNodes);
		// Utils.printMap(map);
		return generate(map);
	}

	private String generate(XGMap map) throws Exception {
		Map<String, MapElement> allMapelems = map.getMapElems();
		Collection<MapElement> allMapSrcElems = allMapelems.values();
		List<MapElementSourcePath> mapSrcElemList = new ArrayList<MapElementSourcePath>();
		for (Iterator<MapElement> iter = allMapSrcElems.iterator(); iter.hasNext();) {
			MapElement obj = iter.next();
			mapSrcElemList.addAll(obj.getSrcElements());
		}
		Document doc = createDomDocument();
		Map<String, Node> nodesHash = new Hashtable<String, Node>();
		for (int i = 0; i < mapSrcElemList.size(); i++) {
			MapElementSourcePath mesp = mapSrcElemList.get(i);
			if (mesp.isConstant())
				continue;
			if (mesp.getType().equals(MapElementSourcePath.GROUP))
				continue;
			String sp = mesp.getSourcePath();
			buildAndAddNode(doc, sp, nodesHash);
		}
		Document finalDoc = createDomDocument();
		orderNodes(finalDoc, null, doc.getDocumentElement(), getSchemaTreeModel().getRootValueNode());
		return getXmlStream(finalDoc);
	}

	private void buildAndAddNode(Document doc, String sp,
			Map<String, Node> nodesHash) throws Exception {
		try {
			sp = deleteOccuranceNumber(sp);
			StringTokenizer st = new StringTokenizer(sp,
					Constants.TREE_PATH_DELIMTER);
			String key = Constants.TREE_PATH_DELIMTER;
			Node keyNode = null;
			Element tElement = null;

			while (st.hasMoreTokens()) {
				String tokenStr = st.nextToken();
				key = key + Constants.TREE_PATH_DELIMTER + tokenStr;
				if (nodesHash.containsKey(key)) {
					keyNode = nodesHash.get(key);
					continue;
				}
				if (tokenStr.startsWith("@")) {
					Attr tAttr = doc.createAttribute(tokenStr.substring(1));
					if (keyNode != null) {
						((Element) keyNode).setAttributeNode(tAttr);
					} else {
						tElement.setAttributeNode(tAttr);
					}
					store(key, nodesHash, tAttr);
					break;
				}
				// if (tokenStr.indexOf("(") != -1)
				// tokenStr = tokenStr.substring(0, tokenStr.indexOf("("));
				Element parent = tElement;
				tElement = doc.createElement(tokenStr);
				if (keyNode != null) {
					((Element) keyNode).appendChild(tElement);
				} else if (parent != null)
					parent.appendChild(tElement);
				else
					doc.appendChild(tElement);
				store(key, nodesHash, tElement);
				keyNode = tElement;
			}
		} catch (Exception e) {
			log.error("Failed Path:" + sp, e);
			throw e;
		}
	}

	private void store(String key, Map<String, Node> nodesHash, Node node) {
		nodesHash.put(key, node);
	}

	private void addMapElements(List<XGTreeNode> allDroppedNodes) {

		XGMap map = frame.getMap();

		for (int i = 0; i < allDroppedNodes.size(); i++) {
			XGTreeNode dropNode = allDroppedNodes.get(i);

			TreePath path = new TreePath(dropNode.getPath());

			RuleFunctionUtil.checkGroupMapping(map, path.toString());
			if (!dropNode.isDropped()) {
				// allDroppedNodes list contains dropped nodes as well as
				// the nodes with just the primary and/or filter rule applied.
				// these nodes should be stored as group mappings
				RuleFunctionUtil.createGroupMapElement(path.toString(), map);
			}

			MapElement me = map.getMapElement(path.toString());
			if (me == null) {
				me = new MapElement(path.toString());
				map.addMapElement(me);
			}

			List<MapElementSourcePath> srcElementList = me.getSrcElements();

			if (srcElementList.isEmpty() && dropNode.isDropped()) {
				TreePath srcPath = null;

				for (int j = 0; j < dropNode.getChildCount(); j++) {
					MapElementSourcePath mesp = new MapElementSourcePath();

					XGTreeNode childNode = (XGTreeNode) dropNode.getChildAt(j);

					if (childNode.isAttribute())
						continue;

					if (!childNode.isAssignedValue()) {
						srcPath = childNode.getOldParentPath();
						mesp.setSourcePath(srcPath.toString());
						mesp.setType(MapElementSourcePath.PATH);
					} else {
						mesp.setSourcePath(childNode.toString());
						mesp.setType(MapElementSourcePath.CONSTANT_VALUE);
					}
					srcElementList.add(mesp);
				}

				me.setSrcElements(srcElementList);
			}

			me.setOccursSpecific(dropNode.isOccursSpecificMapping());
			me.setPrimaryPath(dropNode.getPrimaryPath());
		}

	}

	private List<XGTreeNode> getAllDroppedNodes() {

		List<XGTreeNode> list = new ArrayList<XGTreeNode>();
		XGTreeModel model = (XGTreeModel) frame.getTargetTree().getModel();
		XGTreeNode root = (XGTreeNode) model.getRoot();
		Enumeration enumr = root.breadthFirstEnumeration();

		XGTreeNode node = null;

		while (enumr.hasMoreElements()) {
			node = (XGTreeNode) enumr.nextElement();
			if (node.isDropped()
					|| node.isOccursSpecificMapping()
					|| (node.getPrimaryPath() != null && !node.getPrimaryPath().trim().equals(""))
					|| node.isFilterRuleApplied()) {
				list.add(node);
				// TreePath tPath = new TreePath(node.getPath());
				// trgPaths.add(tPath);
			}
		}

		return list;

	}

	private String getActualPath(String virtual) {
		// log.info("The Virtual root coming in is "+virtual);
		// if it is a open map then the virtualroot is already set
		if (frame.isOpenMap())
			return virtual;

		// if new map then find the complete path of the selected
		// virtual root

		if ((virtual == null) || virtual.trim().length() == 0)
			return virtual;

		try {
			XGTreeModel model = (XGTreeModel) frame.getSourceTree().getModel();
			List<XGTreeNode> possibleValues = model.findAll(virtual.trim(), (XGTreeNode) model.getRoot(), false, false, false);

			if (possibleValues.size() > 1)
				log.warn("WARNING:: The selected virtual root occurs morethan once :"
						+ virtual);

			XGTreeNode vRoot = null;

			for (Iterator<XGTreeNode> iter = possibleValues.iterator(); iter.hasNext();) {
				XGTreeNode element = iter.next();
				String elemValue = element.toString().trim();
				elemValue = XGTreeModel.deleteOccuranceNumber(elemValue);
				if (elemValue.equalsIgnoreCase(virtual.trim())) {
					vRoot = element;
					break;
				}
			}

			if (vRoot == null) {
				log.warn("ERROR The selected virtual root not found in the tree :"
						+ virtual);
			} else {
				virtual = vRoot.getCompletePath(Constants.TREE_PATH_DELIMTER);
				virtual = Converter.removeString(virtual, "Source/");
			}
		} catch (Exception ex) {
			log.error("", ex);
		}
		if (log.isDebugEnabled())
			log.debug("The Virtual root going out  is " + virtual);

		return virtual;
	}

	public static Document createDomDocument() {
		try {
			DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
			Document doc = builder.newDocument();
			return doc;
		} catch (ParserConfigurationException e) {
		}
		return null;
	}

	public static String getXmlStream(Document doc) {
		try {
			javax.xml.transform.Source source = new DOMSource(doc);

			// Result result = new StreamResult(new
			// OutputStreamWriter(System.out));
			java.io.StringWriter sw = new java.io.StringWriter();
			Result result = new StreamResult(sw);

			// Write the DOM document to the file
			TransformerFactory xformerFac = TransformerFactory.newInstance();
			xformerFac.setAttribute("indent-number", Integer.valueOf(4));
			Transformer xformer = xformerFac.newTransformer();
			xformer.setOutputProperty(OutputKeys.INDENT, "yes");
			xformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
			xformer.transform(source, result);
			// log.info(sw.toString());
			return sw.toString();
		} catch (TransformerConfigurationException e) {
		} catch (TransformerException e) {
		}
		return null;
	}

	public static String deleteOccuranceNumber(String path) {
		int lBrace = path.indexOf("(");
		int rBrace = path.indexOf(")");

		if (lBrace != -1 && rBrace != -1) {
			if (lBrace < rBrace) {
				String occrNbr = path.substring(lBrace + 1, rBrace);
				try {
					Integer.parseInt(occrNbr.trim());
				} catch (Exception e) {
					return path;
				}
				StringBuffer sb = new StringBuffer(path);
				sb = sb.delete(lBrace, rBrace + 1);
				path = sb.toString();
				return deleteOccuranceNumber(path);
			}
		}
		return path;
	}

	private SchemaTreeModel getSchemaTreeModel() {
		XGTreeNode srcRoot = (XGTreeNode) frame.getSourceTree().getModel().getRoot();
		Object vmtn = srcRoot.getChildAt(0);
		if (vmtn != null && vmtn instanceof ValueMutableTreeNode) {
			ITreeModel model = ((ValueMutableTreeNode) vmtn).getModel();
			return (SchemaTreeModel) model;
		}
		return null;
	}

	private void orderNodes(Document newDoc, Node newParent, Node parent,
			TreeNode schemaNode) {
		Node newNode = newDoc.importNode(parent, false);
		if (newParent == null)
			newDoc.appendChild(newNode);
		else
			newParent.appendChild(newNode);
		newParent = newNode;

		NodeList children = parent.getChildNodes();
		int childrenSize = children.getLength();
		List<Node> xmlChildren = new ArrayList<Node>();
		for (int j = 0; j < childrenSize; j++) {
			if ((children.item(j).getNodeType() == Node.ELEMENT_NODE)
					|| (children.item(j).getNodeType() == Node.ATTRIBUTE_NODE))
				xmlChildren.add(children.item(j));
		}
		if (xmlChildren.isEmpty()) {
			String val = "SET-VALUE";
			try {
				val = Datatypes.getDefaultValue(((ValueMutableTreeNode) schemaNode).getDataType());
			} catch (Exception e) {
				log.error("", e);
			}
			newNode.appendChild(newDoc.createTextNode(val));
		}

		int c = schemaNode.getChildCount();
		for (int i = 0; i < c; i++) {
			TreeNode nextSchemaChild = schemaNode.getChildAt(i);
			String name = nextSchemaChild.toString();
			if (name.endsWith(")")) {
				name = name.substring(0, name.indexOf("("));
			}

			for (Iterator<Node> iter = xmlChildren.iterator(); iter.hasNext();) {
				Node nextXChild = iter.next();
				String tgtName = nextXChild.getNodeName();
				if (tgtName.equals(name)) {
					iter.remove();
					orderNodes(newDoc, newParent, nextXChild, nextSchemaChild);
				}
				if (xmlChildren.size() == 0)
					break;
			}
		}
	}

}
