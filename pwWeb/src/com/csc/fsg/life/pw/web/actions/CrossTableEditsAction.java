package com.csc.fsg.life.pw.web.actions;

import java.io.BufferedReader;
import java.sql.*;
import java.util.*;

import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderT000X;

/* Modifications: T0103, T0091,CCCV-E768 */

public class CrossTableEditsAction extends BaseAction {

	private static final String ERR_GPO_TABLE = "Cannot find GPO Processing Table Pointer ID 021 for this Plan";

//	V-D491	private static final String ERR_DEATH_TABLE = "Cannot find Death Benefit Table Pointer ID 085 for this Plan";

	private static final String ERR_COI_TABLE = "Cannot find Percent of Guaranteed Cost of Insurance Table Pointer ID 031 for this Plan";

	private static final String ERR_BRP_TABLE = "Cannot find Accelerated Benefit Rider Processing Table Pointer ID 035 for this Plan";

	private void processT006E(String tableSchema, PlanCriteriaTO planCriteria, HashMap<Integer, String[]> dataRows, String[] columnNames, StringBuffer sb) throws Exception {
		DBConnMgr dbConnMgr = null;
		Connection con = null;
		String sql, benefitType, coiMethod;

		try 
		{
			dbConnMgr = DBConnMgr.getInstance();
			con = dbConnMgr.getConnection(tableSchema,DBConnMgr.APPL);
			
			if (con == null) {
				throw new SQLException("FATAL ERROR!!!...Could not get connection");
			}
			
			int count = 0, errorCount = 0;
			Integer rowIndex = null;
			String[] dataRow = null;
			String errMsg = null;
			Iterator<Integer> iterator = dataRows.keySet().iterator();

			while (iterator.hasNext()) {
				rowIndex = iterator.next();
				dataRow = dataRows.get(rowIndex);

				benefitType = dataRow[0].trim();
				coiMethod = dataRow[1].trim();

				errMsg = null;
				if (benefitType.equals("GP")) {
					planCriteria.setTablePtrId("021");
					errMsg = ERR_GPO_TABLE;
				} else if (benefitType.equals("AC")) {
					planCriteria.setTablePtrId("035");
					errMsg = ERR_BRP_TABLE;
//					remove the FA edit altogether per Chris D, V-D491
//				} else if (benefitType.equals("FA")) {
//					planCriteria.setTablePtrId("085");
//					errMsg = ERR_DEATH_TABLE;
				}
				sql = new SQLBuilderT000X(planCriteria).buildCountAllStatement();
				count = getCount(con, sql);
				if (count == 0) {
					errorCount++;
					sb.append(rowIndex).append(Constants.HTAB);
					sb.append(columnNames[0]).append(Constants.HTAB);
					sb.append(errMsg).append("\n");
				}
				if (coiMethod.equals("P")) {
					planCriteria.setTablePtrId("031");
					sql = new SQLBuilderT000X(planCriteria).buildCountAllStatement();
					count = getCount(con, sql);
					if (count == 0) {
						errorCount++;
						sb.append(rowIndex).append(Constants.HTAB);
						sb.append(columnNames[1]).append(Constants.HTAB);
						sb.append(ERR_COI_TABLE).append("\n");
					}
				}
			}
			sb.insert(0, "" + errorCount + "\n");
		}catch (Exception e) {
			throw e;
		}
		 finally {
		   dbConnMgr.releaseConnection(con);
		}
		
	}
	/*
	private void processT006E(String tableSchema, String companyCode,
	        String productPrefix, String planCode, HashMap dataRows,
	        String[] columnNames, StringBuffer sb) throws Exception {

		DBConnMgr dbConnMgr = null;
		Connection con = null;
		String sql, benifitType, coiMethod;
		PlanMergeAssistent planMergeAssistent = null;
		try {
			dbConnMgr = DBConnMgr.getInstance();
			con = dbConnMgr.getConnection(tableSchema,DBConnMgr.APPL);

			if (con == null) {
				throw new SQLException(
				        "FATAL ERROR!!!...Could not get connection");
			}

			HashMap treeKey = new HashMap();
			treeKey.put("schema", tableSchema);
			treeKey.put("company_code", companyCode);
			treeKey.put("product_prefix", productPrefix);
			treeKey.put("plan_code", planCode);
			treeKey.put("plan_type", "R");

			StringBuffer sb1 = new StringBuffer();

			sb1.append("SELECT COUNT(*) FROM ").append("SESSION.MERGEDX ");
			sb1.append("WHERE COMPANY_CODE = '").append(companyCode).append(
			        "' ");
			sb1.append("AND PRODUCT_PREFIX = '").append(productPrefix).append(
			        "' ");
			sb1.append("AND PLAN_CODE = '").append(planCode).append("' ");
			sb1.append("AND PLAN_TYPE = 'R' AND TABLE_PTR_ID = ");
			sql = sb1.toString();

			int count = 0, errorCount = 0;
			Integer rowIndex = null;
			String[] dataRow = null;
			String errMsg = null;
			Iterator iterator = dataRows.keySet().iterator();

			while (iterator.hasNext()) {
				rowIndex = (Integer) iterator.next();
				dataRow = (String[]) dataRows.get(rowIndex);

				benifitType = dataRow[0].trim();
				coiMethod = dataRow[1].trim();

				errMsg = null;
				if (benifitType.equals("GP")) {
					treeKey.put("table_ptr_id", "021");
					planMergeAssistent = new PlanMergeAssistent(con,treeKey,false,"with");	//V-D491
					count = getCount(con, sql + " '021' ");
					if (count == 0) {
						errMsg = ERR_GPO_TABLE;
					}
				} else if (benifitType.equals("AC")) {
					treeKey.put("table_ptr_id", "035");
					planMergeAssistent = new PlanMergeAssistent(con,treeKey,false,"with");	//V-D491
					count = getCount(con, sql + " '035' ");
					if (count == 0) {
						errMsg = ERR_BRP_TABLE;
					}
//					remove the FA edit altogether per Chris D, V-D491
//				} else if (benifitType.equals("FA")) {
//					treeKey.put("table_ptr_id", "085");
//					PlanMergeAssistent planMergeAssistent = new PlanMergeAssistent(con,treeKey,false,"with");
//					count = getCount(con, sql + " '085' ");
//					if (count == 0) {
//						errMsg = ERR_DEATH_TABLE;
//					}
				}

				if (errMsg != null) {
					errorCount++;
					sb.append(rowIndex).append(Constants.HTAB);
					sb.append(columnNames[0]).append(Constants.HTAB);
					sb.append(errMsg).append("\n");
				}

				if (coiMethod.equals("P")) {
					treeKey.put("table_ptr_id", "031");
					planMergeAssistent = new PlanMergeAssistent(con,treeKey,false,"with");	//V-D491
					count = getCount(con, sql + " '031' ");
					if (count == 0) {
						errorCount++;
						sb.append(rowIndex).append(Constants.HTAB);
						sb.append(columnNames[1]).append(Constants.HTAB);
						sb.append(ERR_COI_TABLE).append("\n");
					}
				}

			}
			sb.insert(0, "" + errorCount + "\n");
		} catch (Exception e) {
			throw e;
		} finally {
		    if (planMergeAssistent!=null)
		        planMergeAssistent.clean(con);
			dbConnMgr.releaseConnection(con);
		}
	}
	*/

