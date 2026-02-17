package com.csc.fsg.life.pw.web.actions;

import java.security.GeneralSecurityException;
import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.avm.api.AVMManager;
import com.csc.fsg.life.avm.environments.AVMConfigBean;
import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.config.*;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.security.UserSubject;
import com.csc.fsg.life.security.authentication.UserPrincipal;

/* Modifications: T0091, T0113, WMABASEIXI-3067 */
// WMABASEIXI-3067 - remove "GET_USERS" and unused session attributes

public class SecurityAction extends BaseAction {

	private static Log _log = PWServerLogManager.getLog(SecurityAction.class
	        .getPackage().getName());
	
	private void validateUser(IRequest reqObj, IResponse res) throws Exception {

		HashMap req = reqObj.getRequest();
		boolean pwApp = getRequestParam(req, "pw").equalsIgnoreCase(
		        "Application");
		String userid = Utils.safeTrim(getRequestParam(req, "userid"));
		String password = Utils.safeTrim(getRequestParam(req, "passwd"));
		
		String product = Utils.safeTrim(getRequestParam(req, "combo"));
		if (product==null || product.trim().length()==0)
			product = (String)ProductManager.getInstance().getProducts().keySet().iterator().next();
		
		String userInfoIn = getRequestParam(req, "appKey");
		if (userInfoIn != null && userInfoIn.trim().length() > 0){
			int endPassword = userInfoIn.indexOf("!$");
			password = decryption(userInfoIn.substring(1,endPassword));
			userid = decryption(userInfoIn.substring(endPassword + 2));
			product = "WMA";
		}
		
		if ( userid != null )
			userid = userid.toUpperCase();
		
		StringBuffer message = new StringBuffer();
		boolean authorized = isAuthorized(reqObj, userid, password, product, message);

		if (authorized) {

			if (getRequestParam(req, "pw") != null) {
				if (!pwApp) {
				//	if (PWConfigBean.getInstance().getHost() != null)
					//	res.setRedirectURL(PWConfigBean.getInstance()
					//	        .getHost()
					//	        + reqObj.getContextPath()
					//	        + "/jsp/ProductWizard.jsp");
					//else
						res.setRedirectURL(reqObj.getContextPath()
						        + "/jsp/ProductWizard.jsp");
				} else
					res.print("Login Successful");

			}
		} else {
			res.setRedirectURL(reqObj.getContextPath()
			        + "/jsp/login.jsp?retry=yes&error=" + message);
		}
	}

	private boolean isAuthorized(IRequest reqObj, String userId,
	        String password, String product, final StringBuffer message) {
		if ((userId == null) || (userId.trim().length() == 0)) {
			message.append("User ID is not provided.\n");
			return false;
		}

		_log.info("Authenticating user " + userId);
		try {

			UserSubject userSubject = EnvironmentManager.getInstance().getSecurityManager().login(userId, password);

			AVMConfigBean bean = ProductManager.getInstance().getProduct(product).getAvmBean();
			AVMManager avManager = AVMManager.getInstance(bean);
			UserPrincipal userPrincipal = userSubject.getUserPrincipal();
			Set<String> userRoles = null;
			
			//Demo mode
			if (userPrincipal==null){ 
				userPrincipal = new UserPrincipal(userId, new ArrayList());
				userRoles = new HashSet<String>();
				userRoles.add("pwsuper");
			}else{
				userRoles = getUserRoles(userSubject);
			}
			
			Iterator<Environment> environments = EnvironmentManager.getInstance().getEnvironments().values().iterator();
			Set<EnvironmentElement> applicableEnvs = new HashSet<EnvironmentElement>();
			while (environments.hasNext()){
				Environment environment = environments.next();
				applicableEnvs.add(environment.getEnvironmentElement());
			}
				
			User user = new User(userPrincipal,userRoles, EnvironmentManager.getInstance().getDefaultPep(),applicableEnvs);
			user.setAppKey(decryption("+"+password+"!$"+userId));
			user.setProductSelected(product);
			reqObj.setAttribute("pwUser", user, IRequest.SCOPE_SESSION);
			return true;
			
		} catch (GeneralSecurityException e1) {

			message.append("User name and password not found.\n");
			_log.error("User " + userId + ": " + e1.getMessage());
			return false;
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}
	}

	private Set<String> getUserRoles(UserSubject subject) {
		Set<String> userRoles = new HashSet<String>();
		List list = subject.getUserGroupsOrRoles();
		for (Object element : subject.getUserGroupsOrRoles())
			userRoles.add((String)element);
		return userRoles;
	}

	public void process(IRequest reqObj, IResponse res) throws Exception {

		HashMap req = reqObj.getRequest();
		String action = getRequestParam(req, "pwaction").trim();

		if (action.equals("LOGIN")) {
			validateUser(reqObj, res);
		} else if (action.equals("GET_LOGGED_IN_USER")
		        || action.equals("GET_USER")) {
			res.print(reqObj.getUser().toTabbedString());
		}

	}
		
	
	private static String decryption(String inString) {
		String encString = "";
		for (int i = 0; i < inString.length(); i++) {
			char c = inString.charAt(i);
			if (c >= 'a' && c <= 'm')
				c += 13;
			else if (c >= 'n' && c <= 'z')
				c -= 13;
			else if (c >= 'A' && c <= 'M')
				c += 13;
			else if (c >= 'A' && c <= 'Z')
				c -= 13;
			encString += c;
		}
		return encString;
	}


}
