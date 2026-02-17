/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards;

import java.awt.event.*;
import java.net.*;
import java.util.*;

import javax.swing.*;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.PolicyConstants;
import com.csc.fsg.life.pw.common.util.IOTokenizer;

/* Modifications: T0103, T0091, ENH961, CCCV-E814,T0120 */
// T0103 - moved IOTokenizer to common
// CCCV-E814 - use dispose to close frame

/**
 * Class AnnualStatementUpdate
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AnnualStatementUpdate implements ItemListener, ActionListener {

	private JScrollPane _asuScroll;

	private JPanel _asuPanel;

	private JScrollPane _asuMainScroll = null;

	private JPanel _asuMainPanel = null;

	private HyperLinkLabel _asuProcCompLbl1 = null;

	private JComboBox _asuPROC_COMP = null;

	private HyperLinkLabel _asuProductLbl1 = null;

	private JComboBox _asuPRODUCT_CODE = null;

	private ListChooser _asuJPanel1 = null;

	private JLabel _asuBasisLbl = null;

	private JComboBox _asuPROJ_BASIS = null;

	private JButton _asuResetBut = null;

	private JButton _asuCancelBut = null;

	private JButton _asuFinishBut = null;

	private JTextPane _asuTopTextPane = null;

	private StringTokenizer lineTokenizer = null;

	private StringTokenizer tabTokenizer = null;

	public ASUInternalFrame inter = null;

	public ProductWizardApplet pApplet = null;

	private ListModel lm = null;

	private static String T65helpPath = ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T065E.htm";
	private static String T26helpPath = ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T026X.htm";

	/**
	 * Constructor AnnualStatementUpdate
	 *
	 * @param papp
	 * @param lg
	 * @param interlob
	 */
	 
	 /* Modifications:  ENHUI */
	 
	public AnnualStatementUpdate(ProductWizardApplet papp,
	        ASUInternalFrame interlob) {

		super();
		pApplet = papp;
		inter = interlob;
		initialize();
	}

	/**
	 * Constructor AnnualStatementUpdate
	 */
	public AnnualStatementUpdate() {

		super();
		initialize();
	}

	private JLabel getBasisLbl() {

		if (_asuBasisLbl == null) {
			try {
				_asuBasisLbl = new HyperLinkLabel("Projection Basis", pApplet,
				        T65helpPath+"#EXCS_INT_EXCL_TBL");
				_asuBasisLbl.setName("BasisLbl");
			} catch (java.lang.Throwable _asuExc) {
				handleException(_asuExc);
			}
		}
		return _asuBasisLbl;
	}

	private JButton getCancelBut() {

		if (_asuCancelBut == null) {
			try {
				_asuCancelBut = new JButton("Cancel");
				_asuCancelBut.setName("CancelBut");
				_asuCancelBut.addActionListener(this);
			} catch (java.lang.Throwable _asuExc) {

				handleException(_asuExc);
			}
		}
		return _asuCancelBut;
	}

	private JButton getFinishBut() {

		if (_asuFinishBut == null) {
			try {
				_asuFinishBut = new JButton("Finish");
				_asuFinishBut.setName("FinishBut");
				_asuFinishBut.addActionListener(this);
				_asuFinishBut.setEnabled(false);
			} catch (java.lang.Throwable _asuExc) {
				handleException(_asuExc);
			}
		}
		return _asuFinishBut;
	}

	private ListChooser getJPanel1() {

		if (_asuJPanel1 == null) {
			try {
				_asuJPanel1 = new ListChooser(689, 222);
			} catch (java.lang.Throwable _asuExc) {
				handleException(_asuExc);
			}
		}
		return _asuJPanel1;
	}

	private JScrollPane getMainScroll() {

		if (_asuMainScroll == null) {
			try {
				_asuMainScroll = new JScrollPane(getMainPanel());
				_asuMainScroll.setName("MainScroll");
				_asuMainScroll
				        .setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			} catch (java.lang.Throwable _resIntRateExc) {
				handleException(_resIntRateExc);
			}
		}
		return _asuMainScroll;
	}

	private JPanel getMainPanel() {

		if (_asuMainPanel == null) {
			try {
				_asuMainPanel = PanelBuilderFactory.createPanel(getClass()
				        .getResource("AnnualStatementUpdate_Main.pls.txt"),
				        initMap());
				_asuMainPanel.setName("PanelInScroll");
			} catch (java.lang.Throwable _asuExc) {
				handleException(_asuExc);
			}
		}
		return _asuMainPanel;
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("companyLbl", getProcCompLbl1());
		compMap.put("companyCombo", getPROC_COMP());
		compMap.put("productLbl", getProductLbl1());
		compMap.put("productCombo", getPRODUCT_CODE());

		compMap.put("planList", getJPanel1().getMainPanel());

		compMap.put("projBasisLbl", getBasisLbl());
		compMap.put("projBasisCombo", getPROJ_BASIS());

		return compMap;
	}

	private JComboBox getPROC_COMP() {

		if (_asuPROC_COMP == null) {
			try {
				_asuPROC_COMP = new JComboBox();
				_asuPROC_COMP.setName("PROC_COMP");
				_asuPROC_COMP.addItem("Select ");
			} catch (java.lang.Throwable _asuExc) {
				handleException(_asuExc);
			}
		}
		return _asuPROC_COMP;
	}

	private HyperLinkLabel getProcCompLbl1() {

		if (_asuProcCompLbl1 == null) {
			try {
				_asuProcCompLbl1 = new HyperLinkLabel("Processing Company",
				        pApplet,
				        T26helpPath+"#COMPANY_CODE");
				_asuProcCompLbl1.setName("ProcCompLbl1");
			} catch (java.lang.Throwable _asuExc) {
				handleException(_asuExc);
			}
		}
		return _asuProcCompLbl1;
	}

	private JComboBox getPRODUCT_CODE() {

		if (_asuPRODUCT_CODE == null) {
			try {
				_asuPRODUCT_CODE = new JComboBox();
				_asuPRODUCT_CODE.setName("PRODUCT_CODE");
			} catch (java.lang.Throwable _asuExc) {
				handleException(_asuExc);
			}
		}
		return _asuPRODUCT_CODE;
	}

	private HyperLinkLabel getProductLbl1() {

		if (_asuProductLbl1 == null) {
			try {
				_asuProductLbl1 = new HyperLinkLabel("Product(s)", pApplet,
				        T26helpPath+"#PRODUCT_PREFIX");
				_asuProductLbl1.setName("ProductLbl1");
			} catch (java.lang.Throwable _asuExc) {
				handleException(_asuExc);
			}
		}
		return _asuProductLbl1;
	}

	private JComboBox getPROJ_BASIS() {

		if (_asuPROJ_BASIS == null) {
			try {
				_asuPROJ_BASIS = new JComboBox();
				_asuPROJ_BASIS.setName("PROJ_BASIS");
				_asuPROJ_BASIS.addItem("All Bases");
				_asuPROJ_BASIS.addItem("Basis 1");
				_asuPROJ_BASIS.addItem("Basis 2");
				_asuPROJ_BASIS.addItem("Basis 3");
			} catch (java.lang.Throwable _asuExc) {
				handleException(_asuExc);
			}
		}
		return _asuPROJ_BASIS;
	}

	private JButton getResetBut() {

		if (_asuResetBut == null) {
			try {
				_asuResetBut = new JButton("Reset");
				_asuResetBut.setName("ResetBut");
				_asuResetBut.addActionListener(this);
			} catch (java.lang.Throwable _asuExc) {
				handleException(_asuExc);
			}
		}
		return _asuResetBut;
	}

	private void handleException(java.lang.Throwable exception) {
	}

	private void initialize() {

		try {
			get_asuScroll();
		} catch (java.lang.Throwable _asuExc) {
			handleException(_asuExc);
		}

	}

	protected JScrollPane get_asuScroll() {
		if (_asuScroll == null) {
			_asuScroll = new JScrollPane(get_asuPanel());
		}
		return _asuScroll;
	}

	protected JPanel get_asuPanel() {
		if (_asuPanel == null) {
			Map<String, Object> compMap = new HashMap<String, Object>();

			compMap.put("topTextPane", getTopTextPane());
			compMap.put("mainPanel", getMainScroll());
			compMap.put("commandPanel", getCommandPanel());

			_asuPanel = PanelBuilderFactory.createPanel(getClass().getResource(
			        "AnnualStatementUpdate.pls.txt"), compMap);
		}
		return _asuPanel;
	}

	private JTextPane getTopTextPane() {
		if (_asuTopTextPane == null) {
			_asuTopTextPane = new JTextPane();
			_asuTopTextPane
			        .setText("This Wizard allows you to update the Guaranteed Interest Rates for the fixed and variable fund projections included on Annual Statements. "
			                + "\nThis Wizard will access the Annual Statement Projection table (T065E), for the Plan(s) specified, to identify which projection rate subsets on the FIT Guaranteed Interest rate table (T026X) to update projections rates for.");
			_asuTopTextPane.setEditable(false);
		}
		return _asuTopTextPane;
	}

	private JPanel getCommandPanel() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("resetButton", getResetBut());
		compMap.put("cancelButton", getCancelBut());
		compMap.put("finishButton", getFinishBut());

		return PanelBuilderFactory.createPanel(getClass().getResource(
		        "ResetCancelFinish.pls.txt"), compMap);
	}

	/**
	 * Method parseData
	 *
	 * @param data
	 * @return
	 */

	public String parseData(String data) {

		try {
			lineTokenizer = new StringTokenizer(data, "\n");

			while (lineTokenizer.hasMoreTokens()) {
				String nxtToken = lineTokenizer.nextToken();

				if (nxtToken.equals("Error!")) {
					String msg = "Error While getting the Data."
					        + lineTokenizer.nextToken();

					return msg;
				}

				putData(nxtToken);
			}

		} catch (java.lang.Throwable _asuExc) {
			handleException(_asuExc);
		}

		return "SUCCESS";
	}

	/**
	 * Method putData
	 *
	 * @param list
	 */

	public void putData(String list) {

		tabTokenizer = new StringTokenizer(list, "\t");
		String firstToken = tabTokenizer.nextToken();

		if (firstToken.equalsIgnoreCase("PRODUCT_CODE")) {
			_asuPRODUCT_CODE.removeAllItems();
			_asuPRODUCT_CODE.addItem("Select");
			while (tabTokenizer.hasMoreTokens()) {
				String st = tabTokenizer.nextToken();

				if (st.substring(0, 1).equals("U")) {
					_asuPRODUCT_CODE.addItem(st);
				}
			}
			_asuPRODUCT_CODE.addItemListener(this);
		}

		if (firstToken.equalsIgnoreCase("COMPANY_CODE")) {
			_asuPROC_COMP.removeAllItems();
			_asuPROC_COMP.addItem("Select");
			while (tabTokenizer.hasMoreTokens()) {
				String st = tabTokenizer.nextToken();

				//if (isAuthorized(st)) {
					_asuPROC_COMP.addItem(st);
				//}
			}
			_asuPROC_COMP.addItemListener(this);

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
//		if (pApplet.getUser().isPermitted(inter.getEnvSchema(),
//		        compName.trim(), PolicyConstants.UPDATE))
//			return true;
//
//		return false;
//		// int auth = pApplet.getUser().getAuthority(inter.getEnvSchema(),
//		// compName.trim());
//		//
//		// if ((auth == 0) || (auth == 1)) {
//		// return false;
//		// }
//		// return true;
//	}

	/**
	 * Method itemStateChanged
	 *
	 * @param ie
	 */

	public void itemStateChanged(ItemEvent ie) {

		if (ie.getStateChange() == ItemEvent.SELECTED) {

			if (ie.getSource().equals(_asuPROC_COMP)) {
				String selComp = (String) _asuPROC_COMP.getSelectedItem();

				if (!selComp.equals("Select")) {
					putData(getData("PRODUCT_CODE", selComp.substring(0, 3)));
				} else {
					_asuJPanel1.initLists();
					_asuPRODUCT_CODE.removeAllItems();
					_asuPRODUCT_CODE.removeItemListener(this);
					_asuFinishBut.setEnabled(false);
				}
			}

			if (ie.getSource().equals(_asuPRODUCT_CODE)) {
				String selComp = (String) _asuPROC_COMP.getSelectedItem();
				String selProd = (String) _asuPRODUCT_CODE.getSelectedItem();

				if ((!selComp.equals("Select")) && (!selProd.equals("Select"))) {
					_asuJPanel1.initLists();
					putInList(getData("PLAN_NAME", selComp.substring(0, 3)
					        + "\t" + selProd.substring(0, 2)));
				} else {
					_asuJPanel1.initLists();
					_asuFinishBut.setEnabled(false);
				}

			}

		}

	}

	/**
	 * Method getData
	 *
	 * @param field
	 * @param param
	 * @return
	 */

	public String getData(String field, String param) {

		String schema = inter.getEnvSchema();
		String company = inter.getActiveCompany();
		WizardController wc = new WizardController(pApplet);
		return wc.getFieldData(schema, company, "T026X", field, param);
	}

	/**
	 * Method putInList
	 *
	 * @param plans
	 */

	public void putInList(String plans) {

		plans = plans.trim();

		if (plans.equals("NO-PLANS")) {
			CscModalDialog.showInfo("No Plans Available.", "Annual Statement Update Wizard");
	// _asuPROC_COMP.setSelectedIndex(0);
	_asuPROJ_BASIS.setSelectedIndex(0); // Set funds selection, if any,
										// to none
	_asuPRODUCT_CODE.setSelectedIndex(0); // Set product selection to
		
		_asuFinishBut.setEnabled(false);
			return;
		}

		Vector<String> list = new Vector<String>(100, 50);

		IOTokenizer st = new IOTokenizer(plans, "\n");

		boolean toPut = true;
		IOTokenizer iot = null;
		StringBuffer sb = null;

		while (st.hasMoreTokens()) {
			String nxtToken = st.nextToken().trim();

			if (nxtToken.equals("")) {
				break;
			}

			sb = new StringBuffer();
			if (nxtToken.equals("Error!")) {
				String msg = "Error While getting the Data."
				        + lineTokenizer.nextToken();

				CscModalDialog.showInfo(msg, "Annual Statement Update Wizard");
				toPut = false;
				break;
			}

			iot = new IOTokenizer(nxtToken, "\t");
			int cntTokens = iot.countTokens();
			int i = 1;

			while (iot.hasMoreTokens()) {
				if (i == cntTokens) {
					sb.append(iot.nextToken());
				} else {
					sb.append(iot.nextToken() + "---");
				}
				i++;
			}
			list.add(sb.toString());
		}

		if (toPut) {
			_asuJPanel1.addListElements(list);
		}
		_asuFinishBut.setEnabled(true);
	}

	/**
	 * Method actionPerformed
	 *
	 * @param ae
	 */

	public void actionPerformed(ActionEvent ae) {

		if (ae.getSource().equals(_asuCancelBut)) {
			int userResponse = CscModalDialog.askYesNo("Do you want to cancel the wizard?", "Cancel Wizard", CscModalDialog.QUESTION_MESSAGE);

			if (userResponse == CscModalDialog.OPTION_YES) {
				inter.dispose();
				inter = null;
			}
		}

		if (ae.getSource().equals(_asuResetBut)) {
			_asuPROC_COMP.setSelectedIndex(0);
			_asuPROJ_BASIS.setSelectedIndex(0);

		}

		if (ae.getSource().equals(_asuFinishBut)) {

			lm = _asuJPanel1.getList2().getModel();
			int items = lm.getSize();

			if (items != 0) {

				StringBuffer toSend = new StringBuffer("");
				String param = null;
				IOTokenizer lstToken = null;
				StringBuffer putTabs = null;

				for (int i = 0; i < items; i++) {
					putTabs = new StringBuffer();
					lstToken = new IOTokenizer(lm.getElementAt(i).toString(),
					        "---");
					while (lstToken.hasMoreTokens()) {
						putTabs.append(lstToken.nextToken() + "\t");
					}

					param = ((String) _asuPROC_COMP.getSelectedItem())
					        .substring(0, 3)
					        + "\t"
					        + putTabs.toString()
					        + _asuPROJ_BASIS.getSelectedItem() + "\n";
					toSend.append(param);
				}

				String envSchema = inter.getEnvSchema();
				String params = envSchema + "|" + toSend.toString();
				pApplet.setASUData(params);
				pApplet.sendBrowserRequest("jsp/ASUExport.jsp","Annual Statement Export");
				inter.dispose();
				inter = null;
			} else {
				CscModalDialog.showInfo("No Plans Selected.", "Annual Statement Update Wizard");
			}

		}

	}
}
