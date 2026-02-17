/*
 * Created on May 1, 2006
 */
package com.csc.fsg.life.xg.treemodels;

import java.awt.*;
import java.awt.event.*;
import java.io.*;

import javax.swing.*;
import javax.swing.tree.*;

import com.csc.fsg.life.xg.treenodes.*;

/**
 * <code>HideableTreeModel</code> is an <code>TreeNodeTreeModel</code>
 * implementation for <code>XGTreeNode</code> objects. The model can also take
 * any other <code>javax.swing.tree.TreeNode</code> objects.
 */
public class HideableTreeModel extends DefaultTreeModel implements
		Serializable {

	private static final long serialVersionUID = 211422212360222054L;
	protected boolean filterIsActive;

	/**
	 * Creates a new <code>HideableTreeModel</code> object.
	 * 
	 * @param root the root node
	 */
	public HideableTreeModel(TreeNode root) {
		super(root);
	}

	/**
	 * Checks if the specified node is visible. A node can only be hidden if the
	 * node is an instance of <code>XGTreeNode</code>. <br />
	 * <br />
	 * Note that this only test the visibility of the specified node, not
	 * whether a parent node is visible. Use
	 * <code>isPathToNodeVisible(Object)</code> to check if the full path is
	 * visible.
	 * 
	 * @param node the node
	 * @param true if the node is visible, else false
	 */
	public boolean isNodeVisible(Object node) {
		if (!filterIsActive)
			return true;
		if (node != getRoot()) {
			if (node instanceof XGTreeNode) {
				return ((XGTreeNode) node).isVisible();
			}
		}
		return true;
	}

	/**
	 * Sets the specified node to be hidden. A node can only be made hidden if
	 * the node is an instance of <code>XGTreeNode</code>. <br />
	 * <br />
	 * Note that this method will notify the tree to reflect any changes to node
	 * visibility. <br />
	 * <br />
	 * Note that this will not alter the visibility of any nodes in the
	 * specified node's path to the root node. Use
	 * <code>ensurePathToNodeVisible(Object)</code> instead to make sure the
	 * full path down to that node is visible. <br />
	 * <br />
	 * Note that this method will notify the tree to reflect any changes to node
	 * visibility.
	 * 
	 * @param node the node
	 * @param v true for visible, false for hidden
	 * @param true if the node's visibility could actually change, else false
	 */
	public boolean setNodeVisible(Object node, boolean v) {
		// can't hide root
		if (node != getRoot()) {
			if (node instanceof XGTreeNode) {
				XGTreeNode n = (XGTreeNode) node;
				// don't fix what ain't broke...
				if (v != n.isVisible()) {
					TreeNode parent = n.getParent();
					int[] indices = null;
					if (v) {
						// need to get index after showing...
						n.setVisible(v);
						int index = getIndexOfChild(parent, n);
						indices = new int[] { index };
						super.nodesWereInserted(parent, indices);
					} else {
						// need to get index before hiding...
						int index = getIndexOfChild(parent, n);
						n.setVisible(v);
						indices = new int[] { index };
						Object[] removedOnes = new Object[] { n };
						super.nodesWereRemoved(parent, indices, removedOnes);
					}
				}
				return true;
			}
		}
		return false;
	}

	/**
	 * Checks if the specified node is visible and all nodes above it are
	 * visible.
	 * 
	 * @param node the node
	 * @param true if the path is visible, else false
	 */
	public boolean isPathToNodeVisible(Object node) {
		Object[] path = getPathToRoot((TreeNode) node);
		for (Object subPath : path) {
			if (!isNodeVisible(subPath)) {
				return false;
			}
		}
		return true;
	}

	/**
	 * Sets the specified node and all nodes above it to be visible. <br />
	 * <br />
	 * Note that this method will notify the tree to reflect any changes to node
	 * visibility.
	 * 
	 * @param node the node
	 */
	public void ensurePathToNodeVisible(Object node) {
		Object[] path = getPathToRoot((TreeNode) node);
		for (Object subPath : path) {
			setNodeVisible(subPath, true);
		}
	}

	/**
	 * Returns the child of parent at index index in the parent's child array.
	 * 
	 * @param parent the parent node
	 * @param index the index
	 * @return the child or null if no children
	 */
	public Object getChild(Object parent, int index) {
		if (parent instanceof TreeNode) {
			TreeNode p = (TreeNode) parent;
			for (int i = 0, j = -1; i < p.getChildCount(); i++) {
				TreeNode pc = p.getChildAt(i);
				if (isNodeVisible(pc)) {
					j++;
				}
				if (j == index) {
					return pc;
				}
			}
		}
		return null;
	}

	/**
	 * Returns the number of children of parent.
	 * 
	 * @param parent the parent node
	 * @return the child count
	 */
	public int getChildCount(Object parent) {
		int count = 0;
		if (parent instanceof TreeNode) {
			TreeNode p = (TreeNode) parent;
			for (int i = 0; i < p.getChildCount(); i++) {
				TreeNode pc = p.getChildAt(i);
				if (isNodeVisible(pc)) {
					count++;
				}
			}
		}
		return count;
	}

	/**
	 * Returns the index of child in parent.
	 * 
	 * @param parent the parent node
	 * @param child the child node
	 * @return the index of the child node in the parent
	 */
	public int getIndexOfChild(Object parent, Object child) {
		int index = -1;
		if (parent instanceof TreeNode && child instanceof TreeNode) {
			TreeNode p = (TreeNode) parent;
			TreeNode c = (TreeNode) child;
			if (isNodeVisible(c)) {
				index = 0;
				for (int i = 0; i < p.getChildCount(); i++) {
					TreeNode pc = p.getChildAt(i);
					if (pc.equals(c)) {
						return index;
					}
					if (isNodeVisible(pc)) {
						index++;
					}
				}
			}
		}
		return index;
	}

	/**
	 * Main method for testing.
	 * 
	 * @param args the command-line arguments
	 */
	public static void main(String[] args) {
		JFrame f = new JFrame();
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		XGTreeNode root = new XGTreeNode("root");
		root.add(new XGTreeNode("child_1"));
		final XGTreeNode c2 = new XGTreeNode("child_2");
		// c2.setVisible(false);
		final XGTreeNode c2a = new XGTreeNode("child_2_A");
		c2.add(c2a);
		c2.add(new XGTreeNode("child_2_B"));
		root.add(c2);
		XGTreeNode c3 = new XGTreeNode("child_3");
		XGTreeNode cC = new XGTreeNode("child_3_C");
		// cC.setVisible(false);
		c3.add(cC);
		c3.add(new XGTreeNode("child_3_D"));
		root.add(c3);
		root.add(new XGTreeNode("child_4"));
		root.add(new XGTreeNode("child_5"));

		XGTreeNode c6 = new XGTreeNode("child_6");
		c6.add(new XGTreeNode("child_6_A"));
		c6.add(new XGTreeNode("child_6_B"));
		root.add(c6);

		final HideableTreeModel model = new HideableTreeModel(root);
		JTree tree = new JTree(model);
		f.getContentPane().add(new JScrollPane(tree), BorderLayout.CENTER);
		JButton b = new JButton("toggle");
		b.addActionListener(new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				model.setNodeVisible(c2, !model.isNodeVisible(c2));
				model.setNodeVisible(c2a, !model.isNodeVisible(c2a));
				// model.ensurePathToNodeVisible(c2a);
			}
		});
		f.getContentPane().add(b, BorderLayout.SOUTH);
		f.pack();
		f.setSize(300, 500);
		// f.show();
		f.setVisible(true);

	}
}