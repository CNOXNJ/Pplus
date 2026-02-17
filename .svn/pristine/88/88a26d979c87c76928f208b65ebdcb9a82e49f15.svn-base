package com.csc.fsg.life.webapp.pplus.policy;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecords;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroups;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroupsProducerRecord;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransaction;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransactionNewProducerCtr;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransactionOldProducerCtr;
import com.csc.fsg.life.pplus.producer.bo.AgentName;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;


public class PolicyProducerChangeCustomBackingBean extends PolicyProducerChangeBackingBean
{
	private static final Logger log = Logger.getLogger(PolicyProducerChangeCustomBackingBean.class.getName());
	//Inquiry 
	PPlusUserContext context; 
	PolicyCommission polComm;
	private ProducerGroupRecords producerGroupRecords;
	List<ProducerGroupRecordsProducerGroupsProducerRecord> pGRPG = new ArrayList<ProducerGroupRecordsProducerGroupsProducerRecord>();
	List<ProducerGroupRecordsProducerGroupsProducerRecord> localRecordsHistoryList;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public PolicyProducerChangeCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyProducerChangeCustom");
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
		if(isInitialized())
			return ;
		
		super.init();
	
		context = (PPlusUserContext)getUserContext();
		polComm = context.getCurrentPolicy();
		producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups)getBean("producerGroupRecordsProducerGroups");
		producerGroupRecordsProducerGroups.init(getUserContext());
		producerGroupRecords = (ProducerGroupRecords)getBean("producerGroupRecords");
		producerGroupRecords.init(getUserContext());
		setRequestedFromHistory(false);
// SHK
		if (this.getProducerGp() == null)
// SHK
		this.setProducerGp("01"); // hard Coding needs to be removed.
		
		
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() != null || getHistoryTrxObject() != null)
		{
			operation = "DELETE/UPDATE" ;
			
			if(getErrorEventTrxObject() != null)
// SHK 08/13/2013 138891
			{
// SHK 08/13/2013 138891
				writingAgentChangeTransaction = (WritingAgentChangeTransaction) getErrorEventTrxObject();
// SHK 08/13/2013 138891
				this.setProducerGp(writingAgentChangeTransaction.getProducerGroupCode());
			}
// SHK 08/13/2013 138891
			else if(getPendingEventTrxObject() != null)
// SHK
			{
// SHK
				writingAgentChangeTransaction = (WritingAgentChangeTransaction)getPendingEventTrxObject();
// SHK
				writingAgentChangeTransaction.setRecordType("D");
				this.setProducerGp(writingAgentChangeTransaction.getProducerGroupCode());
			}
// SHK
			else
			{
				writingAgentChangeTransaction = (WritingAgentChangeTransaction)getHistoryTrxObject();
				setRequestedFromHistory(true);
// SHK
				this.setProducerGp(writingAgentChangeTransaction.getProducerGroupCode());
// SHK
			}
			//setRequestedFromHistory(true);
			setRole(writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr().get(0).getOldAgentRoleCode());
			resetFields();
			populateDetailFields();
		}
		else
		{
			operation = "ADD" ;
			
			writingAgentChangeTransaction = (WritingAgentChangeTransaction)getBean("writingAgentChangeTransaction");
			writingAgentChangeTransaction.init(getUserContext());
			writingAgentChangeTransaction.setOrigEffectiveDate(new Date(System.currentTimeMillis()));
			writingAgentChangeTransaction.setOriginatorCode(context.getUserId());
			fetchProducerGroups();
		}
// SHK
		this.setProcessDate(writingAgentChangeTransaction.getProcessDate());
		if (writingAgentChangeTransaction.getBatchCode().equals("CV")) {
			this.setCvBatchCode(true);
		} else {
			this.setCvBatchCode(false);
		}
