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
import com.csc.fsg.life.pplus.arch.bo.PolhierModel;




/**
 * Basic backing bean for the ProducerAccountList event.
 */
public class ProducerAccountListBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.performance.accountlist";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** List supporting table for object PolhierModel. */
	protected List polhierModel = new ArrayList();

	/** Non-Business Object field for property displayaActivePolicy. */
	protected boolean displayaActivePolicy;

	/** Non-Business Object field for property applicationSignedStartDate. */
	protected Date applicationSignedStartDate;

	/** Non-Business Object field for property applicationSignedEndDate. */
	protected Date applicationSignedEndDate;

	/** Non-Business Object field for property effectiveStartDate. */
	protected Date effectiveStartDate;

	/** Non-Business Object field for property effectiveEndDate. */
	protected Date effectiveEndDate;

	/** Non-Business Object field for property issueState. */
	protected String issueState;

	/** Non-Business Object field for property profileCode. */
	protected String profileCode;

	/** Non-Business Object field for property policyStatus. */
	protected String policyStatus;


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
		

		
		// Presentation only default values
		issueState = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		policyStatus = SelectHelper.getDefaultValue(getUserContext(), "PcrStatus");
		setInitialized(true);	
	}


	/**
	 * Returns the list of PolhierModel objects. 
	 * @return the list of PolhierModel objects. 
	 */
	public List getPolhierModel()
	{
		return polhierModel;
	}

	/**
	 * Returns the DisplayaActivePolicy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisplayaActivePolicy presentation only field.
	 * @see #setDisplayaActivePolicy
	 */
	public boolean getDisplayaActivePolicy()
	{
		return displayaActivePolicy;
	}
		
	/**
	 * Sets the DisplayaActivePolicy presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisplayaActivePolicy presentation only field.
	 * @see #getDisplayaActivePolicy
	 */
	public void setDisplayaActivePolicy(boolean value)
	{
		displayaActivePolicy = value;
	}

	/**
	 * Returns the ApplicationSignedStartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ApplicationSignedStartDate presentation only field.
	 * @see #setApplicationSignedStartDate
	 */
	public Date getApplicationSignedStartDate()
	{
		return applicationSignedStartDate;
	}
		
	/**
	 * Sets the ApplicationSignedStartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ApplicationSignedStartDate presentation only field.
	 * @see #getApplicationSignedStartDate
	 */
	public void setApplicationSignedStartDate(Date value)
	{
		applicationSignedStartDate = value;
	}

	/**
	 * Returns the ApplicationSignedEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ApplicationSignedEndDate presentation only field.
	 * @see #setApplicationSignedEndDate
	 */
	public Date getApplicationSignedEndDate()
	{
		return applicationSignedEndDate;
	}
		
	/**
	 * Sets the ApplicationSignedEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ApplicationSignedEndDate presentation only field.
	 * @see #getApplicationSignedEndDate
	 */
	public void setApplicationSignedEndDate(Date value)
	{
		applicationSignedEndDate = value;
	}

	/**
	 * Returns the EffectiveStartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffectiveStartDate presentation only field.
	 * @see #setEffectiveStartDate
	 */
	public Date getEffectiveStartDate()
	{
		return effectiveStartDate;
	}
		
	/**
	 * Sets the EffectiveStartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffectiveStartDate presentation only field.
	 * @see #getEffectiveStartDate
	 */
	public void setEffectiveStartDate(Date value)
	{
		effectiveStartDate = value;
	}

	/**
	 * Returns the EffectiveEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffectiveEndDate presentation only field.
	 * @see #setEffectiveEndDate
	 */
	public Date getEffectiveEndDate()
	{
		return effectiveEndDate;
	}
		
	/**
	 * Sets the EffectiveEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffectiveEndDate presentation only field.
	 * @see #getEffectiveEndDate
	 */
	public void setEffectiveEndDate(Date value)
	{
		effectiveEndDate = value;
	}

	/**
	 * Returns the IssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IssueState presentation only field.
	 * @see #setIssueState
	 */
	public String getIssueState()
	{
		return issueState;
	}
		
	/**
	 * Sets the IssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IssueState presentation only field.
	 * @see #getIssueState
	 */
	public void setIssueState(String value)
	{
		issueState = value;
	}

	/**
	 * Returns the ProfileCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProfileCode presentation only field.
	 * @see #setProfileCode
	 */
	public String getProfileCode()
	{
		return profileCode;
	}
		
	/**
	 * Sets the ProfileCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProfileCode presentation only field.
	 * @see #getProfileCode
	 */
	public void setProfileCode(String value)
	{
		profileCode = value;
	}

	/**
	 * Returns the PolicyStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyStatus presentation only field.
	 * @see #setPolicyStatus
	 */
	public String getPolicyStatus()
	{
		return policyStatus;
	}
		
	/**
	 * Sets the PolicyStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyStatus presentation only field.
	 * @see #getPolicyStatus
	 */
	public void setPolicyStatus(String value)
	{
		policyStatus = value;
	}



	/**
	 * Selected rows for polhierModel table.
	 */
	private String polhierModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolhierModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolhierModelSelectedRows
	 */
	public String getPolhierModelSelectedRows()
	{
		return polhierModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void polhierModelClearSelectedRows(ActionEvent e)	
	{
		polhierModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolhierModel table. 
	 * @param value the new selected rows.
	 * @see #getPolhierModelSelectedRows
	 */
	public void setPolhierModelSelectedRows(String value)
	{
		polhierModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table polhierModel.
	 * @return the selected object from table polhierModel.
	 */
	protected PolhierModel getPolhierModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolhierModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolhierModel)polhierModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable polhierModelData;
    
    public HtmlDataTable getPolhierModelData()
    {
        return polhierModelData;
    }
    
    public void setPolhierModelData(HtmlDataTable polhierModelData)
    {
        this.polhierModelData = polhierModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void polhierModelDataClearSelectedPage()
    {
    	if (polhierModelData != null)
    	polhierModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller polhierModelDataScroller;
    
    public HtmlDataScroller getPolhierModelDataScroller()
    {
        return polhierModelDataScroller;
    }
    
    public void setPolhierModelDataScroller(HtmlDataScroller polhierModelDataScroller)
    {
        this.polhierModelDataScroller = polhierModelDataScroller;
    }
    
    /**
     *	Set the PolhierModelDataScroller to the last page.
     */
    public void setPolhierModelDataScrollerToLastPage()
    {
		int rows = polhierModelDataScroller.getRows();
		int pageCount = polhierModelDataScroller.getPageCount();
		polhierModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for polhierModel table.
	 */
	protected SortHelper polhierModelSorter = new SortHelper("policyEffectDte", true);

    /**
	 * Returns the SortHelper object for the PolhierModel table.
	 * @return the SortHelper object for the PolhierModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolhierModelSorter()
	{
		return polhierModelSorter;
	}
	
	/**
	 * Data model for polhierModel table.
	 */
	protected List polhierModelTableModel = null;

    /**
	 * Returns the data model for the polhierModel table.
	 * @return the data model for the polhierModel table.
	 */
	public List getPolhierModelTableModel()
	{	
		List valuesBO = getPolhierModel();

		// Build a new list so sorting doesn't affect business object.
		polhierModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			polhierModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		polhierModelSorter.sort(polhierModelTableModel);

		return polhierModelTableModel;
	}
	

	/**
	 * Build list of choices for issueState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getIssueStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	

	/**
	 * Build list of choices for policyStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPolicyStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PcrStatus");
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