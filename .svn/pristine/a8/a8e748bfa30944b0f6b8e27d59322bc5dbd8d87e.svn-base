package com.csc.fsg.life.webapp.event;

import javax.servlet.ServletContext;

import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.webapp.util.FacesUtils;

public class BaseEventConditionHandler
{
    protected Object getBean(String name)
    {
        ServletContext servletContext = FacesUtils.getServletContext();
        ApplicationContext context = 
            WebApplicationContextUtils.getWebApplicationContext(servletContext);
        return context.getBean(name);
    }
    
    protected ServiceParam buildServiceParam(UserContext userContext)
    {
        ServiceParam param = new ServiceParam();
        param.setUserContext(userContext);
        
        return param;
    }
}
