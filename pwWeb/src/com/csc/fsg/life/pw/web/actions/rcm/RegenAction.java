
package com.csc.fsg.life.pw.web.actions.rcm;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.HashMap;

import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.actions.rcm.beans.AuditAssistent;
import com.csc.fsg.life.pw.web.actions.rcm.beans.AuditRow;
import com.csc.fsg.life.pw.web.actions.rcm.service.RemoteService;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.TableDescriptorManager;
import com.csc.fsg.life.pw.web.io.WIPRow;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/** CCCV-D988(1,4) - to add audit for guideline generation and to have a locking mechanism to prohibit multiple users from applying changes.*/

/* Modifications: T0091 , CCCV-E768*/

public class RegenAction extends BaseAction {
	private Environment environment = null;
	private String company = null;
	private String  function = null;
	private String  project = null;
	private String  userId = null;

	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();
		String envId = getRequestParam(req, "environment");
		company = getRequestParam(req, "company");
		function = getRequestParam(req, "function");
		project = getRequestParam(req, "project");
		userId = reqObj.getUser().getUserId();
		StringBuffer errors = new StringBuffer();
		Connection mfConn = null;
		Connection applConn = null;
		Statement st = null;
		boolean failedWip = false;
		String errorMsg = "";
		try{
			environment = EnvironmentManager.getInstance().getEnvironment(envId);
			mfConn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
			applConn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
			st = applConn.createStatement();

			String concurrentMsg = WIPRow.getPromotionAlreadyInProgressMessage(environment, null, false);
			if( concurrentMsg != null ){
				errors.append(concurrentMsg);
			}else{
				String table = null;
				String sqlInsert ="INSERT into APPL.COMMONWIP values ('"+environment.getId()+"','T055X','055','"+company+"','L','L','L','L','L','L','L','"+project+"','"+userId+"','"+userId+"','9999-01-01-00.00.00.000000','L','L','L','L','L')";
				st.execute(sqlInsert);
			    RemoteService rs = new RemoteService(environment, System.currentTimeMillis()+"", reqObj.getUser().getUserId());
			    if (function.equalsIgnoreCase("Commutations")){
			    	rs.regenerateCommutation(mfConn, company, errors);
			    	table = "T055X1";
			    }
			    else{
			    	rs.regenerateReservers(mfConn, company, errors);
			    	table = "TW70X1";
			    }
			    updateAuditLog(table);
			    environment.getAssistent().clearRowCountCache();
			}
	
        }finally{
        	try{
        		unlockWIP(st);
        	}catch (Exception e) {
        		failedWip = true;
        		if (errors.length()==0){
        			errorMsg =" ERROR: Regeneration successful but could not unlock WIP row \n"+ e.toString();
        		}else{
        			errorMsg =" ERROR: Regeneration failed and also could not unlock WIP row \n"+errors.toString()+"\n"+e.toString();
        		}
			}finally{
				Utils.closeStatement(st);
			}

            DBConnMgr.getInstance().releaseConnection(mfConn);
            DBConnMgr.getInstance().releaseConnection(applConn);
        }

        if(failedWip){
        	out.print(errorMsg);
        }else{
        	if (errors.length()>0)
    			out.print(function+" Regeneration Failed with following reasons: \n"+errors.toString());
        	else
        		out.print("Successfully regenerated "+function+".");
        }
	}

	private void unlockWIP(Statement st) throws SQLException {
		st.execute("DELETE from APPL.COMMONWIP where ENVIRONMENT = '"+environment.getId()+"' and OPERATION = 'L' ");
	}

	private void updateAuditLog(String table) throws Exception {
		ArrayList<AuditRow> auditRows = new ArrayList<AuditRow>();
		AuditRow ar = buildAuditRow(table);
		auditRows.add(ar);
		AuditAssistent auditWriter = new AuditAssistent(environment.getId(),
				auditRows);
		auditWriter.batchSave();
	}


	private AuditRow buildAuditRow(String table) {
		AuditRow ar = new AuditRow();
		ar.setEnvironment(environment.getId());
		ar.setCompanyCode(company);
		ar.setTableId(TableDescriptorManager.getTableId(table));
		ar.setDdlName(table);
		ar.setOperation("REGEN");
		ar.setPromoteUserId(userId);
		ar.setChangeUserId(userId);
		ar.setProjectName(project);
		ar.setNewConcatKey("NEW_CK");
		ar.setNewData("NEW_DATA");
		ar.setOldConcatKey("OLD_CK");
		ar.setOldData("OLD_DATA");
		ar.setTimestamp((new Timestamp((new java.util.Date()).getTime())).toString());
		return ar;
	}

}
