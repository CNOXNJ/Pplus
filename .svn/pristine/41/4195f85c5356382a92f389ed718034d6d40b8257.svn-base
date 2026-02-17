package com.csc.fsg.life.pw.web.actions.plansummary;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Vector;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Date;
import java.util.HashSet;

import org.apache.commons.logging.Log;


import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.Constants;
import com.lowagie.text.Table;

import com.csc.fsg.life.pw.web.avm.PlanNameAssistent;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

import com.csc.fsg.life.pw.web.actions.plansummary.utils.SummaryUtils;
import com.csc.fsg.life.pw.web.actions.plansummary.utils.AnnuityUtils;

import com.csc.fsg.life.pw.web.utils.HighValueHandler;

/* Modifications: T0103, T0091 */

/**
 * PayoutSummaryContent: Section handlers for Payout Plan Summary
 */
public class PayoutSummaryContent extends AnnuityUtils {

	private static Log _log = PWServerLogManager
	        .getLog(PayoutSummaryContent.class.getPackage().getName());

	private CSCRtfTable table = null;

	private static final String DISPLAY_DATE_FORMAT = "yyyy-MM-dd";

	public PayoutSummaryContent() {
		super();
		// refactor plan key
		//set_planType("W"); // payout plan
	}

	/**
	 * displaySection: Call appropriate section handler based on "type" param
	 * 
	 * @param type -
	 *            the specific section to call
	 * @param title -
	 *            text to use for the section title
	 * @param xlateMap -
	 *            text translations
	 * @return
	 * @throws SummaryException
	 */
	public Table displaySection(String type, String title, HashMap<String, String> xlateMap)  throws Exception{
		Table ret = null;

		long t = System.currentTimeMillis();

		if (type.equals("product"))
			ret = displayProductName(title, xlateMap);
		else if (type.equals("marketSegment"))
			ret = displayMarketSegment(title, xlateMap);
		else if (type.equals("stateAvailability"))
			ret = displayStateAvailability(title, xlateMap);
		else if (type.equals("benefitDescriptors"))
			ret = displayBenefitDescriptors(title, xlateMap);
		else if (type.equals("paymentSeriesCodes"))
			ret = displayPaymentSeriesCodes(title, xlateMap);
		else if (type.equals("purchaseSeriesCodes"))
			ret = displayPurchaseSeriesCodes(title, xlateMap);
		else if (type.equals("ablSeriesCodes"))
			ret = displayAutoBenefitLeveling(title, xlateMap);
		else if (type.equals("assumedInterestRates"))
			ret = displayAssumedInterestRates(title, xlateMap);
		else if (type.equals("purchaseAgeRule"))
			ret = displayPurchaseAgeRule(title, xlateMap);
		else if (type.equals("purchaseLimits"))
			ret = displayPurchaseLimits(title, xlateMap);
		else if (type.equals("fundXferLimits"))
			ret = displayFundTransferLimits(title, xlateMap);
		else if (type.equals("surrenderLimits"))
			ret = displaySurrenderLimits(title, xlateMap);
		else if (type.equals("surrenderCharges"))
			ret = displaySurrenderCharges(title, xlateMap);
		else if (type.equals("transactionFees"))
			ret = displayTransactionFees(title, xlateMap);
		else if (type.equals("policyFee"))
			ret = displayPolicyFee(title, xlateMap);
		else if (type.equals("allocationModels"))
			ret = displayAllocationModels(title, xlateMap);
		else if (type.equals("fundInfo"))
			ret = displayFundInfo(title, xlateMap);
		else if (type.equals("guarRates"))
			ret = displayFixedRates(title, xlateMap, "guaranteed");
		else if (type.equals("excessRates"))
			ret = displayFixedRates(title, xlateMap, "excess");
		else if (type.equals("settlRates"))
			ret = displayFixedRates(title, xlateMap, "settlement");
		else if (type.equals("commutedRates"))
			ret = displayFixedRates(title, xlateMap, "commuted");
		else if (type.equals("dca"))
			ret = displayDCA(title, xlateMap);
		else if (type.equals("features"))
			ret = displayFeatures(title, xlateMap);

		if (_log.isDebugEnabled()) {
			_log.debug("PayoutSummaryContent.displaySection: section '" + title
			        + "' took " + (System.currentTimeMillis() - t) + " ms");
		}

		return ret;
	}

	private Table displayProductName(String title, HashMap<String, String> xlateMap) throws Exception {

		CSCRtfTable table = null;

		
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			// try to get a plan name for selected plan
			// refactor plan key.
			PlanTO plan = new PlanTO(planCriteria);
			/*
			PlanObject pnc = new PlanObject();
			pnc.setEnvironment(environment.getId());
			pnc.setCompany(_companyCode);
			pnc.setProductCode(_productCode);
			pnc.setPlanCode(_planCode);
			pnc.setIssueState(_issueState);
			pnc.setLOB(_lob);
			pnc.setEffectiveDate(_effDate);
			pnc.setPlanType(_planType);
			*/

			String planCodeTrans = null;

		
			planCodeTrans = PlanNameAssistent.getPlanName(plan);
		
			table.addCSCCell(xlateMap.get("productName"));
			if (planCodeTrans != null) {
				table.addCSCCell(planCodeTrans);
			} else {
				table.addCSCCell(plan.getPlanCode());
			}

			table.addCSCCell(xlateMap.get("asOfDate"));
			SimpleDateFormat fmt = new SimpleDateFormat(DISPLAY_DATE_FORMAT);
			table.addCSCCell(fmt.format(get_asOfDate()));

			table.addCSCCell(" ");
			table.addCSCCell(" ");

		

		return table.getCSCTable();
	}

	private Table displayMarketSegment(String title, HashMap<String, String> xlateMap)  throws Exception{

		
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			Hashtable lobCodesAndTrans = getLobCodesAndTransFromTW04X(get_asOfDate());

			if ( !HighValueHandler.isAllAsterisks(planCriteria.getLineOfBusiness()) ) {
				// specific lob for this plan
				table.addCSCCell( getSpecificLOBTrans(planCriteria.getLineOfBusiness()) );
				table.addCSCCell(" ");
			} else if (lobCodesAndTrans.isEmpty()) {
				addNoneMsg(table, xlateMap);
			} else {
				Set entries = lobCodesAndTrans.entrySet();
				Iterator it = entries.iterator();
				while (it.hasNext()) {
					Map.Entry entry = (Map.Entry) it.next();
					if ((entries.size() == 1)
					        && HighValueHandler.isAllAsterisks((String) entry
					                .getKey())) {
						addNoneMsg(table, xlateMap);
					} else {
						table.addCSCCell(entry.getKey() + "-"
						        + entry.getValue());
						table.addCSCCell(" ");
					}
				}
				table.addCSCCell(" ");
				table.addCSCCell(" ");
			}

			return table.getCSCTable();
	

	}

