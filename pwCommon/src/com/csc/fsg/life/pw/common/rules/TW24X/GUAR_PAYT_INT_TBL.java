package com.csc.fsg.life.pw.common.rules.TW24X;

import com.csc.fsg.life.pw.common.rules.*;

public class GUAR_PAYT_INT_TBL extends StringRule {

	private static final String GUAR_TYPE = "GUAR_TYPE";

	private static final String GUAR_DUR = "GUAR_DUR";

	public GUAR_PAYT_INT_TBL(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);

		// Fix for SPR 150-153, WMA-PH1

		Object obj = da.getEditValue(row, _column);
		String resType = obj.toString();

		Object gaurObj = da.getEditValue(row, GUAR_TYPE);
		String guarType = gaurObj.toString();

		Object gaurDurObj = da.getEditValue(row, GUAR_DUR);
		String guarDur = gaurDurObj.toString();

		// Fix for SPR 150 and 151, WMA-PH1
		if (!(resType.equalsIgnoreCase("N/A"))
		        && guarType.equalsIgnoreCase("N")) {
			_error.append(_column);
			_error.append(" should be N/A when ");
			_error.append(GUAR_TYPE);
			_error.append(" is N-None");
			return false;
		}
		// Fix for SPR 152 and 153, WMA-PH1
		if (!(resType.equalsIgnoreCase("N/A")) && guarDur.equalsIgnoreCase("0")) {
			_error.append(_column);
			_error.append(" should be N/A when ");
			_error.append(GUAR_DUR);
			_error.append(" is 0");
			return false;
		}
		return true;
	}
}
