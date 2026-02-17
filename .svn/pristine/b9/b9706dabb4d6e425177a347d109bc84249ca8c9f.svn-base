/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Vector;


import com.csc.fsg.life.pw.web.actions.plansummary.utils.SummaryUtils;
import com.csc.fsg.life.pw.web.actions.plansummary.utils.ULUtils;
import com.csc.fsg.life.pw.web.io.*;

import com.csc.fsg.life.pw.web.utils.HighValueHandler;
import com.lowagie.text.Chunk;
import com.lowagie.text.Font;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Table;

/* Modifications: T0103, T0091, WMABASEIXI-4575 */

/**
 * Class ULSummaryContent
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULSummaryContent extends ULUtils {

	private Vector<String> fixedFundNumbers = null;

	private CSCRtfTable table = null;

	private Vector<Row> t033ERows = new Vector<Row>();

	/**
	 * Method displayFixedAccounts
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayFixedAccounts() throws SummaryException,Exception {

	

			if (fixedFundNumbers == null) {
				fixedFundNumbers = new Vector<String>();
			}

			table = new CSCRtfTable(2);
			Hashtable issueStateValues_25 = getAllowablevalues("ISSUE_STATE",
			        "T025X");
			Hashtable issueStateValues_26 = getAllowablevalues("ISSUE_STATE",
			        "T026X");
			if (fixedFundNumbers.size() > 0) {
				String fundNumber = null;
				Vector<Row> t024xRows = getT024XRowsFor25();
				Vector<Row> t025xRows = getT025XRows();
				Vector<Row> t026xRows = getT026XRows();

				Vector<Row> temp25Rows = null;

				Vector<Row> final25Rows = null;

				table
				        .addCSCHeaderCell("FIXED ACCOUNTS", table.subHeading,
				                1, 2);

				for (int i = 0; i < fixedFundNumbers.size(); i++) {

					fundNumber = fixedFundNumbers.get(i);
					// table.addCSCHeaderCell("FIXED
					// ACCOUNTS",table.subHeading,1,2);
					table.addCSCCell("", 1, 2);
					table.addCSCCell(getFundName(fundNumber), 1, 2);

					Row t024xRow = null;
					String tableSubset = null;

					Row t025xRow = null;
					String declRateGuarType = null;
					String declRateGuarMonths = null;
					String subset = null;

					if (t024xRows != null) {
						for (int j = 0; j < t024xRows.size(); j++) {
							t024xRow = t024xRows.get(j);

							if (!t024xRow.getValueOf(FieldNames.T024X_FUND_NUMBER).equals(fundNumber)) {
								continue;
							}

							declRateGuarType = t024xRow.getValueOf(FieldNames.T024X_GUARANTEE_TYPE);
							declRateGuarMonths = t024xRow
							        .getValueOf(FieldNames.T024X_GUARANTEE_DURATION);
							subset = t024xRow.getValueOf(FieldNames.T024X_GUAR_INT_RT_TBL);

							tableSubset = t024xRow.getValueOf(FieldNames.T024X_DCLR_INT_RT_TBL);
							temp25Rows = new Vector<Row>();

							for (int k = 0; k < t025xRows.size(); k++) {
								t025xRow = t025xRows.get(k);
								if (t025xRow.getTableSubset().equals(
								        tableSubset)) {
									temp25Rows.add(t025xRow);
								}

							}

							if (temp25Rows.size() > 0) {
								final25Rows = SummaryUtils
								        .filterTable25OnStates(temp25Rows,
								                get_declIntRateEffDate());
							}
							temp25Rows = null;

							if ((final25Rows != null)
							        && (final25Rows.size() > 0)) {
								table.addCSCCell("", 1, 2);
								table.addCSCHeaderCell(
								        "DECLARED INTEREST RATE",
								        table.subHeading, 1, 2);

								for (int k = 0; k < final25Rows.size(); k++) {
									t025xRow = final25Rows.get(k);

									table.addCSCCell("ISSUE STATE");
									table.addCSCCell(getCodeTrans(
									        issueStateValues_25, t025xRow
									                .getValueOf(FieldNames.T025X_ISSUE_STATE)));
									table
									        .addCSCCell("RECEIPT PERIOD START DATE");
									table.addCSCCell(formatDate(t025xRow
									        .getValueOf(FieldNames.T025X_RCPT_PERD_STRT_DT)));
									table
									        .addCSCCell("INTEREST RATE EFFECTIVE DATE");
									table.addCSCCell(formatDate(t025xRow
									        .getValueOf(FieldNames.T025X_INT_RT_EFF_DT)));
									table.addCSCCell("DECLARED INTEREST RATE");
									table
									        .addCSCCell(t025xRow
									                .getValueOf(FieldNames.T025X_INTEREST_RATE));
									table.addCSCCell("");
									table.addCSCCell("");

								}
							}
							final25Rows = null;
						}
					}

					if (subset != null) {

						table.addCSCHeaderCell("GUARANTEED INTEREST RATE",
						        table.subHeading, 1, 2);

						Row t026xRow = null;

						if (t026xRows != null) {
							for (int ik = 0; ik < t026xRows.size(); ik++) {

								t026xRow = t026xRows.get(ik);
								if (!t026xRow.getTableSubset().equals(subset)) {
									continue;
								}

								table.addCSCCell("ISSUE STATE");
								table.addCSCCell(getCodeTrans(
								        issueStateValues_26, t026xRow
								                .getValueOf(FieldNames.T026X_ISSUE_STATE)));
								table.addCSCCell("RATE EFFECTIVE DATE");
								table.addCSCCell(formatDate(t026xRow
								        .getValueOf(FieldNames.T026X_EFFECTIVE_DATE)));
								table.addCSCCell("DURATION");
								table.addCSCCell(t026xRow.getValueOf(FieldNames.T026X_MAXIMUM_DURATION));
								table.addCSCCell("RATE");
								table.addCSCCell(t026xRow.getValueOf(FieldNames.T026X_GUAR_INT_RT));
								table.addCSCCell("");
								table.addCSCCell("");

							}
						}
					}
				}
			} else {
				table
				        .addCSCHeaderCell("Fixed Accounts", table.subHeading,
				                1, 2);
				table
				        .addCSCCell(
				                "There are no fixed funds allowed for this plan.",
				                1, 2);

			}

			return table.getCSCTable();
	

	} // end of method

	/**
	 * Method displayLoanIncCalc
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayLoanIncCalc() throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);
			Vector<Row> t038XRows = getT038XRows();
			Hashtable adArrIndValues_38 = getAllowablevalues("ADV_ARR_IND",
			        "T038X");
			if ((t038XRows != null) && !t038XRows.isEmpty()) {

				table.addCSCCell("Loans are allowed on this plan");
				table
				        .addCSCCell("The basis for the loan interest calculation:");

				Row t038xRow = null;

				for (int i = 0; i < t038XRows.size(); i++) {

					t038xRow = t038XRows.get(i);
					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(t038xRow.getValueOf(FieldNames.T038X_EFFECTIVE_DATE)));
					table.addCSCCell("BASIS");
					table.addCSCCell(getCodeTrans(adArrIndValues_38, t038xRow
					        .getValueOf(FieldNames.T038X_ADV_ARR_IND)));
				}
			} else {
				table.addCSCCell("Loans are not allowed on this plan.");
				table.addCSCCell("");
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

		return displayRates(true);
	}

	/**
	 * Method displayCollLoanIntRates
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayCollLoanIntRates() throws SummaryException,Exception {

		return displayRates(false);
	}

	private Table displayRates(boolean loanLimits) throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);
			Vector<Row> final25Rows = null;
			Vector<Row> t025xRows = getT025XRows();
			Row t025xRow = null;
			String fundNumberTrans = null;
			String fundNumber = null;

			Vector<String> distinct38Subsets = get24SubsetsFrom38(loanLimits);

			if (loanLimits) {
				table.addCSCHeaderCell("LOAN INTEREST RATES", table.subHeading,
				        1, 2);

			} else {
				table.addCSCHeaderCell("COLLATERAL INTEREST RATES",
				        table.subHeading, 1, 2);
			}

			if (loanLimits) {
				fundNumber = getLoanAccFundNumberfromT010XRows();
			} else {
				fundNumber = getLoanCollFundNumberfromT010XRows();
			}
			Hashtable fundNumValues_10 = getAllowablevalues("FUND_NUMBER",
			        "T010X");
			if (fundNumber != null) {
				fundNumberTrans = getCodeTrans(fundNumValues_10, fundNumber
				        .trim());

				Vector<String> distinct25Subsets = get25SubsetsFrom24(loanLimits,
				        distinct38Subsets, fundNumber);

				if (loanLimits) {
					table.addCSCCell("Loan Interest Rate", 1, 2);
				} else {
					table.addCSCCell("Collateral Interest Rate", 1, 2);
				}

				final25Rows = getFinal25Rows(t025xRows, distinct25Subsets);
				Hashtable issueStateValues_25 = getAllowablevalues(
				        "ISSUE_STATE", "T025X");
				if ((final25Rows != null) && (final25Rows.size() > 0)) {
					for (int k = 0; k < final25Rows.size(); k++) {
						t025xRow = final25Rows.get(k);
						table.addCSCCell("FUND NAME");
						table.addCSCCell(fundNumberTrans);
						table.addCSCCell("ISSUE STATE");
						table.addCSCCell(getCodeTrans(issueStateValues_25,
						        t025xRow.getValueOf(FieldNames.T025X_ISSUE_STATE)));
						table.addCSCCell("RECEIPT PERIOD START DATE");
						table.addCSCCell(formatDate(t025xRow
						        .getValueOf(FieldNames.T025X_RCPT_PERD_STRT_DT)));
						table.addCSCCell("EFFECTIVE DATE");
						table.addCSCCell(formatDate(t025xRow.getValueOf(FieldNames.T025X_INT_RT_EFF_DT)));
						table.addCSCCell("LOAN INTEREST RATE");
						table.addCSCCell(t025xRow.getValueOf(FieldNames.T025X_INTEREST_RATE));
						table.addCSCCell("");
						table.addCSCCell("");

					}
				}
			} // end of not null
			else {
				table.addCSCCell("No Interest Rates available");
				table.addCSCCell("");
			}
	
		return table.getCSCTable();

	}

	Vector _T038XRows = null;

	/**
	 * Method displayLoanLimits
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayLoanLimits() throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);
			Vector<Row> t039XRows = getT039XRows();

			if ((t039XRows != null) && !t039XRows.isEmpty()) {
				table.addCSCHeaderCell("LOAN LIMITS", table.subHeading, 1, 1);
				table
				        .addCSCCell("The following loan limits are defined in the Loan Limits Business Rules(T039X).");

				Row t039xRow = null;
				Hashtable minDefCodeValues_39 = getAllowablevalues(
				        "MIN_DEFINITION_CDE", "T039X");
				for (int i = 0; i < t039XRows.size(); i++) {

					t039xRow = t039XRows.get(i);

					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(t039xRow.getValueOf(FieldNames.T039X_EFFECTIVE_DATE)));
					table.addCSCCell("MAXIMUM DURATION");
					table.addCSCCell(t039xRow.getValueOf(FieldNames.T039X_MAXIMUM_DURATION));
					table.addCSCCell("MAXIMUM NUMBER OF LOANS");
					table.addCSCCell(t039xRow.getValueOf(FieldNames.T039X_MAXIMUM_LOANS));
					table.addCSCCell("MINIMUM LOAN AMOUNT");
					table.addCSCCell(SummaryUtils.mulAndCurr(t039xRow
					        .getValueOf(FieldNames.T039X_MINIMUM_LOAN_AMT), 1));
					table.addCSCCell("MINIMUM LOAN PERCENT OF CASH VALUE");
					table.addCSCCell(t039xRow.getValueOf(FieldNames.T039X_MIN_PRCNT_CASH_VAL) + "%");
					table.addCSCCell("MINIMUM DEFINITION");
					table.addCSCCell(getCodeTrans(minDefCodeValues_39, t039xRow
					        .getValueOf(FieldNames.T039X_MIN_DEFINITION_CDE)));
					table.addCSCCell("CASH VALUE REMAINING");
					table.addCSCCell(SummaryUtils.mulAndCurr(t039xRow
					        .getValueOf(FieldNames.T039X_REMAIN_CASH_VALUE), 1));
					table.addCSCCell("MINIMUM CEILING PERCENT");
					table.addCSCCell(t039xRow.getValueOf(FieldNames.T039X_MIN_CEILING_PRCNT) + "%");
					table.addCSCCell("MAXIMUM CEILING PERCENT");
					table.addCSCCell(t039xRow.getValueOf(FieldNames.T039X_MAX_CEILING_PRCNT) + "%");
					table.addCSCCell("");
					table.addCSCCell("");

				}
			} else {
				table.addCSCHeaderCell("LOAN LIMITS", table.subHeading, 1, 1);
				table.addCSCCell("There are no Loan Limits for this plan");
			}
		
		return table.getCSCTable();
	}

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
						if (fundInfo!=null && (getCodeTrans(fundTypeValues_9, fundInfo) != fundInfo)) {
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
						if (fundInfo!=null && (getCodeTrans(fundStatusValues_9, fundInfo) != fundInfo)) {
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

						if (fundInfo!=null && (getFundInfo(fundNumber, "getNewBusTermDt") != null)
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
						if (fundInfo!=null && (getCodeTrans(rebalIndValues_9, fundInfo) != fundInfo)) {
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
	 * Method displayTargets
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayTargets() throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("SURRENDER TARGET", table.subHeading1, 1, 1);

			if (getTableSubsetForVar("052", 'O') == null) {
				table
				        .addCSCCell("There are no surrender targets for this plan.");

			} else {
				table
				        .addCSCCell("There are surrender targets for this plan. Refer to the Target Specifications Business Rules(T052E), Subset "
				                + getTableSubsetForVar("052", 'O'));

			}

			table.addCSCHeaderCell("MINIMUM PAYMENT TARGET", table.subHeading1,
			        1, 1);

			if (getTableSubsetForVar("052", 'M') == null) {
				table
				        .addCSCCell("There are no minimum payment targets for this plan.");

			} else {
				table
				        .addCSCCell("There are minimum payment targets for this plan. Refer to the Target Specifications Business Rules(T052E), subset "
				                + getTableSubsetForVar("052", 'M'));

			}

			table.addCSCHeaderCell("PAYMENT LOAD TARGET", table.subHeading1, 1,
			        1);

			if (getTableSubsetForVar("052", 'P') == null) {
				table
				        .addCSCCell("There are no payment load targets for this plan.");
			} else {
				table
				        .addCSCCell("There are payment load targets for this plan. Refer to the Target Specifications Business Rules(T052E), subset  "
				                + getTableSubsetForVar("052", 'P'));
			}

			table.addCSCHeaderCell("COMMISSION LOAD TARGET", table.subHeading1,
			        1, 1);

			if (getTableSubsetForVar("052", 'N') == null) {
				table
				        .addCSCCell("There are no commission load targets for this plan.");

			} else {
				table
				        .addCSCCell("There are commission load targets for this plan. Refer to the Target Specifications Business Rules(T052E), subset "
				                + getTableSubsetForVar("052", 'N'));

			}
			table.addCSCCell("", 1, 2);

		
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

			Hashtable uwBasisValues_19 = getAllowablevalues(
			        "UNDERWRITING_BASIS", "T019E");
			Hashtable trCodeValues_19 = getAllowablevalues("TRANSACTION_CODE",
			        "T019E");
			Hashtable sexCodeValues_19 = getAllowablevalues("SEX_CODE", "T019E");
			Hashtable rollCodeValues_19 = getAllowablevalues("ROLLOVER_IND",
			        "T019E");
			Hashtable memoCodeValues_19 = getAllowablevalues("MEMO_CODE",
			        "T019E");

			Hashtable uwBasisValues_20 = getAllowablevalues(
			        "UNDERWRITING_BASIS", "T020E");
			Hashtable trCodeValues_20 = getAllowablevalues("TRANSACTION_CODE",
			        "T020E");
			Hashtable sexCodeValues_20 = getAllowablevalues("SEX_CODE", "T020E");
			Hashtable rollCodeValues_20 = getAllowablevalues("ROLLOVER_IND",
			        "T020E");
			Hashtable memoCodeValues_20 = getAllowablevalues("MEMO_CODE",
			        "T020E");

			boolean ntA = false, tA = false;
			boolean ntS = false, tS = false;

			if ((getT019ERows('A') != null) && !getT019ERows('A').isEmpty()) {
				ntA = true;
			}
			if ((getT020ERows('A') != null) && !getT020ERows('A').isEmpty()) {
				tA = true;
			}
			if ((getT019ERows('S') != null) && !getT019ERows('S').isEmpty()) {
				ntS = true;
			}
			if ((getT020ERows('S') != null) && !getT020ERows('S').isEmpty()) {
				tS = true;
			}

			if ((ntA == false) && (ntS == false) && (tA == false)
			        && (tS == false)) {
				table.addCSCHeaderCell("PAYMENT LOADS", table.subHeading, 1, 1);
				table.addCSCCell("There are no payment loads for this plan.");
				table.addCSCCell("", 1, 2);

			} else {
				table.addCSCHeaderCell("PAYMENT LOADS", table.subHeading, 1, 1);
				table
				        .addCSCCell("There are payment loads for this plan as defined below:");
				if (ntA || ntS) {
					Row t019eRow = null;

					table.addCSCHeaderCell("NON-TARGET PAYMENT LOADS",
					        table.subHeading, 1, 2);

					if (ntA) {
						table.addCSCHeaderCell("ADMINISTRATIVE LOAD",
						        table.subHeading1, 1, 2);

						Vector<Row> t019ERows = getT019ERows('A');

						for (int i = 0; i < t019ERows.size(); i++) {

							t019eRow = t019ERows.get(i);
							table.addCSCCell("EFFECTIVE DATE");
							table.addCSCCell(formatDate(t019eRow
							        .getValueOf(FieldNames.T019E_EFFECTIVE_DATE)));
							table.addCSCCell("UNDERWRITING BASIS");
							table.addCSCCell(getCodeTrans(uwBasisValues_19,
							        t019eRow.getValueOf(FieldNames.T019E_UNDERWRITING_BASIS)));
							table.addCSCCell("TRANSACTION");
							table.addCSCCell(getCodeTrans(trCodeValues_19,
							        t019eRow.getValueOf(FieldNames.T019E_TRANSACTION_CODE)));
							table.addCSCCell("SEX");
							table.addCSCCell(getCodeTrans(sexCodeValues_19,
							        t019eRow.getValueOf(FieldNames.T019E_SEX_CODE)));
							table.addCSCCell("MAXIMUM ISSUE AGE");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_MAX_ISSUE_AGE));
							table.addCSCCell("MAXIMUM POLICY DURATION");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_MAX_PLCY_DUR));
							table.addCSCCell("MAXIMUM COVERAGE UNITS");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_MAX_PLCY_CVG_UNIT));
							table.addCSCCell("CUMULATIVE PREMIUMS TO-DATE");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_CUM_PREM_TO_DT));
							table.addCSCCell("DURATION PREMIUM AMOUNT");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_DURATION_PREMIUM));
							table.addCSCCell("ROLLOVER CODE");
							table.addCSCCell(getCodeTrans(rollCodeValues_19,
							        t019eRow.getValueOf(FieldNames.T019E_ROLLOVER_IND)));
							table.addCSCCell("MEMO CODE");
							table.addCSCCell(getCodeTrans(memoCodeValues_19,
							        t019eRow.getValueOf(FieldNames.T019E_MEMO_CODE)));
							table.addCSCCell("CHARGE PER COVERAGE");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_CHARGE_PER_1000));
							table.addCSCCell("LOAD PERCENT CUMULATIVE PREMIUM");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_LD_PCT_CUM_PREM));
							table.addCSCCell("LOAD PERCENT DURATION PREMIUM");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_LOAD_PCT_DURATION));
							table.addCSCCell("SET - UP FEE");
							table.addCSCCell(SummaryUtils.mulAndCurr(t019eRow
							        .getValueOf(FieldNames.T019E_SETUP_FEE), 1));
							table.addCSCCell("PAYMENT LOAD UP TO TARGET");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_PMT_LD_UP_TO_TRGT));
							table
							        .addCSCCell("PAYMENT LOAD IN EXCESS OF TARGET");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_PMT_LD_EXCS_TRGT));
							table.addCSCCell("");
							table.addCSCCell("");
							t019eRow = null;

						}
						t019ERows.clear();
						t019ERows = null;
					}

					if (ntS) {
						table.addCSCHeaderCell("SALES LOAD", table.subHeading1,
						        1, 1);
						table.addCSCCell("");
						Vector<Row> t019ERows = getT019ERows('S');

						for (int i = 0; i < t019ERows.size(); i++) {

							t019eRow = t019ERows.get(i);

							table.addCSCCell("EFFECTIVE DATE");
							table.addCSCCell(formatDate(t019eRow
							        .getValueOf(FieldNames.T019E_EFFECTIVE_DATE)));
							table.addCSCCell("UNDERWRITING BASIS");
							table.addCSCCell(getCodeTrans(uwBasisValues_19,
							        t019eRow.getValueOf(FieldNames.T019E_UNDERWRITING_BASIS)));
							table.addCSCCell("TRANSACTION");
							table.addCSCCell(getCodeTrans(trCodeValues_19,
							        t019eRow.getValueOf(FieldNames.T019E_TRANSACTION_CODE)));
							table.addCSCCell("SEX");
							table.addCSCCell(getCodeTrans(sexCodeValues_19,
							        t019eRow.getValueOf(FieldNames.T019E_SEX_CODE)));
							table.addCSCCell("MAXIMUM ISSUE AGE");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_MAX_ISSUE_AGE));
							table.addCSCCell("MAXIMUM POLICY DURATION");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_MAX_PLCY_DUR));
							table.addCSCCell("MAXIMUM COVERAGE UNITS");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_MAX_PLCY_CVG_UNIT));
							table.addCSCCell("CUMULATIVE PREMIUMS TO-DATE");
							table.addCSCCell(formatDate(t019eRow
							        .getValueOf(FieldNames.T019E_CUM_PREM_TO_DT)));
							table.addCSCCell("DURATION PREMIUM AMOUNT");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_DURATION_PREMIUM));
							table.addCSCCell("ROLLOVER CODE");
							table.addCSCCell(getCodeTrans(rollCodeValues_19,
							        t019eRow.getValueOf(FieldNames.T019E_ROLLOVER_IND)));
							table.addCSCCell("MEMO CODE");
							table.addCSCCell(getCodeTrans(memoCodeValues_19,
							        t019eRow.getValueOf(FieldNames.T019E_MEMO_CODE)));
							table.addCSCCell("CHARGE PER COVERAGE");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_CHARGE_PER_1000));
							table.addCSCCell("LOAD PERCENT CUMULATIVE PREMIUM");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_LD_PCT_CUM_PREM));
							table.addCSCCell("LOAD PERCENT DURATION PREMIUM");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_LOAD_PCT_DURATION));
							table.addCSCCell("SET - UP FEE");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_SETUP_FEE));
							table.addCSCCell("PAYMENT LOAD UP TO TARGET");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_PMT_LD_UP_TO_TRGT));
							table
							        .addCSCCell("PAYMENT LOAD IN EXCESS OF TARGET");
							table.addCSCCell(t019eRow.getValueOf(FieldNames.T019E_PMT_LD_EXCS_TRGT));
							table.addCSCCell("");
							table.addCSCCell("");
							t019eRow = null;

						}
						t019ERows.clear();
						t019ERows = null;
					}
				}
				if (tA | tS) {
					Row t020eRow = null;

					table.addCSCHeaderCell("TARGET PAYMENT LOADS",
					        table.subHeading, 1, 2);

					if (tA) {
						Vector<Row> t020ERows = getT020ERows('A');

						if ((t020ERows != null) && !t020ERows.isEmpty()) {

							table.addCSCHeaderCell("ADMINISTRATIVE LOAD",
							        table.subHeading1, 1, 2);

							for (int i = 0; i < t020ERows.size(); i++) {

								t020eRow = t020ERows.get(i);
								table.addCSCCell("EFFECTIVE DATE");
								table.addCSCCell(formatDate(t020eRow
								        .getValueOf(FieldNames.T020E_EFFECTIVE_DATE)));
								table.addCSCCell("UNDERWRITING BASIS");
								table.addCSCCell(getCodeTrans(uwBasisValues_20,
								        t020eRow.getValueOf(FieldNames.T020E_UNDERWRITING_BASIS)));
								table.addCSCCell("TRANSACTION");
								table.addCSCCell(getCodeTrans(trCodeValues_20,
								        t020eRow.getValueOf(FieldNames.T020E_TRANSACTION_CODE)));
								table.addCSCCell("SEX");
								table.addCSCCell(getCodeTrans(sexCodeValues_20,
								        t020eRow.getValueOf(FieldNames.T020E_SEX_CODE)));
								table.addCSCCell("MAXIMUM ISSUE AGE");
								table.addCSCCell(t020eRow.getValueOf(FieldNames.T020E_MAXIMUM_ISSUE_AGE));
								table.addCSCCell("MAXIMUM SEGMENT DURATION");
								table.addCSCCell(t020eRow.getValueOf(FieldNames.T020E_MAXIMUM_SEG_DUR));
								table
								        .addCSCCell("MAXIMUM SEGMENT COVERAGE UNITS");
								table.addCSCCell(t020eRow.getValueOf(FieldNames.T020E_MAXIMUM_SEG_CU));
								table.addCSCCell("ROLLOVER CODE");
								table.addCSCCell(getCodeTrans(
								        rollCodeValues_20, t020eRow
								                .getValueOf(FieldNames.T020E_ROLLOVER_IND)));
								table.addCSCCell("MEMO CODE");
								table.addCSCCell(getCodeTrans(
								        memoCodeValues_20, t020eRow
								                .getValueOf(FieldNames.T020E_MEMO_CODE)));

								table.addCSCCell("LOAD PERCENT TARGET AMOUNT");
								table.addCSCCell(t020eRow.getValueOf(FieldNames.T020E_LD_PCT_TGT_AMT)
								        + "%");
								table
								        .addCSCCell("LOAD PERCENT EXCESS TARGET AMOUNT");
								table.addCSCCell(t020eRow.getValueOf(FieldNames.T020E_LD_PCT_EXC_TGT_AMT)
								        + "%");
								table.addCSCCell("");
								table.addCSCCell("");
							}
							t020eRow = null;
							t020ERows.clear();
						}
					}
					if (tS) {
						Vector<Row> t020ERows = getT020ERows('S');

						if ((t020ERows != null) && !t020ERows.isEmpty()) {
							table.addCSCHeaderCell("SALES LOAD",
							        table.subHeading1, 1, 2);

							for (int i = 0; i < t020ERows.size(); i++) {

								t020eRow = t020ERows.get(i);
								table.addCSCCell("EFFECTIVE DATE");
								table.addCSCCell(formatDate(t020eRow
								        .getValueOf(FieldNames.T020E_EFFECTIVE_DATE)));
								table.addCSCCell("UNDERWRITING BASIS");
								table.addCSCCell(getCodeTrans(uwBasisValues_20,
								        t020eRow.getValueOf(FieldNames.T020E_UNDERWRITING_BASIS)));
								table.addCSCCell("TRANSACTION");
								table.addCSCCell(getCodeTrans(trCodeValues_20,
								        t020eRow.getValueOf(FieldNames.T020E_TRANSACTION_CODE)));
								table.addCSCCell("SEX");
								table.addCSCCell(getCodeTrans(sexCodeValues_20,
								        t020eRow.getValueOf(FieldNames.T020E_SEX_CODE)));
								table.addCSCCell("MAXIMUM ISSUE AGE");
								table.addCSCCell(t020eRow.getValueOf(FieldNames.T020E_MAXIMUM_ISSUE_AGE));
								table.addCSCCell("PAYMENT LOAD UP TO TARGET");
								table.addCSCCell(t020eRow.getValueOf(FieldNames.T020E_LD_PCT_TGT_AMT));
								table
								        .addCSCCell("PAYMENT LOAD IN EXCESS OF TARGET");
								table.addCSCCell(t020eRow.getValueOf(FieldNames.T020E_LD_PCT_EXC_TGT_AMT));
								table.addCSCCell("");
								table.addCSCCell("");

								t020eRow = null;

							}
							t020ERows.clear();
							t020ERows = null;
						}
					}
				}
			}

		

		return table.getCSCTable();
	}

	/**
	 * Method displayGuidePrem
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayGuidePrem() throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);

			Row t004eRow = getT004ERows().get(0);

			table
			        .addCSCHeaderCell("GUIDELINE PREMIUMS", table.subHeading,
			                1, 1);
			char projectionInd = t004eRow.getValueOf(FieldNames.T004E_PROJECTION_IND).toUpperCase()
			        .charAt(0);

			if (projectionInd == 'C') {
				table
				        .addCSCCell("Guideline Premiums are calculated using a commutation function.");
			} else if (projectionInd == 'P') {
				table
				        .addCSCCell("Guideline premiums are calculated using a projection formula.");
			}
		
		return table.getCSCTable();
	}

	/**
	 * Method displayStdCoiRates
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayStdCoiRates() throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);

			Row t028eRow = null;

			table
			        .addCSCHeaderCell("STANDARD COI RATES", table.subHeading,
			                1, 1);
			table
			        .addCSCCell(
			                "The standard COI rates are defined in the Ultimate Cost of Risk Business Rules (T029E) and/or the Select Cost of Risk Business Rules (T030E). The subsets are defined below:",
			                1, 1);

			Vector<Row> t028ERows = getT028ERows();
			Hashtable premClassValues_28 = getAllowablevalues(
			        "PREMIUM_CLASS_CODE", "T028E");
			if ((t028ERows != null) | (!t028ERows.isEmpty())) {
				for (int i = 0; i < t028ERows.size(); i++) {
					t028eRow = t028ERows.get(i);

					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(t028eRow.getValueOf(FieldNames.T028E_EFFECTIVE_DATE)));
					table.addCSCCell("MAXIMUM COVERAGE UNITS ");
					table.addCSCCell(t028eRow.getValueOf(FieldNames.T028E_MX_CVG_UNIT));
					table.addCSCCell("MAXIMUM AMOUNT AT RISK");
					table.addCSCCell(SummaryUtils.mulAndCurr(t028eRow
					        .getValueOf(FieldNames.T028E_MX_AMT_AT_RSK), 1));
					table.addCSCCell("PREMIUM CLASS");
					table.addCSCCell(getCodeTrans(premClassValues_28, t028eRow
					        .getValueOf(FieldNames.T028E_PREMIUM_CLASS_CODE)));
					table.addCSCCell("SELECT PERIOD");
					table.addCSCCell(t028eRow.getValueOf(FieldNames.T028E_SELECT_PERIOD));
					table.addCSCCell("ULTIMATE CURRENT MALE");
					table.addCSCCell(t028eRow.getValueOf(FieldNames.T028E_MALE_ULT_RATE_TBL));
					table.addCSCCell("ULTIMATE CURRENT FEMALE");
					table.addCSCCell(t028eRow.getValueOf(FieldNames.T028E_FMALE_ULT_RATE_TBL));
					table.addCSCCell("ULTIMATE GUAR MALE");
					table.addCSCCell(t028eRow.getValueOf(FieldNames.T028E_ML_ULT_GUAR_RT_TBL));
					table.addCSCCell("ULTIMATE GUAR FEMALE");
					table.addCSCCell(t028eRow.getValueOf(FieldNames.T028E_FEM_ULT_GR_RT_TBL));
					table.addCSCCell("SELECT CURRENT MALE");
					table.addCSCCell(t028eRow.getValueOf(FieldNames.T028E_ML_SEL_RT_TBL));
					table.addCSCCell("SELECT CURRENT FEMALE");
					table.addCSCCell(t028eRow.getValueOf(FieldNames.T028E_FEM_SEL_RT_TBL));
					table.addCSCCell("SELECT GUAR MALE");
					table.addCSCCell(t028eRow.getValueOf(FieldNames.T028E_ML_SEL_GUAR_RT_TBL));
					table.addCSCCell("SELECT GUAR FEMALE");
					table.addCSCCell(t028eRow.getValueOf(FieldNames.T028E_FEM_SEL_GR_RT_TBL));
					table.addCSCCell("");
					table.addCSCCell("");
				}
			}
			t028ERows.clear();
			t028ERows = null;

		

		return table.getCSCTable();
	}

	/**
	 * Method displaySplCoiRates
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displaySplCoiRates() throws SummaryException ,Exception{

		

			table = new CSCRtfTable(2);

			Row t012xRow = null;

			Vector<Row> t012XRows = getT012XRows();
			Hashtable splClassCodeValues_12 = getAllowablevalues(
			        "SPECIAL_CLASS_CD", "T012X");
			Hashtable premClassCodeValues_12 = getAllowablevalues(
			        "PREMIUM_CLASS_CD", "T012X");
			if ((t012XRows != null) && !t012XRows.isEmpty()) {
				table.addCSCHeaderCell("SPECIAL CLASS COI RATES",
				        table.subHeading, 1, 1);
				table
				        .addCSCCell(
				                "The Special Class COI rates are defined in the Ultimate Cost of Risk Business Rules (T029E) and/or the Select Cost of Risk Business Rules (T030E). The subsets are defined below:",
				                1, 1);

				for (int i = 0; i < t012XRows.size(); i++) {
					t012xRow = t012XRows.get(i);

					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(t012xRow.getValueOf(FieldNames.T012X_EFFECTIVE_DATE)));
					table.addCSCCell("MAXIMUM COVERAGE UNITS ");
					table.addCSCCell(t012xRow.getValueOf(FieldNames.T012X_MAX_COVG_UNITS));
					table.addCSCCell("MAXIMUM AMOUNT AT RISK");
					if (t012xRow.getValueOf(FieldNames.T012X_AMT_AT_RISK) != " ") {
						table.addCSCCell(SummaryUtils.mulAndCurr(t012xRow
						        .getValueOf(FieldNames.T012X_AMT_AT_RISK), 1));
					} else {
						table.addCSCCell("");
					}
					table.addCSCCell("SPECIAL CLASS");
					table.addCSCCell(getCodeTrans(splClassCodeValues_12,
					        t012xRow.getValueOf(FieldNames.T012X_SPECIAL_CLASS_CD)));
					table.addCSCCell("PREMIUM CLASS");
					table.addCSCCell(getCodeTrans(premClassCodeValues_12,
					        t012xRow.getValueOf(FieldNames.T012X_PREMIUM_CLASS_CD)));
					table.addCSCCell("SELECT PERIOD");
					table.addCSCCell(t012xRow.getValueOf(FieldNames.T012X_SELECT_PERIOD));
					table.addCSCCell("ULTIMATE CURRENT MALE");
					table.addCSCCell(t012xRow.getValueOf(FieldNames.T012X_MALE_ULT_RATE_TBL));
					table.addCSCCell("ULTIMATE CURRENT FEMALE");
					table.addCSCCell(t012xRow.getValueOf(FieldNames.T012X_FMALE_ULT_RATE_TBL));
					table.addCSCCell("ULTIMATE GUAR MALE");
					table.addCSCCell(t012xRow.getValueOf(FieldNames.T012X_MALE_ULT_GRN_RATE));
					table.addCSCCell("ULTIMATE GUAR FEMALE");
					table.addCSCCell(t012xRow.getValueOf(FieldNames.T012X_FMALE_ULT_GRN_RATE));
					table.addCSCCell("SELECT CURRENT MALE");
					table.addCSCCell(t012xRow.getValueOf(FieldNames.T012X_MALE_SEL_RATE_TBL));
					table.addCSCCell("SELECT CURRENT FEMALE");
					table.addCSCCell(t012xRow.getValueOf(FieldNames.T012X_FMALE_SEL_RATE_TBL));
					table.addCSCCell("SELECT GUAR MALE");
					table.addCSCCell(t012xRow.getValueOf(FieldNames.T012X_MALE_SEL_GRN_RATE));
					table.addCSCCell("SELECT GUAR FEMALE");
					table.addCSCCell(t012xRow.getValueOf(FieldNames.T012X_FMALE_SEL_GRN_RATE));
					table.addCSCCell("");
					table.addCSCCell("");
				}
				t012XRows.clear();

			} else {
				table.addCSCHeaderCell("SPECIAL CLASS COI RATES",
				        table.subHeading, 1, 1);
				table
				        .addCSCCell("The are no Special Class COI rates defined for this plan ");
			}

	
		return table.getCSCTable();
	}

	/**
	 * Method displayPremClasses
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayPremClasses() throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("PREMIUM CLASSES", table.subHeading, 1, 1);
			table
			        .addCSCCell("The following premium classes are available with this plan:");

			Row t028eRow = null;
			Vector<Row> t028ERows = getT028ERows();
			Hashtable premClassCodeValues_28 = getAllowablevalues(
			        "PREMIUM_CLASS_CODE", "T028E");
			if ((t028ERows != null) | (!t028ERows.isEmpty())) {
				for (int i = 0; i < t028ERows.size(); i++) {
					t028eRow = t028ERows.get(i);

					table.addCSCCell(getCodeTrans(premClassCodeValues_28,
					        t028eRow.getValueOf(FieldNames.T028E_PREMIUM_CLASS_CODE)));
					table.addCSCCell("");
				}

			}

	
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

			Vector<Row> t0c5xRows = getT0C5XRows();
			Row t0c5xRow = null;

			Hashtable issueStateValues_0c5 = getAllowablevalues("ISSUE_STATE",
			        "T0C5X");
			Hashtable memoCodeValues_0c5 = getAllowablevalues("MEMO_CODE",
			        "T0C5X");

			if ((t0c5xRows != null) && !t0c5xRows.isEmpty()) {
				table
				        .addCSCCell("Dollar Cost Averaging is allowed for this plan.");
				table.addCSCCell("");

				for (int i = 0; i < t0c5xRows.size(); i++) {
					t0c5xRow = t0c5xRows.get(i);
					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(t0c5xRow.getValueOf(FieldNames.T0C5X_EFFECTIVE_DATE)));
					table.addCSCCell("ISSUE STATE");
					table.addCSCCell(getCodeTrans(issueStateValues_0c5,
					        t0c5xRow.getValueOf(FieldNames.T0C5X_ISSUE_STATE)));
					table.addCSCCell("MEMO CODE");
					table.addCSCCell(getCodeTrans(memoCodeValues_0c5, t0c5xRow
					        .getValueOf(FieldNames.T0C5X_MEMO_CODE)));
					table.addCSCCell("DURATION (MONTHS)");
					table.addCSCCell(t0c5xRow.getValueOf(FieldNames.T0C5X_ELECT_PERIOD_DUR));
					table.addCSCCell("MINIMUM ACCOUNT VALUE");
					table.addCSCCell(SummaryUtils.mulAndCurr(t0c5xRow
					        .getValueOf(FieldNames.T0C5X_MIN_ACCT_VALUE), 1));
					table.addCSCCell("MINIMUM TRANSFER AMOUNT");
					table.addCSCCell(SummaryUtils.mulAndCurr(t0c5xRow
					        .getValueOf(FieldNames.T0C5X_MIN_TRANSF_AMT), 1));
					table.addCSCCell("MINIMUM TRANSFER PERCENT");
					table.addCSCCell(t0c5xRow.getValueOf(FieldNames.T0C5X_MIN_TRANSF_PCT) + "%");
					table.addCSCCell("MAXIMUM TRANSFER PERCENT");
					table.addCSCCell(t0c5xRow.getValueOf(FieldNames.T0C5X_MAX_TRANSF_PCT) + "%");
					table.addCSCCell("TRANSFER FEE AMOUNT");
					table.addCSCCell(SummaryUtils.mulAndCurr(t0c5xRow
					        .getValueOf(FieldNames.T0C5X_FEE_AMOUNT), 1));
					table.addCSCCell("");
					table.addCSCCell("");

				}
			} else {
				table
				        .addCSCCell("Dollar Cost Averaging is not allowed for this plan.");
				table.addCSCCell("");
				table.addCSCCell("", 1, 2);
			}

	

		return table.getCSCTable();
	}

	/**
	 * Method displayMinTransfer
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayMinTransfer() throws SummaryException ,Exception{

		
			table = new CSCRtfTable(5);

			Row t040xRow = null;
			Vector<Row> t040XRows = getT040XRows();

			long stTime = System.currentTimeMillis();

			if ((t040XRows != null) && !t040XRows.isEmpty()) {
				stTime = System.currentTimeMillis();

				table.addCSCCell("EFFECTIVE DATE");
				table.addCSCCell("FUND");
				table.addCSCCell("MEMO CODE");
				table.addCSCCell("MINIMUM AMOUNT REMAINING AFTER TRANSFER");
				table.addCSCCell("MINIMUM PERCENT REMAINING AFTER TRANSFER");
				Hashtable memoCodeValues_40 = getAllowablevalues("MEMO_CODE",
				        "T040X");
				for (int i = 0; i < t040XRows.size(); i++) {

					t040xRow = t040XRows.get(i);
					table.addCSCCell(formatDate(t040xRow.getValueOf(FieldNames.T040X_EFFECTIVE_DATE)));
					table.addCSCCell(getFundName(t040xRow.getValueOf(FieldNames.T040X_FUND_NUMBER)));
					table.addCSCCell(getCodeTrans(memoCodeValues_40, t040xRow
					        .getValueOf(FieldNames.T040X_MEMO_CODE)));
					table.addCSCCell(SummaryUtils.mulAndCurr(t040xRow
					        .getValueOf("Min_Remain_Bal"), 1));
					table.addCSCCell(t040xRow.getValueOf(FieldNames.T040X_MIN_PERCENT_REMAIN) + "%");

				}
			} else {
				table.addCSCCell("No Data Available", 1, 5);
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

	
			table = new CSCRtfTable(2);

			Row t004eRow = null;
			String noTr = null;
			String noFrTr = null;

			table.addCSCHeaderCell("TRANSFER LIMITS", table.subHeading, 1, 2);

			Vector<Row> t004ERows = getT004ERows();
			Hashtable trYrIndValues_004 = getAllowablevalues(
			        "TRANSFER_YR_INDIC", "T004E");
			for (int i = 0; i < t004ERows.size(); i++) {

				t004eRow = t004ERows.get(i);
				table.addCSCCell("EFFECTIVE DATE");
				table.addCSCCell(formatDate(t004eRow.getValueOf(FieldNames.T004E_EFFECTIVE_DATE)));

				noTr = t004eRow.getValueOf(FieldNames.T004E_NUM_ALOW_TRANS_YR);
				noFrTr = t004eRow.getValueOf(FieldNames.T004E_NUM_FREE_TRANS_YR);

				if (noTr.equalsIgnoreCase("99")) {
					noTr = " No Limit ";
				} else {
					noTr = noTr
					        + " Per "
					        + getCodeTrans(trYrIndValues_004, t004eRow
					                .getValueOf(FieldNames.T004E_TRANSFER_YR_INDIC));
				}

				if (noFrTr.equalsIgnoreCase("99")) {
					noFrTr = " No Limit ";
				} else {
					noFrTr = noFrTr
					        + " Per "
					        + getCodeTrans(trYrIndValues_004, t004eRow
					                .getValueOf(FieldNames.T004E_TRANSFER_YR_INDIC));
				}
				table.addCSCCell("NUMBER OF TRANSFERS ALLOWED");
				table.addCSCCell(noTr);
				table.addCSCCell("NUMBER OF FREE TRANSFERS");
				table.addCSCCell(noFrTr);
				table.addCSCCell("");
				table.addCSCCell("");
				noFrTr = null;
				noTr = null;
			}
	
		return table.getCSCTable();
	}

	/**
	 * Method displaySurrLimits
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displaySurrLimits() throws SummaryException,Exception {

	
			table = new CSCRtfTable(3);
			Row t033eRow = null;

			t033ERows = getT033ERows();
			table.addCSCHeaderCell("SURRENDER LIMITS", table.subHeading, 1, 3);
			Hashtable trCodeValues_33 = getAllowablevalues("TRANSACTION_CODE",
			        "T033E");
			for (int i = 0; i < t033ERows.size(); i++) {

				t033eRow = t033ERows.get(i);

				table.addCSCCell("", 4, 1);

				table.addCSCCell("TRANSACTION");
				table.addCSCCell(getCodeTrans(trCodeValues_33, t033eRow
				        .getValueOf(FieldNames.T033E_TRANSACTION_CODE)));

				table.addCSCCell("EFFECTIVE DATE");
				table.addCSCCell(formatDate(t033eRow.getValueOf(FieldNames.T033E_EFFECTIVE_DATE)));

				table.addCSCCell("MAX POLICY DURATION");
				table.addCSCCell(t033eRow.getValueOf(FieldNames.T033E_MAX_DURATION));

				table
				        .addCSCCell("MAX NO. SURRENDER TRANSACTION PER POLICY YEAR");
				table.addCSCCell(t033eRow.getValueOf(FieldNames.T033E_MAX_NUM_TRX_PER_YR));

				table.addCSCCell("GREATER OF", 2, 1);

				table.addCSCCell("MINIMUM SURRENDER AMOUNT", 1, 1);

				table.addCSCCell(SummaryUtils.mulAndCurr(t033eRow
				        .getValueOf(FieldNames.T033E_MIN_SURR_AMOUNT), 1));

				table.addCSCCell("MINIMUM SURRENDER PERCENT", 1, 1);
				table.addCSCCell((t033eRow.getValueOf(FieldNames.T033E_MIN_SURR_PERCENT) + "%"), 1, 1);

				table.addCSCCell("LESSER OF ", 2, 1);

				table.addCSCCell("MAXIMUM SURRENDER AMOUNT", 1, 1);

				table.addCSCCell(SummaryUtils.mulAndCurr(t033eRow
				        .getValueOf(FieldNames.T033E_MAX_SURR_AMOUNT), 1), 1, 1);

				table.addCSCCell("MAXIMUM SURRENDER PERCENT", 1, 1);

				table.addCSCCell((t033eRow.getValueOf(FieldNames.T033E_MAX_SURR_PERCENT) + "%"), 1, 1);

				table.addCSCCell("");
				table.addCSCCell("");
				table.addCSCCell("");

			}

	
		return table.getCSCTable();
	}

	/**
	 * Method displayFaceAmtIncDecLimits
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayFaceAmtIncDecLimits() throws SummaryException,Exception {

	
			table = new CSCRtfTable(3);

			Vector<Row> t036xRows = getT036XRows();

			table.addCSCHeaderCell(
			        "POLICY FACE AMOUNT INCREASE/DECREASE LIMITS",
			        table.subHeading, 1, 3);

			if ((t036xRows != null) && !t036xRows.isEmpty()) {
				Row row = null;

				for (int i = 0; i < t036xRows.size(); i++) {
					row = t036xRows.get(i);

					table.addCSCCell("", 2, 1);

					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(row.getValueOf(FieldNames.T036X_EFFECTIVE_DATE)));

					table.addCSCCell("MAX POLICY DURATION");
					table.addCSCCell(row.getValueOf(FieldNames.T036X_MX_PLCY_DUR));
					table.addCSCCell("INCREASE", 4, 1);

					table.addCSCCell("MINIMUM GREATER OF", 2, 1);

					table.addCSCCell(SummaryUtils.mulAndCurr(row
					        .getValueOf(FieldNames.T036X_MIN_INCREASE_UNITS), 1000));
					table.addCSCCell(row.getValueOf(FieldNames.T036X_MIN_INCREASE_PCT)
					        + "% of current face amt");

					table.addCSCCell("MAXIMUM LESSER OF", 2, 1);

					table.addCSCCell(SummaryUtils.mulAndCurr(row
					        .getValueOf(FieldNames.T036X_MAX_INCREASE_UNITS), 1000));
					table.addCSCCell(row.getValueOf(FieldNames.T036X_MAX_INCREASE_PCT)
					        + "% of current face amt");
					table.addCSCCell("DECREASE", 4, 1);

					table.addCSCCell("MINIMUM GREATER OF", 2, 1);

					table.addCSCCell(SummaryUtils.mulAndCurr(row
					        .getValueOf(FieldNames.T036X_MIN_DECREASE_UNITS), 1000));
					table.addCSCCell(row.getValueOf(FieldNames.T036X_MIN_DECREASE_PCT)
					        + "% of current face amt");

					table.addCSCCell("MAXIMUM LESSER OF", 2, 1);

					table.addCSCCell(SummaryUtils.mulAndCurr(row
					        .getValueOf(FieldNames.T036X_MAX_DECREASE_UNITS), 1000));
					table.addCSCCell(row.getValueOf(FieldNames.T036X_MAX_DECREASE_PCT)
					        + "% of current face amt");

					table.addCSCCell("");
					table.addCSCCell("");
					table.addCSCCell("");

				}
				t036xRows.clear();
			} else {
				table
				        .addCSCCell(
				                "There are no policy face amount increase or decrease limits for this Plan.",
				                1, 3);
				table.addCSCCell("", 1, 3);

			}

	
		return table.getCSCTable();
	}

	/**
	 * Method displayMinPolicyFaceAmt
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayMinPolicyFaceAmt() throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);

			Row t013ERow = null;

			table.addCSCHeaderCell("MINIMUM POLICY FACE AMOUNT",
			        table.subHeading, 1, 2);

			Vector<Row> t013ERows = getT013ERows();

			for (int i = 0; i < t013ERows.size(); i++) {
				t013ERow = t013ERows.get(i);
				table.addCSCCell("EFFECTIVE DATE");
				table.addCSCCell(formatDate(t013ERow.getValueOf(FieldNames.T013E_EFFECTIVE_DATE)));
				table.addCSCCell("MAXIMUM ISSUE DATE");
				table.addCSCCell(t013ERow.getValueOf(FieldNames.T013E_MAX_ISSUE_AGE));
				table.addCSCCell("MAXIMUM POLICY DURATION");
				table.addCSCCell(t013ERow.getValueOf(FieldNames.T013E_MAX_POL_DURATION));
				table.addCSCCell("MINIMUM COVERAGE UNITS");
				table.addCSCCell(t013ERow.getValueOf(FieldNames.T013E_MIN_FACE_AMT));
				table.addCSCCell("");
				table.addCSCCell("");
			}
			t013ERows.clear();
			t013ERows = null;
	
		return table.getCSCTable();
	}

	/**
	 * Method displayMinIssueAge
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayMinIssueAge() throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("ISSUE AGE LIMITS", table.subHeading, 1, 2);
			table.addCSCCell("MINIMUM ISSUE AGE");

			Vector<Row> T004ERows = SummaryUtils.getRecentEffDateT4Rows(
			        getT004ERows(), get_declIntRateEffDate());

			if ((T004ERows != null) && (T004ERows.size() > 0)) {
				table.addCSCCell(T004ERows.get(0)
				        .getValueOf(FieldNames.T004E_MINIMUM_ISSUE_AGE));
			} else {
				table.addCSCCell("");
			}
	
		return table.getCSCTable();
	}

	/**
	 * Method displayMaxIssueAge
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayMaxIssueAge() throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);
			table.addCSCCell("MAXIMUM ISSUE AGE");
			Vector<Row> T004ERows = SummaryUtils.getRecentEffDateT4Rows(
			        getT004ERows(), get_declIntRateEffDate());

			if ((T004ERows != null) && (T004ERows.size() > 0)) {
				table.addCSCCell(T004ERows.get(0)
				        .getValueOf(FieldNames.T004E_MAXIMUM_ISSUE_AGE));
			} else {
				table.addCSCCell("");
			}

			table.addCSCCell("", 1, 2);
		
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

			Vector<Row> hccRows = getTH01HRows();
			Vector<Row> t007xRows = getT007XRows();
			Hashtable hccRiderCodeValues_H01 = getAllowablevalues(
			        "HCC_RIDER_TYPE", "TH01H");
			table.addCSCHeaderCell("RIDERS AND BENEFITS AVAILABLE",
			        table.subHeading, 1, 1);
			if (((hccRows == null) || hccRows.isEmpty())
			        & (((t007xRows == null) || t007xRows.isEmpty()))) {
				table
				        .addCSCCell("There are no Riders or Benefits Available with this Plan.");
			} else {

				table
				        .addCSCCell("The Riders and Benefits allowed on this plan :");

				Vector<String> uniqueDates = merge(getDistinctEffDatesFromT007XRows(),
				        getDistinctEffDatesFromTH01HRows(hccRows));
				Row row = null;

				if (uniqueDates != null) {
					for (int i = 0; i < uniqueDates.size(); i++) {
						String effDate = uniqueDates.get(i);

						row = getT007XRow(effDate);

						Vector<Row> hccRowsForEffDate = getTH01HRows(effDate,
						        hccRows);

						if ((row != null)
						        || ((hccRowsForEffDate != null) && !hccRowsForEffDate
						                .isEmpty())) {
							// table.addCSCCell("EFFECTIVE DATE");
							// table.addCSCCell(formatDate(row.getEffectiveDate()));

							if (row != null) {
								table.addCSCCell("EFFECTIVE DATE");
								table.addCSCCell(formatDate(row
								        .getValueOf(FieldNames.T007X_EFFECTIVE_DATE)));

								if (row.getValueOf(FieldNames.T007X_PREM_WAIVER_IND)
								        .equalsIgnoreCase("Y")) {
									table.addCSCCell("WAIVER OF PREMIUM", 1, 2);

								}

								if (row.getValueOf(FieldNames.T007X_ABR_RIDER_IND).equalsIgnoreCase("Y")) {
									table.addCSCCell(
									        "ACCELERATED BENEFIT RIDER", 1, 2);

								}
								if (row.getValueOf(FieldNames.T007X_ACCDT_DTH_BENE_IND).equalsIgnoreCase(
								        "Y")) {
									table.addCSCCell(
									        "ACCELERATED DEATH BENEFIT", 1, 2);

								}

								if (row.getValueOf(FieldNames.T007X_SPOUSE_IND).equalsIgnoreCase("Y")) {
									table.addCSCCell("SPOUSE RIDER", 1, 2);

								}

								if (row.getValueOf(FieldNames.T007X_GRNT_PURCH_OPT_IND).equalsIgnoreCase(
								        "Y")) {
									table.addCSCCell(
									        "GUARANTEED PURCHASE OPTION", 1, 2);

								}

								if (row.getValueOf(FieldNames.T007X_CHILD_IND).equalsIgnoreCase("Y")) {
									table.addCSCCell("CHILD RIDER", 1, 2);

								}

								if (row.getValueOf(FieldNames.T007X_COLA_IND).equalsIgnoreCase("Y")) {
									table.addCSCCell(
									        "COST OF LIVING ADJUSTMENT", 1, 2);

								}

								if (row.getValueOf(FieldNames.T007X_TERM_IND).equalsIgnoreCase("Y")) {
									table.addCSCCell("TERM RIDER", 1, 2);

								}

								if (row.getValueOf(FieldNames.T007X_ADDTL_INS_IND).equalsIgnoreCase("Y")) {
									table.addCSCCell(
									        "ADDITIONAL INSURED RIDER", 1, 2);

								}

								if (row.getValueOf(FieldNames.T007X_FAMILY_IND).equalsIgnoreCase("Y")) {
									table.addCSCCell("FAMILY RIDER", 1, 2);
								}
								table.addCSCCell("", 1, 2);
							}
							Row hrow = null;

							if ((hccRowsForEffDate != null)
							        && !hccRowsForEffDate.isEmpty()) {
								// rpy start 07/26/2002 1:36:59 PM spr HCC 53
								table.addCSCCell("HORIZONTAL COVERAGE", 1, 2);
								// rpy end 07/26/2002 1:36:59 PM spr HCC 53
								for (int j = 0; j < hccRowsForEffDate.size(); j++) {
									hrow = hccRowsForEffDate.get(j);
									if (hrow != null) {
										// rpy start 07/26/2002 1:11:14 PM spr
										// HCC 53
										// table.addCSCCell("RIDER TYPE");
										table.addCSCCell("   "
										        + getCodeTrans(
										                hccRiderCodeValues_H01,
										                hrow.getValueOf(FieldNames.TH01H_HCC_RIDER_TYPE))
										                .toUpperCase(), 1, 2);
										// rpy end 07/26/2002 1:25:34 PM spr HCC
										// 53
									}
								}
								// rpy start 07/26/2002 1:36:36 PM spr HCC 53
								table.addCSCCell("", 1, 2);
								// rpy end 07/26/2002 1:36:36 PM spr HCC 53
							}
						}
					}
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

	public Table displayAgeDeter() throws SummaryException ,Exception{

	
			table = new CSCRtfTable(2);

			Hashtable ageDefCodeValues_004 = getAllowablevalues("AGE_DEF_CODE",
			        "T004E");
			Hashtable ageDefTimValues_004 = getAllowablevalues(
			        "AGE_DEF_TIMING_CDE", "T004E");

			String ageDefCode = getT004ERows().get(0)
			        .getValueOf(FieldNames.T004E_AGE_DEF_CODE);
			String ageTmgCode = getT004ERows().get(0)
			        .getValueOf(FieldNames.T004E_AGE_DEF_TIMING_CDE);

			ageDefCode = getCodeTrans(ageDefCodeValues_004, ageDefCode);
			ageTmgCode = getCodeTrans(ageDefTimValues_004, ageTmgCode);

			table.addCSCHeaderCell("AGE DETERMINATION", table.subHeading, 1, 2);
			// table.addCSCCell("");
			table.addCSCCell("How is the insured's age calculated?",
			         1, 1);
			// WMABASEIXI-4575 - just print translation
			table.addCSCCell(ageDefCode);

			table.addCSCCell("When is the insured's age calculated?",
			         1, 1);
			table.addCSCCell(ageTmgCode);
			table.addCSCCell("", 1, 2);

		return table.getCSCTable();
	}

	/**
	 * Method displayMarketType
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayMarketType() throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("MARKET TYPE", table.subHeading, 1, 1);

			// T0103 - get lob from planCriteria
			if (!HighValueHandler.isAllAsterisks(planCriteria.getLineOfBusiness())) {
				table.addCSCCell(getSpecificLOBTrans(planCriteria.getLineOfBusiness()));
			} else {
				StringBuffer sb = new StringBuffer();

				if (!getDistinctLobCodesAndTransFromT010X().isEmpty()) {
					Hashtable h = getDistinctLobCodesAndTransFromT010X();
					Enumeration<String> e = h.keys();

					while (e.hasMoreElements()) {
						String key = e.nextElement();
						String value = (String) h.get(key);

						// if (SummaryUtils.isHighValue(key)) {
						// key = "***";
						// }
						sb.append(key + "-" + value + "\n");

					}
					table.addCSCCell(sb.toString());
				} else {
					table
					        .addCSCCell("There are no specific Lines of Business defined for this plan.");
				}
			}
		
		return table.getCSCTable();
	}

	/**
	 * Constructor ULSummaryContent
	 */

	public ULSummaryContent() {
		super();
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

			table
			        .addCSCHeaderCell("LOAN INFORMATION:", table.headingFont,
			                1, 2);

			table.addCSCHeaderCell("ADVANCE/ARREARS INDICATOR",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell(
			                "Loan Interest Capitalization is performed on the contract anniversary date. The options available are :\n",
			                1, 1);
			table.addInfoCell((Hashtable) hash.get("ADV_ARR_IND"));

			table.addCSCHeaderCell("Collateral Interest Crediting Frequency",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("Collateral Interest Crediting is performed on one of the following available options:\n");

			table.addInfoCell((Hashtable) hash.get("COLL_INT_CRED_FREQ"));
			table.addCSCCell("");
			table
			        .addCSCCell("Collateral Interest Crediting also occurs at the time of full loan repayment, full surrender and death.\n");

	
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

			table.addCSCHeaderCell("GENERAL CONTRACT INFORMATION:",
			        table.headingFont, 1, 2);

			table.addCSCHeaderCell("Age Definition Code", table.subHeading1, 1,
			        1);
			table
			        .addCSCCell("The options available for age calculation are :\n");
			table.addInfoCell((Hashtable) hash.get("AGE_DEF_CODE"));

			table.addCSCHeaderCell("Joint Equal Issue Age Calculation Method",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("The options available for joint issue age calculation are:\n");
			table.addInfoCell((Hashtable) hash.get("JOINT_EQ_AGE_CALC"));

			table.addCSCHeaderCell("Age Definition Timing Code",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("The options available for the timing of age calculation are:\n");
			table.addInfoCell((Hashtable) hash.get("AGE_DEF_TIMING_CDE"));
			table.addCSCCell("");
			table
			        .addCSCCell("Joint UL policies must have their age calculated at anniversary time (A).");

			table.addCSCHeaderCell("Withdrawal Face Method", table.subHeading1,
			        1, 1);
			table
			        .addCSCCell("The Withdrawal Face Method determines the sequence in which Coverage segments are decreased for a Withdrawal on a policy with a Level Death Benefit.  The three options are:\n");

			table.addInfoCell((Hashtable) hash.get("WITHDRAW_FACE_METH"));

			table.addCSCHeaderCell("Decrease Face Method", table.subHeading1,
			        1, 1);
			table
			        .addCSCCell("The Decrease Face Method determines the sequence in which Coverage segments are decreased for a Policy Face Decrease on a policy.  The three options are:\n");

			table.addInfoCell((Hashtable) hash.get("DECREASE_FACE_METH"));

			table.addCSCHeaderCell("Type Change Decrease Method",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("The Type Change Decrease Method determines the sequence in which Coverage segments are decreased for a policy type change from a Level Death Benefit to a Variable Death Benefit.  The three options are:\n");

			table.addInfoCell((Hashtable) hash.get("TYP_CHNG_DECR_METH"));

			table.addCSCHeaderCell("TEFRA Indicator", table.subHeading1, 1, 1);
			table.addCSCCell("The options available are:\n");

			table.addInfoCell((Hashtable) hash.get("TEFRA_INDICATOR"));
			table.addCSCHeaderCell("Coverage Termination Basis",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("The coverage Termination Basis options indicate if the coverage is to be calculated as years or duration.  The options available are:\n");

			table.addInfoCell((Hashtable) hash.get("COV_TERM_BASIS"));
			table.addCSCHeaderCell("Annual Statement Type", table.subHeading1,
			        1, 1);
			table
			        .addCSCCell("The Annual Statement Type controls which transactions are selected when producing an annual statement extract. The options available are:\n");

			table.addInfoCell((Hashtable) hash.get("ANN_STATE_TRX_CODE"));

		
		return table.getCSCTable();

	}

	/**
	 * Method displayCostOfIns
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayCostOfIns(Hashtable hash) throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("COST OF INSURANCE INFORMATION:",
			        table.headingFont, 1, 2);

			table.addCSCHeaderCell("Net Amount at Risk Calculation Method",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("The options available to indicate how the net amount at risk is to be purchased are:\n");

			table.addInfoCell((Hashtable) hash.get("RISK_PURCHASE_IND"));

			table.addCSCHeaderCell("Risk Load Calculation Method",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("One option, a combination of options, or none may be elected.  The options available are:\n");

			table.addCSCCell("");
			Paragraph p = new Paragraph();

			p.add(new Chunk("Flat Fee", new Font(Font.TIMES_ROMAN, 10,
			        Font.BOLD)));
			p
			        .add(new Chunk(
			                " - Identifies a Stipulated Amount that is deducted from a policy's cash value each month\n"));
			table.addCSCCell(p);

			table.addCSCCell("");
			p = new Paragraph();
			p.add(new Chunk("Charge Per Unit", new Font(Font.TIMES_ROMAN,
			        10, Font.BOLD)));
			p
			        .add(new Chunk(
			                " - Identifies a Stipulated Per Unit Charge that is deducted from a policy's cash value each month, for a particular coverage element\n"));
			table.addCSCCell(p);

			table.addCSCCell("");
			p = new Paragraph();
			p.add(new Chunk("Percent of Cost of Risk", new Font(
					Font.TIMES_ROMAN, 10, Font.BOLD)));
			p
			        .add(new Chunk(
			                " - Identifies a Stipulated Percent of the Cost of Insurance that is deducted from a policy's cash value each month, for a particular coverage element\n"));
			table.addCSCCell(p);

			table.addCSCCell("");
			p = new Paragraph();
			p.add(new Chunk("Contagion Factor", new Font(Font.TIMES_ROMAN,
			        10, Font.BOLD)));
			p
			        .add(new Chunk(
			                " - For joint life policies, identifies a Percent (per thousand monthly rate) that is applied to the cost of insurance calculated to determine the total current cost of insurance.\n "));
			table.addCSCCell(p);
	
		return table.getCSCTable();

	}

	/**
	 * Method displayGuidelineProv
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayGuidelineProv(Hashtable hash) throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("GUIDELINE PROVISIONS:", table.headingFont,
			        1, 2);

			table.addCSCHeaderCell("Corridor Definition Code",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("The Corridor Definition Code identifies the corridor amount and percentage Guideline Limits method.  The options available are:\n");

			table.addInfoCell((Hashtable) hash.get("CORRIDOR_DEF_CODE"));
			table.addCSCHeaderCell("Guideline Premium Definition Code",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("The Guideline Premium Definition Code indicates if guideline premiums are to be calculated internally or externally.  The options available are:\n");

			table.addInfoCell((Hashtable) hash.get("GUID_LNE_PRM_DEF"));
			table.addCSCHeaderCell("SEC Guideline Indicator",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("The SEC Guideline Indicator determines how the SEC guideline premium is to be calculated.  The options available are:\n");

			table.addInfoCell((Hashtable) hash.get("SEC_GUIDELINE_IND"));
			table.addCSCHeaderCell("Projection Indicator", table.subHeading1,
			        1, 1);
			table
			        .addCSCCell("The Projection Indicator determines if guidelines will be calculated using commutation functions or a projection formula.  The options available are:\n");

			table.addInfoCell((Hashtable) hash.get("PROJECTION_IND"));
			table.addCSCHeaderCell("TAMRA Indicator", table.subHeading1, 1, 1);
			table
			        .addCSCCell("The TAMRA Indicator defines if the Plan is subject to TAMRA seven pay testing.  The options available are:\n");

			table.addInfoCell((Hashtable) hash.get("TAMRA_TEST_IND"));
		
		return table.getCSCTable();

	}

	/**
	 * Method displayPaymentLoads
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayPaymentLoads(Hashtable hash) throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("PAYMENT LOADS:", table.headingFont, 1, 2);

			table.addCSCHeaderCell(
			        "Cumulative Premium Indicator/Duration Premium Indicator",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("The Cumulative Premium and Duration Premium Indicators denote if the Cumulative Premium to Date and Duration as simple or ratchet banded.  The options available are:\n");

			table.addInfoCell((Hashtable) hash.get("CUM_PREM_IND"));
			table.addCSCHeaderCell("Admin and Sales Charge Methods",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell(
			                "The following Loads and Fees are available in the from of sales and/or administrative charges:\n",
			                1, 1);
			table.addCSCCell("");
			Paragraph p = new Paragraph();

			p.add(new Chunk("Set Up Fee", new Font(Font.TIMES_ROMAN, 10,
			        Font.BOLD)));
			p
			        .add(new Chunk(
			                " - Identifies a dollar amount fee to be assessed against the first payment only.\n"));
			table.addCSCCell(p);
			table.addCSCCell("");
			p = new Paragraph();
			p.add(new Chunk("Charge Per Coverage Unit", new Font(
					Font.TIMES_ROMAN, 10, Font.BOLD)));
			p
			        .add(new Chunk(
			                " - Identifies a load percent based on the policy coverage units, assessed each payment.\n"));
			table.addCSCCell(p);

			table.addCSCCell("");
			p = new Paragraph();
			p.add(new Chunk("Load Percent Cumulative Premium", new Font(
					Font.TIMES_ROMAN, 10, Font.BOLD)));
			p
			        .add(new Chunk(
			                " - Identifies a load percent based on the cumulative premium paid to date, assessed each payment.\n"));
			table.addCSCCell(p);

			table.addCSCCell("");
			p = new Paragraph();
			p.add(new Chunk("Load Percent Duration Premium", new Font(
					Font.TIMES_ROMAN, 10, Font.BOLD)));
			p
			        .add(new Chunk(
			                " - Identifies a load percent based on the duration premium paid to date, assessed each payment.\n"));
			table.addCSCCell(p);

			table.addCSCCell("");
			p = new Paragraph();
			p.add(new Chunk("Payment Load Up To Target", new Font(
					Font.TIMES_ROMAN, 10, Font.BOLD)));
			p
			        .add(new Chunk(
			                " - Identifies the load percent up to the target premium, assessed each payment.\n"));
			table.addCSCCell(p);

			table.addCSCCell("");
			p = new Paragraph();
			p.add(new Chunk("Payment Load Excess of Target", new Font(
					Font.TIMES_ROMAN, 10, Font.BOLD)));
			p
			        .add(new Chunk(
			                " - Identifies the load percent in excess of the target premium, assessed each payment.\n"));
			table.addCSCCell(p);

		
		return table.getCSCTable();
	}

	/**
	 * Method displayTargetInfo
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayTargetInfo(Hashtable hash) throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("TARGET INFORMATION:", table.headingFont, 1,
			        2);

			table.addCSCHeaderCell("Target Indicator", table.subHeading1, 1, 1);
			table
			        .addCSCCell("A plan can be set up as a Target Plan or a Non-Target plan.  The options available are:\n");

			table.addInfoCell((Hashtable) hash.get("PYMT_LOAD_TARG_IND"));
			table.addCSCHeaderCell("Allocation Basis Indicator",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("The Allocation Basis Indicator defines how a gross payment is to be allocated when applied to a target plan.  The options available are:\n");

			table.addInfoCell((Hashtable) hash.get("ALLOCATN_BASIS_IND"));
			table.addCSCHeaderCell(
			        "Minimum Payment Target Accumulator Definition Code",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("For a target plan, Minimum Payment Targets can accumulate in one of three ways.  The options available are:\n");

			table.addInfoCell((Hashtable) hash.get("MINPAY_TRG_ACM_DEF"));
			table.addCSCHeaderCell(
			        "Minimum Payment Target Accumulator Suspend Code",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("When a target policy status is Disabled, the options available to suspend or continue updating the minimum payment accumulators are:\n");

			table.addInfoCell((Hashtable) hash.get("MINPAY_TRG_ACM_SUS"));
			table.addCSCHeaderCell("Non-Standard Inclusion Indicator",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("Rating Factors and/or Flat Extras may be included in the target amount if desired.  The following options are available:\n");

			table.addInfoCell((Hashtable) hash.get("NON_STD_INC_IND"));
			table.addCSCHeaderCell("Change Target", table.subHeading1, 1, 1);
			table
			        .addCSCCell("The Change Target Indicator denotes if the associated target amount on a target plan is to be recalculated when the coverage is decreased, deleted, or terminated prematurely, except by death.  The options available are:\n");

			table.addInfoCell((Hashtable) hash.get("CHG_TARGET_IND"));
		
		return table.getCSCTable();
	}

	/**
	 * Method displayChargesNFees
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayChargesNFees(Hashtable hash) throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);

			table
			        .addCSCHeaderCell("CHARGES AND FEES:", table.headingFont,
			                1, 1);
			table.addCSCCell("");
			table.addCSCHeaderCell("Surrender Penalty Method",
			        table.subHeading1, 1, 1);
			table
			        .addCSCCell("One, or a combination of the following options are available:\n");

			table.addCSCCell("");
			Paragraph p = new Paragraph();

			p.add(new Chunk("Flat Fee", new Font(Font.TIMES_ROMAN, 10,
			        Font.BOLD)));
			p
			        .add(new Chunk(
			                " - A flat surrender fee, specified at the plan level, defined in the Transaction Fee Business Rule.\n"));
			table.addCSCCell(p);

			p = new Paragraph();
			table.addCSCCell("");
			p.add(new Chunk("Flat Charge Per Unit", new Font(
					Font.TIMES_ROMAN, 10, Font.BOLD)));
			p
			        .add(new Chunk(
			                " - A flat surrender fee assessed for each unit that exists on each insurance segment. If multiple segments exist, the charge is calculated for each segment and the penalties for all segments are combined.\n"));
			table.addCSCCell(p);

			table.addCSCCell("");
			p = new Paragraph();
			p.add(new Chunk("Percentage of Cash Value Withdrawn", new Font(
					Font.TIMES_ROMAN, 10, Font.BOLD)));
			p
			        .add(new Chunk(
			                " - A flat percentage of the policy's accumulated cash value withdrawn or surrendered.\n"));
			table.addCSCCell(p);

			table.addCSCCell("");
			p = new Paragraph();
			p.add(new Chunk("Percentage of Surrender Load Target", new Font(
					Font.TIMES_ROMAN, 10, Font.BOLD)));
			p
			        .add(new Chunk(
			                " - A percent of each coverage segment's surrender load target on a policy. The percentage of surrender load target penalty is equal to the sum of each percentage penalty calculated for each individual coverage segment.\n"));
			table.addCSCCell(p);
		
		return table.getCSCTable();
	}

	/**
	 * Method displayChargesNFees
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayChargesNFees() throws SummaryException,Exception {

	

			Row t032eRow = null;
			Row t043eRow = null;
			Row t042eRow = null;
			Row t034eRow = null;

			boolean a = false, b = false;

			table = new CSCRtfTable(2);
			a = isPRowForVarThere("032", "A");
			b = isPRowForVarThere("032", "S");

			Vector<Row> t032eRows = getT032ERows("S");

			Hashtable trCodeValues_32 = getAllowablevalues("TRANSACTION_CODE",
			        "T032E");

			Hashtable policyTypeValues_34 = getAllowablevalues("POLICY_TYPE",
			        "T034E");
			Hashtable sexCodeValues_34 = getAllowablevalues("SEX_CODE", "T034E");
			Hashtable spClassValues_34 = getAllowablevalues("SPECIAL_CLASS",
			        "T034E");
			Hashtable uwBasisValues_34 = getAllowablevalues("UNDERWRITE_BASIS",
			        "T034E");
			Hashtable memoCodeValues_34 = getAllowablevalues("MEMO_CODE",
			        "T034E");
			Hashtable premClassValues_34 = getAllowablevalues("PREMIUM_CLASS",
			        "T034E");

			Hashtable policyTypeValues_43 = getAllowablevalues("POLICY_TYPE",
			        "T043E");
			Hashtable sexCodeValues_43 = getAllowablevalues("SEX_CODE", "T043E");
			Hashtable spClassValues_43 = getAllowablevalues("SPECIAL_CLASS",
			        "T043E");
			Hashtable uwBasisValues_43 = getAllowablevalues("UNDERWRITE_BASIS",
			        "T043E");
			Hashtable memoCodeValues_43 = getAllowablevalues("MEMO_CODE",
			        "T043E");
			Hashtable premClassValues_43 = getAllowablevalues("PREMIUM_CLASS",
			        "T043E");

			Hashtable policyTypeValues_42 = getAllowablevalues("POLICY_TYPE",
			        "T042E");
			Hashtable sexCodeValues_42 = getAllowablevalues("SEX_CODE", "T042E");
			Hashtable memoCodeValues_42 = getAllowablevalues("MEMO_CODE",
			        "T042E");

			if (b && (t032eRows != null) && !(t032eRows.isEmpty())) {
				table.addCSCHeaderCell("SALES SURRENDER CHARGES",
				        table.subHeading, 1, 1);
				table
				        .addCSCCell("There are Sales Surrender Charges defined for this plan");
				for (int i = 0; i < t032eRows.size(); i++) {
					t032eRow = t032eRows.get(i);
					if (!t032eRow.getValueOf(FieldNames.T032E_CHG_PER_UNIT_TBL).equals("N/A")) {
						t034eRow = getT034ERows(t032eRow.getValueOf(FieldNames.T032E_EFFECTIVE_DATE),
						        t032eRow.getValueOf(FieldNames.T032E_CHG_PER_UNIT_TBL));
						table.addCSCHeaderCell(
						        "SALES CHARGES PER UNIT OF COVERAGE",
						        table.subHeading1, 1, 2);
						table.addCSCCell("EFFECTIVE DATE");
						table
						        .addCSCCell(formatDate(t034eRow
						                .getValueOf(FieldNames.T032E_EFFECTIVE_DATE)));
						table.addCSCCell("TRANSACTION NAME");
						table.addCSCCell(getCodeTrans(trCodeValues_32, t032eRow
						        .getValueOf(FieldNames.T032E_TRANSACTION_CODE)));
						table.addCSCCell("POLICY TYPE");
						table.addCSCCell(getCodeTrans(policyTypeValues_34,
						        t034eRow.getValueOf(FieldNames.T034E_POLICY_TYPE)));
						table.addCSCCell("SEX");
						table.addCSCCell(getCodeTrans(sexCodeValues_34,
						        t034eRow.getValueOf(FieldNames.T034E_SEX_CODE)));
						table.addCSCCell("SPECIAL CLASS CODE");
						table.addCSCCell(getCodeTrans(spClassValues_34,
						        t034eRow.getValueOf(FieldNames.T034E_SPECIAL_CLASS)));
						table.addCSCCell("UNDERWRITING BASIS CODE");
						table.addCSCCell(getCodeTrans(uwBasisValues_34,
						        t034eRow.getValueOf(FieldNames.T034E_UNDERWRITE_BASIS)));
						table.addCSCCell("MEMO CODE");
						table.addCSCCell(getCodeTrans(memoCodeValues_34,
						        t034eRow.getValueOf(FieldNames.T034E_MEMO_CODE)));
						table.addCSCCell("PREMIUM CLASS CODE");
						table.addCSCCell(getCodeTrans(premClassValues_34,
						        t034eRow.getValueOf(FieldNames.T034E_PREMIUM_CLASS)));
						table.addCSCCell("MAXIMUM ISSUE AGE");
						table.addCSCCell(t034eRow.getValueOf(FieldNames.T034E_MAX_ISSUE_AGE));
						table.addCSCCell("MAXIMUM DURATION (MONTHS)");
						table.addCSCCell(t034eRow.getValueOf(FieldNames.T034E_MAX_DURATION));
						table.addCSCCell("MAXIMUM COVERAGE UNITS");
						table.addCSCCell(t034eRow.getValueOf(FieldNames.T034E_MAX_COVG_UNITS));
						table.addCSCCell("MAXIMUM CUMULATIVE GROSS PAYMENTS");
						table.addCSCCell(t034eRow.getValueOf(FieldNames.T034E_MAX_CUM_GROSS_PAY));
						table.addCSCCell("CHARGE PER UNIT OF COVERAGE");
						table.addCSCCell(t034eRow.getValueOf(FieldNames.T034E_CHG_PER_UNIT_COVG));
						table.addCSCCell("");
						table.addCSCCell("");
					}

					if (!t032eRow.getValueOf(FieldNames.T032E_PCT_TGT_TBL).equals("N/A")) {
						t043eRow = getT043ERows(t032eRow.getValueOf(FieldNames.T032E_EFFECTIVE_DATE),
						        t032eRow.getValueOf(FieldNames.T032E_PCT_TGT_TBL));
						table.addCSCHeaderCell("SALES PERCENT OF LOAD TARGET",
						        table.subHeading1, 1, 2);

						table.addCSCCell("EFFECTIVE DATE");
						table
						        .addCSCCell(formatDate(t043eRow
						                .getValueOf(FieldNames.T043E_EFFECTIVE_DATE)));
						table.addCSCCell("TRANSACTION NAME");
						table.addCSCCell(getCodeTrans(trCodeValues_32, t032eRow
						        .getValueOf(FieldNames.T032E_TRANSACTION_CODE)));
						table.addCSCCell("POLICY TYPE");
						table.addCSCCell(getCodeTrans(policyTypeValues_43,
						        t043eRow.getValueOf(FieldNames.T043E_POLICY_TYPE)));
						table.addCSCCell("SEX");
						table.addCSCCell(getCodeTrans(sexCodeValues_43,
						        t043eRow.getValueOf(FieldNames.T043E_SEX_CODE)));
						table.addCSCCell("SPECIAL CLASS CODE");
						table.addCSCCell(getCodeTrans(spClassValues_43,
						        t043eRow.getValueOf(FieldNames.T043E_SPECIAL_CLASS)));
						table.addCSCCell("UNDERWRITING BASIS CODE");
						table.addCSCCell(getCodeTrans(uwBasisValues_43,
						        t043eRow.getValueOf(FieldNames.T043E_UNDERWRITING_BASIS)));
						table.addCSCCell("MEMO CODE");
						table.addCSCCell(getCodeTrans(memoCodeValues_43,
						        t043eRow.getValueOf(FieldNames.T043E_MEMO_CODE)));
						table.addCSCCell("PREMIUM CLASS CODE");
						table.addCSCCell(getCodeTrans(premClassValues_43,
						        t043eRow.getValueOf(FieldNames.T043E_PREMIUM_CLASS)));
						table.addCSCCell("MAXIMUM ISSUE AGE");
						table.addCSCCell(t043eRow.getValueOf(FieldNames.T043E_MAX_ISSUE_AGE));
						table.addCSCCell("MAXIMUM DURATION (MONTHS)");
						table.addCSCCell(t043eRow.getValueOf(FieldNames.T043E_MAX_DURATION));
						table.addCSCCell("MAXIMUM COVERAGE UNITS");
						table.addCSCCell(t043eRow.getValueOf(FieldNames.T043E_MAX_COVERAGE_UNITS));
						table.addCSCCell("MAXIMUM CUMULATIVE GROSS PAYMENTS");
						table.addCSCCell(t043eRow.getValueOf(FieldNames.T043E_MAX_CUM_GROSS_PAY));
						table.addCSCCell("PERCENT OF LOAD TARGET");
						table.addCSCCell(t043eRow.getValueOf(FieldNames.T043E_PCT_SURR_LOAD_TRGT));
						table.addCSCCell("");
						table.addCSCCell("");
					}
					if (!t032eRow.getValueOf(FieldNames.T032E_PCT_CASH_VAL_TBL).equals("N/A")) {
						t042eRow = getT042ERows(t032eRow.getValueOf(FieldNames.T032E_EFFECTIVE_DATE),
						        t032eRow.getValueOf(FieldNames.T032E_PCT_CASH_VAL_TBL));
						table.addCSCHeaderCell(
						        "SALES PERCENT OF CASH VALUE WITHDRAWN ",
						        table.subHeading1, 1, 2);

						table.addCSCCell("EFFECTIVE DATE");
						table
						        .addCSCCell(formatDate(t042eRow
						                .getValueOf(FieldNames.T042E_EFFECTIVE_DATE)));
						table.addCSCCell("TRANSACTION NAME");
						table.addCSCCell(getCodeTrans(trCodeValues_32, t032eRow
						        .getValueOf(FieldNames.T032E_TRANSACTION_CODE)));
						table.addCSCCell("POLICY TYPE");
						table.addCSCCell(getCodeTrans(policyTypeValues_42,
						        t042eRow.getValueOf(FieldNames.T042E_POLICY_TYPE)));
						table.addCSCCell("SEX");
						table.addCSCCell(getCodeTrans(sexCodeValues_42,
						        t042eRow.getValueOf(FieldNames.T042E_SEX_CODE)));
						table.addCSCCell("MEMO CODE");
						table.addCSCCell(getCodeTrans(memoCodeValues_42,
						        t042eRow.getValueOf(FieldNames.T042E_MEMO_CODE)));
						table.addCSCCell("MAXIMUM ISSUE AGE");
						table.addCSCCell(t042eRow.getValueOf(FieldNames.T042E_MAX_ISSUE_AGE));
						table.addCSCCell("MAXIMUM DURATION (MONTHS)");
						table.addCSCCell(t042eRow.getValueOf(FieldNames.T042E_MAX_DURATION));
						table.addCSCCell("MAXIMUM COVERAGE UNITS");
						table.addCSCCell(t042eRow.getValueOf(FieldNames.T042E_MAX_COVERAGE_UNITS));
						table.addCSCCell("PERCENT OF CASH VALUE");
						table.addCSCCell(t042eRow.getValueOf(FieldNames.T042E_PCT_CASH_VALUE));
						table.addCSCCell("");
						table.addCSCCell("");
					}
				} // end for
			} // end if( a && t032ERows
			else {
				table.addCSCHeaderCell("SALES SURRENDER CHARGES",
				        table.subHeading, 1, 1);
				table
				        .addCSCCell("There are no Sales Surrender Charges defined for this plan");
				table.addCSCCell("");
				table.addCSCCell("");
			}

			t032eRows = getT032ERows("A");
			if (a && (t032eRows != null) && !(t032eRows.isEmpty())) {
				table.addCSCHeaderCell("ADMINISTRATIVE SURRENDER CHARGES",
				        table.subHeading, 1, 1);
				table
				        .addCSCCell("There are Administrative Surrender Charges defined for this plan");
				for (int i = 0; i < t032eRows.size(); i++) {
					t032eRow = t032eRows.get(i);
					if (!t032eRow.getValueOf(FieldNames.T032E_CHG_PER_UNIT_TBL).equals("N/A")) {
						t034eRow = getT034ERows(t032eRow.getValueOf(FieldNames.T032E_EFFECTIVE_DATE),
						        t032eRow.getValueOf(FieldNames.T032E_CHG_PER_UNIT_TBL));
						table.addCSCHeaderCell(
						        "ADMINISTRATIVE CHARGES PER UNIT OF COVERAGE",
						        table.subHeading1, 1, 2);

						table.addCSCCell("EFFECTIVE DATE");
						table
						        .addCSCCell(formatDate(t034eRow
						                .getValueOf(FieldNames.T034E_EFFECTIVE_DATE)));
						table.addCSCCell("TRANSACTION NAME");
						table.addCSCCell(getCodeTrans(trCodeValues_32, t032eRow
						        .getValueOf(FieldNames.T032E_TRANSACTION_CODE)));
						table.addCSCCell("POLICY TYPE");
						table.addCSCCell(getCodeTrans(policyTypeValues_34,
						        t034eRow.getValueOf(FieldNames.T034E_POLICY_TYPE)));
						table.addCSCCell("SEX");
						table.addCSCCell(getCodeTrans(sexCodeValues_34,
						        t034eRow.getValueOf(FieldNames.T034E_SEX_CODE)));
						table.addCSCCell("SPECIAL CLASS CODE");
						table.addCSCCell(getCodeTrans(spClassValues_34,
						        t034eRow.getValueOf(FieldNames.T034E_SPECIAL_CLASS)));
						table.addCSCCell("UNDERWRITING BASIS CODE");
						table.addCSCCell(getCodeTrans(uwBasisValues_34,
						        t034eRow.getValueOf(FieldNames.T034E_UNDERWRITE_BASIS)));
						table.addCSCCell("MEMO CODE");
						table.addCSCCell(getCodeTrans(memoCodeValues_34,
						        t034eRow.getValueOf(FieldNames.T034E_MEMO_CODE)));
						table.addCSCCell("PREMIUM CLASS CODE");
						table.addCSCCell(getCodeTrans(premClassValues_34,
						        t034eRow.getValueOf(FieldNames.T034E_PREMIUM_CLASS)));
						table.addCSCCell("MAXIMUM ISSUE AGE");
						table.addCSCCell(t034eRow.getValueOf(FieldNames.T034E_MAX_ISSUE_AGE));
						table.addCSCCell("MAXIMUM DURATION (MONTHS)");
						table.addCSCCell(t034eRow.getValueOf(FieldNames.T034E_MAX_DURATION));
						table.addCSCCell("MAXIMUM COVERAGE UNITS");
						table.addCSCCell(t034eRow.getValueOf(FieldNames.T034E_MAX_COVG_UNITS));
						table.addCSCCell("MAXIMUM CUMULATIVE GROSS PAYMENTS");
						table.addCSCCell(t034eRow.getValueOf(FieldNames.T034E_MAX_CUM_GROSS_PAY));
						table.addCSCCell("CHARGE PER UNIT OF COVERAGE");
						table.addCSCCell(t034eRow.getValueOf(FieldNames.T034E_CHG_PER_UNIT_COVG));
						table.addCSCCell("");
						table.addCSCCell("");
					}

					if (!t032eRow.getValueOf(FieldNames.T032E_PCT_TGT_TBL).equals("N/A")) {
						t043eRow = getT043ERows(t032eRow.getValueOf(FieldNames.T032E_EFFECTIVE_DATE),
						        t032eRow.getValueOf(FieldNames.T032E_PCT_TGT_TBL));
						table.addCSCHeaderCell(
						        "ADMINISTRATIVE PERCENT OF LOAD TARGET",
						        table.subHeading1, 1, 2);

						table.addCSCCell("EFFECTIVE DATE");
						table
						        .addCSCCell(formatDate(t043eRow
						                .getValueOf(FieldNames.T043E_EFFECTIVE_DATE)));
						table.addCSCCell("TRANSACTION NAME");
						table.addCSCCell(getCodeTrans(trCodeValues_32, t032eRow
						        .getValueOf(FieldNames.T032E_TRANSACTION_CODE)));
						table.addCSCCell("POLICY TYPE");
						table.addCSCCell(getCodeTrans(policyTypeValues_43,
						        t043eRow.getValueOf(FieldNames.T043E_POLICY_TYPE)));
						table.addCSCCell("SEX");
						table.addCSCCell(getCodeTrans(sexCodeValues_43,
						        t043eRow.getValueOf(FieldNames.T043E_SEX_CODE)));
						table.addCSCCell("SPECIAL CLASS CODE");
						table.addCSCCell(getCodeTrans(spClassValues_43,
						        t043eRow.getValueOf(FieldNames.T043E_SPECIAL_CLASS)));
						table.addCSCCell("UNDERWRITING BASIS CODE");
						table.addCSCCell(getCodeTrans(uwBasisValues_43,
						        t043eRow.getValueOf(FieldNames.T043E_UNDERWRITING_BASIS)));
						table.addCSCCell("MEMO CODE");
						table.addCSCCell(getCodeTrans(memoCodeValues_43,
						        t043eRow.getValueOf(FieldNames.T043E_MEMO_CODE)));
						table.addCSCCell("PREMIUM CLASS CODE");
						table.addCSCCell(getCodeTrans(premClassValues_43,
						        t043eRow.getValueOf(FieldNames.T043E_PREMIUM_CLASS)));
						table.addCSCCell("MAXIMUM ISSUE AGE");
						table.addCSCCell(t043eRow.getValueOf(FieldNames.T043E_MAX_ISSUE_AGE));
						table.addCSCCell("MAXIMUM DURATION (MONTHS)");
						table.addCSCCell(t043eRow.getValueOf(FieldNames.T043E_MAX_DURATION));
						table.addCSCCell("MAXIMUM COVERAGE UNITS");
						table.addCSCCell(t043eRow.getValueOf(FieldNames.T043E_MAX_COVERAGE_UNITS));
						table.addCSCCell("MAXIMUM CUMULATIVE GROSS PAYMENTS");
						table.addCSCCell(t043eRow.getValueOf(FieldNames.T043E_MAX_CUM_GROSS_PAY));
						table.addCSCCell("PERCENT OF LOAD TARGET");
						table.addCSCCell(t043eRow.getValueOf(FieldNames.T043E_PCT_SURR_LOAD_TRGT));
						table.addCSCCell("");
						table.addCSCCell("");
					}
					if (!t032eRow.getValueOf(FieldNames.T032E_PCT_CASH_VAL_TBL).equals("N/A")) {
						t042eRow = getT042ERows(t032eRow.getValueOf(FieldNames.T032E_EFFECTIVE_DATE),
						        t032eRow.getValueOf(FieldNames.T032E_PCT_CASH_VAL_TBL));
						table
						        .addCSCHeaderCell(
						                "ADMINISTRATIVE SALES PERCENT OF CASH VALUE WITHDRAWN",
						                table.subHeading1, 1, 2);

						table.addCSCCell("EFFECTIVE DATE");
						table
						        .addCSCCell(formatDate(t042eRow
						                .getValueOf(FieldNames.T042E_EFFECTIVE_DATE)));
						table.addCSCCell("TRANSACTION NAME");
						table.addCSCCell(getCodeTrans(trCodeValues_32, t032eRow
						        .getValueOf(FieldNames.T032E_TRANSACTION_CODE)));
						table.addCSCCell("POLICY TYPE");
						table.addCSCCell(getCodeTrans(policyTypeValues_42,
						        t042eRow.getValueOf(FieldNames.T042E_POLICY_TYPE)));
						table.addCSCCell("SEX");
						table.addCSCCell(getCodeTrans(sexCodeValues_42,
						        t042eRow.getValueOf(FieldNames.T042E_SEX_CODE)));
						table.addCSCCell("MEMO CODE");
						table.addCSCCell(getCodeTrans(memoCodeValues_42,
						        t042eRow.getValueOf(FieldNames.T042E_MEMO_CODE)));
						table.addCSCCell("MAXIMUM ISSUE AGE");
						table.addCSCCell(t042eRow.getValueOf(FieldNames.T042E_MAX_ISSUE_AGE));
						table.addCSCCell("MAXIMUM DURATION (MONTHS)");
						table.addCSCCell(t042eRow.getValueOf(FieldNames.T042E_MAX_DURATION));
						table.addCSCCell("MAXIMUM COVERAGE UNITS");
						table.addCSCCell(t042eRow.getValueOf(FieldNames.T042E_MAX_COVERAGE_UNITS));
						table.addCSCCell("PERCENT OF CASH VALUE");
						table.addCSCCell(t042eRow.getValueOf(FieldNames.T042E_PCT_CASH_VALUE));
						table.addCSCCell("");
						table.addCSCCell("");
					}

				} // end of for
			} // end of if a&&
			else {
				table.addCSCHeaderCell("ADMINISTRATIVE SURRENDER CHARGES",
				        table.subHeading, 1, 1);
				table
				        .addCSCCell("There are no Administrative Surrender Charges defined for this plan");
				table.addCSCCell("");
				table.addCSCCell("");
			}

		

		return table.getCSCTable();
	} // end of method

	/**
	 * Method displayResidualValue
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayResidualValue() throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);
			Row t033eRow = null;

			if (t033ERows == null) {
				t033ERows = getT033ERows();
			}
			Hashtable trCodeValues_33 = getAllowablevalues("TRANSACTION_CODE",
			        "T033E");
			Hashtable residualValues_33 = getAllowablevalues(
			        "RESIDUAL_INDICATOR", "T033E");
			table.addCSCHeaderCell("RESIDUAL VALUE", table.subHeading, 1, 2);

			if (t033ERows.isEmpty()) {
				table
				        .addCSCCell(
				                "There are no residual values available for this plan.",
				                1, 2);
			} else {
				table.addCSCCell(
				        "There are residual values available for this plan.",
				        1, 2);
				for (int i = 0; i < t033ERows.size(); i++) {

					t033eRow = t033ERows.get(i);

					table.addCSCCell("TRANSACTION");
					table.addCSCCell(getCodeTrans(trCodeValues_33, t033eRow
					        .getValueOf(FieldNames.T033E_TRANSACTION_CODE)));

					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(t033eRow.getValueOf(FieldNames.T033E_EFFECTIVE_DATE)));

					table.addCSCCell("RESIDUAL VALUE INDICATOR");
					table.addCSCCell(getCodeTrans(residualValues_33, t033eRow
					        .getValueOf(FieldNames.T033E_RESIDUAL_INDICATOR)));

					table.addCSCCell("MONTHS OF COI");
					table.addCSCCell(t033eRow.getValueOf(FieldNames.T033E_RSDL_COI_MMS));

					table.addCSCCell("CASH VALUE");
					table.addCSCCell(t033eRow.getValueOf(FieldNames.T033E_RSDL_CSH_VAL));

					table.addCSCCell("");
					table.addCSCCell("");

				}

			}
		

		return table.getCSCTable();
	}

	/**
	 * Method displaySurrPenaltyLimits
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displaySurrPenaltyLimits() throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);
			Row t033eRow = null;

			if (t033ERows == null) {
				t033ERows = getT033ERows();
			}
			table.addCSCHeaderCell("SURRENDER PENALTY LIMITS",
			        table.subHeading, 1, 2);
			Hashtable trCodeValues_33 = getAllowablevalues("TRANSACTION_CODE",
			        "T033E");
			if (t033ERows.isEmpty()) {
				table.addCSCCell(
				        "There are no surrender penalty limits for this plan",
				        1, 2);
			} else {
				table.addCSCCell(
				        "There are surrender penalty limits for this plan", 1,
				        2);
				for (int i = 0; i < t033ERows.size(); i++) {

					t033eRow = t033ERows.get(i);

					table.addCSCCell("TRANSACTION");
					table.addCSCCell(getCodeTrans(trCodeValues_33, t033eRow
					        .getValueOf(FieldNames.T033E_TRANSACTION_CODE)));

					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(t033eRow.getValueOf(FieldNames.T033E_EFFECTIVE_DATE)));

					table.addCSCCell("MINIMUM PENALTY AMOUNT - SALES");
					table.addCSCCell(t033eRow.getValueOf(FieldNames.T033E_MIN_SL_PEN_AMT));

					table.addCSCCell("MAXIMUM PENALTY AMOUNT - SALES");
					table.addCSCCell(t033eRow.getValueOf(FieldNames.T033E_MX_SL_PEN_AMT));

					table.addCSCCell("MINIMUM PENALTY AMOUNT - ADMIN");
					table.addCSCCell(t033eRow.getValueOf(FieldNames.T033E_MIN_ADM_PEN_AMT));

					table.addCSCCell("MAXIMUM PENALTY AMOUNT - ADMIN");
					table.addCSCCell(t033eRow.getValueOf(FieldNames.T033E_MX_ADM_PEN_AMT));

					table.addCSCCell("");
					table.addCSCCell("");

				}

				t033ERows.clear();
				t033ERows = null;
			}
	

		return table.getCSCTable();
	}

	/**
	 * Method displayCOIRiskLoads
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayCOIRiskLoads() throws SummaryException ,Exception{

		
			table = new CSCRtfTable(2);
			Row t031eRow = null;
			Vector<Row> t031ERows = getT031ERows("A");

			table.addCSCHeaderCell("COI RISK LOADS", table.subHeading, 1, 2);
			table.addCSCHeaderCell("ADMINISTRATIVE RISK LOAD",
			        table.subHeading1, 1, 2);

			Hashtable polIncValues_31 = getAllowablevalues("POL_INCREASE_CODE",
			        "T031E");
			Hashtable uwBasisValues_31 = getAllowablevalues(
			        "UNDERWRITING_BASIS", "T031E");
			Hashtable sexCodeValues_31 = getAllowablevalues("SEX_CODE", "T031E");
			Hashtable spClassValues_31 = getAllowablevalues("SPECIAL_CLASS",
			        "T031E");

			if (!t031ERows.isEmpty()) {
				table.addCSCCell(
				        "There are  administrative risk loads for this plan",
				        1, 2);
				for (int i = 0; i < t031ERows.size(); i++) {

					t031eRow = t031ERows.get(i);
					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(t031eRow.getValueOf(FieldNames.T031E_EFFECTIVE_DATE)));
					table.addCSCCell("POLICY INCREASE CODE");
					table.addCSCCell(getCodeTrans(polIncValues_31, t031eRow
					        .getValueOf(FieldNames.T031E_POL_INCREASE_CODE)));
					table.addCSCCell("SEX CODE");
					table.addCSCCell(getCodeTrans(sexCodeValues_31, t031eRow
					        .getValueOf(FieldNames.T031E_SEX_CODE)));
					table.addCSCCell("UNDERWRITING BASIS CODE");
					table.addCSCCell(getCodeTrans(uwBasisValues_31, t031eRow
					        .getValueOf(FieldNames.T031E_UNDER_BASIS_CODE)));
					table.addCSCCell("SPECIAL CLASS CODE");
					table.addCSCCell(getCodeTrans(spClassValues_31, t031eRow
					        .getValueOf(FieldNames.T031E_SPECIAL_CLASS_CODE)));
					table.addCSCCell("MAXIMUM ISSUE AGE");
					table.addCSCCell(t031eRow.getValueOf(FieldNames.T031E_MAX_ISSUE_AGE));
					table.addCSCCell("MAXIMUM DURATION");
					table.addCSCCell(t031eRow.getValueOf(FieldNames.T031E_MAX_DURATION));
					table.addCSCCell("MAXIMUM COVERAGE UNITS");
					table.addCSCCell(t031eRow.getValueOf(FieldNames.T031E_MAX_COVERAGE_UNITS));
					table.addCSCCell("FLAT FEE");
					table.addCSCCell(t031eRow.getValueOf(FieldNames.T031E_FLAT_FEE));
					table.addCSCCell("CHARGE PER UNIT OF COVERAGE ");
					table.addCSCCell(t031eRow.getValueOf(FieldNames.T031E_CHG_PER_UNIT_COV));
					table.addCSCCell("PERCENT OF COST OF RISK");
					table.addCSCCell(t031eRow.getValueOf(FieldNames.T031E_PCT_COST_OF_RISK));
					table.addCSCCell("");
					table.addCSCCell("");
					t031eRow = null;

				}
				t031ERows.clear();
				t031ERows = null;
			} else {
				table.addCSCCell(
				        "There are no administrative risk loads for this plan",
				        1, 2);
			}
			t031ERows = getT031ERows("S");

			table.addCSCHeaderCell("SALES RISK LOAD", table.subHeading1, 1, 2);
			if (!t031ERows.isEmpty()) {
				table.addCSCCell("There are  sales risk loads for this plan",
				        1, 2);
				for (int i = 0; i < t031ERows.size(); i++) {

					t031eRow = t031ERows.get(i);
					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(t031eRow.getValueOf(FieldNames.T031E_EFFECTIVE_DATE)));
					table.addCSCCell("POLICY INCREASE CODE");
					table.addCSCCell(getCodeTrans(polIncValues_31, t031eRow
					        .getValueOf(FieldNames.T031E_POL_INCREASE_CODE)));
					table.addCSCCell("SEX CODE");
					table.addCSCCell(getCodeTrans(sexCodeValues_31, t031eRow
					        .getValueOf(FieldNames.T031E_SEX_CODE)));
					table.addCSCCell("UNDERWRITING BASIS CODE");
					table.addCSCCell(getCodeTrans(uwBasisValues_31, t031eRow
					        .getValueOf(FieldNames.T031E_UNDER_BASIS_CODE)));
					table.addCSCCell("SPECIAL CLASS CODE");
					table.addCSCCell(getCodeTrans(spClassValues_31, t031eRow
					        .getValueOf(FieldNames.T031E_SPECIAL_CLASS_CODE)));
					table.addCSCCell("MAXIMUM ISSUE AGE");
					table.addCSCCell(t031eRow.getValueOf(FieldNames.T031E_MAX_ISSUE_AGE));
					table.addCSCCell("MAXIMUM DURATION");
					table.addCSCCell(t031eRow.getValueOf(FieldNames.T031E_MAX_DURATION));
					table.addCSCCell("MAXIMUM COVERAGE UNITS");
					table.addCSCCell(t031eRow.getValueOf(FieldNames.T031E_MAX_COVERAGE_UNITS));
					table.addCSCCell("FLAT FEE");
					table.addCSCCell(t031eRow.getValueOf(FieldNames.T031E_FLAT_FEE));
					table.addCSCCell("CHARGE PER UNIT OF COVERAGE ");
					table.addCSCCell(t031eRow.getValueOf(FieldNames.T031E_CHG_PER_UNIT_COV));
					table.addCSCCell("PERCENT OF COST OF RISK");
					table.addCSCCell(t031eRow.getValueOf(FieldNames.T031E_PCT_COST_OF_RISK));
					table.addCSCCell("");
					table.addCSCCell("");
					t031eRow = null;

				}
				t031ERows.clear();
				t031ERows = null;
			} else {
				table.addCSCCell("There are no sales risk loads for this plan",
				        1, 2);
			}

		

		return table.getCSCTable();
	}

}
