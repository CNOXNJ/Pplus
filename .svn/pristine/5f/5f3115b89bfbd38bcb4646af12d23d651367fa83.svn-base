package com.csc.fsg.life.pw.web.actions.clone;

import java.sql.*;
import java.util.*;

import org.apache.commons.logging.Log;
import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.actions.table.MergedDataAssistent;
import com.csc.fsg.life.pw.web.avm.PlanNameAssistent;
import com.csc.fsg.life.pw.web.controller.PWTask;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.io.pointermaintenance.PlanPointerAssistant;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderPLANWIP;
import com.csc.fsg.life.pw.web.utils.HighValueHandler;
import com.csc.fsg.life.pw.web.utils.TransactionAssistent;
import com.csc.fsg.life.pw.web.utils.UniqueSubsetGenerator;

/* Modifications: ENH761, T0103, T0091, T0094, ENH961, ENH959 */
// ENH961 - rewrite to use PWTask, message changes
// ENH961 - throw and catch InfoException
// ENH959 - keep statistics, use task.failed(Throwable t)

public class CloneManager {
	private static Log _log = PWServerLogManager.getLog(CloneManager.class
	        .getPackage().getName());

	private Connection wipConn = null;

	private PreparedStatement cps, ips, pps = null;

	private CloneParams params = null;

	private UniqueSubsetGenerator usg = null;

	private int packetSize = 32000;

	private String changedSubset = null;
	
	private Set<String> tablesList = new HashSet<String>();
	
	private int totalNodes = 0;
	private int nodesProcessed = 0;
	
	private CloneStatistics stats = new CloneStatistics();
	
	public CloneManager(CloneParams params) {
		this.params = params;
	}

	public Node process(StringBuffer info) throws Exception {

		TransactionAssistent ta = null;
		Node node = null;
		try {

			
			usg = new UniqueSubsetGenerator(params.getSubsetPrefix());
			// packetSize =
			// Integer.parseInt(prop.getProperty("rcm.packet.size"));
			Environment environment = EnvironmentManager.getInstance().getEnvironment(params.getPlanRowOld().getEnvironment());
			packetSize = environment.getProps().getPacketSize();
			_log.debug("packetSize=" +packetSize);
			
	
			wipConn = DBConnMgr.getInstance().getConnection(params.getPlanRowOld().getEnvironment(),DBConnMgr.APPL);

			//wipConn.setAutoCommit(false);
			ta = new TransactionAssistent(params.getPlanRowNew().getEnvironment(), params.getProject(), wipConn);

			cps = wipConn.prepareStatement(getSubsetQuery());
			if(!environment.isCompDesigner()){
				ips = wipConn.prepareStatement(getIndexQuery());
				pps = wipConn.prepareStatement(getPlanQuery());
			}

			params.getTask().setStatus(2, "Reading tree pointers");
			node = TreeCreator.prepareTree(params, wipConn);
			
			if (params.getSubsetPrefix()!=null && params.getSubsetPrefix().trim().length()>0){
				StringBuffer results = new StringBuffer();
				boolean exists = checkIfSubsetAlreadyExists(node,results);
				if (exists)
					throw new InfoException(results.toString());
			}

			totalNodes = countNodes(node);
			if (!params.isCloneAcrossCompREnv() && !params.isAllNewSubsets() && !params.isSubsetClone())
				cloneSelectedTables(node);
			else{
				clone(node);
			}
			
			// refactor plan key
			PlanCriteriaTO newPlanTO = new PlanCriteriaTO(params.getPlanRowNew());
			if ( newPlanTO.getPlanName() != null && newPlanTO.getPlanName().trim().length() > 0 ){
				params.getTask().setStatus(91, "Setting plan name");
				String name = PlanNameAssistent.getPlanName(newPlanTO);
				if (name!=null)
					PlanNameAssistent.setPlanName(newPlanTO, "UPDATE");
				else
					PlanNameAssistent.setPlanName(newPlanTO, "INSERT");
			}
			
			//SPR 6578
			if (params.isUpdateParent()){
				params.getTask().setStatus(95, "Updating parent table");
				StringBuffer sb = new StringBuffer();
				updateParentPointers(sb);
				if ( sb.length() == 0 )
					sb.append("SUCCESS");
				info.append(sb.toString()+"\n");
			}

			node.toStream(node, info);

			//wipConn.commit();
			ta.commitTransaction();
			
		} catch (InfoException e) {
			if (ta!=null)
				ta.rollbackTransaction();
			params.getTask().failed(e.getMessage());
			_log.error(e.getMessage());
		} catch (Throwable e) {
			//wipConn.rollback();
			if (ta!=null) {
				ta.rollbackTransaction();
				_log.debug("Rolled Back changes");
			}
			_log.error("CloneManager", e);
			params.getTask().failed(e);
		} finally {			
			Utils.closePreparedStatement(cps);
			Utils.closePreparedStatement(ips);
			Utils.closePreparedStatement(pps);
			DBConnMgr.getInstance().releaseConnection(wipConn);
		}
		
		return node;
	}

	

