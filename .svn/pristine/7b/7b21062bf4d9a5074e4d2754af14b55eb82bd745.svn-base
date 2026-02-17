package com.csc.fsg.life.tools.xgen2.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class IFrames
	extends AbstractCodeSpec
{
	private List<IFrameSpec>   m_iframes = new ArrayList<IFrameSpec>();

	public List<IFrameSpec> getIFrames() { return m_iframes; }	
	
	/**
	 * Adds a Iframe to the set of iframes.
	 * 
	 * @param s The feature to be added to the Iframe attribute
	 */
	public void addIframe(IFrameSpec s)
	{
		m_iframes.add(s);
	}

	/**
	 * For debugging.
	 */
	public void dumpAttributes(int debugLevel)
	{		
		Iterator<IFrameSpec> iter = m_iframes.iterator();
		while (iter.hasNext()) {
			IFrameSpec spec = iter.next();
			spec.dumpAttributes(debugLevel);
		}
	}

}
