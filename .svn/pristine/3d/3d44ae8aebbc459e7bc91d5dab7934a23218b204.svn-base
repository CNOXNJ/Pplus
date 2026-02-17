/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards;

import java.awt.Dimension;
import java.awt.Toolkit;

import javax.swing.JInternalFrame;
import javax.swing.JScrollPane;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.ImageLoader;

/**
 * Class ASUInternalFrame
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
/* Modifications: ENH961, CCCV-E814 */
// CCCV-E814 - applet frame management moved to WizListener

public class ASUInternalFrame extends JInternalFrame {

	private JScrollPane ivjMainScroll = null;

	private AnnualStatementUpdate asuWizard = null;

	private ProductWizardApplet pApplet = null;

	private String envSchema = null;

	private String company = null;

	private static Log _log = PWClientLogManager.getLog();
	
	/**
	 * Constructor ASUInternalFrame
	 * 
	 * @param title
	 * @param resizable
	 * @param closable
	 * @param maximizable
	 * @param iconifiable
	 * @param iSize
	 * @param papp
	 * @param lg
	 */

	public ASUInternalFrame(String title, boolean resizable, boolean closable,
	        boolean maximizable, boolean iconifiable, Dimension iSize,
	        ProductWizardApplet papp) throws Exception {

		super(title, resizable, closable, maximizable, iconifiable);
		pApplet = papp;
		addInternalFrameListener(new WizListener(this));
		initialize();
	}

	private JScrollPane getMainScroll() {

		if (ivjMainScroll == null) {
			try {
				ivjMainScroll = getASU().get_asuScroll();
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
			envSchema = pApplet.getCurrentFrame().getEnvironmentElement()
			        .getSchema();
			company = pApplet.getActiveCompany();
			String envName = pApplet.getCurrentFrame().getEnvironmentElement()
			        .getName();

			setName("ASUInternalFrame");
			setFrameIcon(ImageLoader.getFrameIcon());
			setTitle("Annual Statement Interest Rates Update [" + envName + ", "
			        + company + "]");
			setContentPane(getMainScroll());
			Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();

			int xEF = (int) ((screen.getWidth() / 5 - 70));
			int yEF = 27;

			setBounds(xEF, yEF, (int) (screen.getWidth() / 1.4), (int) (screen
			        .getHeight() / 1.50));
			requestFocus();
			setVisible(true);
			setSelected(true);
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}

		if (envSchema == null || company == null) {
			// WMABASEIXI-3701
			dispose();
			throw new Exception(ProductWizardApplet.ACTIVE_COMPANY_ERROR);
		}

		WizardController wc = new WizardController(pApplet);
		String data = wc.getData(getEnvSchema(), getActiveCompany(), "T026X");

		String err = asuWizard.parseData(data);

		if (!err.equals("SUCCESS")) {
			CscModalDialog.showInfo(err, "Annual Statement Update Wizard");
		}
	}

	/**
	 * Method getASU
	 * 
	 * @return
	 */

	public AnnualStatementUpdate getASU() {

		if (asuWizard == null) {
			try {
				asuWizard = new AnnualStatementUpdate(pApplet, this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return asuWizard;
	}

	/**
	 * Method getEnvSchema
	 * 
	 * @return
	 */

	public String getEnvSchema() {
		return envSchema;
	}

	/**
	 * Method getActiveCompany
	 * 
	 * @return String company
	 */

	public String getActiveCompany() {
		return company;
	}
}
