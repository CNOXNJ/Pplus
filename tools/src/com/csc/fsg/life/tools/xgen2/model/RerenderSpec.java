package com.csc.fsg.life.tools.xgen2.model;

/* Modifications: T0117 */

/**
 * This class represents an instance of the tag <em>rerender</em>.
 */
public class RerenderSpec
	extends RerenderElementHolderSpec
{
	/**
	 * This value represents script, which is invoked after the Ajax request
	 * used to rerender fields has completed.
	 */
	private String m_onRerenderComplete;

	/**
	 * Constructor
	 */
	public RerenderSpec()
	{
		super();
	}

	/**
	 * Set value of the attribute <em>onRerenderComplete</em>.
	 * 
	 * @param name
	 */
	public void setOnRerenderComplete(String m_onRerenderComplete)
	{
		this.m_onRerenderComplete = m_onRerenderComplete;
	}

	/**
	 * Return value of the attribute <em>onRerenderComplete</em>.
	 * 
	 * @return String
	 */
	public String getOnRerenderComplete()
	{
		if (m_onRerenderComplete == null || m_onRerenderComplete.trim().length() == 0)
			return null;
		else
			return m_onRerenderComplete;
	}
}
