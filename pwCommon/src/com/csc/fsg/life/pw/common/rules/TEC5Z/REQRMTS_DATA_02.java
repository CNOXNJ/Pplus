/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TEC5Z;

/**
 * @author Tushar Gadhave
 * @07/10/2001
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class REQRMTS_DATA_02
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class REQRMTS_DATA_02 extends StringRule {

	// private static final String COI_IND_02 = "COI_IND_02";

	private String table;

	private String column;

	/**
	 * Constructor REQRMTS_DATA_02
	 * 
	 * @param table
	 * @param column
	 */

	public REQRMTS_DATA_02(String table, String column) {

		super(table, column);
		this.table = table;
		this.column = column;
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
		CHECK_REQRMTS_DATA chkCol = new CHECK_REQRMTS_DATA(table, column);
		String ClassName = getClass().getName().substring(
		        1 + getClass().getName().lastIndexOf("."));

		return chkCol.check(row, da, ClassName);
	}

	/*
	 * for(int i=1;i<=40;i++) { if(i==2) continue; /row da _error _value String
	 * ColumnToCheck = ""+i; if(ColumnToCheck.length() == 1) ColumnToCheck
	 * ="0"+ColumnToCheck; ColumnToCheck = "REQRMTS_DATA_"+ColumnToCheck; Object
	 * obj = da.getEditValue( row,ColumnToCheck ); if(isBlank()) { if (i == 3) {
	 * if(!isBlank(obj)) { _error.append( ColumnToCheck); _error.append( "
	 * Mnemonics must be entered consecutively"); return false; } } }
	 * if(!isBlank(obj)) { if( isEqual(obj.toString()) ) { _error.append(
	 * _column ); _error.append( " and " ); _error.append( ColumnToCheck );
	 * _error.append( " has same value.It is not permitted" ); return false; } } }
	 * return true; }
	 */

}