	private boolean checkIfSubsetAlreadyExists(Node node,StringBuffer subsetResults) throws Exception {
		prepTablesList(tablesList,node);
		SubsetCheckAssistent sec = new SubsetCheckAssistent(params.getPlanRowNew().getEnvironment(),params.getPlanRowNew().getCompanyCode()
				,params.getSubsetPrefix(),tablesList,params.isParentOnly());
		boolean subsetsExist = sec.checkIfSubsetExistsinWIP(wipConn, subsetResults);
		if (!subsetsExist)
			subsetsExist = sec.checkIfSubsetExistsinSource(subsetResults);
		return subsetsExist;
	}
	
	private void prepTablesList(Set<String> tablesList,Node node){
		String nodeid = node.getNodeId().trim();
		if (!nodeid.startsWith("@"))
				tablesList.add(nodeid);
		Iterator<Node> iter = node.getChildren().iterator();
		while (iter.hasNext())
			prepTablesList(tablesList,iter.next());
	}
	
	

	private void cloneSelectedTables(Node node) throws Exception {
		Vector<Node> list = node.getChildren();

		for (int i = 0; i < list.size(); i++) {
			Node cNode = list.get(i);
			String tableIdVariation = cNode.getNodeId() + "|"
			        + cNode.getVariation();
			if (params.getChangedTables().containsKey(tableIdVariation.trim()))
				clone(list.get(i));
			else
				list.get(i).setNewSubset(cNode.getOldSubset());
		}

		params.getTask().setStatus(80, "Copying plan row(s)");
		addPlanRows(node);
	}

	private void clone(Node node) throws Exception {

		Iterator<Node> iter = node.getChildren().iterator();
		// V1 SPR 59 - fix parent-only logic 
		if ( node.getNodeId().startsWith("@plan")
				|| node.getNodeId().startsWith("@subset")
				|| !params.isParentOnly() ) {
			while (iter.hasNext())
				clone(iter.next());
		}

		nodesProcessed++;
		if ( node.getNodeId().startsWith("@plan") )
			params.getTask().setStatus(95, "Updating T000X Plan Table");
		else if ( node.getNodeId().startsWith("@subset") ) 
			;
		else {
			String sVar = (node.getVariation().trim().length() > 0) ? "~" + node.getVariation() : "";
			setStatus("Processing " + getDDLName(node) + "~" + node.getOldSubset().trim()
					+ sVar + " (" + nodesProcessed
					+ " of " + totalNodes + " nodes)");
		}
		
		_log.debug("Processing " + node.toString());

		if (node.getNodeId().startsWith("@plan")) {
			addPlanRows(node);
		} else if (node.getNodeId().startsWith("@subset")) {
			Node topNode = node.getChildren().get(0);
			changedSubset = topNode.getNewSubset();
			if (params.isLevelOne()) {
				params.getTask().setStatus(95, "Updating T000X Plan Table");
				updatePlanPtrs(node);
			}
//			else if (params.isUpdateParent())
//				updateParentPointers();
		} else {
			stats.totalSubsetsCloned++;
			addSubsetRows(node);
			addIndexRows(node);
		}
	}

