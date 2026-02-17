package com.csc.fsg.life.webapp.pplus.financials;

import java.util.ArrayList;
import java.util.List;

import javax.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AcrModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PayeeModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.ProducerAccountsService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;
import com.csc.fsg.life.pplus.producer.bo.BalanceAdjustment;
import com.csc.fsg.life.pplus.producer.bo.FinancialMaintenance;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustment;
import com.csc.fsg.life.pplus.producer.copyobject.BalanceAdjustmentCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.FinancialMaintenanceCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.PreCalculatedAdjustmentCopyObject;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class ProdAdjustmentsCustomBackingBean extends
		ProdAdjustmentsBackingBean {

	private String cpyCode;
	private String agentId;
	AgentPersonal agentPersonal;
	FacesErrorUtil errorUtil;

	private Object pendingEventTrxObject;
	private Object errorEventTrxObject;
	private String pendingEventTrxCode;
	private String errorEventTrxCode;

	public ProdAdjustmentsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.financials.ProdAdjustmentsCustom");
	}

	/**
	 * @return the pendingEventTrxCode
	 */
	public String getPendingEventTrxCode() {
		return pendingEventTrxCode;
	}
	/**
	 * @param pendingEventTrxCode the pendingEventTrxCode to set
	 */
	public void setPendingEventTrxCode(String pendingEventTrxCode) {
		this.pendingEventTrxCode = pendingEventTrxCode;
	}
	/**
	 * @return the errorEventTrxCode
	 */
	public String getErrorEventTrxCode() {
		return errorEventTrxCode;
	}
	/**
	 * @param errorEventTrxCode the errorEventTrxCode to set
	 */
	public void setErrorEventTrxCode(String errorEventTrxCode) {
		this.errorEventTrxCode = errorEventTrxCode;
	}
	public Object getPendingEventTrxObject() { return pendingEventTrxObject; }
	public Object getErrorEventTrxObject() { return errorEventTrxObject; }
	
	public void setPendingEventTrxObject(Object trxObj) { pendingEventTrxObject = trxObj; }
	public void setErrorEventTrxObject(Object trxObj) { errorEventTrxObject = trxObj; }
	
	
	public void init() throws BusinessException {
		// Call framework first.
		if(isInitialized())
			return;
		
		super.init();

		if(FacesUtils.getSessionAttribute("selectedPanel")==null)
// SHK
			setSelectedPanel("balanceAdjustments");
// SHK
		else{
			setSelectedPanel((String)FacesUtils.getSessionAttribute("selectedPanel"));
			FacesUtils.removeSessionAttribute("selectedPanel");
		}

		PPlusUserContext context = (PPlusUserContext) getUserContext();
	
		if (getOperationPreCalc() == null)
			setOperationPreCalc("ADD");

		if (getOperationMain() == null)
			setOperationMain("ADD");

		if (getOperationBalAdj() == null)
			setOperationBalAdj("ADD");
		
		checkPendingErrorEvents();

		if (preCalculatedAdjustment == null) {
			preCalculatedAdjustment = (PreCalculatedAdjustment)getBean("preCalculatedAdjustment");
			preCalculatedAdjustment.init(getUserContext());
			setAgtIdCpyCd(context);
			setUpdateCheckAmtInd(true);
			setPaymentIndicator(true);
			setStatementIndicator(true);
			setAccountGenerationInd(true);
			preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().setOriginatorCode(context.getUserId());
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setPaidAgentLevelR("01");
		}
// SHK
		else {
			setPreCalcTaxState(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getStateCode());
		}
// SHK
		if(financialMaintenance==null){
			financialMaintenance = (FinancialMaintenance)getBean("financialMaintenance");
			financialMaintenance.init(getUserContext());
			setAgtIdCpyCd(context);
		}
		if(balanceAdjustment==null){
			balanceAdjustment =(BalanceAdjustment)getBean("balanceAdjustment");
			balanceAdjustment.init(getUserContext());
// SHK
			setAcctgGenerationInd(true);
// SHK
			setAgtIdCpyCd(context);
		}
		if (getOperationMain()!=null){
			if(!setFinMainAmounts())
				return;
		}
		if (getOperationBalAdj()!=null){
			setBalAdjAmounts();
		}
	}

	/**
	 * set agentId and company Code
	 * @param context
	 */
	private void setAgtIdCpyCd(PPlusUserContext context) {
		Producer p = context.getCurrentProducer();
		cpyCode = p.getCompanyCode();
		agentId = p.getProducerId();
	}
	
	/**
	 * check if the Pending/Error event
	 * data is to be rendered
	 */
	private void checkPendingErrorEvents() {
		if(getPendingEventTrxObject() != null || getErrorEventTrxObject() != null){
			renderPreCalcRendered(false);
			renderFinancialMaintenanceRendered(false);
			renderBalanceAdjustmentsRendered(false);
			
			if(getErrorEventTrxObject() != null){
// SHK 10/31/2011
				if (getErrorEventTrxCode() == null) {
					Object trxObj = getErrorEventTrxObject();
					if (trxObj instanceof PreCalculatedAdjustmentCopyObject) {
						setErrorEventTrxCode("cajx");
					} else if (trxObj instanceof FinancialMaintenanceCopyObject) {
						setErrorEventTrxCode("cai");
					} else if (trxObj instanceof BalanceAdjustmentCopyObject) {
						setErrorEventTrxCode("caj");
					}
				}
// SHK 10/31/2011
				if(getErrorEventTrxCode().equalsIgnoreCase("cajx"))
					preCalculatedAdjustment = (PreCalculatedAdjustment) getErrorEventTrxObject();
				else if(getErrorEventTrxCode().equalsIgnoreCase("cai"))
					financialMaintenance = (FinancialMaintenance) getErrorEventTrxObject();
				else if(getErrorEventTrxCode().equalsIgnoreCase("caj"))
					balanceAdjustment = (BalanceAdjustment) getErrorEventTrxObject();
			}else{
				if(getPendingEventTrxCode().equalsIgnoreCase("cajx"))
// SHK
				{
// SHK
					preCalculatedAdjustment = (PreCalculatedAdjustment) getPendingEventTrxObject();
// SHK
					try {
						preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().setRecordType("D");
					}
					catch (BusinessObjectException b) {
						// do nothing
					}
				}
// SHK
				else if(getPendingEventTrxCode().equalsIgnoreCase("cai"))
					financialMaintenance = (FinancialMaintenance) getPendingEventTrxObject();
				else if(getPendingEventTrxCode().equalsIgnoreCase("caj"))
// SHK
				{
// SHK
					balanceAdjustment = (BalanceAdjustment) getPendingEventTrxObject();
// SHK
					try {
						balanceAdjustment.setRecordType("D");
					}
					catch (BusinessObjectException b) {
						// do nothing
					}
				}
// SHK
			}
			if(preCalculatedAdjustment!=null){
				setSelectedPanel("preCalcAdjustments");
				renderPreCalcRendered(true);
				cpyCode = preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getCompanyCode();
				agentId = preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getAgentId();
				if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaymentIndicator().equals("Y"))
					setPaymentIndicator(true);
				else
					setPaymentIndicator(false);
				if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getStatementIndicator().equals("Y"))
					setStatementIndicator(true);
				else
					setStatementIndicator(false);
				if (preCalculatedAdjustment	.getPreCalculatedAdjustmentTransactionData().getUpdateCheckAmtInd().equals("Y"))
					setUpdateCheckAmtInd(true);
				else
					setUpdateCheckAmtInd(false);
				if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAcctgGenerationInd().equals("Y"))
					setAccountGenerationInd(true);
				else
					setAccountGenerationInd(false);
				
				setOperationPreCalc("UPDATE");
				setOperationMain("HIDE");
				setOperationBalAdj("HIDE");
				
			}else if(financialMaintenance !=null){
				setSelectedPanel("financialMaintenance");
				renderFinancialMaintenanceRendered(true);
				cpyCode = financialMaintenance.getCompanyCode();
				agentId = financialMaintenance.getAgentId();
				setOperationMain("UPDATE");
				setOperationPreCalc("HIDE");
				setOperationBalAdj("HIDE");
				
			}else{
				setSelectedPanel("balanceAdjustments");
				renderBalanceAdjustmentsRendered(true);
				cpyCode = balanceAdjustment.getCompanyCode();
				agentId = balanceAdjustment.getAgentId();
				
				if(balanceAdjustment.getAcctgGenerationInd().equals("Y"))
					setAcctgGenerationInd(true);
				else
					setAcctgGenerationInd(false);	
// SHK
				setTaxState(balanceAdjustment.getStateCode());
// SHK
				setOperationBalAdj("UPDATE");
				setOperationPreCalc("HIDE");
				setOperationMain("HIDE");
			}
		}
	}
	
	/**
	 * set Amounts for Financial Maintenance
	 * @return
	 * @throws BusinessObjectException
	 */
	private boolean setFinMainAmounts() 
		throws BusinessObjectException
	{
		try
		{
			ServiceParam param = buildServiceParam();
			InquiryRequest inquiryRequest;
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
			inquiryRequest.setCompanyCode(cpyCode);
			
			agentPersonal = (AgentPersonal)((ProducerTemplateAddInitService) getService("producerTemplateAddInitService")).inquireAgent(param, inquiryRequest);
			
			if (!agentPersonal.getAgentPersonalPayInformation().isEmpty())
			{
				AgentPersonalPayInformation apayInformation = agentPersonal.getAgentPersonalPayInformation().get(0);
				setPrimaryAccountBalance(apayInformation.getPrimaryAccountBalance());
			}
			else
			{
				setPrimaryAccountBalance(new Double(0d));
			}
			
			setAccountBalance1(agentPersonal.getAccountBalance1());
			setAccountBalance2(agentPersonal.getAccountBalance2());
			setAccountBalance(agentPersonal.getAgentPersonalDeferredCommissionArea().getAccountBalance());
		} 
		catch (BusinessException e) 
		{
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return false;
		} 
		catch (Exception e) 
		{
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return false;
		}
		finally
		{
			if (agentPersonal == null)
			{
				agentPersonal = (AgentPersonal) getBean("agentPersonal");
				agentPersonal.init(getUserContext());
			}
		}
		
		return true;
	}

	/**
	 * Set Amounts for Financial Maintenance.
	 */
	private void setBalAdjAmounts() 
	{
		if (agentPersonal == null)
		{
			setPrimaryAccountBalance0(new Double(0d));
			setAccountBalance10(new Double(0d));
			setAccountBalance20(new Double(0d));
			setAccountBalance0(new Double(0d));
		}
		else
		{
			if (!agentPersonal.getAgentPersonalPayInformation().isEmpty())
			{
				AgentPersonalPayInformation apayInformation = agentPersonal.getAgentPersonalPayInformation().get(0);
				setPrimaryAccountBalance0(apayInformation.getPrimaryAccountBalance());
			}
			else
			{
				setPrimaryAccountBalance0(new Double(0d));
			}
			
			setAccountBalance10(agentPersonal.getAccountBalance1());
			setAccountBalance20(agentPersonal.getAccountBalance2());
			setAccountBalance0(agentPersonal.getAgentPersonalDeferredCommissionArea().getAccountBalance());
		}
	}

	/**
	 * validate the PreCalc
	 * data
	 */
	private void validatePreCalc() {
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getEffectiveDate()== null || preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getEffectiveDate().equals(""))
			FacesUtils.addErrorMessage("mainform:preCalculatedAdjustmentPreCalculatedAdjustmentTrxCommonAreaKeyEffectiveDate",errorUtil.getMessage("missing_Date"));
		
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("") )
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceR",errorUtil.getMessage("missing_EarnSrc"));

		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionType()== null || preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionType().equals("") )
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceR",errorUtil.getMessage("missing_CommSrc"));

		if (!preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAgentAccountId().equals("") && !preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getAgentProfile().equals(""))
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataAgentAccountId",errorUtil.getMessage("invalid_AcctId_Prf"));

		if (!preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAgentAccountId().equals("") && preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getAgentProfile().equals("")){
			if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getProductGroup().equals("") && preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCompElementOrGroup().equals("")){
				FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataCompElementOrGroup",errorUtil.getMessage("missing_CmpElmt"));
			}
			
			if(!preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getProductGroup().equals("") && preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCompElementOrGroup().equals("")){
				FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataCompElementOrGroup" ,errorUtil.getMessage("missing_CmpElmt"));
			}
			
			if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getProductGroup().equals("") && !preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCompElementOrGroup().equals("")){
				FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataProductGroup" ,errorUtil.getMessage("missing_ProdGrp"));
			}

		}
			
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAgentAccountId().equals("") && !preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().getAgentProfile().equals("")){
			if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getProductGroup().equals("") && preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCompElementOrGroup().equals("")){
				FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataCompElementOrGroup" ,errorUtil.getMessage("missing_CmpElmt"));
			}
			if(!preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getProductGroup().equals("") && preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCompElementOrGroup().equals("")){
				FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataCompElementOrGroup" ,errorUtil.getMessage("missing_CmpElmt"));
			}
			
			if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getProductGroup().equals("") && !preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCompElementOrGroup().equals("")){
				FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataProductGroup" ,errorUtil.getMessage("missing_ProdGrp"));
			}
		}
		
		if(getAccountGenerationInd() && preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAccountNumber().equals("")){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataAccountNumber",errorUtil.getMessage("missing_AccNo"));
		}
		
		if( preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionType().equals("R")&& (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("15")||preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("16") ) ){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceR",errorUtil.getMessage("invalid_EarnSrc_CommTyp"));
		}
		
		if( preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration().equals(new Long(0)) ){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataPolicyDuration" ,errorUtil.getMessage("missing_PolDur"));
		}
		else if( (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration() > 99 || preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration() <1)  ){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataPolicyDuration",errorUtil.getMessage("invalid_PolDur"));
		}
		
		if( preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPreCalculatedAmount().equals(new Double(0.0)) ){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataPreCalculatedAmount",errorUtil.getMessage("missing_PreCalc"));
		}
		
		if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR()!= null && !preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("") ){
			if(new Long(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR()) > 10 && preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getBusinessCodeR().equals("")){
				FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceR",errorUtil.getMessage("invalid_EarnSrc_BusCde"));
			}
		}
		
		if( (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration() > 2 && preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration() <99) &&  (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("11")||preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("12") ) ){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceR",errorUtil.getMessage("invalid_EarnSrc_Dur0299"));
		}
		
		if( preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyDuration().equals(new Long(1)) &&  (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("13")||preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("14") ) ){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceR",errorUtil.getMessage("invalid_EarnSrc_Dur01"));
		}
		
