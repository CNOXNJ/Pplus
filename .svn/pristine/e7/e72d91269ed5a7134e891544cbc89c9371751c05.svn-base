package com.csc.fsg.life.webapp.security;

import javax.faces.application.NavigationHandler;
import javax.faces.component.UIViewRoot;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseEvent;
import javax.faces.event.PhaseId;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.webapp.common.BaseSessionData;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifePhaseListener;

/**
 * A phase listener that will validate that the user has successfully logged in
 * (unless the requested resource is the login page) and if not logged in
 * it will forward to the INVALID_SESSION JSF navigation id.
 */
public class SecurityPhaseListener
	extends LifePhaseListener
{
    /** Apache Commons Logger. */
    protected static Log log = LogFactory.getLog("com.csc.fsg");

    /**
     * Returns the RESTORE_VIEW phase as that is the phase this listener works in.
	 */
    public PhaseId getPhaseId()
    {
        return PhaseId.RESTORE_VIEW;
    }

    public void beforePhase(PhaseEvent event)
    {
    }

    public void afterPhase(PhaseEvent event)
    {
        FacesContext fc = event.getFacesContext();
		
        // Check to see if they are on the login page.
        UIViewRoot viewRoot = fc.getViewRoot();
        if (viewRoot == null)
        	redirect(fc, "/login.jsf?loginmsg=Session has expired. Please log in.");
        else {
	        String viewId = viewRoot.getViewId();
	        boolean loginPage = isLoginPage(viewId);
			
	        if (!loginPage && !loggedIn()) {
	            log.debug("Session invalid...redirecting to login");
	            
	            FacesUtils.addErrorMessage("Session has expired.  Please log in.");
	            NavigationHandler nh = fc.getApplication().getNavigationHandler();
	            nh.handleNavigation(fc, null, "INVALID_SESSION");
	        }
        }
    }

    /**
     * Used to determine if the user is logged in and has a valid session.
     */
    protected boolean loggedIn()
    {
		// If no session, then not logged in.
		if (FacesUtils.getSession() == null)
		{
			log.debug("Invalid Session - redirect to login");
			return false;
		}
		
		// If no context, then not logged in.
		BaseSessionData bsd = FacesUtils.getSessionData();
		if (bsd == null)
		{
			log.debug("No User Context - redirect to login");
			return false;
		}

		// Otherwise, check the context.
		return bsd.isLoggedIn();
    }
    
	void redirect(FacesContext fc, String page)
	{
		try {
			ExternalContext externalContext = fc.getExternalContext();
			HttpServletRequest request = (HttpServletRequest) externalContext.getRequest();
			externalContext.redirect(request.getContextPath() + page);
		} catch(Exception e) {
			e.printStackTrace();
		}
		
	}
}
