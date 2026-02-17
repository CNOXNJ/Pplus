package com.csc.fsg.life.webapp.pplus.policy;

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
import com.csc.fsg.life.pplus.policy.bo.AdvanceBalanceAdjustmentTrx;
import com.csc.fsg.life.pplus.policy.bo.PolicyAdvancesInqAdvanceArea;
import com.csc.fsg.life.pplus.arch.bo.AdvancesRecord;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyAdvancesService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the PolicyAdvances event.
 */
public class PolicyAdvancesBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "policy.maintenance.policyadvances";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** PolicyAdvancesInqAdvanceArea Business Object. */
	protected PolicyAdvancesInqAdvanceArea policyAdvancesInqAdvanceArea;
	
	/** AdvanceBalanceAdjustmentTrx Business Object. */
	protected AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx;
	
	/** List supporting table for object AdvancesRecord. */
	protected List advancesRecord = new ArrayList();

	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property requestedFromHistory. */
	protected String requestedFromHistory;

	/** Non-Business Object field for property searchRadio. */
	protected String searchRadio;

	/** Non-Business Object field for property coverageSequenceNo. */
	protected String coverageSequenceNo;

	/** Non-Business Object field for property producerGrp. */
	protected String producerGrp;

	/** Non-Business Object field for property dateSearchType. */
	protected String dateSearchType;

	/** Non-Business Object field for property roleCode. */
	protected String roleCode;

	/** Non-Business Object field for property pplusDcWritingAgent. */
	protected String pplusDcWritingAgent;

	/** Non-Business Object field for property agentId. */
	protected String agentId;

	/** Non-Business Object field for property startDate. */
	protected Date startDate;

	/** Non-Business Object field for property endDate. */
	protected Date endDate;

	/** Non-Business Object field for property level1AgentNumber. */
	protected String level1AgentNumber;

	/** Non-Business Object field for property agentNumber. */
	protected String agentNumber;

	/** Non-Business Object field for property adjustAdvanceEvent. */
	protected boolean adjustAdvanceEvent;

	/** Non-Business Object field for property trxDebitCredit. */
	protected String trxDebitCredit;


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
		
		policyAdvancesInqAdvanceArea = (PolicyAdvancesInqAdvanceArea)initObject(policyAdvancesInqAdvanceArea, PolicyAdvancesInqAdvanceArea.class);
		advanceBalanceAdjustmentTrx = (AdvanceBalanceAdjustmentTrx)initObject(advanceBalanceAdjustmentTrx, AdvanceBalanceAdjustmentTrx.class);

		
		// Presentation only default values
		searchRadio = SelectHelper.getDefaultValue(getUserContext(), "AdvancesSearchOpt");
		dateSearchType = SelectHelper.getDefaultValue(getUserContext(), "PolicyAdvancesSearchOption");
		roleCode = SelectHelper.getDefaultValue(getUserContext(), "RoleCode");
		trxDebitCredit = SelectHelper.getDefaultValue(getUserContext(), "AdvanceAmountAdjustmentOptions");
		setInitialized(true);	
	}

	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Pending Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Pending Events page. 
	 */
	@Override
	protected boolean isNavigationToPendingEventsSupported()
	{
		return true;
	}
	
	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Error Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Error Events page. 
	 */
	@Override
	protected boolean isNavigationToErrorEventsSupported()
	{
		return true;
	}
	
	/**
	 * Gets the PolicyAdvancesService business service.
	 * @return The service.
	 */
	public PolicyAdvancesService getPolicyAdvancesService()
	{
		return (PolicyAdvancesService)getService("policyAdvancesService");
	}

	/**
	 * Returns the PolicyAdvancesInqAdvanceArea business object.
	 * @return the PolicyAdvancesInqAdvanceArea business object.
	 * @see #setPolicyAdvancesInqAdvanceArea
	 */
	public PolicyAdvancesInqAdvanceArea getPolicyAdvancesInqAdvanceArea()
	{
		return policyAdvancesInqAdvanceArea;
	}
	
	/**
	 * Sets the PolicyAdvancesInqAdvanceArea business object.
	 * @param policyAdvancesInqAdvanceArea the new value for the PolicyAdvancesInqAdvanceArea business object.
	 * @see #getPolicyAdvancesInqAdvanceArea
	 */
	public void setPolicyAdvancesInqAdvanceArea(PolicyAdvancesInqAdvanceArea policyAdvancesInqAdvanceArea)
	{
		this.policyAdvancesInqAdvanceArea = policyAdvancesInqAdvanceArea;
	}

	/**
	 * Returns the AdvanceBalanceAdjustmentTrx business object.
	 * @return the AdvanceBalanceAdjustmentTrx business object.
	 * @see #setAdvanceBalanceAdjustmentTrx
	 */
	public AdvanceBalanceAdjustmentTrx getAdvanceBalanceAdjustmentTrx()
	{
		return advanceBalanceAdjustmentTrx;
	}
	
	/**
	 * Sets the AdvanceBalanceAdjustmentTrx business object.
	 * @param advanceBalanceAdjustmentTrx the new value for the AdvanceBalanceAdjustmentTrx business object.
	 * @see #getAdvanceBalanceAdjustmentTrx
	 */
	public void setAdvanceBalanceAdjustmentTrx(AdvanceBalanceAdjustmentTrx advanceBalanceAdjustmentTrx)
	{
		this.advanceBalanceAdjustmentTrx = advanceBalanceAdjustmentTrx;
	}

	/**
	 * Returns the list of AdvancesRecord objects. 
	 * @return the list of AdvancesRecord objects. 
	 */
	public List getAdvancesRecord()
	{
		return advancesRecord;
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
	 * Returns the RequestedFromHistory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RequestedFromHistory presentation only field.
	 * @see #setRequestedFromHistory
	 */
	public String getRequestedFromHistory()
	{
		return requestedFromHistory;
	}
		
	/**
	 * Sets the RequestedFromHistory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RequestedFromHistory presentation only field.
	 * @see #getRequestedFromHistory
	 */
	public void setRequestedFromHistory(String value)
	{
		requestedFromHistory = value;
	}

	/**
	 * Returns the SearchRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchRadio presentation only field.
	 * @see #setSearchRadio
	 */
	public String getSearchRadio()
	{
		return searchRadio;
	}
		
	/**
	 * Sets the SearchRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchRadio presentation only field.
	 * @see #getSearchRadio
	 */
	public void setSearchRadio(String value)
	{
		searchRadio = value;
	}

	/**
	 * Returns the CoverageSequenceNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CoverageSequenceNo presentation only field.
	 * @see #setCoverageSequenceNo
	 */
	public String getCoverageSequenceNo()
	{
		return coverageSequenceNo;
	}
		
	/**
	 * Sets the CoverageSequenceNo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CoverageSequenceNo presentation only field.
	 * @see #getCoverageSequenceNo
	 */
	public void setCoverageSequenceNo(String value)
	{
		coverageSequenceNo = value;
	}

	/**
	 * Returns the ProducerGrp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerGrp presentation only field.
	 * @see #setProducerGrp
	 */
	public String getProducerGrp()
	{
		return producerGrp;
	}
		
	/**
	 * Sets the ProducerGrp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerGrp presentation only field.
	 * @see #getProducerGrp
	 */
	public void setProducerGrp(String value)
	{
		producerGrp = value;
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
	 * Returns the RoleCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RoleCode presentation only field.
	 * @see #setRoleCode
	 */
	public String getRoleCode()
	{
		return roleCode;
	}
		
	/**
	 * Sets the RoleCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RoleCode presentation only field.
	 * @see #getRoleCode
	 */
	public void setRoleCode(String value)
	{
		roleCode = value;
	}

	/**
	 * Returns the PplusDcWritingAgent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PplusDcWritingAgent presentation only field.
	 * @see #setPplusDcWritingAgent
	 */
	public String getPplusDcWritingAgent()
	{
		return pplusDcWritingAgent;
	}
		
	/**
	 * Sets the PplusDcWritingAgent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PplusDcWritingAgent presentation only field.
	 * @see #getPplusDcWritingAgent
	 */
	public void setPplusDcWritingAgent(String value)
	{
		pplusDcWritingAgent = value;
	}

	/**
	 * Returns the AgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentId presentation only field.
	 * @see #setAgentId
	 */
	public String getAgentId()
	{
		return agentId;
	}
		
	/**
	 * Sets the AgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentId presentation only field.
	 * @see #getAgentId
	 */
	public void setAgentId(String value)
	{
		agentId = value;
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
	 * Returns the Level1AgentNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Level1AgentNumber presentation only field.
	 * @see #setLevel1AgentNumber
	 */
	public String getLevel1AgentNumber()
	{
		return level1AgentNumber;
	}
		
	/**
	 * Sets the Level1AgentNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Level1AgentNumber presentation only field.
	 * @see #getLevel1AgentNumber
	 */
	public void setLevel1AgentNumber(String value)
	{
		level1AgentNumber = value;
	}

	/**
	 * Returns the AgentNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentNumber presentation only field.
	 * @see #setAgentNumber
	 */
	public String getAgentNumber()
	{
		return agentNumber;
	}
		
	/**
	 * Sets the AgentNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentNumber presentation only field.
	 * @see #getAgentNumber
	 */
	public void setAgentNumber(String value)
	{
		agentNumber = value;
	}

	/**
	 * Returns the AdjustAdvanceEvent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdjustAdvanceEvent presentation only field.
	 * @see #setAdjustAdvanceEvent
	 */
	public boolean getAdjustAdvanceEvent()
	{
		return adjustAdvanceEvent;
	}
		
	/**
	 * Sets the AdjustAdvanceEvent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdjustAdvanceEvent presentation only field.
	 * @see #getAdjustAdvanceEvent
	 */
	public void setAdjustAdvanceEvent(boolean value)
	{
		adjustAdvanceEvent = value;
	}

	/**
	 * Returns the TrxDebitCredit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TrxDebitCredit presentation only field.
	 * @see #setTrxDebitCredit
	 */
	public String getTrxDebitCredit()
	{
		return trxDebitCredit;
	}
		
	/**
	 * Sets the TrxDebitCredit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TrxDebitCredit presentation only field.
	 * @see #getTrxDebitCredit
	 */
	public void setTrxDebitCredit(String value)
	{
		trxDebitCredit = value;
	}



	/**
	 * Selected rows for advancesRecord table.
	 */
	private String advancesRecordSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AdvancesRecord table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAdvancesRecordSelectedRows
	 */
	public String getAdvancesRecordSelectedRows()
	{
		return advancesRecordSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void advancesRecordClearSelectedRows(ActionEvent e)	
	{
		advancesRecordSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AdvancesRecord table. 
	 * @param value the new selected rows.
	 * @see #getAdvancesRecordSelectedRows
	 */
	public void setAdvancesRecordSelectedRows(String value)
	{
		advancesRecordSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table advancesRecord.
	 * @return the selected object from table advancesRecord.
	 */
	protected AdvancesRecord getAdvancesRecordSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAdvancesRecordSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AdvancesRecord)advancesRecordTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for advancesRecord table.
	 */
	protected SortHelper advancesRecordSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AdvancesRecord table.
	 * @return the SortHelper object for the AdvancesRecord table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAdvancesRecordSorter()
	{
		return advancesRecordSorter;
	}
	
	/**
	 * Data model for advancesRecord table.
	 */
	protected List advancesRecordTableModel = null;

    /**
	 * Returns the data model for the advancesRecord table.
	 * @return the data model for the advancesRecord table.
	 */
	public List getAdvancesRecordTableModel()
	{	
		List valuesBO = getAdvancesRecord();

		// Build a new list so sorting doesn't affect business object.
		advancesRecordTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			advancesRecordTableModel.add(valuesBO.get(i));
		}

		// Sort list
		advancesRecordSorter.sort(advancesRecordTableModel);

		return advancesRecordTableModel;
	}
	

	/**
	 * Build list of choices for searchRadio.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchRadioOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AdvancesSearchOpt");
	}
	

	/**
	 * Build list of choices for coverageSequenceNo.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCoverageSequenceNoOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for producerGrp.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerGrpOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for dateSearchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDateSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PolicyAdvancesSearchOption");
	}
	

	/**
	 * Build list of choices for roleCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRoleCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RoleCode");
	}
	

	/**
	 * Build list of choices for pplusDcWritingAgent.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPplusDcWritingAgentOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for agentId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for trxDebitCredit.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTrxDebitCreditOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AdvanceAmountAdjustmentOptions");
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
     * Callback that can be overridden to perform special
     * processing after a successful event.
     *
     * @exception BusinessException Thrown if a failure occurs 
     *            during processing. 
     */
    @Override
    protected void onSuccessfulEvent() 
        throws BusinessException
    {
        super.onSuccessfulEvent();

        PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
        PPlusNavigationHistory navigationHistory = sessionData.getNavigationHistory();

        if (navigationHistory.isReturnToPendingEventsApplicable())
		{
			PendingEventsCustomBackingBean pendingEventsBean = (PendingEventsCustomBackingBean) FacesUtils.getManagedBean("PendingEventsBackingBean");
			if (pendingEventsBean != null)
				pendingEventsBean.scheduleEventListRefresh();
		}

        if (navigationHistory.isReturnToErrorEventsApplicable())
		{
			ErrorEventsCustomBackingBean errorEventsBean = (ErrorEventsCustomBackingBean) FacesUtils.getManagedBean("ErrorEventsBackingBean");
			if (errorEventsBean != null)
				errorEventsBean.scheduleEventListRefresh();
		}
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