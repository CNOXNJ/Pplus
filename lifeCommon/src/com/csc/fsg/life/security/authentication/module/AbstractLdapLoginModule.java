package com.csc.fsg.life.security.authentication.module;

import java.io.IOException;
import java.util.*;

import javax.naming.*;
import javax.naming.directory.*;
import javax.security.auth.*;
import javax.security.auth.callback.*;
import javax.security.auth.login.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.security.authentication.*;

/* Modifications: T0120 */
/**
 * The <code>AbstractLdapLoginModule</code> class is base implementation for all <br>
 * LDAP compliant directory server this class should be inherited to <br> 
 * implement the createSecurityPrincipal().
 * 
 * <Note>
 * A directiory servers with different search criteria and string representation of Distinguished name
 * will result in a new implementation inherting AbstractLdapLoginModule.
 * </Note>
 * @see com.csc.fsg.life.security.authentication.module.ActiveDirectoryLoginModule 
 */
public abstract class AbstractLdapLoginModule implements BaseLoginModule {

	/**
	 * A Subject represents a grouping of related information for a single entity, such as a person.
	 * Such information includes the Subject's identities as well as its security-related attributes.
	 */
	protected Subject subject;	

	private CallbackHandler callbackHandler;

	private Map options;

	private Map sharedState;
	
	/**
	 * LDAP Property SECURITY_PRINCIPAL is created using userid and User_base_dn property.
	 */
	protected String securityPrincipal;

	private boolean loginSuccess;
	
	private static Log logger = LogFactory.getLog(AbstractLdapLoginModule.class);
	
	

	private static final String SECURITY_AUTHENTICATION = "simple";

	/*
	 * 
	 * @see javax.security.auth.spi.LoginModule#abort()
	 */
	public boolean abort() throws LoginException {
		if (loginSuccess == false) {
			if (logger.isDebugEnabled())
				logger.debug("Abort : LdapLoginModule FAIL");			
			return false;
		}
		if (logger.isDebugEnabled())
			logger.debug("Abort: LdapLoginModule SUCCESS");
		logout();
		return true;

	}

	/*
	 * 
	 * @see javax.security.auth.spi.LoginModule#commit()
	 */
	public boolean commit() throws LoginException {
		if (loginSuccess == false) {
			if (logger.isDebugEnabled())
				logger.debug("Commit LdapLoginModule SUCCESS");
			return false;
		}

		// if Login succeeded
		if (logger.isDebugEnabled())
			logger.debug("Commit LdapLoginModule SUCCESS");
		return true;
	}

