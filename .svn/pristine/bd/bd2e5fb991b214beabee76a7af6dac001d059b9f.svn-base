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
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecords;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordsPolicyHierarchy;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyHierarchyReplacementService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the PolicyHierarchyReplacement event.
 */
public class PolicyHierarchyReplacementBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "policy.maintenance.policyhierarchyreplacement";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** PolicyHierarchyRecords Business Object. */
	protected PolicyHierarchyRecords policyHierarchyRecords;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property requestedFrom. */
	protected String requestedFrom;

	/** Non-Business Object field for property errorMsg. */
	protected String errorMsg;

	/** Non-Business Object field for property producerGp. */
	protected String producerGp;

	/** Non-Business Object field for property effDate. */
	protected Date effDate;

	/** Non-Business Object field for property role. */
	protected String role;

	/** Non-Business Object field for property revFileCode. */
	protected String revFileCode;

	/** Non-Business Object field for property displayOrigProducers. */
	protected boolean displayOrigProducers;

	/** Non-Business Object field for property reverseEvent. */
	protected boolean reverseEvent;

	/** Non-Business Object field for property processDate. */
	protected Date processDate;

	/** Non-Business Object field for property cvBatchCode. */
	protected boolean cvBatchCode;

	/** Non-Business Object field for property agentId. */
	protected String agentId;

	/** Non-Business Object field for property commissionRateOr. */
	protected Double commissionRateOr;

	/** Non-Business Object field for property agentProfile. */
	protected String agentProfile;

	/** Non-Business Object field for property tableEntryOr. */
	protected String tableEntryOr;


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
		
		policyHierarchyRecords = (PolicyHierarchyRecords)initObject(policyHierarchyRecords, PolicyHierarchyRecords.class);

		
		// Presentation only default values
		role = SelectHelper.getDefaultValue(getUserContext(), "RoleCode");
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
	 * Gets the PolicyHierarchyReplacementService business service.
	 * @return The service.
	 */
	public PolicyHierarchyReplacementService getPolicyHierarchyReplacementService()
	{
		return (PolicyHierarchyReplacementService)getService("policyHierarchyReplacementService");
	}

	/**
	 * Returns the PolicyHierarchyRecords business object.
	 * @return the PolicyHierarchyRecords business object.
	 * @see #setPolicyHierarchyRecords
	 */
	public PolicyHierarchyRecords getPolicyHierarchyRecords()
	{
		return policyHierarchyRecords;
	}
	
	/**
	 * Sets the PolicyHierarchyRecords business object.
	 * @param policyHierarchyRecords the new value for the PolicyHierarchyRecords business object.
	 * @see #getPolicyHierarchyRecords
	 */
	public void setPolicyHierarchyRecords(PolicyHierarchyRecords policyHierarchyRecords)
	{
		this.policyHierarchyRecords = policyHierarchyRecords;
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
	 * Returns the RequestedFrom presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RequestedFrom presentation only field.
	 * @see #setRequestedFrom
	 */
	public String getRequestedFrom()
	{
		return requestedFrom;
	}
		
	/**
	 * Sets the RequestedFrom presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RequestedFrom presentation only field.
	 * @see #getRequestedFrom
	 */
	public void setRequestedFrom(String value)
	{
		requestedFrom = value;
	}

	/**
	 * Returns the ErrorMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ErrorMsg presentation only field.
	 * @see #setErrorMsg
	 */
	public String getErrorMsg()
	{
		return errorMsg;
	}
		
	/**
	 * Sets the ErrorMsg presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ErrorMsg presentation only field.
	 * @see #getErrorMsg
	 */
	public void setErrorMsg(String value)
	{
		errorMsg = value;
	}

	/**
	 * Returns the ProducerGp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerGp presentation only field.
	 * @see #setProducerGp
	 */
	public String getProducerGp()
	{
		return producerGp;
	}
		
	/**
	 * Sets the ProducerGp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerGp presentation only field.
	 * @see #getProducerGp
	 */
	public void setProducerGp(String value)
	{
		producerGp = value;
	}

	/**
	 * Returns the EffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffDate presentation only field.
	 * @see #setEffDate
	 */
	public Date getEffDate()
	{
		return effDate;
	}
		
	/**
	 * Sets the EffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffDate presentation only field.
	 * @see #getEffDate
	 */
	public void setEffDate(Date value)
	{
		effDate = value;
	}

	/**
	 * Returns the Role presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Role presentation only field.
	 * @see #setRole
	 */
	public String getRole()
	{
		return role;
	}
		
	/**
	 * Sets the Role presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Role presentation only field.
	 * @see #getRole
	 */
	public void setRole(String value)
	{
		role = value;
	}

	/**
	 * Returns the RevFileCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RevFileCode presentation only field.
	 * @see #setRevFileCode
	 */
	public String getRevFileCode()
	{
		return revFileCode;
	}
		
	/**
	 * Sets the RevFileCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RevFileCode presentation only field.
	 * @see #getRevFileCode
	 */
	public void setRevFileCode(String value)
	{
		revFileCode = value;
	}

	/**
	 * Returns the DisplayOrigProducers presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisplayOrigProducers presentation only field.
	 * @see #setDisplayOrigProducers
	 */
	public boolean getDisplayOrigProducers()
	{
		return displayOrigProducers;
	}
		
	/**
	 * Sets the DisplayOrigProducers presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisplayOrigProducers presentation only field.
	 * @see #getDisplayOrigProducers
	 */
	public void setDisplayOrigProducers(boolean value)
	{
		displayOrigProducers = value;
	}

	/**
	 * Returns the ReverseEvent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReverseEvent presentation only field.
	 * @see #setReverseEvent
	 */
	public boolean getReverseEvent()
	{
		return reverseEvent;
	}
		
	/**
	 * Sets the ReverseEvent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReverseEvent presentation only field.
	 * @see #getReverseEvent
	 */
	public void setReverseEvent(boolean value)
	{
		reverseEvent = value;
	}

	/**
	 * Returns the ProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessDate presentation only field.
	 * @see #setProcessDate
	 */
	public Date getProcessDate()
	{
		return processDate;
	}
		
	/**
	 * Sets the ProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessDate presentation only field.
	 * @see #getProcessDate
	 */
	public void setProcessDate(Date value)
	{
		processDate = value;
	}

	/**
	 * Returns the CvBatchCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CvBatchCode presentation only field.
	 * @see #setCvBatchCode
	 */
	public boolean getCvBatchCode()
	{
		return cvBatchCode;
	}
		
	/**
	 * Sets the CvBatchCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CvBatchCode presentation only field.
	 * @see #getCvBatchCode
	 */
	public void setCvBatchCode(boolean value)
	{
		cvBatchCode = value;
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
	 * Returns the CommissionRateOr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionRateOr presentation only field.
	 * @see #setCommissionRateOr
	 */
	public Double getCommissionRateOr()
	{
		return commissionRateOr;
	}
		
	/**
	 * Sets the CommissionRateOr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionRateOr presentation only field.
	 * @see #getCommissionRateOr
	 */
	public void setCommissionRateOr(Double value)
	{
		commissionRateOr = value;
	}

	/**
	 * Returns the AgentProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentProfile presentation only field.
	 * @see #setAgentProfile
	 */
	public String getAgentProfile()
	{
		return agentProfile;
	}
		
	/**
	 * Sets the AgentProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentProfile presentation only field.
	 * @see #getAgentProfile
	 */
	public void setAgentProfile(String value)
	{
		agentProfile = value;
	}

	/**
	 * Returns the TableEntryOr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TableEntryOr presentation only field.
	 * @see #setTableEntryOr
	 */
	public String getTableEntryOr()
	{
		return tableEntryOr;
	}
		
	/**
	 * Sets the TableEntryOr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TableEntryOr presentation only field.
	 * @see #getTableEntryOr
	 */
	public void setTableEntryOr(String value)
	{
		tableEntryOr = value;
	}



	/**
	 * Selected rows for policyHierarchyRecordsPolicyHierarchy table.
	 */
	private String policyHierarchyRecordsPolicyHierarchySelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolicyHierarchyRecordsPolicyHierarchy table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolicyHierarchyRecordsPolicyHierarchySelectedRows
	 */
	public String getPolicyHierarchyRecordsPolicyHierarchySelectedRows()
	{
		return policyHierarchyRecordsPolicyHierarchySelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void policyHierarchyRecordsPolicyHierarchyClearSelectedRows(ActionEvent e)	
	{
		policyHierarchyRecordsPolicyHierarchySelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolicyHierarchyRecordsPolicyHierarchy table. 
	 * @param value the new selected rows.
	 * @see #getPolicyHierarchyRecordsPolicyHierarchySelectedRows
	 */
	public void setPolicyHierarchyRecordsPolicyHierarchySelectedRows(String value)
	{
		policyHierarchyRecordsPolicyHierarchySelectedRows = value;
	}
	
	/**
	 * Get the selected object from table policyHierarchyRecordsPolicyHierarchy.
	 * @return the selected object from table policyHierarchyRecordsPolicyHierarchy.
	 */
	protected PolicyHierarchyRecordsPolicyHierarchy getPolicyHierarchyRecordsPolicyHierarchySelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolicyHierarchyRecordsPolicyHierarchySelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolicyHierarchyRecordsPolicyHierarchy)policyHierarchyRecordsPolicyHierarchyTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable policyHierarchyRecordsPolicyHierarchyData;
    
    public HtmlDataTable getPolicyHierarchyRecordsPolicyHierarchyData()
    {
        return policyHierarchyRecordsPolicyHierarchyData;
    }
    
    public void setPolicyHierarchyRecordsPolicyHierarchyData(HtmlDataTable policyHierarchyRecordsPolicyHierarchyData)
    {
        this.policyHierarchyRecordsPolicyHierarchyData = policyHierarchyRecordsPolicyHierarchyData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void policyHierarchyRecordsPolicyHierarchyDataClearSelectedPage()
    {
    	if (policyHierarchyRecordsPolicyHierarchyData != null)
    	policyHierarchyRecordsPolicyHierarchyData.setFirst(0);
    }
    
    private transient HtmlDataScroller policyHierarchyRecordsPolicyHierarchyDataScroller;
    
    public HtmlDataScroller getPolicyHierarchyRecordsPolicyHierarchyDataScroller()
    {
        return policyHierarchyRecordsPolicyHierarchyDataScroller;
    }
    
    public void setPolicyHierarchyRecordsPolicyHierarchyDataScroller(HtmlDataScroller policyHierarchyRecordsPolicyHierarchyDataScroller)
    {
        this.policyHierarchyRecordsPolicyHierarchyDataScroller = policyHierarchyRecordsPolicyHierarchyDataScroller;
    }
    
    /**
     *	Set the PolicyHierarchyRecordsPolicyHierarchyDataScroller to the last page.
     */
    public void setPolicyHierarchyRecordsPolicyHierarchyDataScrollerToLastPage()
    {
		int rows = policyHierarchyRecordsPolicyHierarchyDataScroller.getRows();
		int pageCount = policyHierarchyRecordsPolicyHierarchyDataScroller.getPageCount();
		policyHierarchyRecordsPolicyHierarchyData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for policyHierarchyRecordsPolicyHierarchy table.
	 */
	protected SortHelper policyHierarchyRecordsPolicyHierarchySorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolicyHierarchyRecordsPolicyHierarchy table.
	 * @return the SortHelper object for the PolicyHierarchyRecordsPolicyHierarchy table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolicyHierarchyRecordsPolicyHierarchySorter()
	{
		return policyHierarchyRecordsPolicyHierarchySorter;
	}
	
	/**
	 * Data model for policyHierarchyRecordsPolicyHierarchy table.
	 */
	protected List policyHierarchyRecordsPolicyHierarchyTableModel = null;

    /**
	 * Returns the data model for the policyHierarchyRecordsPolicyHierarchy table.
	 * @return the data model for the policyHierarchyRecordsPolicyHierarchy table.
	 */
	public List getPolicyHierarchyRecordsPolicyHierarchyTableModel()
	{	
		List valuesBO = getPolicyHierarchyRecords().getPolicyHierarchyRecordsPolicyHierarchy();

		// Build a new list so sorting doesn't affect business object.
		policyHierarchyRecordsPolicyHierarchyTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			policyHierarchyRecordsPolicyHierarchyTableModel.add(valuesBO.get(i));
		}

		// Sort list
		policyHierarchyRecordsPolicyHierarchySorter.sort(policyHierarchyRecordsPolicyHierarchyTableModel);

		return policyHierarchyRecordsPolicyHierarchyTableModel;
	}
	

	/**
	 * Build list of choices for role.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRoleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RoleCode");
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