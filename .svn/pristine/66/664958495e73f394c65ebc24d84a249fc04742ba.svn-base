/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextPane;
import javax.swing.ListModel;
import javax.swing.SwingUtilities;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.DateValidationUpd;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;
import com.csc.fsg.life.pw.client.util.ListChooser;

/* Modifications: T0091, ENH961, CCCV-E814, WMABASEIXI-3860, WMABASEIXI-4569 */
// CCCV-E814 - use dispose to close frame

/**
 * Class ResIntRate
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ResIntRate {

	private JScrollPane _resIntRateScroll = null;

	private JPanel _resIntRatePanel = null;

	private JScrollPane _resIntRateMainScroll = null;

	private JPanel _resIntRateMainPanel = null;

	private HyperLinkLabel _resIntRatelblProcessingCompany = null;

	private JComboBox _resIntRatechoCompanyCode = null;

	private HyperLinkLabel _resIntRatelblProducts = null;

	private JComboBox _resIntRatechoProductCode = null;

	private ListChooser _resIntRatepnlPlanCrt = null;

	private JButton _resIntRatebtnViewFunds = null;

	private ListChooser _resIntRatepnlFundCrt = null;

	private HyperLinkLabel _resIntRatetpnStart112 = null;

	private JComboBox _resIntRatechoYear = null;

	private JButton _resIntRatebtnReset = null;

	private JButton _resIntRatebtnCancel = null;

	private JButton _resIntRatebtnFinish = null;

	private String ErrorField = " Company Code ";

	private ResIntRateInternalFrame inter = null;

	private ProductWizardApplet pApplet = null;

	private String[][] HelpURLArray;

	private static Log _log = PWClientLogManager.getLog();

	/** Flag to check if reset button is pressed */
	public boolean isReset = true;

	/** If Application uses static server data streams mode set it to true */
	private boolean StaticServerDataStream = false;

	/** To put data in Year Combobox this class is used */
	DateValidationUpd dv;

	private JTextPane _resIntRateTopTextPane;

	private JTextPane _resIntRatePlanTextPane;

	private JTextPane _resIntRateFundTextPane;

	private JTextPane _resIntRateYearTextPane;

	/**
	 * Class choItemHandler
	 *
	 * @author CSC-FSG,E.Hartford
	 * @version PW 2.0 , 09-24-2002
	 */

	class choItemHandler implements ItemListener {

		/**
		 * Method itemStateChanged
		 *
		 * @param ie
		 */

		public void itemStateChanged(ItemEvent ie) {

			JComboBox choTemp = (JComboBox) ie.getSource();

			if (!isReset) {

				if (choTemp.getName().equals("choCompanyCode")
				        && (_resIntRatechoCompanyCode.getSelectedIndex() >= 0)) {
					if (ie.getStateChange() == ItemEvent.SELECTED) {

						String params = "COMPANY_CODE\t"
						        + (((String) _resIntRatechoCompanyCode
						                .getSelectedItem()).trim().substring(0,
						                3));

						if (!StaticServerDataStream ) {
							if(_resIntRatechoCompanyCode.getSelectedIndex() > 0){
								isReset = true;

								ErrorField = " Product Code ";

								getData("Products", params);

								isReset = false;								
							}else{
								resetAll();							}
						}
					}
				} else if (choTemp.getName().equalsIgnoreCase("choProductCode")
				        && (_resIntRatechoProductCode.getSelectedIndex() >= 0)) {
					if (ie.getStateChange() == ItemEvent.SELECTED) {

						String params = "COMPANY_CODE\t"
						        + (((String) _resIntRatechoCompanyCode
						                .getSelectedItem()).trim().substring(0,
						                3));

						params += "\nPRODUCT_CODE\t"
						        + (((String) _resIntRatechoProductCode
						                .getSelectedItem()).trim().substring(0,
						                2));

						if (!StaticServerDataStream ) {
							if(_resIntRatechoProductCode.getSelectedIndex() > 0){
								ErrorField = " Plans ";

								getData("Plans", params);								
							}else{
								resetPlans();
								resetFunds();
								resetIssueYear();
							}
						}
					}
				}
			} // if
		} // m-itemStateChanged
	}

	/**
	 * Class cmdBtnHandler
	 *
	 * @author CSC-FSG,E.Hartford
	 * @version PW 2.0 , 09-24-2002
	 */
	class cmdBtnHandler implements ActionListener {

		/**
		 * Method actionPerformed
		 *
		 * @param ae
		 */

		public void actionPerformed(ActionEvent ae) {

			JButton btnTemp = (JButton) ae.getSource();

			String UserSelection = "Nothing";
			JList lstSelected = new JList();

			if (btnTemp.getText().equals("View Funds")) {

				resetFunds();

				lstSelected = _resIntRatepnlPlanCrt.getList2();
				UserSelection = "Plans\t";

				ListModel lm = lstSelected.getModel();
				int items = lm.getSize();

				if (items == 0) {
					CscModalDialog.showInfo("Plans not selected", "Reserve Interest Rates Update Wizard");
					return;
				}

				for (int i = 0; i < items; i++) {
					String tmp = (String) lm.getElementAt(i);

					if (tmp != null) {
						UserSelection += tmp.trim() + "\t";
					}
				}

				if (!StaticServerDataStream) {
					String params = "COMPANY_CODE\t"
					        + (((String) _resIntRatechoCompanyCode
					                .getSelectedItem()).trim().substring(0, 3));

					params += "\nPRODUCT_CODE\t"
					        + (((String) _resIntRatechoProductCode
					                .getSelectedItem()).trim().substring(0, 2));
					params += "\n" + UserSelection;

					getData("Funds", params);
				}
			} // if View Funds
			else if (btnTemp.getName().equals("btnCancel")) {
				int userResponse = CscModalDialog.askYesNo("Do you want to cancel the wizard?", "Cancel Wizard", CscModalDialog.QUESTION_MESSAGE);
		
				if (userResponse == CscModalDialog.OPTION_YES) {
					inter.dispose();
					inter = null;
				}
			} // if
			else if (btnTemp.getName().equals("btnReset")) {

				isReset = true;
				resetAll();
				isReset = false;
			} // else
			else if (btnTemp.getName().equals("btnFinish")) {

				lstSelected = _resIntRatepnlPlanCrt.getList2();
				UserSelection = "Plans\t";

				ListModel lm = lstSelected.getModel();
				int items = lm.getSize();

				if (items == 0) {
					CscModalDialog.showInfo("Plans not selected", "Reserve Interest Rates Update Wizard");
					return;
				}

				for (int i = 0; i < items; i++) {
					String tmp = (String) lm.getElementAt(i);

					if (tmp != null) {
						UserSelection += tmp.trim() + "\t";
					}
				}

				lstSelected = _resIntRatepnlFundCrt.getList2();
				String FundInfo = "Funds\t";

				lm = lstSelected.getModel();
				int fundsize = lm.getSize();

				items = lm.getSize();

				if (items == 0) {
					CscModalDialog.showInfo("Funds not selected", "Reserve Interest Rates Update Wizard");
					return;
				}

				for (int i = 0; i < fundsize; i++) {
					String ftmp = (String) lm.getElementAt(i);

					if ((ftmp != null) && (ftmp.length() >= 3)) {
						int ind = ftmp.trim().indexOf("---");
						String fundNo = ftmp.trim().substring(0, ind);
						FundInfo += fundNo + "\t";
					}
				} // for

				String OtherInfo = "Finish\t";

				OtherInfo += "IssueYear\t"
				        + (((String) _resIntRatechoYear.getSelectedItem())
				                .trim()) + "\t ";

				if (!StaticServerDataStream) {
					String params = "COMPANY_CODE\t"
					        + (((String) _resIntRatechoCompanyCode
					                .getSelectedItem()).trim().substring(0, 3));

					params += "\nPRODUCT_CODE\t"
					        + (((String) _resIntRatechoProductCode
					                .getSelectedItem()).trim().substring(0, 2));
					params += "\n" + UserSelection;
					params += "\n" + FundInfo;
					params += "\n" + OtherInfo;

					String path = "jsp/updExport.jsp";

					params = "IRTWizardManager\n" + inter.getEnvSchema() + "\n"
					        + params;

					params = params.replace('\t', '^');
					params = params.replace('\n', '$');

					/**
					 * Set Variables to ProductWizardApplet so that u can access
					 * it from updExport.jsp through ProductWizard.jsp flow will
					 * be 1. set data : from ResIntRate -> set variables of
					 * ProductWizardApplet.java 2. get data :updExport.jsp ->
					 * ProductWizard.jsp -> ProductWizardApplet.java;
					 */

					pApplet.setResIntWizardParams(params);

					// for JSP u just need to send which form u r calling from.
					// It will take params from ProductWizard applet.
					params = "IRTWizardManager";
					pApplet.sendBrowserRequest(path + "?" + params,"IRT Wizard");
				}

			} // if Finish

		} // m-actionPerformed
	} // m-cmdBtnHandler

	/**
	 * Class lblMouseHandler
	 *
	 * @author CSC-FSG,E.Hartford
	 * @version PW 2.0 , 09-24-2002
	 */
	class lblMouseHandler extends MouseAdapter {

		/**
		 * Method mouseClicked
		 *
		 * @param me
		 */

		public void mouseClicked(MouseEvent me) {

			String helpURL = null;

			JLabel lblTmp = (JLabel) me.getSource();

			for (String[] element : HelpURLArray) {
				if (element[0].trim().equalsIgnoreCase(
				        lblTmp.getName().trim())) {
					helpURL = element[1].trim();
				}
			}

			if ((helpURL == null) || helpURL.trim().equals("null")) {
				CscModalDialog.showError("No Help Found for " + lblTmp.getName(), "Reserve Interest Rates Update Wizard");
			} else {

				// WMABASEIXI-3860 - call showHelpDocument
				pApplet.showHelpDocument(helpURL);
				
			}
		} // m-actionPerformed

	} // c-lblMouseHandler

	/**
	 * ResIntRate constructor comment.
	 */
	public ResIntRate() {

		super();
		initialize();
	}

	/**
	 * This constructor is called when Internal frame calles this panel to be
	 * displayed in Internal Table INstance of Main Applet and Internal frame is
	 * passed to get Environment information
	 *
	 * @param papp
	 * @param interlob
	 */
	public ResIntRate(ProductWizardApplet papp, ResIntRateInternalFrame interlob) {

		super();
		pApplet = papp;
		inter = interlob;
		initialize();
	} // m-IntRateUpdate

	/**
	 * Method fillDates
	 *
	 * @param year
	 */
	public void fillDates(JComboBox year) {

		dv = new DateValidationUpd();
		year.removeAllItems();
		for (int i = dv.getYear() - 5; i < dv.getYear() + 6; i++) {
			year.addItem("" + i);
		}
		year.setSelectedIndex(6);
	}

	private JButton getbtnCancel() {

		if (_resIntRatebtnCancel == null) {
			try {
				_resIntRatebtnCancel = new JButton("Cancel");
				_resIntRatebtnCancel.setName("btnCancel");
				_resIntRatebtnCancel.setActionCommand("btnCancel");
				_resIntRatebtnCancel.addActionListener(new cmdBtnHandler());
			} catch (java.lang.Throwable _resIntRateExc) {
				handleException(_resIntRateExc);
			}
		}
		return _resIntRatebtnCancel;
	}

	/**
	 * Return the btnFinish property value.
	 *
	 * @return JButton
	 */
	private JButton getbtnFinish() {

		if (_resIntRatebtnFinish == null) {
			try {
				_resIntRatebtnFinish = new JButton("Finish");
				_resIntRatebtnFinish.setName("btnFinish");
				_resIntRatebtnFinish.setActionCommand("btnFinish");
				_resIntRatebtnFinish.addActionListener(new cmdBtnHandler());
			} catch (java.lang.Throwable _resIntRateExc) {
				handleException(_resIntRateExc);
			}
		}
		return _resIntRatebtnFinish;
	}

	/**
	 * Return the btnReset property value.
	 *
	 * @return JButton
	 */
	private JButton getbtnReset() {

		if (_resIntRatebtnReset == null) {
			try {
				_resIntRatebtnReset = new JButton("Reset");
				_resIntRatebtnReset.setName("btnReset");
				_resIntRatebtnReset.setActionCommand("btnReset");
				_resIntRatebtnReset.addActionListener(new cmdBtnHandler());
			} catch (java.lang.Throwable _resIntRateExc) {
				handleException(_resIntRateExc);
			}
		}
		return _resIntRatebtnReset;
	}

	/**
	 * Return the JButton1 property value.
	 *
	 * @return JButton
	 */
	private JButton getbtnViewFunds() {

		if (_resIntRatebtnViewFunds == null) {
			try {
				_resIntRatebtnViewFunds = new JButton("View Funds");
				_resIntRatebtnViewFunds.setName("btnViewFunds");
				_resIntRatebtnViewFunds.setActionCommand("btnViewFunds");
				_resIntRatebtnViewFunds.addActionListener(new cmdBtnHandler());
			} catch (java.lang.Throwable _resIntRateExc) {
				handleException(_resIntRateExc);
			}
		}
		return _resIntRatebtnViewFunds;
	}

	/**
	 * Return the choPlanCrt1 property value.
	 *
	 * @return JComboBox
	 */
	public JComboBox getchoCompanyCode() {

		if (_resIntRatechoCompanyCode == null) {
			try {
				_resIntRatechoCompanyCode = new JComboBox();
				_resIntRatechoCompanyCode.setName("choCompanyCode");
				_resIntRatechoCompanyCode.addItem("No data from database");
				_resIntRatechoCompanyCode.setSelectedIndex(0);
				_resIntRatechoCompanyCode.setActionCommand("choCompanyCode");
				_resIntRatechoCompanyCode.addItemListener(new choItemHandler());

			} catch (java.lang.Throwable _resIntRateExc) {
				handleException(_resIntRateExc);
			}
		}
		return _resIntRatechoCompanyCode;
	}

	/**
	 * Return the choPlanCrt2 property value.
	 *
	 * @return JComboBox
	 */
	private JComboBox getchoProductCode() {

		if (_resIntRatechoProductCode == null) {
			try {
				_resIntRatechoProductCode = new JComboBox();
				_resIntRatechoProductCode.setName("choProductCode");
				_resIntRatechoProductCode.setActionCommand("choProductCode");
				_resIntRatechoProductCode.addItemListener(new choItemHandler());
			} catch (java.lang.Throwable _resIntRateExc) {
				handleException(_resIntRateExc);
			}
		}
		return _resIntRatechoProductCode;
	}

	/**
	 * Return the choYear property value.
	 *
	 * @return JComboBox
	 */
	private JComboBox getchoYear() {

		if (_resIntRatechoYear == null) {
			try {
				_resIntRatechoYear = new JComboBox();
				_resIntRatechoYear.setName("choYear");
				_resIntRatechoYear.setActionCommand("choYear");
				_resIntRatechoYear.addItemListener(new choItemHandler());
			} catch (java.lang.Throwable _resIntRateExc) {
				handleException(_resIntRateExc);
			}
		}
		return _resIntRatechoYear;
	}

	/**
	 * Method getData
	 *
	 * @param Field
	 * @param params
	 * @return
	 */
	public String getData(String field, String params) {

		String schema = inter.getEnvSchema();
		String company = inter.getActiveCompany();
		WizardController wc = new WizardController(pApplet);
		String results = wc.getFieldData(schema, company, "T060X", field,
		        params);
		parseData(results.toString(),field);
		return results.toString();
	}

	/**
	 * Return the lblProcessingCompany property value.
	 *
	 * @return JLabel
	 */
	private HyperLinkLabel getlblProcessingCompany() {

		if (_resIntRatelblProcessingCompany == null) {
			try {
				_resIntRatelblProcessingCompany = new HyperLinkLabel(
				        "Processing Company", pApplet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T060X.htm#COMPANY_CODE");
				_resIntRatelblProcessingCompany.setName("COMPANY_CODE");
			} catch (java.lang.Throwable _resIntRateExc) {
				handleException(_resIntRateExc);
			}
		}
		return _resIntRatelblProcessingCompany;
	}

	/**
	 * Return the lblProducts property value.
	 *
	 * @return JLabel
	 */
	private HyperLinkLabel getlblProducts() {

		if (_resIntRatelblProducts == null) {
			try {
				_resIntRatelblProducts = new HyperLinkLabel("Product(s)",
				        pApplet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T060X.htm#PRODUCT_PREFIX");
				_resIntRatelblProducts.setName("PRODUCT_CODE");
			} catch (java.lang.Throwable _resIntRateExc) {
				handleException(_resIntRateExc);
			}
		}
		return _resIntRatelblProducts;
	}

	private ListChooser getpnlFundCrt() {

		if (_resIntRatepnlFundCrt == null) {
			try {
				_resIntRatepnlFundCrt = new ListChooser(500, 200);
			} catch (java.lang.Throwable _resIntRateExc) {
				handleException(_resIntRateExc);
			}
		}
		return _resIntRatepnlFundCrt;
	}

	private JPanel getMainPanel() {

		if (_resIntRateMainPanel == null) {
			try {
				_resIntRateMainPanel = PanelBuilderFactory.createPanel(
				        getClass().getResource("ResIntRate_Main.pls.txt"),
				        initMap());
				_resIntRateMainPanel.setName("pnlPanelInScroll");
			} catch (java.lang.Throwable _resIntRateExc) {
				handleException(_resIntRateExc);
			}
		}
		return _resIntRateMainPanel;
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("topTextPane", getTopTextPane());

		compMap.put("companyLbl", getlblProcessingCompany());
		compMap.put("companyCombo", getchoCompanyCode());
		compMap.put("productLbl", getlblProducts());
		compMap.put("productCombo", getchoProductCode());

		compMap.put("planTextPane", getPlanTextPane());
		compMap.put("planList", getpnlPlanCrt().getMainPanel());
		compMap.put("planButton", getbtnViewFunds());

		compMap.put("fundTextPane", getFundTextPane());
		compMap.put("fundList", getpnlFundCrt().getMainPanel());

		compMap.put("issueYearTextPane",getYearTextPane());
		compMap.put("issueYearLbl", gettpnStart112());
		compMap.put("issueYearCombo", getchoYear());

		return compMap;
	}

	private JTextPane getYearTextPane() {
		if (_resIntRateYearTextPane == null) {
			_resIntRateYearTextPane = new JTextPane();
			_resIntRateYearTextPane
			        .setText("What Issue Year are the rates to be updated for? The wizard will utilize this entry as the New Issue Year for the Reserve Rate entries.  ");
			_resIntRateYearTextPane.setEditable(false);
		}
		return _resIntRateYearTextPane;
	}

	private JTextPane getFundTextPane() {
		if (_resIntRateFundTextPane == null) {
			_resIntRateFundTextPane = new JTextPane();
			_resIntRateFundTextPane
			        .setText("Based on the previous selections made, the following are the available Funds. "
			                + "\nPlease Select and Add fund(s) from left list to right list. The funds in the right list will be included in the Export. ");
			_resIntRateFundTextPane.setEditable(false);
		}
		return _resIntRateFundTextPane;
	}

	private JTextPane getPlanTextPane() {
		if (_resIntRatePlanTextPane == null) {
			_resIntRatePlanTextPane = new JTextPane();
			_resIntRatePlanTextPane
			        .setText("Based on the previous selections made, the following are the available Plans. "
			                + "\nPlease Select and Add plan(s) from left list to right list. The plans in the right list will be included in the Export. "
			                + "\nAfter all the selections are made, click on 'View Funds' to display the available Funds for the Plans selected. ");
			_resIntRatePlanTextPane.setEditable(false);
		}
		return _resIntRatePlanTextPane;
	}

	private JTextPane getTopTextPane() {
		if (_resIntRateTopTextPane == null) {
			_resIntRateTopTextPane = new JTextPane();
			_resIntRateTopTextPane
			        .setText("This Wizard allows you to update the Reserves Interest Rate Table (T060X). "
			                + "\nThe Reserves Interest Rate Table (T060X) is referenced by the Reserve Plan Specification Table (TA59F). ");
			_resIntRateTopTextPane.setEditable(false);
		}
		return _resIntRateTopTextPane;
	}

	private ListChooser getpnlPlanCrt() {

		if (_resIntRatepnlPlanCrt == null) {
			try {
				_resIntRatepnlPlanCrt = new ListChooser(500, 200);
			} catch (java.lang.Throwable _resIntRateExc) {
				handleException(_resIntRateExc);
			}
		}
		return _resIntRatepnlPlanCrt;
	}

	private JScrollPane getMainScroll() {

		if (_resIntRateMainScroll == null) {
			try {
				_resIntRateMainScroll = new JScrollPane(getMainPanel());
				_resIntRateMainScroll.setName("scoMainScroll");
				_resIntRateMainScroll
				        .setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
				// WMABASEIXI-4569 - scroll to top
				SwingUtilities.invokeLater(new Runnable() {
					public void run() {
						_resIntRateMainScroll.getVerticalScrollBar().setValue(0);
					}
				});
			} catch (java.lang.Throwable _resIntRateExc) {
				handleException(_resIntRateExc);
			}
		}
		return _resIntRateMainScroll;
	}

	private HyperLinkLabel gettpnStart112() {

		if (_resIntRatetpnStart112 == null) {
			try {
				_resIntRatetpnStart112 = new HyperLinkLabel("Issue Year",
				        pApplet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T060X.htm#ISSUE_YEAR");
				_resIntRatetpnStart112.setName("ISSUE_YEAR");
			} catch (java.lang.Throwable _resIntRateExc) {
				handleException(_resIntRateExc);
			}
		}
		return _resIntRatetpnStart112;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {
		try {
			get_resIntRateScroll();
			resetAll();
			getbtnFinish().setEnabled(false);
		} catch (java.lang.Throwable _resIntRateExc) {
			handleException(_resIntRateExc);
		}

	}

	protected JScrollPane get_resIntRateScroll() {
		if (_resIntRateScroll == null) {
			_resIntRateScroll = new JScrollPane(get_resIntRatePanel());
		}
		return _resIntRateScroll;
	}

	protected JPanel get_resIntRatePanel() {
		if (_resIntRatePanel == null) {
			Map<String, Object> compMap = new HashMap<String, Object>();

			compMap.put("mainPanel", getMainScroll());
			compMap.put("commandPanel", getCommandPanel());

			_resIntRatePanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ResIntRate.pls.txt"), compMap);
		}
		return _resIntRatePanel;
	}

	private JPanel getCommandPanel() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("resetButton", getbtnReset());
		compMap.put("cancelButton", getbtnCancel());
		compMap.put("finishButton", getbtnFinish());

		return PanelBuilderFactory.createPanel(getClass().getResource(
		        "ResetCancelFinish.pls.txt"), compMap);
	}

	/**
	 * Method parseData
	 *
	 * @param data
	 */
	public void parseData(String data, String field) {

		if (data.trim().equalsIgnoreCase("NODATA")) {
			String ErrorMessage = "No Data Found for " + ErrorField + " ...";

			CscModalDialog.showError(ErrorMessage, "Reserve Interest Rates Update Wizard");
			return;
		}else if(data.trim().equalsIgnoreCase("")){
			CscModalDialog.showError("No " + field + " Available.", "Reserve Interest Rates Update Wizard");
			_resIntRatechoProductCode.setSelectedIndex(0);
			return;		
		}
		
		try {
			StringTokenizer tokenizer = new StringTokenizer(data, "\n");

			while (tokenizer.hasMoreTokens()) {
				String line = tokenizer.nextToken();

				putDataIntoList(line);
			}
		} catch (java.lang.Throwable _resIntRateExc) {
			handleException(_resIntRateExc);
		}
	} // m-parseData

	/**
	 * Method putDataIntoList
	 *
	 * @param list
	 */
	public void putDataIntoList(String list) {

		JComboBox cmb = null;
		int i = 1;
		int CompType = 0;

		try {
			ListChooser pnlPlanFund = null;
			DefaultListModel listmodel = new DefaultListModel();

			StringTokenizer LineToken = new StringTokenizer(list, "\t");

			while (LineToken.hasMoreTokens()) {

				String st = LineToken.nextToken();

				if (i == 1) {

					if (st.equalsIgnoreCase("PRODUCT_CODE")) {
						CompType = 1;
						cmb = getchoProductCode();
						cmb.removeAllItems();
						cmb.addItem("Select Product");
					} else if (st.equalsIgnoreCase("PLANS")) {
						CompType = 2;
						pnlPlanFund = getpnlPlanCrt();
						pnlPlanFund.initLists();
					} else if (st.equalsIgnoreCase("Funds")) {
						CompType = 2;
						pnlPlanFund = getpnlFundCrt();
						pnlPlanFund.initLists();
						getbtnFinish().setEnabled(true);
					}
					i++;
				} else {

					switch (CompType) {

						case 1:
							int tilde = st.indexOf("~");
							if (tilde != 1) {
								st = st.substring(0, tilde) + "---"
								        + st.substring(tilde + 1);
							}
							cmb.addItem(st);
							break;
						case 2:
							char[] planArray = st.toCharArray();
							StringBuffer sb = new StringBuffer();

							for (char ch : planArray) {
								if (ch != '~') {
									sb.append(ch);
								} else {
									sb.append("---");
								}
							}

							if (!listmodel.contains(sb.toString())) {
								listmodel.addElement(sb.toString());
							}
							break;
					}
					i++;
				}
			}

			if (CompType == 2) {
				pnlPlanFund.addListElements(listmodel);
			}

		} catch (java.lang.Throwable _resIntRateExc) {
			handleException(_resIntRateExc);
		}
	} // m-putDataIntoList

	private void resetAll() {

		try {
			resetProduct();
			resetPlans();
			resetFunds();
			resetIssueYear();
			_resIntRatechoProductCode.setSelectedIndex(0);
			_resIntRatechoCompanyCode.setSelectedIndex(0);
		} catch (Exception ex) {
			handleException(ex);
		}
	}

	private void resetFunds() {
		_resIntRatepnlFundCrt.initLists();
	}

	private void resetIssueYear() {
		fillDates(_resIntRatechoYear);
	}

	private void resetPlans() {
		_resIntRatepnlPlanCrt.initLists();
	}

	private void resetProduct() {
		_resIntRatechoProductCode.removeAllItems();
		_resIntRatechoProductCode.addItem("Select Product");
	}

	/**
	 * Method setHelpURLArray
	 *
	 * @param arr
	 */
	public void setHelpURLArray(String[][] arr) {
		HelpURLArray = arr;
	}
} // c-ResIntRate

