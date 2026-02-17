package com.csc.fsg.life.webapp.pplus.policy;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AdvancesRecord;
import com.csc.fsg.life.pplus.arch.bo.AdvancesRecordImpl;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.AdvanceBalanceAdjustmentTrx;
import com.csc.fsg.life.pplus.policy.bo.AdvanceBalanceAdjustmentTrxTransactionInformation;
import com.csc.fsg.life.pplus.policy.bo.PolicyAdvancesInq;
import com.csc.fsg.life.pplus.policy.bo.PolicyAdvancesInqAdvanceArea;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

public class PolicyAdvancesCustomBackingBean extends PolicyAdvancesBackingBean{
	
	private static final Logger log = Logger.getLogger(PolicyAdvancesCustomBackingBean.class.getName());

	PolicyAdvancesInq policyAdvancesInq ;
	Long covSeq;
	String prodGrp;
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public PolicyAdvancesCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyAdvancesCustom");
	}

	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	private Object historyTrxObject;
	
	private PolicyProducerBackingBean policyProducerBackingBean ;
	public PolicyProducerBackingBean getPolicyProducerBackingBean() { return policyProducerBackingBean; }
	public void setPolicyProducerBackingBean(PolicyProducerBackingBean policyProdBackingBean) { policyProducerBackingBean = policyProdBackingBean; }
	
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

		requestedFromHistory = "N" ;
		covSeq = (Long) FacesUtils.getRequestValue("covSeq");
		prodGrp = (String)FacesUtils.getRequestValue("prodGrp");
		
		if(covSeq != null && prodGrp != null){
			setSearchRadio("B");
			setCoverageSequenceNo("0" + covSeq.toString());
			setProducerGrp(prodGrp);
		}
		else
			setSearchRadio("A");

		setPolicyAdvancesRecords();
		
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() != null || getHistoryTrxObject() != null)
		{
			operation = "UPDATE" ;
			adjustAdvanceEvent = true ; 

			if(getErrorEventTrxObject() != null)
				advanceBalanceAdjustmentTrx = (AdvanceBalanceAdjustmentTrx) getErrorEventTrxObject();
			else if(getPendingEventTrxObject() != null)
// SHK
			{
// SHK
				advanceBalanceAdjustmentTrx = (AdvanceBalanceAdjustmentTrx) getPendingEventTrxObject();
// SHK
				advanceBalanceAdjustmentTrx.setRecordType("D");
			}
// SHK
			else
			{
				advanceBalanceAdjustmentTrx = (AdvanceBalanceAdjustmentTrx) getHistoryTrxObject();
				requestedFromHistory = "Y" ;
			}
				
			
			setAdvancesRecordsDetailFields("Pending/Error_Event_Selected");
			
			// manually set the TrxDebitCredit
			if(getAdvanceBalanceAdjustmentTrx().getAdvanceBalanceAdjustmentTrxTransactionInformation().getTrxDebitCredit() != null)
			{
				if(getAdvanceBalanceAdjustmentTrx().getAdvanceBalanceAdjustmentTrxTransactionInformation().getTrxDebitCredit().trim().equals(""))
					setTrxDebitCredit("N");
				else
					setTrxDebitCredit(getAdvanceBalanceAdjustmentTrx().getAdvanceBalanceAdjustmentTrxTransactionInformation().getTrxDebitCredit());
			}
			
		}
		else
		{
			if(getPolicyProducerBackingBean().getAgentName()!=null)
			{
				operation = "POL_PROD";
			}
			else
			{
				operation = "ADD" ;
			}
			advanceBalanceAdjustmentTrx = (AdvanceBalanceAdjustmentTrx)getBean("advanceBalanceAdjustmentTrx");
			advancesRecord = fetchAdvanceRecords();
		}
	}
	
	/** This method fetches the PolicyAdvancesRecords by running an inquiry transaction to back-end.
	 * 	Then initializes and sets the policyAdvancesInq business object with those records.
	 * */
	private void setPolicyAdvancesRecords()
	{
		ServiceParam param = buildServiceParam();
		policyAdvancesInq = (PolicyAdvancesInq)getBean("policyAdvancesInq");
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");

		try {
			PolicyCommission polComm = ((PPlusUserContext)getUserContext()).getCurrentPolicy();
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(polComm.getCompanyCode());
			inquiryRequest.setPplusPolNum(DAOUtils.getJustifiedString(polComm.getPolicyNumber().trim(), 15));
			
			policyAdvancesInq = (PolicyAdvancesInq)getPolicyAdvancesService().inquire(param, inquiryRequest);
			
		} catch (BusinessObjectException e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);	
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);	
		} catch (BusinessException e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);	
		}
		
	}
	
	/** This method fetches the PolicyAdvancesRecords by running an inquiry transaction to back-end.
	 *  With the help of the fetched PolicyAdvancesRecords, created a model list for the Policy Advances Index.
	*/
	private List<AdvancesRecord> fetchAdvanceRecords() throws BusinessObjectException {
		List<AdvancesRecord> advancesRecord = new ArrayList<AdvancesRecord>();
		try
		{
			String agntId = "" ;
			String agentProfile = "" ;
			String writingAgentId = "" ;
			String writingAgentProfile = "" ;
			
			// Populating AdvancesRecord collection with values from PolicyAdvancesInq's PolicyAdvancesInqAdvanceArea collection
			for (Iterator<PolicyAdvancesInqAdvanceArea> iterator = policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().iterator(); iterator.hasNext();) 
			{

				AdvancesRecordImpl advanceModel = new AdvancesRecordImpl();
				PolicyAdvancesInqAdvanceArea advanceObj = iterator.next();
				
				if(operation.equalsIgnoreCase("POL_PROD"))
				{
					if(getPolicyProducerBackingBean().getPolicyHierarchyRecordsPolicyHierarchySelectedObject()!=null)
					{
						if(getPolicyProducerBackingBean().getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getAgentId().equalsIgnoreCase(advanceObj.getAgentId()) &&
								getPolicyProducerBackingBean().getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getAgentProfile().equalsIgnoreCase(advanceObj.getAgentProfile()) &&
								getPolicyProducerBackingBean().getPolicyHierarchyRecordsPolicyHierarchySelectedObject().getProducerGroupCode().equalsIgnoreCase(advanceObj.getProducerGroupCode()) &&
								getPolicyProducerBackingBean().getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentId().equalsIgnoreCase(advanceObj.getLevel1AgentId()) &&
								getPolicyProducerBackingBean().getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject().getProdRecAgentProfile().equalsIgnoreCase(advanceObj.getLevel1AgentProfile()) )
						{
							advanceModel.setAgentNumber( advanceObj.getAgentId().trim()+"-"+ advanceObj.getAgentProfile().trim());
							advanceModel.setLevel1AgentNumber( advanceObj.getLevel1AgentId().trim()+"-"+ advanceObj.getLevel1AgentProfile().trim());
							advanceModel.setHierarchyLevel( advanceObj.getHierarchyLevelR());
							advanceModel.setLevel1AgentRoleCode( advanceObj.getLevel1AgentRoleCode());
							advanceModel.setCoverageSequenceNo( advanceObj.getCoverageSequenceNo());
							advanceModel.setProducerGroupCode( advanceObj.getProducerGroupCode());			
							
							advanceModel.setInitialAdvanceAmount(Double.toString(advanceObj.getInitialAdvanceAmount()- advanceObj.getOffsetRecoupTotal()));
											
							advanceModel.setAdvanceToDate( advanceObj.getAdvanceToDate());
							advanceModel.setAdvanceEffectiveDate( advanceObj.getAdvanceEffectiveDate());

							if(getSearchRadio().equalsIgnoreCase("B"))
							{
								if(getDateSearchType() != null)
								{
									if(getDateSearchType().equalsIgnoreCase("A"))
									{
										if(advanceObj.getAdvanceToDate() == null)
											continue ;
										
										if( advanceObj.getAdvanceToDate().before(getStartDate())
												||  advanceObj.getAdvanceToDate().after(getEndDate()))
											continue ;
									}
									else
									{
										if(advanceObj.getAdvanceEffectiveDate() == null)
											continue ;
										
										if( advanceObj.getAdvanceEffectiveDate().before(getStartDate())
												||  advanceObj.getAdvanceEffectiveDate().after(getEndDate()))
											continue ;
									}
								}

								if(getAgentId() != null)
								{
									agntId = getAgentId().split("-")[0];
									agentProfile = getAgentId().split("-")[1];
								}

								if (getPplusDcWritingAgent() != null) {
									writingAgentId = getPplusDcWritingAgent().split("-")[0];
									writingAgentProfile = getPplusDcWritingAgent().split("-")[1];
								}

								if (
										(getCoverageSequenceNo() == null || getCoverageSequenceNo().equalsIgnoreCase("All") || getCoverageSequenceNo().equalsIgnoreCase(advanceObj.getCoverageSequenceNo()))
										&& 	(getProducerGrp() == null || getProducerGrp().equalsIgnoreCase("All") || getProducerGrp().equalsIgnoreCase(advanceObj.getProducerGroupCode()))
										&& 	(getRoleCode() == null ||getRoleCode().equalsIgnoreCase(" ")|| (getRoleCode().trim().equalsIgnoreCase(advanceObj.getLevel1AgentRoleCode())))
										&& 	(getPplusDcWritingAgent() == null || writingAgentId.equalsIgnoreCase("All") || writingAgentId.trim().equalsIgnoreCase(advanceObj.getLevel1AgentId().trim()))
										&& 	(getPplusDcWritingAgent() == null || writingAgentProfile.equalsIgnoreCase("All") || writingAgentProfile.equalsIgnoreCase(advanceObj.getLevel1AgentProfile()))
										&& 	(getAgentId() == null || agntId.equalsIgnoreCase("All") || agntId.trim().equalsIgnoreCase(advanceObj.getAgentId().trim()))
										&& 	(getAgentId() == null || agentProfile.equalsIgnoreCase("All") || agentProfile.equalsIgnoreCase(advanceObj.getAgentProfile()))
								)
									advancesRecord.add(advanceModel);
							}
							else
								advancesRecord.add(advanceModel);
						}
					}
					
				}
				if(operation.equalsIgnoreCase("ADD"))
				{
				advanceModel.setAgentNumber( advanceObj.getAgentId().trim()+"-"+ advanceObj.getAgentProfile().trim());
				advanceModel.setLevel1AgentNumber( advanceObj.getLevel1AgentId().trim()+"-"+ advanceObj.getLevel1AgentProfile().trim());
				advanceModel.setHierarchyLevel( advanceObj.getHierarchyLevelR());
				advanceModel.setLevel1AgentRoleCode( advanceObj.getLevel1AgentRoleCode());
				advanceModel.setCoverageSequenceNo( advanceObj.getCoverageSequenceNo());
				advanceModel.setProducerGroupCode( advanceObj.getProducerGroupCode());			
				
				advanceModel.setInitialAdvanceAmount(Double.toString(advanceObj.getInitialAdvanceAmount()- advanceObj.getOffsetRecoupTotal()));
								
				advanceModel.setAdvanceToDate( advanceObj.getAdvanceToDate());
				advanceModel.setAdvanceEffectiveDate( advanceObj.getAdvanceEffectiveDate());

				if(getSearchRadio().equalsIgnoreCase("B"))
				{
					if(getDateSearchType() != null)
					{
						if(getDateSearchType().equalsIgnoreCase("A"))
						{
							if(advanceObj.getAdvanceToDate() == null)
								continue ;
							
							if( advanceObj.getAdvanceToDate().before(getStartDate())
									||  advanceObj.getAdvanceToDate().after(getEndDate()))
								continue ;
						}
						else
						{
							if(advanceObj.getAdvanceEffectiveDate() == null)
								continue ;
							
							if( advanceObj.getAdvanceEffectiveDate().before(getStartDate())
									||  advanceObj.getAdvanceEffectiveDate().after(getEndDate()))
								continue ;
						}
					}

					if(getAgentId() != null)
					{
						agntId = getAgentId().split("-")[0];
						agentProfile = getAgentId().split("-")[1];
					}

					if (getPplusDcWritingAgent() != null) {
						writingAgentId = getPplusDcWritingAgent().split("-")[0];
						writingAgentProfile = getPplusDcWritingAgent().split("-")[1];
					}

					if (
							(getCoverageSequenceNo() == null || getCoverageSequenceNo().equalsIgnoreCase("All") || getCoverageSequenceNo().equalsIgnoreCase(advanceObj.getCoverageSequenceNo()))
							&& 	(getProducerGrp() == null || getProducerGrp().equalsIgnoreCase("All") || getProducerGrp().equalsIgnoreCase(advanceObj.getProducerGroupCode()))
							&& 	(getRoleCode() == null ||getRoleCode().equalsIgnoreCase(" ")|| (getRoleCode().trim().equalsIgnoreCase(advanceObj.getLevel1AgentRoleCode())))
							&& 	(getPplusDcWritingAgent() == null || writingAgentId.equalsIgnoreCase("All") || writingAgentId.trim().equalsIgnoreCase(advanceObj.getLevel1AgentId().trim()))
							&& 	(getPplusDcWritingAgent() == null || writingAgentProfile.equalsIgnoreCase("All") || writingAgentProfile.equalsIgnoreCase(advanceObj.getLevel1AgentProfile()))
							&& 	(getAgentId() == null || agntId.equalsIgnoreCase("All") || agntId.trim().equalsIgnoreCase(advanceObj.getAgentId().trim()))
							&& 	(getAgentId() == null || agentProfile.equalsIgnoreCase("All") || agentProfile.equalsIgnoreCase(advanceObj.getAgentProfile()))
					)
						advancesRecord.add(advanceModel);
				}
				else
					advancesRecord.add(advanceModel);
			}
			}
		}		
		catch (Exception e){
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);			
		}finally{
			if(policyAdvancesInq==null){
				policyAdvancesInq = (PolicyAdvancesInq)getBean("policyAdvancesInq");
				policyAdvancesInq.init(getUserContext());
			}
		}
		setAdvancesRecordSelectedRows("");
		return advancesRecord ; 
	}

	public void AdvancesSearchOptChanged(ValueChangeEvent event)
	{
		UIComponent component = event.getComponent();

		if(component instanceof UIInput) {
			UIInput input = (UIInput)component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		try {
			if(getSearchRadio().equalsIgnoreCase("A"))
				advancesRecord = fetchAdvanceRecords();
			
			resetSearchCriteria();


		} catch (BusinessObjectException e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);	
		}

		FacesUtils.redirectPage(FacesUtils.getCurrentViewId());
		FacesContext.getCurrentInstance().renderResponse();

	}

	private void setAdvancesRecordsDetailFields(String event) 
	{
		for(int i =0;i<policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().size();i++)
		{
			PolicyAdvancesInqAdvanceArea polAdvObj = policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().get(i);
			String agent = polAdvObj.getAgentId().trim()+ "-" + polAdvObj.getAgentProfile();
			String level1Agent = polAdvObj.getLevel1AgentId().trim()+ "-" + polAdvObj.getLevel1AgentProfile();
			try {
				polAdvObj.setOffsetRecoupTotal(polAdvObj.getInitialAdvanceAmount()- polAdvObj.getOffsetRecoupTotal());
				
			} catch (BusinessObjectException e) {
				e.printStackTrace();
			}
			if(event.equalsIgnoreCase("Advance_Record_Selected")){
				if(getAdvancesRecordSelectedObject().getAgentNumber().equalsIgnoreCase(agent)&&
				   getAdvancesRecordSelectedObject().getCoverageSequenceNo().equalsIgnoreCase(polAdvObj.getCoverageSequenceNo())&&
				   getAdvancesRecordSelectedObject().getProducerGroupCode().equalsIgnoreCase(polAdvObj.getProducerGroupCode())&&
				   getAdvancesRecordSelectedObject().getLevel1AgentNumber().equalsIgnoreCase(level1Agent)){
				   policyAdvancesInqAdvanceArea = policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().get(i);
					break;
				}
			}
			else if(event.equalsIgnoreCase("Pending/Error_Event_Selected")){
				if(advanceBalanceAdjustmentTrx.getAgentProfile().toLowerCase().equalsIgnoreCase(policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().get(i).getAgentProfile().toLowerCase()))
					policyAdvancesInqAdvanceArea = policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().get(i);
			}
				 
		}
		setAgentNumber(policyAdvancesInqAdvanceArea.getAgentId() +"-"+ policyAdvancesInqAdvanceArea.getAgentProfile());
		setLevel1AgentNumber(policyAdvancesInqAdvanceArea.getLevel1AgentId() +"-"+ policyAdvancesInqAdvanceArea.getLevel1AgentProfile());
	}

	public void advancesRecordSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput)
		{
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		if(getAdvancesRecordSelectedObject()!=null )
			setAdvancesRecordsDetailFields("Advance_Record_Selected");

		FacesContext.getCurrentInstance().getApplication()
		.getNavigationHandler().handleNavigation(
				FacesContext.getCurrentInstance(), null,
				"PolicyAdvances");

		if(event.getNewValue().equals("")){
			setAdvancesRecordSelectedRows(String.valueOf(event.getOldValue()));
		}

		FacesContext.getCurrentInstance().renderResponse();
	}
	
	private String preSearchValidation() 
	{
		String result = "pass" ;
		
		if(getDateSearchType() != null )
		{
			if(getStartDate() == null)
			{
				FacesUtils.addErrorMessage("startDate", errorUtil.getMessage("no_start_dte"));
				result = "fail";
			}
			
			if(getEndDate() == null)
			{
				FacesUtils.addErrorMessage("endDate", errorUtil.getMessage("no_end_dte"));
				result = "fail";
			}
			if(getStartDate()!=null)
			{
				if(getStartDate().after(getEndDate()))
				{
					FacesUtils.addErrorMessage("endDate", errorUtil.getMessage("end_dte_lt_start_dte"));
					result = "fail" ;
				}
			}
			
		}
			
		return result ;	
	}
	
	private String validate() 
	{
		String result = "pass" ;
		
		if(getAdjustAdvanceEvent()==true)
		{
			if(getTrxDebitCredit() == null)
			{
				FacesUtils.addErrorMessage("adjustAdvanceEvent", errorUtil.getMessage("no_adv_event"));
				result = "fail" ;
			}
		}
		if(getTrxDebitCredit().equalsIgnoreCase("C") || getTrxDebitCredit().equalsIgnoreCase("D"))
		{
			if(getAdvanceBalanceAdjustmentTrx().getAdvanceBalanceAdjustmentTrxTransactionInformation().getTrxAdjustmentAmount().equals(0.0))
			{
				FacesUtils.addErrorMessage("advanceBalanceAdjustmentTrxAdvanceBalanceAdjustmentTrxTransactionInformationTrxAdjustmentAmount",errorUtil.getMessage("no_adv_amt"));
				result = "fail" ; 
			}
		}

		if(policyAdvancesInqAdvanceArea.getInitialAdvanceAmount() == null && 
				policyAdvancesInqAdvanceArea.getOffsetRecoupTotal()==null &&
				(advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation().getAdvanceToDate() == null))
		{            		
			FacesUtils.addErrorMessage(errorUtil.getMessage("C342"));
			result = "fail" ; 
		}

		if(FacesUtils.hasErrorMessages())
			return result;

		return result;
	}
	
	public String processSearch() throws BusinessObjectException
	{
		try
		{
			if(preSearchValidation().equalsIgnoreCase("fail"))
				return "ADVANCESPOL";
			
			advancesRecord = fetchAdvanceRecords();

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

		return "ADVANCESPOL";
	}

	public String processSubmit()
	{
		try
		{
			preSubmitHook();
			
			if(validate().equalsIgnoreCase("fail"))
				return "ADVANCESPOL";
	
			// delegate to business service for add processing
			ServiceParam param = buildServiceParam();

			if(operation.equalsIgnoreCase("UPDATE")){
				getPolicyAdvancesService().update(param,advanceBalanceAdjustmentTrx );
				
				/*ITSR- 33937; AR 160694 changes start*/
				RtrxModel rtrxModel = (RtrxModel)getBean("rtrxModel");
				rtrxModel.setCompanyCd(advanceBalanceAdjustmentTrx.getCompanyCode());
				rtrxModel.setPolicyNum(DAOUtils.getJustifiedString(advanceBalanceAdjustmentTrx.getPolicyNumber(), 15));
				rtrxModel.setAgentId(DAOUtils.getJustifiedString(advanceBalanceAdjustmentTrx.getAgentId().trim(), 10));
				rtrxModel.setAgentProfile(advanceBalanceAdjustmentTrx.getAgentProfile());
				rtrxModel.setTrxCd(advanceBalanceAdjustmentTrx.getTrxCode());
				rtrxModel.setEffDtR(advanceBalanceAdjustmentTrx.getEffectiveDate());
				if (advanceBalanceAdjustmentTrx.getEffectiveDate() == null) {
					Calendar nullDate = Calendar.getInstance();
					nullDate.set(Calendar.YEAR, 1);
					nullDate.set(Calendar.MONTH, 0);
					nullDate.set(Calendar.DAY_OF_MONTH, 1);
					rtrxModel.setEffDtR(nullDate.getTime());
				}
				rtrxModel.setDtProcessed(advanceBalanceAdjustmentTrx.getDateProcessed().intValue());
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
				rtrxModel.setErrArea(advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxErrorCode().get(0).getErrorCode());
				rtrxModel.setCovSeqNo(advanceBalanceAdjustmentTrx.getCoverageSequenceNo());
				rtrxModel.setTrxAmt(advanceBalanceAdjustmentTrx.getTrxAmount());
				rtrxModel.setGroupProcessInd(advanceBalanceAdjustmentTrx.getGroupProcessIndicator());
				
				String userName = "UNKNOWN";
		        try {
		            userName = getUserContext().getUserId().toUpperCase();
		            log.info("User Name in PolicyAdvancesCustomBackingBean - processSubmit(): "+ userName);
		        }
		        catch (Exception e) {
		            e.printStackTrace();
		        }
		        rtrxModel.setOriginatorCd(userName);
				rtrxModel.setOnlineDelRevInd(advanceBalanceAdjustmentTrx.getActionInd());
				
				getPolicyAdvancesService().updateTrxFromRtrx(rtrxModel, getUserContext());
				
				log.info("Originator_CD Value in DB updated PolicyAdvancesCustomBackingBean - processSubmit() : "+ userName);
			/*ITSR- 33937; AR 160694 changes end*/
			}

			else if(operation.equalsIgnoreCase("ADD") || operation.equalsIgnoreCase("POL_PROD"))
				getPolicyAdvancesService().add(param,advanceBalanceAdjustmentTrx );

			FacesUtils.resetManagedBean("PolicyAdvancesBackingBean");
			
			if(getRequestedFromHistory().equalsIgnoreCase("Y"))
			{
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal_Processed"));
				return "POLHISTORY" ;
			}
			
			
			// transaction processed successfully
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		} 
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
			saveMessages();
			return "ADVANCESPOL";
		} 
		catch (Exception e)
		{
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "ADVANCESPOL";
		}
		if(operation.equalsIgnoreCase("UPDATE"))
		{
			//((PPlusUserContext)getUserContext()).clearContext();
			return "PendingEvents";
		}
		
		return "ADVANCESPOL";

	}

	public String processDelete()
	{
		//((PPlusUserContext)getUserContext()).clearContext();
		try{
			advanceBalanceAdjustmentTrx = (AdvanceBalanceAdjustmentTrx) getPendingEventTrxObject();
			ServiceParam param = buildServiceParam();
			advanceBalanceAdjustmentTrx.setActionInd("D");
			getPolicyAdvancesService().update(param, advanceBalanceAdjustmentTrx);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
		}
		catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
	        saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			return "failure";
		}

		return "ADVANCESPOL";
	}
	
	public String processCancel()
	{
		if(operation.equalsIgnoreCase("ADD"))
		{
			FacesUtils.resetManagedBean("PolicyAdvancesBackingBean");
		}
		else if(operation.equalsIgnoreCase("UPDATE"))
		{
			advanceBalanceAdjustmentTrx = (AdvanceBalanceAdjustmentTrx) getPendingEventTrxObject();
		}
		
		return "ADVANCESPOL";
	}
	
	private void preSubmitHook() 
	{
		try 
		{			
			advanceBalanceAdjustmentTrx.setCompanyCode(policyAdvancesInqAdvanceArea.getCompanyCode());
			advanceBalanceAdjustmentTrx.setPolicyNumber(DAOUtils.getJustifiedString(policyAdvancesInqAdvanceArea.getPolicyNumber().trim(), 15));
			advanceBalanceAdjustmentTrx.setAgentId(DAOUtils.getJustifiedString(policyAdvancesInqAdvanceArea.getAgentId(), 10));
			advanceBalanceAdjustmentTrx.setAgentProfile(policyAdvancesInqAdvanceArea.getAgentProfile());

			advanceBalanceAdjustmentTrx.setCoverageSequenceNo(policyAdvancesInqAdvanceArea.getCoverageSequenceNo());

			advanceBalanceAdjustmentTrx.setEffectiveDate(new Date());
			AdvanceBalanceAdjustmentTrxTransactionInformation obj = advanceBalanceAdjustmentTrx.getAdvanceBalanceAdjustmentTrxTransactionInformation();
			obj.setAdvanceEffectiveDate(policyAdvancesInqAdvanceArea.getAdvanceEffectiveDate());
			obj.setProducerGroupCode(policyAdvancesInqAdvanceArea.getProducerGroupCode());

			obj.setCoverageSequenceNo(policyAdvancesInqAdvanceArea.getCoverageSequenceNo());
			obj.setLevel1AgentId(DAOUtils.getJustifiedString(policyAdvancesInqAdvanceArea.getLevel1AgentId(), 10));
			obj.setLevel1AgentRoleCode(policyAdvancesInqAdvanceArea.getLevel1AgentRoleCode());
			obj.setLevel1AgentProfile(policyAdvancesInqAdvanceArea.getLevel1AgentProfile());
			
			obj.setAdvanceToDate(policyAdvancesInqAdvanceArea.getAdvanceToDate());
			obj.setPhrHierarchyLevel(policyAdvancesInqAdvanceArea.getHierarchyLevelR());

			obj.setInitialAdvanceAmount(policyAdvancesInqAdvanceArea.getInitialAdvanceAmount());
			obj.setOffsetRecoupTotal(policyAdvancesInqAdvanceArea.getInitialAdvanceAmount()-policyAdvancesInqAdvanceArea.getOffsetRecoupTotal());
			obj.setInitialAdvanceAmount(policyAdvancesInqAdvanceArea.getInitialAdvanceAmount());

			obj.setUserArea1(policyAdvancesInqAdvanceArea.getUserArea1());

			if(getTrxDebitCredit()==null || getTrxDebitCredit().equalsIgnoreCase("N")){
				obj.setTrxDebitCredit("");
				setTrxDebitCredit("");
			}
			else
				obj.setTrxDebitCredit(getTrxDebitCredit());	

			advanceBalanceAdjustmentTrx.setEffectiveDate(new Date());
			advanceBalanceAdjustmentTrx.setReversalCode("");
			advanceBalanceAdjustmentTrx.setTrxCode("CPD");
			
			if(operation.equalsIgnoreCase("ADD") || operation.equalsIgnoreCase("POL_PROD"))
				advanceBalanceAdjustmentTrx.setActionInd("A");
			else if(operation.equalsIgnoreCase("UPDATE")){
				advanceBalanceAdjustmentTrx.setActionInd("R");
				/*ITSR- 33937; AR 160694 changes start*/
				String userName = "UNKNOWN";
		        try {
		            userName = getUserContext().getUserId().toUpperCase();
		            log.info("User Name in PolicyAdvancesCustomBackingBean - preSubmitHook(): "+ userName);
		        }
		        catch (Exception e) {
		            e.printStackTrace();
		        }
		        advanceBalanceAdjustmentTrx.setOriginatorCode(userName);
			/*ITSR- 33937; AR 160694 changes end*/
			}

		} 
		catch (BusinessObjectException e) 
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);	
		}
	}
	
	private void resetSearchCriteria()
	{
		setCoverageSequenceNo("All");
		setRoleCode("");
		setAgentId("All");
		setPplusDcWritingAgent("All");
		setProducerGrp("All");
		setStartDate(null);
		setEndDate(null);

	}
	
	public List<SelectItem> getAgentIdOptions()
	{		
		Iterator<PolicyAdvancesInqAdvanceArea> iterator = policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().iterator();
		List<SelectItem> advancedProducerList = new ArrayList<SelectItem>();
		Map<String,String> map=new HashMap<String, String>();
		advancedProducerList.add(new SelectItem("All-All", "- Select Producer -"));
		while(iterator.hasNext())
		{			
			PolicyAdvancesInqAdvanceArea advProducer = iterator.next();//policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().get(i).getAgentId().trim()+"-"+policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().get(i).getAgentProfile().trim();
			map.put(advProducer.getAgentId().trim() +"-"+ advProducer.getAgentProfile() , advProducer.getAgentId().trim() +"-"+ advProducer.getAgentProfile());
		}
		advancedProducerList.addAll(SelectHelper.setUpSelectItem(map));
		return advancedProducerList;
	}
	
	public List<SelectItem> getPplusDcWritingAgentOptions()
	{
		Iterator<PolicyAdvancesInqAdvanceArea> iterator = policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().iterator();
		List<SelectItem> writingProducerList = new ArrayList<SelectItem>();
		Map<String,String> map=new HashMap<String, String>();
		writingProducerList.add(new SelectItem("All-All", "- Select Producer -"));
		while(iterator.hasNext())
		{			
			PolicyAdvancesInqAdvanceArea wrtProducer = iterator.next();//policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().get(i).getAgentId().trim()+"-"+policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().get(i).getAgentProfile().trim();
			map.put(wrtProducer.getLevel1AgentId() +"-"+ wrtProducer.getLevel1AgentProfile(), wrtProducer.getLevel1AgentId() +"-"+ wrtProducer.getLevel1AgentProfile());
		}
		writingProducerList.addAll(SelectHelper.setUpSelectItem(map));
		return writingProducerList;
	}
	
	public List<SelectItem> getProducerGrpOptions()
	{
		Iterator<PolicyAdvancesInqAdvanceArea> iterator = policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().iterator();
		Map<String,String> map=new HashMap<String, String>();
		List<SelectItem> generalGroup = new ArrayList<SelectItem>();
		generalGroup.add(new SelectItem("All", "All"));
		while(iterator.hasNext())
		{			
			PolicyAdvancesInqAdvanceArea prodGp = iterator.next();//policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().get(i).getAgentId().trim()+"-"+policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().get(i).getAgentProfile().trim();
			map.put(prodGp.getProducerGroupCode(), prodGp.getProducerGroupCode());

		}
		generalGroup.addAll(SelectHelper.setUpSelectItem(map));
		return generalGroup;
	}
	
	public List<SelectItem> getCoverageSequenceNoOptions()
	{
		Iterator<PolicyAdvancesInqAdvanceArea> iterator = policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().iterator();
		Map<String,String> map=new HashMap<String, String>();
		List<SelectItem> coverageSeq = new ArrayList<SelectItem>();
		coverageSeq.add(new SelectItem("All", "All"));
		while(iterator.hasNext())
		{			
			PolicyAdvancesInqAdvanceArea covSeq = iterator.next();//policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().get(i).getAgentId().trim()+"-"+policyAdvancesInq.getPolicyAdvancesInqAdvanceArea().get(i).getAgentProfile().trim();
			map.put(covSeq.getCoverageSequenceNo(), covSeq.getCoverageSequenceNo());

		}
		coverageSeq.addAll(SelectHelper.setUpSelectItem(map));
		return coverageSeq;
	}

}
