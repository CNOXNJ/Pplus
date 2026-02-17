package com.csc.fsg.life.tools.xgen2.model;

/* Modifications: ENH907 */

public class PollSpec
	extends RerenderElementHolderSpec
{
	private int interval = 1000;
	private String action = null;
	private String enabled = null;
	private String oncomplete = null;

	/**
	 * Constructor.
	 */
	public PollSpec(String name)
	{
		super();
		setName(name);
	}

	/**
	 * @return Current value of the property <em>interval</em>.
	 */
	public int getInterval()
	{
		return interval;
	}

	/**
	 * @param interval
	 *        New value of the property <em>interval</em>.
	 */
	public void setInterval(int interval)
	{
		this.interval = interval;
	}

	/**
	 * @return Current value of the property <em>action</em>.
	 */
	public String getAction()
	{
		return action;
	}

	/**
	 * @param action
	 *        New value of the property <em>action</em>.
	 */
	public void setAction(String action)
	{
		this.action = action;
	}

	/**
	 * @return A flag indicating whether this element has the <em>action</em>
	 *         attribute.
	 */
	public boolean hasAction()
	{
		return action != null && action.trim().length() > 0;
	}

	/**
	 * @return Current value of the property <em>enabled</em>.
	 */
	public String getEnabled()
	{
		return enabled;
	}

	/**
	 * @param enabled
	 *        New value of the property <em>enabled</em>.
	 */
	public void setEnabled(String enabled)
	{
		this.enabled = enabled;
	}

	/**
	 * @return A flag indicating whether this element has the <em>enabled</em>
	 *         attribute.
	 */
	public boolean hasEnabled()
	{
		return enabled != null && enabled.trim().length() > 0;
	}

	/**
	 * @return Current value of the property <em>oncomplete</em>.
	 */
	public String getOncomplete()
	{
		return oncomplete;
	}

	/**
	 * @param oncomplete
	 *        New value of the property <em>oncomplete</em>.
	 */
	public void setOncomplete(String oncomplete)
	{
		this.oncomplete = oncomplete;
	}

	/**
	 * @return A flag indicating whether this element has the
	 *         <em>oncomplete</em> attribute.
	 */
	public boolean hasOncomplete()
	{
		return oncomplete != null && oncomplete.trim().length() > 0;
	}

	/**
	 * Display value of all attributes for debugging purposes.
	 */
	@Override
	void dumpAttributes(int debugLevel)
	{
		System.out.print("  poll " + getName());
		System.out.print("    interval = " + getInterval());
		System.out.print("    action = " + getAction());
		System.out.print("    enabled = " + getEnabled());
		System.out.print("    oncomplete = " + getOncomplete());

		super.dumpAttributes(debugLevel);
	}
}
