/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.unreg;

import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JInternalFrame;
import javax.swing.JScrollPane;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.ImageLoader;
import com.csc.fsg.life.pw.client.wizards.WizListener;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;

/* Modifications: ENH992, CCCV-E814 */
// ENH992 - added class
// CCCV-E814 - applet frame management moved to WizListener

/**
 * Class UnregInternalFrame: Frame for Unregistered Orphans Wizard
 */

public class UnregInternalFrame extends JInternalFrame {

	private JScrollPane ivjMainScroll = null;

	private UnregMainPage mainPage = null;

	private ProductWizardApplet pApplet = null;

	private String envSchema = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor UnregInternalFrame
	 * 
	 * @param title
	 * @param resizable
	 * @param closable
	 * @param maximizable
	 * @param iconifiable
	 * @param iSize
	 * @param papp
	 * @param isPayout
	 * @param userPlan
	 */

	public UnregInternalFrame(String title, boolean resizable, boolean closable,
	        boolean maximizable, boolean iconifiable,
			ProductWizardApplet papp) throws Exception {

		super(title, resizable, closable, maximizable, iconifiable);
		pApplet = papp;
		addInternalFrameListener(new WizListener(this));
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
				ivjMainScroll = getMainPage().getScroll();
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

			// pull info from current frame
			envSchema = pApplet.getCurrentFrame().getEnvironmentElement()
			        .getSchema();
			envName = pApplet.getCurrentFrame().getEnvironmentElement()
			        .getName();

			setName("UnregInternalFrame");
			setFrameIcon(ImageLoader.getFrameIcon());
			setTitle("Unregistered Orphan Subsets Wizard [" +envName+" ]");
			setContentPane(getMainScroll());

			Dimension rootSize = pApplet.getSize();
			int width = 790;
			int height = 400;
			int xEF = (int) ( (rootSize.width - width) / 2 );
			//int yEF = (int) ( (rootSize.height - height) / 2 );
			int yEF = ProductWizardApplet.DEFAULT_FRAME_Y;
			setBounds(xEF, yEF, width, height);

			requestFocus();
			setVisible(true);
			setSelected(true);

		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}

		if (envSchema == null) {
			throw new Exception("missing environment or company.");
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
	 * Method getFirst
	 * 
	 * @return
	 */

	public UnregMainPage getMainPage() {

		if (mainPage == null) {
			try {
				mainPage = new UnregMainPage(pApplet, this,
						pApplet.getCurrentFrame().getEnvironmentElement().getSchema());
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
