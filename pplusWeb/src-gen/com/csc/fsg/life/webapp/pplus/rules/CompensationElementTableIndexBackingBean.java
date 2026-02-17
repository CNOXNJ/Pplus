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
import com.csc.fsg.life.pplus.arch.bo.CgrpModel;
import com.csc.fsg.life.pplus.arch.bo.Cgrps1Model;



// business services
import com.csc.fsg.life.pplus.arch.service.CompensationElementTableIndexService;

/**
 * Basic backing bean for the CompensationElementTableIndex event.
 */
public class CompensationElementTableIndexBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** List supporting table for object CgrpModel. */
	protected List cgrpModel = new ArrayList();

	/** List supporting table for object Cgrps1Model. */
	protected List cgrps1Model = new ArrayList();

	/** Non-Business Object field for property page. */
	protected String page;

	/** Non-Business Object field for property ProcessMessage. */
	protected String ProcessMessage;

	/** Non-Business Object field for property CompanyCode. */
	protected String CompanyCode;

	/** Non-Business Object field for property CompElement. */
	protected String CompElement;

	/** Non-Business Object field for property detailMode. */
	protected String detailMode;

	/** Non-Business Object field for property tableModelEmpty. */
	protected String tableModelEmpty;

	/** Non-Business Object field for property compCode. */
	protected String compCode;

	/** Non-Business Object field for property compElement2. */
	protected String compElement2;

	/** Non-Business Object field for property compEleShrtDesc. */
	protected String compEleShrtDesc;

	/** Non-Business Object field for property compElementDesc. */
	protected String compElementDesc;

	/** Non-Business Object field for property detailGroupInd. */
	protected String detailGroupInd;

	/** Non-Business Object field for property distributableInd. */
	protected boolean distributableInd;

	/** Non-Business Object field for property nonDistAcctId. */
	protected String nonDistAcctId;

	/** Non-Business Object field for property lastChgOperator. */
	protected String lastChgOperator;

	/** Non-Business Object field for property lastChangeDte. */
	protected Date lastChangeDte;

	/** Non-Business Object field for property mainDetailMode. */
	protected String mainDetailMode;

	/** Non-Business Object field for property compElement1. */
	protected String compElement1;

	/** Non-Business Object field for property compEleShrtDesc1. */
	protected String compEleShrtDesc1;

	/** Non-Business Object field for property distGroup. */
	protected String distGroup;

	/** Non-Business Object field for property groupPriority. */
	protected Long groupPriority;

	/** Non-Business Object field for property lastChgOperator1. */
	protected String lastChgOperator1;

	/** Non-Business Object field for property lastChangeDte1. */
	protected Date lastChangeDte1;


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
		

		
		// Presentation only default values
		compElement2 = SelectHelper.getDefaultValue(getUserContext(), "CompensationElement");
		detailGroupInd = SelectHelper.getDefaultValue(getUserContext(), "DetailGroupInd");
		setInitialized(true);	
	}

	/**
	 * Gets the CompensationElementTableIndexService business service.
	 * @return The service.
	 */
	public CompensationElementTableIndexService getCompensationElementTableIndexService()
	{
		return (CompensationElementTableIndexService)getService("compensationElementTableIndexService");
	}

	/**
	 * Returns the list of CgrpModel objects. 
	 * @return the list of CgrpModel objects. 
	 */
	public List getCgrpModel()
	{
		return cgrpModel;
	}

	/**
	 * Returns the list of Cgrps1Model objects. 
	 * @return the list of Cgrps1Model objects. 
	 */
	public List getCgrps1Model()
	{
		return cgrps1Model;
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
	 * Returns the ProcessMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessMessage presentation only field.
	 * @see #setProcessMessage
	 */
	public String getProcessMessage()
	{
		return ProcessMessage;
	}
		
	/**
	 * Sets the ProcessMessage presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessMessage presentation only field.
	 * @see #getProcessMessage
	 */
	public void setProcessMessage(String value)
	{
		ProcessMessage = value;
	}

	/**
	 * Returns the CompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompanyCode presentation only field.
	 * @see #setCompanyCode
	 */
	public String getCompanyCode()
	{
		return CompanyCode;
	}
		
	/**
	 * Sets the CompanyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompanyCode presentation only field.
	 * @see #getCompanyCode
	 */
	public void setCompanyCode(String value)
	{
		CompanyCode = value;
	}

	/**
	 * Returns the CompElement presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompElement presentation only field.
	 * @see #setCompElement
	 */
	public String getCompElement()
	{
		return CompElement;
	}
		
	/**
	 * Sets the CompElement presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompElement presentation only field.
	 * @see #getCompElement
	 */
	public void setCompElement(String value)
	{
		CompElement = value;
	}

	/**
	 * Returns the DetailMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DetailMode presentation only field.
	 * @see #setDetailMode
	 */
	public String getDetailMode()
	{
		return detailMode;
	}
		
	/**
	 * Sets the DetailMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DetailMode presentation only field.
	 * @see #getDetailMode
	 */
	public void setDetailMode(String value)
	{
		detailMode = value;
	}

	/**
	 * Returns the TableModelEmpty presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TableModelEmpty presentation only field.
	 * @see #setTableModelEmpty
	 */
	public String getTableModelEmpty()
	{
		return tableModelEmpty;
	}
		
	/**
	 * Sets the TableModelEmpty presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TableModelEmpty presentation only field.
	 * @see #getTableModelEmpty
	 */
	public void setTableModelEmpty(String value)
	{
		tableModelEmpty = value;
	}

	/**
	 * Returns the CompCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompCode presentation only field.
	 * @see #setCompCode
	 */
	public String getCompCode()
	{
		return compCode;
	}
		
	/**
	 * Sets the CompCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompCode presentation only field.
	 * @see #getCompCode
	 */
	public void setCompCode(String value)
	{
		compCode = value;
	}

	/**
	 * Returns the CompElement2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompElement2 presentation only field.
	 * @see #setCompElement2
	 */
	public String getCompElement2()
	{
		return compElement2;
	}
		
	/**
	 * Sets the CompElement2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompElement2 presentation only field.
	 * @see #getCompElement2
	 */
	public void setCompElement2(String value)
	{
		compElement2 = value;
	}

	/**
	 * Returns the CompEleShrtDesc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompEleShrtDesc presentation only field.
	 * @see #setCompEleShrtDesc
	 */
	public String getCompEleShrtDesc()
	{
		return compEleShrtDesc;
	}
		
	/**
	 * Sets the CompEleShrtDesc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompEleShrtDesc presentation only field.
	 * @see #getCompEleShrtDesc
	 */
	public void setCompEleShrtDesc(String value)
	{
		compEleShrtDesc = value;
	}

	/**
	 * Returns the CompElementDesc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompElementDesc presentation only field.
	 * @see #setCompElementDesc
	 */
	public String getCompElementDesc()
	{
		return compElementDesc;
	}
		
	/**
	 * Sets the CompElementDesc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompElementDesc presentation only field.
	 * @see #getCompElementDesc
	 */
	public void setCompElementDesc(String value)
	{
		compElementDesc = value;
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
	 * Returns the DistributableInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DistributableInd presentation only field.
	 * @see #setDistributableInd
	 */
	public boolean getDistributableInd()
	{
		return distributableInd;
	}
		
	/**
	 * Sets the DistributableInd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DistributableInd presentation only field.
	 * @see #getDistributableInd
	 */
	public void setDistributableInd(boolean value)
	{
		distributableInd = value;
	}

	/**
	 * Returns the NonDistAcctId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NonDistAcctId presentation only field.
	 * @see #setNonDistAcctId
	 */
	public String getNonDistAcctId()
	{
		return nonDistAcctId;
	}
		
	/**
	 * Sets the NonDistAcctId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NonDistAcctId presentation only field.
	 * @see #getNonDistAcctId
	 */
	public void setNonDistAcctId(String value)
	{
		nonDistAcctId = value;
	}

	/**
	 * Returns the LastChgOperator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChgOperator presentation only field.
	 * @see #setLastChgOperator
	 */
	public String getLastChgOperator()
	{
		return lastChgOperator;
	}
		
	/**
	 * Sets the LastChgOperator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChgOperator presentation only field.
	 * @see #getLastChgOperator
	 */
	public void setLastChgOperator(String value)
	{
		lastChgOperator = value;
	}

	/**
	 * Returns the LastChangeDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChangeDte presentation only field.
	 * @see #setLastChangeDte
	 */
	public Date getLastChangeDte()
	{
		return lastChangeDte;
	}
		
	/**
	 * Sets the LastChangeDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChangeDte presentation only field.
	 * @see #getLastChangeDte
	 */
	public void setLastChangeDte(Date value)
	{
		lastChangeDte = value;
	}

	/**
	 * Returns the MainDetailMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the MainDetailMode presentation only field.
	 * @see #setMainDetailMode
	 */
	public String getMainDetailMode()
	{
		return mainDetailMode;
	}
		
	/**
	 * Sets the MainDetailMode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the MainDetailMode presentation only field.
	 * @see #getMainDetailMode
	 */
	public void setMainDetailMode(String value)
	{
		mainDetailMode = value;
	}

	/**
	 * Returns the CompElement1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompElement1 presentation only field.
	 * @see #setCompElement1
	 */
	public String getCompElement1()
	{
		return compElement1;
	}
		
	/**
	 * Sets the CompElement1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompElement1 presentation only field.
	 * @see #getCompElement1
	 */
	public void setCompElement1(String value)
	{
		compElement1 = value;
	}

	/**
	 * Returns the CompEleShrtDesc1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompEleShrtDesc1 presentation only field.
	 * @see #setCompEleShrtDesc1
	 */
	public String getCompEleShrtDesc1()
	{
		return compEleShrtDesc1;
	}
		
	/**
	 * Sets the CompEleShrtDesc1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompEleShrtDesc1 presentation only field.
	 * @see #getCompEleShrtDesc1
	 */
	public void setCompEleShrtDesc1(String value)
	{
		compEleShrtDesc1 = value;
	}

	/**
	 * Returns the DistGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DistGroup presentation only field.
	 * @see #setDistGroup
	 */
	public String getDistGroup()
	{
		return distGroup;
	}
		
	/**
	 * Sets the DistGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DistGroup presentation only field.
	 * @see #getDistGroup
	 */
	public void setDistGroup(String value)
	{
		distGroup = value;
	}

	/**
	 * Returns the GroupPriority presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GroupPriority presentation only field.
	 * @see #setGroupPriority
	 */
	public Long getGroupPriority()
	{
		return groupPriority;
	}
		
	/**
	 * Sets the GroupPriority presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GroupPriority presentation only field.
	 * @see #getGroupPriority
	 */
	public void setGroupPriority(Long value)
	{
		groupPriority = value;
	}

	/**
	 * Returns the LastChgOperator1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChgOperator1 presentation only field.
	 * @see #setLastChgOperator1
	 */
	public String getLastChgOperator1()
	{
		return lastChgOperator1;
	}
		
	/**
	 * Sets the LastChgOperator1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChgOperator1 presentation only field.
	 * @see #getLastChgOperator1
	 */
	public void setLastChgOperator1(String value)
	{
		lastChgOperator1 = value;
	}

	/**
	 * Returns the LastChangeDte1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChangeDte1 presentation only field.
	 * @see #setLastChangeDte1
	 */
	public Date getLastChangeDte1()
	{
		return lastChangeDte1;
	}
		
	/**
	 * Sets the LastChangeDte1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChangeDte1 presentation only field.
	 * @see #getLastChangeDte1
	 */
	public void setLastChangeDte1(Date value)
	{
		lastChangeDte1 = value;
	}



	/**
	 * Selected rows for cgrpModel table.
	 */
	private String cgrpModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the CgrpModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setCgrpModelSelectedRows
	 */
	public String getCgrpModelSelectedRows()
	{
		return cgrpModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void cgrpModelClearSelectedRows(ActionEvent e)	
	{
		cgrpModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the CgrpModel table. 
	 * @param value the new selected rows.
	 * @see #getCgrpModelSelectedRows
	 */
	public void setCgrpModelSelectedRows(String value)
	{
		cgrpModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table cgrpModel.
	 * @return the selected object from table cgrpModel.
	 */
	protected CgrpModel getCgrpModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getCgrpModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (CgrpModel)cgrpModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable cgrpModelData;
    
    public HtmlDataTable getCgrpModelData()
    {
        return cgrpModelData;
    }
    
    public void setCgrpModelData(HtmlDataTable cgrpModelData)
    {
        this.cgrpModelData = cgrpModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void cgrpModelDataClearSelectedPage()
    {
    	if (cgrpModelData != null)
    	cgrpModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller cgrpModelDataScroller;
    
    public HtmlDataScroller getCgrpModelDataScroller()
    {
        return cgrpModelDataScroller;
    }
    
    public void setCgrpModelDataScroller(HtmlDataScroller cgrpModelDataScroller)
    {
        this.cgrpModelDataScroller = cgrpModelDataScroller;
    }
    
    /**
     *	Set the CgrpModelDataScroller to the last page.
     */
    public void setCgrpModelDataScrollerToLastPage()
    {
		int rows = cgrpModelDataScroller.getRows();
		int pageCount = cgrpModelDataScroller.getPageCount();
		cgrpModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for cgrpModel table.
	 */
	protected SortHelper cgrpModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the CgrpModel table.
	 * @return the SortHelper object for the CgrpModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCgrpModelSorter()
	{
		return cgrpModelSorter;
	}
	
	/**
	 * Data model for cgrpModel table.
	 */
	protected List cgrpModelTableModel = null;

    /**
	 * Returns the data model for the cgrpModel table.
	 * @return the data model for the cgrpModel table.
	 */
	public List getCgrpModelTableModel()
	{	
		List valuesBO = getCgrpModel();

		// Build a new list so sorting doesn't affect business object.
		cgrpModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			cgrpModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		cgrpModelSorter.sort(cgrpModelTableModel);

		return cgrpModelTableModel;
	}
	


	/**
	 * Selected rows for cgrps1Model table.
	 */
	private String cgrps1ModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the Cgrps1Model table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setCgrps1ModelSelectedRows
	 */
	public String getCgrps1ModelSelectedRows()
	{
		return cgrps1ModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void cgrps1ModelClearSelectedRows(ActionEvent e)	
	{
		cgrps1ModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the Cgrps1Model table. 
	 * @param value the new selected rows.
	 * @see #getCgrps1ModelSelectedRows
	 */
	public void setCgrps1ModelSelectedRows(String value)
	{
		cgrps1ModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table cgrps1Model.
	 * @return the selected object from table cgrps1Model.
	 */
	protected Cgrps1Model getCgrps1ModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getCgrps1ModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (Cgrps1Model)cgrps1ModelTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for cgrps1Model table.
	 */
	protected SortHelper cgrps1ModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Cgrps1Model table.
	 * @return the SortHelper object for the Cgrps1Model table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCgrps1ModelSorter()
	{
		return cgrps1ModelSorter;
	}
	
	/**
	 * Data model for cgrps1Model table.
	 */
	protected List cgrps1ModelTableModel = null;

    /**
	 * Returns the data model for the cgrps1Model table.
	 * @return the data model for the cgrps1Model table.
	 */
	public List getCgrps1ModelTableModel()
	{	
		List valuesBO = getCgrps1Model();

		// Build a new list so sorting doesn't affect business object.
		cgrps1ModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			cgrps1ModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		cgrps1ModelSorter.sort(cgrps1ModelTableModel);

		return cgrps1ModelTableModel;
	}
	

	/**
	 * Build list of choices for compElement2.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompElement2Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CompensationElement");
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
	 * Build list of choices for nonDistAcctId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getNonDistAcctIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for distGroup.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDistGroupOptions()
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