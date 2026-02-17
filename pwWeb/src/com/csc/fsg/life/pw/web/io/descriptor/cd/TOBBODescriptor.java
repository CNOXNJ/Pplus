/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBBO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOBBODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  VARIATION_CODE_1,  VARIATION_CODE_2,  BASE_PLAN_CODE,  COVERAGE_PLAN_CD,  EFFECTIVE_DATE,  USER_AREA,  SP_CLS_COMM_CODE,  SP_CLS_DURATION,  SP_CLS_LIMIT_IND,  RAT_FCTR_COMM_CODE,  RAT_FCTR_DURATION,  RAT_FCTR_DUR_LIM_I,  RAT_FCTR_AMT_IND,  RAT_FCTR_AMT_PCT,  RAT_FCTR_AMT_LIM_I,  FLAT_EX_COMM_CODE,  FLAT_EX_DUR,  FLAT_EX_DUR_LIM_I,  FLAT_EX_ACCUM_IND,  FLAT_EX_AMOUNT,  FLAT_EX_AMT_LIM_I   FROM ";

	public void initialize() {
		setRowClass(TOBBORow.class);
		setTableName("TOBBO");
		setTableId("OBB");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode1","setVariationCode1","VARIATION_CODE_1,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode2","setVariationCode2","VARIATION_CODE_2,1,4,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBasePlanCode","setBasePlanCode","BASE_PLAN_CODE,1,5,6,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCoveragePlanCd","setCoveragePlanCd","COVERAGE_PLAN_CD,1,6,6,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,7,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,8,8,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSpClsCommCode","setSpClsCommCode","SP_CLS_COMM_CODE,1,9,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSpClsDuration","setSpClsDuration","SP_CLS_DURATION,3,10,3,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSpClsLimitInd","setSpClsLimitInd","SP_CLS_LIMIT_IND,1,11,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRatFctrCommCode","setRatFctrCommCode","RAT_FCTR_COMM_CODE,1,12,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRatFctrDuration","setRatFctrDuration","RAT_FCTR_DURATION,3,13,3,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRatFctrDurLimI","setRatFctrDurLimI","RAT_FCTR_DUR_LIM_I,1,14,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRatFctrAmtInd","setRatFctrAmtInd","RAT_FCTR_AMT_IND,1,15,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRatFctrAmtPct","setRatFctrAmtPct","RAT_FCTR_AMT_PCT,3,16,5,2,false|,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRatFctrAmtLimI","setRatFctrAmtLimI","RAT_FCTR_AMT_LIM_I,1,17,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlatExCommCode","setFlatExCommCode","FLAT_EX_COMM_CODE,1,18,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlatExDur","setFlatExDur","FLAT_EX_DUR,3,19,3,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlatExDurLimI","setFlatExDurLimI","FLAT_EX_DUR_LIM_I,1,20,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlatExAccumInd","setFlatExAccumInd","FLAT_EX_ACCUM_IND,1,21,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlatExAmount","setFlatExAmount","FLAT_EX_AMOUNT,3,22,5,2,false|,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlatExAmtLimI","setFlatExAmtLimI","FLAT_EX_AMT_LIM_I,1,23,1,0,false|,0,CHAR,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBBO WHERE ( COMPANY_CODE = :company_code ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE > :base_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD > :coverage_plan_cd) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD = :coverage_plan_cd AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD = :coverage_plan_cd AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area) OR (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD = :coverage_plan_cd AND EFFECTIVE_DATE = :effective_date AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBBO WHERE ( COMPANY_CODE = :company_code ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE > :base_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD > :coverage_plan_cd) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD = :coverage_plan_cd AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD = :coverage_plan_cd AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBBO WHERE ( COMPANY_CODE = :company_code ) AND  ( (TABLE_SUBSET > :table_subset) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 > :variation_code_1) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE > :base_plan_code) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD > :coverage_plan_cd) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD = :coverage_plan_cd AND EFFECTIVE_DATE > :effective_date) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD = :coverage_plan_cd AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area) OR (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD = :coverage_plan_cd AND EFFECTIVE_DATE = :effective_date AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBBO WHERE ( COMPANY_CODE = :company_code ) AND  ( (TABLE_SUBSET > :table_subset) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 > :variation_code_1) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE > :base_plan_code) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD > :coverage_plan_cd) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD = :coverage_plan_cd AND EFFECTIVE_DATE > :effective_date) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD = :coverage_plan_cd AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area)) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , VARIATION_CODE_1 , VARIATION_CODE_2 , BASE_PLAN_CODE , COVERAGE_PLAN_CD , EFFECTIVE_DATE DESC , USER_AREA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBBO WHERE ( COMPANY_CODE = :company_code ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (VARIATION_CODE_1 < :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE < :base_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD < :coverage_plan_cd) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD = :coverage_plan_cd AND EFFECTIVE_DATE < :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD = :coverage_plan_cd AND EFFECTIVE_DATE = :effective_date AND USER_AREA < :user_area)) ";
				else 
					pagingWhere = ".TOBBO WHERE ( COMPANY_CODE = :company_code ) AND  ( (TABLE_SUBSET < :table_subset) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 < :variation_code_1) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE < :base_plan_code) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD < :coverage_plan_cd) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD = :coverage_plan_cd AND EFFECTIVE_DATE < :effective_date) OR  (TABLE_SUBSET = :table_subset AND VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND COVERAGE_PLAN_CD = :coverage_plan_cd AND EFFECTIVE_DATE = :effective_date AND USER_AREA < :user_area)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , VARIATION_CODE_1 DESC  , VARIATION_CODE_2 DESC  , BASE_PLAN_CODE DESC  , COVERAGE_PLAN_CD DESC  , EFFECTIVE_DATE DESC  , USER_AREA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBBO ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, VARIATION_CODE_1, VARIATION_CODE_2, BASE_PLAN_CODE, COVERAGE_PLAN_CD, EFFECTIVE_DATE, USER_AREA, SP_CLS_COMM_CODE, SP_CLS_DURATION, SP_CLS_LIMIT_IND, RAT_FCTR_COMM_CODE, RAT_FCTR_DURATION, RAT_FCTR_DUR_LIM_I, RAT_FCTR_AMT_IND, RAT_FCTR_AMT_PCT, RAT_FCTR_AMT_LIM_I, FLAT_EX_COMM_CODE, FLAT_EX_DUR, FLAT_EX_DUR_LIM_I, FLAT_EX_ACCUM_IND, FLAT_EX_AMOUNT, FLAT_EX_AMT_LIM_I )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBBO ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, VARIATION_CODE_1 = ?, VARIATION_CODE_2 = ?, BASE_PLAN_CODE = ?, COVERAGE_PLAN_CD = ?, EFFECTIVE_DATE = ?, USER_AREA = ?, SP_CLS_COMM_CODE = ?, SP_CLS_DURATION = ?, SP_CLS_LIMIT_IND = ?, RAT_FCTR_COMM_CODE = ?, RAT_FCTR_DURATION = ?, RAT_FCTR_DUR_LIM_I = ?, RAT_FCTR_AMT_IND = ?, RAT_FCTR_AMT_PCT = ?, RAT_FCTR_AMT_LIM_I = ?, FLAT_EX_COMM_CODE = ?, FLAT_EX_DUR = ?, FLAT_EX_DUR_LIM_I = ?, FLAT_EX_ACCUM_IND = ?, FLAT_EX_AMOUNT = ?, FLAT_EX_AMT_LIM_I = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND BASE_PLAN_CODE = ?  AND COVERAGE_PLAN_CD = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBBO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND BASE_PLAN_CODE = ?  AND COVERAGE_PLAN_CD = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

}
/*------------End  TOBBOTableDescp.java-----------*/