// SHK
		if( preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevel()< 1 ||  preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevel()>99){
// SHK
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataPaidAgentLevelR",errorUtil.getMessage("invalid_PaidProdLvl"));
		}		
		else if( !preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevel().equals(new Long(1)) &&  preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("15")){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataPaidAgentLevelR",errorUtil.getMessage("invalid_EarnSrc15_PaidProdLvl"));
		}
		else if( preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevel().equals(new Long(1)) &&  preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getEarningsSourceR().equals("16")){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataPaidAgentLevelR",errorUtil.getMessage("invalid_EarnSrc16_PaidProdLvl"));
		}
		
		if (!preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentId().equals("") &&  preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentProfile().equals("")	){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataWritingAgentId",errorUtil.getMessage("C059"));
		}
		if (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentId().equals("") &&  !preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentProfile().equals("")	){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataWritingAgentId",errorUtil.getMessage("missing_WritProdId"));
		}
		if (!preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentId().equalsIgnoreCase("")&& !preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentProfile().equalsIgnoreCase("")){
			
			AcrModel acr = (AcrModel)getBean("acrModel");
			try {
				acr.init(getUserContext());
			} catch (BusinessObjectException e) {
				e.printStackTrace();
			}
			acr.setCompanyCode(getUserContext().getCompanyCode());
			acr.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
			acr.setAgentProfile(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getWritingAgentProfile());
			List<AcrModel> profileList = null;
			try 
			{
				profileList = ((ClassicSearchService)getService("classicSearchService")).selectListFromACR(acr, getUserContext());
			}
			catch (DataAccessException e) {
				String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			}
			
			if(profileList!=null&& profileList.size()==0){
				FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataWritingAgentId", errorUtil.getMessage("invalid_WritProdId"));
			}
		}
				
		if( (preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionRate() > 100.000 || preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getCommissionRate() <0.000)  ){
			FacesUtils.addErrorMessage("preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataCommissionRate",errorUtil.getMessage("invalid_CommRate"));
		}
	}

	/**
	 * validate the Financial Maintenance
	 * data
	 */
	private void validateFinMain() {
		if(financialMaintenance.getEffectiveDate()==null || financialMaintenance.getEffectiveDate().toString().trim().length() == 0)
			FacesUtils.addErrorMessage("mainform:financialMaintenanceEffectiveDate",errorUtil.getMessage("missing_Date"));

		int emptyFieldCount=0;

		if(financialMaintenance.getPrimaryAccount().compareTo(0.0D)==0)
			if(!getZeroField().contains("financialMaintenancePrimaryAccount"))
				emptyFieldCount++;
		if(financialMaintenance.getSecondary1Account().compareTo(0.0D)==0)
			if(!getZeroField().contains("financialMaintenanceSecondary1Account"))
				emptyFieldCount++;
		if (financialMaintenance.getSecondary2Account().compareTo(0.0D)==0)
			if(!getZeroField().contains("financialMaintenanceSecondary2Account"))
				emptyFieldCount++;
		if (financialMaintenance.getDeferredAccount().compareTo(0.0D)==0)
			if(!getZeroField().contains("financialMaintenanceDeferredAccount"))
				emptyFieldCount++;
		if(emptyFieldCount>2){			//if there are more than 2 empty fields
			errorUtil.addBundleMessage("missing_Amt");
			return;
		}	
		
		//All changed amounts must add up to 0
		double netChange = new Double("0");
		if(!financialMaintenance.getPrimDbCrCode().equalsIgnoreCase("")){
			if(financialMaintenance.getPrimDbCrCode().equalsIgnoreCase("D"))	//Debit
				netChange -= financialMaintenance.getPrimaryAccount().doubleValue();
			else																//Credit	
				netChange += financialMaintenance.getPrimaryAccount().doubleValue();
		}
		if(!financialMaintenance.getSec1DbCrCode().equalsIgnoreCase("")){
			if(financialMaintenance.getSec1DbCrCode().equalsIgnoreCase("D"))	//Debit
				netChange -= financialMaintenance.getSecondary1Account().doubleValue();
			else																//Credit	
				netChange += financialMaintenance.getSecondary1Account().doubleValue();
		}
		if(!financialMaintenance.getSec2DbCrCode().equalsIgnoreCase("")){
			if(financialMaintenance.getSec2DbCrCode().equalsIgnoreCase("D"))	//Debit
				netChange -= financialMaintenance.getSecondary2Account().doubleValue();
			else																//Credit	
				netChange += financialMaintenance.getSecondary2Account().doubleValue();
		}
		if(!financialMaintenance.getDeffDbCrCode().equalsIgnoreCase("")){
			if(financialMaintenance.getDeffDbCrCode().equalsIgnoreCase("D"))	//Debit
				netChange -= financialMaintenance.getDeferredAccount().doubleValue();
			else																//Credit	
				netChange += financialMaintenance.getDeferredAccount().doubleValue();
		}
		
		if(new Double(netChange).compareTo(0.0D)!=0)
			errorUtil.addBundleMessage("C207");
	}

	/**
	 * validate the Balance Adj
	 * data
	 */
	private void validateBalAdj() {
		
		if(balanceAdjustment.getAccountAffected().equals("ASSN") && (balanceAdjustment.getAssigneeTaxNumber().trim().equals(""))){
			FacesUtils.addErrorMessage("balanceAdjustmentAssigneeTaxNumber" ,errorUtil.getMessage("missing_AssgTaxId"));
		}
		
		if( balanceAdjustment.getEffectiveDate() == null) {
			FacesUtils.addErrorMessage("mainform:balanceAdjustmentEffectiveDate" ,errorUtil.getMessage("missing_Date"));
		}
		if((balanceAdjustment.getCheckDate() != null) &&  balanceAdjustment.getCheckNumber().equals("")) {
	        FacesUtils.addErrorMessage("balanceAdjustmentCheckNumber" ,errorUtil.getMessage("missing_ChkNo"));
		}
		if((!balanceAdjustment.getCheckNumber().equals("")) && (balanceAdjustment.getCheckDate() == null)){
            FacesUtils.addErrorMessage("mainform:balanceAdjustmentCheckDate" ,errorUtil.getMessage("missing_ChkDte"));
		}

		if(balanceAdjustment.getAccountAffected().equals("")){
            FacesUtils.addErrorMessage("balanceAdjustmentAccountAffected" ,errorUtil.getMessage("missing_Acct"));
		}
		
		if(balanceAdjustment.getAdjustmentAmount().equals(new Double(0.0))){
            FacesUtils.addErrorMessage("balanceAdjustmentAdjustmentAmount" ,errorUtil.getMessage("missing_AdjAmt"));
// SHK
		} else if (balanceAdjustment.getAdjustmentAmount().doubleValue() > 50000.0d) {
			FacesUtils.addErrorMessage("balanceAdjustmentAdjustmentAmount", errorUtil.getMessage("amount_Too_Big"));
// SHK
		}
		
		if(balanceAdjustment.getAdjustmentAmount().isNaN()){
            FacesUtils.addErrorMessage("balanceAdjustmentAdjustmentAmount" ,errorUtil.getMessage("invalid_Amt"));
		}
		
		if(balanceAdjustment.getEarningsSourceR()== null ||balanceAdjustment.getEarningsSourceR().equals("") ){
            FacesUtils.addErrorMessage("balanceAdjustmentEarningsSourceR" ,errorUtil.getMessage("missing_EarnSrc"));
		}
		
		if(getAcctgGenerationInd()){
			if(balanceAdjustment.getOffsetAccountNumber().equals(""))
            FacesUtils.addErrorMessage("balanceAdjustmentOffsetAccountNumber" ,errorUtil.getMessage("missing_AccNo"));
		}else if(!balanceAdjustment.getOffsetAccountNumber().equals("") ){
            FacesUtils.addErrorMessage("balanceAdjustmentOffsetAccountNumber" ,errorUtil.getMessage("invalid_AcctNo"));
		}
		
		if(balanceAdjustment.getEarningsSourceR()!= null && !balanceAdjustment.getEarningsSourceR().equals("") ){
			if(new Long(balanceAdjustment.getEarningsSourceR()) > 9 && balanceAdjustment.getBusinessCodeR().equals("")){
				FacesUtils.addErrorMessage("balanceAdjustmentBusinessCodeR" ,errorUtil.getMessage("missing_BusCde"));
			}
		}
		 		
		if( balanceAdjustment.getDebitCreditCode()== null || balanceAdjustment.getDebitCreditCode().equals("")){
            FacesUtils.addErrorMessage("balanceAdjustmentDebitCreditCode" ,errorUtil.getMessage("missing_DebCredInd"));
		}
// SHK 11/14/2011 120723
		try {
			if (balanceAdjustment.getDebitCreditCode().equalsIgnoreCase("C")) {
				if (balanceAdjustment.getAccountAffected().equals("SEC1")) {
					if (balanceAdjustment.getAdjustmentAmount() > agentPersonal.getAccountBalance1()) {
						FacesUtils.addErrorMessage("ACCOUNT BALANCE CAN'T BE POSITIVE");
					}
				} else if (balanceAdjustment.getAccountAffected().equals("SEC2")) {
					if (balanceAdjustment.getAdjustmentAmount() > agentPersonal.getAccountBalance2()) {
						FacesUtils.addErrorMessage("ACCOUNT BALANCE CAN'T BE POSITIVE");
					}
				}
			}
		}
		catch (Throwable t) {
			// do nothing
		}
// SHK 11/14/2011 120723
// SHK 04/20/2012 126671
		if ((balanceAdjustment.getEarningsSourceR() != null) && (!balanceAdjustment.getEarningsSourceR().equals("09"))
		 && (balanceAdjustment.getAccountAffected().equals("ASSN"))) {
			FacesUtils.addErrorMessage("balanceAdjustmentEarningsSourceR", "Assignee Adjustment not allowed for this earnings code");
		}
// SHK 04/20/2012 126671
	}

	/**
	 * manipulate the PreCalc
	 * data before submit 
	 */
	private void preSubmitHookPreCalc() throws BusinessException {

		if (getPaymentIndicator())
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setPaymentIndicator("Y");
		else
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setPaymentIndicator("N");
		if (getStatementIndicator())
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setStatementIndicator("Y");
		else
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setStatementIndicator("N");
		if (getUpdateCheckAmtInd())
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setUpdateCheckAmtInd("Y");
		else
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setUpdateCheckAmtInd("N");
		if (getAccountGenerationInd())
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setAcctgGenerationInd("Y");
		else
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setAcctgGenerationInd("N");
		
		if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevelR().length()<2)
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setPaidAgentLevelR("0" + preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPaidAgentLevelR());
				
