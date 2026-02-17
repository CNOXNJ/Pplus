/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.io;


import java.sql.Connection;
import java.sql.ResultSet;

import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.StructureNode;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.tree.IndexMergeAssistent;
import com.csc.fsg.life.pw.web.actions.tree.PlanMergeAssistent;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.avm.PlanNameAssistent;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.HighValueHandler;
import com.csc.fsg.life.pw.web.utils.SqlPW;

/* Modifications: T0103, T0091, T0093, ENH962 , CCCV-E768, WMABASEIXI-4720, WMABASEIXI-4754*/
// ENH962 - check for pointers to invalid tables.  Use new StructureTableCache methods.
// WMABASEIXI-4754 - use structure node id, not level

/**
 * Class PlanValidation
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PlanValidation {

	//private static DBConnMgr dbconn;

	private static Log _log = PWServerLogManager.getLog(PlanValidation.class
	        .getPackage().getName());

	public PlanValidation() {
	}

	public ArrayList<String> validatePlan(Environment environment, String planKey,
	        boolean lockedRows) throws Exception {

		PlanMergeAssistent pma = null;
		IndexMergeAssistent ima = null;
		ArrayList<String> messages = null;
		Connection connection = null;

		long start = SqlPW.logStart("Minimum Plan Structure Validation");

		try {
			_log.debug("Minimum Plan Structure Validation starting...");

			// refactor plan key.
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(new PlanTO(planKey, "|"));
			planCriteria.setEnvironment(environment.getId());
			planCriteria.setViewChanges(true);
			
			connection = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);

			pma = new PlanMergeAssistent(connection, planCriteria);
			ima = new IndexMergeAssistent(connection, planCriteria.toHashMap(), false, "with");

			Vector<Vector<String>> distinctTables = getDistinctPlanTables(connection, planCriteria);

			// T0093 - No pointers is ok.  (plan delete)
			if ( distinctTables != null ) {
				getDistinctTables(connection, planCriteria, distinctTables);
				Map<String, String> tables = new HashMap<String, String>();	
				for (int i = 0; i < distinctTables.size(); i++) {
					Vector<String> temp = distinctTables.elementAt(i);	
					tables.put(temp.firstElement(), temp.elementAt(1));
				}
				List<StructureNode> requiredTables = StructureTableCache.getInstance()
	        		.getRequiredNodes(planCriteria.getProductPrefix(), planCriteria.getPlanType());
				List<StructureNode> validTables = StructureTableCache.getInstance()
	        		.getStructureNodes(planCriteria.getProductPrefix(), planCriteria.getPlanType());
				
				messages = validate(planCriteria, tables, requiredTables, validTables, planKey,
						environment.getId(), connection);
			}
	
		} finally {
	
				if (pma != null) 
					pma.clean(connection);
			
				if (ima != null) 
					ima.clean(connection);
				
				DBConnMgr.getInstance().releaseConnection(connection);
				

		}
		SqlPW.logFinish("Minimum Plan Structure Validation", start);
		return messages;

	}

	private Vector<Vector<String>> getDistinctPlanTables(Connection connection, PlanCriteriaTO planCriteria)
	        throws Exception {

		StringBuffer sql = null;
		Statement stmt = null;
		ResultSet rs = null;
		Vector<Vector<String>> distinctTables = null;

		sql = new StringBuffer();
		

		try {
			sql.append("Select distinct table_ptr_id,"
			        + "table_ptr_subset,table_ptr_var" + " FROM "
			        + " SESSION.MERGEDX ");

		
			stmt = connection.createStatement();
			rs = stmt.executeQuery(sql.toString());

			String parentNodeId = "0"; // direct children of a plan
			// are of level 1.
			Vector<String> temp = null;

			while (rs.next()) {
				if (distinctTables == null) {
					distinctTables = new Vector<Vector<String>>();
				}

				String table_ptr_id = rs.getString(1);
				String table_ptr_subset = rs.getString(2);
				String table_ptr_var = rs.getString(3);
				
				StructureNode sn = StructureTableCache.getInstance().getNode(planCriteria.getProductPrefix(),
						planCriteria.getPlanType(), table_ptr_id, table_ptr_var, parentNodeId);
				
				String key = sn.getNodeId() + Constants.SPIPE + table_ptr_id
				        + Constants.SPIPE + table_ptr_var;

				temp = new Vector<String>();
				temp.add(key);
				temp.add(table_ptr_subset);
				distinctTables.add(temp);
			}
	
		} finally {
			
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}

		return distinctTables;

	}

	private void getDistinctTables(Connection connection, PlanCriteriaTO planCriteria, Vector<Vector<String>> distinctTables)
	        throws Exception {

		for (int i = 0; i < distinctTables.size(); i++) {
			Vector temp = distinctTables.elementAt(i);

			String key = (String) temp.firstElement();

			StringTokenizer stTok = new StringTokenizer(key, "|");
			String nodeId = null;
			String tableId = null;
			String subset = null;
			String variation = null;

			nodeId = stTok.nextElement().toString();
			tableId = stTok.nextElement().toString();
			variation = stTok.nextElement().toString();
			// Fiona!! check with the trims!!
			subset = ((String) temp.elementAt(1)).trim();
			getChildren(connection, planCriteria, nodeId, tableId, subset, distinctTables);

		}

	}

	private void getChildren(Connection connection, PlanCriteriaTO planCriteria,
	        String parentNodeId, String tableId, String subset, Vector<Vector<String>> distinctTables)
	        throws Exception {

		StringBuffer sql = null;
		Statement stmt = null;
		ResultSet rs = null;

		sql = new StringBuffer();
		//String sqlStr = null;

		try {
			sql.append("SELECT DISTINCT "
                + "secondary_table_id, secndry_ptr_subset,secndry_table_var"
                + " FROM " + " SESSION.MERGEDXA " + " WHERE "
                + "primary_table_id = '" + tableId + "' and "
                + "primary_ptr_subset = '" + subset + "'");
		
			stmt = connection.createStatement();
			rs = stmt.executeQuery(sql.toString());
			Vector<String> temp = null;

			while (rs.next()) {

				String childTableId = rs.getString(1);
				// Fiona!! check with the trims!!
				String childSubset = rs.getString(2).trim();
				String childVariation = rs.getString(3);

				StructureNode sn = StructureTableCache.getInstance().getNode(planCriteria.getProductPrefix(),
						planCriteria.getPlanType(), childTableId, childVariation, parentNodeId);
				
				String nodeId = (sn != null) ? sn.getNodeId()+"" : "111111";
				String key = nodeId + Constants.SPIPE + childTableId
				        + Constants.SPIPE + childVariation;

				temp = new Vector<String>();
				temp.add(key);
				temp.add(childSubset);
				if (!distinctTables.contains(temp)) {
					distinctTables.add(temp);
				}

			}
	
		} finally {
		
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}

	}

	private ArrayList<String> validate(PlanCriteriaTO planCriteria, Map<String, String> planTables,
			List<StructureNode> requiredTables, List<StructureNode> validTables,
	        String planKey, String envId, Connection planConn) {

		String planName = getTranslatedPlanName(envId, planKey, planConn);
		ArrayList<String> messages = null;
		
		for ( StructureNode sn : requiredTables ) {
			String variation = (sn.getVariation().trim().length()==0)? " " : sn.getVariation();
			String key = sn.getNodeId() + "|" + sn.getTableId().trim() + "|" + variation;
			if ( !planTables.containsKey(key) ) {
				String tableId = sn.getTableId();
				String tableName = getTranslatedTableName(tableId, envId);
				String ddlName = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr()
		        	.getTableDescriptor(tableId).getDDLName();
		        // WMABASEIXI-4720 - message tweak
				String message = planName + ": " + tableName + " (" + ddlName + ") table is required";
				if (messages == null) {
					messages = new ArrayList<String>();
				}
				messages.add(message);
			}
		}
		
		for ( String key : planTables.keySet() ) {
			IOTokenizer tokens = new IOTokenizer(key, "|");
			String nodeId = tokens.nextToken();
			String tableId = tokens.nextToken();
			String variation = tokens.nextToken();
			
			boolean valid = !nodeId.equals("111111");
			if ( !valid ) {
				String tableName = getTranslatedTableName(tableId, envId);
				String ddlName = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr()
					.getTableDescriptor(tableId).getDDLName();
				String tableDisplay = tableName + " (" + ddlName;
				if ( variation.trim().length() > 0 )
					tableDisplay += " Variation " + variation;
				tableDisplay += ")";
				String message = planName + ": There is an invalid " + tableDisplay + " table in the plan";
				if (messages == null) {
					messages = new ArrayList<String>();
				}
				messages.add(message);
			}
		}
		
		return messages;

	}

	private String getTranslatedTableName(String tableId, String envID) {

		if (tableId != null) {
			String ddlName = EnvironmentManager.getInstance().getEnvironment(envID).getTableDescMgr()
			        .getTableDescriptor(tableId).getDDLName();
			String tableName = AVManager.getTableName(envID, ddlName);

			return ((tableName == null) ? "" : tableName.trim());
		}
		return "";
	}

	private String getTranslatedPlanName(String schema, String planKey,
	        Connection planConn) {

		String pName = null;

		if ((planKey != null) && (!(planKey.trim().equals("")))) {
			// refactor plan key.
			PlanTO plan = new PlanTO(planKey, "|");
			plan.setEnvironment(schema);
			try {
				pName = PlanNameAssistent.getPlanName(plan, planConn);
			} catch (Exception e) {
				pName = "";
			} finally {
				//if (pName == null) {
					pName = plan.getPlanKeyForDisplay(",");
				//} else {
				//	pName = pName + " : " + planKey.replace('|', ' ');
				//}
				pName = HighValueHandler.convertHVToAsterisk(pName, schema);
			}
		}
		return pName;
	}
}
