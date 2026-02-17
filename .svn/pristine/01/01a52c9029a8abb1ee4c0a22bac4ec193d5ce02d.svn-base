package com.csc.fsg.life.webapp.event;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.webapp.common.BaseSessionData;

/* Modifications: ENHT0085 */

/**
 *  When rendering navigation items, an <code>EventConditionHandler</code>
 *  can be called to determine whether or not the event should be
 *  enabled/disabled.  A message can also be set to give the user
 *  notification of why the event is disabled.
 */
public interface PPlusEventConditionHandler extends EventConditionHandler
{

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
			BaseSessionData sessionData);
}