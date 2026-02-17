package com.csc.fsg.life.pw.web.actions.rcm;

import java.io.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.*;

import org.apache.commons.logging.Log;


import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.importexport.*;
import com.csc.fsg.life.pw.web.actions.rcm.beans.AuditInfoBean;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;


/** Modification , V-E190, V-E105, T0091, T0094, ENH960, ENH961, WMABASEIXI-2722 */
// ENH960 - handle "report" format
// ENH961 make HTML report formats consistent
// WMABASEIXI-2722 - use UtilMethods.getSqlDate

public final class AuditErrorExportAction extends BaseAction {

	private static Log _log = PWServerLogManager.getLog(AuditErrorExportAction.class
	        .getPackage().getName());
	
	
	private String environment;
	private String packages;
	private String projects;
	private String users;
	private String tables;
	private String stDate;
	private String endDate;

	public void process(IRequest reqObj, IResponse res) throws Exception {
		
		HashMap req = reqObj.getRequest();

		try {

			String format = getRequestParam(req, "format");
			String source = getRequestParam(req, "Source");
			String sortBy = getRequestParam(req, "SortBy");

			environment = getRequestParam(req, "Environment");
			packages = getRequestParam(req, "Packages");
			projects = getRequestParam(req, "Projects");
			tables = getRequestParam(req, "Tables");
			users = getRequestParam(req, "Users");
			stDate = getRequestParam(req, "StDate");
			endDate = getRequestParam(req, "EndDate");

			
			Object whereClause = null;

			if (source.equals(Constants.AUDIT)) {
				whereClause = getWhereClauseFromFilter(environment,
				        getSqlStringFromTSV(packages, "Package_ID"),
				        getSqlStringFromTSV(projects, "Project_Name"),
				        getSqlStringFromTSV(users, "Change_User_Id"),
				        getSqlStringFromTSV(tables, "DDLName"), stDate,
				        endDate, sortBy);
			} else{
				whereClause = getWIPFilter(packages, projects, users, tables, stDate, endDate);
			}

			_log.info("User " + reqObj.getUser().getUserId() + " starting audit/error export: format=" + format
					+ " env=" + environment);
			export(source, environment, whereClause, format, req, res);

		} catch (Exception e) {
			StringWriter sw = new StringWriter();
			e.printStackTrace(new PrintWriter(sw));
			ExportAction.printHTMLMessage("Export Error",sw.toString(),res);
			sw.close();
		}

	}
	

