package com.csc.fsg.life.webapp.xg.common;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.security.BaseSecurityManager;
import com.csc.fsg.life.webapp.xg.lib.exceptions.XGLoginException;
import com.csc.fsg.life.webapp.xg.lib.exceptions.XGRetryException;
import com.csc.fsg.life.xg.common.UserData;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.db.EnvironmentBean;
import com.csc.fsg.life.xg.db.EnvironmentFactory;

/**
 * This class provides the roles associated with a user as well as authority
 * associated with each component of a role.
 */
public class AuthenticationData {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private static final String XG_IDENTIFIER = "xgresource";

	private String userId = null;
	private String password = null;
	private String envKey;

	/**
	 * User id parametric constructor.
	 * 
	 * @param user the user
	 * @param pass the pass
	 * @param envKey the env key
	 */
	public AuthenticationData(String user, String pass, String envKey) {

		userId = user;
		password = pass;
		this.envKey = envKey;
	}

	/**
	 * This method checks for user, whether user is valid user or not and user
	 * has update authority.
	 * 
	 * @return true, if user has update authority. false, if the user has only
	 *         inquiry authority.
	 * @throws XGRetryException
	 */
	public boolean isAuthorizationPass() throws XGRetryException {

		try {
			EnvironmentBean env = EnvironmentFactory.getEnvironment(envKey);
			UserContext userContext = env.getUserContext();
			userContext.login(userId, password);

			// Get the security manager
			BaseSecurityManager bsm = userContext.getSecurityManager();
			if (bsm == null) {
				throw new XGLoginException("No Security manager configured");
			}
			boolean updateAuthority = bsm.hasAddInquiryUpdateAuthority(userContext, XG_IDENTIFIER, UserData.UPDATE);
			// if no update authority check for inquiry
			if (!updateAuthority) {
				boolean inquiryAuthority = bsm.hasAddInquiryUpdateAuthority(userContext, XG_IDENTIFIER, UserData.INQUIRY);
				if (!inquiryAuthority) {
					throw new XGLoginException(
							"Proper Role has not been defined for the user :" + userId);
				}
			}
			return updateAuthority;
		} catch (Exception e) {
			log.error("Exception authorizing the user", e);
			throw new XGRetryException("/jsp/login.jsp?retry=yes&error="
					+ e.getMessage(), e);
		}
	}
}
