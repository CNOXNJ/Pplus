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
 * Class ActionUndoTable
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionUndoTable extends AbstractAction {

	ProductWizardApplet _applet;

	/**
	 * Constructor ActionUndoTable
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionUndoTable(String text, ProductWizardApplet applet) {

		super(text);
		init(applet);
	}

	/**
	 * Constructor ActionUndoTable
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionUndoTable(String text, Icon icon, ProductWizardApplet applet) {

		super(text, icon);
		init(applet);
	}

	private void init(ProductWizardApplet applet) {

		_applet = applet;
		setEnabled(false);
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		EnvironmentFrame ef = _applet.getCurrentFrame();

		ef.undoTable();
	}
}
