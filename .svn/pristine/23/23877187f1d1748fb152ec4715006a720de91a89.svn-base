package com.csc.fsg.life.pw.web.actions.rcm;

import java.io.*;
import java.sql.*;
import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.common.util.WIPProperties;
import com.csc.fsg.life.pw.web.actions.importexport.*;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;

import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/** Modifications V-E190, V-E105, T0091, T0094, ENH960, ENH961, WMABASEIXI-3751, WMABASEIXI-3790 , PPLUSBASEIXX-2790*/
// ENH960 - handle "report" format
// ENH961 make HTML report formats consistent
// WMABASEIXI-3751 - rewrite so all rows are not pulled into memory
// 		Also, support "count" command to return count of rows in report
//		Also, set report content type to text/plain to force download dialog
// WMABASEIXI-3790 - use project/table/user lists to specify rows instead of PROMOTION_LOCK = 'L'

public final class RCMExportAction extends BaseAction {

	private static Log _log = PWServerLogManager.getLog(RCMExportAction.class
	        .getPackage().getName());
	
	String[] colHeaders = {"Package-Id","Project","Environment","Company","Product Prefix", "User", "Operation", "Subset", "Table", "New-Data","Time Stamp"}; 

	String projectList = ""; 
	String projectWhere = ""; 
	boolean searchPlanWIP = true;
	boolean searchIndexWIP = true;
	String tableList = ""; 
	String tableWhere = ""; 
	String userList = ""; 
	String userWhere = ""; 
	
	public void process(IRequest reqObj, IResponse res) throws Exception {
		HashMap req = reqObj.getRequest();

		try {
			String format = getRequestParam(req, "format");
			String envId = getRequestParam(req, "envId");
			String projects = getRequestParam(req, "projects");
			String tables = getRequestParam(req, "tables");
			String users = getRequestParam(req, "users");
			String command = getRequestParam(req, "command");

			parseUserArgs(projects, tables, users);
			if ( (command != null) && command.equals("count") )
				countRows(envId, format, req, res);
			else
				export(envId, format, req, res);
		} catch (Exception e) {
			StringWriter sw = new StringWriter();
			e.printStackTrace(new PrintWriter(sw));
			ExportAction.printHTMLMessage("Export Error",sw.toString(),res);
			sw.close();
		}

	}
	
	private void parseUserArgs(String projects, String tables, String users) {
		if ( projects != null && projects.trim().length() > 0 ) {
			String[] tokens = projects.split("\\t");
			if ( !tokens[0].equalsIgnoreCase("None") ) {
				projectWhere = " and PROJECT_NAME in (";
				for (int i=0; i < tokens.length; i++) {
					projectWhere += "'" + tokens[i] + "'";
					if ( i < (tokens.length-1) )
						projectWhere += ", "; 
					projectList += tokens[i];
					if ( i < (tokens.length-1) )
						projectList += ", "; 
				}
				projectWhere += ")";
			}
		}
		//if ( projectList.length() == 0 )
		//	projectList = "All";
	
		if ( tables != null && tables.trim().length() > 0 ) {
			String[] tokens = tables.split("\\t");
			if ( !tokens[0].equalsIgnoreCase("None") ) {
				searchPlanWIP = false;
				searchIndexWIP = false;
				tableWhere = " and DDLNAME in (";
				for (int i=0; i < tokens.length; i++) {
					String[] tableTokens = tokens[i].split("-");
					String table = tableTokens[0].trim();
					if ( table.equals("T000X") )
						searchPlanWIP = true;
					else if ( table.equals("T000XA") )
						searchIndexWIP = true;
					tableWhere += "'" + table + "'";
					if ( i < (tokens.length-1) )
						tableWhere += ", "; 
					tableList += table;
					if ( i < (tokens.length-1) )
						tableList += ", "; 
				}
				tableWhere += ")";
			}
		}
		//if ( tableList.length() == 0 )
		//	tableList = "All";
		
		if ( users != null && users.trim().length() > 0 ) {
			String[] tokens = users.split("\\t");
			if ( !tokens[0].equalsIgnoreCase("None") ) {
				userWhere = " and CHANGE_USER_ID in (";
				for (int i=0; i < tokens.length; i++) {
					userWhere += "'" + tokens[i] + "'";
					if ( i < (tokens.length-1) )
						userWhere += ", "; 
					userList += tokens[i];
					if ( i < (tokens.length-1) )
						userList += ", "; 
				}
				userWhere += ")";
			}
		}
		//if ( userList.length() == 0 )
		//	userList = "All";
	}
	
