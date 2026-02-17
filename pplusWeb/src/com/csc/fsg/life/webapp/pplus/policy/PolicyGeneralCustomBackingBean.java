package com.csc.fsg.life.webapp.pplus.policy;

import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.avm.RulesManagerAvmImpl;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.pplus.arch.bo.AgencyModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionOriginalLevel1Info;
import com.csc.fsg.life.rules.IRulesManager;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

/**
 * Basic backing bean for the PolicyGeneral event.
 */
public class PolicyGeneralCustomBackingBean 
    extends PolicyGeneralBackingBean

 {
	
	String comp;
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public PolicyGeneralCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.policy.PolicyGeneralCustom");
	}
	public void init()throws BusinessException
	{
		if(!isInitialized())
		{
			super.init();
			pageState = "PAGE_INITIAL" ;
			setPolicyGeneralPage();
		}
	}
	
	public void setPolicyGeneralPage()throws BusinessException
	{
		PolicyCommission policyComm = ((PPlusUserContext)getUserContext()).getCurrentPolicy();
		
		Map<String, String> keys = AllowableValuesHelper.createKeys(getUserContext(), false);
		// get the RulesManagerImpl from the Current Context
		IRulesManager rulesManager = RulesManagerAvmImpl.getInstance();
		Map<String, String> coreAndDisplayDomain = rulesManager.getCoreAndDisplayValues("ProductCode", keys);
		
		Iterator i = coreAndDisplayDomain.entrySet().iterator();
		while(i.hasNext())
		{
			Map.Entry<String, String> me = (Map.Entry<String, String>) i.next();
			if(me.getKey().toString().equalsIgnoreCase((policyComm.getProductPrefix()+policyComm.getProductSuffix())))
			{
				setProductSuffix(me.getValue().toString());
			}
		}

		if(policyComm==null)
		{
			FacesUtils.addErrorMessage(errorUtil.getMessage("no_pcr"));
			FacesUtils.redirectPage("/pages/producer/ProducerMain.jsf");
		}
		else
		{
			if(policyComm !=null)				
				
			{
				if(policyComm.getNetCommissionInd().equalsIgnoreCase("Y"))
					setNetCommissionInd(true);
				else
					setNetCommissionInd(false);
				
				if(policyComm.getAdvanceIndicator().equalsIgnoreCase("Y"))
					setAdvanceIndicator(true);
				else
					setAdvanceIndicator(false);
				if(policyComm.getRestrictionCode().trim().length() == 0)
					policyComm.setRestrictionCode("N");
// SHK
				setReplacementType(policyComm.getReplacementType());
				if (policyComm.getSpecialCaseIndicator() != null) {
					setSpecialCaseIndicator(policyComm.getSpecialCaseIndicator());
				} else {
					setSpecialCaseIndicator("");
				}
				StringBuffer origWritingAgtInfo = new StringBuffer();
				Iterator<PolicyCommissionOriginalLevel1Info> origWritingAgts = policyComm.getPolicyCommissionOriginalLevel1Info().iterator();
				while (origWritingAgts.hasNext()) {
					PolicyCommissionOriginalLevel1Info origWritingAgt = origWritingAgts.next();
					if (!origWritingAgtInfo.toString().trim().equals("")) {
						origWritingAgtInfo.append("   ");
					}
					origWritingAgtInfo.append(origWritingAgt.getOriginalLevel1AgentId().trim());
					origWritingAgtInfo.append("-");
					origWritingAgtInfo.append(origWritingAgt.getOriginalLevel1AgentProfile().trim());
				}
				setOriginalWritingAgents(origWritingAgtInfo.toString().trim());
// SHK
			}
			String temp = policyComm.getInsuredDob();
			String year = temp.substring(0, 4);
			String month = temp.substring(4, 6);
			String day = temp.substring(6, 8);
			setInsuredDob(month + "/" + day + "/" + year);
			setPolicyCommission(policyComm);
			verifyProdOff();
			
		}
		
		//CNODSS2PPS-126 START
		comp = policyCommission.getCompanyCode();
		savingCompanyCodeForSummaryScreen = comp;
		System.out.println("Company Code on summary screen - "+savingCompanyCodeForSummaryScreen);
		//CNODSS2PPS-126 END
	}

	public String verifyProdOff()
	{
		boolean agencyValid = false;
		boolean agentValid = false;
		if(policyCommission.getServicingAgencyCode()!= null && !policyCommission.getServicingAgencyCode().equalsIgnoreCase(""))
		{
			agencyValid = verifyOffice();
		}
// SHK
		else {
			agencyValid = true;
		}
// SHK
		if(agencyValid){
			if(policyCommission.getServicingAgent()!= null && !policyCommission.getServicingAgent().equalsIgnoreCase(""))
				agentValid = verifyProducer();
// SHK
			else {
				agentValid = true;
			}
// SHK
		}
		
		if(agentValid) 
			return "success";
		else
			return "failure";
	}
	
	private boolean verifyProducer()
	{
		AprModel request = (AprModel)getBean("aprModel");
		request.setCompanyCode(policyCommission.getCompanyCode());
		request.setAgentId(policyCommission.getServicingAgent());
		try{
			AprModel aprModel = ((DetailedSearchService)getService("detailedSearchService")).inquireAPRByCompanyCodeAgentId(request, getUserContext());
			if(aprModel==null){
				FacesUtils.addErrorMessage("policyCommissionServicingAgent",errorUtil.getMessage("no_prod"));
				return false;
			}
			else{
				setServicingProducerName(aprModel.getFirstName()+ " "+ aprModel.getLastName());		
				
			}
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return false;
		}
		
		return true;
	}
	
	private boolean verifyOffice(){	
		try
		{
			AgencyModel requestModel = (AgencyModel) getBean("agencyModel");
			requestModel.setAgencyNumber(policyCommission.getServicingAgencyCode());
			requestModel.setCompanyCode(policyCommission.getCompanyCode());
			AgencyModel agencyModel = ((ClassicSearchService)getService("classicSearchService")).selectByPrimaryKey(getUserContext(), requestModel);
			if (agencyModel == null){
				FacesUtils.addErrorMessage("policyCommissionServicingAgencyCode",errorUtil.getMessage("no_off"));
				return false;
			}	
			else{
				setServicingProducerOff(agencyModel.getAgencyName());
			}
			
			
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
			return false;
		}

		return true;
	}
	
	
	public String processSubmit()
	{
		String validationResult ; 
		try{
			validationResult = validateOnSubmit();
			
			if(validationResult.equalsIgnoreCase("fail"))
				return "GENERAL" ;
			
			update();
			ServiceParam param = buildServiceParam();
			getPolicyGeneralService().update(param, policyCommission);
			
			FacesUtils.resetManagedBean("PolicyGeneralBackingBean");
			
			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);
			
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
		}
		catch (BusinessException e) {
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
	
	private String validateOnSubmit()
	throws CopyObjectException, BusinessObjectException
	{
		String resCode = policyCommission.getRestrictionCode();
		Date resDate = policyCommission.getRestrictionEffectiveDate();
// SHK
		policyCommission.setReplacementType(getReplacementType());
		String servicingAgent = policyCommission.getServicingAgent();
		if ((servicingAgent != null) && (servicingAgent.trim().length() > 0))
// SHK
		if(verifyProdOff().equalsIgnoreCase("failure"))
			return "fail";
		
// SHK
		if((!resCode.equalsIgnoreCase("N")) && resDate == null)
// SHK
		{
			FacesUtils.addErrorMessage("policyCommissionRestrictionCode",errorUtil.getMessage("no_res_eff_dte"));
			return "fail";
		}
// SHK
		if(resCode.equalsIgnoreCase("S") || resCode.equalsIgnoreCase("X") || resCode.equalsIgnoreCase("M") || resCode.equalsIgnoreCase("A") || resCode.equalsIgnoreCase("P"))
// SHK
		{
			FacesUtils.addErrorMessage("policyCommissionRestrictionCode",errorUtil.getMessage("sys_gen_rest_cde_entered"));
			policyCommission.setRestrictionCode("N");
			return "fail" ;
		}
// SHK 03/11/2013 135607
		if (policyCommission.getHistoryControlDate().before(policyCommission.getPolicyEffectiveDate())) {
			FacesUtils.addErrorMessage("policyCommissionHistoryControlDate", "History Control Date can't be before Policy Effective Date");
			return "fail" ;
		}
// SHK 03/11/2013 135607
		return "pass";
	}	
// SHK
	public void onSpecialCaseIndicatorChange(ValueChangeEvent event)throws BusinessObjectException {
		UIComponent component = event.getComponent();
		
		if(component instanceof UIInput) {
			UIInput input = (UIInput)component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		String specialCase = (String) event.getNewValue();
		if ((specialCase != null) && (specialCase.trim().equalsIgnoreCase("Y"))) {
			policyCommission.setSpecialCaseIndicator("");
			policyCommission.setRestrictionCode("9");
			policyCommission.setRestrictionEffectiveDate(new Date());
			setSpecialCaseIndicator("");

			pageState = "PAGE_CHANGED";	
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"GENERAL");
			FacesContext.getCurrentInstance().renderResponse();
		}
	}
// SHK
	public void onRestrictionCodeChange(ValueChangeEvent event)throws BusinessObjectException
	{
		UIComponent component = event.getComponent();
		
		if(component instanceof UIInput) {
			UIInput input = (UIInput)component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		event.getNewValue();
		String resCode = policyCommission.getRestrictionCode();
		Date resDate = policyCommission.getRestrictionEffectiveDate();
// SHK
		if (resCode.equalsIgnoreCase("N")) {
			policyCommission.setRestrictionEffectiveDate(null);
		} else if(resCode.equalsIgnoreCase("S") || resCode.equalsIgnoreCase("X") || resCode.equalsIgnoreCase("A") || resCode.equalsIgnoreCase("P") || resCode.equalsIgnoreCase("M"))
// SHK
		{
			FacesUtils.addErrorMessage("policyCommissionRestrictionCode",errorUtil.getMessage("sys_gen_rest_cde_entered"));
			policyCommission.setRestrictionCode("N");
		}
		pageState = "PAGE_CHANGED";	
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"GENERAL");
		FacesContext.getCurrentInstance().renderResponse();
	}
	
	private void update()
	throws CopyObjectException, BusinessObjectException
	{
		String temp = getInsuredDob();
		String month = temp.substring(0, 2);
		String day = temp.substring(3, 5);
		String year = temp.substring(6, 10);
		policyCommission.setInsuredDob(year + month + day);

		if(getNetCommissionInd())
			policyCommission.setNetCommissionInd("Y");
		else
			policyCommission.setNetCommissionInd("N");
		
		if(getAdvanceIndicator())
			policyCommission.setAdvanceIndicator("Y");
		else
			policyCommission.setAdvanceIndicator("N");
		
		policyCommission.setLastChangeDate(new Date(System.currentTimeMillis()));
		policyCommission.setLastChangeOperator(getUserContext().getUserId());
	}

	//Begin ** SPR 163 ** VA ** 8/4/2008 ** Rel 8.02
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("PolicyGeneralBackingBean");
		return "GENERAL";
	}
	//End ** SPR 163 ** VA ** 8/4/2008 ** Rel 8.02
 }