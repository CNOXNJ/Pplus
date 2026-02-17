package com.csc.fsg.life.webapp.pplus.financials;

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
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecords;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecordsApayOccursData;



// business services
import com.csc.fsg.life.pplus.arch.service.PendingPayService;

/**
 * Basic backing bean for the PendingPay event.
 */
public class PendingPayBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.financial.pendingpay";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** ProducerPaymentRecords Business Object. */
	protected ProducerPaymentRecords producerPaymentRecords;
	
	/** ProducerPaymentRecordsApayOccursData Business Object. */
	protected ProducerPaymentRecordsApayOccursData producerPaymentRecordsApayOccursData;
	
	/** List supporting table for object PolicySuggestions. */
	protected List policySuggestions = new ArrayList();

	/** Non-Business Object field for property searchType. */
	protected String searchType;

	/** Non-Business Object field for property dateSearchType. */
	protected String dateSearchType;

	/** Non-Business Object field for property lowLevelSearchType. */
	protected String lowLevelSearchType;

	/** Non-Business Object field for property eventList. */
	protected String eventList;

	/** Non-Business Object field for property account. */
	protected String account;

	/** Non-Business Object field for property policyDisplayValue. */
	protected String policyDisplayValue;

	/** Non-Business Object field for property startDate. */
	protected Date startDate;

	/** Non-Business Object field for property endDate. */
	protected Date endDate;

	/** Non-Business Object field for property nextSchDate. */
	protected Date nextSchDate;

	/** Non-Business Object field for property agntPriAcctBal. */
	protected Double agntPriAcctBal;

	/** Non-Business Object field for property netPendPayBal. */
	protected Double netPendPayBal;

	/** Non-Business Object field for property transId. */
	protected String transId;

	/** Non-Business Object field for property eventId. */
	protected String eventId;

	/** Non-Business Object field for property basisPoints. */
	protected String basisPoints;

	/** Non-Business Object field for property surrenderedPremium. */
	protected String surrenderedPremium;

	/** Non-Business Object field for property chargebackRate. */
	protected String chargebackRate;

	/** Non-Business Object field for property surrenderedCommission. */
	protected String surrenderedCommission;

	/** Non-Business Object field for property prevSupId. */
	protected String prevSupId;

	/** Non-Business Object field for property newSupId. */
	protected String newSupId;

	/** Non-Business Object field for property prevInfo. */
	protected String prevInfo;

	/** Non-Business Object field for property newInfo. */
	protected String newInfo;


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
		
		producerPaymentRecords = (ProducerPaymentRecords)initObject(producerPaymentRecords, ProducerPaymentRecords.class);
		producerPaymentRecordsApayOccursData = (ProducerPaymentRecordsApayOccursData)initObject(producerPaymentRecordsApayOccursData, ProducerPaymentRecordsApayOccursData.class);

		
		// Presentation only default values
		searchType = SelectHelper.getDefaultValue(getUserContext(), "SearchOptionsPendingPay");
		dateSearchType = SelectHelper.getDefaultValue(getUserContext(), "PendingPaySearchDateOptions");
		lowLevelSearchType = SelectHelper.getDefaultValue(getUserContext(), "SearchOptionsLowLevelPendingPay");
		eventList = SelectHelper.getDefaultValue(getUserContext(), "TransID");
		transId = SelectHelper.getDefaultValue(getUserContext(), "TransID");
		setInitialized(true);	
	}

	/**
	 * Gets the PendingPayService business service.
	 * @return The service.
	 */
	public PendingPayService getPendingPayService()
	{
		return (PendingPayService)getService("pendingPayService");
	}

	/**
	 * Returns the ProducerPaymentRecords business object.
	 * @return the ProducerPaymentRecords business object.
	 * @see #setProducerPaymentRecords
	 */
	public ProducerPaymentRecords getProducerPaymentRecords()
	{
		return producerPaymentRecords;
	}
	
	/**
	 * Sets the ProducerPaymentRecords business object.
	 * @param producerPaymentRecords the new value for the ProducerPaymentRecords business object.
	 * @see #getProducerPaymentRecords
	 */
	public void setProducerPaymentRecords(ProducerPaymentRecords producerPaymentRecords)
	{
		this.producerPaymentRecords = producerPaymentRecords;
	}

	/**
	 * Returns the ProducerPaymentRecordsApayOccursData business object.
	 * @return the ProducerPaymentRecordsApayOccursData business object.
	 * @see #setProducerPaymentRecordsApayOccursData
	 */
	public ProducerPaymentRecordsApayOccursData getProducerPaymentRecordsApayOccursData()
	{
		return producerPaymentRecordsApayOccursData;
	}
	
	/**
	 * Sets the ProducerPaymentRecordsApayOccursData business object.
	 * @param producerPaymentRecordsApayOccursData the new value for the ProducerPaymentRecordsApayOccursData business object.
	 * @see #getProducerPaymentRecordsApayOccursData
	 */
	public void setProducerPaymentRecordsApayOccursData(ProducerPaymentRecordsApayOccursData producerPaymentRecordsApayOccursData)
	{
		this.producerPaymentRecordsApayOccursData = producerPaymentRecordsApayOccursData;
	}

	/**
	 * Returns the list of PolicySuggestions objects. 
	 * @return the list of PolicySuggestions objects. 
	 */
	public List getPolicySuggestions()
	{
		return policySuggestions;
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
	 * Returns the DateSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DateSearchType presentation only field.
	 * @see #setDateSearchType
	 */
	public String getDateSearchType()
	{
		return dateSearchType;
	}
		
	/**
	 * Sets the DateSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DateSearchType presentation only field.
	 * @see #getDateSearchType
	 */
	public void setDateSearchType(String value)
	{
		dateSearchType = value;
	}

	/**
	 * Returns the LowLevelSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LowLevelSearchType presentation only field.
	 * @see #setLowLevelSearchType
	 */
	public String getLowLevelSearchType()
	{
		return lowLevelSearchType;
	}
		
	/**
	 * Sets the LowLevelSearchType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LowLevelSearchType presentation only field.
	 * @see #getLowLevelSearchType
	 */
	public void setLowLevelSearchType(String value)
	{
		lowLevelSearchType = value;
	}

	/**
	 * Returns the EventList presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EventList presentation only field.
	 * @see #setEventList
	 */
	public String getEventList()
	{
		return eventList;
	}
		
	/**
	 * Sets the EventList presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EventList presentation only field.
	 * @see #getEventList
	 */
	public void setEventList(String value)
	{
		eventList = value;
	}

	/**
	 * Returns the Account presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Account presentation only field.
	 * @see #setAccount
	 */
	public String getAccount()
	{
		return account;
	}
		
	/**
	 * Sets the Account presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Account presentation only field.
	 * @see #getAccount
	 */
	public void setAccount(String value)
	{
		account = value;
	}

	/**
	 * Returns the PolicyDisplayValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PolicyDisplayValue presentation only field.
	 * @see #setPolicyDisplayValue
	 */
	public String getPolicyDisplayValue()
	{
		return policyDisplayValue;
	}
		
	/**
	 * Sets the PolicyDisplayValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PolicyDisplayValue presentation only field.
	 * @see #getPolicyDisplayValue
	 */
	public void setPolicyDisplayValue(String value)
	{
		policyDisplayValue = value;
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
	 * Returns the NextSchDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NextSchDate presentation only field.
	 * @see #setNextSchDate
	 */
	public Date getNextSchDate()
	{
		return nextSchDate;
	}
		
	/**
	 * Sets the NextSchDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NextSchDate presentation only field.
	 * @see #getNextSchDate
	 */
	public void setNextSchDate(Date value)
	{
		nextSchDate = value;
	}

	/**
	 * Returns the AgntPriAcctBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgntPriAcctBal presentation only field.
	 * @see #setAgntPriAcctBal
	 */
	public Double getAgntPriAcctBal()
	{
		return agntPriAcctBal;
	}
		
	/**
	 * Sets the AgntPriAcctBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgntPriAcctBal presentation only field.
	 * @see #getAgntPriAcctBal
	 */
	public void setAgntPriAcctBal(Double value)
	{
		agntPriAcctBal = value;
	}

	/**
	 * Returns the NetPendPayBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NetPendPayBal presentation only field.
	 * @see #setNetPendPayBal
	 */
	public Double getNetPendPayBal()
	{
		return netPendPayBal;
	}
		
	/**
	 * Sets the NetPendPayBal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NetPendPayBal presentation only field.
	 * @see #getNetPendPayBal
	 */
	public void setNetPendPayBal(Double value)
	{
		netPendPayBal = value;
	}

	/**
	 * Returns the TransId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransId presentation only field.
	 * @see #setTransId
	 */
	public String getTransId()
	{
		return transId;
	}
		
	/**
	 * Sets the TransId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransId presentation only field.
	 * @see #getTransId
	 */
	public void setTransId(String value)
	{
		transId = value;
	}

	/**
	 * Returns the EventId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EventId presentation only field.
	 * @see #setEventId
	 */
	public String getEventId()
	{
		return eventId;
	}
		
	/**
	 * Sets the EventId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EventId presentation only field.
	 * @see #getEventId
	 */
	public void setEventId(String value)
	{
		eventId = value;
	}

	/**
	 * Returns the BasisPoints presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BasisPoints presentation only field.
	 * @see #setBasisPoints
	 */
	public String getBasisPoints()
	{
		return basisPoints;
	}
		
	/**
	 * Sets the BasisPoints presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BasisPoints presentation only field.
	 * @see #getBasisPoints
	 */
	public void setBasisPoints(String value)
	{
		basisPoints = value;
	}

	/**
	 * Returns the SurrenderedPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SurrenderedPremium presentation only field.
	 * @see #setSurrenderedPremium
	 */
	public String getSurrenderedPremium()
	{
		return surrenderedPremium;
	}
		
	/**
	 * Sets the SurrenderedPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SurrenderedPremium presentation only field.
	 * @see #getSurrenderedPremium
	 */
	public void setSurrenderedPremium(String value)
	{
		surrenderedPremium = value;
	}

	/**
	 * Returns the ChargebackRate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ChargebackRate presentation only field.
	 * @see #setChargebackRate
	 */
	public String getChargebackRate()
	{
		return chargebackRate;
	}
		
	/**
	 * Sets the ChargebackRate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ChargebackRate presentation only field.
	 * @see #getChargebackRate
	 */
	public void setChargebackRate(String value)
	{
		chargebackRate = value;
	}

	/**
	 * Returns the SurrenderedCommission presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SurrenderedCommission presentation only field.
	 * @see #setSurrenderedCommission
	 */
	public String getSurrenderedCommission()
	{
		return surrenderedCommission;
	}
		
	/**
	 * Sets the SurrenderedCommission presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SurrenderedCommission presentation only field.
	 * @see #getSurrenderedCommission
	 */
	public void setSurrenderedCommission(String value)
	{
		surrenderedCommission = value;
	}

	/**
	 * Returns the PrevSupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PrevSupId presentation only field.
	 * @see #setPrevSupId
	 */
	public String getPrevSupId()
	{
		return prevSupId;
	}
		
	/**
	 * Sets the PrevSupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PrevSupId presentation only field.
	 * @see #getPrevSupId
	 */
	public void setPrevSupId(String value)
	{
		prevSupId = value;
	}

	/**
	 * Returns the NewSupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewSupId presentation only field.
	 * @see #setNewSupId
	 */
	public String getNewSupId()
	{
		return newSupId;
	}
		
	/**
	 * Sets the NewSupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewSupId presentation only field.
	 * @see #getNewSupId
	 */
	public void setNewSupId(String value)
	{
		newSupId = value;
	}

	/**
	 * Returns the PrevInfo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PrevInfo presentation only field.
	 * @see #setPrevInfo
	 */
	public String getPrevInfo()
	{
		return prevInfo;
	}
		
	/**
	 * Sets the PrevInfo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PrevInfo presentation only field.
	 * @see #getPrevInfo
	 */
	public void setPrevInfo(String value)
	{
		prevInfo = value;
	}

	/**
	 * Returns the NewInfo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewInfo presentation only field.
	 * @see #setNewInfo
	 */
	public String getNewInfo()
	{
		return newInfo;
	}
		
	/**
	 * Sets the NewInfo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewInfo presentation only field.
	 * @see #getNewInfo
	 */
	public void setNewInfo(String value)
	{
		newInfo = value;
	}



	/**
	 * Selected rows for producerPaymentRecordsApayOccursData table.
	 */
	private String producerPaymentRecordsApayOccursDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProducerPaymentRecordsApayOccursData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProducerPaymentRecordsApayOccursDataSelectedRows
	 */
	public String getProducerPaymentRecordsApayOccursDataSelectedRows()
	{
		return producerPaymentRecordsApayOccursDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void producerPaymentRecordsApayOccursDataClearSelectedRows(ActionEvent e)	
	{
		producerPaymentRecordsApayOccursDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProducerPaymentRecordsApayOccursData table. 
	 * @param value the new selected rows.
	 * @see #getProducerPaymentRecordsApayOccursDataSelectedRows
	 */
	public void setProducerPaymentRecordsApayOccursDataSelectedRows(String value)
	{
		producerPaymentRecordsApayOccursDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table producerPaymentRecordsApayOccursData.
	 * @return the selected object from table producerPaymentRecordsApayOccursData.
	 */
	protected ProducerPaymentRecordsApayOccursData getProducerPaymentRecordsApayOccursDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProducerPaymentRecordsApayOccursDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProducerPaymentRecordsApayOccursData)producerPaymentRecordsApayOccursDataTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable producerPaymentRecordsApayOccursDataData;
    
    public HtmlDataTable getProducerPaymentRecordsApayOccursDataData()
    {
        return producerPaymentRecordsApayOccursDataData;
    }
    
    public void setProducerPaymentRecordsApayOccursDataData(HtmlDataTable producerPaymentRecordsApayOccursDataData)
    {
        this.producerPaymentRecordsApayOccursDataData = producerPaymentRecordsApayOccursDataData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void producerPaymentRecordsApayOccursDataDataClearSelectedPage()
    {
    	if (producerPaymentRecordsApayOccursDataData != null)
    	producerPaymentRecordsApayOccursDataData.setFirst(0);
    }
    
    private transient HtmlDataScroller producerPaymentRecordsApayOccursDataDataScroller;
    
    public HtmlDataScroller getProducerPaymentRecordsApayOccursDataDataScroller()
    {
        return producerPaymentRecordsApayOccursDataDataScroller;
    }
    
    public void setProducerPaymentRecordsApayOccursDataDataScroller(HtmlDataScroller producerPaymentRecordsApayOccursDataDataScroller)
    {
        this.producerPaymentRecordsApayOccursDataDataScroller = producerPaymentRecordsApayOccursDataDataScroller;
    }
    
    /**
     *	Set the ProducerPaymentRecordsApayOccursDataDataScroller to the last page.
     */
    public void setProducerPaymentRecordsApayOccursDataDataScrollerToLastPage()
    {
		int rows = producerPaymentRecordsApayOccursDataDataScroller.getRows();
		int pageCount = producerPaymentRecordsApayOccursDataDataScroller.getPageCount();
		producerPaymentRecordsApayOccursDataData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for producerPaymentRecordsApayOccursData table.
	 */
	protected SortHelper producerPaymentRecordsApayOccursDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProducerPaymentRecordsApayOccursData table.
	 * @return the SortHelper object for the ProducerPaymentRecordsApayOccursData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProducerPaymentRecordsApayOccursDataSorter()
	{
		return producerPaymentRecordsApayOccursDataSorter;
	}
	
	/**
	 * Data model for producerPaymentRecordsApayOccursData table.
	 */
	protected List producerPaymentRecordsApayOccursDataTableModel = null;

    /**
	 * Returns the data model for the producerPaymentRecordsApayOccursData table.
	 * @return the data model for the producerPaymentRecordsApayOccursData table.
	 */
	public List getProducerPaymentRecordsApayOccursDataTableModel()
	{	
		List valuesBO = getProducerPaymentRecords().getProducerPaymentRecordsApayOccursData();

		// Build a new list so sorting doesn't affect business object.
		producerPaymentRecordsApayOccursDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			producerPaymentRecordsApayOccursDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		producerPaymentRecordsApayOccursDataSorter.sort(producerPaymentRecordsApayOccursDataTableModel);

		return producerPaymentRecordsApayOccursDataTableModel;
	}
	

	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SearchOptionsPendingPay");
	}
	

	/**
	 * Build list of choices for dateSearchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDateSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PendingPaySearchDateOptions");
	}
	

	/**
	 * Build list of choices for lowLevelSearchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLowLevelSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SearchOptionsLowLevelPendingPay");
	}
	

	/**
	 * Build list of choices for eventList.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEventListOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TransID");
	}
	

	/**
	 * Build list of choices for transId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTransIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TransID");
	}
	

	/**
	 * Get a list of suggestions for account.
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * the actual data.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with account.   
	 */
	public List getAccountSuggestions(Object partialInput)
	{
		return new ArrayList();
	}

	/**
	 * Index value corresponding to the row selected in the suggestion box 
	 * associated with account.
	 */
	protected int selectedAccountSuggestionIndex;

	/**
	 * Set index value indicating the selection in the suggestion box 
	 * associated with account.
	 *
	 * @param index
	 *        Index value corresponding to the selected row. 
	 */
	public void setSelectedAccountSuggestionIndex(int index)
	{
		selectedAccountSuggestionIndex = index;
	}

	/**
	 * Respond to row selection in the suggestion box associated 
	 * with account.   
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * a meaningful response.
	 */
	public void setSelectedAccount()
	{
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