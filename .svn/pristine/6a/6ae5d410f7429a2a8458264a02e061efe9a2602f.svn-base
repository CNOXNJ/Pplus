package com.csc.fsg.life.pw.web.controller;

import java.io.*;
import java.util.*;

import javax.servlet.*;
import javax.servlet.http.*;

import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.config.*;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.FileUpload;

/* Modifications: CCC-20420 (V-D939), CCCV-E190, V-E190, V-E105, T0091, ENH961 */

/* CCC-20420 (V-D939) Import directory changed to user directory
 * CCCV-E190 Support incremental responses
 */

public class ControllerServlet extends BaseHttpServlet {

	final static String PEP = "<PEP>";

	public void init(ServletConfig config) throws ServletException {
		super.init(config);

		WebApplicationContext wac = WebApplicationContextUtils
        .getRequiredWebApplicationContext(getServletContext());
		
		AppConfig.setContext(wac);

		log = PWServerLogManager.getLog(ControllerServlet.class.getPackage()
		        .getName());

		try {
				EnvironmentManager.getInstance().init();
		} catch (Exception e) {
			log.info("Error while initializing the Environment Manager "
			        + e.getMessage());
		}
	}
	

	public void handleRequest(BufferedReader br, HttpServletRequest req,
	        HttpServletResponse res) throws ServletException, IOException,
	        Exception {
		IRequest request = null;
		boolean sessionUpdated = false;
		try {

			handleAppLogin(req);

			Object user = getAttribute("pwUser", SCOPE_SESSION, req);

			request = getReqObj(br, req);
			// V1 SPR 77 - set transient pep in User object
			if ( user != null )
				((User) user).setPep(EnvironmentManager.getInstance().getDefaultPep());
			request.setUser((User) user);

			String actionName = request.getActionName();
			IAction action = getBusinessObject(actionName);

			IResponse response = getResponseObject(request, res);
			action.process(request, response);

			sessionUpdated = updateSession(request, req);
			sendResponse(response, req, res);

		}catch (Throwable e) {
			// CCCV-E105 send error as data in the case of incremental response
			if ( request != null ) {
				IResponse response = getResponseObject(request, res);
				if ( response.isIncrementalResponse() ) {
					log.info(e.getMessage(), e);
					response.print(e.getMessage());
					response.close();
				} else {
					throw WrapperException.wrap(e);
				}
			} else {
				throw WrapperException.wrap(e);
			}
		} finally {
			if (!sessionUpdated)
				updateSession(request, req);
		}
	}

	
	private boolean updateSession(IRequest reqObj, HttpServletRequest req)
	        throws Exception {

		if (reqObj == null)
			return false;
		PWSession pwSession = reqObj.getSession();

		List<String> removedKeys = pwSession.getRemovedKeys();
		if (!removedKeys.isEmpty()) {
			for (int i = 0; i < removedKeys.size(); i++)
				removeAttribute(removedKeys.get(i), SCOPE_SESSION, req);
		}

		Map<Object, Object> sessionMap = pwSession.getSession();
		Iterator<Object> iter = sessionMap.keySet().iterator();
		while (iter.hasNext()) {
			String key = (String) iter.next();
			Object value = sessionMap.get(key);

			/** TODO code it generic to all obj */
			if (value instanceof HttpSessionListener)
				handleHTTPListener(reqObj, req, key, value);
			else
				setAttribute(key, value, SCOPE_SESSION, req);
		}
		return true;
	}

	private void handleAppLogin(HttpServletRequest req) {
		/** Create a session for application login */
		String mode = req.getParameter("app_login");
		if (mode != null && mode.equals("true")) {
			HttpSession session = req.getSession(true);
			// session.setAttribute("pwUser","SUPERUSR");
		}

	}

	private void handleHTTPListener(IRequest reqObj, HttpServletRequest req,
	        String key, Object value) throws Exception, AssertionException {

		HttpSessionListener tempObject = (HttpSessionListener) value;

		Object inMemeory = getAttribute(key, IRequest.SCOPE_SESSION, req);

		if (inMemeory != null) {
			((HttpSessionListener) inMemeory).setApplyPromoteFlag(tempObject
			        .isApplyPromoteFlagSet());
			((HttpSessionListener) inMemeory).setUnLockRequest(tempObject
			        .isUnLockRequest());
		} else {
			setAttribute(key, tempObject, SCOPE_SESSION, req);
		}

	}

