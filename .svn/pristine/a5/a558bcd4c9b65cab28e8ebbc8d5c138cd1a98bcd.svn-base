/**
 * 
 */
package com.csc.fsg.life.webapp.pplus.policy;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.service.CaseInfoService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PlanInfo;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class CaseAddCustomBackingBean extends CaseAddBackingBean {


	/**
	 * Overridden method
	 * @throws BusinessException 
	 * 
	 */
	public void init() throws BusinessException
	{
		// Call framework first.
		if(!isInitialized()){
			super.init();
			PolicyCommission polComm = ((PPlusUserContext)getUserContext()).getCurrentPolicy();
			planInfo = (PlanInfo)getBean("planInfo");
			planInfo.init(getUserContext());
			planInfo.setPlanId(DAOUtils.getJustifiedString(polComm.getPlanId(), 15));
			planInfo.setCompanyCode(polComm.getCompanyCode());
		}
	}
	
	/**
	 * Method called to add a Plan Id to PIF table
	 * @return 
	 * @throws BusinessException 
	 * @throws BusinessException
	 */
	public String processSubmit() throws BusinessException {
		
		try {
			ServiceParam param = buildServiceParam();
			setValues();
			planInfo.setActionCode("A");
			((CaseInfoService)getService("caseInfoService")).add(param, planInfo);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			setSuccessful(true);
			setFieldChangeInd(false);
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			setSuccessful(false);
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "ERROR";
			//e.printStackTrace();
		}catch (Exception e) {
			e.printStackTrace();
			setSuccessful(false);
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "ERROR";
			//e.printStackTrace();
		}
		((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_CASE);
		((PPlusUserContext)getUserContext()).setTypeOfSearch("CASE MAINTENANCE");
		
		return "CASE MAINTENANCE";
	}

	/**
	 * convert the exact values required for successful transaction processing
	 * @return
	 * @throws BusinessObjectException
	 */
	private void setValues() throws BusinessObjectException{
		
		if(getAdvanceIndicator() == true)
			planInfo.setAdvanceIndicator("Y");
		else
			planInfo.setAdvanceIndicator("N");
		if(getBillingIndicator() == true)
			planInfo.setBillingIndicator("Y");
		else
			planInfo.setBillingIndicator("N");
		if(getSpecialCaseIndicator() == true)
			planInfo.setSpecialCaseIndicator("Y");
		else
			planInfo.setSpecialCaseIndicator("N");
		if(getPreferredProducer() == true)
			planInfo.setPreferredProducer("Y");
		else
			planInfo.setPreferredProducer("N");
	}
	
	/**
	 * Cancel button click event
	 * @return
	 */
	public String processCancel()
	{
		FacesUtils.resetManagedBean("CaseAddBackingBean");
		return "CASE ADD";
	}

}
