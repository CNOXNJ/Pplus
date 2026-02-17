package com.csc.fsg.life.xg.api;


/**
   Represents a mapping and the data of that mapping
   in the runtime.
**/
public interface IXGMapping
{

	/**
	   Returns the full path to the source node.
	   If the source of the mapping is a constant
	   it will be simply value.  Use the isPath()
	   method to determine if the source element is
	   a path or a constant.
	   TODO: Describe the sytax of the path; it is
	   XPath-like but not exactly XPATH.
	**/
	public String getSourceNode();

	
	/**
	   Returns true if the source element is a
	   path and false if the source element is a
	   constant.
	**/
	public boolean isPath();

	
	/**
	   Returns the full path to the target node
	   @see #getSourceNode() for details on
	   the path syntax.
	**/
	public String getTargetNode();

}