	private void export(String envId, String format, HashMap req, IResponse out) throws Exception      
	{

		Connection conn = null;
		Statement stmtPlan = null;
		Statement stmtIndex = null;
		Statement stmtCommon = null;
		ResultSet rsPlan = null;
		ResultSet rsIndex = null;
		ResultSet rsCommon = null;
						
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		
		try {						
			conn =  DBConnMgr.getInstance().getConnection(envId,DBConnMgr.APPL);
			
			String orderBy = " order by PROJECT_NAME ASC, TIME_STAMP ASC";
			String sql = null;
			
			if(!environment.isCompDesigner()){
				if ( searchPlanWIP ) {
					sql = "select * from "+ environment.getApplSchema()+ ".PLANWIP" +
						" WHERE ENVIRONMENT='"+ envId + "' " + projectWhere + userWhere + orderBy;
					stmtPlan = conn.createStatement();
					rsPlan = stmtPlan.executeQuery(sql);
				}
				
				if ( searchIndexWIP ) {
					sql = "select * from "+ environment.getApplSchema()+ ".INDEXWIP" +
						" WHERE ENVIRONMENT='"+ envId + "' " + projectWhere + userWhere + orderBy;
					stmtIndex = conn.createStatement();
					rsIndex = stmtIndex.executeQuery(sql);
				}
			}
			
			sql = "select * from "+ environment.getApplSchema()+ ".COMMONWIP" +
				" WHERE ENVIRONMENT='"+ envId + "' " + projectWhere + tableWhere + userWhere + orderBy;
			stmtCommon = conn.createStatement();
			rsCommon = stmtCommon.executeQuery(sql);
		
			ExportAction.setResponseAttributes(out, format,  "WIPExport");

			if (format.equalsIgnoreCase("report")){
				outputReport(rsPlan, rsIndex, rsCommon, envId, out);
			}else if (format.equalsIgnoreCase("html")){
				outputHTML(rsPlan, rsIndex, rsCommon, out);
			}else if (format.equalsIgnoreCase("tsv")){
				outputSV("\t", rsPlan, rsIndex, rsCommon, out);
			}else if (format.equalsIgnoreCase("csv")){
				outputSV(",", rsPlan, rsIndex, rsCommon,  out);
			}else if (format.equalsIgnoreCase("excel")){
				ExportToExcel.outputExcel(colHeaders, rsPlan, rsIndex, rsCommon, out, "WIPExport", envId);
			}
	
		} finally {
			Utils.closeResultSet(rsPlan);
			Utils.closeResultSet(rsIndex);
			Utils.closeResultSet(rsCommon);
			Utils.closeStatement(stmtPlan);
			Utils.closeStatement(stmtIndex);
			Utils.closeStatement(stmtCommon);
			DBConnMgr.getInstance().releaseConnection(conn);
		}
	}
	
