package com.csc.fsg.life.pw.web.actions.clone;

import java.io.BufferedReader;
import java.io.StringReader;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.StringTokenizer;
import java.util.Vector;

import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.web.actions.table.MergedDataAssistent;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.environment.WhereUsedAssistent;

import com.csc.fsg.life.pw.web.io.CommonWIPRow;
import com.csc.fsg.life.pw.web.io.Row;
import com.csc.fsg.life.pw.web.io.RowManager;
import com.csc.fsg.life.pw.web.io.TableDescriptor;
import com.csc.fsg.life.pw.web.io.TableDescriptorManager;
import com.csc.fsg.life.pw.web.io.WIPRows;
import com.csc.fsg.life.pw.web.io.WIPTableFilter;

/* Modifications: ENH761, T0103, T0091, T0094, ENH959, ENH961 */
// ENH959 - keep statistics 

public class UpdateParentPointers {


	public static boolean areChangesInWIP(Connection wipConn,String envId, String company,  
			String tableId, String subset,String pointerColumnName,String ptrValue) throws Exception {
		
		
		WIPTableFilter wtf = new WIPTableFilter();
		Vector<String> tableIds = new Vector<String>();
		tableIds.addElement(tableId);
		wtf.setTableIds(tableIds);
		wtf.setSubsetName(subset);
		wtf.setCompanyCode(company);
		wtf.setEnvironment(envId);
		
		
		ArrayList list = new MergedDataAssistent().getWIPRows(wipConn, wtf, "ORDER BY EBCDIC_KEY asc");
		
		boolean changesInWIP = false;
		if (!list.isEmpty()){
			
			for (int i = 0; i < list.size(); i++) {
				CommonWIPRow cWipRow = (CommonWIPRow)list.get(i);
				Row row = new RowManager(envId).getBlankRow(tableId);
				row.setColumns(cWipRow.getKeyAndDataConcatenated(true));
				// V1 SPR 104 - add trim() before check
				StringTokenizer tokens = new StringTokenizer(pointerColumnName,",");
				while(tokens.hasMoreTokens()){
					String token = tokens.nextToken();
					if (row.getValueOf(token).trim().equals(ptrValue.trim()) ){//&& !cWipRow.getProjectName().equals(project)){
						changesInWIP = true;
						break;
					}
				}
				if(changesInWIP)
					break;
			}
		}
		
		return changesInWIP;
	}

	public static String updateParentPtrs(Connection wipConn,String envId, String company,String productPrefix, String parentTableId,
			String parentSubset,String pointerColumnName,String ptrOldValue,String ptrNewValue,String project, String userId) 
			throws Exception {
		return updateParentPtrs(wipConn, envId, company, productPrefix,
				parentTableId, parentSubset, pointerColumnName, ptrOldValue,
				ptrNewValue, project, userId, null);
	}		

	public static String updateParentPtrs(Connection wipConn,String envId, String company,String productPrefix, String parentTableId,
			String parentSubset,String pointerColumnName,String ptrOldValue,
			String ptrNewValue,String project, String userId, CloneStatistics stats) 
			throws Exception {

		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(parentTableId);
		
		
		String whereClause = " WHERE COMPANY_CODE = '"+company+"' AND TABLE_SUBSET = '"+parentSubset.trim()
													+"' AND "+pointerColumnName+" = '"+ptrOldValue.trim()+"' ";
		
		if(environment.isCompDesigner()){
			StringBuffer whereClauseBuffer = new StringBuffer();
			
			whereClauseBuffer.append(" WHERE COMPANY_CODE = '"+company+"' AND (");
			StringTokenizer tokens = new StringTokenizer(pointerColumnName,",");
			while(tokens.hasMoreTokens()){
				String token = tokens.nextToken();
				whereClauseBuffer.append(token + " = '"+ptrOldValue.trim()+"'");
				if(tokens.hasMoreTokens())
					whereClauseBuffer.append(" OR ");
			}
			whereClauseBuffer.append(")");
			whereClause = whereClauseBuffer.toString();
		}
		
		Vector<Row> rows = td.getTableRowsGivenCond(environment, whereClause);
		
		// refactor plan key
		PlanCriteriaTO plan = new PlanCriteriaTO();
		plan.setEnvironment(envId);
		plan.setCompanyCode(company);
		plan.setProductPrefix(productPrefix);
		plan.setTablePtrId(parentTableId);
		plan.setTablePtrSubset(parentSubset);
		plan.setViewChanges(true);
		//boolean isShared = new WhereUsedAssistent(environment).isSharedSubset(wipConn,company, parentTableId, parentSubset, productPrefix, "WITH");
		boolean isShared = false;
		if(!environment.isCompDesigner())
			isShared = new WhereUsedAssistent(environment).isSharedSubset(wipConn, plan);
		
		int changedColPosition = td.getNumberOfColumns()+1;
		if(!environment.isCompDesigner()){
			changedColPosition = (td.getColumnDescriptor(pointerColumnName)).getMetaData().getDbColumnPosition();			
		}
		StringBuffer wipStream = new StringBuffer();
		
		prepareTableDescLine(wipStream,td,isShared) ;
		prepareWIPDescLine(wipStream, envId, company, parentSubset, project, userId);
		prepareWIProws(wipStream,rows, td.getNumberOfColumns(),productPrefix, pointerColumnName,ptrOldValue, ptrNewValue,changedColPosition,stats);
		
		//System.out.println(wipStream.toString());
		
		BufferedReader bufferedReader = new BufferedReader(new StringReader(wipStream.toString()));
		String results =  new WIPRows(bufferedReader).saveToWIP(wipConn);
		bufferedReader.close();
		results = parseResults(results);
		return results;
	}
	

