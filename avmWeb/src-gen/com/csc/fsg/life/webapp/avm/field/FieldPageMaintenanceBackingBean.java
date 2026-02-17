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
 * Basic backing bean for the FieldPageMaintenance event.
 */
public class FieldPageMaintenanceBackingBean 
    extends AvmBaseBackingBean 
    implements LifeInitBean 
{
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** AvFieldIndexModel Business Object. */
	protected AvFieldIndexModel avFieldIndexModel;
	
	/** List supporting table for object AvmFieldPageList. */
	protected List avmFieldPageList = new ArrayList();

	/** List supporting table for object AttachFieldPageList. */
	protected List attachFieldPageList = new ArrayList();

	/** Presentation only field for property attachFieldName. */
	protected String attachFieldName;
	
	/** Presentation only field for property attachFieldDesc. */
	protected String attachFieldDesc;
	
	/** Presentation only field for property attachSearchText. */
	protected String attachSearchText;
	
	/** Presentation only field for property attachSearchOption. */
	protected String attachSearchOption;
	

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
	 * Returns the list of AvmFieldPageList objects. 
	 * @return the list of AvmFieldPageList objects. 
	 */
	public List getAvmFieldPageList()
	{
		return avmFieldPageList;
	}

	/**
	 * Returns the list of AttachFieldPageList objects. 
	 * @return the list of AttachFieldPageList objects. 
	 */
	public List getAttachFieldPageList()
	{
		return attachFieldPageList;
	}

	/**
	 * Returns the AttachFieldName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AttachFieldName presentation only field.
	 * @see #setAttachFieldName
	 */
	public String getAttachFieldName()
	{
		return attachFieldName;
	}
		
	/**
	 * Sets the AttachFieldName presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AttachFieldName presentation only field.
	 * @see #getAttachFieldName
	 */
	public void setAttachFieldName(String value)
	{
		attachFieldName = value;
	}

	/**
	 * Returns the AttachFieldDesc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AttachFieldDesc presentation only field.
	 * @see #setAttachFieldDesc
	 */
	public String getAttachFieldDesc()
	{
		return attachFieldDesc;
	}
		
	/**
	 * Sets the AttachFieldDesc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AttachFieldDesc presentation only field.
	 * @see #getAttachFieldDesc
	 */
	public void setAttachFieldDesc(String value)
	{
		attachFieldDesc = value;
	}

	/**
	 * Returns the AttachSearchText presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AttachSearchText presentation only field.
	 * @see #setAttachSearchText
	 */
	public String getAttachSearchText()
	{
		return attachSearchText;
	}
		
	/**
	 * Sets the AttachSearchText presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AttachSearchText presentation only field.
	 * @see #getAttachSearchText
	 */
	public void setAttachSearchText(String value)
	{
		attachSearchText = value;
	}

	/**
	 * Returns the AttachSearchOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AttachSearchOption presentation only field.
	 * @see #setAttachSearchOption
	 */
	public String getAttachSearchOption()
	{
		return attachSearchOption;
	}
		
	/**
	 * Sets the AttachSearchOption presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AttachSearchOption presentation only field.
	 * @see #getAttachSearchOption
	 */
	public void setAttachSearchOption(String value)
	{
		attachSearchOption = value;
	}



    private transient HtmlDataTable avmFieldPageListData;
    
    public HtmlDataTable getAvmFieldPageListData()
    {
        return avmFieldPageListData;
    }
    
    public void setAvmFieldPageListData(HtmlDataTable avmFieldPageListData)
    {
        this.avmFieldPageListData = avmFieldPageListData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void avmFieldPageListDataClearSelectedPage()
    {
    	if (avmFieldPageListData != null)
    		avmFieldPageListData.setFirst(0);
    }
    
    private transient HtmlDataScroller avmFieldPageListDataScroller;
    
    public HtmlDataScroller getAvmFieldPageListDataScroller()
    {
        return avmFieldPageListDataScroller;
    }
    
    public void setAvmFieldPageListDataScroller(HtmlDataScroller avmFieldPageListDataScroller)
    {
        this.avmFieldPageListDataScroller = avmFieldPageListDataScroller;
    }
    
    /**
     *	Set the AvmFieldPageListDataScroller to the last page.
     */
    public void setAvmFieldPageListDataScrollerToLastPage()
    {
		int rows = avmFieldPageListDataScroller.getRows();
		int pageCount = avmFieldPageListDataScroller.getPageCount();
		if (pageCount > 0)
			avmFieldPageListData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for avmFieldPageList table.
	 */
	protected SortHelper avmFieldPageListSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AvmFieldPageList table.
	 * @return the SortHelper object for the AvmFieldPageList table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAvmFieldPageListSorter()
	{
		return avmFieldPageListSorter;
	}
	
	/**
	 * Data model for avmFieldPageList table.
	 */
	protected List avmFieldPageListTableModel = null;

    /**
	 * Returns the data model for the avmFieldPageList table.
	 * @return the data model for the avmFieldPageList table.
	 */
	public List getAvmFieldPageListTableModel()
	{	
		List valuesBO = getAvmFieldPageList();

		// Build a new list so sorting doesn't affect business object.
		avmFieldPageListTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			avmFieldPageListTableModel.add(valuesBO.get(i));
		}

		// Sort list
		avmFieldPageListSorter.sort(avmFieldPageListTableModel);

		return avmFieldPageListTableModel;
	}
	


	/**
	 * Selected rows for attachFieldPageList table.
	 */
	private String attachFieldPageListSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AttachFieldPageList table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAttachFieldPageListSelectedRows
	 */
	public String getAttachFieldPageListSelectedRows()
	{
		return attachFieldPageListSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void attachFieldPageListClearSelectedRows(ActionEvent e)	
	{
		attachFieldPageListSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AttachFieldPageList table. 
	 * @param value the new selected rows.
	 * @see #getAttachFieldPageListSelectedRows
	 */
	public void setAttachFieldPageListSelectedRows(String value)
	{
		attachFieldPageListSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table attachFieldPageList.
	 * @return the selected object from table attachFieldPageList.
	 */
	protected AvpageModel getAttachFieldPageListSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAttachFieldPageListSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AvpageModel)attachFieldPageListTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable attachFieldPageListData;
    
    public HtmlDataTable getAttachFieldPageListData()
    {
        return attachFieldPageListData;
    }
    
    public void setAttachFieldPageListData(HtmlDataTable attachFieldPageListData)
    {
        this.attachFieldPageListData = attachFieldPageListData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void attachFieldPageListDataClearSelectedPage()
    {
    	if (attachFieldPageListData != null)
    		attachFieldPageListData.setFirst(0);
    }
    
    private transient HtmlDataScroller attachFieldPageListDataScroller;
    
    public HtmlDataScroller getAttachFieldPageListDataScroller()
    {
        return attachFieldPageListDataScroller;
    }
    
    public void setAttachFieldPageListDataScroller(HtmlDataScroller attachFieldPageListDataScroller)
    {
        this.attachFieldPageListDataScroller = attachFieldPageListDataScroller;
    }
    
    /**
     *	Set the AttachFieldPageListDataScroller to the last page.
     */
    public void setAttachFieldPageListDataScrollerToLastPage()
    {
		int rows = attachFieldPageListDataScroller.getRows();
		int pageCount = attachFieldPageListDataScroller.getPageCount();
		if (pageCount > 0)
			attachFieldPageListData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for attachFieldPageList table.
	 */
	protected SortHelper attachFieldPageListSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AttachFieldPageList table.
	 * @return the SortHelper object for the AttachFieldPageList table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAttachFieldPageListSorter()
	{
		return attachFieldPageListSorter;
	}
	
	/**
	 * Data model for attachFieldPageList table.
	 */
	protected List attachFieldPageListTableModel = null;

    /**
	 * Returns the data model for the attachFieldPageList table.
	 * @return the data model for the attachFieldPageList table.
	 */
	public List getAttachFieldPageListTableModel()
	{	
		List valuesBO = getAttachFieldPageList();

		// Build a new list so sorting doesn't affect business object.
		attachFieldPageListTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			attachFieldPageListTableModel.add(valuesBO.get(i));
		}

		// Sort list
		attachFieldPageListSorter.sort(attachFieldPageListTableModel);

		return attachFieldPageListTableModel;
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
	 * Build list of choices for attachSearchOption.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAttachSearchOptionOptions()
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