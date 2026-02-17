package com.csc.fsg.life.pw.client;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.log.PWCommonLogManager;
import com.csc.fsg.life.pw.common.log.PWSimpleLog;

/**
 * Class PWClientLogManager: Maintains client logger and logging level
 */
public class PWClientLogManager {

	private static PWSimpleLog _clientLog = null;

	/**
	 * getLog(): create and return the client logger
	 * 
	 * @return the singleton client Log
	 */
	public static synchronized Log getLog() {
		if (_clientLog == null) {
			// create the singleton
			_clientLog = new PWSimpleLog();
			// set the common logger
			PWCommonLogManager.setLog(_clientLog);
		}
		return _clientLog;
	}

	/**
	 * getLevel: return the current client logging level
	 * 
	 * @return the current client logging level as a String. Possible values are
	 *         "OFF", "FATAL", "ERROR", "WARN", "INFO", "DEBUG", "TRACE".
	 */
	public static String getLevel() {
		// ensure singleton exists
		if (_clientLog == null)
			getLog();
		return _clientLog.getLevel();
	}

	/**
	 * setLevel: set the client logging level
	 * 
	 * @param level -
	 *            the desired level. Valid values are "OFF", "FATAL", "ERROR",
	 *            "WARN", "INFO", "DEBUG", "TRACE".
	 */
	public static void setLevel(String level) {
		// ensure singleton exists
		if (_clientLog == null)
			getLog();
		_clientLog.setLevel(level);
	}
}
