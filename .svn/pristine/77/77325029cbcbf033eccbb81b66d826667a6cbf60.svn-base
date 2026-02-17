package com.csc.fsg.life.tools.xgen2.common;

import java.io.*;

/**
 **/
public interface ITemplate
{
	/**
	 **/
	public void replace( String tag, Object replaceWith );


	/**
	 **/
	public boolean save( File saveFile, boolean overWrite )
		throws TargetExistsException, IOException;

	/**
	 **/
	public String getTemplate();
	
	public boolean save( File existingFile, File saveFile, boolean overWrite )
	throws TargetExistsException, IOException;

}
