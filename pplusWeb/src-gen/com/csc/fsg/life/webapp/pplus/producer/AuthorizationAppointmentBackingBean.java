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
import com.csc.fsg.life.pplus.producer.bo.AppointmentRecord;
import com.csc.fsg.life.pplus.arch.bo.AppointmentAuthorization;
import com.csc.fsg.life.pplus.producer.bo.ProducerAppointmentLoaSegment;
import com.csc.fsg.life.pplus.producer.bo.AppointmentRecord;



// business services
import com.csc.fsg.life.pplus.arch.service.AuthorizationAppointmentService;

/**
 * Basic backing bean for the AuthorizationAppointment event.
 */
public class AuthorizationAppointmentBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.maintenance.appointments";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AppointmentRecord Business Object. */
	protected AppointmentRecord appointmentRecord;
	
	/** ProducerAppointmentLoaSegment Business Object. */
	protected ProducerAppointmentLoaSegment producerAppointmentLoaSegment;
	
	/** List supporting table for object AppointmentAuthorization. */
	protected List appointmentAuthorization = new ArrayList();

	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property confirm. */
	protected String confirm;

	/** Non-Business Object field for property ans. */
	protected String ans;

	/** Non-Business Object field for property loaStatus. */
	protected boolean loaStatus;

	/** Non-Business Object field for property caFcStatus. */
	protected String caFcStatus;

	/** Non-Business Object field for property terminatedCaFc. */
	protected String terminatedCaFc;

	/** Non-Business Object field for property submitStatus. */
	protected String submitStatus;

	/** Non-Business Object field for property updateCaFc. */
	protected String updateCaFc;

	/** Non-Business Object field for property validateStatus. */
	protected boolean validateStatus;

	/** Non-Business Object field for property checkActive. */
	protected boolean checkActive;

	/** Non-Business Object field for property action. */
	protected String action;

	/** Non-Business Object field for property resident. */
	protected String resident;

	/** Non-Business Object field for property loaCode. */
	protected String loaCode;

	/** Non-Business Object field for property effectiveDate. */
	protected Date effectiveDate;

	/** Non-Business Object field for property status. */
	protected String status;

	/** Non-Business Object field for property renewalDate. */
	protected Date renewalDate;

	/** Non-Business Object field for property terminationDate. */
	protected Date terminationDate;

	/** Non-Business Object field for property terminationReason. */
	protected String terminationReason;

	/** Non-Business Object field for property comments. */
	protected String comments;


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
		
		appointmentRecord = (AppointmentRecord)initObject(appointmentRecord, AppointmentRecord.class);
		producerAppointmentLoaSegment = (ProducerAppointmentLoaSegment)initObject(producerAppointmentLoaSegment, ProducerAppointmentLoaSegment.class);

		
		// Presentation only default values
		action = SelectHelper.getDefaultValue(getUserContext(), "ActionFieldAppointment");
		loaCode = SelectHelper.getDefaultValue(getUserContext(), "Lineofbusiness");
		status = SelectHelper.getDefaultValue(getUserContext(), "LicenseStatus");
		terminationReason = SelectHelper.getDefaultValue(getUserContext(), "TerminationReason");
		setInitialized(true);	
	}

	/**
	 * Gets the AuthorizationAppointmentService business service.
	 * @return The service.
	 */
	public AuthorizationAppointmentService getAuthorizationAppointmentService()
	{
		return (AuthorizationAppointmentService)getService("authorizationAppointmentService");
	}

	/**
	 * Returns the AppointmentRecord business object.
	 * @return the AppointmentRecord business object.
	 * @see #setAppointmentRecord
	 */
	public AppointmentRecord getAppointmentRecord()
	{
		return appointmentRecord;
	}
	
	/**
	 * Sets the AppointmentRecord business object.
	 * @param appointmentRecord the new value for the AppointmentRecord business object.
	 * @see #getAppointmentRecord
	 */
	public void setAppointmentRecord(AppointmentRecord appointmentRecord)
	{
		this.appointmentRecord = appointmentRecord;
	}

	/**
	 * Returns the ProducerAppointmentLoaSegment business object.
	 * @return the ProducerAppointmentLoaSegment business object.
	 * @see #setProducerAppointmentLoaSegment
	 */
	public ProducerAppointmentLoaSegment getProducerAppointmentLoaSegment()
	{
		return producerAppointmentLoaSegment;
	}
	
	/**
	 * Sets the ProducerAppointmentLoaSegment business object.
	 * @param producerAppointmentLoaSegment the new value for the ProducerAppointmentLoaSegment business object.
	 * @see #getProducerAppointmentLoaSegment
	 */
	public void setProducerAppointmentLoaSegment(ProducerAppointmentLoaSegment producerAppointmentLoaSegment)
	{
		this.producerAppointmentLoaSegment = producerAppointmentLoaSegment;
	}

	/**
	 * Returns the list of AppointmentAuthorization objects. 
	 * @return the list of AppointmentAuthorization objects. 
	 */
	public List getAppointmentAuthorization()
	{
		return appointmentAuthorization;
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
	 * Returns the Confirm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Confirm presentation only field.
	 * @see #setConfirm
	 */
	public String getConfirm()
	{
		return confirm;
	}
		
	/**
	 * Sets the Confirm presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Confirm presentation only field.
	 * @see #getConfirm
	 */
	public void setConfirm(String value)
	{
		confirm = value;
	}

	/**
	 * Returns the Ans presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Ans presentation only field.
	 * @see #setAns
	 */
	public String getAns()
	{
		return ans;
	}
		
	/**
	 * Sets the Ans presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Ans presentation only field.
	 * @see #getAns
	 */
	public void setAns(String value)
	{
		ans = value;
	}

	/**
	 * Returns the LoaStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LoaStatus presentation only field.
	 * @see #setLoaStatus
	 */
	public boolean getLoaStatus()
	{
		return loaStatus;
	}
		
	/**
	 * Sets the LoaStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LoaStatus presentation only field.
	 * @see #getLoaStatus
	 */
	public void setLoaStatus(boolean value)
	{
		loaStatus = value;
	}

	/**
	 * Returns the CaFcStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CaFcStatus presentation only field.
	 * @see #setCaFcStatus
	 */
	public String getCaFcStatus()
	{
		return caFcStatus;
	}
		
	/**
	 * Sets the CaFcStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CaFcStatus presentation only field.
	 * @see #getCaFcStatus
	 */
	public void setCaFcStatus(String value)
	{
		caFcStatus = value;
	}

	/**
	 * Returns the TerminatedCaFc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TerminatedCaFc presentation only field.
	 * @see #setTerminatedCaFc
	 */
	public String getTerminatedCaFc()
	{
		return terminatedCaFc;
	}
		
	/**
	 * Sets the TerminatedCaFc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TerminatedCaFc presentation only field.
	 * @see #getTerminatedCaFc
	 */
	public void setTerminatedCaFc(String value)
	{
		terminatedCaFc = value;
	}

	/**
	 * Returns the SubmitStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SubmitStatus presentation only field.
	 * @see #setSubmitStatus
	 */
	public String getSubmitStatus()
	{
		return submitStatus;
	}
		
	/**
	 * Sets the SubmitStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SubmitStatus presentation only field.
	 * @see #getSubmitStatus
	 */
	public void setSubmitStatus(String value)
	{
		submitStatus = value;
	}

	/**
	 * Returns the UpdateCaFc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the UpdateCaFc presentation only field.
	 * @see #setUpdateCaFc
	 */
	public String getUpdateCaFc()
	{
		return updateCaFc;
	}
		
	/**
	 * Sets the UpdateCaFc presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the UpdateCaFc presentation only field.
	 * @see #getUpdateCaFc
	 */
	public void setUpdateCaFc(String value)
	{
		updateCaFc = value;
	}

	/**
	 * Returns the ValidateStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ValidateStatus presentation only field.
	 * @see #setValidateStatus
	 */
	public boolean getValidateStatus()
	{
		return validateStatus;
	}
		
	/**
	 * Sets the ValidateStatus presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ValidateStatus presentation only field.
	 * @see #getValidateStatus
	 */
	public void setValidateStatus(boolean value)
	{
		validateStatus = value;
	}

	/**
	 * Returns the CheckActive presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CheckActive presentation only field.
	 * @see #setCheckActive
	 */
	public boolean getCheckActive()
	{
		return checkActive;
	}
		
	/**
	 * Sets the CheckActive presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CheckActive presentation only field.
	 * @see #getCheckActive
	 */
	public void setCheckActive(boolean value)
	{
		checkActive = value;
	}

	/**
	 * Returns the Action presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Action presentation only field.
	 * @see #setAction
	 */
	public String getAction()
	{
		return action;
	}
		
	/**
	 * Sets the Action presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Action presentation only field.
	 * @see #getAction
	 */
	public void setAction(String value)
	{
		action = value;
	}

	/**
	 * Returns the Resident presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Resident presentation only field.
	 * @see #setResident
	 */
	public String getResident()
	{
		return resident;
	}
		
	/**
	 * Sets the Resident presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Resident presentation only field.
	 * @see #getResident
	 */
	public void setResident(String value)
	{
		resident = value;
	}

	/**
	 * Returns the LoaCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LoaCode presentation only field.
	 * @see #setLoaCode
	 */
	public String getLoaCode()
	{
		return loaCode;
	}
		
	/**
	 * Sets the LoaCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LoaCode presentation only field.
	 * @see #getLoaCode
	 */
	public void setLoaCode(String value)
	{
		loaCode = value;
	}

	/**
	 * Returns the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EffectiveDate presentation only field.
	 * @see #setEffectiveDate
	 */
	public Date getEffectiveDate()
	{
		return effectiveDate;
	}
		
	/**
	 * Sets the EffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EffectiveDate presentation only field.
	 * @see #getEffectiveDate
	 */
	public void setEffectiveDate(Date value)
	{
		effectiveDate = value;
	}

	/**
	 * Returns the Status presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Status presentation only field.
	 * @see #setStatus
	 */
	public String getStatus()
	{
		return status;
	}
		
	/**
	 * Sets the Status presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Status presentation only field.
	 * @see #getStatus
	 */
	public void setStatus(String value)
	{
		status = value;
	}

	/**
	 * Returns the RenewalDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RenewalDate presentation only field.
	 * @see #setRenewalDate
	 */
	public Date getRenewalDate()
	{
		return renewalDate;
	}
		
	/**
	 * Sets the RenewalDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RenewalDate presentation only field.
	 * @see #getRenewalDate
	 */
	public void setRenewalDate(Date value)
	{
		renewalDate = value;
	}

	/**
	 * Returns the TerminationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TerminationDate presentation only field.
	 * @see #setTerminationDate
	 */
	public Date getTerminationDate()
	{
		return terminationDate;
	}
		
	/**
	 * Sets the TerminationDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TerminationDate presentation only field.
	 * @see #getTerminationDate
	 */
	public void setTerminationDate(Date value)
	{
		terminationDate = value;
	}

	/**
	 * Returns the TerminationReason presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TerminationReason presentation only field.
	 * @see #setTerminationReason
	 */
	public String getTerminationReason()
	{
		return terminationReason;
	}
		
	/**
	 * Sets the TerminationReason presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TerminationReason presentation only field.
	 * @see #getTerminationReason
	 */
	public void setTerminationReason(String value)
	{
		terminationReason = value;
	}

	/**
	 * Returns the Comments presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Comments presentation only field.
	 * @see #setComments
	 */
	public String getComments()
	{
		return comments;
	}
		
	/**
	 * Sets the Comments presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Comments presentation only field.
	 * @see #getComments
	 */
	public void setComments(String value)
	{
		comments = value;
	}



	/**
	 * Selected rows for appointmentAuthorization table.
	 */
	private String appointmentAuthorizationSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AppointmentAuthorization table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAppointmentAuthorizationSelectedRows
	 */
	public String getAppointmentAuthorizationSelectedRows()
	{
		return appointmentAuthorizationSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void appointmentAuthorizationClearSelectedRows(ActionEvent e)	
	{
		appointmentAuthorizationSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AppointmentAuthorization table. 
	 * @param value the new selected rows.
	 * @see #getAppointmentAuthorizationSelectedRows
	 */
	public void setAppointmentAuthorizationSelectedRows(String value)
	{
		appointmentAuthorizationSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table appointmentAuthorization.
	 * @return the selected object from table appointmentAuthorization.
	 */
	protected AppointmentAuthorization getAppointmentAuthorizationSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAppointmentAuthorizationSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AppointmentAuthorization)appointmentAuthorizationTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable appointmentAuthorizationData;
    
    public HtmlDataTable getAppointmentAuthorizationData()
    {
        return appointmentAuthorizationData;
    }
    
    public void setAppointmentAuthorizationData(HtmlDataTable appointmentAuthorizationData)
    {
        this.appointmentAuthorizationData = appointmentAuthorizationData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void appointmentAuthorizationDataClearSelectedPage()
    {
    	if (appointmentAuthorizationData != null)
    	appointmentAuthorizationData.setFirst(0);
    }
    
    private transient HtmlDataScroller appointmentAuthorizationDataScroller;
    
    public HtmlDataScroller getAppointmentAuthorizationDataScroller()
    {
        return appointmentAuthorizationDataScroller;
    }
    
    public void setAppointmentAuthorizationDataScroller(HtmlDataScroller appointmentAuthorizationDataScroller)
    {
        this.appointmentAuthorizationDataScroller = appointmentAuthorizationDataScroller;
    }
    
    /**
     *	Set the AppointmentAuthorizationDataScroller to the last page.
     */
    public void setAppointmentAuthorizationDataScrollerToLastPage()
    {
		int rows = appointmentAuthorizationDataScroller.getRows();
		int pageCount = appointmentAuthorizationDataScroller.getPageCount();
		appointmentAuthorizationData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for appointmentAuthorization table.
	 */
	protected SortHelper appointmentAuthorizationSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AppointmentAuthorization table.
	 * @return the SortHelper object for the AppointmentAuthorization table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAppointmentAuthorizationSorter()
	{
		return appointmentAuthorizationSorter;
	}
	
	/**
	 * Data model for appointmentAuthorization table.
	 */
	protected List appointmentAuthorizationTableModel = null;

    /**
	 * Returns the data model for the appointmentAuthorization table.
	 * @return the data model for the appointmentAuthorization table.
	 */
	public List getAppointmentAuthorizationTableModel()
	{	
		List valuesBO = getAppointmentAuthorization();

		// Build a new list so sorting doesn't affect business object.
		appointmentAuthorizationTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			appointmentAuthorizationTableModel.add(valuesBO.get(i));
		}

		// Sort list
		appointmentAuthorizationSorter.sort(appointmentAuthorizationTableModel);

		return appointmentAuthorizationTableModel;
	}
	

	/**
	 * Build list of choices for appointmentRecordStatutoryCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAppointmentRecordStatutoryCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getAppointmentRecord(), "statutoryCompanyCode", getAppointmentRecord().getStatutoryCompanyCode());
	}
	

	/**
	 * Build list of choices for action.
	 * @return the list of choices.
	 */
	public List<SelectItem> getActionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "ActionFieldAppointment");
	}
	

	/**
	 * Build list of choices for producerAppointmentLoaSegmentStateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerAppointmentLoaSegmentStateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerAppointmentLoaSegment(), "stateCode", getProducerAppointmentLoaSegment().getStateCode());
	}
	

	/**
	 * Build list of choices for producerAppointmentLoaSegmentStatutoryCompanyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerAppointmentLoaSegmentStatutoryCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerAppointmentLoaSegment(), "statutoryCompanyCode", getProducerAppointmentLoaSegment().getStatutoryCompanyCode());
	}
	

	/**
	 * Build list of choices for producerAppointmentLoaSegmentAppointmentType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerAppointmentLoaSegmentAppointmentTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerAppointmentLoaSegment(), "appointmentType", getProducerAppointmentLoaSegment().getAppointmentType());
	}
	

	/**
	 * Build list of choices for producerAppointmentLoaSegmentAloaCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerAppointmentLoaSegmentAloaCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerAppointmentLoaSegment(), "aloaCode", getProducerAppointmentLoaSegment().getAloaCode());
	}
	

	/**
	 * Build list of choices for producerAppointmentLoaSegmentAloaApptStatus.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerAppointmentLoaSegmentAloaApptStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerAppointmentLoaSegment(), "aloaApptStatus", getProducerAppointmentLoaSegment().getAloaApptStatus());
	}
	

	/**
	 * Build list of choices for producerAppointmentLoaSegmentAloaTerminationReason.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerAppointmentLoaSegmentAloaTerminationReasonOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProducerAppointmentLoaSegment(), "aloaTerminationReason", getProducerAppointmentLoaSegment().getAloaTerminationReason());
	}
	

	/**
	 * Build list of choices for loaCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getLoaCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "Lineofbusiness");
	}
	

	/**
	 * Build list of choices for status.
	 * @return the list of choices.
	 */
	public List<SelectItem> getStatusOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "LicenseStatus");
	}
	

	/**
	 * Build list of choices for terminationReason.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTerminationReasonOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TerminationReason");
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