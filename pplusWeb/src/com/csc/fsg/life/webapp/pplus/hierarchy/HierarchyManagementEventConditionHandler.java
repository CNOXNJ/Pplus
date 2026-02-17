package com.csc.fsg.life.webapp.pplus.hierarchy;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Producer;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.event.BaseEventConditionHandler;
import com.csc.fsg.life.webapp.event.PPlusEventConditionHandler;
import com.csc.fsg.life.webapp.event.PPlusEventConditionResult;

/**
 *	Event condition handler for Producer Agreement page
 */
public class HierarchyManagementEventConditionHandler extends BaseEventConditionHandler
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
        
        if(context.isMassOfficeFromPending_ErrorEvent()){
            result.setEnabled(false);
            result.setMessage("Pending/Error Events Update Trx: Mass Producer Office Change");
            return result;
        }else if(context.isMassSuperiorFromPending_ErrorEvent()){
            result.setEnabled(false);
            result.setMessage("Pending/Error Events Update Trx: Mass Superior Producer Change");
            return result;
        }else if(context.isMailingFromPending_ErrorEvent() || context.isAllAlphaSearchPerformed() || context.isIndividualAlphaSearchPerformed()
        		|| context.isOfficeAlphaSearchPerformed() || context.isCorporateAlphaSearchPerformed())
        	result.setEnabled(false);

		Producer producer = context.getCurrentProducer();
		if (producer == null) 
			return result;
		if(context.isProdAdjFromPending_ErrorEvent()){
            result.setEnabled(false);
            result.setMessage("Pending/Error Events Update Trx: Producer Adjustments");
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
        result.setVisible(true);

        return result;
	}
}