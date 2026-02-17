package com.csc.fsg.life.webapp.event;

/**
 *  This class represents the result of an event condition check.
 *  When rendering navigation items, an <code>EventConditionHandler</code>
 *  can be called to determine whether or not the event should be
 *  enabled/disabled.  A message can also be set to give the
 *  user notification of why the event is disabled.
 */
public class PPlusEventConditionResult extends EventConditionResult
{
    private boolean visible = true;

    /**
	 * @return the visible
	 */
	public boolean isVisible() {
		return visible;
	}

	/**
	 * @param visible the visible to set
	 */
	public void setVisible(boolean visible) {
		this.visible = visible;
	}   
}