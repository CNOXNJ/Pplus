/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T045X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T045XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  MESSAGE_CODE,  STATUS_REQUEST,  DESTINATION_CODE,  ACTION_REQ_MSG   FROM ";

	public void initialize() {
		setRowClass(T045XRow.class);
		setTableName("T045X");
		setTableId("045");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/architectureCommonTables/045.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMessageCode","setMessageCode","MESSAGE_CODE,1,2,4,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/045.htm#MESSAGE_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStatusRequest","setStatusRequest","STATUS_REQUEST,1,3,1,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/045.htm#STATUS_REQUEST"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDestinationCode","setDestinationCode","DESTINATION_CODE,1,4,8,0,false|,0,CHAR,4,null,null,null,help/architectureCommonTables/045.htm#DESTINATION_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getActionReqMsg","setActionReqMsg","ACTION_REQ_MSG,1,5,60,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/045.htm#ACTION_REQ_MSG"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T045X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  MESSAGE_CODE >= ?  ) ";
					else 
						pagingWhere = ".T045X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  MESSAGE_CODE > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T045X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  MESSAGE_CODE >= ?  ) ";
					else 
						pagingWhere = ".T045X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  MESSAGE_CODE > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , MESSAGE_CODE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T045X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  MESSAGE_CODE < ?  ) ";
				else 
					pagingWhere = ".T045X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  MESSAGE_CODE < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , MESSAGE_CODE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T045X ( ");
		sb.append("COMPANY_CODE, MESSAGE_CODE, STATUS_REQUEST, DESTINATION_CODE, ACTION_REQ_MSG )");
		sb.append(" VALUES (?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T045X ");
		sb.append(" SET COMPANY_CODE = ?, MESSAGE_CODE = ?, STATUS_REQUEST = ?, DESTINATION_CODE = ?, ACTION_REQ_MSG = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND MESSAGE_CODE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T045X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND MESSAGE_CODE = ? ");
		return sb.toString();
	}

}
/*------------End  T045XTableDescp.java-----------*/
