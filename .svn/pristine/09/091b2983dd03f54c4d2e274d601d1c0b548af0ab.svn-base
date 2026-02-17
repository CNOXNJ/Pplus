package com.csc.fsg.life.pw.client.util;

import java.awt.event.ItemListener;
import java.util.HashMap;

import javax.swing.JComboBox;

import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.common.util.NVPair;

/* Modifications: T0103, T0091 */
// T0103 - new class

public class PlanClientDO {
	
	public static final String ENVIRONMENTS_KEY = "environments";
	public static final String COMPANY_CODES_KEY = "companyCodes";
	public static final String PRODUCT_CODES_KEY = "productCodes";
	public static final String PLAN_CODES_KEY = "planCodes";
	public static final String ISSUE_STATES_KEY = "issueStates";
	public static final String LINES_OF_BUSINESS_KEY = "linesOfBusiness";
	public static final String EFFECTIVE_DATES_KEY = "effectiveDates"; 

	public static final String ENVIRONMENT_PROMPT = "Environment";
	public static final String COMPANY_CODE_PROMPT = "Company";
	public static final String PRODUCT_CODE_PROMPT = "Product";
	public static final String PLAN_CODE_PROMPT = "Plan Code";
	public static final String ISSUE_STATE_PROMPT = "Issue State";
	public static final String LINE_OF_BUSINESS_PROMPT = "Line of Business";
	public static final String EFFECTIVE_DATE_PROMPT = "Plan Effective Date"; 

	public static final NVPair ENVIRONMENT_NVPAIR = new NVPair(ENVIRONMENT_PROMPT, null);
	public static final NVPair COMPANY_CODE_NVPAIR = new NVPair(COMPANY_CODE_PROMPT, null);
	public static final NVPair PRODUCT_CODE_NVPAIR = new NVPair(PRODUCT_CODE_PROMPT, null);
	public static final NVPair PLAN_CODE_NVPAIR = new NVPair(PLAN_CODE_PROMPT, null);
	public static final NVPair ISSUE_STATE_NVPAIR = new NVPair(ISSUE_STATE_PROMPT, null);
	public static final NVPair LINE_OF_BUSINESS_NVPAIR = new NVPair(LINE_OF_BUSINESS_PROMPT, null);
	public static final NVPair EFFECTIVE_DATE_NVPAIR = new NVPair(EFFECTIVE_DATE_PROMPT, null);

	public static final int ENVIRONMENT_INDEX = 0;
	public static final int COMPANY_CODE_INDEX = 1;
	public static final int PRODUCT_CODE_INDEX = 2;
	public static final int PLAN_CODE_INDEX = 3;
	public static final int ISSUE_STATE_INDEX = 4;
	public static final int LINE_OF_BUSINESS_INDEX = 5;
	public static final int EFFECTIVE_DATE_INDEX = 6;
	
	public static final int ENVIRONMENT_NEW_INDEX = 10;
	public static final int COMPANY_CODE_NEW_INDEX = 11;
	public static final int PRODUCT_CODE_NEW_INDEX = 12;
	public static final int PLAN_CODE_NEW_INDEX = 13;
	public static final int ISSUE_STATE_NEW_INDEX = 14;
	public static final int LINE_OF_BUSINESS_NEW_INDEX = 15;
	public static final int EFFECTIVE_DATE_NEW_INDEX = 16;
	
	public static final int PROJECT_NAME_INDEX = 20;
	public static final int PLAN_NAME_NEW_INDEX = 21;

	private JComboBox environmentsCombo = new JComboBox();
	private JComboBox companyCodesCombo = new JComboBox();
	private JComboBox productCodesCombo = new JComboBox();
	private JComboBox planCodesCombo = new JComboBox();
	private JComboBox issueStatesCombo = new JComboBox();
	private JComboBox linesOfBusinessCombo = new JComboBox();
	private JComboBox effectiveDatesCombo = new JComboBox();

	public PlanClientDO() {
		initialize();
	}
	public PlanClientDO(ItemListener listener) {
		initialize(listener);
	}
	
