package com.csc.fsg.life.xg.api;

import com.csc.fsg.life.xg.exceptions.XGException;


/**
   Interface that all rules must implement.
**/
public interface IXGRule
{
	/**
	   Evealuaes this rule based on the current context and
	   returns true if the rule succeds, and false if the
	   rule fails.
	   @param context The current context of the runtime.
	   @return True on success, false on faliure.
	   @exception XGException is thrown when the rule fails for
	   a non-functional reason, for example, when a resource
	   (i.e. database connection, etc) is unavailable.
	**/
	public boolean evaluate(IXGContext context)
		throws XGException;
}
