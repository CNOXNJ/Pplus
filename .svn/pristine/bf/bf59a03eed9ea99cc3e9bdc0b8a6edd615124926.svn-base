package com.csc.fsg.life.webapp.pplus.search;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.event.BaseEventConditionHandler;
import com.csc.fsg.life.webapp.event.PPlusEventConditionHandler;
import com.csc.fsg.life.webapp.event.PPlusEventConditionResult;

/**
 *	Event condition handler for Producer Agreement page
 */
public class AllAlphaSearchEventConditionHandler extends BaseEventConditionHandler
    implements PPlusEventConditionHandler
{

	/**
     * Method used when rendering navigation items.  If
     * EventConditionResult.enabled = false, then the item will be 
     * disabled.  If disabled, EventConditionHandler.message will
     * be used to display a message to the user indicating why it
     * is disabled.
     * 
     * @param userContext   User context
     * @param sessionData   Session data
     * @see PPlusEventConditionResult
     * @return  result that is used to determine if the navigation
     *          item should be enabled.
     */
    public PPlusEventConditionResult isEventEnabled(UserContext userContext, BaseSessionData sessionData)
    {
        PPlusEventConditionResult result = new PPlusEventConditionResult();

        // get current user context
        PPlusUserContext context = (PPlusUserContext)userContext;

        if(context.isAllAlphaSearchPerformed())
        	result.setEnabled(true);
        else{
            result.setEnabled(false);
            if(context.isIndividualAlphaSearchPerformed())
            	result.setMessage("Name Search: Individual");
            else if(context.isCorporateAlphaSearchPerformed())
            	result.setMessage("Name Search: Corporate");
            else if(context.isOfficeAlphaSearchPerformed())
            	result.setMessage("Name Search: Office");
        }

        return result;
    }

    /**
     * Interface method used when rendering navigation items.  If
     * EventConditionResult.visible = false, then the item will be 
     * hidden.  
     *  
     * @param userContext   User context
     * @param sessionData   Session data
     * @see PPlusEventConditionResult
     * @return  result that is used to determine if the navigation
     *          item should be visible.
     */
	public PPlusEventConditionResult isEventVisible(UserContext userContext,
			BaseSessionData sessionData) {
        PPlusEventConditionResult result = new PPlusEventConditionResult();
        // get current user context
        PPlusUserContext context = (PPlusUserContext)userContext;
        
        if(context.isAllAlphaSearchPerformed() || context.isIndividualAlphaSearchPerformed() 
        		|| context.isOfficeAlphaSearchPerformed() || context.isCorporateAlphaSearchPerformed()){
            result.setVisible(true);
        }else
        	result.setVisible(false);

        return result;
	}
}