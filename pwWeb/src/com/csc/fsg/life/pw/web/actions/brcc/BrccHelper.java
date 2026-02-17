/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc;

import java.io.InputStream;
import java.sql.*;
import java.util.*;

import javax.xml.parsers.*;

import org.w3c.dom.*;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.web.avm.*;
import com.csc.fsg.life.pw.web.controller.BaseAction;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.ColumnDescriptor;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0103, T0091 ,HAVMENH*/

/**
 * Class BrccHelper
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BrccHelper {

	private HashMap req;

	public static HashMap map = new HashMap();

	public static HashMap<String, ArrayList<BrccFilterObject>> brccFilter = null;

	public String processAVRequest(HashMap req) throws Exception {

		this.req = req;

		StringBuffer sb = new StringBuffer();

		String filterVals = null;

		if (BaseAction.getRequestParam(req, BrccConstants.SPL_CLASS) != null) {
			createFilterStream(BrccConstants.SPL_CLASS, sb);
		} else {
			sb.append(BrccConstants.SPL_CLASS);
			sb.append(Constants.SPIPE);
		}

		if (BaseAction.getRequestParam(req, BrccConstants.PRM_CLASS) != null) {
			createFilterStream(BrccConstants.PRM_CLASS, sb);
		} else {
			sb.append(BrccConstants.PRM_CLASS);
			sb.append(Constants.SPIPE);
		}

		if (BaseAction.getRequestParam(req, BrccConstants.TRX_CODE) != null) {
			createFilterStream(BrccConstants.TRX_CODE, sb);
		} else {
			sb.append(BrccConstants.TRX_CODE);
			sb.append(Constants.SPIPE);
		}

		if (BaseAction.getRequestParam(req, BrccConstants.POL_TYPE) != null) {
			createFilterStream(BrccConstants.POL_TYPE, sb);
		} else {
			sb.append(BrccConstants.POL_TYPE);
			sb.append(Constants.SPIPE);
		}

		if (BaseAction.getRequestParam(req, BrccConstants.SEX) != null) {
			createFilterStream(BrccConstants.SEX, sb);
		} else {
			sb.append(BrccConstants.SEX);
			sb.append(Constants.SPIPE);
		}

		if (BaseAction.getRequestParam(req, BrccConstants.CALC_TYPE) != null) {
			createFilterStream(BrccConstants.CALC_TYPE, sb);
		} else {
			sb.append(BrccConstants.CALC_TYPE);
			sb.append(Constants.SPIPE);
		}

		filterVals = sb.toString();

		return filterVals;

	}

	private void createFilterStream(String filterName, StringBuffer sb)
	        throws Exception {

		sb.append(filterName);
		// refactor plan key.
		String planCriteriaStream = BaseAction.getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
		String env = planCriteria.getEnvironment();
		String company = planCriteria.getCompanyCode();
		String product = planCriteria.getProductCode();

		HashMap<String, String> filterNames = getFilterDDLNames(env, filterName);
		Iterator<String> it = filterNames.keySet().iterator();

		AVKey avKey = new AVKey(env, company, product, null, null, null);

		Hashtable<String, String> allowValues = null;
		ArrayList<String> tempArray = new ArrayList<String>();
		String ddlName = null;

		

		while (it.hasNext()) {
			String tableId = it.next();
			ddlName = filterNames.get(tableId);

			avKey.setFieldName(ddlName);
			String tableName = EnvironmentManager.getInstance()
									.getEnvironment(env).getTableDescMgr().getDDLName(tableId);
			if (tableName == null) // table not loaded?check install
				// properties.
				continue;
			avKey.setTable(tableName);

			ColumnDescriptor cd = EnvironmentManager.getInstance()
									.getEnvironment(env).getTableDescMgr().getTableDescriptor(tableId)
			        .getColumnDescriptor(ddlName);
			if (cd != null)
				avKey.setKey(cd.isKey());


			allowValues = AVManager.getAllowableValues(avKey);

			Enumeration enum1 = allowValues.keys();

			while (enum1.hasMoreElements()) {
				String code = (String) enum1.nextElement();
				String text = allowValues.get(code);

				if (!tempArray.contains(code)) {
					tempArray.add(code);
					sb.append(Constants.STAB);
					sb.append(code);
					sb.append(Constants.STILDE);
					sb.append(text);
				}
			}
		}

		sb.append(Constants.SPIPE);

	}

	private HashMap<String, String> getFilterDDLNames(String environment, String filterName)
	        throws Exception {

		if (brccFilter == null)
			loadBrccFilterFromXML(environment);

		ArrayList<BrccFilterObject> obj = brccFilter.get(environment);
		if (obj == null)
			obj = brccFilter.get("BASE");

		if (obj == null)
			throw new Exception("BRCC Filter Values not found");

		HashMap<String, String> allowDataName = new HashMap<String, String>();

		for (int i = 0; i < obj.size(); i++) {
			BrccFilterObject brObj = obj.get(i);
			if (brObj.getFilter_name().trim().equals(filterName.trim()))
				allowDataName.put(brObj.getTable_id().trim(), brObj
				        .getDdlName().trim());
		}

		return allowDataName;

	}

	public static ArrayList<BrccFilterObject> getFilterNDDLName(String environment,
	        String tableId, String filterType) throws Exception {
		if (brccFilter == null)
			loadBrccFilterFromXML(environment);

		ArrayList<BrccFilterObject> obj = brccFilter.get(environment);
		if (obj == null)
			obj = brccFilter.get("BASE");

		if (obj == null)
			throw new Exception("BRCC Filter Values not found");

		ArrayList<BrccFilterObject> toSend = new ArrayList<BrccFilterObject>();
		for (int i = 0; i < obj.size(); i++) {
			BrccFilterObject brObj = obj.get(i);
			if (brObj.getTable_id().trim().equals(tableId.trim())
			        && brObj.getFilter_type().trim().equals(filterType.trim()))
				toSend.add(brObj);
		}

		return toSend;
	}

	public static void loadBrccFilter(String envId) throws Exception {
		if (brccFilter != null)
			return;

		brccFilter = new HashMap<String, ArrayList<BrccFilterObject>>();
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		String query = "SELECT ENVIRONMENT,TABLE_ID,FILTER_NAME,FILTER_TYPE, DDLNAME FROM "
		        + environment.getApplSchema() + ".BRCCFILTER ";

		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		try {

			conn = DBConnMgr.getInstance()
			        .getConnection(envId,DBConnMgr.APPL);
			stmt = conn.createStatement();
			rs = stmt.executeQuery(query);

			while (rs.next()) {
				BrccFilterObject obj = new BrccFilterObject();
				String env = rs.getString(1);
				String tableId = rs.getString(2);
				String filterName = rs.getString(3);
				String filterType = rs.getString(4);
				String ddlName = rs.getString(5);

				if (env != null)
					env = env.trim();
				if (tableId != null)
					tableId = tableId.trim();
				if (filterName != null)
					filterName = filterName.trim();
				if (filterType != null)
					filterType = filterType.trim();
				if (ddlName != null)
					ddlName = ddlName.trim();

				obj.setEnvironment(env);
				obj.setTable_id(tableId);
				obj.setFilter_name(filterName);
				obj.setFilter_type(filterType);
				obj.setDdlName(ddlName);

				ArrayList<BrccFilterObject> list = brccFilter.get(obj
				        .getEnvironment().trim());
				if (list == null)
					list = new ArrayList<BrccFilterObject>();
				list.add(obj);

				brccFilter.put(obj.getEnvironment().trim(), list);
			}

		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(conn);

		}

	}
	
	
	public static void loadBrccFilterFromXML(String envId) throws Exception {
		if (brccFilter != null)
			return;

		brccFilter = new HashMap<String, ArrayList<BrccFilterObject>>();
		
		DocumentBuilderFactory docBuilderFactory = DocumentBuilderFactory.newInstance();
		DocumentBuilder docBuilder = docBuilderFactory.newDocumentBuilder();
		
		ArrayList<BrccFilterObject> list  = new ArrayList<BrccFilterObject>();
		
		try {
			
			InputStream is = BrccHelper.class.getResourceAsStream("/brccFilter.xml");
			Document doc = docBuilder.parse(is);
			Node rootNode = doc.getElementsByTagName("BRCC_FILTER").item(0);
			cacheNodes(rootNode,list);
			brccFilter.put("BASE", list);
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}

	}
	
	private static void cacheNodes(Node xnode, ArrayList<BrccFilterObject> nodes ) throws Exception {

		NodeList list = xnode.getChildNodes();

		for (int p = 0; p < list.getLength(); p++) {
			
			Node cnode = list.item(p);
			if (!(cnode instanceof Element))
				continue;

			Element ele = (Element) cnode;
		
			BrccFilterObject obj = new BrccFilterObject();
			obj.setEnvironment("BASE");
			obj.setTable_id(ele.getAttribute("tableId"));
			obj.setFilter_name(ele.getAttribute("filter_name"));
			obj.setFilter_type(ele.getAttribute("filter_type"));
			obj.setDdlName(ele.getAttribute("ddlname"));

			nodes.add(obj);
		
			cacheNodes(cnode, nodes);
		}
	}

}
