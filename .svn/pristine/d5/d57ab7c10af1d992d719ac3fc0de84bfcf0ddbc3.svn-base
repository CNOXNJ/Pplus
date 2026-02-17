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

/* Modifications: CCCV-E814, T0120 */
// CCCV-E814 - applet frame management moved to WizListener

/**
 * Class PACInternalFrame
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
/* Modifications: ENH961 */

public class PACInternalFrame extends JInternalFrame {

	private JScrollPane ivjMainScroll = null;

	private PacPanel pp = null;

	private ProductWizardApplet pApplet = null;

	private String envSchema = null;

	private String company = null;

	private static Log _log = PWClientLogManager.getLog();
	
	/**
	 * Constructor PACInternalFrame
	 * 
	 * @param title
	 * @param resizable
	 * @param closable
	 * @param maximizable
	 * @param iconifiable
	 * @param iSize
	 * @param pApp
	 */

	public PACInternalFrame(String title, boolean resizable, boolean closable,
	        boolean maximizable, boolean iconifiable, Dimension iSize,
	        ProductWizardApplet pApp) throws Exception {

		super(title, resizable, closable, maximizable, iconifiable);
		pApplet = pApp;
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
				ivjMainScroll = getPP().getPPScroll();
				ivjMainScroll.setName("MainScroll");
			} catch (Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return ivjMainScroll;
	}

	private void initialize() throws Exception {

		try {
			envSchema = pApplet.getCurrentFrame().getEnvironmentElement()
			        .getSchema();
			company = pApplet.getActiveCompany();
			String envName = pApplet.getCurrentFrame().getEnvironmentElement()
			        .getName();

			setName("PPInternalFrame");
			setFrameIcon(ImageLoader.getFrameIcon());
			setTitle("PAC Billing Wizard [" + envName + ", " + company + "]");
			setContentPane(getMainScroll());
			Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();

			int xEF = (int) ((screen.getWidth() / 10) - 70);
			int yEF = 27;

			setBounds(xEF, yEF, (int) (screen.getWidth() / 1.1), (int) (screen
			        .getHeight() / 1.50));
			requestFocus();
			setVisible(true);
			setSelected(true);
		} catch (Throwable ivjExc) {
			handleException(ivjExc);
		}

		if (envSchema == null || company == null) {
			// WMABASEIXI-3701
			dispose();
			throw new Exception(ProductWizardApplet.ACTIVE_COMPANY_ERROR);
		}

		WizardController wc = new WizardController(pApplet);
		String data = wc.getData(getEnvSchema(), getActiveCompany(), "T016X");

		String err = pp.parseData(data);

		if (!err.equals("SUCCESS")) {
			CscModalDialog.showInfo(err, "PAC Billing Wizard");
		}
		
		// T0120
		if ( pp.getCompanyCodes().size() == 0 ) {
			dispose();
			throw new Exception(ProductWizardApplet.UPDATE_COMPANY_ERROR);
		}
	}

	/**
	 * Method getPP
	 * 
	 * @return
	 */

	public PacPanel getPP() {

		if (pp == null) {
			try {
				pp = new PacPanel(pApplet, this);
			} catch (Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return pp;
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

	private void handleException(Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}
}
