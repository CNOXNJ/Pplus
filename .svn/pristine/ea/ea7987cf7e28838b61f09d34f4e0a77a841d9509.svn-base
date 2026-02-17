/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOB8O*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOB8ODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  STATE_CODE,  VARIATION_CODE_1,  VARIATION_CODE_2,  PLAN_CODE,  EFFECTIVE_DATE,  USER_AREA,  LICENSE_LLOA1_CODE,  LICENSE_LLOA2_CODE,  LICENSE_LLOA3_CODE,  LICENSE_LLOA4_CODE,  LICENSE_LLOA5_CODE,  BUSINESS_CODE   FROM ";

	public void initialize() {
		setRowClass(TOB8ORow.class);
		setTableName("TOB8O");
		setTableId("OB8");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateCode","setStateCode","STATE_CODE,1,2,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode1","setVariationCode1","VARIATION_CODE_1,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode2","setVariationCode2","VARIATION_CODE_2,1,4,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPlanCode","setPlanCode","PLAN_CODE,1,5,6,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,6,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,7,8,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLicenseLloa1Code","setLicenseLloa1Code","LICENSE_LLOA1_CODE,1,8,3,0,false|,0,CHAR,4,OBF,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLicenseLloa2Code","setLicenseLloa2Code","LICENSE_LLOA2_CODE,1,9,3,0,false|,0,CHAR,4,OBF,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLicenseLloa3Code","setLicenseLloa3Code","LICENSE_LLOA3_CODE,1,10,3,0,false|,0,CHAR,4,OBF,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLicenseLloa4Code","setLicenseLloa4Code","LICENSE_LLOA4_CODE,1,11,3,0,false|,0,CHAR,4,OBF,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLicenseLloa5Code","setLicenseLloa5Code","LICENSE_LLOA5_CODE,1,12,3,0,false|,0,CHAR,4,OBF,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBusinessCode","setBusinessCode","BUSINESS_CODE,3,13,2,0,false|,0,INTEGER,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOB8O WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area) OR (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOB8O WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOB8O WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area) OR (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOB8O WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area)) ";
		 order = " ORDER BY COMPANY_CODE , STATE_CODE , VARIATION_CODE_1 , VARIATION_CODE_2 , PLAN_CODE , EFFECTIVE_DATE DESC , USER_AREA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOB8O WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE < :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 < :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE < :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE < :effective_date) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA < :user_area)) ";
				else 
					pagingWhere = ".TOB8O WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE < :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 < :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE < :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE < :effective_date) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA < :user_area)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , STATE_CODE DESC  , VARIATION_CODE_1 DESC  , VARIATION_CODE_2 DESC  , PLAN_CODE DESC  , EFFECTIVE_DATE DESC  , USER_AREA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOB8O ( ");
		sb.append("COMPANY_CODE, STATE_CODE, VARIATION_CODE_1, VARIATION_CODE_2, PLAN_CODE, EFFECTIVE_DATE, USER_AREA, LICENSE_LLOA1_CODE, LICENSE_LLOA2_CODE, LICENSE_LLOA3_CODE, LICENSE_LLOA4_CODE, LICENSE_LLOA5_CODE, BUSINESS_CODE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOB8O ");
		sb.append(" SET COMPANY_CODE = ?, STATE_CODE = ?, VARIATION_CODE_1 = ?, VARIATION_CODE_2 = ?, PLAN_CODE = ?, EFFECTIVE_DATE = ?, USER_AREA = ?, LICENSE_LLOA1_CODE = ?, LICENSE_LLOA2_CODE = ?, LICENSE_LLOA3_CODE = ?, LICENSE_LLOA4_CODE = ?, LICENSE_LLOA5_CODE = ?, BUSINESS_CODE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATE_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND PLAN_CODE = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOB8O ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATE_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND PLAN_CODE = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

}
/*------------End  TOB8OTableDescp.java-----------*/
