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
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyGeneralService;

/**
 * Basic backing bean for the PolicyGeneral event.
 */
public class PolicyGeneralBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "policy.maintenance.policysummary";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** PolicyCommission Business Object. */
	protected PolicyCommission policyCommission;
	
	/** Non-Business Object field for property savingCompanyCodeForSummaryScreen. */
	protected String savingCompanyCodeForSummaryScreen;

	/** Non-Business Object field for property pageState. */
	protected String pageState;

	/** Non-Business Object field for property productSuffix. */
	protected String productSuffix;

	/** Non-Business Object field for property servicingProducerOff. */
	protected String servicingProducerOff;

	/** Non-Business Object field for property ownerName. */
	protected String ownerName;

	/** Non-Business Object field for property replacementType. */
	protected String replacementType;

	/** Non-Business Object field for property servicingProducerName. */
	protected String servicingProducerName;

	/** Non-Business Object field for property insuredDob. */
	protected String insuredDob;

	/** Non-Business Object field for property specialCaseIndicator. */
	protected String specialCaseIndicator;

	/** Non-Business Object field for property netCommissionInd. */
	protected boolean netCommissionInd;

	/** Non-Business Object field for property advanceIndicator. */
	protected boolean advanceIndicator;

	/** Non-Business Object field for property originalWritingAgents. */
	protected String originalWritingAgents;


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
		
		policyCommission = (PolicyCommission)initObject(policyCommission, PolicyCommission.class);

		
		// Presentation only default values
		replacementType = SelectHelper.getDefaultValue(getUserContext(), "ReplacementType");
		specialCaseIndicator = SelectHelper.getDefaultValue(getUserContext(), "SpecialCaseIndicator");
		setInitialized(true);	
	}

	/**
	 * Gets the PolicyGeneralService business service.
	 * @return The service.
	 */
	public PolicyGeneralService getPolicyGeneralService()
	{
		return (PolicyGeneralService)getService("policyGeneralService");
	}

	/**
	 * Returns the PolicyCommission business object.
	 * @return the PolicyCommission business object.
	 * @see #setPolicyCommission
	 */
	public PolicyCommission getPolicyCommission()
	{
		return policyCommission;
	}
	
	/**
	 * Sets the PolicyCommission business object.
	 * @param policyCommission the new value for the PolicyCommission business object.
	 * @see #getPolicyCommission
	 */
	public void setPolicyCommission(PolicyCommission policyCommission)
	{
		this.policyCommission = policyCommission;
	}

	/**
	 * Returns the SavingCompanyCodeForSummaryScreen presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SavingCompanyCodeForSummaryScreen presentation only field.
	 * @see #setSavingCompanyCodeForSummaryScreen
	 */
	public String getSavingCompanyCodeForSummaryScreen()
	{
		return savingCompanyCodeForSummaryScreen;
	}
		
	/**
	 * Sets the SavingCompanyCodeForSummaryScreen presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SavingCompanyCodeForSummaryScreen presentation only field.
	 * @see #getSavingCompanyCodeForSummaryScreen
	 */
	public void setSavingCompanyCodeForSummaryScreen(String value)
	{
		savingCompanyCodeForSummaryScreen = value;
	}

	/**
	 * Returns the PageState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PageState presentation only field.
	 * @see #setPageState
	 */
	public String getPageState()
	{
		return pageState;
	}
		
	/**
	 * Sets the PageState presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PageState presentation only field.
	 * @see #getPageState
	 */
	public void setPageState(String value)
	{
		pageState = value;
	}

	/**
	 * Returns the ProductSuffix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductSuffix presentation only field.
	 * @see #setProductSuffix
	 */
	public String getProductSuffix()
	{
		return productSuffix;
	}
		
	/**
	 * Sets the ProductSuffix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductSuffix presentation only field.
	 * @see #getProductSuffix
	 */
	public void setProductSuffix(String value)
	{
		productSuffix = value;
	}

	/**
	 * Returns the ServicingProducerOff presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServicingProducerOff presentation only field.
	 * @see #setServicingProducerOff
	 */
	public String getServicingProducerOff()
	{
		return servicingProducerOff;
	}
		
	/**
	 * Sets the ServicingProducerOff presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServicingProducerOff presentation only field.
	 * @see #getServicingProducerOff
	 */
	public void setServicingProducerOff(String value)
	{
		servicingProducerOff = value;
	}

	/**
	 * Returns the OwnerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OwnerName presentation only field.
	 * @see #setOwnerName
	 */
	public String getOwnerName()
	{
		return ownerName;
	}
		
	/**
	 * Sets the OwnerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OwnerName presentation only field.
	 * @see #getOwnerName
	 */
	public void setOwnerName(String value)
	{
		ownerName = value;
	}

	/**
	 * Returns the ReplacementType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplacementType presentation only field.
	 * @see #setReplacementType
	 */
	public String getReplacementType()
	{
		return replacementType;
	}
		
	/**
	 * Sets the ReplacementType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplacementType presentation only field.
	 * @see #getReplacementType
	 */
	public void setReplacementType(String value)
	{
		replacementType = value;
	}

	/**
	 * Returns the ServicingProducerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServicingProducerName presentation only field.
	 * @see #setServicingProducerName
	 */
	public String getServicingProducerName()
	{
		return servicingProducerName;
	}
		
	/**
	 * Sets the ServicingProducerName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServicingProducerName presentation only field.
	 * @see #getServicingProducerName
	 */
	public void setServicingProducerName(String value)
	{
		servicingProducerName = value;
	}

	/**
	 * Returns the InsuredDob presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InsuredDob presentation only field.
	 * @see #setInsuredDob
	 */
	public String getInsuredDob()
	{
		return insuredDob;
	}
		
	/**
	 * Sets the InsuredDob presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InsuredDob presentation only field.
	 * @see #getInsuredDob
	 */
	public void setInsuredDob(String value)
	{
		insuredDob = value;
	}

	/**
	 * Returns the SpecialCaseIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SpecialCaseIndicator presentation only field.
	 * @see #setSpecialCaseIndicator
	 */
	public String getSpecialCaseIndicator()
	{
		return specialCaseIndicator;
	}
		
	/**
	 * Sets the SpecialCaseIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SpecialCaseIndicator presentation only field.
	 * @see #getSpecialCaseIndicator
	 */
	public void setSpecialCaseIndicator(String value)
	{
		specialCaseIndicator = value;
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
	 * Returns the AdvanceIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvanceIndicator presentation only field.
	 * @see #setAdvanceIndicator
	 */
	public boolean getAdvanceIndicator()
	{
		return advanceIndicator;
	}
		
	/**
	 * Sets the AdvanceIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvanceIndicator presentation only field.
	 * @see #getAdvanceIndicator
	 */
	public void setAdvanceIndicator(boolean value)
	{
		advanceIndicator = value;
	}

	/**
	 * Returns the OriginalWritingAgents presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OriginalWritingAgents presentation only field.
	 * @see #setOriginalWritingAgents
	 */
	public String getOriginalWritingAgents()
	{
		return originalWritingAgents;
	}
		
	/**
	 * Sets the OriginalWritingAgents presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OriginalWritingAgents presentation only field.
	 * @see #getOriginalWritingAgents
	 */
	public void setOriginalWritingAgents(String value)
	{
		originalWritingAgents = value;
	}


	/**
	 * Build list of choices for policyCommissionLineOfBusinessCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPolicyCommissionLineOfBusinessCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPolicyCommission(), "lineOfBusinessCode", getPolicyCommission().getLineOfBusinessCode());
	}
	

	/**
	 * Build list of choices for replacementType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getReplacementTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ReplacementType");
	}
	

	/**
	 * Build list of choices for policyCommissionAdminCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPolicyCommissionAdminCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPolicyCommission(), "adminCompanyCode", getPolicyCommission().getAdminCompanyCode());
	}
	

	/**
	 * Build list of choices for policyCommissionPcrStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPolicyCommissionPcrStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPolicyCommission(), "pcrStatus", getPolicyCommission().getPcrStatus());
	}
	

	/**
	 * Build list of choices for policyCommissionRestrictionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPolicyCommissionRestrictionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPolicyCommission(), "restrictionCode", getPolicyCommission().getRestrictionCode());
	}
	

	/**
	 * Build list of choices for specialCaseIndicator.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSpecialCaseIndicatorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SpecialCaseIndicator");
	}
	

	/**
	 * Build list of choices for policyCommissionCommissionOptionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPolicyCommissionCommissionOptionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPolicyCommission(), "commissionOptionCode", getPolicyCommission().getCommissionOptionCode());
	}
	

	/**
	 * Build list of choices for policyCommissionParticipationCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPolicyCommissionParticipationCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPolicyCommission(), "participationCode", getPolicyCommission().getParticipationCode());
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