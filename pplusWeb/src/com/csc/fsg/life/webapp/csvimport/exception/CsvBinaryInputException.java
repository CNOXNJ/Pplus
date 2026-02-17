package com.csc.fsg.life.webapp.csvimport.exception;

/**
 * This exception is thrown to indicate that non-textual content has been
 * detected in the input CVS data.
 */
public class CsvBinaryInputException
	extends CsvImportException
{
	private static final long serialVersionUID = 438504568456009345L;

	/**
	 * Default constructor.
	 */
	public CsvBinaryInputException()
	{
		super();
	}
}
