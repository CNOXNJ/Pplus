package com.csc.fsg.life.webapp.util;

import javax.servlet.ServletRequestEvent;
import javax.servlet.ServletRequestListener;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import com.csc.fsg.life.common.config.ApplicationEnvironmentBean;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.webapp.common.BaseSessionData;


/**
   This is a J2EE Servlet Request listener that will 
   determine the environment chosen at login and store
   it for easy access throughout the app.
**/
public class EnvironmentListener
	implements ServletRequestListener
{
	/**
	   Called when a request is started.
	 */
	public void requestInitialized(ServletRequestEvent sre)
	{
        HttpServletRequest request = (HttpServletRequest)sre.getServletRequest();
        if (skipRequest(request)) return;
        
        HttpSession session = request.getSession();
        
        // look in the session and retrieve the currently selected environment
        BaseSessionData sd = (BaseSessionData)session.getAttribute("SessionData");
        if (sd != null) {
            UserContext userContext = sd.getUserContext();
            ApplicationEnvironmentBean environment = userContext.getApplicationEnvironment();
            
            // store the environment for easy access later
            ApplicationEnvironmentBean.setEnvironment(environment);
        }
	}

	/**
	 */
	public void requestDestroyed(ServletRequestEvent sre)
	{
        ApplicationEnvironmentBean.setEnvironment(null);
	}
    
    /**
       Determines if the request should be skipped.
    **/
    private boolean skipRequest(HttpServletRequest request)
    {
        String uri = request.getRequestURI();
        if (uri.endsWith(".js") || 
            uri.endsWith(".css") || 
            uri.endsWith(".gif") || 
            uri.endsWith("quicktabstate.jsf") || 
            uri.endsWith("wait.jsf"))
            return true;

        return false;
    }
}