/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TA22F;

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;

/**
 * Class TRX_FEE_PCT
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TRX_FEE_PCT extends DoubleRule {

	private static final String TRX_FEE_AMT = "TRX_FEE_AMT";

	/**
	 * Constructor TRX_FEE_PCT
	 * 
	 * @param table
	 * @param column
	 */

	public TRX_FEE_PCT(String table, String column) {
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

		if (!isBlank()) {
			if (eval(_value > 0.00)) {

				Object obj = da.getEditValue(row, TRX_FEE_AMT);
				double TrxAmt = getEditValue(da, row, TRX_FEE_AMT);

				if (!isBlank(obj)) {
					if (eval(TrxAmt > 0)) {
						_error.append(_column);
						_error.append(" and ");
						_error.append(TRX_FEE_AMT);
						_error.append(" cannot both have values");
						return false;
					}
				}
			}
		}
		return true;
	}
}
