/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.util.*;
import java.io.Serializable;
import java.sql.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.web.actions.brcc.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.*;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderT000X;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.plansummary.*;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.avm.DataNameData;
import com.csc.fsg.life.pw.web.environment.Environment;


/* Modifications: T0103, T0091 , CCCV-E768*/

/**
 * Class T097XBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T097XBrccNode extends MidLevelNode {

	private boolean noPointers;

	private boolean pushLinkVals = false;

	private static Log _log = PWServerLogManager.getLog(T097XBrccNode.class
	        .getPackage().getName());

	/**
	 * Constructor T097XBrccNode
	 */

	public T097XBrccNode() {

		super();
		super.durCol = "DURATION";

	}

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		Connection conn = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Environment environment = iBrccUnit.getEnvironment();
		try {

			
			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);

			td1 = environment.getTableDescMgr().getTableDescriptor(
			        this.currTblID);
			tableDDL = td1.getDDLName();
			tableName = AVManager.getTableName(environment.getId(),
			        td1.getTableName()).trim();

			String className = this.nextTblID;

			if (className.equals("019/020")) {

				if (checkIfTargetPlan(conn))
					nextTblID = "020";
				else
					nextTblID = "019";

				iBrccUnit.setTargetPlan(checkIfTargetPlan(conn));

			} else {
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
			}

			linkValues = iBrccUnit.getLinkValues();

			Vector<Row> rowVect = null;

			if (iBrccUnit.getRowsFor97() == null) {
				rowVect = new Vector<Row>();

				
				String selQuery = "select * from "+environment.getSchema()+"."+td1.getTableName();

				for (int i = 0; i < linkValues.size(); i++) {
					String subset = (String) linkValues.get(i);
					String cond = buildWhereClause(subset, true, conn);
					//System.out.println(selQuery + cond);
					ps = conn.prepareStatement(selQuery + cond);
					BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, selQuery + cond);
					rs = ps.executeQuery();
					Vector<Row> vect = td1.hydrateFrom(rs, environment.getId(), false, false);

					for (int k = 0; k < vect.size(); k++)
						rowVect.add(vect.elementAt(k));
					Utils.closeResultSet(rs);
					Utils.closePreparedStatement(ps);
					
				}

				iBrccUnit.setRowsFor97(rowVect);
			} else {
				rowVect = iBrccUnit.getRowsFor97();
			}

			ArrayList<String> tblPtrs = null;

			if (specialHandling) {
				tblPtrs = getTblPtrsSplHandling(td1);
			} else {
				tblPtrs = getTblPtrs(td1);
			}

			if (rowVect.size() == 0) {
				successFlag = false;

			}

			ptrValues = getTblPtrValues(rowVect, tblPtrs, td1);

			boolean rows = getRowSize(linkValues, conn);

			if (rows) {
				reportAl = new ArrayList();
				for (int i = 0; i < linkValues.size(); i++)
					durationCheck((String) linkValues.get(i), conn);
			}

			if (!successFlag || ptrValues.isEmpty() || noPointers) {
				successFlag = false;
				iBrccUnit.setSuccessFlag(false);
				getReport();
			}

			ArrayList<Serializable> lValues = null;

			if (pushLinkVals) {

				if (nextTblID.equals("028")) {
					HashMap hMap = (HashMap) ptrValues.get(0);

					Iterator iter = hMap.keySet().iterator();

					while (iter.hasNext()) {
						String tableSubset = iter.next().toString();
						ArrayList calcAl = (ArrayList) hMap.get(tableSubset);

						iBrccUnit.setCalcCostOfRisk(calcAl);
						lValues = new ArrayList<Serializable>();
						lValues.add(tableSubset);
						iBrccUnit.pushLinkValuesToNext(lValues);

					}

				} else {
					iBrccUnit.pushLinkValuesToNext(ptrValues);
				}
			}

	
		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			DBConnMgr.getInstance().releaseConnection(conn);
		}

	}

	/**
	 * Method getRowSize
	 * 
	 * @param al
	 * @return
	 * @throws Exception
	 */

	public boolean getRowSize(ArrayList al, Connection conn) throws Exception {

		StringBuffer whereClause = new StringBuffer();
		String retStr = "";
		boolean retFlag = true;
		String[] str;
		ResultSet rs = null;
		PreparedStatement stmt = null;
		String faceAmtDDL = null;

		String subsets = "";
		String temp = "";

		for (int i = 0; i < al.size(); i++) {
			subsets += "'" + al.get(i) + "',";
		}

		subsets = subsets.substring(0, (subsets.length() - 1));

		whereClause.append(" where TABLE_SUBSET in (" + subsets + ")"
		        + " and COMPANY_CODE='" + iBrccUnit.getCompanyCode() + "'");

		try {

			ArrayList<BrccFilterObject> brccObjs = BrccHelper.getFilterNDDLName(iBrccUnit
			        .getEnvironment().getId(), this.currTblID, "H");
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
						faceAmtDDL = ddlName;
					} else if (filterName
					        .equalsIgnoreCase(BrccConstants.POL_EFFECTIVE_DATE)) {
						whereClause.append(" and " + ddlName
						        + " =(select MAX (" + ddlName + ") from "
						        + iBrccUnit.getEnvironment().getSchema() + "."
						        + td1.getDDLName() + " where " + ddlName
						        + " <= '" + str[0] + "' and COMPANY_CODE='"
						        + iBrccUnit.getCompanyCode()
						        + "' and TABLE_SUBSET in(" + subsets + "))");
					} else if (!(filterName.equalsIgnoreCase(BrccConstants.AGE)
					        || filterName
					                .equalsIgnoreCase(BrccConstants.DURATION) || filterName
					        .equalsIgnoreCase(BrccConstants.FACE_AMOUNT))) {

						for (String element : str) {
							temp += "'" + element + "',";
						}

						if (temp.length() > 0) {
							temp = temp.substring(0, (temp.length() - 1));

							whereClause.append(" and (" + ddlName + " in ("
							        + temp + ") " + " OR " + ddlName
							        + " LIKE ? " + " )");
						}
					}
				}

			}

			String whereCl = whereClause.toString();

			if (faceAmtDDL != null) {
				if (iBrccUnit.getFaceAmtHVCheck()) {
					whereClause
					        .append(" and " + faceAmtDDL + "=" + face_amt_hv);
				} else {
					whereClause
					        .append(" and ("
					                + faceAmtDDL
					                + "=(select MIN ("
					                + faceAmtDDL
					                + ") from "
					                + iBrccUnit.getEnvironment().getSchema()
					                + "."
					                + td1.getDDLName()
					                + " "
					                + whereCl
					                + " AND "
					                + faceAmtDDL
					                + " >= "
					                + iBrccUnit
					                        .getFilterParameter(BrccConstants.FACE_AMOUNT)[0]
					                + "))");

				}

			}
			whereCl = whereClause.toString();

			String selectCl = "Select COUNT(*) from "
			        + iBrccUnit.getEnvironment().getSchema()+ "." + td1.getDDLName() + " ";

			retStr = whereClause.toString();
			retStr = selectCl + retStr;

			stmt = conn.prepareStatement(retStr);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, retStr);
			rs = stmt.executeQuery();

			rs.next();
			int size = rs.getInt(1);

			Utils.closeResultSet(rs);

			if (size == 0) {
				retFlag = false;
			}

	
		} finally {

			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);

		}

		return retFlag;

	}

	/**
	 * Method buildWhereClause
	 * 
	 * @param subset
	 * @param durationReqd
	 * @return
	 * @throws Exception
	 */

	public String buildWhereClause(String subset, boolean durationReqd,
	        Connection conn) throws Exception {

		StringBuffer whereClause = new StringBuffer();
		String retStr = "";
		String[] str;
		String temp = null;

		whereClause.append(" WHERE TABLE_SUBSET = '" + subset + "'"
		        + " and COMPANY_CODE='" + iBrccUnit.getCompanyCode()
		        + "' and PRODUCT_PREFIX ='" + iBrccUnit.getProductPrefix()
		        + "' and (LINE_OF_BUSINESS = '" + iBrccUnit.getLineOfBusiness()
		        + "' or LINE_OF_BUSINESS LIKE ? )");

		ArrayList<BrccFilterObject> brccObjs = BrccHelper.getFilterNDDLName(iBrccUnit
		        .getEnvironment().getId(), this.currTblID, "H");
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

				if (filterName.equalsIgnoreCase(BrccConstants.FACE_AMOUNT)) {

					faceAmtDDL = ddlName;

				} else if (filterName
				        .equalsIgnoreCase(BrccConstants.POL_EFFECTIVE_DATE)) {
					whereClause.append(" and " + ddlName + " =(select MAX ("
					        + ddlName + ") from " + iBrccUnit.getEnvironment().getSchema()
					        + "." + td1.getDDLName() + " where " + ddlName
					        + " <= '" + str[0] + "' and COMPANY_CODE='"
					        + iBrccUnit.getCompanyCode()
					        + "' and TABLE_SUBSET ='" + subset + "')");
				} else if (!(filterName.equalsIgnoreCase(BrccConstants.AGE) || filterName
				        .equalsIgnoreCase(BrccConstants.DURATION))) {

					for (String element : str) {
						temp += "'" + element + "',";
					}

					if (temp.length() > 0) {
						temp = temp.substring(0, (temp.length() - 1));
						whereClause.append(" and (" + ddlName + " in (" + temp
						        + ") " + " OR " + ddlName + " LIKE ? " + " )");
					}

				} else if (filterName.equalsIgnoreCase(BrccConstants.DURATION)
				        && durationReqd) {
					if (iBrccUnit.getFilterParameter(BrccConstants.DURATION)[0]
					        .equals("999")
					        || iBrccUnit
					                .getFilterParameter(BrccConstants.DURATION)[1]
					                .equals("999")) {
						whereClause.append(" and " + ddlName + " = 999 ");
					} else {

						ArrayList<String> durs = getDurationRows(subset, conn);
						String durations = "";

						for (int i = 0; i < durs.size(); i++) {
							durations += "" + durs.get(i) + ",";
						}

						durations = durations.substring(0,
						        (durations.length() - 1));

						whereClause.append(" and " + ddlName + " in ("
						        + durations + ")");
					}

				}
			}

		}

		retStr = whereClause.toString();

		if (faceAmtDDL != null) {
			if (iBrccUnit.getFaceAmtHVCheck()) {
				whereClause.append(" and " + faceAmtDDL + "=" + face_amt_hv);
			} else {
				whereClause
				        .append(" and ("
				                + faceAmtDDL
				                + "=(select MIN ("
				                + faceAmtDDL
				                + ") from "
				                + iBrccUnit.getEnvironment().getSchema()
				                + "."
				                + td1.getDDLName()
				                + " "
				                + retStr
				                + " AND "
				                + faceAmtDDL
				                + " >= "
				                + iBrccUnit
				                        .getFilterParameter(BrccConstants.FACE_AMOUNT)[0]
				                + "))");

			}
		}
		retStr = whereClause.toString();
		return retStr;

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
//			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
//
//			// CHECK IF THE ENVIRONMENT EXISTS ..ELSE TAKE BASE AS ENVIRONMENT
//			String envId = environment.getId();
//			String query = "SELECT ENVIRONMENT FROM " + environment.getApplSchema()
//			        + ".DATANAME WHERE SYSTEM = '"+environment.getProductSystem()+"' AND ENVIRONMENT = '" + envId
//			        + "' fetch first row only";
//			stmt = conn.prepareStatement(query);
//			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query);
//
//			rs = stmt.executeQuery();
//			if (!rs.next())
//				envId = "BASE";
//			Utils.closeResultSet(rs);
//			Utils.closePreparedStatement(stmt);
//			String query1 = " Select PRODUCT_PREFIX,DDLNAME from "
//			        + iBrccUnit.getEnvironment().getApplSchema() + ".DATANAME "
//			        + " Where SYSTEM = '"+environment.getProductSystem()+"' AND ENVIRONMENT = '" + envId
//			        + "' AND STPTABLE= '" + td.getDDLName() + "' "
//			        + " and TABLEID = '" + this.nextTblID + "'";
//
//			if (!iBrccUnit.getVariance().trim().equals("")) {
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
//			/*
//			 * if(this.nextTblID.equalsIgnoreCase("024"))
//			 * allowDataName.add("FUND_NUMBER");
//			 */
//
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
	 * Method getTblPtrValues
	 * 
	 * @param rowVect
	 * @param tblPtrs
	 * @param td
	 * @return
	 * @throws Exception
	 */

	public ArrayList getTblPtrValues(Vector<Row> rowVect, ArrayList<String> tblPtrs,
	        TableDescriptor td) throws Exception {

		ArrayList tblPtrValues = new ArrayList();
		HashMap hmap = null;
		boolean naFlag = false;

		if (this.nextTblID.equalsIgnoreCase("024")) {

				ArrayList<Object> subsets = new ArrayList<Object>();

				for (int i = 0; i < rowVect.size(); i++) {
					for (int j = 0; j < tblPtrs.size(); j++) {

						Hashtable<String, ColumnDescriptor> ht = td.getColumnDescriptorsTable();
						// ColumnDescriptor
						// scDesc=(ColumnDescriptor)ht.get("TABLE_SUBSET");
						ColumnDescriptor scDesc = ht
						        .get(tblPtrs.get(j));
						Object[] args = new Object[0];
						java.lang.reflect.Method getMethod = scDesc
						        .getGetterMethod();
						Object tableSubset = getMethod.invoke(rowVect
						        .elementAt(i), args);

						scDesc = ht.get("FUND_NUMBER");
						args = new Object[0];
						getMethod = scDesc.getGetterMethod();
						Object fundNumber = getMethod.invoke(rowVect
						        .elementAt(i), args);

						if ((tableSubset != null)
						        && !subsets.contains(tableSubset)
						        && !tableSubset.equals(Constants.NA)) {

							subsets.add(tableSubset);
							if (hmap == null) {
								hmap = new HashMap();
							}

							hmap.put(tableSubset, fundNumber);
							pushLinkVals = true;

						}
						if (tableSubset.equals(Constants.NA)) {
							naFlag = true;

						}

					}

				}
				// if(subsets.isEmpty() && naFlag )
				if (naFlag) {
					noPointers = true;
				}
				if (subsets.isEmpty()) {
					successFlag = false;

				} else {
					tblPtrValues.add(hmap);
				}

	
		} else if (this.nextTblID.equalsIgnoreCase("028")) {

		
				ArrayList<Object> subsets = new ArrayList<Object>();

				for (int i = 0; i < rowVect.size(); i++) {

					for (int j = 0; j < tblPtrs.size(); j++) {
						Hashtable ht = td.getColumnDescriptorsTable();
						ColumnDescriptor scDesc = (ColumnDescriptor) ht
						        .get(tblPtrs.get(j));
						Object[] args = new Object[0];
						java.lang.reflect.Method getMethod = scDesc
						        .getGetterMethod();
						Object tableSubset = getMethod.invoke(rowVect
						        .elementAt(i), args);

						scDesc = (ColumnDescriptor) ht.get("CURR_GUAR_RT_IND");
						args = new Object[0];
						getMethod = scDesc.getGetterMethod();
						Object calcInd = getMethod.invoke(rowVect
						        .elementAt(i), args);

						if ((tableSubset != null)
						        && !tableSubset.equals(Constants.NA)) {

							if (hmap == null) {
								hmap = new HashMap();
							}
							ArrayList<Object> calcAl = null;

							if (hmap.containsKey(tableSubset)) {
								calcAl = (ArrayList<Object>) hmap.get(tableSubset);
								calcAl.add(calcInd);
								hmap.remove(tableSubset);
								hmap.put(tableSubset, calcAl);

							} else {
								calcAl = new ArrayList<Object>();
								calcAl.add(calcInd);
								hmap.put(tableSubset, calcAl);

							}
							pushLinkVals = true;
							subsets.add(tableSubset);
						}
						if (tableSubset.equals(Constants.NA)) {
							naFlag = true;
						}

					}

				}
				if (subsets.isEmpty() && naFlag) {
					noPointers = true;
				}
				if (subsets.isEmpty()) {
					successFlag = false;

				} else {
					tblPtrValues.add(hmap);
				}

			
		} else {

		
				for (int i = 0; i < rowVect.size(); i++) {

					for (int j = 0; j < tblPtrs.size(); j++) {
						Hashtable ht = td.getColumnDescriptorsTable();
						ColumnDescriptor scDesc = (ColumnDescriptor) ht
						        .get(tblPtrs.get(j));
						Object[] args = new Object[0];
						java.lang.reflect.Method getMethod = scDesc
						        .getGetterMethod();
						Object returnedValue = getMethod.invoke(rowVect
						        .elementAt(i), args);

						if ((returnedValue != null)
						        && !tblPtrValues.contains(returnedValue)
						        && !returnedValue.equals(Constants.NA)) {
							tblPtrValues.add(returnedValue);
							pushLinkVals = true;
						}

						if (returnedValue.equals(Constants.NA)) {
							naFlag = true;
						}

					}
				}

				if (tblPtrValues.isEmpty() && naFlag) {
					noPointers = true;
				}
		
		}

		return tblPtrValues;

	}

	/**
	 * Method getReport
	 * 
	 * @throws Exception
	 */

	public void getReport() throws Exception {

			String temp = "";
			boolean headWritten = false;

			table = new CSCRtfTable(4);
			td2 = iBrccUnit.getEnvironment().getTableDescMgr().getTableDescriptor(this.nextTblID);
			BrccRtf brccRtf = iBrccUnit.getBrccRtf();
			HashMap<String, ArrayList<String>> reportNode = brccRtf.getReportNodes();
			String cbName = iBrccUnit.getCheckboxName().toUpperCase();

			if (!successFlag || ptrValues.isEmpty() || noPointers) {

				if (!reportNode.containsKey(cbName)) {
					iBrccUnit.set97DurWritten(false);
					table.addCSCHeaderCell(cbName, table.subHeading, 1, 4);
					if (!headWritten) {
						table
						        .addCSCHeaderCell(
						                "Continuity Check Complete. Missing Information Noted.",
						                table.subHeading, 1, 4);
					}
				}

				if (!iBrccUnit.get97DurWritten() && (reportAl != null)
				        && !reportAl.isEmpty()) {
					iBrccUnit.set97DurWritten(true);
					table.addCSCHeaderCell(
					        "Rate Information missing as follows :",
					        table.subHeading1, 1, 4);

					for (int i = 0; i < reportAl.size(); i++) {
						table.addCSCHeaderCell((String) reportAl.get(i),
						        table.dataFont, 1, 4);
					}

				}

				if (noPointers) {
					if (nextTblID.equals("031")
					        && iBrccUnit
					                .getCategorySelection()
					                .equals(
					                        BrccConstants.Projection_Guideline_TAMRA_MPT)
					        && iBrccUnit.getVariance().equals("3")) {
						table
						        .addCSCCell(
						                "Pointer from "
						                        + tableDDL
						                        + "("
						                        + tableName
						                        + ") to"
						                        + td2.getDDLName()
						                        + "("
						                        + (AVManager
						                                .getTableName(
						                                        iBrccUnit
						                                                .getEnvironment().getId(),
						                                        td2
						                                                .getTableName()))
						                                .trim()
						                        + ") Percent of Guaranteed Cost of Insurance is N/A",
						                1, 4);
					} else if (nextTblID.equals("031")
					        && iBrccUnit
					                .getCategorySelection()
					                .equals(
					                        BrccConstants.Projection_Guideline_TAMRA_MPT)
					        && iBrccUnit.getVariance().equals("4")) {
						table.addCSCCell("Pointer from "
						        + tableDDL
						        + "("
						        + tableName
						        + ") to"
						        + td2.getDDLName()
						        + "("
						        + (AVManager.getTableName(iBrccUnit
						                .getEnvironment().getId(), td2.getTableName()))
						                .trim() + ") Contagion Factor is N/A",
						        1, 4);

					} else {
						table.addCSCCell("Pointer from "
						        + tableDDL
						        + "("
						        + tableName
						        + ") to"
						        + td2.getDDLName()
						        + "("
						        + (AVManager.getTableName(iBrccUnit
						                .getEnvironment().getId(), td2.getTableName()))
						                .trim() + ") is N/A", 1, 4);
					}
					table.addCSCCell("", 1, 4);

				} else {

					table.addCSCCell("", 1, 4);

					if (nextTblID.equals("031")
					        && iBrccUnit
					                .getCategorySelection()
					                .equals(
					                        BrccConstants.Projection_Guideline_TAMRA_MPT)
					        && iBrccUnit.getVariance().equals("3")) {
						table
						        .addCSCHeaderCell(
						                tableDDL
						                        + "("
						                        + tableName
						                        + ") not finding a match to "
						                        + td2.getDDLName()
						                        + "("
						                        + (AVManager
						                                .getTableName(
						                                        iBrccUnit
						                                                .getEnvironment().getId(),
						                                        td2
						                                                .getTableName()))
						                                .trim()
						                        + ") - Percent of Guaranteed Cost of Insurance for the following subsets and filters",
						                table.subHeading1, 1, 4);
					} else if (nextTblID.equals("031")
					        && iBrccUnit
					                .getCategorySelection()
					                .equals(
					                        BrccConstants.Projection_Guideline_TAMRA_MPT)
					        && iBrccUnit.getVariance().equals("4")) {
						table
						        .addCSCHeaderCell(
						                tableDDL
						                        + "("
						                        + tableName
						                        + ") not finding a match to "
						                        + td2.getDDLName()
						                        + "("
						                        + (AVManager
						                                .getTableName(
						                                        iBrccUnit
						                                                .getEnvironment().getId(),
						                                        td2
						                                                .getTableName()))
						                                .trim()
						                        + ") -  Contagion Factor  for the following subsets and filters",
						                table.subHeading1, 1, 4);
					} else {
						table.addCSCHeaderCell(tableDDL
						        + "("
						        + tableName
						        + ") not finding a match to "
						        + td2.getDDLName()
						        + "("
						        + (AVManager.getTableName(iBrccUnit
						                .getEnvironment().getId(), td2.getTableName()))
						                .trim()
						        + ") for the following subsets and filters",
						        table.subHeading1, 1, 4);
					}
					for (int i = 0; i < linkValues.size(); i++) {
						temp += linkValues.get(i) + ",";
					}
					temp = temp.substring(0, (temp.length() - 1));
					table.addCSCCell(tableDDL + "(" + tableName + ")"
					        + "Subsets :" + temp, 1, 4);

					table.addCSCCell("", 1, 4);

					table.addCSCCell("");
					table.addCSCHeaderCell("Filter Name", table.subHeading1, 1,
					        1);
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
						} else if (filterName
						        .equalsIgnoreCase(BrccConstants.SEX)) {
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

			}
			String nodeStr = null;

			if (nextTblID.equals("031")
			        && iBrccUnit.getCategorySelection().equals(
			                BrccConstants.Projection_Guideline_TAMRA_MPT)) {
				nodeStr = currTblID + "-" + nextTblID + "-"
				        + iBrccUnit.getVariance();
			} else {
				nodeStr = currTblID + "-" + nextTblID;
			}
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

	private void durationCheck(String subset, Connection conn) throws Exception {

		String[] filterStr = iBrccUnit
		        .getFilterParameter(BrccConstants.DURATION);
		int startDuration = 999;
		int endDuration = 999;

		startDuration = Integer.parseInt(filterStr[0]);
		endDuration = Integer.parseInt(filterStr[1]);

		int maxDurationFromDB = 0;
		int durationDiff = 0;

		if (reportAl == null) {
			reportAl = new ArrayList();
		}

		String query = "Select count(*) from " + iBrccUnit.getEnvironment().getSchema()
		        + "." + td1.getDDLName() + " "
		        + buildWhereClause(subset, false, conn) + " "
		        + buildFaceAmtWhereClause(subset) + " and " + durCol + " = "
		        + dur_hv;

		PreparedStatement ps = null;
		ResultSet rs = null;

		try {
			ps = conn.prepareStatement(query);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
			rs = ps.executeQuery();
			rs.next();

			int size = rs.getInt(1);

			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			if (size == 0) // *** duration hv not present
			{
				successFlag = false;

				reportAl.add(tableDDL + "(" + tableName + ")" + "," + subset
				        + ",duration " + dur_hv + " missing.");

				if ((startDuration != 999) && (endDuration != 999)) {
					query = "Select MAX(" + durCol + ") from "
					        + iBrccUnit.getEnvironment().getSchema() + "."
					        + td1.getDDLName() + " "
					        + buildWhereClause(subset, false, conn) + " "
					        + buildFaceAmtWhereClause(subset);
					ps = conn.prepareStatement(query);
					BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
					rs = ps.executeQuery();

					while (rs.next()) {
						maxDurationFromDB = rs.getInt(1);
						_log
						        .debug(" maxDurationFromDB is "
						                + maxDurationFromDB);
					}
					Utils.closeResultSet(rs);

					durationDiff = endDuration - maxDurationFromDB;

					if (durationDiff > 0) // ***some durations missing
					{
						if ((maxDurationFromDB == 0)
						        || (maxDurationFromDB < startDuration)) {
							maxDurationFromDB = startDuration - 1;
						}

						for (int missDurLoop = maxDurationFromDB + 1; missDurLoop <= endDuration; missDurLoop++) {
							reportAl.add(tableDDL + "(" + tableName + ")" + ","
							        + subset + ",duration " + missDurLoop
							        + " missing.");
						}
					}
				}
			}

		
		} finally {

			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
		}

	}

	private boolean checkIfTargetPlan(Connection conn) throws Exception {

		PreparedStatement stmt = null;
		ResultSet rs = null;
		String tableSubset = null;
		boolean targetPlan = false;
		Connection connLocal = null;

		try {

			connLocal = DBConnMgr.getInstance().getConnection(
					iBrccUnit.getEnvironment().getId(),DBConnMgr.APPL);
	
			// refactor plan sql.
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(iBrccUnit.getPlanCriteria());
			planCriteria.setEnvironment(null);
			planCriteria.setTablePtrId("004");
			String query = new SQLBuilderT000X(planCriteria).buildSelectColumnStatement(PlanCriteriaTO.TABLE_PTR_SUBSET_NAME);
			/*
			String query = "Select distinct TABLE_PTR_SUBSET from "
			        + iBrccUnit.getEnvironment().getApplSchema() + ".T000X"
			        + " where COMPANY_CODE='" + iBrccUnit.getCompanyCode()
			        + "'" + " and PRODUCT_PREFIX='"
			        + iBrccUnit.getProductPrefix() + "'" + " and PLAN_CODE= '"
			        + iBrccUnit.getPlanCode() + "'" + " and ISSUE_STATE= '"
			        + iBrccUnit.getIssueState() + "'"
			        + " and LINE_OF_BUSINESS= '" + iBrccUnit.getLob() + "'"
			        + " and EFFECTIVE_DATE= '" + iBrccUnit.getEffectiveDate()
			        + "'" + " and TABLE_PTR_ID= '004'";

			*/		   
			stmt = connLocal.prepareStatement(query);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query);

			rs = stmt.executeQuery();

			while (rs.next()) {
				tableSubset = rs.getString("TABLE_PTR_SUBSET");
			}

			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(stmt);
			query = "Select PYMT_LOAD_TARG_IND " + " FROM "
			        + iBrccUnit.getEnvironment().getSchema() + ".T004E" + " WHERE "
			        + " COMPANY_CODE = '" + iBrccUnit.getCompanyCode()
			        + "' AND TABLE_SUBSET = '" + tableSubset + "' ";

			stmt = conn.prepareStatement(query);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query);
			rs = stmt.executeQuery();
			String pytLoadInd = null;

			while (rs.next()) {
				pytLoadInd = rs.getString("PYMT_LOAD_TARG_IND");
			}

			Utils.closeResultSet(rs);

			if (pytLoadInd != null) {
				if (pytLoadInd.equals("T")) {
					targetPlan = true;
				} else {
					targetPlan = false;
				}
			}

	
		} finally {

			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(connLocal);

		}

		return targetPlan;
	}

	private ArrayList<String> getDurationRows(String subset, Connection conn)
	        throws Exception {

		int startDuration = Integer.parseInt(iBrccUnit
		        .getFilterParameter(BrccConstants.DURATION)[0]);
		int endDuration = Integer.parseInt(iBrccUnit
		        .getFilterParameter(BrccConstants.DURATION)[1]);
		ArrayList<String> durations = new ArrayList<String>();

		for (int i = startDuration; i <= endDuration; i++) {
			String query = "Select MIN(DURATION) FROM "
			        + iBrccUnit.getEnvironment().getSchema() + ".T097X "
			        + buildWhereClause(subset, false, conn)
			        + " and DURATION >= " + i;

			PreparedStatement ps = null;
			ResultSet rs = null;

			try {

				ps = conn.prepareStatement(query);
				BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, query);
				rs = ps.executeQuery();
				while (rs.next()) {
					int dur = rs.getInt(1);

					if (!durations.contains(dur + "")) {
						durations.add(dur + "");
					}
				}

			} finally {

				Utils.closeResultSet(rs);
				Utils.closePreparedStatement(ps);

			}
		}
		return durations;

	}

}
