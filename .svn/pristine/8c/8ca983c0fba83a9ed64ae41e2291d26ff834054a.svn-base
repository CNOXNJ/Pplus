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
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalMiscellaneousDeductions;




/**
 * Basic backing bean for the ProducerFinancialDeduction event.
 */
public class ProducerFinancialDeductionBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.financial.deduction";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AgentPersonal Business Object. */
	protected AgentPersonal agentPersonal;
	
	/** AgentPersonalMiscellaneousDeductions Business Object. */
	protected AgentPersonalMiscellaneousDeductions agentPersonalMiscellaneousDeductions;
	
	/** Non-Business Object field for property operation. */
	protected String operation;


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
		
		agentPersonal = (AgentPersonal)initObject(agentPersonal, AgentPersonal.class);
		agentPersonalMiscellaneousDeductions = (AgentPersonalMiscellaneousDeductions)initObject(agentPersonalMiscellaneousDeductions, AgentPersonalMiscellaneousDeductions.class);

		setInitialized(true);	
	}


	/**
	 * Returns the AgentPersonal business object.
	 * @return the AgentPersonal business object.
	 * @see #setAgentPersonal
	 */
	public AgentPersonal getAgentPersonal()
	{
		return agentPersonal;
	}
	
	/**
	 * Sets the AgentPersonal business object.
	 * @param agentPersonal the new value for the AgentPersonal business object.
	 * @see #getAgentPersonal
	 */
	public void setAgentPersonal(AgentPersonal agentPersonal)
	{
		this.agentPersonal = agentPersonal;
	}

	/**
	 * Returns the AgentPersonalMiscellaneousDeductions business object.
	 * @return the AgentPersonalMiscellaneousDeductions business object.
	 * @see #setAgentPersonalMiscellaneousDeductions
	 */
	public AgentPersonalMiscellaneousDeductions getAgentPersonalMiscellaneousDeductions()
	{
		return agentPersonalMiscellaneousDeductions;
	}
	
	/**
	 * Sets the AgentPersonalMiscellaneousDeductions business object.
	 * @param agentPersonalMiscellaneousDeductions the new value for the AgentPersonalMiscellaneousDeductions business object.
	 * @see #getAgentPersonalMiscellaneousDeductions
	 */
	public void setAgentPersonalMiscellaneousDeductions(AgentPersonalMiscellaneousDeductions agentPersonalMiscellaneousDeductions)
	{
		this.agentPersonalMiscellaneousDeductions = agentPersonalMiscellaneousDeductions;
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
	 * Selected rows for agentPersonalMiscellaneousDeductions table.
	 */
	private String agentPersonalMiscellaneousDeductionsSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentPersonalMiscellaneousDeductions table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentPersonalMiscellaneousDeductionsSelectedRows
	 */
	public String getAgentPersonalMiscellaneousDeductionsSelectedRows()
	{
		return agentPersonalMiscellaneousDeductionsSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentPersonalMiscellaneousDeductionsClearSelectedRows(ActionEvent e)	
	{
		agentPersonalMiscellaneousDeductionsSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentPersonalMiscellaneousDeductions table. 
	 * @param value the new selected rows.
	 * @see #getAgentPersonalMiscellaneousDeductionsSelectedRows
	 */
	public void setAgentPersonalMiscellaneousDeductionsSelectedRows(String value)
	{
		agentPersonalMiscellaneousDeductionsSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentPersonalMiscellaneousDeductions.
	 * @return the selected object from table agentPersonalMiscellaneousDeductions.
	 */
	protected AgentPersonalMiscellaneousDeductions getAgentPersonalMiscellaneousDeductionsSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentPersonalMiscellaneousDeductionsSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentPersonalMiscellaneousDeductions)agentPersonalMiscellaneousDeductionsTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for agentPersonalMiscellaneousDeductions table.
	 */
	protected SortHelper agentPersonalMiscellaneousDeductionsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentPersonalMiscellaneousDeductions table.
	 * @return the SortHelper object for the AgentPersonalMiscellaneousDeductions table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentPersonalMiscellaneousDeductionsSorter()
	{
		return agentPersonalMiscellaneousDeductionsSorter;
	}
	
	/**
	 * Data model for agentPersonalMiscellaneousDeductions table.
	 */
	protected List agentPersonalMiscellaneousDeductionsTableModel = null;

    /**
	 * Returns the data model for the agentPersonalMiscellaneousDeductions table.
	 * @return the data model for the agentPersonalMiscellaneousDeductions table.
	 */
	public List getAgentPersonalMiscellaneousDeductionsTableModel()
	{	
		List valuesBO = getAgentPersonal().getAgentPersonalMiscellaneousDeductions();

		// Build a new list so sorting doesn't affect business object.
		agentPersonalMiscellaneousDeductionsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentPersonalMiscellaneousDeductionsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentPersonalMiscellaneousDeductionsSorter.sort(agentPersonalMiscellaneousDeductionsTableModel);

		return agentPersonalMiscellaneousDeductionsTableModel;
	}
	

	/**
	 * Build list of choices for agentPersonalMiscellaneousDeductionsDeductionType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalMiscellaneousDeductionsDeductionTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonalMiscellaneousDeductions(), "deductionType", getAgentPersonalMiscellaneousDeductions().getDeductionType());
	}
	

	/**
	 * Build list of choices for agentPersonalMiscellaneousDeductionsFrequencyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalMiscellaneousDeductionsFrequencyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonalMiscellaneousDeductions(), "frequencyCode", getAgentPersonalMiscellaneousDeductions().getFrequencyCode());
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