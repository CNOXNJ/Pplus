package com.csc.fsg.life.webapp.pplus.producer;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;


public class ProducerPerformanceQTCustomBackingBean
	extends ProducerPerformanceQTBackingBean
{
	private QuickTabBackingBean quickTabBackingBean;
	
	public QuickTabBackingBean getQuickTabBackingBean() { return quickTabBackingBean; }
	public void setQuickTabBackingBean(QuickTabBackingBean qt) { quickTabBackingBean = qt; }

	public void init()
		throws BusinessException
	{
		boolean isInitialized = isInitialized();
		
		if(!isInitialized)
		{
			super.init();
		}
		
		goalItem.setAwardLevelLastYear("Directors Circle");
		goalItem.setAwardLevelPriorYear("Presidents Circle");
		goalItem.setIndustryAchievementsLastYear("MDRT");
		goalItem.setIndustryAchievementsPriorYear("MDRT");
		goalItem.setPartnershipAffiliationsLastYear("Admirals");
		goalItem.setPartnershipAffiliationsPriorYear("Captains");
		
		
	}
	

	
	
	public String viewAchievementsLink() {		
		return "";
	}	
	

}
