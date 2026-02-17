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
import com.csc.fsg.life.pplus.arch.bo.PolicySequenceCustom;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionSequenceCapLimitsInfoAreaCurrentYearPremiums;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommissionSequenceCapLimitsInfoArea;




/**
 * Basic backing bean for the PolicySequence event.
 */
public class PolicySequenceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "policy.maintenance.policysequence";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** PolicyCommissionSequenceCapLimitsInfoArea Business Object. */
	protected PolicyCommissionSequenceCapLimitsInfoArea policyCommissionSequenceCapLimitsInfoArea;
	
	/** List supporting table for object PolicySequenceCustom. */
	protected List policySequenceCustom = new ArrayList();

	/** Non-Business Object field for property sequence. */
	protected Long sequence;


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
		
		policyCommissionSequenceCapLimitsInfoArea = (PolicyCommissionSequenceCapLimitsInfoArea)initObject(policyCommissionSequenceCapLimitsInfoArea, PolicyCommissionSequenceCapLimitsInfoArea.class);

		setInitialized(true);	
	}


	/**
	 * Returns the PolicyCommissionSequenceCapLimitsInfoArea business object.
	 * @return the PolicyCommissionSequenceCapLimitsInfoArea business object.
	 * @see #setPolicyCommissionSequenceCapLimitsInfoArea
	 */
	public PolicyCommissionSequenceCapLimitsInfoArea getPolicyCommissionSequenceCapLimitsInfoArea()
	{
		return policyCommissionSequenceCapLimitsInfoArea;
	}
	
	/**
	 * Sets the PolicyCommissionSequenceCapLimitsInfoArea business object.
	 * @param policyCommissionSequenceCapLimitsInfoArea the new value for the PolicyCommissionSequenceCapLimitsInfoArea business object.
	 * @see #getPolicyCommissionSequenceCapLimitsInfoArea
	 */
	public void setPolicyCommissionSequenceCapLimitsInfoArea(PolicyCommissionSequenceCapLimitsInfoArea policyCommissionSequenceCapLimitsInfoArea)
	{
		this.policyCommissionSequenceCapLimitsInfoArea = policyCommissionSequenceCapLimitsInfoArea;
	}

	/**
	 * Returns the list of PolicySequenceCustom objects. 
	 * @return the list of PolicySequenceCustom objects. 
	 */
	public List getPolicySequenceCustom()
	{
		return policySequenceCustom;
	}

	/**
	 * Returns the Sequence presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Sequence presentation only field.
	 * @see #setSequence
	 */
	public Long getSequence()
	{
		return sequence;
	}
		
	/**
	 * Sets the Sequence presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Sequence presentation only field.
	 * @see #getSequence
	 */
	public void setSequence(Long value)
	{
		sequence = value;
	}



	/**
	 * Selected rows for policySequenceCustom table.
	 */
	private String policySequenceCustomSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolicySequenceCustom table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolicySequenceCustomSelectedRows
	 */
	public String getPolicySequenceCustomSelectedRows()
	{
		return policySequenceCustomSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void policySequenceCustomClearSelectedRows(ActionEvent e)	
	{
		policySequenceCustomSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolicySequenceCustom table. 
	 * @param value the new selected rows.
	 * @see #getPolicySequenceCustomSelectedRows
	 */
	public void setPolicySequenceCustomSelectedRows(String value)
	{
		policySequenceCustomSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table policySequenceCustom.
	 * @return the selected object from table policySequenceCustom.
	 */
	protected PolicySequenceCustom getPolicySequenceCustomSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolicySequenceCustomSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolicySequenceCustom)policySequenceCustomTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable policySequenceCustomData;
    
    public HtmlDataTable getPolicySequenceCustomData()
    {
        return policySequenceCustomData;
    }
    
    public void setPolicySequenceCustomData(HtmlDataTable policySequenceCustomData)
    {
        this.policySequenceCustomData = policySequenceCustomData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void policySequenceCustomDataClearSelectedPage()
    {
    	if (policySequenceCustomData != null)
    	policySequenceCustomData.setFirst(0);
    }
    
    private transient HtmlDataScroller policySequenceCustomDataScroller;
    
    public HtmlDataScroller getPolicySequenceCustomDataScroller()
    {
        return policySequenceCustomDataScroller;
    }
    
    public void setPolicySequenceCustomDataScroller(HtmlDataScroller policySequenceCustomDataScroller)
    {
        this.policySequenceCustomDataScroller = policySequenceCustomDataScroller;
    }
    
    /**
     *	Set the PolicySequenceCustomDataScroller to the last page.
     */
    public void setPolicySequenceCustomDataScrollerToLastPage()
    {
		int rows = policySequenceCustomDataScroller.getRows();
		int pageCount = policySequenceCustomDataScroller.getPageCount();
		policySequenceCustomData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for policySequenceCustom table.
	 */
	protected SortHelper policySequenceCustomSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolicySequenceCustom table.
	 * @return the SortHelper object for the PolicySequenceCustom table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolicySequenceCustomSorter()
	{
		return policySequenceCustomSorter;
	}
	
	/**
	 * Data model for policySequenceCustom table.
	 */
	protected List policySequenceCustomTableModel = null;

    /**
	 * Returns the data model for the policySequenceCustom table.
	 * @return the data model for the policySequenceCustom table.
	 */
	public List getPolicySequenceCustomTableModel()
	{	
		List valuesBO = getPolicySequenceCustom();

		// Build a new list so sorting doesn't affect business object.
		policySequenceCustomTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			policySequenceCustomTableModel.add(valuesBO.get(i));
		}

		// Sort list
		policySequenceCustomSorter.sort(policySequenceCustomTableModel);

		return policySequenceCustomTableModel;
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