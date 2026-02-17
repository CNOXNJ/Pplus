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
 * Class AUTOPRLOANAVA_IND
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AUTOPRLOANAVA_IND extends StringRule {

	private static final String CASH_VALUE_METHOD = "CASH_VALUE_METHOD";

	/**
	 * Constructor AUTOPRLOANAVA_IND
	 * 
	 * @param table
	 * @param column
	 */

	public AUTOPRLOANAVA_IND(String table, String column) {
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

		Object obj = da.getEditValue(row, CASH_VALUE_METHOD);

		if (isEqual(obj, "X")) {
			if (!isEqual("N")) {
				_error.append(_column);
				_error.append(" must be N when ");
				_error.append(CASH_VALUE_METHOD);
				_error.append(" is X");

				return false;
			}
		}

		/*
		 * _values.add( "L" ); _values.add( "N" ); if( isEqual( obj, _values ) ) {
		 * if( !isEqual( "A" ) ) { _error.append( _column ); _error.append( "
		 * must be A when " ); _error.append( CASH_VALUE_METHOD );
		 * _error.append( " is L or N" ); return false; } }
		 */

		return true;
	}
}
