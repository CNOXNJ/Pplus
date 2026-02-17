package com.csc.fsg.life.tools.xgen2.common;

import java.io.*;
import java.util.*;
import java.net.*;

import com.csc.fsg.life.tools.xgen2.UseCaseGenerator;

import org.apache.velocity.app.VelocityEngine;


/**
   This class manages the template editing for all generators.
**/
public class TemplateEditor
{

	ITemplate _template;

	/**
	   Creates a base template editor.
	**/
	public TemplateEditor()
	{
		_template = null;
	}


	private static long totalSetTemp = 0;
	private static long totalSetTempCalls = 0;

	private static long totalReadTemp = 0;
	private static long totalReadTempCalls = 0;


	public static void logProfile()
	{
		UseCaseGenerator.profileLog(1, "setTemplates[" + totalSetTempCalls + "] total: " + totalSetTemp);
		UseCaseGenerator.profileLog(1, "readTemplates[" + totalReadTempCalls + "] total: " + totalReadTemp);
	}

	private static Map<String, String> templateCache = new HashMap<String, String>();
	private static Map<String, String> templateBogies = new HashMap<String, String>();
	private static Map<String, VelocityEngine> velocityCache = new HashMap<String, VelocityEngine>();

	/**
	   Sets the template file to use.  The file is
	   searched for in the directory stack, the first one
	   found is used.
	**/
	public void setTemplate( List<String> dirStack, String filename)
		throws IOException
	{
		long start = System.currentTimeMillis();

		boolean found = false;
		for(Iterator<String> itt = dirStack.iterator(); itt.hasNext();)
		{
			String dir = itt.next();

			String tempFile = dir + "/" + filename;

			// First check the cache for the template and if found
			// return.
			String buffer = templateCache.get(tempFile);
			if (buffer != null)
			{
				_template = new SimpleTemplate(buffer);
				found = true;
				break;
			}

			// Because loading from the resource path is expensive
			// first check the bogies.
			String bogus = templateBogies.get(tempFile);
			if (bogus != null)
				continue;

			// Get the velocity engine.
			VelocityEngine ve = velocityCache.get(dir);
			if (ve == null)
			{
				ve = new VelocityEngine();

				try
				{
					ve.setProperty(VelocityEngine.RESOURCE_LOADER, "class");
					ve.setProperty("class.resource.loader.class",
								   "org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader");
					ve.init();
				}
				catch(Exception e)
				{
					e.printStackTrace();
					throw new IOException("Velocity initialization error: " + e.getMessage());
				}
				velocityCache.put(dir, ve);
			}

			// First try to get the resource via the velocity engine.
			String velf = tempFile + ".vm";
			if (ve.templateExists(velf))
			{
				//System.out.println("   -- velocity version exists!");

				// create velocity template class.
				try
				{
					_template = new VelocityTemplate(ve, velf);
				}
				catch(Exception e)
				{
					e.printStackTrace();
					throw new IOException("Velocity initialization error: " + e.getMessage());
				}

				// No need to cache, velocity does it's own caching.

				found = true;
				break;
			}
			else
			{
				templateBogies.put(velf, velf);
			}

			ClassLoader cl = getClass().getClassLoader();
			//System.out.println("checking template: " + tempFile);
			URL url = cl.getResource(tempFile);
			if (url != null)
			{
				InputStream is =
					cl.getResourceAsStream(tempFile);

				long startRead = System.currentTimeMillis();

				_template = new SimpleTemplate(new InputStreamReader(is));

				long endRead = System.currentTimeMillis();
				totalReadTempCalls++;
				totalReadTemp += (endRead - startRead);

				// Cache the template
				templateCache.put(tempFile, _template.getTemplate());

				found = true;
				break;
			}
			else
			{
				//System.out.println(" - url is null");
				templateBogies.put(tempFile, tempFile);
			}
		}

		if (found == false)
			System.out.println("ERROR: No template found for template: " + filename);

		long end = System.currentTimeMillis();
		totalSetTempCalls++;
		totalSetTemp += (end - start);
	}

	/**
	   Gets the template in its current state.
	**/
	public String getTemplate()
	{
		return _template.getTemplate();
	}

	/**
	   Replace a variable in the buffer 'buf' named 'oldString' with 'newString'.
	**/
	public static void replace( StringBuffer buf, String oldString, String newString )
	{
		if (oldString == null || newString == null) return;
		int ix = 0;
		//Speed is not an issue here...
		while (  ( ix = buf.toString().indexOf(oldString, ix)) >= 0)
		{
			buf.replace(ix, ix+oldString.length(), newString);
			ix += newString.length();
		}
	}

	public void replace( String tag, Object replaceWith )
	{
		_template.replace(tag, replaceWith);
	}

	public boolean save( String dir, String filename, boolean overWrite ) throws Exception
	{
		return save( new File(dir,filename), overWrite );
	}

	public boolean save( File saveFile, boolean overWrite )
		throws TargetExistsException, IOException
	{
		return _template.save(saveFile, overWrite);
	}

	public boolean save(File existingFile, File saveFile, boolean overWrite )
	throws TargetExistsException, IOException
{
	return _template.save(existingFile, saveFile, overWrite);
}
	
}
