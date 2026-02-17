package com.csc.fsg.life.webapp.pplus.producer;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.GoalItem;
import com.csc.fsg.life.webapp.pplus.common.PPlusBaseBackingBean;
import com.csc.fsg.life.webapp.util.LifeInitBean;

/**
 * Basic backing bean for the ProducerPerformanceQT event.
 */
public class ProducerPerformanceQTBackingBean 
    extends PPlusBaseBackingBean 
    implements LifeInitBean 
{
    /** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	/** Functional Identifier for event. */
	private static final String functionalIdentifier = "";
	
	/** Business Event Type. */
	private static final String businessEventType = "";
	
	/** GoalItem Business Object. */
	protected GoalItem goalItem;
	
	/** Non-Business Object field for property awardLevelLastYear. */
	protected String awardLevelLastYear;
	
	/** Non-Business Object field for property awardLevelPriorYear. */
	protected String awardLevelPriorYear;
	
	/** Non-Business Object field for property partnershipAffiliationsLastYear. */
	protected String partnershipAffiliationsLastYear;
	
	/** Non-Business Object field for property partnershipAffiliationsPriorYear. */
	protected String partnershipAffiliationsPriorYear;
	
	/** Non-Business Object field for property industryAchievementsLastYear. */
	protected String industryAchievementsLastYear;
	
	/** Non-Business Object field for property industryAchievementsPriorYear. */
	protected String industryAchievementsPriorYear;
	

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 * @throws BusinessException If there is an exception during initialization.
	 */
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;
		
		UserContext context = getUserContext();
		goalItem = (GoalItem)initObject(goalItem, GoalItem.class);
		setInitialized(true);	
	}

	/**
	 * Returns the GoalItem business object.
	 * @return the GoalItem business object.
	 * @see #setGoalItem
	 */
	public GoalItem getGoalItem()
	{
		return goalItem;
	}
	
	/**
	 * Sets the GoalItem business object.
	 * @param goalItem the new value for the GoalItem business object.
	 * @see #getGoalItem
	 */
	public void setGoalItem(GoalItem goalItem)
	{
		this.goalItem = goalItem;
	}

	/**
	 * Returns the AwardLevelLastYear presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AwardLevelLastYear presentation only field.
	 * @see #setAwardLevelLastYear
	 */
	public String getAwardLevelLastYear()
	{
		return awardLevelLastYear;
	}
		
	/**
	 * Sets the AwardLevelLastYear presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AwardLevelLastYear presentation only field.
	 * @see #getAwardLevelLastYear
	 */
	public void setAwardLevelLastYear(String value)
	{
		awardLevelLastYear = value;
	}

	/**
	 * Returns the AwardLevelPriorYear presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the AwardLevelPriorYear presentation only field.
	 * @see #setAwardLevelPriorYear
	 */
	public String getAwardLevelPriorYear()
	{
		return awardLevelPriorYear;
	}
		
	/**
	 * Sets the AwardLevelPriorYear presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the AwardLevelPriorYear presentation only field.
	 * @see #getAwardLevelPriorYear
	 */
	public void setAwardLevelPriorYear(String value)
	{
		awardLevelPriorYear = value;
	}

	/**
	 * Returns the PartnershipAffiliationsLastYear presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PartnershipAffiliationsLastYear presentation only field.
	 * @see #setPartnershipAffiliationsLastYear
	 */
	public String getPartnershipAffiliationsLastYear()
	{
		return partnershipAffiliationsLastYear;
	}
		
	/**
	 * Sets the PartnershipAffiliationsLastYear presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PartnershipAffiliationsLastYear presentation only field.
	 * @see #getPartnershipAffiliationsLastYear
	 */
	public void setPartnershipAffiliationsLastYear(String value)
	{
		partnershipAffiliationsLastYear = value;
	}

	/**
	 * Returns the PartnershipAffiliationsPriorYear presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the PartnershipAffiliationsPriorYear presentation only field.
	 * @see #setPartnershipAffiliationsPriorYear
	 */
	public String getPartnershipAffiliationsPriorYear()
	{
		return partnershipAffiliationsPriorYear;
	}
		
	/**
	 * Sets the PartnershipAffiliationsPriorYear presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the PartnershipAffiliationsPriorYear presentation only field.
	 * @see #getPartnershipAffiliationsPriorYear
	 */
	public void setPartnershipAffiliationsPriorYear(String value)
	{
		partnershipAffiliationsPriorYear = value;
	}

	/**
	 * Returns the IndustryAchievementsLastYear presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IndustryAchievementsLastYear presentation only field.
	 * @see #setIndustryAchievementsLastYear
	 */
	public String getIndustryAchievementsLastYear()
	{
		return industryAchievementsLastYear;
	}
		
	/**
	 * Sets the IndustryAchievementsLastYear presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IndustryAchievementsLastYear presentation only field.
	 * @see #getIndustryAchievementsLastYear
	 */
	public void setIndustryAchievementsLastYear(String value)
	{
		industryAchievementsLastYear = value;
	}

	/**
	 * Returns the IndustryAchievementsPriorYear presentation only field.  This field is not
	 * directly associated with a business object.
	 * @return the IndustryAchievementsPriorYear presentation only field.
	 * @see #setIndustryAchievementsPriorYear
	 */
	public String getIndustryAchievementsPriorYear()
	{
		return industryAchievementsPriorYear;
	}
		
	/**
	 * Sets the IndustryAchievementsPriorYear presentation only field.  This field is not
	 * directly associated with a business object.
	 * @param value the new value for the IndustryAchievementsPriorYear presentation only field.
	 * @see #getIndustryAchievementsPriorYear
	 */
	public void setIndustryAchievementsPriorYear(String value)
	{
		industryAchievementsPriorYear = value;
	}


	
	/**
	 * Override in derived class if necessary to programatically
	 * determine when the cancel button is rendred.
	 * @return always true, override to change this behavior.
	 */
	public boolean isCancelRendered() {	return true; }

	/**
	 * Override in derived class if necessary to programatically determine when 
	 * the submit button is rendered.
	 * @return true unless the page has been succesfully submitted.
	 */
	public boolean isSubmitRendered() {	return !isSuccessful(); }
    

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