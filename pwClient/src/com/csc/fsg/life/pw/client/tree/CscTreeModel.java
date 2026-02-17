/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree;

import javax.swing.tree.*;

/**
 * Class CscTreeModel
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CscTreeModel extends DefaultTreeModel {

	/**
	 * Constructor CscTreeModel
	 * 
	 * @param root
	 */

	public CscTreeModel(TreeNode root) {
		super(root);
	}

	/**
	 * Constructor CscTreeModel
	 * 
	 * @param root
	 * @param asksAllowsChildren
	 */

	public CscTreeModel(TreeNode root, boolean asksAllowsChildren) {
		super(root, asksAllowsChildren);
	}

	/**
	 * Method valueForPathChanged
	 * 
	 * @param path
	 * @param newValue
	 */

	public void valueForPathChanged(TreePath path, Object newValue) {

		CscTreeNode node = (CscTreeNode) path.getLastPathComponent();

		node.setDisplayValue((String) newValue);
	}
}
