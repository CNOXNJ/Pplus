
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOBHO;

/**
 * Insert the type's description here.
 * Creation date: (06/26/2001 9:27:47 AM)
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class APP_SIGN_STATE_VR
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class APP_SIGN_STATE_VR
	extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String FINRA_VR = "FINRA_VR";
	private static final String TRAINING_VR = "TRAINING_VR";
	private static final String RESIDENT_STATE_VR = "RESIDENT_STATE_VR";
	private static final String ISSUE_STATE_VR = "ISSUE_STATE_VR";
	private static final String POL_DEL_STATE_VR = "POL_DEL_STATE_VR";

	/**
	 * @param table java.lang.String
	 * @param column java.lang.String
	 */

	public APP_SIGN_STATE_VR(String table, String column) {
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

		Object objFinra = da.getEditValue(row, FINRA_VR);
		Object objTraining = da.getEditValue(row, TRAINING_VR);
		Object objResident = da.getEditValue(row, RESIDENT_STATE_VR);
		Object objIssue = da.getEditValue(row, ISSUE_STATE_VR);
		Object objPolicy = da.getEditValue(row, POL_DEL_STATE_VR);

		_values.add("Y");

		if (isEqual(objFinra, _values)) {
			if (!isEqual("Y") && !isEqual(objResident, _values) && !isEqual(objIssue, _values) && !isEqual(objPolicy, _values)) {
				_error.append(_column);
				_error.append(" or ");
				_error.append(RESIDENT_STATE_VR);
				_error.append(" or ");
				_error.append(ISSUE_STATE_VR);
				_error.append(" or ");
				_error.append(POL_DEL_STATE_VR);
				_error.append(" must be Y when ");
				_error.append(FINRA_VR);
				_error.append(" is Y");

				return false;
			}
		}else if (isEqual(objTraining, _values)) {
			if (!isEqual("Y") && !isEqual(objResident, _values) && !isEqual(objIssue, _values) && !isEqual(objPolicy, _values)) {
				_error.append(_column);
				_error.append(" or ");
				_error.append(RESIDENT_STATE_VR);
				_error.append(" or ");
				_error.append(ISSUE_STATE_VR);
				_error.append(" or ");
				_error.append(POL_DEL_STATE_VR);
				_error.append(" must be Y when ");
				_error.append(TRAINING_VR);
				_error.append(" is Y");

				return false;
			}
		}

		return true;
	}
}
