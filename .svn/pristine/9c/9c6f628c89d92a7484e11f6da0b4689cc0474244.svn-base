package com.csc.fsg.life.xg.ws.mq;

import java.util.Hashtable;
import java.util.Map;

/**
 * The Class QueueMonitor.
 * 
 * @author mgandham
 */
public class QueueMonitor {

	private static QueueMonitor instance = null;
	private Map<String, String> wsRequestQ = null;
	private Map<String, String> wsResponseQ = null;
	private Map<String, String> cicsRequestQ = null;
	private Map<String, String> cicsResponseQ = null;

	private QueueMonitor() {
		wsRequestQ = new Hashtable<String, String>();
		wsResponseQ = new Hashtable<String, String>();
		cicsRequestQ = new Hashtable<String, String>();
		cicsResponseQ = new Hashtable<String, String>();
	}

	/**
	 * Gets the single instance of QueueMonitor.
	 * 
	 * @return single instance of QueueMonitor
	 */
	public static final QueueMonitor getInstance() {
		if (instance == null)
			instance = new QueueMonitor();
		return instance;
	}

	/**
	 * Adds the to ws request queue.
	 * 
	 * @param messageID the message id
	 * @param message the message
	 */
	public void addToWSRequestQueue(String messageID, String message) {
		// wsRequestQ.put(messageID, message);
	}

	/**
	 * Adds the to ws response queue.
	 * 
	 * @param messageID the message id
	 * @param message the message
	 */
	public void addToWSResponseQueue(String messageID, String message) {
		// wsResponseQ.put(messageID, message);
	}

	/**
	 * Adds the to cics request queue.
	 * 
	 * @param messageID the message id
	 * @param message the message
	 */
	public void addToCICSRequestQueue(String messageID, String message) {
		// cicsRequestQ.put(messageID, message);
	}

	/**
	 * Adds the to cics response queue.
	 * 
	 * @param messageID the message id
	 * @param message the message
	 */
	public void addToCICSResponseQueue(String messageID, String message) {
		// cicsResponseQ.put(messageID, message);
	}

	/**
	 * Gets the cics request q.
	 * 
	 * @return the cics request q
	 */
	public Map<String, String> getCicsRequestQ() {
		return cicsRequestQ;
	}

	/**
	 * Gets the cics response q.
	 * 
	 * @return the cics response q
	 */
	public Map<String, String> getCicsResponseQ() {
		return cicsResponseQ;
	}

	/**
	 * Gets the ws request q.
	 * 
	 * @return the ws request q
	 */
	public Map<String, String> getWsRequestQ() {
		return wsRequestQ;
	}

	/**
	 * Gets the ws response q.
	 * 
	 * @return the ws response q
	 */
	public Map<String, String> getWsResponseQ() {
		return wsResponseQ;
	}
}
