package com.csc.fsg.life.pw.common.rules.TW04X;

import com.csc.fsg.life.pw.common.rules.*;

public class FUND_TRAN_IND extends StringRule {

	private static final String NUMBER_TRNFR = "NUMBER_TRNFR";

	private static final String NUMBER_FREE_TRNFR = "NUMBER_FREE_TRNFR";

	public FUND_TRAN_IND(String table, String column) {
		super(table, column);
	}

	public boolean check(int row, IDataAccess da) throws Exception {
		super.check(row, da);
		Object obj = da.getEditValue(row, _column);
		String fundInd = obj.toString();

		if (!isBlank(fundInd)) {
			boolean isError = false;

			Object noOfFreeTransfers = da.getEditValue(row, NUMBER_FREE_TRNFR);
			if (isBlank(noOfFreeTransfers)) {

				_error.append(NUMBER_FREE_TRNFR);
				_error.append(" cannot be blank ");
				isError = true;
			}

			Object noOfTransfers = da.getEditValue(row, NUMBER_TRNFR);
			if (isBlank(noOfTransfers)) {

				if (isError)
					_error.append(" and ");

				_error.append(NUMBER_TRNFR);
				_error.append(" cannot be blank ");
				isError = true;
			}

			if (isError) {
				_error.append(" when  " + _column + " is not blank");
				return false;
			}
		}

		return true;
	}

}
