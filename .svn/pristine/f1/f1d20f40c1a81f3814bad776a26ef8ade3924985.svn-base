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

public class TW66XValidator {

	private static final Log _log = PWServerLogManager.getLog(TW66XValidator.class.getPackage().getName());
	
	public void validate(WIPRows wipRows, Connection connection,StringBuffer sb,boolean isBusinessRuleView) throws Exception{
			
		if (wipRows.isEmpty())
			return;

		List<String> gcSubsets = new ArrayList<String>();
		Set<String> rbSubsets = new TreeSet<String>();
		StringBuffer msg = new StringBuffer();
		
		getSubsetsFromW64(wipRows, connection, gcSubsets, rbSubsets);

		validatePointers(wipRows, connection, sb, isBusinessRuleView, gcSubsets);

		if (sb.toString().length()>0) 
			return;
		
		StringBuffer errors = new StringBuffer();		
		
		validateFundType(wipRows,connection, errors, rbSubsets);
		
		if(errors.length()>0)
			sb.append("-3" + Constants.STAB +"The change(s) failed because of following reason(s): "+Constants.SEOL + errors.toString()+Constants.SEOL);

	}

	private void validatePointers(WIPRows wipRows, Connection connection, StringBuffer sb, boolean isBusinessRuleView, List<String> gcSubsets)
			throws Exception {
		WIPRow wipRow = wipRows.get(0);
		
		WIPTableFilter wtf = new WIPTableFilter();
		Vector<String> tableIds = new Vector<String>();
		tableIds.addElement("W66");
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
				row = (new RowManager(environment)).getBlankRow("W66");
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
		
		HashMap<String, ArrayList<String>> typeCheck = new HashMap<String, ArrayList<String>>();
		
		for (int i=0;i<mergedRows.size();i++){
			Row w66Row = mergedRows.get(i);
			
			if (w66Row.getValueOf(FieldNames.TW66X_ALLOC_TYPE).equals("S"))
				continue;
			
			
			sb.append(w66Row.getValueOf(FieldNames.TW66X_COMPANY_CODE).trim()).append("-");
			sb.append(w66Row.getValueOf(FieldNames.TW66X_PRODUCT_PREFIX).trim()).append("-");
			sb.append(w66Row.getValueOf(FieldNames.TW66X_TABLE_SUBSET).trim()).append("-");
			sb.append(w66Row.getValueOf(FieldNames.TW66X_EFFECTIVE_DATE).trim());
			
			String allocPercent = w66Row.getValueOf(FieldNames.TW66X_ALLOC_PCT);
			
			String subset  = w66Row.getValueOf(FieldNames.TW66X_TABLE_SUBSET);
			String allocType = w66Row.getValueOf(FieldNames.TW66X_ALLOC_TYPE);
		
			if (gcSubsets.contains(subset.trim())){
				
				ArrayList<String> l = typeCheck.get(subset.trim());
				if (l==null)
					l = new ArrayList<String>();
				
				//if (!l.contains(allocType.trim()))
					l.add(allocType.trim());
				
				typeCheck.put(subset.trim(),l);
			 }
			
			Double totalPercent = (Double)allRows.get(sb.toString());
			if (totalPercent!=null){
				double td = totalPercent.doubleValue();
				double d = Double.parseDouble(allocPercent);
				allRows.put(sb.toString(), new Double(td+d));
			}else{
				allRows.put(sb.toString(), new Double(allocPercent));
			}	
			sb.setLength(0);
		}
		
		sb.setLength(0);
			
		Iterator<String> allRowsIter = allRows.keySet().iterator();
		while (allRowsIter.hasNext()){
			String key = allRowsIter.next();
			Double d = (Double)allRows.get(key);
			if (d.doubleValue()!=100.0){
				if (sb.length()==0)
					sb.append("-3" + Constants.STAB +" For the following keys, the allocation percent is not 100% for allocation types 'D' or 'B' "+Constants.SEOL);
				sb.append(key+ "---" +d.doubleValue()+Constants.SEOL);
			}
		}
		
		StringBuffer typeBuffer = new StringBuffer();
		allRowsIter = typeCheck.keySet().iterator();
		while (allRowsIter.hasNext()){
			String key = allRowsIter.next();
			ArrayList l = (ArrayList)allRows.get(key);
			
			if (l==null || l.isEmpty()){
			//	typeBuffer.append(key+ " does not contain source (S) and destination (D) allocation types. "+Constants.SEOL);
			}
			else{
				if (!l.contains("S"))
					typeBuffer.append(key+ " does not contain source allocation (S) type. "+Constants.SEOL);
				
				if (!l.contains("D"))
					typeBuffer.append(key+ " does not contain destination allocation (D) type."+Constants.SEOL);
				
				int scount = 0;
				for (int i=0;i<l.size();i++){
					if (l.get(i).toString().equalsIgnoreCase("S"))
						scount++;
				}
				
				if (scount>1)
					typeBuffer.append(key+ " contains more than one source allocation type. "+Constants.SEOL);
			}
		
			
		}
		
		if (typeBuffer.length()>0){
			sb.append(Constants.SEOL);
			sb.append("The allocation type is not defined correctly for the following keys."+Constants.SEOL);
			sb.append(typeBuffer+Constants.SEOL);
		}
	}
	
