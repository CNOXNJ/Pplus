/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Vector;


import com.csc.fsg.life.pw.web.actions.plansummary.utils.SummaryUtils;
import com.csc.fsg.life.pw.web.actions.plansummary.utils.TradUtils;
import com.csc.fsg.life.pw.web.io.*;

import com.csc.fsg.life.pw.web.utils.HighValueHandler;
import com.lowagie.text.Table;

/* Modifications: T0091, WMABASEIXI-4575 */

/**
 * Class TradSummaryContent
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
/*** CCC-VE692 */

public class TradSummaryContent extends TradUtils {

	private StringBuffer _descp = new StringBuffer(1024);

	private CSCRtfTable table = null;

	/**
	 * Method displayLoanIntRates
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayLoanIntRates() throws SummaryException ,Exception{

		
			Hashtable selNumValues_38 = getAllowablevalues("SELECTION_NUMBER",
			        "T038X");
			Hashtable isStateValues_25 = getAllowablevalues("ISSUE_STATE",
			        "T025X");

			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("LOAN INTEREST RATES", table.subHeading, 1,
			        1);

			Row t038xRow = null;
			Vector<Row> t038Rows = null;
			Vector<Row> tt24tRows = getTT24TRows();
			Row tt24tRow = null;
			Vector<Row> t025xRows = getT025XRows();
			Row t025xRow = null;
			Vector<Row> temp25Rows = null;
			Vector<Row> final25Rows = null;
			StringBuffer key = null;
			ArrayList al = new ArrayList();
			Vector<String> distinct24Subsets = new Vector<String>();

			Vector<Row> T038XVect = getT038XRows();

			if ((T038XVect != null) && (T038XVect.size() > 0)) {
				table.addCSCCell("");
				t038Rows = SummaryUtils.filterTableT038XRows(T038XVect,
				        get_declIntRateEffDate());
			} else {
				table.addCSCCell("No Loan Interest Rates.");
				return table.getCSCTable();

			}

			String subset24 = null;
			String subset25 = null;
			String effDate38 = null;
			String secNumber = null;

			for (int i = 0; i < t038Rows.size(); i++) {
				t038xRow = t038Rows.get(i);
				subset24 = t038xRow.getValueOf(FieldNames.T038X_LOAN_INT_SPEC_TBL).trim();
				effDate38 = t038xRow.getValueOf(FieldNames.T038X_EFFECTIVE_DATE);
				secNumber = t038xRow.getValueOf(FieldNames.T038X_SELECTION_NUMBER);

				Vector<Row> rowsWithSubset = new Vector<Row>();

				if ((tt24tRows != null) && (tt24tRows.size() > 0)) {
					for (int j = 0; j < tt24tRows.size(); j++) {
						tt24tRow = tt24tRows.get(j);
						if (!tt24tRow.getTableSubset().trim().equals(subset24)) {
							continue;
						} else {
							rowsWithSubset.add(tt24tRow);
						}
					}
				}

				Vector<Row> finalRows = null;

				if (rowsWithSubset.size() > 0) {
					finalRows = SummaryUtils.filterTableTT24TRows(
					        rowsWithSubset, get_declIntRateEffDate());
				}

				if ((finalRows != null) && (finalRows.size() > 0)) {
					for (int k = 0; k < finalRows.size(); k++) {
						tt24tRow = finalRows.get(k);
						subset25 = tt24tRow.getValueOf(FieldNames.TT24T_DECL_INT_RATE_TBL).trim();
						if (!distinct24Subsets.contains(subset25)) {
							distinct24Subsets.add(subset25);
						}
					}
				}

				if ((t025xRows != null) && (t025xRows.size() > 0)) {
					temp25Rows = new Vector<Row>();
					for (int k = 0; k < t025xRows.size(); k++) {
						t025xRow = t025xRows.get(k);

						if (distinct24Subsets.contains(t025xRow
						        .getTableSubset().trim())) {
							temp25Rows.add(t025xRow);
						}
					}

					if (temp25Rows.size() > 0) {
						final25Rows = SummaryUtils.filterTable25OnStates(
						        temp25Rows, get_declIntRateEffDate());
						temp25Rows = null;
					}

					if (final25Rows != null) {

						for (int m = 0; m < final25Rows.size(); m++) {
							t025xRow = final25Rows.get(m);

							key = new StringBuffer();
							key.append(effDate38);
							key.append(secNumber);
							key.append(t025xRow.getValueOf(FieldNames.T025X_ISSUE_STATE));

							key.append(t025xRow.getValueOf(FieldNames.T025X_RCPT_PERD_STRT_DT));
							key.append(t025xRow.getValueOf(FieldNames.T025X_INTEREST_RATE));
							key.append(t025xRow.getValueOf(FieldNames.T025X_INT_RT_EFF_DT));
							if (!al.contains(key.toString())) {
								al.add(key.toString());

								table.addCSCCell("EFFECTIVE DATE");
								table.addCSCCell(formatDate(effDate38));

								table.addCSCCell("SELECTION NUMBER");
								table.addCSCCell(getCodeTrans(selNumValues_38,
								        secNumber));

								table.addCSCCell("ISSUE STATE");
								table.addCSCCell(getCodeTrans(isStateValues_25,
								        t025xRow.getValueOf(FieldNames.T025X_ISSUE_STATE)));

								table.addCSCCell("RECEIPT PERIOD START DATE");
								table.addCSCCell(formatDate(t025xRow
								        .getValueOf(FieldNames.T025X_RCPT_PERD_STRT_DT)));

								table
								        .addCSCCell("INTEREST RATE EFFECTIVE DATE");
								table.addCSCCell(formatDate(t025xRow
								        .getValueOf(FieldNames.T025X_INT_RT_EFF_DT)));

								table.addCSCCell("LOAN INTEREST RATE");
								table.addCSCCell(t025xRow.getValueOf(FieldNames.T025X_INTEREST_RATE));

							}
							key = null;
						}
					}
				}

			}

	

		return table.getCSCTable();
	}

	/**
	 * Method displayLoanLimits
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayLoanLimits() throws SummaryException ,Exception{

	
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("LOAN LIMITS", table.subHeading, 1, 1);

			Row t039xRow = null;
			Vector<Row> t039XVect = getT039XRows();

			if ((t039XVect != null) && !t039XVect.isEmpty()) {
				table.addCSCCell("");

				for (int i = 0; i < t039XVect.size(); i++) {

					t039xRow = t039XVect.get(i);

					table.addCSCCell("EFFECTIVE DATES");
					table.addCSCCell(formatDate(t039xRow.getValueOf(FieldNames.T039X_EFFECTIVE_DATE)));

					table.addCSCCell("MAXIMUM DURATION");
					table.addCSCCell(t039xRow.getValueOf(FieldNames.T039X_MAXIMUM_DURATION));

					table.addCSCCell("MAXIMUM NO. OF LOANS");
					table.addCSCCell(t039xRow.getValueOf(FieldNames.T039X_MAXIMUM_LOANS));

					table.addCSCCell("MINIMUM LOAN AMT");
					table.addCSCCell(SummaryUtils.mulAndCurr(t039xRow
					        .getValueOf(FieldNames.T039X_MINIMUM_LOAN_AMT), 1));

					table.addCSCCell("MINIMUM % OF CV");
					table.addCSCCell(t039xRow.getValueOf(FieldNames.T039X_MIN_PRCNT_CASH_VAL));

					table.addCSCCell("CASH VALUE REMAINING AMT");
					table.addCSCCell(SummaryUtils.mulAndCurr(t039xRow
					        .getValueOf(FieldNames.T039X_REMAIN_CASH_VALUE), 1));

					table.addCSCCell("MAXIMUM LOAN AMT");
					table.addCSCCell(SummaryUtils.mulAndCurr(t039xRow
					        .getValueOf(FieldNames.T039X_MAX_LOAN_AMOUNT), 1));

					table.addCSCCell("MAX % OF CV");
					table.addCSCCell(t039xRow.getValueOf(FieldNames.T039X_MAX_PRCT_CASH_VAL));

					table.addCSCCell("");
					table.addCSCCell("");

				}
			} else {

				table.addCSCCell("There are no loan limits for this plan.");

			}
		

		return table.getCSCTable();
	}

	/**
	 * Method displayRPUAndNetSglPreMorRates
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayRPUAndNetSglPreMorRates() throws SummaryException ,Exception{

		

			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("RPU", table.subHeading, 1, 1);

			StringBuffer sb = new StringBuffer();
			Hashtable redValIndValues_04T = getAllowablevalues(
			        "REDAIDUPAVAIL_IND", "TT04T");

			if (getTT04TRow().getValueOf(FieldNames.TT04T_REDAIDUPAVAIL_IND).equalsIgnoreCase("N")) {

				sb.append(getCodeTrans(redValIndValues_04T, getTT04TRow()
				        .getValueOf(FieldNames.TT04T_REDAIDUPAVAIL_IND)));
				table.addCSCCell(sb.toString());

			} else if (getTT04TRow().getValueOf(FieldNames.TT04T_REDAIDUPAVAIL_IND)
			        .equalsIgnoreCase("A")) {

				sb.setLength(0);
				sb
				        .append("RPU is allowed for this plan. The RPU benefit will be calculated on the following basis:");

				char calcRule = getTT04TRow().getValueOf(FieldNames.TT04T_REDPADUPFAMT_CALC)
				        .toUpperCase().charAt(0);

				switch (calcRule) {

					case 'A':
						sb
						        .append("The RPU benefit is the same class of insurance as the original contract, a level death benefit, and without restriction on the amount.");
						break;
					case 'B':
						sb
						        .append("The RPU benefit changes in ratio to the original contract.");
						break;
					case 'C':
						sb
						        .append("The RPU benefit of a contract with an increase in death benefit is limited to an initial amount of not more than the amount in effect just prior to conversion to NFO.");
						break;
					case 'D':
						sb
						        .append("The RPU amount of a retirement income policy may not exceed 1000/unit.  If the benefit would exceed this amount, place the policy on ETI.");
						break;
					case 'L':
						sb.append("The RPU amount will be a level amount");
						break;
					case 'N':
						sb.append("Not Applicable");
						break;
					default:
						sb
						        .append(calcRule
						                + " is not defined for  RPU Calucaltion Indicator");
						break;
				}

				table.addCSCCell(sb.toString());

			}

			table.addCSCCell("");
			table.addCSCCell("");

			table.addCSCHeaderCell("NET SINGLE PREMIUM / MORTALITY RATES",
			        table.subHeading, 1, 1);

			if (getTT04TRow().getValueOf(FieldNames.TT04T_EXTTERMINSAVA_IND).equalsIgnoreCase("N")
			        && getTT04TRow().getValueOf(FieldNames.TT04T_REDAIDUPAVAIL_IND)
			                .equalsIgnoreCase("N")) {

				table
				        .addCSCCell("There are no NFO calculations for this plan.");
			} else {
				if (getTT04TRow().getValueOf(FieldNames.TT04T_NFO_CALC_IND).equalsIgnoreCase("A")) {
					sb.setLength(0);

					sb
					        .append("The net single premiums used in NFO calculations are defined in the Net Single Premium Business Rules(TT67T), subset ");
					if (getTableSubset("T67") != null) {
						sb.append(getTableSubset("T67"));
					} else {
						sb.append("TableSubset is null");
					}
					sb
					        .append(" . The mortality rates used in NFO calculations are defined in the Mortality Factors Business Rules, (T071x), subset ");
					if (getTableSubset("071") != null) {
						sb.append(getTableSubset("071"));
					} else {
						sb.append("TableSubset is null");
					}
					sb
					        .append(" . The interest rates used in NFO calculations are defined in the Declared Interest Rate Business Rules(T025x), subset ");
					if (getTableSubset("025") != null) {
						sb.append(getTableSubset("025"));
					} else {
						sb.append("TableSubset is null");
					}

					table.addCSCCell(sb.toString());
				} else if (getTT04TRow().getValueOf(FieldNames.TT04T_NFO_CALC_IND).equalsIgnoreCase("B")
				        || getTT04TRow().getValueOf(FieldNames.TT04T_NFO_CALC_IND).equalsIgnoreCase("C")) {

					table
					        .addCSCCell("The net single premiums used in NFO calculations are dynamically calculated using the Guideline Plan Assumptions, Mortality Assumptions and Interest Rate Assumptions Rules (T047x, T049x and T051x respectively).");
				} else {
					table.addCSCCell("Not Defined");
				}
			}

		

		return table.getCSCTable();
	}

	/**
	 * Method displayETI
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayETI() throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("ETI", table.subHeading, 1, 1);

			Hashtable extIndValues_04t = getAllowablevalues(
			        "EXTTERMINSAVA_IND", "TT04T");

			if (getTT04TRow().getValueOf(FieldNames.TT04T_EXTTERMINSAVA_IND).equalsIgnoreCase("A")
			        || getTT04TRow().getValueOf(FieldNames.TT04T_EXTTERMINSAVA_IND)
			                .equalsIgnoreCase("N")) {

				table.addCSCCell(getCodeTrans(extIndValues_04t, getTT04TRow()
				        .getValueOf(FieldNames.TT04T_EXTTERMINSAVA_IND)));

			} else {

				table
				        .addCSCCell("ETI is allowed for this plan subject to the following substandard limits:");

				table.addCSCCell("Special Class");
				table.addCSCCell(getTT04TRow().getValueOf(FieldNames.TT04T_EXTTERMINSPEC_LIM));

				table.addCSCCell("Flat Extra Amount");
				table.addCSCCell(getTT04TRow().getValueOf(FieldNames.TT04T_EXTTERMINSPEC_LIM));

				table.addCSCCell("Rating Factor");
				table.addCSCCell(getTT04TRow().getValueOf(FieldNames.TT04T_EXTTERM_INS_RATING));

			}
		

		return table.getCSCTable();
	}

	/**
	 * Method displayAPL
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayAPL() throws SummaryException,Exception {

	

			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("APL", table.subHeading, 1, 1);

	
			StringBuffer sb = new StringBuffer();

			char APLAvailInd = getTT04TRow().getValueOf(FieldNames.TT04T_AUTOPRLOANAVA_IND)
			        .toUpperCase().charAt(0);
			Hashtable autoIndValues_04T = getAllowablevalues(
			        "AUTOPRLOANAVA_IND", "TT04T");
			switch (APLAvailInd) {

				case 'N':
					sb.append(getCodeTrans(autoIndValues_04T, "N"));
					break;
				default: // A R V
					if (getTT04TRow().getValueOf(FieldNames.TT04T_APLMONTHLYMP_AVAIL).equalsIgnoreCase(
					        "N")
					        && getTT04TRow().getValueOf(FieldNames.TT04T_APLQUARTERMP_AVAIL)
					                .equalsIgnoreCase("N")
					        && getTT04TRow().getValueOf(FieldNames.TT04T_APLSEMIANNMP_AVAIL)
					                .equalsIgnoreCase("N")) {
						sb
						        .append("If there is insufficient cash value to cover a policy's mode premium, mode-down processing ( i.e., changing to a lesser mode) is not allowed for this plan.");

					} else {
						sb
						        .append("If there is insufficient cash value to cover a policy's mode premium, mode down processing ( i.e., changing to a lesser mode) is allowed for the following modes :");

						if (getTT04TRow().getValueOf(FieldNames.TT04T_APLMONTHLYMP_AVAIL)
						        .equalsIgnoreCase("Y")) {
							sb.append("Monthly");
						}
						if (getTT04TRow().getValueOf(FieldNames.TT04T_APLQUARTERMP_AVAIL)
						        .equalsIgnoreCase("N")) {
							sb.append("Quaterly");
						}
						if (getTT04TRow().getValueOf(FieldNames.TT04T_APLSEMIANNMP_AVAIL)
						        .equalsIgnoreCase("N")) {
							sb.append("Semi-Annually");
						}

					}
			}

			table.addCSCCell(sb.toString());

		

		return table.getCSCTable();
	}

	/**
	 * Method displayLoanInfo
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayLoanInfo() throws SummaryException,Exception {

	

			table = new CSCRtfTable(2);
			Hashtable selNumValues_038 = getAllowablevalues("SELECTION_NUMBER",
			        "T038X");
			Hashtable advArrValues_038 = getAllowablevalues("ADV_ARR_IND",
			        "T038X");
			table.addCSCHeaderCell("LOAN INFORMATION", table.subHeading, 1, 1);

			StringBuffer sb = new StringBuffer();

			Vector<Row> t038XRows = getT038XRows();

			if ((t038XRows != null) && !t038XRows.isEmpty()) {
				table
				        .addCSCCell("Loans are allowed on this plan.\n The Method basis for the loan interest calculation");
				Row t038XRow = null;

				for (int i = 0; i < t038XRows.size(); i++) {
					t038XRow = t038XRows.get(i);

					if (t038XRow.getValueOf(FieldNames.T038X_EFFECTIVE_DATE) != null) {

						table.addCSCCell("EFFECTIVE DATE");
						table
						        .addCSCCell(formatDate(t038XRow
						                .getValueOf(FieldNames.T038X_EFFECTIVE_DATE)));

					}
					if (t038XRow.getValueOf(FieldNames.T038X_SELECTION_NUMBER) != null) {

						table.addCSCCell("SELECTION NUMBER");
						table.addCSCCell(getCodeTrans(selNumValues_038,
						        t038XRow.getValueOf(FieldNames.T038X_SELECTION_NUMBER)));
					}
					if (t038XRow.getValueOf(FieldNames.T038X_ADV_ARR_IND) != null) {

						table.addCSCCell("BASIS");
						table.addCSCCell(getCodeTrans(advArrValues_038,
						        t038XRow.getValueOf(FieldNames.T038X_ADV_ARR_IND)));
					}

				}

				t038XRows = null;
			} else {

				table.addCSCCell("Loans are not allowed on this plan");

			}

		
		return table.getCSCTable();
	}

	/**
	 * Method displayDividends
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayDividends() throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("DIVIDENDS", table.subHeading, 1, 1);
			table
			        .addCSCCell(" The dividend options indicated below with a 'Y' are available on this plan :");

			Row ttb3tRow = null;
			Vector d = new Vector();
			Vector<Row> TTB3TVect = getTTB3TRows();

			if ((TTB3TVect != null) && !TTB3TVect.isEmpty()) {

				for (int i = 0; i < TTB3TVect.size(); i++) {

					ttb3tRow = TTB3TVect.get(i);

					if (!d.contains(ttb3tRow.getValueOf(FieldNames.TTB3T_EFFECTIVE_DATE).trim())) 
					{
						d.addElement(ttb3tRow.getValueOf(FieldNames.TTB3T_EFFECTIVE_DATE).trim());

						table.addCSCCell("EFFECTIVE DATE");
						table.addCSCCell(formatDate(ttb3tRow.getValueOf(FieldNames.TTB3T_EFFECTIVE_DATE)));

						/*** CCC-VE692 */
						
