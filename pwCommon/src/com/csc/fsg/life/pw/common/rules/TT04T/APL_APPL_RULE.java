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
 * Class APL_APPL_RULE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class APL_APPL_RULE extends StringRule {

	/**
	 * Constructor APL_APPL_RULE
	 * 
	 * @param table
	 * @param column
	 */

	public APL_APPL_RULE(String table, String column) {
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

		/*
		 * SPR 1371 int max = IntegerRule.getEditValue( da, row, MAX_CONS_MONTHS );
		 * if( eval( max > 0 ) ) { if( !isEqual( "C" ) ) { _error.append(
		 * _column ); _error.append( " must be C when " ); _error.append(
		 * MAX_CONS_MONTHS ); _error.append( " is greater than zero" ); return
		 * false; } }
		 */

		return true;
	}
}
