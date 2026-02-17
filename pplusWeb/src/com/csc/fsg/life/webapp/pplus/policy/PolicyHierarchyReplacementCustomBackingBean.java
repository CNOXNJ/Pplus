package com.csc.fsg.life.webapp.pplus.policy;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;

import com.csc.fsg.life.pplus.arch.bo.RtrxModel;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.DtrxModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecords;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordsPolicyHierarchy;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroupsProducerRecord;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrx;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence;
import com.csc.fsg.life.pplus.producer.bo.AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence;
import com.csc.fsg.life.pplus.producer.bo.CngTrnAgentOccurrence;
import com.csc.fsg.life.security.SecurityException;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class PolicyHierarchyReplacementCustomBackingBean extends PolicyHierarchyReplacementBackingBean{
	
	private static final Logger log = Logger.getLogger(PolicyHierarchyReplacementCustomBackingBean.class.getName());
	PolicyCommission pol;
	PolicyHierarchyRecordsPolicyHierarchy cngTrnAgent;
	AgentHierarchyChangeTrx agentHierarchyChangeTrx;
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public PolicyHierarchyReplacementCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyHierarchyReplacementCustom");
	}
	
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
	
	public void init()	throws BusinessException
	{
		
		// Call framework first.
		if(isInitialized()){
				return ;
		}

		super.init();
		fetchRecords();
	}
	
	private void fetchRecords() throws BusinessObjectException {
		String producerGrp="";
		pol = ((PPlusUserContext)getUserContext()).getCurrentPolicy();
		policyHierarchyRecords= (PolicyHierarchyRecords)getBean("policyHierarchyRecords");
		policyHierarchyRecords.init(getUserContext());
		//34185- Code changes goes here
		//this.setProducerGp("01");
		
		if(null!=policyProducerBackingBean && null!= policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject()){
			if(null!=policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecProdGroupCode()){
				producerGrp=policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecProdGroupCode();
			}
		}
		
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() != null || getHistoryTrxObject() != null)
		{
			setRequestedFrom("DataCollect");
			setOperation("INQUIRY");
			
			if(getErrorEventTrxObject() != null)
				agentHierarchyChangeTrx = (AgentHierarchyChangeTrx) getErrorEventTrxObject();
			else if(getPendingEventTrxObject() != null){
				agentHierarchyChangeTrx = (AgentHierarchyChangeTrx)getPendingEventTrxObject();
				if("CHR".equalsIgnoreCase(agentHierarchyChangeTrx.getTrxCode().trim())) {
					DtrxModel dtrxModel = (DtrxModel)getBean("dtrxModel");
					dtrxModel.setCompanyCd(agentHierarchyChangeTrx.getCompanyCode());
					dtrxModel.setPolicyNum(DAOUtils.getJustifiedString(agentHierarchyChangeTrx.getPolicyNumber(), 15));
					dtrxModel.setTrxCd(agentHierarchyChangeTrx.getTrxCode().trim());
					try {
						List<DtrxModel> dtrxModels=getPolicyHierarchyReplacementService().inquireTrxFromDtrx(dtrxModel, getUserContext());
						producerGrp=retrievePrdGrpCodeFrmTransactInfo(dtrxModels);
					} catch (DataAccessException e) {
						e.printStackTrace();
					} catch (SecurityException e) {
						e.printStackTrace();
					}
				}
			}
			else
			{
				agentHierarchyChangeTrx = (AgentHierarchyChangeTrx)getHistoryTrxObject();
				setRequestedFrom("History");
				setOperation("INQUIRY");
			}
				
			this.setRevFileCode(agentHierarchyChangeTrx.getReversalCode());
			this.setEffDate(agentHierarchyChangeTrx.getEffectiveDate());
// SHK
			this.setProcessDate(agentHierarchyChangeTrx.getProcessDate());
			if (agentHierarchyChangeTrx.getBatchCode().equals("CV")) {
				this.setCvBatchCode(true);
			} else {
				this.setCvBatchCode(false);
			}
// SHK
		}
		else
		{
			setRequestedFrom("Online");
			setOperation("INQUIRY");
			setErrorMsg("yes");
			policyHierarchyRecords= (PolicyHierarchyRecords)getBean("policyHierarchyRecords");
			policyHierarchyRecords.init(getUserContext());
			agentHierarchyChangeTrx  = (AgentHierarchyChangeTrx)getBean("agentHierarchyChangeTrx");
			agentHierarchyChangeTrx.init(getUserContext());
			
		}
		
		if(null==producerGrp || 0==producerGrp.trim().length()){
			if(null!=pol && null!=pol.getPolicyCommissionSequenceCapLimitsInfoArea()){
				if(pol.getPolicyCommissionSequenceCapLimitsInfoArea().size()>0){
					producerGrp=pol.getPolicyCommissionSequenceCapLimitsInfoArea().get(0).getProducerGroupCode();
				}
			}
		}
		this.setProducerGp(producerGrp);
				
		if(null!=agentHierarchyChangeTrx && null!=agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation()) {
		log.info("Display: Fetch Agent Hierarchy Change Trx obj: producer group code: "+agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getProducerGroupCode());
		}
		try {
			fetchProducerHierarchyRecords();
		} catch (BusinessException e) {
			e.printStackTrace();
		}
		
	}
	
	private String fetchProducerHierarchyRecords() throws BusinessException
	{
		ServiceParam param = buildServiceParam();
		ProducerGroupRecordsProducerGroupsProducerRecord selectedGroupRecord = policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject();
		
		policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().clear();	
		try
		{
			if (getOperation().equalsIgnoreCase("INQUIRY")
			 && getPendingEventTrxObject() == null && getErrorEventTrxObject() == null && getHistoryTrxObject() == null)
			{
				InquiryRequest inquiryRequest;

				inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(pol.getCompanyCode());
				inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(pol.getPolicyNumber().trim(), 15));
				inquiryRequest.setAgentId(DAOUtils.getJustifiedString(selectedGroupRecord.getProdRecAgentId().trim(), 10));
				inquiryRequest.setAgentProfile(selectedGroupRecord.getProdRecAgentProfile());
				inquiryRequest.setProducerGrp(selectedGroupRecord.getProdRecProdGroupCode());
				inquiryRequest.setRoleCode(selectedGroupRecord.getProdRecAgentRoleCode());
				inquiryRequest.setPplusDateKey(selectedGroupRecord.getProdRecTerminationDate());
			
				policyHierarchyRecords = (PolicyHierarchyRecords)getPolicyHierarchyReplacementService().inquireProducerHierarchy(param, inquiryRequest);
				
				for(PolicyHierarchyRecordsPolicyHierarchy record : policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy())
				{
					log.info("Inquiry result: Grp code: "+record.getProducerGroupCode());
					AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence historyAgentData = (AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence)getBean("agentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence");
					historyAgentData.setHistoryAgentId(DAOUtils.getJustifiedString(record.getAgentId(),10));
					historyAgentData.setHistoryAgentProfile(record.getAgentProfile());
					historyAgentData.setHistoryCommRateOvride(Double.valueOf(record.getCommissionRateOr().toString()));
					historyAgentData.setHistoryContractType(record.getContractTypeCode());
					historyAgentData.setHistoryHierarchyLevel(Long.valueOf(record.getHierarchyLevel().trim().equalsIgnoreCase("")? "0" : record.getHierarchyLevel().trim()));
					historyAgentData.setHistoryOverrideIndicator(record.getOverrideIndicator());
					
					agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getAgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence().add(historyAgentData);
				}
			}
			else
			{
				if(this.getDisplayOrigProducers() == false)
				{
					for( AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence record : agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence())
					{
						cngTrnAgent = (PolicyHierarchyRecordsPolicyHierarchy)getBean("policyHierarchyRecordsPolicyHierarchy");
						cngTrnAgent.setAgentId(record.getCngTrnAgentId());
						cngTrnAgent.setAgentProfile(record.getCngTrnAgentProfile());
						cngTrnAgent.setCommissionRateOr(record.getCngTrnCommRateOvride());
						cngTrnAgent.setTableEntryOr(record.getCngTrnTableEntryOverride());
						cngTrnAgent.setHierarchyLevel(record.getCngTrnHierarchyLevel().toString());
						cngTrnAgent.setOverrideIndicator(record.getCngTrnOverrideIndicator());
						cngTrnAgent.setContractTypeCode(record.getCngTrnContractType());
						
						policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().add(cngTrnAgent);
					}
				}
				else
				{
					for(AgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence record : agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getAgentHierarchyChangeTrxTransactionInformationHistoryAgentDataOccurence())
					{
						cngTrnAgent = (PolicyHierarchyRecordsPolicyHierarchy)getBean("policyHierarchyRecordsPolicyHierarchy");
						cngTrnAgent.setAgentId(record.getHistoryAgentId());
						cngTrnAgent.setAgentProfile(record.getHistoryAgentProfile());
						cngTrnAgent.setCommissionRateOr(record.getHistoryCommRateOvride());
						cngTrnAgent.setTableEntryOr(record.getHistoryTableEntryOverride());
						cngTrnAgent.setHierarchyLevel(record.getHistoryHierarchyLevel().toString());
						cngTrnAgent.setOverrideIndicator(record.getHistoryOverrideIndicator());
						cngTrnAgent.setContractTypeCode(record.getHistoryContractType());
						
						policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().add(cngTrnAgent);

					}
					
				}
				
			}
			// setting the agent name
			for( PolicyHierarchyRecordsPolicyHierarchy record : policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy())
			{
				if(!record.getSexCode().equalsIgnoreCase("E")){
					record.setCorporateName(record.getFirstName() + " " + record.getLastName());
				}
			}
		}catch (BusinessException e){
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		}			
		catch (Exception e)
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}
		return "success";
	}	
	
	private String fetchAgentName(String agentId) 
	{	
		try{
			AprModel request = (AprModel)getBean("aprModel");
			request.setCompanyCode(getUserContext().getCompanyCode());
			request.setAgentId(agentId);
			
			request = ((DetailedSearchService)getService("detailedSearchService")).selectAgentNameFromAPR(request, getUserContext());
			
			if(request!=null)
				{
					if(request.getSexCode().equalsIgnoreCase("E"))
						return (request.getCorporateName());
					else
						return (request.getFirstName() + " " + request.getLastName());
				}
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}catch(Exception e){
			e.printStackTrace();
		}
		return "";
	}
	
	public void policyHierarchyRecordsPolicyHierarchySelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		setErrorMsg("yes");
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		setOperation("UPDATE");
		if(getPolicyHierarchyRecordsPolicyHierarchySelectedObject()!=null && this.getDisplayOrigProducers() == false)
			fetchData(getPolicyHierarchyRecordsPolicyHierarchySelectedObject());
		
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"HierarchyReplacement");
		
		if(event.getNewValue().equals("")){
			setPolicyHierarchyRecordsPolicyHierarchySelectedRows(String.valueOf(event.getOldValue()));
		}

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	public void fetchData(PolicyHierarchyRecordsPolicyHierarchy policyHierarchyRecordsPolicyHierarchy)
	{
// SHK
/*
		if(policyHierarchyRecordsPolicyHierarchy.getHierarchyLevel().equalsIgnoreCase("01") || policyHierarchyRecordsPolicyHierarchy.getHierarchyLevel().equalsIgnoreCase("1"))
		{
			FacesUtils.addErrorMessage(errorUtil.getMessage("lvl_01_sel_for_replacement_error"));
			setAgentId("");
			setAgentProfile("");
			setCommissionRateOr(0.0);
			setTableEntryOr("");
		}
		else
		{
*/
// SHK
			this.setAgentProfile(policyHierarchyRecordsPolicyHierarchy.getAgentProfile());
			this.setAgentId(policyHierarchyRecordsPolicyHierarchy.getAgentId());
			this.setCommissionRateOr(Double.valueOf(policyHierarchyRecordsPolicyHierarchy.getCommissionRateOr().toString()));
			this.setTableEntryOr(policyHierarchyRecordsPolicyHierarchy.getTableEntryOr());
// SHK
//		}
// SHK
	}
	
	public void addProducer()
	{
		setPolicyHierarchyRecordsPolicyHierarchySelectedRows("");
		setOperation("ADD");
		setErrorMsg("yes");
		this.setAgentProfile("");
		this.setAgentId("");
		this.setCommissionRateOr(Double.valueOf(0));
		this.setTableEntryOr("");
	}
	
	public String removeProducer()
	{
		setOperation("ADD");
		PolicyHierarchyRecordsPolicyHierarchy obj =  getPolicyHierarchyRecordsPolicyHierarchySelectedObject();

		if(obj.getHierarchyLevel().equalsIgnoreCase("01") || obj.getHierarchyLevel().equalsIgnoreCase("1"))
		{
			FacesUtils.addErrorMessage(errorUtil.getMessage("lvl_01_sel_for_deletion_error"));
			return "HierarchyReplacement";
		}
		else
		{
			policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().remove(obj);
			this.setAgentProfile("");
			this.setAgentId("");
			this.setCommissionRateOr(Double.valueOf(0));
			this.setTableEntryOr("");
		}
		setErrorMsg("no");
		return "HierarchyReplacement";
	}
	
	public String refresh()
	{
		setErrorMsg("yes");
		setOperation("ADD");
		ServiceParam param = buildServiceParam();
		int flag = 0;
		if(this.getAgentId().equalsIgnoreCase("") || this.getAgentProfile().equalsIgnoreCase(""))
		{
			if(this.getAgentId().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("agentId",errorUtil.getMessage("no_prod_id"));
			if(this.getAgentProfile().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("agentProfile",errorUtil.getMessage("no_profile"));
		}
		else
		{
			if(getPolicyHierarchyRecordsPolicyHierarchySelectedObject() == null){
				if(policyHierarchyRecords!=null){
					for(int i=0;i<policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().size();i++){
						if(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getAgentId().trim().equalsIgnoreCase(getAgentId()) && policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getAgentProfile().trim().equalsIgnoreCase(getAgentProfile())){
							FacesUtils.addErrorMessage("agentId",errorUtil.getMessage("duplicate_prod"));
							FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"HierarchyReplacement");
							return "HierarchyReplacement";
						}
					}
				}
			}
			try
			{
				InquiryRequest inquiryRequest;
				inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
				inquiryRequest.init(getUserContext());
				inquiryRequest.setCompanyCode(pol.getCompanyCode());
				inquiryRequest.setAgentId(this.getAgentId());
				inquiryRequest.setAgentProfile(this.getAgentProfile());
				inquiryRequest.setAddressRecordType(Long.valueOf("0"));
				
				CngTrnAgentOccurrence newAgent = (CngTrnAgentOccurrence)getBean("cngTrnAgentOccurrence");
				newAgent = (CngTrnAgentOccurrence)getPolicyHierarchyReplacementService().inquireChangeAgent(param, inquiryRequest);
				
				if(newAgent != null)
				{
					String agentName = "";
					agentName = fetchAgentName(this.getAgentId());
					PolicyHierarchyRecordsPolicyHierarchy obj = (PolicyHierarchyRecordsPolicyHierarchy)getBean("policyHierarchyRecordsPolicyHierarchy");
					String level = newAgent.getEditAgentLevel().toString();
					if(level.length()==1)
					{
						level = "0"+level;
					}
					for(int i=0; i<policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().size();i++)
					{
						if(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getAgentId().equalsIgnoreCase(this.getAgentId()) && policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getAgentProfile().equalsIgnoreCase(this.getAgentProfile()))
						{
							policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).setCommissionRateOr(Double.valueOf(this.getCommissionRateOr()));
							policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).setTableEntryOr(this.getTableEntryOr().toString());
							flag = 1;
						}
						else if(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getHierarchyLevel().equalsIgnoreCase(level))
						{
							FacesUtils.addErrorMessage(errorUtil.getMessage("duplicate_prod_in_same_lvl"));
							i=policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().size();
							flag = 1;
						}
					}
					if(flag == 0)
					{
						obj.setAgentId(this.getAgentId());
						obj.setCorporateName(agentName);
						obj.setAgentProfile(this.getAgentProfile());
						if(newAgent.getEditAgentLevel().toString().length() == 1)
							obj.setHierarchyLevel("0"+newAgent.getEditAgentLevel().toString());
						else
							obj.setHierarchyLevel(newAgent.getEditAgentLevel().toString());
						
						obj.setContractTypeCode(newAgent.getEditContractType());
						
						if(!this.getCommissionRateOr().toString().equalsIgnoreCase(""))
							obj.setCommissionRateOr(Double.valueOf(this.getCommissionRateOr()));
						
						if(!this.getTableEntryOr().equalsIgnoreCase(""))
							obj.setTableEntryOr(this.getTableEntryOr().toString());
						
						policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().add(obj);
						
					}
				}
			}catch (BusinessException e){
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "HierarchyReplacement";
			}			
			catch (Exception e)
			{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
			}
		}
		if(!FacesUtils.hasErrorMessages())
			setErrorMsg("no");
		return "HierarchyReplacement";
	}
	
	public String processSubmit()
	{
		setErrorMsg("no");
		ServiceParam param = buildServiceParam();
		String result;
		try
		{
// SHK
			agentHierarchyChangeTrx.setProcessDate(processDate);
			if (this.getCvBatchCode()) {
				agentHierarchyChangeTrx.setBatchCode("CV");
			} else {
				agentHierarchyChangeTrx.setBatchCode("  ");
			}
// SHK
			if(getRequestedFrom().equalsIgnoreCase("History"))
			{
				if(getReverseEvent())
				{
					agentHierarchyChangeTrx.setActionInd("A");
					agentHierarchyChangeTrx.setReversalCode("R");
					getPolicyHierarchyReplacementService().update(param,agentHierarchyChangeTrx );
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal_Processed"));
				}
				else
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal_Not_Processed"));
				
				return "POLHISTORY";
			}
			else
			{
				result = validate();
				if(result.equalsIgnoreCase("success"))
				{
					preSubmitHook();
					try
					{
						if(getRequestedFrom().equalsIgnoreCase("DataCollect"))
						{					
							getPolicyHierarchyReplacementService().update(param,agentHierarchyChangeTrx);
							
							/*ITSR- 33937; AR 160694 changes start*/
							RtrxModel rtrxModel = (RtrxModel)getBean("rtrxModel");
							rtrxModel.setCompanyCd(agentHierarchyChangeTrx.getCompanyCode());
							rtrxModel.setPolicyNum(DAOUtils.getJustifiedString(agentHierarchyChangeTrx.getPolicyNumber(), 15));
							rtrxModel.setAgentId(DAOUtils.getJustifiedString(agentHierarchyChangeTrx.getAgentId().trim(), 10));
							rtrxModel.setAgentProfile(agentHierarchyChangeTrx.getAgentProfile());
							rtrxModel.setTrxCd(agentHierarchyChangeTrx.getTrxCode());
							rtrxModel.setEffDtR(agentHierarchyChangeTrx.getOrigEffectiveDate());
							if (agentHierarchyChangeTrx.getOrigEffectiveDate() == null) {
								Calendar nullDate = Calendar.getInstance();
								nullDate.set(Calendar.YEAR, 1);
								nullDate.set(Calendar.MONTH, 0);
								nullDate.set(Calendar.DAY_OF_MONTH, 1);
								rtrxModel.setEffDtR(nullDate.getTime());
							}
							rtrxModel.setDtProcessed(agentHierarchyChangeTrx.getDateProcessed().intValue());
							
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
							rtrxModel.setErrArea(agentHierarchyChangeTrx.getAgentHierarchyChangeTrxErrorCode().get(0).getErrorCode());
							rtrxModel.setTrxAmt(agentHierarchyChangeTrx.getTrxAmount());
							rtrxModel.setCovSeqNo(agentHierarchyChangeTrx.getCoverageSequenceNo());
							rtrxModel.setGroupProcessInd(agentHierarchyChangeTrx.getGroupProcessIndicator());
							
							String userName = "UNKNOWN";
					        try {
					            userName = getUserContext().getUserId().toUpperCase();
					        }
					        catch (Exception e) {
					            e.printStackTrace();
					        }
					        agentHierarchyChangeTrx.setOriginatorCode(userName);
							rtrxModel.setOriginatorCd(userName);
							rtrxModel.setOnlineDelRevInd(agentHierarchyChangeTrx.getActionInd());
							
							log.info("rtrxModel.getCompanyCd()::"+rtrxModel.getCompanyCd());
							log.info("rtrxModel.getPolicyNum()::"+rtrxModel.getPolicyNum());
							log.info("rtrxModel.getAgentId()::"+rtrxModel.getAgentId());
							log.info("rtrxModel.getAgentProfile()::"+rtrxModel.getAgentProfile());
							log.info("rtrxModel.getTrxCd()::"+rtrxModel.getTrxCd());
							log.info("rtrxModel.getEffDtR()::"+rtrxModel.getEffDtR());
							log.info("rtrxModel.getDtProcessed()::"+rtrxModel.getDtProcessed());
							log.info("rtrxModel.getTimeProcessed()::"+rtrxModel.getTimeProcessed());
							log.info("rtrxModel.getGroupProcessInd()::"+rtrxModel.getGroupProcessInd());
							log.info("rtrxModel.getOriginatorCd()::"+rtrxModel.getOriginatorCd());
							log.info("paymentTransaction.getActionInd()::"+agentHierarchyChangeTrx.getActionInd());
							log.info("rtrxModel.getTrxAmt()::"+rtrxModel.getTrxAmt());
							log.info("rtrxModel.getCovSeqNo()::"+rtrxModel.getCovSeqNo());
							log.info("rtrxModel.getErrArea()::"+rtrxModel.getErrArea());
							
							getPolicyHierarchyReplacementService().updateTrxFromRtrx(rtrxModel, getUserContext());
							
							log.info("Originator_CD Value in DB updated PolicyDepositsCustomBackingBean - processUpdate : "+ userName);
							/*ITSR- 33937; AR 160694 changes end*/
							return "PendingEvents";
						}
						else if(operation.equalsIgnoreCase("ADD"))
						{
							getPolicyHierarchyReplacementService().add(param,agentHierarchyChangeTrx);
						}
						setAgentId("");
						setAgentProfile("");
						setCommissionRateOr(0.0);
						setTableEntryOr("");
						// transaction processed successfully
						setSuccessful(true);
						setFieldChangeInd(false);
			
						FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
					
					}catch (BusinessException e){
						e.printStackTrace();
						FacesUtils.addErrorMessages(e);
					}			
					catch (Exception e)
					{
						e.printStackTrace();
						String message = "Error ocurred while processing: " + e.getMessage();
						FacesUtils.addInfoMessage(message);
					}
				}
			}
		}catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			saveMessages();
			return "failure";
		}
		return "HierarchyReplacement";
	}
	
	public String processDelete()
	{
	// delegate to business service for add processing
	try {
		ServiceParam param = buildServiceParam();
		if(getPendingEventTrxObject() != null)
			agentHierarchyChangeTrx = (AgentHierarchyChangeTrx)getPendingEventTrxObject();
		
		agentHierarchyChangeTrx.setActionInd("D");
		
		getPolicyHierarchyReplacementService().update(param, agentHierarchyChangeTrx);
		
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
	
	return "HierarchyReplacement";
	}
	
	public String processCancel()
	{
		try {
			setAgentId("");
			setAgentProfile("");
			setTableEntryOr("");
			setCommissionRateOr(new Double(0.0));
			setOperation("INQUIRY");
			setPolicyHierarchyRecordsPolicyHierarchySelectedRows("");
			fetchRecords();
		} catch (BusinessException e) {
			e.printStackTrace();
		}
		return "HierarchyReplacement";
	}
	
	public void displayOrigProducersOnChange(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) {
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		fetchProducerHierarchyRecords();
		
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"HierarchyReplacement");
		
		if(event.getNewValue().equals(""))
		{
			setPolicyHierarchyRecordsPolicyHierarchySelectedRows(String.valueOf(event.getOldValue()));
		}

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	private void preSubmitHook()
	{
		try
		{
			agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence().removeAll(agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence());
			if(getRequestedFrom().equalsIgnoreCase("DataCollect"))
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence().removeAll(agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence());
			
			agentHierarchyChangeTrx.setEffectiveDate(this.getEffDate());
			long counter = policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().size();
			
			for(int i=0;i<policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().size();i++)
			{
				AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence trxChangeInfo = (AgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence)getBean("agentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence");
			
				trxChangeInfo.setCngTrnAgentId(DAOUtils.getJustifiedString(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getAgentId(),10));
				trxChangeInfo.setCngTrnAgentProfile(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getAgentProfile());
				trxChangeInfo.setCngTrnCommRateOvride(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getCommissionRateOr());
				trxChangeInfo.setCngTrnContractType(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getContractTypeCode());
				trxChangeInfo.setCngTrnHierarchyLevel(Long.valueOf(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getHierarchyLevel()));
				trxChangeInfo.setCngTrnLicenseStatus("A");
				trxChangeInfo.setCngTrnOverrideIndicator(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getOverrideIndicator());
				trxChangeInfo.setCngTrnTableEntryOverride(policyHierarchyRecords.getPolicyHierarchyRecordsPolicyHierarchy().get(i).getTableEntryOr());
			
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().getAgentHierarchyChangeTrxTransactionInformationCngTrnAgentOccurence().add(trxChangeInfo);
			}
			
			if(operation.equalsIgnoreCase("ADD") && !getRequestedFrom().equalsIgnoreCase("DataCollect"))
			{			
				agentHierarchyChangeTrx.setTrxCode("CHR");
				agentHierarchyChangeTrx.setReversalCode("");
				agentHierarchyChangeTrx.setActionInd("A");
				agentHierarchyChangeTrx.setCompanyCode(pol.getCompanyCode());
				agentHierarchyChangeTrx.setPolicyNumber(DAOUtils.getJustifiedString(pol.getPolicyNumber().trim(), 15));
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setPolicyNumber(DAOUtils.getJustifiedString(pol.getPolicyNumber().trim(), 15));
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setProducerGroupCode(this.getProducerGp());
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setLevel1AgentId(DAOUtils.getJustifiedString(policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentId().trim(), 10));
				
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setRecoupmentOccurredInd("");
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setCompanyCode(pol.getCompanyCode());
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setLevel1AgentProfile(policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentProfile());
				agentHierarchyChangeTrx.getAgentHierarchyChangeTrxTransactionInformation().setPplusCngTranOccCtr(counter);
			}
			if(getRequestedFrom().equalsIgnoreCase("DataCollect"))
			{
				agentHierarchyChangeTrx.setActionInd("R");
// SHK 11/4/2011 121786
				agentHierarchyChangeTrx.setRecordType("D");
// SHK 11/4/2011 121786
			}
			
		}catch (BusinessException e){
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
		}			
		catch (Exception e)
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		
	}
	
	private String validate()
	{
		if(this.getEffDate()==null)
		{
			FacesUtils.addErrorMessage("EffDate",errorUtil.getMessage("no_eff_dte"));
			return "failure";
		}
		return "success";
	}
	
	private String retrievePrdGrpCodeFrmTransactInfo(List<DtrxModel> dtrxModels) {
		String prdGrpCd="";
		if(null!=dtrxModels && dtrxModels.size()>0){
			String tmpString= dtrxModels.get(0).getTransactInfo();
			prdGrpCd=tmpString.substring(18, 20);
		}
		return prdGrpCd;
	}

}
	
	
	