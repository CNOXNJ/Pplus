package com.csc.fsg.life.xg.ui.xgtable;

public final class XGTableString extends BaseObject {

	private String value;
	private String initialValue;
	private short maxChars;

	public XGTableString(String val, short maxChars)
	{
		initialValue = val;
		this.maxChars = maxChars;

		//		if (val.length() == 0) {
		//			val = " ";
		//		}

		value = val;
	}
	public static String toByteString(String s) {

		int len = s.length();
		StringBuffer sb = new StringBuffer(256);
		byte[] b = s.getBytes();

		for (int i = 0; i < len; i++) {
			sb.append(b[i] & 0xff);

			if (i < len - 1) {
				sb.append(" ");
			}
		}

		return sb.toString();
	}

	public static boolean startsWithByte(String s, byte b1) {

		if (s.length() == 0) {
			return false;
		}

		byte[] b = s.getBytes();
		byte b2 = (byte) (b[0] & 0xff);

		return b1 == b2;
	}

	public void setValue(String s) {

		if (value.equals(s)) {
			return;
		}
		value = s;
		dirty = true;
	}

	public boolean isBlank() {
		return (value.length() == 0);
	}

	void setInitialValue(String s) {
		initialValue = s.toUpperCase();
	}

	public String getInitialValue() {
		return initialValue;
	}
	
	public void resetInitialValue()
	{
		initialValue = toDBString(false);
		dirty = false;
	}
	
	public void resetValue()
	{
		value = initialValue;
		dirty = false;
	}

	public String getValue() {
		return value;
	}

	public String toString() {
		return value;
	}

	public String toDBString(boolean initial)
	{
		if (initial) {
			return initialValue;
		}
		return value;
	}
}
