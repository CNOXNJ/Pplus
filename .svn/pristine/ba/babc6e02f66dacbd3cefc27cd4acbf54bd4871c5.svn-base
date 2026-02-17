/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.action;

import java.awt.event.*;
import javax.swing.*;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.CscModalDialog;

/**
 * Class ActionColorTheme
 */
/* Modifications: ENH961 */

public class ActionColorTheme extends AbstractAction {

	ProductWizardApplet _applet;

	public ActionColorTheme(String text, ProductWizardApplet applet) {

		super(text);
		_applet = applet;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {
		Object[] possibleValues = { "PPLUS", "Experience Blue" };
		Object selectedValue = CscModalDialog.selectOne("Please select the color theme",
				"Client Color Theme", possibleValues, _applet.getColorTheme());
		if (selectedValue != null)
			_applet.setColorTheme(selectedValue.toString());
	}
}
