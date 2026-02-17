/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree.action;

import java.awt.datatransfer.Clipboard;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Icon;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.tree.ICscTree;

/**
 * Class ActionCopyTree
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionCopyTree extends AbstractAction {

	ProductWizardApplet _applet;

	CscTree _tree;

	ICscTree _itree;

	CscTreeNode _node;

	/**
	 * Constructor ActionCopyTree
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionCopyTree(String text, ProductWizardApplet applet) {

		super(text);
		setEnabled(false); // WMA TT SPR# 208-214
		_applet = applet;
	}

	/**
	 * Constructor ActionCopyTree
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionCopyTree(String text, Icon icon, ProductWizardApplet applet) {

		super(text, icon);
		setEnabled(false); // WMA TT SPR# 208-214
		_applet = applet;
	}

	/**
	 * Constructor ActionCopyTree
	 * 
	 * @param text
	 * @param applet
	 * @param tree
	 * @param node
	 */

	public ActionCopyTree(String text, ProductWizardApplet applet,
	        CscTree tree, CscTreeNode node) {

		super(text);
		init(applet, tree, node);
	}

	private void init(ProductWizardApplet applet, CscTree tree, CscTreeNode node) {

		_applet = applet;
		_tree = tree;
		_itree = tree.getCscTreeInterface();
		_node = node;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		Clipboard clipboard = _applet.getClipboard();
		EnvironmentFrame ef = _applet.getCurrentFrame();

		ef.copyTree(clipboard);
	}
}
