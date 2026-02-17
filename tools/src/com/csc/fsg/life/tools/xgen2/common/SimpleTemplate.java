package com.csc.fsg.life.tools.xgen2.common;

import java.io.*;

/**
 **/
public class SimpleTemplate
	implements ITemplate
{
	private StringBuffer _template;
	private String       _lineSeparator = System.getProperty("line.separator");

	/**
	 **/
	public SimpleTemplate(String buffer)
	{
		_template = new StringBuffer(buffer);
	}

	/**
	   Sets the specific template file to use via a file.
	**/
	public SimpleTemplate(File f)
		throws IOException
	{
		this(new FileReader(f));
	}

	/**
	   Sets the specific template to use via a reader.
	**/
	public SimpleTemplate(Reader inReader)
		throws IOException
	{
		_template = new StringBuffer();
		BufferedReader reader = new BufferedReader(inReader);
		String s;
		while ( (s = reader.readLine()) != null )
		{
			if (_template.length() > 0)
			{
				_template.append(_lineSeparator);
			}
			_template.append(s);
		}
		reader.close();
	}

	/**
	   Sets the template via a string, instead of a file.
	**/
	private void setTemplate( String template ) throws Exception
	{
		_template = new StringBuffer(template);
	}

	
	/**
	   Gets the template in its current state.
	**/
	public String getTemplate()
	{
		if (_template != null)
			return _template.toString();
		else
			return "";
	}
	
	/**
	 **/
	public void replace( String tag, Object replaceWith )
	{
		if (tag == null || replaceWith == null) return;
		TemplateEditor.replace( _template, "<<<"+tag+">>>", (String)replaceWith );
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

		if (_template != null)
		{
			if (saveFile.getParentFile()!=null)
				saveFile.getParentFile().mkdirs();
			BufferedWriter writer = new BufferedWriter( new FileWriter(saveFile) );
			String s = _template.toString();
			writer.write( s, 0, s.length());
			writer.close();
		}

		return overWrote;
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

		return save(saveFile, overWrite);
	}
}
