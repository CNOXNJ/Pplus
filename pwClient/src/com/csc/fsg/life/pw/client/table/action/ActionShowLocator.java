/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.table.LocatorDialog;

/* Modifications: CCCV-D987, ENH961 */

/**
 * This class encapsulates the information and logic necessary to respond to
 * user's request to trigger the Locate logic.
 */
public class ActionShowLocator extends AbstractAction {
	private ProductWizardApplet _applet;

	private int _sourceGridId;

	private int _clickRow = 0;

	/**
	 * Constructor.
	 * 
	 * @param text
	 *            this is the text, which will show up in the corresponding menu
	 *            entry.
	 * @param applet
	 *            the instance of ProductWizardApplet, which provides the
	 *            run-time environment framework for LocatorDialog.
	 */
	public ActionShowLocator(String text, ProductWizardApplet applet) {
		super(text);
		setEnabled(false);
		_applet = applet;
	}

	/**
	 * Save the identifier corresponding to the instance of CscTable, from which
	 * the Locate logic was invoked.
	 * 
	 * @param sourceGridId
	 *            the identifier corresponding to the instance of CscTable, from
	 *            which the Locate logic was invoked.
	 */
	public void setSourceGridId(int sourceGridId) {
		_sourceGridId = sourceGridId;
	}

	/**
	 * Save index of the row, which is to supply the starting values for
	 * LocatorDialog.
	 * 
	 * @param clickRow
	 *            index of the row, over which the user has invoked the Locate
	 *            logic.
	 */
	public void setClickRow(int clickRow) {
		_clickRow = clickRow;
	}

	/**
	 * Perform an action in response to invocation of the Locate logic.
	 * 
	 * @param e
	 */
	public void actionPerformed(ActionEvent e) {
		if (_clickRow >= 0) {
			LocatorDialog ld = new LocatorDialog(_applet, _sourceGridId,
			        _clickRow);
			// ENH961 - don't set location.  Set visible. 
            //ld.setLocationRelativeTo(_applet.getCurrentFrame()); 
			ld.setVisible(true);
			//ld.requestFocus();
		}
	}
}