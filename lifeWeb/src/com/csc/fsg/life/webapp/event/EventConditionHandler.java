package com.csc.fsg.life.webapp.event;

import java.io.Serializable;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.webapp.common.BaseSessionData;

/* Modifications: ENHT0085 */

/**
 *  When rendering navigation items, an <code>EventConditionHandler</code>
 *  can be called to determine whether or not the event should be
 *  enabled/disabled.  A message can also be set to give the user
 *  notification of why the event is disabled.
 */
public interface EventConditionHandler extends Serializable
{
    /**
     * Interface method used when rendering navigation items.  If
     * EventConditionResult.enabled = false, then the item will be 
     * disabled.  If disabled, EventConditionHandler.message will
     * be used to display a message to the user indicating why it
     * is disabled.
     * 
     * @param userContext   User context
     * @param sessionData   Session data
     * @see EventConditionResult
     * @return  result that is used to determine if the navigation
     *          item should be enabled.
     */
    public EventConditionResult isEventEnabled(UserContext userContext, BaseSessionData sessionData);
}