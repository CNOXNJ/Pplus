package com.csc.fsg.life.pw.web.avm.avverify;

import java.sql.*;
import java.util.*;

import com.csc.fsg.life.pw.web.utils.RowDescUtils;

public class DataNameVerify {
     
	public final String db_schema = "VCSTST93";

	public HashMap<String, ArrayList<String>> getBusinessRuleInfo() throws Exception {
		
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		ResultSetMetaData rsmd = null;
		
		HashMap<String, ArrayList<String>> busRuleInfo = new HashMap<String, ArrayList<String>>();

		try 
		{
			Class.forName("mf.jdbc.DFDriver").newInstance();
			conn = DriverManager.getConnection("jdbc:mf://20.17.52.138:8851@XDB0810?timeout=-1","vcstst93", "vcstst93");
			
			stmt = conn.createStatement();
			ArrayList<String> tableNames = RowDescUtils.getTableList();
			for (String element : tableNames) {

				rs = stmt.executeQuery("SELECT * FROM "+ db_schema + "." + element.trim()+" FETCH FIRST ROW ONLY ");
				
				rsmd = rs.getMetaData();
				
				int colCount = rsmd.getColumnCount();

				ArrayList<String> colNames = new ArrayList<String>();
				for (int cc = 1; cc <= colCount; cc++)
					colNames.add(rsmd.getColumnName(cc));

				busRuleInfo.put(element.trim(), colNames);
				
				rs.close();
			}
		} catch (Exception e) {
			throw e;
		} finally {
			if (rs!=null)
				rs.close();
			if (stmt!=null)
				stmt.close();
			if (conn!=null)
				conn.close();
		}
		return busRuleInfo;
	}

	public HashMap<String, ArrayList<String>> getDataNameInfo() throws Exception {

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;

		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
	
		try {

			Class.forName("com.ibm.db2.jcc.DB2Driver").newInstance();
			conn = DriverManager.getConnection("jdbc:db2://cscdbbehc004:50020/PWPRDA","db2admin", "DB2@min5");
			
			stmt = conn.createStatement();
		
			rs = stmt.executeQuery("SELECT STPTABLE,DDLNAME FROM APPL.DATANAME WHERE SYSTEM = 'WMA' AND ENVIRONMENT = 'BASE' ORDER BY STPTABLE");
			
			ArrayList<String> colList = null;
			String tableName = null;
			String prevTableName = null;

			while (rs.next()) {
				tableName = rs.getString("STPTABLE");
				String columnName = rs.getString("DDLNAME");

				if (prevTableName == null) {
					prevTableName = tableName;
					colList = new ArrayList<String>();
				}

				if (!prevTableName.equals(tableName)) {
					map.put(prevTableName.trim(), colList);
					colList = new ArrayList<String>();
					prevTableName = tableName;
				}
				colList.add(columnName.trim());
			}

			map.put(tableName.trim(), colList);

		} catch (Exception e) {
			throw e;
		} finally {
			if (rs!=null)
				rs.close();
			if (stmt!=null)
				stmt.close();
			if (conn!=null)
				conn.close();
		}
		return map;
	}

	public StringBuffer verifyDataName(HashMap dataName, HashMap tableInfo) {
		Iterator it = tableInfo.keySet().iterator();
		Set dataNameSet = dataName.keySet();

		StringBuffer msg = new StringBuffer();

		while (it.hasNext()) {
			String tableName = (String) it.next();
			ArrayList colList = (ArrayList) tableInfo.get(tableName);

			if (!dataNameSet.contains(tableName)) {
				msg.append(" Table '" + tableName + "' not found in DATANAME\n");
			} else {
				ArrayList dataNameColList = (ArrayList) dataName.get(tableName);
				for (int i = 0; i < colList.size(); i++) {
					String colName = (String) colList.get(i);
					if (!dataNameColList.contains(colName))
						msg.append("Column '" + colName + "' not found in DATANAME for table  '"+ tableName + "'\n");
				}
			}
		}

		return msg;
	}

	 public static void main(String[] args) {
		 try {
				 DataNameVerify avv = new DataNameVerify();
				 HashMap tablesInfo = avv.getBusinessRuleInfo();
				 HashMap dataNameInfo = avv.getDataNameInfo();
				
				 StringBuffer sb = avv.verifyDataName(dataNameInfo, tablesInfo);
				
				 if (sb.toString().trim().length() == 0)
				 System.out.println("Data Name search is successful");
				 else
				 System.out.println(sb.toString());
		
		 } catch (Exception e) {
			 e.printStackTrace();
		 }
	 }

}
