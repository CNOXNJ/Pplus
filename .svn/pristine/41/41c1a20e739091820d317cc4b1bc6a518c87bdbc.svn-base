package com.csc.fsg.life.webapp.pplus.producer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.component.UIInput;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseId;
import javax.faces.event.ValueChangeEvent;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.bo.MprModel;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.arch.service.ClassicSearchService;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateMaintenanceInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplates;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplatesAgtList;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;


public class ProducerInitialCustomBackingBean
	extends ProducerInitialBackingBean
{
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerInitialCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerInitialCustom");
	}
	
	public void init()
		throws BusinessException
	{
		if(isInitialized())
			return ;

		// Call framework first.
		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
		((PPlusUserContext)getUserContext()).clearContext();		

		super.init();
		agentTemplates = (AgentTemplates)getBean("agentTemplates");
		producer = (Producer)getBean("producer");
		producer.setCompanyCode(getUserContext().getCompanyCode());
		populateAgentTemplatesAgtList();
	}
    	
	private void populateAgentTemplatesAgtList()
	throws BusinessException
	{	
		try
		{
			PPlusUserContext userContext = (PPlusUserContext)getUserContext();
			InquiryRequest inquiryRequest =(InquiryRequest)getBean("inquiryRequest");
			ServiceParam param = buildServiceParam();
			inquiryRequest.init(userContext);

			if(producer.getCompanyCode().trim().length() != 0)
			{
				inquiryRequest.setCompanyCode(producer.getCompanyCode());
				ProducerTemplateMaintenanceInitService producerTemplateService = (ProducerTemplateMaintenanceInitService)getService("producerTemplateMaintenanceInitService");
				agentTemplates =(AgentTemplates)producerTemplateService.inquire(param, inquiryRequest);
			}
		} 
		catch (BusinessException e) 
		{
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
		}catch (Exception e) 
		{
			e.printStackTrace();
			FacesUtils.addInfoMessage(e.getMessage());
		}finally{
			if(agentTemplates==null){
				agentTemplates = (AgentTemplates)getBean("agentTemplates");
				agentTemplates.init(getUserContext());
			}
		}
	}

	public String initiateProducerAdd() {
		// delegate to business service for Producer Add processing
		String page = "ProducerAdd";
		try {
			// Validation						
			if(!validate())
				return "";

			AgentPersonal agentPersonal = (AgentPersonal)getBean("agentPersonal");
			agentPersonal.init(getUserContext());
			
			agentPersonal.setAgentId(DAOUtils.getJustifiedString(producer.getProducerId(), 10));
			agentPersonal.setCompanyCode(producer.getCompanyCode());
			agentPersonal.setTaxNumber(producer.getTaxId());
			agentPersonal.setTaxSuffix(producer.getTaxSuffix());
 			
			// Process Before Submit 
			if(!preSubmitHook())
					return "";
			
			if(getTemplateId()!=null && getTemplateId().trim().length()>0)
				page = "TemplateContractsAgreements"; 
					
			PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
			sessionData.initProducer(producer);
			((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_PRODUCER_ADD);

		} catch (BusinessException e) {
			e.printStackTrace();
			FacesUtils.addErrorMessages(e);
			return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
			return "failure";
		}
		
		return page;
	}	
	
	private boolean preSubmitHook()
	{
		MprModel mprRequestData = (MprModel)getBean("mprModel");
		AprModel requestData = (AprModel)getBean("aprModel");
		
		/** checking if APR already exist*/
		
		requestData.setCompanyCode(producer.getCompanyCode());
		requestData.setAgentId(producer.getProducerId());
		AprModel aprData =null;
		try 
		{
			aprData = ((DetailedSearchService)getService("detailedSearchService")).inquireAPRByCompanyCodeAgentId(requestData, getUserContext());	
		}
		catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
			
		//Start ** SPR 56 ** 7/22/2008 ** VA ** Rel 8.02
		if(producer.getProducerId().equalsIgnoreCase(getTemplateId()))
		{
			FacesUtils.addErrorMessage("producerProducerId", errorUtil.getMessage("same_prod_id_temp_id_error"));
			return false;
		}
		
		List<AgentTemplatesAgtList> templateList = getAgentTemplatesAgtListTableModel();
		boolean prod_InValid = false ;
		if(producer.getProducerId().trim().length() > 0)	
		{
			for (Iterator<AgentTemplatesAgtList> iterator = templateList.iterator(); iterator.hasNext();) {
				AgentTemplatesAgtList object = iterator.next();
				
				if(producer.getProducerId().trim().equalsIgnoreCase(object.getAgentId().trim()))
				{
					prod_InValid = true ;
					//setTemplateName(object.getName());
					break ;
				}	
				
			}
			
			if(prod_InValid)
			{
				FacesUtils.addErrorMessage("producerProducerId", errorUtil.getMessage("record_exists"));
				return false;
			}
		}
		//End ** SPR 56 ** 7/22/2008 ** VA ** Rel 8.02
		if(aprData != null)
		{
			// Agent ID already exists, error out
			FacesUtils.addErrorMessage("producerProducerId", errorUtil.getMessage("agt_exists"));
			return false;
		}
			
		/** checking if MPRs exist with the entered Agent ID*/
		
		mprRequestData.setTaxNumber(producer.getTaxId());
		mprRequestData.setTaxSuffix(producer.getTaxSuffix());
		mprRequestData.setMstrCompanyCode(producer.getCompanyCode());
		List<MprModel> mprData = new ArrayList<MprModel>();
		try 
		{
			mprData = ((ClassicSearchService)getService("classicSearchService")).inquireMPR(mprRequestData, getUserContext());
		}
		catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
		

		// Only one record should EVER exist so error out if another one exists
		if(mprData.size()>1)
		{
			FacesUtils.addErrorMessage("producerProducerId", errorUtil.getMessage("multiple_mpr_error"));
			return false;
		}
		
		return true;
	}
	
	private boolean validate()
	{
		boolean template_InValid = true ;
		
		if(producer.getCompanyCode().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("producerCompanyCode", errorUtil.getMessage("no_cmpny_cde"));
		}
		
		if(producer.getProducerId().trim().length() == 0)
		{
			FacesUtils.addErrorMessage("producerProducerId", errorUtil.getMessage("no_agt_id"));
		}
		
		if(producer.getTaxId()== null || !producer.getTaxId().matches("[0-9]+") || producer.getTaxId().trim().length() < 9)
		{
			FacesUtils.addErrorMessage("producerTaxId", "Enter 9 digit number for TaxID");
		}
		
		if(FacesUtils.hasErrorMessages())
			return false;
		
		List<AgentTemplatesAgtList> templateList = getAgentTemplatesAgtListTableModel();
		
		if(getTemplateId().trim().length() > 0)	
		{
			for (Iterator<AgentTemplatesAgtList> iterator = templateList.iterator(); iterator.hasNext();) {
				AgentTemplatesAgtList object = iterator.next();
				
				if(getTemplateId().trim().equalsIgnoreCase(object.getAgentId().trim()))
				{
					template_InValid = false ;
					setTemplateName(object.getName());
					break ;
				}	
				
			}
			
			if(template_InValid)
			{
				FacesUtils.addErrorMessage("templateId", errorUtil.getMessage("invalid_temp_id"));
				return false;
			}
		}
		
		return true ;
	}
	
	public void agentTemplatesAgtListSelectedRowChanged(ValueChangeEvent event)
	{
		PhaseId phaseId = event.getPhaseId();
		if (phaseId.equals(PhaseId.ANY_PHASE)) {
			event.setPhaseId(PhaseId.UPDATE_MODEL_VALUES);
			event.queue();
		} else if (phaseId.equals(PhaseId.UPDATE_MODEL_VALUES)) {
			UIComponent component= event.getComponent();
			if(component instanceof UIInput){
				UIInput input=(UIInput) component;
				input.updateModel(FacesContext.getCurrentInstance());
			}
			
			AgentTemplatesAgtList template = getAgentTemplatesAgtListSelectedObject();
			if(template != null){
				setTemplateId(template.getAgentId());
				setTemplateName(template.getName());
			}
			FacesContext.getCurrentInstance().getApplication().getNavigationHandler().handleNavigation(FacesContext.getCurrentInstance(), null, "failure");
			FacesContext.getCurrentInstance().renderResponse();		
		}
	}	
}
