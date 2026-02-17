/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.util.*;
import java.sql.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.*;
import com.csc.fsg.life.pw.web.actions.brcc.*;

import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.plansummary.*;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.avm.DataNameData;
import com.csc.fsg.life.pw.web.environment.Environment;

/* Modifications: T0091,CCCV-E768 */

/**
 * Class MidLevelNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class MidLevelNode implements IBrccNode {

	protected ArrayList linkValues = null;

	protected IBrccUnit iBrccUnit = null;

	protected String currTblID = null;

	protected String nextTblID = null;

	protected TableDescriptor td1 = null;

	protected TableDescriptor td2 = null;

	protected CSCRtfTable table = null;

	protected boolean successFlag = true;

	protected ArrayList<String> filterNames = null;

	protected ArrayList<String> DDLNames = null;

	protected ArrayList ptrValues = null;

	protected boolean specialHandling = false;

	protected boolean splTblPtrs = false;

	protected String face_amt_hv = "999999.99999";

	protected int age_hv = 999;

	protected int dur_hv = 999;

	protected String tableDDL = null;

	protected String tableName = null;

	protected String durCol = null;

	protected ArrayList reportAl = null;

	protected String rateCol = null;

	protected String faceAmtDDL = null;

	protected boolean durInMonths = false;

	protected boolean noPointers;

	/**
	 * Constructor MidLevelNode
	 */

	public MidLevelNode() {
	}

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		Environment environment= iBrccUnit.getEnvironment();
		
		
		td1 = environment.getTableDescMgr().getTableDescriptor(this.currTblID);
		tableDDL = td1.getDDLName();
		tableName = AVManager.getTableName(environment.getId(),
		        td1.getTableName()).trim();

		String className = this.nextTblID;

		int pos = className.indexOf("/");

		if (pos != -1) {
			String splClass = className.substring(0, pos);
			String stdClass = className.substring(pos + 1);

			String[] splClassValues = iBrccUnit
			        .getFilterParameter(BrccConstants.SPL_CLASS);

			if (splClassValues.length > 0) {
				this.nextTblID = splClass;
			} else {
				this.nextTblID = stdClass;
			}

		}

		linkValues = iBrccUnit.getLinkValues();

	
		String selQuery = "SELECT * FROM "+environment.getSchema()+"."+td1.getTableName();
		String cond = buildWhereClause(linkValues);

		PreparedStatement ps = null;
		Connection conn = null;
		ResultSet rs = null;

		try {
			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
			ps = conn.prepareStatement(selQuery + cond);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, selQuery + cond);
			rs = ps.executeQuery();

			Vector<Row> rowVect = td1.hydrateFrom(rs, environment.getId(),false,false);

			if (rowVect.size() == 0) {
				successFlag = false;
			}

			ArrayList<String> tblPtrs = null;

			if (specialHandling) {
				tblPtrs = getTblPtrsSplHandling(td1);
			} else {
				tblPtrs = getTblPtrs(td1);
			}

			if (tblPtrs != null) {
				ptrValues = getTblPtrValues(rowVect, tblPtrs, td1);
			}

			if (!successFlag || ptrValues.isEmpty()) {
				successFlag = false;

				iBrccUnit.setSuccessFlag(false);
				getReport();
			}

			if (successFlag) {
				iBrccUnit.pushLinkValuesToNext(ptrValues);
			}
		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			DBConnMgr.getInstance().releaseConnection(conn);
		}
	}

	/**
	 * Method buildWhereClause
	 * 
	 * @param al
	 * @return
	 * @throws Exception
	 */

	public String buildWhereClause(ArrayList al) throws Exception {

		StringBuffer whereClause = new StringBuffer();
		String[] str;

		String subsets = "";
		String temp = "";

		for (int i = 0; i < al.size(); i++) {
			subsets += "'" + al.get(i) + "',";
		}

		subsets = subsets.substring(0, (subsets.length() - 1));
		whereClause.append(" where TABLE_SUBSET in (" + subsets + ")"
		        + " and COMPANY_CODE='" + iBrccUnit.getCompanyCode() + "'");

		ArrayList<BrccFilterObject> brccObjs = BrccHelper.getFilterNDDLName(iBrccUnit.getEnvironment().getId(), this.currTblID, "H");

		filterNames = new ArrayList<String>();
		DDLNames = new ArrayList<String>();

		for (int j = 0; j < brccObjs.size(); j++) {
			BrccFilterObject obj = brccObjs.get(j);
			String filterName = obj.getFilter_name().trim();
			String ddlName = obj.getDdlName().trim();

			temp = "";

			if (filterName != null) {
				filterNames.add(filterName);
			}
			if (ddlName != null) {
				DDLNames.add(ddlName);
			}

			str = iBrccUnit.getFilterParameter(filterName);

			if (str != null) {

				if (filterName.equalsIgnoreCase(BrccConstants.FACE_AMOUNT)
				        && !str[0].trim().equals("")) {

					if (iBrccUnit.getFaceAmtHVCheck()) {

						whereClause.append(" and " + ddlName + "="
						        + face_amt_hv);
					} else {
						whereClause.append(" and (" + ddlName
						        + "=(select MIN (" + ddlName + ") from "
						        + iBrccUnit.getEnvironment().getSchema() + "."
						        + td1.getDDLName() + " where " + ddlName
						        + " >= " + str[0] + " and COMPANY_CODE='"
						        + iBrccUnit.getCompanyCode()
						        + "' and TABLE_SUBSET in(" + subsets + "))"
						        + ")");
						// faceAmtDDL = ddlName;
					}

				} else if (filterName
				        .equalsIgnoreCase(BrccConstants.POL_EFFECTIVE_DATE)) {
					whereClause.append(" and " + ddlName + " =(select MAX ("
					        + ddlName + ") from " + iBrccUnit.getEnvironment().getSchema()
					        + "." + td1.getDDLName() + " where " + ddlName
					        + " <= '" + str[0] + "' and COMPANY_CODE='"
					        + iBrccUnit.getCompanyCode()
					        + "' and TABLE_SUBSET in(" + subsets + "))");
				} else if (!(filterName.equalsIgnoreCase(BrccConstants.AGE)
				        || filterName.equalsIgnoreCase(BrccConstants.DURATION) || filterName
				        .equalsIgnoreCase(BrccConstants.FACE_AMOUNT))) {

					for (String element : str) {
						temp += "'" + element + "',";
					}

					if (temp.length() > 0) {
						temp = temp.substring(0, (temp.length() - 1));

						whereClause.append(" and (" + ddlName + " in (" + temp
						        + ") " + " OR " + ddlName + " LIKE ? " + ")");
					}

				}
			}

		}

		return whereClause.toString();

	}

	/**
	 * Method buildFaceAmtWhereClause
	 * 
	 * @param subset
	 * @return
	 * @throws Exception
	 */

	public String buildFaceAmtWhereClause(String subset) throws Exception {

		String subsets = "";
		String whereClause = "";

		String faceAmt = iBrccUnit
		        .getFilterParameter(BrccConstants.FACE_AMOUNT)[0];

		if ((faceAmtDDL == null) || faceAmt.equals("")) {
			return whereClause;
		}
		for (int i = 0; i < linkValues.size(); i++) {
			subsets += "'" + linkValues.get(i) + "',";
		}
		if (subsets.length() > 0) {
			subsets = subsets.substring(0, (subsets.length() - 1));
		}

		if (iBrccUnit.getFaceAmtHVCheck()) {

			whereClause += " and " + faceAmtDDL + "=" + face_amt_hv;
		} else {
			whereClause += " and ("
			        + faceAmtDDL
			        + "=(select MIN ("
			        + faceAmtDDL
			        + ") from "
			        + iBrccUnit.getEnvironment().getSchema()
			        + "."
			        + td1.getDDLName()
			        + " "
			        + buildWhereClause(linkValues)
			        + " AND "
			        + faceAmtDDL
			        + " >= "
			        + iBrccUnit.getFilterParameter(BrccConstants.FACE_AMOUNT)[0]
			        + "))";
		}

		return whereClause;

	}

	/**
	 * Method getTblPtrValues
	 * 
	 * @param rowVect
	 * @param tblPtrs
	 * @param td
	 * @return
	 * @throws Exception
	 */

	public ArrayList<String> getTblPtrValues(Vector<Row> rowVect, ArrayList<String> tblPtrs,
	        TableDescriptor td) throws Exception {

		ArrayList<String> tblPtrValues = new ArrayList<String>();
		boolean naFlag = false;

		
			for (int i = 0; i < rowVect.size(); i++) {

				for (int j = 0; j < tblPtrs.size(); j++) {
					Hashtable<String, ColumnDescriptor> ht = td.getColumnDescriptorsTable();
					ColumnDescriptor scDesc = ht.get(tblPtrs
					        .get(j));
					Object[] args = new Object[0];
					java.lang.reflect.Method getMethod = scDesc
					        .getGetterMethod();
					Object returnedValue = getMethod.invoke(rowVect
					        .elementAt(i), args);

					if ((returnedValue != null)
					        && !tblPtrValues.contains(returnedValue)
					        && !returnedValue.equals(Constants.NA)) {

						tblPtrValues.add((String) returnedValue);
					}
					if (returnedValue.equals(Constants.NA)) {
						naFlag = true;
					}

				}
			}
			if (tblPtrValues.isEmpty() && naFlag) {
				noPointers = true;
			}
	
		return tblPtrValues;
	}

	/**
	 * Method getTblPtrs
	 * 
	 * @param td
	 * @return
	 * @throws Exception
	 */

	public ArrayList<String> getTblPtrs(TableDescriptor td) throws Exception {

		ArrayList<String> allowDataName = new ArrayList<String>();
		Vector<ColumnDescriptor> cds = td.getColumnDescriptors();
	
		for (ColumnDescriptor cd : cds) {

			HashMap<String, DataNameData> datanameRecords = cd.getMetaData().getDataNameNProdPrefix();

			for (Map.Entry<String, DataNameData> entry : datanameRecords.entrySet()) {
				
				String pp = entry.getKey();
				if (pp.equals(iBrccUnit.getProductPrefix()) || pp.equals("")) {
					
					String tableId = entry.getValue().getTableId();
					String tableVar = entry.getValue().getTableZeroVariation();

					if (tableId != null && tableId.equals(this.nextTblID)) {
		
						boolean varMatch = false;
						if (iBrccUnit.getVariance().trim().equals(""))
							varMatch = true;
						else if (tableVar != null && tableVar.equals(iBrccUnit.getVariance().trim()))
							varMatch = true;
										
						if (varMatch )
							allowDataName.add(cd.getDbColumnName());
					}

				}
			}
		}
		
		
		
		
		
//		Connection conn = null;
//		ResultSet rs = null;
//		PreparedStatement stmt = null;
//		Environment environment = iBrccUnit.getEnvironment();
//		try {
//
//			
//			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
//			String envId = environment.getId();
//			// CHECK IF THE ENVIRONMENT EXISTS ..ELSE TAKE BASE AS ENVIRONMENT
//			
//			String query = "SELECT ENVIRONMENT FROM " + environment.getApplSchema()
//			        + ".DATANAME WHERE SYSTEM = '"+environment.getProductSystem()+"' AND ENVIRONMENT = '" + envId
//			        + "' fetch first row only";
//			stmt = conn.prepareStatement(query);
//			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query);
//			rs = stmt.executeQuery();
//			if (!rs.next())
//				envId = "BASE";
//			Utils.closeResultSet(rs);
//			Utils.closePreparedStatement(stmt);
//		
//			String query1 = " Select PRODUCT_PREFIX,DDLNAME from "
//			        + environment.getApplSchema() + ".DATANAME "
//			        + " Where SYSTEM = '"+environment.getProductSystem()+"' AND ENVIRONMENT = '" + envId
//			        + "' AND  STPTABLE= '" + td.getDDLName() + "' "
//			        + " and TABLEID = '" + this.nextTblID + "'";
//
//			if (!varexists) {
//				query1 += " and TABLE_ZERO_VARIATION = '"
//				        + iBrccUnit.getVariance() + "'";
//			}
//
//			stmt = conn.prepareStatement(query1);
//			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query1);
//			rs = stmt.executeQuery();
//
//			String prodPrefix = null;
//			String ddlName = null;
//
//			while (rs.next()) {
//
//				if (rs.getString("PRODUCT_PREFIX") != null) {
//					prodPrefix = rs.getString("PRODUCT_PREFIX").trim();
//				} else {
//					prodPrefix = "";
//				}
//				if (rs.getString("DDLNAME") != null) {
//					ddlName = rs.getString("DDLNAME").trim();
//				}
//				if (prodPrefix.equals("")
//				        || prodPrefix.equals(iBrccUnit.getProductPrefix())) {
//					allowDataName.add(ddlName);
//				}
//			}
//		
//		} finally {
//			Utils.closeResultSet(rs);
//			Utils.closePreparedStatement(stmt);
//			DBConnMgr.getInstance().releaseConnection(conn);
//		}

		return allowDataName;

	}

	/**
	 * Method setUnitHandle
	 * 
	 * @param iBrccUnit
	 */

	public void setUnitHandle(IBrccUnit iBrccUnit) {

		this.iBrccUnit = iBrccUnit;

	}

	/**
	 * Method setCurrentNodeTblID
	 * 
	 * @param tblID
	 */

	public void setCurrentNodeTblID(String tblID) {
		this.currTblID = tblID;
	}

	/**
	 * Method setNextNodeTblID
	 * 
	 * @param tblID
	 */

	public void setNextNodeTblID(String tblID) {
		this.nextTblID = tblID;
	}

	/**
	 * Method setSplTblPtrsFlag
	 * 
	 * @param flag
	 */

	public void setSplTblPtrsFlag(boolean flag) {
		this.splTblPtrs = flag;
	}

	/**
	 * Method getReport
	 * 
	 * @throws Exception
	 */

	public void getReport() throws Exception {

		

			td2 = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(this.nextTblID);

			table = new CSCRtfTable(4);

			BrccRtf brccRtf = iBrccUnit.getBrccRtf();
			HashMap<String, ArrayList<String>> reportNode = brccRtf.getReportNodes();
			String cbName = iBrccUnit.getCheckboxName().toUpperCase();

			if (!reportNode.containsKey(cbName)) {
				table.addCSCHeaderCell(cbName, table.subHeading, 1, 4);
				table
				        .addCSCHeaderCell(
				                "Continuity Check Complete. Missing Information Noted.",
				                table.subHeading, 1, 4);

			}
			// SPR 2405
			// table.addCSCHeaderCell("Continuity Check Complete. Missing
			// Information Noted.",table.subHeading,1,4);
			if (noPointers) {
				table.addCSCCell("Pointer from "
				        + tableDDL
				        + "("
				        + tableName
				        + ") to"
				        + td2.getDDLName()
				        + "("
				        + (AVManager.getTableName(iBrccUnit.getEnvironment().getId(),
				                td2.getTableName())).trim() + ") is N/A", 1, 4);
				table.addCSCCell("", 1, 4);

			} else {
				table.addCSCCell("", 1, 4);
				table.addCSCHeaderCell(tableDDL
				        + "("
				        + tableName
				        + ") not finding a match to "
				        + td2.getDDLName()
				        + "("
				        + AVManager.getTableName(iBrccUnit.getEnvironment().getId(),
				                td2.getTableName()).trim()
				        + ") for the following subsets and filters",
				        table.subHeading1, 1, 4);

				String temp = "";

				for (int i = 0; i < linkValues.size(); i++) {
					temp += linkValues.get(i) + ",";
				}
				temp = temp.substring(0, (temp.length() - 1));

				table.addCSCCell(tableDDL + "(" + tableName + ") Subsets :"
				        + temp, 1, 4);

				table.addCSCCell("", 1, 4);

				table.addCSCCell("");
				table.addCSCHeaderCell("Filter Name", table.subHeading1, 1, 1);
				table.addCSCHeaderCell("DDL Name", table.subHeading1, 1, 1);
				table.addCSCCell("");

				for (int j = 0; j < filterNames.size(); j++) {
					String filterName = filterNames.get(j);

					if (filterName.equalsIgnoreCase(BrccConstants.AGE)) {
						filterName = BrccConstants.AGE_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.CALC_TYPE)) {
						filterName = BrccConstants.CALC_TYPE_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.DURATION)) {
						filterName = BrccConstants.DURATION_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.POL_EFFECTIVE_DATE)) {
						filterName = BrccConstants.POL_EFFECTIVE_DATE_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.FACE_AMOUNT)) {
						filterName = BrccConstants.FACE_AMOUNT_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.POL_TYPE)) {
						filterName = BrccConstants.POL_TYPE_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.PRM_CLASS)) {
						filterName = BrccConstants.PRM_CLASS_FILTERNAME;
					} else if (filterName.equalsIgnoreCase(BrccConstants.SEX)) {
						filterName = BrccConstants.SEX_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.SPL_CLASS)) {
						filterName = BrccConstants.SPL_CLASS_FILTERNAME;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.TRX_CODE)) {
						filterName = BrccConstants.TRX_CODE_FILTERNAME;
					}

					table.addCSCCell("");
					table.addCSCCell(filterName);
					table.addCSCCell(DDLNames.get(j));
					table.addCSCCell("");
				}

				table.addCSCCell("", 1, 4);
			}

			String nodeStr = currTblID + "-" + nextTblID;

			/*
			 * if(!reportNodeAl.contains(nodeStr) ||
			 * !reportNodeAl.contains(iBrccUnit.getCheckboxName().toUpperCase())) {
			 * brccRtf.addReportNodeID(iBrccUnit.getCheckboxName().toUpperCase());
			 * brccRtf.addReportNodeID(nodeStr); brccRtf.addReportTable(table); }
			 */

			ArrayList<String> paths = null;

			if (!reportNode.containsKey(cbName)) {
				paths = new ArrayList<String>();
				paths.add(nodeStr);
				brccRtf.addReportNodeID(cbName, paths);
				brccRtf.addReportTable(table);
			} else {
				paths = reportNode.get(cbName);
				if (!paths.contains(nodeStr)) {
					paths.add(nodeStr);
					brccRtf.addReportNodeID(cbName, paths);
					brccRtf.addReportTable(table);

				}
			}

		

	}

	/**
	 * Method getTblPtrsSplHandling
	 * 
	 * @param td
	 * @return
	 * @throws Exception
	 */

	public ArrayList<String> getTblPtrsSplHandling(TableDescriptor td) throws Exception {

		ArrayList<String> allowDataName = new ArrayList<String>();
//		Connection conn = null;
//		ResultSet rs = null;
//		PreparedStatement stmt = null;
//		Environment environment = iBrccUnit.getEnvironment();
//		try {

			ArrayList<BrccFilterObject> brccObjs = BrccHelper.getFilterNDDLName(iBrccUnit
			        .getEnvironment().getId(), this.currTblID, "V");

			Hashtable<String, String> ddlNamesHash = new Hashtable<String, String>();

			String filterName = null;

			for (int j = 0; j < brccObjs.size(); j++) {
				BrccFilterObject obj = brccObjs.get(j);
				filterName = obj.getFilter_name().trim();
				String ddlName = obj.getDdlName().trim();

				StringTokenizer tokenizer = new StringTokenizer(ddlName,
				        Constants.SPIPE);

				while (tokenizer.hasMoreElements()) {
					String token = tokenizer.nextElement().toString();
					int pos = token.indexOf("-");

					ddlNamesHash.put(token.substring(0, pos), token
					        .substring(pos + 1));
				}
			}

			String[] filterValues = iBrccUnit.getFilterParameter(filterName);
			ArrayList<String> brccFilters = new ArrayList<String>();

			for (String filterVal : filterValues) {
				String brccFilter = ddlNamesHash.get(filterVal);

				if (brccFilter == null) {
					successFlag = false;
					return null;

				}
				StringTokenizer st = new StringTokenizer(brccFilter, "+");

				boolean exists = false;

				while (st.hasMoreElements()) {
					exists = true;
					String token = st.nextElement().toString();

					if (!brccFilters.contains(token)) {
						brccFilters.add(token);
					}

				}
				if (!exists) {
					if (!brccFilters.contains(brccFilter)) {
						brccFilters.add(brccFilter);
					}
				}
			}

		//	String bFilter = "";

//			for (int i = 0; i < brccFilters.size(); i++) {
//				bFilter += "'" + brccFilters.get(i) + "',";
//			}
			
			Vector<ColumnDescriptor> cds = td.getColumnDescriptors();
			for (ColumnDescriptor cd : cds) {

				HashMap<String, DataNameData> datanameRecords = cd.getMetaData().getDataNameNProdPrefix();

				for (Map.Entry<String, DataNameData> entry : datanameRecords.entrySet()) {
					
					String pp = entry.getKey();
					
					if (pp.equals(iBrccUnit.getProductPrefix()) || pp.equals("")) {
						String tableId = entry.getValue().getTableId();
						String tableVar = entry.getValue().getTableZeroVariation();
						String brccFilterStr = entry.getValue().getBrccFilter();
						
						if (tableId != null && tableId.equals(this.nextTblID))	{
								
							boolean varMatch = false;
							if (iBrccUnit.getVariance().trim().equals(""))
								varMatch = true;
							else if (tableVar != null && tableVar.equals(iBrccUnit.getVariance().trim()))
								varMatch = true;
							
							boolean brccFilterMatch = false;
							if (brccFilters.isEmpty())
								brccFilterMatch = true;
							else if (brccFilters.contains(brccFilterStr))
								brccFilterMatch = true;	
								
							if (varMatch && brccFilterMatch)
								allowDataName.add(cd.getDbColumnName());
							
						}

					}
				}
			}
			
			
		
			
//			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
//			String envId = environment.getId();
//			// CHECK IF THE ENVIRONMENT EXISTS ..ELSE TAKE BASE AS ENVIRONMENT
//						String query = "SELECT ENVIRONMENT FROM " + environment.getApplSchema()
//			        + ".DATANAME WHERE SYSTEM = '"+environment.getProductSystem()+"' AND ENVIRONMENT = '" + envId
//			        + "' fetch first row only";
//			stmt = conn.prepareStatement(query);
//			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query);
//			rs = stmt.executeQuery();
//			if (!rs.next())
//				envId = "BASE";
//			Utils.closeResultSet(rs);
//			Utils.closePreparedStatement(stmt);
//			String dataNameQry = " Select PRODUCT_PREFIX,DDLNAME from "
//			        + environment.getApplSchema() + ".DATANAME "
//			        + " Where SYSTEM = '"+environment.getProductSystem()+"' AND ENVIRONMENT = '" + envId
//			        + "' AND STPTABLE= '" + td.getDDLName() + "' "
//			        + " and TABLEID = '" + this.nextTblID + "'";
//
//			if (!iBrccUnit.getVariance().trim().equals("")) {
//				dataNameQry += " and TABLE_ZERO_VAR = '"
//				        + iBrccUnit.getVariance() + "'";
//			}
//
//			if (bFilter.length() > 0) {
//				bFilter = bFilter.substring(0, (bFilter.length() - 1));
//				dataNameQry += " and BRCC_FILTER IN (" + bFilter + ")";
//			}
//
//			stmt = conn.prepareStatement(dataNameQry);
//			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, dataNameQry);
//			rs = stmt.executeQuery();
//
//			String prodPrefix = null;
//			String ddlName = null;
//
//			while (rs.next()) {
//				if (rs.getString("PRODUCT_PREFIX") != null) {
//					prodPrefix = rs.getString("PRODUCT_PREFIX").trim();
//				} else {
//					prodPrefix = "";
//				}
//				if (rs.getString("DDLNAME") != null) {
//					ddlName = rs.getString("DDLNAME").trim();
//				}
//				if (prodPrefix.equals("")
//				        || prodPrefix.equals(iBrccUnit.getProductPrefix())) {
//					allowDataName.add(ddlName);
//				}
//			}

	
//		} finally {
//
//			Utils.closeResultSet(rs);
//			Utils.closePreparedStatement(stmt);
//			DBConnMgr.getInstance().releaseConnection(conn);
//
//		}

		return allowDataName;

	}

	/**
	 * Method getDurInMonths
	 * 
	 * @param duration
	 * @return
	 */

	public ArrayList<String> getDurInMonths(String[] duration) {

		int startDur = Integer.parseInt(duration[0]);
		int endDur = Integer.parseInt(duration[1]);
		int startDurMonths = Integer.parseInt(duration[2]);
		int endDurMonths = Integer.parseInt(duration[3]);

		ArrayList<String> durAl = new ArrayList<String>();

		if (startDur != 999) {
			startDur = (startDur * 12) + startDurMonths;
		}
		durAl.add(startDur + "");
		if (endDur != 999) {
			endDur = (endDur * 12) + endDurMonths;
		}
		durAl.add(endDur + "");

		return durAl;
	}

}
