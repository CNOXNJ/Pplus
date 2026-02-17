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
import com.csc.fsg.life.pplus.producer.bo.ProducerCountyAppointmentSegment;
import com.csc.fsg.life.pplus.arch.bo.CountyIndex;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationCountyService;

/**
 * Basic backing bean for the ProducerAuthorizationCounty event.
 */
public class ProducerAuthorizationCountyBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.maintenance.Authorization";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** ProducerCountyAppointmentSegment Business Object. */
	protected ProducerCountyAppointmentSegment producerCountyAppointmentSegment;
	
	/** List supporting table for object CountyIndex. */
	protected List countyIndex = new ArrayList();

	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property confirm. */
	protected String confirm;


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
		
		producerCountyAppointmentSegment = (ProducerCountyAppointmentSegment)initObject(producerCountyAppointmentSegment, ProducerCountyAppointmentSegment.class);

		setInitialized(true);	
	}

	/**
	 * Gets the ProducerAuthorizationCountyService business service.
	 * @return The service.
	 */
	public ProducerAuthorizationCountyService getProducerAuthorizationCountyService()
	{
		return (ProducerAuthorizationCountyService)getService("producerAuthorizationCountyService");
	}

	/**
	 * Returns the ProducerCountyAppointmentSegment business object.
	 * @return the ProducerCountyAppointmentSegment business object.
	 * @see #setProducerCountyAppointmentSegment
	 */
	public ProducerCountyAppointmentSegment getProducerCountyAppointmentSegment()
	{
		return producerCountyAppointmentSegment;
	}
	
	/**
	 * Sets the ProducerCountyAppointmentSegment business object.
	 * @param producerCountyAppointmentSegment the new value for the ProducerCountyAppointmentSegment business object.
	 * @see #getProducerCountyAppointmentSegment
	 */
	public void setProducerCountyAppointmentSegment(ProducerCountyAppointmentSegment producerCountyAppointmentSegment)
	{
		this.producerCountyAppointmentSegment = producerCountyAppointmentSegment;
	}

	/**
	 * Returns the list of CountyIndex objects. 
	 * @return the list of CountyIndex objects. 
	 */
	public List getCountyIndex()
	{
		return countyIndex;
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
	 * Returns the Confirm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Confirm presentation only field.
	 * @see #setConfirm
	 */
	public String getConfirm()
	{
		return confirm;
	}
		
	/**
	 * Sets the Confirm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Confirm presentation only field.
	 * @see #getConfirm
	 */
	public void setConfirm(String value)
	{
		confirm = value;
	}



	/**
	 * Selected rows for countyIndex table.
	 */
	private String countyIndexSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the CountyIndex table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setCountyIndexSelectedRows
	 */
	public String getCountyIndexSelectedRows()
	{
		return countyIndexSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void countyIndexClearSelectedRows(ActionEvent e)	
	{
		countyIndexSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the CountyIndex table. 
	 * @param value the new selected rows.
	 * @see #getCountyIndexSelectedRows
	 */
	public void setCountyIndexSelectedRows(String value)
	{
		countyIndexSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table countyIndex.
	 * @return the selected object from table countyIndex.
	 */
	protected CountyIndex getCountyIndexSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getCountyIndexSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (CountyIndex)countyIndexTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable countyIndexData;
    
    public HtmlDataTable getCountyIndexData()
    {
        return countyIndexData;
    }
    
    public void setCountyIndexData(HtmlDataTable countyIndexData)
    {
        this.countyIndexData = countyIndexData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void countyIndexDataClearSelectedPage()
    {
    	if (countyIndexData != null)
    	countyIndexData.setFirst(0);
    }
    
    private transient HtmlDataScroller countyIndexDataScroller;
    
    public HtmlDataScroller getCountyIndexDataScroller()
    {
        return countyIndexDataScroller;
    }
    
    public void setCountyIndexDataScroller(HtmlDataScroller countyIndexDataScroller)
    {
        this.countyIndexDataScroller = countyIndexDataScroller;
    }
    
    /**
     *	Set the CountyIndexDataScroller to the last page.
     */
    public void setCountyIndexDataScrollerToLastPage()
    {
		int rows = countyIndexDataScroller.getRows();
		int pageCount = countyIndexDataScroller.getPageCount();
		countyIndexData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for countyIndex table.
	 */
	protected SortHelper countyIndexSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the CountyIndex table.
	 * @return the SortHelper object for the CountyIndex table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCountyIndexSorter()
	{
		return countyIndexSorter;
	}
	
	/**
	 * Data model for countyIndex table.
	 */
	protected List countyIndexTableModel = null;

    /**
	 * Returns the data model for the countyIndex table.
	 * @return the data model for the countyIndex table.
	 */
	public List getCountyIndexTableModel()
	{	
		List valuesBO = getCountyIndex();

		// Build a new list so sorting doesn't affect business object.
		countyIndexTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			countyIndexTableModel.add(valuesBO.get(i));
		}

		// Sort list
		countyIndexSorter.sort(countyIndexTableModel);

		return countyIndexTableModel;
	}
	

	/**
	 * Build list of choices for producerCountyAppointmentSegmentStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerCountyAppointmentSegmentStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerCountyAppointmentSegment(), "stateCode", getProducerCountyAppointmentSegment().getStateCode());
	}
	

	/**
	 * Build list of choices for producerCountyAppointmentSegmentStatutoryCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerCountyAppointmentSegmentStatutoryCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerCountyAppointmentSegment(), "statutoryCompanyCode", getProducerCountyAppointmentSegment().getStatutoryCompanyCode());
	}
	

	/**
	 * Build list of choices for producerCountyAppointmentSegmentAppointmentType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerCountyAppointmentSegmentAppointmentTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerCountyAppointmentSegment(), "appointmentType", getProducerCountyAppointmentSegment().getAppointmentType());
	}
	

	/**
	 * Build list of choices for producerCountyAppointmentSegmentCountyStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerCountyAppointmentSegmentCountyStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerCountyAppointmentSegment(), "countyStatus", getProducerCountyAppointmentSegment().getCountyStatus());
	}
	

	/**
	 * Build list of choices for producerCountyAppointmentSegmentCountyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerCountyAppointmentSegmentCountyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerCountyAppointmentSegment(), "countyCode", getProducerCountyAppointmentSegment().getCountyCode());
	}
	

	/**
	 * Build list of choices for producerCountyAppointmentSegmentCountyTermReasonCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerCountyAppointmentSegmentCountyTermReasonCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerCountyAppointmentSegment(), "countyTermReasonCode", getProducerCountyAppointmentSegment().getCountyTermReasonCode());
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