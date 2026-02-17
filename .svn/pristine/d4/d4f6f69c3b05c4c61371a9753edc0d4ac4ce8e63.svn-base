package com.csc.fsg.life.pw.web.actions;

import java.util.HashMap;

import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.web.avm.*;
import com.csc.fsg.life.pw.web.controller.*;

/* Modifications: T0103 */

public class PlanNameAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();
		// refactor plan key.
		String planStream = getRequestParam(req, PlanTO.PLAN_STREAM_KEY);
		PlanTO plan = new PlanTO(new MapStream(planStream));
		boolean response = PlanNameAssistent.setPlanName(plan,"UPDATE");
		if (!response)
			throw new Exception("Plan rename failed");
		else
			out.print("The plan was renamed successfully.");			
		/*
		String environment = getRequestParam(req, "ENVIRONMENT");
		String company = getRequestParam(req, "COMPANY");
		String productCode = getRequestParam(req, "PRODUCT");
		String planCode = getRequestParam(req, "PLAN");
		String issueState = getRequestParam(req, "ISSUE_STATE");
		String lob = getRequestParam(req, "LOB");
		String effectiveDate = getRequestParam(req, "EFFECTIVE_DATE");
		String planType = getRequestParam(req, "PLAN_TYPE");
		String planName = getRequestParam(req, "PLAN_NAME");

		if (environment == null)
			throw new Exception("Environment cannot be null");

		if (company == null)
			throw new Exception("Company cannot be null");

		if (planName == null)
			throw new Exception("Plan name cannot be null");

		PlanObject po = new PlanObject(environment, company, productCode,
		        planCode, issueState, lob, effectiveDate, planType);

		boolean response = PlanNameAssistent
		        .setPlanName(planName, po, "UPDATE");

		if (!response)
			throw new Exception("Plan rename failed");
		else
			out.print("Successfully renamed the plan");
		*/
	}
}
