/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import com.csc.fsg.life.common.util.*;

/**
 * Class IntegerRange
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class IntegerRange {

	public int _min;

	public int _max;

	/**
	 * Constructor IntegerRange
	 * 
	 * @param min
	 * @param max
	 * @throws DataException
	 */

	public IntegerRange(String min, String max) throws DataException {
		this(CscInteger.toInt(min), CscInteger.toInt(max));
	}

	/**
	 * Constructor IntegerRange
	 * 
	 * @param min
	 * @param max
	 */

	public IntegerRange(int min, int max) {

		_min = min;
		_max = max;
	}

	/**
	 * Method toString
	 * 
	 * @return
	 */

	public String toString() {

		StringBuffer sb = new StringBuffer(32);

		sb.append(_min);
		sb.append(" to ");
		sb.append(_max);

		return sb.toString();
	}
}
