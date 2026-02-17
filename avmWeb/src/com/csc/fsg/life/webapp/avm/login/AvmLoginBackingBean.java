package com.csc.fsg.life.webapp.avm.login;

// J2EE
import javax.faces.context.FacesContext;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.conseco.commStmt.CommStmtTimer;
import com.csc.fsg.life.avm.arch.bo.AvmVersion;
import com.csc.fsg.life.avm.context.AvmUserContext;
import com.csc.fsg.life.avm.security.AvmSecurityManager;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.common.config.CommonApplicationConfigBean;
import com.csc.fsg.life.security.UserSubject;
import com.csc.fsg.life.webapp.common.BaseBackingBean;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;

/* Modifications: ENHT0085, T0120 */

public class AvmLoginBackingBean 
	extends BaseBackingBean 
	implements LifeInitBean 
{
	// Logger
	protected static Log log = LogFactory.getLog("com.csc.fsg");
	private FacesErrorUtil errorUtil;
	private String userId;
	private String userPassword;
	private String environment;

	public void setUserId(String val) {
		userId = val;
	}

	public String getUserId() {
		return userId;
	}
	
	public String getUserPassword() {
		return userPassword;
	}

	public void setEnvironment(String val) {
		environment = val;
	}

	public String getEnvironment() {
		return environment;
	}

	public AvmLoginBackingBean() {
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.avm.login.Login");
// SHK
		CommStmtTimer.setTimer();
// SHK
	}

	/**
	 * Method called when actually attempting to login.
	 */
	public String login() 
	{
		return login(userId, userPassword);
	}

	public String login(String userId, String userPassword) 
	{
		log.info("Attempting login for user: " + userId);

		// Fail if no user id
		if ((userId == null) || (userId.trim().equals(""))) {
			errorUtil.addBundleMessage("no_userid");
			return "LOGIN_FAILED";
		}

		// Check LDAP
		AvmUserContext userContext = null;
		try {
			userContext = (AvmUserContext) getUserContext();
			userContext.login(userId, userPassword);
			
			// check user roles
			UserSubject subject = userContext.getUserSubject();
	        AvmSecurityManager securityManager = (AvmSecurityManager)userContext.getSecurityManager();
	        
	        if (securityManager.isSetupPermitted(subject.getUserGroupsOrRoles())) {
	            userContext.setSetupUpdatePermitted(true);
	            userContext.setBusinessUpdatePermitted(true);
	        } else if(securityManager.isPageUpdatePermitted(subject.getUserGroupsOrRoles())){
	        	userContext.setSetupUpdatePermitted(false);
	            userContext.setBusinessUpdatePermitted(true);
	        }
	        
		} catch (Exception e) {
			FacesErrorUtil.addMessage(e.getMessage());
			return "LOGIN_FAILED";
		}
		  
        // set application environment 
        CommonApplicationConfigBean appContext = 
            (CommonApplicationConfigBean) getBean("AppConfigContext");
        getUserContext().setApplicationEnvironmentBean(appContext.getEnvironment("AVM"));
        
		FacesContext context = FacesContext.getCurrentInstance();
		userContext.setLocale(context.getViewRoot().getLocale());
        
		return "LOGIN_SUCCESS";
	}

	/**
	 * Lifecycle method used to initialize any beans prior to page load.
	 */
	public void init() throws BusinessObjectException {
		String msg = (String)FacesUtils.getRequestValue("loginmsg");
		if (msg != null)
			FacesUtils.addInfoMessage(msg);
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}
	
	public String getImplementationVersion()
	{		
		return AvmVersion.getImplementationVersion();
	}	
	
	public String getSpecificationVersion()
	{		
		return AvmVersion.getSpecificationVersion();
	}
}