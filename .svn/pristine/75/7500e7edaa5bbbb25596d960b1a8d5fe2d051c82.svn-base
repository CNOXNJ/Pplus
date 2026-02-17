/**
 * 
 */
package com.csc.fsg.life.webapp.pplus.rules;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.bo.CompanyRules;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class CompanyRulesMaintenanceCustomBackingBean extends
CompanyRulesMaintenanceBackingBean {

	InquiryRequest inquiryRequest;

	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public CompanyRulesMaintenanceCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.rules.CompanyRulesMaintenanceCustom");
	}

	/**
	 * Overridden method
	 * @throws BusinessException 
	 * 
	 */
	public void init() throws BusinessException {

		if(isInitialized())
			return ;
		
		// Call framework first.
		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
		((PPlusUserContext)getUserContext()).clearContext();		
		super.init();

		companyRules = (CompanyRules)getBean("companyRules");
		companyRules.init(getUserContext());
		//Begin ** SPR 83** VA ** Rel 8.02 ** 7/23/2008
		executeInquiry() ;
		//End ** SPR 83** VA ** Rel 8.02 ** 7/23/2008
		
	}

	/**
	 * Method to inquire the Service Layer for the Company Rules
	 * @return
	 */
	private String executeInquiry() {

		ServiceParam param = buildServiceParam();

		try {
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			companyRules = (CompanyRules)getCompanyRulesMaintenanceService().inquire(param, inquiryRequest);

			if (companyRules==null) {
				companyRules = (CompanyRules)getBean("companyRules");
			}else{
				if(companyRules.getHistoryDesiredInd().equalsIgnoreCase("Y")){
					setHistoryDesiredInd(true);
				}
				else {
					setHistoryDesiredInd(false);
				}
				if(companyRules.getRetainedJournalIndicator().equalsIgnoreCase("Y")){
					setRetainedJournalIndicator(true);
				}else{
					setRetainedJournalIndicator(false);
				}
			}
		} catch (CopyObjectException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
			//e.printStackTrace();
		} catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
			//e.printStackTrace();
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
			//e.printStackTrace();
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return "failure";
			//e.printStackTrace();
		}
		return "success";
	}

	/**
	 * Method called to process the Submit button click event
	 * @return
	 * @throws BusinessException
	 */
	public String processSubmit() throws BusinessException{
		ServiceParam param;
		String result = "";
		if(validate()){
			param = buildServiceParam();
			try {
				getCompanyRulesMaintenanceService().update(param, companyRules);
				result = executeInquiry();
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				setSuccessful(true);
				setFieldChangeInd(false);
			} catch (ServiceManagerException e) {
				setSuccessful(false);
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
				saveMessages();
				return "failure";
			}catch (Exception e) {
				setSuccessful(false);
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
				saveMessages();
				return "failure";
			}
			return "success";
		}else{
			return "failure";
		}

	}

	/**
	 * Method to validate the input fields
	 * @return
	 * @throws BusinessObjectException 
	 */
	private boolean validate() throws BusinessObjectException {
		boolean flag = true;

		//Begin ** SPR 92 ** VA ** 7/25/2008 ** Rel 8.02
		if(companyRules.getCompanyName() == null || companyRules.getCompanyName().trim().length() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesCompanyName",errorUtil.getMessage("no_comp_name"));
		}
		if(companyRules.getCompanyTaxId() == null || companyRules.getCompanyTaxId().trim().length() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesCompanyTaxId",errorUtil.getMessage("no_tax_id"));
		}
		if(companyRules.getAddress1() == null || companyRules.getAddress1().trim().length() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesAddress1",errorUtil.getMessage("no_add_line1"));
		}		
		if(companyRules.getCityCode() == null || companyRules.getCityCode().trim().length() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesCityCode",errorUtil.getMessage("no_city"));
		}		
		if(companyRules.getStateCode() == null || companyRules.getStateCode().trim().length() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesStateCode",errorUtil.getMessage("no_state"));
		}
		if(companyRules.getCountryCode() == null || companyRules.getCountryCode().trim().length() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesCountryCode",errorUtil.getMessage("no_country"));
		}
		if(companyRules.getZipCodePref() == null || companyRules.getZipCodePref().trim().length() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesZipCodePref",errorUtil.getMessage("no_zip"));
		}
		if(companyRules.getHomeOfficeAgentId() == null || companyRules.getHomeOfficeAgentId().trim().length() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesHomeOfficeAgentId",errorUtil.getMessage("no_home_ofc"));
		}
		if(companyRules.getHomeOfficeAgentProfile() == null || companyRules.getHomeOfficeAgentProfile().trim().length() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesHomeOfficeAgentProfile",errorUtil.getMessage("no_profile"));
		}
		if(companyRules.getHomeOfficeRevrAgent() == null || companyRules.getHomeOfficeRevrAgent().trim().length() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesHomeOfficeRevrAgent",errorUtil.getMessage("no_non_vested_acc_comm_prod"));
		}
		if(companyRules.getHomeOfficeRevrProfile() == null || companyRules.getHomeOfficeRevrProfile().trim().length() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesHomeOfficeRevrProfile",errorUtil.getMessage("no_non_vested_acc_comm_prof"));
		}
		if(companyRules.getHomeOfficeRevrLevel() == null || companyRules.getHomeOfficeRevrLevel().intValue() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesHomeOfficeRevrLevel",errorUtil.getMessage("no_non_vested_acc_comm_lvl"));
		}
		if(companyRules.getHomeOfficeAccountId() == null || companyRules.getHomeOfficeAccountId().trim().length() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesHomeOfficeAccountId",errorUtil.getMessage("no_home_ofc"));
		}
		if(companyRules.getMinimumAssgChkAmount() == null || companyRules.getMinimumAssgChkAmount().intValue() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesMinimumAssgChkAmount",errorUtil.getMessage("no_min_amt"));
		}
		if(companyRules.getMinimumAssgEftAmount() == null || companyRules.getMinimumAssgEftAmount().intValue() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesMinimumAssgEftAmount",errorUtil.getMessage("no_min_eft"));
		}
		if(companyRules.getSubmitRecoupmentDaysAnnuity() == null || companyRules.getSubmitRecoupmentDaysAnnuity().intValue() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesSubmitRecoupmentDaysAnnuity",errorUtil.getMessage("no_sub_ann_acc"));
		}
		if(companyRules.getSubmitRecoupmentDaysLife() == null || companyRules.getSubmitRecoupmentDaysLife().intValue() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesSubmitRecoupmentDaysLife",errorUtil.getMessage("no_sub_lfe_acc"));
		}
		if(companyRules.getIssueRecoupmentDaysAnnuity() == null || companyRules.getIssueRecoupmentDaysAnnuity().intValue() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesIssueRecoupmentDaysAnnuity",errorUtil.getMessage("no_issue_ann_acc"));
		}
		if(companyRules.getIssueRecoupmentDaysLife() == null || companyRules.getIssueRecoupmentDaysLife().intValue() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesIssueRecoupmentDaysLife",errorUtil.getMessage("no_issue_life_acc"));
		}
		if(companyRules.getIncreaseRecoupmentDays() == null || companyRules.getIncreaseRecoupmentDays().intValue() == 0){
			flag = false;
			FacesUtils.addErrorMessage("companyRulesIncreaseRecoupmentDays",errorUtil.getMessage("no_life_ben_inc"));
		}
		//End ** SPR 92 ** VA ** 7/25/2008 ** Rel 8.02

		if (getHistoryDesiredInd() == true) {
			companyRules.setHistoryDesiredInd("Y");

		} else {
			companyRules.setHistoryDesiredInd("N");
		}

		if (getRetainedJournalIndicator() == true) {
			companyRules.setRetainedJournalIndicator("Y");

		} else {
			companyRules.setRetainedJournalIndicator("N");
		}


		return flag;
	}


	@Override
	public boolean isSubmitRendered() {
		return true;

	}

//Begin ** SPR 83** VA ** Rel 8.02 ** 7/23/2008
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("CompanyRulesMaintenanceBackingBean");
		return "CompanyRules";
	}
	//End ** SPR 83** VA ** Rel 8.02 ** 7/23/2008
}
