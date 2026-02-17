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
import com.csc.fsg.life.pplus.policy.bo.AgentCommission;
import com.csc.fsg.life.pplus.policy.bo.AgentCommissionPlanTableOverrideData;
import com.csc.fsg.life.pplus.arch.bo.AcrHindexModel;
import com.csc.fsg.life.pplus.arch.bo.IdChange;



// business services
import com.csc.fsg.life.pplus.arch.service.AgreementInquiryMaintenanceService;

/**
 * Basic backing bean for the AgreementInquiryMaintenance event.
 */
public class AgreementInquiryMaintenanceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.maintenance.agreements";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AgentCommission Business Object. */
	protected AgentCommission agentCommission;
	
	/** IdChange Business Object. */
	protected IdChange idChange;
	
	/** List supporting table for object AcrHindexModel. */
	protected List acrHindexModel = new ArrayList();

	/** List supporting table for object ObaRules. */
	protected List obaRules = new ArrayList();

	/** List supporting table for object Ob2Rules. */
	protected List ob2Rules = new ArrayList();

	/** List supporting table for object ObcRules. */
	protected List obcRules = new ArrayList();

	/** List supporting table for object Ob3Rules. */
	protected List ob3Rules = new ArrayList();

	/** List supporting table for object Ob4Rules. */
	protected List ob4Rules = new ArrayList();

	/** List supporting table for object Ob5Rules. */
	protected List ob5Rules = new ArrayList();

	/** List supporting table for object ObeRules. */
	protected List obeRules = new ArrayList();

	/** List supporting table for object ObvRules. */
	protected List obvRules = new ArrayList();

	/** List supporting table for object RateOverrides. */
	protected List rateOverrides = new ArrayList();

	/** List supporting table for object DisplayHierarchy. */
	protected List displayHierarchy = new ArrayList();

	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property supAgtInd. */
	protected String supAgtInd;

	/** Non-Business Object field for property overrideC763. */
	protected String overrideC763;

	/** Non-Business Object field for property savedCompanyCode. */
	protected String savedCompanyCode;

	/** Non-Business Object field for property savedTerminationDate. */
	protected Date savedTerminationDate;

	/** Non-Business Object field for property displayAgreement. */
	protected String displayAgreement;

	/** Non-Business Object field for property replacementInd. */
	protected boolean replacementInd;

	/** Non-Business Object field for property noSuperiorAgent. */
	protected boolean noSuperiorAgent;

	/** Non-Business Object field for property moreIndicator. */
	protected String moreIndicator;

	/** Non-Business Object field for property previousIndicator. */
	protected String previousIndicator;

	/** Non-Business Object field for property referralFeeInd. */
	protected boolean referralFeeInd;

	/** Non-Business Object field for property expenseAllowanceInd. */
	protected boolean expenseAllowanceInd;

	/** Non-Business Object field for property serviceFeeInd. */
	protected boolean serviceFeeInd;

	/** Non-Business Object field for property netCommissionInd. */
	protected boolean netCommissionInd;

	/** Non-Business Object field for property templateName. */
	protected String templateName;

	/** Non-Business Object field for property houseAccount. */
	protected boolean houseAccount;

	/** Non-Business Object field for property ficaInd. */
	protected boolean ficaInd;

	/** Non-Business Object field for property statusMessage. */
	protected String statusMessage;

	/** Non-Business Object field for property idChangeDisplay. */
	protected boolean idChangeDisplay;

	/** Non-Business Object field for property changeType. */
	protected String changeType;

	/** Non-Business Object field for property rateOverrideDisplayMode. */
	protected String rateOverrideDisplayMode;

	/** Non-Business Object field for property coveragePlanCode. */
	protected String coveragePlanCode;

	/** Non-Business Object field for property productCode. */
	protected String productCode;

	/** Non-Business Object field for property commissionRateOverride. */
	protected Double commissionRateOverride;

	/** Non-Business Object field for property tableEntryOverride. */
	protected String tableEntryOverride;

	/** Non-Business Object field for property isRulesLookupInputDialogVisible. */
	protected boolean isRulesLookupInputDialogVisible;

	/** Non-Business Object field for property isRulesLookupPageVisible. */
	protected boolean isRulesLookupPageVisible;

	/** Non-Business Object field for property rulesLookupEffDate. */
	protected Date rulesLookupEffDate;

	/** Non-Business Object field for property rulesLookupProductCode. */
	protected String rulesLookupProductCode;

	/** Non-Business Object field for property rulesLookupPlanCode. */
	protected String rulesLookupPlanCode;

	/** Non-Business Object field for property rulesLookupIssueState. */
	protected String rulesLookupIssueState;

	/** Non-Business Object field for property rulesLookupCommOption. */
	protected String rulesLookupCommOption;

	/** Non-Business Object field for property rulesLookupRole. */
	protected String rulesLookupRole;

	/** Non-Business Object field for property ob2RulesMessage. */
	protected String ob2RulesMessage;

	/** Non-Business Object field for property ob3RulesMessage. */
	protected String ob3RulesMessage;

	/** Non-Business Object field for property ob4RulesMessage. */
	protected String ob4RulesMessage;

	/** Non-Business Object field for property isDisplayHierarchyPageVisible. */
	protected boolean isDisplayHierarchyPageVisible;

	/** Non-Business Object field for property displayHierarchyEffectiveDate. */
	protected Date displayHierarchyEffectiveDate;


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
		
		agentCommission = (AgentCommission)initObject(agentCommission, AgentCommission.class);
		idChange = (IdChange)initObject(idChange, IdChange.class);

		
		// Presentation only default values
		displayAgreement = SelectHelper.getDefaultValue(getUserContext(), "DisplayAgreement");
		productCode = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		rulesLookupProductCode = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		rulesLookupIssueState = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		rulesLookupCommOption = SelectHelper.getDefaultValue(getUserContext(), "CommOptionCode");
		rulesLookupRole = SelectHelper.getDefaultValue(getUserContext(), "RoleCode");
		setInitialized(true);	
	}

	/**
	 * Gets the AgreementInquiryMaintenanceService business service.
	 * @return The service.
	 */
	public AgreementInquiryMaintenanceService getAgreementInquiryMaintenanceService()
	{
		return (AgreementInquiryMaintenanceService)getService("agreementInquiryMaintenanceService");
	}

	/**
	 * Returns the AgentCommission business object.
	 * @return the AgentCommission business object.
	 * @see #setAgentCommission
	 */
	public AgentCommission getAgentCommission()
	{
		return agentCommission;
	}
	
	/**
	 * Sets the AgentCommission business object.
	 * @param agentCommission the new value for the AgentCommission business object.
	 * @see #getAgentCommission
	 */
	public void setAgentCommission(AgentCommission agentCommission)
	{
		this.agentCommission = agentCommission;
	}

	/**
	 * Returns the IdChange business object.
	 * @return the IdChange business object.
	 * @see #setIdChange
	 */
	public IdChange getIdChange()
	{
		return idChange;
	}
	
	/**
	 * Sets the IdChange business object.
	 * @param idChange the new value for the IdChange business object.
	 * @see #getIdChange
	 */
	public void setIdChange(IdChange idChange)
	{
		this.idChange = idChange;
	}

	/**
	 * Returns the list of AcrHindexModel objects. 
	 * @return the list of AcrHindexModel objects. 
	 */
	public List getAcrHindexModel()
	{
		return acrHindexModel;
	}

	/**
	 * Returns the list of ObaRules objects. 
	 * @return the list of ObaRules objects. 
	 */
	public List getObaRules()
	{
		return obaRules;
	}

	/**
	 * Returns the list of Ob2Rules objects. 
	 * @return the list of Ob2Rules objects. 
	 */
	public List getOb2Rules()
	{
		return ob2Rules;
	}

	/**
	 * Returns the list of ObcRules objects. 
	 * @return the list of ObcRules objects. 
	 */
	public List getObcRules()
	{
		return obcRules;
	}

	/**
	 * Returns the list of Ob3Rules objects. 
	 * @return the list of Ob3Rules objects. 
	 */
	public List getOb3Rules()
	{
		return ob3Rules;
	}

	/**
	 * Returns the list of Ob4Rules objects. 
	 * @return the list of Ob4Rules objects. 
	 */
	public List getOb4Rules()
	{
		return ob4Rules;
	}

	/**
	 * Returns the list of Ob5Rules objects. 
	 * @return the list of Ob5Rules objects. 
	 */
	public List getOb5Rules()
	{
		return ob5Rules;
	}

	/**
	 * Returns the list of ObeRules objects. 
	 * @return the list of ObeRules objects. 
	 */
	public List getObeRules()
	{
		return obeRules;
	}

	/**
	 * Returns the list of ObvRules objects. 
	 * @return the list of ObvRules objects. 
	 */
	public List getObvRules()
	{
		return obvRules;
	}

	/**
	 * Returns the list of RateOverrides objects. 
	 * @return the list of RateOverrides objects. 
	 */
	public List getRateOverrides()
	{
		return rateOverrides;
	}

	/**
	 * Returns the list of DisplayHierarchy objects. 
	 * @return the list of DisplayHierarchy objects. 
	 */
	public List getDisplayHierarchy()
	{
		return displayHierarchy;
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
	 * Returns the SupAgtInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SupAgtInd presentation only field.
	 * @see #setSupAgtInd
	 */
	public String getSupAgtInd()
	{
		return supAgtInd;
	}
		
	/**
	 * Sets the SupAgtInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SupAgtInd presentation only field.
	 * @see #getSupAgtInd
	 */
	public void setSupAgtInd(String value)
	{
		supAgtInd = value;
	}

	/**
	 * Returns the OverrideC763 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OverrideC763 presentation only field.
	 * @see #setOverrideC763
	 */
	public String getOverrideC763()
	{
		return overrideC763;
	}
		
	/**
	 * Sets the OverrideC763 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OverrideC763 presentation only field.
	 * @see #getOverrideC763
	 */
	public void setOverrideC763(String value)
	{
		overrideC763 = value;
	}

	/**
	 * Returns the SavedCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SavedCompanyCode presentation only field.
	 * @see #setSavedCompanyCode
	 */
	public String getSavedCompanyCode()
	{
		return savedCompanyCode;
	}
		
	/**
	 * Sets the SavedCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SavedCompanyCode presentation only field.
	 * @see #getSavedCompanyCode
	 */
	public void setSavedCompanyCode(String value)
	{
		savedCompanyCode = value;
	}

	/**
	 * Returns the SavedTerminationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SavedTerminationDate presentation only field.
	 * @see #setSavedTerminationDate
	 */
	public Date getSavedTerminationDate()
	{
		return savedTerminationDate;
	}
		
	/**
	 * Sets the SavedTerminationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SavedTerminationDate presentation only field.
	 * @see #getSavedTerminationDate
	 */
	public void setSavedTerminationDate(Date value)
	{
		savedTerminationDate = value;
	}

	/**
	 * Returns the DisplayAgreement presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisplayAgreement presentation only field.
	 * @see #setDisplayAgreement
	 */
	public String getDisplayAgreement()
	{
		return displayAgreement;
	}
		
	/**
	 * Sets the DisplayAgreement presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisplayAgreement presentation only field.
	 * @see #getDisplayAgreement
	 */
	public void setDisplayAgreement(String value)
	{
		displayAgreement = value;
	}

	/**
	 * Returns the ReplacementInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplacementInd presentation only field.
	 * @see #setReplacementInd
	 */
	public boolean getReplacementInd()
	{
		return replacementInd;
	}
		
	/**
	 * Sets the ReplacementInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplacementInd presentation only field.
	 * @see #getReplacementInd
	 */
	public void setReplacementInd(boolean value)
	{
		replacementInd = value;
	}

	/**
	 * Returns the NoSuperiorAgent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NoSuperiorAgent presentation only field.
	 * @see #setNoSuperiorAgent
	 */
	public boolean getNoSuperiorAgent()
	{
		return noSuperiorAgent;
	}
		
	/**
	 * Sets the NoSuperiorAgent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NoSuperiorAgent presentation only field.
	 * @see #getNoSuperiorAgent
	 */
	public void setNoSuperiorAgent(boolean value)
	{
		noSuperiorAgent = value;
	}

	/**
	 * Returns the MoreIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MoreIndicator presentation only field.
	 * @see #setMoreIndicator
	 */
	public String getMoreIndicator()
	{
		return moreIndicator;
	}
		
	/**
	 * Sets the MoreIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MoreIndicator presentation only field.
	 * @see #getMoreIndicator
	 */
	public void setMoreIndicator(String value)
	{
		moreIndicator = value;
	}

	/**
	 * Returns the PreviousIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PreviousIndicator presentation only field.
	 * @see #setPreviousIndicator
	 */
	public String getPreviousIndicator()
	{
		return previousIndicator;
	}
		
	/**
	 * Sets the PreviousIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PreviousIndicator presentation only field.
	 * @see #getPreviousIndicator
	 */
	public void setPreviousIndicator(String value)
	{
		previousIndicator = value;
	}

	/**
	 * Returns the ReferralFeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReferralFeeInd presentation only field.
	 * @see #setReferralFeeInd
	 */
	public boolean getReferralFeeInd()
	{
		return referralFeeInd;
	}
		
	/**
	 * Sets the ReferralFeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReferralFeeInd presentation only field.
	 * @see #getReferralFeeInd
	 */
	public void setReferralFeeInd(boolean value)
	{
		referralFeeInd = value;
	}

	/**
	 * Returns the ExpenseAllowanceInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExpenseAllowanceInd presentation only field.
	 * @see #setExpenseAllowanceInd
	 */
	public boolean getExpenseAllowanceInd()
	{
		return expenseAllowanceInd;
	}
		
	/**
	 * Sets the ExpenseAllowanceInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExpenseAllowanceInd presentation only field.
	 * @see #getExpenseAllowanceInd
	 */
	public void setExpenseAllowanceInd(boolean value)
	{
		expenseAllowanceInd = value;
	}

	/**
	 * Returns the ServiceFeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServiceFeeInd presentation only field.
	 * @see #setServiceFeeInd
	 */
	public boolean getServiceFeeInd()
	{
		return serviceFeeInd;
	}
		
	/**
	 * Sets the ServiceFeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServiceFeeInd presentation only field.
	 * @see #getServiceFeeInd
	 */
	public void setServiceFeeInd(boolean value)
	{
		serviceFeeInd = value;
	}

	/**
	 * Returns the NetCommissionInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NetCommissionInd presentation only field.
	 * @see #setNetCommissionInd
	 */
	public boolean getNetCommissionInd()
	{
		return netCommissionInd;
	}
		
	/**
	 * Sets the NetCommissionInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NetCommissionInd presentation only field.
	 * @see #getNetCommissionInd
	 */
	public void setNetCommissionInd(boolean value)
	{
		netCommissionInd = value;
	}

	/**
	 * Returns the TemplateName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TemplateName presentation only field.
	 * @see #setTemplateName
	 */
	public String getTemplateName()
	{
		return templateName;
	}
		
	/**
	 * Sets the TemplateName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TemplateName presentation only field.
	 * @see #getTemplateName
	 */
	public void setTemplateName(String value)
	{
		templateName = value;
	}

	/**
	 * Returns the HouseAccount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HouseAccount presentation only field.
	 * @see #setHouseAccount
	 */
	public boolean getHouseAccount()
	{
		return houseAccount;
	}
		
	/**
	 * Sets the HouseAccount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HouseAccount presentation only field.
	 * @see #getHouseAccount
	 */
	public void setHouseAccount(boolean value)
	{
		houseAccount = value;
	}

	/**
	 * Returns the FicaInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FicaInd presentation only field.
	 * @see #setFicaInd
	 */
	public boolean getFicaInd()
	{
		return ficaInd;
	}
		
	/**
	 * Sets the FicaInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FicaInd presentation only field.
	 * @see #getFicaInd
	 */
	public void setFicaInd(boolean value)
	{
		ficaInd = value;
	}

	/**
	 * Returns the StatusMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatusMessage presentation only field.
	 * @see #setStatusMessage
	 */
	public String getStatusMessage()
	{
		return statusMessage;
	}
		
	/**
	 * Sets the StatusMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatusMessage presentation only field.
	 * @see #getStatusMessage
	 */
	public void setStatusMessage(String value)
	{
		statusMessage = value;
	}

	/**
	 * Returns the IdChangeDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IdChangeDisplay presentation only field.
	 * @see #setIdChangeDisplay
	 */
	public boolean getIdChangeDisplay()
	{
		return idChangeDisplay;
	}
		
	/**
	 * Sets the IdChangeDisplay presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IdChangeDisplay presentation only field.
	 * @see #getIdChangeDisplay
	 */
	public void setIdChangeDisplay(boolean value)
	{
		idChangeDisplay = value;
	}

	/**
	 * Returns the ChangeType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ChangeType presentation only field.
	 * @see #setChangeType
	 */
	public String getChangeType()
	{
		return changeType;
	}
		
	/**
	 * Sets the ChangeType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ChangeType presentation only field.
	 * @see #getChangeType
	 */
	public void setChangeType(String value)
	{
		changeType = value;
	}

	/**
	 * Returns the RateOverrideDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RateOverrideDisplayMode presentation only field.
	 * @see #setRateOverrideDisplayMode
	 */
	public String getRateOverrideDisplayMode()
	{
		return rateOverrideDisplayMode;
	}
		
	/**
	 * Sets the RateOverrideDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RateOverrideDisplayMode presentation only field.
	 * @see #getRateOverrideDisplayMode
	 */
	public void setRateOverrideDisplayMode(String value)
	{
		rateOverrideDisplayMode = value;
	}

	/**
	 * Returns the CoveragePlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CoveragePlanCode presentation only field.
	 * @see #setCoveragePlanCode
	 */
	public String getCoveragePlanCode()
	{
		return coveragePlanCode;
	}
		
	/**
	 * Sets the CoveragePlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CoveragePlanCode presentation only field.
	 * @see #getCoveragePlanCode
	 */
	public void setCoveragePlanCode(String value)
	{
		coveragePlanCode = value;
	}

	/**
	 * Returns the ProductCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductCode presentation only field.
	 * @see #setProductCode
	 */
	public String getProductCode()
	{
		return productCode;
	}
		
	/**
	 * Sets the ProductCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductCode presentation only field.
	 * @see #getProductCode
	 */
	public void setProductCode(String value)
	{
		productCode = value;
	}

	/**
	 * Returns the CommissionRateOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionRateOverride presentation only field.
	 * @see #setCommissionRateOverride
	 */
	public Double getCommissionRateOverride()
	{
		return commissionRateOverride;
	}
		
	/**
	 * Sets the CommissionRateOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionRateOverride presentation only field.
	 * @see #getCommissionRateOverride
	 */
	public void setCommissionRateOverride(Double value)
	{
		commissionRateOverride = value;
	}

	/**
	 * Returns the TableEntryOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TableEntryOverride presentation only field.
	 * @see #setTableEntryOverride
	 */
	public String getTableEntryOverride()
	{
		return tableEntryOverride;
	}
		
	/**
	 * Sets the TableEntryOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TableEntryOverride presentation only field.
	 * @see #getTableEntryOverride
	 */
	public void setTableEntryOverride(String value)
	{
		tableEntryOverride = value;
	}

	/**
	 * Returns the IsRulesLookupInputDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsRulesLookupInputDialogVisible presentation only field.
	 * @see #setIsRulesLookupInputDialogVisible
	 */
	public boolean getIsRulesLookupInputDialogVisible()
	{
		return isRulesLookupInputDialogVisible;
	}
		
	/**
	 * Sets the IsRulesLookupInputDialogVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsRulesLookupInputDialogVisible presentation only field.
	 * @see #getIsRulesLookupInputDialogVisible
	 */
	public void setIsRulesLookupInputDialogVisible(boolean value)
	{
		isRulesLookupInputDialogVisible = value;
	}

	/**
	 * Returns the IsRulesLookupPageVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsRulesLookupPageVisible presentation only field.
	 * @see #setIsRulesLookupPageVisible
	 */
	public boolean getIsRulesLookupPageVisible()
	{
		return isRulesLookupPageVisible;
	}
		
	/**
	 * Sets the IsRulesLookupPageVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsRulesLookupPageVisible presentation only field.
	 * @see #getIsRulesLookupPageVisible
	 */
	public void setIsRulesLookupPageVisible(boolean value)
	{
		isRulesLookupPageVisible = value;
	}

	/**
	 * Returns the RulesLookupEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RulesLookupEffDate presentation only field.
	 * @see #setRulesLookupEffDate
	 */
	public Date getRulesLookupEffDate()
	{
		return rulesLookupEffDate;
	}
		
	/**
	 * Sets the RulesLookupEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RulesLookupEffDate presentation only field.
	 * @see #getRulesLookupEffDate
	 */
	public void setRulesLookupEffDate(Date value)
	{
		rulesLookupEffDate = value;
	}

	/**
	 * Returns the RulesLookupProductCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RulesLookupProductCode presentation only field.
	 * @see #setRulesLookupProductCode
	 */
	public String getRulesLookupProductCode()
	{
		return rulesLookupProductCode;
	}
		
	/**
	 * Sets the RulesLookupProductCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RulesLookupProductCode presentation only field.
	 * @see #getRulesLookupProductCode
	 */
	public void setRulesLookupProductCode(String value)
	{
		rulesLookupProductCode = value;
	}

	/**
	 * Returns the RulesLookupPlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RulesLookupPlanCode presentation only field.
	 * @see #setRulesLookupPlanCode
	 */
	public String getRulesLookupPlanCode()
	{
		return rulesLookupPlanCode;
	}
		
	/**
	 * Sets the RulesLookupPlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RulesLookupPlanCode presentation only field.
	 * @see #getRulesLookupPlanCode
	 */
	public void setRulesLookupPlanCode(String value)
	{
		rulesLookupPlanCode = value;
	}

	/**
	 * Returns the RulesLookupIssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RulesLookupIssueState presentation only field.
	 * @see #setRulesLookupIssueState
	 */
	public String getRulesLookupIssueState()
	{
		return rulesLookupIssueState;
	}
		
	/**
	 * Sets the RulesLookupIssueState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RulesLookupIssueState presentation only field.
	 * @see #getRulesLookupIssueState
	 */
	public void setRulesLookupIssueState(String value)
	{
		rulesLookupIssueState = value;
	}

	/**
	 * Returns the RulesLookupCommOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RulesLookupCommOption presentation only field.
	 * @see #setRulesLookupCommOption
	 */
	public String getRulesLookupCommOption()
	{
		return rulesLookupCommOption;
	}
		
	/**
	 * Sets the RulesLookupCommOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RulesLookupCommOption presentation only field.
	 * @see #getRulesLookupCommOption
	 */
	public void setRulesLookupCommOption(String value)
	{
		rulesLookupCommOption = value;
	}

	/**
	 * Returns the RulesLookupRole presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RulesLookupRole presentation only field.
	 * @see #setRulesLookupRole
	 */
	public String getRulesLookupRole()
	{
		return rulesLookupRole;
	}
		
	/**
	 * Sets the RulesLookupRole presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RulesLookupRole presentation only field.
	 * @see #getRulesLookupRole
	 */
	public void setRulesLookupRole(String value)
	{
		rulesLookupRole = value;
	}

	/**
	 * Returns the Ob2RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Ob2RulesMessage presentation only field.
	 * @see #setOb2RulesMessage
	 */
	public String getOb2RulesMessage()
	{
		return ob2RulesMessage;
	}
		
	/**
	 * Sets the Ob2RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Ob2RulesMessage presentation only field.
	 * @see #getOb2RulesMessage
	 */
	public void setOb2RulesMessage(String value)
	{
		ob2RulesMessage = value;
	}

	/**
	 * Returns the Ob3RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Ob3RulesMessage presentation only field.
	 * @see #setOb3RulesMessage
	 */
	public String getOb3RulesMessage()
	{
		return ob3RulesMessage;
	}
		
	/**
	 * Sets the Ob3RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Ob3RulesMessage presentation only field.
	 * @see #getOb3RulesMessage
	 */
	public void setOb3RulesMessage(String value)
	{
		ob3RulesMessage = value;
	}

	/**
	 * Returns the Ob4RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Ob4RulesMessage presentation only field.
	 * @see #setOb4RulesMessage
	 */
	public String getOb4RulesMessage()
	{
		return ob4RulesMessage;
	}
		
	/**
	 * Sets the Ob4RulesMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Ob4RulesMessage presentation only field.
	 * @see #getOb4RulesMessage
	 */
	public void setOb4RulesMessage(String value)
	{
		ob4RulesMessage = value;
	}

	/**
	 * Returns the IsDisplayHierarchyPageVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IsDisplayHierarchyPageVisible presentation only field.
	 * @see #setIsDisplayHierarchyPageVisible
	 */
	public boolean getIsDisplayHierarchyPageVisible()
	{
		return isDisplayHierarchyPageVisible;
	}
		
	/**
	 * Sets the IsDisplayHierarchyPageVisible presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IsDisplayHierarchyPageVisible presentation only field.
	 * @see #getIsDisplayHierarchyPageVisible
	 */
	public void setIsDisplayHierarchyPageVisible(boolean value)
	{
		isDisplayHierarchyPageVisible = value;
	}

	/**
	 * Returns the DisplayHierarchyEffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisplayHierarchyEffectiveDate presentation only field.
	 * @see #setDisplayHierarchyEffectiveDate
	 */
	public Date getDisplayHierarchyEffectiveDate()
	{
		return displayHierarchyEffectiveDate;
	}
		
	/**
	 * Sets the DisplayHierarchyEffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisplayHierarchyEffectiveDate presentation only field.
	 * @see #getDisplayHierarchyEffectiveDate
	 */
	public void setDisplayHierarchyEffectiveDate(Date value)
	{
		displayHierarchyEffectiveDate = value;
	}



	/**
	 * Selected rows for acrHindexModel table.
	 */
	private String acrHindexModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AcrHindexModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAcrHindexModelSelectedRows
	 */
	public String getAcrHindexModelSelectedRows()
	{
		return acrHindexModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void acrHindexModelClearSelectedRows(ActionEvent e)	
	{
		acrHindexModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AcrHindexModel table. 
	 * @param value the new selected rows.
	 * @see #getAcrHindexModelSelectedRows
	 */
	public void setAcrHindexModelSelectedRows(String value)
	{
		acrHindexModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table acrHindexModel.
	 * @return the selected object from table acrHindexModel.
	 */
	protected AcrHindexModel getAcrHindexModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAcrHindexModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AcrHindexModel)acrHindexModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable acrHindexModelData;
    
    public HtmlDataTable getAcrHindexModelData()
    {
        return acrHindexModelData;
    }
    
    public void setAcrHindexModelData(HtmlDataTable acrHindexModelData)
    {
        this.acrHindexModelData = acrHindexModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void acrHindexModelDataClearSelectedPage()
    {
    	if (acrHindexModelData != null)
    	acrHindexModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller acrHindexModelDataScroller;
    
    public HtmlDataScroller getAcrHindexModelDataScroller()
    {
        return acrHindexModelDataScroller;
    }
    
    public void setAcrHindexModelDataScroller(HtmlDataScroller acrHindexModelDataScroller)
    {
        this.acrHindexModelDataScroller = acrHindexModelDataScroller;
    }
    
    /**
     *	Set the AcrHindexModelDataScroller to the last page.
     */
    public void setAcrHindexModelDataScrollerToLastPage()
    {
		int rows = acrHindexModelDataScroller.getRows();
		int pageCount = acrHindexModelDataScroller.getPageCount();
		acrHindexModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for acrHindexModel table.
	 */
	protected SortHelper acrHindexModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AcrHindexModel table.
	 * @return the SortHelper object for the AcrHindexModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAcrHindexModelSorter()
	{
		return acrHindexModelSorter;
	}
	
	/**
	 * Data model for acrHindexModel table.
	 */
	protected List acrHindexModelTableModel = null;

    /**
	 * Returns the data model for the acrHindexModel table.
	 * @return the data model for the acrHindexModel table.
	 */
	public List getAcrHindexModelTableModel()
	{	
		List valuesBO = getAcrHindexModel();

		// Build a new list so sorting doesn't affect business object.
		acrHindexModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			acrHindexModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		acrHindexModelSorter.sort(acrHindexModelTableModel);

		return acrHindexModelTableModel;
	}
	


	/**
	 * Selected rows for agentCommissionPlanTableOverrideData table.
	 */
	private String agentCommissionPlanTableOverrideDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentCommissionPlanTableOverrideData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentCommissionPlanTableOverrideDataSelectedRows
	 */
	public String getAgentCommissionPlanTableOverrideDataSelectedRows()
	{
		return agentCommissionPlanTableOverrideDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentCommissionPlanTableOverrideDataClearSelectedRows(ActionEvent e)	
	{
		agentCommissionPlanTableOverrideDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentCommissionPlanTableOverrideData table. 
	 * @param value the new selected rows.
	 * @see #getAgentCommissionPlanTableOverrideDataSelectedRows
	 */
	public void setAgentCommissionPlanTableOverrideDataSelectedRows(String value)
	{
		agentCommissionPlanTableOverrideDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentCommissionPlanTableOverrideData.
	 * @return the selected object from table agentCommissionPlanTableOverrideData.
	 */
	protected AgentCommissionPlanTableOverrideData getAgentCommissionPlanTableOverrideDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentCommissionPlanTableOverrideDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentCommissionPlanTableOverrideData)agentCommissionPlanTableOverrideDataTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for agentCommissionPlanTableOverrideData table.
	 */
	protected SortHelper agentCommissionPlanTableOverrideDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentCommissionPlanTableOverrideData table.
	 * @return the SortHelper object for the AgentCommissionPlanTableOverrideData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentCommissionPlanTableOverrideDataSorter()
	{
		return agentCommissionPlanTableOverrideDataSorter;
	}
	
	/**
	 * Data model for agentCommissionPlanTableOverrideData table.
	 */
	protected List agentCommissionPlanTableOverrideDataTableModel = null;

    /**
	 * Returns the data model for the agentCommissionPlanTableOverrideData table.
	 * @return the data model for the agentCommissionPlanTableOverrideData table.
	 */
	public List getAgentCommissionPlanTableOverrideDataTableModel()
	{	
		List valuesBO = getAgentCommission().getAgentCommissionPlanTableOverrideData();

		// Build a new list so sorting doesn't affect business object.
		agentCommissionPlanTableOverrideDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentCommissionPlanTableOverrideDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentCommissionPlanTableOverrideDataSorter.sort(agentCommissionPlanTableOverrideDataTableModel);

		return agentCommissionPlanTableOverrideDataTableModel;
	}
	

	
	/**
	 * Sorter for ob2Rules table.
	 */
	protected SortHelper ob2RulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Ob2Rules table.
	 * @return the SortHelper object for the Ob2Rules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getOb2RulesSorter()
	{
		return ob2RulesSorter;
	}
	
	/**
	 * Data model for ob2Rules table.
	 */
	protected List ob2RulesTableModel = null;

    /**
	 * Returns the data model for the ob2Rules table.
	 * @return the data model for the ob2Rules table.
	 */
	public List getOb2RulesTableModel()
	{	
		List valuesBO = getOb2Rules();

		// Build a new list so sorting doesn't affect business object.
		ob2RulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			ob2RulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		ob2RulesSorter.sort(ob2RulesTableModel);

		return ob2RulesTableModel;
	}
	

	
	/**
	 * Sorter for obcRules table.
	 */
	protected SortHelper obcRulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ObcRules table.
	 * @return the SortHelper object for the ObcRules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getObcRulesSorter()
	{
		return obcRulesSorter;
	}
	
	/**
	 * Data model for obcRules table.
	 */
	protected List obcRulesTableModel = null;

    /**
	 * Returns the data model for the obcRules table.
	 * @return the data model for the obcRules table.
	 */
	public List getObcRulesTableModel()
	{	
		List valuesBO = getObcRules();

		// Build a new list so sorting doesn't affect business object.
		obcRulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			obcRulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		obcRulesSorter.sort(obcRulesTableModel);

		return obcRulesTableModel;
	}
	

	
	/**
	 * Sorter for ob3Rules table.
	 */
	protected SortHelper ob3RulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Ob3Rules table.
	 * @return the SortHelper object for the Ob3Rules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getOb3RulesSorter()
	{
		return ob3RulesSorter;
	}
	
	/**
	 * Data model for ob3Rules table.
	 */
	protected List ob3RulesTableModel = null;

    /**
	 * Returns the data model for the ob3Rules table.
	 * @return the data model for the ob3Rules table.
	 */
	public List getOb3RulesTableModel()
	{	
		List valuesBO = getOb3Rules();

		// Build a new list so sorting doesn't affect business object.
		ob3RulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			ob3RulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		ob3RulesSorter.sort(ob3RulesTableModel);

		return ob3RulesTableModel;
	}
	

	
	/**
	 * Sorter for ob4Rules table.
	 */
	protected SortHelper ob4RulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Ob4Rules table.
	 * @return the SortHelper object for the Ob4Rules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getOb4RulesSorter()
	{
		return ob4RulesSorter;
	}
	
	/**
	 * Data model for ob4Rules table.
	 */
	protected List ob4RulesTableModel = null;

    /**
	 * Returns the data model for the ob4Rules table.
	 * @return the data model for the ob4Rules table.
	 */
	public List getOb4RulesTableModel()
	{	
		List valuesBO = getOb4Rules();

		// Build a new list so sorting doesn't affect business object.
		ob4RulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			ob4RulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		ob4RulesSorter.sort(ob4RulesTableModel);

		return ob4RulesTableModel;
	}
	

	
	/**
	 * Sorter for ob5Rules table.
	 */
	protected SortHelper ob5RulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Ob5Rules table.
	 * @return the SortHelper object for the Ob5Rules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getOb5RulesSorter()
	{
		return ob5RulesSorter;
	}
	
	/**
	 * Data model for ob5Rules table.
	 */
	protected List ob5RulesTableModel = null;

    /**
	 * Returns the data model for the ob5Rules table.
	 * @return the data model for the ob5Rules table.
	 */
	public List getOb5RulesTableModel()
	{	
		List valuesBO = getOb5Rules();

		// Build a new list so sorting doesn't affect business object.
		ob5RulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			ob5RulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		ob5RulesSorter.sort(ob5RulesTableModel);

		return ob5RulesTableModel;
	}
	

	
	/**
	 * Sorter for obaRules table.
	 */
	protected SortHelper obaRulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ObaRules table.
	 * @return the SortHelper object for the ObaRules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getObaRulesSorter()
	{
		return obaRulesSorter;
	}
	
	/**
	 * Data model for obaRules table.
	 */
	protected List obaRulesTableModel = null;

    /**
	 * Returns the data model for the obaRules table.
	 * @return the data model for the obaRules table.
	 */
	public List getObaRulesTableModel()
	{	
		List valuesBO = getObaRules();

		// Build a new list so sorting doesn't affect business object.
		obaRulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			obaRulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		obaRulesSorter.sort(obaRulesTableModel);

		return obaRulesTableModel;
	}
	

	
	/**
	 * Sorter for obeRules table.
	 */
	protected SortHelper obeRulesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ObeRules table.
	 * @return the SortHelper object for the ObeRules table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getObeRulesSorter()
	{
		return obeRulesSorter;
	}
	
	/**
	 * Data model for obeRules table.
	 */
	protected List obeRulesTableModel = null;

    /**
	 * Returns the data model for the obeRules table.
	 * @return the data model for the obeRules table.
	 */
	public List getObeRulesTableModel()
	{	
		List valuesBO = getObeRules();

		// Build a new list so sorting doesn't affect business object.
		obeRulesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			obeRulesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		obeRulesSorter.sort(obeRulesTableModel);

		return obeRulesTableModel;
	}
	

	
	/**
	 * Sorter for displayHierarchy table.
	 */
	protected SortHelper displayHierarchySorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the DisplayHierarchy table.
	 * @return the SortHelper object for the DisplayHierarchy table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getDisplayHierarchySorter()
	{
		return displayHierarchySorter;
	}
	
	/**
	 * Data model for displayHierarchy table.
	 */
	protected List displayHierarchyTableModel = null;

    /**
	 * Returns the data model for the displayHierarchy table.
	 * @return the data model for the displayHierarchy table.
	 */
	public List getDisplayHierarchyTableModel()
	{	
		List valuesBO = getDisplayHierarchy();

		// Build a new list so sorting doesn't affect business object.
		displayHierarchyTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			displayHierarchyTableModel.add(valuesBO.get(i));
		}

		// Sort list
		displayHierarchySorter.sort(displayHierarchyTableModel);

		return displayHierarchyTableModel;
	}
	

	/**
	 * Build list of choices for displayAgreement.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDisplayAgreementOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "DisplayAgreement");
	}
	

	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataContractTypeCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataContractTypeCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "contractTypeCode", getAgentCommission().getAgentCommissionAgentCommissionData().getContractTypeCode());
	}
	

	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataDistTableId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataDistTableIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "distTableId", getAgentCommission().getAgentCommissionAgentCommissionData().getDistTableId());
	}
	

	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataAdvancePlanCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataAdvancePlanCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "advancePlanCode", getAgentCommission().getAgentCommissionAgentCommissionData().getAdvancePlanCode());
	}
	

	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataTerminationReason.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataTerminationReasonOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "terminationReason", getAgentCommission().getAgentCommissionAgentCommissionData().getTerminationReason());
	}
	

	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataAgentTermStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataAgentTermStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "agentTermStatus", getAgentCommission().getAgentCommissionAgentCommissionData().getAgentTermStatus());
	}
	

	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataReversionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataReversionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "reversionCode", getAgentCommission().getAgentCommissionAgentCommissionData().getReversionCode());
	}
	

	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataRegionNumber.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataRegionNumberOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "regionNumber", getAgentCommission().getAgentCommissionAgentCommissionData().getRegionNumber());
	}
	

	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataWaccIndicator.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataWaccIndicatorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "waccIndicator", getAgentCommission().getAgentCommissionAgentCommissionData().getWaccIndicator());
	}
	

	/**
	 * Build list of choices for agentCommissionAgentCommissionAgentCommissionDataPositionTypeInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionAgentCommissionAgentCommissionDataPositionTypeIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommission().getAgentCommissionAgentCommissionData(), "positionTypeInd", getAgentCommission().getAgentCommissionAgentCommissionData().getPositionTypeInd());
	}
	

	/**
	 * Build list of choices for productCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProductCode");
	}
	

	/**
	 * Build list of choices for rulesLookupProductCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupProductCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProductCode");
	}
	

	/**
	 * Build list of choices for rulesLookupPlanCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupPlanCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for rulesLookupIssueState.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupIssueStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	

	/**
	 * Build list of choices for rulesLookupCommOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupCommOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CommOptionCode");
	}
	

	/**
	 * Build list of choices for rulesLookupRole.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRulesLookupRoleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RoleCode");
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