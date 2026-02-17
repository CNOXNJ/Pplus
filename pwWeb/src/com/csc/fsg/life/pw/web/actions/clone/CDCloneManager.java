package com.csc.fsg.life.pw.web.actions.clone;

import java.util.ArrayList;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.CommonWIPRow;
import com.csc.fsg.life.pw.web.io.Row;
import com.csc.fsg.life.pw.web.io.TableRowCounter;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

public class CDCloneManager extends CloneManager{
	
	private static Log _log = PWServerLogManager.getLog(CDCloneManager.class
	        .getPackage().getName());

	public CDCloneManager(CloneParams params) {
		super(params);
	}

	public Node process(StringBuffer info) throws Exception {

		
//		try {

//			if (isSubsetAlreadyExists(params.getNewPlan().getEnvironment(),params.getNewPlan().getCompany(),params.getTableId(),params.getTargetSubset()))
//				throw new Exception("The subset already exists, please try with a different subset name");
			
//			_log.debug("packetSize=" +packetSize);
				
//			wipConn = DBConnMgr.getInstance().getConnection(params.getOldPlan().getEnvironment(),DBConnMgr.APPL);
			
//			wipConn.setAutoCommit(false);
//
//			cps = wipConn.prepareStatement(getSubsetQuery());
			
//			Node node = new Node(params.getTableId(), params.getSubset(), params.getVar());
//			
//		
//			WIPTableFilter wtf = new WIPTableFilter();
//			Vector tableIds = new Vector();
//			tableIds.addElement(params.getTableId());
//			wtf.setTableIds(tableIds);
//			wtf.setCompanyCode(params.getOldPlan().getCompany());
//			wtf.setEnvironment(params.getOldPlan().getEnvironment());
//			wtf.setSubsetName(params.getSubset());
//			
//			MergedDataAssistent mda = new MergedDataAssistent();
//			ArrayList mergedRows = new ArrayList(mda.getAllMergedRows(wtf));
//			mergedRows = convertRows(mergedRows,params.getTableId());
//
//			TableDescriptor tdesc = EnvironmentManager.getInstance().
//						getEnvironment(params.getNewPlan().getEnvironment()).getTableDescMgr().getTableDescriptor(node.getNodeId());
//			
//			node.setNewSubset(params.getTargetSubset());	
//
//			for (int i = 0; i < mergedRows.size(); i++) {
//
//				Row row = (Row) mergedRows.get(i);
//
//				row.setTableSubset(node.getNewSubset());
//				row.setCompanyCode(params.getNewPlan().getCompany());
//				
//				String key = row.buildKey();
//				String data = row.buildData();
//
//				cps.setString(1, tdesc.getDDLName());
//				cps.setString(2, tdesc.getTableId());
//				cps.setString(3, "C");
//				cps.setString(4, row.getTableSubset());
//				cps.setString(5, key);
//				cps.setString(6, data);
//				cps.setString(7, key);
//				cps.setString(8, data);
//				cps.setString(9, getDBSequence());
//				cps.setBytes(10, row.getEBCDICKey(false).getBytes());
//				cps.addBatch();
//
//				if (i != 0 && i % packetSize == 0)
//					executeBatch(cps);
//
//			}
//
//			executeBatch(cps);
//			
//			wipConn.commit();
//			node.toStream(node, info);
//
//		} catch (Throwable e) {
//			if (wipConn!=null)
//				wipConn.rollback();
//			_log.debug("Rolled Back changes");
//			throw WrapperException.wrap(e);
//		} finally {
//			Utils.closePreparedStatement(cps);
//			DBConnMgr.getInstance().releaseConnection(wipConn);
//		}
			
		//TODO: REMOVE THE RETURN AND UNCOMMENT THE CODE	
		return (new Node());
	}
	

	private ArrayList<Row> convertRows(ArrayList mergedRows, String tableId)
	        throws Exception {
		ArrayList<Row> rows = new ArrayList<Row>();
		Row row = null;
		for (int i = 0; i < mergedRows.size(); i++) {
			Object obj = mergedRows.get(i);
			if (obj instanceof CommonWIPRow) {
				CommonWIPRow cWipRow = (CommonWIPRow) obj;
//				row = new RowManager(params.getOldPlan().getEnvironment()).getBlankRow(tableId);
				row.setColumns(cWipRow.getNewConcatKey() + cWipRow.getNewData());
			} else {
				row = (Row) obj;
			}
			rows.add(row);
		}
		return rows;
	}


	private boolean isSubsetAlreadyExists(String envId, String companyCode, String tableId, String tableSubset) throws Exception {
		Environment env = EnvironmentManager.getInstance().getEnvironment(envId);
		TableRowCounter trc = new TableRowCounter(env);
		//TODO: REMOVE THE RETURN AND UNCOMMENT THE CODE
//		int count = trc.countRowsForSubset(tableId, companyCode, "C", tableSubset);
//		return (count > 0);
		return true;
	}
	


}
