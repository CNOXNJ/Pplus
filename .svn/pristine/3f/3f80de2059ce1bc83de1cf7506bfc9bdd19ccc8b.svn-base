package com.csc.fsg.life.pw.web.avm;

import java.sql.*;
import java.util.*;

/* Modifications: T0091 */

public class FieldsAssociation {

	public static final String DRIVER = "COM.ibm.db2.jdbc.app.DB2Driver";
	public static final String AVM_URL = "jdbc:db2:AVM_WMA";
	public static final String AVM_UID = "db2admin";
	public static final String AVM_PWD = "DB2@min5";
	
	public static final String AVM_SCHEMA = "AVM";
	public static final String APPL_KEY = "AVAPPL1046667653";
	public static final String ENVRNMNT_KEY = "AVENVBASE";
	public static final String LST_CHANGED_BY = "PW_WMA";
	public static final String LST_CHANGE_DATE = "2006-12-29";
		
	public static final String PW_URL = "jdbc:db2:PW_WMA";
	public static final String PW_UID = "db2admin";
	public static final String PW_PWD = "DB2@min5";
	public static final String DN_SCHEMA = "APPL";
	public static final String DN_ENVRNMNT = "BASE";

	public static final String PRODUCT_SYSTEM = "WMA";
		
	public static void associateSQL() throws Exception {

		Connection avmConn = null;
		PreparedStatement ps = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {
			
			avmConn = DriverManager.getConnection(AVM_URL,AVM_UID,AVM_PWD);
			
			System.out.println("AVM Connection opened.");
			
			stmt = avmConn.createStatement();
			rs = stmt.executeQuery("Select PAGE_ID,PAGE_KEY from "+AVM_SCHEMA+".AVPAGE WHERE APPL_KEY = '"	+ APPL_KEY + "'");
			HashMap<String, String> map = new HashMap<String, String>();
			while (rs.next()) {
				String pageId = rs.getString(1);
				String pageKey = rs.getString(2);
				map.put(pageId.trim(), pageKey.trim());
			}
			
			System.out.println("page Id and page keys retreived.");
		
			avmConn.setAutoCommit(false);
			ps = avmConn.prepareStatement("Insert into "+AVM_SCHEMA+".AVPFLD (PAGE_KEY, FIELD_NAME, ENVRNMNT_KEY, LST_CHANGED_BY, LST_CHANGE_DATE, TIME_STAMP) " +
							" VALUES(?, ?, ? , ?, ? , ?)");

			TreeMap<String, List<String>> pageNFields = getPagesNFields();
			
			System.out.println("table and columnNames retreived.");
			
			Iterator<String> iter = pageNFields.keySet().iterator();
			while (iter.hasNext()) {
			
				String tableName = iter.next();
				//System.out.println("\n-----------------------");
				//System.out.println(tableName);
				Iterator cds = pageNFields.get(tableName).iterator();
				String pageKey = map.get(tableName);
				//System.out.println(pageKey);
				while (cds.hasNext()) {
					String fieldName = ((String)cds.next()).trim();
					//System.out.print(fieldName+"\t");
					ps.setString(1, pageKey.trim());
					ps.setString(2, fieldName.trim());
					ps.setString(3,ENVRNMNT_KEY);
					ps.setString(4,LST_CHANGED_BY);
					ps.setString(5,LST_CHANGE_DATE);
					ps.setTimestamp(6,new Timestamp(System.currentTimeMillis()));
					ps.addBatch();
//					System.out
//							.println("Insert into"
//									+ AVM_SCHEMA
//									+ ".AVPFLD (PAGE_KEY, FIELD_NAME, ENVRNMNT_KEY, LST_CHANGED_BY, LST_CHANGE_DATE, TIME_STAMP) "
//									+ "VALUES( '" + pageKey.trim() + "', '"
//									+ fieldName.trim()+ "', '" 
//									+ ENVRNMNT_KEY+ "', '" 
//									+ LST_CHANGED_BY+ "', '"
//									+ LST_CHANGE_DATE+ "', '"
//									+ new Timestamp(System.currentTimeMillis())+"' );");
				}
			}

			try {
				System.out.println("executing batch.");
				executeBatch(ps);
				avmConn.commit();
				System.out.println("Success Committed Changes.");
			} catch (Exception e) {
				e.printStackTrace();
				avmConn.rollback();
				System.out.println("Failed rolling back the changes.");
			}

		} finally {
			if (rs != null)
				rs.close();
			if (stmt != null)
				stmt.close();
			if (ps != null)
				ps.close();
			if (avmConn != null)
				avmConn.close();
			System.out.println("AVM Connection closed.");
		}
	}

	private static void executeBatch(PreparedStatement ps)
			throws BatchUpdateException, SQLException {

		try {
			ps.executeBatch();
		} catch (BatchUpdateException bex) {

			int[] updateCounts = bex.getUpdateCounts();
			
			 for (int i = 0; i < updateCounts.length; i++) {
			      System.err.println("  Statement " + i + ":" + updateCounts[i]);
			  }
			
			System.err.println(" Message: " + bex.getMessage());      
		    System.err.println(" SQLSTATE: " + bex.getSQLState());
		    System.err.println(" Error code: " + bex.getErrorCode());
		    SQLException nextException = bex.getNextException();

			for (int updateCount : updateCounts) {
			
				if (updateCount >= 0) {
					// Successfully executed; the number represents number of affected rows
				} else if (updateCount == Statement.SUCCESS_NO_INFO	|| updateCount == Statement.EXECUTE_FAILED) 
				{
					if (nextException!=null){
					  System.err.println("SQL exception:");
				      System.err.println(" Message: " + nextException.getMessage());
				      System.err.println(" SQLSTATE: " + nextException.getSQLState());
				      System.err.println(" Error code: " + nextException.getErrorCode());
				      nextException = nextException.getNextException();
					}else{
						throw new SQLException("Batch Exception-Check logs");
					}

				}
			}
		} catch (SQLException exception) {
			throw exception;
		}
	}
	
	
	public static TreeMap<String, List<String>> getPagesNFields() throws Exception{
	
		TreeMap<String, List<String>> map = new TreeMap<String, List<String>>();
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		try {

			conn = DriverManager.getConnection(PW_URL,PW_UID,PW_PWD);
			
			System.out.println("PW local connection opened");
			stmt = conn.createStatement();

			rs = stmt.executeQuery("SELECT STPTABLE , DDLNAME FROM "+DN_SCHEMA+".DATANAME WHERE SYSTEM = '"+PRODUCT_SYSTEM+"' AND ENVIRONMENT = '" 
					+ DN_ENVRNMNT+ "'  ORDER BY STPTABLE ");

			while (rs.next()) {
				String tableName = rs.getString("STPTABLE");
				String ddlName = rs.getString("DDLNAME");
				
				List<String> list = map.get(tableName.trim());
				if (list==null)
					list = new ArrayList<String>();
				if (!list.contains(ddlName.trim()))
					list.add(ddlName.trim());
				map.put(tableName.trim(),list);
			}

			System.out.println("Results Processed");
		} catch (Exception e) {
			throw e;
		} finally {
			if (rs!=null)
				rs.close();
			if (stmt!=null)
				stmt.close();
			if (conn!=null)
				conn.close();
			System.out.println("PW local connection closed");
		}
		return map;
	}

	public static void main(String[] args) {
		try {
			Class.forName(DRIVER);
			associateSQL();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}