	public void getSubsetsFromW64(WIPRows wipRows, Connection connection, List<String> gcsubsetList, Set<String> rbsubsetList) throws Exception{
		
		WIPRow wipRow = wipRows.get(0);
		WIPTableFilter wtf = new WIPTableFilter();
		Vector<String> tableIds = new Vector<String>();
		tableIds.addElement("W64");
		wtf.setTableIds(tableIds);
		wtf.setCompanyCode(wipRow.getCompanyCode());
		String environment = wipRow.getEnvironment();
		wtf.setEnvironment(environment);
		wtf.setProductPrefix(wipRow.getProductPrefix());

		MergedDataAssistent mda = new MergedDataAssistent();
		ArrayList mergedRows = new ArrayList(mda.getAllMergedRows(wtf));
		Iterator iterator = mergedRows.iterator();	
				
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
			
			String trxCode = row.getValueOf(FieldNames.TW64X_TRANSACTION_CODE).trim();
			String subset = row.getValueOf(FieldNames.TW64X_ALLOC_MODEL_TBL).trim();
			if (trxCode.equals("GC")){
				if (!gcsubsetList.contains(subset))
					gcsubsetList.add(subset);
			}else if(trxCode.equals("RB")){
				rbsubsetList.add(subset);
			}
		}
	}
		
	private void validateFundType(WIPRows changedRows,Connection connection, StringBuffer sb, Set<String> rbSubsets) throws Exception{
		WIPRow changedRow = changedRows.get(0);
		String environment = changedRow.getEnvironment();
		String companyCode = changedRow.getCompanyCode();

		TreeMap<String, Set<String>> fundSubsetMap = new TreeMap<String, Set<String>>(); 
		Set<String> fundsFrom66 = new HashSet<String>();
		
		getFundNumbersFrom66(changedRows, rbSubsets, environment, fundsFrom66, fundSubsetMap);
		
		if(fundsFrom66.isEmpty())
			return;
		
		Set<String> fundOf009inWIP = new TreeSet<String>();
		List<Row> all009Rows = new ArrayList<Row>();

		get009FundsFromWIP(connection, environment, companyCode,fundsFrom66, fundOf009inWIP, all009Rows);
		
		get009FundsFromSource(environment, companyCode, fundsFrom66,all009Rows,fundOf009inWIP);

		validateOnFinalRows(sb, all009Rows, fundSubsetMap);
		
	}

	private void getFundNumbersFrom66(WIPRows changedRows, Set<String> rbSubsets, String environment, Set<String> fundsFrom66, TreeMap<String, Set<String>> fundSubsetMap) throws Exception {
		for (int i = 0; i < changedRows.size(); i++) {
			CommonWIPRow wipRow = (CommonWIPRow) changedRows.get(i);
			if ((wipRow.getWipActionAttrMask() & Constants.TABLE_ATTR_DELETE ) == 0){
				Row tw66Row = (new RowManager(environment)).getBlankRow("W66");
				tw66Row.setColumnValues(wipRow.getKeyAndDataConcatenated(true),"");
				String tableSubset = tw66Row.getValueOf(FieldNames.TW66X_TABLE_SUBSET).trim();
				if(rbSubsets.contains(tableSubset)){
					String fundNo = tw66Row.getValueOf(FieldNames.TW66X_FUND_NUMBER).trim();
					fundsFrom66.add(fundNo);
					
					Set<String> subsetList = new TreeSet<String>();
					if(fundSubsetMap.get(fundNo)!=null)
						subsetList = fundSubsetMap.get(fundNo);
					subsetList.add(tableSubset);
					fundSubsetMap.put(fundNo,subsetList);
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

	private void get009FundsFromSource(String environment, String companyCode, Set<String> fundsFrom66, List<Row> all009Rows, Set<String> fundOf009inWIP) throws Exception {
		StringBuffer sql = new StringBuffer();
		Environment env = EnvironmentManager.getInstance().getEnvironment(environment);
		
		sql.append(" WHERE ");
		sql.append("COMPANY_CODE = '"+ companyCode +"' ");
		sql.append(" AND ");
		
		if(!fundsFrom66.isEmpty()){
			sql.append(FieldNames.T009X_FUND_NUMBER+ " IN ( " );
			sql.append(listToString(fundsFrom66));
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

}
