/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Date;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.JComponentUtil;
import com.csc.fsg.life.pw.client.util.PlanClientDO;
import com.toedter.calendar.JDateChooser;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: T0103, T0091, ENH961 */

/**
 * Class SummaryFilter
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class SummaryFilterGUI {

	public static final String DISPLAY_DATE_FORMAT = "yyyy-MM-dd";

	protected JScrollPane _scrollPane;

	// refactor plan key.
	protected PlanClientDO planClientData = new PlanClientDO();
	/*
	protected JComboBox _environments;

	protected JComboBox _companies;

	protected JComboBox _products;

	protected JComboBox _plans;

	protected JComboBox _lobs;

	protected JComboBox _states;

	protected JComboBox _effDates;
	*/

	protected JDateChooser _asOfDateChooser = null;

	protected JButton _openButton;

	protected ProductWizardApplet _parent;

	protected JPanel _summaryPanel;

	protected JPanel _optionsPanel;

	protected JCheckBox alltheaboveCbox = null;

	protected JCheckBox chargesCbox = null;

	protected JCheckBox costofinsCbox = null;

	protected JCheckBox deathbenCbox = null;

	protected JCheckBox geninfoCbox = null;

	protected JCheckBox guarcashvalueCbox = null;

	protected JCheckBox guidelineCbox = null;

	protected JCheckBox lapseNFOCbox = null;

	protected JCheckBox loaninfoCbox = null;

	protected JCheckBox modepremCbox = null;

	protected JCheckBox payloadCbox = null;

	protected JCheckBox targetinfoCbox = null;
		
	protected JCheckBox saveCBox = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor SummaryFilter
	 * 
	 * @param parent
	 * @throws IOException
	 */

	public SummaryFilterGUI(ProductWizardApplet parent) {
		super();
		_parent = parent;
		initialize();
	}

	protected javax.swing.JCheckBox getchargesCbox() {

		if (chargesCbox == null) {
			try {
				chargesCbox = new JCheckBox("Charges And Fees");
				chargesCbox.setName("chargesCbox");
				chargesCbox.setEnabled(false);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return chargesCbox;
	}

	/**
	 * Return the costofinsCbox property value.
	 * 
	 * @return javax.swing.JCheckBox
	 */

	protected javax.swing.JCheckBox getcostofinsCbox() {

		if (costofinsCbox == null) {
			try {
				costofinsCbox = new JCheckBox("Cost Of Insurance");
				costofinsCbox.setName("costofinsCbox");
				costofinsCbox.setEnabled(false);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return costofinsCbox;
	}

	/**
	 * Return the deathbenCbox property value.
	 * 
	 * @return javax.swing.JCheckBox
	 */

	protected javax.swing.JCheckBox getdeathbenCbox() {

		if (deathbenCbox == null) {
			try {
				deathbenCbox = new JCheckBox("Death Benefits");
				deathbenCbox.setName("deathbenCbox");
				deathbenCbox.setEnabled(false);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return deathbenCbox;
	}

	/**
	 * Return the JCheckBox1 property value.
	 * 
	 * @return javax.swing.JCheckBox
	 */

	protected javax.swing.JCheckBox getgeninfoCbox() {

		if (geninfoCbox == null) {
			try {
				geninfoCbox = new JCheckBox("General Policy Information");
				geninfoCbox.setName("geninfoCbox");
				geninfoCbox.setEnabled(false);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return geninfoCbox;
	}

	/**
	 * Return the guarcashvalueCbox property value.
	 * 
	 * @return javax.swing.JCheckBox
	 */

	protected javax.swing.JCheckBox getguarcashvalueCbox() {

		if (guarcashvalueCbox == null) {
			try {
				guarcashvalueCbox = new JCheckBox("Guaranteed Cash Values");
				guarcashvalueCbox.setName("guarcashvalueCbox");
				guarcashvalueCbox.setEnabled(false);
			} catch (java.lang.Throwable Exc) {

				handleException(Exc);
			}
		}
		return guarcashvalueCbox;
	}

	/**
	 * Return the guidelineCbox property value.
	 * 
	 * @return javax.swing.JCheckBox
	 */

	protected javax.swing.JCheckBox getguidelineCbox() {

		if (guidelineCbox == null) {
			try {
				guidelineCbox = new JCheckBox("Guideline Provisions");
				guidelineCbox.setName("guidelineCbox");
				guidelineCbox.setEnabled(false);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return guidelineCbox;
	}

	protected javax.swing.JCheckBox getlapseNFOCbox() {

		if (lapseNFOCbox == null) {
			try {
				lapseNFOCbox = new JCheckBox("Lapse/NFO Options");
				lapseNFOCbox.setName("lapseNFOCbox");
				lapseNFOCbox.setEnabled(false);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return lapseNFOCbox;
	}

	/**
	 * Return the loaninfoCbox property value.
	 * 
	 * @return javax.swing.JCheckBox
	 */

	protected javax.swing.JCheckBox getloaninfoCbox() {

		if (loaninfoCbox == null) {
			try {
				loaninfoCbox = new JCheckBox("Loan Information");
				loaninfoCbox.setName("loaninfoCbox");
				loaninfoCbox.setEnabled(false);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return loaninfoCbox;
	}

	/**
	 * Return the modepremCbox property value.
	 * 
	 * @return javax.swing.JCheckBox
	 */

	protected javax.swing.JCheckBox getmodepremCbox() {

		if (modepremCbox == null) {
			try {
				modepremCbox = new JCheckBox("Mode Premiums");
				modepremCbox.setName("modepremCbox");
				modepremCbox.setEnabled(false);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return modepremCbox;
	}

	/**
	 * Return the payloadCbox property value.
	 * 
	 * @return javax.swing.JCheckBox
	 */

	protected javax.swing.JCheckBox getpayloadCbox() {

		if (payloadCbox == null) {
			try {
				payloadCbox = new JCheckBox("Payment Loads");
				payloadCbox.setName("payloadCbox");
				payloadCbox.setEnabled(false);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return payloadCbox;
	}

	/**
	 * Return the targetinfoCbox property value.
	 * 
	 * @return javax.swing.JCheckBox
	 */

	protected javax.swing.JCheckBox gettargetinfoCbox() {

		if (targetinfoCbox == null) {
			try {
				targetinfoCbox = new JCheckBox("Target Information");
				targetinfoCbox.setName("targetinfoCbox");
				targetinfoCbox.setEnabled(false);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return targetinfoCbox;
	}

	protected javax.swing.JCheckBox getalltheaboveCbox() {
		if (alltheaboveCbox == null) {
			try {
				alltheaboveCbox = new JCheckBox("All Of The Above");
				alltheaboveCbox.setName("alltheaboveCbox");
				alltheaboveCbox.setEnabled(false);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return alltheaboveCbox;
	}

	// refactor plan key.
	/*
	protected JComboBox get_companies() {
		if (_companies == null) {
			try {
				_companies = new JComboBox();
				_companies.setName("_companies");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _companies;
	}

	protected JComboBox get_effDates() {

		if (_effDates == null) {
			try {
				_effDates = new JComboBox();
				_effDates.setName("_effDates");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _effDates;
	}

	public JComboBox get_environments() {
		if (_environments == null) {
			try {
				_environments = new JComboBox();
				_environments.setName("_environments");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _environments;
	}

	protected JComboBox get_lobs() {
		if (_lobs == null) {
			try {
				_lobs = new JComboBox();
				_lobs.setName("_lobs");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _lobs;
	}
	*/

	protected JButton get_openButton() {
		if (_openButton == null) {
			try {
				_openButton = new JButton("Go");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}

		return _openButton;
	}

	// refactor plan key.
	/*
	protected JComboBox get_plans() {

		if (_plans == null) {
			try {
				_plans = new JComboBox();
				_plans.setName("_plans");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _plans;
	}

	protected JComboBox get_products() {

		if (_products == null) {
			try {
				_products = new JComboBox();
				_products.setName("_products");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _products;
	}

	protected JComboBox get_states() {

		if (_states == null) {
			try {
				_states = new JComboBox();
				_states.setName("_states");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _states;
	}
	*/

	public JDateChooser get_asOfDateChooser() {
		if (_asOfDateChooser == null) {
			try {
				_asOfDateChooser = new JDateChooser(new Date(),DISPLAY_DATE_FORMAT);
				JComponentUtil.setEnabled(_asOfDateChooser, false);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _asOfDateChooser;
	}

	public String getAsOfDate() {
		Date dt = get_asOfDateChooser().getDate();
		SimpleDateFormat dbFmt = new SimpleDateFormat(Constants.DB_DATE_FORMAT);
		return dbFmt.format(dt);
	}

	protected Map<String, Object> initSummaryMap() {
		// refactor plan key.
		Map<String, Object> compMap = planClientData.toHashMap("Combo");
		compMap.put("asOfDate", get_asOfDateChooser());
		compMap.put("saveCBox", get_saveCheckBox());
		compMap.put("goButton", get_openButton());
		return compMap;
		/*
		Map compMap = new HashMap();

		compMap.put("envCombo", get_environments());
		compMap.put("compCombo", get_companies());
		compMap.put("prodCombo", get_products());
		compMap.put("planCombo", get_plans());
		compMap.put("issStCombo", get_states());
		compMap.put("lobCombo", get_lobs());
		compMap.put("effDateCombo", get_effDates());
		compMap.put("asOfDate", get_asOfDateChooser());
		compMap.put("goButton", get_openButton());

		return compMap;
		*/
	}
	
	protected JCheckBox get_saveCheckBox() {
		if (saveCBox == null) {
			try {
				saveCBox = new JCheckBox("Remember my selections", true);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return saveCBox;
	}

	protected Map<String, Object> initOptionsMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("genInfoCBox", getgeninfoCbox());
		compMap.put("coiCBox", getcostofinsCbox());
		compMap.put("candfCBox", getchargesCbox());
		compMap.put("modePreCBox", getmodepremCbox());
		compMap.put("paymentLoadCBox", getpayloadCbox());
		compMap.put("targetCBox", gettargetinfoCbox());
		compMap.put("loanInfoCBox", getloaninfoCbox());
		compMap.put("deathBenCBox", getdeathbenCbox());
		compMap.put("guidelineCBox", getguidelineCbox());
		compMap.put("lapseNFOCBox", getlapseNFOCbox());
		compMap.put("guarCashValCBox", getguarcashvalueCbox());
		compMap.put("allOfAboveCBox", getalltheaboveCbox());

		return compMap;
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("summaryPanel", get_summaryPanel());
		compMap.put("optionsPanel", get_optionsPanel());

		return compMap;
	}

	protected void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	protected void initialize() {
		getScrollPane();
	}

	protected JScrollPane getScrollPane() {
		if (_scrollPane == null)
			_scrollPane = PanelBuilderFactory.createScrollablePanel(getClass()
			        .getResource("SummaryFilterGUI.pls.txt"), initMap());

		return _scrollPane;
	}

	public JPanel get_optionsPanel() {

		if (_optionsPanel == null) {
			_optionsPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("SummaryFilterGUI_Options.pls.txt"),
			        initOptionsMap());
		}
		return _optionsPanel;
	}

	public JPanel get_summaryPanel() {

		if (_summaryPanel == null) {
			_summaryPanel = PanelBuilderFactory.createPanelWithEmptyBorder(
			        getClass().getResource("SummaryFilterGUI_Summary.pls.txt"),
			        initSummaryMap());
		}
		return _summaryPanel;
	}

} // end of class

