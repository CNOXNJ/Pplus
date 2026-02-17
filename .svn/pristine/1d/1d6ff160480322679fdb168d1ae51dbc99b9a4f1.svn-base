/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc.nodes;

import java.util.*;
import java.sql.*;

import com.csc.fsg.life.pw.web.actions.brcc.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

import com.csc.fsg.life.pw.common.util.*;

import com.csc.fsg.life.pw.web.actions.plansummary.*;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.avm.DataNameData;
import com.csc.fsg.life.pw.web.environment.Environment;

/* Modifications: T0091 , CCCV-E768*/

/**
 * Class T028EBrccNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class T028EBrccNode extends MidLevelNode {

	private final String ULT_PTRS = "ULT_PTRS";

	private final String SEL_PTRS = "SEL_PTRS";

	//private ArrayList<String> brccFilters = new ArrayList<String>();

	/**
	 * Constructor T028EBrccNode
	 */

	public T028EBrccNode() {

		specialHandling = true;

	}

	/**
	 * Method triggerBrccNodeProcess
	 * 
	 * @throws Exception
	 */

	public void triggerBrccNodeProcess() throws Exception {

		PreparedStatement ps = null;
		Connection conn = null;
		ResultSet rs = null;
		Environment environment = iBrccUnit.getEnvironment();
		try {
		
			td1 = environment.getTableDescMgr().getTableDescriptor(this.currTblID);
			tableDDL = td1.getDDLName();
			
			tableName = AVManager.getTableName(environment.getId(),
			        td1.getTableName()).trim();

			linkValues = iBrccUnit.getLinkValues();

			String cond = buildWhereClause(linkValues);

			ArrayList<String> ultTblPtrs = null;
			ArrayList<String> selectTblPtrs = null;
			Hashtable<String, Hashtable<String, String>> tblPtrHash = null;
			ArrayList<String> tblPtrs = null;
			String ultClass = null;
			String selectClass = null;

			if (splTblPtrs) {
				String className = this.nextTblID;

				int pos = className.indexOf("&");

				ultClass = className.substring(0, pos);
				selectClass = className.substring(pos + 1);

			//	brccFilters = new ArrayList<String>();
				ultTblPtrs = getTblPtrsSplHandling(td1, ultClass);
				selectTblPtrs = getTblPtrsSplHandling(td1, selectClass);

			} else {
				tblPtrs = getTblPtrsSplHandling(td1);
			}

		
			String selQuery = "SELECT * FROM "+environment.getSchema()+"."+tableName;

			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
			ps = conn.prepareStatement(selQuery + cond);
			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), ps, selQuery + cond);
			rs = ps.executeQuery();

			Vector<Row> rowVect = td1.hydrateFrom(rs, environment.getId(),false,false);

			// Vector rowVect =
			// td1.getTableRowsGivenCond(envAgent.getSourceDBAgent(),cond.toString());
			if (rowVect.size() == 0) {
				successFlag = false;

			}
			ArrayList ptrValues = null;

			if (!splTblPtrs) {
				ptrValues = getTblPtrValues(rowVect, tblPtrs, td1);
				if (ptrValues.isEmpty()) {
					successFlag = false;
				}

			} else {
				Hashtable<String, String> utlPtrHash = null;
				Hashtable<String, String> selectPtrHash = null;

				if (ultTblPtrs != null) {
					utlPtrHash = getTblPtrValuesSplHandling(rowVect,
					        ultTblPtrs, td1);
				}
				if (selectTblPtrs != null) {
					selectPtrHash = getTblPtrValuesSplHandling(rowVect,
					        selectTblPtrs, td1);
				}

				tblPtrHash = new Hashtable<String, Hashtable<String, String>>();

				if ((utlPtrHash != null) && !utlPtrHash.isEmpty()) {
					tblPtrHash.put(ULT_PTRS, utlPtrHash);
				}
				if ((selectPtrHash != null) && !selectPtrHash.isEmpty()) {
					tblPtrHash.put(SEL_PTRS, selectPtrHash);
				}

				if (tblPtrHash.isEmpty()) {
					successFlag = false;
				} else {
					ptrValues = new ArrayList<String>();
					ptrValues.add(tblPtrHash);
				}

			}
			if (!successFlag) {

				iBrccUnit.setSuccessFlag(false);
				if (!splTblPtrs) {
					getReport();
				} else {
					td2 = environment.getTableDescMgr().getTableDescriptor(selectClass);
					getReportSplHandling(selectTblPtrs, selectClass);

					td2 = environment.getTableDescMgr().getTableDescriptor(ultClass);
					getReportSplHandling(ultTblPtrs, ultClass);
				}
			} else {
				iBrccUnit.pushLinkValuesToNext(ptrValues);
			}
		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			DBConnMgr.getInstance().releaseConnection(conn);
		}
	}

	private ArrayList<String> getTblPtrsSplHandling(TableDescriptor td,
	        String nextNodeID) throws Exception {

		ArrayList<String> allowDataName = new ArrayList<String>();

//		Connection conn = null;
//		PreparedStatement stmt = null;
//		ResultSet rs = null;

		ArrayList<String> brccFilters = new ArrayList<String>();
//		String bFilter = "";
		Environment environment = iBrccUnit.getEnvironment();
//		try {

			ArrayList<BrccFilterObject> brccObjs = BrccHelper.getFilterNDDLName(environment.getId(), this.currTblID, "V");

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

					if (!brccFilters.contains(token)) 
					{
						if (iBrccUnit.getCalcCostOfRisk().contains("C")) 
							brccFilters.add(token+"_C");
						if (iBrccUnit.getCalcCostOfRisk().contains("G"))
							brccFilters.add(token+"_G");
					}

				}
				if (!exists) {
					if (!brccFilters.contains(brccFilter)) 
					{
						if (iBrccUnit.getCalcCostOfRisk().contains("C")) 
							brccFilters.add(brccFilter+"_C");
						if (iBrccUnit.getCalcCostOfRisk().contains("G"))
							brccFilters.add(brccFilter+"_G");
						
					//	brccFilters.add(brccFilter);
					}
				}
			}

