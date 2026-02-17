
package com.csc.fsg.life.pw.web.environment;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Vector;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.stream.WhereUsedStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.actions.tree.IndexMergeAssistent;
import com.csc.fsg.life.pw.web.actions.tree.PlanMergeAssistent;
import com.csc.fsg.life.pw.web.io.Row;
import com.csc.fsg.life.pw.web.io.TableDescriptor;
import com.csc.fsg.life.pw.web.io.TableDescriptorManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: ENH761, CCCV-E199, T0103, T0091 */

public class WhereUsedAssistent {

	private Environment environment = null;
	private boolean createIndexMerge = true;
	private boolean createPlanMerge = true;
	
	public WhereUsedAssistent(Environment env){
		this(env, true, true);
	}
	
	public WhereUsedAssistent(Environment env, boolean createIndexMerge, boolean createPlanMerge){
		environment = env;
		this.createIndexMerge = createIndexMerge;
		this.createPlanMerge = createPlanMerge;
	}
	
	/*
	public Vector whereUsed(String companyCode, String tableId,
	        String tableSubset, String productPrefix, String changes,
	        boolean sharedSubsets) throws Exception {

		Vector vectorPlanRows = null;

		HashMap treeKey = new HashMap(3);
		String planKey = companyCode + "|" + productPrefix + "|" + tableId
		        + "|" + tableSubset + "|" + "N";

		fillKey(treeKey, companyCode, productPrefix);

		Vector tempVector = new Vector();

		tempVector.add(planKey);
		vectorPlanRows = walkIndexTree(treeKey, changes, companyCode,
		        productPrefix, tableId, tableSubset, tempVector, sharedSubsets);

		return vectorPlanRows;

	}

	private void fillKey(HashMap treeKey, String companyCode,
	        String productPrefix) {

		treeKey.put("schema", environment.getId().trim());
		treeKey.put("company_code", companyCode.trim());
		treeKey.put("product_prefix", productPrefix.trim());
	}

	private void mergePlanTable(Connection conn, String planKey,
	        HashMap whereUsedHashMap) throws Exception {

		ResultSet rs = null;
		Statement stmt = null;
		StringBuffer sql = new StringBuffer();
		String sqlStr = null;
		String companyCode = null;
		String productPrefix = null;
		String tableId = null;
		String tableSubset = null;
		String processedInd = null;
		StringTokenizer lineTokenizer = null;

		lineTokenizer = new StringTokenizer(planKey, "|");
		String nxtToken = lineTokenizer.nextToken();

		companyCode = nxtToken;
		nxtToken = lineTokenizer.nextToken();
		productPrefix = nxtToken;
		nxtToken = lineTokenizer.nextToken();
		tableId = nxtToken;
		nxtToken = lineTokenizer.nextToken();
		tableSubset = nxtToken;
		nxtToken = lineTokenizer.nextToken();
		processedInd = nxtToken;

		try {

			sql.append("SELECT DISTINCT COMPANY_CODE,PRODUCT_PREFIX,PRODUCT_SUFFIX,PLAN_CODE,ISSUE_STATE ," +
					"LINE_OF_BUSINESS,EFFECTIVE_DATE,PLAN_TYPE,TABLE_PTR_ID,TABLE_PTR_SUBSET,TABLE_PTR_VAR ");
			sql.append("FROM SESSION.MERGEDX");
			sql.append(" WHERE ");
			sql.append("table_ptr_id ='" + tableId + "' and ");
			sql.append("table_ptr_subset ='" + tableSubset + "'");
			sqlStr = sql.toString();
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sqlStr);

			if (rs != null) {
				toPlanVector(rs, whereUsedHashMap);
			}
		} catch (SQLException e) {
			throw WrapperException.wrap(e, e.getMessage());
		} catch (Exception e) {
			throw e;
		} finally {
		
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);

		}
	}

	private void toPlanVector(ResultSet rs, HashMap whereUsedHashMap)
	        throws Exception {

		if (rs != null) 
		{
			Vector columndescriptors = environment.getTableDescMgr().getTableDescriptor(Constants.TABLE_ZERO_ID).getColumnDescriptors();
			int size = columndescriptors.size();
			StringBuffer returnValue = null;
			String columnValue = null;
			PlanRow row = null;

			while (rs.next()) {
				try {
					row = (PlanRow) new RowManager(environment
					        .getId())
					        .getBlankRow(Constants.TABLE_ZERO_ID);
					StringBuffer sb = new StringBuffer();

					for (int count = 0; count < size; count++) {
						ColumnDescriptor cd = (ColumnDescriptor) columndescriptors
						        .get(count);

						switch (count) {

							case 0:
								columnValue = rs.getString("COMPANY_CODE");
								break;
							case 1:
								columnValue = rs.getString("PRODUCT_PREFIX");
								break;
							case 2:
								columnValue = rs.getString("PRODUCT_SUFFIX");
								break;
							case 3:
								columnValue = rs.getString("PLAN_CODE");
								break;
							case 4:
								columnValue = rs.getString("ISSUE_STATE");
								break;
							case 5:
								columnValue = rs.getString("LINE_OF_BUSINESS");
								break;
							case 6:
								columnValue = rs.getString("EFFECTIVE_DATE");
								break;
							case 7:
								columnValue = rs.getString("PLAN_TYPE");
								break;
							case 8:
								columnValue = rs.getString("TABLE_PTR_ID");
								break;
							case 9:
								columnValue = rs.getString("TABLE_PTR_VAR");
								break;
							case 10:
								columnValue = rs.getString("TABLE_PTR_SUBSET");
								break;
						}

						returnValue = new StringBuffer();

						int originalColumnLength = cd
						        .getColumnSize();
						int apendType = UtilMethods.getAppendType(cd
						        .getDataType());

						if (apendType == UtilMethods.APPEND_ZEROS) {
							UtilMethods.appendLeadingZeros(returnValue,
							        columnValue, originalColumnLength);
						} else {
							UtilMethods.appendTrailingSpaces(returnValue,
							        columnValue, originalColumnLength);
						}
						sb.append(returnValue.toString());
						returnValue = null;

					}
					row.setColumns(sb.toString());
					sb = null;
					String planKey = rs.getString("COMPANY_CODE").trim()
					        + rs.getString("PRODUCT_PREFIX").trim()
					        + rs.getString("PRODUCT_SUFFIX").trim()
					        + rs.getString("PLAN_CODE").trim()
					        + rs.getString("ISSUE_STATE").trim()
					        + rs.getString("LINE_OF_BUSINESS").trim()
					        + rs.getString("EFFECTIVE_DATE").trim()
					        + rs.getString("PLAN_TYPE").trim();

					if (!whereUsedHashMap.containsKey(planKey)) {
						if (whereUsedHashMap.put(planKey, row) != null) {
							throw new Exception("An object was bounced"
							        + planKey);
						}
					}

				} catch (Exception e) {
					throw WrapperException.wrap(e);
				}
			}
		}
	}



	private Vector walkIndexTree(HashMap treeKey, String changes,
	        String companyCode, String productPrefix, String tableId,
	        String tableSubset, Vector tempVector, boolean sharedSubsets)
	        throws Exception {

		Vector planRows = new Vector();

		HashMap whereUsedHashMap = new HashMap();
		Iterator keyIter = null;

		Connection conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
		PlanMergeAssistent pma = new PlanMergeAssistent(conn, treeKey, false,
		        changes);
		IndexMergeAssistent ima = new IndexMergeAssistent(conn, treeKey, false,
		        changes);

		try {

			int currentSize = tempVector.size();

			for (int i = 0; i < currentSize; i++) {
				String planKey = (String) tempVector.get(i);

				mergeIndexTable(conn, planKey, tempVector, i);
				currentSize = tempVector.size();
			}
			for (int i = 0; i < tempVector.size(); i++) {
				String planKey = (String) tempVector.get(i);

				mergePlanTable(conn, planKey, whereUsedHashMap);
			}

			keyIter = whereUsedHashMap.keySet().iterator();
			while (keyIter.hasNext()) {
				String planKey = (String) keyIter.next();
				PlanRow planRow = (PlanRow) whereUsedHashMap.get(planKey);

				planRows.addElement(planRow);
				if (sharedSubsets) {
					if (planRows.size() > 1) {
						throw new Exception(Constants.SHARED_SUBSET_MSG);
					}
				}
			}

		} catch (Exception e) {
			throw e;
		} finally {
			try {
				if (ima != null) {
					ima.clean(conn);
				}
				if (pma != null) {
					pma.clean(conn);
				}
				if (conn != null) {
					DBConnMgr.getInstance().releaseConnection(conn);
				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		return planRows;
	}

	private void mergeIndexTable(Connection conn, String planKey,
	        Vector tempVector, int index) throws Exception {

		ResultSet rs = null;
		Statement stmt = null;

		StringBuffer sql = new StringBuffer();
		String sqlStr = null;
		String companyCode = null;
		String productPrefix = null;
		String tableId = null;
		String tableSubset = null;
		String processedInd = null;

		StringTokenizer lineTokenizer = null;

		lineTokenizer = new StringTokenizer(planKey, "|");
		String nxtToken = lineTokenizer.nextToken();

		companyCode = nxtToken;
		nxtToken = lineTokenizer.nextToken();
		productPrefix = nxtToken;
		nxtToken = lineTokenizer.nextToken();
		tableId = nxtToken;
		nxtToken = lineTokenizer.nextToken();
		tableSubset = nxtToken;
		nxtToken = lineTokenizer.nextToken();
		processedInd = nxtToken;

		boolean keyFound = false;

		for (int j = 0; j < tempVector.size(); j++) {
			String compareKey = (String) tempVector.get(j);

			if (compareKey.equals(planKey)) {
				if (processedInd.equals("Y")) {
					keyFound = true;
				}

				break;
			}
		}

		if (!keyFound) {
			try {

				sql.append("SELECT DISTINCT COMPANY_CODE,PRODUCT_PREFIX,"
				        + "primary_table_id, " + "primary_ptr_subset, "
				        + "secondary_table_id, " + "secndry_ptr_subset, "
				        + "secndry_table_var " + " FROM ");
				sql.append(" SESSION.MERGEDXA ");
				sql.append(" WHERE ");
				sql.append("LENGTH(LTRIM(primary_table_id)) <> 0 and ");
				sql.append("LENGTH(LTRIM(primary_ptr_subset)) <> 0 and ");
				sql.append("secondary_table_id ='" + tableId + "' and ");
				sql.append("secndry_ptr_subset = '" + tableSubset + "'");
				sqlStr = sql.toString();
				stmt = conn.createStatement();
				rs = stmt.executeQuery(sqlStr);

				if (rs != null) {
					String pKey = (String) tempVector.get(index);
					updatePlanKey(pKey);

					toIndexVector(rs, tempVector);

				}

			} catch (SQLException e) {
				throw WrapperException.wrap(e, e.getMessage());
			} catch (Exception e) {
				throw WrapperException.wrap(e, e.getMessage());
			} finally {
				Utils.closeResultSet(rs);
				Utils.closeStatement(stmt);
			}
		}
	}

	private String updatePlanKey(String planKey) {

		String companyCode = null;
		String productPrefix = null;
		String tableId = null;
		String tableSubset = null;
		String processedInd = null;
		StringTokenizer lineTokenizer = null;

		lineTokenizer = new StringTokenizer(planKey, "|");
		String nxtToken = lineTokenizer.nextToken();

		companyCode = nxtToken;
		nxtToken = lineTokenizer.nextToken();
		productPrefix = nxtToken;
		nxtToken = lineTokenizer.nextToken();
		tableId = nxtToken;
		nxtToken = lineTokenizer.nextToken();
		tableSubset = nxtToken;
		nxtToken = lineTokenizer.nextToken();
		processedInd = nxtToken;

		planKey = companyCode + "|" + productPrefix + "|" + tableId + "|"
		        + tableSubset + "|" + "Y";

		return planKey;
	}

	private void toIndexVector(ResultSet rs, Vector tempVector)
	        throws Exception {

		if (rs != null) {
			Vector columndescriptors = environment.getTableDescMgr().getTableDescriptor(Constants.SUBSET_TABLE_ID).getColumnDescriptors();
			int size = columndescriptors.size();
			StringBuffer returnValue = null;
			String columnValue = null;
			StringBuffer sb = null;

			try {
				while (rs.next()) {

					sb = new StringBuffer();

					for (int count = 0; count < size; count++) {
						ColumnDescriptor cd = (ColumnDescriptor) columndescriptors
						        .get(count);

						switch (count) {

							case 0:
								columnValue = rs.getString("COMPANY_CODE");
								break;
							case 1:
								columnValue = rs.getString("PRODUCT_PREFIX");
								break;
							case 2:
								columnValue = rs.getString("PRIMARY_TABLE_ID");
								break;
							case 3:
								columnValue = rs
								        .getString("PRIMARY_PTR_SUBSET");
								break;
							case 4:
								columnValue = rs
								        .getString("SECONDARY_TABLE_ID");
								break;
							case 5:
								columnValue = rs
								        .getString("SECNDRY_PTR_SUBSET");
								break;
							case 6:
								columnValue = rs.getString("SECNDRY_TABLE_VAR");
								break;

						}

						returnValue = new StringBuffer();

						int originalColumnLength = cd
						        .getColumnSize();
						int apendType = UtilMethods.getAppendType(cd
						        .getDataType());

						if (apendType == UtilMethods.APPEND_ZEROS) {
							UtilMethods.appendLeadingZeros(returnValue,
							        columnValue, originalColumnLength);
						} else {
							UtilMethods.appendTrailingSpaces(returnValue,
							        columnValue, originalColumnLength);
						}
						sb.append(returnValue.toString());
						returnValue = null;

					}

					// StringBuffer never used ?????
					sb = null;

					String planKey = rs.getString("COMPANY_CODE") + "|"
					        + rs.getString("PRODUCT_PREFIX") + "|"
					        + rs.getString("PRIMARY_TABLE_ID") + "|"
					        + rs.getString("PRIMARY_PTR_SUBSET") + "|" + "N";

					tempVector.add(planKey);

				}
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}
	}
	*/
	
