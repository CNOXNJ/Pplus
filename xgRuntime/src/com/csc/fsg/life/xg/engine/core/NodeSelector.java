package com.csc.fsg.life.xg.engine.core;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.swing.tree.TreeNode;

import com.csc.fsg.life.xg.dbtable.Selector;
import com.csc.fsg.life.xg.exceptions.XGException;
import com.csc.fsg.life.xg.treemodels.XGTreeModel;
import com.csc.fsg.life.xg.treenodes.ITreeNode;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;

/**
 * This class is used to select nodes in a tree.
 */
public class NodeSelector {

	/**
	 * Ensures a path starts with a "/" if it doesn't already.
	 * 
	 * @param path the path
	 * @return the string
	 */
	public static String normalizePath(String path) {
		if (!path.startsWith("/"))
			path = "/" + path;
		return path;
	}

	/**
	 * Gets the complete path.
	 * 
	 * @param context the context
	 * @return the complete path
	 */
	public static String getCompletePath(TreeNode context) {
		return getCompletePath(context, true);
	}

	/**
	 * Gets the complete path.
	 * 
	 * @param context the context
	 * @param normalize the normalize
	 * @return the complete path
	 */
	public static String getCompletePath(TreeNode context, boolean normalize) {
		if (context instanceof ITreeNode) {
			String path = ((ITreeNode) context).getCompletePath("/");
			if (normalize)
				return normalizePath(path);
			return path;
		}
		// Root of MultiCopybookDataModel case.
		else if (context instanceof XGTreeNode)
			return "/";
		return null;
	}

	/**
	 * Given a context node and a path, determines if the given path can be
	 * found under the given context. It does not navigate the descendants of
	 * the context to see if there actually are nodes, but just determines if
	 * the paths are compatable.
	 * 
	 * @param context the context
	 * @param path the path
	 * @return true, if is sub path
	 */
	public static boolean isSubPath(TreeNode context, TreeNode path) {
		String fullPath = getCompletePath(path);
		return isSubPath(context, fullPath);
	}

	/**
	 * Checks if path has a sub path.
	 * 
	 * @param context the context
	 * @param path the path
	 * @return true, if is sub path
	 */
	public static boolean isSubPath(TreeNode context, String path) {
		// Normalize and remove occurrence numbers.
		path = normalizePath(XGTreeModel.deleteOccuranceNumber(path));

		// Get the context complete path.
		String contextPath = getCompletePath(context);

		if (path.startsWith(contextPath))
			return true;
		return false;
	}

	/**
	 * Checks if path has sub path.
	 * 
	 * @param context the context
	 * @param path the path
	 * @return true, if is sub path
	 */
	public static boolean isSubPath(String context, String path) {
		// Normalize and remove occurrence numbers.
		path = normalizePath(XGTreeModel.deleteOccuranceNumber(path));
		context = normalizePath(XGTreeModel.deleteOccuranceNumber(context));

		if (path.startsWith(context))
			return true;
		return false;
	}

	/**
	 * Finds nodes based on the list of context nodes passed in. This will first
	 * look for nodes in the following ways: 1. child nodes under the context
	 * nodes that match 2. via a selector from a context node to the requeted
	 * node. 3. walk up the tree from the context nodes to the root until a
	 * match is found.
	 * 
	 * @param contextNodes the context nodes
	 * @param requestedNodePath the requested node path
	 * @param selectorHandler the selector handler
	 * @param selectorCache the selector cache
	 * @return the list
	 * @throws XGException the XG exception
	 */
	public static List<TreeNode> findNodes(List<TreeNode> contextNodes,
			String requestedNodePath, SelectorHandler selectorHandler,
			Map<String, List<TreeNode>> selectorCache) throws XGException {
		List<TreeNode> foundNodes = null;

		//
		// 1. Loop over the context nodes and try to find the
		// requested node under one of the context nodes.
		//

		for (Iterator<TreeNode> itt = contextNodes.iterator(); itt.hasNext();) {
			TreeNode nextContextNodes = itt.next();

			// Set the foundNodes list to the matching
			// node(s) found under the currentContextNodes
			// and return if any found.
			foundNodes = NodeSelector.selectNodes(nextContextNodes, requestedNodePath);
			if (foundNodes != null)
				return foundNodes;
		}

		// Else, the source node of this mapping is not
		// under the currentContextNodes so

		// 2. Use a selector(s) to get the current source node.
		// If we are able to use a selector(s) and that selector(s)
		// has not been used in this contextNodes loop yet then add it
		// to the slectorCache.

		// First check the selector cache.
		List<TreeNode> selectedNodes = SelectorHandler.findSelectorResultsInCache(selectorCache, requestedNodePath);
		if (selectedNodes == null) {
			// System.out.println("Attempting to find selector ...");
			Selector selector = null;
			TreeNode contextNodeForSelector = null;
			for (Iterator<TreeNode> itt = contextNodes.iterator(); (itt.hasNext() && (selector == null));) {
				TreeNode nextContextNodes = itt.next();

				selector = selectorHandler.findMatchingSelector(nextContextNodes, requestedNodePath);
				if (selector != null) {
					contextNodeForSelector = nextContextNodes;
					break;
				}
			}

			// If we found a selector that will work, then get the
			// right source node and execute it.
			if (selector != null) {
				// System.out.println("Using selector: " + selector);

				selectedNodes = selectorHandler.select(contextNodeForSelector, selector);
				// System.out.println("Selected Nodes: " +
				// dumpNodeList(selectedNodes, true));

				// Store selected nodes with selector for future mappings.
				selectorCache.put(selector.getTargetPath(), selectedNodes);
			}
		}

		// For each node selected, find the actual desired source nodse
		// under neath and add to the foundNodes result set.
		if (selectedNodes != null && !selectedNodes.isEmpty()) {
			foundNodes = new ArrayList<TreeNode>();
			for (Iterator<TreeNode> itt = selectedNodes.iterator(); itt.hasNext();) {
				TreeNode nextSelectedNode = itt.next();
				List<TreeNode> selectedSourceElements = NodeSelector.selectNodes(nextSelectedNode, requestedNodePath);

				foundNodes.addAll(selectedSourceElements);
			}
			return foundNodes;
		}

		//
		// 3. If soure nodes were still not found
		// walk up the source tree from the contextNodes looking
		// for matching source.
		//

		for (Iterator<TreeNode> itt = contextNodes.iterator(); itt.hasNext();) {
			TreeNode nextContextNode = itt.next();

			while (true) {
				foundNodes = NodeSelector.selectNodes(nextContextNode, requestedNodePath);
				if (foundNodes != null)
					return foundNodes;

				// Get the parent, break if no parent.
				nextContextNode = nextContextNode.getParent();
				if (nextContextNode == null)
					break;
			}
		}

		// Not found if we get here so return null
		return null;
	}

