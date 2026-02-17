/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.io;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;


import com.csc.fsg.life.pw.common.PolicyConstants;
import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderPLANWIP;

/* Modifications: T0103, T0091 */

public final class ChangesOnlyView {

	private String envSchema = null;

	private WIPRows wipRows = null;

	private Hashtable<String, String> ddlNames = null;

	private static final String COMMON_TABLES_NODE = "Common Tables";

	private static final String ANNUITY_TABLES_NODE = "Annuities";

	private static final String TRAD_TABLES_NODE = "Traditional";

	private static final String PDF_TABLES_NODE = "PDF Plans";

	private static final String UL_TABLES_NODE = "Universal Life";

	private static final String NBU_TABLES_NODE = "NBU Tables";

	private static final String HCC_TABLES_NODE = "Common Coverage";

	private static final String NODE_ID = "1";

	private static final String ATTR_MASK = "0";

	private static final String TAB = Constants.STAB;

	private static final String EOL = Constants.SEOL;

	private WIPTableFilter wipFilter = null;
	private User user = null;

	public ChangesOnlyView(WIPTableFilter wipFilter,User user) {
		this.wipFilter = wipFilter;
		this.envSchema = wipFilter.getEnvironment();
		this.user = user;
	}

	public ChangesOnlyView(WIPRows wipRows,User user) {
		this.wipRows = wipRows;
		this.envSchema = wipRows.getRequestFilter().getEnvironment();
		this.user = user;
	}

	private Hashtable<String, Hashtable<String, Vector<Hashtable>>> getProjectsHashtable() throws Exception {

		if (wipRows == null) {
			// IN CASE OF CHANGES-ONLY & APPLY TREE
			wipRows = getWipTreeData();
		}
		Hashtable<String, Hashtable<String, Vector<Hashtable>>> projects = new Hashtable<String, Hashtable<String, Vector<Hashtable>>>();
		WIPRow atd = null;
		for (int i = 0; i < wipRows.size(); i++) {
			atd = wipRows.get(i);
			String projectKey = atd.getProjectName();
			Hashtable<String, Vector<Hashtable>> companies = null;

			if (projects.containsKey(projectKey)) {
				companies = projects.get(projectKey);
			} else {
				companies = new Hashtable<String, Vector<Hashtable>>();
				projects.put(projectKey, companies);
			}
			populateCompanies(atd, companies);
		}
		return projects;
	}

	private void populateCompanies(WIPRow row, Hashtable<String, Vector<Hashtable>> companies) {

		String companyKey = row.getCompanyCode();
		Vector<Hashtable> allTables = null;

		if (companies.containsKey(companyKey)) {
			allTables = companies.get(companyKey);
		} else {
			allTables = new Vector<Hashtable>();
			allTables.addElement(new Hashtable());
			allTables.addElement(new Hashtable());
			allTables.addElement(new Hashtable());
			allTables.addElement(new Hashtable());
			allTables.addElement(new Hashtable());
			allTables.addElement(new Hashtable());
			allTables.addElement(new Hashtable());
			companies.put(companyKey, allTables);
		}
		populateAllTables(row, allTables);
	}

	private void populateAllTables(WIPRow row, Vector<Hashtable> allTables) {

		String product = (row.getProductPrefix()).trim();

		if (product.equalsIgnoreCase(Constants.NO_PRODUCT_PREFIX)) {
			SpecialHandling sh = SpecialHandling.getInstance();
			String ddlName = (row.getDdlName()).trim();

			product = sh.getProductPrefix(ddlName);
			if (product == null) {
				if (sh.isCommonTable(ddlName)) {
					product = "C";
				} 
//				else if (sh.isNBU(ddlName)) {
//					product = "NBU";
//				}
				else {
					product = "N";
				}
			} else {
				product = product.trim();
			}
		}

		Hashtable<String, Vector<String>> tables = null;

		if (product.equalsIgnoreCase(Constants.ANNUITY_TABLE_PREFIX)) {
			tables = allTables.elementAt(0);
		} else if (product.equalsIgnoreCase(Constants.COMMON_TABLE_PREFIX)) {
			tables = allTables.elementAt(1);
		} else if (product.equalsIgnoreCase(Constants.NO_PRODUCT_PREFIX)) {
			tables = allTables.elementAt(2);
		} else if (product.equalsIgnoreCase(Constants.UL_TABLE_PREFIX)) {
			tables = allTables.elementAt(3);
		} else if (product.equalsIgnoreCase(Constants.TRAD_TABLE_PREFIX)) {
			tables = allTables.elementAt(4);
		} else if (product.equalsIgnoreCase("NBU")) {
			tables = allTables.elementAt(5);
			// HCC Integration.
		} else if (product.equalsIgnoreCase("H")) {
			tables = allTables.elementAt(6);
		}

		if (tables != null) {
			getTables(row, tables);
		}
	}

