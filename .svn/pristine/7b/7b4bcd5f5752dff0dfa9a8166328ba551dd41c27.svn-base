/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBIO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOBIODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  STATE_CODE,  VARIATION_CODE_1,  VARIATION_CODE_2,  PLAN_CODE,  EFFECTIVE_DATE,  APP_SIGNED_DATE_VR,  POLICY_EFF_DATE_VR,  HO_RECVD_DATE_VR   FROM ";

	public void initialize() {
		setRowClass(TOBIORow.class);
		setTableName("TOBIO");
		setTableId("OBI");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateCode","setStateCode","STATE_CODE,1,2,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode1","setVariationCode1","VARIATION_CODE_1,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode2","setVariationCode2","VARIATION_CODE_2,1,4,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPlanCode","setPlanCode","PLAN_CODE,1,5,6,0,true|,0,CHAR,0,null,,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,6,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAppSignedDateVr","setAppSignedDateVr","APP_SIGNED_DATE_VR,1,7,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPolicyEffDateVr","setPolicyEffDateVr","POLICY_EFF_DATE_VR,1,8,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getHoRecvdDateVr","setHoRecvdDateVr","HO_RECVD_DATE_VR,1,9,1,0,false|,0,CHAR,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBIO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE > :effective_date) OR (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".TOBIO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE > :effective_date)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBIO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE > :effective_date) OR (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".TOBIO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE > :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE , STATE_CODE , VARIATION_CODE_1 , VARIATION_CODE_2 , PLAN_CODE , EFFECTIVE_DATE DESC"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBIO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE < :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 < :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE < :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE < :effective_date)) ";
				else 
					pagingWhere = ".TOBIO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE < :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 < :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE < :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE < :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , STATE_CODE DESC  , VARIATION_CODE_1 DESC  , VARIATION_CODE_2 DESC  , PLAN_CODE DESC  , EFFECTIVE_DATE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBIO ( ");
		sb.append("COMPANY_CODE, STATE_CODE, VARIATION_CODE_1, VARIATION_CODE_2, PLAN_CODE, EFFECTIVE_DATE, APP_SIGNED_DATE_VR, POLICY_EFF_DATE_VR, HO_RECVD_DATE_VR )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBIO ");
		sb.append(" SET COMPANY_CODE = ?, STATE_CODE = ?, VARIATION_CODE_1 = ?, VARIATION_CODE_2 = ?, PLAN_CODE = ?, EFFECTIVE_DATE = ?, APP_SIGNED_DATE_VR = ?, POLICY_EFF_DATE_VR = ?, HO_RECVD_DATE_VR = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATE_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND PLAN_CODE = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBIO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATE_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND PLAN_CODE = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

}
/*------------End  TOBIOTableDescp.java-----------*/