	private Vector<List<PlanTreeNode>> hierarchies = null;
	private List<List<PlanTreeNode>> possiblePaths = null;
	private boolean sharedCheck = false;
	
	public boolean isSharedSubset(PlanCriteriaTO planCriteria)
		throws Exception
	{
		boolean shared = false;
		
		sharedCheck = true;
		try {
			whereUsed(planCriteria);
		} catch ( IsSharedException ex ) {
			shared = true;
		}

		return shared;
	}
	
	//Overide method to pass connection
	public boolean isSharedSubset(Connection conn,PlanCriteriaTO planCriteria)
		throws Exception
	{
		boolean shared = false;
		
		sharedCheck = true;
		try {
			whereUsed(conn, planCriteria);
		} catch ( IsSharedException ex ) {
			shared = true;
		}

		return shared;
	}
	
	// CCCV-E199 - added isSubsetPointedTo methods
	public boolean isSubsetPointedTo(PlanCriteriaTO planCriteria)
		throws Exception
	{
		Connection conn = null;
		try{
			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
			return isSubsetPointedTo(conn, planCriteria);
		}catch (IsSharedException ise) {
			throw ise;
		}catch (Exception e) {
			throw WrapperException.wrap(e);
		}finally{
			DBConnMgr.getInstance().releaseConnection(conn);
		}
	}
	
