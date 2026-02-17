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
import com.csc.fsg.life.pplus.arch.bo.Contracts;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;



// business services
import com.csc.fsg.life.pplus.arch.service.ContractsMaintenanceService;

/**
 * Basic backing bean for the ContractsMaintenance event.
 */
public class ContractsMaintenanceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.maintenance.contracts";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** Contracts Business Object. */
	protected Contracts contracts;
	
	/** List supporting table for object ContractModel. */
	protected List contractModel = new ArrayList();

	/** List supporting table for object ContractTypeSuggestions. */
	protected List contractTypeSuggestions = new ArrayList();

	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property savedCompanyCodeContract. */
	protected String savedCompanyCodeContract;

	/** Non-Business Object field for property displayContract. */
	protected String displayContract;

	/** Non-Business Object field for property templateName. */
	protected String templateName;

	/** Non-Business Object field for property contractTypeDisplayValue. */
	protected String contractTypeDisplayValue;

	/** Non-Business Object field for property replacementContractTypeDisplayValue. */
	protected String replacementContractTypeDisplayValue;

	/** Non-Business Object field for property abcFactor1. */
	protected String abcFactor1;

	/** Non-Business Object field for property abcFactor. */
	protected String abcFactor;

	/** Non-Business Object field for property commissionVestingDuration. */
	protected String commissionVestingDuration;

	/** Non-Business Object field for property serviceFeeVestingDuration. */
	protected String serviceFeeVestingDuration;

	/** Non-Business Object field for property expAllowanceVestingDuration. */
	protected String expAllowanceVestingDuration;

	/** Non-Business Object field for property abcVestingDuration. */
	protected String abcVestingDuration;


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
		
		contracts = (Contracts)initObject(contracts, Contracts.class);

		
		// Presentation only default values
		displayContract = SelectHelper.getDefaultValue(getUserContext(), "DisplayContract");
		abcFactor1 = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		abcFactor = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		commissionVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		serviceFeeVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		expAllowanceVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		abcVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		setInitialized(true);	
	}

	/**
	 * Gets the ContractsMaintenanceService business service.
	 * @return The service.
	 */
	public ContractsMaintenanceService getContractsMaintenanceService()
	{
		return (ContractsMaintenanceService)getService("contractsMaintenanceService");
	}

	/**
	 * Returns the Contracts business object.
	 * @return the Contracts business object.
	 * @see #setContracts
	 */
	public Contracts getContracts()
	{
		return contracts;
	}
	
	/**
	 * Sets the Contracts business object.
	 * @param contracts the new value for the Contracts business object.
	 * @see #getContracts
	 */
	public void setContracts(Contracts contracts)
	{
		this.contracts = contracts;
	}

	/**
	 * Returns the list of ContractModel objects. 
	 * @return the list of ContractModel objects. 
	 */
	public List getContractModel()
	{
		return contractModel;
	}

	/**
	 * Returns the list of ContractTypeSuggestions objects. 
	 * @return the list of ContractTypeSuggestions objects. 
	 */
	public List getContractTypeSuggestions()
	{
		return contractTypeSuggestions;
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
	 * Returns the SavedCompanyCodeContract presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SavedCompanyCodeContract presentation only field.
	 * @see #setSavedCompanyCodeContract
	 */
	public String getSavedCompanyCodeContract()
	{
		return savedCompanyCodeContract;
	}
		
	/**
	 * Sets the SavedCompanyCodeContract presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SavedCompanyCodeContract presentation only field.
	 * @see #getSavedCompanyCodeContract
	 */
	public void setSavedCompanyCodeContract(String value)
	{
		savedCompanyCodeContract = value;
	}

	/**
	 * Returns the DisplayContract presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisplayContract presentation only field.
	 * @see #setDisplayContract
	 */
	public String getDisplayContract()
	{
		return displayContract;
	}
		
	/**
	 * Sets the DisplayContract presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisplayContract presentation only field.
	 * @see #getDisplayContract
	 */
	public void setDisplayContract(String value)
	{
		displayContract = value;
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
	 * Returns the ContractTypeDisplayValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ContractTypeDisplayValue presentation only field.
	 * @see #setContractTypeDisplayValue
	 */
	public String getContractTypeDisplayValue()
	{
		return contractTypeDisplayValue;
	}
		
	/**
	 * Sets the ContractTypeDisplayValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ContractTypeDisplayValue presentation only field.
	 * @see #getContractTypeDisplayValue
	 */
	public void setContractTypeDisplayValue(String value)
	{
		contractTypeDisplayValue = value;
	}

	/**
	 * Returns the ReplacementContractTypeDisplayValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplacementContractTypeDisplayValue presentation only field.
	 * @see #setReplacementContractTypeDisplayValue
	 */
	public String getReplacementContractTypeDisplayValue()
	{
		return replacementContractTypeDisplayValue;
	}
		
	/**
	 * Sets the ReplacementContractTypeDisplayValue presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplacementContractTypeDisplayValue presentation only field.
	 * @see #getReplacementContractTypeDisplayValue
	 */
	public void setReplacementContractTypeDisplayValue(String value)
	{
		replacementContractTypeDisplayValue = value;
	}

	/**
	 * Returns the AbcFactor1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AbcFactor1 presentation only field.
	 * @see #setAbcFactor1
	 */
	public String getAbcFactor1()
	{
		return abcFactor1;
	}
		
	/**
	 * Sets the AbcFactor1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AbcFactor1 presentation only field.
	 * @see #getAbcFactor1
	 */
	public void setAbcFactor1(String value)
	{
		abcFactor1 = value;
	}

	/**
	 * Returns the AbcFactor presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AbcFactor presentation only field.
	 * @see #setAbcFactor
	 */
	public String getAbcFactor()
	{
		return abcFactor;
	}
		
	/**
	 * Sets the AbcFactor presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AbcFactor presentation only field.
	 * @see #getAbcFactor
	 */
	public void setAbcFactor(String value)
	{
		abcFactor = value;
	}

	/**
	 * Returns the CommissionVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionVestingDuration presentation only field.
	 * @see #setCommissionVestingDuration
	 */
	public String getCommissionVestingDuration()
	{
		return commissionVestingDuration;
	}
		
	/**
	 * Sets the CommissionVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionVestingDuration presentation only field.
	 * @see #getCommissionVestingDuration
	 */
	public void setCommissionVestingDuration(String value)
	{
		commissionVestingDuration = value;
	}

	/**
	 * Returns the ServiceFeeVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServiceFeeVestingDuration presentation only field.
	 * @see #setServiceFeeVestingDuration
	 */
	public String getServiceFeeVestingDuration()
	{
		return serviceFeeVestingDuration;
	}
		
	/**
	 * Sets the ServiceFeeVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServiceFeeVestingDuration presentation only field.
	 * @see #getServiceFeeVestingDuration
	 */
	public void setServiceFeeVestingDuration(String value)
	{
		serviceFeeVestingDuration = value;
	}

	/**
	 * Returns the ExpAllowanceVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExpAllowanceVestingDuration presentation only field.
	 * @see #setExpAllowanceVestingDuration
	 */
	public String getExpAllowanceVestingDuration()
	{
		return expAllowanceVestingDuration;
	}
		
	/**
	 * Sets the ExpAllowanceVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExpAllowanceVestingDuration presentation only field.
	 * @see #getExpAllowanceVestingDuration
	 */
	public void setExpAllowanceVestingDuration(String value)
	{
		expAllowanceVestingDuration = value;
	}

	/**
	 * Returns the AbcVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AbcVestingDuration presentation only field.
	 * @see #setAbcVestingDuration
	 */
	public String getAbcVestingDuration()
	{
		return abcVestingDuration;
	}
		
	/**
	 * Sets the AbcVestingDuration presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AbcVestingDuration presentation only field.
	 * @see #getAbcVestingDuration
	 */
	public void setAbcVestingDuration(String value)
	{
		abcVestingDuration = value;
	}



	/**
	 * Selected rows for contractModel table.
	 */
	private String contractModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ContractModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setContractModelSelectedRows
	 */
	public String getContractModelSelectedRows()
	{
		return contractModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void contractModelClearSelectedRows(ActionEvent e)	
	{
		contractModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ContractModel table. 
	 * @param value the new selected rows.
	 * @see #getContractModelSelectedRows
	 */
	public void setContractModelSelectedRows(String value)
	{
		contractModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table contractModel.
	 * @return the selected object from table contractModel.
	 */
	protected ContractModel getContractModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getContractModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ContractModel)contractModelTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for contractModel table.
	 */
	protected SortHelper contractModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ContractModel table.
	 * @return the SortHelper object for the ContractModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getContractModelSorter()
	{
		return contractModelSorter;
	}
	
	/**
	 * Data model for contractModel table.
	 */
	protected List contractModelTableModel = null;

    /**
	 * Returns the data model for the contractModel table.
	 * @return the data model for the contractModel table.
	 */
	public List getContractModelTableModel()
	{	
		List valuesBO = getContractModel();

		// Build a new list so sorting doesn't affect business object.
		contractModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			contractModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		contractModelSorter.sort(contractModelTableModel);

		return contractModelTableModel;
	}
	

	/**
	 * Build list of choices for displayContract.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDisplayContractOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "DisplayContract");
	}
	

	/**
	 * Build list of choices for contractsStatusCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractsStatusCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContracts(), "statusCode", getContracts().getStatusCode());
	}
	

	/**
	 * Build list of choices for contractsAbcQualifier.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractsAbcQualifierOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContracts(), "abcQualifier", getContracts().getAbcQualifier());
	}
	

	/**
	 * Build list of choices for abcFactor1.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAbcFactor1Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	

	/**
	 * Build list of choices for abcFactor.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAbcFactorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	

	/**
	 * Build list of choices for contractsVestingRule.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractsVestingRuleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContracts(), "vestingRule", getContracts().getVestingRule());
	}
	

	/**
	 * Build list of choices for contractsCommissionVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractsCommissionVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContracts(), "commissionVestingCode", getContracts().getCommissionVestingCode());
	}
	

	/**
	 * Build list of choices for commissionVestingDuration.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCommissionVestingDurationOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	

	/**
	 * Build list of choices for contractsServiceFeeVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractsServiceFeeVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContracts(), "serviceFeeVestingCode", getContracts().getServiceFeeVestingCode());
	}
	

	/**
	 * Build list of choices for serviceFeeVestingDuration.
	 * @return the list of choices.
	 */
	public List<SelectItem> getServiceFeeVestingDurationOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	

	/**
	 * Build list of choices for contractsExpAllowanceVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractsExpAllowanceVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContracts(), "expAllowanceVestingCode", getContracts().getExpAllowanceVestingCode());
	}
	

	/**
	 * Build list of choices for expAllowanceVestingDuration.
	 * @return the list of choices.
	 */
	public List<SelectItem> getExpAllowanceVestingDurationOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	

	/**
	 * Build list of choices for contractsAbcVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractsAbcVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContracts(), "abcVestingCode", getContracts().getAbcVestingCode());
	}
	

	/**
	 * Build list of choices for abcVestingDuration.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAbcVestingDurationOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Number1Through99");
	}
	

	/**
	 * Get a list of suggestions for contractsContractType.
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * the actual data.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with contractsContractType.   
	 */
	public List getContractsContractTypeSuggestions(Object partialInput)
	{
		return new ArrayList();
	}

	/**
	 * Index value corresponding to the row selected in the suggestion box 
	 * associated with contractsContractType.
	 */
	protected int selectedContractsContractTypeSuggestionIndex;

	/**
	 * Set index value indicating the selection in the suggestion box 
	 * associated with contractsContractType.
	 *
	 * @param index
	 *        Index value corresponding to the selected row. 
	 */
	public void setSelectedContractsContractTypeSuggestionIndex(int index)
	{
		selectedContractsContractTypeSuggestionIndex = index;
	}

	/**
	 * Respond to row selection in the suggestion box associated 
	 * with contractsContractType.   
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * a meaningful response.
	 */
	public void setSelectedContractsContractType()
	{
	}

	/**
	 * Get a list of suggestions for contractsReplacementContractType.
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * the actual data.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with contractsReplacementContractType.   
	 */
	public List getContractsReplacementContractTypeSuggestions(Object partialInput)
	{
		return new ArrayList();
	}

	/**
	 * Index value corresponding to the row selected in the suggestion box 
	 * associated with contractsReplacementContractType.
	 */
	protected int selectedContractsReplacementContractTypeSuggestionIndex;

	/**
	 * Set index value indicating the selection in the suggestion box 
	 * associated with contractsReplacementContractType.
	 *
	 * @param index
	 *        Index value corresponding to the selected row. 
	 */
	public void setSelectedContractsReplacementContractTypeSuggestionIndex(int index)
	{
		selectedContractsReplacementContractTypeSuggestionIndex = index;
	}

	/**
	 * Respond to row selection in the suggestion box associated 
	 * with contractsReplacementContractType.   
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * a meaningful response.
	 */
	public void setSelectedContractsReplacementContractType()
	{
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