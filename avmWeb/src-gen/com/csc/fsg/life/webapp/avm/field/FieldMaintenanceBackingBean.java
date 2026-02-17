package com.csc.fsg.life.webapp.avm.field;

import java.util.*;
import java.text.DecimalFormat;
import javax.faces.component.*;
import javax.faces.component.html.*;
import javax.faces.event.ValueChangeEvent;
import javax.faces.event.ActionEvent;
import javax.faces.model.*;

import org.apache.myfaces.custom.datascroller.HtmlDataScroller;

// utilities
import com.csc.fsg.life.webapp.util.SelectHelper;
import com.csc.fsg.life.webapp.util.SortHelper;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.avm.AllowableValuesHelper;
import com.csc.fsg.life.webapp.avm.common.*;

// business objects
import com.csc.fsg.life.avm.arch.bo.*;



// business services
import com.csc.fsg.life.avm.arch.service.*;

/**
 * Basic backing bean for the FieldMaintenance event.
 */
public class FieldMaintenanceBackingBean 
    extends AvmBaseBackingBean 
    implements LifeInitBean 
{
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** AvFieldIndexModel Business Object. */
	protected AvFieldIndexModel avFieldIndexModel;
	
	/** List supporting table for object FieldIndex. */
	protected List fieldIndex = new ArrayList();

	/** Presentation only field for property companyKey. */
	protected String companyKey;
	
	/** Presentation only field for property product. */
	protected String product;
	
	/** Presentation only field for property trxCode. */
	protected String trxCode;
	
	/** Presentation only field for property searchText. */
	protected String searchText;
	
	/** Presentation only field for property searchOption. */
	protected String searchOption;
	
	/** Presentation only field for property projectId. */
	protected String projectId;
	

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
		submitAuthority = checkSubmitAuthority();
		
		avFieldIndexModel = (AvFieldIndexModel)initObject(avFieldIndexModel, AvFieldIndexModel.class);

		setInitialized(true);	
	}

	/**
	 * Gets the FieldMaintenanceService business service.
	 * @return The service.
	 */
	public FieldMaintenanceService getFieldMaintenanceService()
	{
		return (FieldMaintenanceService)getService("fieldMaintenanceService");
	}

	/**
	 * Returns the AvFieldIndexModel business object.
	 * @return the AvFieldIndexModel business object.
	 * @see #setAvFieldIndexModel
	 */
	public AvFieldIndexModel getAvFieldIndexModel()
	{
		return avFieldIndexModel;
	}
	
	/**
	 * Sets the AvFieldIndexModel business object.
	 * @param avFieldIndexModel the new value for the AvFieldIndexModel business object.
	 * @see #getAvFieldIndexModel
	 */
	public void setAvFieldIndexModel(AvFieldIndexModel avFieldIndexModel)
	{
		this.avFieldIndexModel = avFieldIndexModel;
	}

	/**
	 * Returns the list of FieldIndex objects. 
	 * @return the list of FieldIndex objects. 
	 */
	public List getFieldIndex()
	{
		return fieldIndex;
	}

	/**
	 * Returns the CompanyKey presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompanyKey presentation only field.
	 * @see #setCompanyKey
	 */
	public String getCompanyKey()
	{
		return companyKey;
	}
		
	/**
	 * Sets the CompanyKey presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompanyKey presentation only field.
	 * @see #getCompanyKey
	 */
	public void setCompanyKey(String value)
	{
		companyKey = value;
	}

	/**
	 * Returns the Product presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Product presentation only field.
	 * @see #setProduct
	 */
	public String getProduct()
	{
		return product;
	}
		
	/**
	 * Sets the Product presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Product presentation only field.
	 * @see #getProduct
	 */
	public void setProduct(String value)
	{
		product = value;
	}

	/**
	 * Returns the TrxCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TrxCode presentation only field.
	 * @see #setTrxCode
	 */
	public String getTrxCode()
	{
		return trxCode;
	}
		
	/**
	 * Sets the TrxCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TrxCode presentation only field.
	 * @see #getTrxCode
	 */
	public void setTrxCode(String value)
	{
		trxCode = value;
	}

	/**
	 * Returns the SearchText presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchText presentation only field.
	 * @see #setSearchText
	 */
	public String getSearchText()
	{
		return searchText;
	}
		
	/**
	 * Sets the SearchText presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchText presentation only field.
	 * @see #getSearchText
	 */
	public void setSearchText(String value)
	{
		searchText = value;
	}

	/**
	 * Returns the SearchOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SearchOption presentation only field.
	 * @see #setSearchOption
	 */
	public String getSearchOption()
	{
		return searchOption;
	}
		
	/**
	 * Sets the SearchOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SearchOption presentation only field.
	 * @see #getSearchOption
	 */
	public void setSearchOption(String value)
	{
		searchOption = value;
	}

	/**
	 * Returns the ProjectId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProjectId presentation only field.
	 * @see #setProjectId
	 */
	public String getProjectId()
	{
		return projectId;
	}
		
	/**
	 * Sets the ProjectId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProjectId presentation only field.
	 * @see #getProjectId
	 */
	public void setProjectId(String value)
	{
		projectId = value;
	}



	/**
	 * Selected rows for fieldIndex table.
	 */
	private String fieldIndexSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the FieldIndex table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setFieldIndexSelectedRows
	 */
	public String getFieldIndexSelectedRows()
	{
		return fieldIndexSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void fieldIndexClearSelectedRows(ActionEvent e)	
	{
		fieldIndexSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the FieldIndex table. 
	 * @param value the new selected rows.
	 * @see #getFieldIndexSelectedRows
	 */
	public void setFieldIndexSelectedRows(String value)
	{
		fieldIndexSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table fieldIndex.
	 * @return the selected object from table fieldIndex.
	 */
	protected AvFieldIndexModel getFieldIndexSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getFieldIndexSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AvFieldIndexModel)fieldIndexTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable fieldIndexData;
    
    public HtmlDataTable getFieldIndexData()
    {
        return fieldIndexData;
    }
    
    public void setFieldIndexData(HtmlDataTable fieldIndexData)
    {
        this.fieldIndexData = fieldIndexData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void fieldIndexDataClearSelectedPage()
    {
    	if (fieldIndexData != null)
    		fieldIndexData.setFirst(0);
    }
    
    private transient HtmlDataScroller fieldIndexDataScroller;
    
    public HtmlDataScroller getFieldIndexDataScroller()
    {
        return fieldIndexDataScroller;
    }
    
    public void setFieldIndexDataScroller(HtmlDataScroller fieldIndexDataScroller)
    {
        this.fieldIndexDataScroller = fieldIndexDataScroller;
    }
    
    /**
     *	Set the FieldIndexDataScroller to the last page.
     */
    public void setFieldIndexDataScrollerToLastPage()
    {
		int rows = fieldIndexDataScroller.getRows();
		int pageCount = fieldIndexDataScroller.getPageCount();
		if (pageCount > 0)
			fieldIndexData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for fieldIndex table.
	 */
	protected SortHelper fieldIndexSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the FieldIndex table.
	 * @return the SortHelper object for the FieldIndex table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getFieldIndexSorter()
	{
		return fieldIndexSorter;
	}
	
	/**
	 * Data model for fieldIndex table.
	 */
	protected List fieldIndexTableModel = null;

    /**
	 * Returns the data model for the fieldIndex table.
	 * @return the data model for the fieldIndex table.
	 */
	public List getFieldIndexTableModel()
	{	
		List valuesBO = getFieldIndex();

		// Build a new list so sorting doesn't affect business object.
		fieldIndexTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			fieldIndexTableModel.add(valuesBO.get(i));
		}

		// Sort list
		fieldIndexSorter.sort(fieldIndexTableModel);

		return fieldIndexTableModel;
	}
	


    private transient HtmlDataTable allowableValuesData;
    
    public HtmlDataTable getAllowableValuesData()
    {
        return allowableValuesData;
    }
    
    public void setAllowableValuesData(HtmlDataTable allowableValuesData)
    {
        this.allowableValuesData = allowableValuesData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void allowableValuesDataClearSelectedPage()
    {
    	if (allowableValuesData != null)
    		allowableValuesData.setFirst(0);
    }
    
    private transient HtmlDataScroller allowableValuesDataScroller;
    
    public HtmlDataScroller getAllowableValuesDataScroller()
    {
        return allowableValuesDataScroller;
    }
    
    public void setAllowableValuesDataScroller(HtmlDataScroller allowableValuesDataScroller)
    {
        this.allowableValuesDataScroller = allowableValuesDataScroller;
    }
    
    /**
     *	Set the AllowableValuesDataScroller to the last page.
     */
    public void setAllowableValuesDataScrollerToLastPage()
    {
		int rows = allowableValuesDataScroller.getRows();
		int pageCount = allowableValuesDataScroller.getPageCount();
		if (pageCount > 0)
			allowableValuesData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for allowableValues table.
	 */
	protected SortHelper allowableValuesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AllowableValues table.
	 * @return the SortHelper object for the AllowableValues table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAllowableValuesSorter()
	{
		return allowableValuesSorter;
	}
	
	/**
	 * Data model for allowableValues table.
	 */
	protected List allowableValuesTableModel = null;

    /**
	 * Returns the data model for the allowableValues table.
	 * @return the data model for the allowableValues table.
	 */
	public List getAllowableValuesTableModel()
	{	
		List valuesBO = getAvFieldIndexModel().getAllowableValues();

		// Build a new list so sorting doesn't affect business object.
		allowableValuesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			allowableValuesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		allowableValuesSorter.sort(allowableValuesTableModel);

		return allowableValuesTableModel;
	}
	
	protected int addAllowableValuesCount = 0;

	public void setAddAllowableValuesCount(int i)
	{
		addAllowableValuesCount = i;
	}
	
	public int getAddAllowableValuesCount()
	{
		return addAllowableValuesCount;
	}

	public List getAddAllowableValuesOptions()
	{
		List options = new ArrayList();
		options.add(new SelectItem(new Integer(1), "1"));
		options.add(new SelectItem(new Integer(5), "5"));
		options.add(new SelectItem(new Integer(10), "10"));
// SHK
		options.add(new SelectItem(new Integer(25), "25"));
		options.add(new SelectItem(new Integer(50), "50"));
		options.add(new SelectItem(new Integer(100), "100"));
// SHK
		return options;
	}

	/**
	 * Add rows to the allowableValues data table.
	 * @return The JSF navigation ID to forward to.  Returns null to stay on the same page.
	 */
	public String addAllowableValues()
	{
		List list = getAvFieldIndexModel().getAllowableValues();
		for (int i = 0; i < addAllowableValuesCount; i++) {
			AvvalPresentationModel avvalPresentationModel = (AvvalPresentationModel)getBean("avvalPresentationModel");	
			list.add(avvalPresentationModel);
		}
		
		addAllowableValuesCount = 0;	

		// set the scroller to last page so the new row is visible
		setAllowableValuesDataScrollerToLastPage();
		
		// reload page
		return null;
	}
	

	
	/**
	 * Sorter for allowableRanges table.
	 */
	protected SortHelper allowableRangesSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AllowableRanges table.
	 * @return the SortHelper object for the AllowableRanges table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAllowableRangesSorter()
	{
		return allowableRangesSorter;
	}
	
	/**
	 * Data model for allowableRanges table.
	 */
	protected List allowableRangesTableModel = null;

    /**
	 * Returns the data model for the allowableRanges table.
	 * @return the data model for the allowableRanges table.
	 */
	public List getAllowableRangesTableModel()
	{	
		List valuesBO = getAvFieldIndexModel().getAllowableRanges();

		// Build a new list so sorting doesn't affect business object.
		allowableRangesTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			allowableRangesTableModel.add(valuesBO.get(i));
		}

		// Sort list
		allowableRangesSorter.sort(allowableRangesTableModel);

		return allowableRangesTableModel;
	}
	
	protected int addAllowableRangesCount = 0;

	public void setAddAllowableRangesCount(int i)
	{
		addAllowableRangesCount = i;
	}
	
	public int getAddAllowableRangesCount()
	{
		return addAllowableRangesCount;
	}

	public List getAddAllowableRangesOptions()
	{
		List options = new ArrayList();
		options.add(new SelectItem(new Integer(1), "1"));
		options.add(new SelectItem(new Integer(5), "5"));
		options.add(new SelectItem(new Integer(10), "10"));
// SHK
		options.add(new SelectItem(new Integer(25), "25"));
		options.add(new SelectItem(new Integer(50), "50"));
		options.add(new SelectItem(new Integer(100), "100"));
// SHK
		return options;
	}

	/**
	 * Add rows to the allowableRanges data table.
	 * @return The JSF navigation ID to forward to.  Returns null to stay on the same page.
	 */
	public String addAllowableRanges()
	{
		List list = getAvFieldIndexModel().getAllowableRanges();
		for (int i = 0; i < addAllowableRangesCount; i++) {
			AvrngModel avrngModel = (AvrngModel)getBean("avrngModel");	
			list.add(avrngModel);
		}
		
		addAllowableRangesCount = 0;	
		
		// reload page
		return null;
	}
	

	/**
	 * Build list of choices for companyKey.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyKeyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for product.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for trxCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTrxCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for searchOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSearchOptionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for avFieldIndexModelProjectId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAvFieldIndexModelProjectIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAvFieldIndexModel(), "projectId", getAvFieldIndexModel().getProjectId());
	}
	

	/**
	 * Build list of choices for avFieldIndexModelCompanyKey.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAvFieldIndexModelCompanyKeyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAvFieldIndexModel(), "companyKey", getAvFieldIndexModel().getCompanyKey());
	}
	

	/**
	 * Build list of choices for avFieldIndexModelProductKey.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAvFieldIndexModelProductKeyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAvFieldIndexModel(), "productKey", getAvFieldIndexModel().getProductKey());
	}
	

	/**
	 * Build list of choices for avFieldIndexModelTrxCodeKey.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAvFieldIndexModelTrxCodeKeyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAvFieldIndexModel(), "trxCodeKey", getAvFieldIndexModel().getTrxCodeKey());
	}
	

	/**
	 * Build list of choices for avFieldIndexModelFieldType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAvFieldIndexModelFieldTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAvFieldIndexModel(), "fieldType", getAvFieldIndexModel().getFieldType());
	}
	

	/**
	 * Build list of choices for avFieldIndexModelPageKey.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAvFieldIndexModelPageKeyOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAvFieldIndexModel(), "pageKey", getAvFieldIndexModel().getPageKey());
	}
	

	/**
	 * Build list of choices for avFieldIndexModelFieldStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAvFieldIndexModelFieldStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAvFieldIndexModel(), "fieldStatus", getAvFieldIndexModel().getFieldStatus());
	}
	

	/**
	 * Build list of choices for avFieldIndexModelAllowableValuesAllvalStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAvFieldIndexModelAllowableValuesAllvalStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AvvalPresentationModel.class, "allvalStatus");
	}
	

	/**
	 * Build list of choices for avFieldIndexModelAllowableRangesAllrngStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAvFieldIndexModelAllowableRangesAllrngStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), AvrngModel.class, "allrngStatus");
	}
	

	/**
	 * Build list of choices for projectId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProjectIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

    

    /**
	 * Returns the functional identifier used for security for this event.
	 * @return the functional identifier used for security for this event.
	 */
	@Override
	public String getFunctionalIdentifier()
	{
		return functionalIdentifier;
	}

    /**
	 * Returns the business event type for this event.
	 * @return the business event type for this event.
	 */
	@Override
	public String getBusinessEventType()
	{
		return businessEventType;
	}
	
}