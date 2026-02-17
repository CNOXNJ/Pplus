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
import com.csc.fsg.life.pplus.arch.bo.ProducerFinra;
import com.csc.fsg.life.pplus.producer.bo.ProducerFinraLicenseSegment;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerAuthorizationFinraService;

/**
 * Basic backing bean for the ProducerAuthorizationFinra event.
 */
public class ProducerAuthorizationFinraBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.maintenance.Authorization";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** ProducerFinraLicenseSegment Business Object. */
	protected ProducerFinraLicenseSegment producerFinraLicenseSegment;
	
	/** List supporting table for object ProducerFinra. */
	protected List producerFinra = new ArrayList();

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
		
		producerFinraLicenseSegment = (ProducerFinraLicenseSegment)initObject(producerFinraLicenseSegment, ProducerFinraLicenseSegment.class);

		setInitialized(true);	
	}

	/**
	 * Gets the ProducerAuthorizationFinraService business service.
	 * @return The service.
	 */
	public ProducerAuthorizationFinraService getProducerAuthorizationFinraService()
	{
		return (ProducerAuthorizationFinraService)getService("producerAuthorizationFinraService");
	}

	/**
	 * Returns the ProducerFinraLicenseSegment business object.
	 * @return the ProducerFinraLicenseSegment business object.
	 * @see #setProducerFinraLicenseSegment
	 */
	public ProducerFinraLicenseSegment getProducerFinraLicenseSegment()
	{
		return producerFinraLicenseSegment;
	}
	
	/**
	 * Sets the ProducerFinraLicenseSegment business object.
	 * @param producerFinraLicenseSegment the new value for the ProducerFinraLicenseSegment business object.
	 * @see #getProducerFinraLicenseSegment
	 */
	public void setProducerFinraLicenseSegment(ProducerFinraLicenseSegment producerFinraLicenseSegment)
	{
		this.producerFinraLicenseSegment = producerFinraLicenseSegment;
	}

	/**
	 * Returns the list of ProducerFinra objects. 
	 * @return the list of ProducerFinra objects. 
	 */
	public List getProducerFinra()
	{
		return producerFinra;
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
	 * Selected rows for producerFinra table.
	 */
	private String producerFinraSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProducerFinra table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProducerFinraSelectedRows
	 */
	public String getProducerFinraSelectedRows()
	{
		return producerFinraSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void producerFinraClearSelectedRows(ActionEvent e)	
	{
		producerFinraSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProducerFinra table. 
	 * @param value the new selected rows.
	 * @see #getProducerFinraSelectedRows
	 */
	public void setProducerFinraSelectedRows(String value)
	{
		producerFinraSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table producerFinra.
	 * @return the selected object from table producerFinra.
	 */
	protected ProducerFinra getProducerFinraSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProducerFinraSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProducerFinra)producerFinraTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable producerFinraData;
    
    public HtmlDataTable getProducerFinraData()
    {
        return producerFinraData;
    }
    
    public void setProducerFinraData(HtmlDataTable producerFinraData)
    {
        this.producerFinraData = producerFinraData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void producerFinraDataClearSelectedPage()
    {
    	if (producerFinraData != null)
    	producerFinraData.setFirst(0);
    }
    
    private transient HtmlDataScroller producerFinraDataScroller;
    
    public HtmlDataScroller getProducerFinraDataScroller()
    {
        return producerFinraDataScroller;
    }
    
    public void setProducerFinraDataScroller(HtmlDataScroller producerFinraDataScroller)
    {
        this.producerFinraDataScroller = producerFinraDataScroller;
    }
    
    /**
     *	Set the ProducerFinraDataScroller to the last page.
     */
    public void setProducerFinraDataScrollerToLastPage()
    {
		int rows = producerFinraDataScroller.getRows();
		int pageCount = producerFinraDataScroller.getPageCount();
		producerFinraData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for producerFinra table.
	 */
	protected SortHelper producerFinraSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProducerFinra table.
	 * @return the SortHelper object for the ProducerFinra table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProducerFinraSorter()
	{
		return producerFinraSorter;
	}
	
	/**
	 * Data model for producerFinra table.
	 */
	protected List producerFinraTableModel = null;

    /**
	 * Returns the data model for the producerFinra table.
	 * @return the data model for the producerFinra table.
	 */
	public List getProducerFinraTableModel()
	{	
		List valuesBO = getProducerFinra();

		// Build a new list so sorting doesn't affect business object.
		producerFinraTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			producerFinraTableModel.add(valuesBO.get(i));
		}

		// Sort list
		producerFinraSorter.sort(producerFinraTableModel);

		return producerFinraTableModel;
	}
	

	/**
	 * Build list of choices for producerFinraLicenseSegmentStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerFinraLicenseSegmentStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerFinraLicenseSegment(), "stateCode", getProducerFinraLicenseSegment().getStateCode());
	}
	

	/**
	 * Build list of choices for producerFinraLicenseSegmentFinraSeriesCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerFinraLicenseSegmentFinraSeriesCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerFinraLicenseSegment(), "finraSeriesCode", getProducerFinraLicenseSegment().getFinraSeriesCode());
	}
	

	/**
	 * Build list of choices for producerFinraLicenseSegmentFinraTermReasonCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerFinraLicenseSegmentFinraTermReasonCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerFinraLicenseSegment(), "finraTermReasonCode", getProducerFinraLicenseSegment().getFinraTermReasonCode());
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
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String add() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getProducerAuthorizationFinraService().add(param, producerFinraLicenseSegment);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return "failure";
		}
 		
		return "success";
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