package com.csc.fsg.life.tools.xgen2.model;



public class LabelFieldSpec extends LayoutFieldSpec

{
	private boolean m_headerInd = false;
	private boolean m_dynamic = false;

	public LabelFieldSpec(String label)
	{
		super(label);
	}

	public void dumpAttributes(int debugLevel)
	{
		super.dumpAttributes(debugLevel);
		System.out.println("");
	}

	/**
	 *  Gets the headerInd property which states whether this is a header label or not.
	 *
	 * @return The headerInd value
	**/
	public boolean getHeaderInd()
	{
		return m_headerInd;
	}

	/**
	 *  Sets the headerInd property (default is false).
	 *
	 * @param  header the boolean value of headerInd property
	**/
	public void setHeaderInd(boolean headerInd)
	{
		m_headerInd = headerInd;
	}
	/**
	 *
	 * Returns whether label should be generate dynamically
	 * @return boolean
	 */
	public boolean isDynamic() {
		return m_dynamic;
	}

	/**
	 * Sets the m_dynamic.
	 * @param m_dynamic The m_dynamic to set
	 */
	public void setDynamic(boolean m_dynamic) {
		this.m_dynamic = m_dynamic;
	}

}