	//Overide method to pass connection
	public boolean isSubsetPointedTo(Connection conn, PlanCriteriaTO planCriteria)
		throws Exception
	{		
		PlanMergeAssistent pma = null;
		IndexMergeAssistent ima = null;
		
		try{	
			String changes = (planCriteria.isViewChanges()) ? "with" : "without";
			if ( createIndexMerge ) {
				HashMap<String, String> treeKey = new HashMap<String, String>(3);
				treeKey.put("schema", environment.getId().trim());
				treeKey.put("company_code", planCriteria.getCompanyCode().trim());
				treeKey.put("product_prefix", planCriteria.getProductPrefix().trim());
				ima = new IndexMergeAssistent(conn, treeKey, false, changes);
			}
			if ( isSubsetInXA(conn, planCriteria.getTablePtrId(), planCriteria.getTablePtrSubset()) )
				return true;

			if ( createPlanMerge ) {
				PlanCriteriaTO mergePlanCriteria = new PlanCriteriaTO();
				mergePlanCriteria.setEnvironment(planCriteria.getEnvironment());
				mergePlanCriteria.setCompanyCode(planCriteria.getCompanyCode());
				mergePlanCriteria.setProductPrefix(planCriteria.getProductPrefix());
				mergePlanCriteria.setViewChanges(planCriteria.isViewChanges());		
				pma = new PlanMergeAssistent(conn, mergePlanCriteria);
			}
			
			if ( isSubsetIn000(conn, planCriteria.getTablePtrId(), planCriteria.getTablePtrSubset()) )
				return true;
			return false;
		}catch (Exception e) {
			throw WrapperException.wrap(e);
		}finally{
			if (pma!=null)
				pma.clean(conn);
			if (ima!=null)
				ima.clean(conn);
		}
	}
	
