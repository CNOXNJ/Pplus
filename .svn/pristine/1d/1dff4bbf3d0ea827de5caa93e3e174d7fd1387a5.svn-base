/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBRO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOBRODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  ERROR_CODE,  USER_AREA,  SEVERITY_CODE,  STATUS_INDICATOR,  ERROR_MESSAGE   FROM ";

	public void initialize() {
		setRowClass(TOBRORow.class);
		setTableName("TOBRO");
		setTableId("OBR");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getErrorCode","setErrorCode","ERROR_CODE,1,2,4,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,3,8,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSeverityCode","setSeverityCode","SEVERITY_CODE,1,4,1,0,false|,0,CHAR,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStatusIndicator","setStatusIndicator","STATUS_INDICATOR,1,5,1,0,false|,0,CHAR,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getErrorMessage","setErrorMessage","ERROR_MESSAGE,1,6,32,0,false|,0,CHAR,0,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBRO WHERE ( COMPANY_CODE = :company_code ) AND  ( (ERROR_CODE > :error_code) OR  (ERROR_CODE = :error_code AND USER_AREA > :user_area) OR (ERROR_CODE = :error_code AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBRO WHERE ( COMPANY_CODE = :company_code ) AND  ( (ERROR_CODE > :error_code) OR  (ERROR_CODE = :error_code AND USER_AREA > :user_area)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBRO WHERE ( COMPANY_CODE = :company_code ) AND  ( (ERROR_CODE > :error_code) OR  (ERROR_CODE = :error_code AND USER_AREA > :user_area) OR (ERROR_CODE = :error_code AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBRO WHERE ( COMPANY_CODE = :company_code ) AND  ( (ERROR_CODE > :error_code) OR  (ERROR_CODE = :error_code AND USER_AREA > :user_area)) ";
		 order = " ORDER BY COMPANY_CODE , ERROR_CODE , USER_AREA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBRO WHERE ( COMPANY_CODE = :company_code ) AND  ( (ERROR_CODE < :error_code) OR  (ERROR_CODE = :error_code AND USER_AREA < :user_area)) ";
				else 
					pagingWhere = ".TOBRO WHERE ( COMPANY_CODE = :company_code ) AND  ( (ERROR_CODE < :error_code) OR  (ERROR_CODE = :error_code AND USER_AREA < :user_area)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , ERROR_CODE DESC  , USER_AREA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBRO ( ");
		sb.append("COMPANY_CODE, ERROR_CODE, USER_AREA, SEVERITY_CODE, STATUS_INDICATOR, ERROR_MESSAGE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBRO ");
		sb.append(" SET COMPANY_CODE = ?, ERROR_CODE = ?, USER_AREA = ?, SEVERITY_CODE = ?, STATUS_INDICATOR = ?, ERROR_MESSAGE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND ERROR_CODE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBRO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND ERROR_CODE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

}
/*------------End  TOBROTableDescp.java-----------*/
