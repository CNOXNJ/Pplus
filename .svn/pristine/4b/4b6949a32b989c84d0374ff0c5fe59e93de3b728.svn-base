/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.io;

import com.csc.fsg.life.pw.web.actions.table.MergedDataAssistent;
import com.csc.fsg.life.pw.web.controller.PWTask;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.common.util.*;

import java.sql.ResultSet;
import java.util.*;

import org.apache.commons.logging.Log;

/* Modifications: T0091, T0094 */

/**
 * Class PayoutReservesValidation
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PayoutReservesValidation {

	private String envId = null;
	private List<String> _messages = null;

	private static Log _log = PWServerLogManager
			.getLog(PayoutReservesValidation.class.getPackage().getName());

	public int validate(ResultSet rs, String envId, List<String> messages, PWTask task)
			throws Exception {

		this.envId = envId;
		_messages = messages;

		Map<String, CommonWIPRow> map = new HashMap<String, CommonWIPRow>();
		while (rs.next()) {
			CommonWIPRow cRow = (CommonWIPRow) WIPRowFactory.createWIPRow(rs, Constants.COMMON_WIP);
			String subset = cRow.getSubsetName();
			if (subset == null)
				subset = "";
			String key = cRow.getCompanyCode().trim()
					+ cRow.getDdlName().trim() + subset.trim();
			if (!map.containsKey(key))
				map.put(key, cRow);
		}
		int subsetsProcessed = map.size();

		_log.info("Payout Reserves Validation: " + subsetsProcessed + " rows to process");
		if ( subsetsProcessed > 0 ) {
			task.setStatus(2, "Starting Payout Reserves Validation");
			Iterator<CommonWIPRow> rows2Process = map.values().iterator();
			processRows(rows2Process);
		}
		return subsetsProcessed;
	}

	private void processRows(Iterator<CommonWIPRow> rows) throws Exception {
		while (rows.hasNext()) {

			CommonWIPRow crow = rows.next();
			String company = crow.getCompanyCode();
			String ddlName = crow.getDdlName().trim();
			String subset = crow.getSubsetName();

			_log.debug("Processing " + company + "-" + ddlName + "-" + subset);

			if (ddlName.equals(Constants.RESERVES_PTR)
					|| ddlName.equals(Constants.RESERVES_INTEREST_RATE)
					|| ddlName.equals(Constants.RESERVES_INTEREST_RATE_SUB)
					|| ddlName.equals(Constants.RESERVES_MORTALITY)
					|| ddlName.equals(Constants.RESERVES_MORTALITY_SUB)) {
				processMortality(getMergedRows(envId, company, "W68", subset));
				processInterestRate(getMergedRows(envId, company, "W69", subset));
			}

			if (ddlName.equals(Constants.RESERVES_PTR)) {

				Row reservesRider = getRow(crow);

				String subsets[] = new String[] {
						reservesRider
								.getValueOf(FieldNames.TW67X_MALE_MORT_TBL),
						reservesRider
								.getValueOf(FieldNames.TW67X_FEMALE_MORT_TBL), };

				String subsets1[] = new String[] { reservesRider
						.getValueOf(FieldNames.TW67X_INT_RATE_TBL), };

				processReservesRider("W68", subsets, subsets1, company);
			}
		}

	}

	private void processMortality(Iterator<String> tableW68x) throws Exception {

		_log.debug("Processing Reserves Mortality..");
		HashMap<String, Row> subsetXMortality = new HashMap<String, Row>();

		while (tableW68x.hasNext()) {
			Row mortality = getRow(tableW68x.next());
			String tableSubset = mortality.getTableSubset();
			if (!subsetXMortality.containsKey(tableSubset))
				subsetXMortality.put(tableSubset.trim(), mortality);
		}

		_log.debug("Number of W68 subsets " + subsetXMortality.size());
		tableW68x = subsetXMortality.keySet().iterator();
		while (tableW68x.hasNext()) {

			String tableSubset = tableW68x.next();
			_log.debug("Processing W68 subset" + tableSubset);

			Row tW68xRow = subsetXMortality.get(tableSubset.trim());

			String company = tW68xRow.getCompanyCode();
			String tableType = tW68xRow.getValueOf(FieldNames.TW68X_TABLE_TYPE);
			int stAge = getInt(tW68xRow.getValueOf(FieldNames.TW68X_START_AGE));
			int endAge = getInt(tW68xRow.getValueOf(FieldNames.TW68X_END_AGE));


			_log.debug("Table Type " + tableType + " start age " + stAge
					+ " end age " + endAge + " select period "); // +selectPeriod);

			_log.debug("Getting W68X1 rows for subset " + tableSubset);
			
			Iterator mortalityRows = getMergedRows(envId, company, "68X",tableSubset);
			
			Hashtable<String, ArrayList<String>> issueAges = new Hashtable<String, ArrayList<String>>();

			_log.debug("Processing W68X1 rows..storing policy years for each isue age ");
			
			while (mortalityRows.hasNext()) {

				Row tW68x1Row = getRow(mortalityRows.next());
				int issueAge = getInt(tW68x1Row	.getValueOf(FieldNames.TW68X1_ISSUE_AGE));
				int plcyYear = getInt(tW68x1Row.getValueOf(FieldNames.TW68X1_POLICY_YEAR).trim());

				if (issueAges.containsKey(issueAge + "")) {
					ArrayList<String> al = issueAges.get(issueAge + "");
					if (!al.contains(plcyYear + ""))
						al.add(plcyYear + "");
				} else {
					ArrayList<String> al = new ArrayList<String>();
					al.add(plcyYear + "");
					issueAges.put(issueAge + "", al);
				}
			}

			_log.debug("Processing W68X1 rows is done..validating policy years ");

			if (tableType.equals("AGG")){
				for (int i = stAge; i <= endAge; i++){
					if (!issueAges.containsKey("" + i)){
						_messages.add("Issue Age " + i
								+ " is missing in TW68X1 for subset " + tableSubset
								+ ". Start and End Ages in TW68X are " + stAge
								+ " and " + endAge);
					}
				}
			} 
			
			/** WMABASEIXI-162 Disable Select & Ultimate edits for now as we do not have select period information
			 * Select period = (endAge-StartAge)+X (X can be 1 , 2 3 etc which is not on tables now-So no edits for now */
			
			 
