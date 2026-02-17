package com.csc.fsg.life.webapp.pplus.organization;

import java.text.ParseException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class OfficeAddCustomBackingBean extends OfficeAddBackingBean{

	private FacesErrorUtil errorUtil = null;
	//TB5487
	String company;
	/**
	 * Default constructor.
	 */
	public OfficeAddCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.organization.OfficeAddCustom");
	}
	public void init()
	throws BusinessException
	{
		// Call framework first
		if(isInitialized())
			return;

		super.init();
		
		if (agencyCB==null){
			PPlusUserContext context= (PPlusUserContext) getUserContext();
			Agency agency= context.getCurrentAgency();
			//TB5487
			company = agency.getCompanyCode();
			savedCompanyCodeForOfficeAdd = company;
			agencyCB = (AgencyCB)getBean("agencyCB");
			agencyCB.init(getUserContext());
			agencyCB.setAgencyNumber(DAOUtils.getJustifiedString(agency.getAgencyNumber().trim().toUpperCase(), 6));
			agencyCB.setCompanyCode(agency.getCompanyCode());
			agencyCB.setTerminationDate(null);
		}
	}
	
	/**
	 * Add the office Id to AGENCY table
	 * @return
	 * 	The JSF navigation ID to forward to on success
	 * 	'failure' on error
	 */
	public String processSubmit(){
		
		if(!validate())
			return "failure";
		
		if(!add())
			return "failure";
		
		((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_OFFICE);
		((PPlusUserContext)getUserContext()).setTypeOfSearch("OFFICEMAINTENAN");
		return "OFFICEMAINTENAN";
	}
	
	/**
	 * validate the fields on the page
	 * @return
	 * <code>true</code> data entered is valid
	 * <code>false</code> data entered is invalid
	 */
	private boolean validate(){
		if (getAgencyCB().getManagementAgent()!=null && !agencyCB.getManagementAgent().equalsIgnoreCase(""))
			return verifyMgr();

		// Validation for office Name
		if(getAgencyCB().getAgencyName()==null || getAgencyCB().getAgencyName().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agencyCBAgencyName", errorUtil.getMessage("no_off_name"));
		
		// Validation for termination Date
		if(getAgencyCB().getTerminationDate()!=null){
			if( getAgencyCB().getTerminationDate().before(getAgencyCB().getEffectiveDate())){
		        FacesUtils.addErrorMessage("agencyCBTerminationDate",errorUtil.getMessage("term_dte_gt_eff_dte"));    
			}
		}
		
		// Validation for dartTermDate
		if(getAgencyCB().getDartTerminDate()!=null){
			if(getAgencyCB().getDartEffectiveDate()== null){
				FacesUtils.addErrorMessage("agencyCBDartEffectiveDate",errorUtil.getMessage("no_eff_dte"));    
			}
			else if( !getAgencyCB().getDartEffectiveDate().before(getAgencyCB().getDartTerminDate())){
				FacesUtils.addErrorMessage("agencyCBDartTerminDate",errorUtil.getMessage("dart_dte_gt_eff_dte"));    
			}			
		}
		
		if(getAgencyCB().getAgencyType().trim().equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("agencyCBAgencyType",errorUtil.getMessage("no_off_type"));    
		}
		
		if(getAgencyCB().getAddressLine1()==null || getAgencyCB().getAddressLine1().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agencyCBAddressLine1",errorUtil.getMessage("no_add_line1"));
		
		if(getAgencyCB().getCityCode()==null || getAgencyCB().getCityCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agencyCBCityCode", errorUtil.getMessage("no_city_code"));
		
		if(getAgencyCB().getStateCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agencyCBStateCode",errorUtil.getMessage("no_state_code"));    
		
		if(getAgencyCB().getCountryCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agencyCBCountryCode",errorUtil.getMessage("no_country_code"));    
		
		//zipcode
		if(getAgencyCB().getZipPrefix() ==null || getAgencyCB().getZipPrefix().trim().equalsIgnoreCase("") || !getAgencyCB().getZipPrefix().matches("[0-9]+") || getAgencyCB().getZipPrefix().trim().length()<5)
			FacesUtils.addErrorMessage("agencyCBZipPrefix",errorUtil.getMessage("no_zip_code"));
			
		if(FacesUtils.hasErrorMessages())
			return false;
		
		return true;
	}
	   
	/**
	 * validate the Management Agent on the page
	 * @return
	 * <code>true</code> data entered is valid
	 * <code>false</code> data entered is invalid
	 */
	public boolean verifyMgr(){
		
		try {
			if(getAgencyCB().getManagementAgent()==null || getAgencyCB().getManagementAgent().trim().equalsIgnoreCase("")){
				FacesUtils.addErrorMessage("agencyCBManagementAgent",errorUtil.getMessage("no_mngr_id"));
				return false;
			}
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(getAgencyCB().getManagementAgent(), 10));
			inquiryRequest.setCompanyCode(((PPlusUserContext)getUserContext()).getCurrentAgency().getCompanyCode());
			ServiceParam param = buildServiceParam();
			ProducerTemplateAddInitService serv = (ProducerTemplateAddInitService)getService("producerTemplateAddInitService");
			AgentPersonal ap = (AgentPersonal)serv.inquireAgent(param, inquiryRequest);
			if(ap!=null){				
				managerName = ap.getLastName() + " " + ap.getFirstName();
				agencyCB.setManagementAgent(DAOUtils.getJustifiedString(inquiryRequest.getAgentId(),10));
			}
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return false;
		}catch (Exception e){
			e.printStackTrace();

			FacesUtils.addErrorMessage(errorUtil.getMessage("mngr_nt_estl"));
			return false;
		}
		return true;
	}
	
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("OfficeAddBackingBean");
		return "OFFICEADD";
	}
	
	/**
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'false' on 
	 * error, and 'true' on success.
	 */
	public boolean add() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			if(agencyCB.getTerminationDate()==null){
 				try {
 					agencyCB.setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
 				} catch (ParseException e) {
 					e.printStackTrace();
 				}
 			}
 			
			getOfficeAddService().add(param, agencyCB);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return false;
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return false;
		}
 		
		return true;
	}
}

