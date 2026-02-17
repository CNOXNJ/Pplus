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
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalBrokerDealerData;




/**
 * Basic backing bean for the ProducerMaintenanceTradingPartner event.
 */
public class ProducerMaintenanceTradingPartnerBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.maintenance.tradingpartner";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AgentPersonal Business Object. */
	protected AgentPersonal agentPersonal;
	
	/** AgentPersonalBrokerDealerData Business Object. */
	protected AgentPersonalBrokerDealerData agentPersonalBrokerDealerData;
	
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
		agentPersonalBrokerDealerData = (AgentPersonalBrokerDealerData)initObject(agentPersonalBrokerDealerData, AgentPersonalBrokerDealerData.class);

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
	 * Returns the AgentPersonalBrokerDealerData business object.
	 * @return the AgentPersonalBrokerDealerData business object.
	 * @see #setAgentPersonalBrokerDealerData
	 */
	public AgentPersonalBrokerDealerData getAgentPersonalBrokerDealerData()
	{
		return agentPersonalBrokerDealerData;
	}
	
	/**
	 * Sets the AgentPersonalBrokerDealerData business object.
	 * @param agentPersonalBrokerDealerData the new value for the AgentPersonalBrokerDealerData business object.
	 * @see #getAgentPersonalBrokerDealerData
	 */
	public void setAgentPersonalBrokerDealerData(AgentPersonalBrokerDealerData agentPersonalBrokerDealerData)
	{
		this.agentPersonalBrokerDealerData = agentPersonalBrokerDealerData;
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
	 * Selected rows for agentPersonalBrokerDealerData table.
	 */
	private String agentPersonalBrokerDealerDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentPersonalBrokerDealerData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentPersonalBrokerDealerDataSelectedRows
	 */
	public String getAgentPersonalBrokerDealerDataSelectedRows()
	{
		return agentPersonalBrokerDealerDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentPersonalBrokerDealerDataClearSelectedRows(ActionEvent e)	
	{
		agentPersonalBrokerDealerDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentPersonalBrokerDealerData table. 
	 * @param value the new selected rows.
	 * @see #getAgentPersonalBrokerDealerDataSelectedRows
	 */
	public void setAgentPersonalBrokerDealerDataSelectedRows(String value)
	{
		agentPersonalBrokerDealerDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentPersonalBrokerDealerData.
	 * @return the selected object from table agentPersonalBrokerDealerData.
	 */
	protected AgentPersonalBrokerDealerData getAgentPersonalBrokerDealerDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentPersonalBrokerDealerDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentPersonalBrokerDealerData)agentPersonalBrokerDealerDataTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for agentPersonalBrokerDealerData table.
	 */
	protected SortHelper agentPersonalBrokerDealerDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentPersonalBrokerDealerData table.
	 * @return the SortHelper object for the AgentPersonalBrokerDealerData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentPersonalBrokerDealerDataSorter()
	{
		return agentPersonalBrokerDealerDataSorter;
	}
	
	/**
	 * Data model for agentPersonalBrokerDealerData table.
	 */
	protected List agentPersonalBrokerDealerDataTableModel = null;

    /**
	 * Returns the data model for the agentPersonalBrokerDealerData table.
	 * @return the data model for the agentPersonalBrokerDealerData table.
	 */
	public List getAgentPersonalBrokerDealerDataTableModel()
	{	
		List valuesBO = getAgentPersonal().getAgentPersonalBrokerDealerData();

		// Build a new list so sorting doesn't affect business object.
		agentPersonalBrokerDealerDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentPersonalBrokerDealerDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentPersonalBrokerDealerDataSorter.sort(agentPersonalBrokerDealerDataTableModel);

		return agentPersonalBrokerDealerDataTableModel;
	}
	

	/**
	 * Build list of choices for agentPersonalBrokerDealerDataClearinghouseName.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalBrokerDealerDataClearinghouseNameOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonalBrokerDealerData(), "clearinghouseName", getAgentPersonalBrokerDealerData().getClearinghouseName());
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