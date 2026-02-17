package com.csc.fsg.life.xg.engine.selectors;

import java.util.*;

import javax.swing.tree.TreeNode;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.engine.core.NodeSelector;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treenodes.ITreeNode;

/**
 * Utility base class for selectors.
 */
public class BaseSelector {

	private static final Log log = LogFactory.getLog(BaseSelector.class);

	/**
	 * Returns null if the attribute isn't found, otherwise returns the
	 * attribute's value.
	 * 
	 * @param element the element
	 * @param attr the attribute
	 * @return the attribute value
	 */
	protected String getAttributeValue(TreeNode element, String attr) {

		// Iterate the children looking for the attribute.
		String attrVal = null;
		for (int i = 0; i < element.getChildCount(); i++) {
			ITreeNode nextChild = (ITreeNode) element.getChildAt(i);
			String elemName = nextChild.getElementName();
			if (elemName == null) {
				continue;
			}
			if (elemName.equalsIgnoreCase(attr)) {
				try {
					Object nodeValueObj = nextChild.getNodeValue();
					if (nodeValueObj != null) {
						attrVal = nodeValueObj.toString();
						if (attrVal.trim().length() == 0) {
							attrVal = null;
						}
					}
				} catch (XGException e) {
					// Shouldn't ever happen, just log and ignore.
					log.error("Error getting node value", e);
				}
				break;
			}
		}

		return attrVal;
	}

	/**
	 * Gets the OLife element parent of the specified node, throws an exception
	 * if it doesn't exist.
	 * 
	 * @param sourceNode the source node
	 * @return the O life object
	 * @throws XGException the XG exception
	 */
	protected TreeNode getOLife(TreeNode sourceNode) throws XGException {

		return getSelectorParent(sourceNode, "olife");
	}

	/**
	 * Gets the element parent of the specified node, throws an exception if it
	 * doesn't exist.
	 * 
	 * @param sourceNode the source node
	 * @param parentName the parent name
	 * @return the selector parent
	 * @throws XGException the XG exception
	 */
	protected TreeNode getSelectorParent(TreeNode sourceNode, String parentName)
			throws XGException {

		TreeNode currentNode = sourceNode;
		while (true) {
			// Check for parentName.
			String elemName = ((ITreeNode) currentNode).getElementName();
			if ((elemName != null) && (elemName.equalsIgnoreCase(parentName))) {
				break;
			}

			// Not parentName so move to parent of parentName.
			currentNode = currentNode.getParent();
			if (currentNode == null) {
				throw new XGException(parentName
						+ " element must be a parent of the source node: "
						+ NodeSelector.getCompletePath(sourceNode));
			}
		}
		return currentNode;
	}

	/**
	 * Finds the node in the 'nodeList' that has an attribute with the specified
	 * value.
	 * 
	 * @param nodeList the node list
	 * @param attrName the attribute name
	 * @param attrValue the attribute value
	 * @return the tree node
	 */
	protected TreeNode findNodeWithAttrValue(List<TreeNode> nodeList,
			String attrName, String attrValue) {

		for (Iterator<TreeNode> itt = nodeList.iterator(); itt.hasNext();) {
			TreeNode nextNode = itt.next();

			// Get the attribute from this node, if not found continue
			String nextNodeAttr = getAttributeValue(nextNode, attrName);
			if (nextNodeAttr == null) {
				continue;
			}

			// If this attr equals the desired attribute value then
			// return it.
			if (nextNodeAttr.equals(attrValue)) {
				return nextNode;
			}
		}
		// No matches found.
		return null;
	}

	/**
	 * Find nodes with attr value.
	 * 
	 * @param nodeList the node list
	 * @param attrName the attribute name
	 * @param attrValue the attribute value
	 * @return the list
	 */
	protected List<TreeNode> findNodesWithAttrValue(List<TreeNode> nodeList,
			String attrName, String attrValue) {

		List<TreeNode> allMatches = new ArrayList<TreeNode>();
		for (Iterator<TreeNode> itt = nodeList.iterator(); itt.hasNext();) {
			TreeNode nextNode = itt.next();

			// Get the attribute from this node, if not found continue
			String nextNodeAttr = getAttributeValue(nextNode, attrName);
			if (nextNodeAttr == null) {
				continue;
			}

			// If this attr equals the desired attribute value then
			// return it.
			if (nextNodeAttr.equals(attrValue)) {
				allMatches.add(nextNode);
			}
		}
		// No matches found.
		return (allMatches.size() > 0) ? allMatches : null;
	}
}
