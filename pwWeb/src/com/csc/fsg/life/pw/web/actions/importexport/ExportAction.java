package com.csc.fsg.life.pw.web.actions.importexport;


import java.io.*;
import java.sql.*;
import java.util.*;

import org.apache.commons.logging.Log;


import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.*;

/* Modifications  V-E190, V-E105, T0091, CCCV-E768 */
public final class ExportAction extends BaseAction {

	private static Log _log = PWServerLogManager.getLog(ExportAction.class
			.getPackage().getName());
	
	
	
	public void process(IRequest reqObj, IResponse res) throws Exception {
		
			HashMap req = reqObj.getRequest();
			

			try {

				String sql = getRequestParam(req, "sql").trim();
				String format = getRequestParam(req, "format");
				String envId = getRequestParam(req, "environment");

				Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
				sql = sql.replaceAll(envId,environment.getSchema());
				_log.info("User " + reqObj.getUser().getUserId() + " starting export: format=" + format
						+ " env=" + envId + " sql=<" + sql + ">");
				export(envId, sql, format, req, res);

				
			} catch (NoRecordsException e) {
				// TT wmA SPR 6291
				printHTMLMessage("Export Error",e.getMessage(),res);
			} catch (Exception e) {
				StringWriter sw = new StringWriter();
				e.printStackTrace(new PrintWriter(sw));
				printHTMLMessage("Export Error",sw.toString(),res);
				sw.close();
			}
		}
	
