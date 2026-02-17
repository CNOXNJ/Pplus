/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.io;

import java.sql.Connection;
import java.util.*;

import com.csc.fsg.life.pw.common.PolicyConstants;
import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.controller.IRequest;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0091, ENH961 */

public class EntireTableFilterContext extends WizObject {

	private String _company;
	private Hashtable<String, String> _companyCodesandNames;
	private static Map<String, Boolean> masterCompanyTables = null;
	private String _table;
	private List<String> _tableList = new ArrayList<String>();;
	private Environment environment;
	private User user = null;

	public static synchronized Map<String, Boolean> getInstance(){
		if(masterCompanyTables == null)
			masterCompanyTables = new HashMap<String, Boolean>();
		return masterCompanyTables;
	}
	
	public Hashtable<String, String> get_tableDDLNames() {
		return get_tableDDLNames(environment.getId(), _company);
	}

	public Hashtable<String, String> get_tableDDLNames(String envId, String companyCode) {
		return EntireTableFilterSpecTableManager.getInstance()
		        .getTableDDLNames(envId, companyCode);
	}

	public void initalize_companyCodes() throws Exception {
		_companyCodesandNames = environment.getAssistent()
		        .getCompanyCodesAndNames();
	}

	public String toStreamETC() throws Exception {

		if ((environment.getId() == null) | (_company == null) | (_table == null))
			throw new Exception("Environment/Company/Table Cannot be null");
		int tableAuth = Constants.NODE_ATTR_INQUIRY;
		if (user.isPermitted(environment.getId(), null, PolicyConstants.UPDATE))
			tableAuth = Constants.NODE_ATTR_UPDATE;
		StringBuffer sb = new StringBuffer();
		
		sb.append("0");
		sb.append("\t");
		sb.append("0");
		sb.append("\t");
		sb.append(0);
		sb.append("\t");
		sb.append(tableAuth);
		sb.append("\t");
		sb.append(environment.getId());
		sb.append("\n");
		sb.append("0");
		sb.append("\t");
		sb.append(1);
		sb.append("\t");
		sb.append(3);
		sb.append("\t");
		tableAuth = Constants.NODE_ATTR_INQUIRY;
		if (user.isPermitted(environment.getId(), _company, PolicyConstants.UPDATE))
			tableAuth = Constants.NODE_ATTR_UPDATE;
		
		sb.append(tableAuth);
		sb.append("\t");
		sb.append(get_companyCodesAndNames().get(_company));
		sb.append("\t");
		sb.append(_company);
		sb.append("\n");

		Connection con = null;
		try{
			if(environment.isCompDesigner())
				con = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);

			for(String tableDDL: _tableList){
				String tableId = tableDDL.substring(tableDDL.length() - 4, tableDDL.length() - 1);
				String label = AVManager.getTableName(environment.getId(), tableDDL);
				sb.append(prepareString(tableDDL, tableId, label, con));
			}
		}catch(Exception e){
			//Do nothing
		}finally{
			if(environment.isCompDesigner())
				DBConnMgr.getInstance().releaseConnection(con);
		}
		return sb.toString();
	}

	public Hashtable<String, String> get_companyCodesAndNames() {
		return _companyCodesandNames;
	}

	public EntireTableFilterContext(IRequest reqObj) throws Exception {
		HashMap req = reqObj.getRequest();
		String envId = getRequestParam(req, "environment");
		environment = EnvironmentManager.getInstance().getEnvironment(envId);
		_company = getRequestParam(req, "company");
		_table = getRequestParam(req, "table");
		if(_table!= null)
			parseTableList(_table);
		user = reqObj.getUser();
		initalize_companyCodes();

	}
	
	private String prepareString(String tableDDL, String tableId,String label, Connection con ) throws Exception{
		
		int tableAuth = Constants.NODE_ATTR_INQUIRY;
		if (user.isPermitted(environment.getId(), _company,tableId, PolicyConstants.UPDATE))
			tableAuth = Constants.NODE_ATTR_UPDATE;
		StringBuffer sb = new StringBuffer();
		sb.append("0");
		sb.append("\t");
		sb.append(2);
		sb.append("\t");
		sb.append(12);
		sb.append("\t");
		sb.append(tableAuth);
		sb.append("\t");
		sb.append(tableDDL+"-"+label);
		sb.append("\t");
		sb.append(tableDDL);
		sb.append("\t");
		sb.append(tableId);
		if(environment.isCompDesigner()){
			sb.append("\t");
			sb.append(getTableCompany(tableDDL, _company, con));
		}
		sb.append("\n");
		return sb.toString();
	}

	private String getTableCompany(String table, String company, Connection con) throws Exception {
		
		String tableId = table.substring(table.length() - 4, table.length() - 1);
		if(!getInstance().containsKey(tableId))
			getInstance().put(tableId, environment.getAssistent().isMasterCompanyTable(table, company, con));
		
		if(getInstance().get(tableId))
			return Constants.MASTER_COMPANY_CODE;
		else
			return company;
	}
	
	private void parseTableList(String _table){
		StringTokenizer tkn = new StringTokenizer(_table, "\t");
		while (tkn.hasMoreTokens()) {
			String s = tkn.nextToken().trim();
			if (s.length() > 0) {
				if (!_tableList.contains(s)) {
					_tableList.add(s);
				}
			}
		}
	}

	


}
