package com.csc.fsg.life.webapp.pplus.financials;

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
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecords;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecordsApayOccursData;



// business services
import com.csc.fsg.life.pplus.arch.service.PendingPayDetailService;

/**
 * Basic backing bean for the PendingPayDetail event.
 */
public class PendingPayDetailBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.financial.pendingpay";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** ProducerPaymentRecordsApayOccursData Business Object. */
	protected ProducerPaymentRecordsApayOccursData producerPaymentRecordsApayOccursData;
	
	/** Non-Business Object field for property transId. */
	protected String transId;

	/** Non-Business Object field for property eventId. */
	protected String eventId;

	/** Non-Business Object field for property basisPoints. */
	protected String basisPoints;

	/** Non-Business Object field for property surrenderedPremium. */
	protected String surrenderedPremium;

	/** Non-Business Object field for property chargebackRate. */
	protected String chargebackRate;

	/** Non-Business Object field for property surrenderedCommission. */
	protected String surrenderedCommission;

	/** Non-Business Object field for property prevSupId. */
	protected String prevSupId;

	/** Non-Business Object field for property newSupId. */
	protected String newSupId;

	/** Non-Business Object field for property prevInfo. */
	protected String prevInfo;

	/** Non-Business Object field for property newInfo. */
	protected String newInfo;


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
		
		producerPaymentRecordsApayOccursData = (ProducerPaymentRecordsApayOccursData)initObject(producerPaymentRecordsApayOccursData, ProducerPaymentRecordsApayOccursData.class);

		
		// Presentation only default values
		transId = SelectHelper.getDefaultValue(getUserContext(), "TransID");
		setInitialized(true);	
	}

	/**
	 * Gets the PendingPayDetailService business service.
	 * @return The service.
	 */
	public PendingPayDetailService getPendingPayDetailService()
	{
		return (PendingPayDetailService)getService("pendingPayDetailService");
	}

	/**
	 * Returns the ProducerPaymentRecordsApayOccursData business object.
	 * @return the ProducerPaymentRecordsApayOccursData business object.
	 * @see #setProducerPaymentRecordsApayOccursData
	 */
	public ProducerPaymentRecordsApayOccursData getProducerPaymentRecordsApayOccursData()
	{
		return producerPaymentRecordsApayOccursData;
	}
	
	/**
	 * Sets the ProducerPaymentRecordsApayOccursData business object.
	 * @param producerPaymentRecordsApayOccursData the new value for the ProducerPaymentRecordsApayOccursData business object.
	 * @see #getProducerPaymentRecordsApayOccursData
	 */
	public void setProducerPaymentRecordsApayOccursData(ProducerPaymentRecordsApayOccursData producerPaymentRecordsApayOccursData)
	{
		this.producerPaymentRecordsApayOccursData = producerPaymentRecordsApayOccursData;
	}

	/**
	 * Returns the TransId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TransId presentation only field.
	 * @see #setTransId
	 */
	public String getTransId()
	{
		return transId;
	}
		
	/**
	 * Sets the TransId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TransId presentation only field.
	 * @see #getTransId
	 */
	public void setTransId(String value)
	{
		transId = value;
	}

	/**
	 * Returns the EventId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the EventId presentation only field.
	 * @see #setEventId
	 */
	public String getEventId()
	{
		return eventId;
	}
		
	/**
	 * Sets the EventId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the EventId presentation only field.
	 * @see #getEventId
	 */
	public void setEventId(String value)
	{
		eventId = value;
	}

	/**
	 * Returns the BasisPoints presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BasisPoints presentation only field.
	 * @see #setBasisPoints
	 */
	public String getBasisPoints()
	{
		return basisPoints;
	}
		
	/**
	 * Sets the BasisPoints presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BasisPoints presentation only field.
	 * @see #getBasisPoints
	 */
	public void setBasisPoints(String value)
	{
		basisPoints = value;
	}

	/**
	 * Returns the SurrenderedPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SurrenderedPremium presentation only field.
	 * @see #setSurrenderedPremium
	 */
	public String getSurrenderedPremium()
	{
		return surrenderedPremium;
	}
		
	/**
	 * Sets the SurrenderedPremium presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SurrenderedPremium presentation only field.
	 * @see #getSurrenderedPremium
	 */
	public void setSurrenderedPremium(String value)
	{
		surrenderedPremium = value;
	}

	/**
	 * Returns the ChargebackRate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ChargebackRate presentation only field.
	 * @see #setChargebackRate
	 */
	public String getChargebackRate()
	{
		return chargebackRate;
	}
		
	/**
	 * Sets the ChargebackRate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ChargebackRate presentation only field.
	 * @see #getChargebackRate
	 */
	public void setChargebackRate(String value)
	{
		chargebackRate = value;
	}

	/**
	 * Returns the SurrenderedCommission presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the SurrenderedCommission presentation only field.
	 * @see #setSurrenderedCommission
	 */
	public String getSurrenderedCommission()
	{
		return surrenderedCommission;
	}
		
	/**
	 * Sets the SurrenderedCommission presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the SurrenderedCommission presentation only field.
	 * @see #getSurrenderedCommission
	 */
	public void setSurrenderedCommission(String value)
	{
		surrenderedCommission = value;
	}

	/**
	 * Returns the PrevSupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PrevSupId presentation only field.
	 * @see #setPrevSupId
	 */
	public String getPrevSupId()
	{
		return prevSupId;
	}
		
	/**
	 * Sets the PrevSupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PrevSupId presentation only field.
	 * @see #getPrevSupId
	 */
	public void setPrevSupId(String value)
	{
		prevSupId = value;
	}

	/**
	 * Returns the NewSupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewSupId presentation only field.
	 * @see #setNewSupId
	 */
	public String getNewSupId()
	{
		return newSupId;
	}
		
	/**
	 * Sets the NewSupId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewSupId presentation only field.
	 * @see #getNewSupId
	 */
	public void setNewSupId(String value)
	{
		newSupId = value;
	}

	/**
	 * Returns the PrevInfo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PrevInfo presentation only field.
	 * @see #setPrevInfo
	 */
	public String getPrevInfo()
	{
		return prevInfo;
	}
		
	/**
	 * Sets the PrevInfo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PrevInfo presentation only field.
	 * @see #getPrevInfo
	 */
	public void setPrevInfo(String value)
	{
		prevInfo = value;
	}

	/**
	 * Returns the NewInfo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the NewInfo presentation only field.
	 * @see #setNewInfo
	 */
	public String getNewInfo()
	{
		return newInfo;
	}
		
	/**
	 * Sets the NewInfo presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the NewInfo presentation only field.
	 * @see #getNewInfo
	 */
	public void setNewInfo(String value)
	{
		newInfo = value;
	}


	/**
	 * Build list of choices for transId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getTransIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "TransID");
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