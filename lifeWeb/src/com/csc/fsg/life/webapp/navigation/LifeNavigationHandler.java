package com.csc.fsg.life.webapp.navigation;

import javax.faces.application.NavigationHandler;
import javax.faces.context.FacesContext;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.webapp.util.FacesUtils;

/**
 * Responsible for handling page navigation.  Decorates the default JSF NavigationHandler
 * in order to allow for direct navigation to URLs.
 */
public class LifeNavigationHandler extends NavigationHandler {

	/** Standard Apache Commons Logger. */
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	
	public static final String URL_PREFIX = "url:";
	
	NavigationHandler _base;

	public LifeNavigationHandler(NavigationHandler base) {
		super();
		_base = base;
	}

	/**
	 * Checks the given actionName to see if is has a prefix of "url:".  If so,
	 * redirects to the given URL.  Otherwise, delegates to the default navigation
	 * handler for processing.
	 */
	public void handleNavigation(FacesContext fc, String actionMethod, String actionName) {

		//log.debug("Action method: " + actionMethod);
		//log.debug("Action name: " + actionName);
		
		if (actionName != null && actionName.startsWith(URL_PREFIX))
			FacesUtils.redirectPage(actionName.substring(4));
		else
			_base.handleNavigation(fc, actionMethod, actionName);
	}
}