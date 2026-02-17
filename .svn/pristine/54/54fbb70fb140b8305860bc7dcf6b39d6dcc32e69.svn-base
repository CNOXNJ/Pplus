/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards;

import java.awt.*;
import java.util.StringTokenizer;

import javax.swing.*;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.ImageLoader;
import com.csc.fsg.life.pw.common.PolicyConstants;

/* Modifications: CCCV-E814 ,T0120*/
// CCCV-E814 - applet frame management moved to WizListener

/**
 * Class IntRateInternalFrame
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class IntRateInternalFrame extends JInternalFrame {

	private JScrollPane ivjMainScroll = null;

	private IntRateUpdate irWizard = null;

	private StringTokenizer tokenizer = null;

	private StringTokenizer tokenizer1 = null;

	private ProductWizardApplet pApplet = null;

	private String envSchema = null;

	private String company = null;

	boolean verbos = true;
	
	/**
	 * Constructor IntRateInternalFrame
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

	public IntRateInternalFrame(String title, boolean resizable,
	        boolean closable, boolean maximizable, boolean iconifiable,
	        Dimension iSize, ProductWizardApplet papp) throws Exception {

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
				ivjMainScroll = getIR().get_intRateScroll();
				ivjMainScroll.setName("MainScroll");
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return ivjMainScroll;
	}

	private void handleException(java.lang.Throwable exception) {
	}

	private void initialize() throws Exception {

		try {
			envSchema = pApplet.getCurrentFrame().getEnvironmentElement()
			        .getSchema();
			company = pApplet.getActiveCompany();
			String envName = pApplet.getCurrentFrame().getEnvironmentElement()
			        .getName();

			setName("IntRateInternalFrame");
			setTitle("Interest Rates Update [" + envName + ", " + company + "]");
			setFrameIcon(ImageLoader.getFrameIcon());
			setTitle("Interest Rate Update");
			setContentPane(getMainScroll());
			Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();

			int xEF = (int) ((screen.getWidth() / 5 - 70));
			int yEF = 27;

			setBounds(xEF, yEF, (int) (screen.getWidth() / 1.30), (int) (screen
			        .getHeight() / 1.60));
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

		(getIR()).isReset = true;

		WizardController wc = new WizardController(pApplet);
		String data = wc.getData(getEnvSchema(), getActiveCompany(), "T025X");

		parseData(data);

		(getIR()).isReset = false;
		(getIR()).getOuterScroll().getViewport().setViewPosition(
		        new Point(0, 0));
		// ((IntRateUpdate)getIR()).getscoMainScroll().getViewport().updateUI());
	}

	/**
	 * Method getIR
	 * 
	 * @return
	 */

	public IntRateUpdate getIR() {

		if (irWizard == null) {
			try {
				irWizard = new IntRateUpdate(pApplet, this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return irWizard;
	}

	/**
	 * Method parseData
	 * 
	 * @param data
	 */

	public void parseData(String data) {

		try {
			tokenizer = new StringTokenizer(data, "\n");

			while (tokenizer.hasMoreTokens()) {
				String line = tokenizer.nextToken();

				putDataIntoList(line);
			}
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	/**
	 * Method putDataIntoList
	 * 
	 * @param list
	 */

	public void putDataIntoList(String list) {

		try {
			tokenizer1 = new StringTokenizer(list, "\t");
			JComboBox cmb = null;
			int i = 1;
			boolean isCompany = false;

			while (tokenizer1.hasMoreTokens()) {
				String st = tokenizer1.nextToken();

				int tilde = st.indexOf("~");

				if (tilde != -1) {
					st = st.substring(0, tilde) + "---"
					        + st.substring(tilde + 1);
				}

				if (i == 1) {
					if ((st).trim().equalsIgnoreCase("COMPANY_CODE")) {
						cmb = (getIR()).getchoPlanCrt1();
						if (cmb != null) {
							cmb.removeAllItems();
							cmb.addItem("Select Company");
							isCompany = true;
						} else {
							isCompany = false;
							throw new Exception("No COMPANY_CODE from Server");
						}
					}
					if ((st).trim().equalsIgnoreCase("HelpURL")) {
						isCompany = false;
						String[][] helpIndex;
						int cnt = tokenizer1.countTokens();
						int arr = (cnt / 2);

						helpIndex = new String[arr][2];
						for (int l = 0; l < arr; l++) {
							int m = 0;
							String lblName = tokenizer1.nextToken();
							String lblURL = tokenizer1.nextToken();

							helpIndex[l][m] = lblName;
							helpIndex[l][++m] = lblURL;
						} // for
						(getIR()).setHelpURLArray(helpIndex);
						return;
					} // if
					i++;
				} else if (isCompany) {
				//	if (isAuthorized(st)) {
						cmb.addItem(st);
				//	}
					i++;
				} else {
					cmb.addItem(st);
					i++;
				}
			}

		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

//	private boolean isAuthorized(String compName) {
//
//		int index = compName.indexOf("-");
//
//		if (index != -1) {
//			compName = compName.substring(0, index);
//		}
//
//		if (pApplet.getUser().isPermitted(envSchema, compName.trim(),
//		        PolicyConstants.UPDATE))
//			return true;
//
//		return false;
//		// int auth = pApplet.getUser().getAuthority(envSchema,
//		// compName.trim());
//		//		
//		// if ((auth == 0) || (auth == 1)) {
//		// return false;
//		// }
//		// return true;
//	}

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
	 * Method print
	 * 
	 * @param str
	 */

	public void print(String str) {
	}

	/**
	 * Method println
	 * 
	 * @param str
	 */

	public void println(String str) {
	}
}