// SHK
	}
	
	private String fetchProducerGroups() throws BusinessException
	{
		ServiceParam param = buildServiceParam();
		ProducerGroupRecordsProducerGroupsProducerRecord selectedGroupRecord = policyProducerBackingBean.getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject();
		try
		{
			AgentName agentName = (AgentName)getBean("agentName");;
			String agentId ;
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(polComm.getCompanyCode());
			inquiryRequest.setMasterId(DAOUtils.getJustifiedString(polComm.getPolicyNumber().trim(), 15));
			inquiryRequest.setProducerGrp(selectedGroupRecord.getProdRecProdGroupCode());
// SHK
			this.setProducerGp(selectedGroupRecord.getProdRecProdGroupCode());
// SHK
			producerGroupRecords = (ProducerGroupRecords)getPolicyProducerChangeService().inquireProducerGroup(param, inquiryRequest);
			producerGroupRecordsProducerGroups = producerGroupRecords.getProducerGroupRecordsProducerGroups().get(0);
			setRole(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(0).getProdRecAgentRoleCode());
			// setting the agent name
			int countOld = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().size();
			
			if(producerGroupRecordsProducerGroups == null)
			{
				producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups)getBean("producerGroupRecordsProducerGroups");
			}
			else
				for (int i=0; i<countOld; i++)
				{
					agentId = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecAgentId();
					agentName = fetchAgentName(agentId);
					producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).setProdRecAgentName(agentName.getFirstName()+" "+agentName.getLastName());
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
	
	private AgentName fetchAgentName(String agentId) throws CopyObjectException
	{			
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		AgentName agentNameObject = (AgentName)getBean("agentName");
		try
		{			
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));
			inquiryRequest.setCompanyCode(polComm.getCompanyCode());
			agentNameObject = (AgentName)getPolicyProducerChangeService().inquireAgentName(param, inquiryRequest);
		
		}catch (BusinessException e){
			FacesUtils.addErrorMessages(e);
		}			
		catch (Exception e)
		{
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
		return agentNameObject ;
	}
	
	public void producerGroupRecordsProducerGroupsProducerRecordSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException,
			BusinessException 
	{
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			 event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			 event.queue();
			 return;
		} 
		
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) 
		{
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		resetFields();		
		localRecordsHistoryList = null;
		populateDetailFields();
		setFieldChangeInd(false);
		//this.setDisplayOrigProducers_Pending(false);
		
		FacesContext.getCurrentInstance().getApplication()
				.getNavigationHandler().handleNavigation(
						FacesContext.getCurrentInstance(), null,
						"ProducerChange");

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	
	private void populateDetailFields()
	{
		try
		{
			Class delegateClass = Class.forName("com.csc.fsg.life.webapp.pplus.policy.PolicyProducerChangeCustomBackingBean");
			List<ProducerGroupRecordsProducerGroupsProducerRecord> writingAgentRecords = new ArrayList<ProducerGroupRecordsProducerGroupsProducerRecord>();
			List writingAgentPERecords = new ArrayList();
			AgentName agentName = (AgentName)getBean("agentName");
			int count = 0;
			
			if(operation.equalsIgnoreCase("ADD"))
			{
				//When comes 1st time
				if(getDisplayOrigProducers_Pending() == false && localRecordsHistoryList == null){					
					if(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject()!=null){						
							
						    setRole(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentRoleCode());											
						    setProdRecAgentId1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentId());
							setProdRecAgentProfile1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentProfile());
							setProdRecAgentName1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentName());
							setProdRecCommSplit1st1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecCommSplit1st());
							setProdRecCommSplitRen1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecCommSplitRen());
							setProdRecProdSplit1st1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecProdSplit1st());
							setProdRecProdSplitRen1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecProdSplitRen());
							if (getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecHierarchyOrInd().equalsIgnoreCase("Y"))
								setReplaceHierarchy1(true);
							else								
								setReplaceHierarchy1(false);
// SHK
							for (int i = 0; i < producerGroupRecordsProducerGroupsProducerRecordTableModel.size(); i++) {
								ProducerGroupRecordsProducerGroupsProducerRecord record = (ProducerGroupRecordsProducerGroupsProducerRecord) producerGroupRecordsProducerGroupsProducerRecordTableModel.get(i);
								record.setProdRecHierarchyOrInd("Y");
								writingAgentRecords.add(record);
								count++;
							}
