package com.csc.fsg.life.webapp.pplus.producer;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.logging.*;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.RtrxModel;
import com.csc.fsg.life.pplus.arch.bo.TobroModel;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.ProducerCorrectionService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrx;
import com.csc.fsg.life.pplus.producer.bo.CoverageAddTrxTransactionInformationProducerInfo;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrx;
import com.csc.fsg.life.pplus.producer.bo.PolicyAddTrxTransactionInformationProducerInfo;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class ProducerCorrectionCustomBackingBean extends ProducerCorrectionBackingBean {
	
	private static final Logger log = Logger.getLogger(ProducerCorrectionCustomBackingBean.class.getName());
	
	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	//private String event;
	private String trxCode;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerCorrectionCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerCorrectionCustom");
	}
	
	public Object getPendingEventTrxObject() {
		return pendingEventTrxObject;
	}

	public Object getErrorEventTrxObject() {
		return errorEventTrxObject;
	}
	
	public void setPendingEventTrxObject(Object trxObj) {
		pendingEventTrxObject = trxObj;
	}

	public void setErrorEventTrxObject(Object trxObj) {
		errorEventTrxObject = trxObj;
	}

	public void init() throws BusinessException {
		if (isInitialized())
			return;
		
		super.init();
		
		policyAddTrx = (PolicyAddTrx)getBean("policyAddTrx");
		coverageAddTrx = (CoverageAddTrx)getBean("coverageAddTrx");
		TobroModel requestData = (TobroModel)getBean("tobroModel");
		TobroModel tobroData;
		try
		{
			if (getPendingEventTrxObject() != null
					|| getErrorEventTrxObject() != null) 
			{
				if (getErrorEventTrxObject() != null) {
					policyAddTrx = (PolicyAddTrx) getErrorEventTrxObject();
					eventPE = "ErrorEvents";
				} else {
					policyAddTrx = (PolicyAddTrx) getPendingEventTrxObject();
					eventPE = "PendingEvents";
// SHK
					policyAddTrx.setRecordType("D");
// SHK
				}
				setErrorCode(policyAddTrx.getPolicyAddTrxErrorCode().get(0).getErrorCode());
				trxCode = 	policyAddTrx.getTrxCode();
				
				requestData.setCompanyCode(policyAddTrx.getCompanyCode());
				requestData.setErrorCode(policyAddTrx.getPolicyAddTrxErrorCode().get(0).getErrorCode());
				
				tobroData = getProducerCorrectionService().selectByPrimaryKey(requestData, getUserContext());
// SHK
				if (tobroData != null) {
					setErrorDesc(tobroData.getErrorMessage());
				} else {
					setErrorDesc(policyAddTrx.getPolicyAddTrxErrorCode().get(0).getErrorCode() + " - error message not found");
				}
				if (policyAddTrx.getBatchCode().equalsIgnoreCase("CV")) {
					setCvBatchCode(true);
				}
				setCoverageQualifier(policyAddTrx.getPolicyAddTrxTransactionInformation().getCoverageQualifier());
// SHK
			}
		}catch (Exception e)
		{
			if (getErrorEventTrxObject() != null) 
			{
				coverageAddTrx = (CoverageAddTrx) getErrorEventTrxObject();
				eventPE = "ErrorEvents";
			}
			else
			{
				coverageAddTrx = (CoverageAddTrx) getPendingEventTrxObject();
				eventPE = "PendingEvents";
// SHK
				coverageAddTrx.setRecordType("D");
// SHK
			}
			trxCode = 	coverageAddTrx.getTrxCode();
			setErrorCode(coverageAddTrx.getCoverageAddTrxErrorCode().get(0).getErrorCode());
			
			requestData.setCompanyCode(coverageAddTrx.getCompanyCode());
			requestData.setErrorCode(coverageAddTrx.getCoverageAddTrxErrorCode().get(0).getErrorCode());
			
			tobroData = getProducerCorrectionService().selectByPrimaryKey(requestData, getUserContext());
// SHK
			if (tobroData != null) {
				setErrorDesc(tobroData.getErrorMessage());
			} else {
				setErrorDesc(coverageAddTrx.getCoverageAddTrxErrorCode().get(0).getErrorCode() + " - error message not found");
			}
			if (coverageAddTrx.getBatchCode().equalsIgnoreCase("CV")) {
				setCvBatchCode(true);
			}
			setCoverageQualifier(coverageAddTrx.getCoverageAddTrxTransactionInformation().getCoverageQualifier());
// SHK
			fillCoverageAddTransactionfields();
		}		
		
		setHierarchy(true);
		
		
		if(trxCode.equalsIgnoreCase("Ea") ||trxCode.equalsIgnoreCase("Nea") || trxCode.equalsIgnoreCase("Er"))
		{
			coverageAddTrx.getCoverageAddTrxTransactionInformation().setProducerGroupCode("01");
		}
		if(eventPE.equalsIgnoreCase("PendingEvents"))
			populateDetailFields(getPendingEventTrxObject());
		else
			populateDetailFields(getErrorEventTrxObject());
	}
	
	private void fillCoverageAddTransactionfields() 
	{
		try
		{
			setErrorCode(coverageAddTrx.getCoverageAddTrxErrorCode().get(0).getErrorCode());
			policyAddTrx.setPolicyNumber(coverageAddTrx.getPolicyNumber());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setInsuredLastName(coverageAddTrx.getCoverageAddTrxTransactionInformation().getInsuredLastName());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setStatutoryCompanyCode("");
			policyAddTrx.getPolicyAddTrxTransactionInformation().setResidentState("");
			policyAddTrx.setTrxCode(coverageAddTrx.getTrxCode());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setIssueDate(coverageAddTrx.getCoverageAddTrxTransactionInformation().getIssueDate());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setIssueCounty("");
			policyAddTrx.setEffectiveDate(coverageAddTrx.getEffectiveDate());
		/*ITSR- 33937; AR 160694 changes start
			String userName = "UNKNOWN";
	        try {
	            userName = getUserContext().getUserId().toUpperCase();
	            log.info("User Name: "+ userName);
	        }
	        catch (Exception e) {
	            e.printStackTrace();
	        }
	    ITSR- 33937; AR 160694 changes end
			policyAddTrx.setOriginatorCode(userName);*/
			policyAddTrx.setOriginatorCode(coverageAddTrx.getOriginatorCode());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setCoveragePlanCode(coverageAddTrx.getCoverageAddTrxTransactionInformation().getCoveragePlanCode());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setApplicationSignedDate(coverageAddTrx.getCoverageAddTrxTransactionInformation().getApplicationSignedDate());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setServicingAgentProfile("");
			policyAddTrx.getPolicyAddTrxTransactionInformation().setServicingAgencyCode("");
			policyAddTrx.getPolicyAddTrxTransactionInformation().setSigningAgent(coverageAddTrx.getCoverageAddTrxTransactionInformation().getSigningAgent());
			policyAddTrx.getPolicyAddTrxTransactionInformation().setPlanId(coverageAddTrx.getCoverageAddTrxTransactionInformation().getPlanId());
		}catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
		}
	}

	/**
	 * Enabling the Producer Correction Tab
	 */
	
	/**
	 * Populate the fields in the grid
	 */
	private void populateDetailFields(Object obj)
	{
		try
		{
			Class delegateClass = Class.forName("com.csc.fsg.life.webapp.pplus.producer.ProducerCorrectionCustomBackingBean");
			List<CoverageAddTrxTransactionInformationProducerInfo> agentRecordsCoverage = new ArrayList<CoverageAddTrxTransactionInformationProducerInfo>();
			List<PolicyAddTrxTransactionInformationProducerInfo> agentRecordsPolicy = new ArrayList<PolicyAddTrxTransactionInformationProducerInfo>();
			int count = 0;
			if(trxCode.equalsIgnoreCase("gs") || trxCode.equalsIgnoreCase("Ngs") ||	trxCode.equalsIgnoreCase("gr"))
			{
				agentRecordsCoverage  = coverageAddTrx.getCoverageAddTrxTransactionInformation().getCoverageAddTrxTransactionInformationProducerInfo();
				count = agentRecordsCoverage.size();
			}
			if(trxCode.equalsIgnoreCase("Ea") ||trxCode.equalsIgnoreCase("Nea") || trxCode.equalsIgnoreCase("Er"))
			{
				agentRecordsPolicy  = policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo();
				count = agentRecordsPolicy.size();
			}
			for(int i=0;i<count;i++)
			{
				String setAgentId = "setProdRecAgentId"+(i+1);
				String setAgentProfile = "setProdRecAgentProfile"+(i+1);
				String setCommSplit1st = "setProdRecCommSplit1st"+(i+1);
				String setCommSplitRen = "setProdRecCommSplitRen"+(i+1);
				String setProdSplit1st = "setProdRecProdSplit1st"+(i+1);
				String setProdSplitRen = "setProdRecProdSplitRen"+(i+1);
				
				// getting instances of the methods which we sequentially need to invoke.
				Method method1 = delegateClass.getMethod(setAgentId,new Class [] {String.class});
				Method method2 = delegateClass.getMethod(setAgentProfile,new Class [] {String.class});
				Method method3 = delegateClass.getMethod(setCommSplit1st,new Class [] {Double.class});
				Method method4 = delegateClass.getMethod(setCommSplitRen,new Class [] {Double.class});
				Method method5 = delegateClass.getMethod(setProdSplit1st,new Class [] {Double.class});
				Method method6 = delegateClass.getMethod(setProdSplitRen,new Class [] {Double.class});
				
				if(trxCode.equalsIgnoreCase("gs") || trxCode.equalsIgnoreCase("Ngs") ||	trxCode.equalsIgnoreCase("gr"))
				{
					method1.invoke(this, (String)agentRecordsCoverage.get(i).getLevel1AgentId());
					method2.invoke(this, (String)agentRecordsCoverage.get(i).getLevel1AgentProfile());
					method3.invoke(this, agentRecordsCoverage.get(i).getCommissionPercent1st());
					method4.invoke(this, agentRecordsCoverage.get(i).getCommissionPercentRnl());
					method5.invoke(this, agentRecordsCoverage.get(i).getProductionPercent1st());
					method6.invoke(this, agentRecordsCoverage.get(i).getProductionPercentRnl());
				}
				if(trxCode.equalsIgnoreCase("Ea") ||trxCode.equalsIgnoreCase("Nea") || trxCode.equalsIgnoreCase("Er"))
				{
					method1.invoke(this, (String)agentRecordsPolicy.get(i).getLevel1AgentId());
					method2.invoke(this, (String)agentRecordsPolicy.get(i).getLevel1AgentProfile());
					method3.invoke(this, agentRecordsPolicy.get(i).getCommissionPercent1st());
					method4.invoke(this, agentRecordsPolicy.get(i).getCommissionPercentRnl());
					method5.invoke(this, agentRecordsPolicy.get(i).getProductionPercent1st());
					method6.invoke(this, agentRecordsPolicy.get(i).getProductionPercentRnl());
				}
		}
	}catch (Exception e)
	{
		e.printStackTrace();
		String message = "Error ocurred while processing: " + e.getMessage();
		FacesUtils.addInfoMessage(message);
	}
	}
	
	/**
	 * Validate the fields in the grid
	 */
	private void validateGrid() throws BusinessException {
		
		if(	(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent()==null 
				|| (policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent().equalsIgnoreCase("")))
				&& policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo().size()>0
				&& (policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId()==null 
				|| (policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId().equalsIgnoreCase(""))))
			{
			if(getProdRecCommSplit1st_Total().compareTo(new Double("100"))!=0 && getProdRecCommSplit1st_Total() != 0.0)
				FacesUtils.addErrorMessage("prodRecCommSplit1st_Total", errorUtil.getMessage("invalid_tot_first_yr_comm"));
			if(getProdRecCommSplitRen_Total().compareTo(new Double("100"))!=0 && getProdRecCommSplitRen_Total() != 0)
				FacesUtils.addErrorMessage("prodRecCommSplitRen_Total", errorUtil.getMessage("invalid_tot_ren_comm"));
			if(getProdRecProdSplit1st_Total().compareTo(new Double("100"))!=0 && getProdRecProdSplit1st_Total() != 0)
				FacesUtils.addErrorMessage("prodRecProdSplit1st_Total", errorUtil.getMessage("invalid_tot_first_yr_prod_comm"));
			if(getProdRecProdSplitRen_Total().compareTo(new Double("100"))!=0 && getProdRecProdSplitRen_Total() != 0)
				FacesUtils.addErrorMessage("prodRecProdSplitRen_Total", errorUtil.getMessage("invalid_tot_ren_prod_comm"));
			
			}
		
		coverageAddTrx.getCoverageAddTrxTransactionInformation().getCoverageAddTrxTransactionInformationProducerInfo().clear();
		policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo().clear();
		try{
			Class delegateClass = Class.forName("com.csc.fsg.life.webapp.pplus.producer.ProducerCorrectionCustomBackingBean");

			for(int i=0;i<10;i++)
			{
				String getAgentId = "getProdRecAgentId"+(i+1);
				String getAgentProfile = "getProdRecAgentProfile"+(i+1);
				String getCommSplit1st = "getProdRecCommSplit1st"+(i+1);
				String getCommSplitRen = "getProdRecCommSplitRen"+(i+1);
				String getProdSplit1st = "getProdRecProdSplit1st"+(i+1);
				String getProdSplitRen = "getProdRecProdSplitRen"+(i+1);
				int count=0;
				
				Method getMethodAgentId = delegateClass.getMethod(getAgentId,new Class [] {});
				Method getMethodAgentProfile = delegateClass.getMethod(getAgentProfile,new Class [] {});
				Method getMethodCommSplit1st = delegateClass.getMethod(getCommSplit1st,new Class [] {});
				Method getMethodCommSplitRnl = delegateClass.getMethod(getCommSplitRen,new Class [] {});
				Method getMethodProdSplit1st = delegateClass.getMethod(getProdSplit1st,new Class [] {});
				Method getMethodProdSplitRnl = delegateClass.getMethod(getProdSplitRen,new Class [] {});
	
				if(((String)getMethodAgentId.invoke(this, new Object[] {})).toString()!=null && !getMethodAgentId.invoke(this, new Object[] {}).toString().trim().equalsIgnoreCase(""))
					count++;
				if(((String)getMethodAgentProfile.invoke(this, new Object[] {})).toString()!=null && !getMethodAgentProfile.invoke(this, new Object[] {}).toString().trim().equalsIgnoreCase(""))
					count++;
				Double value=Double.parseDouble(getMethodCommSplit1st.invoke(this, new Object[] {}).toString());
				if(value.compareTo(Double.valueOf("0"))!=0)
					count++;
				value=Double.parseDouble(getMethodCommSplitRnl.invoke(this, new Object[] {}).toString());
				if(value.compareTo(Double.valueOf("0"))!=0)
					count++;
				value=Double.parseDouble(getMethodProdSplit1st.invoke(this, new Object[] {}).toString());
				if(value.compareTo(Double.valueOf("0"))!=0)
					count++;
				value=Double.parseDouble(getMethodProdSplitRnl.invoke(this, new Object[] {}).toString());
				if(value.compareTo(Double.valueOf("0"))!=0)
					count++;
				
				if(count>0 && count<6)
				{
					if(((String)getMethodAgentId.invoke(this, new Object[] {})).toString()==null || ((String)getMethodAgentId.invoke(this, new Object[] {})).toString().trim().equalsIgnoreCase(""))
						FacesUtils.addErrorMessage("ProdRecAgentId"+i, errorUtil.getMessage("no_prod")+" "+(i+1));
					if(((String)getMethodAgentProfile.invoke(this, new Object[] {})).toString()==null || ((String)getMethodAgentProfile.invoke(this, new Object[] {})).toString().trim().equalsIgnoreCase(""))
						FacesUtils.addErrorMessage("ProdRecAgentProfile"+i, errorUtil.getMessage("no_prof")+" "+(i+1));
				
					value=Double.parseDouble(getMethodCommSplit1st.invoke(this, new Object[] {}).toString());
					if(value.compareTo(Double.valueOf("0"))==0){
							FacesUtils.addErrorMessage("prodRecCommSplit1st"+i, errorUtil.getMessage("no_first_yr_comm")+" "+(i+1));
					}
					
					value=Double.parseDouble(getMethodCommSplitRnl.invoke(this, new Object[] {}).toString());
					if(value.compareTo(Double.valueOf("0"))==0){
							FacesUtils.addErrorMessage("prodRecCommSplitRen"+i, errorUtil.getMessage("no_ren_comm")+" "+(i+1));
					}
						
					value=Double.parseDouble(getMethodProdSplit1st.invoke(this, new Object[] {}).toString());
					if(value.compareTo(Double.valueOf("0"))==0){
						FacesUtils.addErrorMessage("prodRecProdSplit1st"+i, errorUtil.getMessage("no_first_yr_prod_comm")+" "+(i+1));
					}
						
					value=Double.parseDouble(getMethodProdSplitRnl.invoke(this, new Object[] {}).toString());
					if(value.compareTo(Double.valueOf("0"))==0){
							FacesUtils.addErrorMessage("prodRecProdSplitRen"+i, errorUtil.getMessage("no_ren_prod_comm")+" "+(i+1));
					}
				}	
				else if(count == 6)
				{
					if(trxCode.equalsIgnoreCase("gs") || trxCode.equalsIgnoreCase("Ngs") ||	trxCode.equalsIgnoreCase("gr"))
					{
						CoverageAddTrxTransactionInformationProducerInfo producerInfo = (CoverageAddTrxTransactionInformationProducerInfo)getBean("coverageAddTrxTransactionInformationProducerInfo") ;
						producerInfo.setLevel1AgentId(DAOUtils.getJustifiedString((String)getMethodAgentId.invoke(this, new Object[] {}),10));
						producerInfo.setLevel1AgentProfile((String)getMethodAgentProfile.invoke(this, new Object[] {}));
						producerInfo.setCommissionPercent1st(Double.parseDouble(getMethodCommSplit1st.invoke(this, new Object[] {}).toString()));
						producerInfo.setCommissionPercentRnl(Double.parseDouble(getMethodCommSplitRnl.invoke(this, new Object[] {}).toString()));
						producerInfo.setProductionPercent1st(Double.parseDouble(getMethodProdSplit1st.invoke(this, new Object[] {}).toString()));
						producerInfo.setProductionPercentRnl(Double.parseDouble(getMethodProdSplitRnl.invoke(this, new Object[] {}).toString()));
						coverageAddTrx.getCoverageAddTrxTransactionInformation().getCoverageAddTrxTransactionInformationProducerInfo().add(producerInfo);
					}
					if(trxCode.equalsIgnoreCase("Ea") ||trxCode.equalsIgnoreCase("Nea") || trxCode.equalsIgnoreCase("Er"))
					{//new PolicyAddTrxTransactionInformationProducerInfoCopyObject();
						PolicyAddTrxTransactionInformationProducerInfo producerInfo = (PolicyAddTrxTransactionInformationProducerInfo)getBean("policyAddTrxTransactionInformationProducerInfo");
						producerInfo.setLevel1AgentId(DAOUtils.getJustifiedString((String)getMethodAgentId.invoke(this, new Object[] {}),10));
						producerInfo.setLevel1AgentProfile((String)getMethodAgentProfile.invoke(this, new Object[] {}));
						producerInfo.setCommissionPercent1st(Double.parseDouble(getMethodCommSplit1st.invoke(this, new Object[] {}).toString()));
						producerInfo.setCommissionPercentRnl(Double.parseDouble(getMethodCommSplitRnl.invoke(this, new Object[] {}).toString()));
						producerInfo.setProductionPercent1st(Double.parseDouble(getMethodProdSplit1st.invoke(this, new Object[] {}).toString()));
						producerInfo.setProductionPercentRnl(Double.parseDouble(getMethodProdSplitRnl.invoke(this, new Object[] {}).toString()));
						policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo().add(producerInfo);
					}
				}
			}
		}catch (Exception e) {
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addInfoMessage(message);
		}
	}
	
	/**
	 * Validate the agentsId as well as check for redundancy in the grid
	 */
	private void validateAgents() throws BusinessException
	{
		ServiceParam param = buildServiceParam();
		List<String> iDs = new ArrayList<String>();
		List<String> profile = new ArrayList<String>();
		iDs.add(getProdRecAgentId1());
		profile.add(getProdRecAgentId1()+"-"+getProdRecAgentProfile1());
		
		String producerId;
		
		producerId = getProdRecAgentId2().trim()+"-"+getProdRecAgentProfile2().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId2",errorUtil.getMessage("prod_prof_same"));
			}		
			else
			{
				iDs.add(getProdRecAgentId2());
				profile.add(producerId);
			}
		}
		
		producerId = getProdRecAgentId3().trim()+"-"+getProdRecAgentProfile3().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId3",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId3());
				profile.add(producerId);
			}
		}
		
		producerId = getProdRecAgentId4().trim()+"-"+getProdRecAgentProfile4().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId4",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId4());
				profile.add(producerId);
			}
		}

		producerId = getProdRecAgentId5().trim()+"-"+getProdRecAgentProfile5().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId5",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId5());
				profile.add(producerId);
			}
		}

		producerId = getProdRecAgentId6().trim()+"-"+getProdRecAgentProfile6().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId6",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId6());
				profile.add(producerId);
			}
		}

		producerId = getProdRecAgentId7().trim()+"-"+getProdRecAgentProfile7().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId7",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId7());
				profile.add(producerId);
			}
		}

		producerId = getProdRecAgentId8().trim()+"-"+getProdRecAgentProfile8().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId8",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId8());
				profile.add(producerId);
			}
		}
		
		producerId = getProdRecAgentId9().trim()+"-"+getProdRecAgentProfile9().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId9",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId9());
				profile.add(producerId);
			}
		}

		producerId = getProdRecAgentId10().trim()+"-"+getProdRecAgentProfile10().trim();
		if(producerId!=null && !producerId.trim().equalsIgnoreCase("-")){
			if(profile.contains(producerId))
			{
					FacesUtils.addErrorMessage("ProdRecAgentId10",errorUtil.getMessage("prod_prof_same"));
			}
			else
			{
				iDs.add(getProdRecAgentId10());
				profile.add(producerId);
			}
		}
