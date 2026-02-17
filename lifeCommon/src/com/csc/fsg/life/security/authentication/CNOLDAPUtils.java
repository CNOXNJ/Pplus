package com.csc.fsg.life.security.authentication;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.security.auth.login.LoginException;

import com.csc.fsg.life.exceptions.WrapperException;

/**
   A LDAP utility class to search LDAP driectory.  This is a singleton.
 */
public class CNOLDAPUtils {
	private static CNOLDAPUtils instance;

	public synchronized static CNOLDAPUtils getInstance() {
		if (instance == null)
            instance = new CNOLDAPUtils();
		return instance;		
	}

	public Map<String, String> getUserName(Map<String, String> options, String userID) {
		Map<String, String> ldapMap = new HashMap<String, String>();
		ldapMap.put("user", userID);

		String Service_Account_Pwd = (String) options.get("SERVICE_ACCOUNT_PW");
		String providerurl = (String) options.get("PROVIDER_URL");

		String security_authentication = (String) options.get("SECURITY_AUTHENTICATION");
		if (security_authentication == null) {
			security_authentication = "simple";
		}

		StringBuffer Service_Account_DN = new StringBuffer((String) options.get("SERVICE_ACCOUNT_DN"));
		int ix = Service_Account_DN.indexOf(",");
		if (ix > 0) {
			Service_Account_DN.insert(ix, "\\");
		}

		Hashtable<String,String> env = new Hashtable<String,String>(5);
		env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
		env.put(Context.PROVIDER_URL, providerurl);
		env.put(Context.SECURITY_AUTHENTICATION, security_authentication);
		env.put(Context.SECURITY_PRINCIPAL, Service_Account_DN.toString());
		env.put(Context.SECURITY_CREDENTIALS, Service_Account_Pwd);

		try {
			DirContext ctx = new InitialDirContext(env);
			SearchControls identifySearchCtls = new SearchControls();
			identifySearchCtls.setSearchScope(SearchControls.SUBTREE_SCOPE);
			String identifyFilter="sAMAccountName=" + userID;
			String baseDN = (String) options.get("BASE_DN");
			NamingEnumeration<SearchResult> results = ctx.search(baseDN, identifyFilter, identifySearchCtls);
			if (results.hasMore()) {
				SearchResult sr = (SearchResult) results.next();
				Attributes attrs = sr.getAttributes();
				Attribute ar = attrs.get("distinguishedName");
				if (ar != null) {
					String employeeDN = ar.toString();
					employeeDN = employeeDN.replaceAll("distinguishedName:","").trim();
					ldapMap.put("user", employeeDN);
				}
				ar = attrs.get("memberOf");
				if (ar != null) {
					String memberOf = ar.toString().substring(9);
					ldapMap.put("member", memberOf);
				}
			}
			ctx.close();
		}
		catch (Exception e) {
			throw WrapperException.wrap(e);
		}

		return ldapMap;
	}

	public List<String> searchMemebers(String member, String application) throws LoginException {
		List<String> groups = new ArrayList<String>();
		StringBuffer list = new StringBuffer(member);

		int ix1 = list.lastIndexOf(",OU=AppGroups,OU=UserGroups,DC=conseco,DC=ad");
		while (ix1 > 0) {
			int ix2 = list.lastIndexOf(" CN=", ix1);
			if (ix2 >= 0) {
				String group = list.substring(ix2 + 4, ix1);
				group = removeSpaces(group);

				if (application.equals("PPLUS")) {
					if (group.substring(0, 3).equalsIgnoreCase("pps")
					 && !group.substring(2, 5).contains("_")) {
						groups.add(group);
					}
				} else if (group.substring(0, application.length()).equalsIgnoreCase(application)) {
					groups.add(group);
				}				
					
				list.delete(ix2, list.length());
			}
			ix1 = list.lastIndexOf(",OU=AppGroups,OU=UserGroups,DC=conseco,DC=ad");
		}

		if (groups.isEmpty()) {
			throw new LoginException("No groups defined for given user");
		}

		return groups;
	}

	private String removeSpaces(String input) {
		StringBuffer output = new StringBuffer(input);

		int ix = output.indexOf(" ");
		while (ix > 0) {
			output.deleteCharAt(ix);
			ix = output.indexOf(" ");
		}

		return output.toString();
	}
}
