package com.csc.fsg.life.pw.web.actions.clone;

import java.util.HashMap;

import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.util.IOTokenizer;
import com.csc.fsg.life.pw.web.controller.PWTask;

/* Modifications: ENH761, T0103, T0091, ENH961, ENH959 */

public class CloneParams {

	// refactor plan key.
	private PlanRowTO planRowNew = null;
	private PlanRowTO planRowOld = null;
	
	/*
	private PlanObject newPlan = null;

	private PlanObject oldPlan = null;

	private boolean isSubsetClone = false;

	private String subset = null;

	private String tableId = null;

	private String var = null;
	*/

	private String project = null;
	private boolean isSubsetClone = false;
	private boolean isLevelOne = false;

	private String user = null;

	private boolean allNewSubsets = false;

	private String targetSubset = null;

	private HashMap<String, String> changedTables = new HashMap<String, String>();

	private boolean isCloneAcrossCompREnv = false;
	
	private String parentTableId = null;
	
	private String parentSubset = null;
	
	private boolean parentOnly = false;

	private String subsetPrefix = null;
	
	private boolean updateParent = false;
	
	// ENH961
    private PWTask task = null;

	public boolean isLevelOne() {
		return isLevelOne;
	}

	/*
	public PlanObject getNewPlan() {
		return newPlan;
	}

	public PlanObject getOldPlan() {
		return oldPlan;
	}
	public String getSubset() {
		return subset;
	}

	public String getTableId() {
		return tableId;
	}

	public String getVar() {
		return var;
	}
	*/

	public String getProject() {
		return project.toUpperCase();
	}

	public String getUser() {
		return user.toUpperCase();
	}

	// ENH959 - change method name to setLevelOne
	public void setLevelOne(boolean isLevelOne) {
		this.isLevelOne = isLevelOne;
	}

	/*
	public void setNewPlan(PlanObject object) {
		newPlan = object;
	}

	public void setOldPlan(PlanObject object) {
		oldPlan = object;
	}

	public void setSubset(String string) {
		subset = string;
	}

	public void setTableId(String string) {
		tableId = string;
	}

	public void setVar(String string) {
		var = string;
	}
	*/

	public void setProject(String string) {
		project = string;
	}

	public void setUser(String string) {
		user = string;
	}

	public boolean isSubsetClone() {
		return isSubsetClone;
	}

	public void setSubsetClone(boolean b) {
		isSubsetClone = b;
	}

	public String getTargetSubset() {
		return targetSubset;
	}

	public void setTargetSubset(String string) {
		targetSubset = string;
	}

	public boolean isAllNewSubsets() {
		return allNewSubsets;
	}

	public void setAllNewSubsets(boolean allNewSubsets) {
		this.allNewSubsets = allNewSubsets;
	}

	public HashMap<String, String> getChangedTables() {
		return changedTables;
	}

	public void setChangedTables(String tablesList) {
		if (tablesList != null && tablesList.trim().length() > 0) {

			IOTokenizer iot = new IOTokenizer(tablesList, "\t");
			while (iot.hasMoreTokens()) {
				String line = iot.nextToken();
				if (line != null && line.indexOf("-") == -1)
					continue;
				IOTokenizer iot2 = new IOTokenizer(line, "-");
				String ddlName = iot2.nextToken();
				String tableId = ddlName.substring(1, ddlName.length() - 1);
				iot2.nextToken();
				iot2.nextToken();
				String variation = iot2.nextToken();
				changedTables.put(tableId.trim() + "|" + variation.trim(),
				        tableId.trim() + "|" + variation.trim());
			}
		}
	}

	public boolean isCloneAcrossCompREnv() {
		return isCloneAcrossCompREnv;
	}

	public void setCloneAcrossCompREnv(boolean isCloneAcrossCompREnv) {
		this.isCloneAcrossCompREnv = isCloneAcrossCompREnv;
	}

	public String getParentTableId() {
		return parentTableId;
	}

	public void setParentTableId(String parentTableId) {
		this.parentTableId = parentTableId;
	}

	public String getParentSubset() {
		return parentSubset;
	}

	public void setParentSubset(String parentSubset) {
		this.parentSubset = parentSubset;
	}

	public boolean isParentOnly() {
		return parentOnly;
	}

	public void setParentOnly(boolean parentOnly) {
		this.parentOnly = parentOnly;
	}

	public String getSubsetPrefix() {
		return subsetPrefix;
	}

	public void setSubsetPrefix(String subsetPrefix) {
		this.subsetPrefix = subsetPrefix;
	}

	public boolean isUpdateParent() {
		return updateParent;
	}

	public void setUpdateParent(boolean updateParent) {
		this.updateParent = updateParent;
	}

	public PlanRowTO getPlanRowNew() {
		return planRowNew;
	}

	public void setPlanRowNew(PlanRowTO planRowNew) {
		this.planRowNew = planRowNew;
	}

	public PlanRowTO getPlanRowOld() {
		return planRowOld;
	}

	public void setPlanRowOld(PlanRowTO planRowOld) {
		this.planRowOld = planRowOld;
	}

	// ENH961
	public PWTask getTask() {
		return task;
	}

	public void setTask(PWTask task) {
		this.task = task;
	}
}
