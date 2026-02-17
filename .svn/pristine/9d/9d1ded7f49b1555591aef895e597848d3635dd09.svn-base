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
 * Class APL_LIMIT_RULE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class APL_LIMIT_RULE extends StringRule {

	/**
	 * Constructor APL_LIMIT_RULE
	 * 
	 * @param table
	 * @param column
	 */

	public APL_LIMIT_RULE(String table, String column) {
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
		 * SPR 1371 int min = IntegerRule.getEditValue( da, row, MIN_CONS_APL );
		 * if( eval( min > 0 ) ) { _values.add( "B" ); _values.add( "C" ); if(
		 * !isEqual( _values ) ) { _error.append( _column ); _error.append( "
		 * must be B or C when " ); _error.append( MIN_CONS_APL );
		 * _error.append( " is greater than zero" ); return false; } }
		 */

		return true;
	}
}
