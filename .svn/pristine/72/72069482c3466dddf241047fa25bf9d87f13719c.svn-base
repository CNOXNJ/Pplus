/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBEO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOBEODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  STAT_CO_CODE,  VARIATION_CODE_1,  VARIATION_CODE_2,  COV_PLAN_CODE,  EFFECTIVE_DATE,  COMM_OPTION,  USER_AREA,  ABC_VAL_FREQ,  ABC_VAL_METHOD,  WAITING_PERIOD,  MIN_ASSET_VALUE   FROM ";

	public void initialize() {
		setRowClass(TOBEORow.class);
		setTableName("TOBEO");
		setTableId("OBE");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStatCoCode","setStatCoCode","STAT_CO_CODE,1,2,3,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode1","setVariationCode1","VARIATION_CODE_1,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode2","setVariationCode2","VARIATION_CODE_2,1,4,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCovPlanCode","setCovPlanCode","COV_PLAN_CODE,1,5,6,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,6,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCommOption","setCommOption","COMM_OPTION,1,7,4,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,8,8,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAbcValFreq","setAbcValFreq","ABC_VAL_FREQ,3,9,2,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAbcValMethod","setAbcValMethod","ABC_VAL_METHOD,1,10,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getWaitingPeriod","setWaitingPeriod","WAITING_PERIOD,3,11,3,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinAssetValue","setMinAssetValue","MIN_ASSET_VALUE,3,12,11,2,false|,0,DOUBLE,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBEO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STAT_CO_CODE > :stat_co_code) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE > :cov_plan_code) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE = :effective_date AND COMM_OPTION > :comm_option) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE = :effective_date AND COMM_OPTION = :comm_option AND USER_AREA > :user_area) OR (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE = :effective_date AND COMM_OPTION = :comm_option AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBEO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STAT_CO_CODE > :stat_co_code) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE > :cov_plan_code) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE = :effective_date AND COMM_OPTION > :comm_option) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE = :effective_date AND COMM_OPTION = :comm_option AND USER_AREA > :user_area)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBEO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STAT_CO_CODE > :stat_co_code) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE > :cov_plan_code) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE = :effective_date AND COMM_OPTION > :comm_option) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE = :effective_date AND COMM_OPTION = :comm_option AND USER_AREA > :user_area) OR (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE = :effective_date AND COMM_OPTION = :comm_option AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBEO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STAT_CO_CODE > :stat_co_code) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 > :variation_code_1) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE > :cov_plan_code) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE = :effective_date AND COMM_OPTION > :comm_option) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE = :effective_date AND COMM_OPTION = :comm_option AND USER_AREA > :user_area)) ";
		 order = " ORDER BY COMPANY_CODE , STAT_CO_CODE , VARIATION_CODE_1 , VARIATION_CODE_2 , COV_PLAN_CODE , EFFECTIVE_DATE DESC , COMM_OPTION , USER_AREA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBEO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STAT_CO_CODE < :stat_co_code) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 < :variation_code_1) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE < :cov_plan_code) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE < :effective_date) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE = :effective_date AND COMM_OPTION < :comm_option) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE = :effective_date AND COMM_OPTION = :comm_option AND USER_AREA < :user_area)) ";
				else 
					pagingWhere = ".TOBEO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STAT_CO_CODE < :stat_co_code) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 < :variation_code_1) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE < :cov_plan_code) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE < :effective_date) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE = :effective_date AND COMM_OPTION < :comm_option) OR  (STAT_CO_CODE = :stat_co_code AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND COV_PLAN_CODE = :cov_plan_code AND EFFECTIVE_DATE = :effective_date AND COMM_OPTION = :comm_option AND USER_AREA < :user_area)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , STAT_CO_CODE DESC  , VARIATION_CODE_1 DESC  , VARIATION_CODE_2 DESC  , COV_PLAN_CODE DESC  , EFFECTIVE_DATE DESC  , COMM_OPTION DESC  , USER_AREA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBEO ( ");
		sb.append("COMPANY_CODE, STAT_CO_CODE, VARIATION_CODE_1, VARIATION_CODE_2, COV_PLAN_CODE, EFFECTIVE_DATE, COMM_OPTION, USER_AREA, ABC_VAL_FREQ, ABC_VAL_METHOD, WAITING_PERIOD, MIN_ASSET_VALUE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBEO ");
		sb.append(" SET COMPANY_CODE = ?, STAT_CO_CODE = ?, VARIATION_CODE_1 = ?, VARIATION_CODE_2 = ?, COV_PLAN_CODE = ?, EFFECTIVE_DATE = ?, COMM_OPTION = ?, USER_AREA = ?, ABC_VAL_FREQ = ?, ABC_VAL_METHOD = ?, WAITING_PERIOD = ?, MIN_ASSET_VALUE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STAT_CO_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND COV_PLAN_CODE = ?  AND EFFECTIVE_DATE = ?  AND COMM_OPTION = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBEO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STAT_CO_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND COV_PLAN_CODE = ?  AND EFFECTIVE_DATE = ?  AND COMM_OPTION = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

}
/*------------End  TOBEOTableDescp.java-----------*/
