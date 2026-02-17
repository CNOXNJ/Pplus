package com.csc.fsg.life.pw.common.rules.TW24X;

import com.csc.fsg.life.pw.common.rules.*;

public class GUAR_TYPE extends StringRule {

	public GUAR_TYPE(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);
		// WMA TT SPR# 154, 155 - Moved cross-edit logic to GUAR_DUR
		return true;
	}

}
