/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBDO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOBDODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  STATE_CODE,  PAY_NAME_CODE,  EFFECTIVE_DATE,  USER_AREA,  PLMA_IND,  APPT_REQMTS_IND,  LIC_WINDOWS_DAYS,  VAL_SEVERITY   FROM ";

	public void initialize() {
		setRowClass(TOBDORow.class);
		setTableName("TOBDO");
		setTableId("OBD");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateCode","setStateCode","STATE_CODE,1,2,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPayNameCode","setPayNameCode","PAY_NAME_CODE,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,5,8,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPlmaInd","setPlmaInd","PLMA_IND,1,6,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getApptReqmtsInd","setApptReqmtsInd","APPT_REQMTS_IND,1,7,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLicWindowsDays","setLicWindowsDays","LIC_WINDOWS_DAYS,3,8,3,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getValSeverity","setValSeverity","VAL_SEVERITY,1,9,1,0,false|,0,CHAR,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBDO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE > :pay_name_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area) OR (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBDO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE > :pay_name_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBDO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE > :pay_name_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area) OR (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBDO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE > :pay_name_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area)) ";
		 order = " ORDER BY COMPANY_CODE , STATE_CODE , PAY_NAME_CODE , EFFECTIVE_DATE DESC , USER_AREA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBDO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE < :state_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE < :pay_name_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE < :effective_date) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA < :user_area)) ";
				else 
					pagingWhere = ".TOBDO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE < :state_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE < :pay_name_code) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE < :effective_date) OR  (STATE_CODE = :state_code AND PAY_NAME_CODE = :pay_name_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA < :user_area)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , STATE_CODE DESC  , PAY_NAME_CODE DESC  , EFFECTIVE_DATE DESC  , USER_AREA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBDO ( ");
		sb.append("COMPANY_CODE, STATE_CODE, PAY_NAME_CODE, EFFECTIVE_DATE, USER_AREA, PLMA_IND, APPT_REQMTS_IND, LIC_WINDOWS_DAYS, VAL_SEVERITY )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBDO ");
		sb.append(" SET COMPANY_CODE = ?, STATE_CODE = ?, PAY_NAME_CODE = ?, EFFECTIVE_DATE = ?, USER_AREA = ?, PLMA_IND = ?, APPT_REQMTS_IND = ?, LIC_WINDOWS_DAYS = ?, VAL_SEVERITY = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATE_CODE = ?  AND PAY_NAME_CODE = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBDO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATE_CODE = ?  AND PAY_NAME_CODE = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

}
/*------------End  TOBDOTableDescp.java-----------*/
