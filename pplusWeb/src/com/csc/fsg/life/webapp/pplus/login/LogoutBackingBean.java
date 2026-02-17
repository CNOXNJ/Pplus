package com.csc.fsg.life.webapp.pplus.login;

// J2EE
import java.io.Serializable;

import javax.servlet.http.HttpSession;

import com.csc.fsg.life.webapp.common.BaseBackingBean;
import com.csc.fsg.life.webapp.util.FacesUtils;


/**
   Generic login bean.
**/
public class LogoutBackingBean
	extends BaseBackingBean
	implements Serializable
{
	/**
	   Method called when actually attempting to login.
	**/
	public String logout()
	{
		System.out.println("Logging out ....");

		HttpSession session = FacesUtils.getSession();
		session.invalidate();
		
		return "LOGOUT_SUCCESS";
	}

}
