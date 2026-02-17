package com.csc.fsg.life.webapp.pplus.template;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.dao.dataaccessor.DAOUtils;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.DetailedSearchService;
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.ibatis.common.jdbc.exception.NestedSQLException;

public class ProducerTemplateAddInitCustomBackingBean extends ProducerTemplateAddInitBackingBean{
	
	private FacesErrorUtil errorUtil = null;
	/**
	 * Default constructor.
	 */
	public ProducerTemplateAddInitCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.ProducerTemplateAddInitCustom");
	}
	public void init()
	throws BusinessException
	{
		// Call framework first.
		if(isInitialized()){
			return;
		}

		/**
		 * To avoid rendering of unwanted Summary Bar, clear context
		 */
		((PPlusUserContext)getUserContext()).clearContext();
		super.init();
		
		agentTemplate = (AgentTemplate)getBean("agentTemplate");
		agentTemplate.init(getUserContext());
		agentTemplate.setCompanyCode(getUserContext().getCompanyCode());
	}
	
	public String checkTemplate() throws BusinessObjectException{
		
		if(agentTemplate.getCompanyCode().trim().length()==0){
			FacesUtils.addErrorMessage("agentTemplateCompanyCode",errorUtil.getMessage("no_cmpny_cde"));
			return "ProducerTemplateAddInit";
		}
		
		boolean found =fetchTemplate();
		if(!found)
			found=fetchAgent();
		else{
			FacesUtils.addErrorMessage("agentTemplateAgentId",errorUtil.getMessage("invalid_temp_id"));
			return "ProducerTemplateAddInit";
		}
				
		if(found){
			FacesUtils.addErrorMessage("agentTemplateAgentId",errorUtil.getMessage("record_exists"));
			return "ProducerTemplateAddInit";
		}
		
		if(FacesUtils.hasErrorMessages())
			return "ProducerTemplateAddInit";

		((PPlusUserContext)getUserContext()).clearContext();
		if(agentTemplate == null)
			agentTemplate = (AgentTemplate)getBean("agentTemplate");
		((PPlusSessionData) getSessionData()).initTemplate(agentTemplate);
		((PPlusUserContext)getUserContext()).setMode(PPlusUserContext.MODE_TEMPLATE_ADD);
		
		return "ProducerTemplateAdd";
	}
	
	private boolean fetchAgent() {
		
		AprModel request = (AprModel)getBean("aprModel");
		request.setCompanyCode(agentTemplate.getCompanyCode());
		request.setAgentId(DAOUtils.getJustifiedString(agentTemplate.getAgentId().trim().toUpperCase(), 10));
		try{
			AprModel aprModel = ((DetailedSearchService)getService("detailedSearchService")).inquireAPRByCompanyCodeAgentId(request, getUserContext());
			if(aprModel!=null)
				return true;
			else
				return false;
			
		}catch (DataAccessException e) {
			String sqlState = ((NestedSQLException) e.getCause()).getSQLState();
			FacesUtils.addErrorMessage(sqlErrorUtil.getMessage(sqlState));
		}
		return false;
	}

	private boolean fetchTemplate()
	{
		// delegate to business service for fetch processing
		try
		{
			ServiceParam param = buildServiceParam();
			InquiryRequest inquiryRequest = (InquiryRequest)getBean("inquiryRequest");
			inquiryRequest.init(getUserContext());

			inquiryRequest.setCompanyCode(agentTemplate.getCompanyCode());
			inquiryRequest.setAgentId(DAOUtils.getJustifiedString(agentTemplate.getAgentId().trim().toUpperCase(), 10));

			
			agentTemplate= (AgentTemplate)((ProducerTemplateAddInitService)getService("producerTemplateAddInitService")).inquireTemplate(param, inquiryRequest);
		}
		catch (BusinessException e)
		{
			return false;
		}
		catch (Exception e)
		{
			e.printStackTrace();

			String message = "Error ocurred while processing: " + e.getMessage();
			FacesUtils.addErrorMessage(message);
			return false;
		}
		return true;
	}
	
	//Begin ** SPR 97 ** VA ** 7/25/2008 ** Rel 8.02
	/**
	 * Reset the page to its initial state
	 */
	public String processCancel(){
		FacesUtils.resetManagedBean("ProducerTemplateAddInitBackingBean");
		return "ProducerTemplateAddInit";
	}
	//End ** SPR 97 ** VA ** 7/25/2008 ** Rel 8.02
}