	private int getCount(Connection con, String sqlString) throws SQLException {
		int count = 0;
		Statement stmt = null;
		ResultSet rs = null;
		try {
			stmt = con.createStatement();
			rs = stmt.executeQuery(sqlString);

			if (rs.next()) {
				count = rs.getInt(1);
			}
		} catch (SQLException e) {
			throw e;
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		
		}

		return count;
	}

	public void process(IRequest reqObj, IResponse out) throws Exception {

		BufferedReader br = reqObj.getReader();

		String line = null;
		IOTokenizer tokens = null;
		String tableName, tableSchema;
		int numberOfColumns = 0;
		String[] columnNames = null;
		String[] dataRow = null;
		Integer rowIndex = null;
		HashMap<Integer, String[]> dataRows = new HashMap<Integer, String[]>();
		StringBuffer sb = new StringBuffer();

		line = br.readLine();

		tokens = new IOTokenizer(line, Constants.STAB);
		tableName = Utils.safeTrim(tokens.nextToken());
		tableSchema = Utils.safeTrim(tokens.nextToken());

		String planKey = Utils.safeTrim(tokens.nextToken());
		numberOfColumns = Integer.parseInt(Utils.safeTrim(tokens.nextToken()));

		columnNames = new String[numberOfColumns];
		for (int i = 0; i < numberOfColumns; i++)
			columnNames[i] = Utils.safeTrim(tokens.nextToken());

		// refactor plan key.
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(new PlanTO(planKey, Constants.SPIPE));
		planCriteria.setEnvironment(tableSchema);
		/*
		tokens = new CscTokenizer(planKey, Constants.SPIPE);
		companyCode = Utils.safeTrim(tokens.nextToken());
		productPrefix = Utils.safeTrim(tokens.nextToken());
		tokens.nextToken(); // productSuffix
		planCode = Utils.safeTrim(tokens.nextToken());
		*/
		while ((line = br.readLine()) != null) 
		{
			tokens = new IOTokenizer(line, Constants.STAB);
			rowIndex = new Integer(Utils.safeTrim(tokens.nextToken()));
			dataRow = new String[numberOfColumns];

			for (int i = 0; i < numberOfColumns; i++) {
				dataRow[i] = Utils.safeTrim(tokens.nextToken());
			}

			dataRows.put(rowIndex, dataRow);
		}

		if (tableName.equals("T006E")) {
			processT006E(tableSchema, planCriteria, dataRows, columnNames, sb);
			//processT006E(tableSchema, companyCode, productPrefix, planCode, dataRows, columnNames, sb);
		}
		if (sb.length() == 0)
			sb.append("0");
		br.close();
		out.println(sb.toString());

	}

}