	// CCCV-E199 - added isSubsetPointedToAsOrphan methods
	public boolean isSubsetPointedToAsOrphan(PlanCriteriaTO planCriteria)
		throws Exception
	{
		Connection conn = null;
		try{
			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
			return isSubsetPointedToAsOrphan(conn, planCriteria);
		}catch (IsSharedException ise) {
			throw ise;
		}catch (Exception e) {
			throw WrapperException.wrap(e);
		}finally{
			DBConnMgr.getInstance().releaseConnection(conn);
		}
	}
	
	//Overide method to pass connection
	public boolean isSubsetPointedToAsOrphan(Connection conn, PlanCriteriaTO planCriteria)
		throws Exception
	{		
		IndexMergeAssistent ima = null;
		
		try{
			String changes = (planCriteria.isViewChanges()) ? "with" : "without";
			if ( createIndexMerge ) {
				HashMap<String, String> treeKey = new HashMap<String, String>(3);
				treeKey.put("schema", environment.getId().trim());
				treeKey.put("company_code", planCriteria.getCompanyCode().trim());
				treeKey.put("product_prefix", planCriteria.getProductPrefix().trim());
				ima = new IndexMergeAssistent(conn, treeKey, false, changes);
			}
	
			return isSubsetInXAAsOrphan(conn, planCriteria.getTablePtrId(), planCriteria.getTablePtrSubset());
		}catch (Exception e) {
			throw WrapperException.wrap(e);
		}finally{
			if (ima!=null)
				ima.clean(conn);
		}
	}
	
