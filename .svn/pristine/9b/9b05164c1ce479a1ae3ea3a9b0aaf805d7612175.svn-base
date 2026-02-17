package com.csc.fsg.life.pw.common.rules.TTD1T;

import com.csc.fsg.life.pw.common.rules.*;

public class NEW_INSRD_MAX_AGE extends IntegerRule {

	private static final String NEW_INSRD_MIN_AGE = "NEW_INSRD_MIN_AGE";

	public NEW_INSRD_MAX_AGE(String table, String column) {
		super(table, column);
	}


	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		int minAge = getEditValue(da, row, NEW_INSRD_MIN_AGE);

		if (eval(_value < minAge)) {
			_error.append(_column);
			_error.append(" must be greater than the  ");
			_error.append(NEW_INSRD_MIN_AGE);
			_error.append(".");
			return false;
		}
		
		if (eval(_value == minAge) && eval(_value!=0)) {
			_error.append(_column);
			_error.append(" must be greater than the  ");
			_error.append(NEW_INSRD_MIN_AGE);
			_error.append(" or both should be Zero. ");
			_error.append(".");
			return false;
		}
	
			
		return true;
	}
}
