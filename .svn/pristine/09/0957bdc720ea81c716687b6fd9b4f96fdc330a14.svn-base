package com.csc.fsg.life.webapp.pplus.policy;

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
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroups;
import com.csc.fsg.life.pplus.policy.bo.ProducerGroupRecordsProducerGroupsProducerRecord;
import com.csc.fsg.life.pplus.policy.bo.WritingAgentChangeTransaction;



// business services
import com.csc.fsg.life.pplus.arch.service.PolicyProducerChangeService;

import com.csc.fsg.life.webapp.pplus.session.*;
import com.csc.fsg.life.webapp.pplus.producer.*;

/**
 * Basic backing bean for the PolicyProducerChange event.
 */
public class PolicyProducerChangeBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "policy.maintenance.policyproducerchange";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** WritingAgentChangeTransaction Business Object. */
	protected WritingAgentChangeTransaction writingAgentChangeTransaction;
	
	/** ProducerGroupRecordsProducerGroups Business Object. */
	protected ProducerGroupRecordsProducerGroups producerGroupRecordsProducerGroups;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property requestedFromHistory. */
	protected boolean requestedFromHistory;

	/** Non-Business Object field for property producerGp. */
	protected String producerGp;

	/** Non-Business Object field for property restrictAccount. */
	protected boolean restrictAccount;

	/** Non-Business Object field for property origEffectiveDate. */
	protected Date origEffectiveDate;

	/** Non-Business Object field for property originatorCode. */
	protected String originatorCode;

	/** Non-Business Object field for property reverseEvent. */
	protected boolean reverseEvent;

	/** Non-Business Object field for property processDate. */
	protected Date processDate;

	/** Non-Business Object field for property cvBatchCode. */
	protected boolean cvBatchCode;

	/** Non-Business Object field for property role. */
	protected String role;

	/** Non-Business Object field for property displayOrigProducers_Pending. */
	protected boolean displayOrigProducers_Pending;

	/** Non-Business Object field for property prodRecAgentId1. */
	protected String prodRecAgentId1;

	/** Non-Business Object field for property prodRecAgentProfile1. */
	protected String prodRecAgentProfile1;

	/** Non-Business Object field for property prodRecAgentName1. */
	protected String prodRecAgentName1;

	/** Non-Business Object field for property prodRecCommSplit1st1. */
	protected Double prodRecCommSplit1st1;

	/** Non-Business Object field for property prodRecCommSplitRen1. */
	protected Double prodRecCommSplitRen1;

	/** Non-Business Object field for property prodRecProdSplit1st1. */
	protected Double prodRecProdSplit1st1;

	/** Non-Business Object field for property prodRecProdSplitRen1. */
	protected Double prodRecProdSplitRen1;

	/** Non-Business Object field for property replaceHierarchy1. */
	protected boolean replaceHierarchy1;

	/** Non-Business Object field for property prodRecAgentId2. */
	protected String prodRecAgentId2;

	/** Non-Business Object field for property prodRecAgentProfile2. */
	protected String prodRecAgentProfile2;

	/** Non-Business Object field for property prodRecAgentName2. */
	protected String prodRecAgentName2;

	/** Non-Business Object field for property prodRecCommSplit1st2. */
	protected Double prodRecCommSplit1st2;

	/** Non-Business Object field for property prodRecCommSplitRen2. */
	protected Double prodRecCommSplitRen2;

	/** Non-Business Object field for property prodRecProdSplit1st2. */
	protected Double prodRecProdSplit1st2;

	/** Non-Business Object field for property prodRecProdSplitRen2. */
	protected Double prodRecProdSplitRen2;

	/** Non-Business Object field for property replaceHierarchy2. */
	protected boolean replaceHierarchy2;

	/** Non-Business Object field for property prodRecAgentId3. */
	protected String prodRecAgentId3;

	/** Non-Business Object field for property prodRecAgentProfile3. */
	protected String prodRecAgentProfile3;

	/** Non-Business Object field for property prodRecAgentName3. */
	protected String prodRecAgentName3;

	/** Non-Business Object field for property prodRecCommSplit1st3. */
	protected Double prodRecCommSplit1st3;

	/** Non-Business Object field for property prodRecCommSplitRen3. */
	protected Double prodRecCommSplitRen3;

	/** Non-Business Object field for property prodRecProdSplit1st3. */
	protected Double prodRecProdSplit1st3;

	/** Non-Business Object field for property prodRecProdSplitRen3. */
	protected Double prodRecProdSplitRen3;

	/** Non-Business Object field for property replaceHierarchy3. */
	protected boolean replaceHierarchy3;

	/** Non-Business Object field for property prodRecAgentId4. */
	protected String prodRecAgentId4;

	/** Non-Business Object field for property prodRecAgentProfile4. */
	protected String prodRecAgentProfile4;

	/** Non-Business Object field for property prodRecAgentName4. */
	protected String prodRecAgentName4;

	/** Non-Business Object field for property prodRecCommSplit1st4. */
	protected Double prodRecCommSplit1st4;

	/** Non-Business Object field for property prodRecCommSplitRen4. */
	protected Double prodRecCommSplitRen4;

	/** Non-Business Object field for property prodRecProdSplit1st4. */
	protected Double prodRecProdSplit1st4;

	/** Non-Business Object field for property prodRecProdSplitRen4. */
	protected Double prodRecProdSplitRen4;

	/** Non-Business Object field for property replaceHierarchy4. */
	protected boolean replaceHierarchy4;

	/** Non-Business Object field for property prodRecAgentId5. */
	protected String prodRecAgentId5;

	/** Non-Business Object field for property prodRecAgentProfile5. */
	protected String prodRecAgentProfile5;

	/** Non-Business Object field for property prodRecAgentName5. */
	protected String prodRecAgentName5;

	/** Non-Business Object field for property prodRecCommSplit1st5. */
	protected Double prodRecCommSplit1st5;

	/** Non-Business Object field for property prodRecCommSplitRen5. */
	protected Double prodRecCommSplitRen5;

	/** Non-Business Object field for property prodRecProdSplit1st5. */
	protected Double prodRecProdSplit1st5;

	/** Non-Business Object field for property prodRecProdSplitRen5. */
	protected Double prodRecProdSplitRen5;

	/** Non-Business Object field for property replaceHierarchy5. */
	protected boolean replaceHierarchy5;

	/** Non-Business Object field for property prodRecAgentId6. */
	protected String prodRecAgentId6;

	/** Non-Business Object field for property prodRecAgentProfile6. */
	protected String prodRecAgentProfile6;

	/** Non-Business Object field for property prodRecAgentName6. */
	protected String prodRecAgentName6;

	/** Non-Business Object field for property prodRecCommSplit1st6. */
	protected Double prodRecCommSplit1st6;

	/** Non-Business Object field for property prodRecCommSplitRen6. */
	protected Double prodRecCommSplitRen6;

	/** Non-Business Object field for property prodRecProdSplit1st6. */
	protected Double prodRecProdSplit1st6;

	/** Non-Business Object field for property prodRecProdSplitRen6. */
	protected Double prodRecProdSplitRen6;

	/** Non-Business Object field for property replaceHierarchy6. */
	protected boolean replaceHierarchy6;

	/** Non-Business Object field for property prodRecAgentId7. */
	protected String prodRecAgentId7;

	/** Non-Business Object field for property prodRecAgentProfile7. */
	protected String prodRecAgentProfile7;

	/** Non-Business Object field for property prodRecAgentName7. */
	protected String prodRecAgentName7;

	/** Non-Business Object field for property prodRecCommSplit1st7. */
	protected Double prodRecCommSplit1st7;

	/** Non-Business Object field for property prodRecCommSplitRen7. */
	protected Double prodRecCommSplitRen7;

	/** Non-Business Object field for property prodRecProdSplit1st7. */
	protected Double prodRecProdSplit1st7;

	/** Non-Business Object field for property prodRecProdSplitRen7. */
	protected Double prodRecProdSplitRen7;

	/** Non-Business Object field for property replaceHierarchy7. */
	protected boolean replaceHierarchy7;

	/** Non-Business Object field for property prodRecAgentId8. */
	protected String prodRecAgentId8;

	/** Non-Business Object field for property prodRecAgentProfile8. */
	protected String prodRecAgentProfile8;

	/** Non-Business Object field for property prodRecAgentName8. */
	protected String prodRecAgentName8;

	/** Non-Business Object field for property prodRecCommSplit1st8. */
	protected Double prodRecCommSplit1st8;

	/** Non-Business Object field for property prodRecCommSplitRen8. */
	protected Double prodRecCommSplitRen8;

	/** Non-Business Object field for property prodRecProdSplit1st8. */
	protected Double prodRecProdSplit1st8;

	/** Non-Business Object field for property prodRecProdSplitRen8. */
	protected Double prodRecProdSplitRen8;

	/** Non-Business Object field for property replaceHierarchy8. */
	protected boolean replaceHierarchy8;

	/** Non-Business Object field for property prodRecAgentId9. */
	protected String prodRecAgentId9;

	/** Non-Business Object field for property prodRecAgentProfile9. */
	protected String prodRecAgentProfile9;

	/** Non-Business Object field for property prodRecAgentName9. */
	protected String prodRecAgentName9;

	/** Non-Business Object field for property prodRecCommSplit1st9. */
	protected Double prodRecCommSplit1st9;

	/** Non-Business Object field for property prodRecCommSplitRen9. */
	protected Double prodRecCommSplitRen9;

	/** Non-Business Object field for property prodRecProdSplit1st9. */
	protected Double prodRecProdSplit1st9;

	/** Non-Business Object field for property prodRecProdSplitRen9. */
	protected Double prodRecProdSplitRen9;

	/** Non-Business Object field for property replaceHierarchy9. */
	protected boolean replaceHierarchy9;

	/** Non-Business Object field for property prodRecAgentId10. */
	protected String prodRecAgentId10;

	/** Non-Business Object field for property prodRecAgentProfile10. */
	protected String prodRecAgentProfile10;

	/** Non-Business Object field for property prodRecAgentName10. */
	protected String prodRecAgentName10;

	/** Non-Business Object field for property prodRecCommSplit1st10. */
	protected Double prodRecCommSplit1st10;

	/** Non-Business Object field for property prodRecCommSplitRen10. */
	protected Double prodRecCommSplitRen10;

	/** Non-Business Object field for property prodRecProdSplit1st10. */
	protected Double prodRecProdSplit1st10;

	/** Non-Business Object field for property prodRecProdSplitRen10. */
	protected Double prodRecProdSplitRen10;

	/** Non-Business Object field for property replaceHierarchy10. */
	protected boolean replaceHierarchy10;

	/** Non-Business Object field for property prodRecCommSplit1st_Total. */
	protected Double prodRecCommSplit1st_Total;

	/** Non-Business Object field for property prodRecCommSplitRen_Total. */
	protected Double prodRecCommSplitRen_Total;

	/** Non-Business Object field for property prodRecProdSplit1st_Total. */
	protected Double prodRecProdSplit1st_Total;

	/** Non-Business Object field for property prodRecProdSplitRen_Total. */
	protected Double prodRecProdSplitRen_Total;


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
		
		writingAgentChangeTransaction = (WritingAgentChangeTransaction)initObject(writingAgentChangeTransaction, WritingAgentChangeTransaction.class);
		producerGroupRecordsProducerGroups = (ProducerGroupRecordsProducerGroups)initObject(producerGroupRecordsProducerGroups, ProducerGroupRecordsProducerGroups.class);

		
		// Presentation only default values
		role = SelectHelper.getDefaultValue(getUserContext(), "RoleCode");
		setInitialized(true);	
	}

	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Pending Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Pending Events page. 
	 */
	@Override
	protected boolean isNavigationToPendingEventsSupported()
	{
		return true;
	}
	
	/**
	 * This method is used to indicate that this page supports 
	 * direct return navigation to the Error Events page.
	 * 
	 * @return A flag indicating that this page supports 
	 *         direct return navigation to the Error Events page. 
	 */
	@Override
	protected boolean isNavigationToErrorEventsSupported()
	{
		return true;
	}
	
	/**
	 * Gets the PolicyProducerChangeService business service.
	 * @return The service.
	 */
	public PolicyProducerChangeService getPolicyProducerChangeService()
	{
		return (PolicyProducerChangeService)getService("policyProducerChangeService");
	}

	/**
	 * Returns the WritingAgentChangeTransaction business object.
	 * @return the WritingAgentChangeTransaction business object.
	 * @see #setWritingAgentChangeTransaction
	 */
	public WritingAgentChangeTransaction getWritingAgentChangeTransaction()
	{
		return writingAgentChangeTransaction;
	}
	
	/**
	 * Sets the WritingAgentChangeTransaction business object.
	 * @param writingAgentChangeTransaction the new value for the WritingAgentChangeTransaction business object.
	 * @see #getWritingAgentChangeTransaction
	 */
	public void setWritingAgentChangeTransaction(WritingAgentChangeTransaction writingAgentChangeTransaction)
	{
		this.writingAgentChangeTransaction = writingAgentChangeTransaction;
	}

	/**
	 * Returns the ProducerGroupRecordsProducerGroups business object.
	 * @return the ProducerGroupRecordsProducerGroups business object.
	 * @see #setProducerGroupRecordsProducerGroups
	 */
	public ProducerGroupRecordsProducerGroups getProducerGroupRecordsProducerGroups()
	{
		return producerGroupRecordsProducerGroups;
	}
	
	/**
	 * Sets the ProducerGroupRecordsProducerGroups business object.
	 * @param producerGroupRecordsProducerGroups the new value for the ProducerGroupRecordsProducerGroups business object.
	 * @see #getProducerGroupRecordsProducerGroups
	 */
	public void setProducerGroupRecordsProducerGroups(ProducerGroupRecordsProducerGroups producerGroupRecordsProducerGroups)
	{
		this.producerGroupRecordsProducerGroups = producerGroupRecordsProducerGroups;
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
	 * Returns the RequestedFromHistory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RequestedFromHistory presentation only field.
	 * @see #setRequestedFromHistory
	 */
	public boolean getRequestedFromHistory()
	{
		return requestedFromHistory;
	}
		
	/**
	 * Sets the RequestedFromHistory presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RequestedFromHistory presentation only field.
	 * @see #getRequestedFromHistory
	 */
	public void setRequestedFromHistory(boolean value)
	{
		requestedFromHistory = value;
	}

	/**
	 * Returns the ProducerGp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProducerGp presentation only field.
	 * @see #setProducerGp
	 */
	public String getProducerGp()
	{
		return producerGp;
	}
		
	/**
	 * Sets the ProducerGp presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProducerGp presentation only field.
	 * @see #getProducerGp
	 */
	public void setProducerGp(String value)
	{
		producerGp = value;
	}

	/**
	 * Returns the RestrictAccount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the RestrictAccount presentation only field.
	 * @see #setRestrictAccount
	 */
	public boolean getRestrictAccount()
	{
		return restrictAccount;
	}
		
	/**
	 * Sets the RestrictAccount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the RestrictAccount presentation only field.
	 * @see #getRestrictAccount
	 */
	public void setRestrictAccount(boolean value)
	{
		restrictAccount = value;
	}

	/**
	 * Returns the OrigEffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OrigEffectiveDate presentation only field.
	 * @see #setOrigEffectiveDate
	 */
	public Date getOrigEffectiveDate()
	{
		return origEffectiveDate;
	}
		
	/**
	 * Sets the OrigEffectiveDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OrigEffectiveDate presentation only field.
	 * @see #getOrigEffectiveDate
	 */
	public void setOrigEffectiveDate(Date value)
	{
		origEffectiveDate = value;
	}

	/**
	 * Returns the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OriginatorCode presentation only field.
	 * @see #setOriginatorCode
	 */
	public String getOriginatorCode()
	{
		return originatorCode;
	}
		
	/**
	 * Sets the OriginatorCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OriginatorCode presentation only field.
	 * @see #getOriginatorCode
	 */
	public void setOriginatorCode(String value)
	{
		originatorCode = value;
	}

	/**
	 * Returns the ReverseEvent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReverseEvent presentation only field.
	 * @see #setReverseEvent
	 */
	public boolean getReverseEvent()
	{
		return reverseEvent;
	}
		
	/**
	 * Sets the ReverseEvent presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReverseEvent presentation only field.
	 * @see #getReverseEvent
	 */
	public void setReverseEvent(boolean value)
	{
		reverseEvent = value;
	}

	/**
	 * Returns the ProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProcessDate presentation only field.
	 * @see #setProcessDate
	 */
	public Date getProcessDate()
	{
		return processDate;
	}
		
	/**
	 * Sets the ProcessDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProcessDate presentation only field.
	 * @see #getProcessDate
	 */
	public void setProcessDate(Date value)
	{
		processDate = value;
	}

	/**
	 * Returns the CvBatchCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the CvBatchCode presentation only field.
	 * @see #setCvBatchCode
	 */
	public boolean getCvBatchCode()
	{
		return cvBatchCode;
	}
		
	/**
	 * Sets the CvBatchCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the CvBatchCode presentation only field.
	 * @see #getCvBatchCode
	 */
	public void setCvBatchCode(boolean value)
	{
		cvBatchCode = value;
	}

	/**
	 * Returns the Role presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Role presentation only field.
	 * @see #setRole
	 */
	public String getRole()
	{
		return role;
	}
		
	/**
	 * Sets the Role presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Role presentation only field.
	 * @see #getRole
	 */
	public void setRole(String value)
	{
		role = value;
	}

	/**
	 * Returns the DisplayOrigProducers_Pending presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DisplayOrigProducers_Pending presentation only field.
	 * @see #setDisplayOrigProducers_Pending
	 */
	public boolean getDisplayOrigProducers_Pending()
	{
		return displayOrigProducers_Pending;
	}
		
	/**
	 * Sets the DisplayOrigProducers_Pending presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DisplayOrigProducers_Pending presentation only field.
	 * @see #getDisplayOrigProducers_Pending
	 */
	public void setDisplayOrigProducers_Pending(boolean value)
	{
		displayOrigProducers_Pending = value;
	}

	/**
	 * Returns the ProdRecAgentId1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId1 presentation only field.
	 * @see #setProdRecAgentId1
	 */
	public String getProdRecAgentId1()
	{
		return prodRecAgentId1;
	}
		
	/**
	 * Sets the ProdRecAgentId1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId1 presentation only field.
	 * @see #getProdRecAgentId1
	 */
	public void setProdRecAgentId1(String value)
	{
		prodRecAgentId1 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile1 presentation only field.
	 * @see #setProdRecAgentProfile1
	 */
	public String getProdRecAgentProfile1()
	{
		return prodRecAgentProfile1;
	}
		
	/**
	 * Sets the ProdRecAgentProfile1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile1 presentation only field.
	 * @see #getProdRecAgentProfile1
	 */
	public void setProdRecAgentProfile1(String value)
	{
		prodRecAgentProfile1 = value;
	}

	/**
	 * Returns the ProdRecAgentName1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName1 presentation only field.
	 * @see #setProdRecAgentName1
	 */
	public String getProdRecAgentName1()
	{
		return prodRecAgentName1;
	}
		
	/**
	 * Sets the ProdRecAgentName1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName1 presentation only field.
	 * @see #getProdRecAgentName1
	 */
	public void setProdRecAgentName1(String value)
	{
		prodRecAgentName1 = value;
	}

	/**
	 * Returns the ProdRecCommSplit1st1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplit1st1 presentation only field.
	 * @see #setProdRecCommSplit1st1
	 */
	public Double getProdRecCommSplit1st1()
	{
		return prodRecCommSplit1st1;
	}
		
	/**
	 * Sets the ProdRecCommSplit1st1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplit1st1 presentation only field.
	 * @see #getProdRecCommSplit1st1
	 */
	public void setProdRecCommSplit1st1(Double value)
	{
		prodRecCommSplit1st1 = value;
	}

	/**
	 * Returns the ProdRecCommSplitRen1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplitRen1 presentation only field.
	 * @see #setProdRecCommSplitRen1
	 */
	public Double getProdRecCommSplitRen1()
	{
		return prodRecCommSplitRen1;
	}
		
	/**
	 * Sets the ProdRecCommSplitRen1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplitRen1 presentation only field.
	 * @see #getProdRecCommSplitRen1
	 */
	public void setProdRecCommSplitRen1(Double value)
	{
		prodRecCommSplitRen1 = value;
	}

	/**
	 * Returns the ProdRecProdSplit1st1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplit1st1 presentation only field.
	 * @see #setProdRecProdSplit1st1
	 */
	public Double getProdRecProdSplit1st1()
	{
		return prodRecProdSplit1st1;
	}
		
	/**
	 * Sets the ProdRecProdSplit1st1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplit1st1 presentation only field.
	 * @see #getProdRecProdSplit1st1
	 */
	public void setProdRecProdSplit1st1(Double value)
	{
		prodRecProdSplit1st1 = value;
	}

	/**
	 * Returns the ProdRecProdSplitRen1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplitRen1 presentation only field.
	 * @see #setProdRecProdSplitRen1
	 */
	public Double getProdRecProdSplitRen1()
	{
		return prodRecProdSplitRen1;
	}
		
	/**
	 * Sets the ProdRecProdSplitRen1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplitRen1 presentation only field.
	 * @see #getProdRecProdSplitRen1
	 */
	public void setProdRecProdSplitRen1(Double value)
	{
		prodRecProdSplitRen1 = value;
	}

	/**
	 * Returns the ReplaceHierarchy1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy1 presentation only field.
	 * @see #setReplaceHierarchy1
	 */
	public boolean getReplaceHierarchy1()
	{
		return replaceHierarchy1;
	}
		
	/**
	 * Sets the ReplaceHierarchy1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy1 presentation only field.
	 * @see #getReplaceHierarchy1
	 */
	public void setReplaceHierarchy1(boolean value)
	{
		replaceHierarchy1 = value;
	}

	/**
	 * Returns the ProdRecAgentId2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId2 presentation only field.
	 * @see #setProdRecAgentId2
	 */
	public String getProdRecAgentId2()
	{
		return prodRecAgentId2;
	}
		
	/**
	 * Sets the ProdRecAgentId2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId2 presentation only field.
	 * @see #getProdRecAgentId2
	 */
	public void setProdRecAgentId2(String value)
	{
		prodRecAgentId2 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile2 presentation only field.
	 * @see #setProdRecAgentProfile2
	 */
	public String getProdRecAgentProfile2()
	{
		return prodRecAgentProfile2;
	}
		
	/**
	 * Sets the ProdRecAgentProfile2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile2 presentation only field.
	 * @see #getProdRecAgentProfile2
	 */
	public void setProdRecAgentProfile2(String value)
	{
		prodRecAgentProfile2 = value;
	}

	/**
	 * Returns the ProdRecAgentName2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName2 presentation only field.
	 * @see #setProdRecAgentName2
	 */
	public String getProdRecAgentName2()
	{
		return prodRecAgentName2;
	}
		
	/**
	 * Sets the ProdRecAgentName2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName2 presentation only field.
	 * @see #getProdRecAgentName2
	 */
	public void setProdRecAgentName2(String value)
	{
		prodRecAgentName2 = value;
	}

	/**
	 * Returns the ProdRecCommSplit1st2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplit1st2 presentation only field.
	 * @see #setProdRecCommSplit1st2
	 */
	public Double getProdRecCommSplit1st2()
	{
		return prodRecCommSplit1st2;
	}
		
	/**
	 * Sets the ProdRecCommSplit1st2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplit1st2 presentation only field.
	 * @see #getProdRecCommSplit1st2
	 */
	public void setProdRecCommSplit1st2(Double value)
	{
		prodRecCommSplit1st2 = value;
	}

	/**
	 * Returns the ProdRecCommSplitRen2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplitRen2 presentation only field.
	 * @see #setProdRecCommSplitRen2
	 */
	public Double getProdRecCommSplitRen2()
	{
		return prodRecCommSplitRen2;
	}
		
	/**
	 * Sets the ProdRecCommSplitRen2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplitRen2 presentation only field.
	 * @see #getProdRecCommSplitRen2
	 */
	public void setProdRecCommSplitRen2(Double value)
	{
		prodRecCommSplitRen2 = value;
	}

	/**
	 * Returns the ProdRecProdSplit1st2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplit1st2 presentation only field.
	 * @see #setProdRecProdSplit1st2
	 */
	public Double getProdRecProdSplit1st2()
	{
		return prodRecProdSplit1st2;
	}
		
	/**
	 * Sets the ProdRecProdSplit1st2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplit1st2 presentation only field.
	 * @see #getProdRecProdSplit1st2
	 */
	public void setProdRecProdSplit1st2(Double value)
	{
		prodRecProdSplit1st2 = value;
	}

	/**
	 * Returns the ProdRecProdSplitRen2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplitRen2 presentation only field.
	 * @see #setProdRecProdSplitRen2
	 */
	public Double getProdRecProdSplitRen2()
	{
		return prodRecProdSplitRen2;
	}
		
	/**
	 * Sets the ProdRecProdSplitRen2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplitRen2 presentation only field.
	 * @see #getProdRecProdSplitRen2
	 */
	public void setProdRecProdSplitRen2(Double value)
	{
		prodRecProdSplitRen2 = value;
	}

	/**
	 * Returns the ReplaceHierarchy2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy2 presentation only field.
	 * @see #setReplaceHierarchy2
	 */
	public boolean getReplaceHierarchy2()
	{
		return replaceHierarchy2;
	}
		
	/**
	 * Sets the ReplaceHierarchy2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy2 presentation only field.
	 * @see #getReplaceHierarchy2
	 */
	public void setReplaceHierarchy2(boolean value)
	{
		replaceHierarchy2 = value;
	}

	/**
	 * Returns the ProdRecAgentId3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId3 presentation only field.
	 * @see #setProdRecAgentId3
	 */
	public String getProdRecAgentId3()
	{
		return prodRecAgentId3;
	}
		
	/**
	 * Sets the ProdRecAgentId3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId3 presentation only field.
	 * @see #getProdRecAgentId3
	 */
	public void setProdRecAgentId3(String value)
	{
		prodRecAgentId3 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile3 presentation only field.
	 * @see #setProdRecAgentProfile3
	 */
	public String getProdRecAgentProfile3()
	{
		return prodRecAgentProfile3;
	}
		
	/**
	 * Sets the ProdRecAgentProfile3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile3 presentation only field.
	 * @see #getProdRecAgentProfile3
	 */
	public void setProdRecAgentProfile3(String value)
	{
		prodRecAgentProfile3 = value;
	}

	/**
	 * Returns the ProdRecAgentName3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName3 presentation only field.
	 * @see #setProdRecAgentName3
	 */
	public String getProdRecAgentName3()
	{
		return prodRecAgentName3;
	}
		
	/**
	 * Sets the ProdRecAgentName3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName3 presentation only field.
	 * @see #getProdRecAgentName3
	 */
	public void setProdRecAgentName3(String value)
	{
		prodRecAgentName3 = value;
	}

	/**
	 * Returns the ProdRecCommSplit1st3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplit1st3 presentation only field.
	 * @see #setProdRecCommSplit1st3
	 */
	public Double getProdRecCommSplit1st3()
	{
		return prodRecCommSplit1st3;
	}
		
	/**
	 * Sets the ProdRecCommSplit1st3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplit1st3 presentation only field.
	 * @see #getProdRecCommSplit1st3
	 */
	public void setProdRecCommSplit1st3(Double value)
	{
		prodRecCommSplit1st3 = value;
	}

	/**
	 * Returns the ProdRecCommSplitRen3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplitRen3 presentation only field.
	 * @see #setProdRecCommSplitRen3
	 */
	public Double getProdRecCommSplitRen3()
	{
		return prodRecCommSplitRen3;
	}
		
	/**
	 * Sets the ProdRecCommSplitRen3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplitRen3 presentation only field.
	 * @see #getProdRecCommSplitRen3
	 */
	public void setProdRecCommSplitRen3(Double value)
	{
		prodRecCommSplitRen3 = value;
	}

	/**
	 * Returns the ProdRecProdSplit1st3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplit1st3 presentation only field.
	 * @see #setProdRecProdSplit1st3
	 */
	public Double getProdRecProdSplit1st3()
	{
		return prodRecProdSplit1st3;
	}
		
	/**
	 * Sets the ProdRecProdSplit1st3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplit1st3 presentation only field.
	 * @see #getProdRecProdSplit1st3
	 */
	public void setProdRecProdSplit1st3(Double value)
	{
		prodRecProdSplit1st3 = value;
	}

	/**
	 * Returns the ProdRecProdSplitRen3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplitRen3 presentation only field.
	 * @see #setProdRecProdSplitRen3
	 */
	public Double getProdRecProdSplitRen3()
	{
		return prodRecProdSplitRen3;
	}
		
	/**
	 * Sets the ProdRecProdSplitRen3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplitRen3 presentation only field.
	 * @see #getProdRecProdSplitRen3
	 */
	public void setProdRecProdSplitRen3(Double value)
	{
		prodRecProdSplitRen3 = value;
	}

	/**
	 * Returns the ReplaceHierarchy3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy3 presentation only field.
	 * @see #setReplaceHierarchy3
	 */
	public boolean getReplaceHierarchy3()
	{
		return replaceHierarchy3;
	}
		
	/**
	 * Sets the ReplaceHierarchy3 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy3 presentation only field.
	 * @see #getReplaceHierarchy3
	 */
	public void setReplaceHierarchy3(boolean value)
	{
		replaceHierarchy3 = value;
	}

	/**
	 * Returns the ProdRecAgentId4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId4 presentation only field.
	 * @see #setProdRecAgentId4
	 */
	public String getProdRecAgentId4()
	{
		return prodRecAgentId4;
	}
		
	/**
	 * Sets the ProdRecAgentId4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId4 presentation only field.
	 * @see #getProdRecAgentId4
	 */
	public void setProdRecAgentId4(String value)
	{
		prodRecAgentId4 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile4 presentation only field.
	 * @see #setProdRecAgentProfile4
	 */
	public String getProdRecAgentProfile4()
	{
		return prodRecAgentProfile4;
	}
		
	/**
	 * Sets the ProdRecAgentProfile4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile4 presentation only field.
	 * @see #getProdRecAgentProfile4
	 */
	public void setProdRecAgentProfile4(String value)
	{
		prodRecAgentProfile4 = value;
	}

	/**
	 * Returns the ProdRecAgentName4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName4 presentation only field.
	 * @see #setProdRecAgentName4
	 */
	public String getProdRecAgentName4()
	{
		return prodRecAgentName4;
	}
		
	/**
	 * Sets the ProdRecAgentName4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName4 presentation only field.
	 * @see #getProdRecAgentName4
	 */
	public void setProdRecAgentName4(String value)
	{
		prodRecAgentName4 = value;
	}

	/**
	 * Returns the ProdRecCommSplit1st4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplit1st4 presentation only field.
	 * @see #setProdRecCommSplit1st4
	 */
	public Double getProdRecCommSplit1st4()
	{
		return prodRecCommSplit1st4;
	}
		
	/**
	 * Sets the ProdRecCommSplit1st4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplit1st4 presentation only field.
	 * @see #getProdRecCommSplit1st4
	 */
	public void setProdRecCommSplit1st4(Double value)
	{
		prodRecCommSplit1st4 = value;
	}

	/**
	 * Returns the ProdRecCommSplitRen4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplitRen4 presentation only field.
	 * @see #setProdRecCommSplitRen4
	 */
	public Double getProdRecCommSplitRen4()
	{
		return prodRecCommSplitRen4;
	}
		
	/**
	 * Sets the ProdRecCommSplitRen4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplitRen4 presentation only field.
	 * @see #getProdRecCommSplitRen4
	 */
	public void setProdRecCommSplitRen4(Double value)
	{
		prodRecCommSplitRen4 = value;
	}

	/**
	 * Returns the ProdRecProdSplit1st4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplit1st4 presentation only field.
	 * @see #setProdRecProdSplit1st4
	 */
	public Double getProdRecProdSplit1st4()
	{
		return prodRecProdSplit1st4;
	}
		
	/**
	 * Sets the ProdRecProdSplit1st4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplit1st4 presentation only field.
	 * @see #getProdRecProdSplit1st4
	 */
	public void setProdRecProdSplit1st4(Double value)
	{
		prodRecProdSplit1st4 = value;
	}

	/**
	 * Returns the ProdRecProdSplitRen4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplitRen4 presentation only field.
	 * @see #setProdRecProdSplitRen4
	 */
	public Double getProdRecProdSplitRen4()
	{
		return prodRecProdSplitRen4;
	}
		
	/**
	 * Sets the ProdRecProdSplitRen4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplitRen4 presentation only field.
	 * @see #getProdRecProdSplitRen4
	 */
	public void setProdRecProdSplitRen4(Double value)
	{
		prodRecProdSplitRen4 = value;
	}

	/**
	 * Returns the ReplaceHierarchy4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy4 presentation only field.
	 * @see #setReplaceHierarchy4
	 */
	public boolean getReplaceHierarchy4()
	{
		return replaceHierarchy4;
	}
		
	/**
	 * Sets the ReplaceHierarchy4 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy4 presentation only field.
	 * @see #getReplaceHierarchy4
	 */
	public void setReplaceHierarchy4(boolean value)
	{
		replaceHierarchy4 = value;
	}

	/**
	 * Returns the ProdRecAgentId5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId5 presentation only field.
	 * @see #setProdRecAgentId5
	 */
	public String getProdRecAgentId5()
	{
		return prodRecAgentId5;
	}
		
	/**
	 * Sets the ProdRecAgentId5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId5 presentation only field.
	 * @see #getProdRecAgentId5
	 */
	public void setProdRecAgentId5(String value)
	{
		prodRecAgentId5 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile5 presentation only field.
	 * @see #setProdRecAgentProfile5
	 */
	public String getProdRecAgentProfile5()
	{
		return prodRecAgentProfile5;
	}
		
	/**
	 * Sets the ProdRecAgentProfile5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile5 presentation only field.
	 * @see #getProdRecAgentProfile5
	 */
	public void setProdRecAgentProfile5(String value)
	{
		prodRecAgentProfile5 = value;
	}

	/**
	 * Returns the ProdRecAgentName5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName5 presentation only field.
	 * @see #setProdRecAgentName5
	 */
	public String getProdRecAgentName5()
	{
		return prodRecAgentName5;
	}
		
	/**
	 * Sets the ProdRecAgentName5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName5 presentation only field.
	 * @see #getProdRecAgentName5
	 */
	public void setProdRecAgentName5(String value)
	{
		prodRecAgentName5 = value;
	}

	/**
	 * Returns the ProdRecCommSplit1st5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplit1st5 presentation only field.
	 * @see #setProdRecCommSplit1st5
	 */
	public Double getProdRecCommSplit1st5()
	{
		return prodRecCommSplit1st5;
	}
		
	/**
	 * Sets the ProdRecCommSplit1st5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplit1st5 presentation only field.
	 * @see #getProdRecCommSplit1st5
	 */
	public void setProdRecCommSplit1st5(Double value)
	{
		prodRecCommSplit1st5 = value;
	}

	/**
	 * Returns the ProdRecCommSplitRen5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplitRen5 presentation only field.
	 * @see #setProdRecCommSplitRen5
	 */
	public Double getProdRecCommSplitRen5()
	{
		return prodRecCommSplitRen5;
	}
		
	/**
	 * Sets the ProdRecCommSplitRen5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplitRen5 presentation only field.
	 * @see #getProdRecCommSplitRen5
	 */
	public void setProdRecCommSplitRen5(Double value)
	{
		prodRecCommSplitRen5 = value;
	}

	/**
	 * Returns the ProdRecProdSplit1st5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplit1st5 presentation only field.
	 * @see #setProdRecProdSplit1st5
	 */
	public Double getProdRecProdSplit1st5()
	{
		return prodRecProdSplit1st5;
	}
		
	/**
	 * Sets the ProdRecProdSplit1st5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplit1st5 presentation only field.
	 * @see #getProdRecProdSplit1st5
	 */
	public void setProdRecProdSplit1st5(Double value)
	{
		prodRecProdSplit1st5 = value;
	}

	/**
	 * Returns the ProdRecProdSplitRen5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplitRen5 presentation only field.
	 * @see #setProdRecProdSplitRen5
	 */
	public Double getProdRecProdSplitRen5()
	{
		return prodRecProdSplitRen5;
	}
		
	/**
	 * Sets the ProdRecProdSplitRen5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplitRen5 presentation only field.
	 * @see #getProdRecProdSplitRen5
	 */
	public void setProdRecProdSplitRen5(Double value)
	{
		prodRecProdSplitRen5 = value;
	}

	/**
	 * Returns the ReplaceHierarchy5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy5 presentation only field.
	 * @see #setReplaceHierarchy5
	 */
	public boolean getReplaceHierarchy5()
	{
		return replaceHierarchy5;
	}
		
	/**
	 * Sets the ReplaceHierarchy5 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy5 presentation only field.
	 * @see #getReplaceHierarchy5
	 */
	public void setReplaceHierarchy5(boolean value)
	{
		replaceHierarchy5 = value;
	}

	/**
	 * Returns the ProdRecAgentId6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId6 presentation only field.
	 * @see #setProdRecAgentId6
	 */
	public String getProdRecAgentId6()
	{
		return prodRecAgentId6;
	}
		
	/**
	 * Sets the ProdRecAgentId6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId6 presentation only field.
	 * @see #getProdRecAgentId6
	 */
	public void setProdRecAgentId6(String value)
	{
		prodRecAgentId6 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile6 presentation only field.
	 * @see #setProdRecAgentProfile6
	 */
	public String getProdRecAgentProfile6()
	{
		return prodRecAgentProfile6;
	}
		
	/**
	 * Sets the ProdRecAgentProfile6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile6 presentation only field.
	 * @see #getProdRecAgentProfile6
	 */
	public void setProdRecAgentProfile6(String value)
	{
		prodRecAgentProfile6 = value;
	}

	/**
	 * Returns the ProdRecAgentName6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName6 presentation only field.
	 * @see #setProdRecAgentName6
	 */
	public String getProdRecAgentName6()
	{
		return prodRecAgentName6;
	}
		
	/**
	 * Sets the ProdRecAgentName6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName6 presentation only field.
	 * @see #getProdRecAgentName6
	 */
	public void setProdRecAgentName6(String value)
	{
		prodRecAgentName6 = value;
	}

	/**
	 * Returns the ProdRecCommSplit1st6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplit1st6 presentation only field.
	 * @see #setProdRecCommSplit1st6
	 */
	public Double getProdRecCommSplit1st6()
	{
		return prodRecCommSplit1st6;
	}
		
	/**
	 * Sets the ProdRecCommSplit1st6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplit1st6 presentation only field.
	 * @see #getProdRecCommSplit1st6
	 */
	public void setProdRecCommSplit1st6(Double value)
	{
		prodRecCommSplit1st6 = value;
	}

	/**
	 * Returns the ProdRecCommSplitRen6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplitRen6 presentation only field.
	 * @see #setProdRecCommSplitRen6
	 */
	public Double getProdRecCommSplitRen6()
	{
		return prodRecCommSplitRen6;
	}
		
	/**
	 * Sets the ProdRecCommSplitRen6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplitRen6 presentation only field.
	 * @see #getProdRecCommSplitRen6
	 */
	public void setProdRecCommSplitRen6(Double value)
	{
		prodRecCommSplitRen6 = value;
	}

	/**
	 * Returns the ProdRecProdSplit1st6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplit1st6 presentation only field.
	 * @see #setProdRecProdSplit1st6
	 */
	public Double getProdRecProdSplit1st6()
	{
		return prodRecProdSplit1st6;
	}
		
	/**
	 * Sets the ProdRecProdSplit1st6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplit1st6 presentation only field.
	 * @see #getProdRecProdSplit1st6
	 */
	public void setProdRecProdSplit1st6(Double value)
	{
		prodRecProdSplit1st6 = value;
	}

	/**
	 * Returns the ProdRecProdSplitRen6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplitRen6 presentation only field.
	 * @see #setProdRecProdSplitRen6
	 */
	public Double getProdRecProdSplitRen6()
	{
		return prodRecProdSplitRen6;
	}
		
	/**
	 * Sets the ProdRecProdSplitRen6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplitRen6 presentation only field.
	 * @see #getProdRecProdSplitRen6
	 */
	public void setProdRecProdSplitRen6(Double value)
	{
		prodRecProdSplitRen6 = value;
	}

	/**
	 * Returns the ReplaceHierarchy6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy6 presentation only field.
	 * @see #setReplaceHierarchy6
	 */
	public boolean getReplaceHierarchy6()
	{
		return replaceHierarchy6;
	}
		
	/**
	 * Sets the ReplaceHierarchy6 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy6 presentation only field.
	 * @see #getReplaceHierarchy6
	 */
	public void setReplaceHierarchy6(boolean value)
	{
		replaceHierarchy6 = value;
	}

	/**
	 * Returns the ProdRecAgentId7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId7 presentation only field.
	 * @see #setProdRecAgentId7
	 */
	public String getProdRecAgentId7()
	{
		return prodRecAgentId7;
	}
		
	/**
	 * Sets the ProdRecAgentId7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId7 presentation only field.
	 * @see #getProdRecAgentId7
	 */
	public void setProdRecAgentId7(String value)
	{
		prodRecAgentId7 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile7 presentation only field.
	 * @see #setProdRecAgentProfile7
	 */
	public String getProdRecAgentProfile7()
	{
		return prodRecAgentProfile7;
	}
		
	/**
	 * Sets the ProdRecAgentProfile7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile7 presentation only field.
	 * @see #getProdRecAgentProfile7
	 */
	public void setProdRecAgentProfile7(String value)
	{
		prodRecAgentProfile7 = value;
	}

	/**
	 * Returns the ProdRecAgentName7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName7 presentation only field.
	 * @see #setProdRecAgentName7
	 */
	public String getProdRecAgentName7()
	{
		return prodRecAgentName7;
	}
		
	/**
	 * Sets the ProdRecAgentName7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName7 presentation only field.
	 * @see #getProdRecAgentName7
	 */
	public void setProdRecAgentName7(String value)
	{
		prodRecAgentName7 = value;
	}

	/**
	 * Returns the ProdRecCommSplit1st7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplit1st7 presentation only field.
	 * @see #setProdRecCommSplit1st7
	 */
	public Double getProdRecCommSplit1st7()
	{
		return prodRecCommSplit1st7;
	}
		
	/**
	 * Sets the ProdRecCommSplit1st7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplit1st7 presentation only field.
	 * @see #getProdRecCommSplit1st7
	 */
	public void setProdRecCommSplit1st7(Double value)
	{
		prodRecCommSplit1st7 = value;
	}

	/**
	 * Returns the ProdRecCommSplitRen7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplitRen7 presentation only field.
	 * @see #setProdRecCommSplitRen7
	 */
	public Double getProdRecCommSplitRen7()
	{
		return prodRecCommSplitRen7;
	}
		
	/**
	 * Sets the ProdRecCommSplitRen7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplitRen7 presentation only field.
	 * @see #getProdRecCommSplitRen7
	 */
	public void setProdRecCommSplitRen7(Double value)
	{
		prodRecCommSplitRen7 = value;
	}

	/**
	 * Returns the ProdRecProdSplit1st7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplit1st7 presentation only field.
	 * @see #setProdRecProdSplit1st7
	 */
	public Double getProdRecProdSplit1st7()
	{
		return prodRecProdSplit1st7;
	}
		
	/**
	 * Sets the ProdRecProdSplit1st7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplit1st7 presentation only field.
	 * @see #getProdRecProdSplit1st7
	 */
	public void setProdRecProdSplit1st7(Double value)
	{
		prodRecProdSplit1st7 = value;
	}

	/**
	 * Returns the ProdRecProdSplitRen7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplitRen7 presentation only field.
	 * @see #setProdRecProdSplitRen7
	 */
	public Double getProdRecProdSplitRen7()
	{
		return prodRecProdSplitRen7;
	}
		
	/**
	 * Sets the ProdRecProdSplitRen7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplitRen7 presentation only field.
	 * @see #getProdRecProdSplitRen7
	 */
	public void setProdRecProdSplitRen7(Double value)
	{
		prodRecProdSplitRen7 = value;
	}

	/**
	 * Returns the ReplaceHierarchy7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy7 presentation only field.
	 * @see #setReplaceHierarchy7
	 */
	public boolean getReplaceHierarchy7()
	{
		return replaceHierarchy7;
	}
		
	/**
	 * Sets the ReplaceHierarchy7 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy7 presentation only field.
	 * @see #getReplaceHierarchy7
	 */
	public void setReplaceHierarchy7(boolean value)
	{
		replaceHierarchy7 = value;
	}

	/**
	 * Returns the ProdRecAgentId8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId8 presentation only field.
	 * @see #setProdRecAgentId8
	 */
	public String getProdRecAgentId8()
	{
		return prodRecAgentId8;
	}
		
	/**
	 * Sets the ProdRecAgentId8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId8 presentation only field.
	 * @see #getProdRecAgentId8
	 */
	public void setProdRecAgentId8(String value)
	{
		prodRecAgentId8 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile8 presentation only field.
	 * @see #setProdRecAgentProfile8
	 */
	public String getProdRecAgentProfile8()
	{
		return prodRecAgentProfile8;
	}
		
	/**
	 * Sets the ProdRecAgentProfile8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile8 presentation only field.
	 * @see #getProdRecAgentProfile8
	 */
	public void setProdRecAgentProfile8(String value)
	{
		prodRecAgentProfile8 = value;
	}

	/**
	 * Returns the ProdRecAgentName8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName8 presentation only field.
	 * @see #setProdRecAgentName8
	 */
	public String getProdRecAgentName8()
	{
		return prodRecAgentName8;
	}
		
	/**
	 * Sets the ProdRecAgentName8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName8 presentation only field.
	 * @see #getProdRecAgentName8
	 */
	public void setProdRecAgentName8(String value)
	{
		prodRecAgentName8 = value;
	}

	/**
	 * Returns the ProdRecCommSplit1st8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplit1st8 presentation only field.
	 * @see #setProdRecCommSplit1st8
	 */
	public Double getProdRecCommSplit1st8()
	{
		return prodRecCommSplit1st8;
	}
		
	/**
	 * Sets the ProdRecCommSplit1st8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplit1st8 presentation only field.
	 * @see #getProdRecCommSplit1st8
	 */
	public void setProdRecCommSplit1st8(Double value)
	{
		prodRecCommSplit1st8 = value;
	}

	/**
	 * Returns the ProdRecCommSplitRen8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplitRen8 presentation only field.
	 * @see #setProdRecCommSplitRen8
	 */
	public Double getProdRecCommSplitRen8()
	{
		return prodRecCommSplitRen8;
	}
		
	/**
	 * Sets the ProdRecCommSplitRen8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplitRen8 presentation only field.
	 * @see #getProdRecCommSplitRen8
	 */
	public void setProdRecCommSplitRen8(Double value)
	{
		prodRecCommSplitRen8 = value;
	}

	/**
	 * Returns the ProdRecProdSplit1st8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplit1st8 presentation only field.
	 * @see #setProdRecProdSplit1st8
	 */
	public Double getProdRecProdSplit1st8()
	{
		return prodRecProdSplit1st8;
	}
		
	/**
	 * Sets the ProdRecProdSplit1st8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplit1st8 presentation only field.
	 * @see #getProdRecProdSplit1st8
	 */
	public void setProdRecProdSplit1st8(Double value)
	{
		prodRecProdSplit1st8 = value;
	}

	/**
	 * Returns the ProdRecProdSplitRen8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplitRen8 presentation only field.
	 * @see #setProdRecProdSplitRen8
	 */
	public Double getProdRecProdSplitRen8()
	{
		return prodRecProdSplitRen8;
	}
		
	/**
	 * Sets the ProdRecProdSplitRen8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplitRen8 presentation only field.
	 * @see #getProdRecProdSplitRen8
	 */
	public void setProdRecProdSplitRen8(Double value)
	{
		prodRecProdSplitRen8 = value;
	}

	/**
	 * Returns the ReplaceHierarchy8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy8 presentation only field.
	 * @see #setReplaceHierarchy8
	 */
	public boolean getReplaceHierarchy8()
	{
		return replaceHierarchy8;
	}
		
	/**
	 * Sets the ReplaceHierarchy8 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy8 presentation only field.
	 * @see #getReplaceHierarchy8
	 */
	public void setReplaceHierarchy8(boolean value)
	{
		replaceHierarchy8 = value;
	}

	/**
	 * Returns the ProdRecAgentId9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId9 presentation only field.
	 * @see #setProdRecAgentId9
	 */
	public String getProdRecAgentId9()
	{
		return prodRecAgentId9;
	}
		
	/**
	 * Sets the ProdRecAgentId9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId9 presentation only field.
	 * @see #getProdRecAgentId9
	 */
	public void setProdRecAgentId9(String value)
	{
		prodRecAgentId9 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile9 presentation only field.
	 * @see #setProdRecAgentProfile9
	 */
	public String getProdRecAgentProfile9()
	{
		return prodRecAgentProfile9;
	}
		
	/**
	 * Sets the ProdRecAgentProfile9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile9 presentation only field.
	 * @see #getProdRecAgentProfile9
	 */
	public void setProdRecAgentProfile9(String value)
	{
		prodRecAgentProfile9 = value;
	}

	/**
	 * Returns the ProdRecAgentName9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName9 presentation only field.
	 * @see #setProdRecAgentName9
	 */
	public String getProdRecAgentName9()
	{
		return prodRecAgentName9;
	}
		
	/**
	 * Sets the ProdRecAgentName9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName9 presentation only field.
	 * @see #getProdRecAgentName9
	 */
	public void setProdRecAgentName9(String value)
	{
		prodRecAgentName9 = value;
	}

	/**
	 * Returns the ProdRecCommSplit1st9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplit1st9 presentation only field.
	 * @see #setProdRecCommSplit1st9
	 */
	public Double getProdRecCommSplit1st9()
	{
		return prodRecCommSplit1st9;
	}
		
	/**
	 * Sets the ProdRecCommSplit1st9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplit1st9 presentation only field.
	 * @see #getProdRecCommSplit1st9
	 */
	public void setProdRecCommSplit1st9(Double value)
	{
		prodRecCommSplit1st9 = value;
	}

	/**
	 * Returns the ProdRecCommSplitRen9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplitRen9 presentation only field.
	 * @see #setProdRecCommSplitRen9
	 */
	public Double getProdRecCommSplitRen9()
	{
		return prodRecCommSplitRen9;
	}
		
	/**
	 * Sets the ProdRecCommSplitRen9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplitRen9 presentation only field.
	 * @see #getProdRecCommSplitRen9
	 */
	public void setProdRecCommSplitRen9(Double value)
	{
		prodRecCommSplitRen9 = value;
	}

	/**
	 * Returns the ProdRecProdSplit1st9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplit1st9 presentation only field.
	 * @see #setProdRecProdSplit1st9
	 */
	public Double getProdRecProdSplit1st9()
	{
		return prodRecProdSplit1st9;
	}
		
	/**
	 * Sets the ProdRecProdSplit1st9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplit1st9 presentation only field.
	 * @see #getProdRecProdSplit1st9
	 */
	public void setProdRecProdSplit1st9(Double value)
	{
		prodRecProdSplit1st9 = value;
	}

	/**
	 * Returns the ProdRecProdSplitRen9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplitRen9 presentation only field.
	 * @see #setProdRecProdSplitRen9
	 */
	public Double getProdRecProdSplitRen9()
	{
		return prodRecProdSplitRen9;
	}
		
	/**
	 * Sets the ProdRecProdSplitRen9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplitRen9 presentation only field.
	 * @see #getProdRecProdSplitRen9
	 */
	public void setProdRecProdSplitRen9(Double value)
	{
		prodRecProdSplitRen9 = value;
	}

	/**
	 * Returns the ReplaceHierarchy9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy9 presentation only field.
	 * @see #setReplaceHierarchy9
	 */
	public boolean getReplaceHierarchy9()
	{
		return replaceHierarchy9;
	}
		
	/**
	 * Sets the ReplaceHierarchy9 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy9 presentation only field.
	 * @see #getReplaceHierarchy9
	 */
	public void setReplaceHierarchy9(boolean value)
	{
		replaceHierarchy9 = value;
	}

	/**
	 * Returns the ProdRecAgentId10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentId10 presentation only field.
	 * @see #setProdRecAgentId10
	 */
	public String getProdRecAgentId10()
	{
		return prodRecAgentId10;
	}
		
	/**
	 * Sets the ProdRecAgentId10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentId10 presentation only field.
	 * @see #getProdRecAgentId10
	 */
	public void setProdRecAgentId10(String value)
	{
		prodRecAgentId10 = value;
	}

	/**
	 * Returns the ProdRecAgentProfile10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentProfile10 presentation only field.
	 * @see #setProdRecAgentProfile10
	 */
	public String getProdRecAgentProfile10()
	{
		return prodRecAgentProfile10;
	}
		
	/**
	 * Sets the ProdRecAgentProfile10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentProfile10 presentation only field.
	 * @see #getProdRecAgentProfile10
	 */
	public void setProdRecAgentProfile10(String value)
	{
		prodRecAgentProfile10 = value;
	}

	/**
	 * Returns the ProdRecAgentName10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecAgentName10 presentation only field.
	 * @see #setProdRecAgentName10
	 */
	public String getProdRecAgentName10()
	{
		return prodRecAgentName10;
	}
		
	/**
	 * Sets the ProdRecAgentName10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecAgentName10 presentation only field.
	 * @see #getProdRecAgentName10
	 */
	public void setProdRecAgentName10(String value)
	{
		prodRecAgentName10 = value;
	}

	/**
	 * Returns the ProdRecCommSplit1st10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplit1st10 presentation only field.
	 * @see #setProdRecCommSplit1st10
	 */
	public Double getProdRecCommSplit1st10()
	{
		return prodRecCommSplit1st10;
	}
		
	/**
	 * Sets the ProdRecCommSplit1st10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplit1st10 presentation only field.
	 * @see #getProdRecCommSplit1st10
	 */
	public void setProdRecCommSplit1st10(Double value)
	{
		prodRecCommSplit1st10 = value;
	}

	/**
	 * Returns the ProdRecCommSplitRen10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplitRen10 presentation only field.
	 * @see #setProdRecCommSplitRen10
	 */
	public Double getProdRecCommSplitRen10()
	{
		return prodRecCommSplitRen10;
	}
		
	/**
	 * Sets the ProdRecCommSplitRen10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplitRen10 presentation only field.
	 * @see #getProdRecCommSplitRen10
	 */
	public void setProdRecCommSplitRen10(Double value)
	{
		prodRecCommSplitRen10 = value;
	}

	/**
	 * Returns the ProdRecProdSplit1st10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplit1st10 presentation only field.
	 * @see #setProdRecProdSplit1st10
	 */
	public Double getProdRecProdSplit1st10()
	{
		return prodRecProdSplit1st10;
	}
		
	/**
	 * Sets the ProdRecProdSplit1st10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplit1st10 presentation only field.
	 * @see #getProdRecProdSplit1st10
	 */
	public void setProdRecProdSplit1st10(Double value)
	{
		prodRecProdSplit1st10 = value;
	}

	/**
	 * Returns the ProdRecProdSplitRen10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplitRen10 presentation only field.
	 * @see #setProdRecProdSplitRen10
	 */
	public Double getProdRecProdSplitRen10()
	{
		return prodRecProdSplitRen10;
	}
		
	/**
	 * Sets the ProdRecProdSplitRen10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplitRen10 presentation only field.
	 * @see #getProdRecProdSplitRen10
	 */
	public void setProdRecProdSplitRen10(Double value)
	{
		prodRecProdSplitRen10 = value;
	}

	/**
	 * Returns the ReplaceHierarchy10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ReplaceHierarchy10 presentation only field.
	 * @see #setReplaceHierarchy10
	 */
	public boolean getReplaceHierarchy10()
	{
		return replaceHierarchy10;
	}
		
	/**
	 * Sets the ReplaceHierarchy10 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ReplaceHierarchy10 presentation only field.
	 * @see #getReplaceHierarchy10
	 */
	public void setReplaceHierarchy10(boolean value)
	{
		replaceHierarchy10 = value;
	}

	/**
	 * Returns the ProdRecCommSplit1st_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplit1st_Total presentation only field.
	 * @see #setProdRecCommSplit1st_Total
	 */
	public Double getProdRecCommSplit1st_Total()
	{
		return prodRecCommSplit1st_Total;
	}
		
	/**
	 * Sets the ProdRecCommSplit1st_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplit1st_Total presentation only field.
	 * @see #getProdRecCommSplit1st_Total
	 */
	public void setProdRecCommSplit1st_Total(Double value)
	{
		prodRecCommSplit1st_Total = value;
	}

	/**
	 * Returns the ProdRecCommSplitRen_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecCommSplitRen_Total presentation only field.
	 * @see #setProdRecCommSplitRen_Total
	 */
	public Double getProdRecCommSplitRen_Total()
	{
		return prodRecCommSplitRen_Total;
	}
		
	/**
	 * Sets the ProdRecCommSplitRen_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecCommSplitRen_Total presentation only field.
	 * @see #getProdRecCommSplitRen_Total
	 */
	public void setProdRecCommSplitRen_Total(Double value)
	{
		prodRecCommSplitRen_Total = value;
	}

	/**
	 * Returns the ProdRecProdSplit1st_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplit1st_Total presentation only field.
	 * @see #setProdRecProdSplit1st_Total
	 */
	public Double getProdRecProdSplit1st_Total()
	{
		return prodRecProdSplit1st_Total;
	}
		
	/**
	 * Sets the ProdRecProdSplit1st_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplit1st_Total presentation only field.
	 * @see #getProdRecProdSplit1st_Total
	 */
	public void setProdRecProdSplit1st_Total(Double value)
	{
		prodRecProdSplit1st_Total = value;
	}

	/**
	 * Returns the ProdRecProdSplitRen_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ProdRecProdSplitRen_Total presentation only field.
	 * @see #setProdRecProdSplitRen_Total
	 */
	public Double getProdRecProdSplitRen_Total()
	{
		return prodRecProdSplitRen_Total;
	}
		
	/**
	 * Sets the ProdRecProdSplitRen_Total presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ProdRecProdSplitRen_Total presentation only field.
	 * @see #getProdRecProdSplitRen_Total
	 */
	public void setProdRecProdSplitRen_Total(Double value)
	{
		prodRecProdSplitRen_Total = value;
	}



	/**
	 * Selected rows for producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	private String producerGroupRecordsProducerGroupsProducerRecordSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProducerGroupRecordsProducerGroupsProducerRecord table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProducerGroupRecordsProducerGroupsProducerRecordSelectedRows
	 */
	public String getProducerGroupRecordsProducerGroupsProducerRecordSelectedRows()
	{
		return producerGroupRecordsProducerGroupsProducerRecordSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void producerGroupRecordsProducerGroupsProducerRecordClearSelectedRows(ActionEvent e)	
	{
		producerGroupRecordsProducerGroupsProducerRecordSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProducerGroupRecordsProducerGroupsProducerRecord table. 
	 * @param value the new selected rows.
	 * @see #getProducerGroupRecordsProducerGroupsProducerRecordSelectedRows
	 */
	public void setProducerGroupRecordsProducerGroupsProducerRecordSelectedRows(String value)
	{
		producerGroupRecordsProducerGroupsProducerRecordSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table producerGroupRecordsProducerGroupsProducerRecord.
	 * @return the selected object from table producerGroupRecordsProducerGroupsProducerRecord.
	 */
	protected ProducerGroupRecordsProducerGroupsProducerRecord getProducerGroupRecordsProducerGroupsProducerRecordSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProducerGroupRecordsProducerGroupsProducerRecordSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProducerGroupRecordsProducerGroupsProducerRecord)producerGroupRecordsProducerGroupsProducerRecordTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable producerGroupRecordsProducerGroupsProducerRecordData;
    
    public HtmlDataTable getProducerGroupRecordsProducerGroupsProducerRecordData()
    {
        return producerGroupRecordsProducerGroupsProducerRecordData;
    }
    
    public void setProducerGroupRecordsProducerGroupsProducerRecordData(HtmlDataTable producerGroupRecordsProducerGroupsProducerRecordData)
    {
        this.producerGroupRecordsProducerGroupsProducerRecordData = producerGroupRecordsProducerGroupsProducerRecordData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void producerGroupRecordsProducerGroupsProducerRecordDataClearSelectedPage()
    {
    	if (producerGroupRecordsProducerGroupsProducerRecordData != null)
    	producerGroupRecordsProducerGroupsProducerRecordData.setFirst(0);
    }
    
    private transient HtmlDataScroller producerGroupRecordsProducerGroupsProducerRecordDataScroller;
    
    public HtmlDataScroller getProducerGroupRecordsProducerGroupsProducerRecordDataScroller()
    {
        return producerGroupRecordsProducerGroupsProducerRecordDataScroller;
    }
    
    public void setProducerGroupRecordsProducerGroupsProducerRecordDataScroller(HtmlDataScroller producerGroupRecordsProducerGroupsProducerRecordDataScroller)
    {
        this.producerGroupRecordsProducerGroupsProducerRecordDataScroller = producerGroupRecordsProducerGroupsProducerRecordDataScroller;
    }
    
    /**
     *	Set the ProducerGroupRecordsProducerGroupsProducerRecordDataScroller to the last page.
     */
    public void setProducerGroupRecordsProducerGroupsProducerRecordDataScrollerToLastPage()
    {
		int rows = producerGroupRecordsProducerGroupsProducerRecordDataScroller.getRows();
		int pageCount = producerGroupRecordsProducerGroupsProducerRecordDataScroller.getPageCount();
		producerGroupRecordsProducerGroupsProducerRecordData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	protected SortHelper producerGroupRecordsProducerGroupsProducerRecordSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProducerGroupRecordsProducerGroupsProducerRecord table.
	 * @return the SortHelper object for the ProducerGroupRecordsProducerGroupsProducerRecord table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProducerGroupRecordsProducerGroupsProducerRecordSorter()
	{
		return producerGroupRecordsProducerGroupsProducerRecordSorter;
	}
	
	/**
	 * Data model for producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	protected List producerGroupRecordsProducerGroupsProducerRecordTableModel = null;

    /**
	 * Returns the data model for the producerGroupRecordsProducerGroupsProducerRecord table.
	 * @return the data model for the producerGroupRecordsProducerGroupsProducerRecord table.
	 */
	public List getProducerGroupRecordsProducerGroupsProducerRecordTableModel()
	{	
		List valuesBO = getProducerGroupRecordsProducerGroups().getProducerGroupRecordsProducerGroupsProducerRecord();

		// Build a new list so sorting doesn't affect business object.
		producerGroupRecordsProducerGroupsProducerRecordTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			producerGroupRecordsProducerGroupsProducerRecordTableModel.add(valuesBO.get(i));
		}

		// Sort list
		producerGroupRecordsProducerGroupsProducerRecordSorter.sort(producerGroupRecordsProducerGroupsProducerRecordTableModel);

		return producerGroupRecordsProducerGroupsProducerRecordTableModel;
	}
	

	/**
	 * Build list of choices for role.
	 * @return the list of choices.
	 */
	public List<SelectItem> getRoleOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "RoleCode");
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
     * Callback that can be overridden to perform special
     * processing after a successful event.
     *
     * @exception BusinessException Thrown if a failure occurs 
     *            during processing. 
     */
    @Override
    protected void onSuccessfulEvent() 
        throws BusinessException
    {
        super.onSuccessfulEvent();

        PPlusSessionData sessionData = (PPlusSessionData) getSessionData();
        PPlusNavigationHistory navigationHistory = sessionData.getNavigationHistory();

        if (navigationHistory.isReturnToPendingEventsApplicable())
		{
			PendingEventsCustomBackingBean pendingEventsBean = (PendingEventsCustomBackingBean) FacesUtils.getManagedBean("PendingEventsBackingBean");
			if (pendingEventsBean != null)
				pendingEventsBean.scheduleEventListRefresh();
		}

        if (navigationHistory.isReturnToErrorEventsApplicable())
		{
			ErrorEventsCustomBackingBean errorEventsBean = (ErrorEventsCustomBackingBean) FacesUtils.getManagedBean("ErrorEventsBackingBean");
			if (errorEventsBean != null)
				errorEventsBean.scheduleEventListRefresh();
		}
    }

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