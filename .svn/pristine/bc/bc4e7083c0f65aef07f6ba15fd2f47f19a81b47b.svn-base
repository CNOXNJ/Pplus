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
import com.csc.fsg.life.pplus.arch.bo.ProdfaModel;
import com.csc.fsg.life.pplus.arch.bo.ProdfacompfaModel;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonal;
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalPayInformation;




/**
 * Basic backing bean for the ProducerAccounts event.
 */
public class ProducerAccountsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.financial.accounts";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** ProdfaModel Business Object. */
	protected ProdfaModel prodfaModel;
	
	/** AgentPersonal Business Object. */
	protected AgentPersonal agentPersonal;
	
	/** AgentPersonalPayInformation Business Object. */
	protected AgentPersonalPayInformation agentPersonalPayInformation;
	
	/** List supporting table for object ProdfacompfaModel. */
	protected List prodfacompfaModel = new ArrayList();

	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property addAccountId. */
	protected String addAccountId;

	/** Non-Business Object field for property acctAbrevDescrip. */
	protected String acctAbrevDescrip;

	/** Non-Business Object field for property payoffType1. */
	protected String payoffType1;

	/** Non-Business Object field for property interestRateCode1. */
	protected String interestRateCode1;

	/** Non-Business Object field for property frequencyCode1. */
	protected String frequencyCode1;

	/** Non-Business Object field for property payoffDefinition1. */
	protected String payoffDefinition1;

	/** Non-Business Object field for property payoffRule1. */
	protected String payoffRule1;

	/** Non-Business Object field for property payoffType2. */
	protected String payoffType2;

	/** Non-Business Object field for property interestRateCode2. */
	protected String interestRateCode2;

	/** Non-Business Object field for property frequencyCode2. */
	protected String frequencyCode2;

	/** Non-Business Object field for property payoffDefinition2. */
	protected String payoffDefinition2;

	/** Non-Business Object field for property payoffRule2. */
	protected String payoffRule2;

	/** Non-Business Object field for property deferralType. */
	protected String deferralType;

	/** Non-Business Object field for property interestRateCode. */
	protected String interestRateCode;

	/** Non-Business Object field for property frequencyCode. */
	protected String frequencyCode;

	/** Non-Business Object field for property deferralDefinition. */
	protected String deferralDefinition;

	/** Non-Business Object field for property advanceInterestRateCode. */
	protected String advanceInterestRateCode;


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
		
		prodfaModel = (ProdfaModel)initObject(prodfaModel, ProdfaModel.class);
		agentPersonal = (AgentPersonal)initObject(agentPersonal, AgentPersonal.class);
		agentPersonalPayInformation = (AgentPersonalPayInformation)initObject(agentPersonalPayInformation, AgentPersonalPayInformation.class);

		
		// Presentation only default values
		payoffType1 = SelectHelper.getDefaultValue(getUserContext(), "PayoffType");
		interestRateCode1 = SelectHelper.getDefaultValue(getUserContext(), "InterestRateCode");
		frequencyCode1 = SelectHelper.getDefaultValue(getUserContext(), "FrequencyCode");
		payoffDefinition1 = SelectHelper.getDefaultValue(getUserContext(), "PayoffDefinition");
		payoffRule1 = SelectHelper.getDefaultValue(getUserContext(), "DeductionRule");
		payoffType2 = SelectHelper.getDefaultValue(getUserContext(), "PayoffType");
		interestRateCode2 = SelectHelper.getDefaultValue(getUserContext(), "InterestRateCode");
		frequencyCode2 = SelectHelper.getDefaultValue(getUserContext(), "FrequencyCode");
		payoffDefinition2 = SelectHelper.getDefaultValue(getUserContext(), "PayoffDefinition");
		payoffRule2 = SelectHelper.getDefaultValue(getUserContext(), "DeductionRule");
		deferralType = SelectHelper.getDefaultValue(getUserContext(), "PayoffType");
		interestRateCode = SelectHelper.getDefaultValue(getUserContext(), "InterestRateCode");
		frequencyCode = SelectHelper.getDefaultValue(getUserContext(), "FrequencyCode");
		deferralDefinition = SelectHelper.getDefaultValue(getUserContext(), "PayoffDefinition");
		advanceInterestRateCode = SelectHelper.getDefaultValue(getUserContext(), "InterestRateCode");
		setInitialized(true);	
	}


	/**
	 * Returns the ProdfaModel business object.
	 * @return the ProdfaModel business object.
	 * @see #setProdfaModel
	 */
	public ProdfaModel getProdfaModel()
	{
		return prodfaModel;
	}
	
	/**
	 * Sets the ProdfaModel business object.
	 * @param prodfaModel the new value for the ProdfaModel business object.
	 * @see #getProdfaModel
	 */
	public void setProdfaModel(ProdfaModel prodfaModel)
	{
		this.prodfaModel = prodfaModel;
	}

	/**
	 * Returns the AgentPersonal business object.
	 * @return the AgentPersonal business object.
	 * @see #setAgentPersonal
	 */
	public AgentPersonal getAgentPersonal()
	{
		return agentPersonal;
	}
	
	/**
	 * Sets the AgentPersonal business object.
	 * @param agentPersonal the new value for the AgentPersonal business object.
	 * @see #getAgentPersonal
	 */
	public void setAgentPersonal(AgentPersonal agentPersonal)
	{
		this.agentPersonal = agentPersonal;
	}

	/**
	 * Returns the AgentPersonalPayInformation business object.
	 * @return the AgentPersonalPayInformation business object.
	 * @see #setAgentPersonalPayInformation
	 */
	public AgentPersonalPayInformation getAgentPersonalPayInformation()
	{
		return agentPersonalPayInformation;
	}
	
	/**
	 * Sets the AgentPersonalPayInformation business object.
	 * @param agentPersonalPayInformation the new value for the AgentPersonalPayInformation business object.
	 * @see #getAgentPersonalPayInformation
	 */
	public void setAgentPersonalPayInformation(AgentPersonalPayInformation agentPersonalPayInformation)
	{
		this.agentPersonalPayInformation = agentPersonalPayInformation;
	}

	/**
	 * Returns the list of ProdfacompfaModel objects. 
	 * @return the list of ProdfacompfaModel objects. 
	 */
	public List getProdfacompfaModel()
	{
		return prodfacompfaModel;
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
	 * Returns the AddAccountId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AddAccountId presentation only field.
	 * @see #setAddAccountId
	 */
	public String getAddAccountId()
	{
		return addAccountId;
	}
		
	/**
	 * Sets the AddAccountId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AddAccountId presentation only field.
	 * @see #getAddAccountId
	 */
	public void setAddAccountId(String value)
	{
		addAccountId = value;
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
	 * Returns the PayoffType1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayoffType1 presentation only field.
	 * @see #setPayoffType1
	 */
	public String getPayoffType1()
	{
		return payoffType1;
	}
		
	/**
	 * Sets the PayoffType1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayoffType1 presentation only field.
	 * @see #getPayoffType1
	 */
	public void setPayoffType1(String value)
	{
		payoffType1 = value;
	}

	/**
	 * Returns the InterestRateCode1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InterestRateCode1 presentation only field.
	 * @see #setInterestRateCode1
	 */
	public String getInterestRateCode1()
	{
		return interestRateCode1;
	}
		
	/**
	 * Sets the InterestRateCode1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InterestRateCode1 presentation only field.
	 * @see #getInterestRateCode1
	 */
	public void setInterestRateCode1(String value)
	{
		interestRateCode1 = value;
	}

	/**
	 * Returns the FrequencyCode1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FrequencyCode1 presentation only field.
	 * @see #setFrequencyCode1
	 */
	public String getFrequencyCode1()
	{
		return frequencyCode1;
	}
		
	/**
	 * Sets the FrequencyCode1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FrequencyCode1 presentation only field.
	 * @see #getFrequencyCode1
	 */
	public void setFrequencyCode1(String value)
	{
		frequencyCode1 = value;
	}

	/**
	 * Returns the PayoffDefinition1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayoffDefinition1 presentation only field.
	 * @see #setPayoffDefinition1
	 */
	public String getPayoffDefinition1()
	{
		return payoffDefinition1;
	}
		
	/**
	 * Sets the PayoffDefinition1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayoffDefinition1 presentation only field.
	 * @see #getPayoffDefinition1
	 */
	public void setPayoffDefinition1(String value)
	{
		payoffDefinition1 = value;
	}

	/**
	 * Returns the PayoffRule1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayoffRule1 presentation only field.
	 * @see #setPayoffRule1
	 */
	public String getPayoffRule1()
	{
		return payoffRule1;
	}
		
	/**
	 * Sets the PayoffRule1 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayoffRule1 presentation only field.
	 * @see #getPayoffRule1
	 */
	public void setPayoffRule1(String value)
	{
		payoffRule1 = value;
	}

	/**
	 * Returns the PayoffType2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayoffType2 presentation only field.
	 * @see #setPayoffType2
	 */
	public String getPayoffType2()
	{
		return payoffType2;
	}
		
	/**
	 * Sets the PayoffType2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayoffType2 presentation only field.
	 * @see #getPayoffType2
	 */
	public void setPayoffType2(String value)
	{
		payoffType2 = value;
	}

	/**
	 * Returns the InterestRateCode2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InterestRateCode2 presentation only field.
	 * @see #setInterestRateCode2
	 */
	public String getInterestRateCode2()
	{
		return interestRateCode2;
	}
		
	/**
	 * Sets the InterestRateCode2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InterestRateCode2 presentation only field.
	 * @see #getInterestRateCode2
	 */
	public void setInterestRateCode2(String value)
	{
		interestRateCode2 = value;
	}

	/**
	 * Returns the FrequencyCode2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FrequencyCode2 presentation only field.
	 * @see #setFrequencyCode2
	 */
	public String getFrequencyCode2()
	{
		return frequencyCode2;
	}
		
	/**
	 * Sets the FrequencyCode2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FrequencyCode2 presentation only field.
	 * @see #getFrequencyCode2
	 */
	public void setFrequencyCode2(String value)
	{
		frequencyCode2 = value;
	}

	/**
	 * Returns the PayoffDefinition2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayoffDefinition2 presentation only field.
	 * @see #setPayoffDefinition2
	 */
	public String getPayoffDefinition2()
	{
		return payoffDefinition2;
	}
		
	/**
	 * Sets the PayoffDefinition2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayoffDefinition2 presentation only field.
	 * @see #getPayoffDefinition2
	 */
	public void setPayoffDefinition2(String value)
	{
		payoffDefinition2 = value;
	}

	/**
	 * Returns the PayoffRule2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PayoffRule2 presentation only field.
	 * @see #setPayoffRule2
	 */
	public String getPayoffRule2()
	{
		return payoffRule2;
	}
		
	/**
	 * Sets the PayoffRule2 presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PayoffRule2 presentation only field.
	 * @see #getPayoffRule2
	 */
	public void setPayoffRule2(String value)
	{
		payoffRule2 = value;
	}

	/**
	 * Returns the DeferralType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeferralType presentation only field.
	 * @see #setDeferralType
	 */
	public String getDeferralType()
	{
		return deferralType;
	}
		
	/**
	 * Sets the DeferralType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeferralType presentation only field.
	 * @see #getDeferralType
	 */
	public void setDeferralType(String value)
	{
		deferralType = value;
	}

	/**
	 * Returns the InterestRateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the InterestRateCode presentation only field.
	 * @see #setInterestRateCode
	 */
	public String getInterestRateCode()
	{
		return interestRateCode;
	}
		
	/**
	 * Sets the InterestRateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the InterestRateCode presentation only field.
	 * @see #getInterestRateCode
	 */
	public void setInterestRateCode(String value)
	{
		interestRateCode = value;
	}

	/**
	 * Returns the FrequencyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the FrequencyCode presentation only field.
	 * @see #setFrequencyCode
	 */
	public String getFrequencyCode()
	{
		return frequencyCode;
	}
		
	/**
	 * Sets the FrequencyCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the FrequencyCode presentation only field.
	 * @see #getFrequencyCode
	 */
	public void setFrequencyCode(String value)
	{
		frequencyCode = value;
	}

	/**
	 * Returns the DeferralDefinition presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the DeferralDefinition presentation only field.
	 * @see #setDeferralDefinition
	 */
	public String getDeferralDefinition()
	{
		return deferralDefinition;
	}
		
	/**
	 * Sets the DeferralDefinition presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the DeferralDefinition presentation only field.
	 * @see #getDeferralDefinition
	 */
	public void setDeferralDefinition(String value)
	{
		deferralDefinition = value;
	}

	/**
	 * Returns the AdvanceInterestRateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AdvanceInterestRateCode presentation only field.
	 * @see #setAdvanceInterestRateCode
	 */
	public String getAdvanceInterestRateCode()
	{
		return advanceInterestRateCode;
	}
		
	/**
	 * Sets the AdvanceInterestRateCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AdvanceInterestRateCode presentation only field.
	 * @see #getAdvanceInterestRateCode
	 */
	public void setAdvanceInterestRateCode(String value)
	{
		advanceInterestRateCode = value;
	}



	/**
	 * Selected rows for prodfacompfaModel table.
	 */
	private String prodfacompfaModelSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProdfacompfaModel table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProdfacompfaModelSelectedRows
	 */
	public String getProdfacompfaModelSelectedRows()
	{
		return prodfacompfaModelSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void prodfacompfaModelClearSelectedRows(ActionEvent e)	
	{
		prodfacompfaModelSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProdfacompfaModel table. 
	 * @param value the new selected rows.
	 * @see #getProdfacompfaModelSelectedRows
	 */
	public void setProdfacompfaModelSelectedRows(String value)
	{
		prodfacompfaModelSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table prodfacompfaModel.
	 * @return the selected object from table prodfacompfaModel.
	 */
	protected ProdfacompfaModel getProdfacompfaModelSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProdfacompfaModelSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProdfacompfaModel)prodfacompfaModelTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for prodfacompfaModel table.
	 */
	protected SortHelper prodfacompfaModelSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProdfacompfaModel table.
	 * @return the SortHelper object for the ProdfacompfaModel table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProdfacompfaModelSorter()
	{
		return prodfacompfaModelSorter;
	}
	
	/**
	 * Data model for prodfacompfaModel table.
	 */
	protected List prodfacompfaModelTableModel = null;

    /**
	 * Returns the data model for the prodfacompfaModel table.
	 * @return the data model for the prodfacompfaModel table.
	 */
	public List getProdfacompfaModelTableModel()
	{	
		List valuesBO = getProdfacompfaModel();

		// Build a new list so sorting doesn't affect business object.
		prodfacompfaModelTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			prodfacompfaModelTableModel.add(valuesBO.get(i));
		}

		// Sort list
		prodfacompfaModelSorter.sort(prodfacompfaModelTableModel);

		return prodfacompfaModelTableModel;
	}
	

	/**
	 * Build list of choices for addAccountId.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAddAccountIdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "");
	}
	

	/**
	 * Build list of choices for prodfaModelStatusCd.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProdfaModelStatusCdOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProdfaModel(), "statusCd", getProdfaModel().getStatusCd());
	}
	

	/**
	 * Build list of choices for prodfaModelProcessFreqCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProdfaModelProcessFreqCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), getProdfaModel(), "processFreqCode", getProdfaModel().getProcessFreqCode());
	}
	

	/**
	 * Build list of choices for payoffType1.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayoffType1Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PayoffType");
	}
	

	/**
	 * Build list of choices for interestRateCode1.
	 * @return the list of choices.
	 */
	public List<SelectItem> getInterestRateCode1Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "InterestRateCode");
	}
	

	/**
	 * Build list of choices for frequencyCode1.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFrequencyCode1Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "FrequencyCode");
	}
	

	/**
	 * Build list of choices for payoffDefinition1.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayoffDefinition1Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PayoffDefinition");
	}
	

	/**
	 * Build list of choices for payoffRule1.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayoffRule1Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "DeductionRule");
	}
	

	/**
	 * Build list of choices for payoffType2.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayoffType2Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PayoffType");
	}
	

	/**
	 * Build list of choices for interestRateCode2.
	 * @return the list of choices.
	 */
	public List<SelectItem> getInterestRateCode2Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "InterestRateCode");
	}
	

	/**
	 * Build list of choices for frequencyCode2.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFrequencyCode2Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "FrequencyCode");
	}
	

	/**
	 * Build list of choices for payoffDefinition2.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayoffDefinition2Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PayoffDefinition");
	}
	

	/**
	 * Build list of choices for payoffRule2.
	 * @return the list of choices.
	 */
	public List<SelectItem> getPayoffRule2Options()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "DeductionRule");
	}
	

	/**
	 * Build list of choices for deferralType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDeferralTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PayoffType");
	}
	

	/**
	 * Build list of choices for interestRateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getInterestRateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "InterestRateCode");
	}
	

	/**
	 * Build list of choices for frequencyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getFrequencyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "FrequencyCode");
	}
	

	/**
	 * Build list of choices for deferralDefinition.
	 * @return the list of choices.
	 */
	public List<SelectItem> getDeferralDefinitionOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "PayoffDefinition");
	}
	

	/**
	 * Build list of choices for advanceInterestRateCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAdvanceInterestRateCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "InterestRateCode");
	}
	

    //utility for retrieving the selected richFaces panelBar Item
    protected String selectedPanel = null;

	/**
	 * @return the selectedPanel
	 */
	public String getSelectedPanel() {
		return selectedPanel;
	}

	/**
	 * @param selectedPanel the selectedPanel to set
	 */
	public void setSelectedPanel(String selectedPanel) {
		this.selectedPanel = selectedPanel;
	}
	
	protected boolean financialAccountIndex = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the ProducerFinancialAccountIndex panelBarItem is rendered.
	 */
	public void renderFinancialAccountIndex(boolean financialAccountIndex) {	this.financialAccountIndex = financialAccountIndex; }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the ProducerFinancialAccountIndex panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isFinancialAccountIndex() {	return financialAccountIndex; }
	
	protected boolean financialAccountMaintenance = true;
	
	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the ProducerFinancialAccountMaintenance panelBarItem is rendered.
	 */
	public void renderFinancialAccountMaintenance(boolean financialAccountMaintenance) {	this.financialAccountMaintenance = financialAccountMaintenance; }

	/**
	 * Override in derived class if necessary to programmatically determine when 
	 * the ProducerFinancialAccountMaintenance panelBarItem is rendered.
	 * @return true unless changed.
	 */
	public boolean isFinancialAccountMaintenance() {	return financialAccountMaintenance; }
	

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