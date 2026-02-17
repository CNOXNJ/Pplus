/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.utils;

import java.util.*;

import javax.swing.tree.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.copybook.translator.tree.composite.*;
import com.csc.fsg.life.xg.dbtable.*;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treemodels.*;
import com.csc.fsg.life.xg.treenodes.*;
import com.csc.fsg.life.xg.treenodes.copybook.CopyBookTreeNode;

/**
 * The Class IndexHelper.
 */
public class IndexHelper {
	
	private transient static final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);

	/**
	 * Modify index.
	 * 
	 * @param node the node
	 * @param root the root
	 * @return the XG tree node
	 */
	public static XGTreeNode modifyIndex(XGTreeNode node, XGTreeNode root) {

		String nodeIndLabel = getIndexNLabel(node.toString());
		Tokenizer tok = new Tokenizer(nodeIndLabel, "\t");
		String index = tok.nextToken();
		String label = tok.nextToken();
		if ("-1".equals(index)) {
			return node;
		}

		List<String> list = getIndexList(label, root);
		if (list.isEmpty()) {
			return node;
		}

		Collections.sort(list);
		// already checked for int
		int updatedIndex = Integer.parseInt(list.get(list.size() - 1));
		CopyBookTreeNode rootNode = (CopyBookTreeNode)node;

		if (updatedIndex < 9) {
			rootNode.setRootLabel(label + "(0" + (updatedIndex + 1) + ")");
		} else {
			rootNode.setRootLabel(label + "(" + (updatedIndex + 1) + ")");
		}
		return node;
	}

	/**
	 * Update indexes.
	 * 
	 * @param node the node
	 * @param root the root
	 */
	public static void updateIndexes(XGTreeNode node, XGTreeNode root) {

		String nodeIndLabel = getIndexNLabel(node.toString());
		Tokenizer tok = new Tokenizer(nodeIndLabel, "\t");
		int index = Integer.parseInt(tok.nextToken());
		String label = tok.nextToken();
		if (index == -1) {
			return;
		}

		int siblingCount = root.getChildCount();

		for (int i = 0; i < siblingCount; i++) {
			XGTreeNode sibling = (XGTreeNode) root.getChildAt(i);
			String indLabel = getIndexNLabel(sibling.toString());
			tok = new Tokenizer(indLabel, "\t");
			int sIndex = Integer.parseInt(tok.nextToken());
			String sLabel = tok.nextToken();
			if (sIndex == -1) {
				continue;
			}
			if (label.equals(sLabel) && sIndex > index) {
				RootNode rootNode = (RootNode) sibling.getUserObject();
				if (sIndex < 11) {
					rootNode.setRootLabel(label + "(0" + (sIndex - 1) + ")");
				} else {
					rootNode.setRootLabel(label + "(" + (sIndex - 1) + ")");
				}
				sibling.setUserObject(rootNode);
			}
		}
	}

	/**
	 * Gets the index list.
	 * 
	 * @param label the label
	 * @param root the root
	 * @return the index list
	 */
	public static ArrayList<String> getIndexList(String label, XGTreeNode root) {

		ArrayList<String> indexList = new ArrayList<String>();
		Tokenizer tok = null;
		int siblingCount = root.getChildCount();
		for (int i = 0; i < siblingCount; i++) {
			XGTreeNode sibling = (XGTreeNode) root.getChildAt(i);
			String indLabel = getIndexNLabel(sibling.toString());
			tok = new Tokenizer(indLabel, "\t");
			String sindex = tok.nextToken();
			String sLabel = tok.nextToken();
			if ("-1".equals(sindex)) {
				continue;
			}
			if (label.equals(sLabel)) {
				indexList.add(sindex);
			}
		}
		return indexList;
	}

	/**
	 * Gets the index N label.
	 * 
	 * @param label the label
	 * @return the index N label
	 */
	public static String getIndexNLabel(String label) {

		if (!label.endsWith(")")) {
			return "-1\t" + label;
		}

		String actualName = label.substring(0, label.indexOf("("));
		String index = label.substring(label.indexOf("(") + 1, label.indexOf(")"));
		try {
			Integer.parseInt(index);
		} catch (Exception ex) {
			log.error("Not an Indexed Node " + label);
			return "-1\t" + label;
		}
		return index + "\t" + actualName;
	}

	/**
	 * Update paths.
	 * 
	 * @param map the map
	 * @param nodeLabel the node label
	 * @param srcSide the src side
	 */
	public static void updatePaths(XGMap map, String nodeLabel, boolean srcSide) {

		Map<String, MapElement> mapElementList = map.getMapElems();
		String nodeIndLabel = getIndexNLabel(nodeLabel);
		Tokenizer tok = new Tokenizer(nodeIndLabel, "\t");
		int index = Integer.parseInt(tok.nextToken());
		String label = tok.nextToken();

		if (srcSide) {
			Iterator<MapElement> iter = mapElementList.values().iterator();
			while (iter.hasNext()) {
				MapElement me = iter.next();
				modifySrcIndices(index, label, me.getSrcElements());
			}
		} else {
			modifyTrgIndices(index, label, map);
		}
	}

	/**
	 * Modify trg indices.
	 * 
	 * @param index the index
	 * @param label the label
	 * @param map the map
	 */
	private static void modifyTrgIndices(int index, String label, XGMap map) {

		HashMap<String, MapElement> newhash = new HashMap<String, MapElement>();

		Tokenizer tok = null;
		Map<String, MapElement> hash = map.getMapElems();
		Iterator<MapElement> iter = hash.values().iterator();

		while (iter.hasNext()) {
			MapElement me = iter.next();
			String path = me.getTargetPath();

			int slashIndex = path.indexOf("/");
			if (slashIndex == -1) {
				// Group Target Path
				slashIndex = path.length();
			}

			String trgPath = path.substring(0, slashIndex);

			String trgIndLabel = getIndexNLabel(trgPath);
			tok = new Tokenizer(trgIndLabel, "\t");
			int trgIndex = Integer.parseInt(tok.nextToken());

			String trglabel = tok.nextToken();

			if (trgIndex == -1) {
				return;
			}

			if (trglabel.equals(label) && (trgIndex > index)) {
				String newPath = null;
				newPath = indexOver10(path, slashIndex, trgIndex, trglabel);
				me.setTargetPath(newPath);
				newhash.put(newPath, me);
			} else if (trglabel.equals(label) && (trgIndex == index)) {
				// DO NOTHING
			} else {
				newhash.put(path, me);
			}
		}
		map.setMapElems(newhash);
	}

	/**
	 * Index over10.
	 * 
	 * @param path the path
	 * @param slashIndex the slash index
	 * @param trgIndex the trg index
	 * @param trglabel the trglabel
	 * @return the string
	 */
	private static String indexOver10(String path, int slashIndex,
	        int trgIndex, String trglabel) {

		String newPath;
		if (trgIndex < 11) {
			newPath = trglabel + "(0" + (trgIndex - 1) + ")"
			        + path.substring(slashIndex);
		} else {
			newPath = trglabel + "(" + (trgIndex - 1) + ")"
			        + path.substring(slashIndex);

		}
		return newPath;
	}

	/**
	 * Modify src indices.
	 * 
	 * @param index the index
	 * @param label the label
	 * @param srcElements the src elements
	 */
	private static void modifySrcIndices(int index, String label,
	        List<MapElementSourcePath> srcElements) {

		Tokenizer tok = null;

		for (int i = 0; i < srcElements.size(); i++) {
			MapElementSourcePath se = srcElements.get(i);
			String totalPath = se.getSourcePath();

			int slashIndex = totalPath.indexOf("/");
			if (slashIndex == -1) {
				continue;
			}

			String srcPath = totalPath.substring(0, slashIndex);

			String srcIndLabel = getIndexNLabel(srcPath);
			tok = new Tokenizer(srcIndLabel, "\t");
			int srcIndex = Integer.parseInt(tok.nextToken());
			String srclabel = tok.nextToken();

			if (srcIndex == -1) {
				continue;
			}

			if (srclabel.equals(label) && (srcIndex > index)) {

				String newPath = null;

				if (srcIndex < 11) {
					newPath = srclabel + "(0" + (srcIndex - 1) + ")"
					        + totalPath.substring(slashIndex);
				} else {
					newPath = srclabel + "(0" + (srcIndex - 1) + ")"
					        + totalPath.substring(slashIndex);

				}
				se.setSourcePath(newPath);
			}
		}

	}

	/**
	 * Removes the src mappings.
	 * 
	 * @param model the model
	 * @param nodeLabel the node label
	 * @param map the map
	 */
	public static void removeSrcMappings(XGTreeModel model, String nodeLabel,
	        XGMap map) {

		try {

			XGTreeNode root = (XGTreeNode) model.getRoot();
			Enumeration enumeration = root.breadthFirstEnumeration();
			XGTreeNode node = null;

			while (enumeration.hasMoreElements()) {
				node = (XGTreeNode) enumeration.nextElement();

				if (node.isDraggedNDropped()) {
					TreePath oldParentPath = node.getOldParentPath();
					if (oldParentPath == null) {
						continue;
					}

					StringTokenizer token = new StringTokenizer(oldParentPath.toString(), ",");
					token.nextToken(); // ignore node

					if (token.nextToken().trim().equals(nodeLabel.trim())) {
						deleteSrcMapElement(map, model, node);
					}
				}
			}

		} catch (Exception e) {
			log.error("", e);
		}
	}

	/**
	 * Delete src map element.
	 * 
	 * @param map the map
	 * @param model the model
	 * @param sourceNode the source node
	 * @throws XGException the XG exception
	 */
	public static void deleteSrcMapElement(XGMap map, XGTreeModel model,
	        XGTreeNode sourceNode) throws XGException {

		XGTreeNode targetNode = (XGTreeNode) sourceNode.getParent();
		TreePath targetNodePath = new TreePath(targetNode.getPath());

		model.removeNodeFromParent(sourceNode);

		MapElement me = map.getMapElement(targetNodePath.toString());
        boolean targetMapped = true;
        if (me != null) {
            String oldParentPath = null;
            if (sourceNode.isAssignedValue()) {
                oldParentPath = sourceNode.toString();
            } else {
                oldParentPath = sourceNode.getOldParentPath().toString();
            }

            MapElementSourcePath mesp = me.getMapElementSrcPath(oldParentPath);
            if (mesp != null) {
                List<MapElementSourcePath> srcElements = me.getSrcElements();
                srcElements.remove(mesp);
                if(srcElements.isEmpty()) targetMapped = false;
            }
        }

		if (targetNode.isLeaf() || targetNode.hasOnlyAttributes() || (!targetMapped)) {

			targetNode.setDropped(false);
			// targetNode.setAssignedValue(false);
			targetNode.setRuleApplied(false);
			targetNode.setFunctionApplied(false);

			if (me != null) {
				map.removeMapElement(targetNodePath.toString());
			}

			String parentGroup = getParentGroup(MapElement.parseTreePath(targetNodePath.toString()));
			if (!"".equals(parentGroup.trim())) {
				MapElement groupRecord = map.getMapElement(parentGroup);
				if (groupRecord != null && shouldDeleteParentGroup(groupRecord)) {
					map.removeMapElement(parentGroup);
				}
			}
		}
		
		if( !targetNode.isLeaf() ){
			int childCount = targetNode.getChildCount();
			int attrCount = targetNode.getAttrCount();
			int mappedChildCount = childCount - attrCount;

			if( mappedChildCount == 0 && targetNode.isDropped() )
				targetNode.setDropped(false);
		}
	}

	/**
	 * Method shouldDeleteParentGroup.
	 * 
	 * @param groupRecord the group record
	 * @return boolean
	 */
	private static boolean shouldDeleteParentGroup(MapElement groupRecord) {

		String primaryPath = groupRecord.getPrimaryPath();
		if (primaryPath != null && primaryPath.trim().length() != 0) {
			return false;
		}

		Rule filterRule = groupRecord.getRule();
		if (filterRule != null && (!filterRule.isDefault())) {
			return false;
		}

		// TO DO
		// check if the group is needed or can be deleted
		// it can be deleted only if none of the children under
		// this group are mapped
		return true;
	}

	/**
	 * Gets the parent group.
	 * 
	 * @param path the path
	 * @return the parent group
	 */
	public static String getParentGroup(String path) {

		int lBrace = path.lastIndexOf("(");
		int rBrace = path.lastIndexOf(")");

		if (lBrace != -1 && rBrace != -1) {
			if (lBrace < rBrace) {
				String occrNbr = path.substring(lBrace + 1, rBrace);
				try {
					Integer.parseInt(occrNbr.trim());
				} catch (Exception e) {
					return "";
				}
			}
		}
		return path.substring(0, rBrace + 1);

	}

	/**
	 * Update src nodes.
	 * 
	 * @param map the map
	 * @param model the model
	 * @param tnode the tnode
	 * @param isOpenMap the is open map
	 */
	public static void updateSrcNodes(XGMap map, XGTreeModel model,
	        XGTreeNode tnode, boolean isOpenMap) {

		Enumeration enumeration = tnode.breadthFirstEnumeration();
		XGTreeNode node = null;
		while (enumeration.hasMoreElements()) {
			node = (XGTreeNode) enumeration.nextElement();

			if (node.isDraggedNDropped()) {
				XGTreeNode srcNode = null;
				if (!node.isAssignedValue()) {
					srcNode = getNode(model, node.getOldParentPath(), isOpenMap);
				}
				if (srcNode != null) {
					srcNode.decrementDragCount();
					if (srcNode.getDragCount() == 0) {
						srcNode.setDragged(false);
					}
					model.reload(srcNode);
				}

			}
		}

	}

	/**
	 * Gets the node.
	 * 
	 * @param model the model
	 * @param path the path
	 * @param isOpenMap the is open map
	 * @return the node
	 */
	public static XGTreeNode getNode(XGTreeModel model, TreePath path,
	        boolean isOpenMap) {

		String actualPath = path.toString();
		if (isOpenMap) {
			actualPath = changePath(actualPath);
		}

		XGTreeNode srcRoot = (XGTreeNode) model.getRoot();
		XGTreeNode root = (XGTreeNode) srcRoot.getChildAt(0);
		Enumeration enumeration = root.breadthFirstEnumeration();

		XGTreeNode node = null;
		TreePath nodePath = null;
		while (enumeration.hasMoreElements()) {
			node = (XGTreeNode) enumeration.nextElement();
			nodePath = new TreePath(node.getPath());

			if ((nodePath.toString()).equals(actualPath)) {
				return node;
			}
		}
		return null;
	}

	/**
	 * Change path.
	 * 
	 * @param path the path
	 * @return the string
	 */
	private static String changePath(String path) {

		String str = "[Source, ";
		if (path.startsWith(str)) {
			return path;
		}
		Tokenizer tokenizer = new Tokenizer(path, "[");
		tokenizer.nextToken();
		str = str.concat(tokenizer.nextToken());
		return str;
	}
}