	private void getTables(WIPRow row, Hashtable<String, Vector<String>> tables) {

		String tableKey = row.getTableId();
		Vector<String> subsets = null;

		if (tables.containsKey(tableKey)) {
			subsets = tables.get(tableKey);
		} else {
			subsets = new Vector<String>();
			tables.put(tableKey, subsets);
		}
		populateSubsets(row, subsets);
	}

	private void populateSubsets(WIPRow row, Vector<String> subsets) {

		String subset = row.getSubsetName();

		if ((subset != null) && ((subset.trim()).length() != 0)
		        && (!subsets.contains(subset))) {
			subsets.addElement(subset);
		}
	}

	/**
	 * Method toStream
	 * 
	 * @param pkgName
	 * @param thisPackageID
	 * @return
	 * @throws Exception
	 */

	public StringBuffer toStream(String pkgName, String thisPackageID)
	        throws Exception {

		boolean containsW67 = false;
//		boolean containsW53 = false;
		
		StringBuffer treeStream = new StringBuffer();
		int rootLevel = 0;

		Hashtable<String, Hashtable<String, Vector<Hashtable>>> projects = getProjectsHashtable();

		if (!projects.isEmpty()) {
			appendLevel(treeStream, rootLevel);
			treeStream.append(Constants.NODE_DISPLAY);
			//appendAttrMask(treeStream);
			treeStream.append(TAB).append(Constants.NODE_ATTR_UPDATE).append(TAB);
			treeStream.append("root").append(EOL);

			int packageLevel = rootLevel + 1;

			appendLevel(treeStream, packageLevel);
			treeStream.append(Constants.NODE_PACKAGE);
			//appendAttrMask(treeStream);
			treeStream.append(TAB).append(Constants.NODE_ATTR_UPDATE).append(TAB);

			// TT wmA SPR 6157 - don't print pkg ID if there is none
			if ( (thisPackageID != null) && (thisPackageID.length() != 0) && (pkgName != null) && (pkgName.length() != 0) ) {
				treeStream.append(thisPackageID).append(" - ").append(pkgName);
			} else if ( (thisPackageID != null) && (thisPackageID.length() != 0) ){
				treeStream.append(thisPackageID);
			} else {
				treeStream.append(pkgName);
			}
			treeStream.append(EOL);

			int projectLevel = packageLevel + 1;

			Enumeration<String> enm = projects.keys();
			List<String> proj = new ArrayList<String>();
			while(enm.hasMoreElements()){
				proj.add(enm.nextElement());
			}
			Collections.sort(proj);
			
			for(String project: proj ){
				appendLevel(treeStream, projectLevel);
				treeStream.append(Constants.NODE_PROJECT);
				treeStream.append(TAB).append(Constants.NODE_ATTR_UPDATE).append(TAB);
				//appendAttrMask(treeStream);
				treeStream.append(project).append(EOL);

				int companyLevel = projectLevel + 1;
				Hashtable companies = projects.get(project);

				for (Enumeration c = companies.keys(); c.hasMoreElements();) {
					String company = (String) c.nextElement();

					appendLevel(treeStream, companyLevel);
					treeStream.append(Constants.NODE_COMPANY);
					int tableAuth = Constants.NODE_ATTR_DISABLED;
					if (user.isPermitted(envSchema, company, PolicyConstants.VIEW)) {
						tableAuth = Constants.NODE_ATTR_INQUIRY;
						if (user.isPermitted(envSchema, company, PolicyConstants.UPDATE))
							tableAuth = Constants.NODE_ATTR_UPDATE;
					}
					treeStream.append(TAB).append(tableAuth).append(TAB);
					
					//appendAttrMask(treeStream);
					treeStream.append(company).append(EOL);

					int prodLevel = companyLevel + 1;
					Vector allTables = (Vector) companies.get(company);
					Hashtable annuities = (Hashtable) allTables.elementAt(0);
					Hashtable commons = (Hashtable) allTables.elementAt(1);
					Hashtable pdfplans = (Hashtable) allTables.elementAt(2);
					Hashtable universals = (Hashtable) allTables.elementAt(3);
					Hashtable traditionals = (Hashtable) allTables.elementAt(4);
					Hashtable nbus = (Hashtable) allTables.elementAt(5);
					Hashtable hcc = (Hashtable) allTables.elementAt(6);

					java.util.Set commonsKeySet = commons.keySet(); 
					if (!containsW67 && commonsKeySet.contains("W67"))
						containsW67 = true;
//					if (!containsW53 && commonsKeySet.contains("W53"))
//						containsW53 = true;
								
					appendTablesToBuffer(prodLevel, company, commons,
					        COMMON_TABLES_NODE, treeStream,
					        Constants.NODE_COMMON_TABLE, "C");
					if(!EnvironmentManager.getInstance().getEnvironment(envSchema).isCompDesigner()){
						appendTablesToBuffer(prodLevel, company, pdfplans,
						        PDF_TABLES_NODE, treeStream, Constants.NODE_TABLE, "N");
						appendTablesToBuffer(prodLevel, company, annuities,
						        ANNUITY_TABLES_NODE, treeStream,
						        Constants.NODE_TABLE, "A");
						appendTablesToBuffer(prodLevel, company, traditionals,
						        TRAD_TABLES_NODE, treeStream, Constants.NODE_TABLE, "T");
						appendTablesToBuffer(prodLevel, company, universals,
						        UL_TABLES_NODE, treeStream, Constants.NODE_TABLE, "U");
						appendTablesToBuffer(prodLevel, company, nbus,
						        NBU_TABLES_NODE, treeStream, Constants.NODE_TABLE, "N");
						appendTablesToBuffer(prodLevel, company, hcc,
						        HCC_TABLES_NODE, treeStream, Constants.NODE_TABLE, "H");
					}
				}
			}
		}
		// Utils.closeConnection(connMgr, allowConn);
		String reservesEdit = "No Error";
//		if ( (containsW67 && !containsW53))
//			reservesEdit = "Error";
//		else if (containsW53 && !containsW67 ) 
//			reservesEdit = "Warning";
		
		if (!pkgName.equals("Changes Only"))
			return new StringBuffer(reservesEdit+"\n"+treeStream.toString());
		else
			return treeStream;
	}

