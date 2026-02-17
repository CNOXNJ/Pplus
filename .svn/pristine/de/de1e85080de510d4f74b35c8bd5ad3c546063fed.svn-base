package com.csc.fsg.life.webapp.csvimport.engine;

import java.io.*;

/**
 * This class is used to keep track of the current input file column, and its
 * value in the current line; this value is used to populate a business object
 * field.
 */
public class ValueTracker
	implements Serializable
{
	private static final long serialVersionUID = 8849738772346735401L;

	private String[] values = null;
	private int curColumn = 0;

	private String latestValue = null;
	private int latestColumn = -1;

	/**
	 * Constructor.
	 */
	public ValueTracker(String[] values)
	{
		this.values = values;
	}

	/**
	 * Return the next value from the list, and increment the column index.
	 */
	public String getNextValue()
	{
		if (curColumn >= values.length - 1)
		{
			// Last column is always used for response; a request for value in
			// the last column may indicate invalid input file.
			latestValue = "";
		}
		else
		{
			latestValue = values[curColumn].trim();
		}

		latestColumn = curColumn;
		curColumn++;
		return latestValue;
	}

	/**
	 * @return Current value of the property <em>latestValue</em>.
	 */
	public String getLatestValue()
	{
		return latestValue;
	}

	/**
	 * @return Current value of the property <em>latestColumn</em>. This value
	 *         reflects the spreadsheet column, from which the latest value was
	 *         retrieved.<br>
	 *         This value is intended for use in error reporting.
	 */
	public int getLatest1BasedColumn()
	{
		return latestColumn + 1;
	}
}
