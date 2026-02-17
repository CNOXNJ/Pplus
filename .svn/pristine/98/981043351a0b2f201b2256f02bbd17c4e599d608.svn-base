package com.csc.fsg.life.webapp.pplus.template;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateMaintenanceInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplatePayInformation;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;


/**
 * Basic backing bean for the ProducerTemplateMaintenance event.
 */
public class ProducerTemplateMaintenanceCustomBackingBean 
    extends ProducerTemplateMaintenanceBackingBean 
    
{
	
	InquiryRequest inquiryRequest;
	String companyCode;
	String templateId;
	
	private FacesErrorUtil errorUtil = null;
	
	
	/**
	 * Default constructor.
	 */
	public ProducerTemplateMaintenanceCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.template.ProducerTemplateMaintenanceCustom");
	}
	
	public void init() throws BusinessException {
		if (isInitialized())
			return;
		if(operation == null || operation.trim().equals("") || operation.equalsIgnoreCase("Inquiry")){
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext() ;
		templateId = pplusContext.getCurrentAgentTemplate().getAgentId();
		companyCode = pplusContext.getCompanyCode();
		fetchTemplate(templateId , companyCode);
		setOperation("Inquiry");
		}
	}
	
	private boolean fetchTemplate(String templateId , String companyCode) throws BusinessObjectException {
		
		try{
			ServiceParam param = buildServiceParam();
			
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(templateId.trim(),10));
			
			agentTemplate = (AgentTemplate)((ProducerTemplateAddInitService)getService("producerTemplateAddInitService")).inquireTemplate(param, inquiryRequest);
			
			if(agentTemplate != null)
				initializePageElements();
		}
		catch (BusinessException e)
		{
			String errorCode = ((BusinessMessage)(e.getMessages().get(0))).getCode();

			if(errorCode.equalsIgnoreCase("D211"))
				FacesUtils.addErrorMessage("agentId",errorUtil.getMessage("non_existing_temp_id"));
			return false;
		}
		catch (Exception e)
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return false;
		}
		finally{
			if (agentTemplate == null) {				
				agentTemplate = (AgentTemplate)getBean("agentTemplate");				
			}
		}
		return true ;
	}
	
	private void initializePageElements()
	{
		if(agentTemplate.getNetCommissionInd().equalsIgnoreCase("Y"))
			setNetCommissionInd(true);
		else
			setNetCommissionInd(false);
		
		if(agentTemplate.getEmployeeInd().equalsIgnoreCase("Y"))
			setEmployeeInd(true);
		else
			setEmployeeInd(false);
		
		AgentTemplatePayInformation agentTemplatePayInformation = agentTemplate.getAgentTemplatePayInformation().get(0);
		setPaymentMethod(agentTemplatePayInformation.getPaymentMethod());
		setStatementMethod(agentTemplatePayInformation.getStatementMethod());
		setFrequencyCode(agentTemplatePayInformation.getFrequencyCode());
	}
	
	public String processSubmit()
	{
		ServiceParam param = buildServiceParam();
		setOperation("UPDATE");
		if(validate().equalsIgnoreCase("pass"))
		{
			try {
				preSubmitHook();
				
				((ProducerTemplateMaintenanceInitService)getService("producerTemplateMaintenanceInitService")).updateTemplate(param, agentTemplate);
				
				// transaction processed successfully
				setFieldChangeInd(false);				
				FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
				FacesUtils.resetManagedBean("ProducerTemplateMaintenanceBackingBean");
				
			} catch (ServiceManagerException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
				saveMessages();
				return "failure";
			} catch (BusinessException e) {
				e.printStackTrace();
				FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
				saveMessages();
				return "failure";
			}
			return "success" ;
		}
		
		return "failure" ;
		
	}
	
	public String processDelete()
	{
		ServiceParam param = buildServiceParam();
		
		try {
			PPlusUserContext pplusContext = (PPlusUserContext) getUserContext() ;
			agentTemplate = pplusContext.getCurrentAgentTemplate();
			
			((ProducerTemplateMaintenanceInitService)getService("producerTemplateMaintenanceInitService")).deleteTemplate(param, agentTemplate);
			
			// transaction processed successfully
			FacesUtils.addInfoMessage(agentTemplate.getAgentId() + baseErrorUtil.getMessage("template_delete_successful"));
			
		} catch (ServiceManagerException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "failure" ;
		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			saveMessages();
			return "failure" ;
		}
		//FacesUtils.resetManagedBean("ProducerTemplateMaintenanceBackingBean");
		return "NAME_SEARCH" ;
		
	}
	
	public String processCancel()
	{
		FacesUtils.resetManagedBean("ProducerTemplateMaintenanceBackingBean");
		
		return "TEMPLATE_MAINT_PRODUCER";
	}
	
	private void preSubmitHook() throws BusinessObjectException
	{
		if(getNetCommissionInd())
			agentTemplate.setNetCommissionInd("Y");
		else
			agentTemplate.setNetCommissionInd("N");
		
		if(getEmployeeInd())
			agentTemplate.setEmployeeInd("Y");
		else
			agentTemplate.setEmployeeInd("N");
		
		agentTemplate.setAgencyNumber(DAOUtils.getJustifiedString(agentTemplate.getAgencyNumber(), 6));
		
		AgentTemplatePayInformation agentTemplatePayInformation = agentTemplate.createAgentTemplatePayInformation();
		agentTemplatePayInformation.setFrequencyCode(getFrequencyCode());
		agentTemplatePayInformation.setPaymentMethod(getPaymentMethod());
		agentTemplatePayInformation.setStatementMethod(getStatementMethod());
		agentTemplate.getAgentTemplatePayInformation().clear();
		agentTemplate.getAgentTemplatePayInformation().add(agentTemplatePayInformation);

	}
	
	private String validate()
	{
		String result = "pass" ;
		if(agentTemplate.getEffectiveDate() == null)
		{
			FacesUtils.addErrorMessage("agentTemplateEffectiveDate", errorUtil.getMessage("no_eff_dte"));
			result = "fail";
		}
		
		if(agentTemplate.getAgentType().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("agentTemplateAgentType", errorUtil.getMessage("no_product_type"));
			result = "fail";
		}
		
		if(agentTemplate.getAgencyNumber().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("agentTemplateAgencyNumber", errorUtil.getMessage("no_ofc_id"));
			result = "fail";
		}
		
		if(agentTemplate.getRegionCode().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("agentTemplateRegionCode",errorUtil.getMessage("no_region") );
			result = "fail";
		}
		
		if(getPaymentMethod().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("paymentMethod", errorUtil.getMessage("invalid_pay_meth"));
			result = "fail";
		}
		
		if(getFrequencyCode().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("frequencyCode", errorUtil.getMessage("invalid_freq_cde"));
			result = "fail";
		}
		
		if(getNetCommissionInd()){
			if(agentTemplate.getNetCommEligibilityDate()==null){
				FacesUtils.addErrorMessage("agentTemplateNetCommEligibilityDate",errorUtil.getMessage("no_net_comm_dte"));
				result = "fail";
			}
			
			if(agentTemplate.getNetCommEligibilityDate()!=null && agentTemplate.getEffectiveDate()!= null){
				if(agentTemplate.getNetCommEligibilityDate().before(agentTemplate.getEffectiveDate())){
					FacesUtils.addErrorMessage("agentTemplateNetCommEligibilityDate",errorUtil.getMessage("net_comm_dte_lt_eff_dte"));
					result = "fail";
				}
			}
		}
		return result ;
	}
}