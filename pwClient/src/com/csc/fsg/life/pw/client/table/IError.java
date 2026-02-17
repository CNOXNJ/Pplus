/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

/**
 * @author Peter Santoro
 */

package com.csc.fsg.life.pw.client.table;

/**
 * Interface IError
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public interface IError {

	/**
	 * Method hasError
	 * 
	 * @return
	 */

	public boolean hasError();

	/**
	 * Method setError
	 * 
	 * @param s
	 */

	public void setError(String s);

	/**
	 * Method getErrorMessage
	 * 
	 * @return
	 */

	public String getErrorMessage();

	/**
	 * Method clearError
	 */

	public void clearError();
}
