package com.csc.fsg.life.pw.web.config;

import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.web.context.WebApplicationContext;

import com.csc.fsg.life.avm.environments.AVMConfigBean;
import com.csc.fsg.life.pw.web.environment.*;

/** Modifications: T0113 */

public class AppConfig {

	private static  WebApplicationContext context= null;
	
	public static WebApplicationContext getContext() {
		return context;
	}
	
	public static void setContext(WebApplicationContext context) {
		AppConfig.context = context;
	}
	
	public static AVMConfigBean getAvmBean() {
		return (AVMConfigBean) context.getBean("AVMConfigBean");
	}

	public static EnvProperties getEnvProps(String envId) {
		EnvProperties props = null;
		try{
			props = (EnvProperties)context.getBean(envId+"Props");
		}catch (NoSuchBeanDefinitionException e) {
			props = (EnvProperties)context.getBean("envProps");
		}
		return props;	
	}
}
