/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards;

import java.awt.event.*;
import java.io.Serializable;
import java.text.*;
import java.util.*;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import org.apache.commons.logging.Log;
import com.csc.fsg.life.pw.common.AssertionException;
import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.table.*;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.PolicyConstants;
import com.csc.fsg.life.pw.common.util.Constants;
import com.toedter.calendar.JDateChooser;

/* Modifications: T0091, ENH961, ENH629, WMABASEIXI-3501, CCCV-E814, WMABASEIXI-3860,T0120 */
// WMABASEIXI-3501 - scroll to top, ENH629 field label tweaks, bug fixes
// CCCV-E814 - use dispose to close frame

/**
 * Class FundMainPage
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FundMainPage implements ActionListener, ItemListener,
        FocusListener, ListSelectionListener {

	// public static final char ASTERISK = '*';

	// public static final char HIGHVALUE =
	// Constants.HIGHVALUES_1_BYTE.charAt(0);

	// public static final char CONCHAR = '|';

	public static final int FUND_TBL_NBR_COLS = 22;

	public static final String FUND_TBL_NAME = "T009X";

	public static final String FUND_TBL_ID = "009";

	public static final int FUND_NUM_COL = 4;

	public static final String DISPLAY_DATE_FORMAT = "MM-dd-yyyy";

	public static final String TABLE_DATE_FORMAT = "yyyyMMdd";

	public int maxFundNum;

	private JScrollPane _fundScroll = null;

	private JPanel _fundPanel = null;

	private JScrollPane _fundMainScroll = null;

	private JPanel _fundMainPanel = null;

	private JPanel _fundCommandPanel1 = null;

	private JPanel _fundCommandPanel2 = null;

	private JButton _backButton = null;

	private JButton _resetButton = null;
	
	private JButton _cancelButton = null;

	private JButton _finishButton = null;

	private HyperLinkLabel _fundFundEffctDate = null;

	private HyperLinkLabel _fundFundFamilyLabel = null;

	private JRadioButton _fundGridFormat = null;

	private ButtonGroup _fundSelectFormat = null;

	private JRadioButton _fundQuesFormat = null;

	private JButton _addFundsButton = null;

	private JButton _deleteFundButton = null;

	private JButton _addFavCodesButton = null;

	private JButton _tblUpdInfoButton = null;

	private HyperLinkLabel _fundProc_Comp_Lbl = null;

	private JTextField _fundABR_FUND_NAME = null;

	private JTextField _fundFUND_FAMILY_CODE = null;

	//private JTextField _fundFUND_FAMILY_NAME = null;

	private JTextField _fundFUND_NAME = null;

	private JTextField _fundFUND_NUMBER = null;

	private JTextField _fundFUND_STARTEGY_CODE = null;

	//private JTextField _fundFUND_STARTEGY_NAME = null;

	private JComboBox _fundFUND_TYPE = null;

	private JDateChooser _fundDateChooser = null;

	private JLabel _fundPROC_COMP = null;

	private JComboBox _fundPROJECT_NAME_CMB = null;

	private JCheckBox _fundREBAL = null;

	private JComboBox _fundTAX_STATUS = null;

	private JTextField _fundRFEE_SUBSET_PTR = null;

	private JDateChooser _fundHARD_CLOSE_EFF_DATE = null;
	
	private JTextField _fundHARD_CLOSE_ORIGINATOR_CODE = null;
	
	private JTextField _fundHARD_CLOSE_MEMO_CODE = null;
	
	private JComboBox _fundHARD_CLOSE_SUCCESSOR_FUND = null;
	
	private JDateChooser _fundLIQUIDATION_EFF_DATE = null;
	
	private JTextField _fundLIQUIDATION_ORIGINATOR_CODE = null;
	
	private JTextField _fundLIQUIDATION_MEMO_CODE = null;
	
	private JComboBox _fundLIQUIDATION_SUCCESSOR_FUND = null;
	
	private HyperLinkLabel _fundRFEESubsetPtrLbl1 = null;
	
	private HyperLinkLabel _fundHardCloseEffDtLbl1 = null;
	
	private HyperLinkLabel _fundHardCloseOrigCodeLbl1 = null;
	
	private HyperLinkLabel _fundHardCloseMemoCodeLbl1 = null;
	
	private HyperLinkLabel _fundHardCloseSuccFundLbl1 = null;
	
	private HyperLinkLabel _fundLiquidationEffDtLbl1 = null;
	
	private HyperLinkLabel _fundLiquidationOrigCodeLbl1 = null;
	
	private HyperLinkLabel _fundLiquidationMemoCodeLbl1 = null;
	
	private HyperLinkLabel _fundLiquidationSuccFundLbl1 = null;

	private JTextPane _fundRFEESubsetTextPane = null;

	private JTextPane _fundHardCloseEffDtTextPane = null;
	
	private JTextPane _fundHardCloseOrigCodeTextPane = null;
	
	private JTextPane _fundHardCloseMemoCodeTextPane = null;
	
	private JTextPane _fundHardCloseSuccFundTextPane = null;
	
	private JTextPane _fundLiquidationEffDtTextPane = null;
	
	private JTextPane _fundLiquidationOrigCodeTextPane = null;
	
	private JTextPane _fundLiquidationMemoCodeTextPane = null;
	
	private JTextPane _fundLiquidationSuccFundTextPane = null;

	private HyperLinkLabel _fundAbrFundNameLbl1 = null;

	private HyperLinkLabel _fundFundNameLbl = null;

	private HyperLinkLabel _fundFundstgLbl = null;

	private HyperLinkLabel _fundFundTypeLbl = null;

	private HyperLinkLabel _fundRebalLbl = null;

	private HyperLinkLabel _fundTaxstatusLbl = null;

	private WizardCustomDocument doc = null;

	private FundInternalFrame _inter = null;

	private ProductWizardApplet _parent = null;

	private Vector<String> companyCodes = new Vector<String>();

	private Vector<String> fundTypes = new Vector<String>();
	
	private Vector<String> fundStatusList = new Vector<String>();

	// private Vector fundNumbers = new Vector();
	private HashMap<String, Vector<String>> _existingFunds = new HashMap<String, Vector<String>>();

	private Vector<String> taxStatus = new Vector<String>();
	
	private Vector<String> fundsFundTypeVFM = new Vector<String>();
	
	private Map<String, String> columnNames = new HashMap<String, String>();

	private StringTokenizer lineTokenizer = null;

	private StringTokenizer tabTokenizer = null;

	private String helpURL = "";

	private WizTable fundTable = null;

	private JCheckBox favCB = null;

	private WizTable favTable = null;

	private JTextPane _fundBottomTextPane;

	private JTextPane _fundTopTextPane;

	private JTextPane _fundTypeTextPane;

	private JTextPane _qualIndTextPane;

	private JTextPane _fundEffTextPane;

	private JTextPane _fundFamilyTextPane;

	private JTextPane _fundStratTextPane;

	private JTextPane _rebalTextPane;

	private JTextPane _fundNumTextPane;

	private static Log _log = PWClientLogManager.getLog();

	private static String helpPath = ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T009X.htm";

	
	private JTextPane _fundStatusTextPane;
	private JTextPane _fundTermDateTextPane;
	private JTextPane _newBusTermDateTextPane;
	
	/**
	 * Constructor FundMainPage
	 */

	public FundMainPage() {

		super();
		_parent = new ProductWizardApplet();
		initialize();
	}

	/**
	 * Constructor FundMainPage
	 *
	 * @param papp
	 * @param lg
	 * @param interlob
	 */

	public FundMainPage(ProductWizardApplet papp, FundInternalFrame interlob) {

		super();
		_parent = papp;
		_inter = interlob;
		initialize();
	}

	public ProductWizardApplet getParent() {
		return _parent;
	}

	/**
	 * Method getABR_FUND_NAME
	 *
	 * @return
	 */

	private JTextField getABR_FUND_NAME() {

		if (_fundABR_FUND_NAME == null) {
			try {
				doc = new WizardCustomDocument(
				        WizardCustomDocument.ALPHANUMERIC_DATA, 8);
				_fundABR_FUND_NAME = new JTextField();
				_fundABR_FUND_NAME.setName("ABR_FUND_NAME");
				_fundABR_FUND_NAME.setDocument(doc);
			} catch (java.lang.Throwable _fundExc) {

				handleException(_fundExc);
			}
		}
		return _fundABR_FUND_NAME;
	}

	/**
	 * Method getAbrFundNameLbl1
	 *
	 * @return
	 */

	private HyperLinkLabel getAbrFundNameLbl1() {

		if (_fundAbrFundNameLbl1 == null) {
			try {
				_fundAbrFundNameLbl1 = new HyperLinkLabel(
				        "Abbriviated Fund Name", _parent,
				        helpPath+"#FUND_NAME_ABBRV");
				_fundAbrFundNameLbl1.setName("AbrFundNameLbl1");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundAbrFundNameLbl1;
	}

	/**
	 * Method getAddMoreFundsBut1
	 *
	 * @return
	 */

	private JButton get_addFundsButton() {

		if (_addFundsButton == null) {
			try {
				_addFundsButton = new JButton("Add More Funds");
				_addFundsButton.setName("AddMoreFundsBut1");
				_addFundsButton.setToolTipText("Add additional funds in a grid format");
				_addFundsButton.addActionListener(this);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _addFundsButton;
	}

	private JButton get_deleteFundButton() {

		if (_deleteFundButton == null) {
			try {
				_deleteFundButton = new JButton("Remove Fund(s)");
				_deleteFundButton.setName("DeleteFundButton");
				_deleteFundButton
				        .setToolTipText("Remove selected fund(s) from the grid");
				_deleteFundButton.addActionListener(this);
				_deleteFundButton.setEnabled(false);
				_deleteFundButton.setVisible(false);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _deleteFundButton;
	}

	/**
	 * Method getFavCodesPB
	 *
	 * @return
	 */

	private JButton get_addFavCodesButton() {

		if (_addFavCodesButton == null) {
			try {
				_addFavCodesButton = new JButton("Add FAV Codes");
				_addFavCodesButton.setName("FavCodesPB");
				_addFavCodesButton.setEnabled(false);
				_addFavCodesButton
				        .setToolTipText("Specify FAV codes for these funds");
				_addFavCodesButton.addActionListener(this);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _addFavCodesButton;
	}

	/**
	 * Method getAddlTblUpdtPB
	 *
	 * @return
	 */

	private JButton get_tblUpdInfoButton() {

		if (_tblUpdInfoButton == null) {
			try {
				_tblUpdInfoButton = new JButton("Table Update Info");
				_tblUpdInfoButton.setName("AddTabUpd1");
				_tblUpdInfoButton
				        .setToolTipText("View an \'Information Page\' which guides you to other business rule tables that may need updating");
				_tblUpdInfoButton.addActionListener(this);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _tblUpdInfoButton;
	}

	/**
	 * Method getResetBut
	 *
	 * @return
	 */

	private JButton getResetBut() {

		if (_resetButton == null) {
			try {
				_resetButton = new JButton("Reset");
				_resetButton.setName("ResetBut");
				_resetButton
				        .setToolTipText("Erase input and reset all values back to their original state");
				_resetButton.addActionListener(this);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _resetButton;
	}

	/**
	 * Method getBackBut
	 *
	 * @return
	 */

	private JButton getBackBut() {

		if (_backButton == null) {
			try {
				_backButton = new JButton("Back");
				_backButton.setName("BackBut");
				_backButton.setEnabled(false);
				_backButton.setToolTipText("Navigate back to the Main Page");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _backButton;
	}
	
	/**
	 * Method getCancelBut
	 *
	 * @return
	 */

	private JButton getCancelBut() {

		if (_cancelButton == null) {
			try {
				_cancelButton = new JButton("Cancel");
				_cancelButton.setName("CancelBut");
				_cancelButton.setEnabled(true);
				_cancelButton.setToolTipText("Cancel your changes and Exit the Wizard");
				_cancelButton.addActionListener(this);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _cancelButton;
	}

	/**
	 * Method getFinishBut
	 *
	 * @return
	 */

	private JButton getFinishBut() {

		if (_finishButton == null) {
			try {
				_finishButton = new JButton();
				_finishButton.setName("FinishBut");
				_finishButton.setText("Finish");
				_finishButton
				        .setToolTipText("Save your changes and Exit the Wizard");
				_finishButton.addActionListener(this);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _finishButton;
	}

	/**
	 * Method getFUND_FAMILY_CODE
	 *
	 * @return
	 */

	private JTextField getFUND_FAMILY_CODE() {

		if (_fundFUND_FAMILY_CODE == null) {
			try {
				doc = new WizardCustomDocument(
				        WizardCustomDocument.ALPHANUMERIC_DATA, 2);
				_fundFUND_FAMILY_CODE = new JTextField();
				_fundFUND_FAMILY_CODE.setName("FUND_FAMILY_CODE");
				_fundFUND_FAMILY_CODE.setDocument(doc);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundFUND_FAMILY_CODE;
	}

	/**
	 * Method getFUND_FAMILY_NAME
	 *
	 * @return
	 */

//	private JTextField getFUND_FAMILY_NAME() {
//
//		if (_fundFUND_FAMILY_NAME == null) {
//			try {
//				doc = new WizardCustomDocument(
//				        WizardCustomDocument.ALPHANUMERIC_DATA, 20);
//				_fundFUND_FAMILY_NAME = new JTextField();
//				_fundFUND_FAMILY_NAME.setName("FUND_FAMILY_NAME");
//				_fundFUND_FAMILY_NAME.setDocument(doc);
//			} catch (java.lang.Throwable _fundExc) {
//				handleException(_fundExc);
//			}
//		}
//		return _fundFUND_FAMILY_NAME;
//	}

	/**
	 * Method getFUND_NAME
	 *
	 * @return
	 */

	private JTextField getFUND_NAME() {

		if (_fundFUND_NAME == null) {
			try {
				doc = new WizardCustomDocument(
				        WizardCustomDocument.ALPHANUMERIC_DATA, 20);
				_fundFUND_NAME = new JTextField();
				_fundFUND_NAME.setName("FUND_NAME");
				_fundFUND_NAME.setDocument(doc);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundFUND_NAME;
	}

	/**
	 * Method getFUND_NUMBER
	 *
	 * @return
	 */

	private JTextField getFUND_NUMBER() {

		if (_fundFUND_NUMBER == null) {
			try {
				_fundFUND_NUMBER = new JTextField();
				_fundFUND_NUMBER.setName("FUND_NUMBER");
				_fundFUND_NUMBER.addFocusListener(this);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundFUND_NUMBER;
	}

	/**
	 * Method getFUND_STARTEGY_CODE
	 *
	 * @return
	 */

	private JTextField getFUND_STARTEGY_CODE() {

		if (_fundFUND_STARTEGY_CODE == null) {
			try {
				doc = new WizardCustomDocument(
				        WizardCustomDocument.ALPHANUMERIC_DATA, 2);
				_fundFUND_STARTEGY_CODE = new JTextField();
				_fundFUND_STARTEGY_CODE.setName("FUND_STARTEGY_CODE");
				_fundFUND_STARTEGY_CODE.setDocument(doc);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundFUND_STARTEGY_CODE;
	}
	
	private JComboBox _fundStatus = null;
	
	private JComboBox getFUND_STATUS() {

		if (_fundStatus == null) {
			try {
				//doc = new WizardCustomDocument(WizardCustomDocument.ALPHANUMERIC_DATA, 1);
				_fundStatus = new JComboBox();
				_fundStatus.setName("FUND_STATUS");
				//_fundStatus.setDocument(doc);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundStatus;
	}
	
	JDateChooser _fundTermDate = null;
	JDateChooser _newBusTermDate = null;
	
	private JDateChooser getFundTermDate() {
		if (_fundTermDate == null) {
			try {
				
				_fundTermDate = new JDateChooser(getMaxDate(),DISPLAY_DATE_FORMAT);
				_fundTermDate.setMaxSelectableDate(getMaxDate());
				_fundTermDate.setName("FUND_TERM_DT");
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _fundTermDate;
	}

	private Date getMaxDate() {
		return new GregorianCalendar(9999, Calendar.DECEMBER, 31).getTime();
	}
	
	private JDateChooser getNewBusTermDate() {
		if (_newBusTermDate == null) {
			try {
				_newBusTermDate = new JDateChooser(getMaxDate(),DISPLAY_DATE_FORMAT);
				_newBusTermDate.setMaxSelectableDate(getMaxDate());
				_newBusTermDate.setName("NEW_BUS_TERM_DT");
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _newBusTermDate;
	}

	/**
	 * Method getFUND_STARTEGY_NAME
	 *
	 * @return
	 */

//	private JTextField getFUND_STARTEGY_NAME() {
//
//		if (_fundFUND_STARTEGY_NAME == null) {
//			try {
//				doc = new WizardCustomDocument(
//				        WizardCustomDocument.ALPHANUMERIC_DATA, 20);
//				_fundFUND_STARTEGY_NAME = new JTextField();
//				_fundFUND_STARTEGY_NAME.setName("FUND_STARTEGY_NAME");
//				_fundFUND_STARTEGY_NAME.setDocument(doc);
//			} catch (java.lang.Throwable _fundExc) {
//				handleException(_fundExc);
//			}
//		}
//		return _fundFUND_STARTEGY_NAME;
//	}

	/**
	 * Method getFUND_TYPE
	 *
	 * @return
	 */

	private JComboBox getFUND_TYPE() {

		if (_fundFUND_TYPE == null) {
			try {
				_fundFUND_TYPE = new JComboBox();
				_fundFUND_TYPE.setName("FUND_TYPE");
				_fundFUND_TYPE.setEditable(false);
				_fundFUND_TYPE.addItemListener(this);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundFUND_TYPE;
	}

	protected JDateChooser getFundDateChooser() {
		if (_fundDateChooser == null) {
			try {
				_fundDateChooser = new JDateChooser(new Date(),DISPLAY_DATE_FORMAT);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _fundDateChooser;
	}

	private JTextField getRFEE_SUBSET_PTR() {
		if (_fundRFEE_SUBSET_PTR == null) {
			try {
				doc = new WizardCustomDocument(
				        WizardCustomDocument.ALPHANUMERIC_SLASH, 16);
				_fundRFEE_SUBSET_PTR = new JTextField();
				_fundRFEE_SUBSET_PTR.setName("RFEE_SUBSET_PTR");
				_fundRFEE_SUBSET_PTR.setDocument(doc);
				_fundRFEE_SUBSET_PTR.setText("N/A");
			} catch (java.lang.Throwable _fundExc) {

				handleException(_fundExc);
			}
		}
		return _fundRFEE_SUBSET_PTR;
	}

	private JDateChooser getHARD_CLOSE_EFF_DATE() {
		if (_fundHARD_CLOSE_EFF_DATE == null) {
			try {
				_fundHARD_CLOSE_EFF_DATE = new JDateChooser(getMaxDate(),DISPLAY_DATE_FORMAT);
				_fundHARD_CLOSE_EFF_DATE.setMaxSelectableDate(getMaxDate());
				_fundHARD_CLOSE_EFF_DATE.setName("HARD_CLOSE_EFF_DATE");
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _fundHARD_CLOSE_EFF_DATE;
	}
	
	private JTextField getHARD_CLOSE_ORIGINATOR_CODE() {
		if (_fundHARD_CLOSE_ORIGINATOR_CODE == null) {
			try {
				doc = new WizardCustomDocument(
				        WizardCustomDocument.ALPHANUMERIC_DATA, 8);
				_fundHARD_CLOSE_ORIGINATOR_CODE = new JTextField();
				_fundHARD_CLOSE_ORIGINATOR_CODE.setName("HARD_CLOSE_ORIGINATOR_CODE");
				_fundHARD_CLOSE_ORIGINATOR_CODE.setDocument(doc);
			} catch (java.lang.Throwable _fundExc) {

				handleException(_fundExc);
			}
		}
		return _fundHARD_CLOSE_ORIGINATOR_CODE;
	}
	
	private JTextField getHARD_CLOSE_MEMO_CODE() {
		if (_fundHARD_CLOSE_MEMO_CODE == null) {
			try {
				doc = new WizardCustomDocument(
				        WizardCustomDocument.ALPHANUMERIC_DATA, 2);
				_fundHARD_CLOSE_MEMO_CODE = new JTextField();
				_fundHARD_CLOSE_MEMO_CODE.setName("HARD_CLOSE_MEMO_CODE");
				_fundHARD_CLOSE_MEMO_CODE.setDocument(doc);
			} catch (java.lang.Throwable _fundExc) {

				handleException(_fundExc);
			}
		}
		return _fundHARD_CLOSE_MEMO_CODE;
	}

	private JComboBox getHARD_CLOSE_SUCCESSOR_FUND() {
		if (_fundHARD_CLOSE_SUCCESSOR_FUND == null) {
			try {
				_fundHARD_CLOSE_SUCCESSOR_FUND = new JComboBox();
				_fundHARD_CLOSE_SUCCESSOR_FUND.setName("HARD_CLOSE_SUCCESSOR_FUND");
				_fundHARD_CLOSE_SUCCESSOR_FUND.setEditable(false);
				_fundHARD_CLOSE_SUCCESSOR_FUND.addItemListener(this);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundHARD_CLOSE_SUCCESSOR_FUND;
	}

	private JDateChooser getLIQUIDATION_EFF_DATE() {
		if (_fundLIQUIDATION_EFF_DATE == null) {
			try {
				_fundLIQUIDATION_EFF_DATE = new JDateChooser(getMaxDate(),DISPLAY_DATE_FORMAT);
				_fundLIQUIDATION_EFF_DATE.setMaxSelectableDate(getMaxDate());
				_fundLIQUIDATION_EFF_DATE.setName("LIQUIDATION_EFF_DATE");
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _fundLIQUIDATION_EFF_DATE;
	}
	
	private JTextField getLIQUIDATION_ORIGINATOR_CODE() {
		if (_fundLIQUIDATION_ORIGINATOR_CODE == null) {
			try {
				doc = new WizardCustomDocument(
				        WizardCustomDocument.ALPHANUMERIC_DATA, 8);
				_fundLIQUIDATION_ORIGINATOR_CODE = new JTextField();
				_fundLIQUIDATION_ORIGINATOR_CODE.setName("LIQUIDATION_ORIGINATOR_CODE");
				_fundLIQUIDATION_ORIGINATOR_CODE.setDocument(doc);
			} catch (java.lang.Throwable _fundExc) {

				handleException(_fundExc);
			}
		}
		return _fundLIQUIDATION_ORIGINATOR_CODE;
	}
	
	private JTextField getLIQUIDATION_MEMO_CODE() {
		if (_fundLIQUIDATION_MEMO_CODE == null) {
			try {
				doc = new WizardCustomDocument(
				        WizardCustomDocument.ALPHANUMERIC_DATA, 2);
				_fundLIQUIDATION_MEMO_CODE = new JTextField();
				_fundLIQUIDATION_MEMO_CODE.setName("LIQUIDATION_MEMO_CODE");
				_fundLIQUIDATION_MEMO_CODE.setDocument(doc);
			} catch (java.lang.Throwable _fundExc) {

				handleException(_fundExc);
			}
		}
		return _fundLIQUIDATION_MEMO_CODE;
	}
	
	private JComboBox getLIQUIDATION_SUCCESSOR_FUND() {
		if (_fundLIQUIDATION_SUCCESSOR_FUND == null) {
			try {
				_fundLIQUIDATION_SUCCESSOR_FUND = new JComboBox();
				_fundLIQUIDATION_SUCCESSOR_FUND.setName("LIQUIDATION_SUCCESSOR_FUND");
				_fundLIQUIDATION_SUCCESSOR_FUND.setEditable(false);
				_fundLIQUIDATION_SUCCESSOR_FUND.addItemListener(this);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundLIQUIDATION_SUCCESSOR_FUND;
	}
	
	/**
	 * Method getFundEffctDate
	 *
	 * @return
	 */

	private HyperLinkLabel getFundEffctDate() {

		if (_fundFundEffctDate == null) {
			try {
				_fundFundEffctDate = new HyperLinkLabel("Fund Effective Date",
				        _parent,
				        helpPath+"#FUND_EFF_DT");
				_fundFundEffctDate.setName("FundEffctDate");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundFundEffctDate;
	}

	/**
	 * Method getFundFamilyLabel
	 *
	 * @return
	 */

	private HyperLinkLabel getFundFamilyLabel() {

		if (_fundFundFamilyLabel == null) {
			try {
				_fundFundFamilyLabel = new HyperLinkLabel("Fund Family",
				        _parent,
				        helpPath+"#FUND_FAMILY");
				_fundFundFamilyLabel.setName("FundFamilyLabel");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundFundFamilyLabel;
	}

	/**
	 * Method getFundNameLbl
	 *
	 * @return
	 */

	private HyperLinkLabel getFundNameLbl() {

		if (_fundFundNameLbl == null) {
			try {
				_fundFundNameLbl = new HyperLinkLabel("Fund Name", _parent,
				        helpPath+"#FUND_NAME");
			} catch (java.lang.Throwable _fundExc) {

				handleException(_fundExc);
			}
		}
		return _fundFundNameLbl;
	}

	/**
	 * Method getFundstgLbl
	 *
	 * @return
	 */

	private HyperLinkLabel getFundstgLbl() {

		if (_fundFundstgLbl == null) {
			try {
				_fundFundstgLbl = new HyperLinkLabel("Fund Strategy", _parent,
				        helpPath+"#FUND_STRATEGY");
				_fundFundstgLbl.setName("FundstgLbl");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundFundstgLbl;
	}
	
	private HyperLinkLabel _fundFundStatusLbl;
	private HyperLinkLabel _fundTermdateLbl;
	private HyperLinkLabel _newBusTermDateLbl;
	
	private HyperLinkLabel getFundStatusLbl() {

		if (_fundFundStatusLbl == null) {
			try {
				_fundFundStatusLbl = new HyperLinkLabel("Fund Status", _parent,
				        helpPath+"#FUND_STATUS");
				_fundFundStatusLbl.setName("fundStatusLbl");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundFundStatusLbl;
	}
	
	private HyperLinkLabel getFundTermDateLbl() {

		if (_fundTermdateLbl == null) {
			try {
				_fundTermdateLbl = new HyperLinkLabel("Fund Termintion Date", _parent,
				        helpPath+"#FUND_TERM_DT");
				_fundTermdateLbl.setName("fundTermDateLbl");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundTermdateLbl;
	}
	
	private HyperLinkLabel getNewBusTermDateLbl() {

		if (_newBusTermDateLbl == null) {
			try {
				_newBusTermDateLbl = new HyperLinkLabel("New Business Termination Date", _parent,
				        helpPath+"#NEW_BUS_TERM_DT");
				_newBusTermDateLbl.setName("newBusTermDateLbl");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _newBusTermDateLbl;
	}

	/**
	 * Method getFundTypeLbl
	 *
	 * @return
	 */

	private HyperLinkLabel getFundTypeLbl() {

		if (_fundFundTypeLbl == null) {
			try {
				_fundFundTypeLbl = new HyperLinkLabel("Fund Type", _parent,
				        helpPath+"#FUND_TYPE");
				_fundFundTypeLbl.setName("FundTypeLbl");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundFundTypeLbl;
	}

	/**
	 * Method getGridFormat
	 *
	 * @return
	 */

	private JRadioButton getGridFormat() {

		if (_fundGridFormat == null) {
			try {
				_fundGridFormat = new JRadioButton("Grid Format");
				_fundGridFormat.setName("GridFormat");
				_fundGridFormat
				        .setToolTipText("Bypass the questions, and use the grid to add the new fund(s)");
				_fundGridFormat.addActionListener(this);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundGridFormat;
	}

	/**
	 * Method getMainScroll
	 *
	 * @return
	 */

	private JScrollPane getMainScroll() {

		if (_fundMainScroll == null) {
			try {
				_fundMainScroll = new JScrollPane(getFundMainPanel());
				_fundMainScroll.setName("MainScroll");
				_fundMainScroll.getViewport().setScrollMode(
				        JViewport.BACKINGSTORE_SCROLL_MODE);
				// WMABASEIXI-3501 - scroll to top
				SwingUtilities.invokeLater(new Runnable() {
					public void run() {
						_fundMainScroll.getVerticalScrollBar().setValue(0);
					}
				});
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundMainScroll;
	}

	private JPanel getFundMainPanel() {
		if (_fundMainPanel == null) {
			try {
				_fundMainPanel = PanelBuilderFactory.createPanel(getClass()
				        .getResource("FundMainPage_Main.pls.txt"),
				        initMainMap());
				_fundMainPanel.setName("PanelInScroll");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _fundMainPanel;
	}

	private Map<String, Object> initMainMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("compCodeLbl", getProc_Comp_Lbl());
		compMap.put("compCodeText", getPROC_COMP());

		compMap.put("fundNameLbl", getFundNameLbl());
		compMap.put("fundNameText", getFUND_NAME());

		compMap.put("abbrNameLbl", getAbrFundNameLbl1());
		compMap.put("abbrNameText", getABR_FUND_NAME());

		compMap.put("fundTypeTextPane", getFundTypeTextPane());
		compMap.put("fundTypeLbl", getFundTypeLbl());
		compMap.put("fundTypeCombo", getFUND_TYPE());

		compMap.put("fundNumTextPane", getFundNumTextPane());
		compMap.put("fundNumText", getFUND_NUMBER());

		compMap.put("fundEffTextPane", getFundEffTextPane());
		compMap.put("fundEffLbl", getFundEffctDate());
		compMap.put("fundEffDate", getFundDateChooser());

		compMap.put("qualIndTextPane", getQualIndTextPane());
		compMap.put("qualIndLbl", getTaxstatusLbl());
		compMap.put("qualIndCombo", getTAX_STATUS());

		compMap.put("fundFamilyTextPane", getFundFamilyTextPane());
		compMap.put("fundFamilyLbl", getFundFamilyLabel());
		compMap.put("fundFamilyCodeText", getFUND_FAMILY_CODE());
		//compMap.put("fundFamilyNameText", getFUND_FAMILY_NAME());

		compMap.put("fundStratTextPane", getFundStratTextPane());
		compMap.put("fundStratLbl", getFundstgLbl());
		compMap.put("fundStratCodeText", getFUND_STARTEGY_CODE());
		//compMap.put("fundStratNameText", getFUND_STARTEGY_NAME());
		
		compMap.put("fundStatusTextPane", getFundStatusTextPane());
		compMap.put("fundStatusLbl", getFundStatusLbl());
		compMap.put("fundStatusText", getFUND_STATUS());
		
		compMap.put("fundTermDateTextPane", getFundTerminationDateTextPane());
		compMap.put("fundTermDateLbl", getFundTermDateLbl());
		compMap.put("fundTermDate", getFundTermDate());
		
		compMap.put("newBusTermDateTextPane", getNewBusTermDateTextPane());
		compMap.put("newBusTermDateLbl", getNewBusTermDateLbl());
		compMap.put("newBusTermDate", getNewBusTermDate());

		compMap.put("rebalTextPane", getRebalTextPane());
		compMap.put("rebalLbl", getRebalLbl());
		compMap.put("rebalCBox", getREBAL());

		compMap.put("rFEESubsetTextPane", getRFEESubsetTextPane());
		compMap.put("rFEESubsetPtrLbl1", getRFEESubsetPtrLbl1());
		compMap.put("rFEESubsetText", getRFEE_SUBSET_PTR());

		compMap.put("hardCloseEffDtTextPane", getHardCloseEffDtTextPane());
		compMap.put("hardCloseEffDtLbl", getHardCloseEffDtLbl());
		compMap.put("hardCloseEffDate", getHARD_CLOSE_EFF_DATE());

		compMap.put("hardCloseOrigCodeTextPane", getHardCloseOrigCodeTextPane());
		compMap.put("hardCloseOrigCodeLbl", getHardCloseOrigCodeLbl1());
		compMap.put("hardCloseOrigCodeText", getHARD_CLOSE_ORIGINATOR_CODE());

		compMap.put("hardCloseMemoCodeTextPane", getHardCloseMemoCodeTextPane());
		compMap.put("hardCloseMemoCodeLbl", getHardCloseMemoCodeLbl1());
		compMap.put("hardCloseMemoCodeText", getHARD_CLOSE_MEMO_CODE());

		compMap.put("hardCloseSuccFundTextPane", getHardCloseSuccFundTextPane());
		compMap.put("hardCloseSuccFundLbl", getHardCloseSuccFundLbl1());
		compMap.put("hardCloseSuccFundText", getHARD_CLOSE_SUCCESSOR_FUND());

		compMap.put("liquidationEffDtTextPane", getLiquidationEffDtTextPane());
		compMap.put("liquidationEffDtLbl", getLiquidationEffDtLbl1());
		compMap.put("liquidationEffDate", getLIQUIDATION_EFF_DATE());

		compMap.put("liquidationOrigCodeTextPane", getLiquidationOrigCodeTextPane());
		compMap.put("liquidationOrigCodeLbl", getLiquidationOrigCodeLbl1());
		compMap.put("liquidationOrigCodeText", getLIQUIDATION_ORIGINATOR_CODE());

		compMap.put("liquidationMemoCodeTextPane", getLiquidationMemoCodeTextPane());
		compMap.put("liquidationMemoCodeLbl", getLiquidationMemoCodeLbl1());
		compMap.put("liquidationMemoCodeText", getLIQUIDATION_MEMO_CODE());

		compMap.put("liquidationSuccFundTextPane", getLiquidationSuccFundTextPane());
		compMap.put("liquidationSuccFundLbl", getLiquidationSuccFundLbl1());
		compMap.put("liquidationSuccFundText", getLIQUIDATION_SUCCESSOR_FUND());

		return compMap;
	}

	private JTextPane getFundNumTextPane() {
		if (_fundNumTextPane == null) {
			_fundNumTextPane = new JTextPane();
			_fundNumTextPane
			        .setText("Enter a Fund Number to identify the new fund you are adding. "
			                + "\nThe field has been preset to the first available Fund Number. ");
			_fundNumTextPane.setEditable(false);
		}
		return _fundNumTextPane;
	}

	private JTextPane getRebalTextPane() {
		if (_rebalTextPane == null) {
			_rebalTextPane = new JTextPane();
			_rebalTextPane
			        .setText("The Asset rebalancing function automatically rebalances funds at predetermined times on a monthly, quarterly, semi-annual, or annual basis by the percents you establish. "
			                + "\nWill this fund participate in Rebalancing? ");
			_rebalTextPane.setEditable(false);
		}
		return _rebalTextPane;
	}

	private JTextPane getFundStratTextPane() {
		if (_fundStratTextPane == null) {
			_fundStratTextPane = new JTextPane();
			_fundStratTextPane
			        .setText("Fund Strategy defines a group of investment funds under a common investment goal. "
							+ "\nEnter the Fund Strategy code if a common strategy is required for this fund. ");
			_fundStratTextPane.setEditable(false);
		}
		return _fundStratTextPane;
	}

	private JTextPane getFundFamilyTextPane() {
		if (_fundFamilyTextPane == null) {
			_fundFamilyTextPane = new JTextPane();
			_fundFamilyTextPane
			        .setText("Fund Family defines a group of investments funds and can be used to vary accounting by the investing funds. "
							+ "\nEnter the Fund Family code to which this fund belongs. ");
			_fundFamilyTextPane.setEditable(false);
		}
		return _fundFamilyTextPane;
	}

	private JTextPane getQualIndTextPane() {
		if (_qualIndTextPane == null) {
			_qualIndTextPane = new JTextPane();
			_qualIndTextPane
			        .setText("The calculation of gain due to distribution is based on the contract having a qualified or non-qualified tax status. "
			                + "\nIs this fund Qualified or Non-Qualified? ");
			_qualIndTextPane.setEditable(false);
		}
		return _qualIndTextPane;
	}

	private JTextPane getFundTerminationDateTextPane() {
		if (_fundTermDateTextPane == null) {
			_fundTermDateTextPane = new JTextPane();
			_fundTermDateTextPane
			        .setText("What is the Termination Date for this fund? ");
			_fundTermDateTextPane.setEditable(false);
		}
		return _fundTermDateTextPane;
	}
	
	private JTextPane getNewBusTermDateTextPane() {
		if (_newBusTermDateTextPane == null) {
			_newBusTermDateTextPane = new JTextPane();
			_newBusTermDateTextPane
			        .setText("What is the New Business Termination Date? ");
			_newBusTermDateTextPane.setEditable(false);
		}
		return _newBusTermDateTextPane;
	}
	
	private JTextPane getFundStatusTextPane() {
		if (_fundStatusTextPane == null) {
			_fundStatusTextPane = new JTextPane();
			_fundStatusTextPane
			        .setText("What is the Fund Status? ");
			_fundStatusTextPane.setEditable(false);
		}
		return _fundStatusTextPane;
	}
	
	private JTextPane getFundEffTextPane() {
		if (_fundEffTextPane == null) {
			_fundEffTextPane = new JTextPane();
			_fundEffTextPane
			        .setText("What is the first date this fund will be available for investments? ");
			_fundEffTextPane.setEditable(false);
		}
		return _fundEffTextPane;
	}

	private JTextPane getFundTypeTextPane() {
		if (_fundTypeTextPane == null) {
			_fundTypeTextPane = new JTextPane();
			_fundTypeTextPane
			        .setText("Unique administrative processing occurs for various types of funds, such as Loan Funds,Money Funds, Fixed Funds, Variable Funds, etc."
			                + " Select the Fund Type to be added. ");
			_fundTypeTextPane.setEditable(false);
		}
		return _fundTypeTextPane;
	}

	private HyperLinkLabel getRFEESubsetPtrLbl1() {

		if (_fundRFEESubsetPtrLbl1 == null) {
			try {
				_fundRFEESubsetPtrLbl1 = new HyperLinkLabel("RFEE Subset Pointer", _parent,
				        helpPath+"#RFEE_SUBSET_PTR");
				_fundRFEESubsetPtrLbl1.setName("RFEESubsetLbl");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundRFEESubsetPtrLbl1;
	}
	
	private HyperLinkLabel getHardCloseEffDtLbl() {

		if (_fundHardCloseEffDtLbl1 == null) {
			try {
				_fundHardCloseEffDtLbl1 = new HyperLinkLabel("Hard Close Effective Date", _parent,
				        helpPath+"#HARD_CLOSE_EFF_DATE");
				_fundHardCloseEffDtLbl1.setName("HardCloseEffDtLbl1");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundHardCloseEffDtLbl1;
	}
	
	private HyperLinkLabel getHardCloseOrigCodeLbl1() {

		if (_fundHardCloseOrigCodeLbl1 == null) {
			try {
				_fundHardCloseOrigCodeLbl1 = new HyperLinkLabel("Hard Close Originator Code", _parent,
				        helpPath+"#HARD_CLOSE_ORIGINATOR_CODE");
				_fundHardCloseOrigCodeLbl1.setName("HardCloseOrigCodeLbl1");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundHardCloseOrigCodeLbl1;
	}
	
	private HyperLinkLabel getHardCloseMemoCodeLbl1() {

		if (_fundHardCloseMemoCodeLbl1 == null) {
			try {
				_fundHardCloseMemoCodeLbl1 = new HyperLinkLabel("Hard Close Memo Code", _parent,
				        helpPath+"#HARD_CLOSE_MEMO_CODE");
				_fundHardCloseMemoCodeLbl1.setName("HardCloseMemoCodeLbl1");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundHardCloseMemoCodeLbl1;
	}
	
	private HyperLinkLabel getHardCloseSuccFundLbl1() {

		if (_fundHardCloseSuccFundLbl1 == null) {
			try {
				_fundHardCloseSuccFundLbl1 = new HyperLinkLabel("Hard Close Successor Fund", _parent,
				        helpPath+"#HARD_CLOSE_SUCCESSOR_FUND");
				_fundHardCloseSuccFundLbl1.setName("HardCloseSuccFundLbl1");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundHardCloseSuccFundLbl1;
	}
	
	private HyperLinkLabel getLiquidationEffDtLbl1() {

		if (_fundLiquidationEffDtLbl1 == null) {
			try {
				_fundLiquidationEffDtLbl1 = new HyperLinkLabel("Liquidation Effective Date", _parent,
				        helpPath+"#LIQUIDATION_EFF_DATE");
				_fundLiquidationEffDtLbl1.setName("LiquidationEffDtLbl1");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundLiquidationEffDtLbl1;
	}
	
	private HyperLinkLabel getLiquidationOrigCodeLbl1() {

		if (_fundLiquidationOrigCodeLbl1 == null) {
			try {
				_fundLiquidationOrigCodeLbl1 = new HyperLinkLabel("Liquidation Origionator Code", _parent,
				        helpPath+"#LIQUIDATION_ORIGINATOR_CODE");
				_fundLiquidationOrigCodeLbl1.setName("LiquidationOrigCodeLbl1");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundLiquidationOrigCodeLbl1;
	}
	
	private HyperLinkLabel getLiquidationMemoCodeLbl1() {

		if (_fundLiquidationMemoCodeLbl1 == null) {
			try {
				_fundLiquidationMemoCodeLbl1 = new HyperLinkLabel("Liquidation Memo Code", _parent,
				        helpPath+"#LIQUIDATION_MEMO_CODE");
				_fundLiquidationMemoCodeLbl1.setName("LiquidationMemoCodeLbl1");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundLiquidationMemoCodeLbl1;
	}
	
	private HyperLinkLabel getLiquidationSuccFundLbl1() {

		if (_fundLiquidationSuccFundLbl1 == null) {
			try {
				_fundLiquidationSuccFundLbl1 = new HyperLinkLabel("Liquidation Successor Fund", _parent,
				        helpPath+"#LIQUIDATION_SUCCESSOR_FUND");
				_fundLiquidationSuccFundLbl1.setName("LiquidationSuccFundLbl1");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundLiquidationSuccFundLbl1;
	}

	private JTextPane getRFEESubsetTextPane() {
		if (_fundRFEESubsetTextPane == null) {
			_fundRFEESubsetTextPane = new JTextPane();
			_fundRFEESubsetTextPane
			        .setText("Enter the RFEE Subset Pointer to T125X table");
			_fundRFEESubsetTextPane.setEditable(false);
		}
		return _fundRFEESubsetTextPane;
	}
	
	private JTextPane getHardCloseEffDtTextPane() {
		if (_fundHardCloseEffDtTextPane == null) {
			_fundHardCloseEffDtTextPane = new JTextPane();
			_fundHardCloseEffDtTextPane
			        .setText("Enter the Hard Close Effective Date");
			_fundHardCloseEffDtTextPane.setEditable(false);
		}
		return _fundHardCloseEffDtTextPane;
	}
	
	private JTextPane getHardCloseOrigCodeTextPane() {
		if (_fundHardCloseOrigCodeTextPane == null) {
			_fundHardCloseOrigCodeTextPane = new JTextPane();
			_fundHardCloseOrigCodeTextPane
			        .setText("Enter the Hard Close Originator Code");
			_fundHardCloseOrigCodeTextPane.setEditable(false);
		}
		return _fundHardCloseOrigCodeTextPane;
	}
	
	private JTextPane getHardCloseMemoCodeTextPane() {
		if (_fundHardCloseMemoCodeTextPane == null) {
			_fundHardCloseMemoCodeTextPane = new JTextPane();
			_fundHardCloseMemoCodeTextPane
			        .setText("Enter the Hard Close Memo Code");
			_fundHardCloseMemoCodeTextPane.setEditable(false);
		}
		return _fundHardCloseMemoCodeTextPane;
	}
	
	private JTextPane getHardCloseSuccFundTextPane() {
		if (_fundHardCloseSuccFundTextPane == null) {
			_fundHardCloseSuccFundTextPane = new JTextPane();
			_fundHardCloseSuccFundTextPane
			        .setText("Select the Hard Close Successor Fund");
			_fundHardCloseSuccFundTextPane.setEditable(false);
		}
		return _fundHardCloseSuccFundTextPane;
	}
	
	private JTextPane getLiquidationEffDtTextPane() {
		if (_fundLiquidationEffDtTextPane == null) {
			_fundLiquidationEffDtTextPane = new JTextPane();
			_fundLiquidationEffDtTextPane
			        .setText("Enter the Liquidation Effective Date");
			_fundLiquidationEffDtTextPane.setEditable(false);
		}
		return _fundLiquidationEffDtTextPane;
	}
	
	private JTextPane getLiquidationOrigCodeTextPane() {
		if (_fundLiquidationOrigCodeTextPane == null) {
			_fundLiquidationOrigCodeTextPane = new JTextPane();
			_fundLiquidationOrigCodeTextPane
			        .setText("Enter the Liquidation Originator Code");
			_fundLiquidationOrigCodeTextPane.setEditable(false);
		}
		return _fundLiquidationOrigCodeTextPane;
	}
	
	private JTextPane getLiquidationMemoCodeTextPane() {
		if (_fundLiquidationMemoCodeTextPane == null) {
			_fundLiquidationMemoCodeTextPane = new JTextPane();
			_fundLiquidationMemoCodeTextPane
			        .setText("Enter the Liquidation Memo Code");
			_fundLiquidationMemoCodeTextPane.setEditable(false);
		}
		return _fundLiquidationMemoCodeTextPane;
	}
	
	private JTextPane getLiquidationSuccFundTextPane() {
		if (_fundLiquidationSuccFundTextPane == null) {
			_fundLiquidationSuccFundTextPane = new JTextPane();
			_fundLiquidationSuccFundTextPane
			        .setText("Select the Liquidation Successor Fund");
			_fundLiquidationSuccFundTextPane.setEditable(false);
		}
		return _fundLiquidationSuccFundTextPane;
	}

	/**
	 * Method getPROC_COMP
	 *
	 * @return
	 */

	private JLabel getPROC_COMP() {

		if (_fundPROC_COMP == null) {
			try {
				_fundPROC_COMP = new JLabel();
				_fundPROC_COMP.setName("PROC_COMP");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundPROC_COMP;
	}

	/**
	 * Method getProc_Comp_Lbl
	 *
	 * @return
	 */

	private HyperLinkLabel getProc_Comp_Lbl() {

		if (_fundProc_Comp_Lbl == null) {
			try {
				_fundProc_Comp_Lbl = new HyperLinkLabel("Processing Company",
				        _parent,
				        helpPath+"#COMPANY_CODE");
				_fundProc_Comp_Lbl.setName("Proc_Comp_Lbl");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundProc_Comp_Lbl;
	}

	/**
	 * Method getPROJECT_NAME_CMB
	 *
	 * @return
	 */

	private JComboBox getPROJECT_NAME_CMB() {

		if (_fundPROJECT_NAME_CMB == null) {
			try {
				_fundPROJECT_NAME_CMB = new JComboBox();
				_fundPROJECT_NAME_CMB.setName("PROJECT_NAME_CMB");
				_fundPROJECT_NAME_CMB.setEditable(true);
				// WMA TT SPR# 618 - Use custom editor for project name
				_fundPROJECT_NAME_CMB.setEditor(new CscProjectComboBoxEditor());
				_fundPROJECT_NAME_CMB.addItemListener(new ItemListener() {
					public void itemStateChanged(ItemEvent e) {
						if ((e != null) && (e.getStateChange() == ItemEvent.SELECTED)) {
							JComboBox cb = (JComboBox) e.getSource();
							String newItem = ((String) cb.getSelectedItem()).trim()
							        .toUpperCase();
								cb.setSelectedItem(newItem);
						}
					}
				});
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundPROJECT_NAME_CMB;
	}

	/**
	 * Method getQuesFormat
	 *
	 * @return
	 */

	private JRadioButton getQuesFormat() {

		if (_fundQuesFormat == null) {
			try {
				_fundQuesFormat = new JRadioButton("Question Format");
				_fundQuesFormat.setName("QuesFormat");
				_fundQuesFormat
				        .setToolTipText("Add the first fund by answering the questions, and the remaining funds using the grid");
				_fundQuesFormat.addActionListener(this);
				_fundQuesFormat.setSelected(true);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundQuesFormat;
	}

	/**
	 * Method getREBAL
	 *
	 * @return
	 */

	private JCheckBox getREBAL() {

		if (_fundREBAL == null) {
			try {
				_fundREBAL = new JCheckBox();
				_fundREBAL.setName("REBAL");
				_fundREBAL.addItemListener(this);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundREBAL;
	}

	/**
	 * Method getRebalLbl
	 *
	 * @return
	 */

	private HyperLinkLabel getRebalLbl() {

		if (_fundRebalLbl == null) {
			try {
				_fundRebalLbl = new HyperLinkLabel("Rebalancing", _parent,
				        helpPath+"#REBALANCING_IND");
				_fundRebalLbl.setName("RebalLbl");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundRebalLbl;
	}

	/**
	 * Method getTAX_STATUS
	 *
	 * @return
	 */

	private JComboBox getTAX_STATUS() {

		if (_fundTAX_STATUS == null) {
			try {
				_fundTAX_STATUS = new JComboBox();
				_fundTAX_STATUS.setName("TAX_STATUS");
				_fundTAX_STATUS.setEditable(false);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundTAX_STATUS;
	}

	/**
	 * Method getTaxstatusLbl
	 *
	 * @return
	 */

	private HyperLinkLabel getTaxstatusLbl() {

		if (_fundTaxstatusLbl == null) {
			try {
				_fundTaxstatusLbl = new HyperLinkLabel("Tax Status", _parent,
				        helpPath+"#TAX_STATUS");
				_fundTaxstatusLbl.setName("TaxstatusLbl");
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return _fundTaxstatusLbl;
	}

	/**
	 * Method initialize
	 */

	public void initialize() {

		maxFundNum = ClientConfig.getInstance().getMaxFundNumber();

		try {
			getFundScroll();
		} catch (java.lang.Throwable _fundExc) {
			handleException(_fundExc);
		}
	}

	/**
	 * @return Returns the _fundScroll.
	 */
	public JScrollPane getFundScroll() {
		if (_fundScroll == null) {
			_fundScroll = new JScrollPane(getFundPanel());
		}
		return _fundScroll;
	}

	/**
	 * @return Returns the _fundPanel.
	 */
	public JPanel getFundPanel() {
		if (_fundPanel == null) {
			_fundPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("FundMainPage.pls.txt"), initMap());
		}
		return _fundPanel;
	}

	protected Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("topTextPane", getTopTextPane());

		compMap.put("quesRadio", getQuesFormat());
		compMap.put("gridRadio", getGridFormat());
		compMap.put("radioGroup", getRadioGroup());

		compMap.put("projNameCombo", getPROJECT_NAME_CMB());
		
		compMap.put("favCBox", getFavCB());

		compMap.put("mainPanel", getMainScroll());

		compMap.put("bottomTextPane", getBottomTextPane());

		compMap.put("commandPanel1", getCommandPanel1());
		compMap.put("commandPanel2", getCommandPanel2());

		return compMap;
	}

	private JTextPane getTopTextPane() {
		if (_fundTopTextPane == null) {
			_fundTopTextPane = new JTextPane();
			_fundTopTextPane
			        .setText("This page allows you to enter basic information to add a new fund."
			                + "\nThe answer to the these questions will update the Fund Information Table (T009X)."
			                + "\nThe fund(s) may be added using either the 'Question' format or the 'Grid' format."
			                + "\nYou can hold your mouse over the radio buttons below for more explanation.");
			_fundTopTextPane.setEditable(false);
		}
		return _fundTopTextPane;
	}

	private JTextPane getBottomTextPane() {
		if (_fundBottomTextPane == null) {
			_fundBottomTextPane = new JTextPane();
			_fundBottomTextPane
			        .setText("Once you have completed your input, press 'Finish' to save your changes and exit the Wizard, or press one of the other buttons below. "
			                + "\n\nYou can hold your mouse over each button to see an explanation.");
			_fundBottomTextPane.setEditable(false);
		}
		return _fundBottomTextPane;
	}

	private ButtonGroup getRadioGroup() {
		if (_fundSelectFormat == null) {
			_fundSelectFormat = new ButtonGroup();
			_fundSelectFormat.add(getQuesFormat());
			_fundSelectFormat.add(getGridFormat());
		}
		return _fundSelectFormat;
	}

	protected JPanel getCommandPanel1() {

		if (_fundCommandPanel1 == null) {
			try {
				Map<String, Object> compMap = new HashMap<String, Object>();

				compMap.put("addFundButton", get_addFundsButton());
				compMap.put("deleteFundButton", get_deleteFundButton());
				compMap.put("addFavButton", get_addFavCodesButton());
				compMap.put("tblUpdInfoButton", get_tblUpdInfoButton());

				_fundCommandPanel1 = PanelBuilderFactory
				        .createPanel(getClass().getResource(
				                "FundMainPage_Commands1.pls.txt"), compMap);
				_fundCommandPanel1.setName("CommandPanel1");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _fundCommandPanel1;
	}

	protected JPanel getCommandPanel2() {

		if (_fundCommandPanel2 == null) {
			try {
				Map<String, Object> compMap = new HashMap<String, Object>();

				compMap.put("resetButton", getResetBut());
				compMap.put("backButton", getBackBut());
				compMap.put("cancelButton", getCancelBut());
				compMap.put("finishButton", getFinishBut());

				_fundCommandPanel2 = PanelBuilderFactory.createPanel(getClass()
				        .getResource("ResetBackFinish.pls.txt"), compMap);
				_fundCommandPanel2.setName("CommandPanel2");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _fundCommandPanel2;
	}

	/**
	 * Method actionPerformed
	 *
	 * @param ae
	 */

	public void actionPerformed(ActionEvent ae) {

		String msg = "OK";
		boolean firstRow = false;

		if (ae.getSource().equals(_addFundsButton)) {
			if (_fundQuesFormat.isSelected()) {
				msg = isInputComplete();
				firstRow = true;
			}
			if (msg.equals("OK")) {
				if (fundTable == null)
					createTable(firstRow);
				fundTable.insertAtEnd();
				_fundGridFormat.setSelected(true);
			} else {
				CscModalDialog.showError(msg, "Add New Fund Wizard");
			}
		}
		
		else if (ae.getSource().equals(_deleteFundButton)) {
			if (fundTable.getSelectedRowCount() > 0) {
				fundTable.deleteRows();
			}
		}

		else if (ae.getSource().equals(_fundQuesFormat)) {
			if (fundTable != null) {
				if (((WizTableModel) fundTable.getCscModel()).isDirty()) {
					int response = CscModalDialog.askYesNo("WARNING: Any change(s) made in the Grid Format will be lost.\nDo you want to switch to the Question Format?",
							"Changes Will Be Lost", CscModalDialog.WARNING_MESSAGE);
					if ( response != CscModalDialog.OPTION_YES ) {
						_fundQuesFormat.setSelected(false);
						_fundGridFormat.setSelected(true);
						return;
					}
				}
				fundTable.getCscModel().cleanup();
				fundTable = null;
			}
			getMainScroll().setViewportView(getFundMainPanel());
			/*
			if (favTable != null) {
				if (((WizTableModel) favTable.getCscModel()).isDirty()
				        || getFavCB().isSelected()) {
					get_addFavCodesButton().setEnabled(true);
				}
			} else if (getFavCB().isSelected()) {
				get_addFavCodesButton().setEnabled(true);

			} else {
				get_addFavCodesButton().setEnabled(false);
			}
			*/
			_addFundsButton.setText("Add More Funds");
			_addFundsButton.setToolTipText("Add additional funds in a grid format");
			_deleteFundButton.setVisible(false);
		}

		else if (ae.getSource().equals(_fundGridFormat)) {
			//get_addFavCodesButton().setEnabled(true);
			createTable(true);
		}

		else if (ae.getSource().equals(_tblUpdInfoButton)) {
			_inter.getMainScroll().setViewportView(
			        _inter.getTblUpdatePage().get_tblUpdPanel());
		}

		else if (ae.getSource().equals(_finishButton)) {
			finish();
		}

		else if (ae.getSource().equals(_resetButton)) {
			try {
				if (_fundQuesFormat.isSelected()) {
					resetFields();
					if (fundTable != null) {
						fundTable.getCscModel().cleanup();
						fundTable = null;
					}
				} else {
					fundTable.getCscModel().cleanup();
					fundTable = null;
					createTable(true);
				}
			} catch (Exception e) {
				handleException(e);
			}
		}

		else if (ae.getSource().equals(_cancelButton)) {
			int userResponse = CscModalDialog.askYesNo("Do you want to cancel the wizard?", "Cancel Wizard", CscModalDialog.QUESTION_MESSAGE);
			if (userResponse == CscModalDialog.OPTION_YES) {
				_inter.dispose();
				_inter = null;
			}
		}

		else if (ae.getSource().equals(_addFavCodesButton)) {
			_inter.getMainScroll().setViewportView(
			        _inter.getFAVPage().get_favPanel());
			favTable = (_inter.getFAVPage()).getFavTable();
		}

		else if (ae.getSource().equals(favCB)) {
			if (getFavCB().isSelected()) {
				get_addFavCodesButton().setEnabled(true);
			} else {
				get_addFavCodesButton().setEnabled(false);
			}
		}

	}

	private void createTable(boolean firstRow) {
		try {
			_addFundsButton.setText("Add Fund");
			_addFundsButton.setToolTipText("Add a fund to the grid");
			_deleteFundButton.setVisible(true);
			_deleteFundButton.setEnabled(false);
			fundTable = new FundTableManager(_parent, columnNames).buildTable(
			        buildTableData(firstRow), FUND_TBL_NBR_COLS, FUND_TBL_NAME,
			        FUND_TBL_ID);
			fundTable.getColumnModel().getColumn(FUND_NUM_COL).setCellEditor(
			        new FundNumberEditor(this, fundTable));
			//fundTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
			ListSelectionModel selectionModel = fundTable.getSelectionModel();
			selectionModel.addListSelectionListener( this );
			getMainScroll().setViewportView(fundTable);
		} catch (Exception e) {
			handleException(e);
		}
	}

	private void getFundNumberData() {
		Iterator<String> itco = companyCodes.iterator();
		while (itco.hasNext()) {
			String companyCodeAndName = itco.next();
			String[] tokens = companyCodeAndName.split("-");
			String company = tokens[0];
			Vector<String> funds = new Vector<String>();
			String fno = getData("COMPANY_CODE", company);
			boolean firstList = true;
			if (fno.endsWith("\n"))
				fno = fno.substring(0, fno.length() - 1);
			StringTokenizer fundTokens = new StringTokenizer(fno, "\t");
			while (fundTokens.hasMoreTokens()) {
				try {
					String fnd = fundTokens.nextToken();
					if(fnd.equals("fundNoFundTypeVFM")){
						firstList = false;
						continue;
					}
					Integer i = new Integer(fnd);
					if(firstList){
						funds.add(i.toString());
					}else{
						fundsFundTypeVFM.add(i.toString());
					}
				} catch (Exception e) {
					_log.error("bad data from server", e);
				}
			}
			_existingFunds.put(company, funds);
		}

		// preset fund number to first available
		String company = getCompany();
		if (company != null && company.trim().length() > 0) {
			int nextFund = getNextFundNum(company, 1);
			_fundFUND_NUMBER.setText(Integer.toString(nextFund));
		}
	}

	private Object[] buildTableData(boolean firstRow) {
		Object[] tableData = new Object[2];
		HashMap<String, Serializable> metaData = new HashMap<String, Serializable>();
		metaData.put("companyCode", companyCodes);
		metaData.put("fundType", fundTypes);
		metaData.put("fundStatusList", fundStatusList);
		metaData.put("taxStatus", taxStatus);
		metaData.put("helpURL", helpURL);
		metaData.put("fundsFundTypeVFM",fundsFundTypeVFM );

		tableData[0] = metaData;

		Date dt = getFundDateChooser().getDate();
		SimpleDateFormat fmt = new SimpleDateFormat(TABLE_DATE_FORMAT);
		String sdate = fmt.format(dt);

		Vector<Vector<Comparable>> data = new Vector<Vector<Comparable>>();
		Vector<Comparable> row;
		row = new Vector<Comparable>();
		if (firstRow) {
			row.add(parseSelectedItem(getCompany()));
			row.add(getFUND_NAME().getText());
			row.add(getABR_FUND_NAME().getText());
			row.add(parseSelectedItem(getFUND_TYPE().getSelectedItem()));
			row.add(parseSelectedItem(_fundFUND_NUMBER.getText()));
			row.add(sdate);
			row.add(parseSelectedItem(getTAX_STATUS().getSelectedItem()));
			row.add(getFUND_FAMILY_CODE().getText());
			//row.add((String) getFUND_FAMILY_NAME().getText());
			row.add(getFUND_STARTEGY_CODE().getText());
			//row.add((String) getFUND_STARTEGY_NAME().getText());
			
			row.add(parseSelectedItem(getFUND_STATUS().getSelectedItem()));
			row.add(fmt.format(getFundTermDate().getDate()));
			row.add(fmt.format(getNewBusTermDate().getDate()));
			
			row.add(new Boolean(getREBAL().isSelected()));
			row.add(getRFEE_SUBSET_PTR().getText());
			
			row.add(fmt.format(getHARD_CLOSE_EFF_DATE().getDate()));
			
			row.add(getHARD_CLOSE_ORIGINATOR_CODE().getText());
			row.add(getHARD_CLOSE_MEMO_CODE().getText());
			row.add(parseSelectedItem(getHARD_CLOSE_SUCCESSOR_FUND().getSelectedItem()));
			
			row.add(fmt.format(getLIQUIDATION_EFF_DATE().getDate()));
			
			row.add(getLIQUIDATION_ORIGINATOR_CODE().getText());
			row.add(getLIQUIDATION_MEMO_CODE().getText());
			row.add(parseSelectedItem(getLIQUIDATION_SUCCESSOR_FUND().getSelectedItem()));
		} else { // default row
			row.add(parseSelectedItem(getCompany()));
			row.add(""); // Fund Name
			row.add(""); // Fund Abbreviation
			row.add(parseSelectedItem(getFUND_TYPE().getItemAt(0)));
			String company = getCompany();
			int nextFund = getNextFundNum(company, 1);
			row.add(Integer.toString(nextFund));
			row.add(sdate);
			row.add(parseSelectedItem(getTAX_STATUS().getItemAt(0)));
			row.add(""); // Fund Family Code
		//	row.add(""); // Fund Family Name
			row.add(""); // Fund Strategy Code
		//	row.add(""); // Fund Strategy Name
			row.add(parseSelectedItem(getFUND_STATUS().getSelectedItem()));
			row.add(fmt.format(getFundTermDate().getDate()));
			row.add(fmt.format(getNewBusTermDate().getDate()));
			row.add(new Boolean(false)); // Rebalancing
			row.add("N/A");
			row.add(fmt.format(getHARD_CLOSE_EFF_DATE().getDate()));
			row.add("");
			row.add("");
			row.add(parseSelectedItem(getHARD_CLOSE_SUCCESSOR_FUND().getItemAt(0)));
			row.add(fmt.format(getLIQUIDATION_EFF_DATE().getDate()));
			row.add("");
			row.add("");
			row.add(parseSelectedItem(getLIQUIDATION_SUCCESSOR_FUND().getItemAt(0)));
		}
		data.add(row);
		tableData[1] = data;

		return tableData;
	}

	public static String parseSelectedItem(Object item) {
		String value = (String) item;
		if (value.indexOf("-") != -1) {
			return value.substring(0, value.indexOf("-"));
		} else {
			return value;
		}
	}

	/**
	 * Method resetFields
	 */

	public void resetFields() {

		_fundPROJECT_NAME_CMB.setSelectedIndex(-1);
		_fundFUND_TYPE.setSelectedIndex(0);
		_fundFUND_NUMBER.setText("");
		_fundTAX_STATUS.setSelectedIndex(0);
		_fundStatus.setSelectedIndex(0);

		_fundABR_FUND_NAME.setText("");
		_fundFUND_NAME.setText("");
		_fundFUND_FAMILY_CODE.setText("");
	//	_fundFUND_FAMILY_NAME.setText("");
		_fundFUND_STARTEGY_CODE.setText("");
	//	_fundFUND_STARTEGY_NAME.setText("");
		_fundREBAL.setSelected(false);
		favCB.setSelected(false);
		_fundHARD_CLOSE_EFF_DATE.setDate(getMaxDate()); 
		_fundHARD_CLOSE_ORIGINATOR_CODE.setText(""); 
		_fundHARD_CLOSE_MEMO_CODE.setText(""); 
		_fundHARD_CLOSE_SUCCESSOR_FUND.setSelectedIndex(0); 
		_fundLIQUIDATION_EFF_DATE.setDate(getMaxDate()); 
		_fundLIQUIDATION_ORIGINATOR_CODE.setText(""); 
		_fundLIQUIDATION_MEMO_CODE.setText(""); 
		_fundLIQUIDATION_SUCCESSOR_FUND.setSelectedIndex(0); 
		_fundRFEE_SUBSET_PTR.setText("N/A");
		get_addFavCodesButton().setEnabled(false);
		Date dt = new Date();
		_fundDateChooser.setDate(dt);
		_fundTermDate.setDate(getMaxDate());
		_newBusTermDate.setDate(getMaxDate());
	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) {
		if (e.getSource().equals(_fundREBAL)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				String selString = (String) _fundFUND_TYPE.getSelectedItem();
				String firstChar = selString.substring(0, 1);

				if (firstChar.equals("C") || firstChar.equals("D")
				        || firstChar.equals("L") ) {
					CscModalDialog.showInfo("Fund Type C, D and L are invalid for Rebalancing.",
					        "Add New Fund Wizard");
					_fundREBAL.setSelected(false);
				}
			}
		}

		if (e.getSource().equals(_fundFUND_TYPE)) {
			_fundREBAL.setSelected(false);
		}
	}

	public void focusGained(FocusEvent e) {

	}

	public void focusLost(FocusEvent e) {
		if (e.getSource() == _fundFUND_NUMBER) {
			String fundNum = _fundFUND_NUMBER.getText();
			String company = getCompany();
			int start = Integer.parseInt(fundNum);

			// check against max
			if (start > maxFundNum) {
				int first = getNextFundNum(company, 1);
				if (first == -1) {
					CscModalDialog.showError("No Fund numbers are available. ", "Add New Fund Wizard");
				} else {
					String sFirstNum = Integer.toString(first);
					CscModalDialog.showError( "The maximum fund number is " + maxFundNum + ".\n\n"
					                        + "The Fund Number field will be filled in with the first available fund number ("
					                        + sFirstNum + ").", "Add New Fund Wizard");
					_fundFUND_NUMBER.setText(sFirstNum);
				}
			} else {
				// ensure fund doesn't exist
				int next = getNextFundNum(company, start);
				if (next == -1) {
					CscModalDialog.showError("No Fund numbers are available.", "Add New Fund Wizard");
				} else if (next != start) {
					String sNextNum = Integer.toString(next);
					CscModalDialog.showError( "The fund number " + fundNum + " already exists.\n\n"
					                        + "The Fund Number field will be filled in with the next available fund number ("
					                        + sNextNum + ").", "Add New Fund Wizard");
					_fundFUND_NUMBER.setText(sNextNum);
				}
			}
		}
	}

	public int getNextFundNum(String companyCodeAndName, int start) {
		String[] tokens = companyCodeAndName.split("-");
		String company = tokens[0];

		String sNextNum = "";
		boolean wrapped = false;
		int i = start;
		Vector funds = _existingFunds.get(company);
		if (funds != null) {
			while (i <= maxFundNum) {
				sNextNum = Integer.toString(i);
				if (!funds.contains(sNextNum))
					break;
				if ((i == maxFundNum) && !wrapped) {
					wrapped = true;
				}
				i++;
			}
			if (i > maxFundNum)
				i = -1;
		}

		return i;
	}

	/**
	 * Method parseData
	 *
	 * @param data
	 * @return
	 */

	public String parseData(String data) {

		boolean toPut = true;

		try {
			lineTokenizer = new StringTokenizer(data, "\n");

			while (lineTokenizer.hasMoreTokens()) {
				String nxtToken = lineTokenizer.nextToken();

				if (nxtToken.equals("Error!")) {
					String msg = "Error While getting the Data. "
					        + lineTokenizer.nextToken();

					toPut = false;
					return msg;
				}
				parseDataIntoVector(nxtToken);
			}

			if (toPut) {
				getFundNumberData();
				putDataIntoFields();
			}
		} catch (java.lang.Throwable _fundExc) {
			handleException(_fundExc);
		}
		return "SUCCESS";
	}

	/**
	 * Method putDataIntoFields
	 */

	public void putDataIntoFields() {

		for (int i = 0; i < fundTypes.size(); i++) {
			_fundFUND_TYPE.addItem(fundTypes.elementAt(i));
		}
		
		for (int i = 0; i < fundStatusList.size(); i++) {
			_fundStatus.addItem(fundStatusList.elementAt(i));
		}

		for (int i = 0; i < taxStatus.size(); i++) {
			_fundTAX_STATUS.addItem(taxStatus.elementAt(i));
		}

		for (int i = 0; i < fundsFundTypeVFM.size(); i++) {
			_fundHARD_CLOSE_SUCCESSOR_FUND.addItem(fundsFundTypeVFM.elementAt(i));
			_fundLIQUIDATION_SUCCESSOR_FUND.addItem(fundsFundTypeVFM.elementAt(i));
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
//		if (_parent.getUser().isPermitted(_inter.getEnvSchema(),
//		        compName.trim(), "009", PolicyConstants.UPDATE))
//			return true;
//
//		return false;
//		// int auth = _parent.getUser().getAuthority(_inter.getEnvSchema(),
//		// compName.trim(), "009");
//		//
//		// if ((auth == 0) || (auth == 1)) {
//		// return false;
//		// }
//		// return true;
//	}

	/**
	 * Method parseDataIntoVector
	 *
	 * @param list
	 */

	public void parseDataIntoVector(String list) {

		try {
			tabTokenizer = new StringTokenizer(list, "\t");
			String firstToken = tabTokenizer.nextToken();

			if (firstToken.equalsIgnoreCase("Project_Name")) {
				while (tabTokenizer.hasMoreTokens()) {
					getPROJECT_NAME_CMB().addItem(tabTokenizer.nextToken());
				}
				getPROJECT_NAME_CMB().setSelectedIndex(-1);
			} else if (firstToken.equalsIgnoreCase("COMPANY_CODE")) {
				while (tabTokenizer.hasMoreTokens()) {
					String companyCodeAndName = tabTokenizer.nextToken();
					int index = companyCodeAndName.indexOf("-");
					if (index!=-1){
						if (companyCodeAndName.substring(0,index).equals(_inter.getActiveCompany())) {
							companyCodes.add(companyCodeAndName);
							getPROC_COMP().setText(_inter.getActiveCompany());
						}
					}else{
						if (companyCodeAndName.equals(_inter.getActiveCompany())) {
							companyCodes.add(companyCodeAndName);
							getPROC_COMP().setText(_inter.getActiveCompany());
						}
					}
				}
			} else if (firstToken.equalsIgnoreCase("FUND_TYPE")) {
				while (tabTokenizer.hasMoreTokens()) {
					fundTypes.add(tabTokenizer.nextToken());
				}
			}else if (firstToken.equalsIgnoreCase("FUND_STATUS")) {
					while (tabTokenizer.hasMoreTokens()) {
						fundStatusList.add(tabTokenizer.nextToken());
					}
			} else if (firstToken.equalsIgnoreCase("TAX_STATUS")) {
				while (tabTokenizer.hasMoreTokens()) {
					taxStatus.add(tabTokenizer.nextToken());
				}
				// STP ENH653
			} else if (firstToken.equalsIgnoreCase("FAV_CODE")) {
				TreeMap<String, String> favCodes = new TreeMap<String, String>();
				while (tabTokenizer.hasMoreTokens()) {
					String tabToken = tabTokenizer.nextToken();
					favCodes.put(tabToken.substring(0, tabToken.indexOf("-")),
					        tabToken.substring(tabToken.indexOf("-") + 1));
				}
				_inter.setFavCodes(favCodes);
			} else if (firstToken.equalsIgnoreCase("FAV_CALC_IND")) {
				TreeMap<String, String> favCalcIndicators = new TreeMap<String, String>();
				while (tabTokenizer.hasMoreTokens()) {
					String tabToken = tabTokenizer.nextToken();
					favCalcIndicators.put(tabToken.substring(0, tabToken
					        .indexOf("-")), tabToken.substring(tabToken
					        .indexOf("-") + 1));
				}
				_inter.setFavCalcIndicators(favCalcIndicators);
			} else if (firstToken.equalsIgnoreCase("FAV_FACTOR")) {
				Vector<String> favFactors = new Vector<String>();
				while (tabTokenizer.hasMoreTokens()) {
					String tabToken = tabTokenizer.nextToken();
					favFactors.add(tabToken);
				}
				_inter.setFavFactors(favFactors);
				// STP ENH653
			}
			 else if (firstToken.equalsIgnoreCase("FAV_USE_INDICATOR")) {
				 TreeMap<String, String> favuseIndicators = new TreeMap<String, String>();
					while (tabTokenizer.hasMoreTokens()) {
						String tabToken = tabTokenizer.nextToken();
						favuseIndicators.put(tabToken.substring(0, tabToken
								.indexOf("-")), tabToken.substring(tabToken
								.indexOf("-") + 1));
					}
					_inter.setFavUseIndicators(favuseIndicators);
					
					// STP ENH653
				} 
			else if (firstToken.equalsIgnoreCase("helpurl")) {
				helpURL = tabTokenizer.nextToken();
			}
			else if (firstToken.equalsIgnoreCase("HARD_CLOSE_SUCCESSOR_FUND")) {
				while (tabTokenizer.hasMoreTokens()) {
					fundsFundTypeVFM.add(tabTokenizer.nextToken());
				}
			}
			else if (firstToken.equalsIgnoreCase("LIQUIDATION_SUCCESSOR_FUND")) {
				while (tabTokenizer.hasMoreTokens()) {
					fundsFundTypeVFM.add(tabTokenizer.nextToken());
				}
			}
			else if ( firstToken.equalsIgnoreCase("COLUMN_NAMES") ) {
				while (tabTokenizer.hasMoreTokens()) {
					columnNames.put(tabTokenizer.nextToken(), tabTokenizer.nextToken());
				}
			}

		} catch (java.lang.Throwable _fundExc) {
			handleException(_fundExc);
		}
	}

	/**
	 * Method sendqf
	 */

	public Map<String, String> streamToSend(StringBuffer data) { //refactor code 

		Date dt = getFundDateChooser().getDate();
		SimpleDateFormat fmt = new SimpleDateFormat(Constants.DB_DATE_FORMAT);
		String effDate = fmt.format(dt);

		String rebal = "N";

		if (_fundREBAL.isSelected())
			rebal = "Y";
		
		String famCode = _fundFUND_FAMILY_CODE.getText();
		String fasCode = _fundFUND_STARTEGY_CODE.getText();
		String compCode = remHypens(getCompany());
		String fundName = _fundFUND_NAME.getText();
		String abrFundName = _fundABR_FUND_NAME.getText();
		String fundType = remHypens((String) _fundFUND_TYPE.getSelectedItem());
		String fundNo = _fundFUND_NUMBER.getText();
		String taxStatus = remHypens((String) _fundTAX_STATUS.getSelectedItem());
		String rfeeSubPtr =  _fundRFEE_SUBSET_PTR.getText();
		String liqOrgCd = _fundLIQUIDATION_ORIGINATOR_CODE.getText();
		String liqMemocd = _fundLIQUIDATION_MEMO_CODE.getText();
		String liqSuccFund = remHypens((String) _fundLIQUIDATION_SUCCESSOR_FUND.getSelectedItem());
		String hcOrgCd = _fundHARD_CLOSE_ORIGINATOR_CODE.getText();
		String hcMemocd = _fundHARD_CLOSE_MEMO_CODE.getText();
		String hcSuccFund = remHypens((String) _fundHARD_CLOSE_SUCCESSOR_FUND.getSelectedItem());
		String fundStatus = remHypens((String) _fundStatus.getSelectedItem());
			
		String ftermDate;
		if(_fundTermDate.getDate()==null)
			ftermDate = fmt.format(getMaxDate());
		else
			ftermDate = fmt.format(_fundTermDate.getDate());
		
		String nbtdt;
		if(_newBusTermDate.getDate()==null)
			nbtdt = fmt.format(getMaxDate());
		else
			nbtdt = fmt.format(_newBusTermDate.getDate());
		
		String hceffDt;
		if(_fundHARD_CLOSE_EFF_DATE.getDate()==null)
			hceffDt = fmt.format(getMaxDate());
		else
			hceffDt = fmt.format(_fundHARD_CLOSE_EFF_DATE.getDate());
		
		String liqeffDt;
		if(_fundLIQUIDATION_EFF_DATE.getDate()==null)
			liqeffDt = fmt.format(getMaxDate());
		else
			liqeffDt = fmt.format(_fundLIQUIDATION_EFF_DATE.getDate());
		if (data!=null){	
			data.append(FUND_TBL_NAME + "~");
			data.append("PROJECT_NAME" + "\t" + getProjectName().trim() + "\t");
			data.append( "COMPANY_CODE" + "\t" + compCode + "\t" );
			data.append( "FUND_NAME" + "\t"+ fundName + "\t" );
			data.append( "ABR_FUND_NAME" + "\t" + abrFundName + "\t");
			data.append( "FUND_TYPE" + "\t" + fundType + "\t"  );
			data.append( "FUND_NUMBER" + "\t" + fundNo + "\t" );
			data.append( "EFF_DATE" + "\t" + effDate + "\t");
			data.append( "TAX_STATUS" + "\t" + taxStatus + "\t");  
			data.append( "FUND_FAM_CODE"+ "\t" + famCode + "\t" );
			data.append( "FUND_ST_CODE" + "\t" + fasCode +"\t");
			data.append( "FUND_STATUS" + "\t" + fundStatus + "\t"  );
			data.append( "FUND_TERM_DT" + "\t" + ftermDate + "\t");
			data.append( "NEW_BUS_TERM_DT" + "\t" + nbtdt + "\t");
			data.append( "REBAL" + "\t" + rebal + "\t"); 
			data.append( "RFEE_SUBSET_PTR" + "\t" + rfeeSubPtr + "\t"); 
			data.append( "HARD_CLOSE_EFF_DATE" + "\t" + hceffDt + "\t" ); 
			data.append( "HARD_CLOSE_ORIGINATOR_CODE" + "\t" + hcOrgCd  + "\t"); 
			data.append( "HARD_CLOSE_MEMO_CODE" + "\t" + hcMemocd + "\t"); 
			data.append( "HARD_CLOSE_SUCCESSOR_FUND" + "\t" + hcSuccFund + "\t"); 
			data.append( "LIQUIDATION_EFF_DATE" + "\t" + liqeffDt + "\t"); 
			data.append( "LIQUIDATION_ORIGINATOR_CODE" + "\t" + liqOrgCd + "\t"); 
			data.append( "LIQUIDATION_MEMO_CODE" + "\t" + liqMemocd + "\t"); 
			data.append( "LIQUIDATION_SUCCESSOR_FUND" + "\t" + liqSuccFund + "\n");
		}
 
		Map<String, String> map = new HashMap<String, String>();
		map.put("COMPANY_CODE",  compCode);
		map.put("FUND_NUMBER",  fundNo);
		map.put("TAX_STATUS",  taxStatus);
		map.put("FUND_TYPE",  fundType);
		map.put("FUND_STATUS",  fundStatus);
		map.put("FUND_NAME",  fundName);
		map.put("FUND_NAME_ABBRV", abrFundName );
		map.put("FUND_EFF_DT",  effDate);
		map.put("FUND_TERM_DT", ftermDate );
		map.put("NEW_BUS_TERM_DT", nbtdt );
		map.put("FUND_FAMILY",  famCode);
		map.put("FUND_STRATEGY",  fasCode);
		map.put("REBALANCING_IND",  rebal);
		map.put("RFEE_SUBSET_PTR",  rfeeSubPtr);
		map.put("HARD_CLOSE_EFF_DATE",  hceffDt);
		map.put("HARD_CLOSE_ORIGINATOR_CODE", hcOrgCd );
		map.put("HARD_CLOSE_MEMO_CODE",  hcMemocd);
		map.put("HARD_CLOSE_SUCCESSOR_FUND",hcSuccFund  );
		map.put("LIQUIDATION_EFF_DATE", liqeffDt );
		map.put("LIQUIDATION_ORIGINATOR_CODE", liqOrgCd );
		map.put("LIQUIDATION_MEMO_CODE", liqMemocd );
		map.put("LIQUIDATION_SUCCESSOR_FUND", liqSuccFund );
	
		return map;
	}
	
	public void sendqf() {
		
		StringBuffer data = new StringBuffer();
		streamToSend(data);
		String favData = (((WizTableModel) favTable.getCscModel()).prepareDataForSave());
		if (!favData.startsWith("NODATA")) 
			data.append(favData);
		
		String compCode = remHypens(getCompany());
		sendData(data.toString(),compCode);
	}

	private boolean parseResults(String res) {
		if (res.length() == 0) {
			return true; // error
		}

		ArrayList<String> msgs = new ArrayList<String>();

		StringTokenizer st = new StringTokenizer(res, Constants.SEOL);
		while (st.hasMoreTokens()) {
			msgs.add(st.nextToken());
		}
		for (int i = 0; i < msgs.size(); i++) {
			String line = msgs.get(i);
			String message = line.substring(line.indexOf(Constants.STILDE) + 1);
			if (!message.startsWith("Success")) {
				return true; // error
			}
		}
		return false; // no error
	}

	/**
	 * Method sendgf
	 */

	public void sendgf() {

		StringBuffer data = new StringBuffer();
		String fundData = ((WizTableModel) fundTable.getCscModel())
		        .prepareDataForSave();
		if (fundData.startsWith("NODATA")) {
			return;
		}
		data.append(fundData);

		String favData = (((WizTableModel) favTable.getCscModel())
		        .prepareDataForSave());
		if (!favData.startsWith("NODATA")) {
			data.append(favData);
		}
		/** SPR#5116 on adding new fund wrong company name getting passed*/
		sendData(data.toString(),null);
	}

	public void finish() {
		if (!isValidInput()) {
			return;
		}
		if (_fundQuesFormat.isSelected()) {
			if (isValidQuestionInput()) {
				sendqf();
			}
		} else {
			if (isValidGridInput()) {
				sendgf();
			}
		}
	}

	/**
	 * Method sendData
	 *
	 * @param data
	 * @return
	 */
	/** SPR#5116 on adding new fund wrong company name getting passed*/
	public void sendData(String data,String compCode) {

		String schema = _inter.getEnvSchema();
		String company = null;
		if(compCode!=null){
			company = compCode;
		}else{
			company = _inter.getActiveCompany();
		}
		WizardController wc = new WizardController(_parent);
		String result = wc.sendData(schema, company, "T009X", data,
		        getProjectName());
		// StringBuffer result = new StringBuffer();
		//
		// try {
		// String schema = _inter.getEnvSchema();
		// String company = _inter.getActiveCompany();
		// if (schema != null && company != null) {
		// if (httpComm == null) {
		// httpComm = _parent.getHttpComm();
		// }
		// httpComm.addFormParameter("envschema", schema);
		// httpComm.addFormParameter("activeCompany", company);
		// httpComm.addFormParameter("tabid", "T009X");
		// httpComm.addFormParameter("toDo", "Save");
		// httpComm.addFormParameter("userid", _parent.getUserId());
		// httpComm.addFormParameter("projectName", getProjectName());
		// httpComm.addFormParameter("sendData", data);
		// httpComm.postForm("servlet/BaseWizardServlet", result, false);
		// }

		String res = result.toString().trim();
		boolean isError = parseResults(res);
		res = res.replace('~', ' ');
		if (!isError) {
			CscModalDialog.showInfo("Data saved to WIP successfully.", "Add New Fund Wizard");
			_inter.dispose();
			_inter = null;
		} else {
			if(res.startsWith("-3")) {
				CscDialog dialog = new CscDialog("Add New Fund Wizard", _parent, true);
				dialog.setBounds(20, 20, 800, 400);
				int start = res.indexOf('\t') + 1;
				dialog.addInformation(res.toString().substring(start));
				dialog.show();
			}else{
				CscModalDialog.showError("Error while saving to WIP.\n" + res, "Add New Fund Wizard");
			}
		}

		// } catch (Throwable t) {
		// handleException(t);
		// }
	}

	/**
	 * Method remHypens
	 *
	 * @param orig
	 * @return
	 */

	public String remHypens(String orig) {

		StringTokenizer hypen = new StringTokenizer(orig, "-");

		return hypen.nextToken();
	}

	/**
	 * Method getProjectName
	 *
	 * @return
	 */

	public String getProjectName() {
		String projectName = (String) _fundPROJECT_NAME_CMB.getSelectedItem();
		return projectName;
	}

	/**
	 * Method getFAV_CB
	 *
	 * @return
	 */

	public JCheckBox getFavCB() {

		if (favCB == null) {
			try {
				favCB = new JCheckBox(" Do you use FAV processing?");
				favCB.setName("FavCB");
				favCB.addActionListener(this);
				favCB.setHorizontalTextPosition(SwingConstants.LEADING);
				favCB.setFocusPainted(false);
			} catch (java.lang.Throwable _fundExc) {
				handleException(_fundExc);
			}
		}
		return favCB;
	}

	/**
	 * Method isInputComplete
	 *
	 * @return
	 */

	public String isInputComplete() {

		String msg = "OK";

		if (_fundFUND_NAME.getText().equals("")) {
			msg = "Enter Fund Name";
			_fundFUND_NAME.requestFocus();
			return msg;
		}
		if (_fundABR_FUND_NAME.getText().equals("")) {
			msg = "Enter Abreviated Fund Name";
			_fundABR_FUND_NAME.requestFocus();
			return msg;
		}
		if (_fundFUND_NUMBER.getText().equals("")) {
			msg = "Enter Fund Number";
			_fundFUND_NUMBER.requestFocus();
			return msg;
		}

		String ftype = (String) _fundFUND_TYPE.getSelectedItem();

		if (_fundREBAL.isSelected()) {
			if (ftype.equals("C") || ftype.equals("D") || ftype.equals("L")) {
				msg = "Fund Type C, D and L are invalid for Rebalancing.";
				return msg;
			}
		}

		return msg;
	}

	/**
	 * Method isValidInput
	 *
	 * @return
	 */

	public boolean isValidInput() {

		if (getProjectName() == null) {
			CscModalDialog.showError("Please Enter Project Name", "Add New Fund Wizard");
			return false;
		}
		favTable = (_inter.getFAVPage()).getFavTable();
		if (((WizTableModel) favTable.getCscModel()).isDirty()
		        && !isVariableFundSelected()) {
			CscModalDialog.showError("FAV Codes can be only added to Variable Funds. In order to continue, \nplease either clear the FAV CODE table or add at least one Variable Fund.",
			                "Add New Fund Wizard");
			return false;
		}
		if(fundTable!=null){
		if (((WizTableModel) fundTable.getCscModel()).isDirty()
				&& !isValidforRebalancing()) {
			CscModalDialog.showError("Fund Type C, D and L are invalid for Rebalancing.",
							"Add New Fund Wizard");
			return false;
		}
		}
		if (!((WizTableModel) favTable.getCscModel()).isDirty()
		        && getFavCB().isSelected()) {
			CscModalDialog.showError("You specified that you will use FAV processing, but you have not specified the FAV Codes.\nIn order to continue, you must either complete the FAV code table, or uncheck the \n\'Use FAV Processing\' checkbox.",
			                "Add New Fund Wizard");
			return false;
		}
		return true;
	}

	private boolean isValidQuestionInput() {

		if (_fundFUND_NAME.getText().equals("")) {
			CscModalDialog.showError("Please Enter Fund Name", "Add New Fund Wizard");
			return false;
		}
		if (_fundABR_FUND_NAME.getText().equals("")) {
			CscModalDialog.showError("Please Enter Abbreviated Fund Name", "Add New Fund Wizard");
			return false;
		}
		if (_fundFUND_NUMBER.getText().equals("")) {
			CscModalDialog.showError("Please Enter Fund Number", "Add New Fund Wizard");
			return false;
		}
		
		Map<String, String> map = streamToSend(null);
		StringBuffer crossEdits = new FundCrossEdits().validate(map);
		if (crossEdits.length()>0){
			CscModalDialog.showError("Cross Edits Failed\n"+crossEdits.toString(), "Add New Fund Wizard");
			return false;
		}
		
		return true;
	}

	private boolean isValidGridInput() {

		if ( fundTable.getRowCount() < 1 ) {
			CscModalDialog.showError("Please Add a Fund", "Add New Fund Wizard");
			return false;
		}
		
		return true;
	}

	private boolean isVariableFundSelected() {
		if (fundTable == null || getQuesFormat().isSelected()) {
			String fundType = remHypens((String) _fundFUND_TYPE
			        .getSelectedItem());
			if (fundType.equalsIgnoreCase("V")) {
				return true;
			}
		} else {
			CscTableModel model = fundTable.getCscModel();
			CscString cell;
			try {
				for (int i = 0; i < model.getRowCount(); i++) {
					cell = (CscString) (model.getRow(i).getColumn(3)); // get
					// fund
					// type
					// column
					if (cell.toDBString(false).equalsIgnoreCase("V"))
						return true;
				}
			} catch (AssertionException e) {
				handleException(e);
			}
		}
		return false;
	}

	private boolean isValidforRebalancing() {
//		if (fundTable == null || getQuesFormat().isSelected()) {
//			String fundType = remHypens((String) _fundFUND_TYPE
//					.getSelectedItem());
//			if (fundType.equalsIgnoreCase("V")) {
//				return true;
//			}
//		} else {
			CscTableModel model = fundTable.getCscModel();
			CscBoolean cell;
			CscString cell1;
			try {
				for (int i = 0; i < model.getRowCount(); i++) {
					cell1 = (CscString) (model.getRow(i).getColumn(3)); // fundType
					cell = (CscBoolean) (model.getRow(i).getColumn(12)); // Rebalancing
					String fundType=cell1.toDBString(false);
					if (cell.toDBString(false).equalsIgnoreCase("true")){
						if (fundType.equalsIgnoreCase("C")||fundType.equalsIgnoreCase("D")||fundType.equalsIgnoreCase("L"))
						return false;
				}
			} 
			}catch (Exception e) {
				handleException(e);
			}
//		}
		return true;
	}
	/**
	 * Method showDoc
	 *
	 * @param urlAtt
	 */

	public void showDoc(String urlAtt) {
		// WMABASEIXI-3860 - call showHelpDocument
		_parent.showHelpDocument(helpURL + urlAtt.trim());
	}

	/**
	 * Method getData
	 *
	 * @param field
	 * @param params
	 * @return
	 */

	public String getData(String field, String params) {

		String schema = _inter.getEnvSchema();
		String company = _inter.getActiveCompany();
		WizardController wc = new WizardController(_parent);
		return wc.getFieldData(schema, company, "T009X", field, params);
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}
	
	
	// Handler for list selection changes
 	public void valueChanged( ListSelectionEvent event )
 	{
 		// See if this is a valid table selection
		if( fundTable != null && event.getSource() == fundTable.getSelectionModel()
						&& event.getFirstIndex() >= 0 )
		{
			_deleteFundButton.setEnabled( fundTable.getSelectedRowCount() > 0 );
		}
 	}

 	private String getCompany() {
 		return getPROC_COMP().getText();
 	}
 	
	public Vector<String> getCompanyCodes() {
		return companyCodes;
	}
}