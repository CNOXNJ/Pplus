/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Iterator;
import java.util.HashSet;


import com.csc.fsg.life.pw.web.actions.plansummary.utils.AnnuityUtils;
import com.csc.fsg.life.pw.web.actions.plansummary.utils.SummaryUtils;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.HighValueHandler;
import com.lowagie.text.Table;

/* Modifications: T0103, T0091, WMABASEIXI-2013 */

/**
 * Class AnnuitySummaryContent
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AnnuitySummaryContent extends AnnuityUtils {

	private Vector<String> fixedFundNumbers = null;

	private CSCRtfTable table = null;

	/**
	 * Method displayFixedAccounts
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayFixedAccounts()  throws SummaryException,Exception{

	
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("DECLARED AND GUARANTEED RATES",
			        table.subHeading, 1, 1);
			table.addCSCCell("");

			Hashtable memocodeValues_24 = getAllowablevalues("MEMO_CODE",
			        "T024X");
			Hashtable issueValues_25 = getAllowablevalues("ISSUE_STATE",
			        "T025X");
			Hashtable issueValues_26 = getAllowablevalues("ISSUE_STATE",
			        "T026X");

			// get T024XRows for plan
			Vector<Row> T024XRows = getT024XRows(get_asOfDate());
			if (T024XRows == null || T024XRows.size() == 0) {
				table
				        .addCSCCell("There are no declared or guaranteed interest rates defined on this plan. ");
				table.addCSCCell("");
			} else {
				Iterator<Row> it24 = T024XRows.iterator();
				while (it24.hasNext()) {
					Row row024 = it24.next();

					table.addCSCCell(getFundName(row024.getValueOf(FieldNames.T024X_FUND_NUMBER)));
					table.addCSCCell("");

					// get declared rate T025X rows for this T024X row
					Vector<Row> T025XRows = getT025XRows(row024, get_asOfDate(),
					        "declared");
					if (T025XRows != null && T025XRows.size() > 0) {
						table.addCSCCell("DECLARED INTEREST RATES");
						table.addCSCCell("");
						table.addCSCCell("");
						table.addCSCCell("");

						Iterator<Row> it25 = T025XRows.iterator();
						while (it25.hasNext()) {
							Row row025 = it25.next();

							table.addCSCCell("MEMO CODE");
							table.addCSCCell(getCodeTrans(memocodeValues_24,
							        row024.getValueOf(FieldNames.T024X_MEMO_CODE)));
							table.addCSCCell("ISSUE STATE");
							table.addCSCCell(getCodeTrans(issueValues_25,
							        row025.getValueOf(FieldNames.T025X_ISSUE_STATE)).toUpperCase());
							table.addCSCCell("RECEIPT PERIOD START DATE");
							table.addCSCCell(formatDate(row025
							        .getValueOf(FieldNames.T025X_RCPT_PERD_STRT_DT)));
							table.addCSCCell("INTEREST RATE EFFECTIVE DATE");
							table
							        .addCSCCell(formatDate(row025
							                .getValueOf(FieldNames.T025X_INT_RT_EFF_DT)));
							table.addCSCCell("DECLARED INTEREST RATE");
							table.addCSCCell(row025.getValueOf(FieldNames.T025X_INTEREST_RATE) + "%");

							table
							        .addCSCCell("Is the Declared Rate guaranteed ?");
							String declRateGuarType = row024.getValueOf(FieldNames.T024X_GUARANTEE_TYPE);
							if ((declRateGuarType != null)
							        && !declRateGuarType.trim()
							                .equalsIgnoreCase("NONE")) {
								table.addCSCCell("Yes");
								table
								        .addCSCCell("If Yes, for how many months?");
								table.addCSCCell(row024.getValueOf(FieldNames.T024X_GUARANTEE_DURATION)
								        + " Months");
							} else {
								table.addCSCCell("No");
							}

							table.addCSCCell("");
							table.addCSCCell("");
						}
					}

					// get guaranteed rate T026X rows for this T024X row
					Vector<Row> T026XRows = getT026XRows(row024, get_asOfDate());
					if (T026XRows != null && T026XRows.size() > 0) {
						table.addCSCCell("GUARANTEED INTEREST RATES");
						table.addCSCCell("");
						table.addCSCCell("");
						table.addCSCCell("");
						Iterator<Row> it26 = T026XRows.iterator();
						while (it26.hasNext()) {
							Row row026 = it26.next();

							table.addCSCCell("MEMO CODE");
							table.addCSCCell(getCodeTrans(memocodeValues_24,
							        row024.getValueOf(FieldNames.T024X_MEMO_CODE)));
							table.addCSCCell("ISSUE STATE");
							table.addCSCCell(getCodeTrans(issueValues_26,
							        row026.getValueOf(FieldNames.T026X_ISSUE_STATE)).toUpperCase());
							table.addCSCCell("RATE EFFECTIVE DATE");
							table.addCSCCell(formatDate(row026
							        .getValueOf(FieldNames.T026X_EFFECTIVE_DATE)));
							table.addCSCCell("DURATION");
							table.addCSCCell(row026.getValueOf(FieldNames.T026X_MAXIMUM_DURATION));
							table.addCSCCell("GUARANTEED INTEREST RATE");
							table.addCSCCell(row026.getValueOf(FieldNames.T026X_GUAR_INT_RT));
							table.addCSCCell("");
							table.addCSCCell("");
						}
					}
				}
			}
		return table.getCSCTable();
	}

	public Table displayDeclaredRates() throws Exception{

		
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("DECLARED INTEREST RATES", table.subHeading,
			        1, 1);
			table.addCSCCell("");

			Hashtable memocodeValues_24 = getAllowablevalues("MEMO_CODE",
			        "T024X");
			Hashtable stateTrans = getAllowablevalues("STATE_CODE", "T025X");

			// get 024 and 025 info in one query
			Vector<HashMap> v024And025 = get024and025(null, get_asOfDate(), "declared");
			if (v024And025 == null || v024And025.size() == 0) {
				table.addCSCCell("There are no declared rates for this plan.");
				table.addCSCCell("");
			} else {
				Iterator<HashMap> it = v024And025.iterator();
				String cur24key = "";
				String cur25key = "";
				while (it.hasNext()) {
					HashMap map = it.next();
					String fundNum = (String) map.get("FUND_NUMBER");
					String effDate = (String) map.get("EFFECTIVE_DATE");
					String memoCode = (String) map.get("MEMO_CODE");
					String guarType = (String) map.get("GUARANTEE_TYPE");
					String guarDur = (String) map.get("GUARANTEE_DURATION");
					String issueState = (String) map.get("ISSUE_STATE");
					String rcptPerStartDate = (String) map
					        .get("RCPT_PERD_STRT_DT");
					String intRateEffDate = (String) map.get("INT_RT_EFF_DT");
					String settlDateInd = (String) map.get("SETTL_DATE_IND");
					String intRate = (String) map.get("INTEREST_RATE");

					String key24 = fundNum + effDate + memoCode;
					if (!key24.equals(cur24key)) {
						// starting a new 24 key, so init 25 key
						cur24key = key24;
						cur25key = "";
					}

					// first row with a new 25 key will have most recent date
					// based on SQL "order by" clause
					String key25 = issueState + settlDateInd;
					if (!key25.equals(cur25key)) {
						cur25key = key25;

						table.addCSCCell("FUND");
						table.addCSCCell(getFundName(fundNum));
						table.addCSCCell("MEMO CODE");
						table.addCSCCell(getCodeTrans(memocodeValues_24,
						        memoCode));
						table.addCSCCell("ISSUE STATE");
						table.addCSCCell(getCodeTrans(stateTrans, issueState)
						        .toUpperCase());
						table.addCSCCell("RECEIPT PERIOD START DATE");
						table.addCSCCell(formatDate(rcptPerStartDate));
						table.addCSCCell("INTEREST RATE EFFECTIVE DATE");
						table.addCSCCell(formatDate(intRateEffDate));
						table.addCSCCell("DECLARED INTEREST RATE");
						table.addCSCCell(intRate + "%");

						table.addCSCCell("Is the Declared Rate guaranteed ?");
						if ((guarType != null)
						        && !guarType.trim().equalsIgnoreCase("NONE")) {
							table.addCSCCell("Yes");
							table.addCSCCell("If Yes, for how many months?");
							table.addCSCCell(guarDur + " Months");
						} else {
							table.addCSCCell("No");
						}

						table.addCSCCell("");
						table.addCSCCell("");
					}
				}
			}

			return table.getCSCTable();
		
	}

	public Table displayGuaranteedRates()  throws Exception{

		
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("GUARANTEED INTEREST RATES",
			        table.subHeading, 1, 1);
			table.addCSCCell("");

			Hashtable memocodeValues_24 = getAllowablevalues("MEMO_CODE",
			        "T024X");
			Hashtable stateTrans = getAllowablevalues("STATE_CODE", "T026X");

			// get 024 and 026 info in one query
			Vector<HashMap> v024And026 = get024and026(get_asOfDate());
			if (v024And026 == null || v024And026.size() == 0) {
				table
				        .addCSCCell("There are no guaranteed rates for this plan.");
				table.addCSCCell("");
			} else {
				Iterator<HashMap> it = v024And026.iterator();
				String cur24key = "";
				String cur26key = "";
				while (it.hasNext()) {
					HashMap map = it.next();
					String fundNum = (String) map.get("FUND_NUMBER");
					String effDate = (String) map.get("EFFECTIVE_DATE");
					String memoCode = (String) map.get("MEMO_CODE");
					String issueState = (String) map.get("ISSUE_STATE");
					String maxDur = (String) map.get("MAXIMUM_DURATION");
					String effDate26 = (String) map.get("EFF_DATE_26");
					String intRate = (String) map.get("GUAR_INT_RT");

					String key24 = fundNum + effDate + memoCode;
					if (!key24.equals(cur24key)) {
						// starting a new 24 key, so init 25 key
						cur24key = key24;
						cur26key = "";
					}

					// first row with a new 26 key will have most recent date
					// based on SQL "order by" clause
					String key26 = issueState + maxDur;
					if (!key26.equals(cur26key)) {
						cur26key = key26;

						table.addCSCCell("FUND");
						table.addCSCCell(getFundName(fundNum));
						table.addCSCCell("MEMO CODE");
						table.addCSCCell(getCodeTrans(memocodeValues_24,
						        memoCode));
						table.addCSCCell("ISSUE STATE");
						table.addCSCCell(getCodeTrans(stateTrans, issueState)
						        .toUpperCase());
						table.addCSCCell("RATE EFFECTIVE DATE");
						table.addCSCCell(formatDate(effDate26));
						table.addCSCCell("DURATION");
						table.addCSCCell(maxDur);
						table.addCSCCell("GUARANTEED INTEREST RATE");
						table.addCSCCell(intRate);
						table.addCSCCell("");
						table.addCSCCell("");
					}
				}
			}

			return table.getCSCTable();
		
	}

	/**
	 * Method displayLoanIntRates
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayLoanIntRates() throws SummaryException,Exception {

	

			CSCRtfTable ltable = new CSCRtfTable(2);

			ltable.addCSCHeaderCell("LOAN INTEREST RATES", table.subHeading, 1,
			        1);
			ltable.addCSCCell("");
			ltable.addCSCCell("");
			ltable.addCSCCell("");

			String fundNumber = getLoanAccFundNumberfromT010XRows();
			Vector<Row> t038Rows = getT038XRows();

			if (fundNumber != null && t038Rows != null && t038Rows.size() > 0) {
				Hashtable memocodeValues_24 = getAllowablevalues("MEMO_CODE",
				        "T024X");
				Hashtable memocodeValues_38 = getAllowablevalues("MEMO_CODE",
				        "T038X");
				Hashtable issueStateValues_25 = getAllowablevalues(
				        "ISSUE STATE", "T025X");

				String fundNumTrans = getFundName(fundNumber);

				Iterator<Row> it38 = t038Rows.iterator();
				while (it38.hasNext()) {
					Row row38 = it38.next();
					String memo38 = getCodeTrans(memocodeValues_38, row38
					        .getValueOf(FieldNames.T038X_MEMO_CODE));

					Vector<Row> t024Rows = getT024XRowsForFund(row38
					        .getValueOf(FieldNames.T038X_LOAN_INT_SPEC_TBL), get_asOfDate(), fundNumber);

					if (t024Rows != null && t024Rows.size() > 0) {
						Iterator<Row> it24 = t024Rows.iterator();
						while (it24.hasNext()) {
							Row row24 = it24.next();
							String memo24 = getCodeTrans(memocodeValues_24,
							        row24.getValueOf(FieldNames.T024X_MEMO_CODE));

							Vector<Row> t025Rows = getT025XRows(row24,
							        get_asOfDate(), "declared");
							if (t025Rows != null && t025Rows.size() > 0) {
								Iterator<Row> it25 = t025Rows.iterator();
								while (it25.hasNext()) {
									Row row25 = it25.next();

									ltable.addCSCCell("FUND NAME");
									ltable.addCSCCell(fundNumTrans);
									ltable.addCSCCell("MEMO CODE (T038X)");
									ltable.addCSCCell(memo38);
									ltable.addCSCCell("MEMO CODE (T0248X)");
									ltable.addCSCCell(memo24);
									ltable.addCSCCell("ISSUE STATE");
									ltable.addCSCCell(getCodeTrans(
									        issueStateValues_25,
									        row25.getValueOf(FieldNames.T025X_ISSUE_STATE))
									        .toUpperCase());
									ltable
									        .addCSCCell("RECEIPT PERIOD START DATE");
									ltable.addCSCCell(formatDate(row25
									        .getValueOf(FieldNames.T025X_RCPT_PERD_STRT_DT)));
									ltable.addCSCCell("EFFECTIVE DATE");
									ltable.addCSCCell(formatDate(row25
									        .getValueOf(FieldNames.T025X_INT_RT_EFF_DT)));
									ltable.addCSCCell("LOAN INTEREST RATE");
									ltable.addCSCCell(row25.getValueOf(FieldNames.T025X_INTEREST_RATE));
									ltable.addCSCCell(" ");
									ltable.addCSCCell(" ");
								}
							}
						}
					}
				}
			}

			return ltable.getCSCTable();
			
	
	} // method

	/**
	 * Method displayCollLoanIntRates
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayCollLoanIntRates() throws SummaryException,Exception {

	

			CSCRtfTable ltable = new CSCRtfTable(2);

			ltable.addCSCHeaderCell("COLLATERAL INTEREST RATES",
			        table.subHeading, 1, 1);
			ltable.addCSCCell("");
			ltable.addCSCCell("");
			ltable.addCSCCell("");

			String fundNumber = getLoanCollFundNumberfromT010XRows();
			Vector<Row> t038Rows = getT038XRows();

			if (fundNumber != null && t038Rows != null && t038Rows.size() > 0) {
				Hashtable memocodeValues_24 = getAllowablevalues("MEMO_CODE",
				        "T024X");
				Hashtable memocodeValues_38 = getAllowablevalues("MEMO_CODE",
				        "T038X");
				Hashtable issueStateValues_25 = getAllowablevalues(
				        "ISSUE STATE", "T025X");

				String fundNumTrans = getFundName(fundNumber);

				Iterator<Row> it38 = t038Rows.iterator();
				while (it38.hasNext()) {
					Row row38 = it38.next();
					String memo38 = getCodeTrans(memocodeValues_38, row38
					        .getValueOf(FieldNames.T038X_MEMO_CODE));

					Vector<Row> t024Rows = getT024XRowsForFund(row38
					        .getValueOf(FieldNames.T038X_COLL_INT_SPEC_TBL), get_asOfDate(), fundNumber);

					if (t024Rows != null && t024Rows.size() > 0) {
						Iterator<Row> it24 = t024Rows.iterator();
						while (it24.hasNext()) {
							Row row24 = it24.next();
							String memo24 = getCodeTrans(memocodeValues_24,
							        row24.getValueOf(FieldNames.T024X_MEMO_CODE));

							Vector<Row> t025Rows = getT025XRows(row24,
							        get_asOfDate(), "declared");
							if (t025Rows != null && t025Rows.size() > 0) {
								Iterator<Row> it25 = t025Rows.iterator();
								while (it25.hasNext()) {
									Row row25 = it25.next();

									ltable.addCSCCell("FUND NAME");
									ltable.addCSCCell(fundNumTrans);
									ltable.addCSCCell("MEMO CODE (T038X)");
									ltable.addCSCCell(memo38);
									ltable.addCSCCell("MEMO CODE (T0248X)");
									ltable.addCSCCell(memo24);
									ltable.addCSCCell("ISSUE STATE");
									ltable.addCSCCell(getCodeTrans(
									        issueStateValues_25,
									        row25.getValueOf(FieldNames.T025X_ISSUE_STATE))
									        .toUpperCase());
									ltable
									        .addCSCCell("RECEIPT PERIOD START DATE");
									ltable.addCSCCell(formatDate(row25
									        .getValueOf(FieldNames.T025X_RCPT_PERD_STRT_DT)));
									ltable.addCSCCell("EFFECTIVE DATE");
									ltable.addCSCCell(formatDate(row25
									        .getValueOf(FieldNames.T025X_INT_RT_EFF_DT)));
									ltable
									        .addCSCCell("COLLATERAL INTEREST RATE");
									ltable.addCSCCell(row25.getValueOf(FieldNames.T025X_INTEREST_RATE));
									ltable.addCSCCell(" ");
									ltable.addCSCCell(" ");
								}
							}
						}
					}
				}
			}

			return ltable.getCSCTable();
		
	
	} // method

	/**
	 * Method displayAllowableFunds
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayAllowableFunds() throws SummaryException,Exception {

	

			if (fixedFundNumbers == null) {
				fixedFundNumbers = new Vector<String>();
			}

			table = new CSCRtfTable(2);

			Row t010xRow = null;
			Vector fundNumVector = new Vector();

			HashSet lobCodes = new HashSet();
			Vector<Row> T010XRows = getT010XRows();

			if (T010XRows != null) {
				for (int xi = 0; xi < T010XRows.size(); xi++) {
					t010xRow = T010XRows.get(xi);
					lobCodes.add(t010xRow.getValueOf(FieldNames.T010X_LINE_OF_BUSINESS).trim());
					t010xRow = null;
				}
			}
			String lobCode = null;

			table.addCSCHeaderCell("ALLOWABLE FUNDS", table.subHeading, 1, 1);
			table.addCSCCell("");

			Hashtable statCodeValues_10 = getAllowablevalues("STATUTORY_CODE",
			        "T010X");
			Hashtable memoCodeValues_10 = getAllowablevalues("MEMO_CODE",
			        "T010X");
			Hashtable fundTypeValues_9 = getAllowablevalues("FUND_TYPE",
			        "T009X");
			Hashtable fundStatusValues_9 = getAllowablevalues("FUND_STATUS",
			        "T009X");
			Hashtable rebalIndValues_9 = getAllowablevalues("REBALANCING_IND",
			        "T009X");

			if (T010XRows != null) {
				// group rows by certain key fields
				HashMap<String, ArrayList<Row>> groupedRows = new HashMap<String, ArrayList<Row>>();
				for (int i = 0; i < T010XRows.size(); i++) {
					t010xRow = T010XRows.get(i);
					String concatKey = t010xRow.getValueOf(FieldNames.T010X_STATUTORY_CODE)
					        + t010xRow.getValueOf(FieldNames.T010X_LINE_OF_BUSINESS)
					        + t010xRow.getValueOf(FieldNames.T010X_EFFECTIVE_DATE)
					        + t010xRow.getValueOf(FieldNames.T010X_MEMO_CODE);
					ArrayList<Row> al;
					if (groupedRows.containsKey(concatKey)) {
						al = groupedRows.get(concatKey);
					} else {
						al = new ArrayList<Row>();
						groupedRows.put(concatKey, al);
					}
					al.add(t010xRow);
				}

				Set groupedEntries = groupedRows.entrySet();
				Iterator it = groupedEntries.iterator();
				while (it.hasNext()) {
					Map.Entry entry = (Map.Entry) it.next();
					ArrayList al = (ArrayList) entry.getValue();
					// use first row for access to key fields
					t010xRow = (Row) al.get(0);

					table.addCSCCell("STATUTORY COMPANY");
					table.addCSCCell(getCodeTrans(statCodeValues_10,
					        t010xRow.getValueOf(FieldNames.T010X_STATUTORY_CODE)).toUpperCase());
					table.addCSCCell("LINE OF BUSINESS");

					lobCode = t010xRow.getValueOf(FieldNames.T010X_LINE_OF_BUSINESS);

					if (!HighValueHandler.isAllAsterisks(lobCode)) {
						table.addCSCCell(getSpecificLOBTrans(lobCode)
						        .toUpperCase());
					} else {
						int count = lobCodes.size();

						table.addCSCCell(SummaryUtils.isAllOrAllOthers(
						        count - 1).toUpperCase());
					}

					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(t010xRow.getValueOf(FieldNames.T010X_EFFECTIVE_DATE)));
					table.addCSCCell("MEMO CODE");
					table.addCSCCell(getCodeTrans(memoCodeValues_10,
					        t010xRow.getValueOf(FieldNames.T010X_MEMO_CODE)).toUpperCase());
					table.addCSCCell(" ");
					table.addCSCCell(" ");

					// now use all rows for fund numbers
					fundNumVector.clear();
					Iterator fundIt = al.iterator();
					while (fundIt.hasNext()) {
						Row fundRow = (Row) fundIt.next();
						fundNumVector.add(fundRow.getValueOf(FieldNames.T010X_FUND_NUMBER).trim());
					}
					sortVector(fundNumVector);

					String fundNumber = null;
					for (int j = 0; j < fundNumVector.size(); j++) {
						fundNumber = (String) fundNumVector.get(j);

						if (getFundName(fundNumber) != null) {
							table.addCSCCell("FUND NAME");
							table.addCSCCell(getFundName(fundNumber)
							        .toUpperCase());
						} else {
							table.addCSCCell(" ");
							table.addCSCCell(" ");
						}

						String fundInfo = getFundInfo(fundNumber, "getFundType");
						if (fundInfo != null
						        && getCodeTrans(fundTypeValues_9, fundInfo) != fundInfo) {
							String fundType = fundInfo.trim();

							table.addCSCCell("FUND TYPE");
							table.addCSCCell(getCodeTrans(fundTypeValues_9,
							        fundType).toUpperCase());

							if (fundType.trim().equalsIgnoreCase("F")
							        && !fixedFundNumbers.contains(fundNumber)) {
								fixedFundNumbers.add(fundNumber);
							}
						} else {
							table.addCSCCell(" ");
							table.addCSCCell(" ");

						}
						fundInfo = getFundInfo(fundNumber, "getFundStatus");
						if (fundInfo != null
						        && getCodeTrans(fundStatusValues_9, fundInfo) != fundInfo) {
							table.addCSCCell("FUND STATUS");
							table.addCSCCell(getCodeTrans(fundStatusValues_9,
							        fundInfo).toUpperCase());
						} else {
							table.addCSCCell(" ");
							table.addCSCCell(" ");
						}

						if (getFundInfo(fundNumber, "getFundEffDt") != null) {
							table.addCSCCell("FUND EFFECTIVE DATE");
							table.addCSCCell(formatDate(getFundInfo(fundNumber,
							        "getFundEffDt")));
						} else {
							table.addCSCCell(" ");
							table.addCSCCell(" ");
						}

						String s = getFundInfo(fundNumber, "getFundTermDt");

						if ((s != null) && !s.equalsIgnoreCase("99999999")) {
							table.addCSCCell("FUND TERM DATE");
							table.addCSCCell(formatDate(s));
						} else {
							table.addCSCCell("FUND TERM DATE");
							table.addCSCCell(" ");
						}

						if ((getFundInfo(fundNumber, "getNewBusTermDt") != null)
						        && !getFundInfo(fundNumber, "getNewBusTermDt")
						                .equalsIgnoreCase("99999999")) {
							table.addCSCCell("NEW BUSINESS TERM DATE");
							table.addCSCCell(formatDate(getFundInfo(fundNumber,
							        "getNewBusTermDt")));
						} else {
							table.addCSCCell("NEW BUSINESS TERM DATE");
							table.addCSCCell(" ");
						}
						fundInfo = getFundInfo(fundNumber, "getRebalancingInd");
						if (fundInfo != null
						        && getCodeTrans(rebalIndValues_9, fundInfo) != fundInfo) {
							table.addCSCCell("REBALANCING AVAILABILITY");
							table.addCSCCell(getCodeTrans(rebalIndValues_9,
							        fundInfo).toUpperCase());
						} else {
							table.addCSCCell("REBALANCING AVAILABILITY");
							table.addCSCCell(" ");
						}
						table.addCSCCell(" ");
						table.addCSCCell(" ");
					}
				}
			
			}

			if (!fundNumVector.isEmpty()) {
				fundNumVector.clear();
			}

			fundNumVector = null;
	
		return table.getCSCTable();
	}

	/**
	 * Method displayLoanLimitsIRSQualified
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayLoanLimitsIRSQualified() throws SummaryException, Exception {

	
			table = new CSCRtfTable(2);

			Vector<Row> TAD2FRows = getTAD2FRows();
			
			if ((TAD2FRows != null) && !TAD2FRows.isEmpty()) {

				table
				        .addCSCHeaderCell(
				                "LOAN LIMITS - The following Loan Limits are defined in the IRS Qualified Loan Limits Business Rules(TAD2F).",
				                table.subHeading, 1, 2);

				Row ta2dfRow = null;
				// WMABASEIXI-2013 - correct misspelling (TA2DF -> TAD2F)
				Hashtable memocodeValues_a2d = getAllowablevalues("MEMO_CODE",
				        "TAD2F");

				for (int i = 0; i < TAD2FRows.size(); i++) {
					ta2dfRow = TAD2FRows.get(i);
					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(ta2dfRow.getValueOf(FieldNames.TAD2F_EFFECTIVE_DATE)));
					table.addCSCCell("MEMO CODE");
					table.addCSCCell(getCodeTrans(memocodeValues_a2d,
					        ta2dfRow.getValueOf(FieldNames.TAD2F_MEMO_CODE)).toUpperCase());
					table.addCSCCell("MINIMUM LOAN AMOUNT");
					table.addCSCCell(SummaryUtils.mulAndCurr(ta2dfRow
					        .getValueOf(FieldNames.TAD2F_MIN_LOAN_AMOUNT), 1));
					table.addCSCCell("MAXIMUM LOAN AMOUNT");
					table.addCSCCell(SummaryUtils.mulAndCurr(ta2dfRow
					        .getValueOf(FieldNames.TAD2F_MAX_LOAN_AMOUNT), 1));
					table.addCSCCell("MAXIMUM PERCENT OF CASH VALUE");
					table.addCSCCell(ta2dfRow.getValueOf(FieldNames.TAD2F_MAX_PERCENT) + "%");
					table.addCSCCell("MAXIMUM PERIOD(MONTHS)");

					if (!ta2dfRow.getValueOf(FieldNames.TAD2F_MAX_PERIOD).equals("999")) {
						table.addCSCCell(ta2dfRow.getValueOf(FieldNames.TAD2F_MAX_PERIOD));
					} else {
						table.addCSCCell("Not a Factor");
					}
					table.addCSCCell("");
					table.addCSCCell("");
				}
			} else {
				table
				        .addCSCCell("There are no IRS Qualified Loan Limits for this plan");
				table.addCSCCell("");

			}
	
		return table.getCSCTable();
	}

	/**
	 * Method displayLoanLimits
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayLoanLimits() throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);

			Vector<Row> T039XRows = getT039XRows();

			if ((T039XRows != null) && !T039XRows.isEmpty()) {

				table
				        .addCSCHeaderCell(
				                "LOAN LIMITS - The following loan limits are defined in the Loan Limits Business Rules(T039X).",
				                table.subHeading, 1, 2);
				table.addCSCCell("");
				table.addCSCCell("");

				Row t039xRow = null;
				Hashtable memocodeValues_39 = getAllowablevalues("MEMO_CODE",
				        "T039X");
				Hashtable minDefcodeValues_39 = getAllowablevalues(
				        "MIN_DEFINITION_CDE", "T039X");

			//	if ((T039XRows != null) && !T039XRows.isEmpty()) {
					for (int i = 0; i < T039XRows.size(); i++) {
						t039xRow = T039XRows.get(i);
						table.addCSCCell("EFFECTIVE DATE");
						table
						        .addCSCCell(formatDate(t039xRow
						                .getValueOf(FieldNames.T039X_EFFECTIVE_DATE)));
						table.addCSCCell("MAX DURATION");
						table.addCSCCell(t039xRow.getValueOf(FieldNames.T039X_MAXIMUM_DURATION));
						table.addCSCCell("MEMO CODE");
						table.addCSCCell(getCodeTrans(memocodeValues_39,
						        t039xRow.getValueOf(FieldNames.T039X_MEMO_CODE)).toUpperCase());
						table.addCSCCell("MAX NUMBER OF LOANS");
						table.addCSCCell(t039xRow.getValueOf(FieldNames.T039X_MAXIMUM_LOANS));
						table.addCSCCell("MINIMUM LOAN AMOUNT");
						table.addCSCCell(SummaryUtils.mulAndCurr(t039xRow
						        .getValueOf(FieldNames.T039X_MINIMUM_LOAN_AMT), 1));
						table.addCSCCell("MINIMUM LOAN PERCENT OF CASH VALUE");
						table.addCSCCell(t039xRow.getValueOf(FieldNames.T039X_MIN_PRCNT_CASH_VAL) + "%");
						table.addCSCCell("MINIMUM DEFINITION");
						table.addCSCCell(getCodeTrans(minDefcodeValues_39,
						        t039xRow.getValueOf(FieldNames.T039X_MIN_DEFINITION_CDE)).toUpperCase());
						table.addCSCCell("CASH VALUE REMAINING");
						table
						        .addCSCCell(SummaryUtils.mulAndCurr(
						                t039xRow.getValueOf(FieldNames.T039X_REMAIN_CASH_VALUE), 1)
						                .toUpperCase());
						table.addCSCCell("MINIMUM CEILING PERCENT");
						table.addCSCCell(t039xRow.getValueOf(FieldNames.T039X_MIN_CEILING_PRCNT) + "%");
						table.addCSCCell("MAXIMUM CEILING PERCENT");
						table.addCSCCell(t039xRow.getValueOf(FieldNames.T039X_MAX_CEILING_PRCNT) + "%");
						table.addCSCCell("");
						table.addCSCCell("");
					}
				//}
			} else {
				table.addCSCHeaderCell(
				        "LOAN LIMITS - There are no Loan Limits for this plan",
				        table.subHeading, 1, 2);
			}
	
		return table.getCSCTable();
	}

	/**
	 * Method displayLoanIncCalc
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayLoanIncCalc() throws SummaryException,Exception {



			table = new CSCRtfTable(2);

			Vector<Row> T038XRows = getT038XRows();

			if ((T038XRows != null) && !T038XRows.isEmpty()) {
				table.addCSCHeaderCell("Loans are allowed on this plan",
				        table.subHeading, 1, 2);

				table.addCSCCell(
				        "The basis for the loan interest calculation:", 1, 2);

				Row t038xRow = null;
				Hashtable memocodeValues_38 = getAllowablevalues("MEMO_CODE",
				        "T038X");
				Hashtable advArrIndValues_38 = getAllowablevalues(
				        "ADV_ARR_IND", "T038X");
			//	if ((T038XRows != null) && !T038XRows.isEmpty()) {
					for (int i = 0; i < T038XRows.size(); i++) {
						t038xRow = T038XRows.get(i);
						table.addCSCCell("EFFECTIVE DATE");
						table
						        .addCSCCell(formatDate(t038xRow
						                .getValueOf(FieldNames.T038X_EFFECTIVE_DATE)));
						table.addCSCCell("MEMO CODE");
						table.addCSCCell(getCodeTrans(memocodeValues_38,
						        t038xRow.getValueOf(FieldNames.T038X_MEMO_CODE)).toUpperCase());
						table.addCSCCell("BASIS");
						table.addCSCCell(getCodeTrans(advArrIndValues_38,
						        t038xRow.getValueOf(FieldNames.T038X_ADV_ARR_IND)).toUpperCase());
						table.addCSCCell("");
						table.addCSCCell("");
					}
			//	}
			} else {
				table.addCSCHeaderCell("Loans are not allowed on this plan.",
				        table.subHeading, 1, 2);

			}
	

		return table.getCSCTable();
	}

	/**
	 * Method displayTransferLimits
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayTransferLimits() throws SummaryException,Exception {

	

			Hashtable<String, String> TA04FRows = getDistinctLobCodesAndTransFromTA04F();

			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("TRANSFER LIMITS", table.subHeading, 1, 1);
			table.addCSCCell("");

			if ((TA04FRows.size() == 1)
			// && SummaryUtils.isHighValue(((String)
			        // TA04FRows.keys().nextElement()))) {
			        && HighValueHandler.isAllAsterisks(TA04FRows
			                .keys().nextElement())) {
				table.addCSCCell("LOB");
				table.addCSCCell("ALL");
				table.addCSCCell("NUMBER OF TRANSFERS ALLOWED");
				table.addCSCCell(getTransferFromTA04FRows(HighValueHandler
				        .getAsterisks(3), 'N'));
				table.addCSCCell("NUMBER OF FREE TRANSFER");
				table.addCSCCell(getTransferFromTA04FRows(HighValueHandler
				        .getAsterisks(3), 'F'));
			} else {
				Enumeration<String> e = TA04FRows.keys();
				String key = null;

				while (e.hasMoreElements()) {
					key = e.nextElement();
					String lob = (TA04FRows.get(key));

					if (!HighValueHandler.isAllAsterisks(lob)) {
						table.addCSCCell("LOB");
						table.addCSCCell(lob);
						table.addCSCCell("NUMBER OF TRANSFERS ALLOWED");
						table.addCSCCell(getTransferFromTA04FRows(key, 'N'));
						table.addCSCCell("NUMBER OF FREE TRANSFER");
						table.addCSCCell(getTransferFromTA04FRows(key, 'F'));
						table.addCSCCell("", 1, 2);

					} else {
						table.addCSCCell("LOB");
						table.addCSCCell("ALL OTHERS");
						table.addCSCCell("NUMBER OF TRANSFERS ALLOWED");
						table.addCSCCell(getTransferFromTA04FRows(key, 'N'));
						table.addCSCCell("NUMBER OF FREE TRANSFER");
						table.addCSCCell(getTransferFromTA04FRows(key, 'F'));
						table.addCSCCell("");
						table.addCSCCell("");

					}
					lob = null;
				}
			}


		return table.getCSCTable();
	}

	/**
	 * Method displayMinTransfer
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayMinTransfer() throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);

			Vector<Row> t040xRows = getT040XRows();

			table.addCSCHeaderCell("MINIMUM REMAINING AMOUNT AFTER TRANSFER",
			        table.subHeading, 1, 1);

			if ((t040xRows != null) && !t040xRows.isEmpty()) {

				table.addCSCCell("");

				Row t040xRow = null;
				Hashtable memocodeValues_40 = getAllowablevalues("MEMO_CODE",
				        "T040X");
				for (int i = 0; i < t040xRows.size(); i++) {
					t040xRow = t040xRows.get(i);
					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(t040xRow.getValueOf(FieldNames.T040X_EFFECTIVE_DATE)));

					String fund = getFundName(t040xRow.getValueOf(FieldNames.T040X_FUND_NUMBER));

					table.addCSCCell("FUND");
					if (fund.equalsIgnoreCase("999")) {
						table.addCSCCell("ALL FUNDS");

					} else {
						table.addCSCCell(fund);
					}

					table.addCSCCell("MEMO CODE");
					table.addCSCCell(getCodeTrans(memocodeValues_40, t040xRow
					        .getValueOf(FieldNames.T040X_MEMO_CODE)));
					table.addCSCCell("AMOUNT");
					table.addCSCCell(SummaryUtils.mulAndCurr(t040xRow
					        .getValueOf(FieldNames.T040X_MIN_REMAIN_BAL), 1));
					table.addCSCCell("MINIMUM REMAINING UNITS");
					table.addCSCCell(t040xRow.getValueOf(FieldNames.T040X_MIN_REMAIN_UNITS));
					table.addCSCCell("");
					table.addCSCCell("");
				}
			} else {
				table
				        .addCSCCell("There are no Minimum Amount Transfer Limits for this plan.");

			}

			return table.getCSCTable();
	

	}

	/**
	 * Method displayPaymentLimits
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayPaymentLimits() throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);

			Hashtable<String, String> TA04FRows = getDistinctLobCodesAndTransFromTA04F();

			table.addCSCHeaderCell("PAYMENT LIMITS", table.subHeading, 1, 1);
			table.addCSCCell("");

			if ((TA04FRows.size() == 1)
			// && SummaryUtils.isHighValue(((String)
			        // TA04FRows.keys().nextElement()))) {
			        && HighValueHandler.isAllAsterisks(TA04FRows
			                .keys().nextElement())) {

				table.addCSCCell("LOB");
				table.addCSCCell("ALL");
				table.addCSCCell("MINIMUM PAYMENT AMOUNT");
				table.addCSCCell(getPayementAmtFromTA04FRows(HighValueHandler
				        .getAsterisks(3), 'M'));
				table.addCSCCell("MAXIMUM PAYMENT AMOUNT");
				table.addCSCCell(getPayementAmtFromTA04FRows(HighValueHandler
				        .getAsterisks(3), 'X'));
				table.addCSCCell("");
				table.addCSCCell("");

			} else {
				Enumeration<String> e = TA04FRows.keys();

				String key = null;

				while (e.hasMoreElements()) {
					key = e.nextElement();
					String lob = (TA04FRows.get(key));

					if (!HighValueHandler.isAllAsterisks(lob)) {
						table.addCSCCell("LOB");
						table.addCSCCell(lob.toUpperCase());
						table.addCSCCell("MINIMUM PAYMENT AMOUNT");
						table.addCSCCell(getPayementAmtFromTA04FRows(key, 'M'));
						table.addCSCCell("MAXIMUM PAYMENT AMOUNT");
						table.addCSCCell(getPayementAmtFromTA04FRows(key, 'X'));
						table.addCSCCell("");
						table.addCSCCell("");
					} else {
						table.addCSCCell("LOB");
						table.addCSCCell("ALL OTHERS");
						table.addCSCCell("MINIMUM PAYMENT AMOUNT");
						table.addCSCCell(getPayementAmtFromTA04FRows(key, 'M'));
						table.addCSCCell("MAXIMUM PAYMENT AMOUNT");
						table.addCSCCell(getPayementAmtFromTA04FRows(key, 'X'));
						table.addCSCCell("");
						table.addCSCCell("");
					}
					lob = null;
				}
			}
	
		return table.getCSCTable();
	}

	/**
	 * Method displayAgeDeter
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayAgeDeter() throws Exception {

		Hashtable<String, String> TA04FRows = getDistinctLobCodesAndTransFromTA04F();

		table = new CSCRtfTable(2);

		table.addCSCHeaderCell("AGE DETERMINATION", table.subHeading, 1, 2);
		table.addCSCHeaderCell("How is the Annuitant's Age Calculated?",
		        table.subHeading, 1, 2);
		table.addCSCCell("LOB");
		table.addCSCCell(" ");

		if ((TA04FRows.size() == 1)
		// && SummaryUtils.isHighValue(((String)
		        // TA04FRows.keys().nextElement()))) {
		        && HighValueHandler.isAllAsterisks(TA04FRows.keys()
		                .nextElement())) {

			table.addCSCCell(getAgeDefCodeFromTA04FRows(HighValueHandler
			        .getAsterisks(3)));
			table.addCSCCell(" ");
		} else {
			Enumeration<String> e = TA04FRows.keys();

			String key = null;

			while (e.hasMoreElements()) {
				key = e.nextElement();
				String lob = ((TA04FRows.get(key)).toUpperCase());

				if (!HighValueHandler.isAllAsterisks(lob)) {

					table.addCSCCell(lob);
					table.addCSCCell(getAgeDefCodeFromTA04FRows(key)
					        .toUpperCase());
				} else {

					table.addCSCCell("All Others");
					table.addCSCCell(getAgeDefCodeFromTA04FRows(key)
					        .toUpperCase());

				}
				lob = null;
			}
		}

		table.addCSCCell("");
		table.addCSCCell("");
		table.addCSCHeaderCell("When is the Annuitant's Age Calculated?",
		        table.subHeading, 1, 2);
		table.addCSCCell("LOB");
		table.addCSCCell(" ");

		if ((TA04FRows.size() == 1)
		// && SummaryUtils.isHighValue(((String)
		        // TA04FRows.keys().nextElement()))) {
		        && HighValueHandler.isAllAsterisks(TA04FRows.keys()
		                .nextElement())) {
			table.addCSCCell("All");
			table.addCSCCell(getAgeTimingCodeFromTA04FRows(HighValueHandler
			        .getAsterisks(3)));
		} else {
			Enumeration<String> e = TA04FRows.keys();

			String key = null;

			while (e.hasMoreElements()) {
				key = e.nextElement();
				String lob = ((TA04FRows.get(key)).toUpperCase());

				if (!HighValueHandler.isAllAsterisks(lob)) {
					table.addCSCCell(lob);
					table.addCSCCell(getAgeTimingCodeFromTA04FRows(key)
					        .toUpperCase());
				} else {
					table.addCSCCell("All Others");
					table.addCSCCell(getAgeTimingCodeFromTA04FRows(key)
					        .toUpperCase());
				}
				lob = null;
			}
		}

		table.addCSCCell("");
		table.addCSCCell("");
		return table.getCSCTable();
	}

	/**
	 * Method displayDollarCostAvg
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayDollarCostAvg() throws SummaryException,Exception {


			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("DOLLAR COST AVERAGING:", table.headingFont,
			        1, 2);

			// T0C5XRow t0c5xRow = getT0C5XRow();

			if (getT0C5XRow() == null) {
				table.addCSCHeaderCell(
				        "Dollar Cost Averaging is not allowed for this plan.",
				        table.subHeading, 1, 2);
			} else {
				table.addCSCHeaderCell(
				        "Dollar Cost Averaging is allowed for this plan.",
				        table.subHeading, 1, 2);
				// T0C5XRow t0c5xRow = getT0C5XRow();
				Row t0c5xRow = null;
				Vector<Row> T0C5XRows = getT0C5XRows();
				Hashtable iStateValues_0C5 = getAllowablevalues("ISSUE STATE",
				        "T0C5X");
				Hashtable memocodeValues_0C5 = getAllowablevalues("MEMO_CODE",
				        "T0C5X");
				for (int i = 0; i < T0C5XRows.size(); i++) {
					t0c5xRow = T0C5XRows.get(i);

					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(t0c5xRow.getValueOf(FieldNames.T0C5X_EFFECTIVE_DATE)));
					table.addCSCCell("ISSUE STATE");
					table.addCSCCell(getCodeTrans(iStateValues_0C5,
					        t0c5xRow.getValueOf(FieldNames.T0C5X_ISSUE_STATE)).toUpperCase());
					table.addCSCCell("MEMO CODE");
					table.addCSCCell(getCodeTrans(memocodeValues_0C5,
					        t0c5xRow.getValueOf(FieldNames.T0C5X_MEMO_CODE)).toUpperCase());
					table.addCSCCell("DURATION(MONTHS)");
					table.addCSCCell(t0c5xRow.getValueOf(FieldNames.T0C5X_ELECT_PERIOD_DUR));
					table.addCSCCell("MINIMUM ACCOUNT VALUE");
					table.addCSCCell(SummaryUtils.mulAndCurr(t0c5xRow
					        .getValueOf(FieldNames.T0C5X_MIN_ACCT_VALUE), 1));
					table.addCSCCell("MINIMUM TRANSFER AMOUNT");
					table.addCSCCell(SummaryUtils.mulAndCurr(t0c5xRow
					        .getValueOf(FieldNames.T0C5X_MIN_TRANSF_AMT), 1));
					table.addCSCCell("MAXIMUM TRANSFER AMOUNT");
					table.addCSCCell(SummaryUtils.toCurrency(t0c5xRow
					        .getValueOf(FieldNames.T0C5X_MAX_TRANSF_AMT)));
					table.addCSCCell("MINIMUM TRANSFER PERCENT");
					table.addCSCCell(t0c5xRow.getValueOf(FieldNames.T0C5X_MIN_TRANSF_PCT));
					table.addCSCCell("MAXIMUM TRANSFER PERCENT");
					table.addCSCCell(t0c5xRow.getValueOf(FieldNames.T0C5X_MAX_TRANSF_PCT));
					table.addCSCCell("MINIMUM TRANSFER UNITS");
					table.addCSCCell(t0c5xRow.getValueOf(FieldNames.T0C5X_MIN_TRANSF_UNITS));
					table.addCSCCell("MAXIMUM TRANSFER UNITS");
					table.addCSCCell(t0c5xRow.getValueOf(FieldNames.T0C5X_MAX_TRANSF_UNITS));
					table.addCSCCell("TRANSFER FEE AMOUNT");
					table.addCSCCell(SummaryUtils.mulAndCurr(t0c5xRow
					        .getValueOf(FieldNames.T0C5X_FEE_AMOUNT), 1));
					table.addCSCCell("");
					table.addCSCCell("");

				}
			}

		return table.getCSCTable();
	}

	/**
	 * Method displayPaymentLoads
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayPaymentLoads() throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);

			boolean a = false, b = false, c = false;

			a = isPRowForVarThere("A19", "A");
			b = isPRowForVarThere("A19", "B");
			c = isPRowForVarThere("A19", "S");

			table.addCSCHeaderCell("PAYMENT LOADS", table.subHeading, 1, 1);
			table.addCSCCell(" ");

			// if (!(a | b | c)) {
			if (!(a || b || c)) {
				table.addCSCCell("There are no payment loads for this plan.",
				        1, 2);

			} else {
				Hashtable transCodeValues_a19 = getAllowablevalues(
				        "TRANSACTION_CODE", "TA19F");
				Hashtable sexCodeValues_a19 = getAllowablevalues("SEX_CODE",
				        "TA19F");
				Hashtable rollIndValues_a19 = getAllowablevalues(
				        "ROLLOVER_IND", "TA19F");
				Hashtable memocodeValues_a19 = getAllowablevalues("MEMO_CODE",
				        "TA19F");
				Hashtable cumPremIndValues_a19 = getAllowablevalues(
				        "CUM_PREM_IND", "TA19F");
				Hashtable durPremIndValues_a19 = getAllowablevalues(
				        "DUR_PREM_IND", "TA19F");
				if (a && (getTA19FRows("A") != null)
				        && !(getTA19FRows("A").isEmpty())) {

					Vector<Row> ta19FRows = getTA19FRows("A");

					table
					        .addCSCCell(
					                "There are administrative payment loads for this plan as defined below:",
					                1, 2);

					Row ta19FRow = null;

					for (int i = 0; i < ta19FRows.size(); i++) {
						ta19FRow = ta19FRows.get(i);
						table.addCSCCell("EFFECTIVE DATE");
						table
						        .addCSCCell(formatDate(ta19FRow
						                .getValueOf(FieldNames.TA19F_EFFECTIVE_DATE)));
						table.addCSCCell("TRANSACTION NAME");
						table.addCSCCell(getCodeTrans(transCodeValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_TRANSACTION_CODE)).toUpperCase());
						table.addCSCCell("SEX CODE");
						table.addCSCCell(getCodeTrans(sexCodeValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_SEX_CODE)).toUpperCase());
						table.addCSCCell("MAX ISSUE AGE");
						table.addCSCCell(ta19FRow.getValueOf(FieldNames.TA19F_MAXIMUM_ISSUE_AGE));
						table.addCSCCell("MAX POLICY DURATION");
						table.addCSCCell(ta19FRow.getValueOf(FieldNames.TA19F_MX_PLCY_DUR).toUpperCase());
						table.addCSCCell("CUMULATIVE PREMIUM INDICATOR");
						table.addCSCCell(SummaryUtils.mulAndCurr(
						        ta19FRow.getValueOf(FieldNames.TA19F_CUM_PREM_TO_DT), 1).toUpperCase());
						table.addCSCCell("DURATION PREMIUMS TO DATE");
						table
						        .addCSCCell(SummaryUtils.mulAndCurr(
						                ta19FRow.getValueOf(FieldNames.TA19F_DURATION_PREMIUM), 1)
						                .toUpperCase());
						table.addCSCCell("ROLLOVER CODE");
						table.addCSCCell(getCodeTrans(rollIndValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_ROLLOVER_IND)).toUpperCase());
						table.addCSCCell("MEMO CODE");
						table.addCSCCell(getCodeTrans(memocodeValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_MEMO_CODE)).toUpperCase());
						table.addCSCCell("CUMULATIVE PREMIUM INDICATOR");
						table.addCSCCell(getCodeTrans(cumPremIndValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_CUM_PREM_IND)).toUpperCase());
						table.addCSCCell("DURATION PREMIUM INDICATOR");
						table.addCSCCell(getCodeTrans(durPremIndValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_DUR_PREM_IND)).toUpperCase());
						table.addCSCCell("LOAD PERCENT");
						table.addCSCCell(ta19FRow.getValueOf(FieldNames.TA19F_LOAD_PERCENT)
						        .toUpperCase());
						table.addCSCCell("FLAT DOLLAR SET-UP FEE");
						table.addCSCCell(SummaryUtils.mulAndCurr(
						        ta19FRow.getValueOf(FieldNames.TA19F_FLAT_DOLLAR_SFEE), 1).toUpperCase());
						table.addCSCCell("PERCENTAGE SET-UP FEE");
						table.addCSCCell(ta19FRow.getValueOf(FieldNames.TA19F_PCT_DOLLAR_SFEE) + "%");
						table.addCSCCell("");
						table.addCSCCell("");

					}
				} else {
					table
					        .addCSCCell(
					                "There are no administrative payment loads for this plan.",
					                1, 2);

				}
				if (c && (getTA19FRows("S") != null)
				        && !(getTA19FRows("S").isEmpty())) {
					Vector<Row> ta19FRows = getTA19FRows("S");

					table
					        .addCSCCell(
					                "There are sales payment loads for this plan as defined below:",
					                1, 2);

					Row ta19FRow = null;

					for (int i = 0; i < ta19FRows.size(); i++) {
						ta19FRow = ta19FRows.get(i);

						table.addCSCCell("EFFECTIVE DATE");
						table
						        .addCSCCell(formatDate(ta19FRow
						                .getValueOf(FieldNames.TA19F_EFFECTIVE_DATE)));
						table.addCSCCell("TRANSACTION NAME");
						table.addCSCCell(getCodeTrans(transCodeValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_TRANSACTION_CODE)).toUpperCase());
						table.addCSCCell("SEX CODE");
						table.addCSCCell(getCodeTrans(sexCodeValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_SEX_CODE)).toUpperCase());
						table.addCSCCell("MAX ISSUE AGE");
						table.addCSCCell(ta19FRow.getValueOf(FieldNames.TA19F_MAXIMUM_ISSUE_AGE)
						        .toUpperCase());
						table.addCSCCell("MAX POLICY DURATION");
						table.addCSCCell(ta19FRow.getValueOf(FieldNames.TA19F_MX_PLCY_DUR).toUpperCase());
						table.addCSCCell("CUMULATIVE PREMIUM INDICATOR");
						table.addCSCCell(SummaryUtils.mulAndCurr(
						        ta19FRow.getValueOf(FieldNames.TA19F_CUM_PREM_IND), 1).toUpperCase());
						table.addCSCCell("DURATION PREMIUMS TO DATE");
						table
						        .addCSCCell(SummaryUtils.mulAndCurr(
						                ta19FRow.getValueOf(FieldNames.TA19F_DUR_PREM_IND), 1)
						                .toUpperCase());
						table.addCSCCell("ROLLOVER CODE");
						table.addCSCCell(getCodeTrans(rollIndValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_ROLLOVER_IND)).toUpperCase());
						table.addCSCCell("MEMO CODE");
						table.addCSCCell(getCodeTrans(memocodeValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_MEMO_CODE)).toUpperCase());
						table.addCSCCell("CUMULATIVE PREMIUM INDICATOR");
						table.addCSCCell(getCodeTrans(cumPremIndValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_CUM_PREM_IND)).toUpperCase());
						table.addCSCCell("DURATION PREMIUM INDICATOR");
						table.addCSCCell(getCodeTrans(durPremIndValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_DUR_PREM_IND)).toUpperCase());
						table.addCSCCell("LOAD PERCENT");
						table.addCSCCell(ta19FRow.getValueOf(FieldNames.TA19F_LOAD_PERCENT)
						        .toUpperCase());
						table.addCSCCell("FLAT DOLLAR SET-UP FEE");
						table.addCSCCell(SummaryUtils.mulAndCurr(
						        ta19FRow.getValueOf(FieldNames.TA19F_FLAT_DOLLAR_SFEE), 1).toUpperCase());
						table.addCSCCell("PERCENTAGE SET-UP FEE");
						table.addCSCCell(ta19FRow.getValueOf(FieldNames.TA19F_PCT_DOLLAR_SFEE) + "%");
						table.addCSCCell("");
						table.addCSCCell("");
					}
				} else {
					table.addCSCCell(
					        "There are no sales payment loads for this plan.",
					        1, 2);

				}
				if (b && (getTA19FRows("B") != null)
				        && !(getTA19FRows("B").isEmpty())) {
					Vector<Row> ta19FRows = getTA19FRows("B");

					Row ta19FRow = null;

					table
					        .addCSCCell(
					                "There are SEC maximum loads for this plan as defined below:",
					                1, 2);
					for (int i = 0; i < ta19FRows.size(); i++) {
						ta19FRow = ta19FRows.get(i);
						table.addCSCCell("EFFECTIVE DATE");
						table
						        .addCSCCell(formatDate(ta19FRow
						                .getValueOf(FieldNames.TA19F_EFFECTIVE_DATE)));
						table.addCSCCell("TRANSACTION NAME");
						table.addCSCCell(getCodeTrans(transCodeValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_TRANSACTION_CODE)).toUpperCase());
						table.addCSCCell("SEX CODE");
						table.addCSCCell(getCodeTrans(sexCodeValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_SEX_CODE)).toUpperCase());
						table.addCSCCell("MAX ISSUE AGE");
						table.addCSCCell(ta19FRow.getValueOf(FieldNames.TA19F_MAXIMUM_ISSUE_AGE)
						        .toUpperCase());
						table.addCSCCell("MAX POLICY DURATION");
						table.addCSCCell(ta19FRow.getValueOf(FieldNames.TA19F_MX_PLCY_DUR).toUpperCase());
						table.addCSCCell("CUMULATIVE PREMIUM INDICATOR");
						table.addCSCCell(SummaryUtils.mulAndCurr(
						        ta19FRow.getValueOf(FieldNames.TA19F_CUM_PREM_IND), 1).toUpperCase());
						table.addCSCCell("DURATION PREMIUMS TO DATE");
						table
						        .addCSCCell(SummaryUtils.mulAndCurr(
						                ta19FRow.getValueOf(FieldNames.TA19F_DUR_PREM_IND), 1)
						                .toUpperCase());
						table.addCSCCell("ROLLOVER CODE");
						table.addCSCCell(getCodeTrans(rollIndValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_ROLLOVER_IND)).toUpperCase());
						table.addCSCCell("MEMO CODE");
						table.addCSCCell(getCodeTrans(memocodeValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_MEMO_CODE)).toUpperCase());
						table.addCSCCell("CUMULATIVE PREMIUM INDICATOR");
						table.addCSCCell(getCodeTrans(cumPremIndValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_CUM_PREM_IND)).toUpperCase());
						table.addCSCCell("DURATION PREMIUM INDICATOR");
						table.addCSCCell(getCodeTrans(durPremIndValues_a19,
						        ta19FRow.getValueOf(FieldNames.TA19F_DUR_PREM_IND)).toUpperCase());
						table.addCSCCell("LOAD PERCENT");
						table.addCSCCell(ta19FRow.getValueOf(FieldNames.TA19F_LOAD_PERCENT)
						        .toUpperCase());
						table.addCSCCell("FLAT DOLLAR SET-UP FEE");
						table.addCSCCell(SummaryUtils.mulAndCurr(
						        ta19FRow.getValueOf(FieldNames.TA19F_FLAT_DOLLAR_SFEE), 1).toUpperCase());
						table.addCSCCell("PERCENTAGE SET-UP FEE");
						table.addCSCCell(ta19FRow.getValueOf(FieldNames.TA19F_PCT_DOLLAR_SFEE) + "%");
						table.addCSCCell("");
						table.addCSCCell("");

					}
				} else {
					table.addCSCCell(
					        "There are no SEC maximum loads for this plan.", 1,
					        2);

				}

			}
			return table.getCSCTable();
	

	}

	/**
	 * Method displayTransactionFee
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayTransactionFee() throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);

			Vector<Row> TA22FRows = getTA22FRows();

			Hashtable transCodeValues_22f = getAllowablevalues(
			        "TRANSACTION_CODE", "TA22F");
			Hashtable payModeValues_22f = getAllowablevalues("PAYMENT_MODE",
			        "TA22F");
			Hashtable payMethodValues_22f = getAllowablevalues(
			        "PAYMENT_METHOD", "TA22F");
			Hashtable memocodeValues_22f = getAllowablevalues("MEMO_CODE",
			        "TA22F");

			if ((TA22FRows != null) && !TA22FRows.isEmpty()) {
				table.addCSCHeaderCell("TRANSACTION FEE", table.subHeading, 1,
				        1);
				table
				        .addCSCCell("The following transaction fees are defined for this plan:");

				Row ta22fRow = null;

				for (int i = 0; i < TA22FRows.size(); i++) {
					ta22fRow = TA22FRows.get(i);

					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(ta22fRow.getValueOf(FieldNames.TA22F_EFFECTIVE_DATE)));

					table.addCSCCell("TRANSACTION NAME");
					table.addCSCCell(getCodeTrans(transCodeValues_22f,
					        (ta22fRow.getValueOf(FieldNames.TA22F_TRANSACTION_CODE))));
					table.addCSCCell("PAYMENT MODE");
					table.addCSCCell(getCodeTrans(payModeValues_22f, ta22fRow
					        .getValueOf(FieldNames.TA22F_PAYMENT_MODE)));
					table.addCSCCell("PAYMENT METHOD");
					table.addCSCCell(getCodeTrans(payMethodValues_22f, ta22fRow
					        .getValueOf(FieldNames.TA22F_PAYMENT_METHOD)));
					table.addCSCCell("CUMULATIVE PREMIUMS TO DATE");
					table.addCSCCell(SummaryUtils.mulAndCurr(ta22fRow
					        .getValueOf(FieldNames.TA22F_CUM_PREM_TO_DT), 1));
					table.addCSCCell("MAXIMUM TRANSACTION FEE");
					table.addCSCCell(SummaryUtils.mulAndCurr(ta22fRow
					        .getValueOf(FieldNames.TA22F_MAX_TRX_FEE_TO_DT), 1));
					table.addCSCCell("MEMO CODE");
					table.addCSCCell(getCodeTrans(memocodeValues_22f, ta22fRow
					        .getValueOf(FieldNames.TA22F_MEMO_CODE)));
					table.addCSCCell("TRANSACTION FEE AMOUNT");
					table.addCSCCell(SummaryUtils.mulAndCurr(ta22fRow
					        .getValueOf(FieldNames.TA22F_TRX_FEE_AMT), 1));
					table.addCSCCell("TRANSACTION FEE PERCENT");
					table.addCSCCell(ta22fRow.getValueOf(FieldNames.TA22F_TRX_FEE_PCT) + "%");
					table.addCSCCell("");
					table.addCSCCell("");

				}
			} else {
				table.addCSCHeaderCell("TRANSACTION FEE", table.subHeading, 1,
				        1);
				table
				        .addCSCCell("There are no transaction fees for this plan.");
				table.addCSCCell("");
				table.addCSCCell("");
			}
	
		return table.getCSCTable();
	}

	/**
	 * Method displayAdministrativeCharge
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayAdministrativeCharge() throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);

			Vector<Row> TAB3FRows = getTAB3FRows();

			if ((TAB3FRows == null) || TAB3FRows.isEmpty()) {
				table.addCSCHeaderCell("ADMINISTRATIVE CHARGE",
				        table.subHeading, 1, 1);
				table
				        .addCSCCell("There is no administrative charge for this plan");
				table.addCSCCell("");
				table.addCSCCell("");

			} else {

				table.addCSCHeaderCell("ADMINISTRATIVE CHARGE",
				        table.subHeading, 1, 1);
				table
				        .addCSCCell("There is an Administrative charge for this plan. The timing of this charge and the actual charge is defined below:");

				Row tab3fRow = null;

				Hashtable payModeValues_ab3 = getAllowablevalues(
				        "PAYMENT_MODE", "TAB3F");
				Hashtable payMethodValues_ab3 = getAllowablevalues(
				        "PAYMENT_METHOD", "TAB3F");
				Hashtable memocodeValues_ab3 = getAllowablevalues("MEMO_CODE",
				        "TAB3F");
				Hashtable adminSaleValues_ab3 = getAllowablevalues(
				        "ADMIN_SLS_FEE_TMNG", "TAB3F");

				for (int i = 0; i < TAB3FRows.size(); i++) {
					tab3fRow = TAB3FRows.get(i);
					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(tab3fRow.getValueOf(FieldNames.TAB3F_EFFECTIVE_DATE)));
					table.addCSCCell("MAXIMUM ISSUE AGE");
					table.addCSCCell(tab3fRow.getValueOf(FieldNames.TAB3F_MAXIMUM_ISSUE_AGE));
					table.addCSCCell("MAXIMUM POLICY DURATION");
					table.addCSCCell(tab3fRow.getValueOf(FieldNames.TAB3F_MAX_POL_DURATION));
					table.addCSCCell("PAYMENT MODE");
					table.addCSCCell((getCodeTrans(payModeValues_ab3, tab3fRow
					        .getValueOf(FieldNames.TAB3F_PAYMENT_MODE))).toUpperCase());
					table.addCSCCell("PAYMENT METHOD");
					table.addCSCCell((getCodeTrans(payMethodValues_ab3,
					        tab3fRow.getValueOf(FieldNames.TAB3F_PAYMENT_METHOD))).toUpperCase());
					table.addCSCCell("CUMULATIVE PREMIUMS TO DATE");
					table.addCSCCell((SummaryUtils.mulAndCurr(tab3fRow
					        .getValueOf(FieldNames.TAB3F_CUM_CONTRIBUTIONS), 1)).toUpperCase());
					table.addCSCCell("MEMO CODE");
					table.addCSCCell(getCodeTrans(memocodeValues_ab3, tab3fRow
					        .getValueOf(FieldNames.TAB3F_MEMO_CODE)));
					table.addCSCCell("TIMING");
					table.addCSCCell((getCodeTrans(adminSaleValues_ab3,
					        tab3fRow.getValueOf(FieldNames.TAB3F_ADMIN_SLS_FEE_TMNG))).toUpperCase());
					table.addCSCCell("CHARGE");

					if (tab3fRow.getValueOf(FieldNames.TAB3F_CHARGE_INDICATOR).trim().equalsIgnoreCase(
					        "D")) {
						table.addCSCCell(SummaryUtils.mulAndCurr(tab3fRow
						        .getValueOf(FieldNames.TAB3F_ADMIN_SLS_FLAT_CHG), 1));
					} else if (tab3fRow.getValueOf(FieldNames.TAB3F_CHARGE_INDICATOR).trim()
					        .equalsIgnoreCase("P")) {
						table.addCSCCell(tab3fRow.getValueOf(FieldNames.TAB3F_ADMIN_SLS_PCT_CHG));
					}

				}
			}
			return table.getCSCTable();
	
	}

	/**
	 * Method displaySurrenderCharges
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displaySurrenderCharges() throws SummaryException,Exception {


			table = new CSCRtfTable(2);

			Vector<Row> tab1fRows = getTAB1FRows();
			Vector<Row> tab2fRows = getTAB2FRows();

			table
			        .addCSCHeaderCell("CHARGES AND FEES:", table.headingFont,
			                1, 1);
			table.addCSCCell("");

			if ((tab1fRows == null) || tab1fRows.isEmpty()) {
				table.addCSCHeaderCell("SURRENDER CHARGES", table.subHeading,
				        1, 1);
				table.addCSCCell(
				        "There are no surrender charges for this plan", 1, 1);

			} else {
				table.addCSCHeaderCell("SURRENDER CHARGES", table.subHeading,
				        1, 1);
				table
				        .addCSCCell(
				                "There are surrender charges for this plan. The surrender penalty method and the actual surrender charges are defined below :",
				                1, 1);
				Row tablfRow = null;
				Row tab2fRow = null;

				for (int i = 0; i < tab1fRows.size(); i++) {

					tablfRow = tab1fRows.get(i);
					String subset = tablfRow.getValueOf(FieldNames.TAB1F_SUR_PNLTY_CALC_TBL).trim();

					for (int j = 0; j < tab2fRows.size(); j++) {
						tab2fRow = tab2fRows.get(j);

						if (!tab2fRow.getTableSubset().trim().equals(subset)) {
							continue;
						}

						// if (!SummaryUtils.isHighValue(tablfRow.getTrxCode()))
						// {
						if (!HighValueHandler.isAllAsterisks(tablfRow
						        .getValueOf(FieldNames.TAB1F_TRX_CODE))) {
							table.addCSCCell("TRANSACTION CODE");
							table.addCSCCell(tablfRow.getValueOf(FieldNames.TAB1F_TRX_CODE));
						} else {
							table.addCSCCell("TRANSACTION CODE");
							table.addCSCCell("Not a factor or default");
						}

						table.addCSCCell("EFFECTIVE DATE");
						table
						        .addCSCCell(formatDate(tablfRow
						                .getValueOf(FieldNames.TAB1F_EFFECTIVE_DATE)));
						table.addCSCCell("POLICY YEAR DURATION");
						table.addCSCCell(tablfRow.getValueOf(FieldNames.TAB1F_POL_YR_DURATION));
						table.addCSCCell("CALENDAR YEAR DURATION");
						table.addCSCCell(tablfRow.getValueOf(FieldNames.TAB1F_CAL_YR_DURATION));
						table.addCSCCell("MAX ISSUE AGE");
						table.addCSCCell(tablfRow.getValueOf(FieldNames.TAB1F_MAX_ISSUE_AGE));
						table.addCSCCell("YEARS TO MATURITY");
						table.addCSCCell(tablfRow.getValueOf(FieldNames.TAB1F_YRS_TO_MATURITY));

						if (!HighValueHandler.isAllAsterisks(tablfRow
						        .getValueOf(FieldNames.TAB1F_COMPARISON_CODE))) {
							table.addCSCCell("USER COMPARE CODE");
							table.addCSCCell(tablfRow.getValueOf(FieldNames.TAB1F_COMPARISON_CODE));
						} else {
							table.addCSCCell("USER COMPARE CODE");
							table.addCSCCell("ALL");
						}

						if (!HighValueHandler.isAllAsterisks(tablfRow
						        .getValueOf(FieldNames.TAB1F_USER_COMP_DATA))) {
							table.addCSCCell("USER COMPARE DATA");
							table.addCSCCell(tablfRow.getValueOf(FieldNames.TAB1F_USER_COMP_DATA));

						} else {
							table.addCSCCell("USER COMPARE DATA");
							table.addCSCCell("ALL");

						}
						if (!HighValueHandler.isAllAsterisks(tablfRow
						        .getValueOf("MEMO_CODE"))) {
							table.addCSCCell("MEMO CODE");
							table.addCSCCell(tablfRow.getValueOf(FieldNames.TAB1F_MEMO_CODE));
						} else {
							table.addCSCCell("MEMO CODE");
							table.addCSCCell("ALL");
						}

						table.addCSCCell("PEN BASE AMOUNT");
						table.addCSCCell(SummaryUtils.mulAndCurr(tablfRow
						        .getValueOf(FieldNames.TAB1F_PNLTY_BASE_AMT), 1));
						table.addCSCCell("PEN BASE IND");
						table.addCSCCell(tablfRow.getValueOf(FieldNames.TAB1F_PNLTY_BASE_IND));
						table.addCSCCell("SURR PENALTY METHOD");
						table.addCSCCell(tablfRow.getValueOf(FieldNames.TAB1F_SUR_PNLTY_METHOD));
						table.addCSCCell("USER METHOD");
						table.addCSCCell(tablfRow.getValueOf(FieldNames.TAB1F_USER_METHOD));
						table.addCSCCell("CASH FLOW DURATION YEARS");
						table.addCSCCell(tab2fRow.getValueOf(FieldNames.TAB2F_CASH_FLOW_DUR_YRS));
						if (!HighValueHandler.isAllAsterisks(tab2fRow
						        .getValueOf(FieldNames.TAB2F_CASH_FLOW_DB_IND))) {
							table.addCSCCell("CASH FLOW BASIS INDICATOR");
							table.addCSCCell(tab2fRow.getValueOf(FieldNames.TAB2F_CASH_FLOW_DB_IND));
						} else {
							table.addCSCCell("CASH FLOW BASIS INDICATOR");
							table.addCSCCell("Not a factor or default");
						}
						table.addCSCCell("SURRENDER PENALTY AMOUNT");
						table.addCSCCell(SummaryUtils.mulAndCurr(tab2fRow
						        .getValueOf(FieldNames.TAB2F_SURR_PENALTY_AMT), 1));
						table.addCSCCell("SURRENDER PENALTY PERCENT");
						table.addCSCCell(tab2fRow.getValueOf(FieldNames.TAB2F_SURR_PENALTY_PCT) + "%");
						table.addCSCCell("");
						table.addCSCCell("");
					}
				}
			}
			return table.getCSCTable();

	}

	/**
	 * Method displaySurrenderLimits
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displaySurrenderLimits() throws SummaryException ,Exception{

		Vector<Row> TAB1FRows = null;
		Vector<Row> TA33FRows = null;
		Vector<String> tab1fSubsets = null;


			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("SURRENDER LIMITS", table.subHeading, 1, 1);

			TAB1FRows = getTAB1FRows();
			Hashtable allowSurrIndValues_33f = getAllowablevalues(
			        "ALLOW_SURR_YR_IND", "TA33F");

			if ((TAB1FRows != null) && (TAB1FRows.size() > 0)) {
				Vector<Row> AllTA33FRows = getTA33FRow();

				if ((AllTA33FRows != null) && (AllTA33FRows.size() > 0)) {
					tab1fSubsets = new Vector<String>();
					for (int j = 0; j < TAB1FRows.size(); j++) {
						Row tab1fRow = TAB1FRows.get(j);
						String tab1fSubset = tab1fRow.getValueOf(FieldNames.TAB1F_SUR_LIMITS_TBL).trim();

						if (!tab1fSubsets.contains(tab1fSubset)) {
							tab1fSubsets.add(tab1fSubset);
						}
					}

					TA33FRows = new Vector<Row>();
					for (int i = 0; i < AllTA33FRows.size(); i++) {
						Row ta33fRow = AllTA33FRows.get(i);

						if (tab1fSubsets.contains(ta33fRow.getTableSubset()
						        .trim())) {
							TA33FRows.add(ta33fRow);
						}
					}

					if (TA33FRows.size() > 0) {
						table.addCSCCell("");
						for (int i = 0; i < TA33FRows.size(); i++) {

							Row ta33fRow = TA33FRows.get(i);

							table.addCSCCell("MINIMUM SURRENDER AMOUNT");
							table.addCSCCell(SummaryUtils.mulAndCurr(ta33fRow
							        .getValueOf(FieldNames.TA33F_MIN_WITHDRAWAL_AMT), 1));
							table.addCSCCell("NUMBER OF ALLOWABLE SURRENDERS");

							String noOfAllowSurr = ta33fRow.getValueOf(FieldNames.TA33F_NO_SURRS_ALLOWED);
							String allowSurrYrInd = ta33fRow
							        .getValueOf(FieldNames.TA33F_ALLOW_SURR_YR_IND);

							if (noOfAllowSurr.equalsIgnoreCase("99")
							        && allowSurrYrInd.equals("*")) {
								table.addCSCCell("NO LIMIT");
							} else {
								if (noOfAllowSurr.equalsIgnoreCase("99")) {
									table.addCSCCell("NO LIMIT");
								} else {
									String value = "";

									if (!(HighValueHandler
									        .isAllAsterisks(ta33fRow
									                .getValueOf(FieldNames.TA33F_ALLOW_SURR_YR_IND)))) {
										value = getCodeTrans(
										        allowSurrIndValues_33f,
										        allowSurrYrInd);
									}
									if ((value != null)
									        && !noOfAllowSurr.equals("0")) {
										table.addCSCCell(noOfAllowSurr
										        + " PER " + value);
									} else {
										value = "";
										table.addCSCCell(noOfAllowSurr + " "
										        + value);
									}
								}
							}
							table.addCSCCell("MINIMUM REMAINING AMOUNT");
							table.addCSCCell(SummaryUtils.mulAndCurr(ta33fRow
							        .getValueOf(FieldNames.TA33F_MIN_REMAINING_AMT), 1));
							table.addCSCCell("MINIMUM REMAINING PERCENT");
							table.addCSCCell(ta33fRow.getValueOf(FieldNames.TA33F_MIN_REMAINING_PCT));
							table.addCSCCell(" ");
							table.addCSCCell(" ");
						}
					} else {
						table
						        .addCSCCell("There are no surrender limits for this plan");
					}
				} else {
					table
					        .addCSCCell("There are no surrender limits for this plan");
				}
			} else {
				table.addCSCCell("There are no surrender limits for this plan");
			}
			table.addCSCCell("");
			table.addCSCCell("");
	
		return table.getCSCTable();
	}

	/**
	 * Method displayMarketSegment
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayMarketSegment() throws SummaryException,Exception {


			table = new CSCRtfTable(2);

			Hashtable<String, String> DistinctLobCodesAndTransFromTA04F = getDistinctLobCodesAndTransFromTA04F();

			table.addCSCHeaderCell("MARKET SEGMENT", table.subHeading, 1, 1);
			// T0103 - get lob from getData()
			String lineOfBusiness = getData().getLineOfBusiness();
			if (!HighValueHandler.isAllAsterisks(lineOfBusiness)) {

				table.addCSCCell(getSpecificLOBTrans(lineOfBusiness));

			} else if (!DistinctLobCodesAndTransFromTA04F.isEmpty()) {
				Hashtable<String, String> h = DistinctLobCodesAndTransFromTA04F;
				Enumeration<String> e = h.keys();

				if ((h.size() == 1)
				        && HighValueHandler.isAllAsterisks((h.keys()
				                .nextElement()))) {

					table
					        .addCSCCell("There are no specific Lines of Business defined for this plan.");

				} else {
					StringBuffer sb = new StringBuffer();

					while (e.hasMoreElements()) {
						String key = e.nextElement();
						String value = h.get(key);

						if (HighValueHandler.isAllAsterisks(key)) {
							key = "***";
						}

						sb.append(key + "-" + value + "\n");

					}
					table.addCSCCell(sb.toString());
				}

			} else {

				table
				        .addCSCCell("There are no specific Lines of Business defined for this plan.");

			}
			return table.getCSCTable();
	

	}

	/**
	 * Constructor AnnuitySummaryContent
	 */

	public AnnuitySummaryContent() {

		super();

	}

	/**
	 * Method displayChargesNFees
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayChargesNFees(Hashtable hash) throws SummaryException ,Exception{

	

			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("SURRENDER PENALTY METHODS",
			        table.subHeading, 1, 1);
			table.addCSCCell("The following options are available:", 1, 1);

			table.addInfoCell((Hashtable) hash.get("SUR_PNLTY_METHOD"));

			table.addCSCHeaderCell("ADMINISTRATIVE AND SALES CHARGE METHODS",
			        table.subHeading, 1, 1);
			table
			        .addCSCCell(
			                "Administrative Charges and Sales Charges are assessed against the value of the cumulative premiums paid to date on a one-time or periodic basis. Options A,C and E are deducted at full surrender also.",
			                1, 1);

			table.addCSCHeaderCell("ADMINISTRATIVE AND SALES FEE TIMING",
			        table.subHeading, 1, 1);
			table.addCSCCell(
			        "The options available for assessing the charges are:", 1,
			        1);

			table.addInfoCell((Hashtable) hash.get("ADMIN_SLS_FEE_TMNG"));

			table.addCSCHeaderCell("CHARGE OPTIONS", table.subHeading, 1, 1);
			table.addCSCCell(
			        "Administrative Charges and Sales Charges options are:", 1,
			        1);

			table.addInfoCell((Hashtable) hash.get("CHARGE_INDICATOR"));

			table.addCSCHeaderCell(
			        "CUMULATIVE PREMIUM AND DURATION PREMIUM INDICATORS",
			        table.subHeading, 1, 1);
			table
			        .addCSCCell(
			                "The Cumulative Premium and Duration Premium Indicators denote if the Cumulative Premium to Date and Duration is simple or ratchet banded.The options available are:",
			                1, 1);

			table.addInfoCell((Hashtable) hash.get("CUM_PREM_IND"));

			System.gc();
			return table.getCSCTable();


	}

	/**
	 * Method displayGeneralContInfo
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayGeneralContInfo(Hashtable hash) throws SummaryException,Exception {

	

			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("AGE DEFINITION CODE", table.subHeading, 1,
			        1);
			table.addCSCCell("The options available for age calculation are:",
			        1, 1);

			table.addInfoCell((Hashtable) hash.get("AGE_DEF_CODE"));

			table.addCSCHeaderCell("AGE DEFINITION TIMING CODE",
			        table.subHeading, 1, 1);
			table
			        .addCSCCell(
			                "The options available for the timing of the age calculation are:",
			                1, 1);

			table.addInfoCell((Hashtable) hash.get("AGE_DEF_TIMING_CDE"));

			table.addCSCHeaderCell("ANNUAL STATEMENT TYPE", table.subHeading,
			        1, 1);
			table
			        .addCSCCell(
			                "The Annual Statement type determines when (Anniversary or Calendar), at what frequency (Annual,Semiannual,or Quarterly) and the start date (process date or effective date) Annual Statements are to be extracted. the options available are:",
			                1, 1);

			table.addInfoCell((Hashtable) hash.get("ANN_STATE_TYPE"));

			return table.getCSCTable();

	
	}

	/**
	 * Method displayLoanInfo
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayLoanInfo(Hashtable hash) throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("ADVANCE/ARREARS INDICATOR",
			        table.subHeading, 1, 1);
			table
			        .addCSCCell(
			                "Loan Interest Capitalization is performed on the contract anniversary date. The options available are :",
			                1, 1);

			table.addInfoCell((Hashtable) hash.get("ADV_ARR_IND"));

			table.addCSCHeaderCell("COLLATERAL INTEREST CREDITING FREQUENCY",
			        table.subHeading, 1, 1);
			table
			        .addCSCCell(
			                "Collateral Interest Crediting is credited  annually, on the contract anniversary. Collateral Interest crediting also occurs at the time of full loan repayment, full surrender, and death",
			                1, 1);

			table.addCSCCell("");
			table.addCSCCell("");

			System.gc();
			return table.getCSCTable();
	

	}

	/**
	 * Method displayRidersAndBenefits
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayRidersAndBenefits() throws SummaryException,Exception {

		table = new CSCRtfTable(2);


			table.addCSCHeaderCell("RIDERS AND BENEFITS AVAILABLE",
			        table.subHeading, 1, 1);
			Vector<Row> rows = getTH01HRows();

			if ((rows == null) || rows.isEmpty()) {
				table
				        .addCSCCell("There are no Riders or Benefits Available with this Plan.");
			} else {
				table
				        .addCSCCell("The Riders and Benefits allowed on this plan :");

				Vector distinctDate = getDistinctEffDatesFromTH01HRows(rows);

				Vector<Row> rowsForEffDate = null;

				if (distinctDate != null) {
					Hashtable hccRiderValues_h01 = getAllowablevalues(
					        "HCC_RIDER_TYPE", "TH01H");
					for (int i = 0; i < distinctDate.size(); i++) {
						// rpy start 07/26/2002 3:07:46 PM spr HCC 54
						rowsForEffDate = getDistinctTH01HRows(
						        (String) distinctDate.get(i), rows);
						// rpy end 07/26/2002 3:07:46 PM spr HCC 54
						if ((rowsForEffDate != null)
						       && !rowsForEffDate.isEmpty()) {
							String effDate = (String) distinctDate.get(i);

							table.addCSCCell("EFFECTIVE DATE");
							table.addCSCCell(formatDate(effDate));

							Row row = null;

							for (int j = 0; j < rowsForEffDate.size(); j++) {
								row = rowsForEffDate.get(j);

								table.addCSCCell(getCodeTrans(
								        hccRiderValues_h01, row
								                .getValueOf(FieldNames.TH01H_HCC_RIDER_TYPE)), 1, 2);
							}

							table.addCSCCell("");
							table.addCSCCell("");

						}
					}
				}
			} // end of else
	
		return table.getCSCTable();
	}

	public Table displayAllocationModels() throws Exception {

	
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("ALLOCATION MODELS", table.subHeading, 1, 1);
			table.addCSCCell("");

			Hashtable trxCodeTrans = getAllowablevalues("TRANSACTION_CODE",
			        "TW64X");
			Hashtable allocTypeTrans = getAllowablevalues("ALLOC_TYPE", "TW66X");

			// get all W64 and W66 info in one query
			Vector<HashMap> rows = getW64andW66(get_asOfDate());
			if (rows == null || rows.size() == 0) {
				addNoneMsg(table,
				        "There are no allocation models for this plan.");
			} else {
				Iterator<HashMap> it = rows.iterator();
				String curKey = "";
				while (it.hasNext()) {
					HashMap map = it.next();
					String trxCode = (String) map.get("TRANSACTION_CODE");
					String effDate = (String) map.get("EFFECTIVE_DATE");
					String modelCode = (String) map.get("MODEL_CODE");
					String modelName = (String) map.get("MODEL_NAME");
					String fundNum = (String) map.get("FUND_NUMBER");
					String allocType = (String) map.get("ALLOC_TYPE");
					String allocPct = (String) map.get("ALLOC_PCT");

					String key = trxCode + effDate + modelCode;
					if (!key.equals(curKey)) {
						// new 64 key
						curKey = key;

						table.addCSCCell("MODEL CODE");
						table.addCSCCell(modelCode);

						table.addCSCCell("MODEL NAME");
						table.addCSCCell(modelName);

						table.addCSCCell("EFFECTIVE DATE");
						table.addCSCCell(effDate);

						table.addCSCCell("TRANSACTION");
						table.addCSCCell(getCodeTrans(trxCodeTrans, trxCode));

						table.addCSCCell(" ");
						table.addCSCCell(" ");
					}

					// mow the W66 fields
					table.addCSCCell("FUND");
					String fundName = translateFundName(fundNum);
					table.addCSCCell(fundNum + " - " + fundName);

					table.addCSCCell("ALLOCATION TYPE");
					table.addCSCCell(getCodeTrans(allocTypeTrans, allocType));

					table.addCSCCell("ALLOCATION PERCENT");
					table.addCSCCell(allocPct);

					table.addCSCCell(" ");
					table.addCSCCell(" ");
				}
			}

			return table.getCSCTable();
	
	}

	public Table displayMVA() throws SummaryException ,Exception{

	
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("MVA", table.subHeading, 1, 1);
			table.addCSCCell("");

			Vector<Row> T0D4XRows = getT0D4XRows(get_asOfDate());

			if ((T0D4XRows == null) || T0D4XRows.isEmpty()) {
				addNoneMsg(table, "There is no MVA information for this plan");
			} else {
				Hashtable stateTrans = getAllowablevalues("STATE_CODE", "T0D4X");
				Hashtable trxTrans = getAllowablevalues("TRANSACTION_CODE",
				        "T0D4X");
				Hashtable mvaIndTrans = getAllowablevalues("MVA_IND", "T0D4X");
				Hashtable calcTypeTrans = getAllowablevalues(
				        "CALCULATION_TYPE", "T0D4X");
				Hashtable rateMethodTrans = getAllowablevalues("RATE_METHOD",
				        "T0D4X");
				Hashtable rateTypeTrans = getAllowablevalues("RATE_TYPE",
				        "T0D4X");
				Hashtable cdscTrans = getAllowablevalues("INCLUDE_CDSC",
				        "T0D4X");
				Hashtable feeTrans = getAllowablevalues("INCLUDE_FEE", "T0D4X");
				Hashtable taxTrans = getAllowablevalues("INCLUDE_TAX", "T0D4X");

				for (int i = 0; i < T0D4XRows.size(); i++) {
					Row row = T0D4XRows.get(i);
					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(row.getValueOf(FieldNames.T0D4X_EFFECTIVE_DATE)));
					table.addCSCCell("STATE");
					table.addCSCCell(getCodeTrans(stateTrans, row
					        .getValueOf(FieldNames.T0D4X_STATE_CODE)));
					table.addCSCCell("FUND");
					String fundName = translateFundName(row.getValueOf(FieldNames.T0D4X_FUND_NUMBER));
					table.addCSCCell(row.getValueOf(FieldNames.T0D4X_FUND_NUMBER) + " - " + fundName);
					table.addCSCCell("TRANSACTION CODE");
					table.addCSCCell(getCodeTrans(trxTrans, row.getValueOf(FieldNames.T0D4X_TRX_CODE)));
					table.addCSCCell("MVA INDICATOR");
					table
					        .addCSCCell(getCodeTrans(mvaIndTrans, row
					                .getValueOf(FieldNames.T0D4X_MVA_IND)));
					table.addCSCCell("CALCULATION TYPE");
					table.addCSCCell(getCodeTrans(calcTypeTrans, row
					        .getValueOf(FieldNames.T0D4X_CALC_TYPE)));
					table.addCSCCell("RATE BASIS ADJUSTMENT");
					table.addCSCCell(row.getValueOf(FieldNames.T0D4X_RATE_BASIS_ADJ));
					table.addCSCCell("RATE METHOD");
					table.addCSCCell(getCodeTrans(rateMethodTrans, row
					        .getValueOf(FieldNames.T0D4X_RATE_METHOD)));
					table.addCSCCell("RATE TYPE");
					table.addCSCCell(getCodeTrans(rateTypeTrans, row
					        .getValueOf(FieldNames.T0D4X_RATE_TYPE)));
					table.addCSCCell("MARKET VALUE FACTOR ADJUSTMENT");
					table.addCSCCell(row.getValueOf(FieldNames.T0D4X_MKT_VAL_FACT_ADJ));
					table.addCSCCell("INCLUDE CDSC");
					table.addCSCCell(getCodeTrans(cdscTrans, row
					        .getValueOf(FieldNames.T0D4X_INCLUDE_CDSC)));
					table.addCSCCell("INCLUDE FEES");
					table
					        .addCSCCell(getCodeTrans(feeTrans, row
					                .getValueOf(FieldNames.T0D4X_INCLUDE_FEE)));
					table.addCSCCell("INCLUDE TAX");
					table
					        .addCSCCell(getCodeTrans(taxTrans, row
					                .getValueOf(FieldNames.T0D4X_INCLUDE_TAX)));
					table
					        .addCSCCell("INCLUDE ANY FEE CORRIDOR IN THE MVA CALCULATION");
					table.addCSCCell(row.getValueOf(FieldNames.T0D4X_FREE_CORRIDOR));
					table.addCSCCell("GUARANTEE SURRENDER VALUE");
					table.addCSCCell(row.getValueOf(FieldNames.T0D4X_GUAR_SURR_VAL));
					table.addCSCCell("MVA FLOOR RATE");
					table.addCSCCell(row.getValueOf(FieldNames.T0D4X_MVA_FLOOR_RATE) + "%");
					table.addCSCCell(" ");
					table.addCSCCell(" ");
				}
			}
			return table.getCSCTable();
	
	}

	public Table displayEquityIndex() throws SummaryException ,Exception{

	
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("Equity Index", table.subHeading, 1, 1);
			table.addCSCCell("");

			Vector<Row> T0C8XRows = getT0C8XRows(get_asOfDate());

			if ((T0C8XRows == null) || T0C8XRows.isEmpty()) {
				addNoneMsg(table,
				        "There is no Equity Index information for this plan");
			} else {
				Hashtable trxTrans = getAllowablevalues("TRANSACTION_CODE",
				        "T0C8X");
				Hashtable lobTrans = getAllowablevalues("LOB_CODE", "TW04X");
				Hashtable stateTrans = getAllowablevalues("ISSUE_STATE",
				        "T0C8X");
				Hashtable lockInTrans = getAllowablevalues("LOCK_IN_METHOD",
				        "T0C8X");
				Hashtable valuationTrans = getAllowablevalues("VALUATION_TYPE",
				        "T0C8X");
				Hashtable asianTrans = getAllowablevalues("ASIAN_PERD_IND",
				        "T0C8X");
				Hashtable renewalTrans = getAllowablevalues("RENEWAL_IND",
				        "T0C8X");
				Hashtable discountTrans = getAllowablevalues("DISCOUNT_MTHD",
				        "T0C8X");

				for (int i = 0; i < T0C8XRows.size(); i++) {
					Row row = T0C8XRows.get(i);
					table.addCSCCell("EQUITY INDEX FUND");
					String fundName = translateFundName(row.getValueOf(FieldNames.T0C8X_FUND_NUMBER));
					table.addCSCCell(row.getValueOf(FieldNames.T0C8X_FUND_NUMBER) + " - " + fundName);
					table.addCSCCell("TRANSACTION CODE");
					table.addCSCCell(getCodeTrans(trxTrans, row.getValueOf(FieldNames.T0C8X_TRX_CODE)));
					table.addCSCCell("LINE OF BUSINESS");
					table.addCSCCell(getCodeTrans(lobTrans, row.getValueOf(FieldNames.T0C8X_LOB_CODE)));
					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(row.getValueOf(FieldNames.T0C8X_EFFECTIVE_DATE)));
					table.addCSCCell("ISSUE STATE");
					table.addCSCCell(getCodeTrans(stateTrans, row
					        .getValueOf(FieldNames.T0C8X_STATE_CODE)));
					table.addCSCCell("THRESHOLD AMOUNT");
					table.addCSCCell(SummaryUtils.toCurrency(row
					        .getValueOf(FieldNames.T0C8X_THRESHOLD_AMT)));
					table.addCSCCell("TIMING PERIOD");
					table.addCSCCell(row.getValueOf(FieldNames.T0C8X_INVST_TIM_PERD));
					table.addCSCCell("INITIAL HOLD FUND");
					fundName = translateFundName(row.getValueOf(FieldNames.T0C8X_INITIAL_HOLD_FUND));
					table.addCSCCell(row.getValueOf(FieldNames.T0C8X_INITIAL_HOLD_FUND) + " - "
					        + fundName);
					table.addCSCCell("INVESTMENT DAY");
					table.addCSCCell(row.getValueOf(FieldNames.T0C8X_INVST_DAY));

					table.addCSCCell("INVESTMENT DATE(S)");
					StringBuffer idsb = new StringBuffer();
					String tmp = row.getValueOf(FieldNames.T0C8X_INVST_DD_1).trim();
					if (tmp.equals("L"))
						tmp = "Last Day";
					idsb.append(tmp);
					tmp = row.getValueOf(FieldNames.T0C8X_INVST_DD_2).trim();
					if (tmp.equals("L"))
						tmp = "Last Day";
					if (tmp.length() > 0) {
						idsb.append(", ").append(tmp);
						tmp = row.getValueOf(FieldNames.T0C8X_INVST_DD_3).trim();
						if (tmp.equals("L"))
							tmp = "Last Day";
						if (tmp.length() > 0) {
							idsb.append(", ").append(tmp);
						}
					}
					table.addCSCCell(idsb.toString());

					table.addCSCCell("GUARANTEED PARTICIPATION RATE");
					table.addCSCCell(row.getValueOf(FieldNames.T0C8X_GUAR_PARTIC_RATE));
					table.addCSCCell("GUARANTEED INTEREST RATE");
					table.addCSCCell(row.getValueOf(FieldNames.T0C8X_GUAR_INT_RATE));
					table.addCSCCell("LEAP YEAR DAYS");
					table.addCSCCell(row.getValueOf(FieldNames.T0C8X_LEAP_YEAR_DAYS));
					table.addCSCCell("LOCK-IN METHOD");
					table.addCSCCell(getCodeTrans(lockInTrans, row
					        .getValueOf(FieldNames.T0C8X_LOCK_IN_METHOD)));
					table.addCSCCell("LOCK-IN PERCENT");
					table.addCSCCell(row.getValueOf(FieldNames.T0C8X_LOCK_IN_PCT) + "%");
					table.addCSCCell("VALUATION TYPE");
					table.addCSCCell(getCodeTrans(valuationTrans, row
					        .getValueOf(FieldNames.T0C8X_VALUATION_TYPE)));
					table.addCSCCell("INVESTMENT TERM LENGTH");
					table.addCSCCell(row.getValueOf(FieldNames.T0C8X_INVST_TERM_LEN));
					table.addCSCCell("ASIAN PERIOD INDICATOR");
					table.addCSCCell(getCodeTrans(asianTrans, row
					        .getValueOf(FieldNames.T0C8X_ASIAN_PERD_IND)));
					table.addCSCCell("ASIAN PERIOD");
					table.addCSCCell(row.getValueOf(FieldNames.T0C8X_ASIAN_PERD));
					table.addCSCCell("RENEWAL INDICATOR");
					table.addCSCCell(getCodeTrans(renewalTrans, row
					        .getValueOf(FieldNames.T0C8X_RENEWAL_IND)));
					table.addCSCCell("RENEWAL HOLD FUND");
					fundName = translateFundName(row.getValueOf(FieldNames.T0C8X_RENEWAL_HOLD_FUND));
					table.addCSCCell(row.getValueOf(FieldNames.T0C8X_RENEWAL_HOLD_FUND) + " - "
					        + fundName);
					table.addCSCCell("DISCOUNT METHOD");
					table.addCSCCell(getCodeTrans(discountTrans, row
					        .getValueOf(FieldNames.T0C8X_DISCOUNT_MTHD)));
					table.addCSCCell("DEATH BENEFIT CALCLATION METHOD");
					table.addCSCCell(row.getValueOf(FieldNames.T0C8X_DTH_BEN_CALC_MTHD));
					table
					        .addCSCCell("RENEWAL PARTICIPAION RATE SELECTION INDICATOR");
					table.addCSCCell(getCodeTrans(renewalTrans, row
					        .getValueOf(FieldNames.T0C8X_REN_PAR_RT_SEL_IND)));
					table.addCSCCell(" ");
					table.addCSCCell(" ");
				}
			}
			return table.getCSCTable();
	
	}

//	public Table displayPayoutPlans() throws SummaryException {
//
//		try {
//			table = new CSCRtfTable(2);
//
//			table.addCSCHeaderCell("Payout Plans", table.subHeading, 1, 1);
//			table.addCSCCell("");
//
//			Vector TW07XRows = getTW07XRows(get_asOfDate());
//
//			if ((TW07XRows == null) || TW07XRows.isEmpty()) {
//				addNoneMsg(table,
//				        "There are no payout plans defined for this plan");
//			} else {
//				for (int i = 0; i < TW07XRows.size(); i++) {
//					Row row = (Row) TW07XRows.get(i);
//					table.addCSCCell("EFFECTIVE DATE");
//					table.addCSCCell(formatDate(row.getValueOf(FieldNames.TW07X_EFFECTIVE_DATE)));
//					table.addCSCCell("PAYOUT PLAN");
//					table.addCSCCell(row.getValueOf(FieldNames.TW07X_PLAN_CODE));
//					table.addCSCCell(" ");
//					table.addCSCCell(" ");
//				}
//			}
//			return table.getCSCTable();
//		} catch (Exception e) {
//			throw WrapperException.wrap(e);
//		}
//	}

	private void addNoneMsg(CSCRtfTable table, String msg) throws Exception{
	
			table.addCSCCell((msg == null) ? " " : msg);
			table.addCSCCell(" ");
			table.addCSCCell(" ");
			table.addCSCCell(" ");
	
	}

	private String translateFundName(String fundNum) throws Exception{
		String fundName = "";

		// T009X has fund name
		Row row09 = getT009XRow(fundNum);
		if (row09 != null)
			fundName = row09.getValueOf(FieldNames.T009X_FUND_NAME);

		return fundName;
	}

} // end of class

