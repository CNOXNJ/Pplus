/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.action;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.mdi.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * Class ActionSave
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionSave extends AbstractAction {

	ProductWizardApplet _applet;

	/**
	 * Constructor ActionSave
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionSave(String text, ProductWizardApplet applet) {

		super(text);
		init(applet);
	}

	/**
	 * Constructor ActionSave
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionSave(String text, Icon icon, ProductWizardApplet applet) {

		super(text, icon);
		init(applet);
	}

	private void init(ProductWizardApplet applet) {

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

		ef.save();
	}
}
