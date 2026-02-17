package com.csc.fsg.life.pw.web.actions.clone;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.*;


import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.TableDescriptorManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0091, CCCV-E768 */

public class SubsetCheckAssistent {
	
	private Environment environment = null;
	private String company = null;
	private ArrayList<String> tablesList = null;
	private String subsetPrefix = null;
	private boolean isParentOnly = false;
	
	public SubsetCheckAssistent(String envId, String company, String subsetPrefix, Set<String> tablesIdList,boolean isParentOnly){
		environment = EnvironmentManager.getInstance().getEnvironment(envId);
		this.company = company;
		this.subsetPrefix = subsetPrefix;
		this.tablesList = convert2Names(tablesIdList);
		this.isParentOnly = isParentOnly;
	}
	
	private ArrayList<String> convert2Names(Set<String> tablesIdList){
		ArrayList<String> names = new ArrayList<String>();
		Iterator<String> iter = tablesIdList.iterator();
		TableDescriptorManager tdm = environment.getTableDescMgr();
		while (iter.hasNext())
			names.add(tdm.getDDLName(iter.next()));
		return names;		
	}
	
	private String getWIPQuery(){
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT DISTINCT(SUBSET_NAME), DDLNAME FROM ");
		sb.append(environment.getApplSchema());
		sb.append(".COMMONWIP WHERE ENVIRONMENT = '");
		sb.append(environment.getId());				
		sb.append("' AND COMPANY_CODE = '");
		sb.append(company);
		sb.append("' AND SUBSET_NAME ");
		if (isParentOnly)
			sb.append(" = '"+subsetPrefix+"' ");
		else
			sb.append(" BETWEEN '"+subsetPrefix+"001' AND '"+subsetPrefix+"999' ");
		sb.append(" AND DDLNAME IN ('");
		for (int i=0;i<tablesList.size();i++){
			sb.append(tablesList.get(i)+"'");
			if (i!=(tablesList.size()-1))
				sb.append(", '");
		}
		sb.append(")");
		//System.out.println(sb.toString());
		return sb.toString();
	}
	
	
	private String getSourceQuery(String tableName){
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT DISTINCT(TABLE_SUBSET) FROM ");
		sb.append(environment.getSchema()+"."+tableName);
		sb.append(" WHERE COMPANY_CODE = '");
		sb.append(company);
		sb.append("' AND TABLE_SUBSET ");
		if (isParentOnly)
			sb.append(" = '"+subsetPrefix+"' ");
		else
			sb.append(" BETWEEN '"+subsetPrefix+"001' AND '"+subsetPrefix+"999' ");
		//System.out.println(sb.toString());
		return sb.toString();
	}
	
	public boolean checkIfSubsetExistsinWIP(Connection wipConn,StringBuffer sb) throws Exception{
		
		Statement stmt = null;
		ResultSet rs = null;

		try {
			stmt = wipConn.createStatement();
			rs = stmt.executeQuery(getWIPQuery());
			int count = 1;
			while (rs.next()) {
				if ( count > 3 ) {
					sb.append("(more...)\n");
					break;
				}
				sb.append(rs.getString(1).trim()+" subset already exists in "+rs.getString(2).trim()+" table.\n");
				count++;
			}

	
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
		}

		if (sb.toString().trim().length() != 0)
			return true;

		return false;
	}
	
	
	public boolean checkIfSubsetExistsinSource(StringBuffer sb) throws Exception{
		
		Connection conn= null;
		Statement stmt = null;
		ResultSet rs = null;
				
		try{
			conn= DBConnMgr.getInstance().getConnection(environment.getId(), DBConnMgr.BUSINESS_RULES);
			stmt = conn.createStatement();
			for (int i=0;i<tablesList.size();i++){
				// V1 SPR 60 - take DDL name from list not result set
				String ddlName = tablesList.get(i).trim();
				rs = stmt.executeQuery(getSourceQuery(ddlName));
				int count = 1;
				while (rs.next()) {
					if ( count > 3 ) {
						sb.append("(more...)\n");
						break;
					}
					sb.append(rs.getString(1).trim()+" subset already exists in "+ddlName+" table.\n");
					count++;
				}
				Utils.closeResultSet(rs);
			}
						
	
		}finally{
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(conn);
		}
		
		if (sb.toString().trim().length()!=0)
			return true;
		
		return false;
		
	
	}

}
