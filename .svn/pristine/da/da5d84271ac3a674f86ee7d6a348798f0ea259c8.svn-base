package com.csc.fsg.life.security;

import java.io.Serializable;
import java.util.*;

import javax.security.auth.*;
import com.csc.fsg.life.security.authentication.*;

/* Modifications: ENHT0085 */

/**
 * A class that represents a user that has been authenticated in LDAP.
 */
public class UserSubject implements Serializable{

	protected Subject jaasSubject;

	protected UserPrincipal userPrincipal;
	
	public UserSubject()
	{
	}

	/**
	 * Create a new UserSubject object from Subject returned from JAAS.
	 * 
	 * @param subject the authenticated subject from JAAS.
	 */
	public UserSubject(Subject subject) 
	{
		jaasSubject = subject;
		Set<UserPrincipal> userPrincipalSet = jaasSubject.getPrincipals(UserPrincipal.class);

		// always one user principal for a user with list od userid's
		if (userPrincipalSet.size() > 0)
		userPrincipal = userPrincipalSet.iterator().next();
	}

	/**
	 * Get identity of this user from JAAS.
	 * 
	 * @return UserPrincipal
	 */
	public UserPrincipal getUserPrincipal()
	{
		return userPrincipal;
	}
	
	/**
	 * Get the groups for this user from JAAS.
	 * 
	 * @return the list of groups for this user.
	 **/
	public List<String> getUserGroupsOrRoles() 
	{
		List<String> userGroups = new ArrayList<String>();
		
		// get the userGroup principal
		Set<UserGroupPrincipal> userGroupPrincipalSet = new HashSet();
		if (jaasSubject != null)
			userGroupPrincipalSet = jaasSubject.getPrincipals(UserGroupPrincipal.class);

		// iterate over the usergroupPrincipal Set and get each group
		for (Iterator<UserGroupPrincipal> iter = userGroupPrincipalSet.iterator(); iter.hasNext();) {			
			UserGroupPrincipal userGroupPrincipal = iter.next();
			userGroups.add(userGroupPrincipal.getName());
		}
		return userGroups;
	}

}
