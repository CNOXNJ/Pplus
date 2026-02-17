package com.csc.fsg.life.webapp.pplus.rules;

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
import com.csc.fsg.life.pplus.arch.bo.PrhiModel;
import com.csc.fsg.life.pplus.arch.bo.PrhiTableModel;
import com.csc.fsg.life.pplus.arch.bo.Prhis1Model;



// business services
import com.csc.fsg.life.pplus.arch.service.ProductHierarchyIndexService;

/**
 * Basic backing bean for the ProductHierarchyIndex event.
 */
public class ProductHierarchyIndexBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** PrhiTableModel Business Object. */
	protected PrhiTableModel prhiTableModel;
	
	/** PrhiModel Business Object. */
	protected PrhiModel prhiModel;
	
	/** List supporting table for object Prhis1Model. */
	protected List prhis1Model = new ArrayList();

	/** Non-Business Object field for property page. */
	protected String page;

	/** Non-Business Object field for property prhiOperation. */
	protected String prhiOperation;

	/** Non-Business Object field for property prhis1Operation. */
	protected String prhis1Operation;

	/** Non-Business Object field for property productCode. */
	protected String productCode;

	/** Non-Business Object field for property groupCode. */
	protected String groupCode;

	/** Non-Business Object field for property detailGroupInd. */
	protected String detailGroupInd;

	/** Non-Business Object field for property prhis1ProductOrGroup. */
	protected String prhis1ProductOrGroup;

	/** Non-Business Object field for property prhis1PlanCode. */
	protected String prhis1PlanCode;

	/** Non-Business Object field for property prhis1ProdGroup. */
	protected String prhis1ProdGroup;

	/** Non-Business Object field for property prhis1GroupPriority. */
	protected Long prhis1GroupPriority;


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
		
		prhiTableModel = (PrhiTableModel)initObject(prhiTableModel, PrhiTableModel.class);
		prhiModel = (PrhiModel)initObject(prhiModel, PrhiModel.class);

		
		// Presentation only default values
		productCode = SelectHelper.getDefaultValue(getUserContext(), "ProductCodes");
		groupCode = SelectHelper.getDefaultValue(getUserContext(), "PRHIS1Prod_Group");
		detailGroupInd = SelectHelper.getDefaultValue(getUserContext(), "DetailGroupInd");
		prhis1ProdGroup = SelectHelper.getDefaultValue(getUserContext(), "PRHIS1Prod_Group");
		setInitialized(true);	
	}

	/**
	 * Gets the ProductHierarchyIndexService business service.
	 * @return The service.
	 */
	public ProductHierarchyIndexService getProductHierarchyIndexService()
	{
		return (ProductHierarchyIndexService)getService("productHierarchyIndexService");
	}

	/**
	 * Returns the PrhiTableModel business object.
	 * @return the PrhiTableModel business object.
	 * @see #setPrhiTableModel
	 */
	public PrhiTableModel getPrhiTableModel()
	{
		return prhiTableModel;
	}
	
	/**
	 * Sets the PrhiTableModel business object.
	 * @param prhiTableModel the new value for the PrhiTableModel business object.
	 * @see #getPrhiTableModel
	 */
	public void setPrhiTableModel(PrhiTableModel prhiTableModel)
	{
		this.prhiTableModel = prhiTableModel;
	}

	/**
	 * Returns the PrhiModel business object.
	 * @return the PrhiModel business object.
	 * @see #setPrhiModel
	 */
	public PrhiModel getPrhiModel()
	{
		return prhiModel;
	}
	
	/**
	 * Sets the PrhiModel business object.
	 * @param prhiModel the new value for the PrhiModel business object.
	 * @see #getPrhiModel
	 */
	public void setPrhiModel(PrhiModel prhiModel)
	{
		this.prhiModel = prhiModel;
	}

	/**
	 * Returns the list of Prhis1Model objects. 
	 * @return the list of Prhis1Model objects. 
	 */
	public List getPrhis1Model()
	{
		return prhis1Model;
	}

	/**
	 * Returns the Page presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Page presentation only field.
	 * @see #setPage
	 */
	public String getPage()
	{
		return page;
	}
		
	/**
	 * Sets the Page presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Page presentation only field.
	 * @see #getPage
	 */
	public void setPage(String value)
	{
		page = value;
	}

	/**
	 * Returns the PrhiOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PrhiOperation presentation only field.
	 * @see #setPrhiOperation
	 */
	public String getPrhiOperation()
	{
		return prhiOperation;
	}
		
	/**
	 * Sets the PrhiOperation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PrhiOperation presentation only field.
	 * @see #getPrhiOperation
	 */
	public void setPrhiOperation(String value)
	{
		prhiOperation = value;
	}

	/**
	 * Returns the Prhis1Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Prhis1Operation presentation only field.
	 * @see #setPrhis1Operation
	 */
	public String getPrhis1Operation()
	{
		return prhis1Operation;
	}
		
	/**
	 * Sets the Prhis1Operation presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Prhis1Operation presentation only field.
	 * @see #getPrhis1Operation
	 */
	public void setPrhis1Operation(String value)
	{
		prhis1Operation = value;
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
	 * Returns the GroupCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GroupCode presentation only field.
	 * @see #setGroupCode
	 */
	public String getGroupCode()
	{
		return groupCode;
	}
		
	/**
	 * Sets the GroupCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GroupCode presentation only field.
	 * @see #getGroupCode
	 */
	public void setGroupCode(String value)
	{
		groupCode = value;
	}

	/**
	 * Returns the DetailGroupInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DetailGroupInd presentation only field.
	 * @see #setDetailGroupInd
	 */
	public String getDetailGroupInd()
	{
		return detailGroupInd;
	}
		
	/**
	 * Sets the DetailGroupInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DetailGroupInd presentation only field.
	 * @see #getDetailGroupInd
	 */
	public void setDetailGroupInd(String value)
	{
		detailGroupInd = value;
	}

	/**
	 * Returns the Prhis1ProductOrGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Prhis1ProductOrGroup presentation only field.
	 * @see #setPrhis1ProductOrGroup
	 */
	public String getPrhis1ProductOrGroup()
	{
		return prhis1ProductOrGroup;
	}
		
	/**
	 * Sets the Prhis1ProductOrGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Prhis1ProductOrGroup presentation only field.
	 * @see #getPrhis1ProductOrGroup
	 */
	public void setPrhis1ProductOrGroup(String value)
	{
		prhis1ProductOrGroup = value;
	}

	/**
	 * Returns the Prhis1PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Prhis1PlanCode presentation only field.
	 * @see #setPrhis1PlanCode
	 */
	public String getPrhis1PlanCode()
	{
		return prhis1PlanCode;
	}
		
	/**
	 * Sets the Prhis1PlanCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Prhis1PlanCode presentation only field.
	 * @see #getPrhis1PlanCode
	 */
	public void setPrhis1PlanCode(String value)
	{
		prhis1PlanCode = value;
	}

	/**
	 * Returns the Prhis1ProdGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Prhis1ProdGroup presentation only field.
	 * @see #setPrhis1ProdGroup
	 */
	public String getPrhis1ProdGroup()
	{
		return prhis1ProdGroup;
	}
		
	/**
	 * Sets the Prhis1ProdGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Prhis1ProdGroup presentation only field.
	 * @see #getPrhis1ProdGroup
	 */
	public void setPrhis1ProdGroup(String value)
	{
		prhis1ProdGroup = value;
	}

	/**
	 * Returns the Prhis1GroupPriority presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Prhis1GroupPriority presentation only field.
	 * @see #setPrhis1GroupPriority
	 */
	public Long getPrhis1GroupPriority()
	{
		return prhis1GroupPriority;
	}
		
	/**
	 * Sets the Prhis1GroupPriority presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Prhis1GroupPriority presentation only field.
	 * @see #getPrhis1GroupPriority
	 */
	public void setPrhis1GroupPriority(Long value)
	{
		prhis1GroupPriority = value;
	}



	/**
	 * Selected rows for prhiModel table.
	 */
	private String prhiModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PrhiModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPrhiModelSelectedRows
	 */
	public String getPrhiModelSelectedRows()
	{
		return prhiModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void prhiModelClearSelectedRows(ActionEvent e)	
	{
		prhiModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PrhiModel table. 
	 * @param value the new selected rows.
	 * @see #getPrhiModelSelectedRows
	 */
	public void setPrhiModelSelectedRows(String value)
	{
		prhiModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table prhiModel.
	 * @return the selected object from table prhiModel.
	 */
	protected PrhiModel getPrhiModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPrhiModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PrhiModel)prhiModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable prhiModelData;
    
    public HtmlDataTable getPrhiModelData()
    {
        return prhiModelData;
    }
    
    public void setPrhiModelData(HtmlDataTable prhiModelData)
    {
        this.prhiModelData = prhiModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void prhiModelDataClearSelectedPage()
    {
    	if (prhiModelData != null)
    	prhiModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller prhiModelDataScroller;
    
    public HtmlDataScroller getPrhiModelDataScroller()
    {
        return prhiModelDataScroller;
    }
    
    public void setPrhiModelDataScroller(HtmlDataScroller prhiModelDataScroller)
    {
        this.prhiModelDataScroller = prhiModelDataScroller;
    }
    
    /**
     *	Set the PrhiModelDataScroller to the last page.
     */
    public void setPrhiModelDataScrollerToLastPage()
    {
		int rows = prhiModelDataScroller.getRows();
		int pageCount = prhiModelDataScroller.getPageCount();
		prhiModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for prhiModel table.
	 */
	protected SortHelper prhiModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PrhiModel table.
	 * @return the SortHelper object for the PrhiModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPrhiModelSorter()
	{
		return prhiModelSorter;
	}
	
	/**
	 * Data model for prhiModel table.
	 */
	protected List prhiModelTableModel = null;

    /**
	 * Returns the data model for the prhiModel table.
	 * @return the data model for the prhiModel table.
	 */
	public List getPrhiModelTableModel()
	{	
		List valuesBO = getPrhiTableModel().getPrhiModel();

		// Build a new list so sorting doesn't affect business object.
		prhiModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			prhiModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		prhiModelSorter.sort(prhiModelTableModel);

		return prhiModelTableModel;
	}
	


	/**
	 * Selected rows for prhis1Model table.
	 */
	private String prhis1ModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the Prhis1Model table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPrhis1ModelSelectedRows
	 */
	public String getPrhis1ModelSelectedRows()
	{
		return prhis1ModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void prhis1ModelClearSelectedRows(ActionEvent e)	
	{
		prhis1ModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the Prhis1Model table. 
	 * @param value the new selected rows.
	 * @see #getPrhis1ModelSelectedRows
	 */
	public void setPrhis1ModelSelectedRows(String value)
	{
		prhis1ModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table prhis1Model.
	 * @return the selected object from table prhis1Model.
	 */
	protected Prhis1Model getPrhis1ModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPrhis1ModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (Prhis1Model)prhis1ModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable prhis1ModelData;
    
    public HtmlDataTable getPrhis1ModelData()
    {
        return prhis1ModelData;
    }
    
    public void setPrhis1ModelData(HtmlDataTable prhis1ModelData)
    {
        this.prhis1ModelData = prhis1ModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void prhis1ModelDataClearSelectedPage()
    {
    	if (prhis1ModelData != null)
    	prhis1ModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller prhis1ModelDataScroller;
    
    public HtmlDataScroller getPrhis1ModelDataScroller()
    {
        return prhis1ModelDataScroller;
    }
    
    public void setPrhis1ModelDataScroller(HtmlDataScroller prhis1ModelDataScroller)
    {
        this.prhis1ModelDataScroller = prhis1ModelDataScroller;
    }
    
    /**
     *	Set the Prhis1ModelDataScroller to the last page.
     */
    public void setPrhis1ModelDataScrollerToLastPage()
    {
		int rows = prhis1ModelDataScroller.getRows();
		int pageCount = prhis1ModelDataScroller.getPageCount();
		prhis1ModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for prhis1Model table.
	 */
	protected SortHelper prhis1ModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Prhis1Model table.
	 * @return the SortHelper object for the Prhis1Model table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPrhis1ModelSorter()
	{
		return prhis1ModelSorter;
	}
	
	/**
	 * Data model for prhis1Model table.
	 */
	protected List prhis1ModelTableModel = null;

    /**
	 * Returns the data model for the prhis1Model table.
	 * @return the data model for the prhis1Model table.
	 */
	public List getPrhis1ModelTableModel()
	{	
		List valuesBO = getPrhis1Model();

		// Build a new list so sorting doesn't affect business object.
		prhis1ModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			prhis1ModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		prhis1ModelSorter.sort(prhis1ModelTableModel);

		return prhis1ModelTableModel;
	}
	

	/**
	 * Build list of choices for productCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ProductCodes");
	}
	

	/**
	 * Build list of choices for prhiModelPlanCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPrhiModelPlanCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getPrhiModel(), "planCode", getPrhiModel().getPlanCode());
	}
	

	/**
	 * Build list of choices for groupCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getGroupCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PRHIS1Prod_Group");
	}
	

	/**
	 * Build list of choices for detailGroupInd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDetailGroupIndOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "DetailGroupInd");
	}
	

	/**
	 * Build list of choices for prhis1ProdGroup.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPrhis1ProdGroupOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PRHIS1Prod_Group");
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