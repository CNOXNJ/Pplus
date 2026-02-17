
/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
 * SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
 * IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
 * CSC FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.TOBIO;

/**
 * Insert the type's description here.
 * Creation date: (06/26/2001 9:27:47 AM)
 * @author: Administrator
 */

import com.csc.fsg.life.pw.common.rules.IDataAccess;

/**
 * Class HO_RECVD_DATE_VR
 *
 * @author CSC-FSG,E.Hartford
 * @version CD 1.2 , 09-24-2002
 */

public class HO_RECVD_DATE_VR
	extends com.csc.fsg.life.pw.common.rules.StringRule {

	private static final String APP_SIGNED_DATE_VR = "APP_SIGNED_DATE_VR";
	private static final String POLICY_EFF_DATE_VR = "POLICY_EFF_DATE_VR";

	/**
	 * @param table java.lang.String
	 * @param column java.lang.String
	 */

	public HO_RECVD_DATE_VR(String table, String column) {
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

		Object objApp = da.getEditValue(row, APP_SIGNED_DATE_VR);
		Object objPolicy = da.getEditValue(row, POLICY_EFF_DATE_VR);

		_values.add("Y");

		if (!isEqual("Y") && !isEqual(objApp, _values) && !isEqual(objPolicy, _values)) {
			_error.append(_column);
			_error.append(" or ");
			_error.append(APP_SIGNED_DATE_VR);
			_error.append(" or ");
			_error.append(POLICY_EFF_DATE_VR);

			_error.append(" must be Y ");

			return false;
		}
		return true;
	}
}
