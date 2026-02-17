/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.text.*;
import com.csc.fsg.life.common.util.*;

/**
 * Class DoubleRange
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class DoubleRange {

	public double _min;

	public double _max;

	private int _scale;

	private short _dbLen;

	private NumberFormat _format;

	/**
	 * Constructor DoubleRange
	 * 
	 * @param min
	 * @param max
	 * @param dbLen
	 * @param scale
	 * @throws DataException
	 */

	public DoubleRange(String min, String max, short dbLen, int scale)
	        throws DataException {
		this(CscDouble.toDouble(min), CscDouble.toDouble(max), dbLen, scale);
	}

	/**
	 * Constructor DoubleRange
	 * 
	 * @param min
	 * @param max
	 * @param dbLen
	 * @param scale
	 */

	public DoubleRange(double min, double max, short dbLen, int scale) {

		_min = min;
		_max = max;
		_dbLen = dbLen;
		_scale = scale;

		int left = _dbLen - _scale;

		_format = NumberFormat.getNumberInstance();
		_format.setGroupingUsed(true);
		_format.setMinimumFractionDigits(_scale);
		_format.setMaximumFractionDigits(_scale);
		_format.setMaximumIntegerDigits(left);
	}

	/**
	 * Method toString
	 * 
	 * @return
	 */

	public String toString() {

		StringBuffer sb = new StringBuffer(32);

		sb.append(_format.format(_min));
		sb.append(" to ");
		sb.append(_format.format(_max));

		return sb.toString();
	}
}
