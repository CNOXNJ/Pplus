/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.action;

import java.awt.Dimension;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Icon;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.wizards.uam.UAMInternalFrame;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;

/* Modifications: T0103, WMABASEIXI-2220 */

/**
 * Class ActionUpdateAllocModel: Action to create an Update Allocation Model
 * Wizard
 */

public class ActionUpdateAllocModel extends AbstractAction {

	ProductWizardApplet _applet;

	UAMInternalFrame iframe;

	boolean _isPayoutContext = false;
	// refactor plan key
	PlanTO plan = null;
	//PlanObject _userPlan = null;

	/**
	 * Constructor ActionUpdateAllocModel
	 * 
	 * @param text
	 * @param applet
	 * @param isPayout
	 * @param userPlan
	 */

	public ActionUpdateAllocModel(String text, ProductWizardApplet applet,
			boolean isPayout, PlanTO plan) {

		super(text);
		init(applet);
		_isPayoutContext = isPayout;
		this.plan = plan;
		//_userPlan = userPlan;
	}

	/**
	 * Constructor ActionUpdateAllocModel
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionUpdateAllocModel(String text, Icon icon,
	        ProductWizardApplet applet) {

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

		Dimension d = _applet.getSize();
		Double dw = new Double(0.9 * d.getWidth());
		Double dh = new Double(0.9 * d.getHeight());
		Dimension id = new Dimension(dw.intValue(), dh.intValue());

		// WMABASEIXI-2220 - select frame
		try {
			iframe = new UAMInternalFrame("UAM", true, true, true, true, id,
					_applet, _isPayoutContext, plan);
			iframe.setVisible(true);
			_applet.getDesktopPane().add(iframe, new Integer(2));
			_applet.getDesktopPane().moveToFront(iframe);
			iframe.setSelected(true);
		} catch (Exception ex) {
			ex.printStackTrace();
			CscModalDialog.showError(ex.getMessage(), "Error Creating Wizard");
		}

	}
}
