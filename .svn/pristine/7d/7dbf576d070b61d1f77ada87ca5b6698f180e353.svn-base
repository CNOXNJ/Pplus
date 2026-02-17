/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T018X;

/*
 * $Log: BILLING_DATE.java,v $
 * Revision 1.1.4.1  2009/06/10 13:34:31  asiapac\asingla4
 * CD retrofit
 *
 * Revision 1.2  2009/03/13 21:12:23  ddole
 * ENH915 - use isPopulated and isMaxDate
 *
 * Revision 1.1  2007/12/19 19:34:04  pdzilenski
 * WMA 07.2.0 Release
 *
 * Revision 1.1  2007/12/12 13:39:57  pdzilenski
 * WMA 07.2.0 Release
 *
 * Revision 1.1  2007/12/07 17:07:51  pdzilenski
 * WMA 07.2.0 Release
 *
 * Revision 1.1  2007/12/07 17:03:11  pdzilenski
 * *** empty log message ***
 * Rev 1.1 Jul 31
 * 2001 16:13:38 CT0DJ20 Product Wizard 1.0 Build 112 Rev 1.0 Jun 29 2001
 * 07:46:02 ddas3 Initial revision. Rev 1.4 Jun 20 2001 19:30:10 psantoro remove
 * debugging statements Rev 1.3 Jun 20 2001 18:51:38 psantoro added debugging
 * statements Rev 1.2 Jun 20 2001 17:40:02 psantoro changes required for new
 * base class Rev 1.1 Jun 20 2001 14:45:42 psantoro fix defects Rev 1.0 Jun 20
 * 2001 12:47:22 psantoro Initial revision.
 */

/**
 * @author Peter Santoro
 */

import com.csc.fsg.life.pw.common.rules.*;
import java.util.*;

/* Modifications: ENH915 */
// ENH915 - use isPopulated and isMaxDate

/**
 * Class BILLING_DATE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BILLING_DATE extends DateRule {

	private static final String EXTRACT_DATE = "EXTRACT_DATE";

	/**
	 * Constructor BILLING_DATE
	 * 
	 * @param table
	 * @param column
	 */

	public BILLING_DATE(String table, String column) {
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

		if (!isPopulated()) {
			return true;
		}

		Object obj = da.getEditValue(row, EXTRACT_DATE);

		if (isBlank(obj)) {
			return true;
		}

		String s = obj.toString();

		if (!isMaxDate(s)) {
			Date date = parseDate(s);
			GregorianCalendar cal = DateRule.createCalendar(date);

			if (_value.before(cal)) {
				_error.append(_column);
				_error.append(" must be greater than or equal to ");
				_error.append(EXTRACT_DATE);
				return false;
			}
		}

		return true;
	}
}
