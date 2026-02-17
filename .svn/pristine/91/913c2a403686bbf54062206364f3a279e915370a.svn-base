package com.csc.fsg.life.security.authentication.callback;
import java.io.IOException;

import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.NameCallback;
import javax.security.auth.callback.PasswordCallback;
import javax.security.auth.callback.UnsupportedCallbackException;



/**
 * <p> The <code>UserIdPasswordCallbackHandler</code> is used by
 * JaasSecurityManager to interact with the application to retrieve 
 * authentication data username and password
 * 
 * @see com.csc.fsg.life.security.authentication.JaasSecurityManager
 * @see javax.security.auth.callback.CallbackHandler
 */
public class UserIdPasswordCallbackHandler implements CallbackHandler {
	private String userName;	
	private String passWord;

	
	/**
	 * Default Constructor for userida and password
	 * @param userName
	 * @param passWord
	 */
	public UserIdPasswordCallbackHandler(String userName,String passWord)
	{
		this.userName = userName;
		this.passWord = passWord;
	}

	/* (non-Javadoc)
	 * @see javax.security.auth.callback.CallbackHandler#handle(javax.security.auth.callback.Callback[])
	 */
	public void handle(Callback[] callbacks)
		throws IOException, UnsupportedCallbackException {
			
		for (int i = 0; i < callbacks.length; i++) {
			Callback callback = callbacks[i];
			if(callback instanceof NameCallback)
			{
				NameCallback nameCallback =(NameCallback)callback;
				nameCallback.setName(userName);				
			}
			else if(callback instanceof PasswordCallback)
			{
				PasswordCallback passWordCallBack = (PasswordCallback)callback;
				passWordCallBack.setPassword(passWord.toCharArray());				
			}
			
			
		}			
	}
	
	

}