	private void updateParentPointers(StringBuffer results) {
		
		try 
		{
			if (params.getTargetSubset()!=null)
			{
				//PlanObject newPlan = params.getNewPlan();
										
				String envId = params.getPlanRowNew().getEnvironment();
				String company = params.getPlanRowNew().getCompanyCode();
				String productPrefix = params.getPlanRowNew().getProductPrefix();
				
				String parentTableId = params.getParentTableId();
				String parentSubset = params.getParentSubset();
				String oldPointerVal = params.getTargetSubset();
				
				String pointerTableId = params.getPlanRowNew().getTablePtrId();
				String pointerVar = params.getPlanRowNew().getTablePtrVar();
				
				Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
				TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(parentTableId);
				
				String pointerColumnName = null;
				
				if(environment.isCompDesigner()){
					StringBuffer pointerColumnsBuffer = new StringBuffer();
					List<ColumnDescriptor> colDescs = td.getPointerColumnListFor(pointerTableId, pointerVar);
					for(ColumnDescriptor colDesc : colDescs){
						pointerColumnsBuffer.append(colDesc.getDbColumnName() + ",");
					}
					pointerColumnName = pointerColumnsBuffer.substring(0, pointerColumnsBuffer.length()-1);
				}else
					pointerColumnName = (td.getPointerColumnFor(pointerTableId, pointerVar)).getDbColumnName();
				// T0093 - no longer required
				//wipConn.setAutoCommit(true);
				boolean changesInWIP = false;
				changesInWIP = UpdateParentPointers.areChangesInWIP(wipConn, envId, company, parentTableId, parentSubset, pointerColumnName, oldPointerVal);
				if (!changesInWIP){
					results.append(UpdateParentPointers.updateParentPtrs(wipConn, envId, company, productPrefix, parentTableId, parentSubset, pointerColumnName, oldPointerVal, changedSubset, params.getProject(), params.getUser(), stats));
				}else
				{
					results.append(td.getTableName()+" table changes are pending in the WIP.");
				}
			}
//			else{
//					results.append("Could not update "+parentTableId+" pointers as its changes are pending in WIP");
//			}
		} catch (Exception e) {
			//SPR 6578
			_log.debug("Error While updating the parent  " + e.getMessage());
			throw WrapperException.wrap(e);
		}
	}

	private void updatePlanPtrs(Node node) throws Exception {
		WIPRows iWipRows = new WIPRows();
		// refactor plan key.
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(params.getPlanRowNew());
		if ( params.getTargetSubset() == null )
			planCriteria.setTablePtrSubset("");
		else
			planCriteria.setTablePtrSubset(params.getTargetSubset());
		planCriteria.setProjectName(params.getProject());
		planCriteria.setUserName(params.getUser());
		PlanRowTO planRowNew = params.getPlanRowNew();
		planRowNew.setTablePtrSubset(changedSubset);
		new PlanPointerAssistant().updatePlanPointers(planCriteria, planRowNew, iWipRows, wipConn, stats);
		/*
		new PlanPointerAssistant().updatePlanPointers(params.getNewPlan()
		        .getPlanKey("|"), params.getTableId(), params.getVar(), params
		        .getTargetSubset(), changedSubset, params.getProject(), params
		        .getUser(), params.getNewPlan().getEnvironment(), iWipRows,
		        wipConn);
        */

		if ( iWipRows.size() != 0) {
			iWipRows.saveToWIPAsBatch(wipConn); //V-D298 fix
			WIPRows.destroy(iWipRows);
		}
	}

	private void addPlanRows(Node node) throws Exception {
		Iterator<Node> iter = node.getChildren().iterator();
		int count = 0;
		while (iter.hasNext()) {
			Node cnode = iter.next();
			String tableId = cnode.getNodeId();
			String var = cnode.getVariation();
			String subset = cnode.getNewSubset();

			pps.setString(1, tableId.trim());
			pps.setString(2, var.trim());
			pps.setString(3, subset.trim());
			pps.setString(4, tableId.trim());
			pps.setString(5, var.trim());
			pps.setString(6, subset.trim());
			pps.setString(7, getDBSequence());
			pps.addBatch();

			if (count != 0 && count % packetSize == 0)
				executeBatch(pps);

			count++;
			stats.parentRowsInserted++;
		}
		executeBatch(pps);
	}

