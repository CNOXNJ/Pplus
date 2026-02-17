package com.csc.fsg.life.xg.ws;

import java.security.GeneralSecurityException;

import com.csc.fsg.life.pplus.security.PPlusSecurityManager;
import com.csc.fsg.life.security.BaseSecurityManager;
import com.csc.fsg.life.security.UserSubject;

// SHK
public class XMLGRuntimeSecurityManager extends PPlusSecurityManager {
	public XMLGRuntimeSecurityManager(String applicationName) {
		super(applicationName);
	}

	public UserSubject login(String userId, String password) throws GeneralSecurityException {
		// XML Gateway Runtime does not use LDAP security
		return new UserSubject();
	}
}
// SHK
