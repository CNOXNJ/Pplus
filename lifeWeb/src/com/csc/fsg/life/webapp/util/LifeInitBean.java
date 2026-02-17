package com.csc.fsg.life.webapp.util;

import com.csc.fsg.life.biz.exception.BusinessException;

/**
   Interface for backing beans that need to do initialization.
**/
public interface LifeInitBean
{
	/**
	   JSF doesn't provide a way to configure an initialization method which will
	   be called after the contructor and all framework setters. By convention,
	   our backing beans use this method. It's triggered by a JSF component
	   directly calling "startRenderResponse".
	   @throws BusinessException If there is an exception during initialization.
	**/
	public void init() throws BusinessException;

}
