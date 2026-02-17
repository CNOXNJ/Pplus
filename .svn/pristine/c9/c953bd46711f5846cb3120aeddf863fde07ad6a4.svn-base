package com.csc.fsg.life.webapp.pplus.policy;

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
import com.csc.fsg.life.pplus.policy.bo.AgentCommissions;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionsAcrArea;
import com.csc.fsg.life.pplus.policy.bo.AgentChangeTransaction;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyProducerReplacementService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the PolicyProducerReplacement event.
 */
public class PolicyProducerReplacementBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "policy.maintenance.policyproducerreplacement";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AgentChangeTransaction Business Object. */
	protected AgentChangeTransaction agentChangeTransaction;
	
	/** AgentCommissions Business Object. */
	protected AgentCommissions agentCommissions;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property requestedFromHistory. */
	protected boolean requestedFromHistory;

	/** Non-Business Object field for property level1AgentRoleCode. */
	protected String level1AgentRoleCode;

	/** Non-Business Object field for property originationDate. */
	protected Date originationDate;

	/** Non-Business Object field for property reversalCode. */
	protected boolean reversalCode;

	/** Non-Business Object field for property oldAgentName. */
	protected String oldAgentName;

	/** Non-Business Object field for property newAgentName. */
	protected String newAgentName;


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
		
		agentChangeTransaction = (AgentChangeTransaction)initObject(agentChangeTransaction, AgentChangeTransaction.class);
		agentCommissions = (AgentCommissions)initObject(agentCommissions, AgentCommissions.class);

		setInitialized(true);	
	}

	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Pending Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Pending Events page. 
	 */
	@Override
	protected boolean isNavigationToPendingEventsSupported()
	{
		return true;
	}
	
	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Error Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Error Events page. 
	 */
	@Override
	protected boolean isNavigationToErrorEventsSupported()
	{
		return true;
	}
	
	/**
	 * Gets the PolicyProducerReplacementService business service.
	 * @return The service.
	 */
	public PolicyProducerReplacementService getPolicyProducerReplacementService()
	{
		return (PolicyProducerReplacementService)getService("policyProducerReplacementService");
	}

	/**
	 * Returns the AgentChangeTransaction business object.
	 * @return the AgentChangeTransaction business object.
	 * @see #setAgentChangeTransaction
	 */
	public AgentChangeTransaction getAgentChangeTransaction()
	{
		return agentChangeTransaction;
	}
	
	/**
	 * Sets the AgentChangeTransaction business object.
	 * @param agentChangeTransaction the new value for the AgentChangeTransaction business object.
	 * @see #getAgentChangeTransaction
	 */
	public void setAgentChangeTransaction(AgentChangeTransaction agentChangeTransaction)
	{
		this.agentChangeTransaction = agentChangeTransaction;
	}

	/**
	 * Returns the AgentCommissions business object.
	 * @return the AgentCommissions business object.
	 * @see #setAgentCommissions
	 */
	public AgentCommissions getAgentCommissions()
	{
		return agentCommissions;
	}
	
	/**
	 * Sets the AgentCommissions business object.
	 * @param agentCommissions the new value for the AgentCommissions business object.
	 * @see #getAgentCommissions
	 */
	public void setAgentCommissions(AgentCommissions agentCommissions)
	{
		this.agentCommissions = agentCommissions;
	}

	/**
	 * Returns the Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Operation presentation only field.
	 * @see #setOperation
	 */
	public String getOperation()
	{
		return operation;
	}
		
	/**
	 * Sets the Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Operation presentation only field.
	 * @see #getOperation
	 */
	public void setOperation(String value)
	{
		operation = value;
	}

	/**
	 * Returns the RequestedFromHistory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RequestedFromHistory presentation only field.
	 * @see #setRequestedFromHistory
	 */
	public boolean getRequestedFromHistory()
	{
		return requestedFromHistory;
	}
		
	/**
	 * Sets the RequestedFromHistory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RequestedFromHistory presentation only field.
	 * @see #getRequestedFromHistory
	 */
	public void setRequestedFromHistory(boolean value)
	{
		requestedFromHistory = value;
	}

	/**
	 * Returns the Level1AgentRoleCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Level1AgentRoleCode presentation only field.
	 * @see #setLevel1AgentRoleCode
	 */
	public String getLevel1AgentRoleCode()
	{
		return level1AgentRoleCode;
	}
		
	/**
	 * Sets the Level1AgentRoleCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Level1AgentRoleCode presentation only field.
	 * @see #getLevel1AgentRoleCode
	 */
	public void setLevel1AgentRoleCode(String value)
	{
		level1AgentRoleCode = value;
	}

	/**
	 * Returns the OriginationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OriginationDate presentation only field.
	 * @see #setOriginationDate
	 */
	public Date getOriginationDate()
	{
		return originationDate;
	}
		
	/**
	 * Sets the OriginationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OriginationDate presentation only field.
	 * @see #getOriginationDate
	 */
	public void setOriginationDate(Date value)
	{
		originationDate = value;
	}

	/**
	 * Returns the ReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReversalCode presentation only field.
	 * @see #setReversalCode
	 */
	public boolean getReversalCode()
	{
		return reversalCode;
	}
		
	/**
	 * Sets the ReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReversalCode presentation only field.
	 * @see #getReversalCode
	 */
	public void setReversalCode(boolean value)
	{
		reversalCode = value;
	}

	/**
	 * Returns the OldAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OldAgentName presentation only field.
	 * @see #setOldAgentName
	 */
	public String getOldAgentName()
	{
		return oldAgentName;
	}
		
	/**
	 * Sets the OldAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OldAgentName presentation only field.
	 * @see #getOldAgentName
	 */
	public void setOldAgentName(String value)
	{
		oldAgentName = value;
	}

	/**
	 * Returns the NewAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewAgentName presentation only field.
	 * @see #setNewAgentName
	 */
	public String getNewAgentName()
	{
		return newAgentName;
	}
		
	/**
	 * Sets the NewAgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewAgentName presentation only field.
	 * @see #getNewAgentName
	 */
	public void setNewAgentName(String value)
	{
		newAgentName = value;
	}



	/**
	 * Selected rows for agentCommissionsAcrArea table.
	 */
	private String agentCommissionsAcrAreaSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentCommissionsAcrArea table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentCommissionsAcrAreaSelectedRows
	 */
	public String getAgentCommissionsAcrAreaSelectedRows()
	{
		return agentCommissionsAcrAreaSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentCommissionsAcrAreaClearSelectedRows(ActionEvent e)	
	{
		agentCommissionsAcrAreaSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentCommissionsAcrArea table. 
	 * @param value the new selected rows.
	 * @see #getAgentCommissionsAcrAreaSelectedRows
	 */
	public void setAgentCommissionsAcrAreaSelectedRows(String value)
	{
		agentCommissionsAcrAreaSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentCommissionsAcrArea.
	 * @return the selected object from table agentCommissionsAcrArea.
	 */
	protected AgentCommissionsAcrArea getAgentCommissionsAcrAreaSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentCommissionsAcrAreaSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentCommissionsAcrArea)agentCommissionsAcrAreaTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable agentCommissionsAcrAreaData;
    
    public HtmlDataTable getAgentCommissionsAcrAreaData()
    {
        return agentCommissionsAcrAreaData;
    }
    
    public void setAgentCommissionsAcrAreaData(HtmlDataTable agentCommissionsAcrAreaData)
    {
        this.agentCommissionsAcrAreaData = agentCommissionsAcrAreaData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agentCommissionsAcrAreaDataClearSelectedPage()
    {
    	if (agentCommissionsAcrAreaData != null)
    	agentCommissionsAcrAreaData.setFirst(0);
    }
    
    private transient HtmlDataScroller agentCommissionsAcrAreaDataScroller;
    
    public HtmlDataScroller getAgentCommissionsAcrAreaDataScroller()
    {
        return agentCommissionsAcrAreaDataScroller;
    }
    
    public void setAgentCommissionsAcrAreaDataScroller(HtmlDataScroller agentCommissionsAcrAreaDataScroller)
    {
        this.agentCommissionsAcrAreaDataScroller = agentCommissionsAcrAreaDataScroller;
    }
    
    /**
     *	Set the AgentCommissionsAcrAreaDataScroller to the last page.
     */
    public void setAgentCommissionsAcrAreaDataScrollerToLastPage()
    {
		int rows = agentCommissionsAcrAreaDataScroller.getRows();
		int pageCount = agentCommissionsAcrAreaDataScroller.getPageCount();
		agentCommissionsAcrAreaData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for agentCommissionsAcrArea table.
	 */
	protected SortHelper agentCommissionsAcrAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentCommissionsAcrArea table.
	 * @return the SortHelper object for the AgentCommissionsAcrArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentCommissionsAcrAreaSorter()
	{
		return agentCommissionsAcrAreaSorter;
	}
	
	/**
	 * Data model for agentCommissionsAcrArea table.
	 */
	protected List agentCommissionsAcrAreaTableModel = null;

    /**
	 * Returns the data model for the agentCommissionsAcrArea table.
	 * @return the data model for the agentCommissionsAcrArea table.
	 */
	public List getAgentCommissionsAcrAreaTableModel()
	{	
		List valuesBO = getAgentCommissions().getAgentCommissionsAcrArea();

		// Build a new list so sorting doesn't affect business object.
		agentCommissionsAcrAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentCommissionsAcrAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentCommissionsAcrAreaSorter.sort(agentCommissionsAcrAreaTableModel);

		return agentCommissionsAcrAreaTableModel;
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
     * Callback that can be overridden to perform special
     * processing after a successful event.
     *
     * @exception BusinessException Thrown if a failure occurs 
     *            during processing. 
     */
    @Override
    protected void onSuccessfulEvent() 
        throws BusinessException
    {
        super.onSuccessfulEvent();

        PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
        PPlusNavigationHistory navigationHistory = sessionData.getNavigationHistory();

        if (navigationHistory.isReturnToPendingEventsApplicable())
		{
			PendingEventsCustomBackingBean pendingEventsBean = (PendingEventsCustomBackingBean) FacesUtils.getManagedBean("PendingEventsBackingBean");
			if (pendingEventsBean != null)
				pendingEventsBean.scheduleEventListRefresh();
		}

        if (navigationHistory.isReturnToErrorEventsApplicable())
		{
			ErrorEventsCustomBackingBean errorEventsBean = (ErrorEventsCustomBackingBean) FacesUtils.getManagedBean("ErrorEventsBackingBean");
			if (errorEventsBean != null)
				errorEventsBean.scheduleEventListRefresh();
		}
    }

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