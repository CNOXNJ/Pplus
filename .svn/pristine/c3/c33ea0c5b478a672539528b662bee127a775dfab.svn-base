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
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalClientCentricData;
import com.csc.fsg.life.pplus.producer.bo.MasterRecordChange;
import com.csc.fsg.life.pplus.producer.bo.AddressMain;
import com.csc.fsg.life.pplus.producer.bo.AddressMainAgentAddress;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;



// business services
import com.csc.fsg.life.pplus.arch.service.ProducerDemographicsService;

/**
 * Basic backing bean for the ProducerDemographics event.
 */
public class ProducerDemographicsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.maintenance.demographics";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AgentPersonal Business Object. */
	protected AgentPersonal agentPersonal;
	
	/** AgentPersonalClientCentricData Business Object. */
	protected AgentPersonalClientCentricData agentPersonalClientCentricData;
	
	/** MasterRecordChange Business Object. */
	protected MasterRecordChange masterRecordChange;
	
	/** AddressMain Business Object. */
	protected AddressMain addressMain;
	
	/** Non-Business Object field for property operationMasterRecCh. */
	protected String operationMasterRecCh;

	/** Non-Business Object field for property operationCommNum. */
	protected String operationCommNum;

	/** Non-Business Object field for property operationAddress. */
	protected String operationAddress;

	/** Non-Business Object field for property addressDelete. */
	protected String addressDelete;

	/** Non-Business Object field for property commNumDelete. */
	protected String commNumDelete;

	/** Non-Business Object field for property nationalProducerNumber. */
	protected String nationalProducerNumber;

	/** Non-Business Object field for property entityId. */
	protected String entityId;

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

	/** Non-Business Object field for property zipPrefix. */
	protected String zipPrefix;

	/** Non-Business Object field for property zipSuffix. */
	protected String zipSuffix;

	/** Non-Business Object field for property countryCode. */
	protected String countryCode;

	/** Non-Business Object field for property doNotMail. */
	protected boolean doNotMail;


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
		
		agentPersonal = (AgentPersonal)initObject(agentPersonal, AgentPersonal.class);
		agentPersonalClientCentricData = (AgentPersonalClientCentricData)initObject(agentPersonalClientCentricData, AgentPersonalClientCentricData.class);
		masterRecordChange = (MasterRecordChange)initObject(masterRecordChange, MasterRecordChange.class);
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
	 * Gets the ProducerDemographicsService business service.
	 * @return The service.
	 */
	public ProducerDemographicsService getProducerDemographicsService()
	{
		return (ProducerDemographicsService)getService("producerDemographicsService");
	}

	/**
	 * Returns the AgentPersonal business object.
	 * @return the AgentPersonal business object.
	 * @see #setAgentPersonal
	 */
	public AgentPersonal getAgentPersonal()
	{
		return agentPersonal;
	}
	
	/**
	 * Sets the AgentPersonal business object.
	 * @param agentPersonal the new value for the AgentPersonal business object.
	 * @see #getAgentPersonal
	 */
	public void setAgentPersonal(AgentPersonal agentPersonal)
	{
		this.agentPersonal = agentPersonal;
	}

	/**
	 * Returns the AgentPersonalClientCentricData business object.
	 * @return the AgentPersonalClientCentricData business object.
	 * @see #setAgentPersonalClientCentricData
	 */
	public AgentPersonalClientCentricData getAgentPersonalClientCentricData()
	{
		return agentPersonalClientCentricData;
	}
	
	/**
	 * Sets the AgentPersonalClientCentricData business object.
	 * @param agentPersonalClientCentricData the new value for the AgentPersonalClientCentricData business object.
	 * @see #getAgentPersonalClientCentricData
	 */
	public void setAgentPersonalClientCentricData(AgentPersonalClientCentricData agentPersonalClientCentricData)
	{
		this.agentPersonalClientCentricData = agentPersonalClientCentricData;
	}

	/**
	 * Returns the MasterRecordChange business object.
	 * @return the MasterRecordChange business object.
	 * @see #setMasterRecordChange
	 */
	public MasterRecordChange getMasterRecordChange()
	{
		return masterRecordChange;
	}
	
	/**
	 * Sets the MasterRecordChange business object.
	 * @param masterRecordChange the new value for the MasterRecordChange business object.
	 * @see #getMasterRecordChange
	 */
	public void setMasterRecordChange(MasterRecordChange masterRecordChange)
	{
		this.masterRecordChange = masterRecordChange;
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
	 * Returns the OperationMasterRecCh presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationMasterRecCh presentation only field.
	 * @see #setOperationMasterRecCh
	 */
	public String getOperationMasterRecCh()
	{
		return operationMasterRecCh;
	}
		
	/**
	 * Sets the OperationMasterRecCh presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationMasterRecCh presentation only field.
	 * @see #getOperationMasterRecCh
	 */
	public void setOperationMasterRecCh(String value)
	{
		operationMasterRecCh = value;
	}

	/**
	 * Returns the OperationCommNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationCommNum presentation only field.
	 * @see #setOperationCommNum
	 */
	public String getOperationCommNum()
	{
		return operationCommNum;
	}
		
	/**
	 * Sets the OperationCommNum presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationCommNum presentation only field.
	 * @see #getOperationCommNum
	 */
	public void setOperationCommNum(String value)
	{
		operationCommNum = value;
	}

	/**
	 * Returns the OperationAddress presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationAddress presentation only field.
	 * @see #setOperationAddress
	 */
	public String getOperationAddress()
	{
		return operationAddress;
	}
		
	/**
	 * Sets the OperationAddress presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationAddress presentation only field.
	 * @see #getOperationAddress
	 */
	public void setOperationAddress(String value)
	{
		operationAddress = value;
	}

	/**
	 * Returns the AddressDelete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddressDelete presentation only field.
	 * @see #setAddressDelete
	 */
	public String getAddressDelete()
	{
		return addressDelete;
	}
		
	/**
	 * Sets the AddressDelete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddressDelete presentation only field.
	 * @see #getAddressDelete
	 */
	public void setAddressDelete(String value)
	{
		addressDelete = value;
	}

	/**
	 * Returns the CommNumDelete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommNumDelete presentation only field.
	 * @see #setCommNumDelete
	 */
	public String getCommNumDelete()
	{
		return commNumDelete;
	}
		
	/**
	 * Sets the CommNumDelete presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommNumDelete presentation only field.
	 * @see #getCommNumDelete
	 */
	public void setCommNumDelete(String value)
	{
		commNumDelete = value;
	}

	/**
	 * Returns the NationalProducerNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NationalProducerNumber presentation only field.
	 * @see #setNationalProducerNumber
	 */
	public String getNationalProducerNumber()
	{
		return nationalProducerNumber;
	}
		
	/**
	 * Sets the NationalProducerNumber presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NationalProducerNumber presentation only field.
	 * @see #getNationalProducerNumber
	 */
	public void setNationalProducerNumber(String value)
	{
		nationalProducerNumber = value;
	}

	/**
	 * Returns the EntityId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EntityId presentation only field.
	 * @see #setEntityId
	 */
	public String getEntityId()
	{
		return entityId;
	}
		
	/**
	 * Sets the EntityId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EntityId presentation only field.
	 * @see #getEntityId
	 */
	public void setEntityId(String value)
	{
		entityId = value;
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
	 * Returns the DoNotMail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DoNotMail presentation only field.
	 * @see #setDoNotMail
	 */
	public boolean getDoNotMail()
	{
		return doNotMail;
	}
		
	/**
	 * Sets the DoNotMail presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DoNotMail presentation only field.
	 * @see #getDoNotMail
	 */
	public void setDoNotMail(boolean value)
	{
		doNotMail = value;
	}



	/**
	 * Selected rows for agentPersonalClientCentricData table.
	 */
	private String agentPersonalClientCentricDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentPersonalClientCentricData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentPersonalClientCentricDataSelectedRows
	 */
	public String getAgentPersonalClientCentricDataSelectedRows()
	{
		return agentPersonalClientCentricDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentPersonalClientCentricDataClearSelectedRows(ActionEvent e)	
	{
		agentPersonalClientCentricDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentPersonalClientCentricData table. 
	 * @param value the new selected rows.
	 * @see #getAgentPersonalClientCentricDataSelectedRows
	 */
	public void setAgentPersonalClientCentricDataSelectedRows(String value)
	{
		agentPersonalClientCentricDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentPersonalClientCentricData.
	 * @return the selected object from table agentPersonalClientCentricData.
	 */
	protected AgentPersonalClientCentricData getAgentPersonalClientCentricDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentPersonalClientCentricDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentPersonalClientCentricData)agentPersonalClientCentricDataTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable agentPersonalClientCentricDataData;
    
    public HtmlDataTable getAgentPersonalClientCentricDataData()
    {
        return agentPersonalClientCentricDataData;
    }
    
    public void setAgentPersonalClientCentricDataData(HtmlDataTable agentPersonalClientCentricDataData)
    {
        this.agentPersonalClientCentricDataData = agentPersonalClientCentricDataData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agentPersonalClientCentricDataDataClearSelectedPage()
    {
    	if (agentPersonalClientCentricDataData != null)
    	agentPersonalClientCentricDataData.setFirst(0);
    }
    
    private transient HtmlDataScroller agentPersonalClientCentricDataDataScroller;
    
    public HtmlDataScroller getAgentPersonalClientCentricDataDataScroller()
    {
        return agentPersonalClientCentricDataDataScroller;
    }
    
    public void setAgentPersonalClientCentricDataDataScroller(HtmlDataScroller agentPersonalClientCentricDataDataScroller)
    {
        this.agentPersonalClientCentricDataDataScroller = agentPersonalClientCentricDataDataScroller;
    }
    
    /**
     *	Set the AgentPersonalClientCentricDataDataScroller to the last page.
     */
    public void setAgentPersonalClientCentricDataDataScrollerToLastPage()
    {
		int rows = agentPersonalClientCentricDataDataScroller.getRows();
		int pageCount = agentPersonalClientCentricDataDataScroller.getPageCount();
		agentPersonalClientCentricDataData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for agentPersonalClientCentricData table.
	 */
	protected SortHelper agentPersonalClientCentricDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentPersonalClientCentricData table.
	 * @return the SortHelper object for the AgentPersonalClientCentricData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentPersonalClientCentricDataSorter()
	{
		return agentPersonalClientCentricDataSorter;
	}
	
	/**
	 * Data model for agentPersonalClientCentricData table.
	 */
	protected List agentPersonalClientCentricDataTableModel = null;

    /**
	 * Returns the data model for the agentPersonalClientCentricData table.
	 * @return the data model for the agentPersonalClientCentricData table.
	 */
	public List getAgentPersonalClientCentricDataTableModel()
	{	
		List valuesBO = getAgentPersonal().getAgentPersonalClientCentricData();

		// Build a new list so sorting doesn't affect business object.
		agentPersonalClientCentricDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentPersonalClientCentricDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentPersonalClientCentricDataSorter.sort(agentPersonalClientCentricDataTableModel);

		return agentPersonalClientCentricDataTableModel;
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
	 * Build list of choices for agentPersonalClientCentricDataCommunicationType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentPersonalClientCentricDataCommunicationTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentPersonalClientCentricData(), "communicationType", getAgentPersonalClientCentricData().getCommunicationType());
	}
	

	/**
	 * Build list of choices for masterRecordChangeSexCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMasterRecordChangeSexCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMasterRecordChange(), "sexCode", getMasterRecordChange().getSexCode());
	}
	

	/**
	 * Build list of choices for masterRecordChangePayNameCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getMasterRecordChangePayNameCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getMasterRecordChange(), "payNameCode", getMasterRecordChange().getPayNameCode());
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