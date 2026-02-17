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
import com.csc.fsg.life.pplus.arch.bo.Earnings;
import com.csc.fsg.life.pplus.producer.bo.EarningsIndex;
import com.csc.fsg.life.pplus.producer.bo.MiscellaneousEarnings;
import com.csc.fsg.life.pplus.producer.bo.EarningsIndexEarns;
import com.csc.fsg.life.pplus.producer.bo.MiscellaneousEarningsAccumEarnOcc;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerEarningsService;

/**
 * Basic backing bean for the ProducerEarnings event.
 */
public class ProducerEarningsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.performance.earnings";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** MiscellaneousEarningsAccumEarnOcc Business Object. */
	protected MiscellaneousEarningsAccumEarnOcc miscellaneousEarningsAccumEarnOcc;
	
	/** List supporting table for object Earnings. */
	protected List earnings = new ArrayList();

	/** List supporting table for object EarningsIndexEarns. */
	protected List earningsIndexEarns = new ArrayList();

	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property agentId. */
	protected String agentId;

	/** Non-Business Object field for property companyCode. */
	protected String companyCode;

	/** Non-Business Object field for property earningPeriod. */
	protected String earningPeriod;

	/** Non-Business Object field for property priorYearEndDate. */
	protected String priorYearEndDate;

	/** Non-Business Object field for property earningIndexPeriodInd. */
	protected String earningIndexPeriodInd;

	/** Non-Business Object field for property earningIndexPriorYearEndDate. */
	protected String earningIndexPriorYearEndDate;

	/** Non-Business Object field for property earningsEndDate. */
	protected Date earningsEndDate;

	/** Non-Business Object field for property earningsIndexEndDate. */
	protected Date earningsIndexEndDate;

	/** Non-Business Object field for property businessCodeInd. */
	protected String businessCodeInd;

	/** Non-Business Object field for property businessCode. */
	protected String businessCode;

	/** Non-Business Object field for property taxableIncome. */
	protected Double taxableIncome;

	/** Non-Business Object field for property earningIndexBusinessCodeInd. */
	protected String earningIndexBusinessCodeInd;

	/** Non-Business Object field for property earningIndexBusinessCode. */
	protected String earningIndexBusinessCode;

	/** Non-Business Object field for property writingFirstYearTotal. */
	protected Double writingFirstYearTotal;

	/** Non-Business Object field for property writingRenewalsTotal. */
	protected Double writingRenewalsTotal;

	/** Non-Business Object field for property overWritingFirstYearTotal. */
	protected Double overWritingFirstYearTotal;

	/** Non-Business Object field for property overWritingRenewalsTotal. */
	protected Double overWritingRenewalsTotal;

	/** Non-Business Object field for property totalEarnings. */
	protected Double totalEarnings;

	/** Non-Business Object field for property segmentId. */
	protected String segmentId;

	/** Non-Business Object field for property miscellaneousPriorYearEndDate. */
	protected String miscellaneousPriorYearEndDate;

	/** Non-Business Object field for property nonCommissionEarnings. */
	protected Double nonCommissionEarnings;

	/** Non-Business Object field for property salaryEarnings. */
	protected Double salaryEarnings;

	/** Non-Business Object field for property expenseReimbursements. */
	protected Double expenseReimbursements;

	/** Non-Business Object field for property advanceInterestCharges. */
	protected Double advanceInterestCharges;

	/** Non-Business Object field for property secondary1InterestCharges. */
	protected Double secondary1InterestCharges;

	/** Non-Business Object field for property secondary2InterestCharges. */
	protected Double secondary2InterestCharges;

	/** Non-Business Object field for property interestEarnings. */
	protected Double interestEarnings;

	/** Non-Business Object field for property unrecognizedInterest. */
	protected Double unrecognizedInterest;

	/** Non-Business Object field for property miscNonTaxableEarnings. */
	protected Double miscNonTaxableEarnings;

	/** Non-Business Object field for property taxablePayeePaidEarnings. */
	protected Double taxablePayeePaidEarnings;

	/** Non-Business Object field for property nontaxablePayeePaidEarnings. */
	protected Double nontaxablePayeePaidEarnings;

	/** Non-Business Object field for property totalMiscDeductions. */
	protected Double totalMiscDeductions;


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
		
		miscellaneousEarningsAccumEarnOcc = (MiscellaneousEarningsAccumEarnOcc)initObject(miscellaneousEarningsAccumEarnOcc, MiscellaneousEarningsAccumEarnOcc.class);

		
		// Presentation only default values
		earningPeriod = SelectHelper.getDefaultValue(getUserContext(), "Earning_Period");
		priorYearEndDate = SelectHelper.getDefaultValue(getUserContext(), "PriorYearEndDate");
		earningIndexPeriodInd = SelectHelper.getDefaultValue(getUserContext(), "Earning_Period");
		earningIndexPriorYearEndDate = SelectHelper.getDefaultValue(getUserContext(), "PriorYearEndDate");
		businessCodeInd = SelectHelper.getDefaultValue(getUserContext(), "EarningsBusinessCode");
		businessCode = SelectHelper.getDefaultValue(getUserContext(), "BusinessCode");
		earningIndexBusinessCodeInd = SelectHelper.getDefaultValue(getUserContext(), "EarningsBusinessCode");
		earningIndexBusinessCode = SelectHelper.getDefaultValue(getUserContext(), "BusinessCode");
		segmentId = SelectHelper.getDefaultValue(getUserContext(), "AccumulatorSegmentId");
		miscellaneousPriorYearEndDate = SelectHelper.getDefaultValue(getUserContext(), "PriorYearEndDate");
		setInitialized(true);	
	}

	/**
	 * Gets the ProducerEarningsService business service.
	 * @return The service.
	 */
	public ProducerEarningsService getProducerEarningsService()
	{
		return (ProducerEarningsService)getService("producerEarningsService");
	}

	/**
	 * Returns the MiscellaneousEarningsAccumEarnOcc business object.
	 * @return the MiscellaneousEarningsAccumEarnOcc business object.
	 * @see #setMiscellaneousEarningsAccumEarnOcc
	 */
	public MiscellaneousEarningsAccumEarnOcc getMiscellaneousEarningsAccumEarnOcc()
	{
		return miscellaneousEarningsAccumEarnOcc;
	}
	
	/**
	 * Sets the MiscellaneousEarningsAccumEarnOcc business object.
	 * @param miscellaneousEarningsAccumEarnOcc the new value for the MiscellaneousEarningsAccumEarnOcc business object.
	 * @see #getMiscellaneousEarningsAccumEarnOcc
	 */
	public void setMiscellaneousEarningsAccumEarnOcc(MiscellaneousEarningsAccumEarnOcc miscellaneousEarningsAccumEarnOcc)
	{
		this.miscellaneousEarningsAccumEarnOcc = miscellaneousEarningsAccumEarnOcc;
	}

	/**
	 * Returns the list of Earnings objects. 
	 * @return the list of Earnings objects. 
	 */
	public List getEarnings()
	{
		return earnings;
	}

	/**
	 * Returns the list of EarningsIndexEarns objects. 
	 * @return the list of EarningsIndexEarns objects. 
	 */
	public List getEarningsIndexEarns()
	{
		return earningsIndexEarns;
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
	 * Returns the CompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompanyCode presentation only field.
	 * @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return companyCode;
	}
		
	/**
	 * Sets the CompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompanyCode presentation only field.
	 * @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		companyCode = value;
	}

	/**
	 * Returns the EarningPeriod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EarningPeriod presentation only field.
	 * @see #setEarningPeriod
	 */
	public String getEarningPeriod()
	{
		return earningPeriod;
	}
		
	/**
	 * Sets the EarningPeriod presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EarningPeriod presentation only field.
	 * @see #getEarningPeriod
	 */
	public void setEarningPeriod(String value)
	{
		earningPeriod = value;
	}

	/**
	 * Returns the PriorYearEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PriorYearEndDate presentation only field.
	 * @see #setPriorYearEndDate
	 */
	public String getPriorYearEndDate()
	{
		return priorYearEndDate;
	}
		
	/**
	 * Sets the PriorYearEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PriorYearEndDate presentation only field.
	 * @see #getPriorYearEndDate
	 */
	public void setPriorYearEndDate(String value)
	{
		priorYearEndDate = value;
	}

	/**
	 * Returns the EarningIndexPeriodInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EarningIndexPeriodInd presentation only field.
	 * @see #setEarningIndexPeriodInd
	 */
	public String getEarningIndexPeriodInd()
	{
		return earningIndexPeriodInd;
	}
		
	/**
	 * Sets the EarningIndexPeriodInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EarningIndexPeriodInd presentation only field.
	 * @see #getEarningIndexPeriodInd
	 */
	public void setEarningIndexPeriodInd(String value)
	{
		earningIndexPeriodInd = value;
	}

	/**
	 * Returns the EarningIndexPriorYearEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EarningIndexPriorYearEndDate presentation only field.
	 * @see #setEarningIndexPriorYearEndDate
	 */
	public String getEarningIndexPriorYearEndDate()
	{
		return earningIndexPriorYearEndDate;
	}
		
	/**
	 * Sets the EarningIndexPriorYearEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EarningIndexPriorYearEndDate presentation only field.
	 * @see #getEarningIndexPriorYearEndDate
	 */
	public void setEarningIndexPriorYearEndDate(String value)
	{
		earningIndexPriorYearEndDate = value;
	}

	/**
	 * Returns the EarningsEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EarningsEndDate presentation only field.
	 * @see #setEarningsEndDate
	 */
	public Date getEarningsEndDate()
	{
		return earningsEndDate;
	}
		
	/**
	 * Sets the EarningsEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EarningsEndDate presentation only field.
	 * @see #getEarningsEndDate
	 */
	public void setEarningsEndDate(Date value)
	{
		earningsEndDate = value;
	}

	/**
	 * Returns the EarningsIndexEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EarningsIndexEndDate presentation only field.
	 * @see #setEarningsIndexEndDate
	 */
	public Date getEarningsIndexEndDate()
	{
		return earningsIndexEndDate;
	}
		
	/**
	 * Sets the EarningsIndexEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EarningsIndexEndDate presentation only field.
	 * @see #getEarningsIndexEndDate
	 */
	public void setEarningsIndexEndDate(Date value)
	{
		earningsIndexEndDate = value;
	}

	/**
	 * Returns the BusinessCodeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BusinessCodeInd presentation only field.
	 * @see #setBusinessCodeInd
	 */
	public String getBusinessCodeInd()
	{
		return businessCodeInd;
	}
		
	/**
	 * Sets the BusinessCodeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BusinessCodeInd presentation only field.
	 * @see #getBusinessCodeInd
	 */
	public void setBusinessCodeInd(String value)
	{
		businessCodeInd = value;
	}

	/**
	 * Returns the BusinessCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BusinessCode presentation only field.
	 * @see #setBusinessCode
	 */
	public String getBusinessCode()
	{
		return businessCode;
	}
		
	/**
	 * Sets the BusinessCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BusinessCode presentation only field.
	 * @see #getBusinessCode
	 */
	public void setBusinessCode(String value)
	{
		businessCode = value;
	}

	/**
	 * Returns the TaxableIncome presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TaxableIncome presentation only field.
	 * @see #setTaxableIncome
	 */
	public Double getTaxableIncome()
	{
		return taxableIncome;
	}
		
	/**
	 * Sets the TaxableIncome presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TaxableIncome presentation only field.
	 * @see #getTaxableIncome
	 */
	public void setTaxableIncome(Double value)
	{
		taxableIncome = value;
	}

	/**
	 * Returns the EarningIndexBusinessCodeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EarningIndexBusinessCodeInd presentation only field.
	 * @see #setEarningIndexBusinessCodeInd
	 */
	public String getEarningIndexBusinessCodeInd()
	{
		return earningIndexBusinessCodeInd;
	}
		
	/**
	 * Sets the EarningIndexBusinessCodeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EarningIndexBusinessCodeInd presentation only field.
	 * @see #getEarningIndexBusinessCodeInd
	 */
	public void setEarningIndexBusinessCodeInd(String value)
	{
		earningIndexBusinessCodeInd = value;
	}

	/**
	 * Returns the EarningIndexBusinessCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EarningIndexBusinessCode presentation only field.
	 * @see #setEarningIndexBusinessCode
	 */
	public String getEarningIndexBusinessCode()
	{
		return earningIndexBusinessCode;
	}
		
	/**
	 * Sets the EarningIndexBusinessCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EarningIndexBusinessCode presentation only field.
	 * @see #getEarningIndexBusinessCode
	 */
	public void setEarningIndexBusinessCode(String value)
	{
		earningIndexBusinessCode = value;
	}

	/**
	 * Returns the WritingFirstYearTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WritingFirstYearTotal presentation only field.
	 * @see #setWritingFirstYearTotal
	 */
	public Double getWritingFirstYearTotal()
	{
		return writingFirstYearTotal;
	}
		
	/**
	 * Sets the WritingFirstYearTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WritingFirstYearTotal presentation only field.
	 * @see #getWritingFirstYearTotal
	 */
	public void setWritingFirstYearTotal(Double value)
	{
		writingFirstYearTotal = value;
	}

	/**
	 * Returns the WritingRenewalsTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WritingRenewalsTotal presentation only field.
	 * @see #setWritingRenewalsTotal
	 */
	public Double getWritingRenewalsTotal()
	{
		return writingRenewalsTotal;
	}
		
	/**
	 * Sets the WritingRenewalsTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WritingRenewalsTotal presentation only field.
	 * @see #getWritingRenewalsTotal
	 */
	public void setWritingRenewalsTotal(Double value)
	{
		writingRenewalsTotal = value;
	}

	/**
	 * Returns the OverWritingFirstYearTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OverWritingFirstYearTotal presentation only field.
	 * @see #setOverWritingFirstYearTotal
	 */
	public Double getOverWritingFirstYearTotal()
	{
		return overWritingFirstYearTotal;
	}
		
	/**
	 * Sets the OverWritingFirstYearTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OverWritingFirstYearTotal presentation only field.
	 * @see #getOverWritingFirstYearTotal
	 */
	public void setOverWritingFirstYearTotal(Double value)
	{
		overWritingFirstYearTotal = value;
	}

	/**
	 * Returns the OverWritingRenewalsTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OverWritingRenewalsTotal presentation only field.
	 * @see #setOverWritingRenewalsTotal
	 */
	public Double getOverWritingRenewalsTotal()
	{
		return overWritingRenewalsTotal;
	}
		
	/**
	 * Sets the OverWritingRenewalsTotal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OverWritingRenewalsTotal presentation only field.
	 * @see #getOverWritingRenewalsTotal
	 */
	public void setOverWritingRenewalsTotal(Double value)
	{
		overWritingRenewalsTotal = value;
	}

	/**
	 * Returns the TotalEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalEarnings presentation only field.
	 * @see #setTotalEarnings
	 */
	public Double getTotalEarnings()
	{
		return totalEarnings;
	}
		
	/**
	 * Sets the TotalEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalEarnings presentation only field.
	 * @see #getTotalEarnings
	 */
	public void setTotalEarnings(Double value)
	{
		totalEarnings = value;
	}

	/**
	 * Returns the SegmentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SegmentId presentation only field.
	 * @see #setSegmentId
	 */
	public String getSegmentId()
	{
		return segmentId;
	}
		
	/**
	 * Sets the SegmentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SegmentId presentation only field.
	 * @see #getSegmentId
	 */
	public void setSegmentId(String value)
	{
		segmentId = value;
	}

	/**
	 * Returns the MiscellaneousPriorYearEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MiscellaneousPriorYearEndDate presentation only field.
	 * @see #setMiscellaneousPriorYearEndDate
	 */
	public String getMiscellaneousPriorYearEndDate()
	{
		return miscellaneousPriorYearEndDate;
	}
		
	/**
	 * Sets the MiscellaneousPriorYearEndDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MiscellaneousPriorYearEndDate presentation only field.
	 * @see #getMiscellaneousPriorYearEndDate
	 */
	public void setMiscellaneousPriorYearEndDate(String value)
	{
		miscellaneousPriorYearEndDate = value;
	}

	/**
	 * Returns the NonCommissionEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NonCommissionEarnings presentation only field.
	 * @see #setNonCommissionEarnings
	 */
	public Double getNonCommissionEarnings()
	{
		return nonCommissionEarnings;
	}
		
	/**
	 * Sets the NonCommissionEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NonCommissionEarnings presentation only field.
	 * @see #getNonCommissionEarnings
	 */
	public void setNonCommissionEarnings(Double value)
	{
		nonCommissionEarnings = value;
	}

	/**
	 * Returns the SalaryEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SalaryEarnings presentation only field.
	 * @see #setSalaryEarnings
	 */
	public Double getSalaryEarnings()
	{
		return salaryEarnings;
	}
		
	/**
	 * Sets the SalaryEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SalaryEarnings presentation only field.
	 * @see #getSalaryEarnings
	 */
	public void setSalaryEarnings(Double value)
	{
		salaryEarnings = value;
	}

	/**
	 * Returns the ExpenseReimbursements presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExpenseReimbursements presentation only field.
	 * @see #setExpenseReimbursements
	 */
	public Double getExpenseReimbursements()
	{
		return expenseReimbursements;
	}
		
	/**
	 * Sets the ExpenseReimbursements presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExpenseReimbursements presentation only field.
	 * @see #getExpenseReimbursements
	 */
	public void setExpenseReimbursements(Double value)
	{
		expenseReimbursements = value;
	}

	/**
	 * Returns the AdvanceInterestCharges presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvanceInterestCharges presentation only field.
	 * @see #setAdvanceInterestCharges
	 */
	public Double getAdvanceInterestCharges()
	{
		return advanceInterestCharges;
	}
		
	/**
	 * Sets the AdvanceInterestCharges presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvanceInterestCharges presentation only field.
	 * @see #getAdvanceInterestCharges
	 */
	public void setAdvanceInterestCharges(Double value)
	{
		advanceInterestCharges = value;
	}

	/**
	 * Returns the Secondary1InterestCharges presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Secondary1InterestCharges presentation only field.
	 * @see #setSecondary1InterestCharges
	 */
	public Double getSecondary1InterestCharges()
	{
		return secondary1InterestCharges;
	}
		
	/**
	 * Sets the Secondary1InterestCharges presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Secondary1InterestCharges presentation only field.
	 * @see #getSecondary1InterestCharges
	 */
	public void setSecondary1InterestCharges(Double value)
	{
		secondary1InterestCharges = value;
	}

	/**
	 * Returns the Secondary2InterestCharges presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Secondary2InterestCharges presentation only field.
	 * @see #setSecondary2InterestCharges
	 */
	public Double getSecondary2InterestCharges()
	{
		return secondary2InterestCharges;
	}
		
	/**
	 * Sets the Secondary2InterestCharges presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Secondary2InterestCharges presentation only field.
	 * @see #getSecondary2InterestCharges
	 */
	public void setSecondary2InterestCharges(Double value)
	{
		secondary2InterestCharges = value;
	}

	/**
	 * Returns the InterestEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InterestEarnings presentation only field.
	 * @see #setInterestEarnings
	 */
	public Double getInterestEarnings()
	{
		return interestEarnings;
	}
		
	/**
	 * Sets the InterestEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InterestEarnings presentation only field.
	 * @see #getInterestEarnings
	 */
	public void setInterestEarnings(Double value)
	{
		interestEarnings = value;
	}

	/**
	 * Returns the UnrecognizedInterest presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the UnrecognizedInterest presentation only field.
	 * @see #setUnrecognizedInterest
	 */
	public Double getUnrecognizedInterest()
	{
		return unrecognizedInterest;
	}
		
	/**
	 * Sets the UnrecognizedInterest presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the UnrecognizedInterest presentation only field.
	 * @see #getUnrecognizedInterest
	 */
	public void setUnrecognizedInterest(Double value)
	{
		unrecognizedInterest = value;
	}

	/**
	 * Returns the MiscNonTaxableEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MiscNonTaxableEarnings presentation only field.
	 * @see #setMiscNonTaxableEarnings
	 */
	public Double getMiscNonTaxableEarnings()
	{
		return miscNonTaxableEarnings;
	}
		
	/**
	 * Sets the MiscNonTaxableEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MiscNonTaxableEarnings presentation only field.
	 * @see #getMiscNonTaxableEarnings
	 */
	public void setMiscNonTaxableEarnings(Double value)
	{
		miscNonTaxableEarnings = value;
	}

	/**
	 * Returns the TaxablePayeePaidEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TaxablePayeePaidEarnings presentation only field.
	 * @see #setTaxablePayeePaidEarnings
	 */
	public Double getTaxablePayeePaidEarnings()
	{
		return taxablePayeePaidEarnings;
	}
		
	/**
	 * Sets the TaxablePayeePaidEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TaxablePayeePaidEarnings presentation only field.
	 * @see #getTaxablePayeePaidEarnings
	 */
	public void setTaxablePayeePaidEarnings(Double value)
	{
		taxablePayeePaidEarnings = value;
	}

	/**
	 * Returns the NontaxablePayeePaidEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NontaxablePayeePaidEarnings presentation only field.
	 * @see #setNontaxablePayeePaidEarnings
	 */
	public Double getNontaxablePayeePaidEarnings()
	{
		return nontaxablePayeePaidEarnings;
	}
		
	/**
	 * Sets the NontaxablePayeePaidEarnings presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NontaxablePayeePaidEarnings presentation only field.
	 * @see #getNontaxablePayeePaidEarnings
	 */
	public void setNontaxablePayeePaidEarnings(Double value)
	{
		nontaxablePayeePaidEarnings = value;
	}

	/**
	 * Returns the TotalMiscDeductions presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TotalMiscDeductions presentation only field.
	 * @see #setTotalMiscDeductions
	 */
	public Double getTotalMiscDeductions()
	{
		return totalMiscDeductions;
	}
		
	/**
	 * Sets the TotalMiscDeductions presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TotalMiscDeductions presentation only field.
	 * @see #getTotalMiscDeductions
	 */
	public void setTotalMiscDeductions(Double value)
	{
		totalMiscDeductions = value;
	}



    private transient HtmlDataTable earningsData;
    
    public HtmlDataTable getEarningsData()
    {
        return earningsData;
    }
    
    public void setEarningsData(HtmlDataTable earningsData)
    {
        this.earningsData = earningsData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void earningsDataClearSelectedPage()
    {
    	if (earningsData != null)
    	earningsData.setFirst(0);
    }
    
    private transient HtmlDataScroller earningsDataScroller;
    
    public HtmlDataScroller getEarningsDataScroller()
    {
        return earningsDataScroller;
    }
    
    public void setEarningsDataScroller(HtmlDataScroller earningsDataScroller)
    {
        this.earningsDataScroller = earningsDataScroller;
    }
    
    /**
     *	Set the EarningsDataScroller to the last page.
     */
    public void setEarningsDataScrollerToLastPage()
    {
		int rows = earningsDataScroller.getRows();
		int pageCount = earningsDataScroller.getPageCount();
		earningsData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for earnings table.
	 */
	protected SortHelper earningsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Earnings table.
	 * @return the SortHelper object for the Earnings table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getEarningsSorter()
	{
		return earningsSorter;
	}
	
	/**
	 * Data model for earnings table.
	 */
	protected List earningsTableModel = null;

    /**
	 * Returns the data model for the earnings table.
	 * @return the data model for the earnings table.
	 */
	public List getEarningsTableModel()
	{	
		List valuesBO = getEarnings();

		// Build a new list so sorting doesn't affect business object.
		earningsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			earningsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		earningsSorter.sort(earningsTableModel);

		return earningsTableModel;
	}
	


    private transient HtmlDataTable earningsIndexEarnsData;
    
    public HtmlDataTable getEarningsIndexEarnsData()
    {
        return earningsIndexEarnsData;
    }
    
    public void setEarningsIndexEarnsData(HtmlDataTable earningsIndexEarnsData)
    {
        this.earningsIndexEarnsData = earningsIndexEarnsData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void earningsIndexEarnsDataClearSelectedPage()
    {
    	if (earningsIndexEarnsData != null)
    	earningsIndexEarnsData.setFirst(0);
    }
    
    private transient HtmlDataScroller earningsIndexEarnsDataScroller;
    
    public HtmlDataScroller getEarningsIndexEarnsDataScroller()
    {
        return earningsIndexEarnsDataScroller;
    }
    
    public void setEarningsIndexEarnsDataScroller(HtmlDataScroller earningsIndexEarnsDataScroller)
    {
        this.earningsIndexEarnsDataScroller = earningsIndexEarnsDataScroller;
    }
    
    /**
     *	Set the EarningsIndexEarnsDataScroller to the last page.
     */
    public void setEarningsIndexEarnsDataScrollerToLastPage()
    {
		int rows = earningsIndexEarnsDataScroller.getRows();
		int pageCount = earningsIndexEarnsDataScroller.getPageCount();
		earningsIndexEarnsData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for earningsIndexEarns table.
	 */
	protected SortHelper earningsIndexEarnsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the EarningsIndexEarns table.
	 * @return the SortHelper object for the EarningsIndexEarns table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getEarningsIndexEarnsSorter()
	{
		return earningsIndexEarnsSorter;
	}
	
	/**
	 * Data model for earningsIndexEarns table.
	 */
	protected List earningsIndexEarnsTableModel = null;

    /**
	 * Returns the data model for the earningsIndexEarns table.
	 * @return the data model for the earningsIndexEarns table.
	 */
	public List getEarningsIndexEarnsTableModel()
	{	
		List valuesBO = getEarningsIndexEarns();

		// Build a new list so sorting doesn't affect business object.
		earningsIndexEarnsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			earningsIndexEarnsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		earningsIndexEarnsSorter.sort(earningsIndexEarnsTableModel);

		return earningsIndexEarnsTableModel;
	}
	

	/**
	 * Build list of choices for earningPeriod.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEarningPeriodOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Earning_Period");
	}
	

	/**
	 * Build list of choices for priorYearEndDate.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPriorYearEndDateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PriorYearEndDate");
	}
	

	/**
	 * Build list of choices for earningIndexPeriodInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEarningIndexPeriodIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Earning_Period");
	}
	

	/**
	 * Build list of choices for earningIndexPriorYearEndDate.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEarningIndexPriorYearEndDateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PriorYearEndDate");
	}
	

	/**
	 * Build list of choices for businessCodeInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBusinessCodeIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "EarningsBusinessCode");
	}
	

	/**
	 * Build list of choices for businessCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBusinessCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "BusinessCode");
	}
	

	/**
	 * Build list of choices for earningIndexBusinessCodeInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEarningIndexBusinessCodeIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "EarningsBusinessCode");
	}
	

	/**
	 * Build list of choices for earningIndexBusinessCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getEarningIndexBusinessCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "BusinessCode");
	}
	

	/**
	 * Build list of choices for segmentId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSegmentIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AccumulatorSegmentId");
	}
	

	/**
	 * Build list of choices for miscellaneousPriorYearEndDate.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMiscellaneousPriorYearEndDateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PriorYearEndDate");
	}
	

    //utility for retrieving the selected richFaces panelBar Item
    protected String selectedPanel = null;

	/**
	 * @return the selectedPanel
	 */
	public String getSelectedPanel() {
		return selectedPanel;
	}

	/**
	 * @param selectedPanel the selectedPanel to set
	 */
	public void setSelectedPanel(String selectedPanel) {
		this.selectedPanel = selectedPanel;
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