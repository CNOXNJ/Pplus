package com.csc.fsg.life.xg.ws;

import java.security.GeneralSecurityException;

import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.security.BaseSecurityManager;

// SHK
@SuppressWarnings("serial")
public class XMLGRuntimeUserContext extends PPlusUserContext {
	public void login(String userId, String userPassword) throws GeneralSecurityException {	 
		BaseSecurityManager baseSecurityManager = getSecurityManager();
		userSubject = baseSecurityManager.login(userId, userPassword);

		setUserId(userId);
		setUserIdE(encrypt(userId));
		setPasswordE(encrypt(userPassword));
	}

	public BaseSecurityManager getSecurityManager() {
		BaseSecurityManager baseSecurityManager = new XMLGRuntimeSecurityManager("PPLUS");		
		return baseSecurityManager;
	}
}
// SHK
