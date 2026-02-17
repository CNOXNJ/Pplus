package com.csc.fsg.life.webapp.pplus.producer;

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
import com.csc.fsg.life.pplus.arch.bo.PendingEventsInq;
import com.csc.fsg.life.pplus.arch.bo.PendingEventsInqDcIndexLine;



// business services
import com.csc.fsg.life.pplus.arch.service.PendingEventsService;

/**
 * Basic backing bean for the PendingEvents event.
 */
public class PendingEventsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "reports.pending.pendingevents";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** PendingEventsInq Business Object. */
	protected PendingEventsInq pendingEventsInq;
	
	/** Non-Business Object field for property searchType. */
	protected String searchType;

	/** Non-Business Object field for property masterId. */
	protected String masterId;

	/** Non-Business Object field for property agentId. */
	protected String agentId;

	/** Non-Business Object field for property dcTrx. */
	protected String dcTrx;

	/** Non-Business Object field for property agentProfile. */
	protected String agentProfile;

	/** Non-Business Object field for property originatorCode. */
	protected String originatorCode;

	/** Non-Business Object field for property effectiveDate. */
	protected Date effectiveDate;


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
		
		pendingEventsInq = (PendingEventsInq)initObject(pendingEventsInq, PendingEventsInq.class);

		
		// Presentation only default values
		searchType = SelectHelper.getDefaultValue(getUserContext(), "PendingEventsSearchOption");
		dcTrx = SelectHelper.getDefaultValue(getUserContext(), "PendingEventCode");
		setInitialized(true);	
	}

	/**
	 * Gets the PendingEventsService business service.
	 * @return The service.
	 */
	public PendingEventsService getPendingEventsService()
	{
		return (PendingEventsService)getService("pendingEventsService");
	}

	/**
	 * Returns the PendingEventsInq business object.
	 * @return the PendingEventsInq business object.
	 * @see #setPendingEventsInq
	 */
	public PendingEventsInq getPendingEventsInq()
	{
		return pendingEventsInq;
	}
	
	/**
	 * Sets the PendingEventsInq business object.
	 * @param pendingEventsInq the new value for the PendingEventsInq business object.
	 * @see #getPendingEventsInq
	 */
	public void setPendingEventsInq(PendingEventsInq pendingEventsInq)
	{
		this.pendingEventsInq = pendingEventsInq;
	}

	/**
	 * Returns the SearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchType presentation only field.
	 * @see #setSearchType
	 */
	public String getSearchType()
	{
		return searchType;
	}
		
	/**
	 * Sets the SearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchType presentation only field.
	 * @see #getSearchType
	 */
	public void setSearchType(String value)
	{
		searchType = value;
	}

	/**
	 * Returns the MasterId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MasterId presentation only field.
	 * @see #setMasterId
	 */
	public String getMasterId()
	{
		return masterId;
	}
		
	/**
	 * Sets the MasterId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MasterId presentation only field.
	 * @see #getMasterId
	 */
	public void setMasterId(String value)
	{
		masterId = value;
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
	 * Returns the DcTrx presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DcTrx presentation only field.
	 * @see #setDcTrx
	 */
	public String getDcTrx()
	{
		return dcTrx;
	}
		
	/**
	 * Sets the DcTrx presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DcTrx presentation only field.
	 * @see #getDcTrx
	 */
	public void setDcTrx(String value)
	{
		dcTrx = value;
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
	 * Returns the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OriginatorCode presentation only field.
	 * @see #setOriginatorCode
	 */
	public String getOriginatorCode()
	{
		return originatorCode;
	}
		
	/**
	 * Sets the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OriginatorCode presentation only field.
	 * @see #getOriginatorCode
	 */
	public void setOriginatorCode(String value)
	{
		originatorCode = value;
	}

	/**
	 * Returns the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffectiveDate presentation only field.
	 * @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return effectiveDate;
	}
		
	/**
	 * Sets the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffectiveDate presentation only field.
	 * @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value)
	{
		effectiveDate = value;
	}



	/**
	 * Selected rows for pendingEventsInqDcIndexLine table.
	 */
	private String pendingEventsInqDcIndexLineSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PendingEventsInqDcIndexLine table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPendingEventsInqDcIndexLineSelectedRows
	 */
	public String getPendingEventsInqDcIndexLineSelectedRows()
	{
		return pendingEventsInqDcIndexLineSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void pendingEventsInqDcIndexLineClearSelectedRows(ActionEvent e)	
	{
		pendingEventsInqDcIndexLineSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PendingEventsInqDcIndexLine table. 
	 * @param value the new selected rows.
	 * @see #getPendingEventsInqDcIndexLineSelectedRows
	 */
	public void setPendingEventsInqDcIndexLineSelectedRows(String value)
	{
		pendingEventsInqDcIndexLineSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table pendingEventsInqDcIndexLine.
	 * @return the selected object from table pendingEventsInqDcIndexLine.
	 */
	protected PendingEventsInqDcIndexLine getPendingEventsInqDcIndexLineSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPendingEventsInqDcIndexLineSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PendingEventsInqDcIndexLine)pendingEventsInqDcIndexLineTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable pendingEventsInqDcIndexLineData;
    
    public HtmlDataTable getPendingEventsInqDcIndexLineData()
    {
        return pendingEventsInqDcIndexLineData;
    }
    
    public void setPendingEventsInqDcIndexLineData(HtmlDataTable pendingEventsInqDcIndexLineData)
    {
        this.pendingEventsInqDcIndexLineData = pendingEventsInqDcIndexLineData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void pendingEventsInqDcIndexLineDataClearSelectedPage()
    {
    	if (pendingEventsInqDcIndexLineData != null)
    	pendingEventsInqDcIndexLineData.setFirst(0);
    }
    
    private transient HtmlDataScroller pendingEventsInqDcIndexLineDataScroller;
    
    public HtmlDataScroller getPendingEventsInqDcIndexLineDataScroller()
    {
        return pendingEventsInqDcIndexLineDataScroller;
    }
    
    public void setPendingEventsInqDcIndexLineDataScroller(HtmlDataScroller pendingEventsInqDcIndexLineDataScroller)
    {
        this.pendingEventsInqDcIndexLineDataScroller = pendingEventsInqDcIndexLineDataScroller;
    }
    
    /**
     *	Set the PendingEventsInqDcIndexLineDataScroller to the last page.
     */
    public void setPendingEventsInqDcIndexLineDataScrollerToLastPage()
    {
		int rows = pendingEventsInqDcIndexLineDataScroller.getRows();
		int pageCount = pendingEventsInqDcIndexLineDataScroller.getPageCount();
		pendingEventsInqDcIndexLineData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for pendingEventsInqDcIndexLine table.
	 */
	protected SortHelper pendingEventsInqDcIndexLineSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PendingEventsInqDcIndexLine table.
	 * @return the SortHelper object for the PendingEventsInqDcIndexLine table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPendingEventsInqDcIndexLineSorter()
	{
		return pendingEventsInqDcIndexLineSorter;
	}
	
	/**
	 * Data model for pendingEventsInqDcIndexLine table.
	 */
	protected List pendingEventsInqDcIndexLineTableModel = null;

    /**
	 * Returns the data model for the pendingEventsInqDcIndexLine table.
	 * @return the data model for the pendingEventsInqDcIndexLine table.
	 */
	public List getPendingEventsInqDcIndexLineTableModel()
	{	
		List valuesBO = getPendingEventsInq().getPendingEventsInqDcIndexLine();

		// Build a new list so sorting doesn't affect business object.
		pendingEventsInqDcIndexLineTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			pendingEventsInqDcIndexLineTableModel.add(valuesBO.get(i));
		}

		// Sort list
		pendingEventsInqDcIndexLineSorter.sort(pendingEventsInqDcIndexLineTableModel);

		return pendingEventsInqDcIndexLineTableModel;
	}
	

	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PendingEventsSearchOption");
	}
	

	/**
	 * Build list of choices for dcTrx.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDcTrxOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PendingEventCode");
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