	private void export(String src, String env, Object whereClause, String format,
	         HashMap req, IResponse out) throws Exception    {

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs1 = null;
		ResultSetMetaData rsmd1 = null;
		
		
		Environment environment = EnvironmentManager.getInstance().getEnvironment(env);
		Vector<Vector<String>> rsmd = null;
		Vector<Vector<String>> rs = null;
		try {
			
			conn =  DBConnMgr.getInstance().getConnection(env,DBConnMgr.APPL);
			
			if (src.equals(Constants.AUDIT)) {
				String s = "SELECT ENVIRONMENT,COMPANY_CODE,PRODUCT_PREFIX,DDLNAME,TABLE_ID,SUBSET_NAME," +
						"PROJECT_NAME,CHANGE_USER_ID,PROMOTE_USER_ID,PACKAGE_ID,OPERATION,OLD_CONCAT_KEY,OLD_DATA," +
						"NEW_CONCAT_KEY,NEW_DATA,TIME_STAMP FROM "
				        +environment.getApplSchema() + ".AUDIT " + whereClause;
				
				_log.info("Export Audit Sql :  " + s);
				
				stmt = conn.createStatement();
				rs1 = stmt.executeQuery(s);
				rsmd1 = rs1.getMetaData();

				String filename = "AuditDataExport";		
				ExportAction.setResponseAttributes(out, format, filename);

				if (format.equalsIgnoreCase("report")){
					outputReport(rs1, rsmd1, env, out);
				}else if (format.equalsIgnoreCase("html")){
					outputHTML(rs1, rsmd1, out);
				}else if (format.equalsIgnoreCase("tsv")){
					outputSV("\t", rs1, rsmd1, out);
				}else if (format.equalsIgnoreCase("csv")){
					outputSV(",", rs1, rsmd1, out);
				}else if (format.equalsIgnoreCase("excel")){
					ExportToExcel.outputExcel(rs1, rsmd1, out, filename, env);
					//outputSV("\t", rs,rsmd, out);
				}

			} else {
				WIPTableFilter filter = (WIPTableFilter) whereClause;
				filter.setEnvironment(env);
				WIPRows errorRows = new WIPRows(filter, null, false);
				rs = getVectorFromWIPRowsForError(errorRows, env);

				String s = "SELECT ENVIRONMENT,COMPANY_CODE,PRODUCT_PREFIX,DDLNAME,SUBSET_NAME,PROJECT_NAME," +
						"CHANGE_USER_ID,PACKAGE_ID,OPERATION,NEW_DATA,TIME_STAMP FROM "
				        + environment.getApplSchema()
				        + ".COMMONWIP WHERE ENVIRONMENT='" + env + "' ";

				stmt = conn.createStatement();
				rs1 = stmt.executeQuery(s);
				rsmd1 = rs1.getMetaData();
				rsmd = getVectorFromRSMetaDataForError(rsmd1);
				
				String filename = "ErrorDataExport";
		
				ExportAction.setResponseAttributes(out, format, filename);

				if (format.equalsIgnoreCase("html")){
					outputHTML(rs,rsmd, out);
				}else if (format.equalsIgnoreCase("tsv")){
					outputSV("\t", rs,rsmd, out);
				}else if (format.equalsIgnoreCase("csv")){
					outputSV(",", rs,rsmd, out);
				}else if (format.equalsIgnoreCase("excel")){
					ExportToExcel.outputExcel(rs, rsmd, out, filename, env);
					//outputSV("\t", rs,rsmd, out);
				}

			}
		} finally {
			Utils.closeResultSet(rs1);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(conn);
		}
	}
	

	private void outputHTML(Vector<Vector<String>> rs, Vector<Vector<String>> rsmd, IResponse out)
	         {

		int cols = rsmd.size();
		StringBuffer sb = new StringBuffer(ExportUtils.STRINGBUFFER_ROWSIZE);

		sb.append("<HTML><HEAD><TITLE>Exported Data</TITLE></HEAD><BODY>\r\n");
		sb.append("<H2>Exported Data</H2>\r\n");
		sb.append("<TABLE BORDER=\"3\">\r\n");
		sb.append("<TR>");

		for (int i = 0; i < cols; i++) {
			sb.append("<TH>");
			sb.append(rsmd.elementAt(i).elementAt(0));
			sb.append("</TH>");
		}

		sb.append("</TR>\r\n");
		out.println(sb.toString());

		for (int loop = 0; loop < rs.size(); loop++) {
			sb.setLength(0);
			sb.append("<TR>");

			for (int i = 0; i < cols; i++) {
				sb.append("<TD>");
				sb.append(rs.elementAt(loop).elementAt(i));
				sb.append("</TD>");
			}

			sb.append("</TR>\r\n");
			out.println(sb.toString());
		}

		sb.setLength(0);
		sb.append("</TABLE>\r\n");
		sb.append("</BODY></HTML>\r\n");

		out.println(sb.toString());
	}

