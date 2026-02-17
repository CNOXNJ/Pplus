package com.csc.fsg.life.xg.engine.utils;

import java.util.*;

import javax.swing.tree.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.exceptions.BaseException;
import com.csc.fsg.life.xg.exceptions.*;
import com.csc.fsg.life.xg.serverutils.ObjectCloner;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.*;
import com.csc.fsg.life.xg.utils.Converter;

/**
 * The Class SubTreeBuilder.
 */
public class SubTreeBuilder {

	private static final Log log = LogFactory.getLog(SubTreeBuilder.class);
	/**
	 * The Constructor.
	 */
	public SubTreeBuilder() {

		super();
	}

	/**
	 * Gets the sub trees.
	 *
	 * @param completeModel the complete model
	 * @param virtualRoot the virtual root
	 * @return the sub trees
	 * @throws Exception the exception
	 */
	public static XGTreeModel[] getSubTrees(XGTreeModel completeModel,
	        String virtualRoot) throws Exception {

		// printXMLTree( completeModel );

		XGTreeModel[] subTreeModels = null;
		List<XGTreeModel> subTrees = new ArrayList<XGTreeModel>();
		String[] allNodesInThePath = Converter.string2Array(virtualRoot, Constants.TREE_PATH_DELIMTER);

		int index = 0;
		createModels(completeModel, allNodesInThePath, index, subTrees);

		subTreeModels = new XGTreeModel[subTrees.size()];
		for (int i = 0; i < subTrees.size(); i++) {
			XGTreeModel element = subTrees.get(i);
			subTreeModels[i] = element;
			// printXMLTree( element );
		}

		return subTreeModels;
	}

	/**
	 * Creates the models.
	 *
	 * @param completeModel the complete model
	 * @param allNodesInThePath the all nodes in the path
	 * @param index the index
	 * @param subTrees the sub trees
	 * @throws Exception the exception
	 */
	private static void createModels(XGTreeModel completeModel,
	        String[] allNodesInThePath, int index, List<XGTreeModel> subTrees)
	        throws Exception {

		List<Object> allResults = search(completeModel, allNodesInThePath);
		log.debug("In CreateModels..."+index);
		if (!allResults.isEmpty() && allResults.size() != index) {

			XGTreeModel temp = (XGTreeModel) ObjectCloner.deepCopy(completeModel);
			XGTreeNode currentNode = (XGTreeNode) allResults.get(index);
			deleteNextSiblings(currentNode);
			deletePreviousSiblings(currentNode);
			index++;
			subTrees.add(completeModel);
			createModels(temp, allNodesInThePath, index, subTrees);
		}
	}

	/**
	 * Search.
	 *
	 * @param allNodesInThePath the all nodes in the path
	 * @param completeModel the complete model
	 * @return the array list
	 */
	public static List<Object> search(XGTreeModel completeModel,
	        String[] allNodesInThePath) {

		XGTreeNode root = (XGTreeNode) completeModel.getRoot();
		TreePath rootPath = new TreePath(root);
		List<Object> allResults = new ArrayList<Object>();
		findAllNow(rootPath, allNodesInThePath, 0, allResults);
		return allResults;
	}

	/**
	 * Prints node's information.
	 *
	 * @param currentNode the current node
	 */
	public static void debugNode(XGTreeNode currentNode) {

		if (currentNode == null) {
			return;
		}
		log.info("sibling count " + currentNode.getSiblingCount());
		log.info("currentNode  " + currentNode + " Code: " + currentNode.hashCode());
		log.info("PreviousSibling  " + currentNode.getPreviousSibling());

		XGTreeNode xgt = currentNode;

		for (int j = 0; j < currentNode.getSiblingCount() - 1; j++) {
			xgt = (XGTreeNode) xgt.getNextSibling();

			if (xgt != null) {
				log.debug("NextSibling  " + xgt + " Code: " + xgt.hashCode());
			}
		}
	}

	/**
	 * Deletes previous siblings.
	 *
	 * @param currentNode the current node
	 */
	public static void deletePreviousSiblings(XGTreeNode currentNode) {

		XGTreeNode prev = (XGTreeNode) currentNode.getPreviousSibling();

		if ((prev != null) && (prev.getElementName().equals(currentNode.getElementName()))) {
			deletePreviousSiblings(prev);
			prev.removeFromParent();
		}
	}

	/**
	 * Deletes next siblings.
	 *
	 * @param currentNode the current node
	 */
	public static void deleteNextSiblings(XGTreeNode currentNode) {

		XGTreeNode next = (XGTreeNode) currentNode.getNextSibling();

		if ((next != null) && (next.getElementName().equals(currentNode.getElementName()))) {
			deleteNextSiblings(next);
			next.removeFromParent();
		}
	}

	/**
	 * Prints the XML tree.
	 *
	 * @param model the tree model
	 * @throws XGException the XG exception
	 */
	public static void printXMLTree(XGTreeModel model) throws XGException {

		StringBuffer buf = new StringBuffer();
		buf.append("<" + model.getRoot() + ">");
		addXMLChildren(((XGTreeNode) model.getRoot()), buf);
		buf.append(Constants.NEXTLINE + "</" + model.getRoot() + ">");
		log.debug(buf.toString());
	}

	/**
	 * Adds the XML children.
	 *
	 * @param root the root tree node
	 * @param buf the buffer
	 * @throws XGException the XG exception
	 */
	public static void addXMLChildren(XGTreeNode root, StringBuffer buf)
	        throws XGException {

		Enumeration<MutableTreeNode> e = root.children();
		XGTreeNode temp = null;

		try {
			if (e.hasMoreElements()) {
				buf.append(Constants.NEXTLINE);
			}

			while (e.hasMoreElements()) {
				temp = (XGTreeNode) e.nextElement();
				buf.append("<" + temp.getElementName() + ">");
				if (temp.getNodeValue() != null) {
					buf.append(temp.getNodeValue());
				}
				addXMLChildren(temp, buf);
				buf.append("</" + temp.getElementName() + ">" + Constants.NEXTLINE);
			}
		} catch (Exception ex) {
			XGException xe = XGExceptionBuilder.buildXGException(ex, "SubTreeBuilder", "addXMLChildren", "Exception caught", BaseException.SEVERITY_HIGH);
			throw xe;
		}

	}

	/**
	 * Finds all nodes under the parent node to specified level of depth.
	 *
	 * @param parent the parent
	 * @param nodes the nodes
	 * @param depth the depth
	 * @param allResults the all results
	 */
	private static void findAllNow(TreePath parent, Object[] nodes, int depth,
	        List<Object> allResults) {

		XGTreeNode node = (XGTreeNode) parent.getLastPathComponent();

		String o = ((ITreeNode) node).getElementName();

		// If equal, go down the branch
		if (o.equalsIgnoreCase(nodes[depth].toString())) {

			// If at end, return match
			if (depth == nodes.length - 1) {
				allResults.add(parent.getLastPathComponent());
				return;
			}

			// Traverse children
			// System.out.println("child count "+node.getChildCount());
			if (node.getChildCount() >= 0) {
				for (Enumeration<MutableTreeNode> e = node.children(); e.hasMoreElements();) {
					TreeNode n = e.nextElement();
					TreePath path = parent.pathByAddingChild(n);
					findAllNow(path, nodes, depth + 1, allResults);
				}
			}
		}
		// No match at this branch
		return;
	}
}
