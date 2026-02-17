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
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplates;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatesAcrData;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplate;
import com.csc.fsg.life.pplus.producer.bo.AgentCommissionTemplatePlanTableOverrideData;



// business services
import com.csc.fsg.life.pplus.arch.service.AgreementTemplateMaintenanceService;

/**
 * Basic backing bean for the AgreementTemplateMaintenance event.
 */
public class AgreementTemplateMaintenanceBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.template.agreementtemplate";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AgentCommissionTemplate Business Object. */
	protected AgentCommissionTemplate agentCommissionTemplate;
	
	/** AgentCommissionTemplates Business Object. */
	protected AgentCommissionTemplates agentCommissionTemplates;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property advancePlanCode. */
	protected String advancePlanCode;

	/** Non-Business Object field for property templateInd. */
	protected boolean templateInd;

	/** Non-Business Object field for property referralFeeInd. */
	protected boolean referralFeeInd;

	/** Non-Business Object field for property expenseAllowanceInd. */
	protected boolean expenseAllowanceInd;

	/** Non-Business Object field for property serviceFeeInd. */
	protected boolean serviceFeeInd;

	/** Non-Business Object field for property netCommissionInd. */
	protected boolean netCommissionInd;

	/** Non-Business Object field for property waccIndicator. */
	protected String waccIndicator;

	/** Non-Business Object field for property reversionCode. */
	protected String reversionCode;

	/** Non-Business Object field for property statusMessage. */
	protected String statusMessage;

	/** Non-Business Object field for property rateOverrideDisplayMode. */
	protected String rateOverrideDisplayMode;

	/** Non-Business Object field for property coveragePlanCode. */
	protected String coveragePlanCode;

	/** Non-Business Object field for property productCode. */
	protected String productCode;

	/** Non-Business Object field for property commissionRateOverride. */
	protected Double commissionRateOverride;

	/** Non-Business Object field for property tableEntryOverride. */
	protected String tableEntryOverride;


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
		
		agentCommissionTemplate = (AgentCommissionTemplate)initObject(agentCommissionTemplate, AgentCommissionTemplate.class);
		agentCommissionTemplates = (AgentCommissionTemplates)initObject(agentCommissionTemplates, AgentCommissionTemplates.class);

		
		// Presentation only default values
		advancePlanCode = SelectHelper.getDefaultValue(getUserContext(), "AdvancePlanCode");
		waccIndicator = SelectHelper.getDefaultValue(getUserContext(), "WaccIndicator");
		reversionCode = SelectHelper.getDefaultValue(getUserContext(), "ReversionCode");
		productCode = SelectHelper.getDefaultValue(getUserContext(), "ProductCode");
		setInitialized(true);	
	}

	/**
	 * Gets the AgreementTemplateMaintenanceService business service.
	 * @return The service.
	 */
	public AgreementTemplateMaintenanceService getAgreementTemplateMaintenanceService()
	{
		return (AgreementTemplateMaintenanceService)getService("agreementTemplateMaintenanceService");
	}

	/**
	 * Returns the AgentCommissionTemplate business object.
	 * @return the AgentCommissionTemplate business object.
	 * @see #setAgentCommissionTemplate
	 */
	public AgentCommissionTemplate getAgentCommissionTemplate()
	{
		return agentCommissionTemplate;
	}
	
	/**
	 * Sets the AgentCommissionTemplate business object.
	 * @param agentCommissionTemplate the new value for the AgentCommissionTemplate business object.
	 * @see #getAgentCommissionTemplate
	 */
	public void setAgentCommissionTemplate(AgentCommissionTemplate agentCommissionTemplate)
	{
		this.agentCommissionTemplate = agentCommissionTemplate;
	}

	/**
	 * Returns the AgentCommissionTemplates business object.
	 * @return the AgentCommissionTemplates business object.
	 * @see #setAgentCommissionTemplates
	 */
	public AgentCommissionTemplates getAgentCommissionTemplates()
	{
		return agentCommissionTemplates;
	}
	
	/**
	 * Sets the AgentCommissionTemplates business object.
	 * @param agentCommissionTemplates the new value for the AgentCommissionTemplates business object.
	 * @see #getAgentCommissionTemplates
	 */
	public void setAgentCommissionTemplates(AgentCommissionTemplates agentCommissionTemplates)
	{
		this.agentCommissionTemplates = agentCommissionTemplates;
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
	 * Returns the AdvancePlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvancePlanCode presentation only field.
	 * @see #setAdvancePlanCode
	 */
	public String getAdvancePlanCode()
	{
		return advancePlanCode;
	}
		
	/**
	 * Sets the AdvancePlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvancePlanCode presentation only field.
	 * @see #getAdvancePlanCode
	 */
	public void setAdvancePlanCode(String value)
	{
		advancePlanCode = value;
	}

	/**
	 * Returns the TemplateInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TemplateInd presentation only field.
	 * @see #setTemplateInd
	 */
	public boolean getTemplateInd()
	{
		return templateInd;
	}
		
	/**
	 * Sets the TemplateInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TemplateInd presentation only field.
	 * @see #getTemplateInd
	 */
	public void setTemplateInd(boolean value)
	{
		templateInd = value;
	}

	/**
	 * Returns the ReferralFeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReferralFeeInd presentation only field.
	 * @see #setReferralFeeInd
	 */
	public boolean getReferralFeeInd()
	{
		return referralFeeInd;
	}
		
	/**
	 * Sets the ReferralFeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReferralFeeInd presentation only field.
	 * @see #getReferralFeeInd
	 */
	public void setReferralFeeInd(boolean value)
	{
		referralFeeInd = value;
	}

	/**
	 * Returns the ExpenseAllowanceInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ExpenseAllowanceInd presentation only field.
	 * @see #setExpenseAllowanceInd
	 */
	public boolean getExpenseAllowanceInd()
	{
		return expenseAllowanceInd;
	}
		
	/**
	 * Sets the ExpenseAllowanceInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ExpenseAllowanceInd presentation only field.
	 * @see #getExpenseAllowanceInd
	 */
	public void setExpenseAllowanceInd(boolean value)
	{
		expenseAllowanceInd = value;
	}

	/**
	 * Returns the ServiceFeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ServiceFeeInd presentation only field.
	 * @see #setServiceFeeInd
	 */
	public boolean getServiceFeeInd()
	{
		return serviceFeeInd;
	}
		
	/**
	 * Sets the ServiceFeeInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ServiceFeeInd presentation only field.
	 * @see #getServiceFeeInd
	 */
	public void setServiceFeeInd(boolean value)
	{
		serviceFeeInd = value;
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
	 * Returns the WaccIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WaccIndicator presentation only field.
	 * @see #setWaccIndicator
	 */
	public String getWaccIndicator()
	{
		return waccIndicator;
	}
		
	/**
	 * Sets the WaccIndicator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WaccIndicator presentation only field.
	 * @see #getWaccIndicator
	 */
	public void setWaccIndicator(String value)
	{
		waccIndicator = value;
	}

	/**
	 * Returns the ReversionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReversionCode presentation only field.
	 * @see #setReversionCode
	 */
	public String getReversionCode()
	{
		return reversionCode;
	}
		
	/**
	 * Sets the ReversionCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReversionCode presentation only field.
	 * @see #getReversionCode
	 */
	public void setReversionCode(String value)
	{
		reversionCode = value;
	}

	/**
	 * Returns the StatusMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatusMessage presentation only field.
	 * @see #setStatusMessage
	 */
	public String getStatusMessage()
	{
		return statusMessage;
	}
		
	/**
	 * Sets the StatusMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatusMessage presentation only field.
	 * @see #getStatusMessage
	 */
	public void setStatusMessage(String value)
	{
		statusMessage = value;
	}

	/**
	 * Returns the RateOverrideDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RateOverrideDisplayMode presentation only field.
	 * @see #setRateOverrideDisplayMode
	 */
	public String getRateOverrideDisplayMode()
	{
		return rateOverrideDisplayMode;
	}
		
	/**
	 * Sets the RateOverrideDisplayMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RateOverrideDisplayMode presentation only field.
	 * @see #getRateOverrideDisplayMode
	 */
	public void setRateOverrideDisplayMode(String value)
	{
		rateOverrideDisplayMode = value;
	}

	/**
	 * Returns the CoveragePlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CoveragePlanCode presentation only field.
	 * @see #setCoveragePlanCode
	 */
	public String getCoveragePlanCode()
	{
		return coveragePlanCode;
	}
		
	/**
	 * Sets the CoveragePlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CoveragePlanCode presentation only field.
	 * @see #getCoveragePlanCode
	 */
	public void setCoveragePlanCode(String value)
	{
		coveragePlanCode = value;
	}

	/**
	 * Returns the ProductCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductCode presentation only field.
	 * @see #setProductCode
	 */
	public String getProductCode()
	{
		return productCode;
	}
		
	/**
	 * Sets the ProductCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductCode presentation only field.
	 * @see #getProductCode
	 */
	public void setProductCode(String value)
	{
		productCode = value;
	}

	/**
	 * Returns the CommissionRateOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CommissionRateOverride presentation only field.
	 * @see #setCommissionRateOverride
	 */
	public Double getCommissionRateOverride()
	{
		return commissionRateOverride;
	}
		
	/**
	 * Sets the CommissionRateOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CommissionRateOverride presentation only field.
	 * @see #getCommissionRateOverride
	 */
	public void setCommissionRateOverride(Double value)
	{
		commissionRateOverride = value;
	}

	/**
	 * Returns the TableEntryOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TableEntryOverride presentation only field.
	 * @see #setTableEntryOverride
	 */
	public String getTableEntryOverride()
	{
		return tableEntryOverride;
	}
		
	/**
	 * Sets the TableEntryOverride presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TableEntryOverride presentation only field.
	 * @see #getTableEntryOverride
	 */
	public void setTableEntryOverride(String value)
	{
		tableEntryOverride = value;
	}



	/**
	 * Selected rows for agentCommissionTemplatesAcrData table.
	 */
	private String agentCommissionTemplatesAcrDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentCommissionTemplatesAcrData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentCommissionTemplatesAcrDataSelectedRows
	 */
	public String getAgentCommissionTemplatesAcrDataSelectedRows()
	{
		return agentCommissionTemplatesAcrDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentCommissionTemplatesAcrDataClearSelectedRows(ActionEvent e)	
	{
		agentCommissionTemplatesAcrDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentCommissionTemplatesAcrData table. 
	 * @param value the new selected rows.
	 * @see #getAgentCommissionTemplatesAcrDataSelectedRows
	 */
	public void setAgentCommissionTemplatesAcrDataSelectedRows(String value)
	{
		agentCommissionTemplatesAcrDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentCommissionTemplatesAcrData.
	 * @return the selected object from table agentCommissionTemplatesAcrData.
	 */
	protected AgentCommissionTemplatesAcrData getAgentCommissionTemplatesAcrDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentCommissionTemplatesAcrDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentCommissionTemplatesAcrData)agentCommissionTemplatesAcrDataTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for agentCommissionTemplatesAcrData table.
	 */
	protected SortHelper agentCommissionTemplatesAcrDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentCommissionTemplatesAcrData table.
	 * @return the SortHelper object for the AgentCommissionTemplatesAcrData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentCommissionTemplatesAcrDataSorter()
	{
		return agentCommissionTemplatesAcrDataSorter;
	}
	
	/**
	 * Data model for agentCommissionTemplatesAcrData table.
	 */
	protected List agentCommissionTemplatesAcrDataTableModel = null;

    /**
	 * Returns the data model for the agentCommissionTemplatesAcrData table.
	 * @return the data model for the agentCommissionTemplatesAcrData table.
	 */
	public List getAgentCommissionTemplatesAcrDataTableModel()
	{	
		List valuesBO = getAgentCommissionTemplates().getAgentCommissionTemplatesAcrData();

		// Build a new list so sorting doesn't affect business object.
		agentCommissionTemplatesAcrDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentCommissionTemplatesAcrDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentCommissionTemplatesAcrDataSorter.sort(agentCommissionTemplatesAcrDataTableModel);

		return agentCommissionTemplatesAcrDataTableModel;
	}
	


	/**
	 * Selected rows for agentCommissionTemplatePlanTableOverrideData table.
	 */
	private String agentCommissionTemplatePlanTableOverrideDataSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgentCommissionTemplatePlanTableOverrideData table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgentCommissionTemplatePlanTableOverrideDataSelectedRows
	 */
	public String getAgentCommissionTemplatePlanTableOverrideDataSelectedRows()
	{
		return agentCommissionTemplatePlanTableOverrideDataSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agentCommissionTemplatePlanTableOverrideDataClearSelectedRows(ActionEvent e)	
	{
		agentCommissionTemplatePlanTableOverrideDataSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgentCommissionTemplatePlanTableOverrideData table. 
	 * @param value the new selected rows.
	 * @see #getAgentCommissionTemplatePlanTableOverrideDataSelectedRows
	 */
	public void setAgentCommissionTemplatePlanTableOverrideDataSelectedRows(String value)
	{
		agentCommissionTemplatePlanTableOverrideDataSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agentCommissionTemplatePlanTableOverrideData.
	 * @return the selected object from table agentCommissionTemplatePlanTableOverrideData.
	 */
	protected AgentCommissionTemplatePlanTableOverrideData getAgentCommissionTemplatePlanTableOverrideDataSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgentCommissionTemplatePlanTableOverrideDataSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgentCommissionTemplatePlanTableOverrideData)agentCommissionTemplatePlanTableOverrideDataTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for agentCommissionTemplatePlanTableOverrideData table.
	 */
	protected SortHelper agentCommissionTemplatePlanTableOverrideDataSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgentCommissionTemplatePlanTableOverrideData table.
	 * @return the SortHelper object for the AgentCommissionTemplatePlanTableOverrideData table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgentCommissionTemplatePlanTableOverrideDataSorter()
	{
		return agentCommissionTemplatePlanTableOverrideDataSorter;
	}
	
	/**
	 * Data model for agentCommissionTemplatePlanTableOverrideData table.
	 */
	protected List agentCommissionTemplatePlanTableOverrideDataTableModel = null;

    /**
	 * Returns the data model for the agentCommissionTemplatePlanTableOverrideData table.
	 * @return the data model for the agentCommissionTemplatePlanTableOverrideData table.
	 */
	public List getAgentCommissionTemplatePlanTableOverrideDataTableModel()
	{	
		List valuesBO = getAgentCommissionTemplate().getAgentCommissionTemplatePlanTableOverrideData();

		// Build a new list so sorting doesn't affect business object.
		agentCommissionTemplatePlanTableOverrideDataTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agentCommissionTemplatePlanTableOverrideDataTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agentCommissionTemplatePlanTableOverrideDataSorter.sort(agentCommissionTemplatePlanTableOverrideDataTableModel);

		return agentCommissionTemplatePlanTableOverrideDataTableModel;
	}
	

	/**
	 * Build list of choices for agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataContractTypeCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionTemplateAgentCommissionTemplateAgentCommissionDataContractTypeCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData(), "contractTypeCode", getAgentCommissionTemplate().getAgentCommissionTemplateAgentCommissionData().getContractTypeCode());
	}
	

	/**
	 * Build list of choices for agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataAdvancePlanCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionTemplateAgentCommissionTemplateAgentCommissionDataAdvancePlanCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AdvancePlanCode");
	}
	

	/**
	 * Build list of choices for agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataWaccIndicator.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionTemplateAgentCommissionTemplateAgentCommissionDataWaccIndicatorOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "WaccIndicator");
	}
	

	/**
	 * Build list of choices for agentCommissionTemplateAgentCommissionTemplateAgentCommissionDataReversionCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAgentCommissionTemplateAgentCommissionTemplateAgentCommissionDataReversionCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ReversionCode");
	}
	

	/**
	 * Build list of choices for productCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProductCode");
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