	private void countRows(String envId, String format, HashMap req, IResponse out) throws Exception      
	{

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
						
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		
		try {						
			conn =  DBConnMgr.getInstance().getConnection(envId,DBConnMgr.APPL);
			stmt = conn.createStatement();
			
			String sql = null;
			int count = 0;
			
			if(!environment.isCompDesigner()){
				if ( searchPlanWIP ) {
					sql = "select count(*) from "+ environment.getApplSchema()+ ".PLANWIP" +
						" WHERE ENVIRONMENT='"+ envId + "' " + projectWhere + userWhere;
					rs = stmt.executeQuery(sql);
					if ( rs.next() )
						count += rs.getInt(1);
					rs.close();
				}
				
				if ( searchIndexWIP ) {
					sql = "select count(*) from "+ environment.getApplSchema()+ ".INDEXWIP" +
						" WHERE ENVIRONMENT='"+ envId + "' " + projectWhere + userWhere;
					rs = stmt.executeQuery(sql);
					if ( rs.next() )
						count += rs.getInt(1);
					rs.close();
				}
			}
			
			sql = "select count(*) from "+ environment.getApplSchema()+ ".COMMONWIP" +
				" WHERE ENVIRONMENT='"+ envId + "' " + projectWhere + tableWhere + userWhere;
			rs = stmt.executeQuery(sql);
			if ( rs.next() )
				count += rs.getInt(1);
			
			out.print(""+count);
			
		} catch (Exception e) {
			out.print("0");
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(conn);
		}
	}

	private void outputHTML(ResultSet rsPlan, ResultSet rsIndex, ResultSet rsCommon,
			IResponse out) throws Exception {

		int cols = colHeaders.length;
		StringBuffer sb = new StringBuffer(ExportUtils.STRINGBUFFER_ROWSIZE);

		sb.append("<HTML><HEAD><TITLE>Exported Data</TITLE></HEAD><BODY>\r\n");
		sb.append("<H2>Exported Data</H2>\r\n");
		sb.append("<TABLE BORDER=\"3\">\r\n");
		sb.append("<TR>");

		for (int i = 0; i < cols; i++) 
			sb.append("<TH>").append(colHeaders[i]).append("</TH>");
		
		sb.append("</TR>\r\n");
		println(out, sb.toString());

		int rowCount = 0;
		WIPRow wipRow = null;
		if ( rsPlan != null ) {
			while ( rsPlan.next() ) {
				rowCount++;
				wipRow = WIPRowFactory.createPlanRow(rsPlan);
				output1HTML(wipRow, out);			
				if ( (rowCount % 50000) == 0 )
					_log.info("Exported " + rowCount + " rows");
			}
		}
		
		WIPProperties wipProp = WIPProperties.getInstance();
		
		if ( rsIndex != null ) {
			while ( rsIndex.next() ) {
				rowCount++;
				wipRow = WIPRowFactory.createIndexRow(rsIndex, wipProp);
				output1HTML(wipRow, out);			
				if ( (rowCount % 50000) == 0 )
					_log.info("Exported " + rowCount + " rows");
			}
		}
		
		while ( rsCommon.next() ) {
			rowCount++;
			wipRow = WIPRowFactory.createCommonWIPRow(rsCommon, wipProp);
			output1HTML(wipRow, out);			
			if ( (rowCount % 50000) == 0 )
				_log.info("Exported " + rowCount + " rows");
		}
		_log.info("Exported " + rowCount + " rows");

		sb.setLength(0);
		sb.append("</TABLE>\r\n");
		sb.append("</BODY></HTML>\r\n");

		println(out, sb.toString());
	}
	
	private void output1HTML(WIPRow wipRow, IResponse out) {
		StringBuffer sb = new StringBuffer();
		sb.append("<TR>");
		sb.append("<TD>").append(wipRow.getPackageId());
		sb.append("<TD>").append(wipRow.getProjectName());
		sb.append("<TD>").append(wipRow.getEnvironment());
		sb.append("<TD>").append(wipRow.getCompanyCode());
		sb.append("<TD>").append(wipRow.getProductPrefix());
		sb.append("<TD>").append(wipRow.getChangeUserId());
		sb.append("<TD>").append(wipRow.getOperation());
		sb.append("<TD>").append(wipRow.getSubsetName());
		sb.append("<TD>").append(wipRow.getDdlName());
		sb.append("<TD>").append(wipRow.getKeyAndDataConcatenated(true));
		sb.append("<TD>").append(wipRow.getTimestamp());
		sb.append("</TR>\r\n");
		println(out, sb.toString());
	}
	
