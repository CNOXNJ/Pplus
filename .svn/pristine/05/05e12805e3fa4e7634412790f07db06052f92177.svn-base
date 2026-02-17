package com.csc.fsg.life.pw.web.actions;

import java.io.*;
import java.util.*;

import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;

import com.csc.fsg.life.pw.common.util.IOTokenizer;
import com.csc.fsg.life.pw.web.actions.rcm.beans.ValidateBean;

import com.csc.fsg.life.pw.web.controller.*;



/* Modifications: T0103, ENH961 */
// ENH961 make HTML report formats consistent

public class ValidatePlanAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception {
		
		HashMap req = reqObj.getRequest();

		try {
			out.setContentType("text/html");
			String planCriteriaStream = getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
			
		
			String envId = planCriteria.getEnvironment();
			String company = planCriteria.getCompanyCode();
			List<String> projects = planCriteria.getProjects();
			
			StringBuffer sb = new StringBuffer();
			sb.append("<HTML>");
			sb.append("<HEAD><TITLE>Plan Validation Report</TITLE>\n");
			sb.append("<style type='text/css'>\n" 
					+ ".table  {color:#000000; background:#FFFFFF;font-family:arial;font-size:9pt;}\n"
					+ ".row    {color:#000000; background:#FFFFFF;font-family:arial;font-size:9pt;}\n"		
					+ ".normal {color:#000000; font-family:arial;font-size:9pt;}\n"		
					+ ".error  {color:#000000; background:#FF6A6A;font-family:arial;font-size:9pt;}\n"
					+ "</style>\n"
					+"</HEAD>");
			sb.append("<BODY>");
			sb.append("<H2><CENTER><U>PLAN VALIDATION REPORT</U></CENTER></H2>");
			sb.append("<H4>Environment: "
			            + envId
			            + "&nbsp&nbsp&nbsp&nbsp&nbspCompany: "
			            + company
			            + "&nbsp&nbsp&nbsp&nbsp&nbspProduct Prefix: "
			            + planCriteria.getProductPrefix() + "</H4>");
			
			
			if ( projects != null && !projects.isEmpty()){
				StringBuffer projectsStr = new StringBuffer();
				for (int i=0; i < projects.size(); i++) {
					projectsStr.append(projects.get(i).trim());
					if ( i < (projects.size()-1) )
						projectsStr.append(", ");
				}
				
				if (projects.size()==1)
					sb.append(" <H4>Plan Validation includes the '"+ projectsStr +"' WIP project.</H4>");
				else
					sb.append(" <H4>Plan Validation includes the following WIP projects: "+projectsStr+"</H4>");
			}else{
				sb.append("<H4>No WIP project is included in the Plan Validation.</H4>");
			}
			
		
			out.println(sb.toString(),true);
			
			List<PlanCriteriaTO> plans = new ArrayList<PlanCriteriaTO>();
			plans.add(planCriteria);

			ValidateBean validateBean = new ValidateBean(envId,company,projects,plans,out,false);
			validateBean.validate();
			
		} catch (Exception e) {
			StringWriter sw = new StringWriter();
			e.printStackTrace(new PrintWriter(sw));
			out.println(sw.toString(), true);
			sw.close();
		}finally{
			out.println("</BODY></HTML>",true);
		}
	}

	
	
	
	

}
