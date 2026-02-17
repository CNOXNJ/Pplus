package com.csc.fsg.life.security;

import java.security.*;
import java.util.*;

import javax.security.auth.login.*;

import com.csc.fsg.life.avm.*;
import com.csc.fsg.life.avm.api.AVMManager;
import com.csc.fsg.life.context.*;
import com.csc.fsg.life.security.authentication.*;
import com.csc.fsg.life.security.authorization.*;
import com.sun.xacml.ctx.Result;

/* Modifications: ENHT0085,V-E323, T0120 */

/**
 * Base Security manager for All Projects. Manages both
 *         authentication and authorization requests.
 */
public abstract class BaseSecurityManager {
	private BasePDPConfiguration basePDPConfiguration;
	

	/** Has the bean been initialized yet. * */
	private boolean initialized = false;

	/** The base PEP for the security manager. **/
	protected BasePep basePep;

    /** Has LDAP been configured with a provider URL other than "off" **/
    protected boolean ldapConfigured = false;
    
    private String applicationName;

	protected void init() 
	{		
		if (initialized)
			return;

		isLdapConfigured();
		if(ldapConfigured)
			basePep = new BasePep(basePDPConfiguration);
		initialized = true;
	}
	
	public BaseSecurityManager(String applicationName)
	{
		this.applicationName = applicationName;
	}
    
    
   private void isLdapConfigured() {
//        abhishek login security bypass starts
//        Configuration jaasConfig = Configuration.getConfiguration();
//        try {
//            AppConfigurationEntry[] appConfigEntries = jaasConfig.getAppConfigurationEntry(getApplicationName());
//            AppConfigurationEntry appConfigEntry = appConfigEntries[0];
//            
//            // check to see if LDAP is configured to be turned off
//            String provider = (String)appConfigEntry.getOptions().get("PROVIDER_URL");
//            if (provider != null && !provider.equalsIgnoreCase("off"))
                ldapConfigured = false;
//        } catch (GeneralSecurityException e) {
//            e.printStackTrace();
//        }     
//              abhishek login security bypass ends
    }
    
	/**
	   Returns the basePDPConfiguration.
	   @return Returns the basePDPConfiguration.
	   @see #setBasePDPConfiguration
	 */
	public BasePDPConfiguration getBasePDPConfiguration() {
		return basePDPConfiguration;
	}

	/**
	   Sets the basePDPConfiguration.
	   @param basePDPConfiguration The basePDPConfiguration to set.
	   @see #getBasePDPConfiguration
	 */
	public void setBasePDPConfiguration(BasePDPConfiguration basePDPConfiguration) {
		this.basePDPConfiguration = basePDPConfiguration;
	}

	
	/**
	 * Create the XACML actions for the user action.
	 * @param userAction - user action	 
	 * @return string array of actions
	 */
	protected String[] createXacmlActions(String userAction) 
	{
		ArrayList<String> actionList = new ArrayList<String>();
		actionList.add("action-id");
		actionList.add(userAction);
		String actionAttrs[] = new String[actionList.size()];
		return (String[]) actionList.toArray(actionAttrs);
	}

	/**
	 * Create the XACML resources for the specified functional identifier.
	 * @param context user-context
	 * @param functionalIndentifier_resource functionalidentifier
	 * @return string array of resources
	 */
	protected String[] createXacmlResources(UserContext context,
											String functionalIndentifier_resource) 
	{
		ArrayList<String> resourceList = new ArrayList<String>();
		resourceList.add("resource-id");
		resourceList.add(functionalIndentifier_resource);

		if (context.getCompanyCode() != null) {
			resourceList.add("company");
			resourceList.add(context.getCompanyCode().toUpperCase());
		}

		getEnvironment(context, resourceList);
		String resourceAttrs[] = new String[resourceList.size()];
		return (String[]) resourceList.toArray(resourceAttrs);
	}


	/**
	 * @param context
	 * @param resourceList
	 * override in subclass if environment is used in security files
	 */
	private void getEnvironment(UserContext context,
			ArrayList<String> resourceList) {
		//do nothing, 
	}

