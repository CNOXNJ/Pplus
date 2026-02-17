package com.csc.fsg.life.webapp.pplus.login;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.faces.model.SelectItem;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.conseco.limraaml.LimraAmlTimer;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.common.config.ApplicationEnvironmentBean;
import com.csc.fsg.life.common.config.CommonApplicationConfigBean;
import com.csc.fsg.life.pplus.arch.bo.PplusVersion;
import com.csc.fsg.life.pplus.arch.service.HighValueDiscoveryService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.pplus.common.PPlusBaseBackingBean;
import com.csc.fsg.life.webapp.pplus.common.PPlusSessionData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.LifeInitBean;
import com.csc.fsg.life.webapp.util.SelectHelper;


/**
   Generic login bean.
**/
public class LoginBackingBean
	extends PPlusBaseBackingBean
	implements LifeInitBean
{

    
	// Logger
    protected static Log log = LogFactory.getLog("com.csc.fsg");

    private FacesErrorUtil errorUtil = null;
	private String userId;
	private String userPassword;
	private String environment;
	private String companyCode;

	private HighValueCache highValueCache = null;
	
	/**
	 * Constructor.
	 */
	public LoginBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.login.Login");
// SHK 5/22/2012 126788
		LimraAmlTimer.setTimer();
		log.info("LoginBackingBean: LimraAml Timer initialized.");
// SHK 5/22/2012 126788
	}
	
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	
	public void setUserId(String val) { userId = val; }
	public String getUserId() { return userId; }

	public void setUserPassword(String val) { userPassword = val; }
	public String getUserPassword() { return userPassword; }

    public void setEnvironment(String val) { environment = val; }
    public String getEnvironment() { return environment; }
    
	/**
	 * @return Current value of property <em>highValueCache</em>.
	 */
	public HighValueCache getHighValueCache()
	{
		return highValueCache;
	}
	
	/**
	 * @param New value of property <em>highValueCache</em>.
	 */
	public void setHighValueCache(HighValueCache highValueCache)
	{
		this.highValueCache = highValueCache;
	}
   
	private boolean hasUserId()
	{
		return ((userId != null) && (userId.trim().length() > 0));
	}
	
	private boolean hasPassword()
	{
		return ((userPassword != null) && (userPassword.trim().length() > 0));
	}
	
	/**
	   Method called when actually attempting to login.
	**/
	public String login()
	{
		if (!hasUserId())
		{
			errorUtil.addBundleMessage("no_userid");
			return "LOGIN_FAILED";
		}

		return login(userId, userPassword, environment);
	}

	/**
	   Login method for internal and external use.
	**/
	public String login(String user, String pwd, String env)
	{
		//Check LDAP
		try 
		{
			log.info("Attempting login for user: " + user);
			PPlusUserContext userContext = (PPlusUserContext)getUserContext();
			userContext.login(user, pwd);
		} 
		catch (Exception e)
		{
			e.printStackTrace();
			log.error("Login failed:", e);
			FacesErrorUtil.addMessage(e.getMessage());
			return "LOGIN_FAILED";
		}

		// set application environment 
     CommonApplicationConfigBean appContext = 
         (CommonApplicationConfigBean) getBean("AppConfigContext");        
     getUserContext().setApplicationEnvironmentBean(appContext.getEnvironment(env));
     
     //set the loggedinenvrioment
     getUserContext().setLoggedInEnvironment(env);
     
     getUserContext().setCompanyCode(getCompanyCode());
     
     // log environment info
     log.info("Environment: " + getUserContext().getApplicationEnvironment());
     
     // Initialize the mode to General so that the Company Code shows in the banner
     PPlusSessionData sessionData = (PPlusSessionData)getSessionData();
	 sessionData.initGeneral();
	
	 // Determine applicable value of the High-Value character.
	 discoverHighValue(appContext);

		return "LOGIN_SUCCESS";
	}


	public void init() throws BusinessException
	{
		String msg = (String)FacesUtils.getRequestValue("loginmsg");
		if (msg != null)
			FacesUtils.addInfoMessage(msg);
		
		// Bail if we are already initialized.
		if (isInitialized())
			return;
		
		PPlusUserContext userContext = (PPlusUserContext)getUserContext();
		
		// set default company code in the dropdown
		if(userContext.getDefaultCompanyCode() != null && 
				!userContext.getDefaultCompanyCode().trim().equals(""))
			setCompanyCode(userContext.getDefaultCompanyCode());
		
		// Set the initialized flag.
		setInitialized(true);

	}	
	
	/**
     * Build environments dropdown.
     */
    public List<SelectItem> getEnvironmentOptions()
    {
        List<SelectItem> envOptions = new ArrayList<SelectItem>();
        CommonApplicationConfigBean appContext = 
            (CommonApplicationConfigBean) getBean("AppConfigContext");
        Map<String,ApplicationEnvironmentBean> environments = appContext.getEnvironments();
        Iterator<String> envItt = environments.keySet().iterator();
        while (envItt.hasNext()) {
            String key = envItt.next();
            ApplicationEnvironmentBean value = environments.get(key);
            String display = value.getDisplayName();            
            if(!value.isArchivedEnv())
            envOptions.add(new SelectItem(key, display));
        }

        return envOptions;
    }
    
	/**
	 * Build list of choices for companyCode.
	 * @return the list of choices.
	 */
	public List<SelectItem> getCompanyCodeOptions()
	{
		return SelectHelper.setUpSelectItem(getUserContext(), "companyCode");
	}
 
	/**
	 * Determine applicable value of the High-Value character.<br>
	 * If this value has already been determined for the current environment, 
	 * then it is cached in <em>highValueCache</em>, and the cached value
	 * will be used.<br>
	 * Otherwise the value will be empirically discovered; in such case it 
	 * will be cached for subsequent use.
	 */
	private synchronized void discoverHighValue(CommonApplicationConfigBean appContext)
	{
		try
		{
	        ApplicationEnvironmentBean environmentBean = appContext.getEnvironment(environment);
	        ApplicationEnvironmentBean.setEnvironment(environmentBean);
			
	        char highValueChar = 0;
	        
	        String environmentName = environmentBean.getDataBaseId();
	        Character cachedHighValue = highValueCache.getHighValue(environmentName);
	        if (cachedHighValue == null)
	        {
	        	HighValueDiscoveryService hvService = getHighValueDiscoveryService();
	        	highValueChar = hvService.discoverHighValueCharacter(buildServiceParam());
	        	highValueCache.addHighValue(environmentName, new Character(highValueChar));
	        }
	        else
	        {
	        	highValueChar = cachedHighValue.charValue();
	        }
			
			environmentBean.setHighValueChar(highValueChar);
		}
		catch (BusinessException e)
		{
			errorUtil.addBundleMessage("high_value_discovery_error");
			e.printStackTrace();
		}
	}
	
	/**
	 * @return An instance of <code>HighValueDiscoveryService</code>.
	 */
	private HighValueDiscoveryService getHighValueDiscoveryService()
	{
		return (HighValueDiscoveryService) getService("highValueDiscoveryService");
	}
	// SHK 05/30/2013 136543
	public String getImplementationVersion() {
		return PplusVersion.getImplementationVersion();
	}
	public String getSpecificationVersion() {
		return PplusVersion.getSpecificationVersion();
	}
	public String getLogin() {
		return "Log In";
	}
	// SHK 05/30/2013 136543
}
