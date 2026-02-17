package com.csc.fsg.life.common.config;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* Modifications: T0120 */
/**
   Common configuration bean for application that use environments.
 */
public class CommonApplicationConfigBean {
	
	private Map environments = new TreeMap();		
    protected List<String> supportedProducts = new ArrayList<String>();
    protected boolean useCompanyCodeAsAttrInSecurity = false;
    protected boolean useEnvIdAsAttrInSecurity = false;
    
    private static CommonApplicationConfigBean applicationConfigBean = null;
    
    
    
    /**
     * Typically called by an IOC container such as Spring.  Set
     * the instance variable to allow access to this class as a
     * singleton through the getInstance method.
     * 
     * @see #getInstance()
     */
    public CommonApplicationConfigBean()
    {
        applicationConfigBean = this;
    }
    
    public static CommonApplicationConfigBean getInstance()
    {
        return applicationConfigBean;
    }
    
	/**
	 * Returns the Environments.
	 * 
	 * @return the Environments value.
	 * @see #setEnvironments
	 */
	public Map getEnvironments() {
		return environments;
	}

	/**
	 * Sets the Environments.
	 * 
	 * @param environments the new Environments value.
	 * @see #getEnvironments
	 */
	public void setEnvironments(Map environments) {
		this.environments = environments;
	}

	/**
	 * Gets an environment by id.
	 * 
	 * @param key the ID for the desired environment.
	 * @return the environment or null if not present.
	 */
	public ApplicationEnvironmentBean getEnvironment(String key)
	{
		return (ApplicationEnvironmentBean)environments.get(key);
	}

	
	public List<String> getSupportedProducts()
	{
	    return supportedProducts;
	}

	public void setSupportedProducts(List<String> supportedProducts)
	{
	    this.supportedProducts = supportedProducts;
	}
	
	public boolean isProductSupported(String product)
	{
	    return true;
	}

    public boolean isUseCompanyCodeAsAttrInSecurity() {
        return useCompanyCodeAsAttrInSecurity;
    }

    public void setUseCompanyCodeAsAttrInSecurity(
            boolean useCompanyCodeAsAttrInSecurity) {
        this.useCompanyCodeAsAttrInSecurity = useCompanyCodeAsAttrInSecurity;
    }

    public boolean isUseEnvIdAsAttrInSecurity() {
        return useEnvIdAsAttrInSecurity;
    }

    public void setUseEnvIdAsAttrInSecurity(boolean useEnvIdAsAttrInSecurity) {
        this.useEnvIdAsAttrInSecurity = useEnvIdAsAttrInSecurity;
    }
}