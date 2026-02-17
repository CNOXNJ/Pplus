package com.csc.fsg.life.tools.xgen2.model;

/* Modifications: ENH907 */

/**
 * This class represents an instance of the tag <em>js.function</em>.
 */
public class JsFunctionSpec
	extends RerenderElementHolderSpec
{
	private String action;
	private String onComplete;

	/**
	 * Constructor
	 */
	public JsFunctionSpec(String name)
	{
		super();
		setName(name);
	}

	/**
	 * Return value of the attribute <em>action</em>.
	 * 
	 * @return String
	 */
	public String getAction()
	{
		return action;
	}

	/**
	 * Set value of the attribute <em>action</em>.
	 * 
	 * @param action
	 */
	public void setAction(String action)
	{
		this.action = action;
	}

	/**
	 * Return value of the attribute <em>onComplete</em>.
	 * 
	 * @return String
	 */
	public String getOnComplete()
	{
		return onComplete;
	}

	/**
	 * Set value of the attribute <em>onComplete</em>.
	 * 
	 * @param oncomplete
	 */
	public void setOnComplete(String onComplete)
	{
		this.onComplete = onComplete;
	}

	/**
	 * Set value of the attribute <em>actionOnComplete</em>.
	 * 
	 * @param oncomplete
	 */
	public boolean hasOnComplete()
	{
		return (onComplete != null && onComplete.trim().length() > 0);
	}

	/**
	 * Display value of all attributes for debugging purposes.
	 */
	@Override
	void dumpAttributes(int debugLevel)
	{
		System.out.print("  js.function " + getName());
		System.out.print("    action = " + getAction());
		System.out.print("    oncomplete = " + getOnComplete());

		super.dumpAttributes(debugLevel);
	}
}
