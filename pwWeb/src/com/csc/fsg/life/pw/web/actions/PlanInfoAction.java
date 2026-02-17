package com.csc.fsg.life.pw.web.actions;

import java.util.*;

import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;

import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.io.*;

/* Modifications: T0103, T0091 */

public class PlanInfoAction extends BaseAction {

	// private String toHighValues(String s) {
	//
	// int len = s.length();
	// StringBuffer sb = new StringBuffer(len);
	// for (int i = 0; i < len; i++)
	// sb.append(Constants.HIGHVALUES_1_BYTE);
	// return sb.toString();
	// }

	/*
	private Vector<String> getProjectsVector(HashMap req) {

		Vector<String> v = new Vector<String>();
		String projects = getRequestParam(req, "projects");

		if (projects != null) {
			IOTokenizer iot = new IOTokenizer(projects, "\t");
			String proj = null;
			while (iot.hasMoreTokens()) {
				proj = iot.nextToken().trim();
				if (proj.length() > 0) {
					v.add(proj);
				}
			}
			if (v.get(0).equalsIgnoreCase("None")) {
				v.removeAllElements();
				v.trimToSize();
				return v;
			}
		}

		String project = getRequestParam(req, "project");
		if (project != null) {
			if (!v.contains(project.trim())) {
				v.add(project.trim());
			}
		}
		v.trimToSize();
		return v;
	}
	*/
	
	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();

		out.setContentType("text/tab-separated-values");

		
		// refactor plan key.
		String planCriteriaStream = getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
		planCriteria.setTablePtrId(null);
		PlanTableStream pts = new PlanTableStream(planCriteria, out);
		pts.getPlanTableData(0);
		/*
		String issueStates = getRequestParam(req, "issue_state");
		String lob = getRequestParam(req, "lob");
		String prdSuffix = getRequestParam(req, "product_suffix");
		String companyKey = getRequestParam(req, "company_code") + "|"
		        + getRequestParam(req, "product_prefix") + "|" + prdSuffix
		        + "|" + getRequestParam(req, "plan_code") + "|" + issueStates
		        + "|" + lob + "|" + getRequestParam(req, "effdate") + "|"
		        + getRequestParam(req, "plantype");

		String envId = getRequestParam(req, "environment");
		
		PlanTableStream plnStream = new PlanTableStream(out,EnvironmentManager.getInstance().getEnvironment(envId));

		HashMap treeKey = new HashMap(9);

		PlanTableStream.fillKey(envId, companyKey, treeKey);

		if ((getRequestParam(req, "changes") != null)
		        && (getRequestParam(req, "changes").trim().equals("with") || getRequestParam(
		                req, "changes").trim().equalsIgnoreCase("only"))) {
			Vector projectsVector = getProjectsVector(req);
			if (projectsVector.size() > 0)
				treeKey.put("projects", projectsVector);
			plnStream.getPlanTableDataWithMerging(treeKey, 0);

		} else if ((getRequestParam(req, "changes") != null)
		        && getRequestParam(req, "changes").trim().equals("without")) {
			plnStream.getPlanTableDataWithoutMerging(treeKey, 0);
		}
		*/
	}

}
