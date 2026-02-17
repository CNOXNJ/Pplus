package com.csc.fsg.life.pw.web.actions;

import java.util.*;

import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.web.actions.wizards.WizardUtils;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.io.*;

/* Modifications: T0103, CCCV-E501,T0120 */
// CCCV-E501 - remove commented code

public class SummaryFilterSpecAction extends BaseAction {

	public void process(IRequest reqObj,IResponse out) throws Exception
	{
		HashMap req = reqObj.getRequest();
		
		// refactor plan key.
		String planCriteriaStream = getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
	
		boolean brccFilter = (getRequestParam(req, "brccFilter") != null) ? true : false;
		SummaryFilterSpecContext context = new SummaryFilterSpecContext(brccFilter, planCriteria.getEnvironment());
		
		if (planCriteria.getEnvironment().equals(""))
			return;
		else if (planCriteria.getCompanyCode().equals("")){
			Hashtable<String, String> companies = WizardUtils.getCompaniesWithViewAuthority(context.getCompanyCodes(planCriteria), reqObj.getUser(), planCriteria.getEnvironment());
			out.print(context.formatToKeyNamePairs(new TreeMap<String, String>(companies)));
		}
		else if (planCriteria.getProductCode().equals(""))
			out.print(context.getProductCodes(planCriteria));
		else if (planCriteria.getPlanCode().equals(""))
			out.print(context.getPlanCodes(planCriteria));
		else if (planCriteria.getIssueState().equals(""))
			out.print(context.getIssueStates(planCriteria));
		else if (planCriteria.getLineOfBusiness().equals(""))
			out.print(context.getLinesOfBusiness(planCriteria));
		else if (planCriteria.getEffectiveDate().equals(""))
			out.print(context.getEffectiveDates(planCriteria));
	}
}
