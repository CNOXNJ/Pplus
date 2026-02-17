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
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerAgreementQTService;

/**
 * Basic backing bean for the ProducerAgreementQT event.
 */
public class ProducerAgreementQTBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** List supporting table for object AcrHindexModel. */
	protected List acrHindexModel = new ArrayList();

	/** Non-Business Object field for property showActiveAgreementInd. */
	protected boolean showActiveAgreementInd;

	/** Non-Business Object field for property effectiveDate. */
	protected Date effectiveDate;

	/** Non-Business Object field for property terminationDate. */
	protected Date terminationDate;

	/** Non-Business Object field for property terminationReason. */
	protected String terminationReason;

	/** Non-Business Object field for property commissionOverrideInd. */
	protected String commissionOverrideInd;

	/** Non-Business Object field for property advanceRule. */
	protected String advanceRule;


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
		terminationReason = SelectHelper.getDefaultValue(getUserContext(), "TerminationReason");
		advanceRule = SelectHelper.getDefaultValue(getUserContext(), "AdvancePlanCode");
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
	 * Gets the ProducerAgreementQTService business service.
	 * @return The service.
	 */
	public ProducerAgreementQTService getProducerAgreementQTService()
	{
		return (ProducerAgreementQTService)getService("producerAgreementQTService");
	}

	/**
	 * Returns the list of AcrHindexModel objects. 
	 * @return the list of AcrHindexModel objects. 
	 */
	public List getAcrHindexModel()
	{
		return acrHindexModel;
	}

	/**
	 * Returns the ShowActiveAgreementInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ShowActiveAgreementInd presentation only field.
	 * @see #setShowActiveAgreementInd
	 */
	public boolean getShowActiveAgreementInd()
	{
		return showActiveAgreementInd;
	}
		
	/**
	 * Sets the ShowActiveAgreementInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ShowActiveAgreementInd presentation only field.
	 * @see #getShowActiveAgreementInd
	 */
	public void setShowActiveAgreementInd(boolean value)
	{
		showActiveAgreementInd = value;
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
	 * Returns the TerminationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TerminationDate presentation only field.
	 * @see #setTerminationDate
	 */
	public Date getTerminationDate()
	{
		return terminationDate;
	}
		
	/**
	 * Sets the TerminationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TerminationDate presentation only field.
	 * @see #getTerminationDate
	 */
	public void setTerminationDate(Date value)
	{
		terminationDate = value;
	}

	/**
	 * Returns the TerminationReason presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TerminationReason presentation only field.
	 * @see #setTerminationReason
	 */
	public String getTerminationReason()
	{
		return terminationReason;
	}
		
	/**
	 * Sets the TerminationReason presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TerminationReason presentation only field.
	 * @see #getTerminationReason
	 */
	public void setTerminationReason(String value)
	{
		terminationReason = value;
	}

	/**
	 * Returns the CommissionOverrideInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOverrideInd presentation only field.
	 * @see #setCommissionOverrideInd
	 */
	public String getCommissionOverrideInd()
	{
		return commissionOverrideInd;
	}
		
	/**
	 * Sets the CommissionOverrideInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOverrideInd presentation only field.
	 * @see #getCommissionOverrideInd
	 */
	public void setCommissionOverrideInd(String value)
	{
		commissionOverrideInd = value;
	}

	/**
	 * Returns the AdvanceRule presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvanceRule presentation only field.
	 * @see #setAdvanceRule
	 */
	public String getAdvanceRule()
	{
		return advanceRule;
	}
		
	/**
	 * Sets the AdvanceRule presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvanceRule presentation only field.
	 * @see #getAdvanceRule
	 */
	public void setAdvanceRule(String value)
	{
		advanceRule = value;
	}



	/**
	 * Selected rows for acrHindexModel table.
	 */
	private String acrHindexModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AcrHindexModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAcrHindexModelSelectedRows
	 */
	public String getAcrHindexModelSelectedRows()
	{
		return acrHindexModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void acrHindexModelClearSelectedRows(ActionEvent e)	
	{
		acrHindexModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AcrHindexModel table. 
	 * @param value the new selected rows.
	 * @see #getAcrHindexModelSelectedRows
	 */
	public void setAcrHindexModelSelectedRows(String value)
	{
		acrHindexModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table acrHindexModel.
	 * @return the selected object from table acrHindexModel.
	 */
	protected AcrHindexModel getAcrHindexModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAcrHindexModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AcrHindexModel)acrHindexModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable acrHindexModelData;
    
    public HtmlDataTable getAcrHindexModelData()
    {
        return acrHindexModelData;
    }
    
    public void setAcrHindexModelData(HtmlDataTable acrHindexModelData)
    {
        this.acrHindexModelData = acrHindexModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void acrHindexModelDataClearSelectedPage()
    {
    	if (acrHindexModelData != null)
    	acrHindexModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller acrHindexModelDataScroller;
    
    public HtmlDataScroller getAcrHindexModelDataScroller()
    {
        return acrHindexModelDataScroller;
    }
    
    public void setAcrHindexModelDataScroller(HtmlDataScroller acrHindexModelDataScroller)
    {
        this.acrHindexModelDataScroller = acrHindexModelDataScroller;
    }
    
    /**
     *	Set the AcrHindexModelDataScroller to the last page.
     */
    public void setAcrHindexModelDataScrollerToLastPage()
    {
		int rows = acrHindexModelDataScroller.getRows();
		int pageCount = acrHindexModelDataScroller.getPageCount();
		acrHindexModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for acrHindexModel table.
	 */
	protected SortHelper acrHindexModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AcrHindexModel table.
	 * @return the SortHelper object for the AcrHindexModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAcrHindexModelSorter()
	{
		return acrHindexModelSorter;
	}
	
	/**
	 * Data model for acrHindexModel table.
	 */
	protected List acrHindexModelTableModel = null;

    /**
	 * Returns the data model for the acrHindexModel table.
	 * @return the data model for the acrHindexModel table.
	 */
	public List getAcrHindexModelTableModel()
	{	
		List valuesBO = getAcrHindexModel();

		// Build a new list so sorting doesn't affect business object.
		acrHindexModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			acrHindexModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		acrHindexModelSorter.sort(acrHindexModelTableModel);

		return acrHindexModelTableModel;
	}
	

	/**
	 * Build list of choices for terminationReason.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTerminationReasonOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TerminationReason");
	}
	

	/**
	 * Build list of choices for advanceRule.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAdvanceRuleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AdvancePlanCode");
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