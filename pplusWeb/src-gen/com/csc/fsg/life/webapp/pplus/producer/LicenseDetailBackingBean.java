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
import com.csc.fsg.life.pplus.producer.bo.License;
import com.csc.fsg.life.pplus.producer.bo.LicenseCtyStrmData;
import com.csc.fsg.life.pplus.producer.bo.LicenseMain;
import com.csc.fsg.life.pplus.producer.bo.LicenseMainLicenseSegData;



// business services
import com.csc.fsg.life.pplus.arch.service.LicenseDetailService;

/**
 * Basic backing bean for the LicenseDetail event.
 */
public class LicenseDetailBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.maintenance.license";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** LicenseMain Business Object. */
	protected LicenseMain licenseMain;
	
	/** License Business Object. */
	protected License license;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property duplicateLicNumber. */
	protected String duplicateLicNumber;

	/** Non-Business Object field for property defaultFinraLicenseDate. */
	protected Date defaultFinraLicenseDate;

	/** Non-Business Object field for property residentInd. */
	protected boolean residentInd;

	/** Non-Business Object field for property stateCode. */
	protected String stateCode;

	/** Non-Business Object field for property licenseType. */
	protected String licenseType;

	/** Non-Business Object field for property statutoryCompanyCode. */
	protected String statutoryCompanyCode;

	/** Non-Business Object field for property licenseNumber. */
	protected String licenseNumber;

	/** Non-Business Object field for property countyLicenseDisplayMode. */
	protected String countyLicenseDisplayMode;

	/** Non-Business Object field for property countyCode. */
	protected String countyCode;

	/** Non-Business Object field for property countyLicnStatus. */
	protected String countyLicnStatus;

	/** Non-Business Object field for property countyLicnEffDate. */
	protected Date countyLicnEffDate;

	/** Non-Business Object field for property countyLicnTermDate. */
	protected Date countyLicnTermDate;

	/** Non-Business Object field for property countyLicnTermReason. */
	protected String countyLicnTermReason;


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
		
		licenseMain = (LicenseMain)initObject(licenseMain, LicenseMain.class);
		license = (License)initObject(license, License.class);

		
		// Presentation only default values
		stateCode = SelectHelper.getDefaultValue(getUserContext(), "LicenseStateCode");
		licenseType = SelectHelper.getDefaultValue(getUserContext(), "LicenseType");
		statutoryCompanyCode = SelectHelper.getDefaultValue(getUserContext(), "StatCompanyCode");
		countyCode = SelectHelper.getDefaultValue(getUserContext(), "IssueCounty");
		countyLicnStatus = SelectHelper.getDefaultValue(getUserContext(), "LicenseStatus");
		countyLicnTermReason = SelectHelper.getDefaultValue(getUserContext(), "TerminationReason");
		setInitialized(true);	
	}

	/**
	 * Gets the LicenseDetailService business service.
	 * @return The service.
	 */
	public LicenseDetailService getLicenseDetailService()
	{
		return (LicenseDetailService)getService("licenseDetailService");
	}

	/**
	 * Returns the LicenseMain business object.
	 * @return the LicenseMain business object.
	 * @see #setLicenseMain
	 */
	public LicenseMain getLicenseMain()
	{
		return licenseMain;
	}
	
	/**
	 * Sets the LicenseMain business object.
	 * @param licenseMain the new value for the LicenseMain business object.
	 * @see #getLicenseMain
	 */
	public void setLicenseMain(LicenseMain licenseMain)
	{
		this.licenseMain = licenseMain;
	}

	/**
	 * Returns the License business object.
	 * @return the License business object.
	 * @see #setLicense
	 */
	public License getLicense()
	{
		return license;
	}
	
	/**
	 * Sets the License business object.
	 * @param license the new value for the License business object.
	 * @see #getLicense
	 */
	public void setLicense(License license)
	{
		this.license = license;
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
	 * Returns the DuplicateLicNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DuplicateLicNumber presentation only field.
	 * @see #setDuplicateLicNumber
	 */
	public String getDuplicateLicNumber()
	{
		return duplicateLicNumber;
	}
		
	/**
	 * Sets the DuplicateLicNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DuplicateLicNumber presentation only field.
	 * @see #getDuplicateLicNumber
	 */
	public void setDuplicateLicNumber(String value)
	{
		duplicateLicNumber = value;
	}

	/**
	 * Returns the DefaultFinraLicenseDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DefaultFinraLicenseDate presentation only field.
	 * @see #setDefaultFinraLicenseDate
	 */
	public Date getDefaultFinraLicenseDate()
	{
		return defaultFinraLicenseDate;
	}
		
	/**
	 * Sets the DefaultFinraLicenseDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DefaultFinraLicenseDate presentation only field.
	 * @see #getDefaultFinraLicenseDate
	 */
	public void setDefaultFinraLicenseDate(Date value)
	{
		defaultFinraLicenseDate = value;
	}

	/**
	 * Returns the ResidentInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ResidentInd presentation only field.
	 * @see #setResidentInd
	 */
	public boolean getResidentInd()
	{
		return residentInd;
	}
		
	/**
	 * Sets the ResidentInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ResidentInd presentation only field.
	 * @see #getResidentInd
	 */
	public void setResidentInd(boolean value)
	{
		residentInd = value;
	}

	/**
	 * Returns the StateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StateCode presentation only field.
	 * @see #setStateCode
	 */
	public String getStateCode()
	{
		return stateCode;
	}
		
	/**
	 * Sets the StateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StateCode presentation only field.
	 * @see #getStateCode
	 */
	public void setStateCode(String value)
	{
		stateCode = value;
	}

	/**
	 * Returns the LicenseType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LicenseType presentation only field.
	 * @see #setLicenseType
	 */
	public String getLicenseType()
	{
		return licenseType;
	}
		
	/**
	 * Sets the LicenseType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LicenseType presentation only field.
	 * @see #getLicenseType
	 */
	public void setLicenseType(String value)
	{
		licenseType = value;
	}

	/**
	 * Returns the StatutoryCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatutoryCompanyCode presentation only field.
	 * @see #setStatutoryCompanyCode
	 */
	public String getStatutoryCompanyCode()
	{
		return statutoryCompanyCode;
	}
		
	/**
	 * Sets the StatutoryCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatutoryCompanyCode presentation only field.
	 * @see #getStatutoryCompanyCode
	 */
	public void setStatutoryCompanyCode(String value)
	{
		statutoryCompanyCode = value;
	}

	/**
	 * Returns the LicenseNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LicenseNumber presentation only field.
	 * @see #setLicenseNumber
	 */
	public String getLicenseNumber()
	{
		return licenseNumber;
	}
		
	/**
	 * Sets the LicenseNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LicenseNumber presentation only field.
	 * @see #getLicenseNumber
	 */
	public void setLicenseNumber(String value)
	{
		licenseNumber = value;
	}

	/**
	 * Returns the CountyLicenseDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CountyLicenseDisplayMode presentation only field.
	 * @see #setCountyLicenseDisplayMode
	 */
	public String getCountyLicenseDisplayMode()
	{
		return countyLicenseDisplayMode;
	}
		
	/**
	 * Sets the CountyLicenseDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CountyLicenseDisplayMode presentation only field.
	 * @see #getCountyLicenseDisplayMode
	 */
	public void setCountyLicenseDisplayMode(String value)
	{
		countyLicenseDisplayMode = value;
	}

	/**
	 * Returns the CountyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CountyCode presentation only field.
	 * @see #setCountyCode
	 */
	public String getCountyCode()
	{
		return countyCode;
	}
		
	/**
	 * Sets the CountyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CountyCode presentation only field.
	 * @see #getCountyCode
	 */
	public void setCountyCode(String value)
	{
		countyCode = value;
	}

	/**
	 * Returns the CountyLicnStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CountyLicnStatus presentation only field.
	 * @see #setCountyLicnStatus
	 */
	public String getCountyLicnStatus()
	{
		return countyLicnStatus;
	}
		
	/**
	 * Sets the CountyLicnStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CountyLicnStatus presentation only field.
	 * @see #getCountyLicnStatus
	 */
	public void setCountyLicnStatus(String value)
	{
		countyLicnStatus = value;
	}

	/**
	 * Returns the CountyLicnEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CountyLicnEffDate presentation only field.
	 * @see #setCountyLicnEffDate
	 */
	public Date getCountyLicnEffDate()
	{
		return countyLicnEffDate;
	}
		
	/**
	 * Sets the CountyLicnEffDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CountyLicnEffDate presentation only field.
	 * @see #getCountyLicnEffDate
	 */
	public void setCountyLicnEffDate(Date value)
	{
		countyLicnEffDate = value;
	}

	/**
	 * Returns the CountyLicnTermDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CountyLicnTermDate presentation only field.
	 * @see #setCountyLicnTermDate
	 */
	public Date getCountyLicnTermDate()
	{
		return countyLicnTermDate;
	}
		
	/**
	 * Sets the CountyLicnTermDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CountyLicnTermDate presentation only field.
	 * @see #getCountyLicnTermDate
	 */
	public void setCountyLicnTermDate(Date value)
	{
		countyLicnTermDate = value;
	}

	/**
	 * Returns the CountyLicnTermReason presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CountyLicnTermReason presentation only field.
	 * @see #setCountyLicnTermReason
	 */
	public String getCountyLicnTermReason()
	{
		return countyLicnTermReason;
	}
		
	/**
	 * Sets the CountyLicnTermReason presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CountyLicnTermReason presentation only field.
	 * @see #getCountyLicnTermReason
	 */
	public void setCountyLicnTermReason(String value)
	{
		countyLicnTermReason = value;
	}



	/**
	 * Selected rows for licenseMainLicenseSegData table.
	 */
	private String licenseMainLicenseSegDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the LicenseMainLicenseSegData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setLicenseMainLicenseSegDataSelectedRows
	 */
	public String getLicenseMainLicenseSegDataSelectedRows()
	{
		return licenseMainLicenseSegDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void licenseMainLicenseSegDataClearSelectedRows(ActionEvent e)	
	{
		licenseMainLicenseSegDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the LicenseMainLicenseSegData table. 
	 * @param value the new selected rows.
	 * @see #getLicenseMainLicenseSegDataSelectedRows
	 */
	public void setLicenseMainLicenseSegDataSelectedRows(String value)
	{
		licenseMainLicenseSegDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table licenseMainLicenseSegData.
	 * @return the selected object from table licenseMainLicenseSegData.
	 */
	protected LicenseMainLicenseSegData getLicenseMainLicenseSegDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getLicenseMainLicenseSegDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (LicenseMainLicenseSegData)licenseMainLicenseSegDataTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable licenseMainLicenseSegDataData;
    
    public HtmlDataTable getLicenseMainLicenseSegDataData()
    {
        return licenseMainLicenseSegDataData;
    }
    
    public void setLicenseMainLicenseSegDataData(HtmlDataTable licenseMainLicenseSegDataData)
    {
        this.licenseMainLicenseSegDataData = licenseMainLicenseSegDataData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void licenseMainLicenseSegDataDataClearSelectedPage()
    {
    	if (licenseMainLicenseSegDataData != null)
    	licenseMainLicenseSegDataData.setFirst(0);
    }
    
    private transient HtmlDataScroller licenseMainLicenseSegDataDataScroller;
    
    public HtmlDataScroller getLicenseMainLicenseSegDataDataScroller()
    {
        return licenseMainLicenseSegDataDataScroller;
    }
    
    public void setLicenseMainLicenseSegDataDataScroller(HtmlDataScroller licenseMainLicenseSegDataDataScroller)
    {
        this.licenseMainLicenseSegDataDataScroller = licenseMainLicenseSegDataDataScroller;
    }
    
    /**
     *	Set the LicenseMainLicenseSegDataDataScroller to the last page.
     */
    public void setLicenseMainLicenseSegDataDataScrollerToLastPage()
    {
		int rows = licenseMainLicenseSegDataDataScroller.getRows();
		int pageCount = licenseMainLicenseSegDataDataScroller.getPageCount();
		licenseMainLicenseSegDataData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for licenseMainLicenseSegData table.
	 */
	protected SortHelper licenseMainLicenseSegDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the LicenseMainLicenseSegData table.
	 * @return the SortHelper object for the LicenseMainLicenseSegData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getLicenseMainLicenseSegDataSorter()
	{
		return licenseMainLicenseSegDataSorter;
	}
	
	/**
	 * Data model for licenseMainLicenseSegData table.
	 */
	protected List licenseMainLicenseSegDataTableModel = null;

    /**
	 * Returns the data model for the licenseMainLicenseSegData table.
	 * @return the data model for the licenseMainLicenseSegData table.
	 */
	public List getLicenseMainLicenseSegDataTableModel()
	{	
		List valuesBO = getLicenseMain().getLicenseMainLicenseSegData();

		// Build a new list so sorting doesn't affect business object.
		licenseMainLicenseSegDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			licenseMainLicenseSegDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		licenseMainLicenseSegDataSorter.sort(licenseMainLicenseSegDataTableModel);

		return licenseMainLicenseSegDataTableModel;
	}
	


	/**
	 * Selected rows for licenseCtyStrmData table.
	 */
	private String licenseCtyStrmDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the LicenseCtyStrmData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setLicenseCtyStrmDataSelectedRows
	 */
	public String getLicenseCtyStrmDataSelectedRows()
	{
		return licenseCtyStrmDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void licenseCtyStrmDataClearSelectedRows(ActionEvent e)	
	{
		licenseCtyStrmDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the LicenseCtyStrmData table. 
	 * @param value the new selected rows.
	 * @see #getLicenseCtyStrmDataSelectedRows
	 */
	public void setLicenseCtyStrmDataSelectedRows(String value)
	{
		licenseCtyStrmDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table licenseCtyStrmData.
	 * @return the selected object from table licenseCtyStrmData.
	 */
	protected LicenseCtyStrmData getLicenseCtyStrmDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getLicenseCtyStrmDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (LicenseCtyStrmData)licenseCtyStrmDataTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable licenseCtyStrmDataData;
    
    public HtmlDataTable getLicenseCtyStrmDataData()
    {
        return licenseCtyStrmDataData;
    }
    
    public void setLicenseCtyStrmDataData(HtmlDataTable licenseCtyStrmDataData)
    {
        this.licenseCtyStrmDataData = licenseCtyStrmDataData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void licenseCtyStrmDataDataClearSelectedPage()
    {
    	if (licenseCtyStrmDataData != null)
    	licenseCtyStrmDataData.setFirst(0);
    }
    
    private transient HtmlDataScroller licenseCtyStrmDataDataScroller;
    
    public HtmlDataScroller getLicenseCtyStrmDataDataScroller()
    {
        return licenseCtyStrmDataDataScroller;
    }
    
    public void setLicenseCtyStrmDataDataScroller(HtmlDataScroller licenseCtyStrmDataDataScroller)
    {
        this.licenseCtyStrmDataDataScroller = licenseCtyStrmDataDataScroller;
    }
    
    /**
     *	Set the LicenseCtyStrmDataDataScroller to the last page.
     */
    public void setLicenseCtyStrmDataDataScrollerToLastPage()
    {
		int rows = licenseCtyStrmDataDataScroller.getRows();
		int pageCount = licenseCtyStrmDataDataScroller.getPageCount();
		licenseCtyStrmDataData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for licenseCtyStrmData table.
	 */
	protected SortHelper licenseCtyStrmDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the LicenseCtyStrmData table.
	 * @return the SortHelper object for the LicenseCtyStrmData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getLicenseCtyStrmDataSorter()
	{
		return licenseCtyStrmDataSorter;
	}
	
	/**
	 * Data model for licenseCtyStrmData table.
	 */
	protected List licenseCtyStrmDataTableModel = null;

    /**
	 * Returns the data model for the licenseCtyStrmData table.
	 * @return the data model for the licenseCtyStrmData table.
	 */
	public List getLicenseCtyStrmDataTableModel()
	{	
		List valuesBO = getLicense().getLicenseCtyStrmData();

		// Build a new list so sorting doesn't affect business object.
		licenseCtyStrmDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			licenseCtyStrmDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		licenseCtyStrmDataSorter.sort(licenseCtyStrmDataTableModel);

		return licenseCtyStrmDataTableModel;
	}
	

	/**
	 * Build list of choices for licenseStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLicenseStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getLicense(), "stateCode", getLicense().getStateCode());
	}
	

	/**
	 * Build list of choices for licenseLicenseStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLicenseLicenseStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getLicense(), "licenseStatus", getLicense().getLicenseStatus());
	}
	

	/**
	 * Build list of choices for licenseStatutoryCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLicenseStatutoryCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getLicense(), "statutoryCompanyCode", getLicense().getStatutoryCompanyCode());
	}
	

	/**
	 * Build list of choices for licenseLicenseType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLicenseLicenseTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getLicense(), "licenseType", getLicense().getLicenseType());
	}
	

	/**
	 * Build list of choices for licenseNasdSeriesCodeRedef.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLicenseNasdSeriesCodeRedefOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getLicense(), "nasdSeriesCodeRedef", getLicense().getNasdSeriesCodeRedef());
	}
	

	/**
	 * Build list of choices for licenseContinuingEducationCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLicenseContinuingEducationCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getLicense(), "continuingEducationCode", getLicense().getContinuingEducationCode());
	}
	

	/**
	 * Build list of choices for licenseCountryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLicenseCountryCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getLicense(), "countryCode", getLicense().getCountryCode());
	}
	

	/**
	 * Build list of choices for licenseRenewalCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLicenseRenewalCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getLicense(), "renewalCompanyCode", getLicense().getRenewalCompanyCode());
	}
	

	/**
	 * Build list of choices for licenseTerminationReason.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLicenseTerminationReasonOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getLicense(), "terminationReason", getLicense().getTerminationReason());
	}
	

	/**
	 * Build list of choices for stateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "LicenseStateCode");
	}
	

	/**
	 * Build list of choices for licenseType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLicenseTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "LicenseType");
	}
	

	/**
	 * Build list of choices for statutoryCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatutoryCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StatCompanyCode");
	}
	

	/**
	 * Build list of choices for countyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCountyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "IssueCounty");
	}
	

	/**
	 * Build list of choices for countyLicnStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCountyLicnStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "LicenseStatus");
	}
	

	/**
	 * Build list of choices for countyLicnTermReason.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCountyLicnTermReasonOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TerminationReason");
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