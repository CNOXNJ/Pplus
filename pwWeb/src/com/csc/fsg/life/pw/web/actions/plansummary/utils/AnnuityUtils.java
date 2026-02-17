/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary.utils;

import java.sql.Connection;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Hashtable;
import java.util.Vector;
import java.util.Date;
import java.util.Iterator;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.io.*;



import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.HighValueHandler;

/* Modifications: T0103, T0091, CCCV-E768 */

/**
 * Class AnnuityUtils
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AnnuityUtils extends CommonUtils {

	private Vector<Row> _TAD2FRows = null;

	private Vector<Row> _TA04FRows = null;

	private Vector<Row> _TA33FRows = null;

	private Vector<Row> _TAB1FRows = null;

	private Vector<Row> _TAB2FRows = null;

	private Vector<Row> _TA19FRows = null;

	private Vector<Row> _TAB3FRows = null;

	private Vector<Row> _TA22FRows = null;

	private Row _T0C5CRow = null;

	private Vector<Row> _T024XRows = null;

	private Vector<Row> _T0D4XRows = null;

	private Vector<Row> _T0C8XRows = null;

//	private Vector _TW07XRows = null;

	// payout summary support
	private Vector<Row> _TW05XRows = null;

	private Vector<Row> _TW15XRows = null;

	private Vector<Row> _TW54XRows = null;

	private Vector<Row> _TW04XRows = null;

	private Vector<Row> _T040XRows = null;

	private Vector<Row> _TA19FRowsForPlan = null;

	private Vector<Row> _TW64XRows = null;

	private Vector<Row> _T010XRows = null;

	private HashMap<String, Row> _T009XRows = new HashMap<String, Row>();

	private Vector<Row> _TW24XRows = null;

	private Vector<Row> _TW65XRows = null;

	private Vector<Row> _T0C5XRows = null;

	/**
	 * Method getTAD2FRows
	 * 
	 * @return
	 */

	public Vector<Row> getTAD2FRows() throws Exception{

		if (_TAD2FRows == null) {
		
				if (getTableSubset("AD2") != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("AD2");
					planCriteria.setTablePtrSubset(getTableSubset("AD2"));
					_TAD2FRows = SummaryUtils.getRows(planCriteria);
					//_TAD2FRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "AD2", getTableSubset("AD2"));
				}
		

		}
		return _TAD2FRows;
	}

	/**
	 * Method getTransferFromTA04FRows
	 * 
	 * @param lob
	 * @param ind
	 * @return
	 */

	public String getTransferFromTA04FRows(String lob, char ind) throws Exception{

		if (_TA04FRows == null) {
			_TA04FRows = getTA04FRows();
		}

		// F Free Transfers
		String transfer = null;
		Row ta04fRow = null;
		Hashtable outTrsYrValues_04F = getAllowablevalues("OUT_FND_TRNS_YR_IN",
		        "TA04F");
		if (_TA04FRows != null) {
			for (int i = 0; i < _TA04FRows.size(); i++) {
				ta04fRow = _TA04FRows.get(i);
				if (lob.equalsIgnoreCase((ta04fRow).getValueOf(FieldNames.TA04F_LINE_OF_BUSINESS))) {
					if (ind == 'F') {
						transfer = ta04fRow.getValueOf(FieldNames.TA04F_NUM_OUT_FREE_TR_YR);
						if (transfer.equalsIgnoreCase("999")) {
							transfer = "No Limit";
						}
					} else if (ind == 'N') {
						transfer = ta04fRow.getValueOf(FieldNames.TA04F_NUM_ALLOW_TRANS_YR);
						if (transfer.equalsIgnoreCase("999")) {
							transfer = "No Limit";
						} else {
							transfer = transfer
							        + " Per "
							        + getCodeTrans(outTrsYrValues_04F, ta04fRow
							                .getValueOf(FieldNames.TA04F_OUT_FND_TRNS_YR_IN));
						}
					}
					break;
				}
				ta04fRow = null;
			}
		}

		return transfer;
	}

	/**
	 * Method getPayementAmtFromTA04FRows
	 * 
	 * @param lob
	 * @param ind
	 * @return
	 */

	public String getPayementAmtFromTA04FRows(String lob, char ind) throws Exception{

		if (_TA04FRows == null) {
			_TA04FRows = getTA04FRows();
		}

		String paymentAmt = null;
		Row ta04fRow = null;
		Hashtable yearIndValues_04F = getAllowablevalues("YEAR_INDICATOR",
		        "TA04F");
		if (_TA04FRows != null) {
			for (int i = 0; i < _TA04FRows.size(); i++) {
				ta04fRow = _TA04FRows.get(i);
				if (lob.equalsIgnoreCase((ta04fRow).getValueOf(FieldNames.TA04F_LINE_OF_BUSINESS))) {
					if (ind == 'M') {
						paymentAmt = ta04fRow.getValueOf(FieldNames.TA04F_MINIMUM_PAYMENT);
						paymentAmt = SummaryUtils.mulAndCurr(paymentAmt, 1);
					} else if (ind == 'X') {
						paymentAmt = ta04fRow.getValueOf(FieldNames.TA04F_MAXIMUM_YEAR_PYMT);
						paymentAmt = SummaryUtils.mulAndCurr(paymentAmt, 1);
						paymentAmt = paymentAmt
						        + " Per "
						        + getCodeTrans(yearIndValues_04F, ta04fRow
						                .getValueOf(FieldNames.TA04F_YEAR_INDICATOR));
					}

					break;
				}
				ta04fRow = null;
			}
		}

		return paymentAmt;
	}

	/**
	 * Method getAgeDefCodeFromTA04FRows
	 * 
	 * @param lob
	 * @return
	 */

	public String getAgeDefCodeFromTA04FRows(String lob) throws Exception{

		if (_TA04FRows == null) {
			_TA04FRows = getTA04FRows();
		}

		String transAgeDefCode = null;
		String ageDefCode = null;
		Row ta04fRow = null;

		if (_TA04FRows != null) {
			for (int i = 0; i < _TA04FRows.size(); i++) {
				ta04fRow = _TA04FRows.get(i);

				if (lob.equalsIgnoreCase((ta04fRow).getValueOf(FieldNames.TA04F_LINE_OF_BUSINESS))) {
					ageDefCode = ta04fRow.getValueOf(FieldNames.TA04F_AGE_DEF_CDE);
					break;
				}
				ta04fRow = null;
			}
		}
		Hashtable ageDefCodeValues_04F = getAllowablevalues("AGE_DEF_CDE",
		        "TA04F");
		transAgeDefCode = getCodeTrans(ageDefCodeValues_04F, ageDefCode);

		return transAgeDefCode;
	}

	/**
	 * Method getAgeTimingCodeFromTA04FRows
	 * 
	 * @param lob
	 * @return
	 */

	public String getAgeTimingCodeFromTA04FRows(String lob) throws Exception{

		if (_TA04FRows == null) {
			_TA04FRows = getTA04FRows();
		}

		String transAgeTimingCode = null;
		String ageTimingCode = null;
		Row ta04fRow = null;

		if (_TA04FRows != null) {
			for (int i = 0; i < _TA04FRows.size(); i++) {
				ta04fRow = _TA04FRows.get(i);
				if (lob.equalsIgnoreCase((ta04fRow).getValueOf(FieldNames.TA04F_LINE_OF_BUSINESS))) {
					ageTimingCode = ta04fRow.getValueOf(FieldNames.TA04F_AGE_DEF_TIMING_CDE);

					break;
				}
				ta04fRow = null;
			}
		}
		Hashtable ageDefValues_04F = getAllowablevalues("AGE_DEF_TIMING_CDE",
		        "TA04F");
		transAgeTimingCode = getCodeTrans(ageDefValues_04F, ageTimingCode);
		return transAgeTimingCode;
	}

	/**
	 * Method getT0C5XRow
	 * 
	 * @return
	 */

	public Row getT0C5XRow() {

		if (_T0C5CRow == null) {
			try {
				String subset = getTableSubset("0C5");

				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("0C5");
					planCriteria.setTablePtrSubset(getTableSubset("0C5"));
					_T0C5CRow = SummaryUtils.getRow(planCriteria);
					//_T0C5CRow = (T0C5XRow) SummaryUtils.getRow(get_schema(),get_companyCode(),get_productCode(),"","0C5",getTableSubset("0C5"));
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		return _T0C5CRow;
	}

	/**
	 * Method getDistinctCombOfStatCompLOBEffDateMemoCode
	 * 
	 * @return
	 */

	public Vector getDistinctCombOfStatCompLOBEffDateMemoCode() {

		Vector distComb = new Vector();

		return distComb;
	}

	/**
	 * Method getTA22FRows
	 * 
	 * @return
	 */

	public Vector<Row> getTA22FRows() {

		if (_TA22FRows == null) {
			try {
				String subset = getTableSubset("A22");

				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("A22");
					planCriteria.setTablePtrSubset(subset);
					_TA22FRows = SummaryUtils.getRows(planCriteria);
					//_TA22FRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "A22", subset );
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		return _TA22FRows;

	}

	/**
	 * Method getTAB3FRows
	 * 
	 * @return
	 */

	public Vector<Row> getTAB3FRows() {

		if (_TAB3FRows == null) {
			String subset = null;

			try {
				subset = getTableSubset("AB3");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("AB3");
					planCriteria.setTablePtrSubset(subset);
					_TAB3FRows = SummaryUtils.getRows(planCriteria);
					//_TAB3FRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "AB3", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}
		return _TAB3FRows;

	}

	/**
	 * Method getTA19FRows
	 * 
	 * @return
	 */

	public Vector<Row> getTA19FRows() {

		if (_TA19FRows == null) {
			try {

				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("A19");
				_TA19FRows = SummaryUtils.getRows(planCriteria);
				//_TA19FRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "A19", "" );
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}
		return _TA19FRows;

	}

	/**
	 * Method getTA19FRows
	 * 
	 * @param var
	 * @return
	 */

	public Vector<Row> getTA19FRows(String var) {

		Vector<Row> ta19fRows = new Vector<Row>();
		String subset = null;

		try {
			subset = SummaryUtils.returnPlanRowForTablePTRID(getPlanRows(),
			        "A19", var).getTablePtrSubset();
			if (subset != null) {
				for (int i = 0; i < getTA19FRows().size(); i++) {
					Row ta19fRow = getTA19FRows().elementAt(i);

					// if (ta19fRow.getTableSubset().equals(subset) )
					if (ta19fRow.getTableSubset().trim().equals(subset.trim())) {
						ta19fRows.add(ta19fRow);
					}

				}

			}
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}

		return ta19fRows;
	}

	/**
	 * Method getTAB2FRows
	 * 
	 * @return
	 */

	public Vector<Row> getTAB2FRows() {

		if (_TAB2FRows == null) {
			try {

				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("AB2");
				_TAB2FRows = SummaryUtils.getRows(planCriteria);
				//_TAB2FRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "AB2", null);
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}

		}

		return _TAB2FRows;

	}

	/**
	 * Method getTAB1FRows
	 * 
	 * @return
	 */

	public Vector<Row> getTAB1FRows() {

		if (_TAB1FRows == null) {
			try {
				String subset = getTableSubset("AB1");

				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("AB1");
					planCriteria.setTablePtrSubset(subset);
					_TAB1FRows = SummaryUtils.getRows(planCriteria);
					//_TAB1FRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "AB1", subset);
				}

			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}

		}

		return _TAB1FRows;

	}

	/**
	 * Method getTA33FRow
	 * 
	 * @return
	 */

	public Vector<Row> getTA33FRow() {

		if (_TA33FRows == null) {

			try {

				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("A33");
				_TA33FRows = SummaryUtils.getRows(planCriteria);
				//_TA33FRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "A33", null);
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}

		}

		return _TA33FRows;

	}

	/**
	 * Method getTA04FRows
	 * 
	 * @return
	 */

	public Vector<Row> getTA04FRows() {

		if (_TA04FRows == null) {
			try {
				String subset = getTableSubset("A04");

				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("A04");
					planCriteria.setTablePtrSubset(subset);
					_TA04FRows = SummaryUtils.getRows(planCriteria);
					//_TA04FRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "A04", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}
		return _TA04FRows;
	}

	private Hashtable<String, String> _codeAndTrans;

	/**
	 * Method getDistinctLobCodesAndTransFromTA04F
	 * 
	 * @return
	 */

	public Hashtable getDistinctLobCodesAndTransFromTA04F() {

		if (_TA04FRows == null) {
			_TA04FRows = getTA04FRows();
		}

		boolean hasHighVal = false;

		if (_codeAndTrans == null) {
			try {
				_codeAndTrans = new Hashtable();
				if (_TA04FRows != null) {
					for (int i = 0; i < _TA04FRows.size(); i++) {
						String lobCode = _TA04FRows.get(i)
						        .getValueOf(FieldNames.TA04F_LINE_OF_BUSINESS);

						if (lobCode != null) {
							if (!HighValueHandler.isAllAsterisks(lobCode)) {
								if (_codeAndTrans.get(lobCode) == null) {
									_codeAndTrans.put(lobCode,
									        getSpecificLOBTrans(lobCode));
								}
							} else {
								hasHighVal = true;
							}
						}
					}
				}
				if ((_codeAndTrans.size() > 1) && hasHighVal) {
					_codeAndTrans.put(HighValueHandler.getAsterisks(3),
					        "All Others");
				}
				if ((_codeAndTrans.size() == 0) && hasHighVal) {
					_codeAndTrans.put(HighValueHandler.getAsterisks(3), "All");
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		return _codeAndTrans;
	}

	public Hashtable getLobCodesAndTransFromTW04X(Date asOfDate) {
		Vector<Row> rows = getTW04XRows(asOfDate);
		Hashtable retMap = new Hashtable();

		boolean hasHighVal = false;

		try {
			if (rows != null) {
				Iterator<Row> it = rows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					String lobCode = row.getValueOf(FieldNames.TW04X_LOB_CODE);
					if (lobCode != null) {
						if (HighValueHandler.isAllAsterisks(lobCode)) {
							hasHighVal = true;
						} else {
							if (!retMap.containsKey(lobCode)) {
								retMap.put(lobCode,
								        getSpecificLOBTrans(lobCode));
							}
						}
					}
				}

				if (hasHighVal) {
					if (retMap.size() > 0)
						retMap.put(HighValueHandler.getAsterisks(3),
						        "All Others");
					else
						retMap.put(HighValueHandler.getAsterisks(3), "All");
				}
			}
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}

		return retMap;
	}

	/**
	 * Method getTW05XRows
	 * 
	 * @param asOfDate
	 * @return
	 */

	public Vector<Row> getTW05XRows(Date asOfDate) {

		if (_TW05XRows == null) {
			try {
				String subset = getTableSubset("W05");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("W05");
					planCriteria.setTablePtrSubset(subset);
					_TW05XRows = SummaryUtils.getRows(planCriteria);
					//_TW05XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "W05", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_TW05XRows != null) {
			if (asOfDate == null) {
				retRows.addAll(_TW05XRows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = _TW05XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.TW05X_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		return retRows;
	}

	/**
	 * Method getTW15XRows
	 * 
	 * @param asOfDate
	 * @return
	 */

	public Vector<Row> getTW15XRows(Date asOfDate) {

		if (_TW15XRows == null) {
			try {
				String subset = getTableSubset("W15");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("W15");
					planCriteria.setTablePtrSubset(subset);
					_TW15XRows = SummaryUtils.getRows(planCriteria);
					//_TW15XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "W15", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_TW15XRows != null) {
			if (asOfDate == null) {
				retRows.addAll(_TW15XRows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = _TW15XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.TW15X_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		return retRows;
	}

	/**
	 * Method getTW54XRows
	 * 
	 * @param asOfDate
	 * @return
	 */

	public Vector<Row> getTW54XRows(Date asOfDate) {

		if (_TW54XRows == null) {
			try {
				String subset = getTableSubset("W54");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("W54");
					planCriteria.setTablePtrSubset(subset);
					_TW54XRows = SummaryUtils.getRows(planCriteria);
					//_TW54XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "W54", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_TW54XRows != null) {
			if (asOfDate == null) {
				retRows.addAll(_TW54XRows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = _TW54XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.TW54X_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		return retRows;
	}

	/**
	 * Method getTW04XRows
	 * 
	 * @param asOfDate
	 * @return
	 */

	public Vector<Row> getTW04XRows(Date asOfDate) {

		if (_TW04XRows == null) {
			try {
				String subset = getTableSubset("W04");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("W04");
					planCriteria.setTablePtrSubset(subset);
					_TW04XRows = SummaryUtils.getRows(planCriteria);
					//_TW04XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "W04", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_TW04XRows != null) {
			if (asOfDate == null) {
				retRows.addAll(_TW04XRows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = _TW04XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.TW04X_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		return retRows;
	}

	/**
	 * Method getT040XRows
	 * 
	 * @param asOfDate
	 * @return
	 */

	public Vector<Row> getT040XRows(Date asOfDate) {

		if (_T040XRows == null) {
			try {
				String subset = getTableSubset("040");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("040");
					planCriteria.setTablePtrSubset(subset);
					_T040XRows = SummaryUtils.getRows(planCriteria);
					//_T040XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "040", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_T040XRows != null) {
			if (asOfDate == null) {
				retRows.addAll(_T040XRows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = _T040XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.T040X_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		return retRows;
	}

	/**
	 * Method getTAB1FRows
	 * 
	 * @param asOfDate
	 * @return
	 */

	public Vector<Row> getTAB1FRows(Date asOfDate) {

		if (_TAB1FRows == null) {
			try {
				String subset = getTableSubset("AB1");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("AB1");
					planCriteria.setTablePtrSubset(subset);
					_TAB1FRows = SummaryUtils.getRows(planCriteria);
					//_TAB1FRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "AB1", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_TAB1FRows != null) {
			if (asOfDate == null) {
				retRows.addAll(_TAB1FRows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = _TAB1FRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.TAB1F_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		return retRows;
	}

	public Vector<Row> getTA22FRows(Date asOfDate) {

		// call existing annuity method to get rows
		getTA22FRows();

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_TA22FRows != null) {
			if (asOfDate == null) {
				retRows.addAll(_TA22FRows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = _TA22FRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.TA22F_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		Collections.sort(retRows, new RowTA22FComparator());

		return retRows;
	}

	// used to sort TA22F rows
	class RowTA22FComparator implements java.util.Comparator  {
		public int compare(Object o1, Object o2) {
		    int icomp = -1;
			try {
                Row r1 = (Row) o1;
                Row r2 = (Row) o2;

                icomp = r1.getValueOf(FieldNames.TA22F_EFFECTIVE_DATE).compareTo(
                        r2.getValueOf(FieldNames.TA22F_EFFECTIVE_DATE));
                if (icomp != 0)
                    return icomp;

                icomp = r1.getValueOf(FieldNames.TA22F_TRANSACTION_CODE).compareTo(
                        r2.getValueOf(FieldNames.TA22F_TRANSACTION_CODE));
                if (icomp != 0)
                    return icomp;

                icomp = r1.getValueOf(FieldNames.TA22F_PAYMENT_MODE).compareTo(
                        r2.getValueOf(FieldNames.TA22F_PAYMENT_MODE));
                if (icomp != 0)
                    return icomp;

                icomp = r1.getValueOf(FieldNames.TA22F_PAYMENT_METHOD).compareTo(
                        r2.getValueOf(FieldNames.TA22F_PAYMENT_METHOD));
                if (icomp != 0)
                    return icomp;

                Double d1 = new Double(r1.getValueOf(FieldNames.TA22F_CUM_PREM_TO_DT));
                Double d2 = new Double(r2.getValueOf(FieldNames.TA22F_CUM_PREM_TO_DT));
                icomp = d1.compareTo(d2);
                if (icomp != 0)
                    return icomp;

                d1 = new Double(r1.getValueOf(FieldNames.TA22F_MAX_TRX_FEE_TO_DT));
                d2 = new Double(r2.getValueOf(FieldNames.TA22F_MAX_TRX_FEE_TO_DT));
                icomp = d1.compareTo(d2);
                if (icomp != 0)
                    return icomp;

                icomp = r1.getValueOf(FieldNames.TA22F_MEMO_CODE).compareTo(
                        r2.getValueOf(FieldNames.TA22F_MEMO_CODE));
                if (icomp != 0)
                    return icomp;

                d1 = new Double(r1.getValueOf(FieldNames.TA22F_TRX_FEE_AMT));
                d2 = new Double(r2.getValueOf(FieldNames.TA22F_TRX_FEE_AMT));
                icomp = d1.compareTo(d2);
                if (icomp != 0)
                    return icomp;

                d1 = new Double(r1.getValueOf(FieldNames.TA22F_TRX_FEE_PCT));
                d2 = new Double(r2.getValueOf(FieldNames.TA22F_TRX_FEE_PCT));
                icomp = d1.compareTo(d2);
            } catch (Exception e) {
               throw WrapperException.wrap(e);
            }
			return icomp;
		}
	}

	public Vector<Row> getTA19FRows(Date asOfDate) {

		// existing getTA19FRows() gets whole table. We want just for plan
		if (_TA19FRowsForPlan == null) {
			try {
				String subset = getTableSubset("A19");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("A19");
					planCriteria.setTablePtrSubset(subset);
					_TA19FRowsForPlan = SummaryUtils.getRows(planCriteria);
					//_TA19FRowsForPlan = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "A19", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_TA19FRowsForPlan != null) {
			if (asOfDate == null) {
				retRows.addAll(_TA19FRowsForPlan);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = _TA19FRowsForPlan.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.TA19F_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		return retRows;
	}

	private Vector<Row> _allT009XRows = null;

	private HashSet _nonExistantFunds = new HashSet();

	public Row getT009XRow(String fundNum) throws Exception{
		// DB Efficiency: suck in all T009X rows for company
		if (_allT009XRows == null) {
			// refactor plan key.
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
			planCriteria.setTablePtrId("009");
			_allT009XRows = SummaryUtils.getRows(planCriteria);
			/*
			StringBuffer sb = new StringBuffer();
			sb.append(" where COMPANY_CODE = '").append(get_companyCode())
			        .append("'");
			_allT009XRows = SummaryUtils.getRows(getEnvironment(), "009", sb
			        .toString());
			*/

			if (_allT009XRows != null) {
				Iterator<Row> it = _allT009XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					_T009XRows.put(row.getValueOf(FieldNames.T009X_FUND_NUMBER), row);
				}
			}
		}

		Row retRow = null;

		// maintain and use cache of T009X rows
		if (_T009XRows.containsKey(fundNum)) {
			retRow = _T009XRows.get(fundNum);
		} else if (!_nonExistantFunds.contains(fundNum)) {
			StringBuffer sb = new StringBuffer();
			sb.append(" where COMPANY_CODE = '").append(getData().getCompanyCode())
			        .append("'");
			sb.append(" and FUND_NUMBER = ").append(fundNum);

			Vector<Row> rows = SummaryUtils.getRows(getEnvironment(), "009", sb
			        .toString());
			if (rows != null && rows.size() > 0) {
				retRow = rows.get(0);
				_T009XRows.put(fundNum, retRow);
			} else {
				// don't keep looking for non-existant funds (e.g. 99999999)
				_nonExistantFunds.add(fundNum);
			}
		}

		return retRow;
	}

	public Row getTA33FRow(Row rowAB1) throws Exception{
		Row retRow = null;

		// get TA33F row from TAB1F ptr
		// refactor plan key.
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
		planCriteria.setTablePtrId("A33");
		planCriteria.setTablePtrSubset(rowAB1.getValueOf(FieldNames.TAB1F_SUR_LIMITS_TBL));
		Vector<Row> rows = SummaryUtils.getRows(planCriteria);
		/*
		StringBuffer sb = new StringBuffer();
		sb.append(" where COMPANY_CODE = '").append(get_companyCode()).append(
		        "'");
		sb.append(" and TABLE_SUBSET = '").append(rowAB1.getValueOf(FieldNames.TAB1F_SUR_LIMITS_TBL))
		        .append("'");

		Vector rows = SummaryUtils.getRows(getEnvironment(), "A33", sb.toString());
		*/
		if (rows != null && rows.size() > 0) {
			retRow = rows.get(0);
		}

		return retRow;
	}

	public Vector<Row> getTAB2FRows(Row rowAB1) throws Exception{
		// get TAB2F subset from TAB1F ptr
		String subset = rowAB1.getValueOf(FieldNames.TAB1F_SUR_PNLTY_CALC_TBL);
		// refactor plan key.
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
		planCriteria.setTablePtrId("AB2");
		planCriteria.setTablePtrSubset(subset);
		Vector<Row> rows = SummaryUtils.getRows(planCriteria);
		//Vector rows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "AB2", subset);
		return rows;
	}

	public Vector<Row> getTW64XRows(Date asOfDate) {

		if (_TW64XRows == null) {
			try {
				String subset = getTableSubset("W64");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("W64");
					planCriteria.setTablePtrSubset(subset);
					_TW64XRows = SummaryUtils.getRows(planCriteria);
					//_TW64XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "W64", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_TW64XRows != null) {
			if (asOfDate == null) {
				retRows.addAll(_TW64XRows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = _TW64XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.TW64X_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		Collections.sort(retRows, new RowTW64XComparator());

		return retRows;
	}

	// used to sort TW64X entries on model code
	class RowTW64XComparator implements java.util.Comparator {
		public int compare(Object o1, Object o2) {
		    int result = -1;
			try {
                Row r1 = (Row) o1;
                Row r2 = (Row) o2;
                result = r1.getValueOf(FieldNames.TW64X_MODEL_CODE).compareTo(
                        r2.getValueOf(FieldNames.TW64X_MODEL_CODE));
            } catch (Exception e) {
                	throw WrapperException.wrap(e);
            }
            return result;
		}
	}

	public Vector<Row> getTW66XRows(Row rowW64) throws Exception {
		// get TW66X rows based on TW64X ptr
		// refactor plan key.
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
		planCriteria.setTablePtrId("W66");
		planCriteria.setTablePtrSubset(rowW64.getValueOf(FieldNames.TW64X_ALLOC_MODEL_TBL));
		return SummaryUtils.getRows(planCriteria);
		/*
		StringBuffer sb = new StringBuffer();
		sb.append(" where COMPANY_CODE = '").append(get_companyCode()).append(
		        "'");
		sb.append(" and TABLE_SUBSET = '").append(rowW64.getValueOf(FieldNames.TW64X_ALLOC_MODEL_TBL))
		        .append("'");

		return SummaryUtils.getRows(getEnvironment(), "W66", sb.toString());
		*/
	}

	public Vector<Row> getT010XRows(Date asOfDate) {

		if (_T010XRows == null) {
			try {
				String subset = getTableSubset("010");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("010");
					_T010XRows = SummaryUtils.getRows(planCriteria);
					//_T010XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "010", subset );
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_T010XRows != null) {
			if (asOfDate == null) {
				retRows.addAll(_T010XRows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Date termDate = null;
				Iterator<Row> it = _T010XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.T010X_EFFECTIVE_DATE));
						termDate = dbFmt.parse(row.getValueOf(FieldNames.T010X_TERMINATION_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					// check both eff date and term date
					if (effDate.compareTo(asOfDate) <= 0
					        && termDate.compareTo(asOfDate) > 0)
						retRows.add(row);
				}
			}
		}

		Collections.sort(retRows, new RowT010XComparator());

		return retRows;
	}

	// used to sort T010X rows
	class RowT010XComparator implements java.util.Comparator {
		public int compare(Object o1, Object o2) {
		    
		    int icomp = -1;
		    
			try {
                Row r1 = (Row) o1;
                Row r2 = (Row) o2;

               icomp = r1.getValueOf(FieldNames.T010X_STATUTORY_CODE).compareTo(
                        r2.getValueOf(FieldNames.T010X_STATUTORY_CODE));
                if (icomp != 0)
                    return icomp;

                icomp = r1.getValueOf(FieldNames.T010X_STATE_CODE).compareTo(
                        r2.getValueOf(FieldNames.T010X_STATE_CODE));
                if (icomp != 0)
                    return icomp;

                icomp = r1.getValueOf(FieldNames.T010X_LINE_OF_BUSINESS).compareTo(
                        r2.getValueOf(FieldNames.T010X_LINE_OF_BUSINESS));
                if (icomp != 0)
                    return icomp;

                icomp = r1.getValueOf(FieldNames.T010X_EFFECTIVE_DATE).compareTo(
                        r2.getValueOf(FieldNames.T010X_EFFECTIVE_DATE));
                if (icomp != 0)
                    return icomp;

                icomp = r1.getValueOf(FieldNames.T010X_MEMO_CODE).compareTo(
                        r2.getValueOf(FieldNames.T010X_MEMO_CODE));
                if (icomp != 0)
                    return icomp;

                icomp =  Integer.parseInt(r1.getValueOf(FieldNames.T010X_FUND_NUMBER))
                        - Integer.parseInt(r2.getValueOf(FieldNames.T010X_FUND_NUMBER));
            } catch (Exception e) {
                throw WrapperException.wrap(e);
            }
            return icomp;
		}
	}

	public Vector<Row> getFixedFunds(Date asOfDate) throws Exception{
		Vector<Row> retRows = new Vector<Row>();

		Vector<Row> allFunds = getT010XRows(asOfDate);
		if (allFunds != null) {
			Iterator<Row> it = allFunds.iterator();
			while (it.hasNext()) {
				Row row = it.next();
				Row row09 = getT009XRow(row.getValueOf(FieldNames.T010X_FUND_NUMBER));
				if (row09.getValueOf(FieldNames.T009X_FUND_TYPE).equals("F"))
					retRows.add(row);
			}
		}

		return retRows;
	}

	public Vector<Row> getT024XRows(Date asOfDate) {

		if (_T024XRows == null) {
			try {
				String subset = getTableSubset("024");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("024");
					planCriteria.setTablePtrSubset(subset);
					_T024XRows = SummaryUtils.getRows(planCriteria);
					//_T024XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "024", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_T024XRows != null) {
			if (asOfDate == null) {
				retRows.addAll(_T024XRows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = _T024XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.T024X_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		Collections.sort(retRows, new RowT024XComparator());

		return retRows;
	}

	// used to sort T024X rows
	class RowT024XComparator implements java.util.Comparator {
		public int compare(Object o1, Object o2) {
		    
		    int icomp = -1;
		    
		    try {
                Row r1 = (Row) o1;
                Row r2 = (Row) o2;

                icomp = Integer.parseInt(r1.getValueOf(FieldNames.T024X_FUND_NUMBER))
                        - Integer.parseInt(r2.getValueOf(FieldNames.T024X_FUND_NUMBER));
                if (icomp != 0)
                    return icomp;

                icomp = r1.getValueOf(FieldNames.T024X_EFFECTIVE_DATE).compareTo(
                        r2.getValueOf(FieldNames.T024X_EFFECTIVE_DATE));
                if (icomp != 0)
                    return icomp;

                icomp = r1.getValueOf(FieldNames.T024X_MEMO_CODE).compareTo(
                        r2.getValueOf(FieldNames.T024X_MEMO_CODE));
            } catch (Exception e) {
                throw WrapperException.wrap(e);
            }

			return icomp;
		}
	}

	public Vector<Row> getT025XRows(Row row024, Date asOfDate, String type) throws Exception {
		// get T025X rows from T024X ptr
		String subset = "";
		if (type.equalsIgnoreCase("declared"))
			subset = row024.getValueOf(FieldNames.T024X_DCLR_INT_RT_TBL);
		// refactor plan key.
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
		planCriteria.setTablePtrId("025");
		planCriteria.setTablePtrSubset(subset);
		Vector<Row> rows = SummaryUtils.getRows(planCriteria);
		/*

		StringBuffer sb = new StringBuffer();
		sb.append(" where COMPANY_CODE = '").append(get_companyCode()).append(
		        "'");
		sb.append(" and PRODUCT_PREFIX = '").append(
		        get_productCode().substring(0, 1)).append("'");
		sb.append(" and TABLE_SUBSET = '").append(subset).append("'");

		Vector rows = SummaryUtils.getRows(getEnvironment(), "025", sb.toString());
		*/

		// filter rows based on as of date. Only return those with closest date
		Vector<Row> retRows = new Vector<Row>();
		if (rows != null) {
			if (asOfDate == null) {
				retRows.addAll(rows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Date curDate = null;
				Iterator<Row> it = rows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.T025X_INT_RT_EFF_DT));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0) {
						if (curDate == null) {
							curDate = effDate;
							retRows.add(row);
						} else if (effDate.equals(curDate)) {
							retRows.add(row);
						} else if (effDate.after(curDate)) {
							curDate = effDate;
							retRows.clear();
							retRows.add(row);
						}
					}
				}
			}
		}

		Collections.sort(retRows, new RowT025XComparator());

		return retRows;
	}

	public Vector<Row> getT026XRows(Row row024, Date asOfDate) throws Exception {
		// get T025X rows from T024X ptr
		String subset = row024.getValueOf(FieldNames.T024X_GUAR_INT_RT_TBL);
		// refactor plan key.
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
		planCriteria.setTablePtrId("026");
		planCriteria.setTablePtrSubset(subset);
		Vector<Row> rows = SummaryUtils.getRows(planCriteria);
		/*

		StringBuffer sb = new StringBuffer();
		sb.append(" where COMPANY_CODE = '").append(get_companyCode()).append(
		        "'");
		sb.append(" and PRODUCT_PREFIX = '").append(
		        get_productCode().substring(0, 1)).append("'");
		sb.append(" and TABLE_SUBSET = '").append(subset).append("'");

		Vector rows = SummaryUtils.getRows(getEnvironment(), "026", sb.toString());
		*/

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (rows != null) {
			if (asOfDate == null) {
				retRows.addAll(rows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = rows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.T026X_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		// Collections.sort(retRows, new RowT026XComparator());

		return retRows;
	}

	public Vector<Row> getT024XRowsForFund(String subset, Date asOfDate,
	        String fundNum) {
		Vector<Row> rows = null;

		try {
			if (subset != null) {
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("024");
				planCriteria.setTablePtrSubset(subset);
				rows = SummaryUtils.getRows(planCriteria);
				//rows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "024", subset);				
			}
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}

		// filter rows based on as of date and fund num
		Vector<Row> retRows = new Vector<Row>();
		if (rows != null) {
			if (asOfDate == null) {
				retRows.addAll(rows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = rows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.T024X_EFFECTIVE_DATE));
					
					if (effDate.compareTo(asOfDate) <= 0
					        && row.getValueOf(FieldNames.T024X_FUND_NUMBER).equals(fundNum))
						retRows.add(row);
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
						
				}
			}
		}

		return retRows;
	}

	public Vector<Row> getTW24XRows(Date asOfDate) {

		if (_TW24XRows == null) {
			try {
				String subset = getTableSubset("W24");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("W24");
					planCriteria.setTablePtrSubset(subset);
					_TW24XRows = SummaryUtils.getRows(planCriteria);
					//_TW24XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "W24", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_TW24XRows != null) {
			if (asOfDate == null) {
				retRows.addAll(_TW24XRows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = _TW24XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.TW24X_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		Collections.sort(retRows, new RowTW24XComparator());

		return retRows;
	}

	// used to sort TW24X rows
	class RowTW24XComparator implements java.util.Comparator {
		public int compare(Object o1, Object o2) {
		    int icomp = -1;
		    
			try {
                Row r1 = (Row) o1;
                Row r2 = (Row) o2;

                icomp = Integer.parseInt(r1.getValueOf(FieldNames.TW24X_FUND_NUMBER))
                        - Integer.parseInt(r2.getValueOf(FieldNames.TW24X_FUND_NUMBER));
                if (icomp != 0)
                    return icomp;

                icomp = r1.getValueOf(FieldNames.TW24X_EFFECTIVE_DATE).compareTo(
                        r2.getValueOf(FieldNames.TW24X_EFFECTIVE_DATE));
                if (icomp != 0)
                    return icomp;

                icomp = r1.getValueOf(FieldNames.TW24X_MEMO_CODE).compareTo(
                        r2.getValueOf(FieldNames.TW24X_MEMO_CODE));
            } catch (Exception e) {
                throw WrapperException.wrap(e);
            }

			return icomp;
		}
	}

	public Vector<Row> getT025XRowsForW24(Row rowW24, Date asOfDate, String type) throws Exception{
		// get T025X rows from TW24X ptr
		String subset = "";
		if (type.equalsIgnoreCase("guaranteed"))
			subset = rowW24.getValueOf(FieldNames.TW24X_GUAR_PAYT_INT_TBL);
		else if (type.equalsIgnoreCase("excess"))
			subset = rowW24.getValueOf(FieldNames.TW24X_EXCESS_INT_TBL);
		else if (type.equalsIgnoreCase("settlement"))
			subset = rowW24.getValueOf(FieldNames.TW24X_SETTLEMENT_INT_TBL);
		else if (type.equalsIgnoreCase("commuted"))
			subset = rowW24.getValueOf(FieldNames.TW24X_COMMUTED_VAL_TBL);

		// refactor plan key.
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
		planCriteria.setTablePtrId("025");
		planCriteria.setTablePtrSubset(subset);
		Vector<Row> rows = SummaryUtils.getRows(planCriteria);
		/*
		StringBuffer sb = new StringBuffer();
		sb.append(" where COMPANY_CODE = '").append(get_companyCode()).append(
		        "'");
		sb.append(" and PRODUCT_PREFIX = '").append(
		        get_productCode().substring(0, 1)).append("'");
		sb.append(" and TABLE_SUBSET = '").append(subset).append("'");

		Vector rows = SummaryUtils.getRows(getEnvironment(), "025", sb.toString());
		*/

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (rows != null) {
			if (asOfDate == null) {
				retRows.addAll(rows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = rows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.T025X_INT_RT_EFF_DT));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		Collections.sort(retRows, new RowT025XComparator());

		return retRows;
	}

	// used to sort T025X rows
	class RowT025XComparator implements java.util.Comparator {
		public int compare(Object o1, Object o2) {
		    
		    int icomp = -1;
		    
			try {
                Row r1 = (Row) o1;
                Row r2 = (Row) o2;

                icomp = r1.getValueOf(FieldNames.T025X_ISSUE_STATE).compareTo(
                        r2.getValueOf(FieldNames.T025X_ISSUE_STATE));
                if (icomp != 0)
                    return icomp;

                icomp = r1.getValueOf(FieldNames.T025X_RCPT_PERD_STRT_DT).compareTo(
                        r2.getValueOf(FieldNames.T025X_RCPT_PERD_STRT_DT));
                if (icomp != 0)
                    return icomp;

                icomp = r1.getValueOf(FieldNames.T025X_INT_RT_EFF_DT).compareTo(
                        r2.getValueOf(FieldNames.T025X_INT_RT_EFF_DT));
                if (icomp != 0)
                    return icomp;

                icomp = r1.getValueOf(FieldNames.T025X_SETTL_DATE_IND).compareTo(
                        r2.getValueOf(FieldNames.T025X_SETTL_DATE_IND));

                if (icomp == 0) {
                    Double d1 = new Double(r1.getValueOf(FieldNames.T025X_INTEREST_RATE));
                    Double d2 = new Double(r2.getValueOf(FieldNames.T025X_INTEREST_RATE));
                    icomp = d1.compareTo(d2);
                }
            } catch (Exception e) {
                // TODO: handle exception
            }
			
			return icomp;
		}
	}

	public Vector<Row> getTW65XRows(Date asOfDate) {

		if (_TW65XRows == null) {
			try {
				String subset = getTableSubset("W65");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("W65");
					planCriteria.setTablePtrSubset(subset);
					_TW65XRows = SummaryUtils.getRows(planCriteria);
					//_TW65XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "W65", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_TW65XRows != null) {
			if (asOfDate == null) {
				retRows.addAll(_TW65XRows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = _TW65XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.TW65X_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		return retRows;
	}

	public Vector<Row> getT0C5XRows(Date asOfDate) {
		if (_T0C5XRows == null) {
			try {
				String subset = getTableSubset("0C5");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("0C5");
					planCriteria.setTablePtrSubset(subset);
					_T0C5XRows = SummaryUtils.getRows(planCriteria);
					//_T0C5XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "0C5", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_T0C5XRows != null) {
			if (asOfDate == null) {
				retRows.addAll(_T0C5XRows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = _T0C5XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.T0C5X_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		return retRows;
	}

	public Vector<Row> getT0D4XRows(Date asOfDate) {
		if (_T0D4XRows == null) {
			try {
				String subset = getTableSubset("0D4");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("0D4");
					planCriteria.setTablePtrSubset(subset);
					_T0D4XRows = SummaryUtils.getRows(planCriteria);
					//_T0D4XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "0D4", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_T0D4XRows != null) {
			if (asOfDate == null) {
				retRows.addAll(_T0D4XRows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = _T0D4XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.T0D4X_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		return retRows;
	}

	public Vector<Row> getT0C8XRows(Date asOfDate) {
		if (_T0C8XRows == null) {
			try {
				String subset = getTableSubset("0C8");
				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("0C8");
					planCriteria.setTablePtrSubset(subset);
					_T0C8XRows = SummaryUtils.getRows(planCriteria);
					//_T0C8XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "0C8", subset);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		// filter rows based on as of date
		Vector<Row> retRows = new Vector<Row>();
		if (_T0C8XRows != null) {
			if (asOfDate == null) {
				retRows.addAll(_T0C8XRows);
			} else {
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				Date effDate = null;
				Iterator<Row> it = _T0C8XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					try {
						effDate = dbFmt.parse(row.getValueOf(FieldNames.T0C8X_EFFECTIVE_DATE));
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
					if (effDate.compareTo(asOfDate) <= 0)
						retRows.add(row);
				}
			}
		}

		return retRows;
	}

//	public Vector getTW07XRows(Date asOfDate) {
//		if (_TW07XRows == null) {
//			try {
//				String subset = getTableSubset("W07");
//				if (subset != null) {
//					// refactor plan key.
//					planCriteria.setTablePtrId("W07");
//					planCriteria.setTablePtrSubset(subset);
//					_TW07XRows = SummaryUtils.getRows(planCriteria);
//					//_TW07XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "W07", subset);
//				}
//			} catch (Exception e) {
//				throw WrapperException.wrap(e);
//			}
//		}
//
//		// filter rows based on as of date
//		Vector retRows = new Vector();
//		if (_TW07XRows != null) {
//			if (asOfDate == null) {
//				retRows.addAll(_TW07XRows);
//			} else {
//				SimpleDateFormat dbFmt = new SimpleDateFormat(
//				        Constants.DB_DATE_FORMAT);
//				Date effDate = null;
//				Iterator it = _TW07XRows.iterator();
//				while (it.hasNext()) {
//					Row row = (Row) it.next();
//					try {
//						effDate = dbFmt.parse(row.getValueOf(FieldNames.TW07X_EFFECTIVE_DATE));
//					} catch (Exception e) {
//						throw WrapperException.wrap(e);
//					}
//					if (effDate.compareTo(asOfDate) <= 0)
//						retRows.add(row);
//				}
//			}
//		}
//
//		return retRows;
//	}

	public Vector<HashMap> getW64andW66(Date asOfDate) throws Exception {
	
		Connection con = null;
		Statement stmt = null;
		java.sql.ResultSet rs = null;

		String subset = getTableSubset("W64");
		SimpleDateFormat dbFmt = new SimpleDateFormat(Constants.DB_DATE_FORMAT);
		String sAsOfDate = dbFmt.format(asOfDate);

		StringBuffer sb = new StringBuffer();
		String t64 = environment.getSchema() + ".TW64X";
		String t66 = environment.getSchema() + ".TW66X";
		sb.append("Select TRANSACTION_CODE, ").append(t64).append(
		        ".EFFECTIVE_DATE, MODEL_CODE,");
		sb
		        .append(" MODEL_NAME, ALLOC_MODEL_TBL, FUND_NUMBER, ALLOC_TYPE, ALLOC_PCT");
		sb.append(" from ").append(t64).append(", ").append(t66);
		sb.append(" WHERE ALLOC_MODEL_TBL = ").append(t66).append(
		        ".TABLE_SUBSET");
		sb.append(" AND ").append(t64).append(".TABLE_SUBSET = '").append(
		        subset).append("'");
		sb.append(" AND ").append(t64).append(".COMPANY_CODE = '").append(
		        getData().getCompanyCode()).append("'");
		sb.append(" AND ").append(t66).append(".COMPANY_CODE = '").append(
		        getData().getCompanyCode()).append("'");
		sb.append(" AND ").append(t64).append(".EFFECTIVE_DATE <= '").append(
		        sAsOfDate).append("'");
		sb.append(" ORDER BY MODEL_CODE, TRANSACTION_CODE, FUND_NUMBER");

		// send joined rows back as Vector of HashMaps
		Vector<HashMap> ret = new Vector<HashMap>();
		try {
			con = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
			stmt = con.createStatement();
			rs = stmt.executeQuery(sb.toString());
			while (rs.next()) {
				HashMap map = new HashMap();
				map.put("TRANSACTION_CODE", rs.getString("TRANSACTION_CODE")
				        .trim());
				map
				        .put("EFFECTIVE_DATE", rs.getString("EFFECTIVE_DATE")
				                .trim());
				map.put("MODEL_CODE", rs.getString("MODEL_CODE").trim());
				map.put("MODEL_NAME", rs.getString("MODEL_NAME").trim());
				map.put("FUND_NUMBER", rs.getString("FUND_NUMBER").trim());
				map.put("ALLOC_TYPE", rs.getString("ALLOC_TYPE").trim());
				map.put("ALLOC_PCT", rs.getString("ALLOC_PCT").trim());
				ret.add(map);
			}
		} catch (Exception e) {
			//e.printStackTrace();
			throw WrapperException.wrap(e);
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(con);
		}

		return ret;
	}

	public Vector<HashMap> getW24and025(Date asOfDate, String type) throws Exception {
		// get all W24 and 025 info in one query
		
		Connection con = null;
		Statement stmt = null;
		java.sql.ResultSet rs = null;

		String subsetCol = "";
		if (type.equals("guaranteed"))
			subsetCol = "GUAR_PAYT_INT_TBL";
		else if (type.equals("excess"))
			subsetCol = "EXCESS_INT_TBL";
		else if (type.equals("settlement"))
			subsetCol = "SETTLEMENT_INT_TBL";
		else if (type.equals("commuted"))
			subsetCol = "COMMUTED_VAL_TBL";

		String subset = getTableSubset("W24");
		SimpleDateFormat dbFmt = new SimpleDateFormat(Constants.DB_DATE_FORMAT);
		String sAsOfDate = dbFmt.format(asOfDate);

		StringBuffer sb = new StringBuffer();
		String t24 = environment.getSchema() + ".TW24X";
		String t25 = environment.getSchema() + ".T025X";

		sb.append("Select FUND_NUMBER, EFFECTIVE_DATE, MEMO_CODE");
		sb.append(", ISSUE_STATE, RCPT_PERD_STRT_DT, INT_RT_EFF_DT");
		sb.append(", SETTL_DATE_IND, INTEREST_RATE");
		sb.append(" from ").append(t24).append(", ").append(t25);
		sb.append(" WHERE ").append(subsetCol).append(" = ").append(t25)
		        .append(".TABLE_SUBSET");
		sb.append(" AND ").append(t24).append(".TABLE_SUBSET = '").append(
		        subset).append("'");
		sb.append(" AND ").append(t24).append(".COMPANY_CODE = '").append(
		        getData().getCompanyCode()).append("'");
		sb.append(" AND ").append(t25).append(".COMPANY_CODE = '").append(
		        getData().getCompanyCode()).append("'");
		sb.append(" AND ").append(t25).append(".PRODUCT_PREFIX = '").append(
		        getData().getProductPrefix()).append("'");
		sb.append(" AND EFFECTIVE_DATE <= '").append(sAsOfDate).append("'");
		sb.append(" AND INT_RT_EFF_DT <= '").append(sAsOfDate).append("'");
		sb
		        .append(" ORDER BY FUND_NUMBER, EFFECTIVE_DATE, MEMO_CODE, ISSUE_STATE");
		sb.append(", INT_RT_EFF_DT DESC, RCPT_PERD_STRT_DT DESC");

		// send joined rows back as Vector of HashMaps
		Vector<HashMap> ret = new Vector<HashMap>();
		try {
			con = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
			stmt = con.createStatement();
			rs = stmt.executeQuery(sb.toString());
			while (rs.next()) {
				HashMap map = new HashMap();
				map.put("FUND_NUMBER", rs.getString("FUND_NUMBER").trim());
				map
				        .put("EFFECTIVE_DATE", rs.getString("EFFECTIVE_DATE")
				                .trim());

				String trans = rs.getString("MEMO_CODE").trim();
				trans = HighValueHandler.convertHVToAsterisk(trans,
				        getEnvironment().getId());
				map.put("MEMO_CODE", trans);

				trans = rs.getString("ISSUE_STATE").trim();
				trans = HighValueHandler.convertHVToAsterisk(trans,
						getEnvironment().getId());
				map.put("ISSUE_STATE", trans);

				map.put("RCPT_PERD_STRT_DT", rs.getString("RCPT_PERD_STRT_DT")
				        .trim());
				map.put("INT_RT_EFF_DT", rs.getString("INT_RT_EFF_DT").trim());

				trans = rs.getString("SETTL_DATE_IND").trim();
				trans = HighValueHandler.convertHVToAsterisk(trans,
						getEnvironment().getId());
				map.put("SETTL_DATE_IND", trans);

				map.put("INTEREST_RATE", rs.getString("INTEREST_RATE").trim());
				ret.add(map);
			}
		} catch (Exception e) {
			//e.printStackTrace();
			throw WrapperException.wrap(e);
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(con);
		}

		return ret;
	}

	public Vector<HashMap> get024and025(String subset, Date asOfDate, String type)
	        throws Exception {
		// get all 024 and 025 info in one query
	
		Connection con = null;
		Statement stmt = null;
		java.sql.ResultSet rs = null;

		String subsetCol = "";
		if (type.equals("declared"))
			subsetCol = "DCLR_INT_RT_TBL";
		else if (type.equals("guaranteed"))
			subsetCol = "GUAR_INT_RT_TBL";
		else if (type.equals("excess"))
			subsetCol = "EXCS_INT_EXCL_TBL";
		else if (type.equals("settlement"))
			subsetCol = "SETTL_INT_RATE_TBL";

		if (subset == null)
			subset = getTableSubset("024");

		SimpleDateFormat dbFmt = new SimpleDateFormat(Constants.DB_DATE_FORMAT);
		String sAsOfDate = dbFmt.format(asOfDate);

		StringBuffer sb = new StringBuffer();
		String t24 = getEnvironment().getSchema() + ".T024X";
		String t25 = getEnvironment().getSchema() + ".T025X";

		sb.append("Select FUND_NUMBER, EFFECTIVE_DATE, MEMO_CODE");
		sb.append(", GUARANTEE_TYPE, GUARANTEE_DURATION");
		sb.append(", ISSUE_STATE, RCPT_PERD_STRT_DT, INT_RT_EFF_DT");
		sb.append(", SETTL_DATE_IND, INTEREST_RATE");
		sb.append(" from ").append(t24).append(", ").append(t25);
		sb.append(" WHERE ").append(subsetCol).append(" = ").append(t25)
		        .append(".TABLE_SUBSET");
		sb.append(" AND ").append(t24).append(".TABLE_SUBSET = '").append(
		        subset).append("'");
		sb.append(" AND ").append(t24).append(".COMPANY_CODE = '").append(
		        getData().getCompanyCode()).append("'");
		sb.append(" AND ").append(t25).append(".COMPANY_CODE = '").append(
		        getData().getCompanyCode()).append("'");
		sb.append(" AND ").append(t24).append(".PRODUCT_PREFIX = '").append(
		        getData().getProductPrefix()).append("'");
		sb.append(" AND ").append(t25).append(".PRODUCT_PREFIX = '").append(
		        getData().getProductPrefix()).append("'");
		sb.append(" AND EFFECTIVE_DATE <= '").append(sAsOfDate).append("'");
		sb.append(" AND INT_RT_EFF_DT <= '").append(sAsOfDate).append("'");
		sb
		        .append(" ORDER BY FUND_NUMBER, EFFECTIVE_DATE, MEMO_CODE, ISSUE_STATE");
		sb.append(", INT_RT_EFF_DT DESC, RCPT_PERD_STRT_DT DESC");

		// send joined rows back as Vector of HashMaps
		Vector<HashMap> ret = new Vector<HashMap>();
		try {
			con = DBConnMgr.getInstance().getConnection(getEnvironment().getId(),DBConnMgr.BUSINESS_RULES);
			stmt = con.createStatement();
			rs = stmt.executeQuery(sb.toString());
			while (rs.next()) {
				HashMap map = new HashMap();
				map.put("FUND_NUMBER", rs.getString("FUND_NUMBER").trim());
				map
				        .put("EFFECTIVE_DATE", rs.getString("EFFECTIVE_DATE")
				                .trim());

				String trans = rs.getString("MEMO_CODE").trim();
				trans = HighValueHandler.convertHVToAsterisk(trans,
						getEnvironment().getId());
				map.put("MEMO_CODE", trans);

				map
				        .put("GUARANTEE_TYPE", rs.getString("GUARANTEE_TYPE")
				                .trim());
				map.put("GUARANTEE_DURATION", rs
				        .getString("GUARANTEE_DURATION").trim());

				trans = rs.getString("ISSUE_STATE").trim();
				trans = HighValueHandler.convertHVToAsterisk(trans,
						getEnvironment().getId());
				map.put("ISSUE_STATE", trans);

				map.put("RCPT_PERD_STRT_DT", rs.getString("RCPT_PERD_STRT_DT")
				        .trim());
				map.put("INT_RT_EFF_DT", rs.getString("INT_RT_EFF_DT").trim());

				trans = rs.getString("SETTL_DATE_IND").trim();
				trans = HighValueHandler.convertHVToAsterisk(trans,
						getEnvironment().getId());
				map.put("SETTL_DATE_IND", trans);

				map.put("INTEREST_RATE", rs.getString("INTEREST_RATE").trim());
				ret.add(map);
			}
		} catch (Exception e) {
			//e.printStackTrace();
			throw WrapperException.wrap(e);
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(con);
		}

		return ret;
	}

	public Vector<HashMap> get024and026(Date asOfDate) throws Exception {
		// get all 024 and 026 info in one query
	
		Connection con = null;
		Statement stmt = null;
		java.sql.ResultSet rs = null;

		String subset = getTableSubset("024");

		SimpleDateFormat dbFmt = new SimpleDateFormat(Constants.DB_DATE_FORMAT);
		String sAsOfDate = dbFmt.format(asOfDate);

		StringBuffer sb = new StringBuffer();
		String t24 = getEnvironment().getSchema() + ".T024X";
		String t26 = getEnvironment().getSchema() + ".T026X";

		sb.append("Select FUND_NUMBER, ").append(t24).append(
				".EFFECTIVE_DATE as EFFECTIVE_DATE , MEMO_CODE");
		sb.append(", ISSUE_STATE, MAXIMUM_DURATION, ").append(t26).append(
		        ".EFFECTIVE_DATE as EFF_DATE_26");
		sb.append(", GUAR_INT_RT");
		sb.append(" from ").append(t24).append(", ").append(t26);
		sb.append(" WHERE GUAR_INT_RT_TBL = ").append(t26).append(
		        ".TABLE_SUBSET");
		sb.append(" AND ").append(t24).append(".TABLE_SUBSET = '").append(
		        subset).append("'");
		sb.append(" AND ").append(t24).append(".COMPANY_CODE = '").append(
		        getData().getCompanyCode()).append("'");
		sb.append(" AND ").append(t26).append(".COMPANY_CODE = '").append(
		        getData().getCompanyCode()).append("'");
		sb.append(" AND ").append(t24).append(".PRODUCT_PREFIX = '").append(
		        getData().getProductPrefix()).append("'");
		sb.append(" AND ").append(t26).append(".PRODUCT_PREFIX = '").append(
		        getData().getProductPrefix()).append("'");
		sb.append(" AND ").append(t24).append(".EFFECTIVE_DATE <= '").append(
		        sAsOfDate).append("'");
		sb.append(" AND ").append(t26).append(".EFFECTIVE_DATE <= '").append(
		        sAsOfDate).append("'");
		sb.append(" ORDER BY FUND_NUMBER, EFFECTIVE_DATE, MEMO_CODE");
		sb.append(", ISSUE_STATE, MAXIMUM_DURATION, EFF_DATE_26 DESC");

		// send joined rows back as Vector of HashMaps
		Vector<HashMap> ret = new Vector<HashMap>();
		try {
			con = DBConnMgr.getInstance().getConnection(getEnvironment().getId(),DBConnMgr.BUSINESS_RULES);
			stmt = con.createStatement();
			rs = stmt.executeQuery(sb.toString());
			while (rs.next()) {
				HashMap map = new HashMap();
				map.put("FUND_NUMBER", rs.getString("FUND_NUMBER").trim());
				map
				        .put("EFFECTIVE_DATE", rs.getString("EFFECTIVE_DATE")
				                .trim());

				String trans = rs.getString("MEMO_CODE").trim();
				trans = HighValueHandler.convertHVToAsterisk(trans,
						getEnvironment().getId());
				map.put("MEMO_CODE", trans);

				trans = rs.getString("ISSUE_STATE").trim();
				trans = HighValueHandler.convertHVToAsterisk(trans,
						getEnvironment().getId());
				map.put("ISSUE_STATE", trans);

				map.put("MAXIMUM_DURATION", rs.getString("MAXIMUM_DURATION")
				        .trim());
				map.put("EFF_DATE_26", rs.getString("EFF_DATE_26").trim());
				map.put("GUAR_INT_RT", rs.getString("GUAR_INT_RT").trim());

				ret.add(map);
			}
		} catch (Exception e) {
			//e.printStackTrace();
			throw WrapperException.wrap(e);
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(con);
		}

		return ret;
	}
}
