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
import com.csc.fsg.life.pplus.arch.bo.PrcgxPrhiModel;



// business services
import com.csc.fsg.life.pplus.arch.service.ProductGroupIndexService;

/**
 * Basic backing bean for the ProductGroupIndex event.
 */
public class ProductGroupIndexBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "rules.product.productgroup";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** List supporting table for object PrcgxPrhiModel. */
	protected List prcgxPrhiModel = new ArrayList();

	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property productOrGroup. */
	protected String productOrGroup;

	/** Non-Business Object field for property compElemntOrGrp. */
	protected List compElemntOrGrp;

	/** Non-Business Object field for property compElemntOrGrp. */
	protected List compElemntOrGrpOptions;

	/** Non-Business Object field for property lastChangeOperator. */
	protected String lastChangeOperator;

	/** Non-Business Object field for property lastChangeDate. */
	protected String lastChangeDate;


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
		

		setInitialized(true);	
	}

	/**
	 * Gets the ProductGroupIndexService business service.
	 * @return The service.
	 */
	public ProductGroupIndexService getProductGroupIndexService()
	{
		return (ProductGroupIndexService)getService("productGroupIndexService");
	}

	/**
	 * Returns the list of PrcgxPrhiModel objects. 
	 * @return the list of PrcgxPrhiModel objects. 
	 */
	public List getPrcgxPrhiModel()
	{
		return prcgxPrhiModel;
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
	 * Returns the ProductOrGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductOrGroup presentation only field.
	 * @see #setProductOrGroup
	 */
	public String getProductOrGroup()
	{
		return productOrGroup;
	}
		
	/**
	 * Sets the ProductOrGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductOrGroup presentation only field.
	 * @see #getProductOrGroup
	 */
	public void setProductOrGroup(String value)
	{
		productOrGroup = value;
	}

	/**
	 * Returns the CompElemntOrGrp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompElemntOrGrp presentation only field.
	 * @see #setCompElemntOrGrp
	 */
	public List getCompElemntOrGrp()
	{
		return compElemntOrGrp;
	}
		
	/**
	 * Sets the CompElemntOrGrp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompElemntOrGrp presentation only field.
	 * @see #getCompElemntOrGrp
	 */
	public void setCompElemntOrGrp(List value)
	{
		compElemntOrGrp = value;
	}

	/**
	 * Returns the LastChangeOperator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChangeOperator presentation only field.
	 * @see #setLastChangeOperator
	 */
	public String getLastChangeOperator()
	{
		return lastChangeOperator;
	}
		
	/**
	 * Sets the LastChangeOperator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChangeOperator presentation only field.
	 * @see #getLastChangeOperator
	 */
	public void setLastChangeOperator(String value)
	{
		lastChangeOperator = value;
	}

	/**
	 * Returns the LastChangeDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChangeDate presentation only field.
	 * @see #setLastChangeDate
	 */
	public String getLastChangeDate()
	{
		return lastChangeDate;
	}
		
	/**
	 * Sets the LastChangeDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChangeDate presentation only field.
	 * @see #getLastChangeDate
	 */
	public void setLastChangeDate(String value)
	{
		lastChangeDate = value;
	}



	/**
	 * Selected rows for prcgxPrhiModel table.
	 */
	private String prcgxPrhiModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PrcgxPrhiModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPrcgxPrhiModelSelectedRows
	 */
	public String getPrcgxPrhiModelSelectedRows()
	{
		return prcgxPrhiModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void prcgxPrhiModelClearSelectedRows(ActionEvent e)	
	{
		prcgxPrhiModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PrcgxPrhiModel table. 
	 * @param value the new selected rows.
	 * @see #getPrcgxPrhiModelSelectedRows
	 */
	public void setPrcgxPrhiModelSelectedRows(String value)
	{
		prcgxPrhiModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table prcgxPrhiModel.
	 * @return the selected object from table prcgxPrhiModel.
	 */
	protected PrcgxPrhiModel getPrcgxPrhiModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPrcgxPrhiModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PrcgxPrhiModel)prcgxPrhiModelTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for prcgxPrhiModel table.
	 */
	protected SortHelper prcgxPrhiModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PrcgxPrhiModel table.
	 * @return the SortHelper object for the PrcgxPrhiModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPrcgxPrhiModelSorter()
	{
		return prcgxPrhiModelSorter;
	}
	
	/**
	 * Data model for prcgxPrhiModel table.
	 */
	protected List prcgxPrhiModelTableModel = null;

    /**
	 * Returns the data model for the prcgxPrhiModel table.
	 * @return the data model for the prcgxPrhiModel table.
	 */
	public List getPrcgxPrhiModelTableModel()
	{	
		List valuesBO = getPrcgxPrhiModel();

		// Build a new list so sorting doesn't affect business object.
		prcgxPrhiModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			prcgxPrhiModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		prcgxPrhiModelSorter.sort(prcgxPrhiModelTableModel);

		return prcgxPrhiModelTableModel;
	}
	

	/**
	 * Build list of choices for productOrGroup.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductOrGroupOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for compElemntOrGrp.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompElemntOrGrpOptions()
	{
		return compElemntOrGrpOptions ;
	}
	
	/**
 	 * Sets list of choices for compElemntOrGrp.
 	 * @param choices the List of choices.
 	 */
	public void setCompElemntOrGrpOptions(List value)
	{
		compElemntOrGrpOptions = value;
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