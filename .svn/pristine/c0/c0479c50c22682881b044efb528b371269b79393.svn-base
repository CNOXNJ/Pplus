package com.csc.fsg.life.tools.xgen2.common;

import java.util.Vector;
import java.util.Map;

/**
 * Generator output is stored here
 */
public class GeneratorOutput
{
	private Vector<String> names = new Vector<String>();
	private Vector<String> descriptions = new Vector<String>();
	private Vector<String> output = new Vector<String>();
	private int totalElement;
	private Map tabImages;
	private boolean hasErrors = false;
	private boolean hasWarnings = false;

	public void addToResults(String name, String description, String output)
	{
		//System.out.println("adding to results: " + name + " " + description + " " + output.length());
		names.addElement( name );
		descriptions.addElement( description );
		this.output.addElement( output );
		totalElement++;
	}

	protected void setHasErrors()
	{
		hasErrors = true;
	}

	public boolean getHasErrors()
	{
		return hasErrors;
	}

	protected void setHasWarnings()
	{
		hasWarnings = true;
	}

	public boolean getHasWarnings()
	{
		return hasWarnings;
	}

	public String getName(int index)
	{
		if (index >=0 && index < names.size())
			return names.elementAt(index);
		else
			return null;
	}

	public String getDescription(int index)
	{
		if (index >=0 && index < descriptions.size())
			return descriptions.elementAt(index);
		else
			return null;
	}

	public String getOutput(int index)
	{
		if (index >=0 && index < output.size())
			return output.elementAt(index);
		else
			return null;
	}

	public String toString()
	{
		return toString(false);
	}

	public String toString(boolean debug)
	{
		StringBuffer sb = new StringBuffer();
		System.out.println("Output size: " + output.size() + " " + super.toString());
		for (int i=0; i<output.size(); i++)
		{
			if (getName(i).equals("ERROR") || getName(i).equals("WARNING") ) {
				sb.append(getOutput(i));
				sb.append("\n");
			}
			else if (debug) {
				sb.append(getName(i) + "(" + getOutput(i).length() + "): " + getDescription(i));
				sb.append("\n");
			}
		}
		return sb.toString();
	}

	public int getCount()
	{
		return totalElement;
	}

	/*
	 * adding errors to the generater Object
	 */

	public void addError(String error)
	{
		addToResults("ERROR", "", "ERROR "+error);
		setHasErrors();
	}

	public void addError(Exception error)
	{
        error.printStackTrace();
		addToResults("ERROR", "", "ERROR "+error.getMessage());
		setHasErrors();
	}

	/*
	 * adding warnings to the generater Object
	 */

	public void addWarning(String error)
	{
		addToResults("WARNING", "", "WARNING "+error);
		setHasWarnings();
	}

	public void addWarning(Exception error)
	{
		addToResults("WARNING", "", "WARNING "+error.getMessage());
		setHasWarnings();
	}


	public void setTabImages(Map tabImages)
	{
	    this.tabImages = tabImages;
	}

	public Map getTabImages()
	{
	    return tabImages;
	}

}
