package com.csc.fsg.life.webapp.pplus.template;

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
import com.csc.fsg.life.pplus.template.bo.ContractsTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractTemplate;
import com.csc.fsg.life.pplus.template.bo.ContractsTemplateContracts;



// business services
import com.csc.fsg.life.pplus.arch.service.ContractTemplateMaintenanceService;

/**
 * Basic backing bean for the ContractTemplateMaintenance event.
 */
public class ContractTemplateMaintenanceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.template.contracttemplate";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** ContractsTemplate Business Object. */
	protected ContractsTemplate contractsTemplate;
	
	/** ContractTemplate Business Object. */
	protected ContractTemplate contractTemplate;
	
	/** List supporting table for object ContractTypeSuggestions. */
	protected List contractTypeSuggestions = new ArrayList();

	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property templateName. */
	protected String templateName;

	/** Non-Business Object field for property contractTypeDisplayValue. */
	protected String contractTypeDisplayValue;

	/** Non-Business Object field for property statusCode. */
	protected String statusCode;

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
		
		contractsTemplate = (ContractsTemplate)initObject(contractsTemplate, ContractsTemplate.class);
		contractTemplate = (ContractTemplate)initObject(contractTemplate, ContractTemplate.class);

		
		// Presentation only default values
		statusCode = SelectHelper.getDefaultValue(getUserContext(), "ContractStatusCode");
		abcFactor1 = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		abcFactor = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		commissionVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		serviceFeeVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		expAllowanceVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		abcVestingDuration = SelectHelper.getDefaultValue(getUserContext(), "Number1Through99");
		setInitialized(true);	
	}

	/**
	 * Gets the ContractTemplateMaintenanceService business service.
	 * @return The service.
	 */
	public ContractTemplateMaintenanceService getContractTemplateMaintenanceService()
	{
		return (ContractTemplateMaintenanceService)getService("contractTemplateMaintenanceService");
	}

	/**
	 * Returns the ContractsTemplate business object.
	 * @return the ContractsTemplate business object.
	 * @see #setContractsTemplate
	 */
	public ContractsTemplate getContractsTemplate()
	{
		return contractsTemplate;
	}
	
	/**
	 * Sets the ContractsTemplate business object.
	 * @param contractsTemplate the new value for the ContractsTemplate business object.
	 * @see #getContractsTemplate
	 */
	public void setContractsTemplate(ContractsTemplate contractsTemplate)
	{
		this.contractsTemplate = contractsTemplate;
	}

	/**
	 * Returns the ContractTemplate business object.
	 * @return the ContractTemplate business object.
	 * @see #setContractTemplate
	 */
	public ContractTemplate getContractTemplate()
	{
		return contractTemplate;
	}
	
	/**
	 * Sets the ContractTemplate business object.
	 * @param contractTemplate the new value for the ContractTemplate business object.
	 * @see #getContractTemplate
	 */
	public void setContractTemplate(ContractTemplate contractTemplate)
	{
		this.contractTemplate = contractTemplate;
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
	 * Selected rows for contractsTemplateContracts table.
	 */
	private String contractsTemplateContractsSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ContractsTemplateContracts table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setContractsTemplateContractsSelectedRows
	 */
	public String getContractsTemplateContractsSelectedRows()
	{
		return contractsTemplateContractsSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void contractsTemplateContractsClearSelectedRows(ActionEvent e)	
	{
		contractsTemplateContractsSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ContractsTemplateContracts table. 
	 * @param value the new selected rows.
	 * @see #getContractsTemplateContractsSelectedRows
	 */
	public void setContractsTemplateContractsSelectedRows(String value)
	{
		contractsTemplateContractsSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table contractsTemplateContracts.
	 * @return the selected object from table contractsTemplateContracts.
	 */
	protected ContractsTemplateContracts getContractsTemplateContractsSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getContractsTemplateContractsSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ContractsTemplateContracts)contractsTemplateContractsTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for contractsTemplateContracts table.
	 */
	protected SortHelper contractsTemplateContractsSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ContractsTemplateContracts table.
	 * @return the SortHelper object for the ContractsTemplateContracts table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getContractsTemplateContractsSorter()
	{
		return contractsTemplateContractsSorter;
	}
	
	/**
	 * Data model for contractsTemplateContracts table.
	 */
	protected List contractsTemplateContractsTableModel = null;

    /**
	 * Returns the data model for the contractsTemplateContracts table.
	 * @return the data model for the contractsTemplateContracts table.
	 */
	public List getContractsTemplateContractsTableModel()
	{	
		List valuesBO = getContractsTemplate().getContractsTemplateContracts();

		// Build a new list so sorting doesn't affect business object.
		contractsTemplateContractsTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			contractsTemplateContractsTableModel.add(valuesBO.get(i));
		}

		// Sort list
		contractsTemplateContractsSorter.sort(contractsTemplateContractsTableModel);

		return contractsTemplateContractsTableModel;
	}
	

	/**
	 * Build list of choices for statusCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatusCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ContractStatusCode");
	}
	

	/**
	 * Build list of choices for contractTemplateAbcQualifier.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractTemplateAbcQualifierOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContractTemplate(), "abcQualifier", getContractTemplate().getAbcQualifier());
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
	 * Build list of choices for contractTemplateVestingRule.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractTemplateVestingRuleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContractTemplate(), "vestingRule", getContractTemplate().getVestingRule());
	}
	

	/**
	 * Build list of choices for contractTemplateCommissionVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractTemplateCommissionVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContractTemplate(), "commissionVestingCode", getContractTemplate().getCommissionVestingCode());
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
	 * Build list of choices for contractTemplateServiceFeeVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractTemplateServiceFeeVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContractTemplate(), "serviceFeeVestingCode", getContractTemplate().getServiceFeeVestingCode());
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
	 * Build list of choices for contractTemplateExpAllowanceVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractTemplateExpAllowanceVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContractTemplate(), "expAllowanceVestingCode", getContractTemplate().getExpAllowanceVestingCode());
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
	 * Build list of choices for contractTemplateAbcVestingCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getContractTemplateAbcVestingCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getContractTemplate(), "abcVestingCode", getContractTemplate().getAbcVestingCode());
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
	 * Get a list of suggestions for contractTemplateContractType.
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * the actual data.
	 *
	 * @param partialInput
	 *        The partial input accumulated in the text control associated with 
	 *        the suggestion box, from which this method call is originating.
	 *
	 * @return The list of items used to populate the suggestion box
	 *         associated with contractTemplateContractType.   
	 */
	public List getContractTemplateContractTypeSuggestions(Object partialInput)
	{
		return new ArrayList();
	}

	/**
	 * Index value corresponding to the row selected in the suggestion box 
	 * associated with contractTemplateContractType.
	 */
	protected int selectedContractTemplateContractTypeSuggestionIndex;

	/**
	 * Set index value indicating the selection in the suggestion box 
	 * associated with contractTemplateContractType.
	 *
	 * @param index
	 *        Index value corresponding to the selected row. 
	 */
	public void setSelectedContractTemplateContractTypeSuggestionIndex(int index)
	{
		selectedContractTemplateContractTypeSuggestionIndex = index;
	}

	/**
	 * Respond to row selection in the suggestion box associated 
	 * with contractTemplateContractType.   
	 * <p>
	 * This method should be overridden in a subclass, in order to provide 
	 * a meaningful response.
	 */
	public void setSelectedContractTemplateContractType()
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