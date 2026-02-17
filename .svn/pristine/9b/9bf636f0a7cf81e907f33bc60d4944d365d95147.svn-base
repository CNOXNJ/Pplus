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
import com.csc.fsg.life.pplus.arch.bo.ContractCustom;
import com.csc.fsg.life.pplus.arch.bo.AgreementCustom;




/**
 * Basic backing bean for the TemplateContractsAgreements event.
 */
public class TemplateContractsAgreementsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** List supporting table for object ContractCustom. */
	protected List contractCustom = new ArrayList();

	/** List supporting table for object AgreementCustom. */
	protected List agreementCustom = new ArrayList();

	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property templateId. */
	protected String templateId;

	/** Non-Business Object field for property templateName. */
	protected String templateName;

	/** Non-Business Object field for property contractsSelected. */
	protected boolean contractsSelected;

	/** Non-Business Object field for property agreementsSelected. */
	protected boolean agreementsSelected;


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
		

		setInitialized(true);	
	}


	/**
	 * Returns the list of ContractCustom objects. 
	 * @return the list of ContractCustom objects. 
	 */
	public List getContractCustom()
	{
		return contractCustom;
	}

	/**
	 * Returns the list of AgreementCustom objects. 
	 * @return the list of AgreementCustom objects. 
	 */
	public List getAgreementCustom()
	{
		return agreementCustom;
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
	 * Returns the TemplateId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TemplateId presentation only field.
	 * @see #setTemplateId
	 */
	public String getTemplateId()
	{
		return templateId;
	}
		
	/**
	 * Sets the TemplateId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TemplateId presentation only field.
	 * @see #getTemplateId
	 */
	public void setTemplateId(String value)
	{
		templateId = value;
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
	 * Returns the ContractsSelected presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ContractsSelected presentation only field.
	 * @see #setContractsSelected
	 */
	public boolean getContractsSelected()
	{
		return contractsSelected;
	}
		
	/**
	 * Sets the ContractsSelected presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ContractsSelected presentation only field.
	 * @see #getContractsSelected
	 */
	public void setContractsSelected(boolean value)
	{
		contractsSelected = value;
	}

	/**
	 * Returns the AgreementsSelected presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgreementsSelected presentation only field.
	 * @see #setAgreementsSelected
	 */
	public boolean getAgreementsSelected()
	{
		return agreementsSelected;
	}
		
	/**
	 * Sets the AgreementsSelected presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgreementsSelected presentation only field.
	 * @see #getAgreementsSelected
	 */
	public void setAgreementsSelected(boolean value)
	{
		agreementsSelected = value;
	}



	/**
	 * Selected rows for contractCustom table.
	 */
	private String contractCustomSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ContractCustom table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setContractCustomSelectedRows
	 */
	public String getContractCustomSelectedRows()
	{
		return contractCustomSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void contractCustomClearSelectedRows(ActionEvent e)	
	{
		contractCustomSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ContractCustom table. 
	 * @param value the new selected rows.
	 * @see #getContractCustomSelectedRows
	 */
	public void setContractCustomSelectedRows(String value)
	{
		contractCustomSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table contractCustom.
	 * @return the selected object from table contractCustom.
	 */
	protected ContractCustom getContractCustomSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getContractCustomSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ContractCustom)contractCustomTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable contractCustomData;
    
    public HtmlDataTable getContractCustomData()
    {
        return contractCustomData;
    }
    
    public void setContractCustomData(HtmlDataTable contractCustomData)
    {
        this.contractCustomData = contractCustomData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void contractCustomDataClearSelectedPage()
    {
    	if (contractCustomData != null)
    	contractCustomData.setFirst(0);
    }
    
    private transient HtmlDataScroller contractCustomDataScroller;
    
    public HtmlDataScroller getContractCustomDataScroller()
    {
        return contractCustomDataScroller;
    }
    
    public void setContractCustomDataScroller(HtmlDataScroller contractCustomDataScroller)
    {
        this.contractCustomDataScroller = contractCustomDataScroller;
    }
    
    /**
     *	Set the ContractCustomDataScroller to the last page.
     */
    public void setContractCustomDataScrollerToLastPage()
    {
		int rows = contractCustomDataScroller.getRows();
		int pageCount = contractCustomDataScroller.getPageCount();
		contractCustomData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for contractCustom table.
	 */
	protected SortHelper contractCustomSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ContractCustom table.
	 * @return the SortHelper object for the ContractCustom table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getContractCustomSorter()
	{
		return contractCustomSorter;
	}
	
	/**
	 * Data model for contractCustom table.
	 */
	protected List contractCustomTableModel = null;

    /**
	 * Returns the data model for the contractCustom table.
	 * @return the data model for the contractCustom table.
	 */
	public List getContractCustomTableModel()
	{	
		List valuesBO = getContractCustom();

		// Build a new list so sorting doesn't affect business object.
		contractCustomTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			contractCustomTableModel.add(valuesBO.get(i));
		}

		// Sort list
		contractCustomSorter.sort(contractCustomTableModel);

		return contractCustomTableModel;
	}
	


	/**
	 * Selected rows for agreementCustom table.
	 */
	private String agreementCustomSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AgreementCustom table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAgreementCustomSelectedRows
	 */
	public String getAgreementCustomSelectedRows()
	{
		return agreementCustomSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void agreementCustomClearSelectedRows(ActionEvent e)	
	{
		agreementCustomSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AgreementCustom table. 
	 * @param value the new selected rows.
	 * @see #getAgreementCustomSelectedRows
	 */
	public void setAgreementCustomSelectedRows(String value)
	{
		agreementCustomSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table agreementCustom.
	 * @return the selected object from table agreementCustom.
	 */
	protected AgreementCustom getAgreementCustomSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAgreementCustomSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AgreementCustom)agreementCustomTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable agreementCustomData;
    
    public HtmlDataTable getAgreementCustomData()
    {
        return agreementCustomData;
    }
    
    public void setAgreementCustomData(HtmlDataTable agreementCustomData)
    {
        this.agreementCustomData = agreementCustomData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void agreementCustomDataClearSelectedPage()
    {
    	if (agreementCustomData != null)
    	agreementCustomData.setFirst(0);
    }
    
    private transient HtmlDataScroller agreementCustomDataScroller;
    
    public HtmlDataScroller getAgreementCustomDataScroller()
    {
        return agreementCustomDataScroller;
    }
    
    public void setAgreementCustomDataScroller(HtmlDataScroller agreementCustomDataScroller)
    {
        this.agreementCustomDataScroller = agreementCustomDataScroller;
    }
    
    /**
     *	Set the AgreementCustomDataScroller to the last page.
     */
    public void setAgreementCustomDataScrollerToLastPage()
    {
		int rows = agreementCustomDataScroller.getRows();
		int pageCount = agreementCustomDataScroller.getPageCount();
		agreementCustomData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for agreementCustom table.
	 */
	protected SortHelper agreementCustomSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AgreementCustom table.
	 * @return the SortHelper object for the AgreementCustom table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAgreementCustomSorter()
	{
		return agreementCustomSorter;
	}
	
	/**
	 * Data model for agreementCustom table.
	 */
	protected List agreementCustomTableModel = null;

    /**
	 * Returns the data model for the agreementCustom table.
	 * @return the data model for the agreementCustom table.
	 */
	public List getAgreementCustomTableModel()
	{	
		List valuesBO = getAgreementCustom();

		// Build a new list so sorting doesn't affect business object.
		agreementCustomTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			agreementCustomTableModel.add(valuesBO.get(i));
		}

		// Sort list
		agreementCustomSorter.sort(agreementCustomTableModel);

		return agreementCustomTableModel;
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