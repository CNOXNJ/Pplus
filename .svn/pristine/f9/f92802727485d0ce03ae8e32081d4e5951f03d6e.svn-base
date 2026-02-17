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
import com.csc.fsg.life.pplus.arch.bo.CompfaModel;




/**
 * Basic backing bean for the CompanyFinancialAccountIndex event.
 */
public class CompanyFinancialAccountIndexBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "rules.company.companyfinancialaccount";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** List supporting table for object CompfaModel. */
	protected List compfaModel = new ArrayList();

	/** Non-Business Object field for property page. */
	protected String page;

	/** Non-Business Object field for property detailMode. */
	protected String detailMode;

	/** Non-Business Object field for property agtAcctId. */
	protected String agtAcctId;

	/** Non-Business Object field for property acctDescrip. */
	protected String acctDescrip;

	/** Non-Business Object field for property acctAbrevDescrip. */
	protected String acctAbrevDescrip;

	/** Non-Business Object field for property statusCd. */
	protected String statusCd;

	/** Non-Business Object field for property acctTypeCode. */
	protected String acctTypeCode;

	/** Non-Business Object field for property processFreqCode. */
	protected String processFreqCode;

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
		statusCd = SelectHelper.getDefaultValue(getUserContext(), "StatusCd");
		acctTypeCode = SelectHelper.getDefaultValue(getUserContext(), "AcctTypeCode");
		processFreqCode = SelectHelper.getDefaultValue(getUserContext(), "FrequencyValue");
		setInitialized(true);	
	}


	/**
	 * Returns the list of CompfaModel objects. 
	 * @return the list of CompfaModel objects. 
	 */
	public List getCompfaModel()
	{
		return compfaModel;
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
	 * Returns the AgtAcctId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgtAcctId presentation only field.
	 * @see #setAgtAcctId
	 */
	public String getAgtAcctId()
	{
		return agtAcctId;
	}
		
	/**
	 * Sets the AgtAcctId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgtAcctId presentation only field.
	 * @see #getAgtAcctId
	 */
	public void setAgtAcctId(String value)
	{
		agtAcctId = value;
	}

	/**
	 * Returns the AcctDescrip presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AcctDescrip presentation only field.
	 * @see #setAcctDescrip
	 */
	public String getAcctDescrip()
	{
		return acctDescrip;
	}
		
	/**
	 * Sets the AcctDescrip presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AcctDescrip presentation only field.
	 * @see #getAcctDescrip
	 */
	public void setAcctDescrip(String value)
	{
		acctDescrip = value;
	}

	/**
	 * Returns the AcctAbrevDescrip presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AcctAbrevDescrip presentation only field.
	 * @see #setAcctAbrevDescrip
	 */
	public String getAcctAbrevDescrip()
	{
		return acctAbrevDescrip;
	}
		
	/**
	 * Sets the AcctAbrevDescrip presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AcctAbrevDescrip presentation only field.
	 * @see #getAcctAbrevDescrip
	 */
	public void setAcctAbrevDescrip(String value)
	{
		acctAbrevDescrip = value;
	}

	/**
	 * Returns the StatusCd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatusCd presentation only field.
	 * @see #setStatusCd
	 */
	public String getStatusCd()
	{
		return statusCd;
	}
		
	/**
	 * Sets the StatusCd presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatusCd presentation only field.
	 * @see #getStatusCd
	 */
	public void setStatusCd(String value)
	{
		statusCd = value;
	}

	/**
	 * Returns the AcctTypeCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AcctTypeCode presentation only field.
	 * @see #setAcctTypeCode
	 */
	public String getAcctTypeCode()
	{
		return acctTypeCode;
	}
		
	/**
	 * Sets the AcctTypeCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AcctTypeCode presentation only field.
	 * @see #getAcctTypeCode
	 */
	public void setAcctTypeCode(String value)
	{
		acctTypeCode = value;
	}

	/**
	 * Returns the ProcessFreqCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessFreqCode presentation only field.
	 * @see #setProcessFreqCode
	 */
	public String getProcessFreqCode()
	{
		return processFreqCode;
	}
		
	/**
	 * Sets the ProcessFreqCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessFreqCode presentation only field.
	 * @see #getProcessFreqCode
	 */
	public void setProcessFreqCode(String value)
	{
		processFreqCode = value;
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
	 * Selected rows for compfaModel table.
	 */
	private String compfaModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the CompfaModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setCompfaModelSelectedRows
	 */
	public String getCompfaModelSelectedRows()
	{
		return compfaModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void compfaModelClearSelectedRows(ActionEvent e)	
	{
		compfaModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the CompfaModel table. 
	 * @param value the new selected rows.
	 * @see #getCompfaModelSelectedRows
	 */
	public void setCompfaModelSelectedRows(String value)
	{
		compfaModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table compfaModel.
	 * @return the selected object from table compfaModel.
	 */
	protected CompfaModel getCompfaModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getCompfaModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (CompfaModel)compfaModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable compfaModelData;
    
    public HtmlDataTable getCompfaModelData()
    {
        return compfaModelData;
    }
    
    public void setCompfaModelData(HtmlDataTable compfaModelData)
    {
        this.compfaModelData = compfaModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void compfaModelDataClearSelectedPage()
    {
    	if (compfaModelData != null)
    	compfaModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller compfaModelDataScroller;
    
    public HtmlDataScroller getCompfaModelDataScroller()
    {
        return compfaModelDataScroller;
    }
    
    public void setCompfaModelDataScroller(HtmlDataScroller compfaModelDataScroller)
    {
        this.compfaModelDataScroller = compfaModelDataScroller;
    }
    
    /**
     *	Set the CompfaModelDataScroller to the last page.
     */
    public void setCompfaModelDataScrollerToLastPage()
    {
		int rows = compfaModelDataScroller.getRows();
		int pageCount = compfaModelDataScroller.getPageCount();
		compfaModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for compfaModel table.
	 */
	protected SortHelper compfaModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the CompfaModel table.
	 * @return the SortHelper object for the CompfaModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getCompfaModelSorter()
	{
		return compfaModelSorter;
	}
	
	/**
	 * Data model for compfaModel table.
	 */
	protected List compfaModelTableModel = null;

    /**
	 * Returns the data model for the compfaModel table.
	 * @return the data model for the compfaModel table.
	 */
	public List getCompfaModelTableModel()
	{	
		List valuesBO = getCompfaModel();

		// Build a new list so sorting doesn't affect business object.
		compfaModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			compfaModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		compfaModelSorter.sort(compfaModelTableModel);

		return compfaModelTableModel;
	}
	

	/**
	 * Build list of choices for statusCd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatusCdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StatusCd");
	}
	

	/**
	 * Build list of choices for acctTypeCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAcctTypeCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AcctTypeCode");
	}
	

	/**
	 * Build list of choices for processFreqCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProcessFreqCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "FrequencyValue");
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