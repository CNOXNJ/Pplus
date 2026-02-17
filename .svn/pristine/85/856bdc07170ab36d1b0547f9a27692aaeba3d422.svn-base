package com.csc.fsg.life.xg.utils;

import java.util.Enumeration;
import java.util.List;
import java.util.Vector;

import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreeNode;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.xg.treenodes.ITreeNode;
import com.csc.fsg.life.xg.treenodes.XGTreeNode;

/**
 * The Class TreeUtils.
 * 
 * @author mgandham
 * @date 10/23/2002 01:42:39 PM
 */
public class TreeUtils {

	/**
	 * Gets the matching tree paths.
	 * 
	 * @param srcTree the src tree
	 * @param val the val
	 * @return the matching tree paths
	 */
	public static TreePath[] getMatchingTreePaths(JTree srcTree, String val) {

		return getMatchingTreePaths(srcTree, null, val);
	}

	/**
	 * Checks if value is non empty.
	 * 
	 * @param val the val
	 * @return true, if value is non empty
	 */
	public static boolean isNonEmpty(String val) {

		if (val == null || val.trim().length() == 0) {
			return false;
		}
		return true;

	}

	/**
	 * Gets the matching tree paths.
	 * 
	 * @param srcTree the src tree
	 * @param subTreeRoot the sub tree root
	 * @param val the val
	 * @return the matching tree paths
	 */
	public static TreePath[] getMatchingTreePaths(JTree srcTree,
	        TreeNode subTreeRoot, String val) {

		if (!isNonEmpty(val)) {
			return null;
		}
		val = val.toUpperCase();
		DefaultTreeModel model = (DefaultTreeModel) srcTree.getModel();
		DefaultMutableTreeNode root = null;
		if (subTreeRoot == null) {
			root = (DefaultMutableTreeNode) model.getRoot();
		} else {
			root = (DefaultMutableTreeNode) subTreeRoot;
		}

		Enumeration enumeration = root.breadthFirstEnumeration();
		Vector<TreePath> foundItems = new Vector<TreePath>();
		TreePath selPath = null;

		while (enumeration.hasMoreElements()) {
			TreeNode node = (TreeNode) enumeration.nextElement();
			String obj = node.toString().toUpperCase();

			if (obj.startsWith(val)) { // We found it.
				TreeNode[] nArr = model.getPathToRoot(node);
				selPath = new TreePath(nArr);
				foundItems.addElement(selPath);
			}
		}

		TreePath[] paths = null;

		if (foundItems.size() > 0) {
			paths = new TreePath[foundItems.size()];
			paths = foundItems.toArray(paths);
		}
		return paths;
	}

	/**
	 * Gets the first match.
	 * 
	 * @param srcTree the src tree
	 * @param val the val
	 * @return the first match
	 */
	public static TreePath getFirstMatch(JTree srcTree, String val) {

		return getFirstMatch(srcTree, null, val);
	}

	/**
	 * Gets the first match.
	 * 
	 * @param srcTree the src tree
	 * @param subTreeRoot the sub tree root
	 * @param val the val
	 * @return the first match
	 */
	public static TreePath getFirstMatch(JTree srcTree, TreeNode subTreeRoot,
	        String val) {

		if (!isNonEmpty(val)) {
			return null;
		}

		val = val.toUpperCase();
		DefaultTreeModel model = (DefaultTreeModel) srcTree.getModel();
		DefaultMutableTreeNode root = null;
		if (subTreeRoot == null) {
			root = (DefaultMutableTreeNode) model.getRoot();
		} else {
			root = (DefaultMutableTreeNode) subTreeRoot;
		}
		Enumeration enumeration = root.breadthFirstEnumeration();
		TreePath selPath = null;

		while (enumeration.hasMoreElements()) {
			TreeNode node = (TreeNode) enumeration.nextElement();
			String obj = node.toString().toUpperCase();

			if (obj.startsWith(val)) { // We found it.
				TreeNode[] nArr = model.getPathToRoot(node);
				selPath = new TreePath(nArr);
				break;
			}
		}

		return selPath;
	}

	/**
	 * Find by name.
	 * 
	 * @param tree the tree
	 * @param name the name
	 * @return the tree path
	 */
	public static TreePath findByName(JTree tree, String name) {

		String[] allNames = Converter.string2Array(name, "/");
		return findByName(tree, allNames);
	}

	/**
	 * Find by name.
	 * 
	 * @param tree - any subclass of JTree
	 * @param names - a string array of node names in the path
	 * @return TreePath
	 */

