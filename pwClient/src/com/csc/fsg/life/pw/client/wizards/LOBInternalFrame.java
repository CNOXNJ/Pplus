/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards;

import java.awt.*;
import java.util.*;

import javax.swing.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.ImageLoader;
import com.csc.fsg.life.pw.common.PolicyConstants;

/* Modifications: T0091, ENH961, CCCV-E814 ,T0120*/
// CCCV-E814 - applet frame management moved to WizListener

/**
 * Class LOBInternalFrame
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class LOBInternalFrame extends JInternalFrame {

	private JScrollPane ivjMainScroll = null;

	private LobScr1 lob1 = null;

	private LobScr2 lob2 = null;

	private StringTokenizer tokenizer = null;

	private StringTokenizer tokenizer1 = null;

	private Vector<String> _lobCodes = null;

	private ProductWizardApplet pApplet = null;

	private String envSchema = null;

	private String company = null;
	
	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor LOBInternalFrame
	 * 
	 * @param title
	 * @param resizable
	 * @param closable
	 * @param maximizable
	 * @param iconifiable
	 * @param iSize
	 * @param pApp
	 * @param lg
	 */

	public LOBInternalFrame(String title, boolean resizable, boolean closable,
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
				ivjMainScroll = getLob1().get_lob1Scroll();
				ivjMainScroll.setName("MainScroll");
			} catch (java.lang.Throwable ivjExc) {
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

			_lobCodes = new Vector<String>();

			setName("LOBInternalFrame");
			setFrameIcon(ImageLoader.getFrameIcon());
			setTitle("Add New Line Of Business [" + envName + ", " + company
			        + "]");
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
		String data = wc.getData(getEnvSchema(), getActiveCompany(), "T008X");

		String err = parseData(data);

		if (!err.equals("SUCCESS")) {
			CscModalDialog.showInfo(err, "LOB Wizard");
		}
		
		if ( getLob1().getCompanyCode().getItemCount() == 0 ) {
			dispose();
			throw new Exception(ProductWizardApplet.UPDATE_COMPANY_ERROR);
		}
		
	}

	/**
	 * Method getLob1
	 * 
	 * @return
	 */

	public LobScr1 getLob1() {

		if (lob1 == null) {
			try {
				lob1 = new LobScr1(pApplet, this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return lob1;
	}

	/**
	 * Method getLob2
	 * 
	 * @return
	 */

	public LobScr2 getLob2() {

		if (lob2 == null) {
			try {
				lob2 = new LobScr2(pApplet, this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}

		}

		return lob2;
	}

	/**
	 * Method parseData
	 * 
	 * @param data
	 * @return
	 */

	public String parseData(String data) {

		try {
			tokenizer = new StringTokenizer(data, "\n");

			while (tokenizer.hasMoreTokens()) {
				String line = tokenizer.nextToken();

				if (line.equals("Error!")) {
					return data;
				} else {
					putDataIntoList(line);
				}
			}
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
		return "SUCCESS";
	}

	/**
	 * Method putDataIntoList
	 * 
	 * @param list
	 */

	public void putDataIntoList(String list) {

		try {
			tokenizer1 = new StringTokenizer(list, "\t");
			String st = tokenizer1.nextToken();

			if (st.equalsIgnoreCase("Project_Name")) {
				while (tokenizer1.hasMoreTokens()) {
					st = tokenizer1.nextToken();
					(getLob1()).getProjNameCombo().addItem(st);
				}
				(getLob1()).getProjNameCombo().setSelectedIndex(-1);
			} else if ((st).trim().equalsIgnoreCase("COMPANY_CODE")) {
				while (tokenizer1.hasMoreTokens()) {
					st = tokenizer1.nextToken();
					//if (isAuthorized(st)) {
						(getLob1()).getCompanyCode().addItem(st);
					//}
				}
			} else if (st.equalsIgnoreCase("ANNUITY_TYPE")) {
				while (tokenizer1.hasMoreTokens()) {
					st = tokenizer1.nextToken();
					(getLob1()).getAnnuityType().addItem(st);
				}
				for (int k = 0; k < (getLob1()).getAnnuityType().getItemCount(); k++) {
					if (((String) (getLob1()).getAnnuityType().getItemAt(k))
					        .trim().startsWith("*")) {
						(getLob1()).getAnnuityType().setSelectedIndex(k);
					}
				}
			} else if (st.equalsIgnoreCase("DEFERRED_IMMED_IND")) {
				JComboBox combo = (getLob1()).getAnnuityOrigin();
				while (tokenizer1.hasMoreTokens()) {
					st = tokenizer1.nextToken();
					combo.addItem(st);
				}
				for (int k = 0; k < combo.getItemCount(); k++) {
					if (((String) combo.getItemAt(k)).trim().startsWith("D")) {
						combo.setSelectedIndex(k);
					}
				}
			} else if (st.equalsIgnoreCase("QUAL_IND")) {
				while (tokenizer1.hasMoreTokens()) {
					st = tokenizer1.nextToken();
					(getLob1()).getQualIndicator().addItem(st);
				}
				for (int k = 0; k < (getLob1()).getQualIndicator()
				        .getItemCount(); k++) {
					if (((String) (getLob1()).getQualIndicator().getItemAt(k))
					        .trim().startsWith("N")) {
						(getLob1()).getQualIndicator().setSelectedIndex(k);
					}
				}

			} else if (st.equalsIgnoreCase("GROUP_INDICATOR")) {
				while (tokenizer1.hasMoreTokens()) {
					st = tokenizer1.nextToken();
					(getLob1()).getGroupIndicator().addItem(st);
				}
				for (int k = 0; k < (getLob1()).getGroupIndicator()
				        .getItemCount(); k++) {
					if (((String) (getLob1()).getGroupIndicator().getItemAt(k))
					        .trim().startsWith("I")) {
						(getLob1()).getGroupIndicator().setSelectedIndex(k);
					}
				}
			} else if (st.equalsIgnoreCase("PENSION_INDICATOR")) {
				while (tokenizer1.hasMoreTokens()) {
					st = tokenizer1.nextToken();
					(getLob1()).getPensionIndicator().addItem(st);
				}
				for (int k = 0; k < (getLob1()).getPensionIndicator()
				        .getItemCount(); k++) {
					if (((String) (getLob1()).getPensionIndicator()
					        .getItemAt(k)).trim().startsWith("N")) {
						(getLob1()).getPensionIndicator().setSelectedIndex(k);
					}
				}
			} else if (st.equalsIgnoreCase("LOB_CODE")) {
				while (tokenizer1.hasMoreTokens()) {
					st = tokenizer1.nextToken();
					_lobCodes.addElement(st);
				}
			} else if (st.equalsIgnoreCase("HELP")) {
				while (tokenizer1.hasMoreTokens()) {
					st = tokenizer1.nextToken();
					lob1.setURL(st);
				}
			}
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	/**
	 * Method getLobCodes
	 * 
	 * @return
	 */

	public Vector<String> getLobCodes() {
		return _lobCodes;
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

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

//	private boolean isAuthorized(String compName) {
//
//		int index = compName.indexOf("-");
//
//		if (index != -1) {
//			compName = compName.substring(0, index);
//		}
//
//		if (pApplet.getUser().isPermitted(envSchema, compName.trim(), "008",
//		        PolicyConstants.UPDATE))
//			return true;
//
//		return false;
//
//		// int auth = pApplet.getUser().getAuthority(envSchema, compName.trim(),
//		// "008");
//		//		
//		// if ((auth == 0) || (auth == 1)) {
//		// return false;
//		// }
//		// return true;
//	}
}
