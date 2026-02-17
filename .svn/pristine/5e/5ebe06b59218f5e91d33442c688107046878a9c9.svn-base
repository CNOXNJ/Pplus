/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.table.*;

/* Modifications ENH764, ENH961 */

/**
 * This class encapsulates the information and logic necessary to respond to
 * the user's request to trigger the Replace logic.
 */
public class ActionReplace extends AbstractAction {
	private ProductWizardApplet _applet;
	private CscTable _table = null;
	private CscColumn _column = null;

	/**
	 * Constructor.
	 * 
	 * @param text
	 *            this is the text, which will show up in the corresponding menu
	 *            entry.
	 * @param applet
	 *            the instance of ProductWizardApplet, which provides the
	 *            run-time environment framework.
	 */
	public ActionReplace(String text, ProductWizardApplet applet) {
		super(text);
		setEnabled(false);
		_applet = applet;
	}

	public void setTable(CscTable table)
	{
		_table = table;
	}

	public void setColumn(CscColumn column)
	{
		_column = column;
	}
	
	/**
	 * Create Replace dialog in response to invocation of the Replace logic.
	 * 
	 * @param e
	 */
	public void actionPerformed(ActionEvent e) {
		// ENH961 - ReplaceDialog now uses ModalInternalFrame
		ReplaceDialog dialog = new ReplaceDialog(_applet, _table, _column);
        //dialog.setLocationRelativeTo(_applet.getCurrentFrame()); 

		dialog.setVisible(true);
	}
}