// SHK
					}							
				}				
				//when comes from checkbox click event
				else if(getDisplayOrigProducers_Pending() == true){
					
					if(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject()!=null){						
						
					    setRole(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentRoleCode());											
					    setProdRecAgentId1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentId());
						setProdRecAgentProfile1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentProfile());
						setProdRecAgentName1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentName());
						setProdRecCommSplit1st1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecCommSplit1st());
						setProdRecCommSplitRen1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecCommSplitRen());
						setProdRecProdSplit1st1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecProdSplit1st());
						setProdRecProdSplitRen1(getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecProdSplitRen());
						if (getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecHierarchyOrInd().equalsIgnoreCase("Y"))
							setReplaceHierarchy1(true);
						else								
							setReplaceHierarchy1(false);
					}						
				}				
			}
			else if(operation.equalsIgnoreCase("DELETE/UPDATE"))
			{
				if(this.getDisplayOrigProducers_Pending() == true)
					writingAgentPERecords = writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr();
				else
					writingAgentPERecords = writingAgentChangeTransaction.getWritingAgentChangeTransactionNewProducerCtr();
				
				count = writingAgentPERecords.size();
			}
			
			for(int i=0;i<count;i++)
			{
				String setAgentId = "setProdRecAgentId"+(i+1);
				String setAgentProfile = "setProdRecAgentProfile"+(i+1);
				String setAgentName = "setProdRecAgentName"+(i+1);
				String setCommSplit1st = "setProdRecCommSplit1st"+(i+1);
				String setCommSplitRen = "setProdRecCommSplitRen"+(i+1);
				String setProdSplit1st = "setProdRecProdSplit1st"+(i+1);
				String setProdSplitRen = "setProdRecProdSplitRen"+(i+1);
				String setReplaceHierarchy = "setReplaceHierarchy"+(i+1);
				
				// getting instances of the methods which we sequentially need to invoke.
				Method method1 = delegateClass.getMethod(setAgentId,new Class [] {String.class});
				Method method2 = delegateClass.getMethod(setAgentProfile,new Class [] {String.class});
				Method method3 = delegateClass.getMethod(setAgentName,new Class [] {String.class});
				Method method4 = delegateClass.getMethod(setCommSplit1st,new Class [] {Double.class});
				Method method5 = delegateClass.getMethod(setCommSplitRen,new Class [] {Double.class});
				Method method6 = delegateClass.getMethod(setProdSplit1st,new Class [] {Double.class});
				Method method7 = delegateClass.getMethod(setProdSplitRen,new Class [] {Double.class});
				Method method8 = delegateClass.getMethod(setReplaceHierarchy,new Class [] {Boolean.TYPE});
// SHK
				if (operation.equalsIgnoreCase("ADD")) {
					ProducerGroupRecordsProducerGroupsProducerRecord agent = writingAgentRecords.get(i);

					if (getProdRecCommSplit1st_Total() != null) {
						setProdRecCommSplit1st_Total(new Double(getProdRecCommSplit1st_Total().doubleValue() + agent.getProdRecCommSplit1st().doubleValue()));
					} else {
						setProdRecCommSplit1st_Total(agent.getProdRecCommSplit1st());
					}
					if (getProdRecCommSplitRen_Total() != null) {
						setProdRecCommSplitRen_Total(new Double(getProdRecCommSplitRen_Total().doubleValue() + agent.getProdRecCommSplitRen().doubleValue()));
					} else {
						setProdRecCommSplitRen_Total(agent.getProdRecCommSplitRen());
					}
					if (getProdRecProdSplit1st_Total() != null) {
						setProdRecProdSplit1st_Total(new Double(getProdRecProdSplit1st_Total().doubleValue() + agent.getProdRecProdSplit1st().doubleValue()));
					} else {
						setProdRecProdSplit1st_Total(agent.getProdRecProdSplit1st());
					}
					if (getProdRecProdSplitRen_Total() != null) {
						setProdRecProdSplitRen_Total(new Double(getProdRecProdSplitRen_Total().doubleValue() + agent.getProdRecProdSplitRen().doubleValue()));
					} else {
						setProdRecProdSplitRen_Total(agent.getProdRecProdSplitRen());
					}
				} else if (operation.equalsIgnoreCase("DELETE/UPDATE")) {
					if (this.getDisplayOrigProducers_Pending()) {
						WritingAgentChangeTransactionOldProducerCtr agent = (WritingAgentChangeTransactionOldProducerCtr) writingAgentPERecords.get(i);

						if (getProdRecCommSplit1st_Total() != null) {
							setProdRecCommSplit1st_Total(new Double(getProdRecCommSplit1st_Total().doubleValue() + agent.getOldAgent1stComm().doubleValue()));
						} else {
							setProdRecCommSplit1st_Total(agent.getOldAgent1stComm());
						}
						if (getProdRecCommSplitRen_Total() != null) {
							setProdRecCommSplitRen_Total(new Double(getProdRecCommSplitRen_Total().doubleValue() + agent.getOldAgentRnlComm().doubleValue()));
						} else {
							setProdRecCommSplitRen_Total(agent.getOldAgentRnlComm());
						}
						if (getProdRecProdSplit1st_Total() != null) {
							setProdRecProdSplit1st_Total(new Double(getProdRecProdSplit1st_Total().doubleValue() + agent.getOldAgent1stProd().doubleValue()));
						} else {
							setProdRecProdSplit1st_Total(agent.getOldAgent1stProd());
						}
						if (getProdRecProdSplitRen_Total() != null) {
							setProdRecProdSplitRen_Total(new Double(getProdRecProdSplitRen_Total().doubleValue() + agent.getOldAgentRnlProd().doubleValue()));
						} else {
							setProdRecProdSplitRen_Total(agent.getOldAgentRnlProd());
						}
					} else {
						WritingAgentChangeTransactionNewProducerCtr agent = (WritingAgentChangeTransactionNewProducerCtr) writingAgentPERecords.get(i);
	
						if (getProdRecCommSplit1st_Total() != null) {
							setProdRecCommSplit1st_Total(new Double(getProdRecCommSplit1st_Total().doubleValue() + agent.getNewAgent1stComm().doubleValue()));
						} else {
							setProdRecCommSplit1st_Total(agent.getNewAgent1stComm());
						}
						if (getProdRecCommSplitRen_Total() != null) {
							setProdRecCommSplitRen_Total(new Double(getProdRecCommSplitRen_Total().doubleValue() + agent.getNewAgentRnlComm().doubleValue()));
						} else {
							setProdRecCommSplitRen_Total(agent.getNewAgentRnlComm());
						}
						if (getProdRecProdSplit1st_Total() != null) {
							setProdRecProdSplit1st_Total(new Double(getProdRecProdSplit1st_Total().doubleValue() + agent.getNewAgent1stProd().doubleValue()));
						} else {
							setProdRecProdSplit1st_Total(agent.getNewAgent1stProd());
						}
						if (getProdRecProdSplitRen_Total() != null) {
							setProdRecProdSplitRen_Total(new Double(getProdRecProdSplitRen_Total().doubleValue() + agent.getNewAgentRnlProd().doubleValue()));
						} else {
							setProdRecProdSplitRen_Total(agent.getNewAgentRnlProd());
						}
					}
				}
// SHK
				if(operation.equalsIgnoreCase("ADD"))
				{
					method1.invoke(this, (String)writingAgentRecords.get(i).getProdRecAgentId());
					method2.invoke(this, (String)writingAgentRecords.get(i).getProdRecAgentProfile());
					method3.invoke(this, (String)writingAgentRecords.get(i).getProdRecAgentName());
					method4.invoke(this, writingAgentRecords.get(i).getProdRecCommSplit1st());
					method5.invoke(this, writingAgentRecords.get(i).getProdRecCommSplitRen());
					method6.invoke(this, writingAgentRecords.get(i).getProdRecProdSplit1st());
					method7.invoke(this, writingAgentRecords.get(i).getProdRecProdSplitRen());
														
					if(writingAgentRecords.get(i).getProdRecHierarchyOrInd().equalsIgnoreCase("Y"))
						method8.invoke(this, true);
					else
						method8.invoke(this, false);
				}	
				else if(operation.equalsIgnoreCase("DELETE/UPDATE"))
				{
					if(this.getDisplayOrigProducers_Pending() == true)
					{
						WritingAgentChangeTransactionOldProducerCtr oldProducers =(WritingAgentChangeTransactionOldProducerCtr)writingAgentPERecords.get(i);
						method1.invoke(this, (String)oldProducers.getOldAgentId());
						method2.invoke(this, (String)oldProducers.getOldAgentProfile());
						// fetching the Agent Name
						agentName = fetchAgentName(oldProducers.getOldAgentId());
						method3.invoke(this, agentName.getLastName());
						
						method4.invoke(this, oldProducers.getOldAgent1stComm());
						method5.invoke(this, oldProducers.getOldAgentRnlComm());
						method6.invoke(this, oldProducers.getOldAgent1stProd());
						method7.invoke(this, oldProducers.getOldAgentRnlProd());
						method8.invoke(this, false);
						
					}
					else
					{
						WritingAgentChangeTransactionNewProducerCtr newProducers =(WritingAgentChangeTransactionNewProducerCtr)writingAgentPERecords.get(i);
						method1.invoke(this, (String)newProducers.getNewAgentId());
						method2.invoke(this, (String)newProducers.getNewAgentProfile());
						// fetching the Agent Name
						agentName = fetchAgentName(newProducers.getNewAgentId());
						method3.invoke(this, agentName.getLastName());
						
						method4.invoke(this, newProducers.getNewAgent1stComm());
						method5.invoke(this, newProducers.getNewAgentRnlComm());
						method6.invoke(this, newProducers.getNewAgent1stProd());
						method7.invoke(this, newProducers.getNewAgentRnlProd());
						if(newProducers.getHierarchyIndicator().equalsIgnoreCase("Y"))
							method8.invoke(this, true);
						else
							method8.invoke(this, false);
					}
				}
			}	
		}catch (Exception e)
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
	}
	
	private void preSubmitHook()
	{
		try
		{
			if(operation.equalsIgnoreCase("ADD"))
			{
				writingAgentChangeTransaction.setCompanyCode(polComm.getCompanyCode());
				writingAgentChangeTransaction.setPolicyNumber(DAOUtils.getJustifiedString(polComm.getPolicyNumber().trim(), 15));
				writingAgentChangeTransaction.setTrxCode("CPW");
				writingAgentChangeTransaction.setActionInd("A");
// SHK
				writingAgentChangeTransaction.setProducerGroupCode(this.getProducerGp());
// SHK
				writingAgentChangeTransaction.setSpecialCaseIndicator("");
				
				// old writing agents are set only during an Add process
				setOldWritingAgentsToTrx();
			}
			else if(operation.equalsIgnoreCase("DELETE/UPDATE")){
				writingAgentChangeTransaction.setActionInd("R");
			}
			
			// new writing Agents are set during Add as well as Delete/Update process.
			setNewWritingAgentsToTrx();
			
		}catch (Exception e)
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
	}
	
	private void setOldWritingAgentsToTrx()throws BusinessObjectException
	{
		int countOld = producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().size();
		writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr().clear();
		for( int i=0;i<countOld;i++)
		{			
			WritingAgentChangeTransactionOldProducerCtr oldProd = (WritingAgentChangeTransactionOldProducerCtr)getBean("writingAgentChangeTransactionOldProducerCtr");	
			oldProd.setOldAgent1stComm(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecCommSplit1st());
			oldProd.setOldAgent1stProd(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecProdSplit1st());
			oldProd.setOldAgentId(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecAgentId());
			oldProd.setOldAgentProfile(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecAgentProfile());
			oldProd.setOldAgentRnlComm(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecCommSplitRen());
			oldProd.setOldAgentRnlProd(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecProdSplitRen());
			oldProd.setOldAgentRoleCode(producerGroupRecordsProducerGroups.getProducerGroupRecordsProducerGroupsProducerRecord().get(i).getProdRecAgentRoleCode());
			writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr().add(oldProd);
		}
		
		writingAgentChangeTransaction.setPplusOldAgentCtr((long)countOld);
	}
	
	private void setNewWritingAgentsToTrx()throws ClassNotFoundException, BusinessObjectException, NoSuchMethodException, IllegalAccessException, InvocationTargetException
	{
		int countNew = 0;
		Class delegateClass = Class.forName("com.csc.fsg.life.webapp.pplus.policy.PolicyProducerChangeCustomBackingBean");
		writingAgentChangeTransaction.getWritingAgentChangeTransactionNewProducerCtr().clear();
		
		for( int i=0;i<10;i++)
		{
			String getAgentId = "getProdRecAgentId"+(i+1);
			String getAgentProfile = "getProdRecAgentProfile"+(i+1);
			String getCommSplit1st = "getProdRecCommSplit1st"+(i+1);
			String getCommSplitRen = "getProdRecCommSplitRen"+(i+1);
			String getProdSplit1st = "getProdRecProdSplit1st"+(i+1);
			String getProdSplitRen = "getProdRecProdSplitRen"+(i+1);
			String getReplaceHierarchy = "getReplaceHierarchy"+(i+1);
		
			Method method11 = delegateClass.getMethod(getAgentId,new Class[] {});
			Method method22 = delegateClass.getMethod(getAgentProfile,new Class[] {});
			Method method44 = delegateClass.getMethod(getCommSplit1st,new Class[] {});
			Method method55 = delegateClass.getMethod(getCommSplitRen,new Class[] {});
			Method method66 = delegateClass.getMethod(getProdSplit1st,new Class[] {});
			Method method77 = delegateClass.getMethod(getProdSplitRen,new Class[] {});
			Method method88 = delegateClass.getMethod(getReplaceHierarchy,new Class[] {});
		
			String	agentId = (String)method11.invoke(this, new Object[] {});
			String	agentProfile = (String)method22.invoke(this, new Object[] {});
			Double	commSplit1st =  (Double)method44.invoke(this, new Object[] {});
			Double	commSplitRen = (Double)method55.invoke(this, new Object[] {});
			Double	prodSplit1st = (Double)method66.invoke(this, new Object[] {});
			Double	prodSplitRen = (Double)method77.invoke(this, new Object[] {});
			boolean	replaceHierarchy = (Boolean)method88.invoke(this, new Object[] {});
			String Hierarchy;
			if(replaceHierarchy == false)
				Hierarchy = "N";
			else
				Hierarchy = "Y";
// SHK
			Hierarchy = "Y";
// SHK
			WritingAgentChangeTransactionNewProducerCtr newProd = (WritingAgentChangeTransactionNewProducerCtr)getBean("writingAgentChangeTransactionNewProducerCtr");
			newProd.setHierarchyIndicator(Hierarchy);
			newProd.setNewAgent1stComm(Double.valueOf(commSplit1st));
			newProd.setNewAgent1stProd(Double.valueOf(prodSplit1st));
			newProd.setNewAgentId(agentId);
			newProd.setNewAgentProfile(agentProfile);
			newProd.setNewAgentRnlComm(Double.valueOf(commSplitRen));
			newProd.setNewAgentRnlProd(Double.valueOf(prodSplitRen));
			if(writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr().get(0).getOldAgentRoleCode()!=null || writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr().get(0).getOldAgentRoleCode().trim().equalsIgnoreCase(""))
				newProd.setNewAgentRoleCode(writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr().get(0).getOldAgentRoleCode());
			else
				newProd.setNewAgentRoleCode("");
		
			if(newProd.getNewAgent1stComm() == 0.0 && newProd.getNewAgent1stProd() == 0.0 && newProd.getNewAgentRnlComm() == 0.0 && newProd.getNewAgentRnlProd() == 0.0)
			continue;
		
			writingAgentChangeTransaction.getWritingAgentChangeTransactionNewProducerCtr().add(newProd);
			++countNew;
		}
	
		writingAgentChangeTransaction.setPplusNewAgentCtr((long)countNew);	
	}
	
	public String processSubmit()
	{
		String result;	
		try
		{
// SHK
			writingAgentChangeTransaction.setProcessDate(processDate);
			if (this.getCvBatchCode()) {
				writingAgentChangeTransaction.setBatchCode("CV");
			} else {
				writingAgentChangeTransaction.setBatchCode("  ");
			}
// SHK
			ServiceParam param = buildServiceParam();
			
			if(getRequestedFromHistory())
			{
				if(getReverseEvent())
				{
					writingAgentChangeTransaction.setActionInd("A");
					writingAgentChangeTransaction.setReversalCode("R");
					getPolicyProducerChangeService().update(param,writingAgentChangeTransaction );
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal_Processed"));
				}
				else
					FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal_Not_Processed"));
				
				return "POLHISTORY";
			}
			else
			{
				preSubmitHook();
				result = validate();
				if(result.equalsIgnoreCase("success"))
				{	
					// delegate to business service for add processing
					try
					{	 			 			
						if(operation.equalsIgnoreCase("DELETE/UPDATE"))
			 			{
							getPolicyProducerChangeService().update(param,writingAgentChangeTransaction );
							
							/*ITSR- 33937; AR 160694 changes start*/
							String userName = "UNKNOWN";
					        try {
					            userName = getUserContext().getUserId().toUpperCase();
					            log.info("User Name in PolicyProducerChangeCustomBackingBean - preSubmitHook(): "+ userName);
					        }
					        catch (Exception e) {
					            e.printStackTrace();
					        }
					        writingAgentChangeTransaction.setOriginatorCode(userName);
							
							 RtrxModel rtrxModel = (RtrxModel)getBean("rtrxModel");
								rtrxModel.setCompanyCd(writingAgentChangeTransaction.getCompanyCode());
								rtrxModel.setPolicyNum(DAOUtils.getJustifiedString(writingAgentChangeTransaction.getPolicyNumber(), 15));
								rtrxModel.setAgentId(DAOUtils.getJustifiedString(writingAgentChangeTransaction.getAgentId().trim(), 10));
								rtrxModel.setAgentProfile(writingAgentChangeTransaction.getAgentProfile());
								rtrxModel.setTrxCd(writingAgentChangeTransaction.getTrxCode());
								rtrxModel.setEffDtR(writingAgentChangeTransaction.getOrigEffectiveDate());
								if (writingAgentChangeTransaction.getOrigEffectiveDate() == null) {
									Calendar nullDate = Calendar.getInstance();
									nullDate.set(Calendar.YEAR, 1);
									nullDate.set(Calendar.MONTH, 0);
									nullDate.set(Calendar.DAY_OF_MONTH, 1);
									rtrxModel.setEffDtR(nullDate.getTime());
								}
								rtrxModel.setDtProcessed(writingAgentChangeTransaction.getDateProcessed().intValue());
								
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
								rtrxModel.setErrArea(writingAgentChangeTransaction.getWritingAgentChangeTransactionErrorCode().get(0).getErrorCode());
								rtrxModel.setCovSeqNo(writingAgentChangeTransaction.getCoverageSequenceNo());
								rtrxModel.setTrxAmt(writingAgentChangeTransaction.getTrxAmount());
								rtrxModel.setGroupProcessInd(writingAgentChangeTransaction.getGroupProcessIndicator());
								rtrxModel.setOriginatorCd(userName);
								rtrxModel.setOnlineDelRevInd(writingAgentChangeTransaction.getActionInd());
								
								getPolicyProducerChangeService().updateTrxFromRtrx(rtrxModel, getUserContext());
								
								log.info("Originator_CD Value in DB updated PolicyProducerChangeCustomBackingBean - updateCoverageAdd : "+ userName);
							/*ITSR- 33937; AR 160694 changes end*/
			 			}
			 			else if(operation.equalsIgnoreCase("ADD"))
			 				getPolicyProducerChangeService().add(param,writingAgentChangeTransaction );
						
						//FacesUtils.resetManagedBean("PolicyProducerChangeBackingBean");
						operation ="";	
						resetFields();
						setProducerGroupRecordsProducerGroupsProducerRecordSelectedRows("");
						this.setDisplayOrigProducers_Pending(false);
						setInitialized(false);
						// transaction processed successfully
						setSuccessful(true);
						setFieldChangeInd(false);

						FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			 		} 
					catch (BusinessException e)
			 		{
			 			FacesUtils.addErrorMessages(e);
			 			e.printStackTrace();
			 			saveMessages();
			 			return "failure";
			 		} 
		 			catch (Exception e)
		 			{
		 				e.printStackTrace();
		 				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
		 				saveMessages();
		 				return "failure";
		 			}
				}
			}
		} catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			saveMessages();
			return "failure";
		}
		return "success";
	}

	public String processDelete()
	{
		// delegate to business service for add processing
		try {
			ServiceParam param = buildServiceParam();
			if(getPendingEventTrxObject() != null)
				writingAgentChangeTransaction = (WritingAgentChangeTransaction)getPendingEventTrxObject();
			
			writingAgentChangeTransaction.setActionInd("D");
			
			getPolicyProducerChangeService().update(param, writingAgentChangeTransaction);
			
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
		
		return "ProducerChange";
	}
	
	public String processCancel()
	{
			operation ="";	
			resetFields();
			setProducerGroupRecordsProducerGroupsProducerRecordSelectedRows("");
			this.setDisplayOrigProducers_Pending(false);
			setInitialized(false);
			return "ProducerChange";
	}
	
	private String validate() throws BusinessObjectException
	{
		List<WritingAgentChangeTransactionNewProducerCtr> newWritingAgents = writingAgentChangeTransaction.getWritingAgentChangeTransactionNewProducerCtr();
		List<WritingAgentChangeTransactionOldProducerCtr> oldWritingAgents = writingAgentChangeTransaction.getWritingAgentChangeTransactionOldProducerCtr();
		if(writingAgentChangeTransaction.getEffectiveDate().before(polComm.getPolicyEffectiveDate()))
		{		
			FacesErrorUtil.addMessage(errorUtil.getMessage("date_error"));
			return "failure";
		}
		if(this.getProdRecCommSplit1st_Total() != 100.00)
		{
			FacesErrorUtil.addMessage(errorUtil.getMessage("splits_lt_100_error"));
			return "failure";
		}
		if(this.getProdRecCommSplitRen_Total() != 100.00)
		{
			FacesErrorUtil.addMessage(errorUtil.getMessage("splits_lt_100_error"));
			return "failure";
		}
		if(this.getProdRecProdSplit1st_Total() != 100.00)
		{
			FacesErrorUtil.addMessage(errorUtil.getMessage("splits_lt_100_error"));
			return "failure";
		}
		if(this.getProdRecProdSplitRen_Total() != 100.00)
		{
			FacesErrorUtil.addMessage(errorUtil.getMessage("splits_lt_100_error"));
			return "failure";
		}
		
		for (int count1 = 0; count1<newWritingAgents.size(); count1++) {
			WritingAgentChangeTransactionNewProducerCtr newAgent = newWritingAgents.get(count1);
			
			for (int count2 = count1+1; count2<newWritingAgents.size(); count2++) {
				WritingAgentChangeTransactionNewProducerCtr nextNewAgent = newWritingAgents.get(count2);
				if(nextNewAgent.getNewAgentId().equalsIgnoreCase(newAgent.getNewAgentId()) &&
						nextNewAgent.getNewAgentProfile().equalsIgnoreCase(newAgent.getNewAgentProfile()))
				{
					FacesErrorUtil.addMessage(errorUtil.getMessage("duplicate_prod_prof_error"));
					return "failure";
				}
			}
			boolean checkSimilar = false;
			for (Iterator<WritingAgentChangeTransactionOldProducerCtr> iterator2 = oldWritingAgents.iterator(); iterator2.hasNext();) {
				WritingAgentChangeTransactionOldProducerCtr oldAgent = iterator2.next();
				if(oldAgent.getOldAgentId().equalsIgnoreCase(newAgent.getNewAgentId()) && oldAgent.getOldAgentProfile().equalsIgnoreCase(newAgent.getNewAgentProfile())){
					checkSimilar=true;
					break;
				}
			}
			if(!checkSimilar){
				if(newAgent.getHierarchyIndicator().equalsIgnoreCase("N")){
					FacesErrorUtil.addMessage(errorUtil.getMessage("repl_hier_unchecked_error"));
					return "failure";
				}
			}
		} 
		
		for (int noOfAgent = 0; noOfAgent<newWritingAgents.size(); noOfAgent++) {
			WritingAgentChangeTransactionNewProducerCtr newAgent = newWritingAgents.get(noOfAgent);
			
			
			if(newAgent.getNewAgentId().equalsIgnoreCase("") )
			{
				FacesUtils.addErrorMessage("prodRecAgentId"+ (noOfAgent+1),errorUtil.getMessage("no_agt_id"));				
			}
			
			if(	newAgent.getNewAgentProfile().equalsIgnoreCase(""))
			{
				FacesUtils.addErrorMessage("prodRecAgentProfile"+ (noOfAgent+1) ,errorUtil.getMessage("no_agt_prof"));				
			}
			
			if(FacesUtils.hasErrorMessages())
				return "failure";
		}
// SHK
/*		int agentEqual = 0;
		for (int i = 0; i < newWritingAgents.size() ; ++ i)
		{
			WritingAgentChangeTransactionNewProducerCtr newAgent = newWritingAgents.get(i);
			for(int j=0;j<oldWritingAgents.size();j++)
			{
				WritingAgentChangeTransactionOldProducerCtr oldAgent = oldWritingAgents.get(j);
			    if (newAgent.getNewAgentId().equals(oldAgent.getOldAgentId()))
			    {
	  	  		  	if (newAgent.getNewAgentProfile().equals(oldAgent.getOldAgentProfile()))
	  	  		  	{
	  	  		  		if(newAgent.getHierarchyIndicator().equalsIgnoreCase("Y"))
	  	  		  		   agentEqual++;
	  	  		  	}
			   	}
			}
		}
		if (agentEqual >0)
		{
			FacesUtils.addErrorMessage(errorUtil.getMessage("C798"));
			return "failure";
		}

		if (newWritingAgents.size()==oldWritingAgents.size())
		{int linesEqual = 0;
			for (int i = 0; i < newWritingAgents.size() ; ++ i)
			  {
				WritingAgentChangeTransactionNewProducerCtr newAgent = newWritingAgents.get(i);
				WritingAgentChangeTransactionOldProducerCtr oldAgent = oldWritingAgents.get(i);
				    if (newAgent.getNewAgentId().equals(oldAgent.getOldAgentId()))
				    	{
	  	  			  	if (newAgent.getNewAgentProfile().equals(oldAgent.getOldAgentProfile()))
	  	  			  		{
	  	    				if (newAgent.getNewAgent1stComm().equals(oldAgent.getOldAgent1stComm()))
	  	    					{
	  	    					if (newAgent.getNewAgentRnlComm().equals(oldAgent.getOldAgentRnlComm()))
	  	    						{
	  			    				if (newAgent.getNewAgent1stProd().equals(oldAgent.getOldAgent1stProd()))
	  			    					{
			  			    			if (newAgent.getNewAgentRnlProd().equals(oldAgent.getOldAgentRnlProd()))
			  	 			   				{linesEqual++;}
				  	 			   		else
				  	 			   			{i = newWritingAgents.size();}
	  			    					}
	  			    				else
	  			    					{i = newWritingAgents.size();}
	  	    						}
	  	    					else
	  	    						{i = newWritingAgents.size();}
	  	    					}
	  	    				else
	  	    					{i = newWritingAgents.size();}
	  	  			  		}
	  	  			  	else
	  	  			  		{i = newWritingAgents.size();}
				    	}
				    else
				    	{i = newWritingAgents.size();}
	  	 	  }
			  if (linesEqual == newWritingAgents.size()){
				  FacesUtils.addErrorMessage(errorUtil.getMessage("C224"));
				  return "failure";
			  }
		}
*/
// SHK
		return "success";
	}
	
	public void displayOrigProducersOnChange(ValueChangeEvent event) throws ServiceManagerException,
	BusinessException 
	{
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			 event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			 event.queue();
			 return;
		} 
		UIComponent component = event.getComponent();
		if (component instanceof UIInput) 
		{
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}		
		
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() !=null)
		{
			resetFields();
		}
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() !=null || operation.equalsIgnoreCase("ADD")){
			populateDetailFields();
		}
			
		//return "ProducerChange";
		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"ProducerChange");
		
	FacesContext.getCurrentInstance().renderResponse();
}
	
