package com.csc.fsg.life.pw.web.actions;

import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.web.actions.tree.TreeWriter;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.InfoException;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/* Modifications: T0103, T0091, ENH961, ENH959 ,T0120*/
// ENH961 - rewritten to start a task and set status in task.

public class PlanFilterAction extends BaseAction {

	private static Log _log = PWServerLogManager.getLog(PlanFilterAction.class.getPackage().getName());
    private PWTask task = null;

	public void process(IRequest reqObj, IResponse out) throws Exception {
		task = new PWTask(out);
		// refactor plan key.
		String planCriteriaStream = getRequestParam(reqObj.getRequest(), PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
		planCriteria.setLoadNP(true);

		Vector<String> compCodesVector = new Vector<String>();
		if (planCriteria.getCompanyCode().length() > 0) {
			compCodesVector.add(planCriteria.getCompanyCode());
		} else {
			compCodesVector = getCompanyCodesFromSecurityProfile(reqObj.getUser(), planCriteria.getEnvironment());
		}

		String orphans = getRequestParam(reqObj.getRequest(), "orphans");
		boolean includeOrphans = (orphans != null) && orphans.equals("true");

		_log.info("PlanFilterAction: <" + planCriteria.getFullPlanKey("|") + "> orphans=" + Boolean.toString(includeOrphans));
		long stTime = System.currentTimeMillis();
		List<PlanCriteriaTO> list = new ArrayList<PlanCriteriaTO>();
		list.add(planCriteria);
		try {
			task.getTaskBean().setPayload(TreeWriter.getStream(list, compCodesVector, includeOrphans, task,reqObj.getUser()));
			_log.info("Total time taken for tree request "+(System.currentTimeMillis()-stTime)+" msec");
			task.succeeded("Success");
		// ENH961 -catch InfoException
		} catch (InfoException e) {
			_log.error(e.getMessage());
			task.failed(e.getMessage());
		} catch (Exception e) {
			_log.error("", e);
			// ENH959 - use task.failed(Throwable t)
			task.failed(e);
		}
		/*
		String changes = getRequestParam(reqObj.getRequest(), "changes");
		HashMap treeKey = getTreeKey(reqObj.getRequest(), reqObj.getUser());

		long stTime = System.currentTimeMillis();

		ArrayList list = new ArrayList();
		list.add(treeKey);

		if (changes.equalsIgnoreCase("with"))
			out.println(TreeWriter.getStream(list, "with", true));
		else
			out.println(TreeWriter.getStream(list, "without", true));
		
		//out.writeToFile("D:\\WMA_TREE.txt");
		System.out.println("Total time taken for tree request "
		        + (System.currentTimeMillis() - stTime) + " msec");
		*/
	}

	/*
	public HashMap getTreeKey(HashMap params, User user) throws Exception {
		HashMap treeKey = new HashMap();

		String schema = getRequestParam(params, "environment");
		String[] companycodes = getRequestParams(params, "company");
		String[] productcodes = getRequestParams(params, "product");
		String[] plancodes = getRequestParams(params, "plan_code");
		String[] lobcodes = getRequestParams(params, "lob");
		String[] issuedStates = getRequestParams(params, "issue_state");
		String[] eftDates = getRequestParams(params, "eff_date");
		String[] projects = getRequestParams(params, "Projects");
		String[] orphans = getRequestParams(params, "orphans"); 
		String filter = getRequestParam(params, "filter");

		treeKey.put("schema", schema);

		Vector compCodesVector = new Vector();
		if (companycodes != null) {
			for (int i = 0; i < companycodes.length; i++)
				compCodesVector.add(companycodes[i]);
		} else {
			compCodesVector = getCompanyCodesFromSecurityProfile(user, schema);
		}

		treeKey.put("company_code", compCodesVector);

		if (productcodes != null && productcodes.length > 0) {
			String product = productcodes[0];
			String product_prefix = product.substring(0, 1);
			String product_suffix = product.substring(1, 2);

			treeKey.put("product_prefix", product_prefix);
			treeKey.put("product_suffix", product_suffix);
		}

		if (plancodes != null && plancodes.length > 0) {
			String planCode = plancodes[0];
			treeKey.put("plan_code", planCode);
		}

		if (issuedStates != null && issuedStates.length > 0) {
			String issuedState = issuedStates[0];
			treeKey.put("issue_state", issuedState);
		}

		if (lobcodes != null && lobcodes.length > 0) {
			String lobcode = lobcodes[0];
			treeKey.put("line_of_business", lobcode);
		}

		if (eftDates != null && eftDates.length > 0) {
			String eftDate = eftDates[0];
			treeKey.put("effective_date", eftDate);
		}

		if (!filter.trim().equals("whereused")) {
			Vector vprojects = new Vector();
			IOTokenizer str = new IOTokenizer(projects[0], "\t");
			String nxt = null;

			while (str.hasMoreTokens()) {
				nxt = str.nextToken();
				if (nxt.trim().length() > 0)
					vprojects.add(nxt);
			}

			if (!vprojects.isEmpty())
				treeKey.put("projects", vprojects);
			
			if (orphans!=null && orphans.length>0)
				treeKey.put("orphans", orphans[0]);
		}

		return treeKey;
	}
	*/

	private Vector<String> getCompanyCodesFromSecurityProfile(User currentUser,
	        String envId) throws Exception {

		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		Map<String, String> comps = environment.getAssistent().getCompanyCodesAndNames();
		Vector<String> authComps = new Vector<String>();
		for (Iterator itr = comps.keySet().iterator(); itr.hasNext();) {

			String compId = (String) itr.next();
			if (currentUser
			        .isPermitted(envId, compId, PolicyConstants.VIEW))
				authComps.add(compId);
		}
		return authComps;
	}

}
