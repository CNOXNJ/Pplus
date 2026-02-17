package com.csc.fsg.life.tools.xgen2.model;

import java.util.*;


/**
 * This node holds all of the field groups, matching the structure of the XML.
 * Back-end generators may walk this node, while front-end generators will walk
 * the presentation branch instead, which contains alternate references to the
 * group contained here.
 */
public class DataSpec
	extends ConditionHolder
{

	public DataSpec()
	{
	}

	public void dumpAttributes(int debugLevel)
	{
		Iterator iter = getGroups().iterator();
		while (iter.hasNext()) {
			AbstractGroupSpec gspec = (AbstractGroupSpec) iter.next();
			gspec.dumpAttributes(debugLevel);
		}
	}

	public List getGroups()
	{
		return getChildren();
	}

	public void addGroup(GroupSpec gspec)
	{
		super.addChild(gspec);
	}

}
