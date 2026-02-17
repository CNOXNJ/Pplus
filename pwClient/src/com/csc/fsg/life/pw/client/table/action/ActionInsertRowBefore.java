/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table.action;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.mdi.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * Class ActionInsertRowBefore
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionInsertRowBefore extends AbstractAction {

	ProductWizardApplet _applet;

	/**
	 * Constructor ActionInsertRowBefore
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionInsertRowBefore(String text, ProductWizardApplet applet) {

		super(text);
		setEnabled(false);
		_applet = applet;
	}

	/**
	 * Constructor ActionInsertRowBefore
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionInsertRowBefore(String text, Icon icon,
	        ProductWizardApplet applet) {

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

		EnvironmentFrame ef = _applet.getCurrentFrame();

		ef.insertRowBefore();
	}
}
