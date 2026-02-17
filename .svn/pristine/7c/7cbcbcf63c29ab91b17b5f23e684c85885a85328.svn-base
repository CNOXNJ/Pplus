/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import javax.swing.text.*;
import java.text.*;

/* Modifications: ENH961 */
// ENH961 - added HIGHVALUE type

/**
 * This class extends javax.swing.text.PlainDocument and implements the logic to
 * restrict the type (DECIMAL, NUMERIC and ALPHA NUMERIC) and number of
 * charecters to be entered into a text field. Overrides insertString() and
 * remove() methods of PlainDocument
 * 
 * @author Ramgopal Madarapu
 */

public class WizardCustomDocument extends PlainDocument {

	private boolean bDonotAllowInsert = false; // Boolean flag for text

	// insertion

	private boolean bDecimalEntered = false; // Boolean flag for decimal

	// insertion

	private boolean upperCase = true; //Boolean flag for force uppercase

	private int dataType = 0; // Data type - DECIMAL_DATA, NUMERIC_DATA and

	// ALPHANUMERIC_DATA

	private int maxChars = 0; // Maximum charecters allowed to insert

	private int digitsWithDecimal = 13; // Counter

	private int digitsAfterDecimalCount = 0; // Counter

	private int decimalOffset = 0; // Decimal offset indicator

	public static final int DECIMAL_DATA = 1;

	public static final int NUMERIC_DATA = 2;

	public static final int ALPHANUMERIC_DATA = 3;

	public static final int ALPHANUMERIC_DATE = 4;

	public static final int ALPHANUMERIC_NO_SPACE = 5;

	public static final int USERID = 6;

	public static final int COLLID = 7;

	public static final int PROJECTNAME = 8; // WMA TT SPR# 618

	public static final int HIGHVALUE = 9;
	
	public static final int ALPHANUMERIC_SLASH = 10;

	public static final String LALPHA = "abcdefghijklmnopqrstuvwxyz";

	public static final String UALPHA = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

	public static final String DATE_CHARACTERS = "/-";

	public static final String SPACE = " ";

	public static final String POUNDSIGN = "#";

	public static final String UNDERSCORE = "_";

	// WMA TT SPR# 618
	public static final String AMPERSAND = "&";

	public static final String PLUS_SIGN = "+";

	public static final String MINUS_SIGN = "-";

	public static final String DOT = ".";

	public static final String ASTERISK = "*";

	public static final String NUMERIC = "0123456789";

	public static final String ALPHA = LALPHA + UALPHA;
	
	public static final String ALPHA_NUMERIC_SLASH = ALPHA + NUMERIC + "/";

	public static final String ALPHA_NUMERIC = ALPHA + NUMERIC + SPACE;

	public static final String ALPHA_NUMERIC_DATE = ALPHA + NUMERIC
			+ DATE_CHARACTERS;

	public static final String ALPHA_NUMERIC_NO_SPACE = ALPHA + NUMERIC;

	public static final String USER_ID = ALPHA + NUMERIC + POUNDSIGN;

	public static final String COLL_ID = ALPHA + NUMERIC + UNDERSCORE;

	public static final String HIGHVALUE_CHARS = ALPHA + NUMERIC + ASTERISK;

	public static final String PROJECT_NAME = ALPHA + NUMERIC + UNDERSCORE
			+ MINUS_SIGN + AMPERSAND + PLUS_SIGN + DOT; // WMA TT SPR#618

	protected String m_charset = ALPHA_NUMERIC;

	protected String d_charset = ALPHA_NUMERIC_DATE;

	protected String s_charset = ALPHA_NUMERIC_NO_SPACE;

	protected String u_charset = USER_ID;

	protected String c_charset = COLL_ID;

	protected String p_charset = PROJECT_NAME; // WMA TT SPR# 618

	private NumberFormat nf = null; // Holds currency format instance

	/**
	 * Constructor - creates new object
	 * 
	 * @param datatype
	 *            data type
	 * @param numofchars
	 *            maximum number of charecters allowed to be inserted
	 */

	public WizardCustomDocument(int datatype, int numofchars) {

		dataType = datatype;
		maxChars = numofchars;
		digitsWithDecimal = numofchars - 2;
		nf = java.text.NumberFormat.getCurrencyInstance();
	}

	public WizardCustomDocument(int datatype, int numofchars, boolean upperCase) {

		dataType = datatype;
		maxChars = numofchars;
		digitsWithDecimal = numofchars - 2;
		nf = java.text.NumberFormat.getCurrencyInstance();
		this.upperCase = upperCase;
	}

	/**
	 * Overridden method of javax.swing.text.PlainDocument Controls the type and
	 * number of charecters to be inserted to the document
	 * 
	 * @param offset
	 *            offset of the charecter to be inserted
	 * @param s
	 *            char (as string) to be inserted
	 * @param set
	 *            attribute set
	 * 
	 * @throws BadLocationException
	 */

