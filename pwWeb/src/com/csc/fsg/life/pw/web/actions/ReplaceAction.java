package com.csc.fsg.life.pw.web.actions;


import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.util.*;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.HighValueHandler;
import com.csc.fsg.life.pw.web.utils.TransactionAssistent;

/* Modifications: ENH764, T0091, ENH961 */

/**
 * Respond to client request for Replace action
 */
public class ReplaceAction extends BaseAction {

	public void process(IRequest reqObj, IResponse res) throws Exception {
		HashMap req = reqObj.getRequest();

		String envId = getRequestParam(req, "environment");
		String companyCode = getRequestParam(req, "company");
		String productPrefix = getRequestParam(req, "productPrefix");
		String tableId = getRequestParam(req, "tableId");
		String subset = getRequestParam(req, "subset");
		String columnName = getRequestParam(req, "columnName");
		String findValue = getRequestParam(req, "findValue");
		String replaceValue = getRequestParam(req, "replaceValue");
		String project = getRequestParam(req, "project");
		String userId = reqObj.getUser().getUserId();

		if ( envId == null || companyCode == null || tableId == null
				|| columnName == null || findValue == null
				|| replaceValue == null || project == null ) {
			throw new Exception("Missing parameter(s)");
		}

		// verify nothing in WIP for this table
		WIPTableFilter filter = new WIPTableFilter();
		filter.setEnvironment(envId);
		filter.setCompanyCode(companyCode);
		if ( productPrefix != null )
			filter.setProductPrefix(productPrefix);
		Vector<String> tableIds = new Vector<String>();
		tableIds.addElement(tableId);
		filter.setTableIds(tableIds);
		if ( subset != null )
			filter.setSubsetName(subset);		
		WIPRows wipRows = new WIPRows(filter, null, false);
		// ENH961 - throw InfoException
		if ( wipRows.size() > 0 )
			throw new InfoException("Replace is not allowed because WIP changes exist for the table.");
		
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		
		// do the work
		int numRows = replace(environment, companyCode,	productPrefix, tableId,
				subset, columnName, findValue, replaceValue, project, userId);
		
		// respond to client
		String msg = Constants.REPLACE_VALUE_NOT_FOUND_MSG;
		if ( numRows > 0 ) {
			String sRow = (numRows == 1) ? " row " : " rows ";
			msg = numRows + sRow + "saved to the WIP.";
		}
		res.println(msg);
	}
	
