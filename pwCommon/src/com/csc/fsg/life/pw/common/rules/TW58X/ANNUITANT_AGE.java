package com.csc.fsg.life.pw.common.rules.TW58X;

import com.csc.fsg.life.pw.common.rules.*;

public class ANNUITANT_AGE extends DoubleRule {

	public ANNUITANT_AGE(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);
		return true;
	}

}
