package com.csc.fsg.life.biz.service;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.biz.bo.XgErrorArea;


/**
   Helper interface used to let projects build error messages 
   in different ways.
**/
public interface ErrorMessageManager
{

	/**
	   Called to initialize the error message for this request.
	**/
	public void initErrors(XgErrorArea errorArea, UserContext userContext);


	/**
	   Called to build a single error message.
	**/
	public String buildErrorMessage(String errorCode);

}
