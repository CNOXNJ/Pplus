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
import com.csc.fsg.life.pplus.arch.bo.AgthistAhfs1Model;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;
import com.csc.fsg.life.pplus.arch.bo.Ahfs1Model;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerHistoryService;

/**
 * Basic backing bean for the ProducerHistory event.
 */
public class ProducerHistoryBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.performance.history";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** Ahfs1Model Business Object. */
	protected Ahfs1Model ahfs1Model;
	
	/** List supporting table for object AgthistAhfs1Model. */
	protected List agthistAhfs1Model = new ArrayList();

	/** Non-Business Object field for property searchType. */
	protected String searchType;

	/** Non-Business Object field for property searchTypeOption. */
	protected String searchTypeOption;

	/** Non-Business Object field for property trxCode. */
	protected String trxCode;

	/** Non-Business Object field for property dateType. */
	protected String dateType;

	/** Non-Business Object field for property historyPolicyNumber. */
	protected String historyPolicyNumber;

	/** Non-Business Object field for property startDate. */
	protected Date startDate;

	/** Non-Business Object field for property profile. */
	protected String profile;

	/** Non-Business Object field for property endDate. */
	protected Date endDate;

	/** Non-Business Object field for property distAcct. */
	protected String distAcct;

	/** Non-Business Object field for property payorProdId. */
	protected String payorProdId;

	/** Non-Business Object field for property distrProdId. */
	protected String distrProdId;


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
		
		ahfs1Model = (Ahfs1Model)initObject(ahfs1Model, Ahfs1Model.class);

		
		// Presentation only default values
		searchType = SelectHelper.getDefaultValue(getUserContext(), "ProducerHistorySelectOptions");
		searchTypeOption = SelectHelper.getDefaultValue(getUserContext(), "ProducerHistorySearchOptions");
		trxCode = SelectHelper.getDefaultValue(getUserContext(), "TransId");
		dateType = SelectHelper.getDefaultValue(getUserContext(), "ProducerHistorySearchByOptions");
		setInitialized(true);	
	}

	/**
	 * Gets the ProducerHistoryService business service.
	 * @return The service.
	 */
	public ProducerHistoryService getProducerHistoryService()
	{
		return (ProducerHistoryService)getService("producerHistoryService");
	}

	/**
	 * Returns the Ahfs1Model business object.
	 * @return the Ahfs1Model business object.
	 * @see #setAhfs1Model
	 */
	public Ahfs1Model getAhfs1Model()
	{
		return ahfs1Model;
	}
	
	/**
	 * Sets the Ahfs1Model business object.
	 * @param ahfs1Model the new value for the Ahfs1Model business object.
	 * @see #getAhfs1Model
	 */
	public void setAhfs1Model(Ahfs1Model ahfs1Model)
	{
		this.ahfs1Model = ahfs1Model;
	}

	/**
	 * Returns the list of AgthistAhfs1Model objects. 
	 * @return the list of AgthistAhfs1Model objects. 
	 */
	public List getAgthistAhfs1Model()
	{
		return agthistAhfs1Model;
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
	 * Returns the SearchTypeOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchTypeOption presentation only field.
	 * @see #setSearchTypeOption
	 */
	public String getSearchTypeOption()
	{
		return searchTypeOption;
	}
		
	/**
	 * Sets the SearchTypeOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchTypeOption presentation only field.
	 * @see #getSearchTypeOption
	 */
	public void setSearchTypeOption(String value)
	{
		searchTypeOption = value;
	}

	/**
	 * Returns the TrxCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TrxCode presentation only field.
	 * @see #setTrxCode
	 */
	public String getTrxCode()
	{
		return trxCode;
	}
		
	/**
	 * Sets the TrxCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TrxCode presentation only field.
	 * @see #getTrxCode
	 */
	public void setTrxCode(String value)
	{
		trxCode = value;
	}

	/**
	 * Returns the DateType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DateType presentation only field.
	 * @see #setDateType
	 */
	public String getDateType()
	{
		return dateType;
	}
		
	/**
	 * Sets the DateType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DateType presentation only field.
	 * @see #getDateType
	 */
	public void setDateType(String value)
	{
		dateType = value;
	}

	/**
	 * Returns the HistoryPolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HistoryPolicyNumber presentation only field.
	 * @see #setHistoryPolicyNumber
	 */
	public String getHistoryPolicyNumber()
	{
		return historyPolicyNumber;
	}
		
	/**
	 * Sets the HistoryPolicyNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HistoryPolicyNumber presentation only field.
	 * @see #getHistoryPolicyNumber
	 */
	public void setHistoryPolicyNumber(String value)
	{
		historyPolicyNumber = value;
	}

	/**
	 * Returns the StartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StartDate presentation only field.
	 * @see #setStartDate
	 */
	public Date getStartDate()
	{
		return startDate;
	}
		
	/**
	 * Sets the StartDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StartDate presentation only field.
	 * @see #getStartDate
	 */
	public void setStartDate(Date value)
	{
		startDate = value;
	}

	/**
	 * Returns the Profile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Profile presentation only field.
	 * @see #setProfile
	 */
	public String getProfile()
	{
		return profile;
	}
		
	/**
	 * Sets the Profile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Profile presentation only field.
	 * @see #getProfile
	 */
	public void setProfile(String value)
	{
		profile = value;
	}

	/**
	 * Returns the EndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EndDate presentation only field.
	 * @see #setEndDate
	 */
	public Date getEndDate()
	{
		return endDate;
	}
		
	/**
	 * Sets the EndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EndDate presentation only field.
	 * @see #getEndDate
	 */
	public void setEndDate(Date value)
	{
		endDate = value;
	}

	/**
	 * Returns the DistAcct presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DistAcct presentation only field.
	 * @see #setDistAcct
	 */
	public String getDistAcct()
	{
		return distAcct;
	}
		
	/**
	 * Sets the DistAcct presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DistAcct presentation only field.
	 * @see #getDistAcct
	 */
	public void setDistAcct(String value)
	{
		distAcct = value;
	}

	/**
	 * Returns the PayorProdId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayorProdId presentation only field.
	 * @see #setPayorProdId
	 */
	public String getPayorProdId()
	{
		return payorProdId;
	}
		
	/**
	 * Sets the PayorProdId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayorProdId presentation only field.
	 * @see #getPayorProdId
	 */
	public void setPayorProdId(String value)
	{
		payorProdId = value;
	}

	/**
	 * Returns the DistrProdId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DistrProdId presentation only field.
	 * @see #setDistrProdId
	 */
	public String getDistrProdId()
	{
		return distrProdId;
	}
		
	/**
	 * Sets the DistrProdId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DistrProdId presentation only field.
	 * @see #getDistrProdId
	 */
	public void setDistrProdId(String value)
	{
		distrProdId = value;
	}



	/**
	 * Selected rows for agthistAhfs1Model table.
	 */
	private String agthistAhfs1ModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgthistAhfs1Model table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgthistAhfs1ModelSelectedRows
	 */
	public String getAgthistAhfs1ModelSelectedRows()
	{
		return agthistAhfs1ModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agthistAhfs1ModelClearSelectedRows(ActionEvent e)	
	{
		agthistAhfs1ModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgthistAhfs1Model table. 
	 * @param value the new selected rows.
	 * @see #getAgthistAhfs1ModelSelectedRows
	 */
	public void setAgthistAhfs1ModelSelectedRows(String value)
	{
		agthistAhfs1ModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agthistAhfs1Model.
	 * @return the selected object from table agthistAhfs1Model.
	 */
	protected AgthistAhfs1Model getAgthistAhfs1ModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgthistAhfs1ModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgthistAhfs1Model)agthistAhfs1ModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable agthistAhfs1ModelData;
    
    public HtmlDataTable getAgthistAhfs1ModelData()
    {
        return agthistAhfs1ModelData;
    }
    
    public void setAgthistAhfs1ModelData(HtmlDataTable agthistAhfs1ModelData)
    {
        this.agthistAhfs1ModelData = agthistAhfs1ModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agthistAhfs1ModelDataClearSelectedPage()
    {
    	if (agthistAhfs1ModelData != null)
    	agthistAhfs1ModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller agthistAhfs1ModelDataScroller;
    
    public HtmlDataScroller getAgthistAhfs1ModelDataScroller()
    {
        return agthistAhfs1ModelDataScroller;
    }
    
    public void setAgthistAhfs1ModelDataScroller(HtmlDataScroller agthistAhfs1ModelDataScroller)
    {
        this.agthistAhfs1ModelDataScroller = agthistAhfs1ModelDataScroller;
    }
    
    /**
     *	Set the AgthistAhfs1ModelDataScroller to the last page.
     */
    public void setAgthistAhfs1ModelDataScrollerToLastPage()
    {
		int rows = agthistAhfs1ModelDataScroller.getRows();
		int pageCount = agthistAhfs1ModelDataScroller.getPageCount();
		agthistAhfs1ModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for agthistAhfs1Model table.
	 */
	protected SortHelper agthistAhfs1ModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgthistAhfs1Model table.
	 * @return the SortHelper object for the AgthistAhfs1Model table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgthistAhfs1ModelSorter()
	{
		return agthistAhfs1ModelSorter;
	}
	
	/**
	 * Data model for agthistAhfs1Model table.
	 */
	protected List agthistAhfs1ModelTableModel = null;

    /**
	 * Returns the data model for the agthistAhfs1Model table.
	 * @return the data model for the agthistAhfs1Model table.
	 */
	public List getAgthistAhfs1ModelTableModel()
	{	
		List valuesBO = getAgthistAhfs1Model();

		// Build a new list so sorting doesn't affect business object.
		agthistAhfs1ModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agthistAhfs1ModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agthistAhfs1ModelSorter.sort(agthistAhfs1ModelTableModel);

		return agthistAhfs1ModelTableModel;
	}
	

	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerHistorySelectOptions");
	}
	

	/**
	 * Build list of choices for searchTypeOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerHistorySearchOptions");
	}
	

	/**
	 * Build list of choices for trxCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTrxCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TransId");
	}
	

	/**
	 * Build list of choices for dateType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDateTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerHistorySearchByOptions");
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