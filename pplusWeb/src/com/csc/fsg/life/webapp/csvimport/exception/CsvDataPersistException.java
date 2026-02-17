package com.csc.fsg.life.webapp.csvimport.exception;

/**
 * This exception is thrown to indicate that an error occurred in the course of
 * persisting or restoring the import input data.
 */
public class CsvDataPersistException
	extends CsvImportException
{
	private static final long serialVersionUID = 8475293846509501847L;

	/**
	 * Default constructor.
	 */
	public CsvDataPersistException(String msg)
	{
		super(msg);
	}
}
