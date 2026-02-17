/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree.action;

import java.awt.event.ActionEvent;
import java.net.MalformedURLException;
import java.net.URL;

import javax.swing.AbstractAction;
import javax.swing.Icon;
import javax.swing.JApplet;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.tree.ICscTree;

/**
 * Class ActionTreeHelp
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
/* Modifications:  ENHUI */

public class ActionTreeHelp extends AbstractAction {

	JApplet _applet;

	CscTree _tree;

	ICscTree _itree;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionTreeHelp
	 * 
	 * @param text
	 * @param applet
	 * @param tree
	 */

	public ActionTreeHelp(String text, JApplet applet, CscTree tree) {

		super(text);
		_applet = applet;
		_tree = tree;
		_itree = tree.getCscTreeInterface();
	}

	/**
	 * Constructor ActionTreeHelp
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 * @param tree
	 */

	public ActionTreeHelp(String text, Icon icon, JApplet applet, CscTree tree) {

		super(text, icon);
		_applet = applet;
		_tree = tree;
		_itree = tree.getCscTreeInterface();
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {
	}
}
