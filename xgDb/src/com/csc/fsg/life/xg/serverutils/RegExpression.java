package com.csc.fsg.life.xg.serverutils;

import java.util.*;

import org.apache.commons.logging.*;

public class RegExpression {

	/** Character for starting a range-specification. */
	private final char rangeStart = '[';

	/** Character for terminating a range-specification. */
	private final char rangeEnd = ']';

	/** Character for matching any subpattern. */
	private final char wildCard = '*';

	/** Character for matching any single character. */
	private final char anyChar = '?';

	private int valLength;
	private String value;

	private int regLength;
	private String reg;

	/**
	 * Creates the specified regualar expression. Valid Expressions can contain
	 * '*' to match any subpattern, '?' to match any single character and
	 * "[range]" to match single characters.<br>
	 * Ranges can be specified i.e. as "a-b", "a", "b" etc. and as a list of any
	 * of these (i.e. "[a-z,A-Z,0-0,-,+]"). If the first character after the '['
	 * is a '!', all characters NOT in the specified range are matched (i.e.
	 * "[!0-9,.]" matches all characters not a digit or a point).
	 * 
	 */
	public RegExpression(String pattern) {

		reg = pattern;
		regLength = reg.length();
	}

	/**
	 * Checks if the specified string matchs the regualar expression.
	 */
	public boolean match(String value) {

		this.value = value;
		this.valLength = value.length();
		return match(0, 0);
	}

	/**
	 * Checks if the specified string matchs the regualar expression.
	 */
	protected boolean match(int regPos, int valPos) {

		char c;
		char v;
		if (regPos == regLength)
			return (valPos == valLength);

		c = reg.charAt(regPos);
		if (valPos >= valLength)
			return (regPos == (regLength - 1)) && c == wildCard;

		v = value.charAt(valPos);
		if (c == wildCard) {
			return (match(regPos + 1, valPos) || match(regPos, valPos + 1));
		}
		if (c == anyChar) {
			return match(regPos + 1, valPos + 1);
		}
		if (c == rangeStart) {
			try {
				int rp = regPos + 1;
				char fc, tc;
				boolean notM;
				Vector<char[]> ranges = new Vector<char[]>();
				notM = (reg.charAt(rp) == '!');
				if (notM)
					rp++;

				rp--;
				do {
					rp++;
					fc = reg.charAt(rp);
					if (reg.charAt(++rp) == '-') {
						tc = reg.charAt(++rp);
						rp++;
					} else
						tc = fc;
					ranges.addElement(new char[]{fc, tc});
				} while (reg.charAt(rp) == ',');
				if (reg.charAt(rp) == rangeEnd) {
					boolean rMatch = false;
					char[] range;
					Enumeration<char[]> e = ranges.elements();
					while ((!rMatch) && e.hasMoreElements()) {
						range = e.nextElement();
						rMatch = (v >= range[0] && v <= range[1]);
					}
					if (notM ? !rMatch : rMatch)
						return match(rp + 1, valPos + 1);

					return false;
				}
			} catch (Throwable t) {
			}
		}
		if (v == c)
			return match(regPos + 1, valPos + 1);

		return false;
	}

	public static void main(String args[]) {
		final Log log = LogFactory.getLog(RegExpression.class);
		if (args.length != 2) {
			log.error("Usage: RegExpression <pattern> <testvalue>");
			System.exit(1);
		}
		String pattern = args[0];
		String testP = args[1];
		RegExpression s = new RegExpression(pattern);
		log.info("'" + pattern + "' " + (s.match(testP) ? "matches" : "not matches") + " '" + testP + "'");
	}
}
