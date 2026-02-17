/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone;

import java.awt.event.ItemEvent;

import javax.swing.JComboBox;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.PlanClientDO;
import com.csc.fsg.life.pw.common.EnvironmentElement;
import com.csc.fsg.life.pw.common.util.NVPair;

/* Modifications: T0103,T0120 */

/**
 * Class ClonePlan
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ClonePlan extends CloneCommonScr {

	private ButtonsPanl _buttonsPanel = null;

	private boolean _isPayoutContext = false;

	/**
	 * Constructor ClonePlan
	 */

	public ClonePlan() {
	}

	public ClonePlan(ProductWizardApplet applet, ButtonsPanl buttonsPanel,
	        boolean isPayout) {
		super(applet, true);
		_buttonsPanel = buttonsPanel;
		_isPayoutContext = isPayout;
		if ( _isPayoutContext ) {
			planCriteria.setPlanType("W");
			planCriteriaNew.setPlanType("W");
		}
	}

	public boolean isPayout() {
		return _isPayoutContext;
	}

	/**
	 * @param combo
	 * @param nvp
	 */

	private void appendToProductsComboBox(JComboBox combo, NVPair[] nvp) {

		if (nvp != null) {
			for (NVPair element : nvp) {
				String temp = element.getName().substring(0, 1);

				if (isPayout()) {
					if (temp.equalsIgnoreCase("A")) {
						combo.addItem(element);
					}
				} else {
					if (temp.equalsIgnoreCase("T")
					        || temp.equalsIgnoreCase("A")
					        || temp.equalsIgnoreCase("U")) {
						combo.addItem(element);
					}
				}
			}
			combo.setEnabled(true);
		}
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
					EnvironmentElement env = (EnvironmentElement) planClientData.getEnvironmentsCombo().getSelectedItem();

					planCriteria.setEnvironment(env.getSchema());
					planKeyPairs = cloneHelper.getNextPlanKey(planCriteria);
					//NVPair companies[] = cloneHelper.getCompanies(_schema, planType, "N");

				//	planKeyPairs = cloneHelper.applySecurity(planKeyPairs, planCriteria.getEnvironment(),
				//	        false);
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

					String productPrefix = planCriteria.getProductPrefix();

					if (productPrefix.equalsIgnoreCase("U")) {
						getTefra_chk().setEnabled(true);
					} else if (productPrefix.equalsIgnoreCase("A")
							|| productPrefix.equalsIgnoreCase("T")) {
						getTefra_chk().setEnabled(false);
					} else {
						getTefra_chk().setEnabled(true);
					}
				}
			} else if (source.equals(planClientData.getPlanCodesCombo())) {
				// bypass client id and asset account
//				resetComboBox(PlanClientDO.CLIENT_ID_INDEX);
				resetComboBox(PlanClientDO.ISSUE_STATE_INDEX);
				if (planClientData.getPlanCodesCombo().getSelectedIndex() > 0) {
					NVPair p = (NVPair) planClientData.getPlanCodesCombo().getSelectedItem();
					planCriteria.setPlanCode(p.getValue());
					planKeyPairs = cloneHelper.getNextPlanKey(planCriteria);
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
				if (planCriteriaNew.getProjectName() != null)
					planClientDataNew.getEnvironmentsCombo().setEnabled(true);
				/*
				if (project != null) {
					project.trim();
					if (project.length() > 0) {
						project.toUpperCase();
						_newProject = project;
						_newEnvironments.setEnabled(true);
					}
				}
				*/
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
					if ( planKeyPairs.length == 0 ) {
						CscModalDialog.showError(ProductWizardApplet.UPDATE_COMPANY_ERROR, "Error Getting Companies");
					}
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
					//_newProductCode = (String) ((JComboBox) source).getSelectedItem();
					//newProductType = _newProductCode.substring(0, 1);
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
					_buttonsPanel.getNextBtn().setEnabled(true);
					String value = (String) ((JComboBox) source).getSelectedItem();
					String[] values = value.split("\\-");
					planCriteriaNew.setLineOfBusiness(values[0].trim());
				} else {
					_buttonsPanel.getNextBtn().setEnabled(false);
				}
			} else if (source.equals(subsetNames_chk)) {
				isSubset = true;
			} else if (source.equals(newTefra_chk)) {
				isTefraGuideLines = true;
			}
		} else {
			if (source.equals(subsetNames_chk)) {
				isSubset = false;
			} else if (source.equals(newTefra_chk)) {
				isTefraGuideLines = false;
			}
		}
	}

	private void filterProducts() {

		String temp, temp1;

		for (int i = planClientDataNew.getProductCodesCombo().getItemCount() - 1; i > 0; i--) {
			temp = ((String) planClientDataNew.getProductCodesCombo().getItemAt(i)).substring(0, 1);
			temp1 = ((String) planClientDataNew.getProductCodesCombo().getItemAt(i)).substring(1, 2);
			if (isPayout()) {
				if (!temp.equalsIgnoreCase("A") || temp1.equalsIgnoreCase("*")) {
					planClientDataNew.getProductCodesCombo().removeItemAt(i);
				}
			} else {
				if (temp.equalsIgnoreCase("A") || (temp.equalsIgnoreCase("U"))
				        || (temp.equalsIgnoreCase("T"))) {
					if (temp1.equalsIgnoreCase("*")) {
						planClientDataNew.getProductCodesCombo().removeItemAt(i);
					}
				} else {
					planClientDataNew.getProductCodesCombo().removeItemAt(i);
				}
			}
		}
	}

}
