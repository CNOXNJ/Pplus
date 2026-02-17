/**
 * 
 */
package com.csc.fsg.life.webapp.pplus.policy;

import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.logging.Logger;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.copyobject.InquiryRequestCopyObject;
import com.csc.fsg.life.pplus.arch.service.PolicyProducerChangeService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.AgentChangeTransaction;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissions;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionsAcrArea;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordsPolicyHierarchy;
import com.csc.fsg.life.pplus.policy.copyobject.AgentChangeTransactionCopyObject;
import com.csc.fsg.life.pplus.policy.copyobject.AgentCommissionsCopyObject;
import com.csc.fsg.life.pplus.producer.bo.AgentName;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class PolicyProducerReplacementCustomBackingBean extends
PolicyProducerReplacementBackingBean {
	
	private static final Logger log = Logger.getLogger(PolicyProducerReplacementCustomBackingBean.class.getName());

	private FacesErrorUtil errorUtil = null;
	
	private AgentCommissions filteredAgentComm;
	
	private PolicyProducerBackingBean policyProducerBackingBean ;
	public PolicyProducerBackingBean getPolicyProducerBackingBean() { return policyProducerBackingBean; }
	public void setPolicyProducerBackingBean(PolicyProducerBackingBean policyProdBackingBean) { policyProducerBackingBean = policyProdBackingBean; }

	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	private Object historyTrxObject;
	
	public Object getPendingEventTrxObject() { return pendingEventTrxObject; }
	public Object getErrorEventTrxObject() { return errorEventTrxObject; }
	public Object getHistoryTrxObject() { return historyTrxObject; }
	
	public void setPendingEventTrxObject(Object trxObj) { pendingEventTrxObject = trxObj; }
	public void setErrorEventTrxObject(Object trxObj) { errorEventTrxObject = trxObj; }
	public void setHistoryTrxObject(Object trxObj) { historyTrxObject = trxObj; }
		
			
	/**
	 * 
	 */
	public PolicyProducerReplacementCustomBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyProducerReplacementCustom");
	}


	@Override
	public void init() throws BusinessException {
		super.init();
		PPlusUserContext context = (PPlusUserContext)getUserContext();
		if(agentChangeTransaction == null){
			if(getPendingEventTrxObject() != null || getErrorEventTrxObject() != null || getHistoryTrxObject() != null)
			{	
				setOperation("UPDATE");
				if(getErrorEventTrxObject() != null)					 
						agentChangeTransaction = (AgentChangeTransaction) getErrorEventTrxObject();
					else if(getPendingEventTrxObject() != null)
						agentChangeTransaction = (AgentChangeTransaction) getPendingEventTrxObject();
				  
					else
					{
						agentChangeTransaction = (AgentChangeTransaction) getHistoryTrxObject();
						setRequestedFromHistory(true);
					}
					setOperation("UPDATE");
					if(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getLevel1AgentRoleCode() == null){
						setLevel1AgentRoleCode("");
					}else{
						setLevel1AgentRoleCode(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getLevel1AgentRoleCode());
					}
					getProfile();
			}else{
				if(context!=null){
					PolicyHierarchyRecordsPolicyHierarchy hierarchyRecord = policyProducerBackingBean.getPolicyHierarchyRecordsPolicyHierarchySelectedObject();
					loadDefaultDetailValues();
					setOperation("ADD");
					if(hierarchyRecord!=null){
						setBOValues(hierarchyRecord.getPolicyNumber(),getUserContext().getCompanyCode(),
								hierarchyRecord.getAgentId(),hierarchyRecord.getProducerGroupCode(),hierarchyRecord.getLevel1AgentRoleCode(),
								hierarchyRecord.getAgentProfile(),hierarchyRecord.getHierarchyLevel());
								if(hierarchyRecord.getLevel1AgentRoleCode() == null){
									setLevel1AgentRoleCode("");
								}else{
									setLevel1AgentRoleCode(hierarchyRecord.getLevel1AgentRoleCode());
								}
					}
				}
			}
		}
	}


	private void setBOValues(String policyNumber,String company,String producerId, String group,String role,String profile,String level) throws BusinessObjectException {

		// Page view
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setProducerGroupCode(group);
		if(role == null){
			setLevel1AgentRoleCode("");
		}
		agentChangeTransaction.setOriginatorCode(getUserContext().getUserId());
		agentChangeTransaction.setReversalFileCode(Long.parseLong("00"));
		setOriginationDate(new Date());
		agentChangeTransaction.setReversalCode("");
		AgentName agentName = getAgentName(producerId);
		if(agentName.getSexCode().equalsIgnoreCase("E")){
			setOldAgentName(agentName.getCorporateName());
		}else{
			setOldAgentName(agentName.getLastName()+" "+agentName.getFirstName());
		}
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setOldAgentId(DAOUtils.getJustifiedString(producerId,10));
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setOldAgentProfile(profile);
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setOldAgentHierarchyLevel(Long.parseLong(level));
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setOldAgentRoleCode(role);
		//Rest of the data fields
		
		agentChangeTransaction.setTrxCode("CPH");
		agentChangeTransaction.setCompanyCode(company);
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setHierarchyReplacementInd("N");
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setCompanyCode(company);
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setPolicyNumber(DAOUtils.getJustifiedString(policyNumber,15));
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setLevel1AgentId(DAOUtils.getJustifiedString(policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentId(),10));
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setLevel1AgentProfile(policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentProfile());
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setLevel1AgentRoleCode(policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentRoleCode());
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setHierarchyLevel(Long.parseLong(level));
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setAgentId(DAOUtils.getJustifiedString(producerId,10));
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setAgentProfile(profile);
		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentRoleCode(role);
	}

	public String getProfile() throws BusinessObjectException{
		boolean isNewAgentIdValid = true;
		String newAgentId = agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId();
		
		if(newAgentId.trim().equals("")){
			FacesUtils.addErrorMessage("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentId", errorUtil.getMessage("newAgentId_empty_error"));
			isNewAgentIdValid = false;
		}		
		Date effDate = null;
		Date termDate = new Date();
		try{
			termDate = DateHelper.parseDate9s("99999999", "yyyyMMdd");
		}catch (java.text.ParseException e) {
			e.printStackTrace();
		}
		if(agentChangeTransaction.getEffectiveDate()!=null){
			effDate = agentChangeTransaction.getEffectiveDate();
		}

		if(isNewAgentIdValid)
		{	
			AgentName newAgentName = getAgentName(newAgentId);
			if(newAgentName==null){
				return "ProducerReplacement";
			}
			if(newAgentName!=null){
				if(newAgentName.getSexCode()!=null && newAgentName.getSexCode().equalsIgnoreCase("E")){
					setNewAgentName(newAgentName.getCorporateName());
				}else{
					setNewAgentName(newAgentName.getLastName()+ " "+newAgentName.getFirstName());
				}
			}
			doInquiry(getUserContext().getCompanyCode(), newAgentId);
			if(effDate == null){
				filteredAgentComm = agentCommissions;
			}else{
				filteredAgentComm = new AgentCommissionsCopyObject();
				filteredAgentComm.init(getUserContext());
				Iterator<AgentCommissionsAcrArea> iterator = agentCommissions.getAgentCommissionsAcrArea().iterator();
				while(iterator.hasNext()){
					AgentCommissionsAcrArea agntComm = iterator.next();
					if(agntComm.getEffectiveDate()!= null && (agntComm.getEffectiveDate().equals(effDate)|| agntComm.getEffectiveDate().before(effDate))){
						if(agntComm.getTerminationDate() == null || agntComm.getTerminationDate().equals(termDate) || agntComm.getTerminationDate().after(effDate)){
							filteredAgentComm.getAgentCommissionsAcrArea().add(agntComm);
						}
					}
				}
			}
		}
		if(filteredAgentComm==null)
			filteredAgentComm = new AgentCommissionsCopyObject();					
		setAgentCommissionsAcrAreaSelectedRows("");
		return "ProducerReplacement";
	}


	private AgentName getAgentName(String agnt) throws BusinessObjectException{
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = new InquiryRequestCopyObject();
		inquiryRequest.init(getUserContext());
		inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
		inquiryRequest.setAgentId(agnt);
		AgentName agentName = null;
		try{
			agentName = (AgentName)((PolicyProducerChangeService)getService("policyProducerChangeService")).inquireAgentName(param, inquiryRequest);
		}catch(BusinessException e){
			FacesUtils.addErrorMessages(e);
		}
		return agentName;
	}

	/**
	 * 
	 * @param companyCode
	 * @param agentId
	 * @return
	 * @throws BusinessObjectException
	 */
	private String doInquiry(String companyCode,String agentId) throws BusinessObjectException{
		ServiceParam param = buildServiceParam();
		try{
			InquiryRequest inquiryRequest = new InquiryRequestCopyObject();
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId,10));
			agentCommissions = (AgentCommissions)getPolicyProducerReplacementService().inquire(param, inquiryRequest);
		}catch (BusinessObjectException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "ERROR";
		} catch (ServiceManagerException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "ERROR";
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			return "ERROR";
		}finally{
			loadDefaultDetailValues();
		}
		return "SUCCESS";
	}

	private void loadDefaultDetailValues() throws BusinessObjectException {
		if(agentCommissions == null){
			agentCommissions = new AgentCommissionsCopyObject();
			agentCommissions.init(getUserContext());
		}
		if(agentChangeTransaction == null){
			agentChangeTransaction = new AgentChangeTransactionCopyObject();
			agentChangeTransaction.init(getUserContext());
		}
		if(filteredAgentComm == null){
			filteredAgentComm = new AgentCommissionsCopyObject();
			filteredAgentComm.init(getUserContext());
		}
	}
	/**
	 * 
	 * @param event
	 * @throws BusinessObjectException 
	 * @throws ServiceManagerException
	 * @throws BusinessException
	 */
	public void agentCommissionsAcrAreaSelectedRowChanged(ValueChangeEvent event) throws BusinessObjectException 
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		if(getAgentCommissionsAcrAreaSelectedObject()!=null){
			AgentCommissionsAcrArea selectedAgent = getAgentCommissionsAcrAreaSelectedObject();
			agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentProfile(selectedAgent.getAgentProfile());
			agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentHierarchyLevel(selectedAgent.getHierarchyLevel());
		}
		else{
			agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentProfile("");
			agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentHierarchyLevel(0L);
			setNewAgentName("");
			setAgentCommissionsAcrAreaSelectedRows("");
		}
		
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"ProducerReplacement");
		FacesContext.getCurrentInstance().renderResponse();
	}

	/**
	 * Method called to process the Submit button click event
	 * @return 
	 * @throws BusinessException 
	 */
	public String processSubmit(){
		ServiceParam param = buildServiceParam();;
		try {
			if(getRequestedFromHistory())
			{
				if(getReversalCode())
				{
					agentChangeTransaction.setActionInd("A");
					agentChangeTransaction.setReversalCode("R");
					getPolicyProducerReplacementService().update(param,agentChangeTransaction );
					FacesUtils.addInfoMessage("Reversal Processed");
				}
				else
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal Not Processed"));
				
				return "POLHISTORY";
			}
			preSubmitHook();
			if(!validate()){
				return "ERROR";
			}
			
			if(operation.equalsIgnoreCase("ADD"))
			{
				getPolicyProducerReplacementService().add(param, agentChangeTransaction);
			}else{
				getPolicyProducerReplacementService().update(param, agentChangeTransaction);
			/*ITSR- 33937; AR 160694 changes start*/
				String userName = "UNKNOWN";
		        try {
		            userName = getUserContext().getUserId().toUpperCase();
		            log.info("User Name in PolicyProducerReplacementCustomBackingBean - preSubmitHook(): "+ userName);
		        }
		        catch (Exception e) {
		            e.printStackTrace();
		        }
		        agentChangeTransaction.setOriginatorCode(userName);
		    
				RtrxModel rtrxModel = (RtrxModel)getBean("rtrxModel");
				rtrxModel.setCompanyCd(agentChangeTransaction.getCompanyCode());
				rtrxModel.setPolicyNum(DAOUtils.getJustifiedString(agentChangeTransaction.getPolicyNumber(), 15));
				rtrxModel.setAgentId(DAOUtils.getJustifiedString(agentChangeTransaction.getAgentId().trim(), 10));
				rtrxModel.setAgentProfile(agentChangeTransaction.getAgentProfile());
				rtrxModel.setTrxCd(agentChangeTransaction.getTrxCode());
				rtrxModel.setEffDtR(agentChangeTransaction.getOrigEffectiveDate());
				if (agentChangeTransaction.getOrigEffectiveDate() == null) {
					Calendar nullDate = Calendar.getInstance();
					nullDate.set(Calendar.YEAR, 1);
					nullDate.set(Calendar.MONTH, 0);
					nullDate.set(Calendar.DAY_OF_MONTH, 1);
					rtrxModel.setEffDtR(nullDate.getTime());
				}
				rtrxModel.setDtProcessed(agentChangeTransaction.getDateProcessed().intValue());
				
				long millis = System.currentTimeMillis();
				Calendar c = Calendar.getInstance();
				c.setTimeInMillis(millis);	
				int hours = c.get(Calendar.HOUR_OF_DAY);
				int minutes = c.get(Calendar.MINUTE);
				int seconds = c.get(Calendar.SECOND);
				
				String min = String.valueOf(minutes);
				String sec = String.valueOf(seconds);
				if(minutes < 10)
					min = "0" + String.valueOf(minutes);
				if(seconds < 10)
					sec = "0" + String.valueOf(seconds);
					 
				String time = String.valueOf(hours)+ min + sec + "9";
				log.info("time:::"+Integer.parseInt(time));
				
				rtrxModel.setTimeProcessed(Integer.parseInt(time));
				rtrxModel.setErrArea(agentChangeTransaction.getAgentChangeTransactionErrorCode().get(0).getErrorCode());
				rtrxModel.setCovSeqNo(agentChangeTransaction.getCoverageSequenceNo());
				rtrxModel.setTrxAmt(agentChangeTransaction.getTrxAmount());
				rtrxModel.setGroupProcessInd(agentChangeTransaction.getGroupProcessIndicator());
				rtrxModel.setOriginatorCd(userName);
				rtrxModel.setOnlineDelRevInd(agentChangeTransaction.getActionInd());
				
				
				getPolicyProducerReplacementService().updateTrxFromRtrx(rtrxModel, getUserContext());
				
				log.info("Originator_CD Value in DB updated PolicyProducerReplacementCustomBackingBean - pocessSubmit : "+ userName);
			/*ITSR- 33937; AR 160694 changes end*/
			}
			setSuccessful(true);
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return "ERROR";
		}catch (Exception e) {
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "ERROR";
		}
		return "SUCCESS";
	}

	/**
	 * Method called to process the Delete button click event
	 * @return 
	 * @throws BusinessException 
	 */
	public String processDelete(){
		// delegate to business service for add processing
		try {
			ServiceParam param = buildServiceParam();
			if(getPendingEventTrxObject() != null)
				agentChangeTransaction = (AgentChangeTransaction)getPendingEventTrxObject();
			if(agentChangeTransaction!=null && agentChangeTransaction.getOriginatorCode().equalsIgnoreCase("CPM")){
				FacesUtils.addErrorMessage(errorUtil.getMessage("CA13"));
				return "failure";
			}
			
			agentChangeTransaction.setActionInd("D");
			
			getPolicyProducerReplacementService().update(param, agentChangeTransaction);
			
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
			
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
		
		return "ProducerReplacement";
		}



	private boolean validate() throws BusinessObjectException {
		boolean isValid = true;

		Date effDate = agentChangeTransaction.getEffectiveDate();
		if(effDate == null){
			FacesUtils.addErrorMessage("mainform:agentChangeTransactionEffectiveDate",errorUtil.getMessage("effectiveDate_empty_error"));
			isValid = false;
		}

		
		if(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentProfile()==null || agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentProfile().trim().equals("")){
			isValid = false;
			FacesUtils.addErrorMessage("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentProfile", errorUtil.getMessage("no_prod_prof"));
		}
		
		if(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId()==null || agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId().trim().equals("")){
			isValid = false;
			FacesUtils.addErrorMessage("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentId", errorUtil.getMessage("no_prod_id"));
		}
		
		if(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentProfile()!=null && agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId()!=null){
			{
				if(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getOldAgentProfile().equalsIgnoreCase(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentProfile()) && agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getOldAgentId().trim().equalsIgnoreCase(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId()))
				{
					isValid = false;
					FacesUtils.addErrorMessage("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentProfile", errorUtil.getMessage("same_prod_prof"));
				}
			}
		}
		
		if(getAgentChangeTransaction().getAgentChangeTransactionTransactionInformation().getNewAgentHierarchyLevel()== null || getAgentChangeTransaction().getAgentChangeTransactionTransactionInformation().getNewAgentHierarchyLevel()== 0){
			isValid = false;
			FacesUtils.addErrorMessage("agentChangeTransactionAgentChangeTransactionTransactionInformationNewAgentHierarchyLevel", errorUtil.getMessage("no_prod_lvl"));
		}
		if(agentChangeTransaction!=null && agentChangeTransaction.getOriginatorCode().equalsIgnoreCase("CPM")){
			FacesUtils.addErrorMessage(errorUtil.getMessage("CA13"));
			isValid = false;
		}
		return isValid;
	}
	
	private void preSubmitHook() throws BusinessObjectException {

		agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentId(DAOUtils.getJustifiedString(agentChangeTransaction.getAgentChangeTransactionTransactionInformation().getNewAgentId(),10));
		if(getReversalCode()){
			agentChangeTransaction.setReversalCode("R");
		}else {
			agentChangeTransaction.setReversalCode("");
		}
		if(operation.equalsIgnoreCase("ADD")){
			agentChangeTransaction.setActionInd("A");
		}else if(operation.equalsIgnoreCase("UPDATE")){
			agentChangeTransaction.setActionInd("R");
			/*ITSR- 33937; AR 160694 changes start*/
			String userName = "UNKNOWN";
	        try {
	            userName = getUserContext().getUserId().toUpperCase();
	            log.info("User Name in PolicyProducerReplacementCustomBackingBean - preSubmitHook(): "+ userName);
	        }
	        catch (Exception e) {
	            e.printStackTrace();
	        }
	        agentChangeTransaction.setOriginatorCode(userName);
	    /*ITSR- 33937; AR 160694 changes end*/
// SHK 11/4/2011 121786
			if (getErrorEventTrxObject() != null)
				agentChangeTransaction.setRecordType("R");
			else
				agentChangeTransaction.setRecordType("D");
// SHK 11/4/2011 121786
		}
		//agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentRoleCode(value)
		
	}
	/**
	 * Cancel button click event
	 * @return
	 */
	public String processCancel()
	{
		try {
			agentChangeTransaction.setEffectiveDate(null);
			agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentId("");
			setNewAgentName("");
			agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentProfile("");
			agentChangeTransaction.getAgentChangeTransactionTransactionInformation().setNewAgentHierarchyLevel(0L);
			agentCommissions.getAgentCommissionsAcrArea().clear();
		} catch (BusinessObjectException e) {
			e.printStackTrace();
			}
		return "ProducerReplacement";
	}
	
	@Override
	public AgentCommissions getAgentCommissions() {
		return filteredAgentComm;
	}
}
