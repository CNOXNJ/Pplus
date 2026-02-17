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
import com.csc.fsg.life.pplus.arch.bo.PolicyAdvancesOverview;
import com.csc.fsg.life.pplus.arch.bo.AdvancesDetail;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyAdvancesQTService;

/**
 * Basic backing bean for the PolicyAdvancesQT event.
 */
public class PolicyAdvancesQTBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** PolicyAdvancesOverview Business Object. */
	protected PolicyAdvancesOverview policyAdvancesOverview;
	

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
		
		policyAdvancesOverview = (PolicyAdvancesOverview)initObject(policyAdvancesOverview, PolicyAdvancesOverview.class);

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
	 * Gets the PolicyAdvancesQTService business service.
	 * @return The service.
	 */
	public PolicyAdvancesQTService getPolicyAdvancesQTService()
	{
		return (PolicyAdvancesQTService)getService("policyAdvancesQTService");
	}

	/**
	 * Returns the PolicyAdvancesOverview business object.
	 * @return the PolicyAdvancesOverview business object.
	 * @see #setPolicyAdvancesOverview
	 */
	public PolicyAdvancesOverview getPolicyAdvancesOverview()
	{
		return policyAdvancesOverview;
	}
	
	/**
	 * Sets the PolicyAdvancesOverview business object.
	 * @param policyAdvancesOverview the new value for the PolicyAdvancesOverview business object.
	 * @see #getPolicyAdvancesOverview
	 */
	public void setPolicyAdvancesOverview(PolicyAdvancesOverview policyAdvancesOverview)
	{
		this.policyAdvancesOverview = policyAdvancesOverview;
	}



	/**
	 * Selected rows for advancesDetail table.
	 */
	private String advancesDetailSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AdvancesDetail table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAdvancesDetailSelectedRows
	 */
	public String getAdvancesDetailSelectedRows()
	{
		return advancesDetailSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void advancesDetailClearSelectedRows(ActionEvent e)	
	{
		advancesDetailSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AdvancesDetail table. 
	 * @param value the new selected rows.
	 * @see #getAdvancesDetailSelectedRows
	 */
	public void setAdvancesDetailSelectedRows(String value)
	{
		advancesDetailSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table advancesDetail.
	 * @return the selected object from table advancesDetail.
	 */
	protected AdvancesDetail getAdvancesDetailSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAdvancesDetailSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AdvancesDetail)advancesDetailTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable advancesDetailData;
    
    public HtmlDataTable getAdvancesDetailData()
    {
        return advancesDetailData;
    }
    
    public void setAdvancesDetailData(HtmlDataTable advancesDetailData)
    {
        this.advancesDetailData = advancesDetailData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void advancesDetailDataClearSelectedPage()
    {
    	if (advancesDetailData != null)
    	advancesDetailData.setFirst(0);
    }
    
    private transient HtmlDataScroller advancesDetailDataScroller;
    
    public HtmlDataScroller getAdvancesDetailDataScroller()
    {
        return advancesDetailDataScroller;
    }
    
    public void setAdvancesDetailDataScroller(HtmlDataScroller advancesDetailDataScroller)
    {
        this.advancesDetailDataScroller = advancesDetailDataScroller;
    }
    
    /**
     *	Set the AdvancesDetailDataScroller to the last page.
     */
    public void setAdvancesDetailDataScrollerToLastPage()
    {
		int rows = advancesDetailDataScroller.getRows();
		int pageCount = advancesDetailDataScroller.getPageCount();
		advancesDetailData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for advancesDetail table.
	 */
	protected SortHelper advancesDetailSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AdvancesDetail table.
	 * @return the SortHelper object for the AdvancesDetail table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAdvancesDetailSorter()
	{
		return advancesDetailSorter;
	}
	
	/**
	 * Data model for advancesDetail table.
	 */
	protected List advancesDetailTableModel = null;

    /**
	 * Returns the data model for the advancesDetail table.
	 * @return the data model for the advancesDetail table.
	 */
	public List getAdvancesDetailTableModel()
	{	
		List valuesBO = getPolicyAdvancesOverview().getAdvancesDetail();

		// Build a new list so sorting doesn't affect business object.
		advancesDetailTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			advancesDetailTableModel.add(valuesBO.get(i));
		}

		// Sort list
		advancesDetailSorter.sort(advancesDetailTableModel);

		return advancesDetailTableModel;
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