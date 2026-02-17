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
import com.csc.fsg.life.pplus.policy.bo.PlanInfoIndex;
import com.csc.fsg.life.pplus.policy.bo.PlanInfoIndexPlanInformation;



// business services
import com.csc.fsg.life.pplus.arch.service.CaseInfoService;

/**
 * Basic backing bean for the CaseInfo event.
 */
public class CaseInfoBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "policy.case.maintenance";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** PlanInfoIndex Business Object. */
	protected PlanInfoIndex planInfoIndex;
	
	/** PlanInfo Business Object. */
	protected PlanInfo planInfo;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property segment. */
	protected String segment;

	/** Non-Business Object field for property changeEffDate. */
	protected Date changeEffDate;

	/** Non-Business Object field for property advanceIndicator. */
	protected boolean advanceIndicator;

	/** Non-Business Object field for property preferredProducer. */
	protected boolean preferredProducer;

	/** Non-Business Object field for property specialCaseIndicator. */
	protected boolean specialCaseIndicator;

	/** Non-Business Object field for property billingIndicator. */
	protected boolean billingIndicator;

	/** Non-Business Object field for property planUsedByPcr. */
	protected String planUsedByPcr;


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
		
		planInfoIndex = (PlanInfoIndex)initObject(planInfoIndex, PlanInfoIndex.class);
		planInfo = (PlanInfo)initObject(planInfo, PlanInfo.class);

		setInitialized(true);	
	}

	/**
	 * Gets the CaseInfoService business service.
	 * @return The service.
	 */
	public CaseInfoService getCaseInfoService()
	{
		return (CaseInfoService)getService("caseInfoService");
	}

	/**
	 * Returns the PlanInfoIndex business object.
	 * @return the PlanInfoIndex business object.
	 * @see #setPlanInfoIndex
	 */
	public PlanInfoIndex getPlanInfoIndex()
	{
		return planInfoIndex;
	}
	
	/**
	 * Sets the PlanInfoIndex business object.
	 * @param planInfoIndex the new value for the PlanInfoIndex business object.
	 * @see #getPlanInfoIndex
	 */
	public void setPlanInfoIndex(PlanInfoIndex planInfoIndex)
	{
		this.planInfoIndex = planInfoIndex;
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
	 * Returns the Segment presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Segment presentation only field.
	 * @see #setSegment
	 */
	public String getSegment()
	{
		return segment;
	}
		
	/**
	 * Sets the Segment presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Segment presentation only field.
	 * @see #getSegment
	 */
	public void setSegment(String value)
	{
		segment = value;
	}

	/**
	 * Returns the ChangeEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ChangeEffDate presentation only field.
	 * @see #setChangeEffDate
	 */
	public Date getChangeEffDate()
	{
		return changeEffDate;
	}
		
	/**
	 * Sets the ChangeEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ChangeEffDate presentation only field.
	 * @see #getChangeEffDate
	 */
	public void setChangeEffDate(Date value)
	{
		changeEffDate = value;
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
	 * Returns the PlanUsedByPcr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanUsedByPcr presentation only field.
	 * @see #setPlanUsedByPcr
	 */
	public String getPlanUsedByPcr()
	{
		return planUsedByPcr;
	}
		
	/**
	 * Sets the PlanUsedByPcr presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanUsedByPcr presentation only field.
	 * @see #getPlanUsedByPcr
	 */
	public void setPlanUsedByPcr(String value)
	{
		planUsedByPcr = value;
	}



	/**
	 * Selected rows for planInfoIndexPlanInformation table.
	 */
	private String planInfoIndexPlanInformationSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PlanInfoIndexPlanInformation table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPlanInfoIndexPlanInformationSelectedRows
	 */
	public String getPlanInfoIndexPlanInformationSelectedRows()
	{
		return planInfoIndexPlanInformationSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void planInfoIndexPlanInformationClearSelectedRows(ActionEvent e)	
	{
		planInfoIndexPlanInformationSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PlanInfoIndexPlanInformation table. 
	 * @param value the new selected rows.
	 * @see #getPlanInfoIndexPlanInformationSelectedRows
	 */
	public void setPlanInfoIndexPlanInformationSelectedRows(String value)
	{
		planInfoIndexPlanInformationSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table planInfoIndexPlanInformation.
	 * @return the selected object from table planInfoIndexPlanInformation.
	 */
	protected PlanInfoIndexPlanInformation getPlanInfoIndexPlanInformationSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPlanInfoIndexPlanInformationSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PlanInfoIndexPlanInformation)planInfoIndexPlanInformationTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for planInfoIndexPlanInformation table.
	 */
	protected SortHelper planInfoIndexPlanInformationSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PlanInfoIndexPlanInformation table.
	 * @return the SortHelper object for the PlanInfoIndexPlanInformation table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPlanInfoIndexPlanInformationSorter()
	{
		return planInfoIndexPlanInformationSorter;
	}
	
	/**
	 * Data model for planInfoIndexPlanInformation table.
	 */
	protected List planInfoIndexPlanInformationTableModel = null;

    /**
	 * Returns the data model for the planInfoIndexPlanInformation table.
	 * @return the data model for the planInfoIndexPlanInformation table.
	 */
	public List getPlanInfoIndexPlanInformationTableModel()
	{	
		List valuesBO = getPlanInfoIndex().getPlanInfoIndexPlanInformation();

		// Build a new list so sorting doesn't affect business object.
		planInfoIndexPlanInformationTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			planInfoIndexPlanInformationTableModel.add(valuesBO.get(i));
		}

		// Sort list
		planInfoIndexPlanInformationSorter.sort(planInfoIndexPlanInformationTableModel);

		return planInfoIndexPlanInformationTableModel;
	}
	

	/**
	 * Build list of choices for segment.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSegmentOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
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
	 * Build list of choices for planInfoTermReasonCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanInfoTermReasonCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanInfo(), "termReasonCode", getPlanInfo().getTermReasonCode());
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
	 * Build list of choices for planInfoGroupParticipantInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPlanInfoGroupParticipantIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPlanInfo(), "groupParticipantInd", getPlanInfo().getGroupParticipantInd());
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