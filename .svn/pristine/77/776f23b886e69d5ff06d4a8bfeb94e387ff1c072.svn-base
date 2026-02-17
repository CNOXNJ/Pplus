package com.csc.fsg.life.pw.web.actions;

import java.sql.*;
import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.table.MergedDataAssistent;
import com.csc.fsg.life.pw.web.actions.tree.IndexMergeAssistent;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.TransactionAssistent;

/* Modifications: T0103, T0091, T0093, ENH959, ENH961, V-E867, WMABASEIXI-4941 */
// T0093 - use IndexWIPAssistant for index row operations
// ENH959 - return statistics
// ENH961 - show progress, use InfoException

public class DeleteOrphanSubsetAction extends BaseAction {
	private static Log _log = PWServerLogManager.getLog(DeleteOrphanSubsetAction.class
	        .getPackage().getName());

	private int packetSize = 32000;
	
	private int numDeletedSourceRows = 0;
	private int numDeletedWIPRows = 0;
	private int numLevel1Deleted = 0;

	private int numOrphanChildren = 0;

    private PWTask task = null;

    public void process(IRequest reqObj, IResponse out) throws Exception {

		Connection wipConn = null;
		WIPRows wipRows = new WIPRows();

		task = new PWTask(out);

		HashMap req = reqObj.getRequest();
		String envId = getRequestParam(req, "environment");
		String projectName = getRequestParam(req, "project_name");
		TransactionAssistent ta = null;
		
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		packetSize = environment.getProps().getPacketSize();
		
		try {

			wipConn = DBConnMgr.getInstance().getConnection(envId, DBConnMgr.APPL);
			//wipConn.setAutoCommit(false);
			ta = new TransactionAssistent(envId, projectName, wipConn);
			prepareCommonWIPRows(wipConn, req, wipRows);
			if(!environment.isCompDesigner()){
				handleLevelOneOrphans(wipRows, wipConn, req);
				handleNextLevelOrphans(wipRows, wipConn, req);
			}

			task.setStatus(90, "Saving to the WIP");
			if ( wipRows.size() > 0 )
				wipRows.saveToWIPAsBatch(wipConn);
			StringBuffer msg = new StringBuffer("The orphan subset(s) deletion was successful.\n");
			if ( numDeletedSourceRows > 0 )
				msg.append("\nInserted " + numDeletedSourceRows + " table subset row delete(s) into the WIP");
			if ( numDeletedWIPRows > 0 )
				msg.append("\nDeleted " + numDeletedWIPRows + " table subset row(s) from the WIP");
			if ( numOrphanChildren > 0 )
				msg.append("\nCreated " + numOrphanChildren + " new orphan subset(s) in the WIP");
			task.succeeded(msg.toString());
		} catch (InfoException e) {
			if ( wipConn != null ) {
				if (ta!=null)
					ta.rollbackTransaction();
			}
			_log.error(e.getMessage());
			task.failed(e.getMessage());
		} catch ( Exception ex ) {
			if ( wipConn != null ) {
				//wipConn.rollback();
				if (ta!=null)
					ta.rollbackTransaction();
			}
			_log.error("", ex);
			task.failed(ex);
		} finally {
			if ( wipConn != null ) {
				//wipConn.commit();
				if (ta!=null)
					ta.commitTransaction();
			}
			WIPRows.destroy(wipRows);
			DBConnMgr.getInstance().releaseConnection(wipConn);
		}
	}

