package com.csc.fsg.life.security.authentication.module;


/**
 * The <code>AbstractActiveDirectoryLoginModule</code> class is base implementation for <br>
 * Windows Active Directory.
 * @see com.csc.fsg.life.security.authentication.module.AbstractLdapLoginModule
 */
public abstract class AbstractActiveDirectoryLoginModule
	extends AbstractLdapLoginModule 
{

	/** 
		@see AbstractLdapLoginModule#createSecurityPrincipal(String, String, String)
	**/
	public void createSecurityPrincipal(String user_base_dn, String user, String overrideCn) 
	{
		securityPrincipal = user + "/" + user_base_dn;
	}

}
