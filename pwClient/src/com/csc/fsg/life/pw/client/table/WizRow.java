package com.csc.fsg.life.pw.client.table;

import java.text.ParseException;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.AssertionException;
import com.csc.fsg.life.common.util.DataException;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.wizards.FundFAVPage;
import com.csc.fsg.life.pw.client.wizards.FundMainPage;
import com.csc.fsg.life.pw.common.util.Constants;

/**
 * @author CT07492 This extension of Row customizes the toString method for use
 *         in the the FundWizard.
 */
/* Modifications: ENH629 */

public class WizRow extends Row {

	/**
	 * Constructor Row
	 * 
	 * @param iTable
	 * @param columns
	 * @param cols
	 * @param subset
	 * @throws AssertionException
	 * @throws DataException
	 * @throws ParseException
	 */
	private static Log _log = PWClientLogManager.getLog();

	public WizRow(CscTable iTable, int columns, CscColumn cols[], String subset)
	        throws ParseException, DataException, AssertionException {
		super(iTable, columns, cols, subset);
		markInserted(); // force dirty so will be picked up in save
	}

	/**
	 * Constructor Row
	 * 
	 * @param iTable
	 * @param columns
	 * @param cols
	 * @param line
	 * @param delim
	 * @throws AssertionException
	 * @throws DataException
	 * @throws IllegalArgumentException
	 * @throws NumberFormatException
	 * @throws ParseException
	 */

	public WizRow(CscTable iTable, int columns, CscColumn cols[], String line,
	        char delim) throws ParseException, NumberFormatException,
	        IllegalArgumentException, DataException, AssertionException {

		super(iTable, columns, cols, line, delim);
		markInserted(); // force dirty so will be picked up in save
	}

	/**
	 * Method toString
	 * 
	 * @return
	 */

	public String toString() {

		StringBuffer sb = new StringBuffer(512);
		boolean useInitialValue = isDeleted();

		if (_iTable._name.equals(FundMainPage.FUND_TBL_NAME)) {
			toStringAsFundTable(sb, useInitialValue);
		} else if (_iTable._name.equals(FundFAVPage.FAV_TBL_NAME)) {
			toStringAsFavTable(sb, useInitialValue);
		} else {
			return super.toString();
		}

		return sb.toString();
	}

	private void toStringAsFundTable(StringBuffer sb, boolean useInitialValue) {
		for (int i = 0; i < _data.length; i++) { // iterate over the columns
			switch (i) {
				case 0:
					sb.append("COMPANY_CODE").append(Constants.HTAB);
					break;
				case 1:
					sb.append("FUND_NAME").append(Constants.HTAB);
					break;
				case 2:
					sb.append("ABR_FUND_NAME").append(Constants.HTAB);
					break;
				case 3:
					sb.append("FUND_TYPE").append(Constants.HTAB);
					break;
				case 4:
					sb.append("FUND_NUMBER").append(Constants.HTAB);
					break;
				case 5:
					sb.append("EFF_DATE").append(Constants.HTAB);
					break;
				case 6:
					sb.append("TAX_STATUS").append(Constants.HTAB);
					break;
				case 7:
					sb.append("FUND_FAM_CODE").append(Constants.HTAB);
					break;

				case 8:
					sb.append("FUND_ST_CODE").append(Constants.HTAB);
					break;

				case 9:
					sb.append("FUND_STATUS").append(Constants.HTAB);
					break;
				case 10:
					sb.append("FUND_TERM_DT").append(Constants.HTAB);
					break;
				case 11:
					sb.append("NEW_BUS_TERM_DT").append(Constants.HTAB);
					break;
					
				case 12:
					sb.append("REBAL").append(Constants.HTAB);
					break;
				case 13:
					sb.append("RFEE_SUBSET_PTR").append(Constants.HTAB);
					break;
				case 14:
					sb.append("HARD_CLOSE_EFF_DATE").append(Constants.HTAB);
					break;
				case 15:
					sb.append("HARD_CLOSE_ORIGINATOR_CODE").append(Constants.HTAB);
					break;
				case 16:
					sb.append("HARD_CLOSE_MEMO_CODE").append(Constants.HTAB);
					break;
				case 17:
					sb.append("HARD_CLOSE_SUCCESSOR_FUND").append(Constants.HTAB);
					break;
				case 18:
					sb.append("LIQUIDATION_EFF_DATE").append(Constants.HTAB);
					break;
				case 19:
					sb.append("LIQUIDATION_ORIGINATOR_CODE").append(Constants.HTAB);
					break;
				case 20:
					sb.append("LIQUIDATION_MEMO_CODE").append(Constants.HTAB);
					break;
				case 21:
					sb.append("LIQUIDATION_SUCCESSOR_FUND").append(Constants.HTAB);
					break;
				default:
					_log.debug("Problem building Save data!");
					break;
			}
			toStringByType(sb, useInitialValue, i);

			if (i < (_data.length - 1)) {
				sb.append(Constants.HTAB);
			}
		}
	}

	private void toStringAsFavTable(StringBuffer sb, boolean useInitialValue) {
		for (int i = 0; i < _data.length; i++) { // iterate over the columns
			switch (i) {
				case 0:
					sb.append("FAV_CODE").append(Constants.HTAB);
					break;
				case 1:
					sb.append("FAV_CALC_IND").append(Constants.HTAB);
					break;
				case 2:
					sb.append("FAV_USE_INDICATOR").append(Constants.HTAB);
					break;
				case 3:
					sb.append("FAV_FACTOR").append(Constants.HTAB);
					break;
				case 4:
					sb.append("FAV_DESCRIPTION").append(Constants.HTAB);
					break;
				default:
					_log.debug("Problem building Save data!");
					break;
			}
			toStringByType(sb, useInitialValue, i);

			if (i < (_data.length - 1)) {
				sb.append(Constants.HTAB);
			}
		}
	}

	public void toStringByType(StringBuffer sb, boolean useInitialValue, int i) {
		switch (_cols[i].getType()) {

			case java.sql.Types.CHAR:
			case java.sql.Types.LONGVARCHAR:
				try {
					CscString o1 = (CscString) _data[i];
					sb.append(o1.toDBString(useInitialValue));
				} catch (AssertionException e) {
					_log.error(e.getMessage(), e);
				}
				break;
			case java.sql.Types.DATE:
				CscDate o2 = (CscDate) _data[i];

				sb.append(o2.toDBString(useInitialValue, _iTable.getName()));
				break;
			case java.sql.Types.DOUBLE:
				CscDouble o3 = (CscDouble) _data[i];

				sb.append(o3.toDBString(useInitialValue));
				break;
			case java.sql.Types.INTEGER:
				CscInteger o4 = (CscInteger) _data[i];

				sb.append(o4.toDBString(useInitialValue));
				break;
			case java.sql.Types.BIGINT:
				CscLong o5 = (CscLong) _data[i];

				sb.append(o5.toDBString(useInitialValue));
				break;
			case java.sql.Types.BINARY:
				CscBoolean o6 = (CscBoolean) _data[i];

				sb.append(o6.toWizString(useInitialValue));
				break;
			default:
				_log.debug("invalid column type: "
				        + CscTableModel.sqlTypeAsString(_cols[i].getType()));

				break;
		}
	}

}
