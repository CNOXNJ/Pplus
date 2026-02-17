package com.csc.fsg.life.webapp.pplus.policy;

import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.pplus.arch.bo.PolicySequenceCustom;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionSequenceCapLimitsInfoArea;
import com.csc.fsg.life.webapp.util.FacesUtils;

/**
 * Basic backing bean for the PolicySequence event.
 */
public class PolicySequenceCustomBackingBean extends PolicySequenceBackingBean
{

	public void init() throws BusinessException {
		if (isInitialized())
			return;
		
		super.init();
		PolicyCommission policyCommission = ((PPlusUserContext) getUserContext())
				.getCurrentPolicy();
		List<PolicyCommissionSequenceCapLimitsInfoArea> sequenceList = policyCommission
				.getPolicyCommissionSequenceCapLimitsInfoArea();

		if (sequenceList != null) {
			for (int i = 0; i < sequenceList.size(); i++) {
				PolicyCommissionSequenceCapLimitsInfoArea policyCommSequence = (PolicyCommissionSequenceCapLimitsInfoArea) sequenceList
						.get(i);
				PolicySequenceCustom policySequenceCustomObj = (PolicySequenceCustom) getBean("policySequenceCustom"); 
				if (policyCommSequence.getSequenceEffectiveDate() != null) {
					policySequenceCustomObj.setSequenceDuration(policyCommSequence
							.getSequenceDuration());
					policySequenceCustomObj.setSequenceEffectiveDate(policyCommSequence
							.getSequenceEffectiveDate());
					policySequenceCustomObj.setSequenceCapAmount(policyCommSequence
							.getSequenceCapAmount());
					policySequenceCustomObj.setProducerGroupCode(policyCommSequence
							.getProducerGroupCode());
					policySequenceCustomObj.setSequence(new Long(i + 1));
					policySequenceCustomObj.setPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums(policyCommSequence.getPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums());
					policySequenceCustomObj.setPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums(policyCommSequence.getPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums());
					
					policySequenceCustom.add(policySequenceCustomObj);
				}
			}
		}
	}
	
	/**
	 * Value Change Event for the Row clicked by user.
	 */
	public void policySequenceCustomSelectedRowChanged(
			ValueChangeEvent event) throws ServiceManagerException,
			BusinessException {
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		setDetailFields(getPolicySequenceCustomSelectedObject());

		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"POLICY_SEQUENCE");

		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * fill the detail fields
	 * @param obj
	 * @throws BusinessObjectException
	 */
	private void setDetailFields(PolicySequenceCustom obj) throws BusinessObjectException {
		
		policyCommissionSequenceCapLimitsInfoArea = (PolicyCommissionSequenceCapLimitsInfoArea) getBean("policyCommissionSequenceCapLimitsInfoArea");
		policyCommissionSequenceCapLimitsInfoArea.init(getUserContext());
		
		if(obj==null){
			setSequence(0L);
			return;
		}
		policyCommissionSequenceCapLimitsInfoArea.setProducerGroupCode(obj.getProducerGroupCode());
		policyCommissionSequenceCapLimitsInfoArea.setPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums(obj.getPolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums());
		policyCommissionSequenceCapLimitsInfoArea.setPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums(obj.getPolicyCommissionSequenceCapLimitsInfoAreaPreviousYearPremiums());
		policyCommissionSequenceCapLimitsInfoArea.setSequenceCapAmount(obj.getSequenceCapAmount());
		policyCommissionSequenceCapLimitsInfoArea.setSequenceDuration(obj.getSequenceDuration());
		policyCommissionSequenceCapLimitsInfoArea.setSequenceEffectiveDate(obj.getSequenceEffectiveDate());
		setSequence(obj.getSequence());
	}
	
	/**
	 * redirect to PolicyProducer page
	 * @return
	 */
	public String processProducerInfo(){
		FacesUtils.setRequestAttribute("prodGrp", policyCommissionSequenceCapLimitsInfoArea.getProducerGroupCode());		
		return "POLPRODUCER";
	}

	/**
	 * redirect to PolicyAdvances page
	 * @return
	 */
	public String processAdvanceInfo(){
		FacesUtils.setRequestAttribute("covSeq", getSequence());
		FacesUtils.setRequestAttribute("prodGrp", policyCommissionSequenceCapLimitsInfoArea.getProducerGroupCode());
		return "ADVANCESPOL";
	}
	
}