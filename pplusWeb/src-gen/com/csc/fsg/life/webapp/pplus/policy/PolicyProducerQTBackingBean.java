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
import com.csc.fsg.life.pplus.arch.bo.PolicyProducerOverview;
import com.csc.fsg.life.pplus.arch.bo.PolicyProducerDetails;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyProducerQTService;

/**
 * Basic backing bean for the PolicyProducerQT event.
 */
public class PolicyProducerQTBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** PolicyProducerOverview Business Object. */
	protected PolicyProducerOverview policyProducerOverview;
	
	/** PolicyProducerDetails Business Object. */
	protected PolicyProducerDetails policyProducerDetails;
	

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
		
		policyProducerOverview = (PolicyProducerOverview)initObject(policyProducerOverview, PolicyProducerOverview.class);
		policyProducerDetails = (PolicyProducerDetails)initObject(policyProducerDetails, PolicyProducerDetails.class);

		setInitialized(true);	
	}

	/**
	 * This method is used to indicate that the page is displayed 
	 * in a quick view tab.
	 * 
	 * @return A flag indicating that the page supported by this  
	 *         backing bean is rendered in a quick view tab.
	 */
	@Override
	protected boolean isQuickView()
	{
		return true;
	}

	/**
	 * Gets the PolicyProducerQTService business service.
	 * @return The service.
	 */
	public PolicyProducerQTService getPolicyProducerQTService()
	{
		return (PolicyProducerQTService)getService("policyProducerQTService");
	}

	/**
	 * Returns the PolicyProducerOverview business object.
	 * @return the PolicyProducerOverview business object.
	 * @see #setPolicyProducerOverview
	 */
	public PolicyProducerOverview getPolicyProducerOverview()
	{
		return policyProducerOverview;
	}
	
	/**
	 * Sets the PolicyProducerOverview business object.
	 * @param policyProducerOverview the new value for the PolicyProducerOverview business object.
	 * @see #getPolicyProducerOverview
	 */
	public void setPolicyProducerOverview(PolicyProducerOverview policyProducerOverview)
	{
		this.policyProducerOverview = policyProducerOverview;
	}

	/**
	 * Returns the PolicyProducerDetails business object.
	 * @return the PolicyProducerDetails business object.
	 * @see #setPolicyProducerDetails
	 */
	public PolicyProducerDetails getPolicyProducerDetails()
	{
		return policyProducerDetails;
	}
	
	/**
	 * Sets the PolicyProducerDetails business object.
	 * @param policyProducerDetails the new value for the PolicyProducerDetails business object.
	 * @see #getPolicyProducerDetails
	 */
	public void setPolicyProducerDetails(PolicyProducerDetails policyProducerDetails)
	{
		this.policyProducerDetails = policyProducerDetails;
	}



	/**
	 * Selected rows for policyProducerDetails table.
	 */
	private String policyProducerDetailsSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolicyProducerDetails table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolicyProducerDetailsSelectedRows
	 */
	public String getPolicyProducerDetailsSelectedRows()
	{
		return policyProducerDetailsSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void policyProducerDetailsClearSelectedRows(ActionEvent e)	
	{
		policyProducerDetailsSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolicyProducerDetails table. 
	 * @param value the new selected rows.
	 * @see #getPolicyProducerDetailsSelectedRows
	 */
	public void setPolicyProducerDetailsSelectedRows(String value)
	{
		policyProducerDetailsSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table policyProducerDetails.
	 * @return the selected object from table policyProducerDetails.
	 */
	protected PolicyProducerDetails getPolicyProducerDetailsSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolicyProducerDetailsSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolicyProducerDetails)policyProducerDetailsTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable policyProducerDetailsData;
    
    public HtmlDataTable getPolicyProducerDetailsData()
    {
        return policyProducerDetailsData;
    }
    
    public void setPolicyProducerDetailsData(HtmlDataTable policyProducerDetailsData)
    {
        this.policyProducerDetailsData = policyProducerDetailsData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void policyProducerDetailsDataClearSelectedPage()
    {
    	if (policyProducerDetailsData != null)
    	policyProducerDetailsData.setFirst(0);
    }
    
    private transient HtmlDataScroller policyProducerDetailsDataScroller;
    
    public HtmlDataScroller getPolicyProducerDetailsDataScroller()
    {
        return policyProducerDetailsDataScroller;
    }
    
    public void setPolicyProducerDetailsDataScroller(HtmlDataScroller policyProducerDetailsDataScroller)
    {
        this.policyProducerDetailsDataScroller = policyProducerDetailsDataScroller;
    }
    
    /**
     *	Set the PolicyProducerDetailsDataScroller to the last page.
     */
    public void setPolicyProducerDetailsDataScrollerToLastPage()
    {
		int rows = policyProducerDetailsDataScroller.getRows();
		int pageCount = policyProducerDetailsDataScroller.getPageCount();
		policyProducerDetailsData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for policyProducerDetails table.
	 */
	protected SortHelper policyProducerDetailsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolicyProducerDetails table.
	 * @return the SortHelper object for the PolicyProducerDetails table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolicyProducerDetailsSorter()
	{
		return policyProducerDetailsSorter;
	}
	
	/**
	 * Data model for policyProducerDetails table.
	 */
	protected List policyProducerDetailsTableModel = null;

    /**
	 * Returns the data model for the policyProducerDetails table.
	 * @return the data model for the policyProducerDetails table.
	 */
	public List getPolicyProducerDetailsTableModel()
	{	
		List valuesBO = getPolicyProducerOverview().getPolicyProducerDetails();

		// Build a new list so sorting doesn't affect business object.
		policyProducerDetailsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			policyProducerDetailsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		policyProducerDetailsSorter.sort(policyProducerDetailsTableModel);

		return policyProducerDetailsTableModel;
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