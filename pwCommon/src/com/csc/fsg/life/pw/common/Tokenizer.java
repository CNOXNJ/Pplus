/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common;

import java.util.*;

// duplicate of IOTokenizer

/* Modifications: T0091 */

/**
 * Class Tokenizer
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class Tokenizer {

	private String input;

	private String delim;

	private Vector<String> tokens;

	private int current;

	/**
	 * Constructor Tokenizer
	 * 
	 * @param input
	 * @param delim
	 */

	public Tokenizer(String input, String delim) {

		this.input = input;
		this.delim = delim;

		tokens = new Vector<String>(10, 10);
		current = 0;

		parse();
	}

	/**
	 * Method countTokens
	 * 
	 * @return
	 */

	public int countTokens() {
		return tokens.size();
	}

	/**
	 * Method hasMoreTokens
	 * 
	 * @return
	 */

	public boolean hasMoreTokens() {

		if (current < tokens.size()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Method nextToken
	 * 
	 * @return
	 */

	public String nextToken() {

		String retVal = null;

		if (current < tokens.size()) {
			retVal = tokens.elementAt(current);
			current++;
		}

		return retVal;
	}

	private void parse() {

		String temp = input;

		while (temp.length() > 0) {
			int index = temp.indexOf(delim);
			String token = new String();

			if (index < 0) {
				token = temp;
			} else {
				token = temp.substring(0, index);
				temp = temp.substring(index + delim.length());
			}

			tokens.addElement(token);

			if (index < 0) {
				break;
			}
		}
	}
}
