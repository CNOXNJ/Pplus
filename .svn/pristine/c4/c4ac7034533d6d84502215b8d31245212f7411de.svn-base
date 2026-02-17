/**
 * 
 */
package com.csc.fsg.life.common.util;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

/**
 * 
 */
public class ApplicationContextUtils implements ApplicationContextAware {

	protected static ApplicationContext applicationContext = null;

	/*
	 * (non-Javadoc)
	 * 
	 * @see org.springframework.context.ApplicationContextAware#setApplicationContext(org.springframework.context.ApplicationContext)
	 */
	public void setApplicationContext(ApplicationContext applicationContext)
			throws BeansException {
		this.applicationContext = applicationContext;
	}

	public static Object getBean(String name) {
		Object bean = applicationContext.getBean(name);
		return bean;
	}
}