						table.addCSCCell("CASH");
						table.addCSCCell(ttb3tRow.getValueOf(FieldNames.TTB3T_CASH_DIV_OPT));

						table.addCSCCell("ONE YEAR TERM INSURANCE");
						table.addCSCCell(ttb3tRow.getValueOf(FieldNames.TTB3T_ONE_YR_TRM_DIV_OPT));

						table.addCSCCell("PAID-UP ADDITIONS");
					    table.addCSCCell(ttb3tRow.getValueOf(FieldNames.TTB3T_PD_UP_ADD_DIV_OPT));

						table.addCSCCell("APPLY TO LOAN");
						table.addCSCCell(ttb3tRow.getValueOf(FieldNames.TTB3T_APPLY_LOAN_OPT));

						table.addCSCCell("ACCUMULATE WITH INTEREST");
						table.addCSCCell(ttb3tRow.getValueOf(FieldNames.TTB3T_ACC_DIV_OPT));

						table.addCSCCell("APPLY TO LOAN INTEREST");
						table.addCSCCell(ttb3tRow.getValueOf(FieldNames.TTB3T_APPLY_LOAN_INT));

						table.addCSCCell("PREMIUM REDUCTION");
						table.addCSCCell(ttb3tRow.getValueOf(FieldNames.TTB3T_PRM_PY_RED_DIV_OPT));

