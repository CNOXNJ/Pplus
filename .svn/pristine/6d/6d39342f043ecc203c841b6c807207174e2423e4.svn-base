package com.csc.fsg.life.webapp.pplus.producer;

import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.ApayModel;
import com.csc.fsg.life.pplus.arch.bo.ApayModelImpl;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.NpadModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.PendingPayService;
import com.csc.fsg.life.pplus.arch.service.ProducerSummaryService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalMiscellaneousDeductions;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecords;
import com.csc.fsg.life.pplus.producer.bo.ProducerSummaryRecord;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;


/**
 **/
public class ProducerSummaryCustomBackingBean
	extends ProducerSummaryBackingBean
{
	private Producer producer ;
	
	public void init()
		throws BusinessException
	{
		if(isInitialized())
			return ;
		
		// Call framework first.
		super.init();

		// Populate presentation-only fields via context.
		producer = ((PPlusUserContext)getUserContext()).getCurrentProducer();
		populatePageElements();

	}	
	
	private void populatePageElements()
	{
		// Inquire ACR
		AcrModel acrModel = (AcrModel)getBean("acrModel");
		acrModel.setCompanyCode(getUserContext().getCompanyCode());
		acrModel.setAgentId(DAOUtils.getJustifiedString(producer.getProducerId().trim(), 10));
		List<AcrModel> acrRecords = null;
		
		try 
		{
			acrRecords = ((ClassicSearchService)getService("classicSearchService")).selectListFromACR(acrModel, getUserContext());
		}
		catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
		
		// Inquire NPAD
		NpadModel npadModel = (NpadModel)getBean("npadModel");
		npadModel.setAgentId(DAOUtils.getJustifiedString(producer.getProducerId().trim(), 10));
		List<NpadModel> npadRecords = null;
		
		try 
		{
			npadRecords = getProducerSummaryService().inquireNPAD(npadModel, getUserContext());
		}
		catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
		
		
		ServiceParam param = buildServiceParam();
		AgentPersonal agentPersonal = (AgentPersonal)getBean("agentPersonal");
		ProducerPaymentRecords producerPaymentRecords = (ProducerPaymentRecords)getBean("producerPaymentRecords");
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		
		try {
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(producer.getProducerId().trim(), 10));
			
			agentPersonal = (AgentPersonal)((ProducerTemplateAddInitService)getService("producerTemplateAddInitService")).inquireAgent(param, inquiryRequest);
			
			inquiryRequest.setAgentType("A");
			inquiryRequest.setHistoryAgentId(DAOUtils.getJustifiedString(producer.getProducerId().trim(), 10));
// SHK
//			producerPaymentRecords = (ProducerPaymentRecords)((PendingPayService)getService("pendingPayService")).inquire(param, inquiryRequest);
			ApayModel model = new ApayModelImpl();
			model.setCompanyCd(getUserContext().getCompanyCode());
			model.setPaidAgentId(DAOUtils.getJustifiedString(producer.getProducerId().trim(), 10));
			ApayModel result = (ApayModel)((PendingPayService) getService("pendingPayService")).getNetPayAmount(model, getUserContext());
			pendingPayBalance = result.getAmtPaid(); 
// SHK
		} catch (BusinessException e) {
			for (Iterator iterator = e.getMessages().iterator(); iterator.hasNext();) {
				BusinessMessage messageObj = (BusinessMessage) iterator.next();
// SHK
				if ((messageObj.getCode() == null) || (!messageObj.getCode().equalsIgnoreCase("C567")))
// SHK
					FacesUtils.addErrorMessage(messageObj.getMessage());
			}
		}
		
		if(agentPersonal.getSexCode().equalsIgnoreCase("E"))
		{
			producerName = agentPersonal.getCorporateName();
			taxID = agentPersonal.getCorpTaxNumber() + agentPersonal.getCorpTaxSuffix(); 
		}
		else if(agentPersonal.getSexCode().equalsIgnoreCase("M") || agentPersonal.getSexCode().equalsIgnoreCase("F"))
		{
			producerName = agentPersonal.getFirstName() +" "+ agentPersonal.getMiddleName() +" "+ agentPersonal.getLastName();
			taxID = agentPersonal.getTaxNumber() + agentPersonal.getTaxSuffix() ;
		}
			
		calculateEarnings();
		
		primAccountBalance = agentPersonal.getAgentPersonalPayInformation().get(0).getPrimaryAccountBalance();
		pendingAdjustments = agentPersonal.getPendPrimAcctAdjustments();
// SHK
//		if(producerPaymentRecords.getNetPendPayBal().trim().length() != 0)
//			pendingPayBalance = new Double(producerPaymentRecords.getNetPendPayBal());
//		else
//			pendingPayBalance = new Double(0);
// SHK
		deferredAccountBalance = agentPersonal.getAgentPersonalDeferredCommissionArea().getAccountBalance();
		outstandingAdvanceBalance = calculateOutstandingAdvanceBalance(agentPersonal);
		deficitAccount1Balance = agentPersonal.getAccountBalance1();
		deficitAccount2Balance = agentPersonal.getAccountBalance2();
		assignmentsInd = agentPersonal.getPayeeInd().equalsIgnoreCase("Y") ? "Y" : "N" ;
		
		if(agentPersonal.getAgentPersonalAchievementArea().size() > 0)
			achievementsInd = "Y" ;
		else
			achievementsInd = "N" ;
		
		if(npadRecords.size() > 0)
			notesInd = "Y" ;
		else
			notesInd = "N" ;
		
		deductionsInd = "N" ;
		int today = DateHelper.toInt(new Date());
		for (Iterator<AgentPersonalMiscellaneousDeductions> i = agentPersonal.getAgentPersonalMiscellaneousDeductions().iterator(); i.hasNext();)
		{
			AgentPersonalMiscellaneousDeductions deduction = i.next();
			int deductionBeginDate = DateHelper.toInt(deduction.getBeginDeductionDate());
// SHK
			int deductionEndDate = Integer.MAX_VALUE;
			if (deduction.getEndDeductionDate() != null) {
				deductionEndDate = DateHelper.toInt(deduction.getEndDeductionDate());
			}
// SHK
			if (today >= deductionBeginDate && today < deductionEndDate)
			{
				deductionsInd = "Y";
				break;
			}
		}
		
		distProcessingUsageInd = "N" ;
		for (Iterator<AcrModel> iterator = acrRecords.iterator(); iterator.hasNext();) {
			AcrModel acrObj = iterator.next();
			if(acrObj.getDistTableId().trim().length() > 0)
				distProcessingUsageInd = "Y" ;
		}
		
	}
	
	private void calculateEarnings()
	{	
		ServiceParam param = buildServiceParam();
		InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
		try {
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(producer.getProducerId().trim(), 10));
			inquiryRequest.setTranslNumber("");
			ProducerSummaryRecord summaryRecord;
			try {
				summaryRecord = (ProducerSummaryRecord)((ProducerSummaryService)getService("producerSummaryService")).inquireProducerSummaryRecord(param, inquiryRequest);
				if(summaryRecord!=null)
				{
					for(int i=0;i<summaryRecord.getProducerSummaryRecordFinancialAmounts().size();i++)
						{if(summaryRecord.getProducerSummaryRecordFinancialAmounts().get(i).getFinancialAmountType().equalsIgnoreCase("1000500019"))
							currentYearEarnings=summaryRecord.getProducerSummaryRecordFinancialAmounts().get(i).getFinancialAmount();
					if(summaryRecord.getProducerSummaryRecordFinancialAmounts().get(i).getFinancialAmountType().equalsIgnoreCase("1000500020"))
						priorYearEarnings=summaryRecord.getProducerSummaryRecordFinancialAmounts().get(i).getFinancialAmount();
						}
				}
				
			} catch (BusinessException e) {
				FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
			
			
		}
		
		 catch (BusinessObjectException e) {
			 FacesUtils.addErrorMessage(e.getMessage());
				e.printStackTrace();
			}
	}
		
	/**
	 * @return Net value of outstanding advance balance.
	 */
	private Double calculateOutstandingAdvanceBalance(AgentPersonal producer)
	{
		double balance = 0d;
		
		balance += producer.getAdvanceBalance().doubleValue();
		balance += producer.getPendingAdvanceBalance().doubleValue();
		balance -= producer.getPendingAdvanceCredits().doubleValue();

		return new Double(balance);
	}
	
}