	private void outputSV(String delim, ResultSet rsPlan, ResultSet rsIndex,
			ResultSet rsCommon, IResponse out) throws Exception {

		StringBuffer sb = new StringBuffer(ExportUtils.STRINGBUFFER_ROWSIZE);
		int cols = colHeaders.length;

		for (int i = 0; i < cols; i++) {
			sb.append(colHeaders[i]);
			if (i < cols - 1) 
				sb.append(delim);
		}
		println(out, sb.toString());

		int rowCount = 0;
		WIPRow wipRow = null;
		
		if ( rsPlan != null ) {
			while ( rsPlan.next() ) {
				rowCount++;
				wipRow = WIPRowFactory.createPlanRow(rsPlan);
				output1sv(delim, wipRow, out);			
				if ( (rowCount % 50000) == 0 )
					_log.info("Exported " + rowCount + " rows");
			}
		}
		
		WIPProperties wipProp = WIPProperties.getInstance();
		
		if ( rsIndex != null ) {
			while ( rsIndex.next() ) {
				rowCount++;
				wipRow = WIPRowFactory.createIndexRow(rsIndex, wipProp);
				output1sv(delim, wipRow, out);			
				if ( (rowCount % 50000) == 0 )
					_log.info("Exported " + rowCount + " rows");
			}
		}
		
		while ( rsCommon.next() ) {
			rowCount++;
			wipRow = WIPRowFactory.createCommonWIPRow(rsCommon, wipProp);
			output1sv(delim, wipRow, out);			
			if ( (rowCount % 50000) == 0 )
				_log.info("Exported " + rowCount + " rows");
		}
		_log.info("Exported " + rowCount + " rows");
	}
	
	private void output1sv(String delim, WIPRow wipRow, IResponse out) {
		StringBuffer sb = new StringBuffer();
		sb.append(wipRow.getPackageId()).append(delim);
		sb.append(wipRow.getProjectName()).append(delim);
		sb.append(wipRow.getEnvironment()).append(delim);
		sb.append(wipRow.getCompanyCode()).append(delim);
		sb.append(wipRow.getProductPrefix()).append(delim);
		sb.append(wipRow.getChangeUserId()).append(delim);
		sb.append(wipRow.getOperation()).append(delim);
		sb.append(wipRow.getSubsetName()).append(delim);
		sb.append(wipRow.getDdlName()).append(delim);
		sb.append(wipRow.getKeyAndDataConcatenated(true)).append(delim);
		sb.append(wipRow.getTimestamp());
		println(out, sb.toString());
	}