	private void addSubsetRows(Node node) throws Exception {
		PlanRowTO planRowOld = params.getPlanRowOld();
		
		TableDescriptor tdesc = EnvironmentManager.getInstance().
		getEnvironment(planRowOld.getEnvironment()).getTableDescMgr().getTableDescriptor(node.getNodeId());
		
		String productPrefix = planRowOld.getProductPrefix();
		if (SpecialHandling.getInstance().isNBU(tdesc.getDDLName()))
			productPrefix = "N";

		String newSubset = null;
		
		if (params.isParentOnly() && params.getSubsetPrefix().trim().length()>0)
			newSubset = params.getSubsetPrefix().trim();
		else
			newSubset = usg.getUniqueSubset(node.getNodeId());
		
		node.setNewSubset(newSubset);
		
		_log.debug("Cloning  "+node.getNodeId()+"> subset "+node.getOldSubset()+" new subset name is "+node.getNewSubset());
		/**SPR 6442*/
		PlanCriteriaTO planOld = new PlanCriteriaTO(planRowOld);
		planOld.setTablePtrId(node.getNodeId());
		planOld.setTablePtrSubset(node.getOldSubset());
		planOld.setProductPrefix(productPrefix);
		Set<String> wipKeys = handleWipRows(node, planOld, tdesc);
		handleSourceRows(node, planOld, tdesc, wipKeys);

	}
	/**SPR 6442*/
	private void handleSourceRows(Node node, PlanCriteriaTO planOld, TableDescriptor tdesc, Set<String> wipKeys) throws Exception {
	
		Connection brConn = null;
		Statement stmt = null;
		ResultSet rs =null;
		
		try{
			String sql = MergedDataAssistent.getSourceSQL(planOld);
						
			brConn= DBConnMgr.getInstance().getConnection(planOld.getEnvironment(), DBConnMgr.BUSINESS_RULES);
			stmt = brConn.createStatement();
			rs = stmt.executeQuery(sql.toString());
			Vector<ColumnDescriptor> columnDescriptors = tdesc.getColumnDescriptors();
			
			int rowCount = 0;
			String sVar = (node.getVariation().trim().length() > 0) ? "~" + node.getVariation() : "";
			while (rs.next())
			{
				Row row = tdesc.getNewRowObject();
				row.setTableDescriptor(tdesc);
				row.setEnvId(planOld.getEnvironment());
				
				for (int i = 0; i < columnDescriptors.size(); i++) {
					ColumnDescriptor cd = columnDescriptors.get(i);
					cd.hydrateFrom(rs, row, planOld.getEnvironment());
				}
				
				String sourceKey = row.getEBCDICKey(false);
				if (wipKeys.contains(sourceKey)){
					_log.debug("Skipping the src row  "+sourceKey+" as it was found in the WIP");
					continue;
				}
				
				row.setTableSubset(node.getNewSubset());
				row.setCompanyCode(params.getPlanRowNew().getCompanyCode());
				if ( !params.isParentOnly() )
					changePointers(node, tdesc, row);

				String key = row.buildKey();
				String data = row.buildData();
				cps.setString(1, tdesc.getDDLName());
				cps.setString(2, tdesc.getTableId());
				cps.setString(3, planOld.getProductPrefix());
				cps.setString(4, row.getTableSubset());
				cps.setString(5, key);
				cps.setString(6, data);
				cps.setString(7, key);
				cps.setString(8, data);
				cps.setString(9, getDBSequence());
				/**V-E231*/ 
				cps.setBytes(10, HighValueHandler.encode(row.getEBCDICKey(false), 
						EnvironmentManager.getInstance().getEnvironment(params.getPlanRowNew().getEnvironment())));
				cps.addBatch();

				if (rowCount != 0 && rowCount % packetSize == 0){
					_log.debug("batch execution "+rowCount);
					executeBatch(cps);
					setStatus("    Cloned " + rowCount + " source row(s) for " + getDDLName(node)
							+ "~" + node.getNewSubset().trim() + sVar);
				}
				rowCount++;
				stats.totalRowsCloned++;
			}
			if (rowCount % packetSize > 0){
				_log.debug("batch execution "+rowCount);
				executeBatch(cps);
				setStatus("    Cloned " + rowCount + " source row(s) for " + getDDLName(node)
						+ "~" + node.getNewSubset().trim() + sVar);
			}
			
			_log.debug("Finished cloning Src rows "+rowCount);
		}finally{
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(brConn);
		}
		
	}
	
	
	/**SPR 6442*/
	private Set<String> handleWipRows(Node node, PlanCriteriaTO planOld, TableDescriptor tdesc) throws Exception {
		
		Set<String> wipKeys = new HashSet<String>();
		Statement stmt = null;
		ResultSet rs =null;
		try{
			String sql = MergedDataAssistent.getWipSQL(planOld);
			
			stmt = wipConn.createStatement();
			rs = stmt.executeQuery(sql.toString());
			
			int rowCount = 0;
			String sVar = (node.getVariation().trim().length() > 0) ? "~" + node.getVariation() : "";
			while (rs.next())
			{
				CommonWIPRow wipRow = (CommonWIPRow) WIPRowFactory.createCommonWIPRow(rs, WIPProperties.getInstance());
				boolean isDuplicate =  wipKeys.add(wipRow.getEbcdicKey(false));
				
				//if (isDuplicate)
					//_log.error("A duplicate wip key-?? "+wipRow.getOldConcatKey());
				
				if (wipRow.isDeleted())
					continue;
				
				Row row = new RowManager(planOld.getEnvironment()).getBlankRow(tdesc.getTableId());
				row.setColumns(wipRow.getKeyAndDataConcatenated(true));
				row.setTableSubset(node.getNewSubset());
				row.setCompanyCode(params.getPlanRowNew().getCompanyCode());
				if ( !params.isParentOnly() )
					changePointers(node, tdesc, row);

				String key = row.buildKey();
				String data = row.buildData();
				cps.setString(1, tdesc.getDDLName());
				cps.setString(2, tdesc.getTableId());
				cps.setString(3, planOld.getProductPrefix());
				cps.setString(4, row.getTableSubset());
				cps.setString(5, key);
				cps.setString(6, data);
				cps.setString(7, key);
				cps.setString(8, data);
				cps.setString(9, getDBSequence());
				/**V-E231*/ 
				cps.setBytes(10, HighValueHandler.encode(row.getEBCDICKey(false), 
						EnvironmentManager.getInstance().getEnvironment(params.getPlanRowNew().getEnvironment())));
				cps.addBatch();

				if (rowCount != 0 && rowCount % packetSize == 0){
					_log.debug("batch execution "+rowCount);
					executeBatch(cps);
					setStatus("    Cloned " + rowCount + " WIP row(s) for " + getDDLName(node)
							+ "~" + node.getNewSubset().trim() + sVar);
				}
				rowCount++;
				stats.totalRowsCloned++;
			}
			if (rowCount % packetSize > 0) {
				executeBatch(cps);
				setStatus("    Cloned " + rowCount + " WIP row(s) for " + getDDLName(node)
						+ "~" + node.getNewSubset().trim() + sVar);
			}
			
			_log.debug("Finished cloning WIP rows "+rowCount);
					
		}finally{
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}
		return wipKeys;
	}

