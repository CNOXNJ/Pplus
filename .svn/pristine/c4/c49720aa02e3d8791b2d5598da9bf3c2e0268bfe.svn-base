package com.csc.fsg.life.pw.web.actions;

import java.io.*;
import java.sql.Connection;
import java.sql.ResultSet;

import java.sql.Statement;
import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.actions.rcm.beans.ValidateBean;
import com.csc.fsg.life.pw.web.actions.tree.PlanMergeAssistent;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderMERGEDX;

/* Modifications: T0091, ENH961 */
// ENH961 make HTML report formats consistent

public class ValidateCompanyAction extends BaseAction {
	private static Log _log = PWServerLogManager.getLog(ValidateCompanyAction.class
	        .getPackage().getName());

	public void process(IRequest reqObj, IResponse out) throws Exception {
		
		HashMap req = reqObj.getRequest();

		try {
			out.setContentType("text/html");
			String planCriteriaStream = getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
			
			String envId = planCriteria.getEnvironment();
			String company = planCriteria.getCompanyCode();
			List<String> projects = planCriteria.getProjects();
			
			_log.info("User " + reqObj.getUser().getUserId() + " starting company validate: envId=" + envId
					+ " company=" + company);
			
			StringBuffer sb = new StringBuffer();
			sb.append("<HTML>");
			sb.append("<HEAD><TITLE>Company Validation Report</TITLE>\n");
			sb.append("<style type='text/css'>\n" 
					+ ".table  {color:#000000; background:#FFFFFF;font-family:arial;font-size:9pt;}\n"
					+ ".row    {color:#000000; background:#FFFFFF;font-family:arial;font-size:9pt;}\n"		
					+ ".normal {color:#000000; font-family:arial;font-size:9pt;}\n"		
					+ ".error  {color:#000000; background:#FF6A6A;font-family:arial;font-size:9pt;}\n"
					+ "</style>\n"
					+"</HEAD>");
			sb.append("<BODY>");
					
			sb.append("<H2><CENTER><U>COMPANY VALIDATION REPORT</U></CENTER></FONT></H2>");
			sb.append("<H4>Environment: "
			            + envId
			            + "&nbsp&nbsp&nbsp&nbsp&nbspCompany: "
			            + company
			            + "</H4>");
			
					
			if ( projects != null && !projects.isEmpty()){
				StringBuffer projectsStr = new StringBuffer();
				for (int i=0; i < projects.size(); i++) {
					projectsStr.append(projects.get(i).trim());
					if ( i < (projects.size()-1) )
						projectsStr.append(", ");
				}
				
				if (projects.size()==1)
					sb.append("<H4>Company Validation includes the '"+ projectsStr +"' WIP project.</H4>");
				else
					sb.append("<H4>Company Validation includes the following WIP projects - "+projectsStr+"</H4>");
			}else{
				sb.append("<H4>No WIP project is included in the Company Validation.</H4> ");
			}

		
			out.println(sb.toString(),true);
			List<PlanCriteriaTO> plans = getAllPlans(envId,company,projects);

			ValidateBean validateBean = new ValidateBean(envId,company,projects,plans,out,true);
			validateBean.validate();
			_log.info("User " + reqObj.getUser().getUserId() + " finished company validate: envId=" + envId
					+ " company=" + company);
		} catch (Exception e) {
			StringWriter sw = new StringWriter();
			e.printStackTrace(new PrintWriter(sw));
			out.println(sw.toString(), true);
			sw.close();
		}finally{
			out.println("</BODY></HTML>",true);
		}
	}

	private List<PlanCriteriaTO> getAllPlans(String envId,String company,List<String> projects) throws Exception{
		
		ArrayList<PlanCriteriaTO> list = new ArrayList<PlanCriteriaTO>();
		
		PlanCriteriaTO filter = new PlanCriteriaTO();
		filter.setEnvironment(envId);
		filter.setCompanyCode(company);
		//filter.setProjects(projects); //get all plans for company
		filter.setViewChanges(true);
		
		PlanMergeAssistent pm  = null;
		Connection conn = null;	
		Statement stmt = null;
		ResultSet rs = null;
	
		
		try {
			conn = DBConnMgr.getInstance().getConnection(envId,DBConnMgr.APPL);
			pm = new PlanMergeAssistent(conn,filter);
			stmt = conn.createStatement();
			SQLBuilderMERGEDX sqlBuilder = new SQLBuilderMERGEDX(envId, filter);
			String sql = sqlBuilder.buildSelectForCompanyValidation();
			rs = stmt.executeQuery(sql);
			while (rs.next()) {
				PlanCriteriaTO plan = new PlanCriteriaTO(new PlanRowTO(rs));
				plan.setEnvironment(envId);
				plan.setProjects(projects);
				list.add(plan);
			}
		}finally{
			if (pm!=null)
				pm.clean(conn);
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(conn);
		}
		
		return list;
	}
	
	
	

}
