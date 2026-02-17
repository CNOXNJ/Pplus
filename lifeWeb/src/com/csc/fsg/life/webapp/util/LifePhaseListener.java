package com.csc.fsg.life.webapp.util;

import javax.faces.event.PhaseEvent;
import javax.faces.event.PhaseId;
import javax.faces.event.PhaseListener;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
   An abstract class for a JSF phase listener.  This class
   has a helper method for determining if this is the login page
   being requested as many phase listeners do something 
   special if the login page is being accessed.
**/
abstract public class LifePhaseListener implements PhaseListener
{
    /** Standard Apache Commons Logger. **/
    protected static Log log = LogFactory.getLog("com.csc.fsg");

    /**
	   Returns the phase(s) this listener is invoked in.
	   @return the phase(s) this listener is invoked in.
	**/
    public PhaseId getPhaseId()
    {
        return PhaseId.RESTORE_VIEW;
    }

    public void beforePhase(PhaseEvent event)
    {
    }

	/**
	   Returns true if the view being requested is the login page.
	   @param viewId The view id to check.
	   @return true if the view being requested is the login page.
	**/
	protected boolean isLoginPage(String viewId)
	{
		if (viewId == null)
			return false;
		else
			return (((viewId.lastIndexOf("login") > -1) || (viewId.lastIndexOf("wait") > -1)) ? true : false);
	}
	
}