public void resetFields()
{
	try
	{			
		Class delegateClass = Class.forName("com.csc.fsg.life.webapp.pplus.policy.PolicyProducerChangeCustomBackingBean");
		for( int i=0;i<10;i++)
		{
			String setAgentId = "setProdRecAgentId"+(i+1);
			String setAgentProfile = "setProdRecAgentProfile"+(i+1);
			String setAgentName = "setProdRecAgentName"+(i+1);
			String setCommSplit1st = "setProdRecCommSplit1st"+(i+1);
			String setCommSplitRen = "setProdRecCommSplitRen"+(i+1);
			String setProdSplit1st = "setProdRecProdSplit1st"+(i+1);
			String setProdSplitRen = "setProdRecProdSplitRen"+(i+1);
			String setReplaceHierarchy = "setReplaceHierarchy"+(i+1);
		
			Method method11 = delegateClass.getMethod(setAgentId,new Class[] {String.class});
			Method method22 = delegateClass.getMethod(setAgentProfile,new Class[] {String.class});
			Method method33 = delegateClass.getMethod(setAgentName,new Class[] {String.class});
			Method method44 = delegateClass.getMethod(setCommSplit1st,new Class[] {Double.class});
			Method method55 = delegateClass.getMethod(setCommSplitRen,new Class[] {Double.class});
			Method method66 = delegateClass.getMethod(setProdSplit1st,new Class[] {Double.class});
			Method method77 = delegateClass.getMethod(setProdSplitRen,new Class[] {Double.class});
			Method method88 = delegateClass.getMethod(setReplaceHierarchy,new Class[] {Boolean.TYPE});
		
			method11.invoke(this, "");
			method22.invoke(this, "");
			method33.invoke(this, "");
			method44.invoke(this, Double.valueOf(0));
			method55.invoke(this, Double.valueOf(0));
			method66.invoke(this, Double.valueOf(0));
			method77.invoke(this, Double.valueOf(0));
			method88.invoke(this, false);
		}
		}catch (ClassNotFoundException e) {
	 		e.printStackTrace();
	        saveMessages();
	 	} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
	        saveMessages();
		}
	}
	
	@Override
	public boolean isSubmitRendered() {
		return true;
	}	
}
	