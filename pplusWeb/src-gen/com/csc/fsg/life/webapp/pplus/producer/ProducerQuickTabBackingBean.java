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
import com.csc.fsg.life.pplus.arch.bo.AddrMprAprpfModel;
import com.csc.fsg.life.pplus.arch.bo.AprModel;
import com.csc.fsg.life.pplus.arch.bo.PcrxrefModel;




/**
 * Basic backing bean for the ProducerQuickTab event.
 */
public class ProducerQuickTabBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** AddrMprAprpfModel Business Object. */
	protected AddrMprAprpfModel addrMprAprpfModel;
	
	/** List supporting table for object AprModel. */
	protected List aprModel = new ArrayList();

	/** List supporting table for object PcrxrefModel. */
	protected List pcrxrefModel = new ArrayList();

	/** Non-Business Object field for property name. */
	protected String name;

	/** Non-Business Object field for property city. */
	protected String city;

	/** Non-Business Object field for property state. */
	protected String state;

	/** Non-Business Object field for property office. */
	protected String office;

	/** Non-Business Object field for property sexCode. */
	protected String sexCode;

	/** Non-Business Object field for property taxID. */
	protected String taxID;

	/** Non-Business Object field for property workPhone. */
	protected String workPhone;

	/** Non-Business Object field for property homePhone. */
	protected String homePhone;

	/** Non-Business Object field for property email. */
	protected String email;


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
		
		addrMprAprpfModel = (AddrMprAprpfModel)initObject(addrMprAprpfModel, AddrMprAprpfModel.class);

		
		// Presentation only default values
		state = SelectHelper.getDefaultValue(getUserContext(), "StateCode");
		sexCode = SelectHelper.getDefaultValue(getUserContext(), "SexCode");
		setInitialized(true);	
	}

	/**
	 * This method is used to indicate that the page is displayed 
	 * in a quick view tab.
	 * 
	 * @return A flag indicating that the page supported by this  
	 *         backing bean is rendered in a quick view tab.
	 */
	@Override
	protected boolean isQuickView()
	{
		return true;
	}


	/**
	 * Returns the AddrMprAprpfModel business object.
	 * @return the AddrMprAprpfModel business object.
	 * @see #setAddrMprAprpfModel
	 */
	public AddrMprAprpfModel getAddrMprAprpfModel()
	{
		return addrMprAprpfModel;
	}
	
	/**
	 * Sets the AddrMprAprpfModel business object.
	 * @param addrMprAprpfModel the new value for the AddrMprAprpfModel business object.
	 * @see #getAddrMprAprpfModel
	 */
	public void setAddrMprAprpfModel(AddrMprAprpfModel addrMprAprpfModel)
	{
		this.addrMprAprpfModel = addrMprAprpfModel;
	}

	/**
	 * Returns the list of AprModel objects. 
	 * @return the list of AprModel objects. 
	 */
	public List getAprModel()
	{
		return aprModel;
	}

	/**
	 * Returns the list of PcrxrefModel objects. 
	 * @return the list of PcrxrefModel objects. 
	 */
	public List getPcrxrefModel()
	{
		return pcrxrefModel;
	}

	/**
	 * Returns the Name presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Name presentation only field.
	 * @see #setName
	 */
	public String getName()
	{
		return name;
	}
		
	/**
	 * Sets the Name presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Name presentation only field.
	 * @see #getName
	 */
	public void setName(String value)
	{
		name = value;
	}

	/**
	 * Returns the City presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the City presentation only field.
	 * @see #setCity
	 */
	public String getCity()
	{
		return city;
	}
		
	/**
	 * Sets the City presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the City presentation only field.
	 * @see #getCity
	 */
	public void setCity(String value)
	{
		city = value;
	}

	/**
	 * Returns the State presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the State presentation only field.
	 * @see #setState
	 */
	public String getState()
	{
		return state;
	}
		
	/**
	 * Sets the State presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the State presentation only field.
	 * @see #getState
	 */
	public void setState(String value)
	{
		state = value;
	}

	/**
	 * Returns the Office presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Office presentation only field.
	 * @see #setOffice
	 */
	public String getOffice()
	{
		return office;
	}
		
	/**
	 * Sets the Office presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Office presentation only field.
	 * @see #getOffice
	 */
	public void setOffice(String value)
	{
		office = value;
	}

	/**
	 * Returns the SexCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SexCode presentation only field.
	 * @see #setSexCode
	 */
	public String getSexCode()
	{
		return sexCode;
	}
		
	/**
	 * Sets the SexCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SexCode presentation only field.
	 * @see #getSexCode
	 */
	public void setSexCode(String value)
	{
		sexCode = value;
	}

	/**
	 * Returns the TaxID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TaxID presentation only field.
	 * @see #setTaxID
	 */
	public String getTaxID()
	{
		return taxID;
	}
		
	/**
	 * Sets the TaxID presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TaxID presentation only field.
	 * @see #getTaxID
	 */
	public void setTaxID(String value)
	{
		taxID = value;
	}

	/**
	 * Returns the WorkPhone presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the WorkPhone presentation only field.
	 * @see #setWorkPhone
	 */
	public String getWorkPhone()
	{
		return workPhone;
	}
		
	/**
	 * Sets the WorkPhone presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the WorkPhone presentation only field.
	 * @see #getWorkPhone
	 */
	public void setWorkPhone(String value)
	{
		workPhone = value;
	}

	/**
	 * Returns the HomePhone presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the HomePhone presentation only field.
	 * @see #setHomePhone
	 */
	public String getHomePhone()
	{
		return homePhone;
	}
		
	/**
	 * Sets the HomePhone presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the HomePhone presentation only field.
	 * @see #getHomePhone
	 */
	public void setHomePhone(String value)
	{
		homePhone = value;
	}

	/**
	 * Returns the Email presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Email presentation only field.
	 * @see #setEmail
	 */
	public String getEmail()
	{
		return email;
	}
		
	/**
	 * Sets the Email presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Email presentation only field.
	 * @see #getEmail
	 */
	public void setEmail(String value)
	{
		email = value;
	}



	/**
	 * Selected rows for aprModel table.
	 */
	private String aprModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AprModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAprModelSelectedRows
	 */
	public String getAprModelSelectedRows()
	{
		return aprModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void aprModelClearSelectedRows(ActionEvent e)	
	{
		aprModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AprModel table. 
	 * @param value the new selected rows.
	 * @see #getAprModelSelectedRows
	 */
	public void setAprModelSelectedRows(String value)
	{
		aprModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table aprModel.
	 * @return the selected object from table aprModel.
	 */
	protected AprModel getAprModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAprModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AprModel)aprModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable aprModelData;
    
    public HtmlDataTable getAprModelData()
    {
        return aprModelData;
    }
    
    public void setAprModelData(HtmlDataTable aprModelData)
    {
        this.aprModelData = aprModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void aprModelDataClearSelectedPage()
    {
    	if (aprModelData != null)
    	aprModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller aprModelDataScroller;
    
    public HtmlDataScroller getAprModelDataScroller()
    {
        return aprModelDataScroller;
    }
    
    public void setAprModelDataScroller(HtmlDataScroller aprModelDataScroller)
    {
        this.aprModelDataScroller = aprModelDataScroller;
    }
    
    /**
     *	Set the AprModelDataScroller to the last page.
     */
    public void setAprModelDataScrollerToLastPage()
    {
		int rows = aprModelDataScroller.getRows();
		int pageCount = aprModelDataScroller.getPageCount();
		aprModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for aprModel table.
	 */
	protected SortHelper aprModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AprModel table.
	 * @return the SortHelper object for the AprModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAprModelSorter()
	{
		return aprModelSorter;
	}
	
	/**
	 * Data model for aprModel table.
	 */
	protected List aprModelTableModel = null;

    /**
	 * Returns the data model for the aprModel table.
	 * @return the data model for the aprModel table.
	 */
	public List getAprModelTableModel()
	{	
		List valuesBO = getAprModel();

		// Build a new list so sorting doesn't affect business object.
		aprModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			aprModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		aprModelSorter.sort(aprModelTableModel);

		return aprModelTableModel;
	}
	


	/**
	 * Selected rows for pcrxrefModel table.
	 */
	private String pcrxrefModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the PcrxrefModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setPcrxrefModelSelectedRows
	 */
	public String getPcrxrefModelSelectedRows()
	{
		return pcrxrefModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void pcrxrefModelClearSelectedRows(ActionEvent e)	
	{
		pcrxrefModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the PcrxrefModel table. 
	 * @param value the new selected rows.
	 * @see #getPcrxrefModelSelectedRows
	 */
	public void setPcrxrefModelSelectedRows(String value)
	{
		pcrxrefModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table pcrxrefModel.
	 * @return the selected object from table pcrxrefModel.
	 */
	protected PcrxrefModel getPcrxrefModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getPcrxrefModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (PcrxrefModel)pcrxrefModelTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable pcrxrefModelData;
    
    public HtmlDataTable getPcrxrefModelData()
    {
        return pcrxrefModelData;
    }
    
    public void setPcrxrefModelData(HtmlDataTable pcrxrefModelData)
    {
        this.pcrxrefModelData = pcrxrefModelData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void pcrxrefModelDataClearSelectedPage()
    {
    	if (pcrxrefModelData != null)
    	pcrxrefModelData.setFirst(0);
    }
    
    private transient HtmlDataScroller pcrxrefModelDataScroller;
    
    public HtmlDataScroller getPcrxrefModelDataScroller()
    {
        return pcrxrefModelDataScroller;
    }
    
    public void setPcrxrefModelDataScroller(HtmlDataScroller pcrxrefModelDataScroller)
    {
        this.pcrxrefModelDataScroller = pcrxrefModelDataScroller;
    }
    
    /**
     *	Set the PcrxrefModelDataScroller to the last page.
     */
    public void setPcrxrefModelDataScrollerToLastPage()
    {
		int rows = pcrxrefModelDataScroller.getRows();
		int pageCount = pcrxrefModelDataScroller.getPageCount();
		pcrxrefModelData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for pcrxrefModel table.
	 */
	protected SortHelper pcrxrefModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the PcrxrefModel table.
	 * @return the SortHelper object for the PcrxrefModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getPcrxrefModelSorter()
	{
		return pcrxrefModelSorter;
	}
	
	/**
	 * Data model for pcrxrefModel table.
	 */
	protected List pcrxrefModelTableModel = null;

    /**
	 * Returns the data model for the pcrxrefModel table.
	 * @return the data model for the pcrxrefModel table.
	 */
	public List getPcrxrefModelTableModel()
	{	
		List valuesBO = getPcrxrefModel();

		// Build a new list so sorting doesn't affect business object.
		pcrxrefModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			pcrxrefModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		pcrxrefModelSorter.sort(pcrxrefModelTableModel);

		return pcrxrefModelTableModel;
	}
	

	/**
	 * Build list of choices for state.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStateOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "StateCode");
	}
	

	/**
	 * Build list of choices for sexCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getSexCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "SexCode");
	}
	

	/**
	 * Build list of choices for addrMprAprpfModelFrequencyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAddrMprAprpfModelFrequencyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAddrMprAprpfModel(), "frequencyCode", getAddrMprAprpfModel().getFrequencyCode());
	}
	

	/**
	 * Build list of choices for addrMprAprpfModelPaymentMethod.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAddrMprAprpfModelPaymentMethodOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAddrMprAprpfModel(), "paymentMethod", getAddrMprAprpfModel().getPaymentMethod());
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