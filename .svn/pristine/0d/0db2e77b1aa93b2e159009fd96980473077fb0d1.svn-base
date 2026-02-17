package com.csc.fsg.life.webapp.pplus.rules;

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
import com.csc.fsg.life.pplus.producer.bo.PayFrequencies;
import com.csc.fsg.life.pplus.producer.bo.PayFrequenciesMpayfreqInqReturnRec;
import com.csc.fsg.life.pplus.producer.bo.PayFrequency;
import com.csc.fsg.life.pplus.producer.bo.PayFrequencyTrx;
import com.csc.fsg.life.pplus.producer.bo.PayFrequencyTrxCalendarAppointedArea;



// business services
import com.csc.fsg.life.pplus.arch.service.CompanyPayRuleService;

/**
 * Basic backing bean for the CompanyPayRule event.
 */
public class CompanyPayRuleBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "rules.company.companypayrules";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** PayFrequencies Business Object. */
	protected PayFrequencies payFrequencies;
	
	/** PayFrequencyTrx Business Object. */
	protected PayFrequencyTrx payFrequencyTrx;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property frequencyDayRange. */
	protected String frequencyDayRange;

	/** Non-Business Object field for property calenderDateDisplayMode. */
	protected String calenderDateDisplayMode;

	/** Non-Business Object field for property calendarAppointedDate. */
	protected Date calendarAppointedDate;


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
		
		payFrequencies = (PayFrequencies)initObject(payFrequencies, PayFrequencies.class);
		payFrequencyTrx = (PayFrequencyTrx)initObject(payFrequencyTrx, PayFrequencyTrx.class);

		setInitialized(true);	
	}

	/**
	 * Gets the CompanyPayRuleService business service.
	 * @return The service.
	 */
	public CompanyPayRuleService getCompanyPayRuleService()
	{
		return (CompanyPayRuleService)getService("companyPayRuleService");
	}

	/**
	 * Returns the PayFrequencies business object.
	 * @return the PayFrequencies business object.
	 * @see #setPayFrequencies
	 */
	public PayFrequencies getPayFrequencies()
	{
		return payFrequencies;
	}
	
	/**
	 * Sets the PayFrequencies business object.
	 * @param payFrequencies the new value for the PayFrequencies business object.
	 * @see #getPayFrequencies
	 */
	public void setPayFrequencies(PayFrequencies payFrequencies)
	{
		this.payFrequencies = payFrequencies;
	}

	/**
	 * Returns the PayFrequencyTrx business object.
	 * @return the PayFrequencyTrx business object.
	 * @see #setPayFrequencyTrx
	 */
	public PayFrequencyTrx getPayFrequencyTrx()
	{
		return payFrequencyTrx;
	}
	
	/**
	 * Sets the PayFrequencyTrx business object.
	 * @param payFrequencyTrx the new value for the PayFrequencyTrx business object.
	 * @see #getPayFrequencyTrx
	 */
	public void setPayFrequencyTrx(PayFrequencyTrx payFrequencyTrx)
	{
		this.payFrequencyTrx = payFrequencyTrx;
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
	 * Returns the FrequencyDayRange presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FrequencyDayRange presentation only field.
	 * @see #setFrequencyDayRange
	 */
	public String getFrequencyDayRange()
	{
		return frequencyDayRange;
	}
		
	/**
	 * Sets the FrequencyDayRange presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FrequencyDayRange presentation only field.
	 * @see #getFrequencyDayRange
	 */
	public void setFrequencyDayRange(String value)
	{
		frequencyDayRange = value;
	}

	/**
	 * Returns the CalenderDateDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CalenderDateDisplayMode presentation only field.
	 * @see #setCalenderDateDisplayMode
	 */
	public String getCalenderDateDisplayMode()
	{
		return calenderDateDisplayMode;
	}
		
	/**
	 * Sets the CalenderDateDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CalenderDateDisplayMode presentation only field.
	 * @see #getCalenderDateDisplayMode
	 */
	public void setCalenderDateDisplayMode(String value)
	{
		calenderDateDisplayMode = value;
	}

	/**
	 * Returns the CalendarAppointedDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CalendarAppointedDate presentation only field.
	 * @see #setCalendarAppointedDate
	 */
	public Date getCalendarAppointedDate()
	{
		return calendarAppointedDate;
	}
		
	/**
	 * Sets the CalendarAppointedDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CalendarAppointedDate presentation only field.
	 * @see #getCalendarAppointedDate
	 */
	public void setCalendarAppointedDate(Date value)
	{
		calendarAppointedDate = value;
	}



	/**
	 * Selected rows for payFrequenciesMpayfreqInqReturnRec table.
	 */
	private String payFrequenciesMpayfreqInqReturnRecSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PayFrequenciesMpayfreqInqReturnRec table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPayFrequenciesMpayfreqInqReturnRecSelectedRows
	 */
	public String getPayFrequenciesMpayfreqInqReturnRecSelectedRows()
	{
		return payFrequenciesMpayfreqInqReturnRecSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void payFrequenciesMpayfreqInqReturnRecClearSelectedRows(ActionEvent e)	
	{
		payFrequenciesMpayfreqInqReturnRecSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PayFrequenciesMpayfreqInqReturnRec table. 
	 * @param value the new selected rows.
	 * @see #getPayFrequenciesMpayfreqInqReturnRecSelectedRows
	 */
	public void setPayFrequenciesMpayfreqInqReturnRecSelectedRows(String value)
	{
		payFrequenciesMpayfreqInqReturnRecSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table payFrequenciesMpayfreqInqReturnRec.
	 * @return the selected object from table payFrequenciesMpayfreqInqReturnRec.
	 */
	protected PayFrequenciesMpayfreqInqReturnRec getPayFrequenciesMpayfreqInqReturnRecSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPayFrequenciesMpayfreqInqReturnRecSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PayFrequenciesMpayfreqInqReturnRec)payFrequenciesMpayfreqInqReturnRecTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for payFrequenciesMpayfreqInqReturnRec table.
	 */
	protected SortHelper payFrequenciesMpayfreqInqReturnRecSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PayFrequenciesMpayfreqInqReturnRec table.
	 * @return the SortHelper object for the PayFrequenciesMpayfreqInqReturnRec table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPayFrequenciesMpayfreqInqReturnRecSorter()
	{
		return payFrequenciesMpayfreqInqReturnRecSorter;
	}
	
	/**
	 * Data model for payFrequenciesMpayfreqInqReturnRec table.
	 */
	protected List payFrequenciesMpayfreqInqReturnRecTableModel = null;

    /**
	 * Returns the data model for the payFrequenciesMpayfreqInqReturnRec table.
	 * @return the data model for the payFrequenciesMpayfreqInqReturnRec table.
	 */
	public List getPayFrequenciesMpayfreqInqReturnRecTableModel()
	{	
		List valuesBO = getPayFrequencies().getPayFrequenciesMpayfreqInqReturnRec();

		// Build a new list so sorting doesn't affect business object.
		payFrequenciesMpayfreqInqReturnRecTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			payFrequenciesMpayfreqInqReturnRecTableModel.add(valuesBO.get(i));
		}

		// Sort list
		payFrequenciesMpayfreqInqReturnRecSorter.sort(payFrequenciesMpayfreqInqReturnRecTableModel);

		return payFrequenciesMpayfreqInqReturnRecTableModel;
	}
	


	/**
	 * Selected rows for payFrequencyTrxCalendarAppointedArea table.
	 */
	private String payFrequencyTrxCalendarAppointedAreaSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PayFrequencyTrxCalendarAppointedArea table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPayFrequencyTrxCalendarAppointedAreaSelectedRows
	 */
	public String getPayFrequencyTrxCalendarAppointedAreaSelectedRows()
	{
		return payFrequencyTrxCalendarAppointedAreaSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void payFrequencyTrxCalendarAppointedAreaClearSelectedRows(ActionEvent e)	
	{
		payFrequencyTrxCalendarAppointedAreaSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PayFrequencyTrxCalendarAppointedArea table. 
	 * @param value the new selected rows.
	 * @see #getPayFrequencyTrxCalendarAppointedAreaSelectedRows
	 */
	public void setPayFrequencyTrxCalendarAppointedAreaSelectedRows(String value)
	{
		payFrequencyTrxCalendarAppointedAreaSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table payFrequencyTrxCalendarAppointedArea.
	 * @return the selected object from table payFrequencyTrxCalendarAppointedArea.
	 */
	protected PayFrequencyTrxCalendarAppointedArea getPayFrequencyTrxCalendarAppointedAreaSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPayFrequencyTrxCalendarAppointedAreaSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PayFrequencyTrxCalendarAppointedArea)payFrequencyTrxCalendarAppointedAreaTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for payFrequencyTrxCalendarAppointedArea table.
	 */
	protected SortHelper payFrequencyTrxCalendarAppointedAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PayFrequencyTrxCalendarAppointedArea table.
	 * @return the SortHelper object for the PayFrequencyTrxCalendarAppointedArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPayFrequencyTrxCalendarAppointedAreaSorter()
	{
		return payFrequencyTrxCalendarAppointedAreaSorter;
	}
	
	/**
	 * Data model for payFrequencyTrxCalendarAppointedArea table.
	 */
	protected List payFrequencyTrxCalendarAppointedAreaTableModel = null;

    /**
	 * Returns the data model for the payFrequencyTrxCalendarAppointedArea table.
	 * @return the data model for the payFrequencyTrxCalendarAppointedArea table.
	 */
	public List getPayFrequencyTrxCalendarAppointedAreaTableModel()
	{	
		List valuesBO = getPayFrequencyTrx().getPayFrequencyTrxCalendarAppointedArea();

		// Build a new list so sorting doesn't affect business object.
		payFrequencyTrxCalendarAppointedAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			payFrequencyTrxCalendarAppointedAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		payFrequencyTrxCalendarAppointedAreaSorter.sort(payFrequencyTrxCalendarAppointedAreaTableModel);

		return payFrequencyTrxCalendarAppointedAreaTableModel;
	}
	

	/**
	 * Build list of choices for payFrequencyTrxFrequencyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayFrequencyTrxFrequencyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPayFrequencyTrx(), "frequencyCode", getPayFrequencyTrx().getFrequencyCode());
	}
	

	/**
	 * Build list of choices for payFrequencyTrxFrequencyValue.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayFrequencyTrxFrequencyValueOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPayFrequencyTrx(), "frequencyValue", getPayFrequencyTrx().getFrequencyValue());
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