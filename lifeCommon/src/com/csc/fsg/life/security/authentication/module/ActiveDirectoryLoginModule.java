package com.csc.fsg.life.security.authentication.module;

import java.util.Map;

import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.*;
import javax.security.auth.login.LoginException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.security.authentication.BaseLoginModule;
import com.csc.fsg.life.security.authentication.CNOLDAPUtils;


/**
 * <p>
 * The <code> ActiveDirectoryLoginModule </code> class implements methods to 
 * create the search string for the specific to windows Active Directory 
 * structure and finds groups that a given user is member of by implementing 
 * populatePrincipal method
 * <p> 
 */
public class ActiveDirectoryLoginModule extends
		AbstractActiveDirectoryLoginModule implements BaseLoginModule {

	private static Log logger = LogFactory.getLog(ActiveDirectoryLoginModule.class);

	/* (non-Javadoc)
	 * @see com.csc.fsg.life.security.authentication.BaseLoginModule#populatePrincipals(javax.naming.directory.DirContext, java.util.Map, java.util.Map)
	 */
	public void populatePrincipals(DirContext ctx, Map sharedSate, Map options)
			throws NamingException 
	{
		if(logger.isDebugEnabled())
			logger.debug("Populating principal");	

		SearchControls ctls = new SearchControls();

		String filter = "(&(objectclass=organizationalPerson)(memberOf=\"CN=Sample Group\"))";

		NamingEnumeration answer = 
			ctx.search("dc=prd, dc=manulifeusa, dc=com", filter, ctls);

		// print all attributes and values
		logger.debug(toString(answer));
	}

	/**
	 * Return the String representation 
	 * @param answer NamingEnumeration
	 * @return string String
	 * @throws NamingException
	 */
	public String toString(NamingEnumeration answer)
		throws NamingException
	{
		StringBuffer buf = new StringBuffer();

		while (answer.hasMoreElements()) 
		{
			SearchResult element = (SearchResult) answer.nextElement();
			buf.append(">>>");
			buf.append(element.getName());
			buf.append("\n");

			Attributes attrs = element.getAttributes();
			NamingEnumeration allattrs = attrs.getAll();
			while (allattrs.hasMoreElements()) 
			{
				Attribute attr = (Attribute) allattrs.nextElement();
				buf.append("attributes: ");
				buf.append(attr.getID());
				buf.append("\n");

				// get the value for each attribute
				NamingEnumeration allvalue = attr.getAll();
				while (allvalue.hasMoreElements()) 
				{
					// String value = (String) allvalue.nextElement();
					buf.append("value: ");
					buf.append(allvalue.nextElement());
					buf.append("\n");
				}
			}
		}

		return buf.toString();
	}
// SHK
	public void cnoPopulatePrincipals(CNOLDAPUtils util, DirContext ctx, String member, Map sharedState, Map options) throws NamingException, LoginException {
		// this is not used here
	}
// SHK
}
