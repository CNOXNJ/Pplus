package com.csc.fsg.life.pw.web.actions.clone;

import java.sql.*;
import java.util.*;

import com.csc.fsg.life.pw.common.StructureNode;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.actions.tree.*;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.StructureTableCache;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderMERGEDX;

/* Modifications: ENH761, T0103, T0091, ENH961, WMABASEIXI-4720, WMABASEIXI-4754 */
// WMABASEIXI-4720 - pass planCriteria to addIndexPointers, set viewChanges and projects properly in preparePlanTree
// WMABASEIXI-4754 - add node structure ids

public class TreeCreator {

	public static Node prepareTree(CloneParams params, Connection conn)
	        throws Exception {

		if (params.isSubsetClone())
			return TreeCreator.prepareSubsetTree(params, conn);
		else
			return TreeCreator.preparePlanTree(params, conn);
	}

	private static Node preparePlanTree(CloneParams params, Connection conn)
	        throws Exception {

		PlanRowTO planRowOld = params.getPlanRowOld();
		Node root = new Node("@plan-"+planRowOld.getPlanCode(), "@plan", "@plan");
		// TT wmA SPR 6408 - set view changes in plan criteria
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(planRowOld);
		planCriteria.setViewChanges(true);
		addPlanPointers(planCriteria, conn, root);
		// ENH961 - don't add children unless they're needed
		if ( params.isCloneAcrossCompREnv() || params.isAllNewSubsets()
				|| (params.getChangedTables().size() > 0) ) {
			addIndexPointers(conn,root,planCriteria);
		}
		return root;
	}

	private static Node prepareSubsetTree(CloneParams params, Connection conn)
	        throws Exception {

		PlanRowTO planRowOld = params.getPlanRowOld();
		PlanRowTO planRowNew = params.getPlanRowNew();
		Node root = new Node("@subset"+planRowOld.getTablePtrId()+"-"+planRowOld.getTablePtrSubset(), "@subset", "@subset");
		root.add(planRowOld.getTablePtrId(),planRowOld.getTablePtrSubset(),planRowNew.getTablePtrVar());
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(planRowOld);
		planCriteria.setViewChanges(true);
		if(!EnvironmentManager.getInstance().getEnvironment(planRowOld.getEnvironment()).isCompDesigner())
		addIndexPointers(conn,root,planCriteria);
		return root;
	}

	private static void addPlanPointers(PlanCriteriaTO planCriteria,Connection conn,Node root) throws Exception, SQLException {
		PlanMergeAssistent pma = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		try 
		{
			pma = new PlanMergeAssistent(conn, planCriteria);
			String sql = new SQLBuilderMERGEDX(planCriteria.getEnvironment()).buildSelectAllTablePtrsStatement();
			ps = conn.prepareStatement(sql);

			rs = ps.executeQuery();
			String tablePtrId, tablePtrVar, tablePtrSubset;
			while (rs.next()) {
				tablePtrId = rs.getString(1);
				tablePtrVar = rs.getString(2);
				tablePtrSubset = rs.getString(3);
				Node node = root.add(tablePtrId, tablePtrSubset, tablePtrVar);
				
				String parentNodeId = "0"; // direct children of a plan
				StructureNode sn = StructureTableCache.getInstance().getNode(planCriteria.getProductPrefix(),
						planCriteria.getPlanType(), tablePtrId, tablePtrVar, parentNodeId);
				String structId = (sn == null) ? "111111" : sn.getNodeId() + "";
				node.setNodeStructId(structId);
			}

		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			if (pma != null) 
				pma.clean(conn);
		}
	}

	private static void addIndexPointers(Connection conn, Node root, PlanCriteriaTO planCriteria) throws Exception {

		IndexMergeAssistent ima = null;
		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			HashMap<String, String> treeKey = new HashMap<String, String>(3);
			treeKey.put("schema", planCriteria.getEnvironment());
			treeKey.put("company_code", planCriteria.getCompanyCode());
			treeKey.put("product_prefix", planCriteria.getProductPrefix());

			ima = new IndexMergeAssistent(conn, treeKey, false, (planCriteria.isViewChanges()) ? "with" : "without");
			StringBuffer query = new StringBuffer();
			query
			        .append("Select SECONDARY_TABLE_ID , SECNDRY_PTR_SUBSET , SECNDRY_TABLE_VAR  from SESSION.MERGEDXA");
			query
			        .append(" WHERE PRIMARY_TABLE_ID = ? AND PRIMARY_PTR_SUBSET = ? ");

			ps = conn.prepareStatement(query.toString());
			processPointers(ps, root, planCriteria);

		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
			if (ima != null)
				ima.clean(conn);
		}
	}

	private static void processPointers(PreparedStatement ps, Node node, PlanCriteriaTO planCriteria)
	        throws Exception {
		Iterator<Node> children = node.getChildren().iterator();
		while (children.hasNext()) {
			Node childNode = children.next();
			addPointers(childNode, planCriteria, ps);
			processPointers(ps, childNode, planCriteria);
		}
	}

	private static void addPointers(Node node, PlanCriteriaTO planCriteria, PreparedStatement ps)
	        throws Exception {
		ResultSet rs = null;
		try {
			ps.setString(1, node.getNodeId());
			ps.setString(2, node.getOldSubset());
			rs = ps.executeQuery();

			while (rs.next()) {
				String tableId = rs.getString(1);
				String tableSubset = rs.getString(2);
				String tablevariation = rs.getString(3);
				// V1 SPR 99 - default newSubset to oldSubset
				Node child = new Node(tableId, tableSubset, tablevariation);
				child.setNewSubset(tableSubset);
				
				StructureNode sn = StructureTableCache.getInstance().getNode(planCriteria.getProductPrefix(),
						planCriteria.getPlanType(), tableId, tablevariation, node.getNodeStructId());
				String structId = (sn == null) ? "111111" : sn.getNodeId() + "";
				child.setNodeStructId(structId);

				node.add(child);
			}
		} finally {
			Utils.closeResultSet(rs);
		}
	}
	
	public static Node preparePlanTree(CloneParams params, Connection conn, List<String> projects)   throws Exception {
		PlanRowTO planRowOld = params.getPlanRowOld();
		Node root = new Node("@plan-"+planRowOld.getPlanCode(), "@plan", "@plan");
		// TT wmA SPR 6408 - set view changes in plan criteria
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(planRowOld);
		if ( projects != null && projects.size() > 0 ) {
			planCriteria.setProjects(projects);
			planCriteria.setViewChanges(true);
		} else {
			planCriteria.setViewChanges(false);
		}
		addPlanPointers(planCriteria, conn, root);
		addIndexPointers(conn,root,planCriteria);
		return root;
	}

}