	private void export(String envId, String sql, String format,HashMap req, IResponse res) throws Exception{
	    Connection conn = null;
		Statement stmt = null;
		ResultSet isEmptyRs = null;
		ResultSet rs = null;
		ResultSetMetaData rsmd = null;

		try {
			StringBuffer sqlStr = new StringBuffer(sql);
			
			if (!sqlStr.toString().toLowerCase().startsWith("select")) 
				throw new IllegalArgumentException("only select statements are supported");
								
			conn = DBConnMgr.getInstance().getConnection(envId,DBConnMgr.BUSINESS_RULES);
			stmt = conn.createStatement();
			
			StringBuffer emptyTableCheckQuery = new StringBuffer(" Select COMPANY_CODE " );
			emptyTableCheckQuery.append(sqlStr.toString().substring(sqlStr.toString().indexOf("from")-1));
			emptyTableCheckQuery.append("FETCH FIRST ROW ONLY ");
		
			_log.debug("Export Count SQL "+emptyTableCheckQuery);
// SHK
//			isEmptyRs = stmt.executeQuery(emptyTableCheckQuery.toString());
			
//			if (isEmptyRs.next()) {
//				Utils.closeResultSet(isEmptyRs);
// SHK
				if (sqlStr.toString().indexOf("order by") == -1) 
					appendOrderBy(envId,sqlStr, req);
				
				_log.debug("Export SQL "+sqlStr.toString());
				
				rs = stmt.executeQuery(sqlStr.toString());
// SHK
/*
			} else {
				// TT wmA SPR 6291
				throw new NoRecordsException("No records found.");
			}
*/
// SHK
			if (rs != null) 
			{
				rsmd = rs.getMetaData();
				String tablename = getRequestParam(req, "ddlname");
				setResponseAttributes(res, format, tablename);

				if (format.equalsIgnoreCase("html")){
					outputHTML(rs, rsmd, res, tablename, envId);
				}else if (format.equalsIgnoreCase("tsv")){
					outputSV("\t", rs, rsmd, res, tablename, envId);
				}else if (format.equalsIgnoreCase("csv")){
					outputSV(",", rs, rsmd, res, tablename, envId);
				}else if (format.equalsIgnoreCase("excel")){
					//outputSV(",", rs, rsmd, res, tablename, envId);
					ExportToExcel.outputExcel(rs, rsmd, res, tablename, envId);
				}
			}
		
	
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeResultSet(isEmptyRs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(conn);

		}
	}

	private void appendOrderBy(String envId, StringBuffer sqlStr, HashMap req) {
		String tablename = getRequestParam(req, "ddlname");
		String id = TableDescriptorManager.getTableId(tablename);
		TableDescriptor td = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr()
		        .getTableDescriptor(id);
				
		sqlStr.append(" order by ");
		Vector<ColumnDescriptor> columns = td.getKeyColumnDescriptors();
		int colsize = columns.size();
		int last = colsize - 1;
		for (int i = 0; i < colsize; i++) {
			ColumnDescriptor cd = columns.get(i);
			sqlStr.append(cd.getDbColumnName());
			if (cd.getDataType() == 91)
				sqlStr.append(" DESC ");

			if (i < last) {
				sqlStr.append(",");
			}
		}

	}

	

	private void outputHTML(ResultSet rs, ResultSetMetaData rsmd,
	        IResponse out, String tableName, String schema) throws SQLException {

		int cols = rsmd.getColumnCount() + 1;
		StringBuffer sb = new StringBuffer(ExportUtils.STRINGBUFFER_ROWSIZE);

		sb.append("<HTML><HEAD><TITLE>"+tableName.toUpperCase()+" Export</TITLE></HEAD><BODY>\r\n");
		sb.append("<H2><CENTER>"+tableName.toUpperCase()+" Export </CENTER></H2>\r\n");
		sb.append("<TABLE BORDER=\"1\">\r\n");
		sb.append("<TR>");

		sb.append("<TH>S.No</TH>");
		for (int i = 1; i < cols; i++) {
			sb.append("<TH>");
			sb.append(rsmd.getColumnName(i));
			sb.append("</TH>");
		}

		sb.append("</TR>\r\n");
		out.println(sb.toString(),true);

		int rowCount = 0;
		while (rs.next()) {
			sb.setLength(0);
			sb.append("<TR>");
			sb.append("<TD>"+(++rowCount)+"</TD>");
			for (int i = 1; i < cols; i++) {
				sb.append("<TD>");
				sb.append(translatedString(rs.getString(i), schema));
				sb.append("</TD>");
			}

			sb.append("</TR>\r\n");
			
			boolean flush = (rowCount % 1000) == 0;			
			out.println(sb.toString(), flush);
			
			if (rowCount%1000==0){
				sb.setLength(0);
				sb.append("</TABLE>\r\n");
				sb.append("<TABLE BORDER=\"1\">\r\n");
				sb.append("<TH>S.No</TH>");
				for (int i = 1; i < cols; i++) {
					sb.append("<TH>");
					sb.append(rsmd.getColumnName(i));
					sb.append("</TH>");
				}
				out.println(sb.toString(), flush);
			}
			
			if ( (rowCount%50000) == 0 )
				_log.info("Exported " + rowCount + " rows...");
		}

		sb.setLength(0);
		sb.append("</TABLE>\r\n");
		sb.append("</BODY></HTML>\r\n");

		out.println(sb.toString(),true);
		_log.info("Export finished.  Total rows = " + rowCount);
	}

	private void outputSV(String delim, ResultSet rs, ResultSetMetaData rsmd,
	        IResponse out, String tableName, String schema) throws SQLException {

		StringBuffer sb = new StringBuffer(ExportUtils.STRINGBUFFER_ROWSIZE);
		int cols = rsmd.getColumnCount() + 1;

		for (int i = 1; i < cols; i++) {
			sb.append(rsmd.getColumnName(i));

			if (i < cols - 1) {
				sb.append(delim);
			}
		}

		out.println(sb.toString(),true);

		int rowCount = 0;
		while (rs.next()) {
			sb.setLength(0);

			for (int i = 1; i < cols; i++) {
				// sb.append( rs.getString( i ) );
				sb.append(translatedString(rs.getString(i), schema));
				if (i < cols - 1) {
					sb.append(delim);
				}
			}

			rowCount++;
			boolean flush = (rowCount % 50000) == 0;
			out.println(sb.toString(), flush);
			
			if ( (rowCount%50000) == 0 )
				_log.info("Exported " + rowCount + " rows...");
		}
		_log.info("Export finished.  Total rows = " + rowCount);
	}
	
	private String translatedString(String value, String schema) {
		value = HighValueHandler.convertHVToAsterisk(value, schema);
		return Utils.safeTrim(value);
	}

	public static void setResponseAttributes(IResponse res, String format, String tablename) {
	
		String filename = null;
		String contentType = "text/html";
		
		if (format.equalsIgnoreCase("html")){
			contentType = "text/html";
		}else if (format.equalsIgnoreCase("tsv")){
			filename = tablename + ".txt";
			contentType = "text/tab-separated-values";
		}else if (format.equalsIgnoreCase("csv")){
			filename = tablename + ".txt";
			contentType = "text/x-comma-separated-values";
		}else if (format.equalsIgnoreCase("excel")){
			filename = tablename+".xls"; 
			contentType = "application/vnd.ms-excel";
		}
		
		res.setContentType(contentType);
	
		if (filename != null) 
			res.setHeaderInfo("Content-Disposition", "attachment; filename=\""+ filename + "\"");
	}

	public static void printHTMLMessage(String header,String msg, IResponse res){
		res.setContentType("text/html");
		res.println("<html>");
		res.println("<head>");
		res.println("</head>");
		res.println("<body>");
		res.println("<H1> "+header+"</H1>");
		res.println(msg);
		res.println("</pre>");
		res.println("</body>"); 
		res.println("</html>");
	}
}
