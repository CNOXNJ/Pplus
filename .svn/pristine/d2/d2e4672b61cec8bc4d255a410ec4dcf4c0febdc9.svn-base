/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.importexport;

/**
 * @author Muralidhar R Gandham
 * @date 06/25/2001
 */

public class StringParser {

	private String input;

	private String delim;

	private int initialCount = 0;

	private int currentCount = 0;



	/**
	 * Constructor StringParser
	 * 
	 * @param s
	 * @param delim
	 */

	public StringParser(String s, String delim) {

		this.input = s;
		this.delim = delim;
		initialCount = getTokenCount();
	}

	/**
	 * Method getTokenCount
	 * 
	 * @return
	 */

	public int getTokenCount() {

		int count = 0;
		int start = 0;
		int end = 0;

		while ((input.indexOf(delim, start)) != -1) {
			end = input.indexOf(delim, start);
			start = ++end;
			count++;
		}
		return count;
	}

	/**
	 * Method getNextToken
	 * 
	 * @return
	 */

	public String getNextToken() {

		int start = 0;
		int end = 0;
		String token = null;

		if ((input.indexOf(delim, start)) != -1) {
			end = input.indexOf(delim, start);
			token = input.substring(start, end);
			start = ++end;

			input = input.substring(start);
			currentCount++;
			return token;
		} else if (currentCount < initialCount - 1) {
			currentCount++;
			return input;
		}
		return null;
	}

	/**
	 * Method hasMoreTokens
	 * 
	 * @return
	 */

	public boolean hasMoreTokens() {

		if (initialCount > currentCount) {
			return true;
		}
		return false;
	}

	/**
	 * Method main
	 * 
	 * @param args
	 */

	public static void main(String args[]) {

	}
}