	//Overide method to pass connection
	public Vector<List<PlanTreeNode>> whereUsed(Connection conn, PlanCriteriaTO planCriteria) throws IsSharedException,Exception {

		possiblePaths = new Vector<List<PlanTreeNode>>();
		hierarchies = new Vector<List<PlanTreeNode>>();
			
		PlanMergeAssistent pma = null;
		IndexMergeAssistent ima = null;
		
		try{
			String productPrefix = planCriteria.getProductPrefix().trim();
			if ( createPlanMerge ) {
				PlanCriteriaTO mergePlanCriteria = new PlanCriteriaTO();
				mergePlanCriteria.setEnvironment(planCriteria.getEnvironment());
				mergePlanCriteria.setCompanyCode(planCriteria.getCompanyCode());
				if ( productPrefix.length() > 0 )
					mergePlanCriteria.setProductPrefix(productPrefix);
				mergePlanCriteria.setViewChanges(planCriteria.isViewChanges());	
				pma = new PlanMergeAssistent(conn, mergePlanCriteria);
			}
			
			if ( createIndexMerge ) {
				HashMap<String, String> treeKey = new HashMap<String, String>(3);
				treeKey.put("schema", environment.getId().trim());
				treeKey.put("company_code", planCriteria.getCompanyCode().trim());
				if ( productPrefix.length() > 0 )
					treeKey.put("product_prefix", productPrefix);
				String changes = (planCriteria.isViewChanges()) ? "with" : "without";
				ima = new IndexMergeAssistent(conn, treeKey, false, changes);
			}
			
			PlanTreeNode root = new PlanTreeNode(planCriteria);
			/*
			root.setCompanyCode(companyCode);
			root.setProductPrefix(productPrefix);
			root.setTablePtrId(tableId);
			root.setTablePtrSubset(tableSubset);
			*/
			
			// walk up hierarchy to produce inverse tree from subset (root) "up" to plan nodes 
			processNode(conn, root);
			
			// V1 SPR 67 - no further processing with orphan subset
			if ( root.getChildren().size() > 0 ) {
				// Now visit inverse tree to find possible paths.
				List<PlanTreeNode> path = new ArrayList<PlanTreeNode>();
				enumeratePaths(conn, root, path);
		
				// Now walk plans down to original subset.
				// Necessary to walk up and down because you can't recover
				// variations while walking up.
				createHierarchies(conn);
			}

			/* Debug
			Iterator it = hierarchies.iterator();
			while ( it.hasNext() ) {
				List hierarchy = (List) it.next();
				Iterator it2 = hierarchy.iterator();
				PlanTreeNode node = (PlanTreeNode) it2.next();
				System.out.print(node.getPlanCode() + " " + node.getTablePtrId() + " " + node.getTablePtrSubset() + "(" + node.getTablePtrVar() + ")");
				while ( it2.hasNext() ) {
					node = (PlanTreeNode) it2.next();
					System.out.print(", " + node.getTablePtrId() + " " + node.getTablePtrSubset() + "(" + node.getTablePtrVar() + ")");
				}
				System.out.println();
			}
			*/
		}catch (IsSharedException ise) {
			throw ise;
		}catch (Exception e) {
			throw WrapperException.wrap(e);
		}finally{
			if (pma!=null)
				pma.clean(conn);
			if (ima!=null)
				ima.clean(conn);
		}
		
		return hierarchies;
	}
	
	public Vector<List<PlanTreeNode>> whereUsed(PlanCriteriaTO planCriteria) throws IsSharedException,Exception {

		Connection conn = null;
		try{
			conn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
			if (environment.isCompDesigner())
				return cdWhereUsed(conn, planCriteria);//companyCode, tableId, tableSubset, productPrefix, changes, false);
			else
				return whereUsed(conn, planCriteria);
		}catch (IsSharedException ise) {
			throw ise;
		}catch (Exception e) {
			throw WrapperException.wrap(e);
		}finally{
			DBConnMgr.getInstance().releaseConnection(conn);
		}
	
	}

	//Overide method to pass connection
	private Vector<List<PlanTreeNode>> cdWhereUsed(Connection conn, PlanCriteriaTO planCriteria) throws IsSharedException,Exception {

		hierarchies = new Vector<List<PlanTreeNode>>();
		
		Map<String, List<String>> tables = getSharedTables(conn, planCriteria);
		if(!tables.isEmpty()){
			Set<String> keys = tables.keySet();
			for (Iterator<String> iterator = keys.iterator(); iterator.hasNext();) {
				String tableId = iterator.next();
				List<String> ddls = tables.get(tableId);
				StringBuffer whereClauseBuffer = new StringBuffer();
				whereClauseBuffer.append(" WHERE COMPANY_CODE = '"+ planCriteria.getCompanyCode() +"' AND (");
				String whereClause = null;
				for(int i=0; i<ddls.size() ;){
					
					whereClauseBuffer.append(ddls.get(i++) + " = '"+planCriteria.getTablePtrSubset().trim()+"'");
					
					if(i<ddls.size())
						whereClauseBuffer.append(" OR ");
				}
				whereClauseBuffer.append(" )");
				whereClause = whereClauseBuffer.toString();
				TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(TableDescriptorManager.getTableId(tableId));
				Vector<Row> rows = td.getTableRowsGivenCond(environment, whereClause);
				
				if(!rows.isEmpty()){
					List<PlanTreeNode> nodes = new ArrayList<PlanTreeNode>();
					PlanCriteriaTO nodePlanCriteria = new PlanCriteriaTO(planCriteria);
					nodePlanCriteria.setTablePtrId(TableDescriptorManager.getTableId(tableId));
					PlanTreeNode node = new PlanTreeNode(nodePlanCriteria);
					nodes.add(node);
					
					PlanTreeNode subsetNode = new PlanTreeNode(planCriteria);
					nodes.add(subsetNode);
					hierarchies.add(nodes);
				}
			}
		}
		return hierarchies;
	}
	