	private void addIndexRows(Node node) throws Exception {

		if (node.getChildren().isEmpty())
			return;

		// use IndexWIPAssistant to get proper old concat key
		String envId  = params.getPlanRowNew().getEnvironment();
		String company = params.getPlanRowNew().getCompanyCode();
		String productPrefix  = params.getPlanRowNew().getProductPrefix();
		String projectName = params.getProject();
		String userName = params.getUser();
		IndexWIPAssistant iwa = new IndexWIPAssistant(envId, company, productPrefix,
				projectName, userName, wipConn);
		
		int count = 0;
		String primaryId = node.getNodeId();
		String primarySubset = node.getNewSubset();

		for ( Node cNode : node.getChildren() ) {
			String secTableId = cNode.getNodeId();
			// V1 SPR 59
			if ( params.isParentOnly() )
				cNode.setNewSubset(cNode.getOldSubset());
			String secSubset = cNode.getNewSubset();
			String secVar = cNode.getVariation();

			IndexWIPRow wipRow = iwa.constructNewIndexRow(primaryId, primarySubset, secTableId, secSubset, secVar);
			
			ips.setString(1, primaryId);
			ips.setString(2, primarySubset);
			ips.setString(3, secTableId);
			ips.setString(4, secSubset);
			ips.setString(5, secVar);
			ips.setString(6, wipRow.getNewConcatKey());
			ips.setString(7, getDBSequence());
			ips.addBatch();

			if (count != 0 && count % packetSize == 0)
				executeBatch(ips);

			count++;
			stats.totalIndexInserted++;
		}
		executeBatch(ips);
	}

	private void changePointers(Node node, TableDescriptor tdesc, Row row)
	        throws Exception {
		Iterator<Node> citer = node.getChildren().iterator();
		while (citer.hasNext()) {
			Node cNode = citer.next();
			ColumnDescriptor cd = tdesc.getPointerColumnFor(cNode.getNodeId(),
			        cNode.getVariation());
			if (cd == null)
				throw new Exception("Pointer column not found "
				        + node.getNodeId() + " to " + cNode.getNodeId()
				        + " variation " + cNode.getVariation());
			if (cd.getValue(row).toString().trim().equals(
			        cNode.getOldSubset().trim()))
				cd.setValue(row, cNode.getNewSubset());
		}
	}

