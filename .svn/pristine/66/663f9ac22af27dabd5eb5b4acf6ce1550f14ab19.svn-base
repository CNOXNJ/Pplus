package com.csc.fsg.life.pw.web.controller;

import com.csc.fsg.life.pw.common.User;
import java.io.BufferedReader;
import java.util.HashMap;

/** Modifications V-E190, V-E105, T0091 */
public class BaseRequest implements IRequest {
	private HashMap request = null;

	private BufferedReader reader = null;

	private HashMap<String, Object> reqAttributes = null;

	private User user = null;

	private PWSession session = null;

	private String contentType = null;

	private String remoteAddr;

	private String actionName;

	private String contextPath;

	private Object policyObject;
	
	private boolean isIncrementalResponse;

	public BaseRequest() {
		super();
		request = new HashMap();
		reqAttributes = new HashMap<String, Object>();
	}

	public HashMap getRequest() {
		return request;
	}

	public User getUser() {
		return user;
	}

	public void setRequest(HashMap map) {
		request = map;
	}

	public void setSession(PWSession map) {
		session = map;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public BufferedReader getReader() {
		return reader;
	}

	public void setReader(BufferedReader obj) {
		reader = obj;
	}

	public String getContentType() {
		return contentType;
	}

	public void setContentType(String string) {
		contentType = string;
	}

	public PWSession getSession() {
		return session;
	}

	public Object getAttribute(String key, int scope) throws Exception {

		Object obj = null;
		switch (scope) {
			case SCOPE_REQUEST:
				obj = getReqAttributes().get(key);
				break;
			case SCOPE_SESSION:
				if (getSession() != null)
					obj = getSession().getAttribute(key);
				break;
			case SCOPE_APPLICATION:
				// NOT SUPPORTED NOW
				break;
		}
		return obj;
	}

	public void setAttribute(String key, Object obj, int scope)
	        throws Exception {

		switch (scope) {
			case SCOPE_REQUEST:
				getReqAttributes().put(key, obj);
				break;
			case SCOPE_SESSION:
				if (getSession() != null) {
					getSession().setAttribute(key, obj);
				}
				break;
			case SCOPE_APPLICATION:
				break;
		}
	}

	public void removeAttribute(String key, int scope) throws Exception {

		switch (scope) {

			case SCOPE_REQUEST:
				getReqAttributes().remove(key);
				break;
			case SCOPE_APPLICATION:

				if (session != null) {
					session.removeAttribute(key);
				}
				break;
			case SCOPE_SESSION:

				break;
		}
	}

	private HashMap<String, Object> getReqAttributes() {
		return reqAttributes;
	}

	public void setReqAttributes(HashMap<String, Object> map) {
		reqAttributes = map;
	}

	public String getRemoteAddr() {
		return remoteAddr;
	}

	public void setRemoteAddr(String string) {
		remoteAddr = string;
	}

	public String getActionName() {
		return actionName;
	}

	public void setActionName(String string) {
		actionName = string;
	}

	public String getContextPath() {
		return contextPath;
	}

	public void setContextPath(String contextPath) {
		this.contextPath = contextPath;
	}

	public Object getPolicyObject() {
		return policyObject;
	}

	public void setPolicyObject(Object object) {
		policyObject = object;
	}
	
	public boolean isIncrementalResponse(){
		return isIncrementalResponse;
	}
	
	public void setIncrementalResponse(boolean b){
		isIncrementalResponse = b;
	}

}
