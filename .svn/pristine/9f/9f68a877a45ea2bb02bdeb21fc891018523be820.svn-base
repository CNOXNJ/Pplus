/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.util.HashMap;
import java.util.Map;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JToggleButton;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;
import com.csc.fsg.life.pw.client.util.ImageLoader;
import com.csc.fsg.life.pw.client.util.ListChooser;
import com.csc.fsg.life.pw.client.util.WizardCustomDocument;

/**
 * Class AuditErrorFilterGUI
 * 
 * @author Jenish Shah
 */

/* Modifications: T0091 ,ENHUI*/

public class AuditErrorFilterGUI {

	protected JComboBox _environments = null;

	protected ButtonGroup _radioGroup = null;

	protected JRadioButton _auditRadio = null;

	protected JRadioButton _errorRadio = null;

	//protected HyperLinkLabel _auditErrorLinkLbl = null;

	//protected HyperLinkLabel _filterLinkLbl = null;

	//protected HyperLinkLabel _envLinkLbl = null;

	protected ListChooser _packageList = null;

	protected ListChooser _projectsList = null;

	protected ListChooser _busRulesList = null;

	protected ListChooser _userIdList = null;

	protected JToggleButton _packageOrder = null;

	protected JToggleButton _projectOrder = null;

	protected JToggleButton _userIdOrder = null;

	protected JToggleButton _rulesOrder = null;

	protected JTextField _packagePry = null;

	protected JTextField _projectPry = null;

	protected JTextField _userIdPry = null;

	protected JTextField _rulesPry = null;

	protected JTextField _endDate = null;

	protected JTextField _startDate = null;

	protected JPanel _datesPanel = null;

	protected JButton _goButton = null;

	protected JButton _resetButton = null;

	protected ProductWizardApplet _parent;

	protected JScrollPane _scrollPane = null;

	protected WizardCustomDocument _doc = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor AuditErrorFilterGUI
	 */

	public AuditErrorFilterGUI() {
		super();
	}

	/**
	 * Constructor AuditErrorFilterGUI
	 * 
	 * @param parent
	 */

	public AuditErrorFilterGUI(ProductWizardApplet parent) {
		super();
		_parent = parent;
		initialize();
	}

//	public HyperLinkLabel get_auditErrorLinkLbl() {
//		if (_auditErrorLinkLbl == null)
//			_auditErrorLinkLbl = new HyperLinkLabel(
//			        "Audit/Error Filter Options", _parent,
//			        ClientConfig.getInstance().getRCMHelpFileURL() + "#AuditErrorFilterOptions");
//		return _auditErrorLinkLbl;
//	}

	public JRadioButton get_auditRadio() {
		if (_auditRadio == null)
			_auditRadio = new JRadioButton("View Audit Log", true);
		return _auditRadio;
	}

	public JPanel get_busRulesList() {
		if (_busRulesList == null)
			_busRulesList = new ListChooser(532, 103);

		return _busRulesList.getMainPanel();
	}

	public JTextField get_endDate() {
		if (_endDate == null) {
			_endDate = new JTextField();
			_doc = new WizardCustomDocument(
			        WizardCustomDocument.ALPHANUMERIC_DATE, 10);
			_endDate.setDocument(_doc);
		}
		return _endDate;
	}

	public JComboBox get_environments() {
		if (_environments == null) {
			_environments = new JComboBox();
			_environments.setName("_environments");
		}
		return _environments;
	}

//	public HyperLinkLabel get_envLinkLbl() {
//		if (_envLinkLbl == null)
//			_envLinkLbl = new HyperLinkLabel("Environment", _parent,
//					ClientConfig.getInstance().getRCMHelpFileURL()  + "#AEEnvironmentSelection");
//		return _envLinkLbl;
//	}

	public JRadioButton get_errorRadio() {
		if (_errorRadio == null)
			_errorRadio = new JRadioButton("View Error Log", false);
		return _errorRadio;
	}

//	public HyperLinkLabel get_filterLinkLbl() {
//		if (_filterLinkLbl == null)
//			_filterLinkLbl = new HyperLinkLabel("Filter Options", _parent,
//					ClientConfig.getInstance().getRCMHelpFileURL()  + "#AEFilterOptions");
//		return _filterLinkLbl;
//	}

	public JButton get_goButton() {
		if (_goButton == null)
			_goButton = new JButton("Go");
		return _goButton;
	}

	public JPanel get_packageList() {
		if (_packageList == null)
			_packageList = new ListChooser(532, 103);
		return _packageList.getMainPanel();
	}

	public JToggleButton get_packageOrder() {
		if (_packageOrder == null) {
			_packageOrder = new JToggleButton(ImageLoader.BLUE_UPICON);
			_packageOrder.setEnabled(false);
			_packageOrder.setSelectedIcon(ImageLoader.BLUE__DOWNICON);
		}
		return _packageOrder;
	}

	public JTextField get_packagePry() {
		if (_packagePry == null) {
			_packagePry = new JTextField();
			_packagePry.setName("pkgePry");
			_doc = new WizardCustomDocument(WizardCustomDocument.NUMERIC_DATA,
			        1);
			_packagePry.setDocument(_doc);
		}
		return _packagePry;
	}

	public JToggleButton get_projectOrder() {
		if (_projectOrder == null) {
			_projectOrder = new JToggleButton(ImageLoader.BLUE_UPICON);
			_projectOrder.setEnabled(false);
			_projectOrder.setSelectedIcon(ImageLoader.BLUE__DOWNICON);
		}
		return _projectOrder;
	}

