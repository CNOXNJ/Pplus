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
import com.csc.fsg.life.pplus.arch.bo.ProducerEducation;
import com.csc.fsg.life.pplus.producer.bo.ProducerContEducationSegment;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationContEducationService;

/**
 * Basic backing bean for the ProducerAuthorizationContEducation event.
 */
public class ProducerAuthorizationContEducationBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.maintenance.Authorization";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** ProducerContEducationSegment Business Object. */
	protected ProducerContEducationSegment producerContEducationSegment;
	
	/** List supporting table for object ProducerEducation. */
	protected List producerEducation = new ArrayList();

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
		
		producerContEducationSegment = (ProducerContEducationSegment)initObject(producerContEducationSegment, ProducerContEducationSegment.class);

		setInitialized(true);	
	}

	/**
	 * Gets the ProducerAuthorizationContEducationService business service.
	 * @return The service.
	 */
	public ProducerAuthorizationContEducationService getProducerAuthorizationContEducationService()
	{
		return (ProducerAuthorizationContEducationService)getService("producerAuthorizationContEducationService");
	}

	/**
	 * Returns the ProducerContEducationSegment business object.
	 * @return the ProducerContEducationSegment business object.
	 * @see #setProducerContEducationSegment
	 */
	public ProducerContEducationSegment getProducerContEducationSegment()
	{
		return producerContEducationSegment;
	}
	
	/**
	 * Sets the ProducerContEducationSegment business object.
	 * @param producerContEducationSegment the new value for the ProducerContEducationSegment business object.
	 * @see #getProducerContEducationSegment
	 */
	public void setProducerContEducationSegment(ProducerContEducationSegment producerContEducationSegment)
	{
		this.producerContEducationSegment = producerContEducationSegment;
	}

	/**
	 * Returns the list of ProducerEducation objects. 
	 * @return the list of ProducerEducation objects. 
	 */
	public List getProducerEducation()
	{
		return producerEducation;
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
	 * Selected rows for producerEducation table.
	 */
	private String producerEducationSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProducerEducation table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProducerEducationSelectedRows
	 */
	public String getProducerEducationSelectedRows()
	{
		return producerEducationSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void producerEducationClearSelectedRows(ActionEvent e)	
	{
		producerEducationSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProducerEducation table. 
	 * @param value the new selected rows.
	 * @see #getProducerEducationSelectedRows
	 */
	public void setProducerEducationSelectedRows(String value)
	{
		producerEducationSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table producerEducation.
	 * @return the selected object from table producerEducation.
	 */
	protected ProducerEducation getProducerEducationSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProducerEducationSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProducerEducation)producerEducationTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable producerEducationData;
    
    public HtmlDataTable getProducerEducationData()
    {
        return producerEducationData;
    }
    
    public void setProducerEducationData(HtmlDataTable producerEducationData)
    {
        this.producerEducationData = producerEducationData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void producerEducationDataClearSelectedPage()
    {
    	if (producerEducationData != null)
    	producerEducationData.setFirst(0);
    }
    
    private transient HtmlDataScroller producerEducationDataScroller;
    
    public HtmlDataScroller getProducerEducationDataScroller()
    {
        return producerEducationDataScroller;
    }
    
    public void setProducerEducationDataScroller(HtmlDataScroller producerEducationDataScroller)
    {
        this.producerEducationDataScroller = producerEducationDataScroller;
    }
    
    /**
     *	Set the ProducerEducationDataScroller to the last page.
     */
    public void setProducerEducationDataScrollerToLastPage()
    {
		int rows = producerEducationDataScroller.getRows();
		int pageCount = producerEducationDataScroller.getPageCount();
		producerEducationData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for producerEducation table.
	 */
	protected SortHelper producerEducationSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProducerEducation table.
	 * @return the SortHelper object for the ProducerEducation table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProducerEducationSorter()
	{
		return producerEducationSorter;
	}
	
	/**
	 * Data model for producerEducation table.
	 */
	protected List producerEducationTableModel = null;

    /**
	 * Returns the data model for the producerEducation table.
	 * @return the data model for the producerEducation table.
	 */
	public List getProducerEducationTableModel()
	{	
		List valuesBO = getProducerEducation();

		// Build a new list so sorting doesn't affect business object.
		producerEducationTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			producerEducationTableModel.add(valuesBO.get(i));
		}

		// Sort list
		producerEducationSorter.sort(producerEducationTableModel);

		return producerEducationTableModel;
	}
	

	/**
	 * Build list of choices for producerContEducationSegmentStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerContEducationSegmentStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerContEducationSegment(), "stateCode", getProducerContEducationSegment().getStateCode());
	}
	

	/**
	 * Build list of choices for producerContEducationSegmentProductTraining.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerContEducationSegmentProductTrainingOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerContEducationSegment(), "productTraining", getProducerContEducationSegment().getProductTraining());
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