	private Map<String, List<String>> getSharedTables(Connection conn, PlanCriteriaTO planCriteria) {
		
		Map<String, List<String>> tables = new HashMap<String, List<String>>();
		
		ResultSet rs = null;
		Statement stmt = null;

		StringBuffer sql = new StringBuffer();
		try{
			sql.append("SELECT STPTABLE, DDLNAME FROM ");
			sql.append(environment.getApplSchema() + ".DATANAME WHERE ENVIRONMENT = '" + environment.getId() + "' AND TABLEID = '" + planCriteria.getTablePtrId() + "'");
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sql.toString());
			while (rs.next()) {
				String tableId = rs.getString("STPTABLE").trim();
				String ddlName = rs.getString("DDLNAME").trim();
				List<String> ddls = new ArrayList<String>();
				if(tables.containsKey(tableId))
					ddls.addAll(tables.get(tableId));
				ddls.add(ddlName);
				tables.put(tableId, ddls);
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return tables;
	}

	// depth-first recusrsion
	private void processNode(Connection conn, PlanTreeNode node)
	{
		getIndexChildren(conn, node);
		getPlanChildren(conn, node);
	}
	
	private void getIndexChildren(Connection conn, PlanTreeNode node)
	{
		ResultSet rs = null;
		Statement stmt = null;

		StringBuffer sql = new StringBuffer();
		try {

			sql.append("SELECT DISTINCT COMPANY_CODE,PRODUCT_PREFIX,"
			        + "primary_table_id, " + "primary_ptr_subset, "
			        + "secondary_table_id, " + "secndry_ptr_subset, "
			        + "secndry_table_var " + " FROM ");
			sql.append(" SESSION.MERGEDXA ");
			sql.append(" WHERE ");
			sql.append("LENGTH(LTRIM(primary_table_id)) <> 0 and ");
			sql.append("LENGTH(LTRIM(primary_ptr_subset)) <> 0 and ");
			sql.append("secondary_table_id ='" + node.getPlanCriteria().getTablePtrId() + "' and ");
			sql.append("secndry_ptr_subset = '" + node.getPlanCriteria().getTablePtrSubset() + "'");
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sql.toString());

			while (rs.next()) {
				PlanCriteriaTO newPlan = new PlanCriteriaTO(node.getPlanCriteria());
				newPlan.setTablePtrId(rs.getString("PRIMARY_TABLE_ID"));
				newPlan.setTablePtrSubset(rs.getString("PRIMARY_PTR_SUBSET"));
				PlanTreeNode child = new PlanTreeNode(newPlan);
				/*
				child.setCompanyCode(node.getCompanyCode());
				child.setProductPrefix(node.getProductPrefix());
				child.setTablePtrId(rs.getString("PRIMARY_TABLE_ID"));
				child.setTablePtrSubset(rs.getString("PRIMARY_PTR_SUBSET"));
				*/
				node.add(child);
				processNode(conn, child);
			}

		} catch (Exception e) {
			throw WrapperException.wrap(e, e.getMessage());
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
	}
	
	private void getPlanChildren(Connection conn, PlanTreeNode node)
	{
		ResultSet rs = null;
		Statement stmt = null;
		StringBuffer sql = new StringBuffer();

		try {

			sql.append("SELECT DISTINCT COMPANY_CODE,PRODUCT_PREFIX,PRODUCT_SUFFIX,PLAN_CODE,ISSUE_STATE ," +
					"LINE_OF_BUSINESS,EFFECTIVE_DATE,PLAN_TYPE,TABLE_PTR_ID,TABLE_PTR_SUBSET,TABLE_PTR_VAR ");
			sql.append("FROM SESSION.MERGEDX");
			sql.append(" WHERE ");
			sql.append("table_ptr_id ='" + node.getPlanCriteria().getTablePtrId() + "' and ");
			sql.append("table_ptr_subset ='" + node.getPlanCriteria().getTablePtrSubset() + "'");
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sql.toString());

			while (rs.next()) {
				// refactor plan key
				PlanRowTO planRow = new PlanRowTO(rs);
				planRow.setEnvironment(environment.getId());
				PlanCriteriaTO newPlan = new PlanCriteriaTO(planRow);
				PlanTreeNode child = new PlanTreeNode(newPlan);
				/*
				child.setCompanyCode(rs.getString("COMPANY_CODE"));
				child.setProductPrefix(rs.getString("PRODUCT_PREFIX"));
				child.setProductSuffix(rs.getString("PRODUCT_SUFFIX"));
				child.setPlanCode(rs.getString("PLAN_CODE"));
				child.setIssueState(rs.getString("ISSUE_STATE"));
				child.setLineOfBusiness(rs.getString("LINE_OF_BUSINESS"));
				child.setEffectiveDate(rs.getString("EFFECTIVE_DATE"));
				child.setPlanType(rs.getString("PLAN_TYPE"));
				child.setTablePtrId(rs.getString("TABLE_PTR_ID"));
				child.setTablePtrSubset(rs.getString("TABLE_PTR_SUBSET"));
				child.setTablePtrVar(rs.getString("TABLE_PTR_VAR"));
				*/
				node.add(child);
			}
			
			// handle orphan tree - add dummy plan node
			if ( node.getChildren().size() == 0 ) {
				PlanCriteriaTO newPlan = new PlanCriteriaTO();
				newPlan.setTablePtrId(node.getPlanCriteria().getTablePtrId());
				newPlan.setTablePtrSubset(node.getPlanCriteria().getTablePtrSubset());
				newPlan.setTablePtrVar(node.getPlanCriteria().getTablePtrVar());
				newPlan.setPlanCode(WhereUsedStream.ORPHAN_PLAN);
				PlanTreeNode child = new PlanTreeNode(newPlan);
				/*
				child.setCompanyCode(" ");
				child.setProductPrefix(" ");
				child.setProductSuffix(" ");
				child.setPlanCode(WhereUsedStream.ORPHAN_PLAN);
				child.setIssueState(" ");
				child.setLineOfBusiness(" ");
				child.setEffectiveDate(" ");
				child.setPlanType(" ");
				child.setTablePtrId(node.getTablePtrId());
				child.setTablePtrSubset(node.getTablePtrSubset());
				child.setTablePtrVar(node.getTablePtrVar());
				*/
				node.add(child);
			}
		} catch (Exception e) {
			throw WrapperException.wrap(e, e.getMessage());
		} finally {		
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
	}
	
	private void enumeratePaths(Connection conn, PlanTreeNode node, List<PlanTreeNode> path) throws Exception
	{
		if ( node.getChildren().size() == 0 ) {
			// leaf of inverse tree means I've hit a plan.
			path.add(0, node);
			path.remove(1);		// remove redundant ptr found during walk up.
			addToPossiblePaths(path);
		} else {
			Iterator<PlanTreeNode> it = node.getChildren().iterator();
			while ( it.hasNext() ) {
				PlanTreeNode child = it.next();
				List<PlanTreeNode> childPath = new ArrayList<PlanTreeNode>(path);
				childPath.add(0, node);
				enumeratePaths(conn, child, childPath);
			}
		}
	}
	
	private void createHierarchies(Connection conn) throws Exception
	{
		Iterator<List<PlanTreeNode>> it = possiblePaths.iterator();
		while ( it.hasNext() ) {
			List possiblePath = it.next();
			List<PlanTreeNode> realPath = new ArrayList<PlanTreeNode>();
			realPath.add((PlanTreeNode) possiblePath.get(0));
			walkDown(conn, possiblePath, realPath, 0);
		}
	}
	
	private void walkDown(Connection conn, List possiblePath, List<PlanTreeNode> realPath, int level) throws Exception
	{
		if ( realPath.size() == possiblePath.size() ) 
		{
			PlanTreeNode possibleNode = (PlanTreeNode) possiblePath.get(level);
			PlanTreeNode realNode = realPath.get(level);
			if ( possibleNode.getPlanCriteria().getTablePtrId().equals(realNode.getPlanCriteria().getTablePtrId()) 
					&& possibleNode.getPlanCriteria().getTablePtrSubset().equals(realNode.getPlanCriteria().getTablePtrSubset()) ) {
				addToHierarchies(realPath);
			}
		} else {
			ResultSet rs = null;
			Statement stmt = null;

			StringBuffer sql = new StringBuffer();
			try {
				PlanTreeNode parent = (PlanTreeNode) possiblePath.get(level);
				PlanTreeNode child = (PlanTreeNode) possiblePath.get(level+1);
				
				sql.append("SELECT secndry_table_var FROM SESSION.MERGEDXA");
				sql.append(" WHERE");
				sql.append(" primary_table_id = '" + parent.getPlanCriteria().getTablePtrId() + "'");
				sql.append(" and primary_ptr_subset = '" + parent.getPlanCriteria().getTablePtrSubset() + "'");
				sql.append(" and secondary_table_id = '" + child.getPlanCriteria().getTablePtrId() + "'");
				sql.append(" and secndry_ptr_subset = '" + child.getPlanCriteria().getTablePtrSubset() + "'");
				stmt = conn.createStatement();
				rs = stmt.executeQuery(sql.toString());
	
				while (rs.next()) {
					// refactor plan key
					PlanCriteriaTO newPlan = new PlanCriteriaTO();
					newPlan.setTablePtrId(child.getPlanCriteria().getTablePtrId());
					newPlan.setTablePtrSubset(child.getPlanCriteria().getTablePtrSubset());
					newPlan.setTablePtrVar(rs.getString("secndry_table_var"));
					PlanTreeNode newChild = new PlanTreeNode(newPlan);
					/*
					newChild.setTablePtrId(child.getTablePtrId());
					newChild.setTablePtrSubset(child.getTablePtrSubset());
					newChild.setTablePtrVar(rs.getString("secndry_table_var"));
					*/
					List<PlanTreeNode> childPath = new ArrayList<PlanTreeNode>(realPath);
					childPath.add(newChild);
					walkDown(conn, possiblePath, childPath, level+1);
				}
			} finally {
				Utils.closeResultSet(rs);
				Utils.closeStatement(stmt);
			}
			
		}
	}
	
	private void addToPossiblePaths(List<PlanTreeNode> path)
	{
		boolean found = false;
		Iterator<List<PlanTreeNode>> it = possiblePaths.iterator();
		while ( it.hasNext() ) {
			List tmpPath = it.next();
			if ( isEqualPath(path, tmpPath) ) {
				found = true;
				break;
			}
		}
		if ( !found ) {
			possiblePaths.add(path);
		}
	}
	
	private void addToHierarchies(List<PlanTreeNode> path) throws IsSharedException
	{
		hierarchies.add(path);
			if ( sharedCheck ) {
			if (hierarchies.size() > 1) {
					throw new IsSharedException("shared");
				}
		}
	}
	
	private boolean isEqualPath(List<PlanTreeNode> path1, List path2)
	{
		boolean isEqual = false;
		
		if ( path1.size() == path2.size() ) {
			PlanTreeNode node1 = path1.get(0);
			PlanTreeNode node2 = (PlanTreeNode) path2.get(0);
			if ( node1.getPlanKey("|").equals(node2.getPlanKey("|")) ) {
				boolean ptrsEqual = true;
				for (int i=0; i < path1.size(); i++) {
					node1 = path1.get(i);
					node2 = (PlanTreeNode) path2.get(i);
					if ( !node1.getPlanCriteria().getTablePtrId().equals(node2.getPlanCriteria().getTablePtrId())
							|| !node1.getPlanCriteria().getTablePtrSubset().equals(node2.getPlanCriteria().getTablePtrSubset())
							|| !node1.getPlanCriteria().getTablePtrVar().equals(node2.getPlanCriteria().getTablePtrVar()) ) {
						ptrsEqual = false;
						break;
					}
					isEqual = ptrsEqual;
				}
			}
		}
		
		return isEqual;
	}
	
	// CCCV-E199 - is subset pointed to in T000XA.
	private boolean isSubsetInXA(Connection conn, String tableId, String tableSubset)
	{
		ResultSet rs = null;
		Statement stmt = null;

		StringBuffer sql = new StringBuffer();
		try {

			sql.append("SELECT * FROM SESSION.MERGEDXA ");
			sql.append(" WHERE ");
			sql.append("secondary_table_id ='" + tableId + "' and ");
			sql.append("secndry_ptr_subset = '" + tableSubset + "'");
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sql.toString());

			if ( rs.next() )
				return true;
			return false;
		} catch (Exception e) {
			throw WrapperException.wrap(e, e.getMessage());
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
	}
	
	// CCCV-E199 - is subset pointed to in T000XA as orphan.
	private boolean isSubsetInXAAsOrphan(Connection conn, String tableId, String tableSubset)
	{
		ResultSet rs = null;
		Statement stmt = null;

		StringBuffer sql = new StringBuffer();
		try {

			sql.append("SELECT * FROM SESSION.MERGEDXA ");
			sql.append(" WHERE ");
			sql.append("primary_table_id ='' and ");
			sql.append("primary_ptr_subset = '' and ");
			sql.append("secondary_table_id ='" + tableId + "' and ");
			sql.append("secndry_ptr_subset = '" + tableSubset + "'");
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sql.toString());

			if ( rs.next() )
				return true;
			return false;
		} catch (Exception e) {
			throw WrapperException.wrap(e, e.getMessage());
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
	}
	
	// CCCV-E199 - is subset pointed to in T000X.
	private boolean isSubsetIn000(Connection conn, String tableId, String tableSubset)
	{
		ResultSet rs = null;
		Statement stmt = null;
		StringBuffer sql = new StringBuffer();

		try {

			sql.append("SELECT * FROM SESSION.MERGEDX");
			sql.append(" WHERE ");
			sql.append("table_ptr_id ='" + tableId + "' and ");
			sql.append("table_ptr_subset ='" + tableSubset + "'");
			stmt = conn.createStatement();
			rs = stmt.executeQuery(sql.toString());

			if ( rs.next() )
				return true;
			return false;
		} catch (Exception e) {
			throw WrapperException.wrap(e, e.getMessage());
		} finally {		
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
	}
}
