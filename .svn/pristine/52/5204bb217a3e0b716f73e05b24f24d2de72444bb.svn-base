package com.csc.fsg.life.pw.web.controller;

import java.util.*;
import javax.servlet.http.HttpSession;

/* Modifications: T0091, ENH961 */
// ENH961 - added access to HTTP session

public class PWSession {

	private Map<Object, Object> session;

	private HttpSession httpSession = null;
	
	private String sessionID;

	private List<String> removedKeys;

	public PWSession(HttpSession httpSession) {
		this.httpSession = httpSession; 
		session = new HashMap<Object, Object>();
		removedKeys = new ArrayList<String>();
	}

	public Map<Object, Object> getSession() {
		return session;
	}

	public void setSession(Map<Object, Object> map) {
		session = map;
	}

	public Object getAttribute(Object key) {
		return session.get(key);
	}

	public void setAttribute(Object key, Object val) {
		session.put(key, val);
	}

	public void removeAttribute(String key) {
		session.remove(key);
		removedKeys.add(key);
	}

	public String getSessionID() {
		return sessionID;
	}

	public void setSessionID(String i) {
		sessionID = i;
	}

	public List<String> getRemovedKeys() {
		return removedKeys;
	}

	public Object getHttpSessionAttribute(String key) {
		if ( httpSession == null )
			return null;
		return httpSession.getAttribute(key);
	}

	public void setHttpSessionAttribute(String key, Object val) {
		setAttribute(key, val);
		if ( httpSession != null )
			httpSession.setAttribute(key, val);
	}

	public void removeHttpSessionAttribute(String key) {
		removeAttribute(key);
		if ( httpSession != null )
			httpSession.removeAttribute(key);
	}
}