	private void outputHTML(ResultSet rs, ResultSetMetaData rsmd, IResponse out) throws Exception
    {

		int cols = rsmd.getColumnCount();
		StringBuffer sb = new StringBuffer(ExportUtils.STRINGBUFFER_ROWSIZE);

		sb.append("<HTML><HEAD><TITLE>Exported Data</TITLE></HEAD><BODY>\r\n");
		sb.append("<H2>Exported Data</H2>\r\n");
		sb.append("<TABLE BORDER=\"3\">\r\n");
		sb.append("<TR>");
		
		for (int i = 1; i <= cols; i++) {
			sb.append("<TH>");
			sb.append(rsmd.getColumnName(i));
			sb.append("</TH>");
		}
		
		sb.append("</TR>\r\n");
		out.println(sb.toString());		
		
		int rowCount = 0;
		while ( rs.next() ) {
			sb.setLength(0);
			sb.append("<TR>");	
			for (int i = 1; i <= cols; i++) {
				sb.append("<TD>");
				String data = rs.getString(i);
				if ((i == 9) || (i == 10))
					data = data.replace('\t', '-');
				sb.append(data);
				sb.append("</TD>");
			}	
			sb.append("</TR>\r\n");
			out.println(sb.toString());

			rowCount++;
			if ( rowCount%1000 == 0 ) {
				sb.setLength(0);
				sb.append("</TABLE>\r\n");
				sb.append("<TABLE BORDER=\"3\">\r\n");
				for (int i = 1; i < cols; i++) {
					sb.append("<TH>");
					sb.append(rsmd.getColumnName(i));
					sb.append("</TH>");
				}
				out.println(sb.toString(), true);
			}
			
			if ( (rowCount % 50000) == 0 )
				_log.info("Exported " + rowCount + " rows");
		}
		
		_log.info("Exported " + rowCount + " rows");
 
		sb.setLength(0);
		sb.append("</TABLE>\r\n");
		sb.append("</BODY></HTML>\r\n");		
		out.println(sb.toString());
	}

	private void outputReport(ResultSet rs, ResultSetMetaData rsmd, String envId, IResponse out) throws Exception
    {
		int cols = rsmd.getColumnCount();
		Environment env = EnvironmentManager.getInstance().getEnvironment(envId);
		StringBuffer sb = new StringBuffer(ExportUtils.STRINGBUFFER_ROWSIZE);

		out.setContentType("text/plain");
		out.setHeaderInfo("Content-Disposition", "attachment; filename=\"AuditReport.htm\"");
		out.println("<HTML><HEAD><TITLE>Audit Report</TITLE>\n");
		out.println("<style type='text/css'>\n" 
				+ ".table  {color:#000000; background:#FFFFFF;font-family:arial;font-size:9pt;}\n"
				+ ".row       {color:#000000; background:#FFFFFF;font-family:arial;font-size:9pt;}\n"		
				+ ".rowInsert {color:#000000; background:#9BCD9B;font-family:arial;font-size:9pt;}\n"
				+ ".rowDelete {color:#000000; background:#FF6A6A;font-family:arial;font-size:9pt;}\n"
				+ ".cellMod   {color:#000000; background:#FFEC8B;font-family:arial;font-size:9pt;}\n"		
				+ "</style>\n"
				+"</HEAD><BODY>");
		
		out.println("<H2><CENTER><U>AUDIT REPORT</U></CENTER></H2>");
		
		out.println("<H4>");
		out.println("Environment: " + env.getDescription());
		if ( packages != null && packages.trim().length() > 0 )
			out.println("<br>Package(s): " + packages.replaceAll("\t", ", "));
		if ( projects != null && projects.trim().length() > 0 )
			out.println("<br>Project(s): " + projects.replaceAll("\t", ", "));
		if ( tables != null && tables.trim().length() > 0 )
			out.println("<br>Business Rule(s): " + tables.replaceAll("\t", ", "));
		if ( users != null && users.trim().length() > 0 )
			out.println("<br>User ID(s): " + users.replaceAll("\t", ", "));
		if ( stDate != null && stDate.trim().length() > 0 )
			out.println("<br>Start Date: " + stDate);
		if ( endDate != null && endDate.trim().length() > 0 )
			out.println("<br>End Date: " + endDate);
		out.println("</H4>");

		String[] displayColumns = { "PROJECT_NAME", "DDLNAME", 
				"OPERATION", "CHANGE_USER_ID", "PROMOTE_USER_ID", "TIME_STAMP"
		};
		String[] translatedColumns = { "Project Name", "Table Name", 
				"Action", "Change User", "Promote User", "Time Stamp"
		};
		
		StringBuffer auditTableStart = new StringBuffer();
		auditTableStart.append("<TABLE border='1' class='table'>\n");		
		auditTableStart.append("<TR>");		
		auditTableStart.append(hcell("Row #"));
		for (int i = 0; i < translatedColumns.length; i++) {
			auditTableStart.append(hcell(translatedColumns[i]));
		}		
		auditTableStart.append("</TR>\n");
		
		RowManager rowManager = new RowManager(envId);

		int rowCount = 0;
		while ( rs.next() ) {
			rowCount++;
			out.println("<br>\n");
			sb.setLength(0);
			sb.append(auditTableStart);
			sb.append("<TR>");	
			sb.append(cell(""+rowCount));
			for (int i = 0; i < displayColumns.length; i++) {
				String data = rs.getString(displayColumns[i]);
				if ( displayColumns[i].equals("TIME_STAMP") ) {
					int index = data.indexOf('.');
					if ( index > -1 )
						data = data.substring(0, index);
				}
				sb.append(cell(data));
			}	
			sb.append("</TR>\n");
			sb.append("</TABLE>\n");
			out.println(sb.toString());

			String oldConcatKey = rs.getString("OLD_CONCAT_KEY");
			String oldData = rs.getString("OLD_DATA");
			String newConcatKey = rs.getString("NEW_CONCAT_KEY");
			String newData = rs.getString("NEW_DATA");
			String tableId = rs.getString("TABLE_ID");
			String operation = rs.getString("OPERATION");
			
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
					_log.error("Audit report data error: table " + tableId);
					sb.append("<br>Audit data does not match the table descriptor");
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
				out.println(sb.toString());
			}
			
			if ( (rowCount % 50000) == 0 )
				_log.info("Exported " + rowCount + " rows");
		}
		
