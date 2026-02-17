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
import com.csc.fsg.life.pplus.policy.bo.PolicyCoverageInq;
import com.csc.fsg.life.pplus.policy.bo.PolicyCoverageInqCoverageIoArea;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyCoverageService;

/**
 * Basic backing bean for the PolicyCoverage event.
 */
public class PolicyCoverageBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "policy.maintenance.policycoverage";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** PolicyCoverageInq Business Object. */
	protected PolicyCoverageInq policyCoverageInq;
	
	/** PolicyCoverageInqCoverageIoArea Business Object. */
	protected PolicyCoverageInqCoverageIoArea policyCoverageInqCoverageIoArea;
	
	/** Non-Business Object field for property savingCompanyCodeForCoverageScreen. */
	protected String savingCompanyCodeForCoverageScreen;

	/** Non-Business Object field for property planName. */
	protected String planName;

	/** Non-Business Object field for property statusCode. */
	protected String statusCode;

	/** Non-Business Object field for property duration. */
	protected String duration;

	/** Non-Business Object field for property targetPremium. */
	protected String targetPremium;

	/** Non-Business Object field for property annualPremium. */
	protected String annualPremium;

	/** Non-Business Object field for property coverageQualifer. */
	protected String coverageQualifer;

	/** Non-Business Object field for property commissionOptionCode. */
	protected String commissionOptionCode;

	/** Non-Business Object field for property firstYrDepositTotalDeposit. */
	protected Double firstYrDepositTotalDeposit;

	/** Non-Business Object field for property renewalDepositTotalDeposit. */
	protected Double renewalDepositTotalDeposit;

	/** Non-Business Object field for property firstYrDepositTotalCategoryDep. */
	protected Double firstYrDepositTotalCategoryDep;

	/** Non-Business Object field for property renewalDepositTotalCategoryDep. */
	protected Double renewalDepositTotalCategoryDep;

	/** Non-Business Object field for property standardDeposit. */
	protected Double standardDeposit;

	/** Non-Business Object field for property specialClassCode. */
	protected String specialClassCode;

	/** Non-Business Object field for property flatExtraCommissionCode. */
	protected String flatExtraCommissionCode;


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
		
		policyCoverageInq = (PolicyCoverageInq)initObject(policyCoverageInq, PolicyCoverageInq.class);
		policyCoverageInqCoverageIoArea = (PolicyCoverageInqCoverageIoArea)initObject(policyCoverageInqCoverageIoArea, PolicyCoverageInqCoverageIoArea.class);

		
		// Presentation only default values
		commissionOptionCode = SelectHelper.getDefaultValue(getUserContext(), "CommOptionCode");
		setInitialized(true);	
	}

	/**
	 * Gets the PolicyCoverageService business service.
	 * @return The service.
	 */
	public PolicyCoverageService getPolicyCoverageService()
	{
		return (PolicyCoverageService)getService("policyCoverageService");
	}

	/**
	 * Returns the PolicyCoverageInq business object.
	 * @return the PolicyCoverageInq business object.
	 * @see #setPolicyCoverageInq
	 */
	public PolicyCoverageInq getPolicyCoverageInq()
	{
		return policyCoverageInq;
	}
	
	/**
	 * Sets the PolicyCoverageInq business object.
	 * @param policyCoverageInq the new value for the PolicyCoverageInq business object.
	 * @see #getPolicyCoverageInq
	 */
	public void setPolicyCoverageInq(PolicyCoverageInq policyCoverageInq)
	{
		this.policyCoverageInq = policyCoverageInq;
	}

	/**
	 * Returns the PolicyCoverageInqCoverageIoArea business object.
	 * @return the PolicyCoverageInqCoverageIoArea business object.
	 * @see #setPolicyCoverageInqCoverageIoArea
	 */
	public PolicyCoverageInqCoverageIoArea getPolicyCoverageInqCoverageIoArea()
	{
		return policyCoverageInqCoverageIoArea;
	}
	
	/**
	 * Sets the PolicyCoverageInqCoverageIoArea business object.
	 * @param policyCoverageInqCoverageIoArea the new value for the PolicyCoverageInqCoverageIoArea business object.
	 * @see #getPolicyCoverageInqCoverageIoArea
	 */
	public void setPolicyCoverageInqCoverageIoArea(PolicyCoverageInqCoverageIoArea policyCoverageInqCoverageIoArea)
	{
		this.policyCoverageInqCoverageIoArea = policyCoverageInqCoverageIoArea;
	}

	/**
	 * Returns the SavingCompanyCodeForCoverageScreen presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SavingCompanyCodeForCoverageScreen presentation only field.
	 * @see #setSavingCompanyCodeForCoverageScreen
	 */
	public String getSavingCompanyCodeForCoverageScreen()
	{
		return savingCompanyCodeForCoverageScreen;
	}
		
	/**
	 * Sets the SavingCompanyCodeForCoverageScreen presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SavingCompanyCodeForCoverageScreen presentation only field.
	 * @see #getSavingCompanyCodeForCoverageScreen
	 */
	public void setSavingCompanyCodeForCoverageScreen(String value)
	{
		savingCompanyCodeForCoverageScreen = value;
	}

	/**
	 * Returns the PlanName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PlanName presentation only field.
	 * @see #setPlanName
	 */
	public String getPlanName()
	{
		return planName;
	}
		
	/**
	 * Sets the PlanName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PlanName presentation only field.
	 * @see #getPlanName
	 */
	public void setPlanName(String value)
	{
		planName = value;
	}

	/**
	 * Returns the StatusCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatusCode presentation only field.
	 * @see #setStatusCode
	 */
	public String getStatusCode()
	{
		return statusCode;
	}
		
	/**
	 * Sets the StatusCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatusCode presentation only field.
	 * @see #getStatusCode
	 */
	public void setStatusCode(String value)
	{
		statusCode = value;
	}

	/**
	 * Returns the Duration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Duration presentation only field.
	 * @see #setDuration
	 */
	public String getDuration()
	{
		return duration;
	}
		
	/**
	 * Sets the Duration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Duration presentation only field.
	 * @see #getDuration
	 */
	public void setDuration(String value)
	{
		duration = value;
	}

	/**
	 * Returns the TargetPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TargetPremium presentation only field.
	 * @see #setTargetPremium
	 */
	public String getTargetPremium()
	{
		return targetPremium;
	}
		
	/**
	 * Sets the TargetPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TargetPremium presentation only field.
	 * @see #getTargetPremium
	 */
	public void setTargetPremium(String value)
	{
		targetPremium = value;
	}

	/**
	 * Returns the AnnualPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AnnualPremium presentation only field.
	 * @see #setAnnualPremium
	 */
	public String getAnnualPremium()
	{
		return annualPremium;
	}
		
	/**
	 * Sets the AnnualPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AnnualPremium presentation only field.
	 * @see #getAnnualPremium
	 */
	public void setAnnualPremium(String value)
	{
		annualPremium = value;
	}

	/**
	 * Returns the CoverageQualifer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CoverageQualifer presentation only field.
	 * @see #setCoverageQualifer
	 */
	public String getCoverageQualifer()
	{
		return coverageQualifer;
	}
		
	/**
	 * Sets the CoverageQualifer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CoverageQualifer presentation only field.
	 * @see #getCoverageQualifer
	 */
	public void setCoverageQualifer(String value)
	{
		coverageQualifer = value;
	}

	/**
	 * Returns the CommissionOptionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionOptionCode presentation only field.
	 * @see #setCommissionOptionCode
	 */
	public String getCommissionOptionCode()
	{
		return commissionOptionCode;
	}
		
	/**
	 * Sets the CommissionOptionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionOptionCode presentation only field.
	 * @see #getCommissionOptionCode
	 */
	public void setCommissionOptionCode(String value)
	{
		commissionOptionCode = value;
	}

	/**
	 * Returns the FirstYrDepositTotalDeposit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FirstYrDepositTotalDeposit presentation only field.
	 * @see #setFirstYrDepositTotalDeposit
	 */
	public Double getFirstYrDepositTotalDeposit()
	{
		return firstYrDepositTotalDeposit;
	}
		
	/**
	 * Sets the FirstYrDepositTotalDeposit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FirstYrDepositTotalDeposit presentation only field.
	 * @see #getFirstYrDepositTotalDeposit
	 */
	public void setFirstYrDepositTotalDeposit(Double value)
	{
		firstYrDepositTotalDeposit = value;
	}

	/**
	 * Returns the RenewalDepositTotalDeposit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewalDepositTotalDeposit presentation only field.
	 * @see #setRenewalDepositTotalDeposit
	 */
	public Double getRenewalDepositTotalDeposit()
	{
		return renewalDepositTotalDeposit;
	}
		
	/**
	 * Sets the RenewalDepositTotalDeposit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewalDepositTotalDeposit presentation only field.
	 * @see #getRenewalDepositTotalDeposit
	 */
	public void setRenewalDepositTotalDeposit(Double value)
	{
		renewalDepositTotalDeposit = value;
	}

	/**
	 * Returns the FirstYrDepositTotalCategoryDep presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FirstYrDepositTotalCategoryDep presentation only field.
	 * @see #setFirstYrDepositTotalCategoryDep
	 */
	public Double getFirstYrDepositTotalCategoryDep()
	{
		return firstYrDepositTotalCategoryDep;
	}
		
	/**
	 * Sets the FirstYrDepositTotalCategoryDep presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FirstYrDepositTotalCategoryDep presentation only field.
	 * @see #getFirstYrDepositTotalCategoryDep
	 */
	public void setFirstYrDepositTotalCategoryDep(Double value)
	{
		firstYrDepositTotalCategoryDep = value;
	}

	/**
	 * Returns the RenewalDepositTotalCategoryDep presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewalDepositTotalCategoryDep presentation only field.
	 * @see #setRenewalDepositTotalCategoryDep
	 */
	public Double getRenewalDepositTotalCategoryDep()
	{
		return renewalDepositTotalCategoryDep;
	}
		
	/**
	 * Sets the RenewalDepositTotalCategoryDep presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewalDepositTotalCategoryDep presentation only field.
	 * @see #getRenewalDepositTotalCategoryDep
	 */
	public void setRenewalDepositTotalCategoryDep(Double value)
	{
		renewalDepositTotalCategoryDep = value;
	}

	/**
	 * Returns the StandardDeposit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StandardDeposit presentation only field.
	 * @see #setStandardDeposit
	 */
	public Double getStandardDeposit()
	{
		return standardDeposit;
	}
		
	/**
	 * Sets the StandardDeposit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StandardDeposit presentation only field.
	 * @see #getStandardDeposit
	 */
	public void setStandardDeposit(Double value)
	{
		standardDeposit = value;
	}

	/**
	 * Returns the SpecialClassCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SpecialClassCode presentation only field.
	 * @see #setSpecialClassCode
	 */
	public String getSpecialClassCode()
	{
		return specialClassCode;
	}
		
	/**
	 * Sets the SpecialClassCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SpecialClassCode presentation only field.
	 * @see #getSpecialClassCode
	 */
	public void setSpecialClassCode(String value)
	{
		specialClassCode = value;
	}

	/**
	 * Returns the FlatExtraCommissionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FlatExtraCommissionCode presentation only field.
	 * @see #setFlatExtraCommissionCode
	 */
	public String getFlatExtraCommissionCode()
	{
		return flatExtraCommissionCode;
	}
		
	/**
	 * Sets the FlatExtraCommissionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FlatExtraCommissionCode presentation only field.
	 * @see #getFlatExtraCommissionCode
	 */
	public void setFlatExtraCommissionCode(String value)
	{
		flatExtraCommissionCode = value;
	}



	/**
	 * Selected rows for policyCoverageInqCoverageIoArea table.
	 */
	private String policyCoverageInqCoverageIoAreaSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolicyCoverageInqCoverageIoArea table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolicyCoverageInqCoverageIoAreaSelectedRows
	 */
	public String getPolicyCoverageInqCoverageIoAreaSelectedRows()
	{
		return policyCoverageInqCoverageIoAreaSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void policyCoverageInqCoverageIoAreaClearSelectedRows(ActionEvent e)	
	{
		policyCoverageInqCoverageIoAreaSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolicyCoverageInqCoverageIoArea table. 
	 * @param value the new selected rows.
	 * @see #getPolicyCoverageInqCoverageIoAreaSelectedRows
	 */
	public void setPolicyCoverageInqCoverageIoAreaSelectedRows(String value)
	{
		policyCoverageInqCoverageIoAreaSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table policyCoverageInqCoverageIoArea.
	 * @return the selected object from table policyCoverageInqCoverageIoArea.
	 */
	protected PolicyCoverageInqCoverageIoArea getPolicyCoverageInqCoverageIoAreaSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolicyCoverageInqCoverageIoAreaSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolicyCoverageInqCoverageIoArea)policyCoverageInqCoverageIoAreaTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable policyCoverageInqCoverageIoAreaData;
    
    public HtmlDataTable getPolicyCoverageInqCoverageIoAreaData()
    {
        return policyCoverageInqCoverageIoAreaData;
    }
    
    public void setPolicyCoverageInqCoverageIoAreaData(HtmlDataTable policyCoverageInqCoverageIoAreaData)
    {
        this.policyCoverageInqCoverageIoAreaData = policyCoverageInqCoverageIoAreaData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void policyCoverageInqCoverageIoAreaDataClearSelectedPage()
    {
    	if (policyCoverageInqCoverageIoAreaData != null)
    	policyCoverageInqCoverageIoAreaData.setFirst(0);
    }
    
    private transient HtmlDataScroller policyCoverageInqCoverageIoAreaDataScroller;
    
    public HtmlDataScroller getPolicyCoverageInqCoverageIoAreaDataScroller()
    {
        return policyCoverageInqCoverageIoAreaDataScroller;
    }
    
    public void setPolicyCoverageInqCoverageIoAreaDataScroller(HtmlDataScroller policyCoverageInqCoverageIoAreaDataScroller)
    {
        this.policyCoverageInqCoverageIoAreaDataScroller = policyCoverageInqCoverageIoAreaDataScroller;
    }
    
    /**
     *	Set the PolicyCoverageInqCoverageIoAreaDataScroller to the last page.
     */
    public void setPolicyCoverageInqCoverageIoAreaDataScrollerToLastPage()
    {
		int rows = policyCoverageInqCoverageIoAreaDataScroller.getRows();
		int pageCount = policyCoverageInqCoverageIoAreaDataScroller.getPageCount();
		policyCoverageInqCoverageIoAreaData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for policyCoverageInqCoverageIoArea table.
	 */
	protected SortHelper policyCoverageInqCoverageIoAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolicyCoverageInqCoverageIoArea table.
	 * @return the SortHelper object for the PolicyCoverageInqCoverageIoArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolicyCoverageInqCoverageIoAreaSorter()
	{
		return policyCoverageInqCoverageIoAreaSorter;
	}
	
	/**
	 * Data model for policyCoverageInqCoverageIoArea table.
	 */
	protected List policyCoverageInqCoverageIoAreaTableModel = null;

    /**
	 * Returns the data model for the policyCoverageInqCoverageIoArea table.
	 * @return the data model for the policyCoverageInqCoverageIoArea table.
	 */
	public List getPolicyCoverageInqCoverageIoAreaTableModel()
	{	
		List valuesBO = getPolicyCoverageInq().getPolicyCoverageInqCoverageIoArea();

		// Build a new list so sorting doesn't affect business object.
		policyCoverageInqCoverageIoAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			policyCoverageInqCoverageIoAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		policyCoverageInqCoverageIoAreaSorter.sort(policyCoverageInqCoverageIoAreaTableModel);

		return policyCoverageInqCoverageIoAreaTableModel;
	}
	

	/**
	 * Build list of choices for policyCoverageInqCoverageIoAreaCommissionOptionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPolicyCoverageInqCoverageIoAreaCommissionOptionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CommOptionCode");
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