	// SPR 6442 - rewrite to handle large subsets
	private void prepareCommonWIPRows(Connection wipConn, HashMap req,
			WIPRows wipRows) throws Exception {

		String envId = getRequestParam(req, "environment");
		String company = getRequestParam(req, "company");
		String productPrefix = getRequestParam(req, "prd_prefix");
		String projectName = getRequestParam(req, "project_name");
		String userId = getRequestParam(req, "user_id");

		PlanCriteriaTO plan = new PlanCriteriaTO();
		plan.setEnvironment(envId);
		plan.setCompanyCode(company);
		plan.setProductPrefix(productPrefix);
		plan.setProjectName(projectName);
		plan.setUserName(userId);
		
		Environment environment = EnvironmentManager.getInstance()
				.getEnvironment(envId);
		task.setStatus(1, "Reading table data");
		MergedDataAssistent mda = new MergedDataAssistent();

		String nodeInfo = getRequestParam(req, "nodeInfo");
		String[] nodes = nodeInfo.split("\n");

		int nodePercent = 30 / nodes.length;
		for (int i=0; i < nodes.length; i++) {
			String node = nodes[i];
			String[] idSubset = node.split("\t");

			String tableId = idSubset[0];
			String subset = idSubset[1];

			TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(tableId);
			
			// TT wmA SPR 6473
			_log.info("User " + userId + " is deleting orphan: <" + envId + "|"
					+ company + "|" + productPrefix + "|" + tableId + "|" + subset + ">");
			
			plan.setTablePtrId(tableId);
			plan.setTablePtrSubset(subset);
			
			int numDeleted = handleWipRows(wipConn, plan, wipRows, td);
			if ( numDeleted > 0 ) {
				task.setStatus((i * nodePercent) + (int)(nodePercent*0.5),
						"Deleted " + numDeleted + " WIP rows for " + td.getDDLName() + "~" + subset);
			}
			numDeleted = handleSourceRows(wipConn, plan, wipRows, td);
			if ( numDeleted > 0 ) {
				task.setStatus((i * nodePercent) + (int)(nodePercent*0.9),
						"Inserted " + numDeleted + " source row delete(s) for " + td.getDDLName() + "~" + subset);
			}
		}
	}
	
	// SPR 6442
	private int handleSourceRows(Connection wipConn, PlanCriteriaTO plan, WIPRows wipRows, TableDescriptor tdesc) throws Exception {
		
		Connection brConn = null;
		Statement stmt = null;
		ResultSet rs =null;
		
		int numDeletedRows = 0;
		try{
			String sql = MergedDataAssistent.getSourceSQL(plan);
						
			brConn= DBConnMgr.getInstance().getConnection(plan.getEnvironment(), DBConnMgr.BUSINESS_RULES);
			stmt = brConn.createStatement();
			rs = stmt.executeQuery(sql.toString());
			Vector<ColumnDescriptor> columnDescriptors = tdesc.getColumnDescriptors();
			
			while (rs.next())
			{
				Row row = tdesc.getNewRowObject();
				row.setTableDescriptor(tdesc);
				row.setEnvId(plan.getEnvironment());
				
				for (int i = 0; i < columnDescriptors.size(); i++) {
					ColumnDescriptor cd = columnDescriptors.get(i);
					cd.hydrateFrom(rs, row, plan.getEnvironment());
				}
				
				String key = row.buildKey();
				String data = row.buildData();
				CommonWIPRow cWipRow = createCommonWIPRow(plan.getEnvironment(),
						plan.getCompanyCode(), plan.getProductPrefix(),
						plan.getTablePtrId(), plan.getTablePtrSubset(),
						tdesc.getDDLName(),	plan.getProjectName(),
						plan.getUserName(), key, data);
				
				wipRows.add(cWipRow);
				numDeletedRows++;
				if ( wipRows.size() >= packetSize ) {
					wipRows.saveToWIPAsBatch(wipConn);
					wipRows.clear();
				}
			}
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(brConn);
		}
		numDeletedSourceRows += numDeletedRows;
		return numDeletedRows;
	}
		
