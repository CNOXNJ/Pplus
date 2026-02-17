/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBJO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOBJODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  STATE_CODE,  VARIATION_CODE_1,  VARIATION_CODE_2,  PLAN_CODE,  EFFECTIVE_DATE,  LICENSE_ALOA1_CODE,  LICENSE_ALOA2_CODE,  LICENSE_ALOA3_CODE,  LICENSE_ALOA4_CODE,  LICENSE_ALOA5_CODE   FROM ";

	public void initialize() {
		setRowClass(TOBJORow.class);
		setTableName("TOBJO");
		setTableId("OBJ");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateCode","setStateCode","STATE_CODE,1,2,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode1","setVariationCode1","VARIATION_CODE_1,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode2","setVariationCode2","VARIATION_CODE_2,1,4,1,0,true|,0,CHAR,0,null,,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPlanCode","setPlanCode","PLAN_CODE,1,5,6,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,6,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLicenseAloa1Code","setLicenseAloa1Code","LICENSE_ALOA1_CODE,1,7,3,0,false|,0,CHAR,4,OBF,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLicenseAloa2Code","setLicenseAloa2Code","LICENSE_ALOA2_CODE,1,8,3,0,false|,0,CHAR,4,OBF,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLicenseAloa3Code","setLicenseAloa3Code","LICENSE_ALOA3_CODE,1,9,3,0,false|,0,CHAR,4,OBF,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLicenseAloa4Code","setLicenseAloa4Code","LICENSE_ALOA4_CODE,1,10,3,0,false|,0,CHAR,4,OBF,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLicenseAloa5Code","setLicenseAloa5Code","LICENSE_ALOA5_CODE,1,11,3,0,false|,0,CHAR,4,OBF,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBJO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE > :effective_date) OR (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".TOBJO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE > :effective_date)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBJO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE > :effective_date) OR (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".TOBJO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE > :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE > :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE , STATE_CODE , VARIATION_CODE_1 , VARIATION_CODE_2 , PLAN_CODE , EFFECTIVE_DATE DESC"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBJO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE < :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 < :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE < :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE < :effective_date)) ";
				else 
					pagingWhere = ".TOBJO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE < :state_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 < :variation_code_1) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE < :plan_code) OR  (STATE_CODE = :state_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND PLAN_CODE = :plan_code AND EFFECTIVE_DATE < :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , STATE_CODE DESC  , VARIATION_CODE_1 DESC  , VARIATION_CODE_2 DESC  , PLAN_CODE DESC  , EFFECTIVE_DATE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBJO ( ");
		sb.append("COMPANY_CODE, STATE_CODE, VARIATION_CODE_1, VARIATION_CODE_2, PLAN_CODE, EFFECTIVE_DATE, LICENSE_ALOA1_CODE, LICENSE_ALOA2_CODE, LICENSE_ALOA3_CODE, LICENSE_ALOA4_CODE, LICENSE_ALOA5_CODE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBJO ");
		sb.append(" SET COMPANY_CODE = ?, STATE_CODE = ?, VARIATION_CODE_1 = ?, VARIATION_CODE_2 = ?, PLAN_CODE = ?, EFFECTIVE_DATE = ?, LICENSE_ALOA1_CODE = ?, LICENSE_ALOA2_CODE = ?, LICENSE_ALOA3_CODE = ?, LICENSE_ALOA4_CODE = ?, LICENSE_ALOA5_CODE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATE_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND PLAN_CODE = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBJO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATE_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND PLAN_CODE = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

}
/*------------End  TOBJOTableDescp.java-----------*/
