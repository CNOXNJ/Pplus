package com.csc.fsg.life.webapp.pplus.organization;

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
import com.csc.fsg.life.pplus.producer.bo.AddressMain;
import com.csc.fsg.life.pplus.producer.bo.AddressMainAgentAddress;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;



// business services
import com.csc.fsg.life.pplus.arch.service.OfficeMaintenanceMultiAddressService;

/**
 * Basic backing bean for the OfficeMaintenanceMultiAddress event.
 */
public class OfficeMaintenanceMultiAddressBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "office.maintenance.officeaddress";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AddressMain Business Object. */
	protected AddressMain addressMain;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property addressType. */
	protected String addressType;

	/** Non-Business Object field for property physicalRefer. */
	protected String physicalRefer;

	/** Non-Business Object field for property referRecordType. */
	protected String referRecordType;

	/** Non-Business Object field for property referAddressId. */
	protected String referAddressId;

	/** Non-Business Object field for property addressLine1. */
	protected String addressLine1;

	/** Non-Business Object field for property addressLine2. */
	protected String addressLine2;

	/** Non-Business Object field for property addressLine3. */
	protected String addressLine3;

	/** Non-Business Object field for property addressLine4. */
	protected String addressLine4;

	/** Non-Business Object field for property cityCode. */
	protected String cityCode;

	/** Non-Business Object field for property stateCode. */
	protected String stateCode;

	/** Non-Business Object field for property countryCode. */
	protected String countryCode;

	/** Non-Business Object field for property zipPrefix. */
	protected String zipPrefix;

	/** Non-Business Object field for property zipSuffix. */
	protected String zipSuffix;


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
		
		addressMain = (AddressMain)initObject(addressMain, AddressMain.class);

		
		// Presentation only default values
		addressType = SelectHelper.getDefaultValue(getUserContext(), "AddressType");
		physicalRefer = SelectHelper.getDefaultValue(getUserContext(), "PhysicalReferential");
		referRecordType = SelectHelper.getDefaultValue(getUserContext(), "AddressRecordType");
		stateCode = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		countryCode = SelectHelper.getDefaultValue(getUserContext(), "CountryCode");
		setInitialized(true);	
	}

	/**
	 * Gets the OfficeMaintenanceMultiAddressService business service.
	 * @return The service.
	 */
	public OfficeMaintenanceMultiAddressService getOfficeMaintenanceMultiAddressService()
	{
		return (OfficeMaintenanceMultiAddressService)getService("officeMaintenanceMultiAddressService");
	}

	/**
	 * Returns the AddressMain business object.
	 * @return the AddressMain business object.
	 * @see #setAddressMain
	 */
	public AddressMain getAddressMain()
	{
		return addressMain;
	}
	
	/**
	 * Sets the AddressMain business object.
	 * @param addressMain the new value for the AddressMain business object.
	 * @see #getAddressMain
	 */
	public void setAddressMain(AddressMain addressMain)
	{
		this.addressMain = addressMain;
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
	 * Returns the AddressType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressType presentation only field.
	 * @see #setAddressType
	 */
	public String getAddressType()
	{
		return addressType;
	}
		
	/**
	 * Sets the AddressType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressType presentation only field.
	 * @see #getAddressType
	 */
	public void setAddressType(String value)
	{
		addressType = value;
	}

	/**
	 * Returns the PhysicalRefer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PhysicalRefer presentation only field.
	 * @see #setPhysicalRefer
	 */
	public String getPhysicalRefer()
	{
		return physicalRefer;
	}
		
	/**
	 * Sets the PhysicalRefer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PhysicalRefer presentation only field.
	 * @see #getPhysicalRefer
	 */
	public void setPhysicalRefer(String value)
	{
		physicalRefer = value;
	}

	/**
	 * Returns the ReferRecordType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReferRecordType presentation only field.
	 * @see #setReferRecordType
	 */
	public String getReferRecordType()
	{
		return referRecordType;
	}
		
	/**
	 * Sets the ReferRecordType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReferRecordType presentation only field.
	 * @see #getReferRecordType
	 */
	public void setReferRecordType(String value)
	{
		referRecordType = value;
	}

	/**
	 * Returns the ReferAddressId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReferAddressId presentation only field.
	 * @see #setReferAddressId
	 */
	public String getReferAddressId()
	{
		return referAddressId;
	}
		
	/**
	 * Sets the ReferAddressId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReferAddressId presentation only field.
	 * @see #getReferAddressId
	 */
	public void setReferAddressId(String value)
	{
		referAddressId = value;
	}

	/**
	 * Returns the AddressLine1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressLine1 presentation only field.
	 * @see #setAddressLine1
	 */
	public String getAddressLine1()
	{
		return addressLine1;
	}
		
	/**
	 * Sets the AddressLine1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressLine1 presentation only field.
	 * @see #getAddressLine1
	 */
	public void setAddressLine1(String value)
	{
		addressLine1 = value;
	}

	/**
	 * Returns the AddressLine2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressLine2 presentation only field.
	 * @see #setAddressLine2
	 */
	public String getAddressLine2()
	{
		return addressLine2;
	}
		
	/**
	 * Sets the AddressLine2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressLine2 presentation only field.
	 * @see #getAddressLine2
	 */
	public void setAddressLine2(String value)
	{
		addressLine2 = value;
	}

	/**
	 * Returns the AddressLine3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressLine3 presentation only field.
	 * @see #setAddressLine3
	 */
	public String getAddressLine3()
	{
		return addressLine3;
	}
		
	/**
	 * Sets the AddressLine3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressLine3 presentation only field.
	 * @see #getAddressLine3
	 */
	public void setAddressLine3(String value)
	{
		addressLine3 = value;
	}

	/**
	 * Returns the AddressLine4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressLine4 presentation only field.
	 * @see #setAddressLine4
	 */
	public String getAddressLine4()
	{
		return addressLine4;
	}
		
	/**
	 * Sets the AddressLine4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressLine4 presentation only field.
	 * @see #getAddressLine4
	 */
	public void setAddressLine4(String value)
	{
		addressLine4 = value;
	}

	/**
	 * Returns the CityCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CityCode presentation only field.
	 * @see #setCityCode
	 */
	public String getCityCode()
	{
		return cityCode;
	}
		
	/**
	 * Sets the CityCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CityCode presentation only field.
	 * @see #getCityCode
	 */
	public void setCityCode(String value)
	{
		cityCode = value;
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
	 * Returns the CountryCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CountryCode presentation only field.
	 * @see #setCountryCode
	 */
	public String getCountryCode()
	{
		return countryCode;
	}
		
	/**
	 * Sets the CountryCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CountryCode presentation only field.
	 * @see #getCountryCode
	 */
	public void setCountryCode(String value)
	{
		countryCode = value;
	}

	/**
	 * Returns the ZipPrefix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ZipPrefix presentation only field.
	 * @see #setZipPrefix
	 */
	public String getZipPrefix()
	{
		return zipPrefix;
	}
		
	/**
	 * Sets the ZipPrefix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ZipPrefix presentation only field.
	 * @see #getZipPrefix
	 */
	public void setZipPrefix(String value)
	{
		zipPrefix = value;
	}

	/**
	 * Returns the ZipSuffix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ZipSuffix presentation only field.
	 * @see #setZipSuffix
	 */
	public String getZipSuffix()
	{
		return zipSuffix;
	}
		
	/**
	 * Sets the ZipSuffix presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ZipSuffix presentation only field.
	 * @see #getZipSuffix
	 */
	public void setZipSuffix(String value)
	{
		zipSuffix = value;
	}



	/**
	 * Selected rows for addressMainAgentAddress table.
	 */
	private String addressMainAgentAddressSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AddressMainAgentAddress table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAddressMainAgentAddressSelectedRows
	 */
	public String getAddressMainAgentAddressSelectedRows()
	{
		return addressMainAgentAddressSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void addressMainAgentAddressClearSelectedRows(ActionEvent e)	
	{
		addressMainAgentAddressSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AddressMainAgentAddress table. 
	 * @param value the new selected rows.
	 * @see #getAddressMainAgentAddressSelectedRows
	 */
	public void setAddressMainAgentAddressSelectedRows(String value)
	{
		addressMainAgentAddressSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table addressMainAgentAddress.
	 * @return the selected object from table addressMainAgentAddress.
	 */
	protected AddressMainAgentAddress getAddressMainAgentAddressSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAddressMainAgentAddressSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AddressMainAgentAddress)addressMainAgentAddressTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable addressMainAgentAddressData;
    
    public HtmlDataTable getAddressMainAgentAddressData()
    {
        return addressMainAgentAddressData;
    }
    
    public void setAddressMainAgentAddressData(HtmlDataTable addressMainAgentAddressData)
    {
        this.addressMainAgentAddressData = addressMainAgentAddressData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void addressMainAgentAddressDataClearSelectedPage()
    {
    	if (addressMainAgentAddressData != null)
    	addressMainAgentAddressData.setFirst(0);
    }
    
    private transient HtmlDataScroller addressMainAgentAddressDataScroller;
    
    public HtmlDataScroller getAddressMainAgentAddressDataScroller()
    {
        return addressMainAgentAddressDataScroller;
    }
    
    public void setAddressMainAgentAddressDataScroller(HtmlDataScroller addressMainAgentAddressDataScroller)
    {
        this.addressMainAgentAddressDataScroller = addressMainAgentAddressDataScroller;
    }
    
    /**
     *	Set the AddressMainAgentAddressDataScroller to the last page.
     */
    public void setAddressMainAgentAddressDataScrollerToLastPage()
    {
		int rows = addressMainAgentAddressDataScroller.getRows();
		int pageCount = addressMainAgentAddressDataScroller.getPageCount();
		addressMainAgentAddressData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for addressMainAgentAddress table.
	 */
	protected SortHelper addressMainAgentAddressSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AddressMainAgentAddress table.
	 * @return the SortHelper object for the AddressMainAgentAddress table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAddressMainAgentAddressSorter()
	{
		return addressMainAgentAddressSorter;
	}
	
	/**
	 * Data model for addressMainAgentAddress table.
	 */
	protected List addressMainAgentAddressTableModel = null;

    /**
	 * Returns the data model for the addressMainAgentAddress table.
	 * @return the data model for the addressMainAgentAddress table.
	 */
	public List getAddressMainAgentAddressTableModel()
	{	
		List valuesBO = getAddressMain().getAddressMainAgentAddress();

		// Build a new list so sorting doesn't affect business object.
		addressMainAgentAddressTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			addressMainAgentAddressTableModel.add(valuesBO.get(i));
		}

		// Sort list
		addressMainAgentAddressSorter.sort(addressMainAgentAddressTableModel);

		return addressMainAgentAddressTableModel;
	}
	

	/**
	 * Build list of choices for addressType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAddressTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AddressType");
	}
	

	/**
	 * Build list of choices for physicalRefer.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPhysicalReferOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PhysicalReferential");
	}
	

	/**
	 * Build list of choices for referRecordType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getReferRecordTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AddressRecordType");
	}
	

	/**
	 * Build list of choices for stateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	

	/**
	 * Build list of choices for countryCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCountryCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CountryCode");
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