	private void initialize(ItemListener listener) {
		initComboBox(environmentsCombo, listener, ENVIRONMENT_NVPAIR, ENVIRONMENTS_KEY);
		initComboBox(companyCodesCombo, listener, COMPANY_CODE_NVPAIR, COMPANY_CODES_KEY);
		
		if(ClientConfig.getInstance().isCompDesigner())
			return;
		
		initComboBox(productCodesCombo, listener, PRODUCT_CODE_NVPAIR, PRODUCT_CODES_KEY);
		initComboBox(planCodesCombo, listener, PLAN_CODE_NVPAIR, PLAN_CODES_KEY);
		initComboBox(issueStatesCombo, listener, ISSUE_STATE_NVPAIR, ISSUE_STATES_KEY);
		initComboBox(linesOfBusinessCombo, listener, LINE_OF_BUSINESS_NVPAIR, LINES_OF_BUSINESS_KEY);
		initComboBox(effectiveDatesCombo, listener, EFFECTIVE_DATE_NVPAIR, EFFECTIVE_DATES_KEY);
	}

	private void initialize() {
		environmentsCombo.setName(ENVIRONMENTS_KEY);
		companyCodesCombo.setName(COMPANY_CODES_KEY);
		
		if(ClientConfig.getInstance().isCompDesigner())
			return;

		productCodesCombo.setName(PRODUCT_CODES_KEY);
		planCodesCombo.setName(PLAN_CODES_KEY);
		issueStatesCombo.setName(ISSUE_STATES_KEY);
		linesOfBusinessCombo.setName(LINES_OF_BUSINESS_KEY);
		effectiveDatesCombo.setName(EFFECTIVE_DATES_KEY);
	}

	protected void initComboBox(JComboBox comboBox, ItemListener listener, NVPair nvPair, String name) {
		resetComboBox(comboBox, nvPair);
		comboBox.setEditable(false);
		comboBox.setName(name);
		comboBox.addItemListener(listener);
	}
	
	protected void resetComboBox(JComboBox comboBox, NVPair nvPair) {
		comboBox.removeAllItems();
		comboBox.addItem(nvPair);
		comboBox.setEnabled(false);		
	}

	public HashMap toHashMap() {
		return toHashMap("");
	}
	public HashMap<String, Object> toHashMap(String suffix) {
		HashMap<String, Object> map = new HashMap<String, Object>();
		map.put(ENVIRONMENTS_KEY + suffix, environmentsCombo);
		map.put(COMPANY_CODES_KEY + suffix, companyCodesCombo);
		
		if(ClientConfig.getInstance().isCompDesigner())
			return map;
		
		map.put(PRODUCT_CODES_KEY + suffix, productCodesCombo);
		map.put(PLAN_CODES_KEY + suffix, planCodesCombo);
		map.put(ISSUE_STATES_KEY + suffix, issueStatesCombo);
		map.put(LINES_OF_BUSINESS_KEY + suffix, linesOfBusinessCombo);
		map.put(EFFECTIVE_DATES_KEY + suffix, effectiveDatesCombo);
		return map;
	}
	
	public void resetCompanyCodesCombo() {
		resetComboBox(companyCodesCombo, PlanClientDO.COMPANY_CODE_NVPAIR);
	}

	public void resetEffectiveDatesCombo() {
		resetComboBox(effectiveDatesCombo, PlanClientDO.EFFECTIVE_DATE_NVPAIR);
	}

	public void resetEnvironmentsCombo() {
		resetComboBox(environmentsCombo, PlanClientDO.ENVIRONMENT_NVPAIR);
	}

	public void resetIssueStatesCombo() {
		resetComboBox(issueStatesCombo, PlanClientDO.ISSUE_STATE_NVPAIR);
	}

	public void resetLinesOfBusinessCombo() {
		resetComboBox(linesOfBusinessCombo, PlanClientDO.LINE_OF_BUSINESS_NVPAIR);
	}

	public void resetPlanCodesCombo() {
		resetComboBox(planCodesCombo, PlanClientDO.PLAN_CODE_NVPAIR);
	}

	public void resetProductCodesCombo() {
		resetComboBox(productCodesCombo, PlanClientDO.PRODUCT_CODE_NVPAIR);
	}

	public JComboBox getCompanyCodesCombo() {
		return companyCodesCombo;
	}

	public JComboBox getEffectiveDatesCombo() {
		return effectiveDatesCombo;
	}

	public JComboBox getEnvironmentsCombo() {
		return environmentsCombo;
	}

	public JComboBox getIssueStatesCombo() {
		return issueStatesCombo;
	}

	public JComboBox getLinesOfBusinessCombo() {
		return linesOfBusinessCombo;
	}

	public JComboBox getPlanCodesCombo() {
		return planCodesCombo;
	}

	public JComboBox getProductCodesCombo() {
		return productCodesCombo;
	}	
}
