package com.csc.fsg.life.webapp.pplus.template;

import java.util.*;
import java.text.DecimalFormat;
import javax.faces.component.*;
import javax.faces.component.html.*;
import javax.faces.event.ValueChangeEvent;
import javax.faces.event.ActionEvent;
import javax.faces.model.*;

import org.apache.myfaces.custom.datascroller.HtmlDataScroller;

// logging
import org.apache.commons.logging.Log; 
import org.apache.commons.logging.LogFactory;

// utilities
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.csc.fsg.life.webapp.util.SortHelper;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.webapp.pplus.common.*;

// business objects
import com.csc.fsg.life.pplus.producer.bo.AgentTemplate;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateAddInitService;

/**
 * Basic backing bean for the ProducerTemplateAddInit event.
 */
public class ProducerTemplateAddInitBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "templates.add.templateadd";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AgentTemplate Business Object. */
	protected AgentTemplate agentTemplate;
	

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	@Override
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();
		
		agentTemplate = (AgentTemplate)initObject(agentTemplate, AgentTemplate.class);

		setInitialized(true);	
	}

	/**
	 * Gets the ProducerTemplateAddInitService business service.
	 * @return The service.
	 */
	public ProducerTemplateAddInitService getProducerTemplateAddInitService()
	{
		return (ProducerTemplateAddInitService)getService("producerTemplateAddInitService");
	}

	/**
	 * Returns the AgentTemplate business object.
	 * @return the AgentTemplate business object.
	 * @see #setAgentTemplate
	 */
	public AgentTemplate getAgentTemplate()
	{
		return agentTemplate;
	}
	
	/**
	 * Sets the AgentTemplate business object.
	 * @param agentTemplate the new value for the AgentTemplate business object.
	 * @see #getAgentTemplate
	 */
	public void setAgentTemplate(AgentTemplate agentTemplate)
	{
		this.agentTemplate = agentTemplate;
	}


	/**
	 * Build list of choices for agentTemplateCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentTemplateCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentTemplate(), "companyCode", getAgentTemplate().getCompanyCode());
	}
	


	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isSubmitRendered() {	return !isSuccessful(); }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the delete button is rendered.
	 * @return true unless the page has been successfully submitted.
	 */
	public boolean isDeleteRendered() {	return !isSuccessful(); }
	
    

    /**
	 * Returns the functional identifier used for security for this event.
	 * @return the functional identifier used for security for this event.
	 */
	public String getFunctionalIdentifier()
	{
		return functionalIdentifier;
	}

    /**
	 * Returns the business event type for this event.
	 * @return the business event type for this event.
	 */
	public String getBusinessEventType()
	{
		return businessEventType;
	}
	
}