package com.csc.fsg.life.avm.security;

import java.security.*;
import java.util.*;

import com.csc.fsg.life.security.*;

/* Modifications: T0120 */
/**
 * This class provides AVM-specific functionality of Security Manager.
 */
public class AvmSecurityManager
	extends BaseSecurityManager
{
	private static final String ROLE = "role";
	private static final String RESOURCE_ID = "resource-id";
	private static final String ACTION_ID = "action-id";
	private static final String ENVIRONMENT = "environment";
	private static final String COMPANY = "company";
	private static final String VIEW = "view";
	private static final String UPDATE = "update";
	private static final String[] AVMRESOURCES = { "resource-id", "avmresource" };
	private static final String[] AVMUSER_ACTIONS = { "action-id", "INQUIRY" };
	private static final String[] AVMPOWER_ACTIONS = { "action-id", "UPDATE" };
	private static final String[] AVMSUPER_ACTIONS = { "action-id", "AVMSETUP" };
	private static final String[] SECSUPER_ACTIONS = { "action-id", "AVMSECURITY" };

	public AvmSecurityManager(String applicationName)
	{
		super(applicationName);
	}
	
	/**
	 * Return a flag indicating whether the page update action is permitted for
	 * a user associated with the given list of roles.
	 * 
	 * @param roleList
	 *            The list of role names associated with the current user.
	 * @return boolean Indicate whether or not the permission is granted.
	 */
	public boolean isPageUpdatePermitted(List roleList)
	{
		if (!ldapConfigured)
			return true;
// SHK
		try {
			String role = (String) roleList.get(0);
			if (role.substring(0, 12).equalsIgnoreCase("avmpoweruser")) {
				return true;
			}
		}
		catch (Throwable t) {
			// do nothing and let base system security do it's thing
		}
// SHK
		String[] roles = buildRoles(roleList);
		boolean isPermitted = basePep.isPermitted(roles, AVMRESOURCES, AVMPOWER_ACTIONS);
		return isPermitted;
	}

	/**
	 * Return a flag indicating whether the setup action is permitted for a user
	 * associated with the given list of roles.
	 * 
	 * @param roleList
	 *            The list of role names associated with the current user.
	 * @return boolean Indicate whether or not the permission is granted.
	 */
	public boolean isSetupPermitted(List roleList)
	{
		if (!ldapConfigured)
			return true;
// SHK
		try {
			String role = (String) roleList.get(0);
			if (role.substring(0, 12).equalsIgnoreCase("avmsuperuser")) {
				return true;
			}
		}
		catch (Throwable t) {
			// do nothing and let base system security do it's thing
		}
// SHK
		String[] roles = buildRoles(roleList);
		boolean isPermitted = basePep.isPermitted(roles, AVMRESOURCES, AVMSUPER_ACTIONS);
		return isPermitted;
	}

	/**
	 * Return a flag indicating whether the security action is permitted for a
	 * user associated with the given list of roles.
	 * 
	 * @param roleList
	 *            The list of role names associated with the current user.
	 * @return boolean Indicate whether or not the permission is granted.
	 */
	public boolean isSecurityPermitted(List roleList)
	{
		if (!ldapConfigured)
			return true;

		String[] roles = buildRoles(roleList);
		boolean isPermitted = basePep.isPermitted(roles, AVMRESOURCES, SECSUPER_ACTIONS);
		return isPermitted;
	}

	/**
	 * Build a role array in format suitable for use on call to BasePep.
	 */
	private String[] buildRoles(List roleList)
	{
		String[] roles = new String[roleList.size() * 2];
		int i = 0;

		for (Iterator it = roleList.iterator(); it.hasNext();)
		{
			String role = (String) it.next();
			roles[i++] = ROLE;
			roles[i++] = role;
		}

		return roles;
	}
}
