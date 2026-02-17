package com.csc.fsg.life.avm.context;

import java.io.Serializable;

import com.csc.fsg.life.common.util.ApplicationContextUtils;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.security.BaseSecurityManager;

/* Modifications: ENHT0085 */

/**
 **/
public class AvmUserContext extends UserContext implements Serializable {

    private boolean setupUpdatePermitted = false;
    private boolean businessUpdatePermitted = false;
        
    public void setSetupUpdatePermitted(boolean b)
    {
        setupUpdatePermitted = b;
    }
    
    public boolean isSetupUpdatePermitted()
    {
        return setupUpdatePermitted;
    }
    
    public void setBusinessUpdatePermitted(boolean b)
    {
        businessUpdatePermitted = b;
    }
    
    public boolean isBusinessUpdatePermitted()
    {
        return businessUpdatePermitted;
    }
    
    public BaseSecurityManager getSecurityManager() {
    	BaseSecurityManager baseSecurityManager = (BaseSecurityManager)ApplicationContextUtils.getBean("avmSecurityManager");
		return baseSecurityManager;
	}
}
