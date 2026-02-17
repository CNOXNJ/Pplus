package com.csc.fsg.life.pw.web.actions.clone;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.TreeMap;

import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.web.actions.wizards.WizardUtils;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;

/* Modifications: T0103 */

public class CloneWizardFilterAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();
		String result = null;

		// refactor plan key.
		String planCriteriaStream = getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
		Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
		CloneWizardFilterAssistent ca = new CloneWizardFilterAssistent(environment);
		
		if (planCriteria.getEnvironment().equals(""))
			return;
		else if (planCriteria.getCompanyCode().equals(""))
			if(planCriteria.isForNew()){
				Hashtable<String, String> planKeyHash = WizardUtils.getCompaniesWithTableUpdatable(ca.getCompanyCodesNew(planCriteria), reqObj.getUser(), planCriteria.getEnvironment(), "000");
				result = ca.formatToKeyNamePairs(new TreeMap<String, String>(planKeyHash));
			}
			else
				result = ca.getCompanyCodes(planCriteria);
		else if (planCriteria.getProductCode().equals(""))
			result = ca.getProductCodes(planCriteria);
		else if (planCriteria.getPlanCode().equals(""))
			result = ca.getPlanCodes(planCriteria);
		else if (planCriteria.getIssueState().equals(""))
			result = ca.getIssueStates(planCriteria);
		else if (planCriteria.getLineOfBusiness().equals(""))
			result = ca.getLinesOfBusiness(planCriteria);
		else if (planCriteria.getEffectiveDate().equals(""))
			result = ca.getEffectiveDates(planCriteria);
		else
			result = ca.getCount(planCriteria);
		
		out.setContentType("text/tab-separated-values");
		out.print(result);
		/*	
		if ((environment != null) && (planType != null)
			&& (company != null) && (product != null)
			&& (plan_code != null) && (issue_state != null)
			&& (lob != null) && (effDate != null) ) {
			result = ca.getCount(environment, planType, company, product,
								 plan_code, issue_state, lob, effDate
								 );
		} else if ((environment != null) && (planType != null)
		        && (company != null) && (product != null)
		        && (plan_code != null) && (issue_state != null)
		        && (lob != null)) {
			result = ca.sendEffectiveDates(environment, planType, company,
										   product, plan_code, issue_state,
										   lob);
		} else if ((environment != null) && (planType != null)
		        && (company != null) && (product != null)
		        && (plan_code != null) && (issue_state != null)) {
			result = ca.sendLOBs(environment, planType, company, product,
			        plan_code, issue_state);
		} else if ((environment != null) && (planType != null)
		        && (company != null) && (product != null)
		        && (plan_code != null)) {
			result = ca.sendIssueStates(environment, planType, company,
			        product, plan_code);
		} else if ((environment != null) && (planType != null)
		        && (company != null) && (product != null)) {
			result = ca.sendPlanCodes(environment, planType, company,
									  product);
		} else if ((environment != null) && (planType != null)
		        && (company != null)) {
			result = ca.sendProductCodes(environment, planType, company);
		} else if ((environment != null) && (planType != null)) {
			String forNewStr = getRequestParam(req, "forNew");
			boolean forNew = (forNewStr!=null && forNewStr.equalsIgnoreCase("Y")) ? true:false;
			if (forNew)
				result = ca.sendNewCompanyCodes(environment, planType);
			else
				result = ca.sendCompanyCodes(environment, planType);
		}
		*/
	}
}
