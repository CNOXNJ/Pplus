package com.csc.fsg.life.pw.web.actions;

import java.sql.Connection;
import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.web.actions.wizards.WizardUtils;
import com.csc.fsg.life.pw.web.avm.AVUtils;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.InfoException;
import com.csc.fsg.life.pw.web.io.SubsetAssistant;
import com.csc.fsg.life.pw.web.io.WIPRows;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.TransactionAssistent;
import com.csc.fsg.life.pw.common.stream.*;
import com.csc.fsg.life.pw.common.util.WIPProperties;

/* Modifications: ENH992, ENH961,T0120 */
// ENH992 - added class

public class UnregisteredSubsetAction extends BaseAction {
	private static Log _log = PWServerLogManager.getLog(UnregisteredSubsetAction.class
	        .getPackage().getName());

    private PWTask task = null;

    public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();
		
		String command = BaseAction.getRequestParam(req, "command");
		if ( "LOAD".equals(command) || "DELETE".equals(command) || "REGISTER".equals(command) ) {
			processIncremental(reqObj, out, command);
		} else if ( "GETPROJECTS".equals(command) || "GETCOMPANIES".equals(command) || "GETPRODUCTPREFIXES".equals(command) ) {
			processNonIncremental(reqObj, out, command);
		} else {
			throw new Exception("Invalid command <" + command + ">");
		}
    }

    public void processIncremental(IRequest reqObj, IResponse out, String command) throws Exception {
		task = new PWTask(out);

		HashMap req = reqObj.getRequest();

		Connection brConn = null;
		Connection wipConn = null;
		TransactionAssistent ta = null;
		try {
			String envId = BaseAction.getRequestParam(req, "environment");
			String company = BaseAction.getRequestParam(req, "company");
			String productPrefix = BaseAction.getRequestParam(req, "productPrefix");
			if ( envId == null || company == null || productPrefix == null)
				throw new Exception("Required parameter missing");
	
			Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);		
			brConn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
			wipConn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
			
			SubsetAssistant sa = new SubsetAssistant(brConn, wipConn, environment,
			        company.trim(), productPrefix.trim(), task);
			
			if ( sa.isDataInWIP() ) {
				throw new InfoException("Changes exist in the WIP."
						+ "  Please apply or delete any existing WIP changes for:"
						+ "\n Environment: " + environment.getId()
						+ "\n Company: " + company
						+ "\n Product Prefix: " + productPrefix);						
			}
			
			if ( "LOAD".equals(command) ) {
				List<UnregisteredSubsetBean> subsets = sa.getUnregisteredSubsets();
				UnregisteredSubsetStream stream = new UnregisteredSubsetStream();
				stream.addSubsets(subsets);
				task.getTaskBean().setPayload(stream.toStream());
				task.succeeded("SUCCESS");
			} else if ( "DELETE".equals(command) || "REGISTER".equals(command) ) {
				String sSubsets = BaseAction.getRequestParam(req, "subsets");
				if (sSubsets == null || sSubsets.trim().length() == 0)
					throw new Exception("subsets is null");
				String project = BaseAction.getRequestParam(req, "project");
				if (project == null || project.trim().length() == 0)
					throw new Exception("project is null");
				
				ta = new TransactionAssistent(environment.getId(), project, wipConn);
				UnregisteredSubsetStream stream = new UnregisteredSubsetStream();
				stream.fromStream(sSubsets);
				List<UnregisteredSubsetBean> subsets = stream.getSubsets();
				String msg = ""; 
				if ( "DELETE".equals(command) ) {
					sa.deleteSubsets(subsets, project, reqObj.getUser().getUserId());
					msg = "Deleted " + subsets.size() + " unregistered orphan subset(s)."
						+ "\nInserted " + sa.getNumCommonWIPRows() + " delete WIP row(s).";
					if ( sa.getNumIndexWIPRows() > 0 )
						msg += "\nInserted " + sa.getNumIndexWIPRows() + " Subset Index Table T000XA WIP row(s).";
				} else {
					sa.registerSubsets(subsets, project, reqObj.getUser().getUserId());
					msg = "Registered " + subsets.size() + " unregistered orphan subset(s)."
					+ "\nInserted " + sa.getNumIndexWIPRows() + " Subset Index Table T000XA WIP row(s).";
				}
				ta.commitTransaction();
				task.succeeded(msg);
			}
		// ENH961 -catch InfoException
		} catch (InfoException e) {
			if (ta!=null)
				ta.rollbackTransaction();
			task.failed(e.getMessage());
			_log.error(e.getMessage());
		} catch (Exception e) {
			if (ta!=null)
				ta.rollbackTransaction();
			task.failed(e);
			_log.error("RenameSubsetAction", e);
		} finally {
			DBConnMgr.getInstance().releaseConnection(wipConn);
			DBConnMgr.getInstance().releaseConnection(brConn);
		}
	}

    public void processNonIncremental(IRequest reqObj, IResponse out, String command) throws Exception {
		HashMap req = reqObj.getRequest();
		String envId = BaseAction.getRequestParam(req, "environment");
		String company = BaseAction.getRequestParam(req, "company");
		if ( envId == null )
			throw new Exception("Required parameter <environment> missing");
		
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);		
		if ( "GETPROJECTS".equals(command) ) {
			ArrayList<String> items = WIPRows.getDistinctItemsFromWIP(environment,
			        WIPProperties.getInstance().getProjectName(), false);
			ListStream stream = new ListStream(items);
			out.println(stream.toStream());
		} else if ( "GETCOMPANIES".equals(command) ) {
			Hashtable<String, String> companies = WizardUtils.getCompaniesWithTableUpdatable(environment.getAssistent().getCompanyCodesAndNames(), reqObj.getUser(), environment.getId(),"00X");
			MapStream stream = new MapStream(companies);
			out.println(stream.toStream());
		} else if ( "GETPRODUCTPREFIXES".equals(command) ) {
			Map<String, String> productPrefixes = new HashMap<String, String>();
			productPrefixes.put("A", "Annuity");
			productPrefixes.put("T", "Traditional");
			productPrefixes.put("U", "Universal");
			MapStream stream = new MapStream(productPrefixes);
			out.println(stream.toStream());
		}
    }
}
