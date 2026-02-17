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
import com.csc.fsg.life.pplus.policy.bo.PolicyAdvancesInq;
import com.csc.fsg.life.pplus.policy.bo.PolicyAdvancesInqAdvanceArea;



// business services
import com.csc.fsg.life.pplus.arch.service.FinancialAdvancesService;

/**
 * Basic backing bean for the FinancialAdvances event.
 */
public class FinancialAdvancesBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.financial.advances";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** PolicyAdvancesInq Business Object. */
	protected PolicyAdvancesInq policyAdvancesInq;
	
	/** Non-Business Object field for property searchOption. */
	protected String searchOption;

	/** Non-Business Object field for property searchType. */
	protected String searchType;

	/** Non-Business Object field for property dateSearchType. */
	protected String dateSearchType;

	/** Non-Business Object field for property startDate. */
	protected Date startDate;

	/** Non-Business Object field for property accountName. */
	protected String accountName;

	/** Non-Business Object field for property endDate. */
	protected Date endDate;

	/** Non-Business Object field for property account. */
	protected String account;

	/** Non-Business Object field for property covSeq. */
	protected String covSeq;

	/** Non-Business Object field for property advanceEffDate. */
	protected Date advanceEffDate;

	/** Non-Business Object field for property prodGp. */
	protected String prodGp;

	/** Non-Business Object field for property advToDate. */
	protected Date advToDate;

	/** Non-Business Object field for property producerRole. */
	protected String producerRole;

	/** Non-Business Object field for property origAdvAmount. */
	protected Double origAdvAmount;

	/** Non-Business Object field for property writingProducer. */
	protected String writingProducer;

	/** Non-Business Object field for property advBalance. */
	protected Double advBalance;

	/** Non-Business Object field for property writingProdName. */
	protected String writingProdName;

	/** Non-Business Object field for property advProducer. */
	protected String advProducer;

	/** Non-Business Object field for property advLevel. */
	protected Long advLevel;

	/** Non-Business Object field for property advProdName. */
	protected String advProdName;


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
		
		policyAdvancesInq = (PolicyAdvancesInq)initObject(policyAdvancesInq, PolicyAdvancesInq.class);

		
		// Presentation only default values
		searchType = SelectHelper.getDefaultValue(getUserContext(), "AdvancesSearchOpt");
		dateSearchType = SelectHelper.getDefaultValue(getUserContext(), "RecoupEffectiveDate");
		setInitialized(true);	
	}

	/**
	 * Gets the FinancialAdvancesService business service.
	 * @return The service.
	 */
	public FinancialAdvancesService getFinancialAdvancesService()
	{
		return (FinancialAdvancesService)getService("financialAdvancesService");
	}

	/**
	 * Returns the PolicyAdvancesInq business object.
	 * @return the PolicyAdvancesInq business object.
	 * @see #setPolicyAdvancesInq
	 */
	public PolicyAdvancesInq getPolicyAdvancesInq()
	{
		return policyAdvancesInq;
	}
	
	/**
	 * Sets the PolicyAdvancesInq business object.
	 * @param policyAdvancesInq the new value for the PolicyAdvancesInq business object.
	 * @see #getPolicyAdvancesInq
	 */
	public void setPolicyAdvancesInq(PolicyAdvancesInq policyAdvancesInq)
	{
		this.policyAdvancesInq = policyAdvancesInq;
	}

	/**
	 * Returns the SearchOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchOption presentation only field.
	 * @see #setSearchOption
	 */
	public String getSearchOption()
	{
		return searchOption;
	}
		
	/**
	 * Sets the SearchOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchOption presentation only field.
	 * @see #getSearchOption
	 */
	public void setSearchOption(String value)
	{
		searchOption = value;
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
	 * Returns the AccountName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountName presentation only field.
	 * @see #setAccountName
	 */
	public String getAccountName()
	{
		return accountName;
	}
		
	/**
	 * Sets the AccountName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountName presentation only field.
	 * @see #getAccountName
	 */
	public void setAccountName(String value)
	{
		accountName = value;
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
	 * Returns the CovSeq presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CovSeq presentation only field.
	 * @see #setCovSeq
	 */
	public String getCovSeq()
	{
		return covSeq;
	}
		
	/**
	 * Sets the CovSeq presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CovSeq presentation only field.
	 * @see #getCovSeq
	 */
	public void setCovSeq(String value)
	{
		covSeq = value;
	}

	/**
	 * Returns the AdvanceEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvanceEffDate presentation only field.
	 * @see #setAdvanceEffDate
	 */
	public Date getAdvanceEffDate()
	{
		return advanceEffDate;
	}
		
	/**
	 * Sets the AdvanceEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvanceEffDate presentation only field.
	 * @see #getAdvanceEffDate
	 */
	public void setAdvanceEffDate(Date value)
	{
		advanceEffDate = value;
	}

	/**
	 * Returns the ProdGp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdGp presentation only field.
	 * @see #setProdGp
	 */
	public String getProdGp()
	{
		return prodGp;
	}
		
	/**
	 * Sets the ProdGp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdGp presentation only field.
	 * @see #getProdGp
	 */
	public void setProdGp(String value)
	{
		prodGp = value;
	}

	/**
	 * Returns the AdvToDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvToDate presentation only field.
	 * @see #setAdvToDate
	 */
	public Date getAdvToDate()
	{
		return advToDate;
	}
		
	/**
	 * Sets the AdvToDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvToDate presentation only field.
	 * @see #getAdvToDate
	 */
	public void setAdvToDate(Date value)
	{
		advToDate = value;
	}

	/**
	 * Returns the ProducerRole presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerRole presentation only field.
	 * @see #setProducerRole
	 */
	public String getProducerRole()
	{
		return producerRole;
	}
		
	/**
	 * Sets the ProducerRole presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerRole presentation only field.
	 * @see #getProducerRole
	 */
	public void setProducerRole(String value)
	{
		producerRole = value;
	}

	/**
	 * Returns the OrigAdvAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OrigAdvAmount presentation only field.
	 * @see #setOrigAdvAmount
	 */
	public Double getOrigAdvAmount()
	{
		return origAdvAmount;
	}
		
	/**
	 * Sets the OrigAdvAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OrigAdvAmount presentation only field.
	 * @see #getOrigAdvAmount
	 */
	public void setOrigAdvAmount(Double value)
	{
		origAdvAmount = value;
	}

	/**
	 * Returns the WritingProducer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WritingProducer presentation only field.
	 * @see #setWritingProducer
	 */
	public String getWritingProducer()
	{
		return writingProducer;
	}
		
	/**
	 * Sets the WritingProducer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WritingProducer presentation only field.
	 * @see #getWritingProducer
	 */
	public void setWritingProducer(String value)
	{
		writingProducer = value;
	}

	/**
	 * Returns the AdvBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvBalance presentation only field.
	 * @see #setAdvBalance
	 */
	public Double getAdvBalance()
	{
		return advBalance;
	}
		
	/**
	 * Sets the AdvBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvBalance presentation only field.
	 * @see #getAdvBalance
	 */
	public void setAdvBalance(Double value)
	{
		advBalance = value;
	}

	/**
	 * Returns the WritingProdName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WritingProdName presentation only field.
	 * @see #setWritingProdName
	 */
	public String getWritingProdName()
	{
		return writingProdName;
	}
		
	/**
	 * Sets the WritingProdName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WritingProdName presentation only field.
	 * @see #getWritingProdName
	 */
	public void setWritingProdName(String value)
	{
		writingProdName = value;
	}

	/**
	 * Returns the AdvProducer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvProducer presentation only field.
	 * @see #setAdvProducer
	 */
	public String getAdvProducer()
	{
		return advProducer;
	}
		
	/**
	 * Sets the AdvProducer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvProducer presentation only field.
	 * @see #getAdvProducer
	 */
	public void setAdvProducer(String value)
	{
		advProducer = value;
	}

	/**
	 * Returns the AdvLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvLevel presentation only field.
	 * @see #setAdvLevel
	 */
	public Long getAdvLevel()
	{
		return advLevel;
	}
		
	/**
	 * Sets the AdvLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvLevel presentation only field.
	 * @see #getAdvLevel
	 */
	public void setAdvLevel(Long value)
	{
		advLevel = value;
	}

	/**
	 * Returns the AdvProdName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvProdName presentation only field.
	 * @see #setAdvProdName
	 */
	public String getAdvProdName()
	{
		return advProdName;
	}
		
	/**
	 * Sets the AdvProdName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvProdName presentation only field.
	 * @see #getAdvProdName
	 */
	public void setAdvProdName(String value)
	{
		advProdName = value;
	}



	/**
	 * Selected rows for policyAdvancesInqAdvanceArea table.
	 */
	private String policyAdvancesInqAdvanceAreaSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolicyAdvancesInqAdvanceArea table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolicyAdvancesInqAdvanceAreaSelectedRows
	 */
	public String getPolicyAdvancesInqAdvanceAreaSelectedRows()
	{
		return policyAdvancesInqAdvanceAreaSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void policyAdvancesInqAdvanceAreaClearSelectedRows(ActionEvent e)	
	{
		policyAdvancesInqAdvanceAreaSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolicyAdvancesInqAdvanceArea table. 
	 * @param value the new selected rows.
	 * @see #getPolicyAdvancesInqAdvanceAreaSelectedRows
	 */
	public void setPolicyAdvancesInqAdvanceAreaSelectedRows(String value)
	{
		policyAdvancesInqAdvanceAreaSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table policyAdvancesInqAdvanceArea.
	 * @return the selected object from table policyAdvancesInqAdvanceArea.
	 */
	protected PolicyAdvancesInqAdvanceArea getPolicyAdvancesInqAdvanceAreaSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolicyAdvancesInqAdvanceAreaSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolicyAdvancesInqAdvanceArea)policyAdvancesInqAdvanceAreaTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for policyAdvancesInqAdvanceArea table.
	 */
	protected SortHelper policyAdvancesInqAdvanceAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolicyAdvancesInqAdvanceArea table.
	 * @return the SortHelper object for the PolicyAdvancesInqAdvanceArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolicyAdvancesInqAdvanceAreaSorter()
	{
		return policyAdvancesInqAdvanceAreaSorter;
	}
	
	/**
	 * Data model for policyAdvancesInqAdvanceArea table.
	 */
	protected List policyAdvancesInqAdvanceAreaTableModel = null;

    /**
	 * Returns the data model for the policyAdvancesInqAdvanceArea table.
	 * @return the data model for the policyAdvancesInqAdvanceArea table.
	 */
	public List getPolicyAdvancesInqAdvanceAreaTableModel()
	{	
		List valuesBO = getPolicyAdvancesInq().getPolicyAdvancesInqAdvanceArea();

		// Build a new list so sorting doesn't affect business object.
		policyAdvancesInqAdvanceAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			policyAdvancesInqAdvanceAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		policyAdvancesInqAdvanceAreaSorter.sort(policyAdvancesInqAdvanceAreaTableModel);

		return policyAdvancesInqAdvanceAreaTableModel;
	}
	

	/**
	 * Build list of choices for searchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AdvancesSearchOpt");
	}
	

	/**
	 * Build list of choices for dateSearchType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDateSearchTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RecoupEffectiveDate");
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