package com.csc.fsg.life.tools.xgen2.parser;


/**
 */
public interface ParserHandlerFactory
{

	/**
	   Get a project  specific handler for the specified
	   tag's child tag.
	   @param tagName the parent tag name.
	   @param childTagName The child tag to handle.
	**/
	public AbstractTagHandler getHandler(String tagName,
										 String childTagName);

}
