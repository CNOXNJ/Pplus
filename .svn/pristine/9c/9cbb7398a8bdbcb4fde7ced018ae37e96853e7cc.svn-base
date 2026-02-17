/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.Date;
import java.text.SimpleDateFormat;

import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.text.JTextComponent;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;
import java.awt.Component;

import org.apache.commons.logging.Log;

import com.toedter.calendar.JDateChooser;

import com.csc.fsg.life.pw.client.AppletConstants;
import com.csc.fsg.life.pw.client.CscProjectComboBoxEditor;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.DateValidationUpd;
import com.csc.fsg.life.pw.client.util.JComponentUtil;
import com.csc.fsg.life.pw.client.util.PlanClientDO;
import com.csc.fsg.life.pw.client.util.WizardCustomDocument;
import com.csc.fsg.life.pw.common.EnvironmentElement;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.NVPair;

/* Modifications: T0103, T0091 */

/**
 * Class CloneCommonScr
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CloneCommonScr implements ItemListener {

	public static final String DATE_FORMAT = "yyyy-MM-dd";

	protected JPanel _ccsPanel = null;

	// refactor plan key.
	protected PlanClientDO planClientData = null;
	/*
	protected JComboBox _environments = null;

	protected JComboBox _companies = null;

	protected JComboBox _products = null;

	protected JComboBox _plans = null;

	protected JComboBox _lobs = null;

	protected JComboBox _states = null;

	protected JComboBox _effDates = null;
	*/
	protected JComboBox _newProjectNames = null;

	protected JTextComponent _newProjectText = null;

	// refactor plan key.
	protected PlanClientDO planClientDataNew = null;
	/*
	protected JComboBox _newEnvironments = null;

	protected JComboBox _newCompanies = null;

	protected JComboBox _newProducts = null;

	protected JDateChooser _newDate = null;

	protected JComboBox _newStateVariations = null;

	protected JComboBox _newLOBs = null;
	*/
	protected JDateChooser _newDate = null;
	protected JTextField _newPlanCode = null;

	protected JTextField _newPlanName = null;

	protected JCheckBox subsetNames_chk = null;

	protected JCheckBox newTefra_chk = null;

	// refactor plan key.
	/*
	private static NVPair companyPrompt = new NVPair(CloneConstants.PROMPT_COMPANY, null);
	private static NVPair productPrompt = new NVPair(CloneConstants.PROMPT_PRODUCT, null);
	private static NVPair planCodePrompt = new NVPair(CloneConstants.PROMPT_PLANCODE, null);
	private static NVPair issueStatePrompt = new NVPair(CloneConstants.PROMPT_ISSUE_STATE, null);
	private static NVPair lobPrompt = new NVPair(CloneConstants.PROMPT_LOB,null);
	private static NVPair planEffDatePrompt = new NVPair(CloneConstants.PROMPT_PLAN_EFFDATE, null);
	*/

	protected boolean isTefraGuideLines = false;

	protected boolean isSubset = false;

	private boolean isBasePlan = false;

	// refactor plan key.
	protected PlanCriteriaTO planCriteria;
	protected PlanCriteriaTO planCriteriaNew;
	/*
	protected String _newSchema;

	protected String _newCompany = null;

	protected String _newProductCode = null;

	protected String _newPlan = null;

	protected String _newIssueState = null;

	protected String _newLob = null;

	protected String _newEffDate = "";

	protected String _newProject = null;

	protected String _schema;

	protected String _company;

	protected String _product;

	protected String _plan;

	protected String _lob;

	protected String _state;

	protected String _effDate;

	// using this field we can deferentiate whether the plan is base or rider
	// plan.
	// permitted values are 'R' and 'B'
	protected String planType = "R";

	protected String prodType = "";

	protected String newProductType = "";
	*/
	protected ProductWizardApplet pwApplet = null;

	private WizardCustomDocument doc = null;

	protected CloneHelper cloneHelper = null;

	protected EnvironmentElement environ = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor CloneCommonScr
	 */

	public CloneCommonScr() {

		// isBasePlan = true;
		this(null, false);

	}

	/**
	 * @param applet
	 * @param basePlan
	 */

	public CloneCommonScr(ProductWizardApplet applet, boolean basePlan) {

		isBasePlan = basePlan;
		pwApplet = applet;
		cloneHelper = new CloneHelper(pwApplet);
		// refactor plan key.
		planCriteria = new PlanCriteriaTO();
		planCriteria.setUserName(pwApplet.getUserId());
		if (isBasePlan) {
			planCriteria.setPlanType("B");
		}
		else {
			planCriteria.setPlanType("R");
		}
		planCriteriaNew = new PlanCriteriaTO(planCriteria);
		planClientData = new PlanClientDO(this);
		planClientData.getEnvironmentsCombo().removeItemListener(this);
		cloneHelper.fillEnvironments(planClientData.getEnvironmentsCombo());
		planClientData.getEnvironmentsCombo().setEnabled(true);
		planClientData.getEnvironmentsCombo().addItemListener(this);
		planClientDataNew = new PlanClientDO(this);
		initialize();
	}

	// refactor plan key.
	/*
	protected JComboBox getEnvironments() {

		if (_environments == null) {
			try {
				_environments = new JComboBox();
				cloneHelper.fillEnvironments(_environments);
				setComboBoxProperties(_environments);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _environments;
	}
	protected JComboBox getCompanies() {

		if (_companies == null) {
			try {
				_companies = new JComboBox();
				resetComboBox(CloneConstants.COMPANY);
				setComboBoxProperties(_companies);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _companies;
	}
	protected JComboBox getProdType_cmb() {

		if (_products == null) {
			try {
				_products = new JComboBox();
				resetComboBox(CloneConstants.PRODUCT);
				setComboBoxProperties(_products);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _products;
	}
	protected JComboBox getPlans() {

		if (_plans == null) {
			try {
				_plans = new JComboBox();
				resetComboBox(CloneConstants.PLAN);
				setComboBoxProperties(_plans);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _plans;
	}
	protected JComboBox getLOB_cmb() {

		if (_lobs == null) {
			try {
				_lobs = new JComboBox();
				resetComboBox(CloneConstants.LOB);
				setComboBoxProperties(_lobs);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _lobs;
	}
	protected JComboBox getStVariation_cmb() {

		if (_states == null) {
			try {
				_states = new JComboBox();
				_states.addItem(CloneConstants.PROMPT_ISSUE_STATE);
				resetComboBox(CloneConstants.STATE);
				setComboBoxProperties(_states);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _states;
	}
	protected JComboBox getEffectiveDates() {

		if (_effDates == null) {
			try {
				_effDates = new JComboBox();
				resetComboBox(CloneConstants.PLAN_EFF_DATE);
				setComboBoxProperties(_effDates);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _effDates;
	}
	protected JComboBox getNewProduct() {

		if (_newProducts == null) {
			try {
				_newProducts = new JComboBox();
				_newProducts.addItem(CloneConstants.PROMPT_PRODUCT);
				resetComboBox(CloneConstants.NEWPRODUCT);
				setComboBoxProperties(_newProducts);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _newProducts;
	}
	protected JComboBox getNewCompanys() {

		if (_newCompanies == null) {
			try {
				_newCompanies = new JComboBox();
				_newCompanies.addItem(CloneConstants.PROMPT_COMPANY);
				resetComboBox(CloneConstants.NEWCOMPANY);
				setComboBoxProperties(_newCompanies);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _newCompanies;
	}
	 */

	protected JDateChooser getNewDate() {
		if (_newDate == null) {
			try {
				_newDate = new JDateChooser(new Date(),DATE_FORMAT);
				JComponentUtil.setEnabled(_newDate, false);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _newDate;
	}

	/**
	 * Method getProjectNames
	 * 
	 * @return
	 */

	protected JComboBox getProjectNames() {

		if (_newProjectNames == null) {
			try {
				_newProjectNames = new JComboBox();
				resetComboBox(PlanClientDO.PROJECT_NAME_INDEX);
				setComboBoxProperties(_newProjectNames);
				// projects combo is editable
				_newProjectNames.setEditable(true);
				// WMA TT SPR# 618 - use custom editor for project name
				_newProjectNames.setEditor(new CscProjectComboBoxEditor());
				// save the text field of the combo box.
				// we need it so we can tell when the user has typed something
				Component[] comps = _newProjectNames.getComponents();
				for (Component comp : comps) {
					if (comp instanceof JTextComponent) {
						_newProjectText = (JTextComponent) comp;
						// add a listener that enables/disables environments
						// when the user types
						_newProjectText.addCaretListener(new CaretListener() {
							public void caretUpdate(CaretEvent te) {
								resetComboBox(PlanClientDO.ENVIRONMENT_NEW_INDEX);
								String project = _newProjectText.getText();
								if ( project != null && project.trim().length() > 0 ) {
									planClientDataNew.getEnvironmentsCombo().setEnabled(true);
								} else {
									planClientDataNew.getEnvironmentsCombo().setEnabled(false);
								}
							}
						});
					}
				}
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _newProjectNames;
	}

	// refactor plan key.
	/*
	protected JComboBox getNewEnvironments() {

		if (_newEnvironments == null) {
			try {
				_newEnvironments = new JComboBox();
				_newEnvironments.addItem(CloneConstants.PROMPT_ENVIRONMENT);
				resetComboBox(CloneConstants.NEWENVIRONMENT);
				setComboBoxProperties(_newEnvironments);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _newEnvironments;
	}
	protected JComboBox getNewLOB() {

		if (_newLOBs == null) {
			try {
				_newLOBs = new JComboBox();
				_newLOBs.addItem(CloneConstants.PROMPT_LOB);
				resetComboBox(CloneConstants.NEWLOB);
				setComboBoxProperties(_newLOBs);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _newLOBs;
	}
	 */

	protected JTextField getNewPlanCode() {

		if (_newPlanCode == null) {
			try {
				_newPlanCode = new JTextField();
				resetComboBox(PlanClientDO.PLAN_CODE_NEW_INDEX);
				doc = new WizardCustomDocument(
				        WizardCustomDocument.ALPHANUMERIC_DATA, 6);
				_newPlanCode.setDocument(doc);
				_newPlanCode.addCaretListener(new CaretListener() {

					public void caretUpdate(CaretEvent te) {
						String value = _newPlanCode.getText().trim();
						if (!value.equals("")) {
							planCriteriaNew.setPlanCode(value);
							JComponentUtil.setEnabled(_newDate, true);
							planClientDataNew.getIssueStatesCombo().setEnabled(true);
						} else {
							planCriteriaNew.setPlanCode(null);
							resetComboBox(PlanClientDO.ISSUE_STATE_NEW_INDEX);
							resetComboBox(PlanClientDO.LINE_OF_BUSINESS_NEW_INDEX);
							JComponentUtil.setEnabled(_newDate, false);
							planClientDataNew.getIssueStatesCombo().setEnabled(false);
						}
					}
				});
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _newPlanCode;
	}

	/**
	 * Method getNewPlanName
	 * 
	 * @return
	 */

	protected JTextField getNewPlanName() {

		if (_newPlanName == null) {
			try {
				doc = new WizardCustomDocument(
				        WizardCustomDocument.ALPHANUMERIC_DATA, 30);
				_newPlanName = new JTextField();
				resetComboBox(PlanClientDO.PLAN_NAME_NEW_INDEX);
				_newPlanName.setDocument(doc);
				_newPlanName.addCaretListener(new CaretListener() {

					public void caretUpdate(CaretEvent te) {

						if (!(_newPlanName.getText().trim().equals(""))) {
							_newPlanCode.setEnabled(true);
						} else {
							resetComboBox(PlanClientDO.ISSUE_STATE_NEW_INDEX);
							resetComboBox(PlanClientDO.LINE_OF_BUSINESS_NEW_INDEX);
							_newPlanCode.setEnabled(false);
						}
					}
				});
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _newPlanName;
	}

	// refactor plan key.
	/*
	protected JComboBox getNewStateVar() {

		if (_newStateVariations == null) {
			try {
				_newStateVariations = new JComboBox();
				_newStateVariations.addItem(CloneConstants.PROMPT_ISSUE_STATE);
				resetComboBox(CloneConstants.NEWSTATE);
				setComboBoxProperties(_newStateVariations);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _newStateVariations;
	}
	*/

	/**
	 * Method getSubsetNames_chk
	 * 
	 * @return
	 */

	protected JCheckBox getSubsetNames_chk() {

		if (subsetNames_chk == null) {
			try {
				subsetNames_chk = new JCheckBox();
				subsetNames_chk.setOpaque(false);
				subsetNames_chk.setText("Yes");
				subsetNames_chk.addItemListener(this);
				subsetNames_chk.setEnabled(true);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return subsetNames_chk;
	}

	/**
	 * Method getTefra_chk
	 * 
	 * @return
	 */

	protected JCheckBox getTefra_chk() {

		if (newTefra_chk == null) {
			try {
				newTefra_chk = new JCheckBox();
				newTefra_chk.setText("Yes");
				newTefra_chk.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return newTefra_chk;
	}

	/**
	 * @param exception
	 */

	protected void handleException(java.lang.Throwable exception) {

		_log.error(exception.getMessage(), exception);
	}

	/**
	 * Method initialize
	 */

	protected void initialize() {

		try {
			get_ccsPanel();
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	public JPanel get_ccsPanel() {
		if (_ccsPanel == null) {
			if (isBasePlan)
				_ccsPanel = PanelBuilderFactory.createPanel(getClass()
				        .getResource("CloneCommonScrPlan.pls.txt"),
				        initPlanMap());
			else
				_ccsPanel = PanelBuilderFactory.createPanel(getClass()
				        .getResource("CloneCommonScrRider.pls.txt"),
				        initRiderMap());
		}
		return _ccsPanel;
	}

	private Map<String, Object> initPlanMap() {
		// refactor plan key.
		Map<String, Object> compMap = planClientData.toHashMap("Combo");
		compMap.putAll(planClientDataNew.toHashMap("NewCombo"));
		compMap.put("projCombo", getProjectNames());
		compMap.put("planTextField", getNewPlanName());
		compMap.put("planCodeTextField", getNewPlanCode());
		compMap.put("dateNewPlan", getNewDate());
		compMap.put("chkTefra", getTefra_chk());
		compMap.put("chkSubset", getSubsetNames_chk());
		return compMap;
		/*
		Map compMap = new HashMap();
		compMap.put("envCombo", getEnvironments());
		compMap.put("companyCombo", getCompanies());
		compMap.put("prodCombo", getProdType_cmb());
		compMap.put("planCombo", getPlans());
		compMap.put("stateCombo", getStVariation_cmb());
		compMap.put("lobCombo", getLOB_cmb());
		compMap.put("effDate", getEffectiveDates());
		compMap.put("projCombo", getProjectNames());
		compMap.put("envCombo1", getNewEnvironments());
		compMap.put("companyCombo1", getNewCompanys());
		compMap.put("prodCombo1", getNewProduct());
		compMap.put("planTextField", getNewPlanName());
		compMap.put("planCodeTextField", getNewPlanCode());
		compMap.put("dateNewPlan", getNewDate());
		compMap.put("stateCombo1", getNewStateVar());
		compMap.put("lobCombo1", getNewLOB());
		compMap.put("chkTefra", getTefra_chk());
		compMap.put("chkSubset", getSubsetNames_chk());
		return compMap;
		*/
	}

	private Map<String, Object> initRiderMap() {
		// refactor plan key.
		Map<String, Object> compMap = planClientData.toHashMap("Combo");
		compMap.putAll(planClientDataNew.toHashMap("NewCombo"));
		compMap.put("projCombo", getProjectNames());
		compMap.put("planTextField", getNewPlanName());
		compMap.put("planCodeTextField", getNewPlanCode());
		compMap.put("dateNewPlan", getNewDate());
		compMap.put("chkSubset", getSubsetNames_chk());
		return compMap;
		/*
		Map compMap = new HashMap();
		compMap.put("envCombo", getEnvironments());
		compMap.put("companyCombo", getCompanies());
		compMap.put("prodCombo", getProdType_cmb());
		compMap.put("planCombo", getPlans());
		compMap.put("stateCombo", getStVariation_cmb());
		compMap.put("lobCombo", getLOB_cmb());
		compMap.put("effDate", getEffectiveDates());
		compMap.put("projCombo", getProjectNames());
		compMap.put("envCombo1", getNewEnvironments());
		compMap.put("companyCombo1", getNewCompanys());
		compMap.put("prodCombo1", getNewProduct());
		compMap.put("planTextField", getNewPlanName());
		compMap.put("planCodeTextField", getNewPlanCode());
		compMap.put("dateNewPlan", getNewDate());
		compMap.put("stateCombo1", getNewStateVar());
		compMap.put("lobCombo1", getNewLOB());
		compMap.put("chkSubset", getSubsetNames_chk());
		return compMap;
		*/
	}

	/**
	 * @param ie
	 */

	public void itemStateChanged(ItemEvent ie) {
	}

	/**
	 * @param item
	 */

	protected void resetComboBox(int item) {

		switch (item) {

		case PlanClientDO.COMPANY_CODE_INDEX:
			planCriteria.setCompanyCode(null);
			planClientData.resetCompanyCodesCombo();
				break;
		case PlanClientDO.PRODUCT_CODE_INDEX:
			planCriteria.setProductCode(null);
			planClientData.resetProductCodesCombo();
				break;
		case PlanClientDO.PLAN_CODE_INDEX:
			planCriteria.setPlanCode(null);
			planClientData.resetPlanCodesCombo();
				break;
		case PlanClientDO.LINE_OF_BUSINESS_INDEX:
			planCriteria.setLineOfBusiness(null);
			planClientData.resetLinesOfBusinessCombo();
			break;
		case PlanClientDO.ISSUE_STATE_INDEX:
			planCriteria.setIssueState(null);
			planClientData.resetIssueStatesCombo();
			break;
		case PlanClientDO.EFFECTIVE_DATE_INDEX:
			planCriteria.setEffectiveDate(null);
			planClientData.resetEffectiveDatesCombo();
			break;
		case PlanClientDO.COMPANY_CODE_NEW_INDEX:
			planCriteriaNew.setCompanyCode(null);
			planClientDataNew.resetCompanyCodesCombo();
			break;
		case PlanClientDO.PRODUCT_CODE_NEW_INDEX:
			planCriteriaNew.setProductCode(null);
			planClientDataNew.getProductCodesCombo().setSelectedIndex(0);
			planClientDataNew.getProductCodesCombo().setEnabled(false);
				break;
		case PlanClientDO.ENVIRONMENT_NEW_INDEX:
			planCriteriaNew.setEnvironment(null);
			planClientDataNew.getEnvironmentsCombo().setSelectedIndex(0);
			planClientDataNew.getEnvironmentsCombo().setEnabled(false);
			break;
		case PlanClientDO.ISSUE_STATE_NEW_INDEX:
			planCriteriaNew.setIssueState(null);
			planClientDataNew.getIssueStatesCombo().setSelectedIndex(0);
			planClientDataNew.getIssueStatesCombo().setEnabled(false);
			break;
		case PlanClientDO.LINE_OF_BUSINESS_NEW_INDEX:
			planCriteriaNew.setLineOfBusiness(null);
			planClientDataNew.getLinesOfBusinessCombo().setSelectedIndex(0);
			planClientDataNew.getLinesOfBusinessCombo().setEnabled(false);
			break;
		case PlanClientDO.PROJECT_NAME_INDEX:
			planCriteriaNew.setProjectName(null);
				_newProjectNames.setSelectedIndex(-1);
				_newProjectNames.setEnabled(false);
				break;
		case PlanClientDO.PLAN_NAME_NEW_INDEX:
				_newPlanName.setText("");
				_newPlanName.setEnabled(false);
				break;
		case PlanClientDO.PLAN_CODE_NEW_INDEX:
			planCriteriaNew.setPlanCode(null);
				_newPlanCode.setText("");
				_newPlanCode.setEnabled(false);
				break;
		}
	}

	/**
	 * @param data
	 */

	protected void parseData(String data) {

		if (data == null || data.trim().length() == 0)
			return;

		try {
			StringTokenizer tokenizer = new StringTokenizer(data, "\n");

			while (tokenizer.hasMoreTokens()) {
				String line = tokenizer.nextToken();

				populateLists(line);
			}
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	/**
	 * @param list
	 */

	protected void populateLists(String list) {

		try {
			StringTokenizer tokenizer1 = new StringTokenizer(list, "\t");

			if (tokenizer1.countTokens() < 1) {
				return;
			}

			String firstToken = tokenizer1.nextToken();
			JComboBox cmb = null;

			if (firstToken.equalsIgnoreCase(PlanCriteriaTO.PROJECT_NAME)) {
				cmb = getProjectNames();
				cmb.removeAllItems();
				while (tokenizer1.hasMoreTokens()) {
					cmb.addItem(tokenizer1.nextToken());
				}
				// Default to nothing selected so user can type
				cmb.setSelectedIndex(-1);

			} else if (firstToken.trim().equalsIgnoreCase(PlanCriteriaTO.COMPANY_CODE_NAME)) {
				planClientDataNew.resetCompanyCodesCombo();
				cmb = planClientDataNew.getCompanyCodesCombo();
				while (tokenizer1.hasMoreTokens()) {
					cmb.addItem(tokenizer1.nextToken());
				}

			} else if (firstToken.equalsIgnoreCase(PlanCriteriaTO.LINE_OF_BUSINESS_NAME)) {
				planClientDataNew.resetLinesOfBusinessCombo();
				cmb = planClientDataNew.getLinesOfBusinessCombo();
				while (tokenizer1.hasMoreTokens()) {
					cmb.addItem(tokenizer1.nextToken());
				}
			} else if (firstToken.equalsIgnoreCase(PlanCriteriaTO.PRODUCT_CODE_NAME)) {
				planClientDataNew.resetProductCodesCombo();
				cmb = planClientDataNew.getProductCodesCombo();
				while (tokenizer1.hasMoreTokens()) {
					cmb.addItem(tokenizer1.nextToken());
				}
			} else if (firstToken.equalsIgnoreCase(PlanCriteriaTO.ISSUE_STATE_NAME)) {
				planClientDataNew.resetIssueStatesCombo();
				cmb = planClientDataNew.getIssueStatesCombo();
				while (tokenizer1.hasMoreTokens()) {
					String stcode = tokenizer1.nextToken().trim();

					/* temp fix as allowable database has * and ** as values */
					if (!stcode.equals("*") && !stcode.equals("**")) {
						cmb.addItem(stcode);
					}
				}
			}

			// cloneHelper.fillDates(_newMonths, _newDays, _newYears);
			cloneHelper.fillEnvironments(planClientDataNew.getEnvironmentsCombo());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	/*
	protected String getEnvironment() {
		return _schema.trim();
	}
	protected String getCompany() {
		return _company.trim();
	}
	protected String getProduct() {
		return _product.trim();
	}
	protected String getPlanCode() {
		return _plan.trim();
	}
	protected String getIssueState() {

		return (_state != null) ? _state.trim() : _state;
	}
	protected String getLob() {

		return (_lob != null) ? _lob.trim() : _lob;
	}
	protected String getEffDate() {
		return _effDate.trim();
	}
	protected String getNewEnvironment() {
		return _newSchema;
	}
	*/

	/**
	 * Method getEnvironmentElement
	 * 
	 * @return
	 */

	public EnvironmentElement getEnvironmentElement() {
		return environ;
	}

	/*
	protected String getNewCompany() {
		return _newCompany;
	}
	*/

	/**
	 * Method getNewProject
	 * 
	 * @return
	 */

	protected String getNewProject() {
		String project = (String) (_newProjectNames.getSelectedItem());
		planCriteriaNew.setProjectName(project);
		return planCriteriaNew.getProjectName();
		/*
		if (project != null) {
			project.trim();
			if (project.length() > 0) {
				project.toUpperCase();
				_newProject = project;
			}
		}
		return _newProject;
		*/
	}

	/**
	 * Method getNewEffDate
	 * 
	 * @return
	 */

	protected String getNewEffDate() {
		Date dt = getNewDate().getDate();
		SimpleDateFormat fmt = new SimpleDateFormat(DATE_FORMAT);
		String sdate = fmt.format(dt);
		return sdate;
	}

	/*
	protected String getProductPrefix() {
		return newProductType;
	}
	protected String getProductSuffix() {
		return _newProductCode.substring(1, 2);
	}
	protected String getNewIssueState() {

		String value = _newIssueState.substring(0, _newIssueState.indexOf("-"));

		return (value != null) ? value.trim() : value;
	}
	protected String getNewLob() {

		return (_newLob != null) ? _newLob.trim() : _newLob;
	}
	protected String getNewPlnCode() {

		if ((getNewPlanCode().getText()) == null
		        || (getNewPlanCode().getText()).equals("")) {
			String t = ((NVPair) getPlans().getSelectedItem()).getValue();

			return t.trim();
		}
		return getNewPlanCode().getText();
	}
	*/

	/**
	 * Method getPlanName
	 * 
	 * @return
	 */

	public String getPlanName() {
		return getNewPlanName().getText().trim();
	}

	/**
	 * Method getNewTableSubset
	 * 
	 * @return
	 */

	protected String getNewTableSubset() {

		DateValidationUpd dv = new DateValidationUpd();
		String code = getNewPlanCode().getText();

		if ((code == null) || (code.equals(""))) {
			code = ((NVPair) planClientDataNew.getPlanCodesCombo().getSelectedItem()).getValue();
		}

		return code + dv.getMonth() + dv.getDay() + dv.getYear();
	}

	/**
	 * Method isNewSubset
	 * 
	 * @return
	 */

	protected String isNewSubset() {

		if (isSubset) {
			return "Y";
		} else {
			return "N";
		}
	}

	/**
	 * Method containsNewSubsets
	 * 
	 * @return
	 */

	public boolean containsNewSubsets() {

		return (!planCriteria.getEnvironment().equals(planCriteriaNew.getEnvironment())
				|| !planCriteria.getCompanyCode().equals(planCriteriaNew.getCompanyCode()) || isSubset);

	}

	/**
	 * Method getParameters
	 * 
	 * @return
	 */

	public NVPair[] getParameters() {

		ArrayList<NVPair> al = new ArrayList<NVPair>();

		al.add(new NVPair("filter", "plan"));
		al.add(new NVPair("changes", pwApplet
		        .getViewMode(AppletConstants.VIEW_WITH_CHANGES)));
		al.add(new NVPair("orphans", "false"));

		// refactor plan key.
		planCriteriaNew.setViewChanges(true);
	   	al.add(new NVPair(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteriaNew.toStream()));
		if (planCriteriaNew.getProjectName() == null) 
			al.add(new NVPair(PlanCriteriaTO.PROJECT_NAME_KEY,"None"));
		/*
		if (_newCompany != null) {
			al.add(new NVPair("company", _newCompany));
		}
		if (_newProductCode != null) {
			al.add(new NVPair("product", _newProductCode.substring(0,
			        _newProductCode.indexOf("-")).trim()));
		}
		if (getNewPlnCode() != null) {
			al.add(new NVPair("plan_code", getNewPlnCode().trim()));
		}

		if (_newIssueState != null) {
			al.add(new NVPair("issue_state", getNewIssueState().trim()));
		}

		if (_newLob != null) {
			al.add(new NVPair("lob", getNewLob().trim()));
		}

		if (_newEffDate != null) {
			al.add(new NVPair("eff_date", getNewEffDate().trim()));
		}

		if (getNewProject() != null) {
			al.add(new NVPair("Projects", getNewProject().toUpperCase()));
		} else {
			al.add(new NVPair("Projects", "None"));
		}
		*/

		NVPair nvp[] = new NVPair[al.size()];

		for (int i = 0; i < al.size(); i++) {
			nvp[i] = al.get(i);
		}

		return nvp;
	}

	/**
	 * Method resetAll
	 */

	protected void resetAll() {

		if ((planClientData.getEnvironmentsCombo() != null) && (planClientData.getEnvironmentsCombo().getItemCount() > 0)) {
			planClientData.getEnvironmentsCombo().setSelectedIndex(0);
		}
		if ((planClientData.getCompanyCodesCombo() != null) && (planClientData.getCompanyCodesCombo().getItemCount() > 0)) {
			planClientData.getCompanyCodesCombo().setSelectedIndex(0);
		}
		if ((planClientData.getProductCodesCombo() != null) && (planClientData.getProductCodesCombo().getItemCount() > 0)) {
			planClientData.getProductCodesCombo().setSelectedIndex(0);
		}
		if ((planClientData.getPlanCodesCombo() != null) && (planClientData.getPlanCodesCombo().getItemCount() > 0)) {
			planClientData.getPlanCodesCombo().setSelectedIndex(0);
		}
		if ((planClientData.getIssueStatesCombo() != null) && (planClientData.getIssueStatesCombo().getItemCount() > 0)) {
			planClientData.getIssueStatesCombo().setSelectedIndex(0);
		}
		if ((planClientData.getLinesOfBusinessCombo() != null) && (planClientData.getLinesOfBusinessCombo().getItemCount() > 0)) {
			planClientData.getLinesOfBusinessCombo().setSelectedIndex(0);
		}
		if ((planClientData.getEffectiveDatesCombo() != null) && (planClientData.getEffectiveDatesCombo().getItemCount() > 0)) {
			planClientData.getEffectiveDatesCombo().setSelectedIndex(0);
		}
		if (_newProjectNames != null) {
			_newProjectNames.setSelectedIndex(-1);
		}
		if ((planClientDataNew.getEnvironmentsCombo() != null) && (planClientDataNew.getEnvironmentsCombo().getItemCount() > 0)) {
			planClientDataNew.getEnvironmentsCombo().setSelectedIndex(0);
		}
		if ((planClientDataNew.getCompanyCodesCombo() != null) && (planClientDataNew.getCompanyCodesCombo().getItemCount() > 0)) {
			planClientDataNew.getCompanyCodesCombo().setSelectedIndex(0);
		}
		if ((planClientDataNew.getIssueStatesCombo() != null)
				&& (planClientDataNew.getIssueStatesCombo().getItemCount() > 0)) {
			planClientDataNew.getIssueStatesCombo().setSelectedIndex(0);
		}
		if ((planClientDataNew.getLinesOfBusinessCombo() != null) && (planClientDataNew.getLinesOfBusinessCombo().getItemCount() > 0)) {
			planClientDataNew.getLinesOfBusinessCombo().setSelectedIndex(0);
		}

		_newPlanName.setText("");
		_newPlanCode.setText("");
		planCriteria.setProductCode(null);
		planCriteriaNew.setProductCode(null);
		/*
		prodType = "";
		newProductType = "";
		*/
		// cloneHelper.fillDates(_newMonths, _newDays, _newYears);
	}

	private void setComboBoxProperties(JComboBox comboBox) {
		comboBox.setEditable(false);
		comboBox.addItemListener(this);
	}

	public PlanCriteriaTO getPlanCriteria() {
		return planCriteria;
	}

	public void setPlanCriteria(PlanCriteriaTO planCriteria) {
		this.planCriteria = planCriteria;
	}

	public PlanCriteriaTO getPlanCriteriaNew() {
		return planCriteriaNew;
	}

	public void setPlanCriteriaNew(PlanCriteriaTO planCriteriaNew) {
		this.planCriteriaNew = planCriteriaNew;
	}
	
	/**
	 * @param args
	 */

}
