/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.util.TreeMap;
import java.util.Vector;

import javax.swing.JInternalFrame;
import javax.swing.JScrollPane;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.ImageLoader;

/* Modifications: T0091, ENH961, WMABASEIXI-3501, CCCV-E814, T0120 */
// CCCV-E814 - applet frame management moved to WizListener

/**
 * Class FundInternalFrame
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FundInternalFrame extends JInternalFrame {

	public static final String FUND_TABLE = "FUND";

	public static final String FAV_TABLE = "FAV";

	private JScrollPane ivjMainScroll = null;

	private FundMainPage mainPage = null;

	private FundAddlTblUpdtPage infoPage = null;

	private FundFAVPage favPage = null;

	private ProductWizardApplet pApplet = null;

	private String envSchema = null;

	private String company = null;

	private TreeMap<String, String> favCodes;

	private TreeMap<String, String> favCalcIndicators;
	private TreeMap<String, String> favUseIndicators;

	private Vector<String> favFactors;

	private static Log _log = PWClientLogManager.getLog();
	
	/**
	 * Constructor FundInternalFrame
	 * 
	 * @param title
	 * @param resizable
	 * @param closable
	 * @param maximizable
	 * @param iconifiable
	 * @param iSize
	 * @param papp
	 */

	public FundInternalFrame(String title, boolean resizable, boolean closable,
	        boolean maximizable, boolean iconifiable, Dimension iSize,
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
				ivjMainScroll = getMainPage().getFundScroll();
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
				company = pApplet.getActiveCompany();
				envName = "Integration";
				_log.debug("CurrentFrame is null, defaulting to " + envSchema
				        + "-" + envName + "-" + company);
			} else {
				envSchema = pApplet.getCurrentFrame().getEnvironmentElement()
				        .getSchema();
				company = pApplet.getActiveCompany();
				envName = pApplet.getCurrentFrame().getEnvironmentElement()
				        .getName();
			}

			setName("FundInternalFrame");
			setFrameIcon(ImageLoader.getFrameIcon());
			setTitle("Add New Fund [" + envName + ", " + company + "]");
			setContentPane(getMainScroll());
			Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();

			// WMABASEIXI-3501 - set specific height / width
			int width = 790;
			int height = 515;
			int xEF = (int) ( (screen.getWidth() - width) / 2 );
			int yEF = 5;

			//setBounds(xEF, yEF, (int) (screen.getWidth() / 1.3), (int) (screen
			//        .getHeight() / 1.50));
			setBounds(xEF, yEF, width, height);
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
		String data = wc.getData(getEnvSchema(), getActiveCompany(), "T009X");

		String err = mainPage.parseData(data);

		err = err.trim();
		if (!err.equals("SUCCESS")) {
			CscModalDialog.showInfo(err, "Add New Fund Wizard");
		}
		
		// T0120
		if ( mainPage.getCompanyCodes().size() == 0 ) {
			dispose();
			throw new Exception(ProductWizardApplet.UPDATE_COMPANY_ERROR);
		}

	}

	/**
	 * Method getFirst
	 * 
	 * @return
	 */

	public FundMainPage getMainPage() {

		if (mainPage == null) {
			try {
				mainPage = new FundMainPage(pApplet, this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return mainPage;
	}

	/**
	 * Method getTblUpdatePage returns the Additional Table Updates page of the
	 * wizard
	 * 
	 * @return JPanel infoPage
	 */

	public FundAddlTblUpdtPage getTblUpdatePage() {

		if (infoPage == null) {
			try {
				infoPage = new FundAddlTblUpdtPage(pApplet, this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}

		}
		return infoPage;
	}

	/**
	 * Method getFAVCodePage returns the FAV Code page of the wizard
	 * 
	 * @return JPanel favPage
	 */

	public FundFAVPage getFAVPage() {

		if (favPage == null) {
			try {
				favPage = new FundFAVPage(pApplet, this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return favPage;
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

	/**
	 * Returns the favCalcIndicators.
	 * 
	 * @return TreeMap
	 */
	public TreeMap<String, String> getFavCalcIndicators() {
		if (favCalcIndicators == null) {
			favCalcIndicators = new TreeMap<String, String>();
			favCalcIndicators.put("Y", "Yes");
			favCalcIndicators.put("N", "No");
			favCalcIndicators.put(" ", "default");
		}
		return favCalcIndicators;
	}

	
	/**
	 * Returns the favCalcIndicators.
	 * 
	 * @return TreeMap
	 */
	public TreeMap<String, String> getFavUseIndicators() {
		if (favUseIndicators == null) {
			favUseIndicators = new TreeMap<String, String>();
			favUseIndicators.put("Y", "Yes");
			favUseIndicators.put("N", "No");
			favUseIndicators.put(" ", "default");
		}
		return favUseIndicators;
	}
	/**
	 * Returns the favCodes.
	 * 
	 * @return TreeMap
	 */
	public TreeMap<String, String> getFavCodes() {
		if (favCodes == null) {
			favCodes = new TreeMap<String, String>();
			favCodes.put("A", "FAV Code A");
			favCodes.put("B", "FAV Code B");
			favCodes.put("C", "FAV Code C");
			favCodes.put("D", "FAV Code D");
			favCodes.put("E", "FAV Code E");
			favCodes.put("F", "FAV Code F");
		}
		return favCodes;
	}

	/**
	 * Returns the favFactors.
	 * 
	 * @return TreeMap
	 */
	public Vector<String> getFavFactors() {
		return favFactors;
	}

	/**
	 * Sets the favCalcIndicators.
	 * 
	 * @param favCalcIndicators
	 *            The favCalcIndicators to set
	 */
	public void setFavCalcIndicators(TreeMap<String, String> favCalcIndicators) {
		this.favCalcIndicators = favCalcIndicators;
	}

	/**
	 * Sets the favUseIndicators.
	 * 
	 * @param favUseIndicators
	 *            The favCalcIndicators to set
	 */
	public void setFavUseIndicators(TreeMap<String, String> favUseIndicators) {
		this.favUseIndicators = favUseIndicators;
	}

	/**
	 * Sets the favCodes.
	 * 
	 * @param favCodes
	 *            The favCodes to set
	 */
	public void setFavCodes(TreeMap<String, String> favCodes) {
		this.favCodes = favCodes;
	}

	/**
	 * Sets the favFactors.
	 * 
	 * @param favFactors
	 *            The favFactors to set
	 */
	public void setFavFactors(Vector<String> favFactors) {
		this.favFactors = favFactors;
	}
}
