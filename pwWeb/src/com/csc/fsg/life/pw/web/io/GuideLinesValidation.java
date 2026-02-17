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
 * Class GuideLinesValidation
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class GuideLinesValidation {

	private String envId = null;
	private List<String> _messages = null;

	private static Log _log = PWServerLogManager.getLog(GuideLinesValidation.class
	        .getPackage().getName());

	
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
			String key = cRow.getCompanyCode().trim()+ cRow.getDdlName().trim() + subset.trim();
			if (!map.containsKey(key))
				map.put(key, cRow);
		}
		int subsetsProcessed = map.size();
		
		_log.info("Guideline Validation: " + subsetsProcessed + " rows to process");
		if ( subsetsProcessed > 0 ) {
			task.setStatus(2, "Starting Guideline Validation");
			Iterator<CommonWIPRow> rows2Process = map.values().iterator();
			processRows(rows2Process);
		}
		return subsetsProcessed;
	}
	
	
	
	private void processRows(Iterator<CommonWIPRow> rows) throws Exception 
	{
		while (rows.hasNext()){
		
			CommonWIPRow crow  = rows.next();
			String company = crow.getCompanyCode();
			String ddlName = crow.getDdlName().trim();
			String subset = crow.getSubsetName(); 
			
			_log.info("Guidline validation: processing "+company+"-"+ddlName+"-"+subset);
			
			if (ddlName.equals(Constants.GUIDELINE_PTR)
				|| ddlName.equals(Constants.INTEREST_RATE)
				|| ddlName.equals(Constants.INTEREST_RATE_SUB)
				|| ddlName.equals(Constants.MORTALITY)
				|| ddlName.equals(Constants.MORTALITY_SUB)) 
			{
				processMortality(getMergedRows(envId, company, "049",subset));
				processInterestRate(getMergedRows(envId, company, "051", subset));
			}
			
			if (ddlName.equals(Constants.GUIDELINE_PTR)) 
			{
				
				Row guideLineRider = getRow(crow);
				
				String subsets[] = new String[]{
					guideLineRider.getValueOf(FieldNames.T047X_ML_LEVMRT_ASMP_TBL),
					guideLineRider.getValueOf(FieldNames.T047X_FEM_LVMRT_ASMP_TBL),
					guideLineRider.getValueOf(FieldNames.T047X_ML_VARMRT_ASMP_TBL),
					guideLineRider.getValueOf(FieldNames.T047X_FEM_VRMRT_ASMP_TBL),
					((guideLineRider.getValueOf(FieldNames.T047X_UNSX_LEV_MORT_ATBL).trim().equalsIgnoreCase("N/A"))
					 ? ""
					 : guideLineRider.getValueOf(FieldNames.T047X_UNSX_LEV_MORT_ATBL)),
					((guideLineRider.getValueOf(FieldNames.T047X_UNSX_VAR_MORT_ATBL).trim().equalsIgnoreCase("N/A"))
					 ? ""
					 : guideLineRider.getValueOf(FieldNames.T047X_UNSX_VAR_MORT_ATBL))
				};
				
				String subsets1[] = new String[]{
					guideLineRider.getValueOf(FieldNames.T047X_GDLN_LEV_INT_TBL),
					guideLineRider.getValueOf(FieldNames.T047X_GDLN_SNGL_INT_TBL) };
	
				processGuideLineRider("049", subsets, subsets1, company);
			}
		}
	
	}
	

	
	private void processMortality(Iterator table49x) throws Exception{

		_log.debug("Processing Mortality..");
		HashMap<String, Row> subsetXMortality = new HashMap<String, Row>();
			
		while (table49x.hasNext()){
			Row mortality = getRow(table49x.next());
			String tableSubset = mortality.getTableSubset();
			if (!subsetXMortality.containsKey(tableSubset.trim()))
			subsetXMortality.put(tableSubset.trim(), mortality);
		}

		_log.debug("Number of 49 subsets "+subsetXMortality.size());
		table49x = subsetXMortality.keySet().iterator();
		while (table49x.hasNext()) { 
			
			String tableSubset = (String)table49x.next();
			_log.debug("Processing 49 subset"+tableSubset);
			
			Row t49xRow = subsetXMortality.get(tableSubset.trim());
		
			String company = t49xRow.getCompanyCode();
			String tableType = t49xRow.getValueOf(FieldNames.T049X_TABLE_TYPE);
			int stAge = getInt(t49xRow.getValueOf(FieldNames.T049X_START_AGE));
			int endAge = getInt(t49xRow.getValueOf(FieldNames.T049X_END_AGE));		
			int selectPeriod = getInt(t49xRow.getValueOf(FieldNames.T049X_SELECT_PERIOD));
			
			_log.debug("Table Type "+tableType+" start age "+stAge+" end age "+endAge+" select period "+selectPeriod);
			
			if (endAge <= selectPeriod)
				_messages.add("End age must be greater than select period for T049X subset "+tableSubset);
							
			_log.debug("Getting 49X1 rows for subset "+tableSubset);
			Iterator mortalityRows = getMergedRows(envId, company, "49X",	tableSubset);
			Hashtable<String, ArrayList<String>> issueAges = new Hashtable<String, ArrayList<String>>();
			
			_log.debug("Processing 49X1 rows..storing policy years for each isue age ");
			while (mortalityRows.hasNext()) {
				
				Row t049x1Row = getRow(mortalityRows.next());
				int issueAge = getInt(t049x1Row.getValueOf(FieldNames.T049X1_ISSUE_AGE));
				int plcyYear = getInt(t049x1Row.getValueOf(FieldNames.T049X1_POLICY_YEAR).trim());

				if (issueAges.containsKey(issueAge+"")){
					ArrayList<String> al = issueAges.get(issueAge+"");
					if (!al.contains(plcyYear+"")) 
						al.add(plcyYear+"");
				} else {
					ArrayList<String> al = new ArrayList<String>();
					al.add(plcyYear+"");
					issueAges.put(issueAge+"", al);
				}
			}
			
			_log.debug("Processing 49X1 rows is done..validating policy years ");
			
			for (int i = stAge; i <= endAge; i++) {
				
				if (!issueAges.containsKey(""+i)){
					_messages.add("Issue Age "+i+" is missing in T049X1 for subset "+tableSubset+". Start and End Ages in T049X are "+stAge+" and "+endAge );
					continue;
				}
				
				ArrayList<String> policies = issueAges.get(""+i);
								
				if (!tableType.equals("AGG")) {
					if (!policies.contains("999")) {
						_messages.add("Issue Age "+i+" is missing 999 policy duration in T049X1 for subset "+tableSubset+". A 999 is required for non Aggregates");
					}
				}
				
				for (int j = 1; j <= selectPeriod; j++) {
					if (!policies.contains(j+"")) {
						_messages.add("Issue Age "+i+" is missing policy duration "+j+" in T049X1 for subset "+tableSubset+". All issue age policy durations should be present for the select periods ( 1 to "+selectPeriod+" )");
					}
				}
			}
		}
			
	
	}

	private void processInterestRate(Iterator table51x)	throws Exception {
		
		_log.debug("Processing Interest Rates..");
		
		HashMap<String, Row> subsetXInterestRate = new HashMap<String, Row>();
		while (table51x.hasNext()) {
			Row interestRate = getRow(table51x.next());
			String tableSubset = interestRate.getTableSubset();
			if (!subsetXInterestRate.containsKey(tableSubset.trim()))
				subsetXInterestRate.put(tableSubset.trim(), interestRate);
		}
		
		_log.debug("Number of 51 subsets "+subsetXInterestRate.size());
		
		table51x = subsetXInterestRate.keySet().iterator();
				
		while (table51x.hasNext()) 
		{
			String tableSubset = (String)table51x.next();
			
			_log.debug("Processing 51 subset "+tableSubset);
			Row interestRate = getRow(subsetXInterestRate.get(tableSubset));
			
			int stPolicyYear = getInt(interestRate.getValueOf(FieldNames.T051X_STRT_PLCY_YY));
			int endPolicyYear = getInt(interestRate.getValueOf(FieldNames.T051X_ENDING_POLICY_YEAR));
			
			_log.debug("Start and end policy years "+stPolicyYear+" "+endPolicyYear);
			
			_log.debug("Getting 51X1 rows for subset "+tableSubset);
			Iterator interestRateRows = getMergedRows(envId, interestRate.getCompanyCode(), "51X", tableSubset);
			
			ArrayList<String> al = new ArrayList<String>();
			while (interestRateRows.hasNext()) {
				Row interestRateSub = getRow(interestRateRows.next());
				String interestRateSeq = "" + getInt(interestRateSub.getValueOf(FieldNames.T051X1_INTEREST_RATE_SEQ));
				if (!al.contains(interestRateSeq)) 
					al.add(interestRateSeq);
			}
			
			_log.debug("Getting 51X1 rows done. checking interest rates with start and end policy years..");
			for (int i = stPolicyYear; i <= endPolicyYear; i++){
				if (!al.contains(("" + i))) 
					_messages.add("IntRateSeq "+i+" is missing in T051X1 for subset "+tableSubset.trim()+". IntRateSeq should match "+stPolicyYear+" to "+endPolicyYear+" years in T051X");
			}
		}
	
	}

	private void processGuideLineRider(String tableId, String[] subsets,
									   String[] subsets1, String companyCode)
		throws Exception {

		_log.debug("Processing Guide Line rider..");
		Row mortality = null;
		Object obj = null;
		int policies[] = new int[subsets.length];
		int ages[] = new int[subsets1.length];
		Iterator mortalityMergedRows = null;

		for (int i = 0; i < subsets.length; i++) 
		{
			if (!subsets[i].equalsIgnoreCase("")) 
			{
				mortalityMergedRows = getMergedRows(envId, companyCode,tableId, subsets[i]);
				int count = 0;

				while (mortalityMergedRows.hasNext()) {
					obj = mortalityMergedRows.next();
					mortality = getRow(obj);
					policies[i] = getInt(mortality.getValueOf(FieldNames.T049X_END_AGE))
								  - getInt(mortality.getValueOf(FieldNames.T049X_START_AGE));
					if (!mortality.getValueOf(FieldNames.T049X_ERROR_IND).trim().equals("")) {
						_messages.add("Error Ind in table T049X is not spaces :"
									  + mortality.getValueOf(FieldNames.T049X_ERROR_IND));
					}
					count++;
				}
				if (count == 0) {
					_messages.add(" Mortality pointer is not found in T047X, Subset: "
								  + subsets[i]);
				}
			}
		}
		tableId = Constants.INTEREST_RATE.substring(Constants.INTEREST_RATE.length()
													- 4, Constants.INTEREST_RATE.length()
														- 1);
		Row interestRate = null;
		Iterator interestRateMergedRows = null;

		for (int j = 0; j < subsets1.length; j++) {
			interestRateMergedRows = getMergedRows(envId, companyCode,
												   tableId, subsets1[j]);
			int count = 0;

			while (interestRateMergedRows.hasNext()) {
				obj = interestRateMergedRows.next();
				interestRate = getRow(obj);
				ages[j] = getInt(interestRate.getValueOf(FieldNames.T051X_ENDING_POLICY_YEAR))
						  - getInt(interestRate.getValueOf(FieldNames.T051X_STRT_PLCY_YY));
				if (!interestRate.getValueOf(FieldNames.T051X_ERROR_IND).trim().equals("")) {
					_messages.add("Error Ind in table T051X is not spaces :"
								  + interestRate.getValueOf(FieldNames.T051X_ERROR_IND));
				}
				count++;
			}
			if (count == 0) {
				_messages.add(" Interest rate pointer( T051X ) is not found in T047X, Subset: "
							  + subsets1[j]);
			}
		}


		for (int policie : policies) {
			for (int age : ages) {
				if (policie > age) {
					_messages.add("Age Range in T049X <> Age Range in Table T051X. "+policie+" > "+age);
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

	private Row getRow(Object object) throws Exception{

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