	private Table displayStateAvailability(String title, HashMap<String, String> xlateMap)  throws Exception{
		CSCRtfTable table = null;

		
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;

			String statCode = null;
			for (int i = 0; i < getStatCodes().size(); i++) {
				statCode = getStatCodes().get(i);

				trans = xlateMap.get("statCompany");
				table.addCSCCell((trans == null) ? " " : trans
				        + ": "
				        + SummaryUtils.dispAllIFHighValues(statCode,
				                getStatCodes().size()));

				Object[] issueStates = getIssueStates(statCode).toArray();
				Arrays.sort(issueStates);

				String states = "";
				for (Object issueState : issueStates) {
					states += ((String) issueState).trim() + ", ";
				}
				states = states.substring(0, states.length() - 2);

				table.addCSCCell(states.toUpperCase());
			}
			table.addCSCCell(" ");
			table.addCSCCell(" ");
		

		return table.getCSCTable();
	}

	private void addNoneMsg(CSCRtfTable table, HashMap<String, String> xlateMap)  throws Exception{
	
			String trans = null;
			trans = xlateMap.get("noneMsg");
			table.addCSCCell((trans == null) ? " " : trans);
			table.addCSCCell(" ");
			table.addCSCCell(" ");
			table.addCSCCell(" ");
		
	}

	private Table displayBenefitDescriptors(String title, HashMap<String, String> xlateMap) throws Exception {

		
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;

			Hashtable benDescTrans = getAllowablevalues("BEN_DESCRP_CODE",
			        "TW15X");
			Hashtable pymtSeriesTrans = getAllowablevalues("PYMT_SERIES_CODE",
			        "TW15X");

			// get TW15X rows for this plan and as of date
			Vector<Row> TW15XRows = getTW15XRows(get_asOfDate());
			if (TW15XRows == null || TW15XRows.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				Iterator<Row> it = TW15XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					trans = xlateMap.get("effDate");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.TW15X_EFFECTIVE_DATE));

					trans = xlateMap.get("benDescCode");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(benDescTrans, row
					        .getValueOf(FieldNames.TW15X_BENEFIT_DESCRIPTOR)));

