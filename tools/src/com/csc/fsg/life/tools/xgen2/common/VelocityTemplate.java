package com.csc.fsg.life.tools.xgen2.common;

import java.io.*;

import org.apache.velocity.app.VelocityEngine;
import org.apache.velocity.Template;
import org.apache.velocity.VelocityContext;
import org.apache.velocity.exception.ResourceNotFoundException;
import org.apache.velocity.exception.ParseErrorException;

/**
 **/
public class VelocityTemplate
	implements ITemplate
{
	private VelocityEngine _engine;
	private Template       _template;
	private VelocityContext _context = new VelocityContext();
	   
	public VelocityTemplate(VelocityEngine engine, String template)
	// ResourceNotFoundException,
	// ParseErrorException
	// Exception
		throws Exception
	{
		_engine = engine;
		_template = engine.getTemplate(template);
	}

	/**
	 **/
	public void replace( String tag, Object replaceWith )
	{
		_context.put(tag, replaceWith);
	}

	/**
	 **/
	public boolean save( File saveFile, boolean overWrite )
		throws TargetExistsException, IOException
	{
		boolean overWrote = false;
		if (saveFile.exists())
		{
			if (overWrite)
				overWrote = true;
			else
				throw new TargetExistsException(saveFile);
		}

		// Make directories if necessary.
		if (saveFile.getParentFile()!= null)
			saveFile.getParentFile().mkdirs();
		
		// Write out the template
        FileWriter writer = new FileWriter(saveFile);
        try
        {
            String code = getTemplate();
            
            writer.write(code);
            writer.flush();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			throw new IOException(e.getMessage());
		}
        finally 
        {
            writer.close();
        }	
		
		return true;
	}
	
	/**
	 **/
	public boolean save( File existingFile, File saveFile, boolean overWrite )
		throws TargetExistsException, IOException
	{
		boolean overWrote = false;
		if (existingFile.exists())
		{
			if (overWrite)
				overWrote = true;
			else
				throw new TargetExistsException(saveFile);
		}

//		 Make directories if necessary.
		if (saveFile.getParentFile()!= null)
			saveFile.getParentFile().mkdirs();
		
		// Write out the template
        FileWriter writer = new FileWriter(saveFile);
        try
        {
            String code = getTemplate();
            
            writer.write(code);
            writer.flush();
		}
		catch(Exception e)
		{
			e.printStackTrace();
			throw new IOException(e.getMessage());
		}
        finally 
        {
            writer.close();
        }	
		
		return true;
	}

	/**
	 **/
	public String getTemplate()
	{    
        StringWriter code = new StringWriter();
        try {
            _template.merge(_context, code);
        } catch (Exception e) {
            e.printStackTrace();
        }
            
        return code.toString();
	}
	
}
