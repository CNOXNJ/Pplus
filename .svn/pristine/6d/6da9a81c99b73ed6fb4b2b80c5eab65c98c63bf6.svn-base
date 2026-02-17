/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T001X1;

/**
 * Insert the type's description here. Creation date: (06/25/2001 10:53:13 AM)
 * 
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class CNTRL_BRK_02
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CNTRL_BRK_02 extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String SORT_FLD_02 = "SORT_FLD_02";

	/**
	 * SORT_FIELDS_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public CNTRL_BRK_02(String table, String column) {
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

		Object obj = da.getEditValue(row, SORT_FLD_02);

		if (isBlank(obj)) {
			if (!isBlank()) {
				_error.append(_column);
				_error.append(" must be blank when ");
				_error.append(SORT_FLD_02);
				_error.append(" is blank");

				return false;
			}
		}

		/*
		 * SPR 1689 obj = da.getEditValue( row, REPORT_NUMBER ); _values.add (
		 * "A06" ); _values.add ( "A07" ); _values.add ( "A08" ); _values.add (
		 * "A15" ); _values.add ( "A16" ); _values.add ( "A17" ); _values.add (
		 * "A18" ); _values.add ( "A21" ); _values.add ( "A23" ); _values.add (
		 * "A25" ); _values.add ( "A29" ); _values.add ( "A33" ); _values.add (
		 * "A37" ); _values.add ( "A40" ); _values.add ( "A42" ); _values.add (
		 * "A46" ); _values.add ( "C25" ); _values.add ( "E11" ); _values.add (
		 * "E12" ); _values.add ( "E13" ); _values.add ( "E21" ); _values.add (
		 * "E24" ); _values.add ( "E25" ); _values.add ( "E26" ); _values.add (
		 * "E27" ); _values.add ( "E39" ); if( isEqual( obj, _values ) ) { if(
		 * isEqual("Y") ) { _error.append( _column ); _error.append( " of Y not
		 * valid for Report entered " ); return false; } }
		 */

		return true;
	}

}
