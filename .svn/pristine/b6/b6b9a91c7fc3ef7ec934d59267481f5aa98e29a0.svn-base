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
 * Class EXTTERMINSAVA_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class EXTTERMINSAVA_IND extends StringRule {

	private static final String REDPADUPFAMT_CALC = "REDPADUPFAMT_CALC";

	/**
	 * Constructor EXTTERMINSAVA_IND
	 * 
	 * @param table
	 * @param column
	 */

	public EXTTERMINSAVA_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, REDPADUPFAMT_CALC);

		if (isEqual(obj, "D")) {
			if (isEqual("N")) {
				_error.append(_column);
				_error.append(" cannot be N when ");
				_error.append(REDPADUPFAMT_CALC);
				_error.append(" is D");

				return false;
			}
		}

		/*
		 * SPR 1371 obj = da.getEditValue( row, AUTONONFORF_OPTION ); if(
		 * isEqual( obj, "E" ) ) { if( (!isEqual( "A" )) || (!isEqual( "L" )) ) {
		 * /SPR 1335 / return true; _error.append( _column ); _error.append( "
		 * must be A or L when " ); _error.append( AUTONONFORF_OPTION );
		 * _error.append( " is E" ); return false; } }
		 */

		return true;
	}
}
