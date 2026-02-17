/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.utils;

import java.io.Serializable;
import java.util.Comparator;

public final class StringSortComparator implements Comparator<String>, Serializable {

	private static final long serialVersionUID = 3478837366352953713L;

	public int compare(String str1, String str2) {
		String s1 = str1.toUpperCase();
		String s2 = str2.toUpperCase();
		return s1.compareTo(s2);
	}
}
