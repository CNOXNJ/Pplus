/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TT04T;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class NFO_LOAN_USAGE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class NFO_LOAN_USAGE extends StringRule {

	private static final String EXTTERMINSFA_CALC = "EXTTERMINSFA_CALC";

	/**
	 * Constructor NFO_LOAN_USAGE
	 * 
	 * @param table
	 * @param column
	 */

	public NFO_LOAN_USAGE(String table, String column) {
		super(table, column);
	}

	/**
	 * Method check
	 * 
	 * @param row
	 * @param da
	 * @return
	 * @throws Exception
	 */

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, EXTTERMINSFA_CALC);

		_values.add("E");
		_values.add("F");

		if (isEqual(obj, _values)) {
			if (!isEqual("B")) {
				_error.append(_column);
				_error.append(" must be B when ");
				_error.append(EXTTERMINSFA_CALC);
				_error.append(" is E or F");

				return false;
			}
		}

		/*
		 * SPR 1323 obj = da.getEditValue( row, NFO_CALC_IND ); if( isEqual(
		 * obj, "A" ) ) { if( !isEqual( "N" ) ) { _error.append( _column );
		 * _error.append( " must be N when " ); _error.append( NFO_CALC_IND );
		 * _error.append( " is A" ); return false; } }
		 */

		return true;
	}
}
