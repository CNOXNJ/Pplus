package com.csc.fsg.life.webapp.pplus.producer;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.faces.model.SelectItem;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.util.DateHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;
import com.csc.fsg.life.pplus.arch.bo.CompfaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.PfcfModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfaModelImpl;
import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModelImpl;
import com.csc.fsg.life.pplus.arch.service.CompanyFinancialAccountService;
import com.csc.fsg.life.pplus.arch.service.ProducerAccountsService;
import com.csc.fsg.life.pplus.arch.service.ProducerInqChgDelService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.biz.audit.AuditManager;
import com.csc.fsg.life.pplus.biz.audit.PPlusBaseBusinessObject;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;
import com.csc.fsg.life.webapp.pplus.financials.ProducerAccountsBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class ProducerAccountsCustomBackingBean  extends
	ProducerAccountsBackingBean  {

	private String agentId ;
	ProdfaModel prodfaModelPrev = (ProdfaModel)getBean("prodfaModel");
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerAccountsCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerAccountsCustom");
	}
	
	public void init() throws BusinessException {
		if(isInitialized()){
			return ;
		}

		super.init();
		
		agentId = ((PPlusUserContext) getUserContext()).getCurrentProducer().getProducerId();
		setSelectedPanel("producerBalances");
		initializeFinancialAccountIndexPage();
		initializeProducerFinancialBalances();
		
	}

	private void initializeFinancialAccountIndexPage()
	{
		renderFinancialAccountIndex(true);
		renderFinancialAccountMaintenance(false);
		
		ProdfacompfaModel prodfacompfa = (ProdfacompfaModel)getBean("prodfacompfaModel") ;
		prodfaModel = (ProdfaModel)getBean("prodfaModel");
		
		prodfacompfa.setProducerID(agentId);
		prodfacompfa.setCompanyCode(getUserContext().getCompanyCode());
		setAddAccountId("");
		try{
			prodfacompfaModel= ((ProducerAccountsService) getService("producerAccountsService")).selectProdFinancialAccAddIndexValues(prodfacompfa, getUserContext());
		}
		catch (DataAccessException e) {
			String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
	}
	
	private void initializeFinancialAccountMaintPage()
	{
		ProdfacompfaModel selObj = getProdfacompfaModelSelectedObject();
		
		prodfaModel = (ProdfaModel)getBean("prodfaModel") ;
		prodfaModel.setCompanyCode(getUserContext().getCompanyCode());
	
		if (operation.equalsIgnoreCase("UPDATE") && selObj != null) { 
			//update
			prodfaModel.setTemplateInd(selObj.getTemplateIndicator());
			prodfaModel.setProducerId(agentId);
			prodfaModel.setAgtAcctId(selObj.getAgentAccountId());
			
			List<ProdfaModel> prodfaList = ((ProducerAccountsService) getService("producerAccountsService")).selectListFromPRODFA(prodfaModel, getUserContext());
			if (prodfaList.size() > 0) {
				prodfaModel = prodfaList.get(0);
				prodfaModelPrev = new ProdfaModelImpl(prodfaModel);
				prodfaModelPrev.setUserContext(getUserContext());
			}
			acctAbrevDescrip = selObj.getAccountAbbrDescription();
	
		} else { 
			//add 
			prodfaModel.setAgtAcctId(getAddAccountId());
			prodfaModel.setProducerId(agentId);
			prodfaModel.setTemplateInd("N");
			prodfaModel.setTemplateName("");
			populateCompanyDefaults(getUserContext());
		}
	}
	
	private void initializeProducerFinancialBalances()
	{
		try {
			ServiceParam param = buildServiceParam();
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentId.trim(), 10));

			agentPersonal = (AgentPersonal) ((ProducerTemplateAddInitService)getService("producerTemplateAddInitService")).inquireAgent(param, inquiryRequest);
			
			if(agentPersonal!=null){
				AgentPersonalPayInformation payInfo= (AgentPersonalPayInformation) agentPersonal.getAgentPersonalPayInformation().get(0);
				if(payInfo!=null){
					agentPersonalPayInformation= (AgentPersonalPayInformation)getBean("agentPersonalPayInformation");
					agentPersonalPayInformation.setPrimaryAccountBalance(payInfo.getPrimaryAccountBalance());	
				}
				payoffType1=agentPersonal.getPayoffType1();
				interestRateCode1 = agentPersonal.getInterestRateCode1();
				frequencyCode1 = agentPersonal.getFrequencyCode1();
				payoffDefinition1 = agentPersonal.getPayoffDefinition1();
				payoffRule1 = agentPersonal.getPayoffRule1();
				payoffType2 = agentPersonal.getPayoffType2();
				interestRateCode2 = agentPersonal.getInterestRateCode2();
				frequencyCode2 = agentPersonal.getFrequencyCode2();
				payoffDefinition2 = agentPersonal.getPayoffDefinition2();
				payoffRule2 = agentPersonal.getPayoffRule2();
				
				deferralType = agentPersonal.getAgentPersonalDeferredCommissionArea().getDeferralType();
				interestRateCode = agentPersonal.getAgentPersonalDeferredCommissionArea().getInterestRateCode();
				frequencyCode = agentPersonal.getAgentPersonalDeferredCommissionArea().getFrequencyCode();
				deferralDefinition = agentPersonal.getAgentPersonalDeferredCommissionArea().getDeferralDefinition();
				advanceInterestRateCode = agentPersonal.getAdvanceInterestRateCode();
			}

		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			return ;
		} catch (Exception e) {
			e.printStackTrace();

			String message = "Error ocurred while processing: "
					+ e.getMessage();
			FacesUtils.addErrorMessage(message);
			return ;
		}
	}
	
	private void populateCompanyDefaults(UserContext context) {
		CompfaModel compfaModel = (CompfaModel) getBean("compfaModel");
		compfaModel.setCompanyCode(prodfaModel.getCompanyCode());
		compfaModel.setAgtAcctId(prodfaModel.getAgtAcctId());

		List<CompfaModel> compfaModelList= ((CompanyFinancialAccountService) getService("companyFinancialAccountService")).selectListFromCOMPFA(compfaModel, getUserContext());
		
		if (compfaModelList.size() > 0)
			compfaModel = (CompfaModelImpl) compfaModelList.get(0);
		prodfaModel.setProcessFreqCode(compfaModel.getProcessFreqCode());
		setAcctAbrevDescrip(compfaModel.getAcctAbrevDescrip());
		
		PfcfModel pfcfModel = (PfcfModel) getBean("pfcfModel");
		pfcfModel.setCompanyCd(prodfaModel.getCompanyCode());
		pfcfModel.setFreqCd(prodfaModel.getProcessFreqCode());

		List<PfcfModel> pfcfList= ((ProducerAccountsService) getService("producerAccountsService")).selectListFromPFCF(pfcfModel, getUserContext());
		if (pfcfList.size() > 0) {
			PfcfModel pfcfObj = pfcfList.get(0);
			Date npd = pfcfObj.getNextPayDtR();
			prodfaModel.setNextProcessDate(npd);
		} else {
			FacesErrorUtil.addMessage("Frequency doesn't exist on PFCF table");
		}
	}

	public String processAdd() {
		List<ProdfacompfaModelImpl> prodfaCompfaList = getProdfacompfaModelTableModel();
		for (Iterator<ProdfacompfaModelImpl> iter = prodfaCompfaList.iterator(); iter.hasNext();) {
			ProdfacompfaModel tempProdModel = iter.next();
			if(tempProdModel.getAgentAccountId().equalsIgnoreCase(getAddAccountId()))
			{
				FacesUtils.addErrorMessage("addAccountId" , errorUtil.getMessage("acc_exists"));
				return "PRODUCERACCOUNT";
			}
		}
			
		setOperation("ADD");
		setProdfacompfaModelSelectedRows("");
		initializeFinancialAccountMaintPage();
		renderFinancialAccountIndex(false);
		renderFinancialAccountMaintenance(true);
		setSelectedPanel("producerFinancialAccountMaintenance");
		setFieldChangeInd(false);
		return "PRODUCERACCOUNT";
	}

	public String processMaintain() {
		if(getProdfacompfaModelSelectedObject()!= null){
			setOperation("UPDATE");
			initializeFinancialAccountMaintPage();
			renderFinancialAccountIndex(false);
			renderFinancialAccountMaintenance(true);
			setFieldChangeInd(false);
			setSelectedPanel("producerFinancialAccountMaintenance");
		}
		return "PRODUCERACCOUNT";
	}

	public String processBackBtn() {
		renderFinancialAccountIndex(true);
		renderFinancialAccountMaintenance(false);
		setFieldChangeInd(false);
		setSelectedPanel("producerFinancialAccountIndex");
		setAddAccountId("");
		setProdfacompfaModelSelectedRows("");
		return "PRODUCERACCOUNT";
	}

	public String processSubmit() {
		
		if(getSelectedPanel().equalsIgnoreCase("producerFinancialAccountMaintenance"))
		{
			if(validateProducerFinancialMaintenancePage().equalsIgnoreCase("failure"))
				return "PRODUCERACCOUNT";
			try{
				if (operation.equalsIgnoreCase("UPDATE")) {
					try{
						((ProducerAccountsService) getService("producerAccountsService")).updatePRODFA(prodfaModel, getUserContext());
						prodfaModel.setUserContext(getUserContext());
						AuditManager.audit("ORIGINAL", (PPlusBaseBusinessObject) prodfaModelPrev);
						AuditManager.audit("UPDATE", (PPlusBaseBusinessObject) prodfaModel);
					}
					catch (DataAccessException e) {
						String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
						FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
					}
				} else {
					try{
						((ProducerAccountsService) getService("producerAccountsService")).insertPRODFA(prodfaModel, getUserContext());
						prodfaModel.setTimeStamp(null);
						ProdfaModel newProdfa = ((ProducerAccountsService) getService("producerAccountsService")).selectListFromPRODFA(prodfaModel, getUserContext()).get(0);
						newProdfa.setUserContext(getUserContext());
						AuditManager.audit("INSERT", (PPlusBaseBusinessObject)newProdfa);
					}
					catch (DataAccessException e) {
						String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
						FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
					}
				}
				
				// transaction processed successfully
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				setFieldChangeInd(false);
			}
			catch (DataAccessException e) {
				String sqlState = ((NestedSQLException) e.getCause())
				.getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			}
			setProdfacompfaModelSelectedRows("");
			setSelectedPanel("producerFinancialAccountIndex");
			initializeFinancialAccountIndexPage();
		}
		else if(getSelectedPanel().equalsIgnoreCase("producerBalances"))
		{
			try {
				if(validateBalances())
					updateBalances();
				else 
					return "PRODUCERACCOUNT";
			} catch (Exception e) {
				e.printStackTrace();

				String message = "Error ocurred while processing: "
						+ e.getMessage();
				FacesUtils.addErrorMessage(message);
			}
			initializeProducerFinancialBalances();
		}
		return "PRODUCERACCOUNT";
	}

	private boolean validateBalances() {
		boolean check = false;
		boolean check1 = false;
		boolean check2 = false;
		
		if(((getPayoffType1() == null || getPayoffType1().equalsIgnoreCase(" ") || getPayoffType1().equalsIgnoreCase("")) &&
			(getFrequencyCode1() == null || getFrequencyCode1().equalsIgnoreCase(" ") || getFrequencyCode1().equalsIgnoreCase("")) &&
			(getPayoffDefinition1()==null || getPayoffDefinition1().equalsIgnoreCase("") || getPayoffDefinition1().equalsIgnoreCase(" ")) &&
			(getPayoffRule1()==null ||  getPayoffRule1().equalsIgnoreCase("") || getPayoffRule1().equalsIgnoreCase(" ") ) &&
			(agentPersonal.getPayoffAmtPct1()== 0)))
		{
			check =  true;
			if(getInterestRateCode1()!=null && !(getInterestRateCode1().equalsIgnoreCase(" ")))
			{
				FacesUtils.addErrorMessage(errorUtil.getMessage("missing_fld_for_def_acc1"));
			}
		}
		if(check == false )
		{
			if(getPayoffType1() == null || getPayoffType1().equalsIgnoreCase(" ") || getPayoffType1().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("payoffType1",errorUtil.getMessage("no_method_1"));
			
			if(getFrequencyCode1() == null || getFrequencyCode1().equalsIgnoreCase(" ") || getFrequencyCode1().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("frequencyCode1",errorUtil.getMessage("no_freq_1"));
			
			if(getPayoffDefinition1()==null || getPayoffDefinition1().equalsIgnoreCase("") || getPayoffDefinition1().equalsIgnoreCase(" "))
				FacesUtils.addErrorMessage("payoffDefinition1",errorUtil.getMessage("no_amt_per_sel_1"));
			
			if(getPayoffRule1()==null ||  getPayoffRule1().equalsIgnoreCase("") || getPayoffRule1().equalsIgnoreCase(" "))
				FacesUtils.addErrorMessage("payoffRule1",errorUtil.getMessage("no_deduction_rule_1"));
			
			if(agentPersonal.getPayoffAmtPct1()== 0)
				FacesUtils.addErrorMessage("agentPersonalPayoffAmtPct1",errorUtil.getMessage("no_amt_per_1"));
		}
		
		if(((getPayoffType2() == null || getPayoffType2().equalsIgnoreCase(" ") || getPayoffType2().equalsIgnoreCase("")) &&
				(getFrequencyCode2() == null || getFrequencyCode2().equalsIgnoreCase(" ") || getFrequencyCode2().equalsIgnoreCase(" ")) &&
				(getPayoffDefinition2()==null || getPayoffDefinition2().equalsIgnoreCase("") || getPayoffDefinition2().equalsIgnoreCase("")) &&
				(getPayoffRule2()==null ||  getPayoffRule2().equalsIgnoreCase("") || getPayoffRule2().equalsIgnoreCase("") ) &&
				(agentPersonal.getPayoffAmtPct2()== 0)))
			{
				check1 = true;
				if(getInterestRateCode2()!=null && !(getInterestRateCode2().equalsIgnoreCase(" ")))
				{
					FacesUtils.addErrorMessage(errorUtil.getMessage("missing_fld_for_def_acc2"));
				}
			}	
		if(check1 == false)
		{
			if(getPayoffType2() == null || getPayoffType2().equalsIgnoreCase(" ") || getPayoffType2().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("payoffType2",errorUtil.getMessage("no_method_2"));
			
			if(getFrequencyCode2() == null || getFrequencyCode2().equalsIgnoreCase(" ") || getFrequencyCode2().equalsIgnoreCase(" "))
				FacesUtils.addErrorMessage("frequencyCode2",errorUtil.getMessage("no_freq_2"));
			
			if(getPayoffDefinition2()==null || getPayoffDefinition2().equalsIgnoreCase("") || getPayoffDefinition2().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("payoffDefinition2",errorUtil.getMessage("no_amt_per_sel_2"));
			
			if(getPayoffRule2()==null ||  getPayoffRule2().equalsIgnoreCase("") || getPayoffRule2().equalsIgnoreCase("") )
				FacesUtils.addErrorMessage("payoffRule2",errorUtil.getMessage("no_deduction_rule_2"));
			
			if(agentPersonal.getPayoffAmtPct2()== 0)
				FacesUtils.addErrorMessage("agentPersonalPayoffAmtPct2",errorUtil.getMessage("no_amt_per_2"));
		}
		
		if(((getDeferralType().equalsIgnoreCase(" ")|| getDeferralType().equalsIgnoreCase(" ") || getDeferralType().equalsIgnoreCase("")) &&
				(getFrequencyCode() == null || getFrequencyCode().equalsIgnoreCase(" ") || getFrequencyCode().equalsIgnoreCase(" ")) &&
				(getDeferralDefinition()==null || getDeferralDefinition().equalsIgnoreCase("") || getDeferralDefinition().equalsIgnoreCase("") ) &&
				(agentPersonal.getAgentPersonalDeferredCommissionArea().getDeferralAmtPct()== 0)))
			{
				check2 = true;
				if(getInterestRateCode()!=null && !(getInterestRateCode().equalsIgnoreCase(" ")))
				{
					FacesUtils.addErrorMessage(errorUtil.getMessage("missing_fld_for_deffered_acc"));
				}
			}	
		
		if(check2 == false)
		{
			if(getDeferralType().equalsIgnoreCase(" ")|| getDeferralType().equalsIgnoreCase(" ") || getDeferralType().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("DeferralType",errorUtil.getMessage("no_method"));
			
			if(getFrequencyCode() == null || getFrequencyCode().equalsIgnoreCase(" ") || getFrequencyCode().equalsIgnoreCase(" "))
				FacesUtils.addErrorMessage("FrequencyCode",errorUtil.getMessage("no_freq"));
			
			if(getDeferralDefinition()==null || getDeferralDefinition().equalsIgnoreCase("") || getDeferralDefinition().equalsIgnoreCase("") )
				FacesUtils.addErrorMessage("DeferralDefinition",errorUtil.getMessage("no_amt_per_sel"));
			
			if(agentPersonal.getAgentPersonalDeferredCommissionArea().getDeferralAmtPct()== 0)
				FacesUtils.addErrorMessage("agentPersonalAgentPersonalDeferredCommissionAreaDeferralAmtPct",errorUtil.getMessage("no_amt_per"));
		}
		
		if(FacesUtils.hasErrorMessages())
			return false;
		else 
			return true;
	}
	
	public void rmveTerms()
	{
		try{
			setPayoffType1(" "); 
			setFrequencyCode1(" ");
			setPayoffDefinition1("");
			setPayoffRule1("");
			agentPersonal.setPayoffAmtPct1(0.0);
			setInterestRateCode1(" ");
			setFieldChangeInd(true);
		}catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
		}
	}
		
	public void rmveTerms1()
	{
		try{
			setPayoffType2(" "); 
			setFrequencyCode2(" ");
			setPayoffDefinition2("");
			setPayoffRule2("");
			agentPersonal.setPayoffAmtPct2(0.0);
			setInterestRateCode2(" ");
			setFieldChangeInd(true);
		}catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
		}
	}
	public void rmveTerms2()
	{
		try{
			setDeferralType(" "); 
			setFrequencyCode(" ");
			setDeferralDefinition("");
			agentPersonal.getAgentPersonalDeferredCommissionArea().setDeferralAmtPct(0.0);
			setInterestRateCode(" ");
			setFieldChangeInd(true);
		}catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
		}
	}

	public String processDelete(){
		
		if(getSelectedPanel().equalsIgnoreCase("producerFinancialAccountIndex"))
		{
			prodfaModel = (ProdfaModel)getBean("prodfaModel") ;
			prodfaModel.setCompanyCode(getProdfacompfaModelSelectedObject().getCompanyCode());
			prodfaModel.setProducerId(getProdfacompfaModelSelectedObject().getProducerID());
			prodfaModel.setAgtAcctId(getProdfacompfaModelSelectedObject().getAgentAccountId());
			try{
				ProdfaModel newProdfa = ((ProducerAccountsService) getService("producerAccountsService")).selectListFromPRODFA(prodfaModel, getUserContext()).get(0);
				((ProducerAccountsService) getService("producerAccountsService")).deletePRODFA(prodfaModel, getUserContext());
				newProdfa.setUserContext(getUserContext());
				AuditManager.audit("DELETE",(PPlusBaseBusinessObject) newProdfa);
			}
			catch (DataAccessException e) {
				String sqlState = ((NestedSQLException)e.getCause()).getSQLState();
				FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			}
			setProdfacompfaModelSelectedRows("");
			initializeFinancialAccountIndexPage();
		}
		return "PRODUCERACCOUNT";
	}
	
	public String processCancel(){   
	 	if(getSelectedPanel().equalsIgnoreCase("producerFinancialAccountMaintenance")){
	 		initializeFinancialAccountMaintPage();
	 		setFieldChangeInd(false);
	 	}
		return "PRODUCERACCOUNT";
	}
	
	private String updateBalances() {
		
		// delegate to business service for update processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
 			agentPersonal.setPayoffType1(payoffType1);
			agentPersonal.setInterestRateCode1(interestRateCode1);
			agentPersonal.setFrequencyCode1(frequencyCode1);
			agentPersonal.setPayoffDefinition1(payoffDefinition1);
			agentPersonal.setPayoffRule1(payoffRule1);
			agentPersonal.setPayoffType2(payoffType2);
			agentPersonal.setInterestRateCode2(interestRateCode2);
			agentPersonal.setFrequencyCode2(frequencyCode2);
			agentPersonal.setPayoffDefinition2(payoffDefinition2);
			agentPersonal.setPayoffRule2(payoffRule2);
			
			agentPersonal.getAgentPersonalDeferredCommissionArea().setDeferralType(deferralType);
			agentPersonal.getAgentPersonalDeferredCommissionArea().setInterestRateCode(interestRateCode);
			agentPersonal.getAgentPersonalDeferredCommissionArea().setFrequencyCode(frequencyCode);
			agentPersonal.getAgentPersonalDeferredCommissionArea().setDeferralDefinition(deferralDefinition);
			
			agentPersonal.setAdvanceInterestRateCode(advanceInterestRateCode);
			((ProducerInqChgDelService)getService("producerInqChgDelService")).update(param, agentPersonal);

			// transaction processed successfully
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

	private String validateProducerFinancialMaintenancePage() {
		if(prodfaModel.getStatusCd().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("prodfaModelStatusCd",errorUtil.getMessage("no_status"));
		if(prodfaModel.getProcessFreqCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("prodfaModelProcessFreqCode",errorUtil.getMessage("no_pay_freq"));

		if(FacesUtils.hasErrorMessages())
			return "failure";

		if(prodfaModel.getLastProcessDate()==null)
			prodfaModel.setLastProcessDate(DateHelper.parseDate("00010101"));
		if(prodfaModel.getLastIntCalcDate()==null)
			prodfaModel.setLastIntCalcDate(DateHelper.parseDate("00010101"));
		if(prodfaModel.getNextIntCalcDate()==null)
			prodfaModel.setNextIntCalcDate(DateHelper.parseDate("00010101"));

		prodfaModel.setLastChgOperator(getUserContext().getUserId());
		prodfaModel.setLastChangeDte(new Date(System.currentTimeMillis()));

		return "success";
	}
	
	public List<SelectItem> getAddAccountIdOptions() {

		CompfaModel compfa = (CompfaModel) getBean("compfaModel");
		List<CompfaModel> compfaList = ((CompanyFinancialAccountService) getService("companyFinancialAccountService")).selectListFromCOMPFA(compfa, getUserContext());

		List<SelectItem> selectItemsList = new ArrayList<SelectItem>();
		selectItemsList.add(new SelectItem(" ", " "));
		for (int i = 0; i < compfaList.size(); i++) {
			CompfaModel cOMPFAModel = (CompfaModel) compfaList.get(i);
			String coreValues = cOMPFAModel.getAgtAcctId();
			String displayValue = cOMPFAModel.getAgtAcctId() + " - "
					+ cOMPFAModel.getAcctAbrevDescrip();
			selectItemsList.add(new SelectItem(coreValues, displayValue));
		}
		return selectItemsList;
	}
}