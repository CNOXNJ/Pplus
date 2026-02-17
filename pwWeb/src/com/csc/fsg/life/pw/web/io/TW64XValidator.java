package com.csc.fsg.life.pw.web.io;

import java.sql.Connection;
import java.text.ParseException;
import java.util.*;

import org.apache.commons.logging.Log;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.actions.table.MergedDataAssistent;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/* Modifications: T0091, T0094 */

public class TW64XValidator {

	private static final Log _log = PWServerLogManager.getLog(TW64XValidator.class.getPackage().getName());
	
	public void validate(WIPRows wipRows, Connection connection,StringBuffer sb,boolean isBusinessRuleView) throws Exception{
			
		if (wipRows.isEmpty())
			return;
	
		validatePointers(wipRows, connection, sb, isBusinessRuleView);
		
		if (sb.toString().length()>0) 
			return;
		StringBuffer errors = new StringBuffer();
		validateFundType(wipRows,connection,errors,isBusinessRuleView);
		if(errors.length()>0)
			sb.append("-3" + Constants.STAB +"The change(s) failed because of following reason(s): "+Constants.SEOL + errors.toString()+Constants.SEOL);

	}
	
	private void validatePointers(WIPRows wipRows, Connection connection,
			StringBuffer sb, boolean isBusinessRuleView) throws Exception {
		WIPRow wipRow = wipRows.get(0);
		WIPTableFilter wtf = new WIPTableFilter();
		Vector<String> tableIds = new Vector<String>();
		tableIds.addElement("W64");
		wtf.setTableIds(tableIds);
		wtf.setCompanyCode(wipRow.getCompanyCode());
		String environment = wipRow.getEnvironment();
		wtf.setEnvironment(environment);
		wtf.setProductPrefix(wipRow.getProductPrefix());
		if (isBusinessRuleView)
			wtf.setSubsetName(wipRow.getSubsetName());

		TreeMap<String, Object> allRows = new TreeMap<String, Object>();
		MergedDataAssistent mda = new MergedDataAssistent();
		ArrayList list = mda.getWIPRows(connection, wtf, "ORDER BY EBCDIC_KEY asc");
		
		_log.debug("total number of rows from WIP "+list.size());
		for (int i = 0; i < list.size(); i++) {
			CommonWIPRow cRow = (CommonWIPRow) list.get(i);
			String wipKey = cRow.getEbcdicKey(false);
			allRows.put(wipKey, cRow);
		}
		
		_log.debug("total number of rows being saved  "+wipRows.size());
		for (int i = 0; i < wipRows.size(); i++) {
			CommonWIPRow cRow = (CommonWIPRow) wipRows.get(i);
			String wipKey = cRow.getEbcdicKey(false);
			Object obj = allRows.put(wipKey, cRow);
		}
		
		Vector<Row> sourceRows = mda.getSourceRows(wtf);
		_log.debug("total number of source rows  "+sourceRows.size());
		
		for (int j = 0; j < sourceRows.size(); j++) {
			Row sourceRow = sourceRows.elementAt(j);
			String sourceKey = sourceRow.getEBCDICKey(false);
			if (!allRows.containsKey(sourceKey))
				allRows.put(sourceKey, sourceRow);
		}
		
		Iterator<Object> iterator = allRows.values().iterator();
	
		ArrayList<Row> mergedRows = new ArrayList<Row>();
		
		Object obj = null;
		CommonWIPRow wRow = null;
		Row row = null;
		
		while (iterator.hasNext()) {
			obj = iterator.next();
			if (obj instanceof Row) {
				row = (Row) obj;
			} else {
				wRow = (CommonWIPRow) obj;
				if (wRow.isDeleted())
					continue;
				row = (new RowManager(environment)).getBlankRow("W64");
				row.setColumnValues(wRow.getKeyAndDataConcatenated(true),"");
			}
			mergedRows.add(row);
		}
		
		_log.debug("total number of merged rows  "+mergedRows.size());
		
		list.clear();
		list = null;
		sourceRows.clear();
		sourceRows = null;
		
		allRows.clear();
			
		for (int i=0;i<mergedRows.size();i++){
			Row w64Row = mergedRows.get(i);
			
			sb.append(w64Row.getValueOf(FieldNames.TW64X_COMPANY_CODE).trim()).append("-");
			sb.append(w64Row.getValueOf(FieldNames.TW64X_PRODUCT_PREFIX).trim()).append("-");
			sb.append(w64Row.getValueOf(FieldNames.TW64X_TABLE_SUBSET).trim()).append("-");
			sb.append(w64Row.getValueOf(FieldNames.TW64X_TRANSACTION_CODE).trim()).append("-");
			sb.append(w64Row.getValueOf(FieldNames.TW64X_MODEL_CODE).trim());
			
			String allocModelPtr = w64Row.getValueOf(FieldNames.TW64X_ALLOC_MODEL_TBL);
			
			ArrayList<String> ptrList = (ArrayList<String>)allRows.get(sb.toString());
			if (ptrList==null)
				ptrList = new ArrayList<String>();
				
			if (!ptrList.contains(allocModelPtr.trim()))
				ptrList.add(allocModelPtr.trim());
			
			allRows.put(sb.toString(),ptrList);
			sb.setLength(0);
		}
		
		sb.setLength(0);
			
		Iterator<String> allRowsIter = allRows.keySet().iterator();
		while (allRowsIter.hasNext()){
			String key = allRowsIter.next();
			ArrayList d = (ArrayList)allRows.get(key);
			if (d.size()>1){
				if (sb.length()==0)
					sb.append("-3" + Constants.STAB +" The following keys are pointing to multiple W66 rows "+Constants.SEOL);
				
				sb.append(key+ " is pointing to W66 subsets-");
				for (int i=0;i<d.size();i++){
					sb.append(d.get(i));
					if (i!=(d.size()-1))
						sb.append(", ");
				}
				sb.append(Constants.SEOL);
			}
		}
	}
	
