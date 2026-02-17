package com.csc.fsg.life.webapp.pplus.organization;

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
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalRecord;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalIndex;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalIndexGoalAchievementOccurs;




/**
 * Basic backing bean for the OfficeGoals event.
 */
public class OfficeGoalsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "office.maintenance.officegoals";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** ProducerGoalIndex Business Object. */
	protected ProducerGoalIndex producerGoalIndex;
	
	/** ProducerGoalRecord Business Object. */
	protected ProducerGoalRecord producerGoalRecord;
	
	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property warning. */
	protected String warning;

	/** Non-Business Object field for property confirm. */
	protected String confirm;

	/** Non-Business Object field for property goalType. */
	protected String goalType;

	/** Non-Business Object field for property goalAmount. */
	protected Double goalAmount;

	/** Non-Business Object field for property beginDate. */
	protected Date beginDate;

	/** Non-Business Object field for property targetDate. */
	protected Date targetDate;

	/** Non-Business Object field for property actualAmount. */
	protected Double actualAmount;

	/** Non-Business Object field for property statusDate. */
	protected Date statusDate;

	/** Non-Business Object field for property achievementDate. */
	protected Date achievementDate;

	/** Non-Business Object field for property lastChangeOperator. */
	protected String lastChangeOperator;

	/** Non-Business Object field for property lastChangeDate. */
	protected Date lastChangeDate;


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
		
		producerGoalIndex = (ProducerGoalIndex)initObject(producerGoalIndex, ProducerGoalIndex.class);
		producerGoalRecord = (ProducerGoalRecord)initObject(producerGoalRecord, ProducerGoalRecord.class);

		
		// Presentation only default values
		goalType = SelectHelper.getDefaultValue(getUserContext(), "GoalType");
		setInitialized(true);	
	}


	/**
	 * Returns the ProducerGoalIndex business object.
	 * @return the ProducerGoalIndex business object.
	 * @see #setProducerGoalIndex
	 */
	public ProducerGoalIndex getProducerGoalIndex()
	{
		return producerGoalIndex;
	}
	
	/**
	 * Sets the ProducerGoalIndex business object.
	 * @param producerGoalIndex the new value for the ProducerGoalIndex business object.
	 * @see #getProducerGoalIndex
	 */
	public void setProducerGoalIndex(ProducerGoalIndex producerGoalIndex)
	{
		this.producerGoalIndex = producerGoalIndex;
	}

	/**
	 * Returns the ProducerGoalRecord business object.
	 * @return the ProducerGoalRecord business object.
	 * @see #setProducerGoalRecord
	 */
	public ProducerGoalRecord getProducerGoalRecord()
	{
		return producerGoalRecord;
	}
	
	/**
	 * Sets the ProducerGoalRecord business object.
	 * @param producerGoalRecord the new value for the ProducerGoalRecord business object.
	 * @see #getProducerGoalRecord
	 */
	public void setProducerGoalRecord(ProducerGoalRecord producerGoalRecord)
	{
		this.producerGoalRecord = producerGoalRecord;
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
	 * Returns the Warning presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the Warning presentation only field.
	 * @see #setWarning
	 */
	public String getWarning()
	{
		return warning;
	}
		
	/**
	 * Sets the Warning presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the Warning presentation only field.
	 * @see #getWarning
	 */
	public void setWarning(String value)
	{
		warning = value;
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
	 * Returns the GoalType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GoalType presentation only field.
	 * @see #setGoalType
	 */
	public String getGoalType()
	{
		return goalType;
	}
		
	/**
	 * Sets the GoalType presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GoalType presentation only field.
	 * @see #getGoalType
	 */
	public void setGoalType(String value)
	{
		goalType = value;
	}

	/**
	 * Returns the GoalAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GoalAmount presentation only field.
	 * @see #setGoalAmount
	 */
	public Double getGoalAmount()
	{
		return goalAmount;
	}
		
	/**
	 * Sets the GoalAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GoalAmount presentation only field.
	 * @see #getGoalAmount
	 */
	public void setGoalAmount(Double value)
	{
		goalAmount = value;
	}

	/**
	 * Returns the BeginDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the BeginDate presentation only field.
	 * @see #setBeginDate
	 */
	public Date getBeginDate()
	{
		return beginDate;
	}
		
	/**
	 * Sets the BeginDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the BeginDate presentation only field.
	 * @see #getBeginDate
	 */
	public void setBeginDate(Date value)
	{
		beginDate = value;
	}

	/**
	 * Returns the TargetDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the TargetDate presentation only field.
	 * @see #setTargetDate
	 */
	public Date getTargetDate()
	{
		return targetDate;
	}
		
	/**
	 * Sets the TargetDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the TargetDate presentation only field.
	 * @see #getTargetDate
	 */
	public void setTargetDate(Date value)
	{
		targetDate = value;
	}

	/**
	 * Returns the ActualAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the ActualAmount presentation only field.
	 * @see #setActualAmount
	 */
	public Double getActualAmount()
	{
		return actualAmount;
	}
		
	/**
	 * Sets the ActualAmount presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the ActualAmount presentation only field.
	 * @see #getActualAmount
	 */
	public void setActualAmount(Double value)
	{
		actualAmount = value;
	}

	/**
	 * Returns the StatusDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the StatusDate presentation only field.
	 * @see #setStatusDate
	 */
	public Date getStatusDate()
	{
		return statusDate;
	}
		
	/**
	 * Sets the StatusDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the StatusDate presentation only field.
	 * @see #getStatusDate
	 */
	public void setStatusDate(Date value)
	{
		statusDate = value;
	}

	/**
	 * Returns the AchievementDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AchievementDate presentation only field.
	 * @see #setAchievementDate
	 */
	public Date getAchievementDate()
	{
		return achievementDate;
	}
		
	/**
	 * Sets the AchievementDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AchievementDate presentation only field.
	 * @see #getAchievementDate
	 */
	public void setAchievementDate(Date value)
	{
		achievementDate = value;
	}

	/**
	 * Returns the LastChangeOperator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChangeOperator presentation only field.
	 * @see #setLastChangeOperator
	 */
	public String getLastChangeOperator()
	{
		return lastChangeOperator;
	}
		
	/**
	 * Sets the LastChangeOperator presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChangeOperator presentation only field.
	 * @see #getLastChangeOperator
	 */
	public void setLastChangeOperator(String value)
	{
		lastChangeOperator = value;
	}

	/**
	 * Returns the LastChangeDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the LastChangeDate presentation only field.
	 * @see #setLastChangeDate
	 */
	public Date getLastChangeDate()
	{
		return lastChangeDate;
	}
		
	/**
	 * Sets the LastChangeDate presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the LastChangeDate presentation only field.
	 * @see #getLastChangeDate
	 */
	public void setLastChangeDate(Date value)
	{
		lastChangeDate = value;
	}



	/**
	 * Selected rows for producerGoalIndexGoalAchievementOccurs table.
	 */
	private String producerGoalIndexGoalAchievementOccursSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the ProducerGoalIndexGoalAchievementOccurs table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setProducerGoalIndexGoalAchievementOccursSelectedRows
	 */
	public String getProducerGoalIndexGoalAchievementOccursSelectedRows()
	{
		return producerGoalIndexGoalAchievementOccursSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void producerGoalIndexGoalAchievementOccursClearSelectedRows(ActionEvent e)	
	{
		producerGoalIndexGoalAchievementOccursSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the ProducerGoalIndexGoalAchievementOccurs table. 
	 * @param value the new selected rows.
	 * @see #getProducerGoalIndexGoalAchievementOccursSelectedRows
	 */
	public void setProducerGoalIndexGoalAchievementOccursSelectedRows(String value)
	{
		producerGoalIndexGoalAchievementOccursSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table producerGoalIndexGoalAchievementOccurs.
	 * @return the selected object from table producerGoalIndexGoalAchievementOccurs.
	 */
	protected ProducerGoalIndexGoalAchievementOccurs getProducerGoalIndexGoalAchievementOccursSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getProducerGoalIndexGoalAchievementOccursSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (ProducerGoalIndexGoalAchievementOccurs)producerGoalIndexGoalAchievementOccursTableModel.get(new Integer(rowIndex).intValue());
	}
	
	/**
	 * Sorter for producerGoalIndexGoalAchievementOccurs table.
	 */
	protected SortHelper producerGoalIndexGoalAchievementOccursSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the ProducerGoalIndexGoalAchievementOccurs table.
	 * @return the SortHelper object for the ProducerGoalIndexGoalAchievementOccurs table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getProducerGoalIndexGoalAchievementOccursSorter()
	{
		return producerGoalIndexGoalAchievementOccursSorter;
	}
	
	/**
	 * Data model for producerGoalIndexGoalAchievementOccurs table.
	 */
	protected List producerGoalIndexGoalAchievementOccursTableModel = null;

    /**
	 * Returns the data model for the producerGoalIndexGoalAchievementOccurs table.
	 * @return the data model for the producerGoalIndexGoalAchievementOccurs table.
	 */
	public List getProducerGoalIndexGoalAchievementOccursTableModel()
	{	
		List valuesBO = getProducerGoalIndex().getProducerGoalIndexGoalAchievementOccurs();

		// Build a new list so sorting doesn't affect business object.
		producerGoalIndexGoalAchievementOccursTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			producerGoalIndexGoalAchievementOccursTableModel.add(valuesBO.get(i));
		}

		// Sort list
		producerGoalIndexGoalAchievementOccursSorter.sort(producerGoalIndexGoalAchievementOccursTableModel);

		return producerGoalIndexGoalAchievementOccursTableModel;
	}
	

	/**
	 * Build list of choices for producerGoalRecordGoalType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerGoalRecordGoalTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "GoalType");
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