	/**
	 * Creates the XACML subjects for the user's role found in the user context.
	 * @param context the user context.
	 * @return string array of subjects
	 */
	protected String[] createXacmlSubjects(UserContext context) 
	{
		ArrayList<String> userGroupAttrsList = new ArrayList<String>();
		UserSubject userSubject = context.getUserSubject();
		List<String> userGroupsList = userSubject.getUserGroupsOrRoles();
		for (String s : userGroupsList) {
			userGroupAttrsList.add("role");
			userGroupAttrsList.add(s);
		}

		String userGroups[] = new String[userGroupAttrsList.size()];
		return (String[]) userGroupAttrsList.toArray(userGroups);
	}

	
	/**
	 * Authenticates a user id/password against LDAP.
	 * @param userId the user id.
	 * @param password the password.
	 * @throws GeneralSecurityException for problems with authentication.
	 * @return UserSubject
	 */
	public UserSubject login(String userId, String password) throws GeneralSecurityException {
		// Initialize if necessary.
		init();

		if (!ldapConfigured) {
			return new UserSubject();
		} else {
			String applicationName = getApplicationName();
			JaasSecurityManager jaasSecurityManager = 
				JaasSecurityManager.getInstance();
			LoginContext loginContext =
				jaasSecurityManager.login(userId, password, applicationName);
			
			return getUserSubject(loginContext);
		}
		}

	protected UserSubject getUserSubject(LoginContext loginContext) {
		return new UserSubject(loginContext.getSubject());
	}

	/**
	   Gets the application name from the JAAS configuration.
	   @throws GeneralSecurityException
	 */
	public String getApplicationName() throws GeneralSecurityException
	{
		return applicationName;
	}

	public boolean hasAddInquiryUpdateAuthority(UserContext context, 
                                                String functionalIdentifier,
                                                String businessEventType,
                                                String productCode) 
	{
	    return hasAddInquiryUpdateAuthority(context, functionalIdentifier, businessEventType);
	}
	
	/**
	   Checks the role in the user context to see if it has either inquiry or update
	   authorization on the specified functional identifier.
	   @param context The user context.
	   @param functionalIdentifier The functional identifier to check authorization against.
	   @param businessEventType The type of access to check (inquiry, update, etc.)
	   @return true if the user has authorization, false if not.
	 */
	public boolean hasAddInquiryUpdateAuthority(UserContext context, 
			                                    String functionalIdentifier,
			                                    String businessEventType) 
	{
        // if we are in demo mode, do not check authorizations
        if (!ldapConfigured)
            return true;
        
		// bail if no functional identifier
		// TODO remove this once all navigationItems are modified with
		// functional Identifier and businesseventType
		if (functionalIdentifier == null 
		||  functionalIdentifier.trim().length() == 0)
			return true;

		init();
		String userAction = businessEventType;
		// create XACML subjects
		String subjectsArr[] = createXacmlSubjects(context);
		// create XACML action
		String actionsArr[] = createXacmlActions(userAction);
		
		String[] functionalIdentifierNodeArray = functionalIdentifier.split("\\.");
		for (int i=functionalIdentifierNodeArray.length; i>0; i--) {
			String functionalIdentifier_resource = functionalIdentifierNodeArray[0];
			for (int i2=1; i2<i; i2++) {
				functionalIdentifier_resource += "." + functionalIdentifierNodeArray[i2];
			}
			// create XACML resources with current functional Identifier
			functionalIdentifier_resource = prependAttributesToFunctionalIdentifier(context,functionalIdentifier_resource);
			String resourcesArr[] = createXacmlResources(context, functionalIdentifier_resource);
			int permitDecision = basePep.getSecurityDecision(subjectsArr, resourcesArr, actionsArr);
			// if policy permits, then permit
			if (permitDecision == Result.DECISION_PERMIT)
				return true;
			// if policy denies, then deny
			else if (permitDecision == Result.DECISION_DENY)
				return false;
			// if policy conflict(multiple - policies), then deny
			else if (permitDecision == Result.DECISION_INDETERMINATE)
				return false;
		}
		return false;
	}


	/**
	 * prepend attributes companyCode and environment to the functional identifier
	 * application security manager will override this method to add attributes based
	 * on particular application configuration
	 * this implementation returns the same functionalIdentifier_resource 
	 * @param functionalIdentifier_resource
	 * @return 
	 */
    public String prependAttributesToFunctionalIdentifier(UserContext context,
            String functionalIdentifier_resource) {        
        return functionalIdentifier_resource;
    }
}
