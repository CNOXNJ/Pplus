package com.csc.fsg.life.xg.treemodels.copybook;

import java.io.Serializable;
import java.util.*;

import javax.swing.tree.TreePath;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.ITreeNode;
import com.csc.fsg.life.xg.treenodes.copybook.CopyBookTreeNode;

/**
 * The Class CopyBookTreeModel.
 * 
 * @author mgandham
 * @date Oct 31, 2002 9:46:54 AM
 * @name CopyBookTreeModel.java
 */

public class CopyBookTreeModel extends CBTreeModel implements Serializable {

	private static final long serialVersionUID = 491240715655338808L;

	/**
	 * Instantiates a new copy book tree model.
	 * 
	 * @param rootValueNode the root value node
	 */
	public CopyBookTreeModel(CopyBookTreeNode rootValueNode) {
		super(rootValueNode);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#isValidDrop(com.csc.fsg.life.xg.treenodes.ITreeNode,
	 *      com.csc.fsg.life.xg.treenodes.ITreeNode)
	 */
	public int isValidDrop(ITreeNode srcNode, ITreeNode trgNode) {
		return srcNode.isValidDrop(trgNode);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#getType()
	 */
	public String getType() {
		return COPYBOOK_MODEL;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#getOutput()
	 */
	public Object getOutput() {
		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModel#getOccuranceCount(java.lang.String)
	 */
	public int getOccuranceCount(String srcPath) {
		return -1;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.XGTreeModel#getTreePath(java.lang.String)
	 */
	public void addOccurencesAsNecessary(String requiredPath, XGTreeModel mapModel) {
		Hashtable<String, String> missingOccuringNodesList = new Hashtable<String, String>();
		
		boolean isSource = requiredPath.startsWith("Source/");
		boolean isDestination = requiredPath.startsWith("Destination/");
		String actualPath = (isSource || isDestination) ? requiredPath.substring(requiredPath.indexOf(Constants.TREE_PATH_DELIMTER)+1): requiredPath; 
			
		findOccuringNodes(actualPath, actualPath, missingOccuringNodesList);
		if (missingOccuringNodesList.isEmpty()) {
			return;
		}
		Enumeration<String> keys = missingOccuringNodesList.keys();
		ArrayList<String> tempList = new ArrayList<String>();
		while (keys.hasMoreElements()) {
			String nodePath = keys.nextElement();
			tempList.add(nodePath);
		}
		Collections.sort(tempList);
		for (int i = 0; i < tempList.size(); i++) {
			String nodePath = tempList.get(i);
			int index = Integer.parseInt(missingOccuringNodesList.get(nodePath));

			// first node always ends with 001
			String firstOccursPath = nodePath + "(001)";

			if( isSource ) firstOccursPath = "Source/"+firstOccursPath;
			if( isDestination ) firstOccursPath = "Destination/"+firstOccursPath;
			TreePath tPath = (TreePath) mapModel.getTreePathWithOccurs(firstOccursPath);
			if (tPath != null) {
				CopyBookTreeNode firstNode = (CopyBookTreeNode) tPath.getLastPathComponent();
				int requiredCount = index
						- firstNode.getSiblingOccurencesCount();
				if (requiredCount > 0) {
					firstNode.addAdditionalSiblings(requiredCount);
					mapModel.updateStoredPaths(tPath.getParentPath(), true);
				}
			}
		}
	}

	private void findOccuringNodes(String actualPath, String lookup,
			Hashtable<String, String> list) {
		int lBrace = lookup.indexOf("(");
		if (lBrace == -1) {
			return;
		}

		int rBrace = lookup.indexOf(")");
		if (rBrace == -1) {
			return;
		}

		if (lBrace > rBrace) {
			return;
		}

		int index = -1;
		try {
			String indexStr = lookup.substring(lBrace + 1, rBrace);
			index = Integer.parseInt(indexStr);
		} catch (Exception e) {

			if (rBrace + 1 < lookup.length()) {
				String remPath = lookup.substring(rBrace + 1);
				findOccuringNodes(actualPath, remPath, list);
			} else {
				return;
			}
		}
		if (index >= CopyBookTreeNode.getOccursDisplayLimit()) {
			int len = actualPath.length() - lookup.length();
			String nodePath = actualPath.substring(0, lBrace + len);

			if (nodePath.indexOf(Constants.TREE_PATH_DELIMTER) != -1) {
				list.put(nodePath, String.valueOf(index));
			}

			if (rBrace + 1 < lookup.length()) {
				String remPath = lookup.substring(rBrace + 1);
				findOccuringNodes(actualPath, remPath, list);
			} else {
				return;
			}
		} else {
			if (rBrace + 1 < lookup.length()) {
				String remPath = lookup.substring(rBrace + 1);
				findOccuringNodes(actualPath, remPath, list);
			} else {
				return;
			}
		}
	}
}