	public void insertString(int offset, String s, AttributeSet set)
			throws BadLocationException {

		double value = 0;
		int numChars = 0;

		try {
			if (!bDonotAllowInsert) {
				if (s != null) {
					if (dataType == DECIMAL_DATA) {
						if (s.equals(".")) {
							if (!bDecimalEntered) {
								// decimal point entered
								bDecimalEntered = true;
								decimalOffset = offset;
								digitsAfterDecimalCount = 0;
								super.insertString(offset, s, set);
							}
							return;
						} else {
							if (s.length() > 0) {
								value = (new Double(s)).doubleValue();
							}
						}

						if (bDecimalEntered) {
							if (offset > decimalOffset) {
								// do not allow more than 2 digits after decimal
								if ((digitsAfterDecimalCount >= 2)) {
									return;
								}
								super.insertString(offset, s, set);
								digitsAfterDecimalCount++;
								return;
							}
						}

						super.insertString(offset, s, set);

						numChars = getLength();
						if (bDecimalEntered) {
							numChars = numChars - digitsAfterDecimalCount - 1;
						}

						if ((numChars >= digitsWithDecimal)) {
							super.remove(offset, 1);
						}

						if (numChars >= maxChars) {
							bDonotAllowInsert = true;
						}
					} else {
						if (dataType == NUMERIC_DATA) {
							if (s.length() > 0) {
								value = (new Double(s)).doubleValue();
							}
						} else if (dataType == ALPHANUMERIC_DATE) {
							for (int i = 0; i < s.length(); i++) {
								if (d_charset.indexOf(String.valueOf(s
										.charAt(i))) == -1) {
									return;
								}
							}
						} else if (dataType == ALPHANUMERIC_NO_SPACE) {
							for (int i = 0; i < s.length(); i++) {
								if (s_charset.indexOf(String.valueOf(s
										.charAt(i))) == -1) {
									return;
								}
							}
						} else if (dataType == USERID) {
							for (int i = 0; i < s.length(); i++) {
								if (u_charset.indexOf(String.valueOf(s
										.charAt(i))) == -1) {
									return;
								}
							}
						} else if (dataType == COLLID) {
							for (int i = 0; i < s.length(); i++) {
								if (c_charset.indexOf(String.valueOf(s
										.charAt(i))) == -1) {
									return;
								}
							}
						} else if (dataType == PROJECTNAME) { // WMA TT SPR# 618
							for (int i = 0; i < s.length(); i++) {
								if (p_charset.indexOf(String.valueOf(s
										.charAt(i))) == -1) {
									return;
								}
							}
						} else if (dataType == HIGHVALUE) {
							for (int i = 0; i < s.length(); i++) {
								if (HIGHVALUE_CHARS.indexOf(String.valueOf(s
										.charAt(i))) == -1) {
									return;
								}
							}
						} else if (dataType == ALPHANUMERIC_SLASH) {
							for (int i = 0; i < s.length(); i++) {
								if (ALPHA_NUMERIC_SLASH.indexOf(String.valueOf(s
										.charAt(i))) == -1) {
									return;
								}
							}
						}else {
							for (int i = 0; i < s.length(); i++) {
								if (m_charset.indexOf(String.valueOf(s
										.charAt(i))) == -1) {
									return;
								}
							}
						}

						char[] upper = s.toCharArray();

						if (upperCase) {
							for (int i = 0; i < upper.length; i++) {
								upper[i] = Character.toUpperCase(upper[i]);
							}
						}

						// super.insertString(offset, s, set);
						super.insertString(offset, new String(upper), set);
						numChars = getLength();
						if (numChars >= maxChars) {
							bDonotAllowInsert = true;
						}
					}
				}
			}
		} catch (Exception ex) {
		}
		return;
	}

	/**
	 * Overridden method of javax.swing.text.PlainDocument
	 * 
	 * @param offset
	 *            offset of the charecter to be inserted
	 * @param len
	 * 
	 * @throws BadLocationException
	 */

	public void remove(int offset, int len) throws BadLocationException {

		if (dataType == DECIMAL_DATA) {
			String txt = getText(offset, len);
			boolean bRemoved = false;

			// check for the decimal point in the text to be removed
			// If found, reset the flag, decimal counter and remove every thing
			// after decimal
			int indx = txt.indexOf(".");

			if (indx != -1) {
				bDecimalEntered = false;
				digitsAfterDecimalCount = 0;
				decimalOffset = 0;

				int length = getLength();

				if (length >= digitsWithDecimal) {
					super.remove(offset, length - offset);
					bRemoved = true;
				}
			} else if (offset > decimalOffset) {
				digitsAfterDecimalCount = digitsAfterDecimalCount - len;
			}

			if (!bRemoved) {
				super.remove(offset, len);
			}
		} else {
			super.remove(offset, len);
		}

		if (getLength() < maxChars) {
			bDonotAllowInsert = false;
		}

	}

	/**
	 * Resets the currency formatted text to normal numbers
	 * 
	 * @param txt
	 *            string
	 */

	public void reset(String txt) {

		try {
			// super.remove(0, this.getLength());
			remove(0, this.getLength());
			super.insertString(0, txt, null);

			// reset insertion flag based on number of characters
			if ((txt != null) && (txt.length() >= maxChars)) {
				bDonotAllowInsert = true;
			} else {
				bDonotAllowInsert = false;
			}
		} catch (Exception ex) {
		}
		return;
	}

	/**
	 * converts numeric text to currency format
	 * 
	 * @param txt
	 *            string
	 */

	public void currencyFormat(String txt) {

		try {
			super.remove(0, this.getLength());
			double value = (new Double(txt)).doubleValue();

			super.insertString(0, nf.format(value), null);
		} catch (Exception ex) {
		}
		return;
	}
}