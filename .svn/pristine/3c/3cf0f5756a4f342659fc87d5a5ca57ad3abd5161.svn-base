package com.csc.fsg.life.pw.web.actions.clone;

import java.awt.datatransfer.StringSelection;
import java.util.HashMap;

import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.TableDescriptorManager;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/* Modifications: ENH761, T0103, ENH961, ENH959 */
// ENH961 - rewrite to use PWTask

public class CloneSubsetAction extends BaseAction {
	private static Log _log = PWServerLogManager.getLog(CloneSubsetAction.class
	        .getPackage().getName());

    private PWTask task = null;

    public void process(IRequest reqObj, IResponse out) throws Exception {
		task = new PWTask(out);

		HashMap req = reqObj.getRequest();

		// refactor plan key.
		String planCriteriaStreamOld = getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_OLD_STREAM_KEY);
		PlanCriteriaTO planCriteriaOld = new PlanCriteriaTO(new MapStream(planCriteriaStreamOld));
		
		String planCriteriaStreamNew = getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_NEW_STREAM_KEY);
		PlanCriteriaTO planCriteriaNew = new PlanCriteriaTO(new MapStream(planCriteriaStreamNew));
		/*
		String productPrefix = getRequestParam(req, "product_prefix");
		String tableId = getRequestParam(req, "table_id");
		String variation = getRequestParam(req, "tbl_variance");
		String oldSubset = getRequestParam(req, "source_subset");
		String project = getRequestParam(req, "project_name").toUpperCase();
		String oldSchema = getRequestParam(req, "environment_old");
		String newSchema = getRequestParam(req, "environment_new");
		String userId = getRequestParam(req, "user_id");
		String oldCompany = getRequestParam(req, "old_company");
		String planKey = getRequestParam(req, "plankey");
		*/
		String targetSubset = getRequestParam(req, "target_subset");
		boolean levelOne = getRequestParam(req, "isLevelOne").trim().equals("true");
		
		String parentTableId = getRequestParam(req, "parent_table_id");
		String parentSubset = getRequestParam(req, "parent_subset");
		
		String parentOnlyStr = getRequestParam(req, "parent_only_clone");
		String subsetPrefix = getRequestParam(req, "subsetPrefix");
		String updateParentStr = getRequestParam(req, "updateParent");
		boolean parentOnly = parentOnlyStr!=null && parentOnlyStr.equals("Y");
		
		boolean updateParent = updateParentStr!=null && updateParentStr.equals("Y");

		
		CloneParams params = new CloneParams();

		
		// refactor plan key.
		PlanRowTO planRowOld = new PlanRowTO(planCriteriaOld);
		PlanRowTO planRowNew = new PlanRowTO(planCriteriaNew);
		
		params.setPlanRowOld(planRowOld);
		params.setPlanRowNew(planRowNew);
		params.setProject(planCriteriaNew.getProjectName());
		params.setUser(planCriteriaNew.getUserName());

		/*
		PlanObject oldplan = new PlanObject();
		oldplan.setEnvironment(oldSchema);
		oldplan.setCompany(oldCompany);
		oldplan.setProductCode(productPrefix + "*");

		PlanObject newPlan = new PlanObject();
		newPlan.setEnvironment(newSchema);
		newPlan.setPlanKeyFields(planKey, "|");

		params.setOldPlan(oldplan);
		params.setNewPlan(newPlan);

		params.setProject(project);
		params.setUser(userId);
		params.setTableId(tableId);
		params.setSubset(oldSubset);
		params.setVar(variation);
		*/
		
		params.setLevelOne(levelOne);
		params.setTargetSubset(targetSubset);
		params.setSubsetClone(true);
		
		params.setParentTableId(parentTableId);
		params.setParentSubset(parentSubset);
		
		params.setParentOnly(parentOnly);
		params.setSubsetPrefix(subsetPrefix);
		params.setUpdateParent(updateParent);
		params.setTask(task);

		// TT wmA SPR 6473
		_log.info("User " + planCriteriaNew.getUserName() + " is cloning a subset. project=" + planCriteriaNew.getProjectName().trim());
		_log.info("old key=<" + planCriteriaOld.getFullPlanKey("|") + "> new key =<" + planCriteriaNew.getFullPlanKey("|") + ">");
		_log.info("targetSubset=" + targetSubset + " parentTable=" + parentTableId 
				+ " parentSubset=" + parentSubset + " updateParent=" + Boolean.toString(updateParent)
				+ " parentOnly=" + Boolean.toString(parentOnly) + " prefix=" + subsetPrefix);		

		CloneManager caa = getCloneManager(planRowOld.getEnvironment(),params);
		StringBuffer cloneInfo = new StringBuffer();
		// ENH959 - report statistics and results
		Node node = caa.process(cloneInfo);
		
		if ( !task.isFailed() ) {
			StringBuffer outMsg = new StringBuffer();
			String error = "SUCCESS";
			if ( updateParent ){
				int index = cloneInfo.indexOf("\n");
				error = cloneInfo.substring(0,index);
				cloneInfo = new StringBuffer(cloneInfo.substring(index+1));
			}
			task.getTaskBean().setPayload(cloneInfo.toString());
			
			Environment env = EnvironmentManager.getInstance().getEnvironment(planRowOld.getEnvironment());
			String parentName = null;
			if ( !levelOne ) {
				parentName = env.getTableDescMgr().getDDLName(parentTableId);
				String childName = env.getTableDescMgr().getDDLName(planRowNew.getTablePtrId());
				if ( updateParent && error.equals("SUCCESS") ){
					outMsg.append("Subset Clone is successful and the "+parentName+" parent table is updated.");
				}else{
					String subsetToAssociate = node.getChildren().get(0).getNewSubset();
					if ( updateParent && !error.equals("SUCCESS") ){
						outMsg.append("Subset Clone is successful, however the "+parentName+" parent table is not updated for the following reason(s):\n");
						outMsg.append(error+"\n\n");
					}
					
					// TT wmA SPR 6177 - fix message wording
					outMsg.append("The new " + childName + " subset is '"+ subsetToAssociate+"'.\nPlease update the "+parentName+" parent table to point to the new child subset." +
							"\n\nNOTE: The new "+childName+" subset '"+ subsetToAssociate+"' is copied to the clipboard.\nYou may use the Ctrl-P key combination to paste this subset into the parent table's cell.");
				}
			}else{
				outMsg.append("The subset was cloned successfully.");
			}
			
			outMsg.append("\n");
			CloneStatistics stats = caa.getStatistics();
			if ( stats.totalSubsetsCloned > 0 )
				outMsg.append("\nCloned " + stats.totalSubsetsCloned + " table subset(s)");
			if ( stats.totalRowsCloned > 0 )
				outMsg.append("\nInserted " + stats.totalRowsCloned + " table subset row(s) into the WIP");
			if ( stats.parentRowsInserted > 0 ) {
				if ( levelOne )
					outMsg.append("\nInserted " + stats.parentRowsInserted + " Plan row(s) into the WIP (T000X)");
				else
					outMsg.append("\nInserted " + stats.parentRowsInserted + " parent row(s) into the WIP (" + parentName + ")");
			}
			if ( stats.parentRowsUpdated > 0 ) {
				if ( levelOne )
					outMsg.append("\nUpdated " + stats.parentRowsUpdated + " Plan row(s) in the WIP (T000X)");
				else
					outMsg.append("\nUpdated " + stats.parentRowsUpdated + " parent row(s) in the WIP (" + parentName + ")");
			}
			
			task.succeeded(outMsg.toString());
		}
	}
    
    private CloneManager getCloneManager(String envId,CloneParams params){
//  	  if (EnvironmentManager.getInstance().getEnvironment(envId).isCompDesigner())
//  		  return new CDCloneManager(params);
//  	  else
  		  return new CloneManager(params);
  	}
}
