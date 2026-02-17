
package com.csc.fsg.life.pw.web.security;

import java.util.ArrayList;

import com.csc.fsg.life.avm.api.AVMManager;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.security.BaseSecurityManager;

/* Modifications: T0120 */

public class PWSecurityManager extends BaseSecurityManager {

	public PWSecurityManager(String applicationName)
	{
		super(applicationName);
	}

	private void getEnvironment(UserContext context,ArrayList<String> resourceList) 
	{
	
		/**
		 * check for current AVM environment the user is logged into if
		 * application is not supporting multiple environments then use the
		 * only AVM environment user is logged into
		 */
		String avmEnvironment = null;
		avmEnvironment = context.getCurrentAvmEnvironment();
		if (avmEnvironment == null)
			avmEnvironment = AVMManager.getInstance().getAvmConfigBean().getEnvironmentId();
	
		resourceList.add("environment");
		resourceList.add(avmEnvironment);
	}
	
}
