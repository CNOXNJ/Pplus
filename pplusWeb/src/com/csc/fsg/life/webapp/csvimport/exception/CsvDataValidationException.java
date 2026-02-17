package com.csc.fsg.life.webapp.csvimport.exception;

/**
 * This exception is thrown to indicate a data value, which although formatted
 * properly, is not appropriate for the field, to which it is applied. An
 * example of such value would be the string "A1" in a field, whose metadata
 * annotation indicates, that the domain of its allowable values includes only
 * "AA" and "AB".
 */
public class CsvDataValidationException
	extends CsvImportException
{
	private static final long serialVersionUID = 930394878234752149L;

	/**
	 * Constructor.
	 */
	public CsvDataValidationException(String msg)
	{
		super(msg);
	}
}