						table.addCSCCell("FLEXIBLE RIDER");
						table.addCSCCell(ttb3tRow.getValueOf(FieldNames.TTB3T_FLX_TRM_DVD_OPTION));

					}

				}
			} else {

				table.addCSCCell(
				        "There are no dividends payable on this Plan.", 1, 2);
			}
		
		return table.getCSCTable();
	}

	/**
	 * Method displayDeathBenefits
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayDeathBenefits() throws SummaryException ,Exception{

		

			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("DEATH BENEFITS", table.subHeading, 1, 1);

			String deathBenefitInd = getTT04TRow().getValueOf(FieldNames.TT04T_DEATH_BEN_AMT_IND);

			if (deathBenefitInd.equalsIgnoreCase("X")) {
				table.addCSCCell("There are no Death Benefits for this plan.");

			} else if (deathBenefitInd.equalsIgnoreCase("1")) {

				table
				        .addCSCCell("The Death Benefit for this plan is a level $1,000 per death benefit coverage unit on the policy");
			} else if (deathBenefitInd.equalsIgnoreCase("6")) {

				table.addCSCCell("The Death Benefit for this plan is a level"
				        + SummaryUtils.mulAndCurr(getT085XRow()
				                .getValueOf(FieldNames.T085X_DTH_BNFT_UNIT_VAL), 1000)
				        + " per death benefit coverage unit on the policy");
			} else {

				String sb = "";

				sb += "The death benefits for this plan are non-level. They are defined in the Death Benefit Business Rules(T085x), subset ";
				if (getTableSubset("085") != null) {
					sb += getTableSubset("085");
				} else {
					sb += "Table Subset is null and may be accessed in the Tree View";
				}

				table.addCSCCell(sb);

			}

			table.addCSCCell("", 1, 2);

		

		return table.getCSCTable();
	}

	/**
	 * Method displayGurCashValues
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayGurCashValues() throws SummaryException,Exception {

	

			table = new CSCRtfTable(2);

			table.addCSCHeaderCell("GUARANTEED CASH VALUES", table.subHeading,
			        1, 1);

			StringBuffer sb = new StringBuffer();

			PlanRow pRow = SummaryUtils.returnPlanRowForTablePTRID(
			        getPlanRows(), "066", "T");

			if (pRow != null) {

				sb
				        .append("The Cash Values for this plan are defined in the Cash Values Business Rules (T066x), Subset");

				String tableSubset = getTableSubsetForVar("066", 'T');

				if (tableSubset != null) {
					sb.append(" " + tableSubset + " ");
				} else {
					sb.append(" Table Subset is null ");
				}

				sb.append("and may be accessed in the Tree view");
				table.addCSCCell(sb.toString());

			} else {

				table
				        .addCSCCell("There are no guaranteed cash values for this plan.");
			}

	
		return table.getCSCTable();
	}

	/**
	 * Method displayPolicyFees
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayPolicyFees() throws SummaryException,Exception {

	

			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("POLICY FEES", table.subHeading, 1, 1);

			Vector<Row> tt76TRows = getTT76TRows();

			if ((tt76TRows != null) && !tt76TRows.isEmpty()) {
				table
				        .addCSCCell("The Policy Fees for the plan are defined below :");

				Row tt76TRow = null;
				Hashtable billOptValues_67T = getAllowablevalues(
				        "BILL_OPTION_CD", "TT67T");
				Hashtable selNumValues_67T = getAllowablevalues(
				        "SELECTION_NUMBER", "TT67T");
				for (int i = 0; i < tt76TRows.size(); i++) {
					tt76TRow = tt76TRows.get(i);

					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(tt76TRow.getValueOf(FieldNames.TT76T_EFFECTIVE_DATE)));

					table.addCSCCell("BILL OPTION");
					table.addCSCCell(getCodeTrans(billOptValues_67T, tt76TRow
					        .getValueOf(FieldNames.TT76T_BILL_OPTION_CD)));

					table.addCSCCell("MAXIMUM FACE AMOUNT");
					table.addCSCCell(SummaryUtils.mulAndCurr(tt76TRow
					        .getValueOf(FieldNames.TT76T_MAX_COV_UNITS), 1000));

					table.addCSCCell("SELECT NUMBER");
					table.addCSCCell(getCodeTrans(selNumValues_67T, tt76TRow
					        .getValueOf(FieldNames.TT76T_SELECTION_NUMBER)));

					table.addCSCCell("FEE SIGN");
					table.addCSCCell(tt76TRow.getValueOf(FieldNames.TT76T_FEE_SIGN_IND));

					table.addCSCCell("ANNUAL FEE");
					table.addCSCCell(SummaryUtils.mulAndCurr(tt76TRow
					        .getValueOf(FieldNames.TT76T_ANN_POL_FEE), 1));

					table.addCSCCell("SEMI-ANNUAL FEE");
					table.addCSCCell(SummaryUtils.mulAndCurr(tt76TRow
					        .getValueOf(FieldNames.TT76T_SEMI_ANN_POL_FEE), 1));

					table.addCSCCell("QUARTERLY FEE");
					table.addCSCCell(SummaryUtils.mulAndCurr(tt76TRow
					        .getValueOf(FieldNames.TT76T_QUARTERLY_POL_FEE), 1));

					table.addCSCCell("MONTHLY FEE");
					table.addCSCCell(SummaryUtils.mulAndCurr(tt76TRow
					        .getValueOf(FieldNames.TT76T_MONTHLY_POL_FEE), 1));

					table.addCSCCell("");
					table.addCSCCell("");

				}

			} else {

				table.addCSCCell("There are no Policy Fees for this plan.");

			}
		
		return table.getCSCTable();
	}

	/**
	 * Method displayModalFactors
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayModalFactors() throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("MODAL FACTORS", table.subHeading, 1, 1);
			Hashtable billOptValues_73T = getAllowablevalues("BILL_OPTION_CD",
			        "TT73T");
			Hashtable selNumValues_73T = getAllowablevalues("SELECTION_NO",
			        "TT73T");
			table
			        .addCSCCell("The Modal Factors for bill frequencies other than annual for this plan are defined below");

			Vector<Row> tt73TRows = getTT73TRows();

			Row tt73TRow = null;

			for (int i = 0; i < tt73TRows.size(); i++) {
				tt73TRow = tt73TRows.get(i);

				table.addCSCCell("EFFECTIVE DATE");
				table.addCSCCell(formatDate(tt73TRow.getValueOf(FieldNames.TT73T_EFFECTIVE_DATE)));

				table.addCSCCell("BILL OPTIONS");
				table.addCSCCell(getCodeTrans(billOptValues_73T, tt73TRow
				        .getValueOf(FieldNames.TT73T_BILL_OPTION_CD)));

				table.addCSCCell("SELECT NUMBER");
				table.addCSCCell(getCodeTrans(selNumValues_73T, tt73TRow
				        .getValueOf(FieldNames.TT73T_SELECTION_NO)));

				table.addCSCCell("SEMI-ANNUAL FACTOR");
				table.addCSCCell(tt73TRow.getValueOf(FieldNames.TT73T_SEMI_ANNUAL_FACTOR));

				table.addCSCCell("QUARTERLY FACTOR");
				table.addCSCCell(tt73TRow.getValueOf(FieldNames.TT73T_QUARTERLY_FACTOR));

				table.addCSCCell("MONTHLY FACTOR");
				table.addCSCCell(tt73TRow.getValueOf(FieldNames.TT73T_MONTHLY_FACTOR));

				table.addCSCCell("");
				table.addCSCCell("");

			}
	
		return table.getCSCTable();
	}

	/**
	 * Method displaySplClassPremiums
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displaySplClassPremiums() throws SummaryException ,Exception{

		
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("SPECIAL CLASS PREMIUMS", table.subHeading,
			        1, 1);

			Vector<PlanRow> pRows = new Vector<PlanRow>();

			StringBuffer sb = new StringBuffer();

			pRows = SummaryUtils.returnPlanRowsForTablePTRID(getPlanRows(),
			        "012");
			Hashtable spClassValues_12 = getAllowablevalues("SPECIAL_CLASS_CD",
			        "T012X");
			Hashtable premClassValues_12 = getAllowablevalues(
			        "PREMIUM_CLASS_CD", "T012X");

			if (pRows.isEmpty()) {
				table.addCSCCell("There are no special classes for this plan");

			} else {

				table
				        .addCSCCell("The Special class annual premiums per unit are defined in the Annual Premium Per unit Business Rules(TT72T) and may be accessed in Tree View");

				Vector<Row> T012XRows = getT012XRows();

				Row t012XRow = null;

				for (int i = 0; i < T012XRows.size(); i++) {
					t012XRow = T012XRows.get(i);

					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(t012XRow.getValueOf(FieldNames.T012X_EFFECTIVE_DATE)));

					table.addCSCCell("SPECIAL CLASS");
					table.addCSCCell(getCodeTrans(spClassValues_12, t012XRow
					        .getValueOf(FieldNames.T012X_SPECIAL_CLASS_CD)));

					table.addCSCCell("PREMIUM CLASS");
					table.addCSCCell(getCodeTrans(premClassValues_12, t012XRow
					        .getValueOf(FieldNames.T012X_PREMIUM_CLASS_CD)));

					table.addCSCCell("MAXIMUM FACE AMT");
					table.addCSCCell(SummaryUtils.mulAndCurr(t012XRow
					        .getValueOf(FieldNames.T012X_MAX_COVG_UNITS), 1000));

					table.addCSCCell("CURRENT MALE");
					table.addCSCCell(t012XRow.getValueOf(FieldNames.T012X_MALE_ANN_PREMNO));

					table.addCSCCell("GUAR MALE");
					table.addCSCCell(t012XRow.getValueOf(FieldNames.T012X_MGUAR_MAXANN_PPU));

					table.addCSCCell("CURRENT FEMALE");
					table.addCSCCell(t012XRow.getValueOf(FieldNames.T012X_FMALE_ANN_PREMNO));

					table.addCSCCell("GUAR FEMALE");
					table.addCSCCell(t012XRow.getValueOf(FieldNames.T012X_FGUAR_MAXANN_PPU));

					table.addCSCCell("CURRENT UNISEX");
					table.addCSCCell(t012XRow.getValueOf(FieldNames.T012X_CUNISEX_ANN_PPU));

					table.addCSCCell("GUAR UNISEX");
					table.addCSCCell(t012XRow.getValueOf(FieldNames.T012X_GUNISEX_ANN_PPU));

					table.addCSCCell("CURRENT MALE/FEMALE");
					table.addCSCCell(t012XRow.getValueOf(FieldNames.T012X_CMALE_FEM_ANNPPU));

					table.addCSCCell("GUAR MALE/FEMALE");
					table.addCSCCell(t012XRow.getValueOf(FieldNames.T012X_GMALE_FEM_ANNPPU));

					table.addCSCCell("");
					table.addCSCCell("");

				}
			}

		
		return table.getCSCTable();
	}

	/**
	 * Method displayStdPremiums
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayStdPremiums() throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("STANDARD PREMIUMS", table.subHeading, 1, 1);

			table
			        .addCSCCell("The Standard annual premiums per unit are defined in the Annual Premium Per Unit Buisness Rules(TT72X) and may be accessed in Tree View");

			Vector<Row> TT74TRows = getTT74TRows();
			Row tt74TRow = null;
			Hashtable premClasscdeValues_74T = getAllowablevalues(
			        "PREMIUM_CLASS_CODE", "TT74T");
			for (int i = 0; i < TT74TRows.size(); i++) {
				tt74TRow = TT74TRows.get(i);

				table.addCSCCell("EFFECTIVE DATE");
				table.addCSCCell(formatDate(tt74TRow.getValueOf(FieldNames.TT74T_EFFECTIVE_DATE)));

				table.addCSCCell("PREMIUM CLASS");
				table.addCSCCell(getCodeTrans(premClasscdeValues_74T, tt74TRow
				        .getValueOf(FieldNames.TT74T_PREMIUM_CLASS_CODE)));

				table.addCSCCell("MAXIMUM POLICY FACE AMOUNT");
				table.addCSCCell(SummaryUtils.mulAndCurr(tt74TRow
				        .getValueOf(FieldNames.TT74T_MX_CVG_UNIT), 1000));

				table.addCSCCell("CURRENT MALE");
				table.addCSCCell(tt74TRow.getValueOf(FieldNames.TT74T_ML_ANNPRM_PUNIT_TE));

				table.addCSCCell("GUAR MALE");
				table.addCSCCell(tt74TRow.getValueOf(FieldNames.TT74T_ML_GR_MX_ANNPPU_TE));

				table.addCSCCell("CURRENT FEMALE");
				table.addCSCCell(tt74TRow.getValueOf(FieldNames.TT74T_FM_ANNPRM_PUNIT_TE));

				table.addCSCCell("GUAR FEMALE");
				table.addCSCCell(tt74TRow.getValueOf(FieldNames.TT74T_FM_GR_MX_ANNPPU_TE));

				table.addCSCCell("CURRENT UNISEX");
				table.addCSCCell(tt74TRow.getValueOf(FieldNames.TT74T_CU_UNISX_ANNPPU_TE));

				table.addCSCCell("GUAR UNISEX");
				table.addCSCCell(tt74TRow.getValueOf(FieldNames.TT74T_GR_UNISX_ANNPPU_TE));

				table.addCSCCell("CURRENT MALE/FEMALE");
				table.addCSCCell(tt74TRow.getValueOf(FieldNames.TT74T_CU_ML_FM_ANNPPU_TE));

				table.addCSCCell("GUAR MALE/FEMALE");
				table.addCSCCell(tt74TRow.getValueOf(FieldNames.TT74T_GR_ML_FM_ANNPPU_TE));

				table.addCSCCell("");
				table.addCSCCell("");
			}
		
		return table.getCSCTable();
	}

	/**
	 * Method displayPremiumClass
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayPremiumClass() throws SummaryException,Exception {

		
			table = new CSCRtfTable(1);
			table.addCSCHeaderCell("PREMIUM CLASSES", table.subHeading, 1, 1);
			table
			        .addCSCCell("The following premium classes are available with this plan");

			Vector<String> distPreClass = getPremiumClasses();

			String trans = null;
			String code = null;

			Hashtable premClassValues_74T = getAllowablevalues(
			        "PREMIUM_CLASS_CODE", "TT74T");
			for (int i = 0; i < distPreClass.size(); i++) {
				code = distPreClass.get(i);
		
				getCodeTrans(premClassValues_74T, code);
		
				if (trans == null) {
					trans = code;
					if (HighValueHandler.isAllAsterisks(trans)) {
						trans = "ALL";
					}

				}

				table.addCSCCell(trans);

			}
		
		return table.getCSCTable();
	}

	/**
	 * Constructor TradSummaryContent
	 */

	public TradSummaryContent() {
	}

	/**
	 * Method set_descp
	 * 
	 * @param sb
	 */

	public void set_descp(StringBuffer sb) {
		_descp = sb;
	}

	/**
	 * Method displayFaceAmtIncDecLimits
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayFaceAmtIncDecLimits() throws SummaryException,Exception {

	
			table = new CSCRtfTable(3);
			table.addCSCHeaderCell("FACE AMOUNT INCREASE/DECREASE LIMITS",
			        table.subHeading, 1, 3);

			Row t036xRow = null;
			Vector<Row> t036xVect = getT036XRows();

			if ((t036xVect != null) && !t036xVect.isEmpty()) {

				for (int i = 0; i < t036xVect.size(); i++) {

					t036xRow = t036xVect.get(i);

					table.addCSCCell("", 2, 1);

					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(t036xRow.getValueOf(FieldNames.T036X_EFFECTIVE_DATE)));

					table.addCSCCell("MAX POLICY DURATION");
					table.addCSCCell(t036xRow.getValueOf(FieldNames.T036X_MX_PLCY_DUR));

					table.addCSCCell("INCREASE", 4, 1);

					table.addCSCCell("MINIMUM GREATER OF", 2, 1);

					table.addCSCCell(SummaryUtils.mulAndCurr(t036xRow
					        .getValueOf(FieldNames.T036X_MIN_INCREASE_UNITS), 1000));
					table.addCSCCell(t036xRow.getValueOf(FieldNames.T036X_MIN_INCREASE_PCT)
					        + "% of current face amt");

					table.addCSCCell("MAXIMUM LESSER OF", 2, 1);

					table.addCSCCell(SummaryUtils.mulAndCurr(t036xRow
					        .getValueOf(FieldNames.T036X_MAX_INCREASE_UNITS), 1000));
					table.addCSCCell(t036xRow.getValueOf(FieldNames.T036X_MAX_INCREASE_PCT)
					        + "% of current face amt");

					table.addCSCCell("DECREASE", 4, 1);

					table.addCSCCell("MINIMUM GREATER OF", 2, 1);

					table.addCSCCell(SummaryUtils.mulAndCurr(t036xRow
					        .getValueOf(FieldNames.T036X_MIN_DECREASE_UNITS), 1000));
					table.addCSCCell(t036xRow.getValueOf(FieldNames.T036X_MIN_DECREASE_PCT)
					        + "% of current face amt");

					table.addCSCCell("MAXIMUM LESSER OF", 2, 1);

					table.addCSCCell(SummaryUtils.mulAndCurr(t036xRow
					        .getValueOf(FieldNames.T036X_MAX_DECREASE_UNITS), 1000));
					table.addCSCCell(t036xRow.getValueOf(FieldNames.T036X_MAX_DECREASE_PCT)
					        + "% of current face amt");

					table.addCSCCell("");
					table.addCSCCell("");
					table.addCSCCell("");

				}
			} else {

				table
				        .addCSCCell(
				                "There are no policy face amount increase or decrease limits for this Plan.",
				                1, 3);

			}

	
		return table.getCSCTable();
	}

	/**
	 * Method displayMinIssueAge
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public String displayMinIssueAge() throws Exception {

		return getTT04TRow().getValueOf(FieldNames.TT04T_MIN_ISSUE_AGE);

	}

	/**
	 * Method displayMaxIssueAge
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public String displayMaxIssueAge() throws Exception {
		return getTT04TRow().getValueOf(FieldNames.TT04T_MAX_ISSUE_AGE);
	}

	/**
	 * Method displayMinPolAmt
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public String displayMinPolAmt() throws Exception {

		double minPolAmt = 0;
		String s = "";


			minPolAmt = Double.parseDouble(getTT04TRow().getValueOf(FieldNames.TT04T_MIN_COVERAGE_UNITS));
			minPolAmt *= 1000;
			DecimalFormat df = new DecimalFormat("$#,###,###.##");

			s = df.format(minPolAmt).toString();

		return s;

	}

	/**
	 * Method displayMaxPolAmt
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public String displayMaxPolAmt() throws Exception {

		double maxPolAmt = 0;
		String s = "";

		
		maxPolAmt = Double.parseDouble(getTT04TRow().getValueOf(FieldNames.TT04T_MAX_COVERAGE_UNITS));
		maxPolAmt *= 1000;
		DecimalFormat df = new DecimalFormat("$#,###,###.##");

		s = df.format(maxPolAmt).toString();

		
		return s;
	}

	/**
	 * Method displayRidersAndBenefits
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayRidersAndBenefits() throws SummaryException ,Exception{

		StringBuffer sb = new StringBuffer();

		table = new CSCRtfTable(2);

	
			table.addCSCHeaderCell("RIDERS AND BENEFITS AVAILABLE",
			        table.subHeading, 1, 1);

			Vector<Row> hccRows = getTH01HRows();
			Vector<Row> t007xRows = getT007XRows();

			Hashtable hccRiderTypeValues_H01 = getAllowablevalues(
			        "HCC_RIDER_TYPE", "TH01H");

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

							table.addCSCCell("EFFECTIVE DATE");
							table.addCSCCell(formatDate(effDate));

							sb
							        .append("<table width=800 border=\"0\" cellspacing=\"2\" cellpadding=\"2\" align=\"left\">");

							if (row != null) {
								if (row.getValueOf(FieldNames.T007X_PREM_WAIVER_IND)
								        .equalsIgnoreCase("Y")) {

									table.addCSCCell("WAIVER OF PREMIUM", 1, 2);
								}

								if (row.getValueOf(FieldNames.T007X_SPOUSE_IND).equalsIgnoreCase("Y")) {

									table.addCSCCell("SPOUSE RIDER", 1, 2);
								}
								if (row.getValueOf(FieldNames.T007X_ACCDT_DTH_BENE_IND).equalsIgnoreCase(
								        "Y")) {

									table.addCSCCell(
									        "ACCIDENTAL DEATH BENEFITS", 1, 2);
								}

								if (row.getValueOf(FieldNames.T007X_CHILD_IND).equalsIgnoreCase("Y")) {

									table.addCSCCell("CHILD RIDER", 1, 2);
								}

								if (row.getValueOf(FieldNames.T007X_GRNT_PURCH_OPT_IND).equalsIgnoreCase(
								        "Y")) {

									table.addCSCCell(
									        "GUARANTEED PURCHASE OPTION", 1, 2);
								}

								if (row.getValueOf(FieldNames.T007X_PRIMARY_INS_IND)
								        .equalsIgnoreCase("Y")) {

									table.addCSCCell("PRINMARY INSURED", 1, 2);
								}

								if (row.getValueOf(FieldNames.T007X_FLEX_TERM_IND).equalsIgnoreCase("Y")) {

									table.addCSCCell("FLEXIBLE RIDER", 1, 2);
								}

								if (row.getValueOf(FieldNames.T007X_FAMILY_IND).equalsIgnoreCase("Y")) {

									table.addCSCCell("FAMILY RIDER", 1, 2);
								}

								if (row.getValueOf(FieldNames.T007X_ADDTL_INS_IND).equalsIgnoreCase("Y")) {

									table.addCSCCell(
									        "ADDITIONAL INSURED RIDER", 1, 2);
								}

								if (row.getValueOf(FieldNames.T007X_PUA_IND).equalsIgnoreCase("Y")) {

									table.addCSCCell("PAID-UP ADDITIONS RIDER",
									        1, 2);
								}

								if (row.getValueOf(FieldNames.T007X_POL_SPLIT_OPT_IND).equalsIgnoreCase(
								        "Y")) {

									table
									        .addCSCCell("POLICY SPLIT RIDER",
									                1, 2);
								}
								if (row.getValueOf(FieldNames.T007X_POLICY_CONT_IND)
								        .equalsIgnoreCase("Y")) {

									table.addCSCCell(
									        "POLICY CONTINUATION RIDER", 1, 2);
								}

								if (row.getValueOf(FieldNames.T007X_ACC_BENE_IND).equalsIgnoreCase("Y")) {

									table.addCSCCell(
									        "ACCELERATED BENEFIT RIDER", 1, 2);
								}
							}
							Row hrow = null;

							if ((hccRowsForEffDate != null)
							        && !hccRowsForEffDate.isEmpty()) {
								for (int j = 0; j < hccRowsForEffDate.size(); j++) {
									hrow = hccRowsForEffDate.get(j);
									if (hrow != null) {

										table.addCSCCell(getCodeTrans(
										        hccRiderTypeValues_H01, hrow
										                .getValueOf(FieldNames.TH01H_HCC_RIDER_TYPE)), 1,
										        2);
										

									}
								}
							}
						}

					}
					table.addCSCCell("");
					table.addCSCCell("");

				}
			}

	
		return table.getCSCTable();

	}

	/**
	 * Method displayFormNumbers
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayFormNumbers() throws SummaryException ,Exception{

		

			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("FORM NUMBERS ", table.subHeading, 1, 1);

			Row tt82tRow = null;
			Hashtable stateCodeValues_82T = getAllowablevalues("STATE_CODE",
			        "TT82T");
			if ((getTT82TRows() != null) && !getTT82TRows().isEmpty()) {

				table.addCSCCell("");
				for (int i = 0; i < getTT82TRows().size(); i++) {
					tt82tRow = getTT82TRows().get(i);

					table.addCSCCell("EFFECTIVE DATE");
					table.addCSCCell(formatDate(tt82tRow.getValueOf(FieldNames.TT82T_EFFECTIVE_DATE)));

					table.addCSCCell("ISSUE STATE");
					table.addCSCCell(getCodeTrans(stateCodeValues_82T, tt82tRow
					        .getValueOf(FieldNames.TT82T_STATE_CODE)));

					table.addCSCCell("FORM NUMBERS");
					table.addCSCCell(tt82tRow.getValueOf(FieldNames.TT82T_FORM_NUMBER));

					table.addCSCCell("");
					table.addCSCCell("");

				}
			} else {

				table
				        .addCSCCell("There are no Form Numbers defined for this Plan.");

			}

	
		return table.getCSCTable();
	}

	/**
	 * Method displayDescp
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayDescp() throws SummaryException,Exception {

	
			Hashtable insClassCodeValues_04T = getAllowablevalues(
			        "INS_CLASS_CODE", "TT04T");
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("DESCRIPTION", table.subHeading, 1, 1);

			_descp.append("This is a");
			if (SummaryUtils.hasTablePtrId(getPlanRows(), "TB3")) {
				_descp.append(" participating");
			} else {
				_descp.append(" non-participating ");
			}
			_descp.append(" ").append(
			        getCodeTrans(insClassCodeValues_04T, getTT04TRow()
			                .getValueOf(FieldNames.TT04T_INS_CLASS_CODE)));
			_descp.append(" plan that provides coverage ");
			_descp.append(getCovTerm());
			_descp.append(getLevelInd());
			_descp.append(getDeathBenefitAmtInd());

			table.addCSCCell(_descp.toString());


		return table.getCSCTable();
	}

	/**
	 * Method displayAgeDeter
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayAgeDeter() throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);
			table
			        .addCSCHeaderCell("AGE DETERMINATION ", table.subHeading,
			                1, 1);
			table.addCSCCell("");

			table.addCSCCell("How is insured's age calculated ? ",
			        1, 1);

			String ageDefCode = getTT04TRow().getValueOf(FieldNames.TT04T_AGE_DEF_CODE);
			String ageDefCodeTrans = null;

			// CscAssert.enable(56, true);
			// CscAssert.affirm(56,
			// ageDefCode.equalsIgnoreCase("C")
			// || ageDefCode.equalsIgnoreCase("L")
			// || ageDefCode.equalsIgnoreCase("N"), "Invalid Age_Def_Code from
			// the Source Database");

			if (!(ageDefCode.equalsIgnoreCase("C")
			        || ageDefCode.equalsIgnoreCase("L") || ageDefCode
			        .equalsIgnoreCase("N")))
				throw new SummaryException(
				        "Invalid Age_Def_Code from the Source Database");

			// ageDefCodeTrans =
			// AllowVal.getInstance().getCodeTranslation("AGE_DEF_CODE",
			// ageDefCode, null);

			Hashtable ageDefCodeValues_04T = getAllowablevalues("AGE_DEF_CODE",
			        "TT04T");
			ageDefCodeTrans = getCodeTrans(ageDefCodeValues_04T, ageDefCode);

			if (ageDefCodeTrans == null) {
				ageDefCodeTrans = ageDefCode;
			}

			// WMABASEIXI-4575 - just print translation
			table.addCSCCell(ageDefCodeTrans);

	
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
			table.addCSCHeaderCell("GENERAL POLICY INFORMATION:",
			        table.headingFont, 1, 2);

			table.addCSCHeaderCell("AGE DEFINITION CODE", table.subHeading, 1,
			        1);

			String temp = "This method defines when to calculate the age of the insured :\n";

			table.addCSCCell(temp, 1, 1);
			table.addInfoCell((Hashtable) hash.get("AGE_DEF_CODE"));

			table.addCSCHeaderCell("COVERAGE TERMINATION BASIS",
			        table.subHeading, 1, 1);

			temp = "The Coverage Termination Basis options indicate if the coverage is to be calculated as years or duration.  The options available are: \n";
			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("COV_TERM_BASIS"));

			table.addCSCHeaderCell("ANNUAL STATEMENT TYPE", table.subHeading,
			        1, 1);
			temp = "The Annual Statement Type controls which transactions are selected when producing an annual statement extract.  The options available are: \n";
			table.addCSCCell(temp);

			table.addInfoCell((Hashtable) hash.get("ANN_STMENT_TYPE"));

	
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
			table
			        .addCSCHeaderCell("LOAN INFORMATION:", table.headingFont,
			                1, 2);

			table.addCSCHeaderCell("ADVANCE/ARREARS INDICATOR",
			        table.subHeading, 1, 1);

			String temp = "The options available for Loan Interest Capitalization are: \n";

			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("ADV_ARR_IND"));

			table.addCSCHeaderCell("LOAN CAPITALIZATION RULE",
			        table.subHeading, 1, 1);

			temp = "Unpaid Loan Interest is capitalized annually at the end of the Loan Interest Billing Grace Period. \n";
			table.addCSCCell(temp);

			table.addCSCHeaderCell("LOAN CASH VALUE CALCULATION RULE",
			        table.subHeading, 1, 1);

			temp = "Loanable Cash Value can be calculated in one of three ways or not at all if so desired.  The options available are:\n";
			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("LOAN_CV_CALC_RULE"));

	

		return table.getCSCTable();
	}

	/**
	 * Method displayDeathBenifits
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayDeathBenifits(Hashtable hash) throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("DEATH BENEFITS:", table.headingFont, 1, 2);

			table.addCSCHeaderCell("DEATH BENEFIT AMOUNT INDICATOR",
			        table.subHeading, 1, 1);

			String temp = "The Death Benefit Amount Indicator defines the frequency, type of death benefit, and if the modal premium is to change as a result of the death benefit change.  The options available are:\n";

			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("DEATH_BEN_AMT_IND"));

			return table.getCSCTable();
	}

	/**
	 * Method displayAPLAppRules
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayAPLAppRules(Hashtable hash) throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("LAPSE/NFO OPTIONS:", table.headingFont, 1,
			        2);
			table.addCSCHeaderCell(
			        "AUTOMATIC PREMIUM LOAN AVAILABILITY INDICATOR",
			        table.subHeading, 1, 1);

			String temp = "The availability of the APL policy provisions allow the following available options:\n";

			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("AUTOPRLOANAVA_IND"));

			table.addCSCHeaderCell("APL APPLICATION RULE", table.subHeading, 1,
			        1);

			temp = "The following available options define how the APL will apply:\n";
			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("APL_APPL_RULE"));

			table.addCSCHeaderCell("APL LIMIT RULE", table.subHeading, 1, 1);

			temp = "The APL Limit Rule defines the action to be taken when the limit (if any) specified in the APL Application Rule is reached.  The APL Limit Rule options available are:\n";
			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("APL_LIMIT_RULE"));

	

		return table.getCSCTable();
	}

	/**
	 * Method displayETIAppRules
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayETIAppRules(Hashtable hash) throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell(
			        "EXTENDED TERM INSURANCE AVAILABILITY INDICATOR",
			        table.subHeading, 1, 1);

			String temp = "The availability of the ETI policy provisions allow the following options:\n";

			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("EXTTERMINSAVA_IND"));
			table.addCSCHeaderCell(
			        "EXTENDED TERM INSURANCE FACE AMOUNT CALCULATION RULE",
			        table.subHeading, 1, 1);

			temp = "The following options define the ETI face amount calculations available:\n";
			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("EXTTERMINSFA_CALC"));

		return table.getCSCTable();
	}

	/**
	 * Method displayRPUAppRules
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayRPUAppRules(Hashtable hash) throws SummaryException,Exception {

		
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("REDUCED PAID-UP AVAILABILITY INDICATOR",
			        table.subHeading, 1, 1);

			String temp = "The available options to indicate if RPU is available for a plan are:\n";

			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("REDAIDUPAVAIL_IND"));
			table.addCSCHeaderCell(
			        "REDUCED PAID-UP FACE AMOUNT CALCULATION RULE",
			        table.subHeading, 1, 1);

			temp = "The following options define the RPU face amount calculations available:\n";
			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("REDPADUPFAMT_CALC"));

			return table.getCSCTable();
	}

	/**
	 * Method displayVanishingPremRules
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayVanishingPremRules(Hashtable hash)
	        throws SummaryException,Exception{

		
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("VANISHING PREMIUM AVAILABILITY INDICATOR",
			        table.subHeading, 1, 1);

			String temp = "The following options define if the Vanishing Premium provision is available:\n";

			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("VP_PUAR_AVAIL_IND"));

			table.addCSCHeaderCell("VANISH SUFFICIENCY RULE", table.subHeading,
			        1, 1);

			temp = "The following available options define how sufficiency testing is calculated if full or partial vanish is requested:\n";
			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("VP_SUFF_RULE"));


		return table.getCSCTable();
	}

	/**
	 * Method displayNFOMethod
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayNFOMethod(Hashtable hash) throws SummaryException ,Exception{

	
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("AUTOMATIC NON-FORFEITURE OPTION",
			        table.subHeading, 1, 1);

			String temp = "The following options are available as a default value if the policyowner does not elect a non-forfeiture option: \n";

			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("AUTONONFORF_OPTION"));
			table.addCSCHeaderCell("NFO CALCULATION INDICATOR",
			        table.subHeading, 1, 1);

			temp = "The following options are available to define the NFO option to be exercised:\n";
			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("NFO_CALC_IND"));

	
		return table.getCSCTable();
	}

	/**
	 * Method displayModePremiums
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayModePremiums(Hashtable hash) throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("MODE PREMIUMS:", table.headingFont, 1, 2);

			table.addCSCHeaderCell("POLICY ASSEMBLY RULE", table.subHeading, 1,
			        1);

			String temp = "The following options are available to determine the sequence in which the annual premiums for each coverage, and coverage element, are combined to calculate a modal premium:\n";

			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("POL_ASSEMBLY_RULE"));
			table.addCSCHeaderCell("COVERAGE ASSEMBLY RULE", table.subHeading,
			        1, 1);

			temp = "The following options are available to determine how the annual premium per unit is determined: \n";
			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("COV_ASSEMBLY_RULE"));

			table.addCSCHeaderCell("GENERAL ROUNDING RULE", table.subHeading,
			        1, 1);

			temp = "The following options available determine how rounding occurs after each multiplication operation during modal premium calculation, except when the modal premium is the multiplier:\n";
			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("GEN_ROUND_RULE"));


		return table.getCSCTable();
	}

	/**
	 * Method displayGuaranteedCashValues
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayGuaranteedCashValues(Hashtable hash)
	        throws SummaryException ,Exception{

	
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("GUARANTEED CASH VALUES:",
			        table.headingFont, 1, 2);

			table.addCSCHeaderCell("CASH VALUE METHOD", table.subHeading, 1, 1);

			String temp = "The following options are available:\n";

			table.addCSCCell(temp);
			table.addInfoCell((Hashtable) hash.get("CASH_VALUE_METHOD"));


		return table.getCSCTable();
	}

	/**
	 * Method displayChargesAndFees
	 * 
	 * @param hash
	 * @return
	 * @throws SummaryException
	 */

	public Table displayChargesAndFees(Hashtable hash) throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);
			table
			        .addCSCHeaderCell("CHARGES AND FEES:", table.headingFont,
			                1, 2);

			table.addCSCHeaderCell("TRANSACTION FEES", table.subHeading, 1, 1);
			String str = "Transaction Fees may be charged for a Policy Face Decrease or a Policy Face Increase transaction. Transaction Fees can vary by Effective Date, Transaction Code, Maximum Coverage Units, Cumulative premiums Paid to Date, Maximum Transaction Fees to Date, Memo Code, and/or User Area. Transaction Fees are simple banded only for Coverage Units.";

			table.addCSCCell(str, 1, 1);

	

		return table.getCSCTable();
	}

	/**
	 * Method displayIssueAgeLimits
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayIssueAgeLimits() throws SummaryException,Exception {

	
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("ISSUE AGE LIMITS", table.subHeading, 1, 1);
			table.addCSCCell("");

			table.addCSCCell("MINIMUM ISSUE AGE");
			table.addCSCCell(displayMinIssueAge());

			table.addCSCCell("MAXIMUM ISSUE AGE");
			table.addCSCCell(displayMaxIssueAge());

		return table.getCSCTable();
	}

	/**
	 * Method displayPolFaceAmtLimits
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayPolFaceAmtLimits() throws SummaryException ,Exception{

	
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("POLICY FACE AMOUNT LIMITS",
			        table.subHeading, 1, 1);
			table.addCSCCell("");

			table.addCSCCell("MINIMUM POLICY FACE AMOUNT");
			table.addCSCCell(displayMinPolAmt());

			table.addCSCCell("MAXIMUM POLICY FACE AMOUNT");
			table.addCSCCell(displayMaxPolAmt());

		return table.getCSCTable();
	}

}
