package com.csc.fsg.life.xg.ui.clientutils;

import javax.swing.text.*;

public class JTextFieldFilter extends PlainDocument {

	private static final long serialVersionUID = -1613877953167056620L;
	public static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
	public static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	public static final String ALPHA = LOWERCASE + UPPERCASE;
	public static final String NUMERIC = "0123456789";
	public static final String FLOAT = NUMERIC + ".";
	public static final String ALPHA_NUMERIC = ALPHA + NUMERIC;
	public static final String XML_ALLOWED_CHARS = "!#$%'()*+,-./:;=?@[\\]^_`{|}~";
	public static final String XML_NOT_ALLOWED_CHARS = "<>&\"";
	public static final String SPACE = " ";

	protected String acceptedChars = null;
	protected boolean negativeAccepted = false;

	protected int maxLength = -1;

	public JTextFieldFilter() {
		this(ALPHA_NUMERIC);
	}

	public JTextFieldFilter(String acceptedchars) {
		acceptedChars = acceptedchars;
	}

	public JTextFieldFilter(String acceptedchars, int maxlength) {
		acceptedChars = acceptedchars;
		this.maxLength = maxlength;

	}

	public void setMaximunLength(int maxLength) {
		this.maxLength = maxLength;
	}

	public void setNegativeAccepted(boolean negativeaccepted) {
		if (acceptedChars.equals(NUMERIC) || acceptedChars.equals(FLOAT)
				|| acceptedChars.equals(ALPHA_NUMERIC)) {
			negativeAccepted = negativeaccepted;
			acceptedChars += "-";
		}
	}

	public void insertString(int offset, String str, AttributeSet attr)
			throws BadLocationException {
		if (str == null)
			return;

		if (acceptedChars.equals(UPPERCASE))
			str = str.toUpperCase();
		else if (acceptedChars.equals(LOWERCASE))
			str = str.toLowerCase();

		for (int i = 0; i < str.length(); i++) {
			if (acceptedChars.indexOf(String.valueOf(str.charAt(i))) == -1)
				return;
		}

		if ((maxLength != -1) && ((getLength() + str.length()) > maxLength)) {
			return;
		}

		if (acceptedChars.equals(FLOAT)
				|| (acceptedChars.equals(FLOAT + "-") && negativeAccepted)) {
			if (str.indexOf(".") != -1) {
				if (getText(0, getLength()).indexOf(".") != -1) {
					return;
				}
			}
		}

		if (negativeAccepted && str.indexOf("-") != -1) {
			if (str.indexOf("-") != 0 || offset != 0) {
				return;
			}
		}
		super.insertString(offset, str, attr);
	}
}
