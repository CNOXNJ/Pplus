/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Icon;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.tree.ICscTree;

/**
 * Class ActionRenameSubset
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionRenameSubset extends AbstractAction {

	ProductWizardApplet _applet;

	CscTree _tree;

	ICscTree _itree;

	CscTreeNode _node;

	/**
	 * Constructor ActionRenameSubset
	 * 
	 * @param text
	 * @param applet
	 * @param tree
	 * @param node
	 */

	public ActionRenameSubset(String text, ProductWizardApplet applet,
	        CscTree tree, CscTreeNode node) {

		super(text);
		init(applet, tree, node);
	}

	/**
	 * Constructor ActionRenameSubset
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 * @param tree
	 * @param node
	 */

	public ActionRenameSubset(String text, Icon icon,
	        ProductWizardApplet applet, CscTree tree, CscTreeNode node) {

		super(text, icon);
		init(applet, tree, node);
	}

	private void init(ProductWizardApplet applet, CscTree tree, CscTreeNode node) {

		_applet = applet;
		_tree = tree;
		_itree = (_tree == null) ? null : tree.getCscTreeInterface(); // WMA
		// TT
		// SPR#
		// 208-214
		_node = node;
		setEnabled(false); // WMA TT SPR# 208-214
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		EnvironmentFrame ef = _applet.getCurrentFrame();
		ef.renameSubset(_node);
	}
}
