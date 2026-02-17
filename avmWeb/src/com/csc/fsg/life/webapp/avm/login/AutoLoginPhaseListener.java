package com.csc.fsg.life.webapp.avm.login;

import java.util.List;

import javax.faces.application.NavigationHandler;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseEvent;
import javax.faces.event.PhaseId;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.webapp.common.*;
import com.csc.fsg.life.webapp.util.LifePhaseListener;
import com.csc.fsg.life.webapp.util.FacesUtils;

/**
   Special phase listener to check for an auto-login if 
   this is the login page.
**/
public class AutoLoginPhaseListener
	extends LifePhaseListener
{
    // Logger
    protected static Log log = LogFactory.getLog("com.csc.fsg");
    
    public PhaseId getPhaseId()
    {
        return PhaseId.RESTORE_VIEW;
    }

    public void beforePhase(PhaseEvent event)
    {
    }

	private boolean hasValue(String v)
	{
		return ((v != null) && (v.trim().length() > 0));
	}

    public void afterPhase(PhaseEvent event)
    {
        FacesContext fc = event.getFacesContext();
		
        // Check to see if they are on the login page.
		String viewId = fc.getViewRoot().getViewId();
        boolean loginPage = isLoginPage(viewId);
		//log.debug("auto login phase listener: " + loginPage);
		if (loginPage) {
			// Load the session with new data from the login page
			String userId = "";
			String userPassword = "";
			String environment = "";
			String systemIn = (String)FacesUtils.getRequestValue("system");
			if (systemIn != null
			&&  systemIn.equals("WMA")) {			
				// Attempt to get User ID, Password, and environment from request.
				String userInfoIn = (String)FacesUtils.getRequestValue("appKey");
				environment = (String)FacesUtils.getRequestValue("environment");
				if (userInfoIn != null
			    &&  userInfoIn.trim().length() > 0) {
					int endPassword = userInfoIn.indexOf("!$");
					userPassword = decryption(userInfoIn.substring(1,endPassword));
					userId = decryption(userInfoIn.substring(endPassword + 2));
					System.out.println("Login User:" + userId + " Password:" + userPassword);
				}
			}
			
			if (hasValue(userId) 
			&&  hasValue(userPassword)) {	
				log.debug("Attempting auto login ... ");
				try {
					// Create the login bean.
					AvmLoginBackingBean loginBean = 
						(AvmLoginBackingBean)FacesUtils.getManagedBean("AvmLoginBackingBean");
					loginBean.init();

					// Do the login.
					String targetPage = loginBean.login(userId, userPassword);

					// Forward to appropriate page.
					NavigationHandler nh = fc.getApplication().getNavigationHandler();
					nh.handleNavigation(fc, null, targetPage);
				}
				catch(BusinessException e) {
					log.error("Auto Login Failed for reason: " + e.getMessage());
				}
			}
		}
    }
    
    private String decryption(String inString) {
		String encString = "";
		for (int i = 0; i < inString.length(); i++) {
			char c = inString.charAt(i);
			if (c >= 'a' && c <= 'm')
				c += 13;
			else if (c >= 'n' && c <= 'z')
				c -= 13;
			else if (c >= 'A' && c <= 'M')
				c += 13;
			else if (c >= 'A' && c <= 'Z')
				c -= 13;
			encString += c;
		}
		return encString;
	}
}