	private int replace(Environment environment, String companyCode,
			String productPrefix, String tableId, String subset, String columnName,
			String findValue, String replaceValue, String project,
			String userId) throws Exception {
		
		TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(tableId);
		ColumnDescriptor cd = td.getColumnDescriptor(columnName);
		
		// prepare select query to find rows containing "find" value
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT * FROM ").append(environment.getSchema()).append(".").append(td.getTableName());
		sb.append(" WHERE COMPANY_CODE = '").append(companyCode).append("'");
		if ( (productPrefix != null) && !productPrefix.equals("C") && td.hasProductPrefix() )
			sb.append(" AND PRODUCT_PREFIX = '").append(productPrefix).append("'");
		if ( subset != null )
			sb.append(" AND TABLE_SUBSET = '").append(subset).append("'");
		
		if ( UtilMethods.isNumeric(cd.getDataType()) ) {
			sb.append(" AND ").append(columnName).append(" = ").append(findValue);
		} else {
			// for string values, use PreparedStatement param to handle high values
			if ( cd.isKey() && findValue.startsWith("*") )
				findValue = HighValueHandler.convertAsteriskToHV(findValue, environment.getId());
			sb.append(" AND ").append(columnName).append(" = ?");
		}
		
		Connection con = null;
		Connection wipCon = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		int numRowsReplaced = 0;
		Object args[] = new Object[1];
		args[0] = replaceValue;
		int packetSize = environment.getProps().getPacketSize();
		WIPRows wipRows = new WIPRows();
		TransactionAssistent ta = null;
		try 
		{
			con = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);

			wipCon = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
			// Don't autoCommit so rollback is possible
			//wipCon.setAutoCommit(false);
			ta = new TransactionAssistent(environment.getId(), project, wipCon);

			// search for rows matching "find" value
			ps = con.prepareStatement(sb.toString());
			if ( !UtilMethods.isNumeric(cd.getDataType()) )
				ps.setString(1, findValue);
			rs = ps.executeQuery();
			
			// Handle one row at a time so we don't bring all rows into memory.
			while ( rs.next() ) {
				Row row = td.hydrateFrom(rs, environment.getId());

				// Construct UPDATE row to insert into WIP.
				CommonWIPRow cWipRow = (CommonWIPRow) WIPRowFactory.createWIPRowOfType(Constants.COMMON_WIP);
				cWipRow.setAttrMask("0");
				cWipRow.setEnvironment(environment.getId());
				cWipRow.setCompanyCode(companyCode);
				cWipRow.setDdlName(td.getTableName());
				cWipRow.setTableId(td.getTableId());
				cWipRow.setProjectName(project);
				cWipRow.setChangeUserId(userId.toUpperCase());
				cWipRow.setOperation(Constants.UPDATE_OPERATION);
				cWipRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);

				if ( td.hasTableSubset() )
					subset = row.getTableSubset();
				else
					subset = "";
				cWipRow.setSubsetName(subset);
				
				if ( SpecialHandling.getInstance().isCommonTable(td.getTableName()))
					productPrefix = "C";
				else if ( td.hasProductPrefix() )
					productPrefix = row.getProductPrefix();
				else
					productPrefix = "N";				
				cWipRow.setProductPrefix(productPrefix);

				// old concatKey/Data set to row before replacement
				cWipRow.setOldConcatKey(row.buildKey());
				cWipRow.setOldData(row.buildData());
				
				// set replace value in row
				cd.getSetterMethod().invoke(row, args);

				// new concatKey/Data set to row after replacement
				cWipRow.setNewData(row.buildData());
				cWipRow.setNewConcatKey(row.buildKey());

				// batch WIP save
				wipRows.add(cWipRow);

				// limit batch size
				if ( wipRows.size() == packetSize ) {
					new WipRowsBatchSave().saveToWIPAsBatch(wipRows,wipCon);
					//parseResults(wipRows.saveToWIP(wipCon));
					// necessary to get new WIPRows object because saveToWIP
					// closes preparedStatements.  Fix in WIPRows?
					wipRows = new WIPRows();
				}
				
				numRowsReplaced++;
			}
			// handle any remaining batched rows
			if ( wipRows.size() > 0 ) {
				new WipRowsBatchSave().saveToWIPAsBatch(wipRows,wipCon);
				//parseResults(wipRows.saveToWIP(wipCon));
			}

			// all done.  Commit.
			//wipCon.commit();
			ta.commitTransaction();
		} catch (Exception exception) {
			//if ( wipCon != null )
				//wipCon.rollback();
			if (ta!=null)
				ta.rollbackTransaction();
			throw WrapperException.wrap(exception);
		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			DBConnMgr.getInstance().releaseConnection(con);
			DBConnMgr.getInstance().releaseConnection(wipCon);
		}

		return numRowsReplaced;
	}
	
	/**
	 * Handle results from WIPRows.saveToWIP.  Throw an exception if there was)an error.
	 * @param results
	 * @throws Exception
	 */
//	private void parseResults(String results) throws Exception {
//		BufferedReader br = new BufferedReader(new StringReader(results));
//		String line = br.readLine();
//		int end = line.indexOf(Constants.HTAB);
//		int errorCount = Integer.parseInt(line.substring(0, end));
//		int start = ++end;
//		String errorMessage = line.substring(start);
//
//		if (errorCount == 0)
//			return;
//		if (errorCount == -1)
//			throw new Exception(" Save Unsuccessful: " + errorMessage);
//		if (errorCount == -2)
//			throw new Exception("Shared Subset Error");
//
//		// Construct multi-line exception message
//		StringBuffer message = new StringBuffer();
//		message.append("<HTML>").append(errorMessage).append("<br>");
//		while ((line = br.readLine()) != null) 
//			message.append(line).append("<br>");
//		br.close();
//		throw new Exception(message.toString());
//	}
}