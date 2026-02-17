package com.csc.fsg.life.webapp.event;

/**
 *  This class represents the result of an event condition check.
 *  When rendering navigation items, an <code>EventConditionHandler</code>
 *  can be called to determine whether or not the event should be
 *  enabled/disabled.  A message can also be set to give the
 *  user notification of why the event is disabled.
 */
public class EventConditionResult
{
    private boolean enabled = true;
    private String message = null;
    
    /**
     * Should the event be enabled?
     * 
     * @return the enabled
     */
    public boolean isEnabled()
    {
        return enabled;
    }
    
    /**
     * Set the enabled attribute used to determine whether or
     * not the event should be enabled.
     * 
     * @param enabled the enabled to set
     */
    public void setEnabled(boolean enabled)
    {
        this.enabled = enabled;
    }
    
    /**
     * Get the message to be displayed.
     * 
     * @return the message
     */
    public String getMessage()
    {
        return message;
    }
    
    /**
     * Set the message to be displayed.
     * 
     * @param message the message to set
     */
    public void setMessage(String message)
    {
        this.message = message;
    }   
}