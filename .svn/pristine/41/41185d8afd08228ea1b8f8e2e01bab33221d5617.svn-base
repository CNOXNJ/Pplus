/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Icon;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.tree.ICscTree;
import com.csc.fsg.life.pw.client.util.CscSwingWorker;

/**
 * Class ActionValidatePlan1
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionValidatePlan1 extends AbstractAction {

	ProductWizardApplet _applet;

	CscTree _tree;

	ICscTree _itree;

	CscTreeNode _node;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionValidatePlan1
	 * 
	 * @param text
	 * @param applet
	 * @param tree
	 * @param node
	 */

	public ActionValidatePlan1(String text, ProductWizardApplet applet,
	        CscTree tree, CscTreeNode node) {

		super(text);
		init(applet, tree, node);
	}

	/**
	 * Constructor ActionValidatePlan1
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 * @param tree
	 * @param node
	 */

	public ActionValidatePlan1(String text, Icon icon,
	        ProductWizardApplet applet, CscTree tree, CscTreeNode node) {

		super(text, icon);
		init(applet, tree, node);
	}

	private void init(ProductWizardApplet applet, CscTree tree, CscTreeNode node) {

		_applet = applet;
		_tree = tree;
		_itree = tree.getCscTreeInterface();
		_node = node;
		setEnabled(true);
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		// _applet.getWaitCursor().on();
		final CscSwingWorker worker = new CscSwingWorker() {

			public Object construct() {

				try {
					perform();
					// _applet.getWaitCursor().off();
				} catch (Exception ex) {
					_log.error(ex.getMessage(), ex);
				}
				return "TRUE";
			}

			// Runs on the event-dispatching thread.
			public void finished() {
			}
		};

		worker.start();
	}

	/**
	 * Method perform
	 */

	public void perform() {
		EnvironmentFrame ef = _applet.getCurrentFrame();
		if (_node.isCompany())
			ef.validateCompany(_node);
		else
			ef.validatePlan(_node);
	}
}
