package com.csc.fsg.life.webapp.pplus.search;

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
import com.csc.fsg.life.pplus.producer.bo.ProducerList;
import com.csc.fsg.life.pplus.producer.bo.ProducerListAgtList;




/**
 * Basic backing bean for the ProducerList event.
 */
public class ProducerListBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.taxid.producerlist";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** ProducerList Business Object. */
	protected ProducerList producerList;
	
	/** Non-Business Object field for property pageName. */
	protected String pageName;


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
		
		producerList = (ProducerList)initObject(producerList, ProducerList.class);

		
		// Presentation only default values
		pageName = SelectHelper.getDefaultValue(getUserContext(), "ProducerTypeOfSearch");
		setInitialized(true);	
	}


	/**
	 * Returns the ProducerList business object.
	 * @return the ProducerList business object.
	 * @see #setProducerList
	 */
	public ProducerList getProducerList()
	{
		return producerList;
	}
	
	/**
	 * Sets the ProducerList business object.
	 * @param producerList the new value for the ProducerList business object.
	 * @see #getProducerList
	 */
	public void setProducerList(ProducerList producerList)
	{
		this.producerList = producerList;
	}

	/**
	 * Returns the PageName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PageName presentation only field.
	 * @see #setPageName
	 */
	public String getPageName()
	{
		return pageName;
	}
		
	/**
	 * Sets the PageName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PageName presentation only field.
	 * @see #getPageName
	 */
	public void setPageName(String value)
	{
		pageName = value;
	}



	/**
	 * Selected rows for producerListAgtList table.
	 */
	private String producerListAgtListSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProducerListAgtList table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProducerListAgtListSelectedRows
	 */
	public String getProducerListAgtListSelectedRows()
	{
		return producerListAgtListSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void producerListAgtListClearSelectedRows(ActionEvent e)	
	{
		producerListAgtListSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProducerListAgtList table. 
	 * @param value the new selected rows.
	 * @see #getProducerListAgtListSelectedRows
	 */
	public void setProducerListAgtListSelectedRows(String value)
	{
		producerListAgtListSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table producerListAgtList.
	 * @return the selected object from table producerListAgtList.
	 */
	protected ProducerListAgtList getProducerListAgtListSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProducerListAgtListSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProducerListAgtList)producerListAgtListTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for producerListAgtList table.
	 */
	protected SortHelper producerListAgtListSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProducerListAgtList table.
	 * @return the SortHelper object for the ProducerListAgtList table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProducerListAgtListSorter()
	{
		return producerListAgtListSorter;
	}
	
	/**
	 * Data model for producerListAgtList table.
	 */
	protected List producerListAgtListTableModel = null;

    /**
	 * Returns the data model for the producerListAgtList table.
	 * @return the data model for the producerListAgtList table.
	 */
	public List getProducerListAgtListTableModel()
	{	
		List valuesBO = getProducerList().getProducerListAgtList();

		// Build a new list so sorting doesn't affect business object.
		producerListAgtListTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			producerListAgtListTableModel.add(valuesBO.get(i));
		}

		// Sort list
		producerListAgtListSorter.sort(producerListAgtListTableModel);

		return producerListAgtListTableModel;
	}
	

	/**
	 * Build list of choices for pageName.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPageNameOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerTypeOfSearch");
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