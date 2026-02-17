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
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroups;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroupsProducerRecord;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecords;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecordsPolicyHierarchy;
import com.csc.fsg.life.pplus.policy.bo.PolicyHierarchyRecord;
import com.csc.fsg.life.pplus.arch.bo.ValidationIndex;




/**
 * Basic backing bean for the PolicyProducer event.
 */
public class PolicyProducerBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "policy.maintenance.policyproducer";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** ProducerGroupRecordsProducerGroups Business Object. */
	protected ProducerGroupRecordsProducerGroups producerGroupRecordsProducerGroups;
	
	/** PolicyHierarchyRecords Business Object. */
	protected PolicyHierarchyRecords policyHierarchyRecords;
	
	/** PolicyHierarchyRecord Business Object. */
	protected PolicyHierarchyRecord policyHierarchyRecord;
	
	/** List supporting table for object ValidationIndex. */
	protected List validationIndex = new ArrayList();

	/** Non-Business Object field for property savingCompanyCode. */
	protected String savingCompanyCode;

	/** Non-Business Object field for property searchRadio. */
	protected String searchRadio;

	/** Non-Business Object field for property general_Gp. */
	protected String general_Gp;

	/** Non-Business Object field for property general_Role. */
	protected String general_Role;

	/** Non-Business Object field for property general_Producer. */
	protected String general_Producer;

	/** Non-Business Object field for property general_Profile. */
	protected String general_Profile;

	/** Non-Business Object field for property modalOperation. */
	protected String modalOperation;

	/** Non-Business Object field for property agentName. */
	protected String agentName;

	/** Non-Business Object field for property firstYearCommissions_Regular. */
	protected Double firstYearCommissions_Regular;

	/** Non-Business Object field for property firstYearCommission_SubTotal1. */
	protected Double firstYearCommission_SubTotal1;

	/** Non-Business Object field for property firstYearCommission_SubTotal2. */
	protected Double firstYearCommission_SubTotal2;

	/** Non-Business Object field for property renewalCommissions_Regular. */
	protected Double renewalCommissions_Regular;

	/** Non-Business Object field for property renewalCommission_SubTotal1. */
	protected Double renewalCommission_SubTotal1;

	/** Non-Business Object field for property renewalCommission_SubTotal2. */
	protected Double renewalCommission_SubTotal2;

	/** Non-Business Object field for property commissionsServiceFee_Regular. */
	protected Double commissionsServiceFee_Regular;

	/** Non-Business Object field for property commissionsServiceFee_SubTotal1. */
	protected Double commissionsServiceFee_SubTotal1;

	/** Non-Business Object field for property commissionsServiceFee_SubTotal2. */
	protected Double commissionsServiceFee_SubTotal2;

	/** Non-Business Object field for property cost_Of_Insurance. */
	protected Double cost_Of_Insurance;

	/** Non-Business Object field for property commissionFee. */
	protected Double commissionFee;

	/** Non-Business Object field for property surrenderedExpAllowances. */
	protected Double surrenderedExpAllowances;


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
		
		producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups)initObject(producerGroupRecordsProducerGroups, ProducerGroupRecordsProducerGroups.class);
		policyHierarchyRecords = (PolicyHierarchyRecords)initObject(policyHierarchyRecords, PolicyHierarchyRecords.class);
		policyHierarchyRecord = (PolicyHierarchyRecord)initObject(policyHierarchyRecord, PolicyHierarchyRecord.class);

		
		// Presentation only default values
		searchRadio = SelectHelper.getDefaultValue(getUserContext(), "ProducerGroupSearchOption");
		general_Role = SelectHelper.getDefaultValue(getUserContext(), "RoleCode");
		setInitialized(true);	
	}


	/**
	 * Returns the ProducerGroupRecordsProducerGroups business object.
	 * @return the ProducerGroupRecordsProducerGroups business object.
	 * @see #setProducerGroupRecordsProducerGroups
	 */
	public ProducerGroupRecordsProducerGroups getProducerGroupRecordsProducerGroups()
	{
		return producerGroupRecordsProducerGroups;
	}
	
	/**
	 * Sets the ProducerGroupRecordsProducerGroups business object.
	 * @param producerGroupRecordsProducerGroups the new value for the ProducerGroupRecordsProducerGroups business object.
	 * @see #getProducerGroupRecordsProducerGroups
	 */
	public void setProducerGroupRecordsProducerGroups(ProducerGroupRecordsProducerGroups producerGroupRecordsProducerGroups)
	{
		this.producerGroupRecordsProducerGroups = producerGroupRecordsProducerGroups;
	}

	/**
	 * Returns the PolicyHierarchyRecords business object.
	 * @return the PolicyHierarchyRecords business object.
	 * @see #setPolicyHierarchyRecords
	 */
	public PolicyHierarchyRecords getPolicyHierarchyRecords()
	{
		return policyHierarchyRecords;
	}
	
	/**
	 * Sets the PolicyHierarchyRecords business object.
	 * @param policyHierarchyRecords the new value for the PolicyHierarchyRecords business object.
	 * @see #getPolicyHierarchyRecords
	 */
	public void setPolicyHierarchyRecords(PolicyHierarchyRecords policyHierarchyRecords)
	{
		this.policyHierarchyRecords = policyHierarchyRecords;
	}

	/**
	 * Returns the PolicyHierarchyRecord business object.
	 * @return the PolicyHierarchyRecord business object.
	 * @see #setPolicyHierarchyRecord
	 */
	public PolicyHierarchyRecord getPolicyHierarchyRecord()
	{
		return policyHierarchyRecord;
	}
	
	/**
	 * Sets the PolicyHierarchyRecord business object.
	 * @param policyHierarchyRecord the new value for the PolicyHierarchyRecord business object.
	 * @see #getPolicyHierarchyRecord
	 */
	public void setPolicyHierarchyRecord(PolicyHierarchyRecord policyHierarchyRecord)
	{
		this.policyHierarchyRecord = policyHierarchyRecord;
	}

	/**
	 * Returns the list of ValidationIndex objects. 
	 * @return the list of ValidationIndex objects. 
	 */
	public List getValidationIndex()
	{
		return validationIndex;
	}

	/**
	 * Returns the SavingCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SavingCompanyCode presentation only field.
	 * @see #setSavingCompanyCode
	 */
	public String getSavingCompanyCode()
	{
		return savingCompanyCode;
	}
		
	/**
	 * Sets the SavingCompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SavingCompanyCode presentation only field.
	 * @see #getSavingCompanyCode
	 */
	public void setSavingCompanyCode(String value)
	{
		savingCompanyCode = value;
	}

	/**
	 * Returns the SearchRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchRadio presentation only field.
	 * @see #setSearchRadio
	 */
	public String getSearchRadio()
	{
		return searchRadio;
	}
		
	/**
	 * Sets the SearchRadio presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchRadio presentation only field.
	 * @see #getSearchRadio
	 */
	public void setSearchRadio(String value)
	{
		searchRadio = value;
	}

	/**
	 * Returns the General_Gp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the General_Gp presentation only field.
	 * @see #setGeneral_Gp
	 */
	public String getGeneral_Gp()
	{
		return general_Gp;
	}
		
	/**
	 * Sets the General_Gp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the General_Gp presentation only field.
	 * @see #getGeneral_Gp
	 */
	public void setGeneral_Gp(String value)
	{
		general_Gp = value;
	}

	/**
	 * Returns the General_Role presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the General_Role presentation only field.
	 * @see #setGeneral_Role
	 */
	public String getGeneral_Role()
	{
		return general_Role;
	}
		
	/**
	 * Sets the General_Role presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the General_Role presentation only field.
	 * @see #getGeneral_Role
	 */
	public void setGeneral_Role(String value)
	{
		general_Role = value;
	}

	/**
	 * Returns the General_Producer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the General_Producer presentation only field.
	 * @see #setGeneral_Producer
	 */
	public String getGeneral_Producer()
	{
		return general_Producer;
	}
		
	/**
	 * Sets the General_Producer presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the General_Producer presentation only field.
	 * @see #getGeneral_Producer
	 */
	public void setGeneral_Producer(String value)
	{
		general_Producer = value;
	}

	/**
	 * Returns the General_Profile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the General_Profile presentation only field.
	 * @see #setGeneral_Profile
	 */
	public String getGeneral_Profile()
	{
		return general_Profile;
	}
		
	/**
	 * Sets the General_Profile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the General_Profile presentation only field.
	 * @see #getGeneral_Profile
	 */
	public void setGeneral_Profile(String value)
	{
		general_Profile = value;
	}

	/**
	 * Returns the ModalOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ModalOperation presentation only field.
	 * @see #setModalOperation
	 */
	public String getModalOperation()
	{
		return modalOperation;
	}
		
	/**
	 * Sets the ModalOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ModalOperation presentation only field.
	 * @see #getModalOperation
	 */
	public void setModalOperation(String value)
	{
		modalOperation = value;
	}

	/**
	 * Returns the AgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentName presentation only field.
	 * @see #setAgentName
	 */
	public String getAgentName()
	{
		return agentName;
	}
		
	/**
	 * Sets the AgentName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentName presentation only field.
	 * @see #getAgentName
	 */
	public void setAgentName(String value)
	{
		agentName = value;
	}

	/**
	 * Returns the FirstYearCommissions_Regular presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FirstYearCommissions_Regular presentation only field.
	 * @see #setFirstYearCommissions_Regular
	 */
	public Double getFirstYearCommissions_Regular()
	{
		return firstYearCommissions_Regular;
	}
		
	/**
	 * Sets the FirstYearCommissions_Regular presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FirstYearCommissions_Regular presentation only field.
	 * @see #getFirstYearCommissions_Regular
	 */
	public void setFirstYearCommissions_Regular(Double value)
	{
		firstYearCommissions_Regular = value;
	}

	/**
	 * Returns the FirstYearCommission_SubTotal1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FirstYearCommission_SubTotal1 presentation only field.
	 * @see #setFirstYearCommission_SubTotal1
	 */
	public Double getFirstYearCommission_SubTotal1()
	{
		return firstYearCommission_SubTotal1;
	}
		
	/**
	 * Sets the FirstYearCommission_SubTotal1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FirstYearCommission_SubTotal1 presentation only field.
	 * @see #getFirstYearCommission_SubTotal1
	 */
	public void setFirstYearCommission_SubTotal1(Double value)
	{
		firstYearCommission_SubTotal1 = value;
	}

	/**
	 * Returns the FirstYearCommission_SubTotal2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FirstYearCommission_SubTotal2 presentation only field.
	 * @see #setFirstYearCommission_SubTotal2
	 */
	public Double getFirstYearCommission_SubTotal2()
	{
		return firstYearCommission_SubTotal2;
	}
		
	/**
	 * Sets the FirstYearCommission_SubTotal2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FirstYearCommission_SubTotal2 presentation only field.
	 * @see #getFirstYearCommission_SubTotal2
	 */
	public void setFirstYearCommission_SubTotal2(Double value)
	{
		firstYearCommission_SubTotal2 = value;
	}

	/**
	 * Returns the RenewalCommissions_Regular presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewalCommissions_Regular presentation only field.
	 * @see #setRenewalCommissions_Regular
	 */
	public Double getRenewalCommissions_Regular()
	{
		return renewalCommissions_Regular;
	}
		
	/**
	 * Sets the RenewalCommissions_Regular presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewalCommissions_Regular presentation only field.
	 * @see #getRenewalCommissions_Regular
	 */
	public void setRenewalCommissions_Regular(Double value)
	{
		renewalCommissions_Regular = value;
	}

	/**
	 * Returns the RenewalCommission_SubTotal1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewalCommission_SubTotal1 presentation only field.
	 * @see #setRenewalCommission_SubTotal1
	 */
	public Double getRenewalCommission_SubTotal1()
	{
		return renewalCommission_SubTotal1;
	}
		
	/**
	 * Sets the RenewalCommission_SubTotal1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewalCommission_SubTotal1 presentation only field.
	 * @see #getRenewalCommission_SubTotal1
	 */
	public void setRenewalCommission_SubTotal1(Double value)
	{
		renewalCommission_SubTotal1 = value;
	}

	/**
	 * Returns the RenewalCommission_SubTotal2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewalCommission_SubTotal2 presentation only field.
	 * @see #setRenewalCommission_SubTotal2
	 */
	public Double getRenewalCommission_SubTotal2()
	{
		return renewalCommission_SubTotal2;
	}
		
	/**
	 * Sets the RenewalCommission_SubTotal2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewalCommission_SubTotal2 presentation only field.
	 * @see #getRenewalCommission_SubTotal2
	 */
	public void setRenewalCommission_SubTotal2(Double value)
	{
		renewalCommission_SubTotal2 = value;
	}

	/**
	 * Returns the CommissionsServiceFee_Regular presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionsServiceFee_Regular presentation only field.
	 * @see #setCommissionsServiceFee_Regular
	 */
	public Double getCommissionsServiceFee_Regular()
	{
		return commissionsServiceFee_Regular;
	}
		
	/**
	 * Sets the CommissionsServiceFee_Regular presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionsServiceFee_Regular presentation only field.
	 * @see #getCommissionsServiceFee_Regular
	 */
	public void setCommissionsServiceFee_Regular(Double value)
	{
		commissionsServiceFee_Regular = value;
	}

	/**
	 * Returns the CommissionsServiceFee_SubTotal1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionsServiceFee_SubTotal1 presentation only field.
	 * @see #setCommissionsServiceFee_SubTotal1
	 */
	public Double getCommissionsServiceFee_SubTotal1()
	{
		return commissionsServiceFee_SubTotal1;
	}
		
	/**
	 * Sets the CommissionsServiceFee_SubTotal1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionsServiceFee_SubTotal1 presentation only field.
	 * @see #getCommissionsServiceFee_SubTotal1
	 */
	public void setCommissionsServiceFee_SubTotal1(Double value)
	{
		commissionsServiceFee_SubTotal1 = value;
	}

	/**
	 * Returns the CommissionsServiceFee_SubTotal2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionsServiceFee_SubTotal2 presentation only field.
	 * @see #setCommissionsServiceFee_SubTotal2
	 */
	public Double getCommissionsServiceFee_SubTotal2()
	{
		return commissionsServiceFee_SubTotal2;
	}
		
	/**
	 * Sets the CommissionsServiceFee_SubTotal2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionsServiceFee_SubTotal2 presentation only field.
	 * @see #getCommissionsServiceFee_SubTotal2
	 */
	public void setCommissionsServiceFee_SubTotal2(Double value)
	{
		commissionsServiceFee_SubTotal2 = value;
	}

	/**
	 * Returns the Cost_Of_Insurance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Cost_Of_Insurance presentation only field.
	 * @see #setCost_Of_Insurance
	 */
	public Double getCost_Of_Insurance()
	{
		return cost_Of_Insurance;
	}
		
	/**
	 * Sets the Cost_Of_Insurance presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Cost_Of_Insurance presentation only field.
	 * @see #getCost_Of_Insurance
	 */
	public void setCost_Of_Insurance(Double value)
	{
		cost_Of_Insurance = value;
	}

	/**
	 * Returns the CommissionFee presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionFee presentation only field.
	 * @see #setCommissionFee
	 */
	public Double getCommissionFee()
	{
		return commissionFee;
	}
		
	/**
	 * Sets the CommissionFee presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionFee presentation only field.
	 * @see #getCommissionFee
	 */
	public void setCommissionFee(Double value)
	{
		commissionFee = value;
	}

	/**
	 * Returns the SurrenderedExpAllowances presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SurrenderedExpAllowances presentation only field.
	 * @see #setSurrenderedExpAllowances
	 */
	public Double getSurrenderedExpAllowances()
	{
		return surrenderedExpAllowances;
	}
		
	/**
	 * Sets the SurrenderedExpAllowances presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SurrenderedExpAllowances presentation only field.
	 * @see #getSurrenderedExpAllowances
	 */
	public void setSurrenderedExpAllowances(Double value)
	{
		surrenderedExpAllowances = value;
	}



	/**
	 * Selected rows for producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	private String producerGroupRecordsProducerGroupsProducerRecordSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProducerGroupRecordsProducerGroupsProducerRecord table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProducerGroupRecordsProducerGroupsProducerRecordSelectedRows
	 */
	public String getProducerGroupRecordsProducerGroupsProducerRecordSelectedRows()
	{
		return producerGroupRecordsProducerGroupsProducerRecordSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void producerGroupRecordsProducerGroupsProducerRecordClearSelectedRows(ActionEvent e)	
	{
		producerGroupRecordsProducerGroupsProducerRecordSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProducerGroupRecordsProducerGroupsProducerRecord table. 
	 * @param value the new selected rows.
	 * @see #getProducerGroupRecordsProducerGroupsProducerRecordSelectedRows
	 */
	public void setProducerGroupRecordsProducerGroupsProducerRecordSelectedRows(String value)
	{
		producerGroupRecordsProducerGroupsProducerRecordSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table producerGroupRecordsProducerGroupsProducerRecord.
	 * @return the selected object from table producerGroupRecordsProducerGroupsProducerRecord.
	 */
	protected ProducerGroupRecordsProducerGroupsProducerRecord getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProducerGroupRecordsProducerGroupsProducerRecordSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProducerGroupRecordsProducerGroupsProducerRecord)producerGroupRecordsProducerGroupsProducerRecordTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable producerGroupRecordsProducerGroupsProducerRecordData;
    
    public HtmlDataTable getProducerGroupRecordsProducerGroupsProducerRecordData()
    {
        return producerGroupRecordsProducerGroupsProducerRecordData;
    }
    
    public void setProducerGroupRecordsProducerGroupsProducerRecordData(HtmlDataTable producerGroupRecordsProducerGroupsProducerRecordData)
    {
        this.producerGroupRecordsProducerGroupsProducerRecordData = producerGroupRecordsProducerGroupsProducerRecordData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void producerGroupRecordsProducerGroupsProducerRecordDataClearSelectedPage()
    {
    	if (producerGroupRecordsProducerGroupsProducerRecordData != null)
    	producerGroupRecordsProducerGroupsProducerRecordData.setFirst(0);
    }
    
    private transient HtmlDataScroller producerGroupRecordsProducerGroupsProducerRecordDataScroller;
    
    public HtmlDataScroller getProducerGroupRecordsProducerGroupsProducerRecordDataScroller()
    {
        return producerGroupRecordsProducerGroupsProducerRecordDataScroller;
    }
    
    public void setProducerGroupRecordsProducerGroupsProducerRecordDataScroller(HtmlDataScroller producerGroupRecordsProducerGroupsProducerRecordDataScroller)
    {
        this.producerGroupRecordsProducerGroupsProducerRecordDataScroller = producerGroupRecordsProducerGroupsProducerRecordDataScroller;
    }
    
    /**
     *	Set the ProducerGroupRecordsProducerGroupsProducerRecordDataScroller to the last page.
     */
    public void setProducerGroupRecordsProducerGroupsProducerRecordDataScrollerToLastPage()
    {
		int rows = producerGroupRecordsProducerGroupsProducerRecordDataScroller.getRows();
		int pageCount = producerGroupRecordsProducerGroupsProducerRecordDataScroller.getPageCount();
		producerGroupRecordsProducerGroupsProducerRecordData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	protected SortHelper producerGroupRecordsProducerGroupsProducerRecordSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProducerGroupRecordsProducerGroupsProducerRecord table.
	 * @return the SortHelper object for the ProducerGroupRecordsProducerGroupsProducerRecord table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProducerGroupRecordsProducerGroupsProducerRecordSorter()
	{
		return producerGroupRecordsProducerGroupsProducerRecordSorter;
	}
	
	/**
	 * Data model for producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	protected List producerGroupRecordsProducerGroupsProducerRecordTableModel = null;

    /**
	 * Returns the data model for the producerGroupRecordsProducerGroupsProducerRecord table.
	 * @return the data model for the producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	public List getProducerGroupRecordsProducerGroupsProducerRecordTableModel()
	{	
		List valuesBO = getProducerGroupRecordsProducerGroups().getProducerGroupRecordsProducerGroupsProducerRecord();

		// Build a new list so sorting doesn't affect business object.
		producerGroupRecordsProducerGroupsProducerRecordTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			producerGroupRecordsProducerGroupsProducerRecordTableModel.add(valuesBO.get(i));
		}

		// Sort list
		producerGroupRecordsProducerGroupsProducerRecordSorter.sort(producerGroupRecordsProducerGroupsProducerRecordTableModel);

		return producerGroupRecordsProducerGroupsProducerRecordTableModel;
	}
	


	/**
	 * Selected rows for policyHierarchyRecordsPolicyHierarchy table.
	 */
	private String policyHierarchyRecordsPolicyHierarchySelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PolicyHierarchyRecordsPolicyHierarchy table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPolicyHierarchyRecordsPolicyHierarchySelectedRows
	 */
	public String getPolicyHierarchyRecordsPolicyHierarchySelectedRows()
	{
		return policyHierarchyRecordsPolicyHierarchySelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void policyHierarchyRecordsPolicyHierarchyClearSelectedRows(ActionEvent e)	
	{
		policyHierarchyRecordsPolicyHierarchySelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PolicyHierarchyRecordsPolicyHierarchy table. 
	 * @param value the new selected rows.
	 * @see #getPolicyHierarchyRecordsPolicyHierarchySelectedRows
	 */
	public void setPolicyHierarchyRecordsPolicyHierarchySelectedRows(String value)
	{
		policyHierarchyRecordsPolicyHierarchySelectedRows = value;
	}
	
	/**
	 * Get the selected object from table policyHierarchyRecordsPolicyHierarchy.
	 * @return the selected object from table policyHierarchyRecordsPolicyHierarchy.
	 */
	protected PolicyHierarchyRecordsPolicyHierarchy getPolicyHierarchyRecordsPolicyHierarchySelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPolicyHierarchyRecordsPolicyHierarchySelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PolicyHierarchyRecordsPolicyHierarchy)policyHierarchyRecordsPolicyHierarchyTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable policyHierarchyRecordsPolicyHierarchyData;
    
    public HtmlDataTable getPolicyHierarchyRecordsPolicyHierarchyData()
    {
        return policyHierarchyRecordsPolicyHierarchyData;
    }
    
    public void setPolicyHierarchyRecordsPolicyHierarchyData(HtmlDataTable policyHierarchyRecordsPolicyHierarchyData)
    {
        this.policyHierarchyRecordsPolicyHierarchyData = policyHierarchyRecordsPolicyHierarchyData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void policyHierarchyRecordsPolicyHierarchyDataClearSelectedPage()
    {
    	if (policyHierarchyRecordsPolicyHierarchyData != null)
    	policyHierarchyRecordsPolicyHierarchyData.setFirst(0);
    }
    
    private transient HtmlDataScroller policyHierarchyRecordsPolicyHierarchyDataScroller;
    
    public HtmlDataScroller getPolicyHierarchyRecordsPolicyHierarchyDataScroller()
    {
        return policyHierarchyRecordsPolicyHierarchyDataScroller;
    }
    
    public void setPolicyHierarchyRecordsPolicyHierarchyDataScroller(HtmlDataScroller policyHierarchyRecordsPolicyHierarchyDataScroller)
    {
        this.policyHierarchyRecordsPolicyHierarchyDataScroller = policyHierarchyRecordsPolicyHierarchyDataScroller;
    }
    
    /**
     *	Set the PolicyHierarchyRecordsPolicyHierarchyDataScroller to the last page.
     */
    public void setPolicyHierarchyRecordsPolicyHierarchyDataScrollerToLastPage()
    {
		int rows = policyHierarchyRecordsPolicyHierarchyDataScroller.getRows();
		int pageCount = policyHierarchyRecordsPolicyHierarchyDataScroller.getPageCount();
		policyHierarchyRecordsPolicyHierarchyData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for policyHierarchyRecordsPolicyHierarchy table.
	 */
	protected SortHelper policyHierarchyRecordsPolicyHierarchySorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PolicyHierarchyRecordsPolicyHierarchy table.
	 * @return the SortHelper object for the PolicyHierarchyRecordsPolicyHierarchy table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPolicyHierarchyRecordsPolicyHierarchySorter()
	{
		return policyHierarchyRecordsPolicyHierarchySorter;
	}
	
	/**
	 * Data model for policyHierarchyRecordsPolicyHierarchy table.
	 */
	protected List policyHierarchyRecordsPolicyHierarchyTableModel = null;

    /**
	 * Returns the data model for the policyHierarchyRecordsPolicyHierarchy table.
	 * @return the data model for the policyHierarchyRecordsPolicyHierarchy table.
	 */
	public List getPolicyHierarchyRecordsPolicyHierarchyTableModel()
	{	
		List valuesBO = getPolicyHierarchyRecords().getPolicyHierarchyRecordsPolicyHierarchy();

		// Build a new list so sorting doesn't affect business object.
		policyHierarchyRecordsPolicyHierarchyTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			policyHierarchyRecordsPolicyHierarchyTableModel.add(valuesBO.get(i));
		}

		// Sort list
		policyHierarchyRecordsPolicyHierarchySorter.sort(policyHierarchyRecordsPolicyHierarchyTableModel);

		return policyHierarchyRecordsPolicyHierarchyTableModel;
	}
	


	/**
	 * Selected rows for validationIndex table.
	 */
	private String validationIndexSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ValidationIndex table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setValidationIndexSelectedRows
	 */
	public String getValidationIndexSelectedRows()
	{
		return validationIndexSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void validationIndexClearSelectedRows(ActionEvent e)	
	{
		validationIndexSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ValidationIndex table. 
	 * @param value the new selected rows.
	 * @see #getValidationIndexSelectedRows
	 */
	public void setValidationIndexSelectedRows(String value)
	{
		validationIndexSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table validationIndex.
	 * @return the selected object from table validationIndex.
	 */
	protected ValidationIndex getValidationIndexSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getValidationIndexSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ValidationIndex)validationIndexTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for validationIndex table.
	 */
	protected SortHelper validationIndexSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ValidationIndex table.
	 * @return the SortHelper object for the ValidationIndex table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getValidationIndexSorter()
	{
		return validationIndexSorter;
	}
	
	/**
	 * Data model for validationIndex table.
	 */
	protected List validationIndexTableModel = null;

    /**
	 * Returns the data model for the validationIndex table.
	 * @return the data model for the validationIndex table.
	 */
	public List getValidationIndexTableModel()
	{	
		List valuesBO = getValidationIndex();

		// Build a new list so sorting doesn't affect business object.
		validationIndexTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			validationIndexTableModel.add(valuesBO.get(i));
		}

		// Sort list
		validationIndexSorter.sort(validationIndexTableModel);

		return validationIndexTableModel;
	}
	

	/**
	 * Build list of choices for searchRadio.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchRadioOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProducerGroupSearchOption");
	}
	

	/**
	 * Build list of choices for general_Gp.
	 * @return the list of choices.
	 */
	public List<SelectItem> getGeneral_GpOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for general_Role.
	 * @return the list of choices.
	 */
	public List<SelectItem> getGeneral_RoleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RoleCode");
	}
	

	/**
	 * Build list of choices for general_Producer.
	 * @return the list of choices.
	 */
	public List<SelectItem> getGeneral_ProducerOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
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