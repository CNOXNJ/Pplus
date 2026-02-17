package com.csc.fsg.life.webapp.util;

import java.util.*;
import javax.servlet.ServletRequestListener;
import javax.servlet.ServletRequestEvent;
import javax.servlet.http.HttpServletRequest;

import com.csc.fsg.life.common.util.TimerManager;
import com.csc.fsg.life.dbutils.UniqueNumberGenerator;


/**
   This is a J2EE Servlet Request listner that will 
   time servlet request for the J2EE container.
**/
public class TimerManagerListener
	implements ServletRequestListener
{
	/** Constant string used to log server performance time. **/
	public static final String SERVER = "ServerRequest";

	/** The key to this request's request Id in the Request Attributes. **/
	public static final String CURRENT_REQUEST_ID = "currentRequestId";

	private static long nextId = 0;

	/**
	   Called when a request is started.
	 */
	public void requestInitialized(ServletRequestEvent sre)
	{
		// Skip certain request.
		HttpServletRequest request = (HttpServletRequest)sre.getServletRequest();
		if (skipRequest(request)) return;

		// Create a unique id for this request and add it to the request object.
		// TODO: Make this a unique ID.
		String requestId = String.valueOf(nextId++);
		request.setAttribute(CURRENT_REQUEST_ID, requestId);

		// Clear attributes on this thread as we have a new request and start a timer.
		TimerManager.clearAttributes();
		TimerManager.addAttribute("Id", requestId);
		TimerManager.logAttribute("URI", request.getRequestURI());
		//TimerManager.logAttribute("RemoteIP", request.getRemoteAddr());
		TimerManager.logAttribute("RemoteAddr", request.getRemoteHost() + ":" + request.getRemotePort());
		TimerManager.startTimer(SERVER);
	}

	/**
	 */
	public void requestDestroyed(ServletRequestEvent sre)
	{
		// Skip certain request.
		HttpServletRequest request = (HttpServletRequest)sre.getServletRequest();
		if (skipRequest(request)) return;

		// Stop and log the timer.
		TimerManager.endTimer(SERVER);

		// Clear all data on this thread.
		TimerManager.clearAll();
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