	public static TreePath findByName(JTree tree, String[] names) {

		TreeNode root = (TreeNode) tree.getModel().getRoot();
		return findNow(tree, new TreePath(root), names, 0);
	}

	/**
	 * Find now.
	 * 
	 * @param tree the tree
	 * @param parent the parent
	 * @param nodes the nodes
	 * @param depth the depth
	 * @return the tree path
	 */
	private static TreePath findNow(JTree tree, TreePath parent,
	        Object[] nodes, int depth) {

		XGTreeNode node = (XGTreeNode) parent.getLastPathComponent();
		Object o = ((ITreeNode) node).getElementName();

		// If equal, go down the branch
		if (o.equals(nodes[depth])) {
			// If at end, return match
			if (depth == nodes.length - 1) {
				return parent;
			}

			// Traverse children
			if (node.getChildCount() >= 0) {
				for (Enumeration e = node.children(); e.hasMoreElements();) {
					TreeNode n = (TreeNode) e.nextElement();
					TreePath path = parent.pathByAddingChild(n);
					TreePath result = findNow(tree, path, nodes, depth + 1);
					// Found a match
					if (result != null) {
						return result;
					}
				}
			}
		}

		// No match at this branch
		return null;
	}

	/**
	 * Find now.
	 * 
	 * @param parent the parent
	 * @param nodes the nodes
	 * @param depth the depth
	 * @return the tree path
	 */
	public static TreePath findNow(TreePath parent, Object[] nodes, int depth) {

		XGTreeNode node = (XGTreeNode) parent.getLastPathComponent();
		Object o = ((ITreeNode) node).getElementName();

		// If equal, go down the branch
		if (o.equals(nodes[depth])) {
			// If at end, return match
			if (depth == nodes.length - 1) {
				return parent;
			}

			// Traverse children
			if (node.getChildCount() >= 0) {
				for (Enumeration e = node.children(); e.hasMoreElements();) {
					TreeNode n = (TreeNode) e.nextElement();
					TreePath path = parent.pathByAddingChild(n);
					TreePath result = findNow(path, nodes, depth + 1);
					// Found a match
					if (result != null) {
						return result;
					}
				}
			}
		}

		// No match at this branch
		return null;
	}

	// public static ArrayList allResults = new ArrayList();
	// public static TreePath findAllNow(
	// TreePath parent,
	// Object[] nodes,
	// int depth) {
	//
	// XGTreeNode node = (XGTreeNode) parent.getLastPathComponent();
	//
	// Object o = ((ITreeNode)node).getElementName();
	//
	// // If equal, go down the branch
	// if (o.equals(nodes[depth])) {
	// // If at end, return match
	// if (depth == nodes.length - 1) {
	// allResults.add(parent.getLastPathComponent());
	// return parent;
	// }
	//
	// // Traverse children
	// if (node.getChildCount() >= 0) {
	// for (Enumeration e = node.children(); e.hasMoreElements();) {
	// TreeNode n = (TreeNode) e.nextElement();
	// TreePath path = parent.pathByAddingChild(n);
	// TreePath result = findNow(path, nodes, depth + 1);
	// // Found a match
	// if (result != null) {
	// allResults.add(result.getLastPathComponent());
	// return result;
	// }
	// }
	// }
	// }
	//
	// // No match at this branch
	// return null;
	// }

	/**
	 * Find all now.
	 * 
	 * @param parent the parent
	 * @param nodes the nodes
	 * @param depth the depth
	 * @param results the results
	 */
	public static void findAllNow(TreePath parent, Object[] nodes, int depth,
	        List<TreePath> results) {

		XGTreeNode node = (XGTreeNode) parent.getLastPathComponent();

		Object o = ((ITreeNode) node).getElementName();

		// If equal, go down the branch
		if (o.equals(nodes[depth])) {
			// If at end, return match
			if (depth == nodes.length - 1) {
				results.add(parent);
				// return;
			}

			// Traverse children
			if ((depth != nodes.length - 1) && node.getChildCount() >= 0) {
				for (Enumeration e = node.children(); e.hasMoreElements();) {
					TreeNode n = (TreeNode) e.nextElement();
					TreePath path = parent.pathByAddingChild(n);
					findAllNow(path, nodes, depth + 1, results);
				}
			}
			// else {
			// System.out.println("DEBUG:findAllNow(),AttrCount:"+node.getAttrCount()+"
			// ,ChildCount:"+node.getChildCount());
			// }
		}
		// No match at this branch
		return;
	}
}
