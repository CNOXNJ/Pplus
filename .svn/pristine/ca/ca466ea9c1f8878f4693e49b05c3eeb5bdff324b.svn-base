package com.csc.fsg.life.webapp.util;

import javax.crypto.BadPaddingException;
import javax.faces.application.ViewExpiredException;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;

public class ErrorHandler {

	public void handleException(FacesContext fc, Exception e)
	{
		ExternalContext externalContext = fc.getExternalContext();
		HttpServletRequest request = (HttpServletRequest) externalContext.getRequest();

		if (e instanceof ViewExpiredException || e instanceof BadPaddingException) {
			redirect(fc, "/login.jsf?loginmsg=Session has expired. Please log in.");
		} else {
			request.getSession(false).setAttribute("servlet.exception", e);
			redirect(fc, "/error.jsf");
		}
	}
   
	public void handleThrowable(FacesContext fc, Throwable t)
	{
		ExternalContext externalContext = fc.getExternalContext();
		HttpServletRequest request = (HttpServletRequest) externalContext.getRequest();

		request.getSession(false).setAttribute("servlet.exception", t);
		redirect(fc, "/error.jsf");
	}
	
	void redirect(FacesContext fc, String page)
	{
		try {
			ExternalContext externalContext = fc.getExternalContext();
			HttpServletRequest request = (HttpServletRequest) externalContext.getRequest();
			externalContext.redirect(request.getContextPath() + page);
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
}