	public JTextField get_projectPry() {
		if (_projectPry == null) {
			_projectPry = new JTextField();
			_projectPry.setName("projPry");
			_doc = new WizardCustomDocument(WizardCustomDocument.NUMERIC_DATA,
			        1);
			_projectPry.setDocument(_doc);
		}
		return _projectPry;
	}

	public JPanel get_projectsList() {
		if (_projectsList == null)
			_projectsList = new ListChooser(532, 103);
		return _projectsList.getMainPanel();
	}

	public ButtonGroup get_radioGroup() {
		if (_radioGroup == null) {
			_radioGroup = new ButtonGroup();
			_radioGroup.add(get_auditRadio());
			_radioGroup.add(get_errorRadio());
		}
		return _radioGroup;
	}

	public JButton get_resetButton() {
		if (_resetButton == null)
			_resetButton = new JButton("Reset");
		return _resetButton;
	}

	public JToggleButton get_rulesOrder() {
		if (_rulesOrder == null) {
			_rulesOrder = new JToggleButton(ImageLoader.BLUE_UPICON);
			_rulesOrder.setEnabled(false);
			_rulesOrder.setSelectedIcon(ImageLoader.BLUE__DOWNICON);
		}
		return _rulesOrder;
	}

	public JTextField get_rulesPry() {
		if (_rulesPry == null) {
			_rulesPry = new JTextField();
			_rulesPry.setName("rulePry");
			_doc = new WizardCustomDocument(WizardCustomDocument.NUMERIC_DATA,
			        1);
			_rulesPry.setDocument(_doc);
		}
		return _rulesPry;
	}

	public JTextField get_startDate() {
		if (_startDate == null) {
			_startDate = new JTextField();
			_doc = new WizardCustomDocument(
			        WizardCustomDocument.ALPHANUMERIC_DATE, 10);
			_startDate.setDocument(_doc);
		}
		return _startDate;
	}

	public JPanel get_userIdList() {
		if (_userIdList == null)
			_userIdList = new ListChooser(532, 103);
		return _userIdList.getMainPanel();
	}

	public JToggleButton get_userIdOrder() {
		if (_userIdOrder == null) {
			_userIdOrder = new JToggleButton(ImageLoader.BLUE_UPICON);
			_userIdOrder.setEnabled(false);
			_userIdOrder.setSelectedIcon(ImageLoader.BLUE__DOWNICON);
		}
		return _userIdOrder;
	}

	public JTextField get_userIdPry() {
		if (_userIdPry == null) {
			_userIdPry = new JTextField();
			_userIdPry.setName("userPry");
			_doc = new WizardCustomDocument(WizardCustomDocument.NUMERIC_DATA,
			        1);
			_userIdPry.setDocument(_doc);
		}
		return _userIdPry;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);

	}

	/**
	 * Method initialize
	 */

	public void initialize() {

		try {
			getScrollPane();
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	private Map<String,Object> initMap() {
		Map<String,Object> compMap = new HashMap<String,Object>();
		//compMap.put("auditErrorLabel", get_auditErrorLinkLbl());
		//compMap.put("filterOptLabel", get_filterLinkLbl());
		compMap.put("auditRadio", get_auditRadio());
		compMap.put("errorRadio", get_errorRadio());
		compMap.put("radioGroup", get_radioGroup());
		//compMap.put("envSelLabel", get_envLinkLbl());
		compMap.put("envCombo", get_environments());
		compMap.put("pkgList", get_packageList());
		compMap.put("pkgSortText", get_packagePry());
		compMap.put("pkgSortToggle", get_packageOrder());
		compMap.put("projList", get_projectsList());
		compMap.put("projSortText", get_projectPry());
		compMap.put("projSortToggle", get_projectOrder());
		compMap.put("rulesList", get_busRulesList());
		compMap.put("rulesSortText", get_rulesPry());
		compMap.put("rulesSortToggle", get_rulesOrder());
		compMap.put("userIdList", get_userIdList());
		compMap.put("userIdSortText", get_userIdPry());
		compMap.put("userIdSortToggle", get_userIdOrder());
		compMap.put("datesPanel", getDatesPanel());
		compMap.put("commandPanel", getCommandPanel());
		return compMap;
	}

	private JPanel getDatesPanel() {
		if (_datesPanel == null) {
			Map<String, Object> compMap = new HashMap<String, Object>();
			compMap.put("startDateText", get_startDate());
			compMap.put("endDateText", get_endDate());

			_datesPanel = new PanelBuilderFactory().create(
			        getClass().getResource("AuditErrorGUI_Dates.pls.txt"),
			        compMap).getPanel();
		}
		return _datesPanel;
	}

	private JPanel getCommandPanel() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("goButton", get_goButton());
		compMap.put("resetButton", get_resetButton());

		return new PanelBuilderFactory().create(
		        getClass().getResource("GoReset.pls.txt"), compMap).getPanel();
	}

	private JScrollPane getScrollPane() {
		if (_scrollPane == null)
			_scrollPane = PanelBuilderFactory.createScrollablePanel(getClass()
			        .getResource("AuditErrorGUI.pls.txt"), initMap());

		return _scrollPane;
	}

	public JScrollPane getAuditErrorPanel() {
		return _scrollPane;
	}

}