//			if (tableType.equals("S&U")) {
//				for (int i = stAge; i <= endAge; i++) {
//					ArrayList<String> policies = issueAges.get("" + i);
//					int selectPeriod = endAge-stAge;
//					for (int j = 1; j <= selectPeriod; j++) {
//						if (!policies.contains(j+"")) 
//						{
//								_messages.add("Issue Age "+i+" is missing policy duration"+j+" in TW68X1 for subset "+tableSubset
//							 +". All issue age policy durations should be present for the select periods ( 1 to "+selectPeriod+" )");
//						}
//					}
//				}
//			}
	   }
	}

	private void processInterestRate(Iterator<String> tableW69x) throws Exception {

		_log.debug("Processing Reserves Interest Rates..");

		HashMap<String, Row> subsetXInterestRate = new HashMap<String, Row>();
		while (tableW69x.hasNext()) {
			Row interestRate = getRow(tableW69x.next());
			String tableSubset = interestRate.getTableSubset();
			if (!subsetXInterestRate.containsKey(tableSubset.trim()))
				subsetXInterestRate.put(tableSubset.trim(), interestRate);
		}

		_log.debug("Number of W69 subsets " + subsetXInterestRate.size());

		tableW69x = subsetXInterestRate.keySet().iterator();

		while (tableW69x.hasNext()) {
			String tableSubset = tableW69x.next();

			_log.debug("Processing W69 subset " + tableSubset);
			Row interestRate = getRow(subsetXInterestRate
					.get(tableSubset));

			int stPolicyYear = getInt(interestRate
					.getValueOf(FieldNames.TW69X_STRT_PLCY_YY));
			int endPolicyYear = getInt(interestRate
					.getValueOf(FieldNames.TW69X_ENDING_POLICY_YEAR));

			_log.debug("Start and end policy years " + stPolicyYear + " "
					+ endPolicyYear);

			_log.debug("Getting W69X1 rows for subset " + tableSubset);
			Iterator interestRateRows = getMergedRows(envId, interestRate
					.getCompanyCode(), "69X", tableSubset);

			ArrayList<String> al = new ArrayList<String>();
			while (interestRateRows.hasNext()) {
				Row interestRateSub = getRow(interestRateRows.next());
				String interestRateSeq = ""
						+ getInt(interestRateSub
								.getValueOf(FieldNames.TW69X1_INTEREST_RATE_SEQ));
				if (!al.contains(interestRateSeq))
					al.add(interestRateSeq);
			}

			_log
					.debug("Getting W69X1 rows done. checking interest rates with start and end policy years..");
			for (int i = stPolicyYear; i <= endPolicyYear; i++) {
				if (!al.contains(("" + i)))
					_messages.add("IntRateSeq " + i
							+ " is missing in TW69X1 for subset "
							+ tableSubset.trim() + ". IntRateSeq should match "
							+ stPolicyYear + " to " + endPolicyYear
							+ " years in TW69X");
			}
		}

	}

	private void processReservesRider(String tableId, String[] subsets,
			String[] subsets1, String companyCode) throws Exception {

		_log.debug("Processing Reserves rider..");
		Row mortality = null;
		Object obj = null;
		int policies[] = new int[subsets.length];
		int ages[] = new int[subsets1.length];
		Iterator mortalityMergedRows = null;

		for (int i = 0; i < subsets.length; i++) {
			if (!subsets[i].equalsIgnoreCase("")) {
				mortalityMergedRows = getMergedRows(envId, companyCode,
						tableId, subsets[i]);
				int count = 0;

				while (mortalityMergedRows.hasNext()) {
					obj = mortalityMergedRows.next();
					mortality = getRow(obj);
					policies[i] = getInt(mortality
							.getValueOf(FieldNames.TW68X_END_AGE))
							- getInt(mortality
									.getValueOf(FieldNames.TW68X_START_AGE));
					// if
					// (!mortality.getValueOf(FieldNames.T068X_ERROR_IND).trim().equals(""))
					// {
					// _messages.add("Error Ind in table T068X is not spaces :"
					// + mortality.getValueOf(FieldNames.T068X_ERROR_IND));
					// }
					count++;
				}
				if (count == 0) {
					_messages
							.add(" Mortality pointer (TW68X) is not found in TW67X, Subset: "
									+ subsets[i]);
				}
			}
		}
		tableId = Constants.RESERVES_INTEREST_RATE.substring(
				Constants.RESERVES_INTEREST_RATE.length() - 4,
				Constants.RESERVES_INTEREST_RATE.length() - 1);
		Row interestRate = null;
		Iterator interestRateMergedRows = null;

		for (int j = 0; j < subsets1.length; j++) {
			interestRateMergedRows = getMergedRows(envId, companyCode, tableId,
					subsets1[j]);
			int count = 0;

			while (interestRateMergedRows.hasNext()) {
				obj = interestRateMergedRows.next();
				interestRate = getRow(obj);
				ages[j] = getInt(interestRate
						.getValueOf(FieldNames.TW69X_ENDING_POLICY_YEAR))
						- getInt(interestRate
								.getValueOf(FieldNames.TW69X_STRT_PLCY_YY));
				// if
				// (!interestRate.getValueOf(FieldNames.T069X_ERROR_IND).trim().equals(""))
				// {
				// _messages.add("Error Ind in table T069X is not spaces :"
				// + interestRate.getValueOf(FieldNames.T069X_ERROR_IND));
				// }
				count++;
			}
			if (count == 0) {
				_messages
						.add(" Interest rate pointer( TW69X ) is not found in TW67X, Subset: "
								+ subsets1[j]);
			}
		}

		for (int policie : policies) {
			for (int age : ages) {
				if (policie > age) {
					_messages
							.add("Age Range in TW68X <> Age Range in Table TW69X. "
									+ policie + " > " + age);
				}
			}
		}

	}

	private Iterator getMergedRows(String envId, String companyCode,
			String tableId, String tableSubset) throws Exception {

		WIPTableFilter wtf = new WIPTableFilter();
		Vector<String> tableIds = new Vector<String>();
		tableIds.addElement(tableId);
		wtf.setTableIds(tableIds);
		wtf.setSubsetName(tableSubset);
		wtf.setCompanyCode(companyCode);
		wtf.setEnvironment(envId);
		wtf.setLocked(true);
		ArrayList al = new ArrayList(new MergedDataAssistent()
				.getAllMergedRows(wtf));
		return al.iterator();
	}

	private Row getRow(Object object) throws Exception {

		Row dataRow = null;
		if (object instanceof Row) {
			dataRow = (Row) object;
		} else if (object instanceof CommonWIPRow) {
			CommonWIPRow wipRow = (CommonWIPRow) WIPRowFactory
					.createWIPRowOfType(Constants.COMMON_WIP);

			wipRow = (CommonWIPRow) object;
			RowManager rowManager = new RowManager(envId);

			dataRow = rowManager.getBlankRow(wipRow.getTableId());
			dataRow.setColumns(wipRow.getKeyAndDataConcatenated(true));
		}

		return dataRow;
	}

	private int getInt(String value) {

		if (value.startsWith("+") || value.startsWith("-")) {
			return Integer.parseInt(value.substring(1).trim());
		} else {
			return Integer.parseInt(value.trim());
		}
	}
}
