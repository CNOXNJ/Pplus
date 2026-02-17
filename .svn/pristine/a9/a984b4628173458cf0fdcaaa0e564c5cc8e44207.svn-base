
package com.csc.fsg.life.tools.xgen2;

import com.csc.fsg.life.tools.xgen2.common.*;
import com.csc.fsg.life.tools.xgen2.model.*;


/**
   Interface all master generators must conform to.
**/
public interface MasterCodeGenerator
{

	/**
	   Performs generation of all desired deliverables
	   @param spec The model to generate from.
	**/
	public void generate(UseCaseSpec spec) throws Exception;

	/**
	   Sets the properties for use in this generator.
	   @param props The properties object.
	**/
	public void setProps(XGenProperties props)
		throws GenException;

	/**
	   Turns a name (group, field, etc.) into a valid identifier.
	   Return null in your master generator to use the default
	   algorithm.
	   @param s The name to convert
	   @param spec The object the name is on.
	**/
	public String nameToId(String s, AbstractCodeSpec spec);


	/**
	   Perform any generation or cleanup needed after all 
	   files are processed.
	**/
	public void finish()
		throws GenException;
}