		_log.info("Exported " + rowCount + " rows");
 
		out.println("</BODY></HTML>\n");		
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

	private void outputSV(String delim, Vector<Vector<String>> rs, Vector<Vector<String>> rsmd, IResponse out)
	         {

		StringBuffer sb = new StringBuffer(ExportUtils.STRINGBUFFER_ROWSIZE);
		int cols = rsmd.size();

		for (int i = 0; i < cols; i++) {
			sb.append(rsmd.elementAt(i).elementAt(0));

			if (i < cols - 1) {
				sb.append(delim);
			}
		}

		out.println(sb.toString());

		for (int loop = 0; loop < rs.size(); loop++) {
			sb.setLength(0);

			for (int i = 0; i < cols; i++) {
				sb.append(rs.elementAt(loop).elementAt(i));

				if (i < cols - 1) {
					sb.append(delim);
				}
			}

			out.println(sb.toString());
		}
	}

	private void outputSV(String delim, ResultSet rs, ResultSetMetaData rsmd, IResponse out) throws Exception
	{
		int cols = rsmd.getColumnCount();
		StringBuffer sb = new StringBuffer(ExportUtils.STRINGBUFFER_ROWSIZE);
		
		for (int i = 1; i <= cols; i++) {
			sb.append(rsmd.getColumnName(i));
			
			if (i < cols)
				sb.append(delim);
		}
		out.println(sb.toString());
		
		int rowCount = 0;
		while ( rs.next() ) {
			sb.setLength(0);
			for (int i = 1; i <= cols; i++) {
				String data = rs.getString(i);
				if ((i == 9) || (i == 10))
					data = data.replace('\t', '-');
				sb.append(data);
	
				if (i < cols - 1) {
					sb.append(delim);
				}
			}
			out.println(sb.toString());
			
			rowCount++;
			if ( (rowCount % 50000) == 0 )
				_log.info("Exported " + rowCount + " rows");
		}
	
		_log.info("Exported " + rowCount + " rows");
	}


