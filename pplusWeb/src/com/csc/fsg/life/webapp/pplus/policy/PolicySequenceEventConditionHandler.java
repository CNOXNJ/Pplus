package com.csc.fsg.life.webapp.pplus.policy;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.event.BaseEventConditionHandler;
import com.csc.fsg.life.webapp.event.PPlusEventConditionHandler;
import com.csc.fsg.life.webapp.event.PPlusEventConditionResult;

/**
 *	Event condition handler for Producer Agreement page
 */
public class PolicySequenceEventConditionHandler extends BaseEventConditionHandler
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
        
        PolicyCommission policyComm = context.getCurrentPolicy();
        
        if(policyComm==null)
        	return result;
        
        if(policyComm.getPremiumIndicator().equalsIgnoreCase("C"))
        	result.setEnabled(false);
        else{
            if(context.isRepositionFromPending_ErrorEvent()){
            	result.setEnabled(false);
            	result.setMessage("Pending/Error Events Update Trx: Policy Reposition");
            }
            else if(context.isProducerChangeFromPending_ErrorEvent()){
            	result.setEnabled(false);
            	result.setMessage("Pending/Error Events Update Trx: Policy Producer Change");
            }
            else if(context.isAdjustmentFromPending_ErrorEvent()){
            	result.setEnabled(false);
            	result.setMessage("Pending/Error Events Update Trx: Policy Adjustment");
            }
            else if(context.isProducerReplacementFromPending_ErrorEvent()){
            	result.setEnabled(false);
            	result.setMessage("Pending/Error Events Update Trx: Policy Producer Replacement");
            }
            else if(context.isPolicyAdvancesFromPending_ErrorEvent()){
            	result.setEnabled(false);
            	result.setMessage("Pending/Error Events Update Trx: Policy Details - Advances");
            }
            else if(context.isHierarchyReplacementFromPending_ErrorEvent()){
            	result.setEnabled(false);
            	result.setMessage("Pending/Error Events Update Trx: Policy Hierarchy Replacement");
            }
            else if(context.isDepositsFromPending_ErrorEvent()){
            	result.setEnabled(false);
            	result.setMessage("Pending/Error Events Update Trx: Policy Deposits");
            }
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
        
        PolicyCommission policyComm = context.getCurrentPolicy();
        
        if(policyComm==null)
        	return result;
        
        if(policyComm.getPremiumIndicator().equalsIgnoreCase("C"))
        	result.setVisible(false);

        return result;
	}
}