	/**
	 * Selects nodes with the specified 'fullNodePath' under the specified
	 * context. If the path cannot possibly exist under the context then this
	 * method returns null. If it can exists but no matching nodes exist in the
	 * tree, then it returns an empty list, otherwise it returns the matching
	 * nodes in a list.
	 * 
	 * @param context The context to select nodes under.
	 * @param fullNodePath The full path to the nodes to select.
	 * @return the list
	 * @throws XGException the XG exception
	 */
	public static List<TreeNode> selectNodes(TreeNode context,
			String fullNodePath) throws XGException {
		return selectNodes(context, fullNodePath, false);
	}

	/**
	 * Select nodes.
	 * 
	 * @param context the context
	 * @param fullNodePath the full node path
	 * @param build the build
	 * @return the list
	 * @throws XGException the XG exception
	 */
	public static List<TreeNode> selectNodes(TreeNode context,
			String fullNodePath, boolean build) throws XGException {
		// dlog("getMatchingNodes");
		List<TreeNode> matchingNodes = new ArrayList<TreeNode>();

		// Normalize and remove occurrence numbers.
		fullNodePath = normalizePath(XGTreeModel.deleteOccuranceNumber(fullNodePath));

		String contextPath = getCompletePath(context);

		// Bail if the requested path can't be under the context.
		if (!fullNodePath.startsWith(contextPath))
			return null;

		// following if statement is necessary to fix this
		// fullNodePath:
		// OLifEExtension/PolicyExtension/MailCodes(0)/MailCodeType/@tc
		// contextPath: OLifEExtension/PolicyExtension/MailCodes(0)/MailCode
		// in this case.. startsWith will result in undesirable results

		if (fullNodePath.length() > contextPath.length()) {

			if (!fullNodePath.startsWith(contextPath + "/")
					&& contextPath.length() > 1) {
				// contextPath length should be greater than 1
				// to allow root nodes
				return null;
			}

		}

		// Base Case: If the context is the full path, then just
		// return the context.
		if (fullNodePath.equals(contextPath)) {
			matchingNodes.add(context);
			return matchingNodes;
		}

		// Get the sub-path from the context to the source nodes.
		String subpath = fullNodePath.substring(contextPath.length());

		SelectSegmentVisitor visitor = new SelectSegmentVisitor(subpath);
		visitor.setBuildMode(build);
		visitor.visit(context);

		return visitor.getSelectedNodes();
	}

	/**
	 * The Class SelectSegmentVisitor.
	 */
	public static class SelectSegmentVisitor extends PathSegmentVisitor {

		private List<TreeNode> selectedNodes;

		/**
		 * The Constructor.
		 * 
		 * @param path the path
		 */
		public SelectSegmentVisitor(String path) {
			super(path);
		}

		/**
		 * Gets the selected nodes.
		 * 
		 * @return the selected nodes
		 */
		public List<TreeNode> getSelectedNodes() {
			return selectedNodes;
		}

		/**
		 * Called each time a path segment is visited.
		 * 
		 * @param pathSegment the path segment
		 * @param matchingContext the matching context
		 * @return true, if visit path segment
		 */
		public boolean visitPathSegment(String pathSegment,
				List<TreeNode> matchingContext) {
			// Store the selected nodes
			selectedNodes = matchingContext;

			// Continue.
			return true;
		}
	}

}