	private String sqlTypeAsString(int type) {

		String s = null;

		switch (type) {

			case java.sql.Types.ARRAY:
				s = "ARRAY";
				break;
			case java.sql.Types.BIGINT:
				s = "BIGINT";
				break;
			case java.sql.Types.BINARY:
				s = "BINARY";
				break;
			case java.sql.Types.BIT:
				s = "BIT";
				break;
			case java.sql.Types.BLOB:
				s = "BLOB";
				break;
			case java.sql.Types.CHAR:
				s = "CHAR";
				break;
			case java.sql.Types.CLOB:
				s = "CLOB";
				break;
			case java.sql.Types.DATE:
				s = "DATE";
				break;
			case java.sql.Types.DECIMAL:
				s = "DECIMAL";
				break;
			case java.sql.Types.DISTINCT:
				s = "DISTINCT";
				break;
			case java.sql.Types.DOUBLE:
				s = "DOUBLE";
				break;
			case java.sql.Types.FLOAT:
				s = "FLOAT";
				break;
			case java.sql.Types.INTEGER:
				s = "INTEGER";
				break;
			case java.sql.Types.JAVA_OBJECT:
				s = "JAVA_OBJECT";
				break;
			case java.sql.Types.LONGVARBINARY:
				s = "LONGVARBINARY";
				break;
			case java.sql.Types.LONGVARCHAR:
				s = "LONGVARCHAR";
				break;
			case java.sql.Types.NULL:
				s = "NULL";
				break;
			case java.sql.Types.NUMERIC:
				s = "NUMERIC";
				break;
			case java.sql.Types.OTHER:
				s = "OTHER";
				break;
			case java.sql.Types.REAL:
				s = "REAL";
				break;
			case java.sql.Types.REF:
				s = "REF";
				break;
			case java.sql.Types.SMALLINT:
				s = "SMALLINT";
				break;
			case java.sql.Types.STRUCT:
				s = "STRUCT";
				break;
			case java.sql.Types.TIME:
				s = "TIME";
				break;
			case java.sql.Types.TIMESTAMP:
				s = "TIMESTAMP";
				break;
			case java.sql.Types.TINYINT:
				s = "TINYINT";
				break;
			case java.sql.Types.VARBINARY:
				s = "VARBINARY";
				break;
			case java.sql.Types.VARCHAR:
				s = "VARCHAR";
				break;
		}

		return s;
	}

	private String getSqlStringFromTSV(String anyTSV, String column) {

		int start = 0;
		int end;
		String s = "";

		if (anyTSV != null && anyTSV.trim().length() > 0) {
			while (true) {
				end = anyTSV.indexOf("\t", start);
				if (end != -1) {
					s = s + "'" + anyTSV.substring(start, end) + "' OR "
					        + column + "=";
					start = ++end;
				} else {
					s = s + "'" + anyTSV.substring(start) + "'";
					break;
				}
			}
		}
		return s;
	}

	private WIPTableFilter getWIPFilter(String packages, String projects,
	        String users, String tables, String stDate, String endDate) {

		WIPTableFilter filter = new WIPTableFilter();

		filter.setPackageIds(getVectorFromTabDelimtedString(packages));
		filter.setProjectNames(getVectorFromTabDelimtedString(projects));
		filter.setChangeUserIds(getVectorFromTabDelimtedString(users));
		filter.setDdlNames(getVectorFromTabDelimtedString(tables));
		filter.setWithErrors(true);
		return filter;
	}

	private Vector<String> getVectorFromTabDelimtedString(String delimtedString) {

		int start = 0;
		int end;
		Vector<String> retValue = null;

		if ((delimtedString != null) && (delimtedString.trim()).length() != 0) {
			retValue = new Vector<String>();
			while (true) {
				end = delimtedString.indexOf("\t", start);
				if (end != -1) {
					retValue.addElement(delimtedString.substring(start, end));
					start = ++end;
				} else {
					retValue.addElement(delimtedString.substring(start));
					break;
				}
			}
		}
		return retValue;
	}

