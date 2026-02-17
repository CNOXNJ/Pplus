/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone;

import java.awt.event.ItemEvent;

import javax.swing.JComboBox;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.PlanClientDO;
import com.csc.fsg.life.pw.common.EnvironmentElement;
import com.csc.fsg.life.pw.common.util.NVPair;

/* Modifications: T0103,T0120 */

/**
 * Class CloneRider
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CloneRider extends CloneCommonScr {

	private RiderButtonsPanel _riderButtonsPanel = null;

	/**
	 * Constructor CloneRider
	 */

	public CloneRider() {
		super();
	}

	/**
	 * @param applet
	 * @param riderButtonsPanel
	 */

	public CloneRider(ProductWizardApplet applet,
	        RiderButtonsPanel riderButtonsPanel) {

		super(applet, false);
		_riderButtonsPanel = riderButtonsPanel;
	}

	/**
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) {

		Object source = e.getSource();
		NVPair[] planKeyPairs;
		if (e.getStateChange() == ItemEvent.SELECTED) {
			if (source.equals(planClientData.getEnvironmentsCombo())) {
				resetComboBox(PlanClientDO.COMPANY_CODE_INDEX);
				if (planClientData.getEnvironmentsCombo().getSelectedIndex() > 0) {
					EnvironmentElement env = (EnvironmentElement) planClientData.getEnvironmentsCombo()
					        .getSelectedItem();
					planCriteria.setEnvironment(env.getSchema());
					planKeyPairs = cloneHelper.getNextPlanKey(planCriteria);
					//NVPair companies[] = cloneHelper.getCompanies(_schema,planType, "N");
					//planKeyPairs = cloneHelper.applySecurity(planKeyPairs, planCriteria.getEnvironment(),
					 //       false);
					cloneHelper.appendToComboBox(planClientData.getCompanyCodesCombo(), planKeyPairs);
				}
			} else if (source.equals(planClientData.getCompanyCodesCombo())) {
				resetComboBox(PlanClientDO.PRODUCT_CODE_INDEX);
				if (planClientData.getCompanyCodesCombo().getSelectedIndex() > 0) {
					NVPair p = (NVPair) planClientData.getCompanyCodesCombo().getSelectedItem();
					planCriteria.setCompanyCode(p.getValue());
					planKeyPairs = cloneHelper.getNextPlanKey(planCriteria);
					//NVPair products[] = cloneHelper.getProducts(_schema, _company, planType);
					appendToProductsComboBox(planClientData.getProductCodesCombo(), planKeyPairs);
				}
			} else if (source.equals(planClientData.getProductCodesCombo())) {
				resetComboBox(PlanClientDO.PLAN_CODE_INDEX);
				if (planClientData.getProductCodesCombo().getSelectedIndex() > 0) {
					NVPair p = (NVPair) planClientData.getProductCodesCombo().getSelectedItem();
					planCriteria.setProductCode(p.getValue());
					planKeyPairs = cloneHelper.getNextPlanKey(planCriteria);
					//NVPair plans[] = cloneHelper.getPlans(_schema, _company, _product, planType);
					cloneHelper.appendToComboBox(planClientData.getPlanCodesCombo(), planKeyPairs);
					//prodType = _product.substring(0, 1);
				}
			} else if (source.equals(planClientData.getPlanCodesCombo())) {
				// bypass client id and asset account
//				resetComboBox(PlanClientDO.CLIENT_ID_INDEX);
				resetComboBox(PlanClientDO.ISSUE_STATE_INDEX);
				if (planClientData.getPlanCodesCombo().getSelectedIndex() > 0) {
					NVPair p = (NVPair) planClientData.getPlanCodesCombo().getSelectedItem();
					planCriteria.setPlanCode(p.getValue());
					planKeyPairs = cloneHelper.getNextPlanKey(planCriteria);
					//NVPair states[] = cloneHelper.getStates(_schema, _company,_product, _plan, planType);
					cloneHelper.appendToComboBox(planClientData.getIssueStatesCombo(), planKeyPairs);
				}
			} else if (source.equals(planClientData.getIssueStatesCombo())) {
				resetComboBox(PlanClientDO.LINE_OF_BUSINESS_INDEX);
				if (planClientData.getIssueStatesCombo().getSelectedIndex() > 0) {
					NVPair p = (NVPair) planClientData.getIssueStatesCombo().getSelectedItem();
					String[] values = p.getValue().split("\\-");
					planCriteria.setIssueState(values[0].trim());
					planKeyPairs = cloneHelper.getNextPlanKey(planCriteria);
					//NVPair lobs[] = cloneHelper.getLobs(_schema, _company,_product, _plan, _state, planType);
					cloneHelper.appendToComboBox(planClientData.getLinesOfBusinessCombo(), planKeyPairs);
				}
			} else if (source.equals(planClientData.getLinesOfBusinessCombo())) {
				resetComboBox(PlanClientDO.EFFECTIVE_DATE_INDEX);
				if (planClientData.getLinesOfBusinessCombo().getSelectedIndex() > 0) {
					NVPair p = (NVPair) planClientData.getLinesOfBusinessCombo().getSelectedItem();
					String[] values = p.getValue().split("\\-");
					planCriteria.setLineOfBusiness(values[0].trim());
					planKeyPairs = cloneHelper.getNextPlanKey(planCriteria);
					//NVPair dates[] = cloneHelper.getEffDates(_schema, _company,_product, _plan, _state, _lob, planType);
					cloneHelper.appendToComboBox(planClientData.getEffectiveDatesCombo(), planKeyPairs);
				}
			} else if (source.equals(planClientData.getEffectiveDatesCombo())) {
				resetComboBox(PlanClientDO.PROJECT_NAME_INDEX);
				if (planClientData.getEffectiveDatesCombo().getSelectedIndex() > 0) {
					NVPair p = (NVPair) planClientData.getEffectiveDatesCombo().getSelectedItem();
					planCriteria.setEffectiveDate(p.getValue());
					parseData(cloneHelper.getData(planCriteria));
					//parseData(cloneHelper.getData(_schema, _company, _product));
					_newProjectNames.setEnabled(true);
				}
			} else if (source.equals(_newProjectNames)) {
				resetComboBox(PlanClientDO.ENVIRONMENT_NEW_INDEX);
				planCriteriaNew.setProjectName((String) ((JComboBox) source).getSelectedItem());
				if (planCriteriaNew.getProjectName() != null) {
					planClientDataNew.getEnvironmentsCombo().setEnabled(true);
				}
			} else if (source.equals(planClientDataNew.getEnvironmentsCombo())) {
				resetComboBox(PlanClientDO.COMPANY_CODE_NEW_INDEX);
				if (planClientDataNew.getEnvironmentsCombo().getSelectedIndex() > 0) {
					environ = (EnvironmentElement) planClientDataNew.getEnvironmentsCombo().getSelectedItem();
					planCriteriaNew.setEnvironment(environ.getSchema());
					planCriteriaNew.setForNew(true);
					planKeyPairs = cloneHelper.getNextPlanKey(planCriteriaNew);
					//NVPair companies[] = cloneHelper.getCompanies(_newSchema,"", "Y");				
					//planKeyPairs = cloneHelper.applySecurity(planKeyPairs,planCriteriaNew.getEnvironment(), true);
					cloneHelper.appendToComboBox(planClientDataNew.getCompanyCodesCombo(), planKeyPairs);
				}
			} else if (source.equals(planClientDataNew.getCompanyCodesCombo())) {
				resetComboBox(PlanClientDO.PRODUCT_CODE_NEW_INDEX);
				if (planClientDataNew.getCompanyCodesCombo().getSelectedIndex() > 0) {
					filterProducts();
					planClientDataNew.getProductCodesCombo().setEnabled(true);
					NVPair p = (NVPair) planClientDataNew.getCompanyCodesCombo().getSelectedItem();
					planCriteriaNew.setCompanyCode(p.getValue());
				}
			} else if (source.equals(planClientDataNew.getProductCodesCombo())) {
				resetComboBox(PlanClientDO.PLAN_NAME_NEW_INDEX);
				resetComboBox(PlanClientDO.PLAN_CODE_NEW_INDEX);
				if (planClientDataNew.getProductCodesCombo().getSelectedIndex() > 0) {
					_newPlanName.setEnabled(true);
					String value = (String) ((JComboBox) source).getSelectedItem();
					String[] values = value.split("\\-");
					planCriteriaNew.setProductCode(values[0].trim());
				} else {
					_newPlanName.setEnabled(false);
				}
			} else if (source.equals(planClientDataNew.getIssueStatesCombo())) {
				resetComboBox(PlanClientDO.LINE_OF_BUSINESS_NEW_INDEX);
				if (planClientDataNew.getIssueStatesCombo().getSelectedIndex() > 0) {
					String value = (String) ((JComboBox) source).getSelectedItem();
					String[] values = value.split("\\-");
					planCriteriaNew.setIssueState(values[0].trim());
					planClientDataNew.getLinesOfBusinessCombo().setEnabled(true);
				} else {
					planClientDataNew.getLinesOfBusinessCombo().setEnabled(false);
				}
			} else if (source.equals(planClientDataNew.getLinesOfBusinessCombo())) {
				if (planClientDataNew.getLinesOfBusinessCombo().getSelectedIndex() > 0) {
					_riderButtonsPanel.getNextBtn().setEnabled(true);
					String value = (String) ((JComboBox) source).getSelectedItem();
					String[] values = value.split("\\-");
					planCriteriaNew.setLineOfBusiness(values[0].trim());
				} else {
					_riderButtonsPanel.getNextBtn().setEnabled(false);
				}
			} else if (source.equals(subsetNames_chk)) {
				isSubset = true;
			}
		} else {
			if (source.equals(subsetNames_chk)) {
				isSubset = false;
			}
		}
	}

	/**
	 * @param combo
	 * @param nvp
	 */

	private void appendToProductsComboBox(JComboBox combo, NVPair[] nvp) {

		if (nvp != null) {
			for (NVPair element : nvp) {
				String temp = element.getName().substring(0, 1);

				if (temp.equalsIgnoreCase("T") || temp.equalsIgnoreCase("U")) {
					combo.addItem(element);
				}
			}

			combo.setEnabled(true);
		}
	}

	private void filterProducts() {

		String temp, temp1;

		for (int i = planClientDataNew.getProductCodesCombo().getItemCount() - 1; i > 0; i--) {
			temp = ((String) planClientDataNew.getProductCodesCombo().getItemAt(i)).substring(0, 1);
			temp1 = ((String) planClientDataNew.getProductCodesCombo().getItemAt(i)).substring(1, 2);
			if (temp.equalsIgnoreCase("T")) {
				if (temp1.equalsIgnoreCase("*")) {
					planClientDataNew.getProductCodesCombo().removeItemAt(i);
				} else {
					continue;
				}
			} else if (temp.equalsIgnoreCase("U")) {
				continue;
			} else {
				planClientDataNew.getProductCodesCombo().removeItemAt(i);
			}
		}
	}

}