	// TT wmA SPR 6565 - put product prefix in node plan key
	private void appendTablesToBuffer(int prodLevel, String company,
	        Hashtable nodeTables, String nodeName, StringBuffer treeStream,
	        int nodeType, String productPrefix) throws Exception {

		if (nodeTables.size() != 0) {
			appendLevel(treeStream, prodLevel);

			treeStream.append(getNodeType(nodeName));
			//appendAttrMask(treeStream);
			treeStream.append(TAB).append(Constants.NODE_ATTR_UPDATE).append(TAB);
			treeStream.append(nodeName).append(TAB);
			treeStream.append(productPrefix).append("*").append(EOL);

			int tableLevel = prodLevel + 1;

			PlanTO plan = new PlanTO();
			plan.setCompanyCode(company);
			plan.setProductPrefix(productPrefix);
			for (Enumeration a = nodeTables.keys(); a.hasMoreElements();) {
				String table = (String) a.nextElement();
				Vector subsets = (Vector) nodeTables.get(table);

				appendLevel(treeStream, tableLevel);
				// if (subsets.size() > 0) { //true if this node is to be a
				// container for subset nodes
				// treeStream.append(Constants.NODE_TABLE);
				// } else { //other append it's "true" node type
				treeStream.append(nodeType);
				int tableAuth = Constants.NODE_ATTR_INQUIRY;
				if (user.isPermitted(envSchema, company, table, PolicyConstants.UPDATE))
					tableAuth = Constants.NODE_ATTR_UPDATE;
				treeStream.append(TAB).append(tableAuth).append(TAB);
				// }
				//appendAttrMask(treeStream);
				treeStream.append(getTableTranslation(table)).append(TAB).append(getDDLName(table));
				if(EnvironmentManager.getInstance().getEnvironment(envSchema).isCompDesigner())
					treeStream.append(TAB).append(table).append(TAB).append(company).append(EOL);
				else
					treeStream.append(TAB).append(table).append(EOL);
				
				int subsetLevel = tableLevel + 1;

				for (int m = 0; m < subsets.size(); m++) {
					String subset = (String) subsets.elementAt(m);

					appendLevel(treeStream, subsetLevel);
					treeStream.append(Constants.NODE_TABLE_SUBSET);
					treeStream.append(TAB).append(tableAuth).append(TAB);
					//appendAttrMask(treeStream);
					treeStream.append(subset.trim()).append(TAB).append(
					        getDDLName(table)).append(TAB);
					treeStream.append(table).append(TAB).append("variance");
					treeStream.append(TAB).append(subset.trim());
					treeStream.append(TAB).append(plan.getPlanKey("|")).append(TAB)
					        .append("F").append(EOL);
				}
			}
		}
	}

