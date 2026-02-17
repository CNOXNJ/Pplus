/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOB1O*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOB1ODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  USER_AREA,  COMPANY_NAME,  COMPANY_NAME_ABBRV   FROM ";

	public void initialize() {
		setRowClass(TOB1ORow.class);
		setTableName("TOB1O");
		setTableId("OB1");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,2,8,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyName","setCompanyName","COMPANY_NAME,1,3,50,0,false|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyNameAbbrv","setCompanyNameAbbrv","COMPANY_NAME_ABBRV,1,4,20,0,false|,0,CHAR,0,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOB1O WHERE ( COMPANY_CODE = :company_code ) AND  ( (USER_AREA > :user_area) OR (USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOB1O WHERE ( COMPANY_CODE = :company_code ) AND  ( (USER_AREA > :user_area)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOB1O WHERE ( COMPANY_CODE = :company_code ) AND  ( (USER_AREA > :user_area) OR (USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOB1O WHERE ( COMPANY_CODE = :company_code ) AND  ( (USER_AREA > :user_area)) ";
		 order = " ORDER BY COMPANY_CODE , USER_AREA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOB1O WHERE ( COMPANY_CODE = :company_code ) AND  ( (USER_AREA < :user_area)) ";
				else 
					pagingWhere = ".TOB1O WHERE ( COMPANY_CODE = :company_code ) AND  ( (USER_AREA < :user_area)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , USER_AREA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOB1O ( ");
		sb.append("COMPANY_CODE, USER_AREA, COMPANY_NAME, COMPANY_NAME_ABBRV )");
		sb.append(" VALUES (?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOB1O ");
		sb.append(" SET COMPANY_CODE = ?, USER_AREA = ?, COMPANY_NAME = ?, COMPANY_NAME_ABBRV = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOB1O ");
		sb.append(" WHERE COMPANY_CODE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

}
/*------------End  TOB1OTableDescp.java-----------*/
