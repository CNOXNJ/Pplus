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
import com.csc.fsg.life.pplus.producer.bo.AgentPersonalAchievementArea;
import com.csc.fsg.life.pplus.arch.bo.AchievementArea;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalRecord;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalIndex;
import com.csc.fsg.life.pplus.producer.bo.ProducerGoalIndexGoalAchievementOccurs;




/**
 * Basic backing bean for the ProducerAchievements event.
 */
public class ProducerAchievementsBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "producer.maintenance.achievements";
	
	/** Business Event Type. */
	private static final String businessEventType = "INQUIRY";
	
	/** AgentPersonalAchievementArea Business Object. */
	protected AgentPersonalAchievementArea agentPersonalAchievementArea;
	
	/** ProducerGoalIndex Business Object. */
	protected ProducerGoalIndex producerGoalIndex;
	
	/** ProducerGoalRecord Business Object. */
	protected ProducerGoalRecord producerGoalRecord;
	
	/** List supporting table for object AchievementArea. */
	protected List achievementArea = new ArrayList();

	/** Non-Business Object field for property operation. */
	protected String operation;

	/** Non-Business Object field for property operationGoal. */
	protected String operationGoal;

	/** Non-Business Object field for property warning. */
	protected String warning;

	/** Non-Business Object field for property confirm. */
	protected String confirm;

	/** Non-Business Object field for property achievementCode. */
	protected String achievementCode;

	/** Non-Business Object field for property achievementMmR. */
	protected String achievementMmR;

	/** Non-Business Object field for property achievementYyyyR. */
	protected String achievementYyyyR;

	/** Non-Business Object field for property goalLevel. */
	protected String goalLevel;

	/** Non-Business Object field for property agentId. */
	protected String agentId;

	/** Non-Business Object field for property agentProfile. */
	protected String agentProfile;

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
		
		agentPersonalAchievementArea = (AgentPersonalAchievementArea)initObject(agentPersonalAchievementArea, AgentPersonalAchievementArea.class);
		producerGoalIndex = (ProducerGoalIndex)initObject(producerGoalIndex, ProducerGoalIndex.class);
		producerGoalRecord = (ProducerGoalRecord)initObject(producerGoalRecord, ProducerGoalRecord.class);

		
		// Presentation only default values
		achievementCode = SelectHelper.getDefaultValue(getUserContext(), "AchievementCode");
		achievementMmR = SelectHelper.getDefaultValue(getUserContext(), "DodMonth");
		achievementYyyyR = SelectHelper.getDefaultValue(getUserContext(), "DodYear");
		goalLevel = SelectHelper.getDefaultValue(getUserContext(), "GoalLevel");
		goalType = SelectHelper.getDefaultValue(getUserContext(), "GoalType");
		setInitialized(true);	
	}


	/**
	 * Returns the AgentPersonalAchievementArea business object.
	 * @return the AgentPersonalAchievementArea business object.
	 * @see #setAgentPersonalAchievementArea
	 */
	public AgentPersonalAchievementArea getAgentPersonalAchievementArea()
	{
		return agentPersonalAchievementArea;
	}
	
	/**
	 * Sets the AgentPersonalAchievementArea business object.
	 * @param agentPersonalAchievementArea the new value for the AgentPersonalAchievementArea business object.
	 * @see #getAgentPersonalAchievementArea
	 */
	public void setAgentPersonalAchievementArea(AgentPersonalAchievementArea agentPersonalAchievementArea)
	{
		this.agentPersonalAchievementArea = agentPersonalAchievementArea;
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
	 * Returns the list of AchievementArea objects. 
	 * @return the list of AchievementArea objects. 
	 */
	public List getAchievementArea()
	{
		return achievementArea;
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
	 * Returns the OperationGoal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the OperationGoal presentation only field.
	 * @see #setOperationGoal
	 */
	public String getOperationGoal()
	{
		return operationGoal;
	}
		
	/**
	 * Sets the OperationGoal presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the OperationGoal presentation only field.
	 * @see #getOperationGoal
	 */
	public void setOperationGoal(String value)
	{
		operationGoal = value;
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
	 * Returns the AchievementCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AchievementCode presentation only field.
	 * @see #setAchievementCode
	 */
	public String getAchievementCode()
	{
		return achievementCode;
	}
		
	/**
	 * Sets the AchievementCode presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AchievementCode presentation only field.
	 * @see #getAchievementCode
	 */
	public void setAchievementCode(String value)
	{
		achievementCode = value;
	}

	/**
	 * Returns the AchievementMmR presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AchievementMmR presentation only field.
	 * @see #setAchievementMmR
	 */
	public String getAchievementMmR()
	{
		return achievementMmR;
	}
		
	/**
	 * Sets the AchievementMmR presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AchievementMmR presentation only field.
	 * @see #getAchievementMmR
	 */
	public void setAchievementMmR(String value)
	{
		achievementMmR = value;
	}

	/**
	 * Returns the AchievementYyyyR presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AchievementYyyyR presentation only field.
	 * @see #setAchievementYyyyR
	 */
	public String getAchievementYyyyR()
	{
		return achievementYyyyR;
	}
		
	/**
	 * Sets the AchievementYyyyR presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AchievementYyyyR presentation only field.
	 * @see #getAchievementYyyyR
	 */
	public void setAchievementYyyyR(String value)
	{
		achievementYyyyR = value;
	}

	/**
	 * Returns the GoalLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the GoalLevel presentation only field.
	 * @see #setGoalLevel
	 */
	public String getGoalLevel()
	{
		return goalLevel;
	}
		
	/**
	 * Sets the GoalLevel presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the GoalLevel presentation only field.
	 * @see #getGoalLevel
	 */
	public void setGoalLevel(String value)
	{
		goalLevel = value;
	}

	/**
	 * Returns the AgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentId presentation only field.
	 * @see #setAgentId
	 */
	public String getAgentId()
	{
		return agentId;
	}
		
	/**
	 * Sets the AgentId presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentId presentation only field.
	 * @see #getAgentId
	 */
	public void setAgentId(String value)
	{
		agentId = value;
	}

	/**
	 * Returns the AgentProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AgentProfile presentation only field.
	 * @see #setAgentProfile
	 */
	public String getAgentProfile()
	{
		return agentProfile;
	}
		
	/**
	 * Sets the AgentProfile presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AgentProfile presentation only field.
	 * @see #getAgentProfile
	 */
	public void setAgentProfile(String value)
	{
		agentProfile = value;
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
	 * Selected rows for achievementArea table.
	 */
	private String achievementAreaSelectedRows="";

    /**
	 * Returns the string of selected rows ID's for the AchievementArea table.  
	 * If more than one row is selected they are comma separated.
	 * @return the string of selected rows. 
	 * @see #setAchievementAreaSelectedRows
	 */
	public String getAchievementAreaSelectedRows()
	{
		return achievementAreaSelectedRows;
	}

    /**
	 * Clears all select rows.
	 * @param e The even that triggered the clear.
	 */
	public void achievementAreaClearSelectedRows(ActionEvent e)	
	{
		achievementAreaSelectedRows = "";
	}
	
    /**
	 * Sets the selected rows for the AchievementArea table. 
	 * @param value the new selected rows.
	 * @see #getAchievementAreaSelectedRows
	 */
	public void setAchievementAreaSelectedRows(String value)
	{
		achievementAreaSelectedRows = value;
	}
	
	/**
	 * Get the selected object from table achievementArea.
	 * @return the selected object from table achievementArea.
	 */
	protected AchievementArea getAchievementAreaSelectedObject()
	{
		String rowIndex = parseSelectedTableRowIds(getAchievementAreaSelectedRows());
		if (rowIndex == null || rowIndex.trim().length() == 0)
			return null;
						   
		return (AchievementArea)achievementAreaTableModel.get(new Integer(rowIndex).intValue());
	}

    private transient HtmlDataTable achievementAreaData;
    
    public HtmlDataTable getAchievementAreaData()
    {
        return achievementAreaData;
    }
    
    public void setAchievementAreaData(HtmlDataTable achievementAreaData)
    {
        this.achievementAreaData = achievementAreaData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void achievementAreaDataClearSelectedPage()
    {
    	if (achievementAreaData != null)
    	achievementAreaData.setFirst(0);
    }
    
    private transient HtmlDataScroller achievementAreaDataScroller;
    
    public HtmlDataScroller getAchievementAreaDataScroller()
    {
        return achievementAreaDataScroller;
    }
    
    public void setAchievementAreaDataScroller(HtmlDataScroller achievementAreaDataScroller)
    {
        this.achievementAreaDataScroller = achievementAreaDataScroller;
    }
    
    /**
     *	Set the AchievementAreaDataScroller to the last page.
     */
    public void setAchievementAreaDataScrollerToLastPage()
    {
		int rows = achievementAreaDataScroller.getRows();
		int pageCount = achievementAreaDataScroller.getPageCount();
		achievementAreaData.setFirst(rows * (pageCount - 1));
    }
    
	
	/**
	 * Sorter for achievementArea table.
	 */
	protected SortHelper achievementAreaSorter = new SortHelper();

    /**
	 * Returns the SortHelper object for the AchievementArea table.
	 * @return the SortHelper object for the AchievementArea table.
	 * @see com.csc.fsg.life.webapp.util.SortHelper
	 */
	public SortHelper getAchievementAreaSorter()
	{
		return achievementAreaSorter;
	}
	
	/**
	 * Data model for achievementArea table.
	 */
	protected List achievementAreaTableModel = null;

    /**
	 * Returns the data model for the achievementArea table.
	 * @return the data model for the achievementArea table.
	 */
	public List getAchievementAreaTableModel()
	{	
		List valuesBO = getAchievementArea();

		// Build a new list so sorting doesn't affect business object.
		achievementAreaTableModel = new ArrayList();
		for(int i = 0; i < valuesBO.size(); i++) {
			achievementAreaTableModel.add(valuesBO.get(i));
		}

		// Sort list
		achievementAreaSorter.sort(achievementAreaTableModel);

		return achievementAreaTableModel;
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

    private transient HtmlDataTable producerGoalIndexGoalAchievementOccursData;
    
    public HtmlDataTable getProducerGoalIndexGoalAchievementOccursData()
    {
        return producerGoalIndexGoalAchievementOccursData;
    }
    
    public void setProducerGoalIndexGoalAchievementOccursData(HtmlDataTable producerGoalIndexGoalAchievementOccursData)
    {
        this.producerGoalIndexGoalAchievementOccursData = producerGoalIndexGoalAchievementOccursData;
    }
    
    /**
     *	Clears the selected page for the corresponding data scroller.
     */
    public void producerGoalIndexGoalAchievementOccursDataClearSelectedPage()
    {
    	if (producerGoalIndexGoalAchievementOccursData != null)
    	producerGoalIndexGoalAchievementOccursData.setFirst(0);
    }
    
    private transient HtmlDataScroller producerGoalIndexGoalAchievementOccursDataScroller;
    
    public HtmlDataScroller getProducerGoalIndexGoalAchievementOccursDataScroller()
    {
        return producerGoalIndexGoalAchievementOccursDataScroller;
    }
    
    public void setProducerGoalIndexGoalAchievementOccursDataScroller(HtmlDataScroller producerGoalIndexGoalAchievementOccursDataScroller)
    {
        this.producerGoalIndexGoalAchievementOccursDataScroller = producerGoalIndexGoalAchievementOccursDataScroller;
    }
    
    /**
     *	Set the ProducerGoalIndexGoalAchievementOccursDataScroller to the last page.
     */
    public void setProducerGoalIndexGoalAchievementOccursDataScrollerToLastPage()
    {
		int rows = producerGoalIndexGoalAchievementOccursDataScroller.getRows();
		int pageCount = producerGoalIndexGoalAchievementOccursDataScroller.getPageCount();
		producerGoalIndexGoalAchievementOccursData.setFirst(rows * (pageCount - 1));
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
	 * Build list of choices for achievementCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAchievementCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "AchievementCode");
	}
	

	/**
	 * Build list of choices for achievementMmR.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAchievementMmROptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "DodMonth");
	}
	

	/**
	 * Build list of choices for achievementYyyyR.
	 * @return the list of choices.
	 */
	public List<SelectItem> getAchievementYyyyROptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "DodYear");
	}
	

	/**
	 * Build list of choices for producerGoalRecordGoalLevel.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerGoalRecordGoalLevelOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "GoalLevel");
	}
	

	/**
	 * Build list of choices for producerGoalRecordGoalType.
	 * @return the list of choices.
	 */
	public List<SelectItem> getProducerGoalRecordGoalTypeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "GoalType");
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