//			for (int i = 0; i < brccFilters.size(); i++) {
//				if (iBrccUnit.getCalcCostOfRisk() != null) {
//					if (iBrccUnit.getCalcCostOfRisk().contains("C")) {
//						bFilter += "'" + brccFilters.get(i) + "_C',";
//					}
//					if (iBrccUnit.getCalcCostOfRisk().contains("G")) {
//						bFilter += "'" + brccFilters.get(i) + "_G',";
//					}
//				}
//			}

			// CHECK IF THE ENVIRONMENT EXISTS ..ELSE TAKE BASE AS ENVIRONMENT
			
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
			
			
//			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
//			String envId = environment.getId(); 
//			String query1 = "SELECT ENVIRONMENT FROM " + environment.getApplSchema()
//			        + ".DATANAME WHERE SYSTEM = '"+environment.getProductSystem()+"' AND ENVIRONMENT = '" + envId
//			        + "' fetch first row only";
//			stmt = conn.prepareStatement(query1);
//			BrccUtils.setParams(iBrccUnit.getEnvironment().getId(), stmt, query1);
//
//			rs = stmt.executeQuery();
//
//			if (!rs.next())
//				envId = "BASE";
//			Utils.closeResultSet(rs);
//			Utils.closePreparedStatement(stmt);
//			String dataNameQry = " Select PRODUCT_PREFIX,DDLNAME from "
//			        +environment.getApplSchema() + ".DATANAME "
//			        + " Where SYSTEM = '"+environment.getProductSystem()+"' AND ENVIRONMENT = '" + envId
//			        + "' AND STPTABLE= '" + td.getDDLName() + "' "
//			        + " and TABLEID = '" + nextNodeID + "'";
//
//			if (bFilter.length() > 0) {
//				bFilter = bFilter.substring(0, (bFilter.length() - 1));
//				dataNameQry += " and BRCC_FILTER IN (" + bFilter + ")";
//			}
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

	private Hashtable<String, String> getTblPtrValuesSplHandling(Vector<Row> rowVect,
	        ArrayList<String> tblPtrs, TableDescriptor td) throws Exception {

		Hashtable<String, String> tblPtrHash = new Hashtable<String, String>();

	

			ColumnDescriptor scDesc;
			java.lang.reflect.Method getMethod;
			String subsetValue = null;
			String selectPeriod = null;
			boolean naFlag = false;
			String periodCol = "SELECT_PERIOD";

			for (int i = 0; i < rowVect.size(); i++) {

				for (int j = 0; j < tblPtrs.size(); j++) {
					Object[] args = new Object[0];
					Hashtable<String, ColumnDescriptor> ht = td.getColumnDescriptorsTable();

					scDesc = ht.get(tblPtrs.get(j));
					getMethod = scDesc.getGetterMethod();
					subsetValue = getMethod.invoke(rowVect.elementAt(i),
					        args).toString();

					scDesc = ht.get(periodCol);
					getMethod = scDesc.getGetterMethod();
					selectPeriod = getMethod.invoke(rowVect.elementAt(i),
					        args).toString();

					if (!subsetValue.equalsIgnoreCase(Constants.NA)) {
						if (tblPtrHash.containsKey(subsetValue)) {
							String temp = tblPtrHash.get(subsetValue);

							if (Integer.parseInt(temp) < Integer
							        .parseInt(selectPeriod)) {
								tblPtrHash.remove(subsetValue);
								tblPtrHash.put(subsetValue, selectPeriod);

							}
						} else {
							tblPtrHash.put(subsetValue, selectPeriod);
						}
					}
					if (subsetValue.equals(Constants.NA)) {
						naFlag = true;
					}
				}
			}
			if (tblPtrHash.isEmpty() && naFlag) {
				noPointers = true;
			}

		return tblPtrHash;
	}

	/**
	 * Method getReportSplHandling
	 * 
	 * @param ddlNames
	 * @param nextID
	 * @throws Exception
	 */

	public void getReportSplHandling(ArrayList<String> ddlNames, String nextID)
	        throws Exception {

	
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
				        + ")"
				        + " not finding a match to "
				        + td2.getDDLName()
				        + "("
				        + AVManager.getTableName(iBrccUnit.getEnvironment().getId(),
				                td2.getTableName()).trim() + ")"
				        + " for the following subsets and filters",
				        table.subHeading1, 1, 4);

				String temp = "";

				for (int i = 0; i < linkValues.size(); i++) {
					temp += linkValues.get(i) + ",";
				}
				temp = temp.substring(0, (temp.length() - 1));

				table.addCSCCell(tableDDL + "(" + tableName + ")" + "Subsets :"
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

				temp = "";
				if (ddlNames != null) {
					for (int i = 0; i < ddlNames.size(); i++) {
						temp += ddlNames.get(i) + "\n";
					}
				} else {
					temp = "Did not find a pointer column to "
					        + td2.getDDLName()
					        + "("
					        + AVManager.getTableName(
					                iBrccUnit.getEnvironment().getId(),
					                td2.getTableName()).trim() + ")";
				}
				table.addCSCCell("");
				table.addCSCCell(BrccConstants.SEX_FILTERNAME);
				table.addCSCCell(temp);
				table.addCSCCell("");

				table.addCSCCell("", 1, 4);

				String nodeStr = currTblID + "-" + nextID;

				/*
				 * if(!reportNodeAl.contains(nodeStr) ||
				 * !reportNodeAl.contains(iBrccUnit.getCheckboxName().toUpperCase())) {
				 * brccRtf.addReportNodeID(iBrccUnit.getCheckboxName().toUpperCase());
				 * brccRtf.addReportNodeID(nodeStr);
				 * brccRtf.addReportTable(table); }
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
		String retStr = "";
		String[] str;

		String subsets = "";
		String temp = "";

		for (int i = 0; i < al.size(); i++) {
			subsets += "'" + al.get(i) + "',";
		}

		subsets = subsets.substring(0, (subsets.length() - 1));
		whereClause.append(" where TABLE_SUBSET in (" + subsets + ")"
		        + " and COMPANY_CODE='" + iBrccUnit.getCompanyCode() + "'");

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

}
