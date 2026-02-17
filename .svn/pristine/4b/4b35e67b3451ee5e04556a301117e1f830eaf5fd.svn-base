/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.uaf;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.Rectangle;

import javax.swing.JInternalFrame;
import javax.swing.JScrollPane;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.ImageLoader;
import com.csc.fsg.life.pw.client.wizards.WizListener;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;

/* Modifications: T0103, ENH961, CCCV-E814 */
// CCCV-E814 - applet frame management moved to WizListener

/**
 * Class UAFInternalFrame: Frame for Update Allocation Model Wizard
 */

public class UAFInternalFrame extends JInternalFrame {

	private JScrollPane ivjMainScroll = null;

	private UAFMainPage mainPage = null;

	private ProductWizardApplet pApplet = null;

	private String envSchema = null;

	//private String company = null;

	private boolean _isPayout = false;
	// refactor plan key.
	PlanTO plan = null;
	//PlanObject _userPlan = null; 

	private static Log _log = PWClientLogManager.getLog();
	
	/**
	 * Constructor UAFInternalFrame
	 * 
	 * @param title
	 * @param resizable
	 * @param closable
	 * @param maximizable
	 * @param iconifiable
	 * @param iSize
	 * @param papp
	 * @param isPayout
	 */

	public UAFInternalFrame(String title, boolean resizable, boolean closable,
	        boolean maximizable, boolean iconifiable, Dimension iSize,
			ProductWizardApplet papp, boolean isPayout,
			PlanTO plan) throws Exception {

		super(title, resizable, closable, maximizable, iconifiable);
		pApplet = papp;
		// remember args for constructing main page
		_isPayout = isPayout;
		addInternalFrameListener(new WizListener(this));
		this.plan = plan;
		//_userPlan = userPlan;
		initialize();
	}

	/**
	 * Method getMainScroll
	 * 
	 * @return
	 */

	public JScrollPane getMainScroll() {

		if (ivjMainScroll == null) {
			try {
				ivjMainScroll = getMainPage().getUafScroll();
				ivjMainScroll.setName("MainScroll");
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return ivjMainScroll;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() throws Exception {

		try {
			String envName;

			if (pApplet.getCurrentFrame() == null) {
				envSchema = "DB2G.VCSTST26";
				//company = pApplet.getActiveCompany();
				envName = "Integration";
				_log.debug("CurrentFrame is null, defaulting to " + envSchema
				        + "-" + envName );
			} else {
				// pull info from current frame
				envSchema = pApplet.getCurrentFrame().getEnvironmentElement()
				        .getSchema();
				//company = pApplet.getActiveCompany();
				envName = pApplet.getCurrentFrame().getEnvironmentElement()
				        .getName();
			}

			setName("UAFInternalFrame");
			setFrameIcon(ImageLoader.getFrameIcon());
			setTitle("Update Available Funds (" + envName + ")");
			setContentPane(getMainScroll());

			// Center the wizard at preferred size
			pack();
			Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
			int xCenter = (int) (screen.getWidth() / 2);
			Rectangle bounds = getBounds();
			setBounds(xCenter - (int) (bounds.getWidth() / 2), 20, (int) bounds
			        .getWidth(), (int) bounds.getHeight());

			setVisible(true);
			setSelected(true);
			requestFocus();

		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}

		if (envSchema == null ) {
			throw new Exception("missing environment.");
		}

		String err = mainPage.getInitialData();

		err = err.trim();
		if (!err.equals("SUCCESS")) {
			CscModalDialog.showError(err, "Initialize Error");
		}
		
		if ( mainPage.getCompanyCombo().getItemCount() < 2 ) {
			dispose();
			throw new Exception(ProductWizardApplet.UPDATE_COMPANY_ERROR);
		}

	}

	/**
	 * Method getMainPage
	 * 
	 * @return
	 */

	public UAFMainPage getMainPage() {

		if (mainPage == null) {
			try {
				mainPage = new UAFMainPage(pApplet, this, _isPayout, plan);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return mainPage;
	}

	/**
	 * Method getEnvSchema
	 * 
	 * @return
	 */

	public String getEnvSchema() {
		return envSchema;
	}
}
