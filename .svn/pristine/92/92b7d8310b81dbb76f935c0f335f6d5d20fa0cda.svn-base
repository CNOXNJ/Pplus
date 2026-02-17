package com.csc.fsg.life.pw.common.rules.TT04T;

import com.csc.fsg.life.pw.common.rules.IDataAccess;
import com.csc.fsg.life.pw.common.rules.StringRule;

public class PARTIAL_APOAPL_OPT extends StringRule {

	private static final String VANISH_PREM_IND = "VANISH_PREM_IND";

	/**
	 * Constructor VANISH_PREM_IND
	 * @param table
	 * @param column
	 */

	public PARTIAL_APOAPL_OPT(String table, String column) {
		super(table, column);
	}

	/**
	 * Method check 
	 * @param row
	 * @param da
	 * @return
	 *
	 * @throws Exception
	 */

	public boolean check(int row, IDataAccess da)
		throws Exception {

		super.check(row, da);

		Object obj = da.getEditValue(row, VANISH_PREM_IND);

		_values.add("B");
		_values.add("C");
		_values.add("P");

		if (isEqual(obj, _values)) {		
			if (isBlank()){
				_error.append(_column);
				_error.append(" is required when ");
				_error.append(VANISH_PREM_IND);
				_error.append(" is B,C OR P");
				return false;
			}

		}
		

		return true;
	}

}