	private void appendLevel(StringBuffer sb, int i) {

		sb.append(NODE_ID);
		sb.append(TAB);
		sb.append(i);
		sb.append(TAB);
	}

//	private void appendAttrMask(StringBuffer sb) {
//
//		sb.append(TAB);
//		sb.append(ATTR_MASK);
//		sb.append(TAB);
//	}

	private int getNodeType(String nodeName) {

		if (nodeName.equals(COMMON_TABLES_NODE)) {
			return Constants.NODE_COMMON_TABLE_FOLDER;
		}
		if (nodeName.equals(ANNUITY_TABLES_NODE)) {
			return Constants.NODE_ANNUITIY_FOLDER;
		}
		if (nodeName.equals(UL_TABLES_NODE)) {
			return Constants.NODE_UNIV_LIFE_FOLDER;
		}
		if (nodeName.equals(TRAD_TABLES_NODE)) {
			return Constants.NODE_TRADITIONAL_FOLDER;
		}
		if (nodeName.equals(PDF_TABLES_NODE)
		        || nodeName.equals(COMMON_TABLES_NODE)) {
			return Constants.NODE_PDF_PLANS_FOLDER;
		}
		return Constants.NODE_COMMON_TABLE_FOLDER;
	}

	private String getDDLName(String tableId) throws Exception {

		if (ddlNames == null) {
			ddlNames = new Hashtable<String, String>();
		}

		if (ddlNames.containsKey(tableId)) {
			return ddlNames.get(tableId);
		}

		String ddlName = tableId;
		RowManager rowManager = new RowManager(envSchema);
		Row row = rowManager.getBlankRow(tableId);
		TableDescriptor tableDescriptor = row.getTableDescriptor();

		ddlName = tableDescriptor.getDDLName();
		ddlNames.put(tableId, ddlName);

		return ddlName;
	}

	private String getTableTranslation(String tableId) throws Exception {

		String ddlName = getDDLName(tableId);
		// AllowVal av = AllowVal.getInstance();
		// String translatedName = av.getTableName(ddlName, allowConn);
		String translatedName = AVManager.getTableName(envSchema, ddlName);
		if (translatedName == null) {
			return ddlName;
		}
		return translatedName.trim();
	}

