/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.util;

import javax.swing.text.*;
import java.text.*;

/**
 * This class extends javax.swing.text.PlainDocument and implements the logic to
 * restrict the type (DECIMAL, NUMERIC and ALPHA NUMERIC) and number of
 * charecters to be entered into a text field. Overrides insertString() and
 * remove() methods of PlainDocument
 * 
 * @author Ramgopal Madarapu
 */

public class WizardCustomDocumentUpd extends PlainDocument {

	private boolean bDonotAllowInsert = false; // Boolean flag for text

	// insertion

	private boolean bDecimalEntered = false; // Boolean flag for decimal

	// insertion

	private int dataType = 0; // Data type - DECIMAL_DATA, NUMERIC_DATA and

	// ALPHANUMERIC_DATA

	private int maxChars = 0; // Maximum charecters allowed to insert

	private int digitsWithDecimal = 13; // Counter

	private int digitsAfterDecimalCount = 0; // Counter

	private int decimalOffset = 0; // Decimal offset indicator

	public static final int DECIMAL_DATA = 1;

	public static final int NUMERIC_DATA = 2;

	public static final int ALPHANUMERIC_DATA = 3;

	private NumberFormat nf = null; // Holds currency format instance

	/**
	 * Constructor - creates new object
	 * 
	 * @param datatype
	 *            data type
	 * @param numofchars
	 *            maximum number of charecters allowed to be inserted
	 */

	public WizardCustomDocumentUpd(int datatype, int numofchars) {

		dataType = datatype;
		maxChars = numofchars;
		digitsWithDecimal = numofchars - 2;
		nf = java.text.NumberFormat.getCurrencyInstance();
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
	 * @throws BadLocationException
	 */

	public void insertString(int offset, String s, AttributeSet set)
	        throws BadLocationException {

		double value = 0;
		int numChars = 0;

		try {
			if (!bDonotAllowInsert) {
				if (s != null) {
					// For decimal data:
					// ---> validate input string for numeric values.
					// ---> Also, allow "." for decimal point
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
								// do not allow more than 3 digits after decimal
								if ((digitsAfterDecimalCount >= 3)) {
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
						}
						super.insertString(offset, s, set);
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

			// reset insertion flag
			bDonotAllowInsert = false;
			if (!bRemoved) {
				super.remove(offset, len);
			}
		} else {
			super.remove(offset, len);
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