	private ArrayList<Row> convertRows(ArrayList<Object> mergedRows, String tableId)
	        throws Exception {
		ArrayList<Row> rows = new ArrayList<Row>();
		Row row = null;
		for (int i = 0; i < mergedRows.size(); i++) {
			Object obj = mergedRows.get(i);
			if (obj instanceof CommonWIPRow) {
				CommonWIPRow cWipRow = (CommonWIPRow) obj;
				row = new RowManager(params.getPlanRowOld().getEnvironment()).getBlankRow(tableId);
				row.setColumns(cWipRow.getKeyAndDataConcatenated(true));
			} else {
				row = (Row) obj;
			}
			rows.add(row);
		}
		return rows;
	}

	private void executeBatch(PreparedStatement ps)
	        throws SQLException,Exception {
		try {
			int[] updateCounts = ps.executeBatch();
			_log.debug("Batch Insert " + updateCounts.length);
		} catch (BatchUpdateException bex) {

			_log.debug("Batch exception....");
			_log.debug("Error Code...."+bex.getErrorCode());
			_log.debug("SQL State...."+bex.getSQLState());
			_log.debug("Error Message...."+bex.getMessage());
			
			int[] updateCounts = bex.getUpdateCounts();
			_log.debug("Update counts...."+updateCounts.length);
			
			SQLException nextException = bex.getNextException();
			
			if (nextException==null){ //MFE Driver bug-not returning batch errors;
				String msg = bex.getMessage();
				if ( bex.getErrorCode() == -18 )
					msg = "Duplicate key value specified.";
				throw new SQLException("<HTML>The process was aborted because of an error in one or more rows." +
						"<br>"+msg);
			}

			StringBuffer errorMessages = new StringBuffer();
			int errorCount = 0;
			for (int i = 0; i < updateCounts.length; i++) {
				
				if (updateCounts[i] >= 0) 
				{
					// Successfully executed; the number represents number of// affected rows
					
				} else if (updateCounts[i] == Statement.SUCCESS_NO_INFO	|| updateCounts[i] == Statement.EXECUTE_FAILED) 
				{
					int errorCode = -1;
					String errorMessage =  "Unknown";
					
					if (nextException != null) {
						
						errorMessage = nextException.getMessage();
						errorCode = nextException.getErrorCode();
						String sqlState = nextException.getSQLState();
						_log.debug(errorCode+"-"+errorMessage+"-"+sqlState);
						nextException = nextException.getNextException();
					}
					
					if ( errorCode == -803 || errorCode == -18 ) 
						errorMessage = "Row " + (i+1) + ": Duplicate key value specified.";
					
					errorMessages.append(errorMessage).append("<BR>");
					errorCount++;
					if (errorCount>100)
						break;
				} 
			}
			
			throw new SQLException("<HTML>Error on saving Cloned rows to WIP<BR>"+errorMessages.toString()+"<BR>Please Check logs for table and subset information</HTML>");
			
		
		}catch (Exception exception) {
			WrapperException.wrap(exception);
		}
	}

	/*Duplicate code-Method already in WIPRows.java-Need to fix*/
	private static Vector<String> dbseqDuplicateCheck = new Vector<String>();
	long wipRowCounter = 0;
	private synchronized String getDBSequence() {
		// Maintain the size of the vector as 1000
		if (dbseqDuplicateCheck.size() > 1000)
			dbseqDuplicateCheck.removeElementAt(0);
		++wipRowCounter;
		if (wipRowCounter > 100)
			wipRowCounter = 0;

		String s = new Long(System.currentTimeMillis()).toString()
		        + wipRowCounter;

		// loop until you get a unique number
		while (s.length() >16 || dbseqDuplicateCheck.contains(s)) {
			s = new Long(System.currentTimeMillis()).toString() + wipRowCounter;
		}

		dbseqDuplicateCheck.addElement(s);
		return s;
	}

	private String getPlanQuery() {
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(params.getPlanRowNew());
		planCriteria.setProjectName(params.getProject());
		planCriteria.setUserName(params.getUser());
		return new SQLBuilderPLANWIP(planCriteria).buildInsertStatement(Constants.INSERT_OPERATION);
	}

