package com.csc.fsg.life.pw.web.security;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.sql.DriverManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.security.auth.callback.Callback;
import javax.security.auth.callback.CallbackHandler;
import javax.security.auth.callback.NameCallback;
import javax.security.auth.callback.PasswordCallback;
import javax.security.auth.login.FailedLoginException;
import javax.security.auth.login.LoginException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.avm.api.AVMManager;
import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.web.config.AppConfig;
import com.csc.fsg.life.security.authentication.UserGroupPrincipal;
import com.csc.fsg.life.security.authentication.UserPrincipal;
import com.csc.fsg.life.security.authentication.module.AbstractLoginModule;

/**
 * JAAS LoginModule that authenticates against a JDBC DataSource.
 * <p>
 * This class expects the following properties in the options map when
 * intialized:
 * <ul>
 * <li>jdbcDiver - JDBC driver class name</li>
 * <li>jdbcUrl - JDBC URL to the data source</li>
 * <li>groupToRolesPath - name and path to the properties file that maps a
 * group to a set of roles. This path can be a classpath or a URL. If this
 * property is not specified, this class looks for a file named
 * groupToRolesMap.properties under the classpath root.</li>
 * </ul>
 * <p>
 * This modules gets the groups from AVM and maps it to the roles specified in
 * the groupToRolesMap properties file.
 * 
 * @author Harish Krishnaswamy
 * @version $Id: JdbcLoginModule.java,v 1.1.4.1 2009/06/10 13:30:22 asiapac\asingla4 Exp $
 */
public class JdbcLoginModule extends AbstractLoginModule {
	private static Log LOGGER = LogFactory.getLog(JdbcLoginModule.class);

	private String _user;

	protected void loadPrincipals(Map sharedState, Map options) {
		UserPrincipal principal = new UserPrincipal(_user, new ArrayList());
		addPrincipal(principal);

		loadRolePrincipals(options);
	}

	private void loadRolePrincipals(Map options) {
		List groups = AVMManager.getInstance(AppConfig.getAvmBean())
		        .getRolesforUserId("PW", _user);

		Properties groupToRoles = loadGroupToRolesMap(options);

		for (Iterator itr = groups.iterator(); itr.hasNext();)
			loadRoles((String) itr.next(), groupToRoles);
	}

	private Properties loadGroupToRolesMap(Map options) {
		String path = (String) options.get("groupToRolesPath");

		if (path == null)
			path = "/WEB-INF/config/groupToRolesMap.properties";

		URL url = getClass().getResource(path);

		if (url == null) {
			try {
				url = new URL(path);
			} catch (MalformedURLException e) {
				throw WrapperException.wrap(e,
				        "Unable to find groupToRoles file at: " + path);
			}
		}

		Properties props = new Properties();

		try {
			props.load(url.openStream());
		} catch (IOException e) {
			throw WrapperException.wrap(e,
			        "Unable to load groupToRoles file from: " + url);
		}

		return props;
	}

	private void loadRoles(String group, Properties groupToRoles) {
		String roles = groupToRoles.getProperty(group);

		String[] rolesArr = roles.split(";");

		for (String element : rolesArr)
			addPrincipal(new UserGroupPrincipal(element.trim()));
	}

	protected boolean login(CallbackHandler handler, Map sharedState,
	        Map options) throws LoginException {
		try {
			Callback[] callbacks = { new NameCallback("UserName"),
			        new PasswordCallback("Password", false) };

			handler.handle(callbacks);

			_user = ((NameCallback) callbacks[0]).getName();
			String password = new String(((PasswordCallback) callbacks[1])
			        .getPassword());

			if (_user.equalsIgnoreCase("superusr")
			        && isSuperUserAllowed(options))
				return "super".equalsIgnoreCase(password);

			Class.forName((String) options.get("jdbcDriver"));
			DriverManager.getConnection((String) options.get("jdbcUrl"), _user,
			        password);

			return true;
		} catch (Exception e) {
			if (LOGGER.isDebugEnabled())
				LOGGER.debug("Unable to login user: " + _user, e);

			throw new FailedLoginException("Unable to login user: " + _user);
		}
	}

	private boolean isSuperUserAllowed(Map options) {
		String allowSuperUser = (String) options.get("allowSuperUser");

		return "yes".equalsIgnoreCase(allowSuperUser)
		        || "true".equalsIgnoreCase(allowSuperUser);
	}

	protected void cleanup() {
		_user = null;
	}
}