	private WIPRows getWipTreeData() throws Exception {
		Connection connection = null;
		Statement stmt = null;
		ResultSet rs = null;
		WIPRows finalList = new WIPRows();
		WIPProperties wipProps = WIPProperties.getInstance();

		try {
			Environment environment = EnvironmentManager.getInstance().getEnvironment(envSchema);
			connection = DBConnMgr.getInstance().getConnection(envSchema,
			        DBConnMgr.APPL);
			WIPRow atd = null;
			stmt = connection.createStatement();

			boolean tableZeroSelected = false; // STP TT SPR#600
			boolean tableXASelected = false;
			boolean otherTableSelected = false;
			Vector tableIds = wipFilter.getTableIds();
			if (tableIds != null && !tableIds.isEmpty()) {
				for (int i = 0; i < tableIds.size(); i++) {
					if (((String) tableIds.get(i))
					        .equals(Constants.TABLE_ZERO_ID)) {
						tableZeroSelected = true;
					} else if (((String) tableIds.get(i))
					        .equals(Constants.SUBSET_TABLE_ID)) {
						tableXASelected = true;
					} else {
						otherTableSelected = true;
					}
				}
			}

			boolean projectSelected = false;
			Vector projectNames = wipFilter.getProjectNames();
			if (projectNames != null && !projectNames.isEmpty()) {
				projectSelected = true;
			}

			boolean useridSelected = false;
			Vector changeUserIds = wipFilter.getChangeUserIds();
			if (changeUserIds != null && !changeUserIds.isEmpty()) {
				useridSelected = true;
			}

			if (environment.isCompDesigner() || otherTableSelected || projectSelected || useridSelected) {
				rs = stmt
				        .executeQuery("Select DISTINCT TABLE_ID, SUBSET_NAME, DDLNAME,COMPANY_CODE,PROJECT_NAME,"
				                + "PACKAGE_ID,PRODUCT_PREFIX from "
				                + environment.getApplSchema()
				                + "."
				                + wipProps.getTableName(Constants.COMMON_WIP)
				                + CommonWIPRow.buildWhereSQL(wipFilter));

				while (rs.next()) {
					atd = new CommonWIPRow();
					atd.setTableId(rs.getString(1));
					atd.setSubsetName(rs.getString(2));
					atd.setDdlName(rs.getString(3));
					atd.setCompanyCode(rs.getString(4));
					atd.setProjectName(rs.getString(5));
					atd.setPackageId(rs.getString(6));
					atd.setProductPrefix(rs.getString(7));

					finalList.add(atd);
				}
				Utils.closeResultSet(rs);
			}
			if (!environment.isCompDesigner() && (tableXASelected || projectSelected || useridSelected)) {
				rs = stmt
				        .executeQuery("Select DISTINCT COMPANY_CODE,PROJECT_NAME,PACKAGE_ID,PRODUCT_PREFIX from "
				                + environment.getApplSchema()
				                + "."
				                + wipProps.getTableName(Constants.INDEX_WIP)
				                + IndexWIPRow.buildWhereSQL(wipFilter));
				while (rs.next()) {
					atd = new CommonWIPRow();
					atd.setTableId(Constants.SUBSET_TABLE_ID);
					atd.setSubsetName(null);
					atd.setDdlName(Constants.SUBSET_TABLE_NAME);
					atd.setCompanyCode(rs.getString(1));
					atd.setProjectName(rs.getString(2));
					atd.setPackageId(rs.getString(3));
					atd.setProductPrefix(rs.getString(4));

					finalList.add(atd);
				}
				Utils.closeResultSet(rs);
			}
			if (!environment.isCompDesigner() && (tableZeroSelected || projectSelected || useridSelected)) {
				// refactor plan sql.
				Vector<String> saveTableIds = wipFilter.getTableIds();
				wipFilter.setTableIds(null);
				rs = stmt.executeQuery(new SQLBuilderPLANWIP(wipFilter).buildSelectForChangesOnlyStatement());
				wipFilter.setTableIds(saveTableIds);
				/*
				rs = stmt
				        .executeQuery("Select DISTINCT COMPANY_CODE,PROJECT_NAME,PACKAGE_ID,PRODUCT_PREFIX from "
				                + environment.getApplSchema()
				                + "."
				                + wipProps.getTableName(Constants.PLAN_WIP)
				                + PlanWIPRow.buildWhereSQL(wipFilter));
				*/
				while (rs.next()) {
					atd = new CommonWIPRow();
					atd.setTableId(Constants.TABLE_ZERO_ID);
					atd.setSubsetName(null);
					atd.setDdlName("T000X");
					atd.setCompanyCode(rs.getString(1));
					atd.setProjectName(rs.getString(2));
					atd.setPackageId(rs.getString(3));
					atd.setProductPrefix(rs.getString(4));

					finalList.add(atd);
				}
			}

		
		} finally {

			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(connection);

		}

		return finalList;
	}
}
