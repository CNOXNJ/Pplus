package com.csc.fsg.life.pw.web.actions;

import java.sql.Connection;
import java.util.HashMap;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.web.actions.clone.UpdateParentPointers;
import com.csc.fsg.life.pw.web.controller.BaseAction;
import com.csc.fsg.life.pw.web.controller.IRequest;
import com.csc.fsg.life.pw.web.controller.IResponse;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;

import com.csc.fsg.life.pw.web.io.TableDescriptor;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0093, ENH961 */
// ENH961 - message changes

// T0093 - handle rollback if error
public class DisassociateSubsetAction extends BaseAction {
	private static Log _log = PWServerLogManager.getLog(DisassociateSubsetAction.class
	        .getPackage().getName());

	public void process(IRequest reqObj, IResponse out) throws Exception {

		HashMap req = reqObj.getRequest();
		
		String envId = getRequestParam(req, "environment");
		String company = getRequestParam(req, "company");
		String productPrefix = getRequestParam(req, "product_prefix");
		
		String tableId = getRequestParam(req, "tableid");
		String var = getRequestParam(req, "variation");
		String ptrOldValue = getRequestParam(req, "subset");
		
		String parentTableId = getRequestParam(req, "parent_table_id");
		String parentSubset = getRequestParam(req, "parent_subset");
		String ptrNewValue = "N/A";
		
		String project = getRequestParam(req, "project");
		String userId = reqObj.getUser().getUserId();
		
		Connection wipConn = null;
				
		// TT wmA SPR 6473
		_log.info("User " + userId + " is disassociating a subset: <" + envId + "|" + company
			+ "|" + productPrefix + "|" + tableId + "|" + ptrOldValue + "|" + var + ">");
		_log.info("parentTable=" + parentTableId + " parentSubset=" + parentSubset + " project=" + project);
	
		try{
			
			wipConn = DBConnMgr.getInstance().getConnection(envId, DBConnMgr.APPL);
			wipConn.setAutoCommit(false);
			
			Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
			TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(parentTableId);
			String pointerColumnName = (td.getPointerColumnFor(tableId, var)).getDbColumnName();
			
			boolean changesInWIP = UpdateParentPointers.areChangesInWIP(wipConn,envId, company, parentTableId,parentSubset, pointerColumnName,ptrOldValue);
			if (changesInWIP){
				out.println(td.getTableName()+" table changes are pending in the WIP.");
			}
			else
			{
						
				String results = UpdateParentPointers.updateParentPtrs(wipConn,envId,company, productPrefix, parentTableId, parentSubset,pointerColumnName,
						ptrOldValue,ptrNewValue,project, userId);
				out.println(results);
			}
			
			
		}catch (Exception e) {
			if ( wipConn != null )
				wipConn.rollback();
			throw WrapperException.wrap(e);
		}finally{
			if ( wipConn != null )
				wipConn.commit();
			DBConnMgr.getInstance().releaseConnection(wipConn);
		}
		
	}
	
	

}
