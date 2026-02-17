package com.csc.fsg.life.avm.arch.service;

import java.io.Serializable;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

import com.csc.fsg.life.avm.arch.common.AvmConstants;
import com.csc.fsg.life.biz.service.BusinessService;


public abstract class AvmBusinessService extends BusinessService
	implements Serializable, ApplicationContextAware, AvmConstants
{
	protected ApplicationContext applicationContext = null;

	/**
	 * Callback method used by Spring to inject a reference to Application
	 * Context.
	 */
	public void setApplicationContext(ApplicationContext applicationContext)
		throws BeansException
	{
		this.applicationContext = applicationContext;
	}

	/**
	 * Get the Spring managed bean with the given name.
	 * 
	 * @param name
	 *            Name of the bean to return.
	 * 
	 * @return Object Instance of bean keyed by given name.
	 */
	protected Object getBean(String name)
	{
		if (applicationContext == null)
		{
			// getBean called before Application Context has been initialized.
			throw new IllegalStateException();
		}
		else
		{
			Object bean = applicationContext.getBean(name);
			return bean;
		}
	}

	/**
	 * Return type (Class) associated with the given bean name.
	 * 
	 * @param name
	 *            Name of the bean, whose type is to be returned.
	 * 
	 * @return Class
	 */
	protected Class getBeanType(String name)
	{
		Class type = applicationContext.getType(name);
		return type;
	}
}
