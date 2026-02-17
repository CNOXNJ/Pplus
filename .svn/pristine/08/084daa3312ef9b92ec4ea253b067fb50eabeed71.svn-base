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

/**
 * Class ActionPasteTree
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionPasteTree extends AbstractAction {

	ProductWizardApplet _applet;

	/**
	 * Constructor ActionPasteTree
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionPasteTree(String text, ProductWizardApplet applet) {

		super(text);
		setEnabled(false);
		_applet = applet;
	}

	/**
	 * Constructor ActionPasteTree
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionPasteTree(String text, Icon icon, ProductWizardApplet applet) {

		super(text, icon);
		setEnabled(false);
		_applet = applet;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		Clipboard clipboard = _applet.getClipboard();
		EnvironmentFrame ef = _applet.getCurrentFrame();

		ef.pasteTree(clipboard);
	}
}
