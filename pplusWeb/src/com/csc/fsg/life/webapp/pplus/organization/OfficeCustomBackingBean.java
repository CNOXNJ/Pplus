package com.csc.fsg.life.webapp.pplus.organization;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

import javax.faces.model.SelectItem;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.IdChange;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.IdChangeService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class OfficeCustomBackingBean extends OfficeBackingBean {

	private FacesErrorUtil errorUtil = null;
	//TB5487
	String company;
	/**
	 * Default constructor.
	 */
	public OfficeCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.organization.OfficeCustom");
	}
	public void init() throws BusinessException{
		// Call framework first
		if (!isInitialized()) {
			super.init();
			setChangeType("Office Change");
		}

		if (getOperation() == null) {
			setOperation("UPDATE");
			findOffice();
		}
	}
	
	private void initializeCopyObjects() throws BusinessObjectException {
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Agency agency = context.getCurrentAgency();
		agencyCB = (AgencyCB)getBean("agencyCB");
		agencyCB.init(getUserContext());
		agencyCB.setCompanyCode(agency.getCompanyCode());
		agencyCB.setAgencyNumber(agency.getAgencyNumber());
	}

	/**
	 * find the agencyId and if found, 
	 * build the agencyCB BO  
	 * @throws BusinessObjectException 
	 */
	public void findOffice() throws BusinessObjectException {
		try {
			ServiceParam param = buildServiceParam();
			
			PPlusUserContext context = (PPlusUserContext) getUserContext();
			Agency agency = context.getCurrentAgency();
			//TB5487
			company = agency.getCompanyCode();
			savedCompanyCodeForOffice = company;
			InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(agency.getCompanyCode());
			inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(agency.getAgencyNumber()
					.trim().toUpperCase(), 6));

			agencyCB = (AgencyCB) getOfficeService().inquire(param,
					inquiryRequest);
			
			if(agencyCB!=null){
				if(agencyCB.getTerminationDate()!=null)
				{
					if(agencyCB.getTerminationDate().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd"))==0)
						agencyCB.setTerminationDate(null);
				}
			}
			buildStateCountryValues();
			
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			setOperation("NO_AGENCY");
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
		}finally{
			if(agencyCB==null)
				initializeCopyObjects();
		}
	}

	/**
	 * Find display values for StateCode 
	 * and CountryCode
	 */
	private void buildStateCountryValues() {
		List<SelectItem> states = getStateCodeOptions();
		List<SelectItem> countries = getCountryCodeOptions();
		
		for (int i = 0; i < states.size(); i++) {
			SelectItem item = states.get(i);
			if(!item.getValue().toString().trim().equalsIgnoreCase("") && item.getValue().toString().equalsIgnoreCase(agencyCB.getStateCode()))
				setStateCode(item.getLabel());
		}

		for (int i = 0; i < countries.size(); i++) {
			SelectItem item = countries.get(i);
			if(!item.getValue().toString().trim().equalsIgnoreCase("") && item.getValue().toString().equalsIgnoreCase(agencyCB.getCountryCode()))
				setCountryCode(item.getLabel());
		}
	}

	/**
	 * Validate the data and update the record
	 * @return
	 * "failure" if not valid or not updated
	 * "OFFICEMAINTENAN" if updated
	 */
	public String processSubmit() {
		if(!validate())
			return "failure";
		
		if(!update())
			return "failure";
		
		return "OFFICEMAINTENAN";
	}

	/**
	 * delete the record
	 * @return
	 * "failure" if not deleted
	 * "NAME_SEARCH" if deleted
	 */
	public String processDelete() {
		
		if(!delete())
			return "failure";

		return "NAME_SEARCH";
	}

	/**
	 * validate the fields on the page
	 * @return
	 * <code>true</code> data entered is valid
	 * <code>false</code> data entered is invalid
	 */
	private boolean validate(){

		// Validation for office Name
		if(getAgencyCB().getAgencyName()==null || getAgencyCB().getAgencyName().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agencyCBAgencyName", errorUtil.getMessage("no_off_name"));
		
		// Validation for termination Date
		if(getAgencyCB().getTerminationDate()!=null){
			if( getAgencyCB().getTerminationDate().before(getAgencyCB().getEffectiveDate())){
		        FacesUtils.addErrorMessage("agencyCBTerminationDate",errorUtil.getMessage("term_dte_gt_eff_dte"));    
			}
		}
		else{
			try {
				agencyCB.setTerminationDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			} catch (BusinessObjectException e) {
				e.printStackTrace();
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		
		// Validation for dartTermDate
		if(getAgencyCB().getDartTerminDate()!=null){
			if(getAgencyCB().getDartEffectiveDate()== null){
				FacesUtils.addErrorMessage("agencyCBDartEffectiveDate",errorUtil.getMessage("no_dart_eff_dte"));    
			}
			else if( !getAgencyCB().getDartEffectiveDate().before(getAgencyCB().getDartTerminDate())){
				FacesUtils.addErrorMessage("agencyCBDartTerminDate",errorUtil.getMessage("dart_dte_gt_eff_dte"));    
			}			
		}
		
		if(getAgencyCB().getAgencyType().trim().equalsIgnoreCase("")){
			FacesUtils.addErrorMessage("agencyCBAgencyType",errorUtil.getMessage("no_off_type"));    
		}
		
		if (getAgencyCB().getManagementAgent()!=null && !agencyCB.getManagementAgent().equalsIgnoreCase(""))
			return verifyMgr();
		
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
				if (ap.getTerminationDate().before(getAgencyCB().getEffectiveDate())){
					FacesUtils.addErrorMessage("agencyCBEffectiveDate",errorUtil.getMessage("C322"));    
					return false;
				}
				managerName = ap.getLastName() + " " +ap.getFirstName();
				agencyCB.setManagementAgent(DAOUtils.getJustifiedString(inquiryRequest.getAgentId(),10));
			}
			setFieldChangeInd(true);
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
	public String processCancel() {
		FacesUtils.resetManagedBean("OfficeBackingBean");
		return "OFFICEMAINTENAN";
	}

	/**
	 * Perform operation on idChange BO
	 * before opening IDChange Modal Dialog
	 * @return
	 * @throws BusinessObjectException
	 */
	public String LinkToIdChange() throws BusinessObjectException {
		idChange = (IdChange) getBean("idChange");
		idChange.init(getUserContext());
		idChange.setCompanyCode(getUserContext().getCompanyCode());
		idChange.setTrxCode("Ckca");
		idChange.setAgentId("");
		idChange.setNewAgencyNumber("");
		idChange.setOldAgencyNumber(DAOUtils.getJustifiedString(agencyCB
				.getAgencyNumber(), 6));
		idChange.setAgencyNumber(DAOUtils.getJustifiedString(agencyCB
				.getAgencyNumber(), 6));
		setIdChangeDisplay(true);
		return "success";
	}

	/**
	 * validate and add data entered
	 * from modal dialog to database  
	 * @return
	 * @throws BusinessObjectException
	 */
	public String submitModalDialog() throws BusinessObjectException {
		if (getIdChangeDisplay()) {
			try {
				if (idChange.getNewAgencyNumber().equalsIgnoreCase("")) {
					FacesUtils.addErrorMessage("idChangeNewAgencyNumber",
							errorUtil.getMessage("no_new_id"));
				}
				if (idChange.getOldAgencyNumber().equalsIgnoreCase(
						idChange.getNewAgencyNumber().trim())) {
					FacesUtils.addErrorMessage("idChangeNewAgencyNumber",
							errorUtil.getMessage("new_old_id_same"));
				}
				if (FacesUtils.hasErrorMessages())
					return "failure";

				ServiceParam param = buildServiceParam();
				AgencyCB agencyCB1 = (AgencyCB) getBean("agencyCB");
				InquiryRequest inquiryRequest = (InquiryRequest) getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());

				inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
				inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(idChange
						.getNewAgencyNumber(), 6));
				try {
					agencyCB1 = (AgencyCB) getOfficeService().inquire(param,
							inquiryRequest);
				} catch (BusinessException e) {
					if (!e.getMessage().equalsIgnoreCase(
							"AGENCY DOES NOT EXIST")) {
						FacesUtils.addInfoMessage("Error occured: " + e);
						e.printStackTrace();
					}

				}
				if (!agencyCB1.getAgencyNumber().equalsIgnoreCase("")) {
					FacesUtils
							.addErrorMessage(errorUtil.getMessage("C126"));
				}
				if (FacesUtils.hasErrorMessages())
					return "failure";

				idChange.setActionInd("A");
				idChange.setNewAgencyNumber(DAOUtils.getJustifiedString(
						idChange.getNewAgencyNumber(), 6));
				idChange.setEffectiveDate(new Date(System.currentTimeMillis()));
				((IdChangeService) getService("idChangeService")).add(param,
						idChange);
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("add_pending"));
				setIdChangeDisplay(false);
			} catch (ServiceManagerException e) {
				FacesUtils.addInfoMessage("Error occured: " + e);
				e.printStackTrace();
			} catch (BusinessException e) {
				FacesUtils.addErrorMessages(e);
				e.printStackTrace();
			}
		}
		return "success";

	}

	/**
	 * Respond to user clicking on the Cancel button in a modal dialog.
	 * 
	 * @return String String constant used for JSF navigation.
	 */
	public String cancelModalDialog() {
		setIdChangeDisplay(false);

		return "success";
	}

	/**
	 * check if IDChange modal dialog
	 * is rendered 
	 * @return
	 * true if rendered
	 * false if not rendered
	 */
	public boolean isIdChangeRendered() {
		if (getIdChangeDisplay())
			return true;
		else
			return false;
	}

	/**
	 * Invoke the business service to perform the update.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public boolean update() {

		// delegate to business service for update processing
		try {
			ServiceParam param = buildServiceParam();

			getOfficeService().update(param, agencyCB);
			
			setOperation(null);
			// transaction processed successfully
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil
					.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			if(agencyCB!=null && agencyCB.getTerminationDate()!=null){
				try {
					if(agencyCB.getTerminationDate().compareTo(DateHelper.parseDate9s("99999999", "yyyyMMdd"))==0)
						agencyCB.setTerminationDate(null);
				} catch (BusinessObjectException e1) {
					e1.printStackTrace();
				} catch (ParseException e1) {
					e1.printStackTrace();
				}
			}
			saveMessages();
			return false;
		} catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return false;
		}

		return true;
	}

	/**
	 * Invoke the business service to perform the delete.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public boolean delete() {

		// delegate to business service for delete processing
		try {
			ServiceParam param = buildServiceParam();

			getOfficeService().delete(param, agencyCB);

			// transaction processed successfully
			FacesUtils.addInfoMessage(agencyCB.getAgencyNumber() + baseErrorUtil
					.getMessage("agency_delete_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return false;
		} catch (Exception e) {
			e.printStackTrace();

			FacesUtils.addErrorMessage(baseErrorUtil.getMessage(
					"transaction_error", e.getMessage()));
			saveMessages();
			return false;
		}

		return true;
	}

}
