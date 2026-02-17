/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T028E;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class FEM_SEL_GR_RT_TBL
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FEM_SEL_GR_RT_TBL extends StringRule {

	/**
	 * Constructor FEM_SEL_GR_RT_TBL
	 * 
	 * @param table
	 * @param column
	 */

	public FEM_SEL_GR_RT_TBL(String table, String column) {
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
		 * //SPR 1198 Disable Edit int sp = IntegerRule.getEditValue( da, row,
		 * SELECT_PERIOD ); if( sp == 0 ) { if( !isEqual( "N/A") ) {
		 * _error.append( _column ); _error.append( " must be N/A when " );
		 * _error.append( SELECT_PERIOD ); _error.append( " is equal to 0" );
		 * return false; } }
		 */

		return true;
	}
}
