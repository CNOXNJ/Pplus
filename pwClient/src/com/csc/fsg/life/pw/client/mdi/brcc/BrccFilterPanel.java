/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi.brcc;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.DateValidation;
import com.csc.fsg.life.pw.common.util.BrccConstants;
import com.csc.fsg.life.pw.common.util.NVPair;

/* Modifications: T0091 */

/**
 * Class BrccFilterPanel
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BrccFilterPanel {

	private JPanel brccFilterPanel = null;

	private JScrollPane _scrlSpecialClass = null;

	private JScrollPane _scrlPremiumClass = null;

	private JScrollPane _scrlTransactionCode = null;

	private JScrollPane _scrlPolicyType = null;

	private JScrollPane _scrlSex = null;

	private JScrollPane _scrlCalcType = null;

	private JComboBox _cmbEDurationMonths = null;

	private JComboBox _cmbEndAge = null;

	private JComboBox _cmbSDuration = null;

	private JComboBox _cmbSDurationMonths = null;

	private JComboBox _cmbStartAge = null;

	private JComboBox _cmbEDuration = null;

	private JComboBox _cmbPEDDay = null;

	private JComboBox _cmbPEDMonth = null;

	private JComboBox _cmbPEDYear = null;

	private JList _lstCalcType = null;

	private JList _lstPolicyType = null;

	private JList _lstPremiumClass = null;

	private JList _lstSex = null;

	private JList _lstSpecialClass = null;

	private JList _lstTransactionCode = null;

	private JCheckBox _chkFaceAmt = null;

	private JTextField _txtFaceAmt = null;

	private JButton _goButton = null;

	private NVPair[] _nvpListValues = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor BrccFilterPanel
	 * 
	 * @param toolTip
	 * @param nvpListValues
	 * @param icateg
	 * @throws IOException
	 */

	public BrccFilterPanel(String toolTip, NVPair[] nvpListValues,
	        ICategoryInfo icateg)  {

		super();
		this._nvpListValues = nvpListValues;
		fillDates(getcmbPEDDay(), getcmbPEDMonth(), getcmbPEDYear());
		getFilterPanel();
	}

	/**
	 * Method get_goButton
	 * 
	 * @return
	 */

	public JButton get_goButton() {

		if (_goButton == null) {
			try {
				_goButton = new JButton("Go");
				_goButton.setName("_goButton");
				_goButton.setEnabled(true);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _goButton;
	}

	private JScrollPane getScrlPaneSClass() {

		if (_scrlSpecialClass == null) {
			try {
				_scrlSpecialClass = new JScrollPane();
				_scrlSpecialClass.setName("JScrollPane1");
				_scrlSpecialClass.setViewportView(getlstSpecialClass());
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _scrlSpecialClass;
	}

	private JScrollPane getScrlPanePClass() {

		if (_scrlPremiumClass == null) {
			try {
				_scrlPremiumClass = new JScrollPane();
				_scrlPremiumClass.setName("PremiumClass");
				_scrlPremiumClass.setViewportView(getlstPremiumClass());
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _scrlPremiumClass;
	}

	private JScrollPane getScrlPaneTransCode() {

		if (_scrlTransactionCode == null) {
			try {
				_scrlTransactionCode = new JScrollPane();
				_scrlTransactionCode.setName("JScrollPane3");
				_scrlTransactionCode.setViewportView(getlstTransactionCode());
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _scrlTransactionCode;
	}

	private JScrollPane getScrlPanePType() {

		if (_scrlPolicyType == null) {
			try {
				_scrlPolicyType = new JScrollPane();
				_scrlPolicyType.setName("JScrollPane31");
				_scrlPolicyType.setViewportView(getlstPolicyType());
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _scrlPolicyType;
	}

	private JScrollPane getScrlPaneSex() {

		if (_scrlSex == null) {
			try {
				_scrlSex = new JScrollPane();
				_scrlSex.setName("JScrollPane32");
				_scrlSex.setViewportView(getlstSex());
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _scrlSex;
	}

	private JScrollPane getScrlPaneCType() {

		if (_scrlCalcType == null) {
			try {
				_scrlCalcType = new JScrollPane();
				_scrlCalcType.setName("JScrollPane33");
				_scrlCalcType.setViewportView(getlstCalcType());
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _scrlCalcType;
	}

	/**
	 * Method getChkFaceAmt
	 * 
	 * @return
	 */

	public JCheckBox getChkFaceAmt() {

		if (_chkFaceAmt == null) {
			try {
				_chkFaceAmt = new JCheckBox("Check For High Values");
				_chkFaceAmt.setActionCommand(BrccConstants.U_TG_TAMRA);
				_chkFaceAmt.setName(BrccConstants.Tabular_Guideline_TAMRA);
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _chkFaceAmt;
	}

	/**
	 * Method getFilterPanel
	 */

	public JPanel getFilterPanel() {

		try {
			if (brccFilterPanel == null) {
				brccFilterPanel = PanelBuilderFactory.createPanel(getClass()
				        .getResource("BrccFilterPanelGUI.pls.txt"), initMap());
			}
		} catch (java.lang.Throwable exc) {
			handleException(exc);
		}
		return brccFilterPanel;
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("leftPanel", getLeftPanel());
		compMap.put("rightPanel", getRightPanel());
		compMap.put("goButton", get_goButton());

		return compMap;
	}

	private JPanel getRightPanel() {
		return PanelBuilderFactory.createPanel(getClass().getResource(
		        "BrccFilterPanelGUI_Right.pls.txt"), initRightMap());
	}

	private Map<String, Object> initRightMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("peMonthCombo", getcmbPEDMonth());
		compMap.put("peDayCombo", getcmbPEDDay());
		compMap.put("peYearCombo", getcmbPEDYear());
		compMap.put("faceAmtCBox", getChkFaceAmt());
		compMap.put("faceAmtText", getTextFaceAmt());
		compMap.put("startAgeCombo", getcmbStartAge());
		compMap.put("endAgeCombo", getcmbEndAge());
		compMap.put("startDurCombo", getcmbSDuration());
		compMap.put("startMonCombo", getcmbSDurationMonths());
		compMap.put("endDurCombo", getcmbEDuration());
		compMap.put("endMonCombo", getcmbEDurationMonths());

		return compMap;

	}

	private JPanel getLeftPanel() {
		return PanelBuilderFactory.createPanel(getClass().getResource(
		        "BrccFilterPanelGUI_Left.pls.txt"), initLeftMap());
	}

	private Map<String, Object> initLeftMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("sClassSPane", getScrlPaneSClass());
		compMap.put("pClassSPane", getScrlPanePClass());
		compMap.put("trxCodeSPane", getScrlPaneTransCode());
		compMap.put("polTypeSPane", getScrlPanePType());
		compMap.put("sexCodeSPane", getScrlPaneSex());
		compMap.put("calTypeSPane", getScrlPaneCType());

		return compMap;

	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	/**
	 * Method getcmbEDuration
	 * 
	 * @return
	 */

	public JComboBox getcmbEDuration() {

		if (_cmbEDuration == null) {
			try {
				_cmbEDuration = new JComboBox();
				_cmbEDuration.setName("cmbEDuration");
				_cmbEDuration.addItem("999");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _cmbEDuration;
	}

	/**
	 * Method getcmbEDurationMonths
	 * 
	 * @return
	 */

	public JComboBox getcmbEDurationMonths() {

		if (_cmbEDurationMonths == null) {
			try {
				_cmbEDurationMonths = new JComboBox();
				_cmbEDurationMonths.setName("cmbEDurationMonths");
				for (short i = BrccConstants.AGE_DUR_START; i < BrccConstants.DUR_MONTHS_END; i++) {
					_cmbEDurationMonths.addItem(String.valueOf(i));
				}
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _cmbEDurationMonths;
	}

	/**
	 * Method getcmbEndAge
	 * 
	 * @return
	 */

	public JComboBox getcmbEndAge() {

		if (_cmbEndAge == null) {
			try {
				_cmbEndAge = new JComboBox();
				_cmbEndAge.setName("cmbEndAge");
				_cmbEndAge.addItem("999");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _cmbEndAge;
	}

	/**
	 * Method getcmbSDuration
	 * 
	 * @return
	 */

	public JComboBox getcmbSDuration() {

		if (_cmbSDuration == null) {
			try {
				_cmbSDuration = new JComboBox();
				_cmbSDuration.setName("cmbSDuration");
				_cmbSDuration.addItem("999");
				for (short i = BrccConstants.AGE_DUR_START; i <= BrccConstants.DURATION_END; i++) {
					_cmbSDuration.addItem(String.valueOf(i));
				}
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _cmbSDuration;
	}

	/**
	 * Method getcmbSDurationMonths
	 * 
	 * @return
	 */

	public JComboBox getcmbSDurationMonths() {

		if (_cmbSDurationMonths == null) {
			try {
				_cmbSDurationMonths = new JComboBox();
				_cmbSDurationMonths.setName("cmbSDurationMonths");
				for (short i = BrccConstants.AGE_DUR_START; i < BrccConstants.DUR_MONTHS_END; i++) {
					_cmbSDurationMonths.addItem(String.valueOf(i));
				}
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _cmbSDurationMonths;
	}

	/**
	 * Method getcmbStartAge
	 * 
	 * @return
	 */

	public JComboBox getcmbStartAge() {

		if (_cmbStartAge == null) {
			try {
				_cmbStartAge = new JComboBox();
				_cmbStartAge.setName("cmbStartAge");
				_cmbStartAge.addItem("999");
				for (short i = BrccConstants.AGE_DUR_START; i <= BrccConstants.AGE_END; i++) {
					_cmbStartAge.addItem(String.valueOf(i));
				}
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _cmbStartAge;
	}

	/**
	 * Method getlstCalcType
	 * 
	 * @return
	 */

	public JList getlstCalcType() {

		if (_lstCalcType == null) {
			try {
				_lstCalcType = new JList();
				_lstCalcType.setName("lstCalcType");
				_lstCalcType.setVisibleRowCount(3);
				_lstCalcType
				        .setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
				if (getDisplayValues(BrccConstants.CALC_TYPE) != null) {
					_lstCalcType
					        .setListData(getDisplayValues(BrccConstants.CALC_TYPE));
				}
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _lstCalcType;
	}

	/**
	 * Method getlstPolicyType
	 * 
	 * @return
	 */

	public JList getlstPolicyType() {

		if (_lstPolicyType == null) {
			try {
				_lstPolicyType = new JList();
				_lstPolicyType.setName("lstPolicyType");
				_lstPolicyType.setVisibleRowCount(3);
				_lstPolicyType
				        .setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
				if (getDisplayValues(BrccConstants.POL_TYPE) != null) {
					_lstPolicyType
					        .setListData(getDisplayValues(BrccConstants.POL_TYPE));
				}
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _lstPolicyType;
	}

	/**
	 * Method getlstPremiumClass
	 * 
	 * @return
	 */

	public JList getlstPremiumClass() {

		if (_lstPremiumClass == null) {
			try {
				_lstPremiumClass = new JList();
				_lstPremiumClass.setName("lstPremiumClass");
				_lstPremiumClass.setVisibleRowCount(3);
				_lstPremiumClass
				        .setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
				if (getDisplayValues(BrccConstants.PRM_CLASS) != null) {
					_lstPremiumClass
					        .setListData(getDisplayValues(BrccConstants.PRM_CLASS));
				}
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _lstPremiumClass;
	}

	/**
	 * Method getlstSex
	 * 
	 * @return
	 */

	public JList getlstSex() {

		if (_lstSex == null) {
			try {
				_lstSex = new JList();
				_lstSex.setName("lstSex");
				_lstSex.setVisibleRowCount(3);
				_lstSex.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
				if (getDisplayValues(BrccConstants.SEX) != null) {
					_lstSex.setListData(getDisplayValues(BrccConstants.SEX));
				}
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _lstSex;
	}

	/**
	 * Method getlstSpecialClass
	 * 
	 * @return
	 */

	public JList getlstSpecialClass() {

		if (_lstSpecialClass == null) {
			try {
				_lstSpecialClass = new JList();
				_lstSpecialClass.setName("lstSpecialClass");
				_lstSpecialClass.setVisibleRowCount(3);
				_lstSpecialClass
				        .setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
				if (getDisplayValues(BrccConstants.SPL_CLASS) != null) {
					_lstSpecialClass
					        .setListData(getDisplayValues(BrccConstants.SPL_CLASS));
				}

			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _lstSpecialClass;
	}

	/**
	 * Method getlstTransactionCode
	 * 
	 * @return
	 */

	public JList getlstTransactionCode() {

		if (_lstTransactionCode == null) {
			try {
				_lstTransactionCode = new JList();
				_lstTransactionCode.setName("lstTransactionCode");
				_lstTransactionCode.setVisibleRowCount(3);
				_lstTransactionCode
				        .setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
				if (getDisplayValues(BrccConstants.TRX_CODE) != null) {
					_lstTransactionCode
					        .setListData(getDisplayValues(BrccConstants.TRX_CODE));
				}
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _lstTransactionCode;
	}

	/**
	 * Method getTextFaceAmt
	 * 
	 * @return
	 */

	public JTextField getTextFaceAmt() {

		if (_txtFaceAmt == null) {
			try {
				_txtFaceAmt = new JTextField();
				_txtFaceAmt.setName("polFaceAmt");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _txtFaceAmt;
	}

	/**
	 * Method getcmbPEDDay
	 * 
	 * @return
	 */

	public JComboBox getcmbPEDDay() {

		if (_cmbPEDDay == null) {
			try {
				_cmbPEDDay = new JComboBox();
				_cmbPEDDay.setName("cmbPEDDay");
				_cmbPEDDay.addItem("999");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _cmbPEDDay;
	}

	/**
	 * Method getcmbPEDMonth
	 * 
	 * @return
	 */

	public JComboBox getcmbPEDMonth() {

		if (_cmbPEDMonth == null) {
			try {
				_cmbPEDMonth = new JComboBox();
				_cmbPEDMonth.setName("cmbPEDDay");
				_cmbPEDMonth.addItem("999");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _cmbPEDMonth;
	}

	/**
	 * Method getcmbPEDYear
	 * 
	 * @return
	 */

	public JComboBox getcmbPEDYear() {

		if (_cmbPEDYear == null) {
			try {
				_cmbPEDYear = new JComboBox();
				_cmbPEDYear.setName("cmbPEDDay");
				_cmbPEDYear.addItem("999");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _cmbPEDYear;
	}

	/**
	 * Method getPolEffDate
	 * 
	 * @return
	 */

	public String getPolEffDate() {

		String polEffDate = null;
		polEffDate = (String) _cmbPEDYear.getSelectedItem() + "-";
		polEffDate += (String) _cmbPEDMonth.getSelectedItem() + "-";
		polEffDate += (String) _cmbPEDDay.getSelectedItem();
		return polEffDate;
	}

	// Added on 18-06-2002 as part of SPR(#2415) fixes

	private String[] getDisplayValues(String ddlName) {

		ArrayList<String> a = new ArrayList<String>();

		for (NVPair temp : _nvpListValues) {
			if (ddlName.equals(temp.getName())) {
				a.add(temp.getValue());
			}

		}
		String[] val = new String[a.size()];

		for (int i = 0; i < a.size(); i++) {
			val[i] = a.get(i);
		}
		// SPR 2409
		try {
			Arrays.sort(val);
		} catch (ClassCastException cce) {
		}
		// SPR 2409
		return val;

	}

	private void fillDates(JComboBox cmbPEDDay, JComboBox cmbPEDMonth,
	        JComboBox cmbPEDYear) {

		DateValidation dv = new DateValidation();

		cmbPEDMonth.removeAllItems();
		for (int i = 1; i < 13; i++) {
			if (i < 10) {
				cmbPEDMonth.addItem("0" + i);
			} else {
				cmbPEDMonth.addItem("" + i);
			}
		}
		cmbPEDMonth.setSelectedIndex(dv.getMonth() - 1);

		cmbPEDDay.removeAllItems();
		for (int i = 1; i <= dv.getDays(dv.getMonth()); i++) {
			if (i < 10) {
				cmbPEDDay.addItem("0" + i);
			} else {
				cmbPEDDay.addItem("" + i);
			}
		}
		cmbPEDDay.setSelectedIndex(dv.getDay() - 1);

		cmbPEDYear.removeAllItems();
		for (int i = 1900; i < dv.getYear() + 5; i++) {
			cmbPEDYear.addItem("" + i);
		}

		cmbPEDYear.setSelectedIndex(dv.getYear() - 1900);
	}
}
