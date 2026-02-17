/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.rcm.beans;

import java.text.SimpleDateFormat;
import java.util.*;

import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.web.controller.BaseAction;
import com.csc.fsg.life.pw.web.io.*;

/* Modifications: T0091, WMABASEIXI-2722 */
// WMABASEIXI-2722 - use UtilMethods.getSqlDate

/**
 * Class WIPFilterMaker
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class WIPFilterMaker {

	private WIPTableFilter wipFilter = null;

	private AuditTableFilter auditFilter = null;

	/**
	 * Constructor WIPFilterMaker
	 */

	public WIPFilterMaker() {
	}

	/**
	 * Method getWIPFilter
	 * 
	 * @param req
	 * @return
	 */

	public WIPTableFilter getWIPFilter(HashMap req) {

		wipFilter = new WIPTableFilter();

		String sourceSchema = BaseAction.getRequestParam(req, "Environment");
		String targetSchema = BaseAction.getRequestParam(req, "TargetEnv");
		String project = BaseAction.getRequestParam(req, "Project");
		String company = BaseAction.getRequestParam(req, "Company");
		String product = BaseAction.getRequestParam(req, "Product");
		String table = BaseAction.getRequestParam(req, "Table");
		String subset = BaseAction.getRequestParam(req, "Subset");

		if (targetSchema != null) {
			wipFilter.setEnvironment(targetSchema);
		} else {
			wipFilter.setEnvironment(sourceSchema);
		}

		wipFilter.setProjectNames(getVector(project));
		wipFilter.setCompanyCode(company);
		wipFilter.setTableIds(getVector(table));
		wipFilter.setSubsetName(subset);

		if (product != null) {
			String prodPrefix = product.substring(0, 1);

			if (prodPrefix.equalsIgnoreCase("P")) {
				wipFilter.setProductPrefix("N");
			} else {
				wipFilter.setProductPrefix(prodPrefix);
			}
		}
		return wipFilter;
	}

	/**
	 * Method getFilterAsString
	 * 
	 * @param filter
	 * @return
	 */

	public String getFilterAsString(WIPTableFilter filter) {
		return filter.toString();
	}

	/**
	 * Method getVector
	 * 
	 * @param initialValue
	 * @return
	 */

	public Vector<String> getVector(String initialValue) {

		if (initialValue == null) {
			return null;
		}
		Vector<String> thisVector = new Vector<String>();

		thisVector.addElement(initialValue);
		return thisVector;
	}

	/**
	 * Method getWIPFilterFromRCMFilterCriteria
	 * 
	 * @param request
	 * @return
	 */

	public WIPTableFilter getWIPFilterFromRCMFilterCriteria(HashMap req) {

		String sourceSchema = BaseAction.getRequestParam(req, "Environment");
		String packages = BaseAction.getRequestParam(req, "Packages");
		String projects = BaseAction.getRequestParam(req, "Projects");
		String tables = BaseAction.getRequestParam(req, "Tables");
		String users = BaseAction.getRequestParam(req, "Users");

		wipFilter = new WIPTableFilter();
		wipFilter.setEnvironment(sourceSchema);
		wipFilter.setTableIds(getTableIds(tables));
		wipFilter.setProjectNames(getProjectVector(projects));
		wipFilter.setChangeUserIds(getActualValues(users));
		wipFilter.setPackageIds(getActualValues(packages));

		return wipFilter;
	}

	/**
	 * Method getAuditFilterFromRCMFilterCriteria
	 * 
	 * @param request
	 * @return
	 */

	public AuditTableFilter getAuditFilterFromRCMFilterCriteria(HashMap req,User user) throws Exception{

		String sourceSchema = BaseAction.getRequestParam(req, "Environment");
		String packages = BaseAction.getRequestParam(req, "Packages");
		String projects = BaseAction.getRequestParam(req, "Projects");
		String tables = BaseAction.getRequestParam(req, "Tables");
		String users = BaseAction.getRequestParam(req, "Users");

		String stDate = BaseAction.getRequestParam(req, "StDate");
		String endDate = BaseAction.getRequestParam(req, "EndDate");

		auditFilter = new AuditTableFilter();
		auditFilter.setEnvironment(sourceSchema);
		auditFilter.setTableIds(getTableIds(tables));
		auditFilter.setProjectNames(getProjectVector(projects));
		auditFilter.setChangeUserIds(getActualValues(users));
		auditFilter.setPackageIds(getActualValues(packages));
		auditFilter.setStartDate(UtilMethods.getSqlDate(stDate));
		auditFilter.setEndDate(UtilMethods.getSqlDate(endDate));
	
			

		return auditFilter;
	}

	private Vector<String> getTableIds(String str) {

		String temp = null;
		String ddlName = null;

		if ((str == null) || (temp = str.trim()).length() == 0) {
			return null;
		}

		Vector<String> vec = new Vector<String>();

		StringTokenizer tokenizer = new StringTokenizer(temp, "\t");

		while (tokenizer.hasMoreTokens()) {
			String ss = tokenizer.nextToken();

			// new 01/11

			int hyphenIndex = ss.indexOf("-");

			if (hyphenIndex != -1) {
				ddlName = ss.substring(0, hyphenIndex).trim();
			} else {
				ddlName = ss.trim();
			}
			String tableId = getTableId(ddlName);

			if (tableId != null) {
				vec.addElement(tableId);
			}

			// end

			/*
			 * if(ss.indexOf("-") != -1) vec.addElement( ss.substring(1,4) ); //
			 * T000X => 000 else vec.addElement( ss.substring(1,4) );
			 */

		}
		return vec;
	}

	private Vector<String> getActualValues(String str) {

		String temp = null;

		if ((str == null) || (temp = str.trim()).length() == 0) {
			return null;
		}

		Vector<String> vec = new Vector<String>();

		StringTokenizer tokenizer = new StringTokenizer(temp, "\t");

		while (tokenizer.hasMoreTokens()) {
			String ss = tokenizer.nextToken();

			if (ss.indexOf("-") != -1) {
				vec.addElement(ss.substring(0, ss.indexOf("-") - 1));
			} else {
				vec.addElement(ss);
			}
		}
		return vec;
	}

	private Vector<String> getProjectVector(String str) {

		String temp = null;

		if ((str == null) || (temp = str.trim()).length() == 0) {
			return null;
		}

		Vector<String> vec = new Vector<String>();

		StringTokenizer tokenizer = new StringTokenizer(temp, "\t");

		while (tokenizer.hasMoreTokens()) {
			String ss = tokenizer.nextToken();

			vec.addElement(ss);
		}
		return vec;
	}

	/**
	 * Method getTableId
	 * 
	 * @param ddlName
	 * @return
	 */

	public static String getTableId(String ddlName) {

		String tableId = null;

		if ((ddlName != null) && (ddlName.length() > 0)) {
			int length = ddlName.length();

			tableId = ddlName.substring((length - 4), (length - 1));
		}
		return tableId;
	}

}