//					trans = (String) xlateMap.get("benSegment");
//					table.addCSCCell((trans == null) ? " " : trans);
//					table.addCSCCell(row.getValueOf(FieldNames.TW15X_BEN_SEGMNT));

					trans = xlateMap.get("paymentSeriesCode");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(pymtSeriesTrans, row
					        .getValueOf(FieldNames.TW15X_SEQUENCE_NUMBER)));

					table.addCSCCell(" ");
					table.addCSCCell(" ");
				}
			}

			return table.getCSCTable();
		

	}

	private Table displayPaymentSeriesCodes(String title, HashMap<String, String> xlateMap) throws Exception {

		
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;

			Hashtable sexCodeTrans = getAllowablevalues("SEX_CODE", "TW05X");
			Hashtable lobTrans = getAllowablevalues("LOB_CODE", "TW05X");
			Hashtable memoTrans = getAllowablevalues("MEMO_CODE", "TW05X");
			Hashtable statTrans = getAllowablevalues("STATUTORY_CODE", "TW05X");
			Hashtable benDescTrans = getAllowablevalues("BEN_DESC_CODE",
			        "TW05X");
			Hashtable fixedTrans = getAllowablevalues("FXD_PYMT_SER_CD",
			        "TW05X");
			Hashtable varTrans = getAllowablevalues("VAR_PYMT_SER_CD", "TW05X");

			// get TW05X rows for this plan and as of date
			Vector<Row> TW05XRows = getTW05XRows(get_asOfDate());
			if (TW05XRows == null || TW05XRows.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				HashSet<String> combos = new HashSet<String>();
				Iterator<Row> it = TW05XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();

					// key for unique combos
					String key = row.getValueOf(FieldNames.TW05X_EFFECTIVE_DATE)
					        + row.getValueOf(FieldNames.TW05X_STATUTORY_CODE) + row.getValueOf(FieldNames.TW05X_LOB_CODE)
					        + row.getValueOf(FieldNames.TW05X_BENEFIT_DESCRIPTOR) + row.getValueOf(FieldNames.TW05X_SEX_CODE)
					        + row.getValueOf(FieldNames.TW05X_MEMO_CODE) + row.getValueOf(FieldNames.TW05X_FXD_PYMT_SER_CD)
					        + row.getValueOf(FieldNames.TW05X_VAR_PYMT_SER_CD);

					if (!combos.contains(key)) {
						combos.add(key);

						trans = xlateMap.get("statCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(statTrans, row
						        .getValueOf(FieldNames.TW05X_STATUTORY_CODE)));

						trans = xlateMap.get("lob");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(lobTrans, row
						        .getValueOf(FieldNames.TW05X_LOB_CODE)));

						trans = xlateMap.get("effDate");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row.getValueOf(FieldNames.TW05X_EFFECTIVE_DATE));

						trans = xlateMap.get("benDescCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(benDescTrans, row
						        .getValueOf(FieldNames.TW05X_BENEFIT_DESCRIPTOR)));

						trans = xlateMap.get("sexCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(sexCodeTrans, row
						        .getValueOf(FieldNames.TW05X_SEX_CODE)));

						trans = xlateMap.get("memoCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(memoTrans, row
						        .getValueOf(FieldNames.TW05X_MEMO_CODE)));

						trans = xlateMap.get("fixedCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(fixedTrans, row
						        .getValueOf(FieldNames.TW05X_FXD_PYMT_SER_CD)));

						trans = xlateMap.get("varCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(varTrans, row
						        .getValueOf(FieldNames.TW05X_VAR_PYMT_SER_CD)));

						table.addCSCCell(" ");
						table.addCSCCell(" ");
					}
				}
			}

			return table.getCSCTable();
	

	}

	private Table displayPurchaseSeriesCodes(String title, HashMap<String, String> xlateMap) throws Exception {

		
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;

			Hashtable sexCodeTrans = getAllowablevalues("SEX_CODE", "TW05X");
			Hashtable lobTrans = getAllowablevalues("LOB_CODE", "TW05X");
			Hashtable memoTrans = getAllowablevalues("MEMO_CODE", "TW05X");
			Hashtable statTrans = getAllowablevalues("STATUTORY_CODE", "TW05X");
			Hashtable benDescTrans = getAllowablevalues("BEN_DESC_CODE",
			        "TW05X");
			Hashtable fixedTrans = getAllowablevalues("FXD_PUR_SER_CD", "TW05X");
			Hashtable varTrans = getAllowablevalues("VAR_PUR_SER_CD", "TW05X");

			// get TW05X rows for this plan and as of date
			Vector<Row> TW05XRows = getTW05XRows(get_asOfDate());
			if (TW05XRows == null || TW05XRows.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				HashSet<String> combos = new HashSet<String>();
				Iterator<Row> it = TW05XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();

					// key for unique combos
					String key = row.getValueOf(FieldNames.TW05X_EFFECTIVE_DATE)
					        + row.getValueOf(FieldNames.TW05X_STATUTORY_CODE) + row.getValueOf(FieldNames.TW05X_LOB_CODE)
					        + row.getValueOf(FieldNames.TW05X_BENEFIT_DESCRIPTOR) + row.getValueOf(FieldNames.TW05X_SEX_CODE)
					        + row.getValueOf(FieldNames.TW05X_MEMO_CODE) + row.getValueOf(FieldNames.TW05X_FXD_PUR_SER_CD)
					        + row.getValueOf(FieldNames.TW05X_VAR_PUR_SER_CD);

					if (!combos.contains(key)) {
						combos.add(key);

						trans = xlateMap.get("statCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(statTrans, row
						        .getValueOf(FieldNames.TW05X_STATUTORY_CODE)));

						trans = xlateMap.get("lob");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(lobTrans, row
						        .getValueOf(FieldNames.TW05X_LOB_CODE)));

						trans = xlateMap.get("effDate");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row.getValueOf(FieldNames.TW05X_EFFECTIVE_DATE));

						trans = xlateMap.get("benDescCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(benDescTrans, row
						        .getValueOf(FieldNames.TW05X_BENEFIT_DESCRIPTOR)));

						trans = xlateMap.get("sexCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(sexCodeTrans, row
						        .getValueOf(FieldNames.TW05X_SEX_CODE)));

						trans = xlateMap.get("memoCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(memoTrans, row
						        .getValueOf(FieldNames.TW05X_MEMO_CODE)));

						trans = xlateMap.get("fixedCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(fixedTrans, row
						        .getValueOf(FieldNames.TW05X_FXD_PUR_SER_CD)));

						trans = xlateMap.get("varCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(varTrans, row
						        .getValueOf(FieldNames.TW05X_VAR_PUR_SER_CD)));

						table.addCSCCell(" ");
						table.addCSCCell(" ");
					}
				}
			}

			return table.getCSCTable();
	

	}

	private Table displayAutoBenefitLeveling(String title, HashMap<String, String> xlateMap) throws Exception {

	
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;

			Hashtable sexCodeTrans = getAllowablevalues("SEX_CODE", "TW05X");
			Hashtable lobTrans = getAllowablevalues("LOB_CODE", "TW05X");
			Hashtable memoTrans = getAllowablevalues("MEMO_CODE", "TW05X");
			Hashtable statTrans = getAllowablevalues("STATUTORY_CODE", "TW05X");
			Hashtable benDescTrans = getAllowablevalues("BEN_DESC_CODE",
			        "TW05X");

			// get TW05X rows for this plan and as of date
			Vector<Row> TW05XRows = getTW05XRows(get_asOfDate());
			if (TW05XRows == null || TW05XRows.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				HashSet<String> combos = new HashSet<String>();
				Iterator<Row> it = TW05XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();

					// key for unique combos
					String key = row.getValueOf(FieldNames.TW05X_EFFECTIVE_DATE)
			        + row.getValueOf(FieldNames.TW05X_STATUTORY_CODE) + row.getValueOf(FieldNames.TW05X_LOB_CODE)
			        + row.getValueOf(FieldNames.TW05X_BENEFIT_DESCRIPTOR) + row.getValueOf(FieldNames.TW05X_SEX_CODE)
			        + row.getValueOf(FieldNames.TW05X_MEMO_CODE) + row.getValueOf(FieldNames.TW05X_ABL_PUR_SER_CD)
			        + row.getValueOf(FieldNames.TW05X_ABL_PYMT_SER_CD);

					if (!combos.contains(key)) {
						combos.add(key);

						trans = xlateMap.get("statCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(statTrans, row
						        .getValueOf(FieldNames.TW05X_STATUTORY_CODE)));

						trans = xlateMap.get("lob");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(lobTrans, row
						        .getValueOf(FieldNames.TW05X_LOB_CODE)));

						trans = xlateMap.get("effDate");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row.getValueOf(FieldNames.TW05X_EFFECTIVE_DATE));

						trans = xlateMap.get("benDescCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(benDescTrans, row
						        .getValueOf(FieldNames.TW05X_BENEFIT_DESCRIPTOR)));

						trans = xlateMap.get("sexCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(sexCodeTrans, row
						        .getValueOf(FieldNames.TW05X_SEX_CODE)));

						trans = xlateMap.get("memoCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(memoTrans, row
						        .getValueOf(FieldNames.TW05X_MEMO_CODE)));

						trans = xlateMap.get("ablPurchaseCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row.getValueOf(FieldNames.TW05X_ABL_PUR_SER_CD));

						trans = xlateMap.get("ablPaymentCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row.getValueOf(FieldNames.TW05X_ABL_PYMT_SER_CD));

						table.addCSCCell(" ");
						table.addCSCCell(" ");
					}
				}
			}

			return table.getCSCTable();
	
	}

	private Table displayAssumedInterestRates(String title, HashMap<String, String> xlateMap) throws Exception {

			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;

			Vector<Row> TW65XRows = getTW65XRows(get_asOfDate());
			if (TW65XRows == null || TW65XRows.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				Iterator<Row> it = TW65XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();

					trans = xlateMap.get("effDate");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.TW65X_EFFECTIVE_DATE));

					trans = xlateMap.get("assumedIntRate");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.TW65X_ASSUMED_INT_RATE));

					table.addCSCCell(" ");
					table.addCSCCell(" ");
				}
			}

			return table.getCSCTable();
		

	}

	private Table displayPurchaseAgeRule(String title, HashMap<String, String> xlateMap)  throws Exception{

	
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;

			// get TW54X rows for this plan and as of date
			Vector<Row> TW54XRows = getTW54XRows(get_asOfDate());
			if (TW54XRows == null || TW54XRows.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				// Filter rows to unique purchase series codes with
				// effective date closest to as of date.
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				HashMap<String, Row> finalRows = new HashMap<String, Row>();
				Iterator<Row> it = TW54XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					String key = row.getValueOf(FieldNames.TW54X_PURCH_SERIES_CODE);
					Row mapRow = null;
					if (finalRows.containsKey(key)) {
						mapRow = finalRows.get(key);
						Date rowDate = dbFmt.parse(row.getValueOf(FieldNames.TW54X_EFFECTIVE_DATE));
						Date mapRowDate = dbFmt
						        .parse(mapRow.getValueOf(FieldNames.TW54X_EFFECTIVE_DATE));
						if (rowDate.after(mapRowDate))
							finalRows.put(key, row); // replace with later
						// date
					} else {
						finalRows.put(key, row);
					}
				}

				Hashtable purSeriesCodeTrans = getAllowablevalues(
				        "PUR_SERIES_CODE", "TW54X");
				Hashtable ageRuleTrans = getAllowablevalues("AGE_RULE", "TW54X");

				Set entries = finalRows.entrySet();
				it = entries.iterator();
				while (it.hasNext()) {
					Map.Entry entry = (Map.Entry) it.next();
					Row row = (Row) entry.getValue();

					trans = xlateMap.get("purchaseSeriesCode");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(purSeriesCodeTrans, row
					        .getValueOf(FieldNames.TW54X_PURCH_SERIES_CODE)));

					trans = xlateMap.get("effDate");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.TW54X_EFFECTIVE_DATE));

					trans = xlateMap.get("ageDetermination");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(ageRuleTrans, row
					        .getValueOf(FieldNames.TW54X_AGE_RULE)));

					table.addCSCCell(" ");
					table.addCSCCell(" ");
				}
			}

			return table.getCSCTable();


	}

	private Table displayPurchaseLimits(String title, HashMap<String, String> xlateMap)  throws Exception{

		
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;

			// get TW04X rows for this plan and as of date
			Vector<Row> TW04XRows = getTW04XRows(get_asOfDate());
			if (TW04XRows == null || TW04XRows.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				// Filter rows to unique LOB codes with
				// effective date closest to as of date.
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				HashMap<String, Row> finalRows = new HashMap<String, Row>();
				Iterator<Row> it = TW04XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					String key = row.getValueOf(FieldNames.TW04X_LOB_CODE);
					Row mapRow = null;
					if (finalRows.containsKey(key)) {
						mapRow = finalRows.get(key);
						Date rowDate = dbFmt.parse(row.getValueOf(FieldNames.TW04X_EFFECTIVE_DATE));
						Date mapRowDate = dbFmt
						        .parse(mapRow.getValueOf(FieldNames.TW04X_EFFECTIVE_DATE));
						if (rowDate.after(mapRowDate))
							finalRows.put(key, row); // replace with later
						// date
					} else {
						finalRows.put(key, row);
					}
				}

				Hashtable lobTrans = getAllowablevalues("LOB_CODE", "TW04X");

				Set entries = finalRows.entrySet();
				it = entries.iterator();
				while (it.hasNext()) {
					Map.Entry entry = (Map.Entry) it.next();
					Row row = (Row) entry.getValue();

					trans = xlateMap.get("lob");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(lobTrans, row.getValueOf(FieldNames.TW04X_LOB_CODE)));

					trans = xlateMap.get("minPurchase");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(SummaryUtils.toCurrency(row
					        .getValueOf(FieldNames.TW04X_MIN_PURCH_AMT)));

					trans = xlateMap.get("maxPurchase");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(SummaryUtils.toCurrency(row
					        .getValueOf(FieldNames.TW04X_MAX_PURCH_AMT)));

					trans = xlateMap.get("minBenefit");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(SummaryUtils.toCurrency(row
					        .getValueOf(FieldNames.TW04X_MIN_MODAL_BEN)));

					table.addCSCCell(" ");
					table.addCSCCell(" ");
				}
			}

			return table.getCSCTable();
	
	}

	private Table displayFundTransferLimits(String title, HashMap<String, String> xlateMap) throws Exception {

	
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;

			// get TW04X rows for this plan and as of date
			Vector<Row> TW04XRows = getTW04XRows(get_asOfDate());
			if (TW04XRows == null || TW04XRows.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				// Filter rows to unique LOB codes with
				// effective date closest to as of date.
				SimpleDateFormat dbFmt = new SimpleDateFormat(
				        Constants.DB_DATE_FORMAT);
				HashMap<String, Row> finalRows = new HashMap<String, Row>();
				Iterator<Row> it = TW04XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();
					String key = row.getValueOf(FieldNames.TW04X_LOB_CODE);
					Row mapRow = null;
					if (finalRows.containsKey(key)) {
						mapRow = finalRows.get(key);
						Date rowDate = dbFmt.parse(row.getValueOf(FieldNames.TW04X_EFFECTIVE_DATE));
						Date mapRowDate = dbFmt
						        .parse(mapRow.getValueOf(FieldNames.TW04X_EFFECTIVE_DATE));
						if (rowDate.after(mapRowDate))
							finalRows.put(key, row); // replace with later
						// date
					} else {
						finalRows.put(key, row);
					}
				}

				Hashtable lobTrans = getAllowablevalues("LOB_CODE", "TW04X");
				Hashtable fundTransferIndTrans = getAllowablevalues(
				        "FUND_TXFR_IND", "TW04X");
				Hashtable memoTrans = getAllowablevalues("MEMO_CODE", "T040X");

				Set entries = finalRows.entrySet();
				it = entries.iterator();
				while (it.hasNext()) {
					Map.Entry entry = (Map.Entry) it.next();
					Row row = (Row) entry.getValue();

					trans = xlateMap.get("lob");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(lobTrans, row.getValueOf(FieldNames.TW04X_LOB_CODE)));

					trans = xlateMap.get("fundXferBasis");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(fundTransferIndTrans, row
					        .getValueOf(FieldNames.TW04X_FUND_TRAN_IND)));

					trans = xlateMap.get("numXfers");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.TW04X_NUMBER_TRNFR));

					trans = xlateMap.get("numFreeXfers");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.TW04X_NUMBER_FREE_TRNFR));

					table.addCSCCell(" ");
					table.addCSCCell(" ");
				}

				// now display any T040X entries
				Vector<Row> T040XRows = getT040XRows(get_asOfDate());
				if (T040XRows == null || T040XRows.size() == 0) {
					table
					        .addCSCCell("There are no transfer limits for this plan.");
				} else {
					it = T040XRows.iterator();
					while (it.hasNext()) {
						Row row = it.next();

						trans = xlateMap.get("fundNum");
						table.addCSCCell((trans == null) ? " " : trans);
						String fundNum = row.getValueOf(FieldNames.T040X_FUND_NUMBER);
						String fundName = translateFundName(fundNum);
						table.addCSCCell(fundNum + " - " + fundName);

						trans = xlateMap.get("effDate");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row.getValueOf(FieldNames.T040X_EFFECTIVE_DATE));

						trans = xlateMap.get("memoCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(memoTrans, row
						        .getValueOf(FieldNames.T040X_MEMO_CODE)));

						trans = xlateMap.get("minRemainBal");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(SummaryUtils.toCurrency(row
						        .getValueOf(FieldNames.T040X_MIN_REMAIN_BAL)));

						trans = xlateMap.get("minRemainUnits");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row.getValueOf(FieldNames.T040X_MIN_REMAIN_UNITS));

						trans = xlateMap.get("minRemainPct");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row.getValueOf(FieldNames.T040X_MIN_PERCENT_REMAIN));

						table.addCSCCell(" ");
						table.addCSCCell(" ");
					}
				}
			}

			return table.getCSCTable();
	
	}

	private Table displaySurrenderLimits(String title, HashMap<String, String> xlateMap)  throws Exception{

	
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;

			Hashtable trxCodeTrans = getAllowablevalues("TRX_CODE", "TAB1F");
			Hashtable pnltyBasisTrans = getAllowablevalues("PNLTY_BASE_IND",
			        "TAB1F");
			Hashtable basisTrans = getAllowablevalues("ALLOW_SURR_YR_IND",
			        "TA33F");
			Hashtable memoTrans = getAllowablevalues("MEMO_CODE", "TAB1F");
			Hashtable comparTrans = getAllowablevalues("COMPARISON_CODE",
			        "TAB1F");
			Hashtable userTrans = getAllowablevalues("USER_METHOD", "TAB1F");

			// T000X -> TAB1F -> TA33F
			Vector<Row> TAB1FRows = getTAB1FRows(get_asOfDate());
			if (TAB1FRows == null || TAB1FRows.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				Iterator<Row> it1 = TAB1FRows.iterator();
				while (it1.hasNext()) {
					Row row1 = it1.next();
					Row rowA33 = getTA33FRow(row1);

					if (rowA33 != null) {
						trans = xlateMap.get("trxCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(trxCodeTrans, row1
						        .getValueOf(FieldNames.TAB1F_TRX_CODE)));

						trans = xlateMap.get("fundNum");
						table.addCSCCell((trans == null) ? " " : trans);
						String fundNum = row1.getValueOf(FieldNames.TAB1F_FUND_NUMBER);
						String fundName = translateFundName(fundNum);
						table.addCSCCell(fundNum + " - " + fundName);

						trans = xlateMap.get("effDate");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row1.getValueOf(FieldNames.TAB1F_EFFECTIVE_DATE));

						trans = xlateMap.get("polYrDuration");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row1.getValueOf(FieldNames.TAB1F_POL_YR_DURATION));

						trans = xlateMap.get("calYrDuration");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row1.getValueOf(FieldNames.TAB1F_CAL_YR_DURATION));

						trans = xlateMap.get("maxIssueAge");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row1.getValueOf(FieldNames.TAB1F_MAX_ISSUE_AGE));

						trans = xlateMap.get("yrsToMaturity");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row1.getValueOf(FieldNames.TAB1F_YRS_TO_MATURITY));

						trans = xlateMap.get("comparisonCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(comparTrans, row1
						        .getValueOf(FieldNames.TAB1F_COMPARISON_CODE)));

						trans = xlateMap.get("userCompData");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row1.getValueOf(FieldNames.TAB1F_USER_COMP_DATA));

						trans = xlateMap.get("memoCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(memoTrans, row1
						        .getValueOf(FieldNames.TAB1F_MEMO_CODE)));

						trans = xlateMap.get("penaltyBasisAmt");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(SummaryUtils.toCurrency(row1
						        .getValueOf(FieldNames.TAB1F_PNLTY_BASE_AMT)));

						trans = xlateMap.get("penaltyBasisInd");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(pnltyBasisTrans, row1
						        .getValueOf(FieldNames.TAB1F_PNLTY_BASE_IND)));

						trans = xlateMap.get("surPenaltyMethod");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row1.getValueOf(FieldNames.TAB1F_SUR_PNLTY_METHOD));

						trans = xlateMap.get("userMethod");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(userTrans, row1
						        .getValueOf(FieldNames.TAB1F_USER_METHOD)));

						trans = xlateMap.get("surBasis");
						table.addCSCCell((trans == null) ? " " : trans);
						String basis = "Per "
						        + getCodeTrans(basisTrans, rowA33
						                .getValueOf(FieldNames.TA33F_ALLOW_SURR_YR_IND));
						table.addCSCCell(basis);

						trans = xlateMap.get("numSurAllowed");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(rowA33.getValueOf(FieldNames.TA33F_NO_SURRS_ALLOWED));

						trans = xlateMap.get("minRemainAmt");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(SummaryUtils.toCurrency(rowA33
						        .getValueOf(FieldNames.TA33F_MIN_REMAINING_AMT)));

						trans = xlateMap.get("minRemainPct");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(rowA33.getValueOf(FieldNames.TA33F_MIN_REMAINING_PCT));

						table.addCSCCell(" ");
						table.addCSCCell(" ");
					}
				}
			}

			return table.getCSCTable();
	
	}

	private Table displaySurrenderCharges(String title, HashMap<String, String> xlateMap) throws Exception {


			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;

			Hashtable trxCodeTrans = getAllowablevalues("TRX_CODE", "TAB1F");
			Hashtable memoTrans = getAllowablevalues("MEMO_CODE", "TAB1F");
			Hashtable comparTrans = getAllowablevalues("COMPARISON_CODE",
			        "TAB1F");
			Hashtable userTrans = getAllowablevalues("USER_METHOD", "TAB1F");
			Hashtable cashFlowTrans = getAllowablevalues("CASH_FLOW_DB_IND",
			        "TAB2F");

			Vector<Row> TAB1FRows = getTAB1FRows(get_asOfDate());
			if (TAB1FRows == null || TAB1FRows.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				Iterator<Row> it1 = TAB1FRows.iterator();
				while (it1.hasNext()) {
					Row row1 = it1.next();
					Vector<Row> TAB2FRows = getTAB2FRows(row1);

					if (TAB2FRows != null && TAB2FRows.size() > 0) {
						Iterator<Row> it2 = TAB2FRows.iterator();
						while (it2.hasNext()) {
							Row row2 = it2.next();

							trans = xlateMap.get("trxCode");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(getCodeTrans(trxCodeTrans, row1
							        .getValueOf(FieldNames.TAB1F_TRX_CODE)));

							trans = xlateMap.get("fundNum");
							table.addCSCCell((trans == null) ? " " : trans);
							String fundNum = row1.getValueOf(FieldNames.TAB1F_FUND_NUMBER);
							String fundName = translateFundName(fundNum);
							table.addCSCCell(fundNum + " - " + fundName);

							trans = xlateMap.get("effDate");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(row1.getValueOf(FieldNames.TAB1F_EFFECTIVE_DATE));

							trans = xlateMap.get("polYrDuration");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(row1.getValueOf(FieldNames.TAB1F_POL_YR_DURATION));

							trans = xlateMap.get("calYrDuration");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(row1.getValueOf(FieldNames.TAB1F_CAL_YR_DURATION));

							trans = xlateMap.get("maxIssueAge");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(row1.getValueOf(FieldNames.TAB1F_MAX_ISSUE_AGE));

							trans = xlateMap.get("yrsToMaturity");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(row1.getValueOf(FieldNames.TAB1F_YRS_TO_MATURITY));

							trans = xlateMap.get("comparisonCode");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(getCodeTrans(comparTrans, row1
							        .getValueOf(FieldNames.TAB1F_COMPARISON_CODE)));

							trans = xlateMap.get("userCompData");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(row1.getValueOf(FieldNames.TAB1F_USER_COMP_DATA));

							trans = xlateMap.get("memoCode");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(getCodeTrans(memoTrans, row1
							        .getValueOf(FieldNames.TAB1F_MEMO_CODE)));

							trans = xlateMap.get("penaltyBasisAmt");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(SummaryUtils.toCurrency(row1
							        .getValueOf(FieldNames.TAB1F_PNLTY_BASE_AMT)));

							trans = xlateMap.get("penaltyBasisInd");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(row1.getValueOf(FieldNames.TAB1F_PNLTY_BASE_IND));

							trans = xlateMap.get("surPenaltyMethod");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(row1.getValueOf(FieldNames.TAB1F_SUR_PNLTY_METHOD));

							trans = xlateMap.get("userMethod");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(getCodeTrans(userTrans, row1
							        .getValueOf(FieldNames.TAB1F_USER_METHOD)));

							trans = xlateMap.get("cashFlowDur");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(row2.getValueOf(FieldNames.TAB2F_CASH_FLOW_DUR_YRS));

							trans = xlateMap.get("cashFlowBasis");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(getCodeTrans(cashFlowTrans, row2
							        .getValueOf(FieldNames.TAB2F_CASH_FLOW_DB_IND)));

							trans = xlateMap.get("surPenaltyAmt");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(SummaryUtils.toCurrency(row2
							        .getValueOf(FieldNames.TAB2F_SURR_PENALTY_AMT)));

							trans = xlateMap.get("surPenaltyPct");
							table.addCSCCell((trans == null) ? " " : trans);
							table.addCSCCell(row2.getValueOf(FieldNames.TAB2F_SURR_PENALTY_PCT));

							table.addCSCCell(" ");
							table.addCSCCell(" ");
						}
					}
				}
			}

			return table.getCSCTable();
	
	}

	private Table displayTransactionFees(String title, HashMap<String, String> xlateMap) throws Exception {

	
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;

			Hashtable trxCodeTrans = getAllowablevalues("TRANSACTION_CODE",
			        "TA22F");
			Hashtable payModeTrans = getAllowablevalues("PAYMENT_MODE", "TA22F");
			Hashtable payMethodTrans = getAllowablevalues("PAYMENT_METHOD",
			        "TA22F");
			Hashtable memoTrans = getAllowablevalues("MEMO_CODE", "TA22F");

			// get TA22F rows for this plan and as of date
			Vector<Row> TA22FRows = getTA22FRows(get_asOfDate());
			if (TA22FRows == null || TA22FRows.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				Iterator<Row> it = TA22FRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();

					trans = xlateMap.get("effDate");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.TA22F_EFFECTIVE_DATE));

					trans = xlateMap.get("trxCode");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(trxCodeTrans, row
					        .getValueOf(FieldNames.TA22F_TRANSACTION_CODE)));

					trans = xlateMap.get("paymentMode");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(payModeTrans, row
					        .getValueOf(FieldNames.TA22F_PAYMENT_MODE)));

					trans = xlateMap.get("paymentMethod");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(payMethodTrans, row
					        .getValueOf(FieldNames.TA22F_PAYMENT_METHOD)));

					trans = xlateMap.get("cumPremToDate");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(SummaryUtils.toCurrency(row
					        .getValueOf(FieldNames.TA22F_CUM_PREM_TO_DT)));

					trans = xlateMap.get("maxTrxFeeToDate");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(SummaryUtils.toCurrency(row
					        .getValueOf(FieldNames.TA22F_MAX_TRX_FEE_TO_DT)));

					trans = xlateMap.get("memoCode");
					table.addCSCCell((trans == null) ? " " : trans);
					table
					        .addCSCCell(getCodeTrans(memoTrans, row
					                .getValueOf(FieldNames.TA22F_MEMO_CODE)));

					trans = xlateMap.get("trxFeeAmt");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(SummaryUtils
					        .toCurrency(row.getValueOf(FieldNames.TA22F_TRX_FEE_AMT)));

					trans = xlateMap.get("trxFeePct");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.TA22F_TRX_FEE_PCT));

					table.addCSCCell(" ");
					table.addCSCCell(" ");
				}
			}

			return table.getCSCTable();
			 
	}

	private Table displayPolicyFee(String title, HashMap<String, String> xlateMap) throws Exception {

	
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;

			Hashtable sexCodeTrans = getAllowablevalues("SEX_CODE", "TA19F");
			Hashtable trxCodeTrans = getAllowablevalues("TRANSACTION_CODE",
			        "TA19F");
			Hashtable rolloverTrans = getAllowablevalues("ROLLOVER_IND",
			        "TA19F");
			Hashtable memoTrans = getAllowablevalues("MEMO_CODE", "TA19F");

			// get TA19F rows for this plan and as of date
			Vector<Row> TA19FRows = getTA19FRows(get_asOfDate());
			if (TA19FRows == null || TA19FRows.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				Iterator<Row> it = TA19FRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();

					trans = xlateMap.get("effDate");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.TA19F_EFFECTIVE_DATE));

					trans = xlateMap.get("trxCode");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(trxCodeTrans, row
					        .getValueOf(FieldNames.TA19F_TRANSACTION_CODE)));

					trans = xlateMap.get("sexCode");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(sexCodeTrans, row
					        .getValueOf(FieldNames.TA19F_SEX_CODE)));

					trans = xlateMap.get("maxIssueAge");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.TA19F_MAXIMUM_ISSUE_AGE));

					trans = xlateMap.get("maxPolicyDur");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.TA19F_MX_PLCY_DUR));

					trans = xlateMap.get("cumPremToDate");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(SummaryUtils.toCurrency(row
					        .getValueOf(FieldNames.TA19F_CUM_PREM_TO_DT)));

					trans = xlateMap.get("durPrem");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(SummaryUtils.toCurrency(row
					        .getValueOf(FieldNames.TA19F_DURATION_PREMIUM)));

					trans = xlateMap.get("rolloverInd");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(rolloverTrans, row
					        .getValueOf(FieldNames.TA19F_ROLLOVER_IND)));

					trans = xlateMap.get("memoCode");
					table.addCSCCell((trans == null) ? " " : trans);
					table
					        .addCSCCell(getCodeTrans(memoTrans, row
					                .getValueOf(FieldNames.TA19F_MEMO_CODE)));

					trans = xlateMap.get("setupFee");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(SummaryUtils.toCurrency(row
					        .getValueOf(FieldNames.TA19F_FLAT_DOLLAR_SFEE)));

					trans = xlateMap.get("setupPct");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.TA19F_PCT_DOLLAR_SFEE));

					table.addCSCCell(" ");
					table.addCSCCell(" ");
				}
			}

			return table.getCSCTable();
		
	}

	private Table displayAllocationModels(String title, HashMap<String, String> xlateMap) throws Exception {

	
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;
			Hashtable trxCodeTrans = getAllowablevalues("TRANSACTION_CODE",
			        "TW64X");
			Hashtable allocTypeTrans = getAllowablevalues("ALLOC_TYPE", "TW66X");

			// get all W64 and W66 info in one query
			Vector<HashMap> rows = getW64andW66(get_asOfDate());
			if (rows == null || rows.size() == 0) {
				addNoneMsg(table, xlateMap);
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

						trans = xlateMap.get("modelCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(modelCode);

						trans = xlateMap.get("modelName");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(modelName);

						trans = xlateMap.get("effDate");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(effDate);

						trans = xlateMap.get("trxCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(trxCodeTrans, trxCode));

						table.addCSCCell(" ");
						table.addCSCCell(" ");
					}

					// mow the W66 fields
					trans = xlateMap.get("fundNum");
					table.addCSCCell((trans == null) ? " " : trans);
					String fundName = translateFundName(fundNum);
					table.addCSCCell(fundNum + " - " + fundName);

					trans = xlateMap.get("allocType");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(allocTypeTrans, allocType));

					trans = xlateMap.get("allocPct");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(allocPct);

					table.addCSCCell(" ");
					table.addCSCCell(" ");
				}
			}

			/*
			 * // first, get TW64X rows for this plan and as of date Vector
			 * TW64XRows = getTW64XRows( get_asOfDate() ); if ( TW64XRows ==
			 * null || TW64XRows.size() == 0 ) { addNoneMsg(table, xlateMap); }
			 * else { Iterator it64 = TW64XRows.iterator(); while (
			 * it64.hasNext() ) { TW64XRow row64 = (TW64XRow) it64.next(); trans =
			 * (String)xlateMap.get("modelCode"); table.addCSCCell(
			 * (trans==null) ? " " : trans ); table.addCSCCell(
			 * row64.getModelCode() ); trans =
			 * (String)xlateMap.get("modelName"); table.addCSCCell(
			 * (trans==null) ? " " : trans ); table.addCSCCell(
			 * row64.getModelName() ); trans = (String)xlateMap.get("effDate");
			 * table.addCSCCell( (trans==null) ? " " : trans );
			 * table.addCSCCell( row64.getEffectiveDate() ); trans =
			 * (String)xlateMap.get("trxCode"); table.addCSCCell( (trans==null) ? " " :
			 * trans ); table.addCSCCell( getCodeTrans(trxCodeTrans,
			 * row64.getTransactionCode()) ); table.addCSCCell(" ");
			 * table.addCSCCell(" "); // now, get TW66X rows from this TW64X row
			 * ptr Vector TW66XRows = getTW66XRows(row64); if ( TW66XRows !=
			 * null ) { Iterator it66 = TW66XRows.iterator(); while (
			 * it66.hasNext() ) { TW66XRow row66 = (TW66XRow) it66.next(); trans =
			 * (String)xlateMap.get("fundNum"); table.addCSCCell( (trans==null) ? " " :
			 * trans ); String fundNum = row66.getFundNumber(); String fundName =
			 * translateFundName(fundNum); table.addCSCCell( fundNum + " - " +
			 * fundName ); trans = (String)xlateMap.get("allocType");
			 * table.addCSCCell( (trans==null) ? " " : trans );
			 * table.addCSCCell( getCodeTrans(allocTypeTrans,
			 * row66.getAllocType()) ); trans =
			 * (String)xlateMap.get("allocPct"); table.addCSCCell( (trans==null) ? " " :
			 * trans ); table.addCSCCell( row66.getAllocPct() );
			 * table.addCSCCell(" "); table.addCSCCell(" "); } }
			 * table.addCSCCell(" "); table.addCSCCell(" "); } }
			 */
			return table.getCSCTable();
		
	}

	private Table displayFundInfo(String title, HashMap<String, String> xlateMap)  throws Exception{

	
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;
			Hashtable stateCodeTrans = getAllowablevalues("STATE_CODE", "T010X");
			Hashtable lobTrans = getAllowablevalues("LINE_OF_BUSINESS", "T010X");
			Hashtable memoTrans = getAllowablevalues("MEMO_CODE", "T010X");
			Hashtable typeTrans = getAllowablevalues("FUND_TYPE", "T009X");
			Hashtable rebalIndTrans = getAllowablevalues("REBALANCING_IND",
			        "T009X");

			// get T010X rows for this plan and as of date
			Vector<Row> T010XRows = getT010XRows(get_asOfDate());
			if (T010XRows == null || T010XRows.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				Iterator<Row> it = T010XRows.iterator();
				String currKey = "";
				while (it.hasNext()) {
					Row row = it.next();
					Row row09 = getT009XRow(row.getValueOf(FieldNames.T010X_FUND_NUMBER));

					String key = row.getValueOf(FieldNames.T010X_STATUTORY_CODE) + row.getValueOf(FieldNames.T010X_STATE_CODE)
					        + row.getValueOf(FieldNames.T010X_LINE_OF_BUSINESS) + row.getValueOf(FieldNames.T010X_EFFECTIVE_DATE)
					        + row.getValueOf(FieldNames.T010X_MEMO_CODE);

					// print key block if key changed
					if (!key.equals(currKey)) {
						currKey = key;

						trans = xlateMap.get("statCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row.getValueOf(FieldNames.T010X_STATUTORY_CODE));

						trans = xlateMap.get("issueState");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(stateCodeTrans, row
						        .getValueOf(FieldNames.T010X_STATE_CODE)));

						trans = xlateMap.get("lob");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(lobTrans, row
						        .getValueOf(FieldNames.T010X_LINE_OF_BUSINESS)));

						trans = xlateMap.get("effDate");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(row.getValueOf(FieldNames.T010X_EFFECTIVE_DATE));

						trans = xlateMap.get("memoCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(memoTrans, row
						        .getValueOf(FieldNames.T010X_MEMO_CODE)));

						table.addCSCCell(" ");
						table.addCSCCell(" ");
					}

					trans = xlateMap.get("fundNum");
					table.addCSCCell((trans == null) ? " " : trans);
					String fundNum = row.getValueOf(FieldNames.T010X_FUND_NUMBER);
					String fundName = "";
					if (row09 != null)
						fundName = row09.getValueOf(FieldNames.T009X_FUND_NAME);
					table.addCSCCell(fundNum + " - " + fundName);

					if (row09 != null) {
						trans = xlateMap.get("fundType");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(typeTrans, row09
						        .getValueOf(FieldNames.T009X_FUND_TYPE)));

						trans = xlateMap.get("rebalInd");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(rebalIndTrans, row09
						        .getValueOf(FieldNames.T009X_REBALANCING_IND)));
					}

					table.addCSCCell(" ");
					table.addCSCCell(" ");
				}
			}
			return table.getCSCTable();
		
	}

	
	private Table displayFixedRates(String title, HashMap<String, String> xlateMap, String type)  throws Exception{

		
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;

			Hashtable memoTrans = getAllowablevalues("MEMO_CODE", "TW24X");
			Hashtable stateTrans = getAllowablevalues("STATE_CODE", "T025X");
			Hashtable settlDateIndTrans = getAllowablevalues("SETTL_DATE_IND",
			        "T025X");

			// get W24 and 025 info in one query
			Vector<HashMap> w24And025 = getW24and025(get_asOfDate(), type);
			if (w24And025 == null || w24And025.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				Iterator<HashMap> it = w24And025.iterator();
				String cur24key = "";
				String cur25key = "";
				while (it.hasNext()) {
					HashMap map = it.next();
					String fundNum = (String) map.get("FUND_NUMBER");
					String effDate = (String) map.get("EFFECTIVE_DATE");
					String memoCode = (String) map.get("MEMO_CODE");
					String issueState = (String) map.get("ISSUE_STATE");
					String rcptPerStartDate = (String) map
					        .get("RCPT_PERD_STRT_DT");
					String intRateEffDate = (String) map.get("INT_RT_EFF_DT");
					String settlDateInd = (String) map.get("SETTL_DATE_IND");
					String intRate = (String) map.get("INTEREST_RATE");

					String key24 = fundNum + effDate + memoCode;
					if (!key24.equals(cur24key)) {
						cur24key = key24;
						cur25key = "";
					}

					// first row with a new 25 key will have most recent date
					String key25 = issueState + settlDateInd;
					if (!key25.equals(cur25key)) {
						cur25key = key25;

						trans = xlateMap.get("fundNum");
						table.addCSCCell((trans == null) ? " " : trans);
						String fundName = translateFundName(fundNum);
						table.addCSCCell(fundNum + " - " + fundName);

						trans = xlateMap.get("effDate");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(effDate);

						trans = xlateMap.get("memoCode");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(memoTrans, memoCode));

						trans = xlateMap.get("issueState");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(stateTrans, issueState));

						trans = xlateMap.get("rcptPerStartDate");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(rcptPerStartDate);

						trans = xlateMap.get("intRateEffDate");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(intRateEffDate);

						trans = xlateMap.get("settlDateInd");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(getCodeTrans(settlDateIndTrans,
						        settlDateInd));

						trans = xlateMap.get("intRate");
						table.addCSCCell((trans == null) ? " " : trans);
						table.addCSCCell(intRate);

						table.addCSCCell(" ");
						table.addCSCCell(" ");
					}
				}
			}

			return table.getCSCTable();
		
	}

	private Table displayDCA(String title, HashMap<String, String> xlateMap)  throws Exception{

	
			table = new CSCRtfTable(2);

			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;
			Hashtable stateCodeTrans = getAllowablevalues("STATE_CODE", "T0C5X");
			Hashtable costAvgTrans = getAllowablevalues("COST_AVG_TYPE",
			        "T0C5X");
			Hashtable memoTrans = getAllowablevalues("MEMO_CODE", "T0C5X");

			Vector<Row> T0C5XRows = getT0C5XRows(get_asOfDate());
			if (T0C5XRows == null || T0C5XRows.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				Iterator<Row> it = T0C5XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();

					trans = xlateMap.get("effDate");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.T0C5X_EFFECTIVE_DATE));

					trans = xlateMap.get("issueState");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(stateCodeTrans, row
					        .getValueOf(FieldNames.T0C5X_ISSUE_STATE)));

					trans = xlateMap.get("memoCode");
					table.addCSCCell((trans == null) ? " " : trans);
					table
					        .addCSCCell(getCodeTrans(memoTrans, row
					                .getValueOf(FieldNames.T0C5X_MEMO_CODE)));

					trans = xlateMap.get("costAvgType");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(costAvgTrans, row
					        .getValueOf(FieldNames.T0C5X_COST_AVG_TYPE)));

					trans = xlateMap.get("electPeriodDur");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.T0C5X_ELECT_PERIOD_DUR));

					trans = xlateMap.get("minAccountVal");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(SummaryUtils.toCurrency(row
					        .getValueOf(FieldNames.T0C5X_MIN_ACCT_VALUE)));

					trans = xlateMap.get("xferFreq");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.T0C5X_TRANSF_FREQ));

					trans = xlateMap.get("minXferAmt");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(SummaryUtils.toCurrency(row
					        .getValueOf(FieldNames.T0C5X_MIN_TRANSF_AMT)));

					trans = xlateMap.get("maxXferAmt");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(SummaryUtils.toCurrency(row
					        .getValueOf(FieldNames.T0C5X_MAX_TRANSF_AMT)));

					trans = xlateMap.get("minXferPct");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.T0C5X_MIN_TRANSF_PCT));

					trans = xlateMap.get("maxXferPct");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.T0C5X_MAX_TRANSF_PCT));

					trans = xlateMap.get("xferFee");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(SummaryUtils
					        .toCurrency(row.getValueOf(FieldNames.T0C5X_FEE_AMOUNT)));

					table.addCSCCell(" ");
					table.addCSCCell(" ");
				}
			}

			return table.getCSCTable();
		
	}

	private Table displayFeatures(String title, HashMap<String, String> xlateMap)  throws Exception{

		
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell(title, table.subHeading, 1, 1);
			table.addCSCCell("");

			String trans = null;
			Hashtable mrdTrans = getAllowablevalues("MRD_IND", "TW04X");
			Hashtable guarFloorTrans = getAllowablevalues("GUAR_FLOOR_IND",
			        "TW04X");
			Hashtable ablTrans = getAllowablevalues("ABL_IND", "TW04X");
			Hashtable lobTrans = getAllowablevalues("LOB_CODE", "TW04X");
			Hashtable memoTrans = getAllowablevalues("MEMO_CODE", "TW04X");

			// get TW04X rows for this plan and as of date
			Vector<Row> TW04XRows = getTW04XRows(get_asOfDate());
			if (TW04XRows == null || TW04XRows.size() == 0) {
				addNoneMsg(table, xlateMap);
			} else {
				Iterator<Row> it = TW04XRows.iterator();
				while (it.hasNext()) {
					Row row = it.next();

					trans = xlateMap.get("lob");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(lobTrans, row.getValueOf(FieldNames.TW04X_LOB_CODE)));

					trans = xlateMap.get("effDate");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(row.getValueOf(FieldNames.TW04X_EFFECTIVE_DATE));

					trans = xlateMap.get("memoCode");
					table.addCSCCell((trans == null) ? " " : trans);
					table
					        .addCSCCell(getCodeTrans(memoTrans, row
					                .getValueOf(FieldNames.TW04X_MEMO_CODE)));

					trans = xlateMap.get("mrdInd");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(mrdTrans, row.getValueOf(FieldNames.TW04X_MRD_IND)));

					trans = xlateMap.get("guarFloorInd");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(guarFloorTrans, row
					        .getValueOf(FieldNames.TW04X_GUAR_FLOOR_IND)));

					trans = xlateMap.get("ablInd");
					table.addCSCCell((trans == null) ? " " : trans);
					table.addCSCCell(getCodeTrans(ablTrans, row.getValueOf(FieldNames.TW04X_ABL_IND)));

					table.addCSCCell(" ");
					table.addCSCCell(" ");
				}
			}

			return table.getCSCTable();
		
	}

	private String translateFundName(String fundNum) throws Exception{
		String fundName = "";

		// T009X has fund name
		Row row09 = getT009XRow(fundNum);
		if (row09 != null)
			fundName = row09.getValueOf(FieldNames.T009X_FUND_NAME);

		return fundName;
	}
}
