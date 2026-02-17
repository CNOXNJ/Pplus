/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T097X;

/**
 * Insert the type's description here. Creation date: (06/26/2001 9:27:47 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class ADMIN_SURR_SPEC
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ADMIN_SURR_SPEC extends StringRule {

	/**
	 * DCLR_INT_RT_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public ADMIN_SURR_SPEC(String table, String column) {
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
		 * SPR 1596 Object obj = da.getEditValue( row, CALC_TYPE_IND ); if(
		 * isEqual ( obj, "M" ) ) { if ( isEqual ("N/A") ) { _error.append(
		 * _column ); _error.append( " cannot be N/A when " ); _error.append(
		 * CALC_TYPE_IND ); _error.append( " is M" ); return false; } }
		 */

		return true;
	}
}
