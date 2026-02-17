package com.csc.fsg.life.webapp.util;

import java.util.*;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseEvent;
import javax.faces.event.PhaseId;
import javax.faces.event.PhaseListener;
import javax.servlet.http.HttpServletRequest;

import com.csc.fsg.life.common.util.TimerManager;
import com.csc.fsg.life.dbutils.UniqueNumberGenerator;
import com.csc.fsg.life.common.config.ApplicationEnvironmentBean;
import com.csc.fsg.life.context.UserContext;

import com.csc.fsg.life.webapp.common.BaseSessionData;


/**
   Used to log time for the server in JSF.
**/
public class TimerManagerPhaseListener 
	extends LifePhaseListener
{
	/** Constant string used to JSF phases server performance time. **/
	public static final String SERVER = "PhaseRequest";

    /**
	   Returns the phase(s) this listener is invoked in.
	   @return the phase(s) this listener is invoked in.
	**/
    public PhaseId getPhaseId()
    {
		// Need to use any because we care about two phases.
        return PhaseId.ANY_PHASE;
    }

	/**
	   Start the JSF phase timer. 
	**/
    public void beforePhase(PhaseEvent event)
    {
        FacesContext fc = event.getFacesContext();
		String viewId = (fc.getViewRoot() != null) ? fc.getViewRoot().getViewId() : "N/A";

		// Skip certain requests.
		if (skipRequest(viewId)) return;

		// Check to see if we have started a timer for the JSF phases and if not then start a timer.
		String requestPhaseLogged = (String)FacesUtils.getRequestAttribute("phaseTimeLogged");
		if ((requestPhaseLogged == null) || (requestPhaseLogged.trim().length() == 0))
		{
			requestPhaseLogged = "true";
			FacesUtils.setRequestAttribute("phaseTimeLogged", requestPhaseLogged);

			String requestId = (String)FacesUtils.getRequestAttribute(TimerManagerListener.CURRENT_REQUEST_ID);
			//TimerManager.logAttribute("ViewId", viewId);

			// Log the user & environment being accessed.
			BaseSessionData sd = (BaseSessionData)FacesUtils.getManagedBean("SessionData");
			if ((sd != null) && (sd.getUserContext()!= null))
			{
				UserContext userContext = sd.getUserContext();
				if (userContext.getUserId() != null)
					TimerManager.logAttribute("UserId", userContext.getUserId());
				ApplicationEnvironmentBean appEnv = userContext.getApplicationEnvironment();
				if (appEnv != null)
					TimerManager.logAttribute("Env", appEnv.getDisplayName());
			}

			TimerManager.startTimer(SERVER);
		}
	}

	/**
	   End the JSF phase timer.
	**/
    public void afterPhase(PhaseEvent event)
    {
        FacesContext fc = event.getFacesContext();
		String viewId = (fc.getViewRoot() != null) ? fc.getViewRoot().getViewId() : "N/A";

		// Skip certain request.
		if (skipRequest(viewId)) return;

		// Stick the request id in the RequestTimerData object.
		RequestTimerData data = (RequestTimerData)FacesUtils.getManagedBean("RequestTimerData");
		String requestId = (String)FacesUtils.getRequestAttribute(TimerManagerListener.CURRENT_REQUEST_ID);
		if ((requestId != null) && (requestId.trim().length() > 0))
			data.setCurrentRequestId((new Long(requestId)).longValue());

		// If there is a last request to record then do so.
		if ((data.getLastRequestId() > 0) && 
			(data.getLastRequestTime() > 0))
		{
			// Save attributes while we are recording the last request.
			List attrs = TimerManager.getAttributes();
			TimerManager.clearAttributes();
			
			// Log last request total time.
			TimerManager.addAttribute("Id", ("" + data.getLastRequestId()));
			TimerManager.logTime("Total", data.getLastRequestTime());
			
			// Restore attributes.
			TimerManager.setAttributes(attrs);

			// Clear out last request values
			data.setLastRequestId(0);
			data.setLastRequestTime(0);
		}

		// Check to be sure we are after the last phase (RENDER_RESPONSE).
		if ( ! event.getPhaseId().equals(PhaseId.RENDER_RESPONSE) )
			return;

		TimerManager.logAttribute("ViewId", viewId);
		TimerManager.endTimer(SERVER);
    }

	/**
	   Determines if the request should be skipped.
	**/
	private boolean skipRequest(String viewId)
	{
		if ((viewId == null) ||
			(viewId.equals("N/A")) ||
			(viewId.lastIndexOf("wait") > -1) ||
			(viewId.lastIndexOf("quicktabstate") > -1))
			return true;
		else
			return false;
	}

}