	private String getSubsetQuery() {

		String newEnvId  = params.getPlanRowNew().getEnvironment();
		String newCompany = params.getPlanRowNew().getCompanyCode();
		String projectName = params.getProject();
		String userName = params.getUser();

		Environment environment = EnvironmentManager.getInstance().getEnvironment(newEnvId);
		StringBuffer commonQuery = new StringBuffer("Insert into "
		        + environment.getApplSchema() + ".COMMONWIP ");
		commonQuery
		        .append("(ENVIRONMENT, DDLNAME, TABLE_ID, COMPANY_CODE, PRODUCT_PREFIX, ");
		commonQuery
		        .append("SUBSET_NAME, NEW_CONCAT_KEY, NEW_DATA, OPERATION, OLD_CONCAT_KEY, OLD_DATA, ");
		commonQuery.append("PROJECT_NAME, CHANGE_USER_ID, PROMOTE_USER_ID, ");
		commonQuery.append("PACKAGE_ID, ERROR_INDICATOR, PROMOTION_LOCK, ");
		commonQuery.append("DB_SEQUENCE, EBCDIC_KEY) ");
		commonQuery.append("VALUES('" + newEnvId + "', ?, ? , '" + newCompany
		        + "', ?, ?, ?, ?, 'INSERT', ?,?, '" + projectName + "', '"
		        + userName + "', '', '', '', '', ?, ?)");
		return commonQuery.toString();
	}

	private String getIndexQuery() {

		String envId  = params.getPlanRowNew().getEnvironment();
		String company = params.getPlanRowNew().getCompanyCode();
		String productPrefix  = params.getPlanRowNew().getProductPrefix();
		String projectName = params.getProject();
		String userName = params.getUser();

		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		StringBuffer indexQuery = new StringBuffer("Insert into "
		        + environment.getApplSchema() + ".INDEXWIP ");
		indexQuery
		        .append("( ENVIRONMENT, COMPANY_CODE, PRODUCT_PREFIX, PRIMARY_TABLE_ID, PRIMARY_PTR_SUBSET,");
		indexQuery
		        .append(" SECONDARY_TABLE_ID, SECNDRY_PTR_SUBSET, SECNDRY_TABLE_VAR, ");
		indexQuery
		        .append(" OPERATION, OLD_CONCAT_KEY, PROJECT_NAME, CHANGE_USER_ID, PROMOTE_USER_ID, ");
		indexQuery
		        .append("  PACKAGE_ID, ERROR_INDICATOR, PROMOTION_LOCK, DB_SEQUENCE ) ");
		indexQuery.append(" VALUES( '" + envId + "', '" + company + "', '"
		        + productPrefix + "',");
		indexQuery.append(" ?, ?, ?, ?, ?, ");
		indexQuery.append(" 'INSERT', ?, '" + projectName + "', '" + userName
		        + "', '', '','', '', ?)");
		return indexQuery.toString();
	}

	public String getChangedSubset() {
		return changedSubset;
	}

	private int countNodes(Node node) {
		int count = 1;
		if ( node.getNodeId().startsWith("@subset") || node.getNodeId().startsWith("@plan") ) {
			count = 0;
		}
		if ( node.getNodeId().startsWith("@plan")
				|| node.getNodeId().startsWith("@subset")
				|| !params.isParentOnly() ) {
			Iterator<Node> iter = node.getChildren().iterator();
			while (iter.hasNext()) {
				Node child = iter.next();
				boolean cloneChild = true;
				if (!params.isCloneAcrossCompREnv() && !params.isAllNewSubsets() && !params.isSubsetClone()) {
					String tableIdVariation = child.getNodeId() + "|" + child.getVariation();
					if ( !params.getChangedTables().containsKey(tableIdVariation.trim()) )
						cloneChild = false;
				}
				if ( cloneChild )
					count += countNodes(child);
			}
		}
		return count;
	}
	
	private void setStatus(String status) {
		int percentDone = 2 + (int)((float)(nodesProcessed-1) / (float)totalNodes * 90.0);
		params.getTask().setStatus(percentDone, status);
	}
	
	public CloneStatistics getStatistics() {
		return stats;
	}
	
	private String getDDLName(Node node) {
		String envId = params.getPlanRowNew().getEnvironment();
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(node.getNodeId());
		return td.getDDLName();
	}
}