	// SPR 6442
	private int handleWipRows(Connection wipConn, PlanCriteriaTO plan, WIPRows wipRows, TableDescriptor tdesc) throws Exception {
		
		Statement stmt = null;
		ResultSet rs =null;
		int numDeletedRows = 0;
		try{
			String sql = MergedDataAssistent.getWipSQL(plan);
			
			stmt = wipConn.createStatement();
			rs = stmt.executeQuery(sql.toString());
			
			while (rs.next())
			{
				CommonWIPRow wipRow = (CommonWIPRow) WIPRowFactory.createCommonWIPRow(rs, WIPProperties.getInstance());
				if (!wipRow.getProjectName().trim().equals(plan.getProjectName().trim())) {
					throw new InfoException(plan.getTablePtrId() + " subset " + plan.getTablePtrSubset()
							+ " cannot be deleted because it has existing "
							+ "WIP changes under project " + wipRow.getProjectName().trim() + ".");
				}
				wipRow.setWipActionAttrMask(Constants.TABLE_ATTR_DELETE);
				wipRows.add(wipRow);
				numDeletedRows++;
				if ( wipRows.size() >= packetSize ) {
					wipRows.saveToWIPAsBatch(wipConn);
					wipRows.clear();
				}
			}
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
		numDeletedWIPRows += numDeletedRows;
		return numDeletedRows;
	}

	private void handleLevelOneOrphans(WIPRows wipRows, Connection wipConn,	HashMap req) throws Exception {

		String envId = getRequestParam(req, "environment");
		String company = getRequestParam(req, "company");
		String productPrefix = getRequestParam(req, "prd_prefix");
		String projectName = getRequestParam(req, "project_name");
		String userId = getRequestParam(req, "user_id");
		String nodeInfo = getRequestParam(req, "nodeInfo");
		String[] nodes = nodeInfo.split("\n");

		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		
		task.setStatus(35, "Deleting Level 1 orphan subset(s) from Subset Index Table T000XA");
		IndexWIPAssistant iwa = new IndexWIPAssistant(envId, company, productPrefix,
				projectName, userId, wipConn);

		// TT wmA SPR 6192 - Don't try to delete orphan more than once
		// (can happen with same subset, different variations)
		Set<String> uniqueCombos = new HashSet<String>();
		for (String node : nodes) {
			
			// T0103 - use IOTokenizaer to split string
			IOTokenizer idSubset = new IOTokenizer(node, "\t");
			String tableId = idSubset.nextToken();
			String subset = idSubset.nextToken();
			String var = idSubset.nextToken();
						
			uniqueCombos.add(tableId+"\t"+subset);
			/*
			// V1 SPR 69 - handle orphan subset in WIP- Only INSERT operation can exist in WIP for a Orphan Subset getting deleted
			List indexWipRows = PointerAssistant.getOrphanIndexWIPRows(wipConn, environment.getId(), company, productPrefix, tableId, subset);
			if (indexWipRows.size()>0){ //If exists cancel the insert by removing the wip row
				Iterator it = indexWipRows.iterator();
				while ( it.hasNext() ) {
					IndexWIPRow wipRow = (IndexWIPRow) it.next(); //always an inserted row
					if ( !wipRow.getProjectName().trim().equals(projectName.trim()) ) {
						throw new InfoException(tableId + " subset " + subset.trim() + " cannot be deleted because it has existing WIP changes under another project.");
					}
					wipRow.setWipActionAttrMask(Constants.TABLE_ATTR_DELETE);
					wipRows.add(wipRow);
				}
			}else{
				IndexWIPRow indexRow = createIndexRow(envId, company, productPrefix, "", "", tableId, subset,
						"", projectName, userId,Constants.DELETE_OPERATION);
				wipRows.add(indexRow);
			}
			*/
		}
		
		for ( String tokens : uniqueCombos ) {			
			IOTokenizer combos = new IOTokenizer(tokens, "\t");
			String tableId = combos.nextToken();
			String subset = combos.nextToken();
			WIPRows tempRows = iwa.deleteOrphan(tableId, subset);
			wipRows.addAll(tempRows);
			numLevel1Deleted++;
		}
		task.setStatus(50, "Deleted " + numLevel1Deleted + " Level 1 orphan subset(s) from Subset Index Table T000XA");
	}
	
	private void handleNextLevelOrphans(WIPRows wipRows, Connection wipConn,
			HashMap req) throws Exception {

		IndexMergeAssistent ima = null;

		try {

			HashMap<String, String> treeKey = new HashMap<String, String>(3);
			treeKey.put("schema", getRequestParam(req, "environment"));
			treeKey.put("company_code", getRequestParam(req, "company"));
			treeKey.put("product_prefix", getRequestParam(req, "prd_prefix"));

			task.setStatus(55, "Searching for orphan children subset(s)");
			ima = new IndexMergeAssistent(wipConn, treeKey, false, "with");

			HashMap<String, List<String>> map = prepareParentChildMap(req, wipConn);
			task.setStatus(60, "Found " + map.keySet().size() + " possible orphan children subset(s)");
			//printMap(map);
			processParentChildMap(req, wipConn, map, wipRows);
			
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		} finally {
			if (ima != null)
				ima.clean(wipConn);

		}
	}

//	private void printMap(HashMap map) {
//		Iterator iter = map.keySet().iterator();
//		while (iter.hasNext()) {
//			String key = (String) iter.next();
//			ArrayList parents = (ArrayList) map.get(key);
//			StringBuffer sb = new StringBuffer();
//			for (int i = 0; i < parents.size(); i++) 
//				sb.append(parents.get(i)).append("\t");
//			System.out.println(key +"\t"+sb.toString());
//		}
//	}

	private HashMap<String, List<String>> prepareParentChildMap(HashMap req, Connection wipConn)
			throws Exception {

		HashMap<String, List<String>> map = new HashMap<String, List<String>>();

		PreparedStatement ps = null;
		ResultSet rs = null;

		try {

			ps = wipConn.prepareStatement("SELECT * FROM SESSION.MERGEDXA WHERE PRIMARY_TABLE_ID = ? AND PRIMARY_PTR_SUBSET = ? ");

			String nodeInfo = getRequestParam(req, "nodeInfo");
			String[] nodes = nodeInfo.split("\n");

			for (String node : nodes) {

				String[] idSubset = node.split("\t");
				String tableId = idSubset[0];
				String subset = idSubset[1];

				ps.setString(1, tableId.trim());
				ps.setString(2, subset.trim());

				rs = ps.executeQuery();
				while (rs.next()) {

					String secTableId = rs.getString("SECONDARY_TABLE_ID");
					String secSubset = rs.getString("SECNDRY_PTR_SUBSET");
					String secVar = rs.getString("SECNDRY_TABLE_VAR");

					String key = secTableId.trim() + "-" + secSubset.trim() + "-" + secVar.trim();
					String value = tableId.trim() + "-" + subset.trim();

					List<String> list = map.get(key);
					if (list == null)
						list = new ArrayList<String>();
					list.add(value);
					map.put(key, list);
				}
				Utils.closeResultSet(rs);
			}

		} finally {
			Utils.closeResultSet(rs);
			Utils.closePreparedStatement(ps);
		}
		return map;

	}

	private void processParentChildMap(HashMap req, Connection wipConn,
			HashMap<String, List<String>> map, WIPRows wipRows) throws Exception {

		Statement ps = null;
		ResultSet rs = null;

		try {

			Set<String> orphansToCreate = new HashSet<String>();
			String envId = getRequestParam(req, "environment");
			String company = getRequestParam(req, "company");
			String productPrefix = getRequestParam(req, "prd_prefix");
			String projectName = getRequestParam(req, "project_name");
			String userId = getRequestParam(req, "user_id");

			ps = wipConn.createStatement();

			Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);

			IndexWIPAssistant iwa = new IndexWIPAssistant(envId, company, productPrefix,
					projectName, userId, wipConn);

			Iterator<String> iter = map.keySet().iterator();
			int numChildren = map.keySet().size();
			int childNum = 0;
			while (iter.hasNext()) {

				String key = iter.next();
				List<String> parents = map.get(key);

				String[] keySplit = key.split("-");
				String secTableId = keySplit[0];
				String secSubset = keySplit[1];
				String secVar = (keySplit.length > 2) ? keySplit[2] : " ";

				StringBuffer parentIdBuffer = new StringBuffer();
				StringBuffer parentSubsetBuffer = new StringBuffer();

				for (int i = 0; i < parents.size(); i++) {

					String val = parents.get(i);
					String[] valSplit = val.split("-");

					String primTableId = valSplit[0];
					String primSubset = valSplit[1];

					parentIdBuffer.append(" '" + primTableId.trim() + "' ");
					if (i != (parents.size() - 1))
						parentIdBuffer.append(", ");

					parentSubsetBuffer.append(" '" + primSubset.trim() + "' ");
					if (i != (parents.size() - 1))
						parentSubsetBuffer.append(", ");

				}

				String sql = " SELECT * FROM SESSION.MERGEDXA WHERE SECONDARY_TABLE_ID = '"
						+ secTableId
						+ "' AND SECNDRY_PTR_SUBSET = '"
						+ secSubset
						+ "' AND  ( PRIMARY_TABLE_ID NOT IN ("
						+ parentIdBuffer
						+ ") OR PRIMARY_PTR_SUBSET NOT IN ("
						+ parentSubsetBuffer + ") )";

				TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(secTableId);
				task.setStatus(60 + (int)((childNum/(double)numChildren)*30.0),
						"Checking subset " + td.getDDLName() + "~" + secSubset);
				rs = ps.executeQuery(sql);
				boolean isShared = rs.next();

				// V-E867 - delete child relationship even if subset shared	
					for (int i = 0; i < parents.size(); i++) {

						String val = (String) parents.get(i);
						String[] valSplit = val.split("-");

						String primTableId = valSplit[0];
						String primSubset = valSplit[1];
								
						WIPRows tempRows = iwa.deleteRelationship(primTableId, primSubset,
								secTableId, secSubset, secVar);
						wipRows.addAll(tempRows);			
					}
				if (!isShared) {
					// only delete orphan once even if many variations
					orphansToCreate.add(secTableId + "-" + secSubset);
					task.setStatus(60 + (int)((childNum/(double)numChildren)*30.0),
							"    Creating orphan subset " + td.getDDLName() + "~" + secSubset);
				}

				Utils.closeResultSet(rs);
				childNum++;
			}

			Iterator<String> it = orphansToCreate.iterator();
			while ( it.hasNext() ) {
				String key = it.next();
				String[] tokens = key.split("-");
				String tableId = tokens[0];
				String subset = tokens[1];
				// TT wmA SPR 6562 - create orphan
				WIPRows tempRows = iwa.createOrphan(tableId, subset);
				wipRows.addAll(tempRows);
				numOrphanChildren++;
				/*
				IndexWIPRow indexRow = createIndexRow(envId, company,
						productPrefix, "", "", tableId, subset, "",
						projectName, userId,Constants.INSERT_OPERATION);
		
				wipRows.add(indexRow);
				*/
			}
			
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(ps);
		}
	}
	
	private CommonWIPRow createCommonWIPRow(String envId, String company,
			String productPrefix, String tableId, String subset,
			String ddlname, String projectName, String userId, String key,
			String data) {
		CommonWIPRow cWipRow = (CommonWIPRow) WIPRowFactory
				.createWIPRowOfType(Constants.COMMON_WIP);
		cWipRow.setAttrMask("0");
		cWipRow.setEnvironment(envId);
		cWipRow.setCompanyCode(company);
		cWipRow.setProductPrefix(productPrefix);
		cWipRow.setDdlName(ddlname);
		cWipRow.setTableId(tableId);
		cWipRow.setSubsetName(subset);
		cWipRow.setProjectName(projectName);
		cWipRow.setChangeUserId(userId.toUpperCase());
		cWipRow.setOperation("DELETE");
		cWipRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
		cWipRow.setOldConcatKey(key);
		cWipRow.setOldData(data);
		cWipRow.setNewConcatKey(key);
		cWipRow.setNewData(data);
		return cWipRow;
	}

}
