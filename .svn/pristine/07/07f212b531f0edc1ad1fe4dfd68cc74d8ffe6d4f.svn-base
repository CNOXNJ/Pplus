/**
 * 
 */
package com.csc.fsg.life.webapp.pplus.policy;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PlanInfo;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class CaseAddInitCustomBackingBean extends CaseAddInitBackingBean {
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public CaseAddInitCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.CaseAddInitCustom");
	}
	/**
	 * Overridden method
	 * @throws BusinessException 
	 * 
	 */
	public void init() throws BusinessException
	{
		// Call framework first.
		if(!isInitialized()){
			/**
			 * To avoid rendering of unwanted Summary Bar, clear context
			 */
			((PPlusUserContext)getUserContext()).clearContext();
			super.init();
		
			planInfo = (PlanInfo)getBean("planInfo");
			planInfo.init(getUserContext());
			planInfo.setCompanyCode(getUserContext().getCompanyCode());
		}
	}
	
	/**
	 * Process the planId entered and if valid, 
	 * Move to CaseAdd.
	 * @return
	 * 	<code>"CASE ADD"</code> Move to Case Add;
	 * 	<code>"failure"</code> Display Errors on the same page
	 * @throws BusinessObjectException 
	 */
	public String processEnter() throws BusinessObjectException{
		if(!validate())
			return "failure";
		
		PolicyCommission policyCommission= (PolicyCommission)getBean("policyCommission");
		policyCommission.setPlanId(DAOUtils.getJustifiedString(planInfo.getPlanId().trim(), 15));
		policyCommission.setCompanyCode(planInfo.getCompanyCode());
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
		sessionData.initCase(policyCommission);
		((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_CASE_ADD);
		
		return "CASE ADD";
	}
	
	/**
	 * Private method to validate fields
	 * @return
	 * 		<code>true</code> if data entered is valid;
	 * 		<code>false</code>	if data entered is invalid
	 * @throws BusinessObjectException 
	 */
	private boolean validate() throws BusinessObjectException {
		if(planInfo.getCompanyCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("planInfoCompanyCode", errorUtil.getMessage("no_company_code"));
		if(planInfo.getPlanId()==null || planInfo.getPlanId().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("planInfoPlanId", errorUtil.getMessage("no_case_id"));
		
		return validatePlanId();
	}
	
	/**
	 * Validate if Plan Id already exists or not
	 * @return
	 * 		<code>true</code> if plan Id does not exist;
	 * 		<code>false</code>	if plan Id exists
	 * @throws BusinessObjectException
	 */
	private boolean validatePlanId() throws BusinessObjectException {
		
		if(FacesUtils.hasErrorMessages())
			return false;
		else{
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.setCompanyCode(planInfo.getCompanyCode());
			inquiryRequest.setPlanId(DAOUtils.getJustifiedString(planInfo.getPlanId().trim(), 15));
			
			try{
				ServiceParam param = buildServiceParam();
				PolicyCommission polComm = (PolicyCommission)getBean("policyCommission");
				polComm.setPlanId(DAOUtils.getJustifiedString(planInfo.getPlanId().trim(), 15));
				polComm.setCompanyCode(planInfo.getCompanyCode());
				if(((ClassicSearchService)getService("classicSearchService")).findCaseId(param, polComm)){
					FacesUtils.addErrorMessage("planInfoPlanId", errorUtil.getMessage("case_id_exists"));
					return false;
				}

			}catch (DataAccessException e) {
				String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
				return false;
			}
		}
		return true;
	}

	/**
	 * Reset the page to its initial state
	 * @return
	 */
	public String processCancel()
	{
		FacesUtils.resetManagedBean("CaseAddInitBackingBean");
		return "CASE ADD INIT";
	}

}
