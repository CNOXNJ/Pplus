/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T001X1;

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class SORT_FLD_05
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class SORT_FLD_05 extends StringRule {

	/**
	 * Constructor SORT_FLD_05
	 * 
	 * @param table
	 * @param column
	 */

	public SORT_FLD_05(String table, String column) {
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
		 * Object obj = da.getEditValue( row, DISTRIBUTION_CODE ); if(
		 * isBlank(obj) ) { if( !isBlank() ) { _error.append( _column );
		 * _error.append( " must be blank when "); _error.append(
		 * DISTRIBUTION_CODE ); _error.append(" is blank " ); return false; } }
		 */

		return true;
	}
}