	private void outputReport(ResultSet rsPlan, ResultSet rsIndex, ResultSet rsCommon,
			String envId, IResponse out) throws Exception
    {
		Environment env = EnvironmentManager.getInstance().getEnvironment(envId);
		StringBuffer sb = new StringBuffer();

		//out.setContentType("text/html");
		out.setContentType("text/plain");
		out.setHeaderInfo("Content-Disposition", "attachment; filename=\"WIPReport.htm\"");
		println(out, "<HTML><HEAD><TITLE>WIP Report</TITLE>\n");
		println(out, "<style type='text/css'>\n" 
				+ ".table  {color:#000000; background:#FFFFFF;font-family:arial;font-size:9pt;}\n"
				+ ".row       {color:#000000; background:#FFFFFF;font-family:arial;font-size:9pt;}\n"		
				+ ".rowInsert {color:#000000; background:#9BCD9B;font-family:arial;font-size:9pt;}\n"
				+ ".rowDelete {color:#000000; background:#FF6A6A;font-family:arial;font-size:9pt;}\n"
				+ ".cellMod   {color:#000000; background:#FFEC8B;font-family:arial;font-size:9pt;}\n"		
				+ "</style>\n"
				+"</HEAD><BODY>");
		
		println(out, "<H2><CENTER><U>WIP REPORT</U></CENTER></H2>");
		
		println(out, "<H4>");
		println(out, "Environment: " + env.getDescription());
		if ( projectList.length() > 0 )
			println(out, "<br>Project(s): " + projectList);
		if ( tableList.length() > 0 )
			println(out, "<br>Business Rule(s): " + tableList);
		if ( userList.length() > 0 )
			println(out, "<br>User ID(s): " + userList);
		println(out, "</H4>");
		
		String[] displayHeaders = {"Company", "Product Prefix", "Project", "User",
				"Operation", "Table", "Time Stamp"}; 
		
		StringBuffer reportTableStart = new StringBuffer();
		reportTableStart.append("<TABLE border='1' class='table'>\n");		
		reportTableStart.append("<TR>");		
		reportTableStart.append(hcell("Row #"));
		for (int i = 0; i < displayHeaders.length; i++) {
			reportTableStart.append(hcell(displayHeaders[i]));
		}		
		reportTableStart.append("</TR>\n");

		int rowCount = 0;
		WIPRow wipRow = null;
		
		if ( rsPlan != null ) {
			while ( rsPlan.next() ) {
				rowCount++;
				wipRow = WIPRowFactory.createPlanRow(rsPlan);
				output1Report(wipRow, rowCount, env, reportTableStart, out);			
				if ( (rowCount % 50000) == 0 )
					_log.info("Exported " + rowCount + " rows");
			}
		}
		
		WIPProperties wipProp = WIPProperties.getInstance();
		
		if ( rsIndex != null ) {
			while ( rsIndex.next() ) {
				rowCount++;
				wipRow = WIPRowFactory.createIndexRow(rsIndex, wipProp);
				output1Report(wipRow, rowCount, env, reportTableStart, out);			
				if ( (rowCount % 50000) == 0 )
					_log.info("Exported " + rowCount + " rows");
			}
		}
		
		while ( rsCommon.next() ) {
			rowCount++;
			wipRow = WIPRowFactory.createCommonWIPRow(rsCommon, wipProp);
			output1Report(wipRow, rowCount, env, reportTableStart, out);			
			if ( (rowCount % 50000) == 0 )
				_log.info("Exported " + rowCount + " rows");
		}
		
		_log.info("Exported " + rowCount + " rows");
 
		println(out, "</BODY></HTML>\n");		
	}

