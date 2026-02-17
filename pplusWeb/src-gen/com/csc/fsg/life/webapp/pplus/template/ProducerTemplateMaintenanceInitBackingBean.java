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
import com.csc.fsg.life.pplus.producer.bo.AgentTemplates;
import com.csc.fsg.life.pplus.producer.bo.AgentTemplatesAgtList;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerTemplateMaintenanceInitService;

/**
 * Basic backing bean for the ProducerTemplateMaintenanceInit event.
 */
public class ProducerTemplateMaintenanceInitBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "templates.maintenance.templatemaintenance";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AgentTemplates Business Object. */
	protected AgentTemplates agentTemplates;
	
	/** Non-Business Object field for property companyCode. */
	protected String companyCode;

	/** Non-Business Object field for property agentId. */
	protected String agentId;

	/** Non-Business Object field for property corporateName. */
	protected String corporateName;

	/** Non-Business Object field for property templateType. */
	protected String templateType;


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
		
		agentTemplates = (AgentTemplates)initObject(agentTemplates, AgentTemplates.class);

		
		// Presentation only default values
		companyCode = SelectHelper.getDefaultValue(getUserContext(), "CompanyCode");
		templateType = SelectHelper.getDefaultValue(getUserContext(), "TemplateType");
		setInitialized(true);	
	}

	/**
	 * Gets the ProducerTemplateMaintenanceInitService business service.
	 * @return The service.
	 */
	public ProducerTemplateMaintenanceInitService getProducerTemplateMaintenanceInitService()
	{
		return (ProducerTemplateMaintenanceInitService)getService("producerTemplateMaintenanceInitService");
	}

	/**
	 * Returns the AgentTemplates business object.
	 * @return the AgentTemplates business object.
	 * @see #setAgentTemplates
	 */
	public AgentTemplates getAgentTemplates()
	{
		return agentTemplates;
	}
	
	/**
	 * Sets the AgentTemplates business object.
	 * @param agentTemplates the new value for the AgentTemplates business object.
	 * @see #getAgentTemplates
	 */
	public void setAgentTemplates(AgentTemplates agentTemplates)
	{
		this.agentTemplates = agentTemplates;
	}

	/**
	 * Returns the CompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompanyCode presentation only field.
	 * @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return companyCode;
	}
		
	/**
	 * Sets the CompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompanyCode presentation only field.
	 * @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		companyCode = value;
	}

	/**
	 * Returns the AgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentId presentation only field.
	 * @see #setAgentId
	 */
	public String getAgentId()
	{
		return agentId;
	}
		
	/**
	 * Sets the AgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentId presentation only field.
	 * @see #getAgentId
	 */
	public void setAgentId(String value)
	{
		agentId = value;
	}

	/**
	 * Returns the CorporateName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CorporateName presentation only field.
	 * @see #setCorporateName
	 */
	public String getCorporateName()
	{
		return corporateName;
	}
		
	/**
	 * Sets the CorporateName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CorporateName presentation only field.
	 * @see #getCorporateName
	 */
	public void setCorporateName(String value)
	{
		corporateName = value;
	}

	/**
	 * Returns the TemplateType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TemplateType presentation only field.
	 * @see #setTemplateType
	 */
	public String getTemplateType()
	{
		return templateType;
	}
		
	/**
	 * Sets the TemplateType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TemplateType presentation only field.
	 * @see #getTemplateType
	 */
	public void setTemplateType(String value)
	{
		templateType = value;
	}



	/**
	 * Selected rows for agentTemplatesAgtList table.
	 */
	private String agentTemplatesAgtListSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentTemplatesAgtList table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentTemplatesAgtListSelectedRows
	 */
	public String getAgentTemplatesAgtListSelectedRows()
	{
		return agentTemplatesAgtListSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentTemplatesAgtListClearSelectedRows(ActionEvent e)	
	{
		agentTemplatesAgtListSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentTemplatesAgtList table. 
	 * @param value the new selected rows.
	 * @see #getAgentTemplatesAgtListSelectedRows
	 */
	public void setAgentTemplatesAgtListSelectedRows(String value)
	{
		agentTemplatesAgtListSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentTemplatesAgtList.
	 * @return the selected object from table agentTemplatesAgtList.
	 */
	protected AgentTemplatesAgtList getAgentTemplatesAgtListSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentTemplatesAgtListSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentTemplatesAgtList)agentTemplatesAgtListTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable agentTemplatesAgtListData;
    
    public HtmlDataTable getAgentTemplatesAgtListData()
    {
        return agentTemplatesAgtListData;
    }
    
    public void setAgentTemplatesAgtListData(HtmlDataTable agentTemplatesAgtListData)
    {
        this.agentTemplatesAgtListData = agentTemplatesAgtListData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agentTemplatesAgtListDataClearSelectedPage()
    {
    	if (agentTemplatesAgtListData != null)
    	agentTemplatesAgtListData.setFirst(0);
    }
    
    private transient HtmlDataScroller agentTemplatesAgtListDataScroller;
    
    public HtmlDataScroller getAgentTemplatesAgtListDataScroller()
    {
        return agentTemplatesAgtListDataScroller;
    }
    
    public void setAgentTemplatesAgtListDataScroller(HtmlDataScroller agentTemplatesAgtListDataScroller)
    {
        this.agentTemplatesAgtListDataScroller = agentTemplatesAgtListDataScroller;
    }
    
    /**
     *	Set the AgentTemplatesAgtListDataScroller to the last page.
     */
    public void setAgentTemplatesAgtListDataScrollerToLastPage()
    {
		int rows = agentTemplatesAgtListDataScroller.getRows();
		int pageCount = agentTemplatesAgtListDataScroller.getPageCount();
		agentTemplatesAgtListData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for agentTemplatesAgtList table.
	 */
	protected SortHelper agentTemplatesAgtListSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentTemplatesAgtList table.
	 * @return the SortHelper object for the AgentTemplatesAgtList table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentTemplatesAgtListSorter()
	{
		return agentTemplatesAgtListSorter;
	}
	
	/**
	 * Data model for agentTemplatesAgtList table.
	 */
	protected List agentTemplatesAgtListTableModel = null;

    /**
	 * Returns the data model for the agentTemplatesAgtList table.
	 * @return the data model for the agentTemplatesAgtList table.
	 */
	public List getAgentTemplatesAgtListTableModel()
	{	
		List valuesBO = getAgentTemplates().getAgentTemplatesAgtList();

		// Build a new list so sorting doesn't affect business object.
		agentTemplatesAgtListTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentTemplatesAgtListTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentTemplatesAgtListSorter.sort(agentTemplatesAgtListTableModel);

		return agentTemplatesAgtListTableModel;
	}
	

	/**
	 * Build list of choices for companyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CompanyCode");
	}
	

	/**
	 * Build list of choices for templateType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTemplateTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TemplateType");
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