// SHK
		if (!getCvBatchCode())
// SHK
		for(int i=0; i<iDs.size();i++)
		{
			Producer request = (Producer)getBean("producer");
			if(trxCode.equalsIgnoreCase("gs") || trxCode.equalsIgnoreCase("Ngs") ||	trxCode.equalsIgnoreCase("gr"))
			{
				request.setCompanyCode(coverageAddTrx.getCompanyCode());
				request.setProducerId(DAOUtils.getJustifiedString(iDs.get(i).trim(),10));
			}
			if(trxCode.equalsIgnoreCase("Ea") ||trxCode.equalsIgnoreCase("Nea") || trxCode.equalsIgnoreCase("Er"))
			{
				request.setCompanyCode(policyAddTrx.getCompanyCode());
				request.setProducerId(DAOUtils.getJustifiedString(iDs.get(i).trim(),10));
			}
			try
			{
				Producer producer = ((DetailedSearchService)getService("detailedSearchService")).findProducer(param, request);
				if(producer!=null)
				{
					String agentStatus =  producer.getAgentStatus();
					if(agentStatus.equalsIgnoreCase("T")||agentStatus.equalsIgnoreCase("I")){
						FacesUtils.addErrorMessage(iDs.get(i)+" "+ errorUtil.getMessage("non_existing_agt_id"));
					}
				}
			}catch (DataAccessException e) {
				String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			}
		}
	}
	
	/**
	 * Validations before submitting
	 */
	private boolean validate()
	{
		if(policyAddTrx.getPolicyAddTrxTransactionInformation().getApplicationSignedDate() == null || policyAddTrx.getPolicyAddTrxTransactionInformation().getApplicationSignedDate().toString().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("policyAddTrxtPolicyAddTrxTransactionInformationApplicationSignedDate", errorUtil.getMessage("invalid_dte"));
		
		try
		{
			validateGrid();
			validateAgents();
			if(	(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent()==null 
				|| (policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent().equalsIgnoreCase(""))) 
// SHK
				&& ((policyAddTrx.getTrxCode().equalsIgnoreCase("EA  ") || policyAddTrx.getTrxCode().equalsIgnoreCase("NEA ") || policyAddTrx.getTrxCode().equalsIgnoreCase("ER  ")))
// SHK
				&&	(policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo().size()==0) )
			{
				FacesUtils.addErrorMessage("policyAddTrxPolicyAddTrxTransactionInformationSigningAgent" ,errorUtil.getMessage("agt_plan_reqd") );
			}
			if(	!(policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId().equalsIgnoreCase("")) && (policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent().equalsIgnoreCase("")))
			{
				FacesUtils.addErrorMessage("policyAddTrxPolicyAddTrxTransactionInformationPlanId" , errorUtil.getMessage("no_sign_agt"));
			}
			if(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent()!=null )
			{
				if(!(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent().equalsIgnoreCase("")))
				{
					if(policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId()== null || policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId().equalsIgnoreCase(""))
					{
						FacesUtils.addErrorMessage("policyAddTrxPolicyAddTrxTransactionInformationPlanId" , errorUtil.getMessage("no_plan"));
					}
					if(policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo().size()>0)
					{
						FacesUtils.addErrorMessage("policyAddTrxPolicyAddTrxTransactionInformationSigningAgent",errorUtil.getMessage("invalid_sign_agt"));
					}
					else if(policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId()!= null ) 
					{
						if(!(policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId().equalsIgnoreCase("")))
						{

							ServiceParam param = buildServiceParam();
							Producer request = (Producer)getBean("producer");
							request.setCompanyCode(getUserContext().getCompanyCode());
							request.setProducerId(DAOUtils.getJustifiedString(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent().trim(),10));
							try
							{
								Producer producer = ((DetailedSearchService)getService("detailedSearchService")).findProducer(param, request);
								if(producer==null)
								{
									FacesUtils.addErrorMessage("policyAddTrxPolicyAddTrxTransactionInformationSigningAgent",errorUtil.getMessage("CC58"));
								}
							}catch (DataAccessException e) {
								String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
								FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
							}
						
						}
					}
				}
			}	
			
			if(FacesUtils.hasErrorMessages())
				return false;
		}catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			saveMessages();
			return false;
		}
		
		return true;
	}
	
	/**
	 * Invoke the business service to perform the update.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public String updatePolicyAdd() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			policyAddTrx.setActionInd("R");
 			
// SHK
// 			policyAddTrx.setRecordType("R");
// SHK
 			/*ITSR- 33937; AR 160694 changes start*/
			String userName = "UNKNOWN";
	        try {
	            userName = getUserContext().getUserId().toUpperCase();
	            log.info("User Name in ProducerCorrectionCustomBackingBean - updatePolicyAdd() : "+ userName);
	        }
	        catch (Exception e) {
	            e.printStackTrace();
	        }
	        policyAddTrx.setOriginatorCode(userName);
	    
	        ProducerCorrectionService service = (ProducerCorrectionService)getService("producerCorrectionService");
			service.updatePolicyAddTransaction(param, policyAddTrx);
			
			RtrxModel rtrxModel = (RtrxModel)getBean("rtrxModel");
			rtrxModel.setCompanyCd(policyAddTrx.getCompanyCode());
			rtrxModel.setPolicyNum(DAOUtils.getJustifiedString(policyAddTrx.getPolicyNumber(), 15));
			rtrxModel.setAgentId(DAOUtils.getJustifiedString(policyAddTrx.getAgentId().trim(), 10));
			rtrxModel.setAgentProfile(policyAddTrx.getAgentProfile());
			rtrxModel.setTrxCd(policyAddTrx.getTrxCode());
			rtrxModel.setEffDtR(policyAddTrx.getOrigEffectiveDate());
			if (policyAddTrx.getOrigEffectiveDate() == null) {
				Calendar nullDate = Calendar.getInstance();
				nullDate.set(Calendar.YEAR, 1);
				nullDate.set(Calendar.MONTH, 0);
				nullDate.set(Calendar.DAY_OF_MONTH, 1);
				rtrxModel.setEffDtR(nullDate.getTime());
			}
			rtrxModel.setDtProcessed(policyAddTrx.getDateProcessed().intValue());
			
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
			rtrxModel.setErrArea(this.getErrorCode());
			rtrxModel.setTrxAmt(policyAddTrx.getTrxAmount());
			rtrxModel.setCovSeqNo(policyAddTrx.getCoverageSequenceNo());
			rtrxModel.setGroupProcessInd(policyAddTrx.getGroupProcessIndicator());
			rtrxModel.setOriginatorCd(userName);
			rtrxModel.setOnlineDelRevInd(policyAddTrx.getActionInd());
			
			service.updateTrxFromRtrx(rtrxModel, getUserContext());
			
			log.info("Originator_CD Value in DB updated ProducerCorrectionCustomBackingBean - updatePolicyAdd : "+ userName);
			/*ITSR- 33937; AR 160694 changes end*/
			
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
	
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
	public String deletePolicyAdd() {
		
		// delegate to business service for delete processing
 		try {
 			ServiceParam param = buildServiceParam();
 			policyAddTrx.setRecordType("D");
 			policyAddTrx.setActionInd("D");
 			ProducerCorrectionService service = (ProducerCorrectionService)getService("producerCorrectionService");
			service.deletePolicyAddTransaction(param, policyAddTrx);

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
 		
		return "success";
	}
	
	/**
	 * Invoke the business service to perform the update.
	 * 
	 * @return The JSF navigation ID to forward to. Returns 'failure' on error,
	 *         and 'success' on success.
	 */
	public String updateCoverageAdd() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			coverageAddTrx.setActionInd("R");
// SHK
// 			coverageAddTrx.setRecordType("R");
// SHK
 			/*ITSR- 33937; AR 160694 changes start*/
			String userName = "UNKNOWN";
	        try {
	            userName = getUserContext().getUserId().toUpperCase();
	            log.info("User Name in ProducerCorrectionCustomBackingBean - updateCoverageAdd : "+ userName);
	        }
	        catch (Exception e) {
	            e.printStackTrace();
	        }
	        coverageAddTrx.setOriginatorCode(userName);
	    
 			ProducerCorrectionService service = (ProducerCorrectionService)getService("producerCorrectionService");
			service.updateCoverageAddTransaction(param, coverageAddTrx);
			
			RtrxModel rtrxModel = (RtrxModel)getBean("rtrxModel");
			rtrxModel.setCompanyCd(coverageAddTrx.getCompanyCode());
			rtrxModel.setPolicyNum(DAOUtils.getJustifiedString(coverageAddTrx.getPolicyNumber(), 15));
			rtrxModel.setAgentId(DAOUtils.getJustifiedString(coverageAddTrx.getAgentId().trim(), 10));
			rtrxModel.setAgentProfile(coverageAddTrx.getAgentProfile());
			rtrxModel.setTrxCd(coverageAddTrx.getTrxCode());
			rtrxModel.setEffDtR(coverageAddTrx.getOrigEffectiveDate());
			if (coverageAddTrx.getOrigEffectiveDate() == null) {
				Calendar nullDate = Calendar.getInstance();
				nullDate.set(Calendar.YEAR, 1);
				nullDate.set(Calendar.MONTH, 0);
				nullDate.set(Calendar.DAY_OF_MONTH, 1);
				rtrxModel.setEffDtR(nullDate.getTime());
			}
			rtrxModel.setDtProcessed(coverageAddTrx.getDateProcessed().intValue());
			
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
			rtrxModel.setErrArea(this.getErrorCode());
			rtrxModel.setTrxAmt(coverageAddTrx.getTrxAmount());
			rtrxModel.setCovSeqNo(coverageAddTrx.getCoverageSequenceNo());
			rtrxModel.setGroupProcessInd(coverageAddTrx.getGroupProcessIndicator());
			rtrxModel.setOriginatorCd(userName);
			rtrxModel.setOnlineDelRevInd(coverageAddTrx.getActionInd());
			
			service.updateTrxFromRtrx(rtrxModel, getUserContext());
			
			log.info("Originator_CD Value in DB updated ProducerCorrectionCustomBackingBean - updateCoverageAdd : "+ userName);
			/*ITSR- 33937; AR 160694 changes end*/

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
	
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
	public String deleteCoverageAdd() {
		
		// delegate to business service for delete processing
 		try {
 			ServiceParam param = buildServiceParam();
 			coverageAddTrx.setRecordType("D");
 			coverageAddTrx.setActionInd("D");
 			ProducerCorrectionService service = (ProducerCorrectionService)getService("producerCorrectionService");
			service.deleteCoverageAddTransaction(param, coverageAddTrx);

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
 		
		return "success";
	}

	/**
	 * Method called to process the Submit button click event
	 */
	public String processSubmit() {
		String result = "";
		try
		{
			if(!validate())
				return "failure";
			if(trxCode.equalsIgnoreCase("gs") || trxCode.equalsIgnoreCase("Ngs") ||	trxCode.equalsIgnoreCase("gr"))
			{
// SHK
				if (getCvBatchCode()) {
					coverageAddTrx.setBatchCode("CV");
				}
// SHK
				if(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent() != null)
					coverageAddTrx.getCoverageAddTrxTransactionInformation().setSigningAgent(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent());
				if(policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId() != null)
					coverageAddTrx.getCoverageAddTrxTransactionInformation().setPlanId(policyAddTrx.getPolicyAddTrxTransactionInformation().getPlanId());
				if(policyAddTrx.getPolicyAddTrxTransactionInformation().getApplicationSignedDate() != null)
					coverageAddTrx.getCoverageAddTrxTransactionInformation().setApplicationSignedDate(policyAddTrx.getPolicyAddTrxTransactionInformation().getApplicationSignedDate());
				CoverageAddTrxTransactionInformationProducerInfo producerInfo = (CoverageAddTrxTransactionInformationProducerInfo)getBean("coverageAddTrxTransactionInformationProducerInfo") ;
				producerInfo.setLevel1AgentId("");
				producerInfo.setLevel1AgentProfile("");
				producerInfo.setCommissionPercent1st(0.0);
				producerInfo.setCommissionPercentRnl(0.0);
				producerInfo.setProductionPercent1st(0.0);
				producerInfo.setProductionPercentRnl(0.0);
				if(coverageAddTrx.getCoverageAddTrxTransactionInformation().getCoverageAddTrxTransactionInformationProducerInfo().size()==0)
				{
					for(int i=0;i<10;i++)
						coverageAddTrx.getCoverageAddTrxTransactionInformation().getCoverageAddTrxTransactionInformationProducerInfo().add(producerInfo);
				}
				result=updateCoverageAdd();
			}
			if(trxCode.equalsIgnoreCase("Ea") ||trxCode.equalsIgnoreCase("Nea") || trxCode.equalsIgnoreCase("Er"))
			{
// SHK
				if (getCvBatchCode()) {
					policyAddTrx.setBatchCode("CV");
				}
// SHK
				policyAddTrx.getPolicyAddTrxTransactionInformation().setSigningAgent(DAOUtils.getJustifiedString(policyAddTrx.getPolicyAddTrxTransactionInformation().getSigningAgent(), 10));
				PolicyAddTrxTransactionInformationProducerInfo producerInfo = (PolicyAddTrxTransactionInformationProducerInfo)getBean("policyAddTrxTransactionInformationProducerInfo");
				producerInfo.setLevel1AgentId("");
				producerInfo.setLevel1AgentProfile("");
				producerInfo.setCommissionPercent1st(0.0);
				producerInfo.setCommissionPercentRnl(0.0);
				producerInfo.setProductionPercent1st(0.0);
				producerInfo.setProductionPercentRnl(0.0);
				if(policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo().size()==0)
				{
					for(int i=0;i<10;i++)
						policyAddTrx.getPolicyAddTrxTransactionInformation().getPolicyAddTrxTransactionInformationProducerInfo().add(producerInfo);
				}
				//policyAddTrx.getPolicyAddTrxTransactionInformation().setApplicationSignedDate(policyAddTrx.getPolicyAddTrxTransactionInformation().getApplicationSignedDate());
				result=updatePolicyAdd();
			}
		}catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return "failure";
		}
		if(result.equalsIgnoreCase("failure"))
			return "PRODUCER_CORRECTION";
		else
		{
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
			((PPlusUserContext)getUserContext()).clearContext();
			((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_GENERAL);
			return eventPE;
		}
			
	}
	
	/**
	 * Method called to process the Delete button click event
	 */
	public String processDelete() 
	{
		if(trxCode.equalsIgnoreCase("gs") || trxCode.equalsIgnoreCase("Ngs") ||	trxCode.equalsIgnoreCase("gr"))
		{
			deleteCoverageAdd();
		}
		if(trxCode.equalsIgnoreCase("Ea") ||trxCode.equalsIgnoreCase("Nea") || trxCode.equalsIgnoreCase("Er"))
		{
			deletePolicyAdd();
		}
//		((PPlusUserContext)getUserContext()).clearContext();
//		((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_GENERAL);
		return "PRODUCER_CORRECTION";
	}
	
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		setInitialized(false);
//		FacesUtils.resetManagedBean("ProducerCorrectionBackingBean");
//		((PPlusUserContext)getUserContext()).clearContext();
//		((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_GENERAL);
		return "PRODUCER_CORRECTION";
	}

}