// SHK
//		String tempAccounntNumber = preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getAccountNumber();
//		preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setAccountNumber(DAOUtils.getJustifiedString(tempAccounntNumber.trim(), 15));
// SHK
		if(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyNumber()!=null){
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setPolicyNumber(DAOUtils.getJustifiedString(preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().getPolicyNumber(), 15));
			} 	
	}
	
	/**
	 * manipulate the BalAdj
	 * data before submit 
	 */
	private void preSubmitHookBalAdj() throws BusinessException{
		
		balanceAdjustment.setDecreaseTaxInc("N");
		
		if(getAcctgGenerationInd())
			balanceAdjustment.setAcctgGenerationInd("Y");
		else
			balanceAdjustment.setAcctgGenerationInd("N");
// SHK
		balanceAdjustment.setStateCode(getTaxState());
// SHK
	}

	/**
	 * delete the 
	 * data after submit 
	 */
	public String processDelete(){
		boolean processed=true;
		if(getSelectedPanel().equalsIgnoreCase("preCalcAdjustments")){
			processed = processPreCalcDelete();
		}else if(getSelectedPanel().equalsIgnoreCase("financialMaintenance")){
			processed = processFinMainDelete();
		}else{
			processed = processBalAdjDelete();
		}
	
		if(processed)
			((PPlusUserContext)getUserContext()).setProdAdjFromPending_ErrorEvent(false);
		
		return "PRODADJUSTMENT";
	}
	
	/**
	 * delete the PreCalc
	 * data after submit 
	 */
	private boolean processPreCalcDelete() {
		try {
			preCalculatedAdjustment = (PreCalculatedAdjustment) getPendingEventTrxObject();
			preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().setTrxCode("CAJX");
			preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().setActionInd("D");
			return deletePreCalc();
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return false;
		}
	}
	
	/**
	 * delete the Financial Maintenance
	 * data after submit 
	 */
	private boolean processFinMainDelete() {
		try {
 			financialMaintenance = (FinancialMaintenance) getPendingEventTrxObject();
 			financialMaintenance.setTrxCode("CAI");
 			financialMaintenance.setRecordType("D");
 			financialMaintenance.setActionInd("D");

			return deleteFinMain();
		 } catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return false;
		}
	 }

	/**
	 * delete the BalAdj
	 * data after submit 
	 */
	private boolean processBalAdjDelete() {
		try {
 			balanceAdjustment = (BalanceAdjustment) getPendingEventTrxObject();
 			balanceAdjustment.setTrxCode("CAJ");
 			balanceAdjustment.setActionInd("D");

			return deleteBalAdj();
		 } catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return false;
		}
	 }

	/**
	 * Build list of choices for preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataAgentAccountId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPreCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataAgentAccountIdOptions() {
		ProdfaModel prodfa = (ProdfaModel)getBean("prodfaModel");
		prodfa.setCompanyCode(cpyCode);
		prodfa.setProducerId(DAOUtils.getJustifiedString(agentId, 10));
		ProducerAccountsService ProducerAccountsService = (ProducerAccountsService)getService("producerAccountsService");
		List<ProdfaModel> accountList = ProducerAccountsService.selectListFromPRODFA(prodfa, getUserContext());

		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem(" ", " "));
		for (int i = 0; i < accountList.size(); i++) {
			ProdfaModel prodfaModel = (ProdfaModel) accountList.get(i);
			if (prodfaModel.getAgtAcctId() != null) {
				String coreValues = prodfaModel.getAgtAcctId();
				String displayValue = prodfaModel.getAgtAcctId();
				selectItemsList.add(new SelectItem(coreValues, displayValue));
			}
		}

		return selectItemsList;
	}

	/**
	 * Build list of choices for preCalculatedAdjustmentPreCalculatedAdjustmentTrxCommonAreaKeyAgentProfile.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPreCalculatedAdjustmentPreCalculatedAdjustmentTrxCommonAreaKeyAgentProfileOptions() {
		AcrModel acr = (AcrModel) getBean("acrModel");
		acr.setCompanyCode(cpyCode);
		acr.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		List<AcrModel> profileList = null;
		try 
		{
			profileList = ((ClassicSearchService)getService("classicSearchService")).selectListFromACR(acr, getUserContext());
		}
		catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
		//List<AcrModel> profileList = acrDAO.selectListFromACR(acr);

		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem(" ", " "));
		for (int i = 0; i < profileList.size(); i++) {
			AcrModel acrModel = (AcrModel) profileList.get(i);
			if (acrModel.getAgentProfile() != null) {
				String coreValues = acrModel.getAgentProfile();
				String displayValue = acrModel.getAgentProfile();
				selectItemsList.add(new SelectItem(coreValues, displayValue));
			}
		}
		
		return selectItemsList;
	}

	/**
	 * Build list of choices for balanceAdjustmentAssigneeTaxNumber.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBalanceAdjustmentAssigneeTaxNumberOptions()
	{
		PayeeModel payee = (PayeeModel)getBean("payeeModel");
		payee.setCompanyCode(cpyCode);
		payee.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
		
		List<PayeeModel> payeeList =null;
		try 
		{
			payeeList = getProdAdjustmentsService().inquirePAYEE(payee, getUserContext());
		}
		catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
	
		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		for (int i = 0; i < payeeList.size(); i++) {
			PayeeModel pAYEEModel = (PayeeModel) payeeList.get(i);
			if(pAYEEModel.getPayeeTaxId() != null && pAYEEModel.getPayeeStatus().equalsIgnoreCase("A"))
			{
			String coreValues = pAYEEModel.getPayeeTaxId();
			String displayValue = pAYEEModel.getPayeeTaxId();
			selectItemsList.add(new SelectItem(coreValues, displayValue));
			}
		}
		selectItemsList.add(new SelectItem("", ""));
		return selectItemsList;
	}

	/**
	 * reset the page
	 * @return
	 */
	public String processCancel() {

		FacesUtils.resetManagedBean("ProdAdjustmentsBackingBean");

		return "PRODADJUSTMENT";
	}
	
	/**
	 * add/update the data 
	 * after submit 
	 */
	public String processSubmit() {
		boolean processed=true;
		if(getSelectedPanel().equalsIgnoreCase("preCalcAdjustments")){
			processed = processPreCalcSubmit();
		}else if(getSelectedPanel().equalsIgnoreCase("financialMaintenance")){
			processed = processFinMainSubmit();
		}else{
			processed = processBalAdjSubmit();
		}

		if(processed){
			FacesUtils.setSessionAttribute("selectedPanel", getSelectedPanel());
			FacesUtils.resetManagedBean("ProdAdjustmentsBackingBean");
			((PPlusUserContext)getUserContext()).setProdAdjFromPending_ErrorEvent(false);
		}
		
		return "PRODADJUSTMENT";
	}
	
	/**
	 * add/update the PreCalc
	 * data after submit 
	 */
	private boolean processPreCalcSubmit() {
// SHK
		try {
			preCalculatedAdjustment.getPreCalculatedAdjustmentTransactionData().setStateCode(getPreCalcTaxState());
		} catch (BusinessObjectException boe) {
			// do nothing
		}
// SHK
			validatePreCalc();
			if(FacesUtils.hasErrorMessages())
				return false;
			try {
				preSubmitHookPreCalc();
				preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().setTrxCode("CAJX");
				if (getOperationPreCalc().equals("ADD")) {
					preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().setCompanyCode(cpyCode);
					preCalculatedAdjustment.getPreCalculatedAdjustmentTrxCommonAreaKey().setAgentId(DAOUtils.getJustifiedString(agentId, 10));
					preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().setActionInd("A");
					return addPreCalc();
				} else {
					preCalculatedAdjustment.getPreCalculatedAdjustmentHeaderInfo().setActionInd("R");
					return updatePreCalc();
				}
			} catch (Exception e) {
				e.printStackTrace();

				String message = "Error ocurred while processing: "
						+ e.getMessage();
				FacesUtils.addErrorMessage(message);
				return false;
			}		
	}

	/**
	 * add/update the Financial Maintenance
	 * data after submit 
	 */
	private boolean processFinMainSubmit() {
		
		try {			
			validateFinMain();
			if(FacesUtils.hasErrorMessages())
				return false;
			
			financialMaintenance.setTrxCode("CAI");

			if (getOperationMain().equals("ADD")){
	 			financialMaintenance.setCompanyCode(cpyCode);
	 			financialMaintenance.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
	 			financialMaintenance.setReversalCode("");
	 			financialMaintenance.setActionInd("A");
				return addFinMain();			
			}else{
	 			financialMaintenance.setRecordType("D");
	 			financialMaintenance.setActionInd("R");
	 			return updateFinMain();
			}
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return false;
		}
	}
	
	/**
	 * add/update the BalAdj
	 * data after submit 
	 */
	private boolean processBalAdjSubmit() {
		
		validateBalAdj();
		if(FacesUtils.hasErrorMessages())
			return false; 
		
		try {
			preSubmitHookBalAdj();

			balanceAdjustment.setTrxCode("CAJ");
			if (getOperationBalAdj().equals("ADD")){
	 			balanceAdjustment.setCompanyCode(cpyCode);
	 			balanceAdjustment.setAgentId(DAOUtils.getJustifiedString(agentId, 10));
	 			balanceAdjustment.setActionInd("A");
	 			return addBalAdj();
			}else{
	 			balanceAdjustment.setActionInd("R");
				return updateBalAdj();
			}
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return false;
		}
	}

	/**
	 * Invoke the business service to perform the add.
	 * @return  'false' on 
	 * error, and 'true' on success.
	 */
	private boolean addFinMain() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getProdAdjustmentsService().addFinMain(param, financialMaintenance);
			
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("add_pending"));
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
	
	/**
	 * Invoke the business service to perform the update.
	 * @return  'false' on 
	 * error, and 'true' on success.
	 */
	private boolean updateFinMain() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getProdAdjustmentsService().updateFinMain(param, financialMaintenance);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal_Processed"));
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

	/**
	 * Invoke the business service to perform the delete.
	 * @return  'false' on 
	 * error, and 'true' on success.
	 */
	private boolean deleteFinMain() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getProdAdjustmentsService().deleteFinMain(param, financialMaintenance);
			
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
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

	/**
	 * Invoke the business service to perform the add.
	 * @return  'false' on 
	 * error, and 'true' on success.
	 */
	private boolean addPreCalc() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getProdAdjustmentsService().addPreCalc(param, preCalculatedAdjustment);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("add_pending"));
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

	/**
	 * Invoke the business service to perform the update.
	 * @return  'false' on 
	 * error, and 'true' on success.
	 */
	private boolean updatePreCalc() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getProdAdjustmentsService().updatePreCalc(param, preCalculatedAdjustment);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
	
	 		FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Record_Updated"));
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

	/**
	 * Invoke the business service to perform the delete for Pre Calc.
	 * @return  'false' on 
	 * error, and 'true' on success.
	 */
	private boolean deletePreCalc() {
		
		// delegate to business service for delete processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getProdAdjustmentsService().deletePreCalc(param, preCalculatedAdjustment);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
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
	
	/**
	 * Invoke the business service to perform the add.
	 * @return  'false' on 
	 * error, and 'true' on success.
	 */
	private boolean addBalAdj() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getProdAdjustmentsService().addBalAdj(param, balanceAdjustment);
			
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("add_pending"));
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
	
	/**
	 * Invoke the business service to perform the update.
	 * @return  'false' on 
	 * error, and 'true' on success.
	 */
	private boolean updateBalAdj() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getProdAdjustmentsService().updateBalAdj(param, balanceAdjustment);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("Reversal_Processed"));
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

	/**
	 * Invoke the business service to perform the delete
	 * @return 'false' on 
	 * error, and 'true' on success.
	 */
	private boolean deleteBalAdj() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			getProdAdjustmentsService().deleteBalAdj(param, balanceAdjustment);
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("deletion_pending"));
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