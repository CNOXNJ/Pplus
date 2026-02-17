package com.csc.fsg.life.webapp.pplus.producer;

import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.Contracts;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.bo.ProducerImpl;
import com.csc.fsg.life.pplus.arch.service.AgreementInquiryMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.ContractsMaintenanceService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.OfficeService;
import com.csc.fsg.life.pplus.arch.service.ProducerInitialService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.office.bo.AgencyCB;
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.policy.copyobject.AgentCommissionCopyObject;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatesAcrData;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAgentPlan;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;
import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;
import com.csc.fsg.life.pplus.producer.copyobject.AgentCommissionTemplatesAcrDataCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentPersonalCopyObject;
import com.csc.fsg.life.pplus.producer.copyobject.AgentTemplateCopyObject;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplateContracts;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

// Just tagging to show how you can use JIRA comment
/**
 * Basic backing bean for the ProducerAdd event.
 */
public class ProducerAddCustomBackingBean 
    extends ProducerAddBackingBean
{
	List<AgentCommissionTemplatesAcrData> agreementsList = new ArrayList<AgentCommissionTemplatesAcrData>();
	List<ContractsTemplateContracts> contractsList = new ArrayList<ContractsTemplateContracts>();

	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerAddCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerAddCustom");
	}
	
	private QuickTabBackingBean quickTabBackingBean;
	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }
	
	public void init()throws BusinessException
	{
		if(isInitialized()){
			if(agentPersonal != null && getFieldChangeInd() == false){
				if(agentPersonal.getAgentPersonalPayInformation().size()>0)
					setFieldChangeInd(true);
				else
					setFieldChangeInd(false);
			}
			return ;
		}
		
		super.init();
		
		if(!contractsList.isEmpty())
			setHasContracts(true);
		else
			setHasContracts(false);
		
		initializeAgentPersonal();
		
	}
	
	private void initializeAgentPersonal()throws CopyObjectException, BusinessObjectException
	{
		masterInd = "NONE" ;
		String fullTaxId = "" ;
		PPlusUserContext context = (PPlusUserContext)getUserContext();
		Producer producer = context.getCurrentProducer();
		MasterRecordChange masterRecord = null;
		try{
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			ServiceParam param = buildServiceParam();
			agentPersonal = (AgentPersonal)getBean("agentPersonal");
			agentPersonal.init(getUserContext());
			
			agentPersonalAgentPlan = (AgentPersonalAgentPlan)getBean("agentPersonalAgentPlan");
			agentPersonalAgentPlan.init(getUserContext());
			
			if(getTemplateId()!=null && getTemplateId().trim().length() > 0)
			{
				attachTemplate();
				
				if(agentPersonal.getNetCommissionInd().equalsIgnoreCase("Y"))
					setNetCommissionInd(true);
				else
					setNetCommissionInd(false);
				
				if(agentPersonal.getEmployeeInd().equalsIgnoreCase("Y"))
					setEmployeeInd(true);
				else
					setEmployeeInd(false);
				
				if(agentPersonal.getSsnVerifyInd().equalsIgnoreCase("Y"))
					setSsnVerifyInd(true);
				else
					setSsnVerifyInd(false);
				
				/*Pay Information data*/
				AgentPersonalPayInformation payInformation = (AgentPersonalPayInformation)getBean("agentPersonalPayInformation");
				payInformation = agentPersonal.getAgentPersonalPayInformation().get(0);
				setPaymentMethod(payInformation.getPaymentMethod());
				setStatementMethod(payInformation.getStatementMethod());
				setFrequencyCode(payInformation.getFrequencyCode());
			}

			agentPersonal.setAgentStatus("A");
	    	agentPersonal.setPayeeInd("A");
	    	agentPersonal.setPayAddrCode("1");
	    	agentPersonal.setTemplateInd("N");

			fullTaxId = producer.getTaxId().trim() + producer.getTaxSuffix().trim() ;
			savedTaxId = producer.getTaxId().trim();
			savedTaxSuffix = producer.getTaxSuffix().trim();
			agentPersonal.setAgentId(DAOUtils.getJustifiedString(producer.getProducerId(), 10));
			agentPersonal.setCompanyCode(producer.getCompanyCode());
			agentPersonal.setAgentType("C");
			agentPersonal.setMasterAgentId(DAOUtils.getJustifiedString(fullTaxId.trim(), 10));
			
			inquiryRequest.setMasterAgentId(DAOUtils.getJustifiedString(fullTaxId, 10));
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			
			masterRecord = (MasterRecordChange)getProducerAddService().inquireMasterAgentByTaxId(param, inquiryRequest);
			
		}
		catch(BusinessException be){
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		if(masterRecord != null)
		{
			agentPersonal.setMasterAgentId(DAOUtils.getJustifiedString(masterRecord.getMasterAgentId().trim(), 10));
			agentPersonal.setSexCode(masterRecord.getSexCode());
			agentPersonal.setMprPayNameCode(masterRecord.getPayNameCode());
			agentPersonal.setNationalProdNo(masterRecord.getNationalProdNo());
			if(masterRecord.getSexCode().equalsIgnoreCase("E"))
			{
				agentPersonal.setCorpTaxNumber(masterRecord.getCorptaxnum());
				agentPersonal.setCorpTaxSuffix(masterRecord.getCorpTaxSuf());
				
				agentPersonal.setCorporateName(masterRecord.getCorporateName());
				
				masterInd = "CORPORATE" ;
			}else{
				agentPersonal.setBirthDate(masterRecord.getBirthDate());
				agentPersonal.setTaxNumber(masterRecord.getTaxNumber());
				agentPersonal.setTaxSuffix(masterRecord.getTaxSuffix());
				
				agentPersonal.setLastName(masterRecord.getLastName());
				agentPersonal.setFirstName(masterRecord.getFirstName());
				agentPersonal.setMiddleName(masterRecord.getMiddleName());
				agentPersonal.setNamePrefix(masterRecord.getNamePrefix());
				agentPersonal.setNameSuffix(masterRecord.getNameSuffix());
				
				masterInd = "INDIVIDUAL" ;
			}
		}else{
			agentPersonal.setTaxNumber(producer.getTaxId());
			agentPersonal.setTaxSuffix(producer.getTaxSuffix());
		}
		
		if(agentPersonal.getNationalProdNo().equalsIgnoreCase("0"))
			agentPersonal.setNationalProdNo(" ");
	}
	
	public String processSubmit()
	{
		List<AgentPersonalPayInformation> payInformationRecords = agentPersonal.getAgentPersonalPayInformation();
		// delegate to business service for add processing
		try {
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			preSubmitHook();
			
			validate();
			if(FacesUtils.hasErrorMessages())
				return FacesUtils.getCurrentViewId();
			
			if(payInformationRecords.size() <= 0)
			{
				FacesUtils.addErrorMessage("paymentInfo" ,errorUtil.getMessage("no_pay_info_attached"));
				return FacesUtils.getCurrentViewId();
			}
	
			ServiceParam param = buildServiceParam();
			inquiryRequest.setCompanyCode(agentPersonal.getCompanyCode());
			inquiryRequest.setAgencyId(DAOUtils.getJustifiedString(agentPersonal.getAgencyNumber().trim(),6));
			
			try{
				AgencyCB officeBO = (AgencyCB) ((OfficeService)getService("officeService")).inquire(param, inquiryRequest);
			}
			catch(BusinessException be)
			{
				String messKey = be.getMessages().get(0).getCode().substring(0, 4);
				if(messKey.equalsIgnoreCase("C309")){
					FacesUtils.addErrorMessage("agentPersonalAgencyNumber" , errorUtil.getMessage("non_existing_ofc_id"));
					return FacesUtils.getCurrentViewId();
				}
			}
			
	 		((ProducerInitialService)getService("producerInitialService")).add(param, agentPersonal);
	 		
	 		if(!contractsList.isEmpty()){
				if(agentPersonal.getEffectiveDate().after(new Date(System.currentTimeMillis())))
					FacesUtils.addErrorMessage(errorUtil.getMessage("contracts_add_error"));
				else if(getTemplateId() != null && getTemplateId().trim().length() > 0){
					try{
						addTemplateContracts(param);
					}
					catch(BusinessException be)
					{
						FacesUtils.addErrorMessage(errorUtil.getMessage("contracts_add_frm_temp_error") + be);
						return FacesUtils.getCurrentViewId();
					}
					try{
						addTemplateAgreements(param);
					}
					catch(BusinessException be)
					{
						FacesUtils.addErrorMessage(errorUtil.getMessage("agreements_add_error") + be.getMessage());
						return FacesUtils.getCurrentViewId();
					}
				}
	 		}
	
			setUpMaintenanceContext();
			// transaction processed successfully
			setFieldChangeInd(false);
			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
	        saveMessages();
	 		return FacesUtils.getCurrentViewId();
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
	        saveMessages();
			return FacesUtils.getCurrentViewId();
		}
			
		// Navigate to Producer Summary.
		return "PRODUCER";
	}
	
	private void addTemplateContracts(ServiceParam param)throws Exception{
		if(!contractsList.isEmpty())
			buildContracts(param);
	}
	
	private void addTemplateAgreements(ServiceParam param)throws Exception{
		if(!agreementsList.isEmpty()){
			buildAgreements(param);
		}
	}

	private void buildContracts( ServiceParam param) throws Exception{
		
		Iterator<ContractsTemplateContracts> iterator = contractsList.iterator();
		
		while (iterator.hasNext()) {
			ContractsTemplateContracts contractsTemplateContracts = iterator.next();
			Contracts contracts = (Contracts)getBean("contracts");
			contracts.init(getUserContext());

			contracts.setCompanyCode(agentPersonal.getCompanyCode());
			contracts.setAgentId(DAOUtils.getJustifiedString(agentPersonal.getAgentId().trim(),10));
			contracts.setSegmentId(contractsTemplateContracts.getSegmentId());
			contracts.setContractType(contractsTemplateContracts.getContractType());
			contracts.setTerminationDate(contractsTemplateContracts.getTerminationDate());
			contracts.setTemplateId(DAOUtils.getJustifiedString(contractsTemplateContracts.getAgentId().trim(),10));
			contracts.setLastChangeOperator(getUserContext().getUserId());
			contracts.setLastChangeDate(new Date(System.currentTimeMillis()));
			contracts.setEffectiveDate(agentPersonal.getEffectiveDate());
			contracts.setStatusCode(contractsTemplateContracts.getStatusCode());
			contracts.setReplacementContractType(contractsTemplateContracts.getReplacementContractType());
			contracts.setCommissionVestingCode(contractsTemplateContracts.getCommissionVestingCode());
			contracts.setCommissionVestingDuration(contractsTemplateContracts.getCommissionVestingDuration());
			contracts.setAbcQualifier(contractsTemplateContracts.getAbcQualifier());
			contracts.setAbcFactor(contractsTemplateContracts.getAbcFactor());
			contracts.setPreviousContractType(contractsTemplateContracts.getPreviousContractType());
			contracts.setServiceFeeVestingCode(contractsTemplateContracts.getServiceFeeVestingCode());
			contracts.setServiceFeeVestingDuration(contractsTemplateContracts.getServiceFeeVestingDuration());
			contracts.setExpAllowanceVestingCode(contractsTemplateContracts.getExpAllowanceVestingCode());
			contracts.setExpAllowanceVestingDuration(contractsTemplateContracts.getExpAllowanceVestingDuration());
			contracts.setAbcVestingCode(contractsTemplateContracts.getAbcVestingCode());
			contracts.setAbcVestingDuration(contractsTemplateContracts.getAbcVestingDuration());
			contracts.setVestingRule(contractsTemplateContracts.getVestingRule());
			contracts.setDurationCalcRule(contractsTemplateContracts.getDurationCalcRule());
			
			contracts.setNewTermDate(null);
			contracts.setTemplateInd("N");
			((ContractsMaintenanceService)getService("contractsMaintenanceService")).add(param, contracts);
		}
	}
	
	private void buildAgreements(ServiceParam param ) throws Exception{
	
		Iterator<AgentCommissionTemplatesAcrData> iterator = agreementsList.iterator();		
		while (iterator.hasNext()) {
			AgentCommissionTemplatesAcrDataCopyObject agentCommissionTemplatesAcrData = (AgentCommissionTemplatesAcrDataCopyObject) iterator.next();
			AgentCommission agentCommission = (AgentCommission)getBean("agentCommission");
			agentCommission.init(getUserContext());
			byte[] bytes = new byte[694];
			AgentCommissionCopyObject agentCommissionTemp = (AgentCommissionCopyObject) agentCommission;
			System.arraycopy(agentCommissionTemplatesAcrData.toBytes(), 0, bytes, 0, 53);
			System.arraycopy(agentCommissionTemplatesAcrData.toBytes(), 53, bytes, 54, 640);
			agentCommissionTemp.init(getUserContext(), bytes);
			agentCommission = agentCommissionTemp;
			agentCommission.setCompanyCode(agentPersonal.getCompanyCode());
			agentCommission.setAgentId(DAOUtils.getJustifiedString(agentPersonal.getAgentId().trim(),10));
			agentCommission.setAgentProfile(agentCommissionTemplatesAcrData.getAgentProfile());
			agentCommission.getAgentCommissionAgentCommissionData().setTemplateInd("N");
			agentCommission.getAgentCommissionAgentCommissionData().setTemplateId(DAOUtils.getJustifiedString(agentCommissionTemplatesAcrData.getAgentId().trim(),10));
			agentCommission.getAgentCommissionAgentCommissionData().setEffectiveDate(agentPersonal.getEffectiveDate());
			agentCommission.getAgentCommissionAgentCommissionData().setCompanyCode(agentPersonal.getCompanyCode());
			agentCommission.getAgentCommissionAgentCommissionData().setAgentId(DAOUtils.getJustifiedString(agentPersonal.getAgentId().trim(),10));
			agentCommission.getAgentCommissionAgentCommissionData().setTemplateId(getTemplateId());
			agentCommission.setSuperiorAgentId(DAOUtils.getJustifiedString(agentCommissionTemplatesAcrData.getTemplateSupId().trim(),10));
			agentCommission.setSuperiorAgentProfile(agentCommissionTemplatesAcrData.getTemplateSupPro());
			agentCommission.getAgentCommissionAgentCommissionData().setNetCommEligibilityDate(agentPersonal.getEffectiveDate());
			agentCommission.getAgentCommissionAgentCommissionData().setLastChangeOperator(getUserContext().getUserId());
			agentCommission.getAgentCommissionAgentCommissionData().setLastChangeDate(new Date(System.currentTimeMillis()));
			agentCommission.setLastChangeDate(new Date(System.currentTimeMillis()));
			agentCommission.setLastChangeOperator(getUserContext().getUserId());
	        ((AgreementInquiryMaintenanceService)getService("agreementInquiryMaintenanceService")).add(param, agentCommission); 
		}
	}
	
	private void preSubmitHook()
	{
		try{
			if(getNetCommissionInd())
				agentPersonal.setNetCommissionInd("Y");
			else
				agentPersonal.setNetCommissionInd("N");
			
			if(getEmployeeInd())
				agentPersonal.setEmployeeInd("Y");
			else
				agentPersonal.setEmployeeInd("N");
			
			if(getSsnVerifyInd())
				agentPersonal.setSsnVerifyInd("Y");
			else
				agentPersonal.setSsnVerifyInd("N");
			if(agentPersonal.getMinCheckOverride() == 0.0)
				agentPersonal.setMinCheckOverrideInd("N");
			else
				agentPersonal.setMinCheckOverrideInd("Y");

			agentPersonal.setAgentId(DAOUtils.getJustifiedString(agentPersonal.getAgentId().trim(), 10));
			agentPersonal.setAgencyNumber(DAOUtils.getJustifiedString(agentPersonal.getAgencyNumber().trim(), 6));
			/*Pay Information data*/
			AgentPersonalPayInformation payInformation = (AgentPersonalPayInformation)getBean("agentPersonalPayInformation");
			payInformation.init(getUserContext());
			payInformation.setProductType("");
			payInformation.setPaymentMethod(getPaymentMethod());
			payInformation.setStatementMethod(getStatementMethod());
			payInformation.setFrequencyCode(getFrequencyCode());
			agentPersonal.getAgentPersonalPayInformation().clear();
			agentPersonal.getAgentPersonalPayInformation().add(payInformation);
			
			// Start Added for Comm Options
			long counter = 0;
			for (Iterator<AgentPersonalAgentPlan> iterator = agentPersonal.getAgentPersonalAgentPlan().iterator(); iterator.hasNext();) {
				iterator.next();
				counter++;
			}
			if(counter == 0){
				counter = 99;
			}
			agentPersonal.setAgentPlanRecCtr(counter);
			//End Added for Comm Options
// SHK
			agentPersonal.setAccountType(getAccountType());
			agentPersonal.setStatementInd(getStatementIndicator());
			agentPersonal.setOriginalCompCode(getOriginalCompany());
			agentPersonal.setNationalProducerNumber(getNationalProducerNumber());
			agentPersonal.setEntityId(getEntityId());
			if (getDoNotMail()) {
				agentPersonal.setDoNotMail("Y");
			} else {
				agentPersonal.setDoNotMail(" ");
			}
// SHK
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setUpMaintenanceContext()throws Exception
	{
		Producer producer = new ProducerImpl();
		ServiceParam param = buildServiceParam();
		
		producer.setProducerId(DAOUtils.getJustifiedString(agentPersonal.getAgentId().trim(), 10));
		producer.setCompanyCode(agentPersonal.getCompanyCode());
		
		producer = ((DetailedSearchService)getService("detailedSearchService")).findProducer(param, producer);

		// Deal with null producer.
		if (producer == null)
		{
			FacesUtils.addErrorMessage(errorUtil.getMessage("producer_error"));
			throw new Exception();
		}
		
		// Add producer to user context and set MODE
		((PPlusUserContext)getUserContext()).setCurrentProducer(producer);
		((PPlusUserContext)getUserContext()).setCompanyCode(agentPersonal.getCompanyCode());
		PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
				
		sessionData.initProducer(producer);
		
		// If the Producer slider isn't the currently open one, then open it.
		String activeTab = quickTabBackingBean.getActiveTab();
		if ((activeTab == null) || (activeTab.trim().length() == 0))
			quickTabBackingBean.setActiveTab("ProducerSlider");

	}
	
	public String addCommOptions()throws BusinessObjectException
	{
		setDefaultCommValues();
		
		setCommOptionsDisplayMode("A");
		
		if(agentPersonal.getAgentPersonalAgentPlan().size() == 0)
			agentPersonalAgentPlan = agentPersonal.createAgentPersonalAgentPlan();
		
		return "success";
	}
    
    /**
     * Create a new instance of copy object used to encapsulate Comm.Options Detail information.
     * 
     * @return String
     * 			String constant used for JSF navigation.
     */
    public String updateCommOptions()throws BusinessObjectException
	{
		setCommOptionsDisplayMode("U");
		mapCommOptionsFieldsWithSelectedIndexRow();
		
		return "success";
	}
    
	public String deleteCommOptions()throws BusinessObjectException
	{
		String rowIndex = parseSelectedTableRowIds(getAgentPersonalAgentPlanSelectedRows());
	
		if(rowIndex == null || rowIndex.trim().length() == 0)
		{
		FacesUtils.addErrorMessage(errorUtil.getMessage("no_record"));
		FacesUtils.getCurrentViewId();
		}
		agentPersonal.getAgentPersonalAgentPlan().remove(new Integer(rowIndex).intValue());
		clearCommOptionDetailFields();
		setFieldChangeInd(true);
		return FacesUtils.getCurrentViewId();
	} 
	
	private void setDefaultCommValues() throws BusinessObjectException {
		
		// Making Sure that no row is selected
		setAgentPersonalAgentPlanSelectedRows("");
		clearCommOptionDetailFields();
	}
	
	private void validate() throws BusinessObjectException 
	{
		//payNameCodeErr = "N";
		boolean check = false;
		if(agentPersonal.getSexCode().trim().equalsIgnoreCase(""))
			FacesUtils.addErrorMessage("agentPersonalSexCode", errorUtil.getMessage("no_gender"));
		else if(agentPersonal.getSexCode().equalsIgnoreCase("E"))
		{
			if(agentPersonal.getMprPayNameCode().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("agentPersonalMprPayNameCode", errorUtil.getMessage("no_mpr_pay_name_code"));
			else if(!agentPersonal.getMprPayNameCode().equalsIgnoreCase("C"))
				check = true;
			else if(agentPersonal.getCorporateName().trim().length() == 0)
				FacesUtils.addErrorMessage("agentPersonalCorporateName", errorUtil.getMessage("no_corp_name"));
		}else{
			if(agentPersonal.getMprPayNameCode().equalsIgnoreCase(""))
				FacesUtils.addErrorMessage("agentPersonalMprPayNameCode", errorUtil.getMessage("no_mpr_pay_name_code"));
			else if(agentPersonal.getMprPayNameCode().equalsIgnoreCase("C"))
				check = true;
			else if(agentPersonal.getMprPayNameCode().equalsIgnoreCase("N"))
			{
				if(agentPersonal.getCorporateName()==null || agentPersonal.getCorporateName().trim().length()==0)
					FacesUtils.addErrorMessage("agentPersonalCorporateName", errorUtil.getMessage("no_corp_name"));
			}else{
				if(agentPersonal.getLastName()==null || agentPersonal.getLastName().trim().length()==0)
					FacesUtils.addErrorMessage("agentPersonalLastName", errorUtil.getMessage("no_last_name"));
			}
		}

		if(check == true)
			FacesUtils.addErrorMessage("agentPersonalMprPayNameCode", errorUtil.getMessage("combination_mismatch"));
		
		
		if(!agentPersonal.getNationalProdNo().matches("[0-9]+") && agentPersonal.getNationalProdNo().length()>0)
			FacesUtils.addErrorMessage("agentPersonalNationalProdNo", errorUtil.getMessage("non_numeric_npn"));
		
		if(agentPersonal.getEffectiveDate() == null)
			FacesUtils.addErrorMessage("mainform:agentPersonalEffectiveDate", errorUtil.getMessage("no_eff_dte"));
		
		if(agentPersonal.getAgentType().trim().length() == 0)
			FacesUtils.addErrorMessage("agentPersonalAgentType", errorUtil.getMessage("no_prod_type"));
		
		if(agentPersonal.getAgencyNumber().trim().length() == 0)
			FacesUtils.addErrorMessage("agentPersonalAgencyNumber", errorUtil.getMessage("no_ofc_id"));
		
		if(agentPersonal.getRegionCode().trim().length() == 0)
			FacesUtils.addErrorMessage("agentPersonalRegionCode", errorUtil.getMessage("no_reg_cde"));
		
		if(agentPersonal.getAddressLine1().trim().length() == 0)
			FacesUtils.addErrorMessage("agentPersonalAddressLine1", errorUtil.getMessage("no_add_line1"));
		
		if(agentPersonal.getCityCode().trim().length() == 0)
			FacesUtils.addErrorMessage("agentPersonalCityCode", errorUtil.getMessage("no_city_cde"));
		
		if(agentPersonal.getStateCode().trim().length() == 0)
			FacesUtils.addErrorMessage("agentPersonalStateCode", errorUtil.getMessage("no_state_code"));
		
		if(agentPersonal.getZipPostalCode().trim().length() == 0)
			FacesUtils.addErrorMessage("agentPersonalZipPostalCode", errorUtil.getMessage("no_zip_cde"));
		
		if(agentPersonal.getCountryCode().trim().length() == 0)
			FacesUtils.addErrorMessage("agentPersonalCountryCode", errorUtil.getMessage("no_country_cde"));

		if(agentPersonal.getAgentPersonalPayInformation().get(0).getPaymentMethod().trim().length() == 0)
			FacesUtils.addErrorMessage("paymentMethod", errorUtil.getMessage("invalid_pay_meth"));
		if(agentPersonal.getAgentPersonalPayInformation().get(0).getFrequencyCode().trim().length() == 0)
			FacesUtils.addErrorMessage("frequencyCode", errorUtil.getMessage("invalid_freq_cde"));
		
		if(agentPersonal.getAgentPersonalPayInformation().get(0).getStatementMethod().trim().length() == 0)
			FacesUtils.addErrorMessage("statementMethod", errorUtil.getMessage("invalid_stat_meth"));
		
		if(agentPersonal.getEoPolicyNumber() != null && !agentPersonal.getEoPolicyNumber().trim().equals("")){
			
			if(agentPersonal.getEoEffectiveDate()== null){
				FacesUtils.addErrorMessage("agentPersonalEoEffectiveDate", errorUtil.getMessage("no_eo_eff_dte"));
			}
			
			if(agentPersonal.getEoEndDate()== null){
				FacesUtils.addErrorMessage("agentPersonalEoEndDate", errorUtil.getMessage("no_eo_end_dte"));
			}
			
			if(agentPersonal.getEoEffectiveDate()!=null && agentPersonal.getEoEndDate()!=null){
				if(agentPersonal.getEoEndDate().before(agentPersonal.getEoEffectiveDate())){
					FacesUtils.addErrorMessage("agentPersonalEoEndDate", errorUtil.getMessage("end_dte_lt_eff_dte"));
				}
			}
		}
		
		if(agentPersonal.getEoEffectiveDate()!=null || agentPersonal.getEoEndDate()!=null){
			if(agentPersonal.getEoPolicyNumber() == null || agentPersonal.getEoPolicyNumber().trim().equals("")){
				FacesUtils.addErrorMessage("agentPersonalEoPolicyNumber", errorUtil.getMessage("no_eo_pol_num"));
			}
		}
		
		boolean isAccountEntered = false;	
		if (agentPersonal.getAccountNumber() != null && agentPersonal.getAccountNumber().trim().length() > 0)
			isAccountEntered = true;
			
		boolean isRoutingEntered = false;
// SHK
		if (agentPersonal.getTransitRoutingNumber() != null && agentPersonal.getTransitRoutingNumber().trim().length() > 0)
// SHK
			isRoutingEntered = true;
		
		
		boolean isEftPayment = false;
		AgentPersonalPayInformation info;
		
		Iterator<AgentPersonalPayInformation> i = agentPersonal.getAgentPersonalPayInformation().iterator();
		while (i.hasNext()) {
			info = i.next();
			if (info.getPaymentMethod() != null) 
				if (info.getPaymentMethod().equalsIgnoreCase("E")) {
					isEftPayment = true;
					break;
				}
		}
				
		if (isEftPayment) {
			if(!(isAccountEntered && isRoutingEntered )){
				FacesUtils.addErrorMessage("agentPersonalTransitRoutingNumber",errorUtil.getMessage("C112") );
				 				
			}
		}
		
		if(agentPersonal.getNetCommissionInd().equalsIgnoreCase("Y"))
		{
			if(agentPersonal.getNetCommEligibilityDate()== null){
				FacesUtils.addErrorMessage("agentPersonalNetCommEligibilityDate", errorUtil.getMessage("no_net_comm_dte"));
								
			}else if(agentPersonal.getNetCommEligibilityDate().before(agentPersonal.getEffectiveDate()))
			{
				FacesUtils.addErrorMessage("agentPersonalNetCommEligibilityDate", errorUtil.getMessage("C499"));
			}
		}
	}
	

	public void agentPersonalAgentPlanSelectedRowChanged(javax.faces.event.ValueChangeEvent event)
	{
		UIComponent component =event.getComponent();
		
		if(component instanceof UIInput) {
			UIInput input = (UIInput)component;
			input.updateModel(FacesContext.getCurrentInstance());
		}
		
		FacesContext.getCurrentInstance().renderResponse(); 
		FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"Commission_Options");
	}
	
	private void validateCommInfo()
	{ 
		if(agentPersonalAgentPlan.getPlanCode().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("agentPersonalAgentPlanPlanCode", errorUtil.getMessage("invalid_product_name"));
		}
		
	} 

	void clearCommOptionDetailFields()throws BusinessObjectException
	{
		agentPersonalAgentPlan = agentPersonal.createAgentPersonalAgentPlan();
		setCommissionOptInd1(false);
		setCommissionOptInd2(false);
		setCommissionOptInd3(false);
		setCommissionOptInd4(false);
		setCommissionOptInd5(false);
		setCommissionOptInd6(false);
	}
	
	private void mapCommOptDetailFields() throws BusinessObjectException {

		if(getCommissionOptInd1())
			agentPersonalAgentPlan.setCommissionOptInd1("Y");
		else{
			agentPersonalAgentPlan.setCommissionOptInd1("N");
		}
	
		if(getCommissionOptInd2())
			agentPersonalAgentPlan.setCommissionOptInd2("Y");
		else{
			agentPersonalAgentPlan.setCommissionOptInd2("N");
		}
	
		if(getCommissionOptInd3())
			agentPersonalAgentPlan.setCommissionOptInd3("Y");
		else{
			agentPersonalAgentPlan.setCommissionOptInd3("N");
		}
	
		if(getCommissionOptInd4())
			agentPersonalAgentPlan.setCommissionOptInd4("Y");
		else{
			agentPersonalAgentPlan.setCommissionOptInd4("N");
		}
	
		if(getCommissionOptInd5())
			agentPersonalAgentPlan.setCommissionOptInd5("Y");
		else{
			agentPersonalAgentPlan.setCommissionOptInd5("N");
		}
	
		if(getCommissionOptInd6())
			agentPersonalAgentPlan.setCommissionOptInd6("Y");
		else{
			agentPersonalAgentPlan.setCommissionOptInd6("N");
		}
	}
	
	private AgentPersonalAgentPlan mapCommOptionsFieldsWithSelectedIndexRow()throws BusinessObjectException
	{
		AgentPersonalAgentPlan selObject = getAgentPersonalAgentPlanSelectedObject();
		
		agentPersonalAgentPlan.setPlanCode(selObject.getPlanCode());
		
		if(selObject.getCommissionOptInd1().equalsIgnoreCase("Y"))
			setCommissionOptInd1(true);
		else
			setCommissionOptInd1(false);
		
		if(selObject.getCommissionOptInd2().equalsIgnoreCase("Y"))
			setCommissionOptInd2(true);
		else
			setCommissionOptInd2(false);
		
		if(selObject.getCommissionOptInd3().equalsIgnoreCase("Y"))
			setCommissionOptInd3(true);
		else
			setCommissionOptInd3(false);
		
		if(selObject.getCommissionOptInd4().equalsIgnoreCase("Y"))
			setCommissionOptInd4(true);
		else
			setCommissionOptInd4(false);
		
		if(selObject.getCommissionOptInd5().equalsIgnoreCase("Y"))
			setCommissionOptInd5(true);
		else
			setCommissionOptInd5(false);
		
		if(selObject.getCommissionOptInd6().equalsIgnoreCase("Y"))
			setCommissionOptInd6(true);
		else
			setCommissionOptInd6(false);
		
		return selObject;
	}
	
	 /**
     * Respond to click on the OK button in the modal dialog.
     * 
     * @return String
     * 			String constant used for JSF navigation.
	 * @throws BusinessObjectException 
     */
	public String submitModalDialog() throws BusinessObjectException
	{
		
		/**Submit COMMISSION OPTIONS MODAL DIALOG*/
		if(getCommOptionsDisplayMode().trim().length() != 0)
		{
			validateCommInfo();
			if(FacesUtils.hasErrorMessages())
				return FacesUtils.getCurrentViewId();
		
			mapCommOptDetailFields();
			
			if (getCommOptionsDisplayMode().equals("A"))
			{
				try
				{
					agentPersonal.getAgentPersonalAgentPlan().add(agentPersonalAgentPlan);
				}
				catch (ArrayIndexOutOfBoundsException e)
				{
					setCommOptionsDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
				catch (Exception e)
				{
					setCommOptionsDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
				setAgentPersonalAgentPlanSelectedRows("");
			}
			
			if (getCommOptionsDisplayMode().equals("U"))
			{
				try
				{
					String rowIndex = parseSelectedTableRowIds(getAgentPersonalAgentPlanSelectedRows());
				
					agentPersonal.getAgentPersonalAgentPlan().remove(new Integer(rowIndex).intValue());
					agentPersonal.getAgentPersonalAgentPlan().add(new Integer(rowIndex).intValue() , agentPersonalAgentPlan);

				}
				catch (Exception e)
				{
					setCommOptionsDisplayMode("");
					baseErrorUtil.addBundleMessage("table_overflow");
					return "failure";
				}
			}
			
			setCommOptionsDisplayMode("");
			setFieldChangeInd(true);
			clearCommOptionDetailFields();
			
			return "success";
		}
		
		return "failure" ;
	}
	
	/**
	 * Respond to user clicking on the Cancel button in 
	 * a modal dialog.
	 * 
	 * @return String 
	 *          String constant used for JSF navigation.
	 */
	public String cancelModalDialog()
	{
		FacesContext context = FacesContext.getCurrentInstance();
		UIComponent modalDialogForm = null;
		
		/**CANCEL COMMISSION OPTIONS MODAL DIALOG*/
		if(getCommOptionsDisplayMode().trim().length() != 0)
		{
			setCommOptionsDisplayMode("");

			modalDialogForm = context.getViewRoot().findComponent("agentPlanRecordDetailGroup");
			if (modalDialogForm != null)
				modalDialogForm.getChildren().clear();
			
			return "success";
		}
		return "failure";
	} 
		
	private void attachTemplate()
	throws CopyObjectException, BusinessObjectException
	{
	    try {
	    	ServiceParam param = buildServiceParam();
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			
			inquiryRequest.setCompanyCode(getUserContext().getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(getTemplateId().trim(), 10));
			
			AgentPersonalCopyObject agentPersonalTemp = (AgentPersonalCopyObject)getBean("agentPersonal");
			AgentTemplateCopyObject agentTemplate = (AgentTemplateCopyObject)((ProducerTemplateAddInitService)getService("producerTemplateAddInitService")).inquireTemplate(param, inquiryRequest);
			agentPersonalTemp.init(getUserContext(),agentTemplate.toBytes());
			agentPersonal = agentPersonalTemp;
			agentPersonal.setCorporateName("");
	    	agentPersonal.setLastName("");
	    	agentPersonal.setFirstName("");
	    	agentPersonal.setNamePrefix("");
	    	agentPersonal.setNameSuffix("");
	    	agentPersonal.setMiddleName("");
			agentPersonal.setTemplateId(DAOUtils.getJustifiedString(getTemplateId().trim(),10));
	    }
	    catch (BusinessException e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * @return the agreementsList
	 */
	public List<AgentCommissionTemplatesAcrData> getAgreementsList() {
		return agreementsList;
	}
	/**
	 * @param agreementsList the agreementsList to set
	 */
	public void setAgreementsList(
			List<AgentCommissionTemplatesAcrData> agreementsList) {
		this.agreementsList = agreementsList;
	}
	/**
	 * @return the contractsList
	 */
	public List<ContractsTemplateContracts> getContractsList() {
		return contractsList;
	}
	/**
	 * @param contractsList the contractsList to set
	 */
	public void setContractsList(List<ContractsTemplateContracts> contractsList) {
		this.contractsList = contractsList;
	}
	
}