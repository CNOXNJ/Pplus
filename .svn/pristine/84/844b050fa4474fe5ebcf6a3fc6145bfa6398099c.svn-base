/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg;

/**
 * Noninstantiable utility class for Constants
 */
public final class BooleanConstants {

	// Suppress default constructor for noninstantiability
	private BooleanConstants() {
	}

	/**
	 * The <code>Boolean</code> object corresponding to the primitive value
	 * <code>true</code>.
	 */
	public static final Boolean TRUE = Boolean.valueOf(true);

	/**
	 * The <code>Boolean</code> object corresponding to the primitive value
	 * <code>false</code>.
	 */
	public static final Boolean FALSE = Boolean.valueOf(false);

	/**
	 * Returns a <tt>Boolean</tt> instance representing the specified
	 * <tt>boolean</tt> value. If the specified <tt>boolean</tt> value is
	 * <tt>true</tt>, this method returns <tt>Boolean.TRUE</tt>; if it is
	 * <tt>false</tt>, this method returns <tt>Boolean.FALSE</tt>. If a
	 * new <tt>Boolean</tt> instance is not required, this method should
	 * generally be used in preference to the constructor
	 * {@link #Boolean(boolean)}, as this method is likely to to yield
	 * significantly better space and time performance.
	 * 
	 * @param b a boolean value.
	 * @return a <tt>Boolean</tt> instance representing <tt>b</tt>.
	 * @since 1.4
	 */
	public static Boolean valueOf(boolean b) {
		return (b ? TRUE : FALSE);
	}

	/**
	 * Returns a <code>Boolean</code> with a value represented by the
	 * specified String. The <code>Boolean</code> returned represents the
	 * value <code>true</code> if the string argument is not <code>null</code>
	 * and is equal, ignoring case, to the string <code>"true"</code>.
	 * <p>
	 * Example: <tt>Boolean.valueOf("True")</tt> returns <tt>true</tt>.<br>
	 * Example: <tt>Boolean.valueOf("yes")</tt> returns <tt>false</tt>.
	 * 
	 * @param s a string.
	 * @return the <code>Boolean</code> value represented by the string.
	 */
	public static Boolean valueOf(String s) {
		return toBoolean(s) ? TRUE : FALSE;
	}

	private static boolean toBoolean(String name) {
		return ((name != null) && name.equalsIgnoreCase("true"));
	}
}