	private static void prepareTableDescLine(StringBuffer tdescLine,TableDescriptor td,boolean isShared) {
		
		int attributes = 0;
		attributes |= Constants.TABLE_ATTR_DO_POINTER_MAINTENANCE;
		if (isShared)
			attributes |= Constants.TABLE_ATTR_SHARED;
	
		tdescLine.append(attributes).append(Constants.HTAB);
		tdescLine.append(td.getNumberOfColumns()).append(Constants.HTAB);
		tdescLine.append(td.getTableName()).append(Constants.HTAB);
		tdescLine.append(TableDescriptorManager.getTableId(td.getTableName())).append(Constants.EOL);
	}

	private static void prepareWIPDescLine(StringBuffer wipdescLine, String schema, String company, String subset, String project, String user) {
		wipdescLine.append(schema).append(Constants.HTAB);
		wipdescLine.append(company).append(Constants.HTAB);
		wipdescLine.append(subset).append(Constants.HTAB);
		wipdescLine.append(project).append(Constants.HTAB);
		wipdescLine.append(user.toUpperCase()).append(Constants.EOL);
	}
	
	private static void prepareWIProws(StringBuffer wipStream,Vector<Row> rows,
			int colCount, String productPrefix,String pointerCol,String oldVal,
			String newVal,int colPos, CloneStatistics stats) throws Exception{
		
		int actionAttrib =  Constants.TABLE_ATTR_INSERT | Constants.TABLE_ATTR_ORIGINFO | Constants.TABLE_ATTR_BUS_RULE_VIEW;
		StringBuffer changedColsStr = new StringBuffer();
		for (int i=1;i<=colCount;i++){
			if (i==colPos)
				changedColsStr.append("1");
			else
				changedColsStr.append("0");
		}
		
		for (int i=0;i<rows.size();i++){
			Row row = rows.get(i);
			String oldData = row.getDataColumnsAsString("|");
			String oldKey = row.getKeyColumnsAsString("|");
			
			if(pointerCol.contains(",")){
				StringTokenizer tokens = new StringTokenizer(pointerCol,",");
				if(tokens.countTokens()!=0){
					while(tokens.hasMoreTokens()){
						String colName = tokens.nextToken();
						if(row.getValueOf(colName).equals(oldVal)){
							row.setValueOf(colName, newVal);
							changedColsStr.setCharAt((row.getTableDescriptor().getColumnDescriptor(colName)).getMetaData().getDbColumnPosition()-1, '1');
						}
					}
				}
			}else
				row.setValueOf(pointerCol, newVal);

			wipStream.append(actionAttrib).append(Constants.HTAB);
			wipStream.append("UPDATE").append(Constants.HTAB);
			wipStream.append(i).append(Constants.HTAB);
			wipStream.append(productPrefix).append(Constants.HTAB);
			wipStream.append(row.getColumnsAsString("\t")).append(Constants.HTAB);
			wipStream.append(changedColsStr).append(Constants.HTAB);
			wipStream.append(oldKey).append(Constants.HTAB);
			wipStream.append(oldData).append(Constants.HTAB);
			wipStream.append(oldVal.trim()).append(Constants.HTAB);
			wipStream.append(Constants.EOL);
			if ( stats != null )
				stats.parentRowsInserted++;
		}

	}
	
	// ENH961 - handle "more..." in error lines
	private static String parseResults(String results) throws Exception {
		StringBuffer message = new StringBuffer();
		BufferedReader br = new BufferedReader(new StringReader(results));

		String line = br.readLine();

		int end = line.indexOf(Constants.HTAB);
		int errorCount = Integer.parseInt(line.substring(0, end));
		int start = ++end;
		String errorMessage = line.substring(start);

		if (errorCount == 0) {
			return message.toString();
		} else if (errorCount == -1) {
			message.append(" Parent Table update is Unsuccessful \\n" + errorMessage);
			return message.toString();
		} else if (errorCount == -2) {
			message.append("Shared Subset Error");
			return message.toString();
		}else if (errorCount == -3) {
			message.append(errorMessage).append("\\n");
			while ((line = br.readLine()) != null) 
				message.append(line).append("\\n");
			return message.toString();
		}

		while ((line = br.readLine()) != null) {

			if (line.trim().length() == 0)
				continue;

			end = line.indexOf(Constants.HTAB);
			String errorInd = line.substring(0, end);

			start = ++end;
			end = line.indexOf(Constants.HTAB, start);
			int rowIndex = -1;
			try {
				rowIndex = Integer.parseInt(line.substring(start, end));
			} catch (NumberFormatException ex) {
				// ignore
			}

			start = ++end;

			if ( rowIndex != -1 ) {
				if (!errorInd.equalsIgnoreCase(Constants.SUCCESSFUL_SAVE))
					message.append(
							"Row " + (rowIndex + 1) + ": " + line.substring(start))
							.append("\n");
			} else {
				message.append(line.substring(start)).append("\n");
			}

		}
		br.close();
		return message.toString();

	}
	
	
	
	

}