	/*
	 * 
	 * @see javax.security.auth.spi.LoginModule#login()
	 */
	public boolean login() throws LoginException {
		try
		{
			
		String user = "";
		char[] password = null;
		if (callbackHandler == null) {
			// should never happen
			if (logger.isFatalEnabled())
				logger.fatal("No callback defined");
			throw new LoginException("No callback defined");
		}

		Callback[] callbacks = new Callback[2];
		callbacks[0] = new NameCallback("UserName");
		callbacks[1] = new PasswordCallback("Password", false);

		
			if (logger.isDebugEnabled())
				logger.debug("LdapLoginModule Login");			
			callbackHandler.handle(callbacks);
			
			user = ((NameCallback) callbacks[0]).getName();
			password = ((PasswordCallback) callbacks[1]).getPassword();			

			// provider URl
			String providerurl = (String) options.get("PROVIDER_URL");

			if (providerurl == null) {
				if (logger.isFatalEnabled())
					logger.fatal("No provider url specified in the configuration file");
				throw new LoginException("No provider Url specified in the configuration file");
						
			}
			if (logger.isDebugEnabled())
				logger.debug("PROVIDER_URL : using " + providerurl);

			// user dn
			String user_base_dn = (String) options.get("USER_BASE_DN");
			String group_base_dn = (String) options.get("GROUP_BASE_DN");

			if (user_base_dn == null) {
				if (logger.isFatalEnabled())
					logger.fatal("No user_base_dn specified in the configuration file");
				throw new LoginException(
						"No user_base_dn specified in the configuration file");
			}

			createSecurityPrincipal(user_base_dn, user, (String)options.get("USER_CN"));
// SHK
			Map<String, String> ldapMap = null;
			CNOLDAPUtils util = CNOLDAPUtils.getInstance();
			try {
				ldapMap = util.getUserName(options, user);
				securityPrincipal = ldapMap.get("user");
			}
			catch (Exception e) {
				System.out.println("user info error:" + e.getMessage() + ".");
			}
// SHK
			// security authentication
			String security_authentication = (String) options
					.get("SECURITY_AUTHENTICATION");

			if (security_authentication == null) {
				if (logger.isWarnEnabled())
					logger.warn("No security_authentication specified in the configuration file using default value: simple ");
				security_authentication = SECURITY_AUTHENTICATION;
			}

			//create directory Context with 
			// supplied userID (distiguinshed name for given user )and password
			Hashtable env = new Hashtable(11);			
			env.put(Context.INITIAL_CONTEXT_FACTORY,
					"com.sun.jndi.ldap.LdapCtxFactory");
			env.put(Context.PROVIDER_URL, providerurl);
			env.put(Context.SECURITY_AUTHENTICATION, security_authentication);
			env.put(Context.SECURITY_PRINCIPAL, securityPrincipal);
			env.put(Context.SECURITY_CREDENTIALS, password);
			logger.info("Establishing Directory Context");
			DirContext ctx = new InitialDirContext(env);			
			loginSuccess = true;						
// SHK
//			populatePrincipals(ctx, sharedState, options);				
			cnoPopulatePrincipals(util, ctx, ldapMap.get("member"), sharedState, options);				
// SHK
		}
		catch (NamingException e) {
			logger.error("LDAP Naming Error", e);
			throw new LoginException("Invalid User Name and/or Password.");
		}
		catch (UnsupportedCallbackException e) {
			logger.error("LDAP UnsupportedCallback Error", e);
			throw new LoginException("Invalid User Name and/or Password.");
		}
		catch (IOException e) {
			logger.error("LDAP IO Error", e);
			throw new LoginException("Invalid User Name and/or Password.");
		}
		return true;
	}

	/*
	 * 
	 * @see javax.security.auth.spi.LoginModule#logout()
	 */
	public boolean logout() throws LoginException {

		// remove all principal from the subject
		subject.getPrincipals().clear();		
		loginSuccess = false;		
		if (logger.isDebugEnabled())
			logger.debug("Logout: LdapLoginModule SUCCESS");

		return true;
	}

	/*
	 * 
	 * @see javax.security.auth.spi.LoginModule#initialize(javax.security.auth.Subject,
	 *      javax.security.auth.callback.CallbackHandler, java.util.Map,
	 *      java.util.Map)
	 */
	public void initialize(Subject subject, CallbackHandler callbackHandler,
			Map sharedState, Map options) {

		if (logger.isInfoEnabled())
			logger.info("intializing LdapLoginModule");

		this.subject = subject;
		this.callbackHandler = callbackHandler;
		this.options = options;
		this.sharedState = sharedState;
		loginSuccess = false;
	}

	/**
	 * Implementation to create secuirty principal for an Ldap directory server
	 * Implenetation for active Directory or Any other LDAP compliant server
	 * which has different string representation should implement this method to
	 * create secuirty principal explained in the secuirty doc * base
	 * implementation (based on CSC proposed Directory Tree)is provided in class.
	 * @link BaseLdapLoginModule
	 * 
	 * @param user_dn Base distinguised name for Ldap Directory that will be used to locate and autheticate user.
	 * @param user The userid used to autheticate user.
	 * @param overrideCn The override cn identifier.  Pass null to just use the default.
	 */
	public abstract void createSecurityPrincipal(String user_dn, String user, String overrideCn);
// SHK
	public abstract void cnoPopulatePrincipals(CNOLDAPUtils util, DirContext ctx, String member, Map sharedState, Map options) throws NamingException, LoginException;
// SHK
}
