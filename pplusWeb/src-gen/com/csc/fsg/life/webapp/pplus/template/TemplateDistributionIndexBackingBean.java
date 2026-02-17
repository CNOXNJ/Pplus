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
import com.csc.fsg.life.pplus.arch.bo.DistModel;
import com.csc.fsg.life.pplus.arch.bo.Dists1Model;




/**
 * Basic backing bean for the TemplateDistributionIndex event.
 */
public class TemplateDistributionIndexBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** List supporting table for object Dists1Model. */
	protected List dists1Model = new ArrayList();

	/** Non-Business Object field for property detailMode. */
	protected String detailMode;

	/** Non-Business Object field for property page. */
	protected String page;

	/** Non-Business Object field for property compElemntOrGrp. */
	protected String compElemntOrGrp;

	/** Non-Business Object field for property productOrGroup. */
	protected String productOrGroup;

	/** Non-Business Object field for property percentSplit. */
	protected Double percentSplit;

	/** Non-Business Object field for property compStartDte. */
	protected Date compStartDte;

	/** Non-Business Object field for property compEndDte. */
	protected Date compEndDte;

	/** Non-Business Object field for property credtPyeeAgtId. */
	protected String credtPyeeAgtId;

	/** Non-Business Object field for property credtAgtAcctId. */
	protected String credtAgtAcctId;

	/** Non-Business Object field for property lastChgOperator. */
	protected String lastChgOperator;

	/** Non-Business Object field for property lastChangeDte. */
	protected Date lastChangeDte;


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
		compElemntOrGrp = SelectHelper.getDefaultValue(getUserContext(), "CompensationElement");
		setInitialized(true);	
	}


	/**
	 * Returns the list of Dists1Model objects. 
	 * @return the list of Dists1Model objects. 
	 */
	public List getDists1Model()
	{
		return dists1Model;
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
	 * Returns the CompElemntOrGrp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompElemntOrGrp presentation only field.
	 * @see #setCompElemntOrGrp
	 */
	public String getCompElemntOrGrp()
	{
		return compElemntOrGrp;
	}
		
	/**
	 * Sets the CompElemntOrGrp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompElemntOrGrp presentation only field.
	 * @see #getCompElemntOrGrp
	 */
	public void setCompElemntOrGrp(String value)
	{
		compElemntOrGrp = value;
	}

	/**
	 * Returns the ProductOrGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProductOrGroup presentation only field.
	 * @see #setProductOrGroup
	 */
	public String getProductOrGroup()
	{
		return productOrGroup;
	}
		
	/**
	 * Sets the ProductOrGroup presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProductOrGroup presentation only field.
	 * @see #getProductOrGroup
	 */
	public void setProductOrGroup(String value)
	{
		productOrGroup = value;
	}

	/**
	 * Returns the PercentSplit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PercentSplit presentation only field.
	 * @see #setPercentSplit
	 */
	public Double getPercentSplit()
	{
		return percentSplit;
	}
		
	/**
	 * Sets the PercentSplit presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PercentSplit presentation only field.
	 * @see #getPercentSplit
	 */
	public void setPercentSplit(Double value)
	{
		percentSplit = value;
	}

	/**
	 * Returns the CompStartDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompStartDte presentation only field.
	 * @see #setCompStartDte
	 */
	public Date getCompStartDte()
	{
		return compStartDte;
	}
		
	/**
	 * Sets the CompStartDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompStartDte presentation only field.
	 * @see #getCompStartDte
	 */
	public void setCompStartDte(Date value)
	{
		compStartDte = value;
	}

	/**
	 * Returns the CompEndDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CompEndDte presentation only field.
	 * @see #setCompEndDte
	 */
	public Date getCompEndDte()
	{
		return compEndDte;
	}
		
	/**
	 * Sets the CompEndDte presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CompEndDte presentation only field.
	 * @see #getCompEndDte
	 */
	public void setCompEndDte(Date value)
	{
		compEndDte = value;
	}

	/**
	 * Returns the CredtPyeeAgtId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CredtPyeeAgtId presentation only field.
	 * @see #setCredtPyeeAgtId
	 */
	public String getCredtPyeeAgtId()
	{
		return credtPyeeAgtId;
	}
		
	/**
	 * Sets the CredtPyeeAgtId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CredtPyeeAgtId presentation only field.
	 * @see #getCredtPyeeAgtId
	 */
	public void setCredtPyeeAgtId(String value)
	{
		credtPyeeAgtId = value;
	}

	/**
	 * Returns the CredtAgtAcctId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CredtAgtAcctId presentation only field.
	 * @see #setCredtAgtAcctId
	 */
	public String getCredtAgtAcctId()
	{
		return credtAgtAcctId;
	}
		
	/**
	 * Sets the CredtAgtAcctId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CredtAgtAcctId presentation only field.
	 * @see #getCredtAgtAcctId
	 */
	public void setCredtAgtAcctId(String value)
	{
		credtAgtAcctId = value;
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
	 * Selected rows for dists1Model table.
	 */
	private String dists1ModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the Dists1Model table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setDists1ModelSelectedRows
	 */
	public String getDists1ModelSelectedRows()
	{
		return dists1ModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void dists1ModelClearSelectedRows(ActionEvent e)	
	{
		dists1ModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the Dists1Model table. 
	 * @param value the new selected rows.
	 * @see #getDists1ModelSelectedRows
	 */
	public void setDists1ModelSelectedRows(String value)
	{
		dists1ModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table dists1Model.
	 * @return the selected object from table dists1Model.
	 */
	protected Dists1Model getDists1ModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getDists1ModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (Dists1Model)dists1ModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable dists1ModelData;
    
    public HtmlDataTable getDists1ModelData()
    {
        return dists1ModelData;
    }
    
    public void setDists1ModelData(HtmlDataTable dists1ModelData)
    {
        this.dists1ModelData = dists1ModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void dists1ModelDataClearSelectedPage()
    {
    	if (dists1ModelData != null)
    	dists1ModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller dists1ModelDataScroller;
    
    public HtmlDataScroller getDists1ModelDataScroller()
    {
        return dists1ModelDataScroller;
    }
    
    public void setDists1ModelDataScroller(HtmlDataScroller dists1ModelDataScroller)
    {
        this.dists1ModelDataScroller = dists1ModelDataScroller;
    }
    
    /**
     *	Set the Dists1ModelDataScroller to the last page.
     */
    public void setDists1ModelDataScrollerToLastPage()
    {
		int rows = dists1ModelDataScroller.getRows();
		int pageCount = dists1ModelDataScroller.getPageCount();
		dists1ModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for dists1Model table.
	 */
	protected SortHelper dists1ModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the Dists1Model table.
	 * @return the SortHelper object for the Dists1Model table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getDists1ModelSorter()
	{
		return dists1ModelSorter;
	}
	
	/**
	 * Data model for dists1Model table.
	 */
	protected List dists1ModelTableModel = null;

    /**
	 * Returns the data model for the dists1Model table.
	 * @return the data model for the dists1Model table.
	 */
	public List getDists1ModelTableModel()
	{	
		List valuesBO = getDists1Model();

		// Build a new list so sorting doesn't affect business object.
		dists1ModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			dists1ModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		dists1ModelSorter.sort(dists1ModelTableModel);

		return dists1ModelTableModel;
	}
	

	/**
	 * Build list of choices for compElemntOrGrp.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompElemntOrGrpOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "CompensationElement");
	}
	

	/**
	 * Build list of choices for productOrGroup.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProductOrGroupOptions()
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