	private void validateFundType(WIPRows changedRows,Connection connection, StringBuffer sb, boolean isBusinessRuleView) throws Exception{
		WIPRow changedRow = changedRows.get(0);
		String environment = changedRow.getEnvironment();
		String companyCode = changedRow.getCompanyCode();
		String product = changedRow.getProductPrefix();
		Set<String> w66pointersofTrxRB = new HashSet<String>();
		
		getSubsetsFrom64(changedRows, environment, w66pointersofTrxRB);
		if (w66pointersofTrxRB.isEmpty())
			return;

		TreeMap<String, Set<String>> fundSubsetMap = new TreeMap<String, Set<String>>(); 
		Set<String> fundNumberMasterList = new HashSet<String>();  
		
		getFundNumbersFrom66(connection, environment, companyCode, product,
				w66pointersofTrxRB, fundSubsetMap, fundNumberMasterList);

		Set<String> fundOf009inWIP = new TreeSet<String>();
		List<Row> all009Rows = new ArrayList<Row>();
				
		get009FundsFromWIP(connection, environment, companyCode,fundNumberMasterList, fundOf009inWIP, all009Rows);
		
		get009FundsFromSource(environment, companyCode, fundNumberMasterList,all009Rows,fundOf009inWIP);
	
		validateOnFinalRows(sb, all009Rows, fundSubsetMap);
	}

	private void getFundNumbersFrom66(Connection connection,
			String environment, String companyCode, String product,
			Set<String> w66pointersofTrxRB, TreeMap<String, Set<String>> fundSubsetMap,
			Set<String> fundNumberMasterList) throws Exception {
		MergedDataAssistent mda = new MergedDataAssistent();
		Iterator<String> iter = w66pointersofTrxRB.iterator();
		Collection mergedRows = null;
		while (iter.hasNext()){
			String subset = iter.next();
			mergedRows = mda.getMergedViewForSubset(connection, environment, companyCode, "W66", product,subset );
			Iterator mItr = mergedRows.iterator();
			Set<String> fundNumbers = new HashSet<String>();
			while (mItr.hasNext()){
				Object obj = mItr.next();
				Row row = null;
				if (obj instanceof Row) {
					row = (Row) obj;
				} else {
					CommonWIPRow wRow = (CommonWIPRow) obj;
					if (wRow.isDeleted())
						continue;
					row = (new RowManager(environment)).getBlankRow("W66");
					row.setColumnValues(wRow.getKeyAndDataConcatenated(true),"");
				}
				String fundNumber = row.getValueOf(FieldNames.TW66X_FUND_NUMBER).trim();
				fundNumbers.add(fundNumber);
				
				Set<String> subsetList = new TreeSet<String>();
				if(fundSubsetMap.get(fundNumber)!=null)
					subsetList = fundSubsetMap.get(fundNumber);
				subsetList.add(subset);
				fundSubsetMap.put(fundNumber,subsetList);
			}
			fundNumberMasterList.addAll(fundNumbers);
		}
	}

