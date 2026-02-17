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
 * Class DISTRIBUTION_CODE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class DISTRIBUTION_CODE extends
        com.csc.fsg.life.pw.common.rules.StringRule {

	/**
	 * SORT_FIELDS_TBL constructor comment.
	 * 
	 * @param table
	 *            java.lang.String
	 * @param column
	 *            java.lang.String
	 */

	public DISTRIBUTION_CODE(String table, String column) {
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

		Object obj = da.getEditValue(row, REPORT_NUMBER);

		_values.add("A20");
		_values.add("A27");
		_values.add("A28");
		_values.add("C01");
		_values.add("C02");
		_values.add("C25");
		_values.add("E04");
		_values.add("E06");
		_values.add("E07");
		_values.add("E08");
		_values.add("E09");
		_values.add("E10");
		_values.add("E34");
		_values.add("E36");
		_values.add("E37");
		_values.add("E38");
		_values.add("R01");
		_values.add("R02");
		_values.add("R03");
		_values.add("R04");
		_values.add("T01");
		_values.add("T02");
		_values.add("T03");
		_values.add("X01");
		_values.add("X02");
		_values.add("X03");

		if (isEqual(obj, _values)) {
			if (!isBlank()) {
				_error.append(_column);
				_error.append(" must be blank for Report entered ");

				return false;
			}
		}

		/*
		 * _values.clear(); if( isBlank() ) { for(int i=1;i<10;i++) { obj =
		 * da.getEditValue( row, "SORT_FLD_0"+i); if( !isBlank(obj) ){
		 * _error.append( "SORT_FLD_0"+i ); _error.append( " must be blank when
		 * DISTRIBUTION_CODE is blank" ); return false; } } }
		 */

		return true;
	}

	private static final String REPORT_NUMBER = "REPORT_NUMBER";
}
