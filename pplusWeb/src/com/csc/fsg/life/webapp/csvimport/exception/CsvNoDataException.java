package com.csc.fsg.life.webapp.csvimport.exception;

/**
 * This exception is thrown to indicate that there is no input data, which can
 * be submitted to Service Manager. This can happen if an error has been
 * detected in every line of every input csv file by one of the UI-level edits.
 */
public class CsvNoDataException
	extends CsvImportException
{
	private static final long serialVersionUID = 8394092809178547245L;

	/**
	 * Default constructor.
	 */
	public CsvNoDataException()
	{
		super();
	}

	/**
	 * Constructor.
	 */
	public CsvNoDataException(String msg)
	{
		super(msg);
	}
}
