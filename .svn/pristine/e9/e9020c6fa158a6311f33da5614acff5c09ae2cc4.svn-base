package com.csc.fsg.life.pw.client.wizards;

import java.util.HashMap;

import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;

/* Modifications: T0103, T0091 */

public class WizardController {

	ProductWizardApplet applet;

	HttpComm httpComm;

	String msg;

	int resultCode = -1;

	public WizardController(ProductWizardApplet applet) {
		this.applet = applet;
		httpComm = applet.getHttpComm();
	}

	public String getData(String tableId, PlanCriteriaTO planCriteria, String company) 
	{
		httpComm.addFormParameter(PlanCriteriaTO.ENVIRONMENT_KEY, planCriteria.getEnvironment());
		httpComm.addFormParameter(PlanCriteriaTO.COMPANY_CODE_KEY, company);
		httpComm.addFormParameter("to_do", "Load");
		httpComm.addFormParameter("table_id", tableId);
		httpComm.addFormParameter(PlanCriteriaTO.USER_NAME_KEY, planCriteria.getUserName());
		return post(httpComm);	
	}

	public String getData(String schema,String company,String table) 
	{
		httpComm.addFormParameter(PlanCriteriaTO.ENVIRONMENT_KEY, schema);
		httpComm.addFormParameter(PlanCriteriaTO.COMPANY_CODE_KEY, company);
		httpComm.addFormParameter("table_id", table);
		httpComm.addFormParameter("to_do", "Load");
		httpComm.addFormParameter(PlanCriteriaTO.USER_NAME_KEY, applet.getUserId());
		return post(httpComm);

	}

	private String post(HttpComm httpComm) {
		StringBuffer results = new StringBuffer();
		try {
			httpComm.addFormParameter(Actions.ACTION, Actions.BaseWizardAction);
			resultCode = httpComm.postForm(results, false);
		} catch (Exception e) {
			// TODO: handle exception
		}
		msg = httpComm.getMessage();
		return results.toString();
	}

	public String getFieldData(String tableId, String field, PlanCriteriaTO planCriteria, HashMap<String, String> parameters) 
	{
		httpComm.addFormParameter(PlanCriteriaTO.ENVIRONMENT_KEY, planCriteria.getEnvironment());
		httpComm.addFormParameter(PlanCriteriaTO.COMPANY_CODE_KEY, planCriteria.getCompanyCode());
		httpComm.addFormParameter("table_id", tableId);
		httpComm.addFormParameter("to_do", "getData");
		httpComm.addFormParameter(PlanCriteriaTO.USER_NAME_KEY, planCriteria.getUserName());
		httpComm.addFormParameter("field_name", field);
		if (parameters == null) {
			parameters = new HashMap<String, String>();
		}
		parameters.put(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
		httpComm.addFormParameter("parameters", parameters.toString());
		return post(httpComm);	
	}

	public String getFieldData(String schema,String company,String table,String field,String param) 
	{
		httpComm.addFormParameter(PlanCriteriaTO.ENVIRONMENT_KEY, schema);
		httpComm.addFormParameter(PlanCriteriaTO.COMPANY_CODE_KEY, company);
		httpComm.addFormParameter("table_id", table);
		httpComm.addFormParameter("to_do", "getData");
		httpComm.addFormParameter(PlanCriteriaTO.USER_NAME_KEY, applet.getUserId());
		httpComm.addFormParameter("field_name", field);
		httpComm.addFormParameter("parameters", param);
		return post(httpComm);
	}

	public String sendData(String tableId, PlanCriteriaTO planCriteria, String data) 
	{
		httpComm.addFormParameter(PlanCriteriaTO.ENVIRONMENT_KEY, planCriteria.getEnvironment());
		httpComm.addFormParameter(PlanCriteriaTO.COMPANY_CODE_KEY, planCriteria.getCompanyCode());
		httpComm.addFormParameter("table_id", tableId);
		httpComm.addFormParameter("to_do", "Save");
		httpComm.addFormParameter(PlanCriteriaTO.USER_NAME_KEY, planCriteria.getUserName());
		httpComm.addFormParameter(PlanCriteriaTO.PROJECT_NAME_KEY, planCriteria.getProjectName());
		HashMap<String, String> parameters = new HashMap<String, String>();
		parameters.put(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
		httpComm.addFormParameter("parameters", parameters.toString());
		httpComm.addFormParameter("send_data", data);
		return post(httpComm);	
	}

	public String sendData(String schema,String company,
									String table,String param,String project)
	{
		httpComm.addFormParameter(PlanCriteriaTO.ENVIRONMENT_KEY, schema);
		httpComm.addFormParameter(PlanCriteriaTO.COMPANY_CODE_KEY, company);
		httpComm.addFormParameter("table_id", table);
		httpComm.addFormParameter("to_do", "Save");
		httpComm.addFormParameter(PlanCriteriaTO.USER_NAME_KEY, applet.getUserId());
		if (project != null)
			httpComm.addFormParameter(PlanCriteriaTO.PROJECT_NAME_KEY, project);
		httpComm.addFormParameter("send_data", param);
		return post(httpComm);
	}

	public String getMsg() {
		return msg;
	}

	public int getResultCode() {
		return resultCode;
	}

}
