package com.csc.fsg.life.webapp.pplus.organization;

import java.text.ParseException;
import java.util.Date;
import java.util.Iterator;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.pplus.arch.bo.Agency;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.OfficeGoalsService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalIndex;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalIndexGoalAchievementOccurs;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalRecord;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class OfficeGoalsCustomBackingBean extends OfficeGoalsBackingBean{
	
	InquiryRequest inquiryRequest;
	
	private String cpyCode;
	private String agencyId;
	private String result="success";
	AgentPersonal agentPersonal;
	//ProducerGoalRecord producerGoalRecord;
	
	FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public OfficeGoalsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.organization.OfficeGoalsCustom");
	}
	
	
	public void init() throws BusinessException {
		// Call framework first.
		if(!isInitialized()){
			super.init();
		}
		PPlusUserContext context = (PPlusUserContext) getUserContext();
		Agency office = context.getCurrentAgency();
		cpyCode = office.getCompanyCode();
		agencyId = office.getAgencyNumber();
	
		
		if (getOperation() == null)
			setOperation("INQUIRY");
		if (getOperation().equalsIgnoreCase("INQUIRY"))
			//Get the Office
			fetchAgency();
		
		//Do not display 12/31/9999 if data is blank
		try{
		for (Iterator<ProducerGoalIndexGoalAchievementOccurs> iterator =  producerGoalIndex.getProducerGoalIndexGoalAchievementOccurs().iterator(); iterator.hasNext();){
			ProducerGoalIndexGoalAchievementOccurs goalObj= iterator.next();
			if(goalObj.getAchievementDate()!=null  && 
					goalObj.getAchievementDate().equals( DateHelper.parseDate9s("99999999", "yyyyMMdd")))
				goalObj.setAchievementDate(null);
			if(goalObj.getStatusDate()!=null  && 
					goalObj.getStatusDate().equals( DateHelper.parseDate9s("99999999", "yyyyMMdd")))
				goalObj.setStatusDate(null);
					
		}
		}catch (ParseException e) {
			FacesUtils.addErrorMessage(e.getMessage());
			e.printStackTrace();
			
		}
		
	}
	
	private boolean fetchAgency() throws BusinessObjectException {
		// delegate to business service for fetch processing
		try{
			ServiceParam param = buildServiceParam();
			
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());			
			inquiryRequest.setCompanyCode(cpyCode);
			inquiryRequest.setAgencyId(agencyId.trim());
			inquiryRequest.setGoalLevel("04");
			
			producerGoalIndex =  (ProducerGoalIndex)((OfficeGoalsService) getService("officeGoalsService")).inquireAgents(param, inquiryRequest);			
			
		}
		catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		} catch (BusinessException e) {
			String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();
			if(!errorCode.equalsIgnoreCase("CE06"))
				FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return false;
		}finally{
			initializeCopyObjects();
		}
		return true;
		
	}
	
	private void initializeCopyObjects() throws BusinessObjectException{
		if(producerGoalIndex==null){
			producerGoalIndex = (ProducerGoalIndex)getBean("producerGoalIndex");
			producerGoalIndex.init(getUserContext());
		}
		if(producerGoalRecord==null){
			producerGoalRecord = (ProducerGoalRecord)getBean("producerGoalRecord");
			producerGoalRecord.init(getUserContext());
		}
	}
	
	private void mapValues(ProducerGoalIndexGoalAchievementOccurs record) throws BusinessObjectException{
		if(record!=null){
			producerGoalRecord = (ProducerGoalRecord)getBean("producerGoalRecord");
			producerGoalRecord.setGoalType(record.getGoalType());
			producerGoalRecord.setGoalAmount(record.getGoalAmount());
			producerGoalRecord.setBeginDate(record.getBeginDate());
			producerGoalRecord.setTargetDate(record.getTargetDate());
			producerGoalRecord.setActualAmount(record.getActualAmount());
			producerGoalRecord.setStatusDate(record.getStatusDate());
			producerGoalRecord.setAchievementDate(record.getAchievementDate());
			producerGoalRecord.setLastChangeDate(record.getLastChangeDate());
			producerGoalRecord.setLastChangeOperator(record.getLastChangeOperator());
			producerGoalRecord.setCompanyCode(record.getCompanyCode());
			producerGoalRecord.setAgencyId(record.getAgencyId());
			producerGoalRecord.setGoalLevel(record.getGoalLevel());
			producerGoalRecord.setTimeStamp(record.getTimeStamp());
			}
	}
	
	

	/**
	 * Value Change Event for the Goals Row clicked by user.
	 */
	public void producerGoalIndexGoalAchievementOccursSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException 
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if (getProducerGoalIndexGoalAchievementOccursSelectedObject() != null)
		{	
			mapValues(getProducerGoalIndexGoalAchievementOccursSelectedObject());			
		}
		
		if (event.getNewValue() == "") {
			setProducerGoalIndexGoalAchievementOccursSelectedRows(String.valueOf(event
					.getOldValue()));
		}
		
		//check if last changed is Bonus, system generated
		if(producerGoalRecord.getLastChangeOperator().equals("BONUS")){
			setWarning("WARN"); 
			
		}
		
		operation = "GOAL_ROW_SELECTED";
		
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"OFFICEGOALS");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	/**
	 * Delete selected Goal
	 */
	public String processDelete() throws BusinessObjectException{
		if(producerGoalRecord.getLastChangeOperator().equals("BONUS")){
		if(confirm.equalsIgnoreCase("yes")){
			setConfirm("");
		result = delete();
		
		}else
			result.equalsIgnoreCase("failure");
		}else
			result = delete();
		
		if (result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("OfficeGoalsBackingBean");
		else
			result.equalsIgnoreCase("failure");
		
		return result;
	}
	
	/**
	 * Submit selected Goal
	 */
	public String processSubmit() throws BusinessObjectException{
		result = validate();
		try{
		if(result.equalsIgnoreCase("failure"))
			return "failure";
		
		if (getOperation().equalsIgnoreCase("GOAL_ROW_SELECTED")){
			producerGoalRecord.setLastChangeDate(new Date(System.currentTimeMillis()));
			//producerGoalRecord.setLastChangeOperator(getUserContext().getUserId());
			if(getProducerGoalIndexGoalAchievementOccursSelectedObject()!=null){ 		//update
				
				if(producerGoalRecord.getStatusDate()==null){
					{
				        producerGoalRecord.setStatusDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				     }
				}
					if(producerGoalRecord.getAchievementDate()==null){
						{
					        producerGoalRecord.setAchievementDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
					     }
					}
					
					if(producerGoalRecord.getLastChangeOperator().equals("BONUS")){
					if(confirm.equalsIgnoreCase("yes")){
						setConfirm("");
						result = update();
					}else{
						FacesContext.getCurrentInstance().getApplication()
						.getNavigationHandler().handleNavigation(
								FacesContext.getCurrentInstance(), null,
								"OFFICEGOALS");

				FacesContext.getCurrentInstance().renderResponse();
					}
			}else
				producerGoalRecord.setLastChangeOperator(getUserContext().getUserId());
				result = update();
			}
		}else if(getOperation().equalsIgnoreCase("ADD")){														//add
			producerGoalRecord.setCompanyCode(cpyCode);
			producerGoalRecord.setGoalLevel("04");
			producerGoalRecord.setAgencyId(agencyId.trim());
			producerGoalRecord.setLastChangeDate(new Date(System.currentTimeMillis()));
			producerGoalRecord.setLastChangeOperator(getUserContext().getUserId());
				if(producerGoalRecord.getStatusDate()==null){
				{
			        producerGoalRecord.setStatusDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
			     }
			}
				if(producerGoalRecord.getAchievementDate()==null){
					{
				        producerGoalRecord.setAchievementDate(DateHelper.parseDate9s("99999999", "yyyyMMdd"));
				     }
				}
			
			
			result = add();
		}
	}catch (ParseException e) {
		FacesUtils.addErrorMessage(e.getMessage());
		e.printStackTrace();
		return "failure";
	}
		if(result.equalsIgnoreCase("success"))
			FacesUtils.resetManagedBean("OfficeGoalsBackingBean");
		
		return result;
	}

	//Goal Validation
	private String validate() {

		/*Validation for Maximum Goals
		if (getOperation().equalsIgnoreCase("ADD")
				&& producerGoalIndex.getProducerGoalIndexGoalAchievementOccurs().size()>15){
			FacesUtils
					.addErrorMessage(errorUtil.getMessage("max_goals"));
			setOperation("MaxGoals");
			return "failure";
		}*/
		
		//Validation for Goal Amount
		if(producerGoalRecord.getGoalAmount().equals(0.0)){
			{
		        FacesUtils.addErrorMessage("producerGoalRecordGoalAmount",errorUtil.getMessage("goal_amnt"));    
			}
		}	
		// Validation for termination Date
		if(producerGoalRecord.getBeginDate()!=null && producerGoalRecord.getTargetDate()!=null &&
				producerGoalRecord.getStatusDate()!=null && producerGoalRecord.getAchievementDate()!=null){
			if( producerGoalRecord.getBeginDate().after((producerGoalRecord.getTargetDate())) ||
					producerGoalRecord.getBeginDate().after((producerGoalRecord.getStatusDate()))||
					producerGoalRecord.getBeginDate().after((producerGoalRecord.getAchievementDate()))){
		        FacesUtils.addErrorMessage("producerGoalRecordBeginDate",errorUtil.getMessage("bgn_date_gtr"));    
			}
		}
		//Validate Goal Type has been filled
		if(producerGoalRecord.getGoalType().equalsIgnoreCase("")){
			{
		        FacesUtils.addErrorMessage("producerGoalRecordGoalType",errorUtil.getMessage("goal_type"));    
			}
		}	
		//Validate that non-required values are filled
		if(producerGoalRecord.getTargetDate()==null){
				{
			        FacesUtils.addErrorMessage("producerGoalRecordTargetDate",errorUtil.getMessage("trgt_date"));    
				}
			}	
		if(producerGoalRecord.getBeginDate()==null){
			{
		        FacesUtils.addErrorMessage("producerGoalRecordBeginDate",errorUtil.getMessage("bgn_date"));    
			}
		}
		
		if(FacesUtils.hasErrorMessages())
			return "failure";
		else
			return "success";
	}
	
	public String processAdd() throws BusinessObjectException {
		producerGoalRecord = (ProducerGoalRecord)getBean("producerGoalRecord");
		producerGoalRecord.init(getUserContext());	
		
		setOperation("ADD");
		setProducerGoalIndexGoalAchievementOccursSelectedRows("");
		return "OFFICEGOALS";
	}
	
	/**
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
		public String add() {
			
			// delegate to business service for add processing
			try {
				ServiceParam param = buildServiceParam();
					
				((OfficeGoalsService) getService("officeGoalsService")).add(param, producerGoalRecord);
		
				// transaction processed successfully
				setSuccessful(true);
				setFieldChangeInd(false);
		
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		 	} catch (BusinessException e) {
		 		FacesUtils.addErrorMessages(e);
		        saveMessages();
		 		return "failure";
			} catch (Exception e) {
				e.printStackTrace();
				
		 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
		        saveMessages();
				return "failure";
			}
				
			return "success";
		}

	/**
	 * Invoke the business service to perform the update.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
		public String update() {
		
			// delegate to business service for update processing
			try {
				ServiceParam param = buildServiceParam();
					
				((OfficeGoalsService) getService("officeGoalsService")).update(param, producerGoalRecord);
		
				// transaction processed successfully
				setSuccessful(true);
				setFieldChangeInd(false);
		
		 		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		 	} catch (BusinessException e) {
		 		FacesUtils.addErrorMessages(e);
		        saveMessages();
		 		return "failure";
			} catch (Exception e) {
				e.printStackTrace();
		 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
		        saveMessages();
				return "failure";
			}
				
			return "success";
		}
		/**
		 * Invoke the business service to perform the delete.
		 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
		 * error, and 'success' on success.
		 */
		public String delete() {
			
			// delegate to business service for delete processing
	 		try {
	 			ServiceParam param = buildServiceParam();
	 			
	 			((OfficeGoalsService)getService("officeGoalsService")).delete(param, producerGoalRecord);

				// transaction processed successfully
				setSuccessful(true);
				setFieldChangeInd(false);
				
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		 	} catch (BusinessException e) {
		 		FacesUtils.addErrorMessages(e);
	            saveMessages();
		 		return "failure";
			} catch (Exception e) {
				e.printStackTrace();			
		 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
	            saveMessages();
				return "failure";
			}
	 		
			return "success";
		}
		/**
		 * Reset the page to its initial state
		 */
		public String processCancel(){
			setWarning("");
			FacesUtils.resetManagedBean("OfficeGoalsBackingBean");
			return "OFFICEGOALS";
		}
	
	

}
