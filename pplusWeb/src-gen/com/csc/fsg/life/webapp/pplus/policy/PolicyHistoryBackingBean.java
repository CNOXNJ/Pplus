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
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModel;
import com.csc.fsg.life.pplus.arch.bo.AgthistModel;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyHistoryService;

/**
 * Basic backing bean for the PolicyHistory event.
 */
public class PolicyHistoryBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "policy.maintenance.policyhistory";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** List supporting table for object PolHistPremiumModel. */
	protected List polHistPremiumModel = new ArrayList();

	/** List supporting table for object AgthistModel. */
	protected List agthistModel = new ArrayList();

	/** Non-Business Object field for property searchType. */
	protected String searchType;

	/** Non-Business Object field for property coverageSeqCode. */
	protected String coverageSeqCode;

	/** Non-Business Object field for property dateSearchType. */
	protected String dateSearchType;

	/** Non-Business Object field for property events. */
	protected String events;

	/** Non-Business Object field for property startDate. */
	protected Date startDate;

	/** Non-Business Object field for property endDate. */
	protected Date endDate;

	/** Non-Business Object field for property scrollInstruction. */
	protected String scrollInstruction;

	/** Non-Business Object field for property showReversals. */
	protected boolean showReversals;

	/** Non-Business Object field for property processDate. */
	protected Date processDate;

	/** Non-Business Object field for property issueState. */
	protected String issueState;

	/** Non-Business Object field for property effectiveDate. */
	protected Date effectiveDate;

	/** Non-Business Object field for property coverageSequenceNo. */
	protected String coverageSequenceNo;

	/** Non-Business Object field for property trxCode. */
	protected String trxCode;

	/** Non-Business Object field for property planCode. */
	protected String planCode;

	/** Non-Business Object field for property trxAmount. */
	protected Double trxAmount;

	/** Non-Business Object field for property booleanReversalCode. */
	protected String booleanReversalCode;

	/** Non-Business Object field for property basisAmount. */
	protected Double basisAmount;

	/** Non-Business Object field for property fileCode. */
	protected String fileCode;

	/** Non-Business Object field for property admnPostNumber. */
	protected String admnPostNumber;

	/** Non-Business Object field for property reversalFileCode. */
	protected Long reversalFileCode;

	/** Non-Business Object field for property fundNumber. */
	protected String fundNumber;

	/** Non-Business Object field for property ten35Ind. */
	protected String ten35Ind;

	/** Non-Business Object field for property premiumCategory. */
	protected String premiumCategory;

	/** Non-Business Object field for property addInCommVar. */
	protected String addInCommVar;

	/** Non-Business Object field for property coverageQualifier. */
	protected String coverageQualifier;

	/** Non-Business Object field for property numberOfLives. */
	protected String numberOfLives;

	/** Non-Business Object field for property contraPremiumInd. */
	protected String contraPremiumInd;

	/** Non-Business Object field for property insuredLastName. */
	protected String insuredLastName;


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
		

		
		// Presentation only default values
		searchType = SelectHelper.getDefaultValue(getUserContext(), "ProducerHistorySearchOptions");
		dateSearchType = SelectHelper.getDefaultValue(getUserContext(), "PendingPaySearchDateOptions");
		events = SelectHelper.getDefaultValue(getUserContext(), "TrxCode");
		booleanReversalCode = SelectHelper.getDefaultValue(getUserContext(), "REVERSALCODE");
		setInitialized(true);	
	}

	/**
	 * Gets the PolicyHistoryService business service.
	 * @return The service.
	 */
	public PolicyHistoryService getPolicyHistoryService()
	{
		return (PolicyHistoryService)getService("policyHistoryService");
	}

	/**
	 * Returns the list of PolHistPremiumModel objects. 
	 * @return the list of PolHistPremiumModel objects. 
	 */
	public List getPolHistPremiumModel()
	{
		return polHistPremiumModel;
	}

	/**
	 * Returns the list of AgthistModel objects. 
	 * @return the list of AgthistModel objects. 
	 */
	public List getAgthistModel()
	{
		return agthistModel;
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
	 * Returns the CoverageSeqCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CoverageSeqCode presentation only field.
	 * @see #setCoverageSeqCode
	 */
	public String getCoverageSeqCode()
	{
		return coverageSeqCode;
	}
		
	/**
	 * Sets the CoverageSeqCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CoverageSeqCode presentation only field.
	 * @see #getCoverageSeqCode
	 */
	public void setCoverageSeqCode(String value)
	{
		coverageSeqCode = value;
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
	 * Returns the Events presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Events presentation only field.
	 * @see #setEvents
	 */
	public String getEvents()
	{
		return events;
	}
		
	/**
	 * Sets the Events presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Events presentation only field.
	 * @see #getEvents
	 */
	public void setEvents(String value)
	{
		events = value;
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
	 * Returns the ScrollInstruction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ScrollInstruction presentation only field.
	 * @see #setScrollInstruction
	 */
	public String getScrollInstruction()
	{
		return scrollInstruction;
	}
		
	/**
	 * Sets the ScrollInstruction presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ScrollInstruction presentation only field.
	 * @see #getScrollInstruction
	 */
	public void setScrollInstruction(String value)
	{
		scrollInstruction = value;
	}

	/**
	 * Returns the ShowReversals presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ShowReversals presentation only field.
	 * @see #setShowReversals
	 */
	public boolean getShowReversals()
	{
		return showReversals;
	}
		
	/**
	 * Sets the ShowReversals presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ShowReversals presentation only field.
	 * @see #getShowReversals
	 */
	public void setShowReversals(boolean value)
	{
		showReversals = value;
	}

	/**
	 * Returns the ProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessDate presentation only field.
	 * @see #setProcessDate
	 */
	public Date getProcessDate()
	{
		return processDate;
	}
		
	/**
	 * Sets the ProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessDate presentation only field.
	 * @see #getProcessDate
	 */
	public void setProcessDate(Date value)
	{
		processDate = value;
	}

	/**
	 * Returns the IssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IssueState presentation only field.
	 * @see #setIssueState
	 */
	public String getIssueState()
	{
		return issueState;
	}
		
	/**
	 * Sets the IssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IssueState presentation only field.
	 * @see #getIssueState
	 */
	public void setIssueState(String value)
	{
		issueState = value;
	}

	/**
	 * Returns the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffectiveDate presentation only field.
	 * @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return effectiveDate;
	}
		
	/**
	 * Sets the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffectiveDate presentation only field.
	 * @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value)
	{
		effectiveDate = value;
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
	 * Returns the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanCode presentation only field.
	 * @see #setPlanCode
	 */
	public String getPlanCode()
	{
		return planCode;
	}
		
	/**
	 * Sets the PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanCode presentation only field.
	 * @see #getPlanCode
	 */
	public void setPlanCode(String value)
	{
		planCode = value;
	}

	/**
	 * Returns the TrxAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TrxAmount presentation only field.
	 * @see #setTrxAmount
	 */
	public Double getTrxAmount()
	{
		return trxAmount;
	}
		
	/**
	 * Sets the TrxAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TrxAmount presentation only field.
	 * @see #getTrxAmount
	 */
	public void setTrxAmount(Double value)
	{
		trxAmount = value;
	}

	/**
	 * Returns the BooleanReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BooleanReversalCode presentation only field.
	 * @see #setBooleanReversalCode
	 */
	public String getBooleanReversalCode()
	{
		return booleanReversalCode;
	}
		
	/**
	 * Sets the BooleanReversalCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BooleanReversalCode presentation only field.
	 * @see #getBooleanReversalCode
	 */
	public void setBooleanReversalCode(String value)
	{
		booleanReversalCode = value;
	}

	/**
	 * Returns the BasisAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BasisAmount presentation only field.
	 * @see #setBasisAmount
	 */
	public Double getBasisAmount()
	{
		return basisAmount;
	}
		
	/**
	 * Sets the BasisAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BasisAmount presentation only field.
	 * @see #getBasisAmount
	 */
	public void setBasisAmount(Double value)
	{
		basisAmount = value;
	}

	/**
	 * Returns the FileCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FileCode presentation only field.
	 * @see #setFileCode
	 */
	public String getFileCode()
	{
		return fileCode;
	}
		
	/**
	 * Sets the FileCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FileCode presentation only field.
	 * @see #getFileCode
	 */
	public void setFileCode(String value)
	{
		fileCode = value;
	}

	/**
	 * Returns the AdmnPostNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdmnPostNumber presentation only field.
	 * @see #setAdmnPostNumber
	 */
	public String getAdmnPostNumber()
	{
		return admnPostNumber;
	}
		
	/**
	 * Sets the AdmnPostNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdmnPostNumber presentation only field.
	 * @see #getAdmnPostNumber
	 */
	public void setAdmnPostNumber(String value)
	{
		admnPostNumber = value;
	}

	/**
	 * Returns the ReversalFileCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReversalFileCode presentation only field.
	 * @see #setReversalFileCode
	 */
	public Long getReversalFileCode()
	{
		return reversalFileCode;
	}
		
	/**
	 * Sets the ReversalFileCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReversalFileCode presentation only field.
	 * @see #getReversalFileCode
	 */
	public void setReversalFileCode(Long value)
	{
		reversalFileCode = value;
	}

	/**
	 * Returns the FundNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FundNumber presentation only field.
	 * @see #setFundNumber
	 */
	public String getFundNumber()
	{
		return fundNumber;
	}
		
	/**
	 * Sets the FundNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FundNumber presentation only field.
	 * @see #getFundNumber
	 */
	public void setFundNumber(String value)
	{
		fundNumber = value;
	}

	/**
	 * Returns the Ten35Ind presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Ten35Ind presentation only field.
	 * @see #setTen35Ind
	 */
	public String getTen35Ind()
	{
		return ten35Ind;
	}
		
	/**
	 * Sets the Ten35Ind presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Ten35Ind presentation only field.
	 * @see #getTen35Ind
	 */
	public void setTen35Ind(String value)
	{
		ten35Ind = value;
	}

	/**
	 * Returns the PremiumCategory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PremiumCategory presentation only field.
	 * @see #setPremiumCategory
	 */
	public String getPremiumCategory()
	{
		return premiumCategory;
	}
		
	/**
	 * Sets the PremiumCategory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PremiumCategory presentation only field.
	 * @see #getPremiumCategory
	 */
	public void setPremiumCategory(String value)
	{
		premiumCategory = value;
	}

	/**
	 * Returns the AddInCommVar presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddInCommVar presentation only field.
	 * @see #setAddInCommVar
	 */
	public String getAddInCommVar()
	{
		return addInCommVar;
	}
		
	/**
	 * Sets the AddInCommVar presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddInCommVar presentation only field.
	 * @see #getAddInCommVar
	 */
	public void setAddInCommVar(String value)
	{
		addInCommVar = value;
	}

	/**
	 * Returns the CoverageQualifier presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CoverageQualifier presentation only field.
	 * @see #setCoverageQualifier
	 */
	public String getCoverageQualifier()
	{
		return coverageQualifier;
	}
		
	/**
	 * Sets the CoverageQualifier presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CoverageQualifier presentation only field.
	 * @see #getCoverageQualifier
	 */
	public void setCoverageQualifier(String value)
	{
		coverageQualifier = value;
	}

	/**
	 * Returns the NumberOfLives presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NumberOfLives presentation only field.
	 * @see #setNumberOfLives
	 */
	public String getNumberOfLives()
	{
		return numberOfLives;
	}
		
	/**
	 * Sets the NumberOfLives presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NumberOfLives presentation only field.
	 * @see #getNumberOfLives
	 */
	public void setNumberOfLives(String value)
	{
		numberOfLives = value;
	}

	/**
	 * Returns the ContraPremiumInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ContraPremiumInd presentation only field.
	 * @see #setContraPremiumInd
	 */
	public String getContraPremiumInd()
	{
		return contraPremiumInd;
	}
		
	/**
	 * Sets the ContraPremiumInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ContraPremiumInd presentation only field.
	 * @see #getContraPremiumInd
	 */
	public void setContraPremiumInd(String value)
	{
		contraPremiumInd = value;
	}

	/**
	 * Returns the InsuredLastName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InsuredLastName presentation only field.
	 * @see #setInsuredLastName
	 */
	public String getInsuredLastName()
	{
		return insuredLastName;
	}
		
	/**
	 * Sets the InsuredLastName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InsuredLastName presentation only field.
	 * @see #getInsuredLastName
	 */
	public void setInsuredLastName(String value)
	{
		insuredLastName = value;
	}



	/**
	 * Selected rows for polHistPremiumModel table.
	 */
	private String polHistPremiumModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolHistPremiumModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolHistPremiumModelSelectedRows
	 */
	public String getPolHistPremiumModelSelectedRows()
	{
		return polHistPremiumModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void polHistPremiumModelClearSelectedRows(ActionEvent e)	
	{
		polHistPremiumModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolHistPremiumModel table. 
	 * @param value the new selected rows.
	 * @see #getPolHistPremiumModelSelectedRows
	 */
	public void setPolHistPremiumModelSelectedRows(String value)
	{
		polHistPremiumModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table polHistPremiumModel.
	 * @return the selected object from table polHistPremiumModel.
	 */
	protected PolHistPremiumModel getPolHistPremiumModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolHistPremiumModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolHistPremiumModel)polHistPremiumModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable polHistPremiumModelData;
    
    public HtmlDataTable getPolHistPremiumModelData()
    {
        return polHistPremiumModelData;
    }
    
    public void setPolHistPremiumModelData(HtmlDataTable polHistPremiumModelData)
    {
        this.polHistPremiumModelData = polHistPremiumModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void polHistPremiumModelDataClearSelectedPage()
    {
    	if (polHistPremiumModelData != null)
    	polHistPremiumModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller polHistPremiumModelDataScroller;
    
    public HtmlDataScroller getPolHistPremiumModelDataScroller()
    {
        return polHistPremiumModelDataScroller;
    }
    
    public void setPolHistPremiumModelDataScroller(HtmlDataScroller polHistPremiumModelDataScroller)
    {
        this.polHistPremiumModelDataScroller = polHistPremiumModelDataScroller;
    }
    
    /**
     *	Set the PolHistPremiumModelDataScroller to the last page.
     */
    public void setPolHistPremiumModelDataScrollerToLastPage()
    {
		int rows = polHistPremiumModelDataScroller.getRows();
		int pageCount = polHistPremiumModelDataScroller.getPageCount();
		polHistPremiumModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for polHistPremiumModel table.
	 */
	protected SortHelper polHistPremiumModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolHistPremiumModel table.
	 * @return the SortHelper object for the PolHistPremiumModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolHistPremiumModelSorter()
	{
		return polHistPremiumModelSorter;
	}
	
	/**
	 * Data model for polHistPremiumModel table.
	 */
	protected List polHistPremiumModelTableModel = null;

    /**
	 * Returns the data model for the polHistPremiumModel table.
	 * @return the data model for the polHistPremiumModel table.
	 */
	public List getPolHistPremiumModelTableModel()
	{	
		List valuesBO = getPolHistPremiumModel();

		// Build a new list so sorting doesn't affect business object.
		polHistPremiumModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			polHistPremiumModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		polHistPremiumModelSorter.sort(polHistPremiumModelTableModel);

		return polHistPremiumModelTableModel;
	}
	


	/**
	 * Selected rows for agthistModel table.
	 */
	private String agthistModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgthistModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgthistModelSelectedRows
	 */
	public String getAgthistModelSelectedRows()
	{
		return agthistModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agthistModelClearSelectedRows(ActionEvent e)	
	{
		agthistModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgthistModel table. 
	 * @param value the new selected rows.
	 * @see #getAgthistModelSelectedRows
	 */
	public void setAgthistModelSelectedRows(String value)
	{
		agthistModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agthistModel.
	 * @return the selected object from table agthistModel.
	 */
	protected AgthistModel getAgthistModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgthistModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgthistModel)agthistModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable agthistModelData;
    
    public HtmlDataTable getAgthistModelData()
    {
        return agthistModelData;
    }
    
    public void setAgthistModelData(HtmlDataTable agthistModelData)
    {
        this.agthistModelData = agthistModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agthistModelDataClearSelectedPage()
    {
    	if (agthistModelData != null)
    	agthistModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller agthistModelDataScroller;
    
    public HtmlDataScroller getAgthistModelDataScroller()
    {
        return agthistModelDataScroller;
    }
    
    public void setAgthistModelDataScroller(HtmlDataScroller agthistModelDataScroller)
    {
        this.agthistModelDataScroller = agthistModelDataScroller;
    }
    
    /**
     *	Set the AgthistModelDataScroller to the last page.
     */
    public void setAgthistModelDataScrollerToLastPage()
    {
		int rows = agthistModelDataScroller.getRows();
		int pageCount = agthistModelDataScroller.getPageCount();
		agthistModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for agthistModel table.
	 */
	protected SortHelper agthistModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgthistModel table.
	 * @return the SortHelper object for the AgthistModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgthistModelSorter()
	{
		return agthistModelSorter;
	}
	
	/**
	 * Data model for agthistModel table.
	 */
	protected List agthistModelTableModel = null;

    /**
	 * Returns the data model for the agthistModel table.
	 * @return the data model for the agthistModel table.
	 */
	public List getAgthistModelTableModel()
	{	
		List valuesBO = getAgthistModel();

		// Build a new list so sorting doesn't affect business object.
		agthistModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agthistModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agthistModelSorter.sort(agthistModelTableModel);

		return agthistModelTableModel;
	}
	

	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerHistorySearchOptions");
	}
	

	/**
	 * Build list of choices for coverageSeqCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCoverageSeqCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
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
	 * Build list of choices for events.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEventsOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TrxCode");
	}
	

	/**
	 * Build list of choices for booleanReversalCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBooleanReversalCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "REVERSALCODE");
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