	private void output1Report(WIPRow wipRow, int rowCount, Environment env, StringBuffer reportTableStart, IResponse out) throws Exception
    {
		StringBuffer sb = new StringBuffer();
		RowManager rowManager = new RowManager(env.getId());

		println(out, "<br>\n");
		sb.setLength(0);
		sb.append(reportTableStart);
		sb.append("<TR>");	
		sb.append(cell(""+rowCount));
		sb.append(cell(wipRow.getCompanyCode()));
		sb.append(cell(wipRow.getProductPrefix()));
		sb.append(cell(wipRow.getProjectName()));
		sb.append(cell(wipRow.getChangeUserId()));
		sb.append(cell(wipRow.getOperation()));
		sb.append(cell(wipRow.getDdlName()));
		String timestamp = wipRow.getTimestamp();
		int index = timestamp.indexOf('.');
		if ( index > -1 )
			timestamp = timestamp.substring(0, index);
		sb.append(cell(timestamp));
		sb.append("</TR>\n");
		sb.append("</TABLE>\n");
		println(out, sb.toString());

		String oldConcatKey = wipRow.getOldConcatKey();
		String oldData = wipRow.getOldData();
		String newConcatKey = wipRow.getNewConcatKey();
		String newData = wipRow.getNewData();
		String tableId = wipRow.getTableId();
		String operation = wipRow.getOperation();
		
		boolean isInsert = operation.equals("INSERT");
		boolean isDelete = operation.equals("DELETE");
		boolean isUpdate = operation.equals("UPDATE");
		
		if ( isInsert || isDelete || isUpdate ) {
			sb.setLength(0);
			TableDescriptor td = env.getTableDescMgr().getTableDescriptor(tableId);
			Vector<ColumnDescriptor> colDescriptors = td.getColumnDescriptors();
			Row oldRow = null;
			Row newRow = null;
			boolean validData = false;
			try {
				oldRow = rowManager.getBlankRow(tableId);
				oldRow.setColumns(oldConcatKey+oldData, "");
				newRow = rowManager.getBlankRow(tableId);
				newRow.setColumns(newConcatKey+newData, "");
				validData = true;
			} catch (Exception e) {
				_log.error("WIP data error", e);
				sb.append("<br>WIP data does not match the table descriptor");
			}

			if ( validData ) {
				sb.append("<TABLE border='1' class='table'>\n");		
				sb.append("<TR>");
				sb.append(hcell("")); // blank header	
				for ( ColumnDescriptor cd : colDescriptors ) {
					String displayName = AVManager.getColumnName(env.getSchema(),
							td.getTableName(), cd.getDbColumnName().trim());
					if ( isUpdate && !cd.getValue(oldRow).toString().equals(cd.getValue(newRow).toString()) )
						displayName += " *";
					sb.append(hcell(displayName));
				}
				sb.append("</TR>\n");
	
				String displayValue;
				if ( isInsert ) {
					sb.append("<TR>");
					sb.append(cell("New Row"));
					for ( ColumnDescriptor cd : colDescriptors ) {
						displayValue = formatData(cd, newRow);
						sb.append(cellWithClass(displayValue, "rowInsert"));
					}
					sb.append("</TR>\n");
				} else if ( isDelete ) { 
					sb.append("<TR>");		
					sb.append(cell("Old Row"));
					for ( ColumnDescriptor cd : colDescriptors ) {
						displayValue = formatData(cd, oldRow);
						sb.append(cellWithClass(displayValue, "rowDelete"));
					}
					sb.append("</TR>\n");
				} else if ( isUpdate ) {
					sb.append("<TR>");		
					sb.append(cell("Old Row"));
					for ( ColumnDescriptor cd : colDescriptors ) {
						String cellClass = "row";
						if ( !cd.getValue(oldRow).toString().equals(cd.getValue(newRow).toString()) )
							cellClass = "cellMod";
						displayValue = formatData(cd, oldRow);
						sb.append(cellWithClass(displayValue, cellClass));
					}
					sb.append("</TR>\n");
					sb.append("<TR>");		
					sb.append(cell("New Row"));
					for ( ColumnDescriptor cd : colDescriptors ) {
						String cellClass = "row";
						if ( !cd.getValue(oldRow).toString().equals(cd.getValue(newRow).toString()) )
							cellClass = "cellMod";
						displayValue = formatData(cd, newRow);
						sb.append(cellWithClass(displayValue, cellClass));
					}
					sb.append("</TR>\n");
				}
				
				sb.append("</TABLE>\n");
			}	
			println(out, sb.toString());
		}			
	}
	
	private String formatData(ColumnDescriptor cd, Row row) {
		String value = cd.getValue(row).toString();
		if ( UtilMethods.isNumeric(cd.getDataType()) ) {
			if (value.startsWith("+")) {
				value = value.substring(1);
			}
			if (value.indexOf(".") == -1) {
				value = UtilMethods.placeDecimal(value, cd.getDecimalDigits());
			} else {
				value = new Integer(value).toString();
			}
		}
		return value;
	}
	
	private String cell(String s)
	{
		if ( s == null || s.trim().length() == 0 )
			s = "&nbsp";
		return "<td>" + s + "</td>";
	}

	private String cellWithClass(String s, String cellClass)
	{
		if ( s == null || s.trim().length() == 0 )
			s = "&nbsp";
		return "<td class='" + cellClass + "'>" + s + "</td>";
	}

	private String hcell(String s)
	{
		if ( s == null || s.trim().length() == 0 )
			s = "&nbsp";
		return "<th>" + s + "</th>";
	}
	
	private void println(IResponse out, String msg) {
		out.println(msg, true);
	}
}
