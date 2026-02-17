package com.csc.fsg.life.pw.web.actions;

import java.util.HashMap;
import java.util.Iterator;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.InfoException;
import com.csc.fsg.life.pw.web.io.pointermaintenance.RenameSubsetAssistent;
import com.csc.fsg.life.pw.web.io.pointermaintenance.RenameSubsetStatistics;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/* Modifications: ENH961, ENH959 */
// ENH961 - rewrite to use PWTask

public class RenameSubsetAction extends BaseAction {
	private static Log _log = PWServerLogManager.getLog(RenameSubsetAction.class
	        .getPackage().getName());

    private PWTask task = null;

    public void process(IRequest reqObj, IResponse out) throws Exception {
		task = new PWTask(out);

		HashMap req = reqObj.getRequest();

		try {
			String envId = BaseAction.getRequestParam(req, "environment");
			if (envId == null || envId.trim().length() == 0)
				throw new Exception("envId is null");
	
			String company = BaseAction.getRequestParam(req, "company");
			if (company == null || company.trim().length() == 0)
				throw new Exception("company is null");
	
			String project_name = BaseAction.getRequestParam(req, "project_name");
			if (project_name == null || project_name.trim().length() == 0)
				throw new Exception("project_name is null");
	
			String subset_name = BaseAction.getRequestParam(req, "subset_name");
			if (subset_name == null || subset_name.trim().length() == 0)
				throw new Exception("subset_name is null");
	
			String new_subset_name = BaseAction.getRequestParam(req,
			        "new_subset_name");
			if (new_subset_name == null || new_subset_name.trim().length() == 0)
				throw new Exception("new_subset_name is null");
	
			String user_id = BaseAction.getRequestParam(req, "user_id");
			if (user_id == null || user_id.trim().length() == 0)
				throw new Exception("user_id is null");
	
			String prd_prefix = BaseAction.getRequestParam(req, "prd_prefix");
			if (prd_prefix == null || prd_prefix.trim().length() == 0)
				throw new Exception("prd_prefix is null");
	
			String table_id = BaseAction.getRequestParam(req, "table_id");
			if (table_id == null || table_id.trim().length() == 0)
				throw new Exception("table_id is null");	
			
			RenameSubsetAssistent rsa = new RenameSubsetAssistent(EnvironmentManager.getInstance().getEnvironment(envId),
			        company.trim(), user_id.trim(), project_name.trim().toUpperCase());
			rsa.renameSubset(table_id.trim(), prd_prefix.trim(),
			        subset_name.trim(), new_subset_name.trim(), task);
			// ENH959 - report statistics        
			Environment env = EnvironmentManager.getInstance().getEnvironment(envId);
			String tableName = env.getTableDescMgr().getDDLName(table_id);
			RenameSubsetStatistics stats = rsa.getStatistics();
			StringBuffer msg = new StringBuffer("The subset was renamed successfully.\n");
			if ( stats.totalInserted > 0 )
				msg.append("\nInserted " + rsa.getStatistics().totalInserted + " " + tableName + " table row(s) into the WIP");
			if ( stats.totalUpdated > 0 )
				msg.append("\nUpdated " + rsa.getStatistics().totalUpdated + " " + tableName + " table row(s) in the WIP");
			if ( stats.planRowsInserted > 0 )
				msg.append("\nInserted " + rsa.getStatistics().planRowsInserted + " T000X Plan table row(s) into the WIP");
			if ( stats.planRowsUpdated > 0 )
				msg.append("\nUpdated " + rsa.getStatistics().planRowsUpdated + " T000X Plan table row(s) in the WIP");
			String parentList = "";
			for ( String parent : stats.parentTables ) {
				if ( parentList.length() > 0 )
					parentList += ", ";
				parentList += parent;
			}
			if ( stats.parentRowsInserted > 0 )
				msg.append("\nInserted " + rsa.getStatistics().parentRowsInserted + " " + parentList + " parent table row(s) into the WIP");
			if ( stats.parentRowsUpdated > 0 )
				msg.append("\nUpdated " + rsa.getStatistics().parentRowsUpdated + " " + parentList + " parent table row(s) in the WIP");
			task.succeeded(msg.toString());
		// ENH961 -catch InfoException
		} catch (InfoException e) {
			task.failed(e.getMessage());
			_log.error(e.getMessage());
		} catch (Exception e) {
			task.failed(e);
			_log.error("RenameSubsetAction", e);
		}
	}

}
