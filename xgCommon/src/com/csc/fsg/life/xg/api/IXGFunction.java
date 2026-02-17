package com.csc.fsg.life.xg.api;

import com.csc.fsg.life.xg.exceptions.XGException;


/**
   Interface that all functions must implement.
**/
public interface IXGFunction
{
	/**
	   Computes this function based on the current context and
	   returns the computed value.
	   @param context The current context of the runtime.
	   @return The computed result of the function.
	   @exception XGException is thrown when the function fails.
	**/
	public Object evaluate(IXGContext context)
		throws XGException;
}

