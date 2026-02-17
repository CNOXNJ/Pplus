/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import com.csc.fsg.life.common.util.*;

/**
 * Class LongRange
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class LongRange {

	public long _min;

	public long _max;

	/**
	 * Constructor LongRange
	 * 
	 * @param min
	 * @param max
	 * @throws DataException
	 */

	public LongRange(String min, String max) throws DataException {
		this(CscLong.toLong(min), CscLong.toLong(max));
	}

	/**
	 * Constructor LongRange
	 * 
	 * @param min
	 * @param max
	 */

	public LongRange(long min, long max) {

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
