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
import com.csc.fsg.life.pplus.producer.bo.BalanceAdjustment;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;
import com.csc.fsg.life.pplus.producer.bo.FinancialMaintenance;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.PreCalculatedAdjustment;



// business services
import com.csc.fsg.life.pplus.arch.service.ProdAdjustmentsService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the ProdAdjustments event.
 */
public class ProdAdjustmentsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.financial.adjustment";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** PreCalculatedAdjustment Business Object. */
	protected PreCalculatedAdjustment preCalculatedAdjustment;
	
	/** FinancialMaintenance Business Object. */
	protected FinancialMaintenance financialMaintenance;
	
	/** BalanceAdjustment Business Object. */
	protected BalanceAdjustment balanceAdjustment;
	
	/** Non-Business Object field for property operationPreCalc. */
	protected String operationPreCalc;

	/** Non-Business Object field for property operationMain. */
	protected String operationMain;

	/** Non-Business Object field for property operationBalAdj. */
	protected String operationBalAdj;

	/** Non-Business Object field for property zeroField. */
	protected String zeroField;

	/** Non-Business Object field for property agentAccountId. */
	protected String agentAccountId;

	/** Non-Business Object field for property agentProfile. */
	protected String agentProfile;

	/** Non-Business Object field for property accountGenerationInd. */
	protected boolean accountGenerationInd;

	/** Non-Business Object field for property preCalcTaxState. */
	protected String preCalcTaxState;

	/** Non-Business Object field for property paymentIndicator. */
	protected boolean paymentIndicator;

	/** Non-Business Object field for property statementIndicator. */
	protected boolean statementIndicator;

	/** Non-Business Object field for property updateCheckAmtInd. */
	protected boolean updateCheckAmtInd;

	/** Non-Business Object field for property primaryAccountBalance. */
	protected Double primaryAccountBalance;

	/** Non-Business Object field for property accountBalance1. */
	protected Double accountBalance1;

	/** Non-Business Object field for property accountBalance2. */
	protected Double accountBalance2;

	/** Non-Business Object field for property accountBalance. */
	protected Double accountBalance;

	/** Non-Business Object field for property primaryAccountBalance0. */
	protected Double primaryAccountBalance0;

	/** Non-Business Object field for property accountBalance10. */
	protected Double accountBalance10;

	/** Non-Business Object field for property accountBalance20. */
	protected Double accountBalance20;

	/** Non-Business Object field for property accountBalance0. */
	protected Double accountBalance0;

	/** Non-Business Object field for property acctgGenerationInd. */
	protected boolean acctgGenerationInd;

	/** Non-Business Object field for property taxState. */
	protected String taxState;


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
		
		preCalculatedAdjustment = (PreCalculatedAdjustment)initObject(preCalculatedAdjustment, PreCalculatedAdjustment.class);
		financialMaintenance = (FinancialMaintenance)initObject(financialMaintenance, FinancialMaintenance.class);
		balanceAdjustment = (BalanceAdjustment)initObject(balanceAdjustment, BalanceAdjustment.class);

		
		// Presentation only default values
		agentProfile = SelectHelper.getDefaultValue(getUserContext(), "AgentProfile");
		preCalcTaxState = SelectHelper.getDefaultValue(getUserContext(), "TaxState");
		taxState = SelectHelper.getDefaultValue(getUserContext(), "TaxState");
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
	 * Gets the ProdAdjustmentsService business service.
	 * @return The service.
	 */
	public ProdAdjustmentsService getProdAdjustmentsService()
	{
		return (ProdAdjustmentsService)getService("prodAdjustmentsService");
	}

	/**
	 * Returns the PreCalculatedAdjustment business object.
	 * @return the PreCalculatedAdjustment business object.
	 * @see #setPreCalculatedAdjustment
	 */
	public PreCalculatedAdjustment getPreCalculatedAdjustment()
	{
		return preCalculatedAdjustment;
	}
	
	/**
	 * Sets the PreCalculatedAdjustment business object.
	 * @param preCalculatedAdjustment the new value for the PreCalculatedAdjustment business object.
	 * @see #getPreCalculatedAdjustment
	 */
	public void setPreCalculatedAdjustment(PreCalculatedAdjustment preCalculatedAdjustment)
	{
		this.preCalculatedAdjustment = preCalculatedAdjustment;
	}

	/**
	 * Returns the FinancialMaintenance business object.
	 * @return the FinancialMaintenance business object.
	 * @see #setFinancialMaintenance
	 */
	public FinancialMaintenance getFinancialMaintenance()
	{
		return financialMaintenance;
	}
	
	/**
	 * Sets the FinancialMaintenance business object.
	 * @param financialMaintenance the new value for the FinancialMaintenance business object.
	 * @see #getFinancialMaintenance
	 */
	public void setFinancialMaintenance(FinancialMaintenance financialMaintenance)
	{
		this.financialMaintenance = financialMaintenance;
	}

	/**
	 * Returns the BalanceAdjustment business object.
	 * @return the BalanceAdjustment business object.
	 * @see #setBalanceAdjustment
	 */
	public BalanceAdjustment getBalanceAdjustment()
	{
		return balanceAdjustment;
	}
	
	/**
	 * Sets the BalanceAdjustment business object.
	 * @param balanceAdjustment the new value for the BalanceAdjustment business object.
	 * @see #getBalanceAdjustment
	 */
	public void setBalanceAdjustment(BalanceAdjustment balanceAdjustment)
	{
		this.balanceAdjustment = balanceAdjustment;
	}

	/**
	 * Returns the OperationPreCalc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationPreCalc presentation only field.
	 * @see #setOperationPreCalc
	 */
	public String getOperationPreCalc()
	{
		return operationPreCalc;
	}
		
	/**
	 * Sets the OperationPreCalc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationPreCalc presentation only field.
	 * @see #getOperationPreCalc
	 */
	public void setOperationPreCalc(String value)
	{
		operationPreCalc = value;
	}

	/**
	 * Returns the OperationMain presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationMain presentation only field.
	 * @see #setOperationMain
	 */
	public String getOperationMain()
	{
		return operationMain;
	}
		
	/**
	 * Sets the OperationMain presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationMain presentation only field.
	 * @see #getOperationMain
	 */
	public void setOperationMain(String value)
	{
		operationMain = value;
	}

	/**
	 * Returns the OperationBalAdj presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationBalAdj presentation only field.
	 * @see #setOperationBalAdj
	 */
	public String getOperationBalAdj()
	{
		return operationBalAdj;
	}
		
	/**
	 * Sets the OperationBalAdj presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationBalAdj presentation only field.
	 * @see #getOperationBalAdj
	 */
	public void setOperationBalAdj(String value)
	{
		operationBalAdj = value;
	}

	/**
	 * Returns the ZeroField presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ZeroField presentation only field.
	 * @see #setZeroField
	 */
	public String getZeroField()
	{
		return zeroField;
	}
		
	/**
	 * Sets the ZeroField presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ZeroField presentation only field.
	 * @see #getZeroField
	 */
	public void setZeroField(String value)
	{
		zeroField = value;
	}

	/**
	 * Returns the AgentAccountId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentAccountId presentation only field.
	 * @see #setAgentAccountId
	 */
	public String getAgentAccountId()
	{
		return agentAccountId;
	}
		
	/**
	 * Sets the AgentAccountId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentAccountId presentation only field.
	 * @see #getAgentAccountId
	 */
	public void setAgentAccountId(String value)
	{
		agentAccountId = value;
	}

	/**
	 * Returns the AgentProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentProfile presentation only field.
	 * @see #setAgentProfile
	 */
	public String getAgentProfile()
	{
		return agentProfile;
	}
		
	/**
	 * Sets the AgentProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentProfile presentation only field.
	 * @see #getAgentProfile
	 */
	public void setAgentProfile(String value)
	{
		agentProfile = value;
	}

	/**
	 * Returns the AccountGenerationInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountGenerationInd presentation only field.
	 * @see #setAccountGenerationInd
	 */
	public boolean getAccountGenerationInd()
	{
		return accountGenerationInd;
	}
		
	/**
	 * Sets the AccountGenerationInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountGenerationInd presentation only field.
	 * @see #getAccountGenerationInd
	 */
	public void setAccountGenerationInd(boolean value)
	{
		accountGenerationInd = value;
	}

	/**
	 * Returns the PreCalcTaxState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PreCalcTaxState presentation only field.
	 * @see #setPreCalcTaxState
	 */
	public String getPreCalcTaxState()
	{
		return preCalcTaxState;
	}
		
	/**
	 * Sets the PreCalcTaxState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PreCalcTaxState presentation only field.
	 * @see #getPreCalcTaxState
	 */
	public void setPreCalcTaxState(String value)
	{
		preCalcTaxState = value;
	}

	/**
	 * Returns the PaymentIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PaymentIndicator presentation only field.
	 * @see #setPaymentIndicator
	 */
	public boolean getPaymentIndicator()
	{
		return paymentIndicator;
	}
		
	/**
	 * Sets the PaymentIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PaymentIndicator presentation only field.
	 * @see #getPaymentIndicator
	 */
	public void setPaymentIndicator(boolean value)
	{
		paymentIndicator = value;
	}

	/**
	 * Returns the StatementIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatementIndicator presentation only field.
	 * @see #setStatementIndicator
	 */
	public boolean getStatementIndicator()
	{
		return statementIndicator;
	}
		
	/**
	 * Sets the StatementIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatementIndicator presentation only field.
	 * @see #getStatementIndicator
	 */
	public void setStatementIndicator(boolean value)
	{
		statementIndicator = value;
	}

	/**
	 * Returns the UpdateCheckAmtInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the UpdateCheckAmtInd presentation only field.
	 * @see #setUpdateCheckAmtInd
	 */
	public boolean getUpdateCheckAmtInd()
	{
		return updateCheckAmtInd;
	}
		
	/**
	 * Sets the UpdateCheckAmtInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the UpdateCheckAmtInd presentation only field.
	 * @see #getUpdateCheckAmtInd
	 */
	public void setUpdateCheckAmtInd(boolean value)
	{
		updateCheckAmtInd = value;
	}

	/**
	 * Returns the PrimaryAccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PrimaryAccountBalance presentation only field.
	 * @see #setPrimaryAccountBalance
	 */
	public Double getPrimaryAccountBalance()
	{
		return primaryAccountBalance;
	}
		
	/**
	 * Sets the PrimaryAccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PrimaryAccountBalance presentation only field.
	 * @see #getPrimaryAccountBalance
	 */
	public void setPrimaryAccountBalance(Double value)
	{
		primaryAccountBalance = value;
	}

	/**
	 * Returns the AccountBalance1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountBalance1 presentation only field.
	 * @see #setAccountBalance1
	 */
	public Double getAccountBalance1()
	{
		return accountBalance1;
	}
		
	/**
	 * Sets the AccountBalance1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountBalance1 presentation only field.
	 * @see #getAccountBalance1
	 */
	public void setAccountBalance1(Double value)
	{
		accountBalance1 = value;
	}

	/**
	 * Returns the AccountBalance2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountBalance2 presentation only field.
	 * @see #setAccountBalance2
	 */
	public Double getAccountBalance2()
	{
		return accountBalance2;
	}
		
	/**
	 * Sets the AccountBalance2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountBalance2 presentation only field.
	 * @see #getAccountBalance2
	 */
	public void setAccountBalance2(Double value)
	{
		accountBalance2 = value;
	}

	/**
	 * Returns the AccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountBalance presentation only field.
	 * @see #setAccountBalance
	 */
	public Double getAccountBalance()
	{
		return accountBalance;
	}
		
	/**
	 * Sets the AccountBalance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountBalance presentation only field.
	 * @see #getAccountBalance
	 */
	public void setAccountBalance(Double value)
	{
		accountBalance = value;
	}

	/**
	 * Returns the PrimaryAccountBalance0 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PrimaryAccountBalance0 presentation only field.
	 * @see #setPrimaryAccountBalance0
	 */
	public Double getPrimaryAccountBalance0()
	{
		return primaryAccountBalance0;
	}
		
	/**
	 * Sets the PrimaryAccountBalance0 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PrimaryAccountBalance0 presentation only field.
	 * @see #getPrimaryAccountBalance0
	 */
	public void setPrimaryAccountBalance0(Double value)
	{
		primaryAccountBalance0 = value;
	}

	/**
	 * Returns the AccountBalance10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountBalance10 presentation only field.
	 * @see #setAccountBalance10
	 */
	public Double getAccountBalance10()
	{
		return accountBalance10;
	}
		
	/**
	 * Sets the AccountBalance10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountBalance10 presentation only field.
	 * @see #getAccountBalance10
	 */
	public void setAccountBalance10(Double value)
	{
		accountBalance10 = value;
	}

	/**
	 * Returns the AccountBalance20 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountBalance20 presentation only field.
	 * @see #setAccountBalance20
	 */
	public Double getAccountBalance20()
	{
		return accountBalance20;
	}
		
	/**
	 * Sets the AccountBalance20 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountBalance20 presentation only field.
	 * @see #getAccountBalance20
	 */
	public void setAccountBalance20(Double value)
	{
		accountBalance20 = value;
	}

	/**
	 * Returns the AccountBalance0 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AccountBalance0 presentation only field.
	 * @see #setAccountBalance0
	 */
	public Double getAccountBalance0()
	{
		return accountBalance0;
	}
		
	/**
	 * Sets the AccountBalance0 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AccountBalance0 presentation only field.
	 * @see #getAccountBalance0
	 */
	public void setAccountBalance0(Double value)
	{
		accountBalance0 = value;
	}

	/**
	 * Returns the AcctgGenerationInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AcctgGenerationInd presentation only field.
	 * @see #setAcctgGenerationInd
	 */
	public boolean getAcctgGenerationInd()
	{
		return acctgGenerationInd;
	}
		
	/**
	 * Sets the AcctgGenerationInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AcctgGenerationInd presentation only field.
	 * @see #getAcctgGenerationInd
	 */
	public void setAcctgGenerationInd(boolean value)
	{
		acctgGenerationInd = value;
	}

	/**
	 * Returns the TaxState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TaxState presentation only field.
	 * @see #setTaxState
	 */
	public String getTaxState()
	{
		return taxState;
	}
		
	/**
	 * Sets the TaxState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TaxState presentation only field.
	 * @see #getTaxState
	 */
	public void setTaxState(String value)
	{
		taxState = value;
	}


	/**
	 * Build list of choices for preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceR.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPreCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataEarningsSourceROptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData(), "earningsSourceR", getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData().getEarningsSourceR());
	}
	

	/**
	 * Build list of choices for preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataBusinessCodeR.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPreCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataBusinessCodeROptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData(), "businessCodeR", getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData().getBusinessCodeR());
	}
	

	/**
	 * Build list of choices for preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataCommissionType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPreCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataCommissionTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData(), "commissionType", getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData().getCommissionType());
	}
	

	/**
	 * Build list of choices for preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataDebitCreditCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPreCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataDebitCreditCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData(), "debitCreditCode", getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData().getDebitCreditCode());
	}
	

	/**
	 * Build list of choices for preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataAgentAccountId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPreCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataAgentAccountIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for preCalculatedAdjustmentPreCalculatedAdjustmentTrxCommonAreaKeyAgentProfile.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPreCalculatedAdjustmentPreCalculatedAdjustmentTrxCommonAreaKeyAgentProfileOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AgentProfile");
	}
	

	/**
	 * Build list of choices for preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataProductGroup.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPreCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataProductGroupOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData(), "productGroup", getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData().getProductGroup());
	}
	

	/**
	 * Build list of choices for preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataCompElementOrGroup.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPreCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataCompElementOrGroupOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData(), "compElementOrGroup", getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData().getCompElementOrGroup());
	}
	

	/**
	 * Build list of choices for preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataDistMemoCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPreCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataDistMemoCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData(), "distMemoCode", getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData().getDistMemoCode());
	}
	

	/**
	 * Build list of choices for preCalcTaxState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPreCalcTaxStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TaxState");
	}
	

	/**
	 * Build list of choices for preCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataStatutoryCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPreCalculatedAdjustmentPreCalculatedAdjustmentTransactionDataStatutoryCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData(), "statutoryCompanyCode", getPreCalculatedAdjustment().getPreCalculatedAdjustmentTransactionData().getStatutoryCompanyCode());
	}
	

	/**
	 * Build list of choices for financialMaintenancePrimDbCrCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFinancialMaintenancePrimDbCrCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getFinancialMaintenance(), "primDbCrCode", getFinancialMaintenance().getPrimDbCrCode());
	}
	

	/**
	 * Build list of choices for financialMaintenanceSec1DbCrCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFinancialMaintenanceSec1DbCrCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getFinancialMaintenance(), "sec1DbCrCode", getFinancialMaintenance().getSec1DbCrCode());
	}
	

	/**
	 * Build list of choices for financialMaintenanceSec2DbCrCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFinancialMaintenanceSec2DbCrCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getFinancialMaintenance(), "sec2DbCrCode", getFinancialMaintenance().getSec2DbCrCode());
	}
	

	/**
	 * Build list of choices for financialMaintenanceDeffDbCrCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFinancialMaintenanceDeffDbCrCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getFinancialMaintenance(), "deffDbCrCode", getFinancialMaintenance().getDeffDbCrCode());
	}
	

	/**
	 * Build list of choices for balanceAdjustmentAccountAffected.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBalanceAdjustmentAccountAffectedOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getBalanceAdjustment(), "accountAffected", getBalanceAdjustment().getAccountAffected());
	}
	

	/**
	 * Build list of choices for balanceAdjustmentDebitCreditCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBalanceAdjustmentDebitCreditCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getBalanceAdjustment(), "debitCreditCode", getBalanceAdjustment().getDebitCreditCode());
	}
	

	/**
	 * Build list of choices for balanceAdjustmentEarningsSourceR.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBalanceAdjustmentEarningsSourceROptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getBalanceAdjustment(), "earningsSourceR", getBalanceAdjustment().getEarningsSourceR());
	}
	

	/**
	 * Build list of choices for balanceAdjustmentBusinessCodeR.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBalanceAdjustmentBusinessCodeROptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getBalanceAdjustment(), "businessCodeR", getBalanceAdjustment().getBusinessCodeR());
	}
	

	/**
	 * Build list of choices for taxState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTaxStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TaxState");
	}
	

	/**
	 * Build list of choices for balanceAdjustmentAssigneeTaxNumber.
	 * @return the list of choices.
	 */
	public List<SelectItem> getBalanceAdjustmentAssigneeTaxNumberOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getBalanceAdjustment(), "assigneeTaxNumber", getBalanceAdjustment().getAssigneeTaxNumber());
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
	
	protected boolean financialMaintenanceRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the FinancialMaintenance panelBarItem is rendered.
	 */
	public void renderFinancialMaintenanceRendered(boolean financialMaintenanceRendered) {	this.financialMaintenanceRendered = financialMaintenanceRendered; }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the FinancialMaintenance panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isFinancialMaintenanceRendered() {	return financialMaintenanceRendered; }
	
	protected boolean balanceAdjustmentsRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the BalanceAdjustments panelBarItem is rendered.
	 */
	public void renderBalanceAdjustmentsRendered(boolean balanceAdjustmentsRendered) {	this.balanceAdjustmentsRendered = balanceAdjustmentsRendered; }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the BalanceAdjustments panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isBalanceAdjustmentsRendered() {	return balanceAdjustmentsRendered; }
	
	protected boolean preCalcRendered = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the PreCalcAdjustments panelBarItem is rendered.
	 */
	public void renderPreCalcRendered(boolean preCalcRendered) {	this.preCalcRendered = preCalcRendered; }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the PreCalcAdjustments panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isPreCalcRendered() {	return preCalcRendered; }
	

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