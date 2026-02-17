/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T038X;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class RATE_CHNG_OVRRIDE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class RATE_CHNG_OVRRIDE extends StringRule {

	/**
	 * Constructor RATE_CHNG_OVRRIDE
	 * 
	 * @param table
	 * @param column
	 */

	public RATE_CHNG_OVRRIDE(String table, String column) {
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

		Object obj = da.getEditValue(row, ADV_ARR_IND);

		if (isEqual(obj, "ADV")) {
			if (isEqual("V")) {
				_error.append(_column);
				_error.append(" cannot equal V when ");
				_error.append(ADV_ARR_IND);
				_error.append(" is equal to ADV");

				return false;
			}
		}

		/*
		 * SPR 1583 if( isEqual( obj, "ADV" ) ) { if( !isEqual( "N" ) ) {
		 * _error.append( _column ); _error.append( " must be N when " );
		 * _error.append( ADV_ARR_IND ); _error.append( " is equal to ADV" );
		 * return false; } }
		 */

		return true;
	}

	private static final String ADV_ARR_IND = "ADV_ARR_IND";
}