	private IRequest getReqObj(BufferedReader br, HttpServletRequest req)
	        throws Exception {

		IRequest request = new BaseRequest();
		request.setReader(br);

		HashMap formData = null;

		if (isMultiPartFormData(req))
			formData = getMultiFormData(req);
		else
			formData = getFormData(req);

		request.setRequest(formData);

		String actionName = null;

		actionName = (String) formData.get("action");
		if (actionName == null && br != null)
			actionName = br.readLine();

		request.setActionName(actionName);

		request.setContentType(req.getContentType());
		request.setRemoteAddr(req.getRemoteAddr());

		// ENH961 - set HTTP session in PWSession
		HttpSession session = req.getSession(false);
		PWSession pwSession = new PWSession(session);
		pwSession.setSessionID(session.getId());
		Enumeration enum1 = session.getAttributeNames();

		pwSession.setAttribute("MaxInactiveInterval", session
		        .getMaxInactiveInterval()
		        + "");

		while (enum1.hasMoreElements()) {
			String key = (String) enum1.nextElement();
			Object value = session.getAttribute(key);
			pwSession.setAttribute(key, value);
		}

		request.setSession(pwSession);

		request.setContextPath(req.getContextPath());

		if (req.getParameter(Constants.INC_RES)!=null)
			request.setIncrementalResponse(true);
		return request;
	}

	private void sendResponse(IResponse resObj, HttpServletRequest req,
	        HttpServletResponse res) throws Exception {

		if (resObj.isIncrementalResponse()){
			//response already sent
			resObj.close();
			return;
		}
		
		res.setContentType(resObj.getContentType());
		setResponseHeader(resObj.getHeader(), res);
			
		if (resObj.getForwardURL() != null)
			redirectServer(req, res, resObj.getForwardURL());
		else if (resObj.getRedirectURL() != null)
			redirectBrowser(res, resObj.getRedirectURL());
		else 
		{
			PrintWriter out = getPrintWriter(req, res);
			out.print(resObj.getResponse().toString());
			out.flush();
			out.close();
		}
		
	}


	private void setResponseHeader(HashMap<String, String> headerInfo, HttpServletResponse res) {
		Iterator<String> iter = headerInfo.keySet().iterator();
		while (iter.hasNext()) {
			String key = iter.next();
			String value = headerInfo.get(key);
			res.setHeader(key, value);
		}
	}

	private HashMap<String, Object> getMultiFormData(HttpServletRequest req) throws IOException {

		HashMap<String, Object> formData = new HashMap<String, Object>();

		FileUpload upload = new FileUpload();
		/** CCC-20420 (V-D939)*/
		upload.setSavePath(System.getProperty("user.dir"));
		upload.doUpload(req);

		Iterator enum1 = upload.getFields();

		while (enum1.hasNext()) {
			Map.Entry entry = (Map.Entry) enum1.next();
			String sCurrentKey = (String) entry.getKey();
			String sUserValue = (String) entry.getValue();
			if (sUserValue != null)
				formData.put(sCurrentKey, sUserValue);
		}

		File f = new File(upload.getSavePath() + upload.getFilename());
		formData.put("file_name", upload.getFilename());
		formData.put("file", f);

		return formData;
	}

	private HashMap<String, Object> getFormData(HttpServletRequest req) {

		HashMap<String, Object> formData = new HashMap<String, Object>();
		Enumeration eFormDataKeys = req.getParameterNames();

		while (eFormDataKeys.hasMoreElements()) {
			String sCurrentKey = (String) eFormDataKeys.nextElement();
			String[] sUserValues = req.getParameterValues(sCurrentKey);
			if (sUserValues.length > 1)
				formData.put(sCurrentKey, sUserValues);
			else
				formData.put(sCurrentKey, new String(sUserValues[0]));

		}
		return formData;
	}

	private IAction getBusinessObject(String sActionName) throws Exception {
		IAction businessObject = null;
		try {

			Class c = Class.forName(sActionName);
			businessObject = (IAction) c.newInstance();
		} catch (InstantiationException instantiationException) {
			throw WrapperException.wrap(instantiationException);

		} catch (IllegalAccessException illegalAccessException) {
			throw WrapperException.wrap(illegalAccessException);
		}

		return businessObject;
	}
	
	private IResponse getResponseObject(IRequest request,HttpServletResponse res) throws Exception {
		if (request.isIncrementalResponse())
			return new IncrementalResponse(res);
		else
			return new BufferedResponse();
	}

}
