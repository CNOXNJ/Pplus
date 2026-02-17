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



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerSummaryService;

/**
 * Basic backing bean for the ProducerSummary event.
 */
public class ProducerSummaryBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.maintenance.producersummary";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** Non-Business Object field for property producerName. */
	protected String producerName;

	/** Non-Business Object field for property taxID. */
	protected String taxID;

	/** Non-Business Object field for property currentYearEarnings. */
	protected Double currentYearEarnings;

	/** Non-Business Object field for property priorYearEarnings. */
	protected Double priorYearEarnings;

	/** Non-Business Object field for property primAccountBalance. */
	protected Double primAccountBalance;

	/** Non-Business Object field for property pendingAdjustments. */
	protected Double pendingAdjustments;

	/** Non-Business Object field for property pendingPayBalance. */
	protected Double pendingPayBalance;

	/** Non-Business Object field for property outstandingAdvanceBalance. */
	protected Double outstandingAdvanceBalance;

	/** Non-Business Object field for property deferredAccountBalance. */
	protected Double deferredAccountBalance;

	/** Non-Business Object field for property deficitAccount1Balance. */
	protected Double deficitAccount1Balance;

	/** Non-Business Object field for property deficitAccount2Balance. */
	protected Double deficitAccount2Balance;

	/** Non-Business Object field for property deductionsInd. */
	protected String deductionsInd;

	/** Non-Business Object field for property achievementsInd. */
	protected String achievementsInd;

	/** Non-Business Object field for property distProcessingUsageInd. */
	protected String distProcessingUsageInd;

	/** Non-Business Object field for property assignmentsInd. */
	protected String assignmentsInd;

	/** Non-Business Object field for property notesInd. */
	protected String notesInd;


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
	 * Gets the ProducerSummaryService business service.
	 * @return The service.
	 */
	public ProducerSummaryService getProducerSummaryService()
	{
		return (ProducerSummaryService)getService("producerSummaryService");
	}

	/**
	 * Returns the ProducerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerName presentation only field.
	 * @see #setProducerName
	 */
	public String getProducerName()
	{
		return producerName;
	}
		
	/**
	 * Sets the ProducerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerName presentation only field.
	 * @see #getProducerName
	 */
	public void setProducerName(String value)
	{
		producerName = value;
	}

	/**
	 * Returns the TaxID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TaxID presentation only field.
	 * @see #setTaxID
	 */
	public String getTaxID()
	{
		return taxID;
	}
		
	/**
	 * Sets the TaxID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TaxID presentation only field.
	 * @see #getTaxID
	 */
	public void setTaxID(String value)
	{
		taxID = value;
	}

	/**
	 * Returns the CurrentYearEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CurrentYearEarnings presentation only field.
	 * @see #setCurrentYearEarnings
	 */
	public Double getCurrentYearEarnings()
	{
		return currentYearEarnings;
	}
		
	/**
	 * Sets the CurrentYearEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CurrentYearEarnings presentation only field.
	 * @see #getCurrentYearEarnings
	 */
	public void setCurrentYearEarnings(Double value)
	{
		currentYearEarnings = value;
	}

	/**
	 * Returns the PriorYearEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PriorYearEarnings presentation only field.
	 * @see #setPriorYearEarnings
	 */
	public Double getPriorYearEarnings()
	{
		return priorYearEarnings;
	}
		
	/**
	 * Sets the PriorYearEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PriorYearEarnings presentation only field.
	 * @see #getPriorYearEarnings
	 */
	public void setPriorYearEarnings(Double value)
	{
		priorYearEarnings = value;
	}

	/**
	 * Returns the PrimAccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PrimAccountBalance presentation only field.
	 * @see #setPrimAccountBalance
	 */
	public Double getPrimAccountBalance()
	{
		return primAccountBalance;
	}
		
	/**
	 * Sets the PrimAccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PrimAccountBalance presentation only field.
	 * @see #getPrimAccountBalance
	 */
	public void setPrimAccountBalance(Double value)
	{
		primAccountBalance = value;
	}

	/**
	 * Returns the PendingAdjustments presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PendingAdjustments presentation only field.
	 * @see #setPendingAdjustments
	 */
	public Double getPendingAdjustments()
	{
		return pendingAdjustments;
	}
		
	/**
	 * Sets the PendingAdjustments presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PendingAdjustments presentation only field.
	 * @see #getPendingAdjustments
	 */
	public void setPendingAdjustments(Double value)
	{
		pendingAdjustments = value;
	}

	/**
	 * Returns the PendingPayBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PendingPayBalance presentation only field.
	 * @see #setPendingPayBalance
	 */
	public Double getPendingPayBalance()
	{
		return pendingPayBalance;
	}
		
	/**
	 * Sets the PendingPayBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PendingPayBalance presentation only field.
	 * @see #getPendingPayBalance
	 */
	public void setPendingPayBalance(Double value)
	{
		pendingPayBalance = value;
	}

	/**
	 * Returns the OutstandingAdvanceBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OutstandingAdvanceBalance presentation only field.
	 * @see #setOutstandingAdvanceBalance
	 */
	public Double getOutstandingAdvanceBalance()
	{
		return outstandingAdvanceBalance;
	}
		
	/**
	 * Sets the OutstandingAdvanceBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OutstandingAdvanceBalance presentation only field.
	 * @see #getOutstandingAdvanceBalance
	 */
	public void setOutstandingAdvanceBalance(Double value)
	{
		outstandingAdvanceBalance = value;
	}

	/**
	 * Returns the DeferredAccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeferredAccountBalance presentation only field.
	 * @see #setDeferredAccountBalance
	 */
	public Double getDeferredAccountBalance()
	{
		return deferredAccountBalance;
	}
		
	/**
	 * Sets the DeferredAccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeferredAccountBalance presentation only field.
	 * @see #getDeferredAccountBalance
	 */
	public void setDeferredAccountBalance(Double value)
	{
		deferredAccountBalance = value;
	}

	/**
	 * Returns the DeficitAccount1Balance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeficitAccount1Balance presentation only field.
	 * @see #setDeficitAccount1Balance
	 */
	public Double getDeficitAccount1Balance()
	{
		return deficitAccount1Balance;
	}
		
	/**
	 * Sets the DeficitAccount1Balance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeficitAccount1Balance presentation only field.
	 * @see #getDeficitAccount1Balance
	 */
	public void setDeficitAccount1Balance(Double value)
	{
		deficitAccount1Balance = value;
	}

	/**
	 * Returns the DeficitAccount2Balance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeficitAccount2Balance presentation only field.
	 * @see #setDeficitAccount2Balance
	 */
	public Double getDeficitAccount2Balance()
	{
		return deficitAccount2Balance;
	}
		
	/**
	 * Sets the DeficitAccount2Balance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeficitAccount2Balance presentation only field.
	 * @see #getDeficitAccount2Balance
	 */
	public void setDeficitAccount2Balance(Double value)
	{
		deficitAccount2Balance = value;
	}

	/**
	 * Returns the DeductionsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeductionsInd presentation only field.
	 * @see #setDeductionsInd
	 */
	public String getDeductionsInd()
	{
		return deductionsInd;
	}
		
	/**
	 * Sets the DeductionsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeductionsInd presentation only field.
	 * @see #getDeductionsInd
	 */
	public void setDeductionsInd(String value)
	{
		deductionsInd = value;
	}

	/**
	 * Returns the AchievementsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AchievementsInd presentation only field.
	 * @see #setAchievementsInd
	 */
	public String getAchievementsInd()
	{
		return achievementsInd;
	}
		
	/**
	 * Sets the AchievementsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AchievementsInd presentation only field.
	 * @see #getAchievementsInd
	 */
	public void setAchievementsInd(String value)
	{
		achievementsInd = value;
	}

	/**
	 * Returns the DistProcessingUsageInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DistProcessingUsageInd presentation only field.
	 * @see #setDistProcessingUsageInd
	 */
	public String getDistProcessingUsageInd()
	{
		return distProcessingUsageInd;
	}
		
	/**
	 * Sets the DistProcessingUsageInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DistProcessingUsageInd presentation only field.
	 * @see #getDistProcessingUsageInd
	 */
	public void setDistProcessingUsageInd(String value)
	{
		distProcessingUsageInd = value;
	}

	/**
	 * Returns the AssignmentsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AssignmentsInd presentation only field.
	 * @see #setAssignmentsInd
	 */
	public String getAssignmentsInd()
	{
		return assignmentsInd;
	}
		
	/**
	 * Sets the AssignmentsInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AssignmentsInd presentation only field.
	 * @see #getAssignmentsInd
	 */
	public void setAssignmentsInd(String value)
	{
		assignmentsInd = value;
	}

	/**
	 * Returns the NotesInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NotesInd presentation only field.
	 * @see #setNotesInd
	 */
	public String getNotesInd()
	{
		return notesInd;
	}
		
	/**
	 * Sets the NotesInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NotesInd presentation only field.
	 * @see #getNotesInd
	 */
	public void setNotesInd(String value)
	{
		notesInd = value;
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