	private void getSubsetsFrom64(WIPRows changedRows, String environment,
			Set<String> w66pointersofTrxRB) throws Exception {
		for (int i = 0; i < changedRows.size(); i++) {
			CommonWIPRow wipRow = (CommonWIPRow) changedRows.get(i);
			if ((wipRow.getWipActionAttrMask() & Constants.TABLE_ATTR_DELETE ) == 0){
				Row tw64Row = (new RowManager(environment)).getBlankRow("W64");
				tw64Row.setColumnValues(wipRow.getKeyAndDataConcatenated(true),"");
				String trxCode = tw64Row.getValueOf(FieldNames.TW64X_TRANSACTION_CODE).trim();
				if(trxCode.equals("RB")) {
					// TT wmA SPR 6601 - don't include N/A
					String subset = tw64Row.getValueOf(FieldNames.TW64X_ALLOC_MODEL_TBL).trim();
					if ( !"N/A".equals(subset) )
						w66pointersofTrxRB.add(subset);
				}
			}
		}
	}
	
	private void get009FundsFromWIP(Connection connection, String environment, String companyCode, Set<String> fundsFrom66, Set<String> fundOf009inWIP, List<Row> all009Rows) throws Exception {
		WIPTableFilter wtf = new WIPTableFilter();
		Vector<String> tableIds = new Vector<String>();
		tableIds.addElement("009");
		wtf.setTableIds(tableIds);
		wtf.setCompanyCode(companyCode);
		wtf.setEnvironment(environment);
		ArrayList wipRows = new MergedDataAssistent().getWIPRows(connection, wtf, "ORDER BY EBCDIC_KEY asc");
		if(!wipRows.isEmpty()){
			for (int i = 0; i < wipRows.size(); i++) {
				CommonWIPRow wipRow = (CommonWIPRow) wipRows.get(i);
				Row t009Row = (new RowManager(environment)).getBlankRow("009");
				t009Row.setColumnValues(wipRow.getKeyAndDataConcatenated(true),"");
				String fund = t009Row.getValueOf(FieldNames.T009X_FUND_NUMBER).trim();
				if(fundsFrom66.contains(fund)){
					fundOf009inWIP.add(t009Row.getValueOf(FieldNames.T009X_FUND_NUMBER).trim());
					all009Rows.add(t009Row);
				}
			}
		}
	}
	
	private void get009FundsFromSource(String environment, String companyCode, Set<String> fundNumberMasterList, List<Row> all009Rows, Set<String> fundOf009inWIP) throws Exception {
		StringBuffer sql = new StringBuffer();
		Environment env = EnvironmentManager.getInstance().getEnvironment(environment);
		
		sql.append(" WHERE ");
		sql.append("COMPANY_CODE = '"+ companyCode +"' ");
		
		if(!fundNumberMasterList.isEmpty()){
			// TT wmA SPR 6601 - move AND inside if
			sql.append(" AND ");
			sql.append(FieldNames.T009X_FUND_NUMBER+ " IN ( " );
			sql.append(listToString(fundNumberMasterList));
			sql.append(" )");
		}
		
		if(!fundOf009inWIP.isEmpty()){
			sql.append(" AND ");
			sql.append(FieldNames.T009X_FUND_NUMBER+ " NOT IN ( " );
			sql.append(listToString(fundOf009inWIP));
			sql.append(" )");
		}
		
		Vector<Row> rows = env.getTableDescMgr().getTableDescriptor("009").getTableRowsGivenCond(env,sql.toString());
		if(!rows.isEmpty()){
			for (int i = 0; i < rows.size(); i++) {
				Row row = rows.get(i);
				all009Rows.add(row);
			}
		}
	}
	
	private String listToString(Set<String> l){
		String str ="";
		Iterator<String> itr = l.iterator();
		while(itr.hasNext()){
			str = str + itr.next()+" ";
			if(itr.hasNext())
				str = str + ", ";
		}
		return str;
	}
	
	private void validateOnFinalRows(StringBuffer msg, List<Row> allRows, Map<String, Set<String>> fundSubsetMap) throws Exception, ParseException {
		Set<String> subsets = new TreeSet<String>();
		Iterator<Row> itr = allRows.iterator();
		while(itr.hasNext())
		{
			Row	t009Row = itr.next();
			String fundType = t009Row.getValueOf(FieldNames.T009X_FUND_TYPE).trim();
			String fundNo = t009Row.getValueOf(FieldNames.T009X_FUND_NUMBER).trim();
			if(!fundType.equals("V"))
				subsets.addAll((fundSubsetMap.get(fundNo)));
		}
		if(!subsets.isEmpty()){
			msg.append("Reblancing trx code can only have variable funds for subset:"+ listToString(subsets));
			msg.append(Constants.SEOL);
		}	
	}

}
