package com.csc.fsg.life.xg.utils;

import java.util.Vector;

/**
 * Class IOTokenizer.
 */

public class Tokenizer {

	private String input;
	private String delim;
	private Vector<String> tokens;
	private int current;

	/**
	 * IOTokenizer constructor.
	 * 
	 * @param inputStr the input
	 * @param delimiter the delim
	 */

	public Tokenizer(String inputStr, String delimiter) {

		super();
		this.input = inputStr;
		this.delim = delimiter;

		tokens = new Vector<String>(10, 10);
		current = 0;
		parse();
	}

	/**
	 * Returns token count.
	 * 
	 * @return the token count
	 */

	public int countTokens() {

		return tokens.size();
	}

	/**
	 * Checks if any tokens are left.
	 * 
	 * @return true, if has more tokens
	 */

	public boolean hasMoreTokens() {

		if (current < tokens.size()) {
			return true;
		}
		return false;
	}

	/**
	 * Returns nextToken if available.
	 * 
	 * @return the string
	 */

	public String nextToken() {

		String retVal = null;

		if (current < tokens.size()) {
			retVal = tokens.elementAt(current);
			current++;
		}
		return retVal;
	}

	/**
	 * Parses the String.
	 */

	private void parse() {

		String temp = input;

		while (temp.length() > 0) {
			int index = temp.indexOf(delim);

			String token = "";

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

		if (input.lastIndexOf(delim) == input.length() - delim.length()) {
			tokens.addElement("");
		}
	}
}
