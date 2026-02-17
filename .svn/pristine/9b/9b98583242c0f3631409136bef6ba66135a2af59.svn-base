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
import com.csc.fsg.life.pplus.policy.bo.PlanInfo;



// business services
import com.csc.fsg.life.pplus.arch.service.CaseAddService;

/**
 * Basic backing bean for the CaseAdd event.
 */
public class CaseAddBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** PlanInfo Business Object. */
	protected PlanInfo planInfo;
	
	/** Non-Business Object field for property advanceIndicator. */
	protected boolean advanceIndicator;

	/** Non-Business Object field for property billingIndicator. */
	protected boolean billingIndicator;

	/** Non-Business Object field for property specialCaseIndicator. */
	protected boolean specialCaseIndicator;

	/** Non-Business Object field for property preferredProducer. */
	protected boolean preferredProducer;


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
		
		planInfo = (PlanInfo)initObject(planInfo, PlanInfo.class);

		setInitialized(true);	
	}

	/**
	 * Gets the CaseAddService business service.
	 * @return The service.
	 */
	public CaseAddService getCaseAddService()
	{
		return (CaseAddService)getService("caseAddService");
	}

	/**
	 * Returns the PlanInfo business object.
	 * @return the PlanInfo business object.
	 * @see #setPlanInfo
	 */
	public PlanInfo getPlanInfo()
	{
		return planInfo;
	}
	
	/**
	 * Sets the PlanInfo business object.
	 * @param planInfo the new value for the PlanInfo business object.
	 * @see #getPlanInfo
	 */
	public void setPlanInfo(PlanInfo planInfo)
	{
		this.planInfo = planInfo;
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
	 * Returns the BillingIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BillingIndicator presentation only field.
	 * @see #setBillingIndicator
	 */
	public boolean getBillingIndicator()
	{
		return billingIndicator;
	}
		
	/**
	 * Sets the BillingIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BillingIndicator presentation only field.
	 * @see #getBillingIndicator
	 */
	public void setBillingIndicator(boolean value)
	{
		billingIndicator = value;
	}

	/**
	 * Returns the SpecialCaseIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SpecialCaseIndicator presentation only field.
	 * @see #setSpecialCaseIndicator
	 */
	public boolean getSpecialCaseIndicator()
	{
		return specialCaseIndicator;
	}
		
	/**
	 * Sets the SpecialCaseIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SpecialCaseIndicator presentation only field.
	 * @see #getSpecialCaseIndicator
	 */
	public void setSpecialCaseIndicator(boolean value)
	{
		specialCaseIndicator = value;
	}

	/**
	 * Returns the PreferredProducer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PreferredProducer presentation only field.
	 * @see #setPreferredProducer
	 */
	public boolean getPreferredProducer()
	{
		return preferredProducer;
	}
		
	/**
	 * Sets the PreferredProducer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PreferredProducer presentation only field.
	 * @see #getPreferredProducer
	 */
	public void setPreferredProducer(boolean value)
	{
		preferredProducer = value;
	}


	/**
	 * Build list of choices for planInfoCommissionOptionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanInfoCommissionOptionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanInfo(), "commissionOptionCode", getPlanInfo().getCommissionOptionCode());
	}
	

	/**
	 * Build list of choices for planInfoGroupParticipantInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanInfoGroupParticipantIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanInfo(), "groupParticipantInd", getPlanInfo().getGroupParticipantInd());
	}
	

	/**
	 * Build list of choices for planInfoPlanDurDef.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanInfoPlanDurDefOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanInfo(), "planDurDef", getPlanInfo().getPlanDurDef());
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
	 * Invoke the business service to perform the add.
	 * @return The JSF navigation ID to forward to.  Returns 'failure' on 
	 * error, and 'success' on success.
	 */
	public String add() {
		
		// delegate to business service for add processing
 		try {
 			ServiceParam param = buildServiceParam();
 			
			getCaseAddService().add(param, planInfo);

			// transaction processed successfully
			setSuccessful(true);
			setFieldChangeInd(false);

			FacesUtils.addInfoMessage(baseErrorUtil.getMessage("transaction_successful"));
	 	} catch (BusinessException e) {
	 		FacesUtils.addErrorMessages(e);
            saveMessages();
	 		return "failure";
		} catch (Exception e) {
			e.printStackTrace();
			
	 		FacesUtils.addErrorMessage(baseErrorUtil.getMessage("transaction_error", e.getMessage()));
            saveMessages();
			return "failure";
		}
 		
		return "success";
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