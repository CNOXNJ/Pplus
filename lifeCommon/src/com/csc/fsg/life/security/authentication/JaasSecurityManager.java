package com.csc.fsg.life.security.authentication;

import java.security.GeneralSecurityException;
import java.security.Principal;
import java.util.*;

import javax.security.auth.Subject;
import javax.security.auth.login.*;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import com.csc.fsg.life.security.authentication.callback.UserIdPasswordCallbackHandler;
import com.csc.fsg.life.security.authorization.*;

/* Modifications: V-E323 */

/**
 * This
 * <code>JaasSecuirtyManager</code> class is a singleton representing the single access point to the
 * authentication api.
 */
public class JaasSecurityManager {

	/** Singleton. **/
	private static JaasSecurityManager instance;	

	/** Apache Commons Logger. **/
	private static Log logger = LogFactory.getLog(JaasSecurityManager.class);

		
	/**	 
	 * Returns a instance of JaasSecurityManager.
	 * if called after getInstance(JaasConfiguration jaasConfiguration).
	 * to intialize securitymanger with proper configuration.
	 * Null, if called without calling method getInstance(JaasConfiguration jaasConfiguration).
	 * @return a instance of JaasSecurityManager 
	 */
	public synchronized static JaasSecurityManager getInstance() {	
		if (instance == null)
            instance = new JaasSecurityManager();
		return instance;		
	}


	/**
	 * This is the only method is authetication api to do Login. It uses Jaas Login Module to authenticate user and 
	 * return LoginContext
	 * @see javax.security.auth.login.LoginContext#login()  
	 * @param userId  userid to be autheticated
	 * @param password password
	 * @param applicationName the applicationName used as the index into the
     *		<code>JaasConfiguration</code>    
	 * @return LoginContext 
	 * @throws GeneralSecurityException
	 */
	public LoginContext login(String userId, String password, String applicationName)
			throws GeneralSecurityException {

		Subject sub = new Subject();

		UserIdPasswordCallbackHandler cbh = new UserIdPasswordCallbackHandler(userId, password);

		// create a Login Context
		LoginContext loginContext = new LoginContext(applicationName, sub, cbh);
		loginContext.login();
		return loginContext;
	}
	
	/**
	 * Logout the Subject.
	 * This method invokes the logout method for each LoginModule configured for this LoginContext.
	 * Each LoginModule performs its respective logout procedure which may include removing/destroying Principal and Credential information from the Subject and state cleanup. 
	 * @param context - the login context
	 * @throws GeneralSecurityException
	 */
	public void logout(LoginContext context) throws GeneralSecurityException
	{
		context.logout();
	}
	
}
