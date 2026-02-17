package com.csc.fsg.life.webapp.pplus.template;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.exception.BusinessMessage;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplates;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplatesAgtList;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class ProducerTemplateMaintenanceInitCustomBackingBean extends
		ProducerTemplateMaintenanceInitBackingBean {

	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerTemplateMaintenanceInitCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.template.ProducerTemplateMaintenanceInitCustom");
	}
	//Inquiry
	private AgentTemplate agentTemplate;

	public AgentTemplate getAgentTemplate() { return agentTemplate; }
	public void AgentTemplate(AgentTemplate value) { agentTemplate = value; }	
	
	InquiryRequest inquiryRequest;
	private QuickTabBackingBean quickTabBackingBean;

	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }
	
	public void init()
	throws BusinessException
	{
		// Call framework first.
		if(!isInitialized())
		{
			/**
			 * To avoid rendering of unwanted Summary Bar, clear context
			 */
			((PPlusUserContext)getUserContext()).clearContext();		
			super.init();
			setCompanyCode(getUserContext().getCompanyCode());
			fetchtemplates();
		}
		
	}

	private String fetchtemplates() throws BusinessObjectException {
		try{
			ServiceParam param = buildServiceParam();
			
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(getCompanyCode());

			agentTemplates =(AgentTemplates)getProducerTemplateMaintenanceInitService().inquire(param, inquiryRequest);

		}
		catch (BusinessException e)
		{
			FacesUtils.addErrorMessages(e);
			return "failure";
		}
		catch (Exception e)
		{
			e.printStackTrace();
			String message = "Error ocurred while processing: "
				+ e.getMessage();
			FacesUtils.addInfoMessage(message);
			return "failure";
		}finally{
			if(agentTemplates==null){
				agentTemplates = (AgentTemplates)getBean("agentTemplates");
				agentTemplates.init(getUserContext());
			}
		}
		return "success";
	}
	
	private boolean fetchTemplate(String templateId , String companyCode) throws BusinessObjectException {
		
		try{
			ServiceParam param = buildServiceParam();
			
			inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());
			inquiryRequest.setCompanyCode(companyCode);
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(templateId.trim(),10));
			
			agentTemplate = (AgentTemplate)((ProducerTemplateAddInitService)getService("producerTemplateAddInitService")).inquireTemplate(param, inquiryRequest);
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
			return false;
		}
		return true ;
	}
	
	public void agentTemplatesAgtListSelectedRowChanged(ValueChangeEvent event) throws ServiceManagerException, BusinessException
	{
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		} else if (phaseId.equals(PhaseId.UPDATE_MODEL_VALUES)) {
			UIComponent component = event.getComponent();
			if (component instanceof UIInput) {
				UIInput input = (UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
			
			if(getAgentTemplatesAgtListSelectedObject()!=null)
				setDetailFields(getAgentTemplatesAgtListSelectedObject());
			
			if(event.getNewValue()==""){
				setAgentTemplatesAgtListSelectedRows(String.valueOf(event.getOldValue()));
			}
			
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(),null,"ProducerTemplateMaintenanceInit");
	
			FacesContext.getCurrentInstance().renderResponse();
		}
	}

	/**
	 * Set the values of the Row clicked by user in the detail fields.
	 * @throws BusinessObjectException 
	 */
	public void setDetailFields(AgentTemplatesAgtList agentTemplatesAgtList)throws BusinessObjectException
	{	
		setAgentId(agentTemplatesAgtList.getAgentId());
		setCorporateName(agentTemplatesAgtList.getName());
	}

	public String enterBtnClick()
	{
		String pageId = "" ;
		PPlusUserContext pplusContext = (PPlusUserContext) getUserContext();
		String activeTab = quickTabBackingBean.getActiveTab();
		String templateId = getAgentId() ;
		String companyCode = getCompanyCode() ;
		
		if(templateId == null || templateId.trim().length() == 0)
		{
			FacesUtils.addErrorMessage("agentId",errorUtil.getMessage("invalid_temp_id"));
			return "ProducerTemplateMaintenanceInit" ; 
		}
		
		if(companyCode == null || companyCode.trim().length() == 0)
		{
			FacesUtils.addErrorMessage("companyCode",errorUtil.getMessage("invalid_company_cde"));
			return "ProducerTemplateMaintenanceInit" ; 
		}
		
		try {
			if(!fetchTemplate(templateId , companyCode))
				return "failure";
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
		

		if(pplusContext != null)
		{
			((PPlusUserContext)getUserContext()).clearContext();
			((PPlusSessionData) getSessionData()).initTemplate(agentTemplate);
			((PPlusUserContext)getUserContext()).setCompanyCode(companyCode);
		}
		
		// If the Search slider isn't active , then open it.
	
		if ((activeTab == null) || (activeTab.trim().length() == 0) || !activeTab.equalsIgnoreCase("ClassicSearchSlider"))
			quickTabBackingBean.setActiveTab("ClassicSearchSlider");
		
		if(getTemplateType() != null && getTemplateType().trim().length() != 0)
			pageId = getTemplateType() ;
		
		if(pageId.equalsIgnoreCase("PRODUCER"))
			return "TEMPLATE_MAINT_PRODUCER" ;
		else if(pageId.equalsIgnoreCase("AGREEMENTS"))
			return "AgreementTemplateMaintenance" ;
		else if(pageId.equalsIgnoreCase("CONTRACTS"))
			return "TEMPLATE_MAINT_CONTRACT" ;
		else if(pageId.equalsIgnoreCase("DISTRIBUTION TABLE"))
			return "TEMP_DIST_IND" ;
		else if(pageId.equalsIgnoreCase("FINANCIAL ACCOUNTS"))
			return "TEMPLATE_MAINT_FINANCIAL_ACCOUNT_INDEX" ;
		else if(pageId.equalsIgnoreCase("ADDRESS"))
			return "TEMPLATE_MAINT_ADDRESS" ;
		else
		{
			FacesUtils.addErrorMessage("templateType",errorUtil.getMessage("invalid_temp_type"));
			quickTabBackingBean.setActiveTab("ClassicSearchSlider");
			return "ProducerTemplateMaintenanceInit" ;
		}	
			
	}
}
