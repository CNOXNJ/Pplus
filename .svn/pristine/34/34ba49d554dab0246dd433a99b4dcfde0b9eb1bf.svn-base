package com.csc.fsg.life.webapp.pplus.login;

import java.io.Serializable;
import java.util.*;

/**
 * This class is a wrapper for a Map used to keep track of high-value characters
 * for each environment in the system.
 */
public class HighValueCache implements Serializable
{
	private Map<String, Character> highValueMap = new HashMap<String, Character>();

	/**
	 * Add High-Value character for a PerformancePlus environment.
	 * 
	 * @param environmentName
	 *        Environment, whose high value is being cached.
	 * 
	 * @param highValueChar
	 *        The high-value character applicable to the environment identified
	 *        by the given <em>environmentName</em>.
	 */
	public void addHighValue(String environmentName, Character highValueChar)
	{
		highValueMap.put(environmentName, highValueChar);
	}

	/**
	 * Retrieve High-Value character for the indicated PerformancePlus
	 * environment.
	 * 
	 * @param environmentName
	 *        Environment, whose high value is being cached.
	 * 
	 * @returns The high-value character applicable to the environment
	 *          identified by the given <em>environmentName</em>. If not found,
	 *          the value of <code>null</code> is returned.
	 */
	public Character getHighValue(String environmentName)
	{
		return highValueMap.get(environmentName);
	}
}
