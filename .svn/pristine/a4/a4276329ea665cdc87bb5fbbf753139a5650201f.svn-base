/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi.brcc;

import java.awt.event.*;
import java.io.*;
import java.util.*;

import javax.swing.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.*;

/**
 * Class CntyCheckMainImpl
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/* Modifications: T0103, T0091, ENH961, WMABASEIXI-3607 ,T0120*/
// WMABASEIXI-3607 - added removeCategoryPanel and called it upon selecting eff date

public class CntyCheckMainImpl extends CntyCheckMainGUI implements
        ICntyPlanInfo {

	// public static final String FILTER_SERVLET =
	// "servlet/SummaryFilterSpecServlet";

	// refactor plan key.
	private PlanCriteriaTO planCriteria;
	/*
	public static final int COMPANY = 0;
	public static final int PRODUCT = 1;
	public static final int PLAN = 2;
	public static final int LOB = 3;
	public static final int STATE = 4;
	public static final int PLAN_EFF_DATE = 5;

	private static final String PROMPT_ENVIRONMENT = "Environment";
	private static final String PROMPT_COMPANY = "Company";
	private static final String PROMPT_PRODUCT = "Product";
	private static final String PROMPT_PLANCODE = "Plan Code";
	private static final String PROMPT_LOB = "Line of Business";
	private static final String PROMPT_ISSUE_STATE = "Issue State";
	private static final String PROMPT_PLAN_EFFDATE = "Plan Effective Date";

	private static NVPair _companyPrompt = new NVPair(PROMPT_COMPANY, null);
	private static NVPair _productPrompt = new NVPair(PROMPT_PRODUCT, null);
	private static NVPair _planCodePrompt = new NVPair(PROMPT_PLANCODE, null);
	private static NVPair _issueStatePrompt = new NVPair(PROMPT_ISSUE_STATE,
	        null);
	private static NVPair _lobPrompt = new NVPair(PROMPT_LOB, null);
	private static NVPair _planEffDatePrompt = new NVPair(PROMPT_PLAN_EFFDATE,
	        null);

	private String _schema;
	private String _company;
	private String _product;
	private String _plan;
	private String _lob;
	private String _state;
	private String _effDate;
	*/	

	private static final char _delim = '\t';

	private static Log _log = PWClientLogManager.getLog();

	private HttpComm _httpComm;

	private boolean flag = false;

	private int mode = AppletConstants.VIEW_WITH_CHANGES;

	private CntyCheckMainImpl cntyCheck;

	/**
	 * Constructor CntyCheckMainImpl
	 * 
	 * @param parent
	 * @param httpComm
	 * @throws IOException
	 */

	public CntyCheckMainImpl(ProductWizardApplet parent, HttpComm httpComm)
	         {

		super(parent);
		_httpComm = httpComm;
		planCriteria = new PlanCriteriaTO();
		if (mode == AppletConstants.VIEW_WITH_CHANGES) 
			planCriteria.setViewChanges(true);

		initComponents(_parent.getAuthorizedEnvironments());
		cntyCheck = this;

	}

	private void appendToComboBox(JComboBox combo, NVPair[] nvp) {

		if (nvp != null) {
			for (NVPair element : nvp) {
				combo.addItem(element);
			}

			combo.setEnabled(true);
		}
	}

	private void appendToProductComboBox(JComboBox combo, NVPair[] nvp) {

		if (nvp != null) {
			for (NVPair element : nvp) {
				combo.addItem(element);

			}

			NVPair nvp1 = new NVPair("U*-U*", "U*");

			combo.addItem(nvp1);
			combo.setEnabled(true);
		}
	}
	private String getNextPlanKeyErrorMessage() {
		String s = null;
		if (planCriteria.getCompanyCode() == null)
			s = "Error getting companies";
		else if (planCriteria.getProductCode() == null)
			s = "Error getting products";
		else if (planCriteria.getPlanCode() == null)
			s = "Error getting plans";
		else if (planCriteria.getIssueState() == null)
			s = "Error getting issue states";
		else if (planCriteria.getLineOfBusiness() == null)
			s = "Error getting LOBs";
		else if (planCriteria.getEffectiveDate() == null)
			s = "Error getting plan effective dates";
		return s;
	}
	
	private NVPair[] getNextPlanKey() {
		StringBuffer sb = new StringBuffer(4096);
		NVPair results[] = null;
		try {
			_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
			_httpComm.addFormParameter("brccFilter", "YES");
			_httpComm.addFormParameter(Actions.ACTION, Actions.SummaryFilterSpecAction);
			int rc = _httpComm.postForm(sb, false);

			if (rc == 200) {
				results = parseData(sb);
				//if (planCriteria.getCompanyCode() == null)
					//results = applyCompLvlSecurity(planCriteria.getEnvironment(), results);
			}
			else {
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
			}
		} catch (Exception e) {
			results = null;
			CscModalDialog.showError(getNextPlanKeyErrorMessage(),"Communication Error");
		}
		return results;
	}

	public void resetFilters() {
		if (planClientData.getEnvironmentsCombo() != null) {
			if (planClientData.getEnvironmentsCombo().getSelectedIndex() > 0)
				planClientData.getEnvironmentsCombo().setSelectedIndex(0);
		}
	}

//	private NVPair[] applyCompLvlSecurity(String envSchema, NVPair[] results) {
//
//		if ((results == null) || (results.length == 0)) {
//			return null;
//		}
//		User user = _parent.getUser();
//		ArrayList<NVPair> al = new ArrayList<NVPair>();
//
//		for (NVPair result : results) {
//			// if (user.getAuthority(envSchema, results[i].getValue()) != 0) {
//			// al.add(results[i]);
//			// }
//			if (user.isPermitted(envSchema, result.getValue(),
//			        PolicyConstants.VIEW)) {
//				al.add(result);
//			}
//		}
//		if (al.size() == 0) {
//			return null;
//		}
//		NVPair nvp[] = new NVPair[al.size()];
//
//		for (int i = 0; i < al.size(); i++) {
//			nvp[i] = al.get(i);
//		}
//
//		return nvp;
//	}

	// TT wma SPR 6168 - handle reset selections (i.e. selection index == 0)
	private void initComponents(Vector<EnvironmentElement> env) {

		EnvironmentElement prompt = new EnvironmentElement(0,
				PlanClientDO.ENVIRONMENT_PROMPT, "");

		planClientData.getEnvironmentsCombo().addItem(prompt);

		for (int i = 0; i < env.size(); i++) {
			planClientData.getEnvironmentsCombo().addItem(env.elementAt(i));
		}

		planClientData.getEnvironmentsCombo().setEditable(false);
		planClientData.getEnvironmentsCombo().setSelectedIndex(0);

		resetComboBox(PlanClientDO.COMPANY_CODE_INDEX);
		resetComboBox(PlanClientDO.PRODUCT_CODE_INDEX);
		resetComboBox(PlanClientDO.PLAN_CODE_INDEX);
		resetComboBox(PlanClientDO.ISSUE_STATE_INDEX);
		resetComboBox(PlanClientDO.LINE_OF_BUSINESS_INDEX);
		resetComboBox(PlanClientDO.EFFECTIVE_DATE_INDEX);

		ActionListener al = new ActionListener() {

			BrccAnnCateg annPanel;

			BrccULCateg ulPanel;

			BrccTLCateg tlPanel;

			BrccFilterFrame brccFrame;

			public void actionPerformed(ActionEvent e) {

				if (e.getSource() == planClientData.getEnvironmentsCombo()) {
					resetComboBox(PlanClientDO.COMPANY_CODE_INDEX);
					resetComboBox(PlanClientDO.PRODUCT_CODE_INDEX);
					resetComboBox(PlanClientDO.PLAN_CODE_INDEX);
					resetComboBox(PlanClientDO.ISSUE_STATE_INDEX);
					resetComboBox(PlanClientDO.LINE_OF_BUSINESS_INDEX);
					resetComboBox(PlanClientDO.EFFECTIVE_DATE_INDEX);

					flag = false;

					if (planClientData.getEnvironmentsCombo().getSelectedIndex() > 0) {

						_nextButton.setEnabled(false);
						EnvironmentElement env = (EnvironmentElement) planClientData.getEnvironmentsCombo()
						        .getSelectedItem();

						String environment = env.getSchema();
						planCriteria.setEnvironment(environment);

						// refactor plan key.
						NVPair[] planKeyPairs = getNextPlanKey();

						appendToComboBox(planClientData.getCompanyCodesCombo(), planKeyPairs);
					} else {
						if (planClientData.getEnvironmentsCombo().getSelectedIndex() == 0)
							planCriteria.setEnvironment("");
						_nextButton.setEnabled(false);
					}

				}

				if (e.getSource() == planClientData.getCompanyCodesCombo()) {

					resetComboBox(PlanClientDO.PRODUCT_CODE_INDEX);
					resetComboBox(PlanClientDO.PLAN_CODE_INDEX);
					resetComboBox(PlanClientDO.ISSUE_STATE_INDEX);
					resetComboBox(PlanClientDO.LINE_OF_BUSINESS_INDEX);
					resetComboBox(PlanClientDO.EFFECTIVE_DATE_INDEX);

					if (planClientData.getCompanyCodesCombo().getSelectedIndex() > 0) {
						NVPair p = (NVPair) planClientData.getCompanyCodesCombo().getSelectedItem();
						planCriteria.setCompanyCode(p.getValue());
						NVPair[] planKeyPairs = getNextPlanKey();
						appendToProductComboBox(planClientData.getProductCodesCombo(), planKeyPairs);
					} else if (planClientData.getCompanyCodesCombo().getSelectedIndex() == 0) {
						planCriteria.setCompanyCode("");
					}

				}
				if (e.getSource() == planClientData.getProductCodesCombo()) {
					resetComboBox(PlanClientDO.PLAN_CODE_INDEX);
					resetComboBox(PlanClientDO.ISSUE_STATE_INDEX);
					resetComboBox(PlanClientDO.LINE_OF_BUSINESS_INDEX);
					resetComboBox(PlanClientDO.EFFECTIVE_DATE_INDEX);

					removeCategoryPanel();

					if (planClientData.getProductCodesCombo().getSelectedIndex() > 0) {
						NVPair p = (NVPair) planClientData.getProductCodesCombo().getSelectedItem();
						planCriteria.setProductCode(p.getValue());
						NVPair[] planKeyPairs = getNextPlanKey();
						appendToComboBox(planClientData.getPlanCodesCombo(), planKeyPairs);
					} else if (planClientData.getProductCodesCombo().getSelectedIndex() == 0) {
						planCriteria.setProductCode("");
					}
				}
				if (e.getSource() == planClientData.getPlanCodesCombo()) {
					resetComboBox(PlanClientDO.ISSUE_STATE_INDEX);
					resetComboBox(PlanClientDO.LINE_OF_BUSINESS_INDEX);
					resetComboBox(PlanClientDO.EFFECTIVE_DATE_INDEX);

					get_nextButton().setEnabled(false);

					if (planClientData.getPlanCodesCombo().getSelectedIndex() > 0) {
						NVPair p = (NVPair) planClientData.getPlanCodesCombo().getSelectedItem();
						planCriteria.setPlanCode(p.getValue());
						NVPair[] planKeyPairs = getNextPlanKey();
						appendToComboBox(planClientData.getIssueStatesCombo(), planKeyPairs);
					} else if (planClientData.getPlanCodesCombo().getSelectedIndex() == 0) {
						planCriteria.setPlanCode("");
					}
					
				}
				if (e.getSource() == planClientData.getIssueStatesCombo()) {

					resetComboBox(PlanClientDO.LINE_OF_BUSINESS_INDEX);
					resetComboBox(PlanClientDO.EFFECTIVE_DATE_INDEX);

					get_nextButton().setEnabled(false);

					if (planClientData.getIssueStatesCombo().getSelectedIndex() > 0) {
						NVPair p = (NVPair) planClientData.getIssueStatesCombo().getSelectedItem();
						planCriteria.setIssueState(p.getValue());
						NVPair[] planKeyPairs = getNextPlanKey();
						appendToComboBox(planClientData.getLinesOfBusinessCombo(), planKeyPairs);
					} else if (planClientData.getIssueStatesCombo().getSelectedIndex() == 0) {
						planCriteria.setIssueState("");
					}

				}
				if (e.getSource() == planClientData.getLinesOfBusinessCombo()) {
					resetComboBox(PlanClientDO.EFFECTIVE_DATE_INDEX);

					get_nextButton().setEnabled(false);

					if (planClientData.getLinesOfBusinessCombo().getSelectedIndex() > 0) {
						NVPair p = (NVPair) planClientData.getLinesOfBusinessCombo().getSelectedItem();
						planCriteria.setLineOfBusiness(p.getValue());
						NVPair[] planKeyPairs = getNextPlanKey();
						appendToComboBox(planClientData.getEffectiveDatesCombo(), planKeyPairs);
					} else if (planClientData.getLinesOfBusinessCombo().getSelectedIndex() == 0) {
						planCriteria.setLineOfBusiness("");
					}

				}
				if (e.getSource() == planClientData.getEffectiveDatesCombo()) {

					get_nextButton().setEnabled(false);
					removeCategoryPanel();

					if (planClientData.getEffectiveDatesCombo().getSelectedIndex() > 0) {

						NVPair p = (NVPair) planClientData.getEffectiveDatesCombo().getSelectedItem();

						planCriteria.setEffectiveDate(p.getValue());

						if (flag) {
							get_nextButton().setEnabled(flag);
						}

						String productCode = planCriteria.getProductCode();
						if (productCode.startsWith(Constants.ANNUITY_TABLE_PREFIX)) {
							annPanel = new BrccAnnCateg(cntyCheck);
							getMainPanel().add(annPanel.getAnnuityPanel());
							getMainPanel().revalidate();
						}

						if (productCode.startsWith(Constants.UL_TABLE_PREFIX)) {
							ulPanel = new BrccULCateg(cntyCheck);
							getMainPanel().add(ulPanel.getUniversalPanel());
							getMainPanel().revalidate();
						}

						if (productCode.startsWith(Constants.TRAD_TABLE_PREFIX)) {
							tlPanel = new BrccTLCateg(cntyCheck);
							getMainPanel().add(tlPanel.getTraditionalPanel());
							getMainPanel().revalidate();

						}

					} else if (planClientData.getEffectiveDatesCombo().getSelectedIndex() == 0) {
						planCriteria.setEffectiveDate("");
					}
				}
				if (e.getSource() == get_nextButton()) {
					try {
//						get_cancelButton().setVisible(false);
						String productCode = planCriteria.getProductCode();
						if (productCode.startsWith(Constants.ANNUITY_TABLE_PREFIX)) {
							brccFrame = new BrccFilterFrame(annPanel, _parent,
							        _httpComm);
						}
						if (productCode.startsWith(Constants.UL_TABLE_PREFIX)) {
							brccFrame = new BrccFilterFrame(ulPanel, _parent,
							        _httpComm);
						}
						if (productCode.startsWith(Constants.TRAD_TABLE_PREFIX)) {
							brccFrame = new BrccFilterFrame(tlPanel, _parent,
							        _httpComm);
						}

						_parent.getDesktopPane().add(brccFrame, new Integer(2));
						
						if(!get_saveCheckBox().isSelected())
							planClientData.getEnvironmentsCombo().setSelectedIndex(0);

					} catch (Exception exception) {
						_log.error(exception.getMessage(), exception);
					}

				}

			}
			
			private void removeCategoryPanel() {
				if (ulPanel != null) {
					get_nextButton().setEnabled(false);
					getMainPanel().remove(ulPanel.getUniversalPanel());
					ulPanel = null;
					getMainPanel().revalidate();
				} else if (tlPanel != null) {
					get_nextButton().setEnabled(false);

					getMainPanel().remove(tlPanel.getTraditionalPanel());
					tlPanel = null;
					getMainPanel().revalidate();
				} else if (annPanel != null) {
					get_nextButton().setEnabled(false);

					getMainPanel().remove(annPanel.getAnnuityPanel());
					annPanel = null;
					getMainPanel().revalidate();
				}
			}
		};

		planClientData.getEnvironmentsCombo().addActionListener(al);
		planClientData.getCompanyCodesCombo().addActionListener(al);
		planClientData.getProductCodesCombo().addActionListener(al);
		planClientData.getPlanCodesCombo().addActionListener(al);
		planClientData.getIssueStatesCombo().addActionListener(al);
		planClientData.getLinesOfBusinessCombo().addActionListener(al);
		planClientData.getEffectiveDatesCombo().addActionListener(al);
		_nextButton.addActionListener(al);

	}

	private NVPair[] parseData(StringBuffer sb) throws IOException {
		return parseData(sb, false);
	}

	private NVPair[] parseData(StringBuffer sb, boolean convertDate)
	        throws IOException {

		String s;
		BufferedReader br = null;
		ArrayList<NVPair> al = new ArrayList<NVPair>();

		try {
			br = new BufferedReader(new StringReader(sb.toString()));

			while ((s = br.readLine()) != null) {
				int start = 0;
				int end = s.indexOf(_delim);

				_log.debug("plan filter record: " + s);

				String name = s.substring(start, end);

				start = ++end;
				String value = s.substring(start);

				if (convertDate) {
					name = name.substring(5, 7) + "/" + name.substring(8) + "/"
					        + name.substring(0, 4);
				}

				al.add(new NVPair(name, value));

			}
		} finally {
			if (br != null) {
				br.close();
			}
		}

		NVPair nvp[] = new NVPair[al.size()];

		for (int i = 0; i < al.size(); i++) {
			nvp[i] = al.get(i);
		}

		return nvp;
	}

	private void resetComboBox(int item) {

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
		}
	}

	/**
	 * Method setNextToggleButton
	 * 
	 * @param value
	 */

	public void setNextToggleButton(boolean value) {

		getPlanInfo();
		flag = value;
		get_nextButton().setEnabled(value);

	}

	/**
	 * Method getPlanInfo
	 * 
	 * @return
	 */

	public NVPair[] getPlanInfo() {

		ArrayList<NVPair> al = new ArrayList<NVPair>();

		// refactor plan key.
    	al.add(new NVPair(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream()));
    	/*
		if (_environments != null) {
			al.add(new NVPair("environment", _schema));
		}

		if (_company != null) {
			al.add(new NVPair("company", _company));
		}

		if (_product != null) {
			al.add(new NVPair("product", _product));
		}

		if (_plan != null) {
			al.add(new NVPair("plan_code", _plan));
		}

		if (_lob != null) {
			al.add(new NVPair("lob", _lob));
		}

		if (_state != null) {
			al.add(new NVPair("issue_state", _state));
		}

		if (_effDate != null) {
			al.add(new NVPair("eff_date", _effDate));
		}
		*/
		NVPair nvp[] = new NVPair[al.size()];

		for (int i = 0; i < al.size(); i++) {
			nvp[i] = al.get(i);
		}

		return nvp;
	}

	// SPR 2395
	private void resetAllCombos() {

		planClientData.getEnvironmentsCombo().setSelectedIndex(0);
		planClientData.getCompanyCodesCombo().setSelectedIndex(0);
		planClientData.getProductCodesCombo().setSelectedIndex(0);
		planClientData.getPlanCodesCombo().setSelectedIndex(0);
		planClientData.getIssueStatesCombo().setSelectedIndex(0);
		planClientData.getLinesOfBusinessCombo().setSelectedIndex(0);
		planClientData.getEffectiveDatesCombo().setSelectedIndex(0);
		getMainPanel().repaint();
	}
}