	private String getWhereClauseFromFilter(String env, String packages,
	        String projects, String users, String tables, String stDate,
	        String endDate, String sortBy) {

		Environment environment = EnvironmentManager.getInstance().getEnvironment(env);
		if (environment.isExtAuditEnv())
			env = environment.getId().substring(Constants.EXT_AUDIT_PREFIX.length());
		
		String whereClause = "WHERE ENVIRONMENT = '" + env + "'  ";

		if (packages != null && (packages.trim()).length() > 0)
			whereClause += "AND ( Package_ID = " + packages + " )";

		if (projects != null && (projects.trim()).length() > 0)
			whereClause += " AND ( Project_Name = " + projects + " )";

		if (users != null && (users.trim()).length() > 0)
			whereClause += " AND ( Change_User_ID = " + users + " )";

		if (tables != null && (tables.trim()).length() > 0)
			whereClause += " AND ( DDLName = " + tables + " )";

		if (stDate != null && (stDate.trim()).length() != 0)
			whereClause += " AND TIME_STAMP >= '" + UtilMethods.getSqlDate(stDate)
			        + " 00:00:00.00'";

		if ((endDate != null) && (endDate.trim()).length() != 0)
			whereClause += " AND TIME_STAMP <= '" + UtilMethods.getSqlDate(endDate)
			        + " 23:59:59.00'";

		if ( sortBy != null && sortBy.length() > 0 )
			whereClause += " ORDER BY " + sortBy;
		else
			whereClause += " ORDER BY TIME_STAMP";
		
		return whereClause;
	}

	private Vector<Vector<String>> getVectorFromWIPRowsForError(WIPRows errorRows, String env)
	        throws Exception {

		Vector<Vector<String>> rsVector = new Vector<Vector<String>>();
		Vector<String> rs = null;

		ArrayList<String> errorMessages = AuditInfoBean
		        .getErrorMessages(errorRows, env);

		CommonWIPRow tempWIPRow = null;
		for (int i = 0; i < errorRows.size(); i++) {
			rs = new Vector<String>();
			tempWIPRow = (errorRows.get(i)).transformToCommon();
			rs.addElement(tempWIPRow.getEnvironment());
			rs.addElement(tempWIPRow.getCompanyCode());
			rs.addElement(tempWIPRow.getProductPrefix());
			rs.addElement(tempWIPRow.getDdlName());
			rs.addElement(tempWIPRow.getSubsetName());
			rs.addElement(tempWIPRow.getProjectName());
			rs.addElement(tempWIPRow.getChangeUserId());
			rs.addElement(tempWIPRow.getPackageId());
			rs.addElement(tempWIPRow.getOperation());
			rs.addElement((tempWIPRow.getKeyAndDataConcatenated(true)).replace('\t', '-'));
			rs.addElement(tempWIPRow.getTimestamp());
			rs.addElement(errorMessages.get(i));
			rsVector.add(rs);
		}
		return rsVector;
	}

	private Vector<Vector<String>> getVectorFromRSMetaDataForError(ResultSetMetaData mdata)
	        throws Exception {

		Vector<Vector<String>> rsmdVector = new Vector<Vector<String>>();
		int cols = mdata.getColumnCount() + 1;

		Vector<String> rsmd = null;

		for (int i = 1; i < cols; i++) {
			rsmd = new Vector<String>();
			rsmd.addElement(mdata.getColumnName(i));
			rsmd.addElement(sqlTypeAsString(mdata.getColumnType(i)));
			rsmd.addElement(mdata.getColumnTypeName(i));
			rsmdVector.addElement(rsmd);
		}

		Vector<String> errorColumn = new Vector<String>();
		errorColumn.addElement("ERROR_NUMBER_TEXT");
		errorColumn.addElement("CHAR");
		errorColumn.addElement("CHARACTER");
		rsmdVector.addElement(errorColumn);

		return rsmdVector;
	}

}
