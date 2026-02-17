/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBAO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOBAODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  VARIATION_CODE_1,  VARIATION_CODE_2,  BASE_PLAN_CODE,  EFFECTIVE_DATE,  USER_AREA,  BANDING_DEF,  BANDING_METHOD,  COMM_RATE_DUR_DEF,  COVERAGE_IND,  PREMIUM_IND,  MIN_PREM_END_DUR,  COI_BEG_DUR,  COI_END_DUR,  TABLE_SUBSET,  CHRBK_IND,  CHRBK_MAX_DUR,  CHRBK_BASIS,  CHRBK_CNTRL,  CHRBK_DUR_DEF,  AGE_DEF,  HIGH_WATER_IND   FROM ";

	public void initialize() {
		setRowClass(TOBAORow.class);
		setTableName("TOBAO");
		setTableId("OBA");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode1","setVariationCode1","VARIATION_CODE_1,1,2,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode2","setVariationCode2","VARIATION_CODE_2,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBasePlanCode","setBasePlanCode","BASE_PLAN_CODE,1,4,6,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,5,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,6,8,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBandingDef","setBandingDef","BANDING_DEF,1,7,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBandingMethod","setBandingMethod","BANDING_METHOD,1,8,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCommRateDurDef","setCommRateDurDef","COMM_RATE_DUR_DEF,1,9,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCoverageInd","setCoverageInd","COVERAGE_IND,1,10,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPremiumInd","setPremiumInd","PREMIUM_IND,1,11,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinPremEndDur","setMinPremEndDur","MIN_PREM_END_DUR,3,12,3,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCoiBegDur","setCoiBegDur","COI_BEG_DUR,3,13,3,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCoiEndDur","setCoiEndDur","COI_END_DUR,3,14,3,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,15,3,0,false|,0,CHAR,4,OBB,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChrbkInd","setChrbkInd","CHRBK_IND,1,16,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChrbkMaxDur","setChrbkMaxDur","CHRBK_MAX_DUR,3,17,3,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChrbkBasis","setChrbkBasis","CHRBK_BASIS,1,18,4,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChrbkCntrl","setChrbkCntrl","CHRBK_CNTRL,1,19,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChrbkDurDef","setChrbkDurDef","CHRBK_DUR_DEF,1,20,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAgeDef","setAgeDef","AGE_DEF,1,21,1,0,false|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getHighWaterInd","setHighWaterInd","HIGH_WATER_IND,1,22,1,0,false|,0,CHAR,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBAO WHERE ( COMPANY_CODE = :company_code ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE > :base_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area) OR (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBAO WHERE ( COMPANY_CODE = :company_code ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE > :base_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBAO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE > :base_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area) OR (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBAO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE > :base_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area)) ";
		 order = " ORDER BY COMPANY_CODE , VARIATION_CODE_1 , VARIATION_CODE_2 , BASE_PLAN_CODE , EFFECTIVE_DATE DESC , USER_AREA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBAO WHERE ( COMPANY_CODE = :company_code ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (VARIATION_CODE_1 < :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE < :base_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND EFFECTIVE_DATE < :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA < :user_area)) ";
				else 
					pagingWhere = ".TOBAO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 < :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE < :base_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND EFFECTIVE_DATE < :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND BASE_PLAN_CODE = :base_plan_code AND EFFECTIVE_DATE = :effective_date AND USER_AREA < :user_area)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , VARIATION_CODE_1 DESC  , VARIATION_CODE_2 DESC  , BASE_PLAN_CODE DESC  , EFFECTIVE_DATE DESC  , USER_AREA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBAO ( ");
		sb.append("COMPANY_CODE, VARIATION_CODE_1, VARIATION_CODE_2, BASE_PLAN_CODE, EFFECTIVE_DATE, USER_AREA, BANDING_DEF, BANDING_METHOD, COMM_RATE_DUR_DEF, COVERAGE_IND, PREMIUM_IND, MIN_PREM_END_DUR, COI_BEG_DUR, COI_END_DUR, TABLE_SUBSET, CHRBK_IND, CHRBK_MAX_DUR, CHRBK_BASIS, CHRBK_CNTRL, CHRBK_DUR_DEF, AGE_DEF, HIGH_WATER_IND )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBAO ");
		sb.append(" SET COMPANY_CODE = ?, VARIATION_CODE_1 = ?, VARIATION_CODE_2 = ?, BASE_PLAN_CODE = ?, EFFECTIVE_DATE = ?, USER_AREA = ?, BANDING_DEF = ?, BANDING_METHOD = ?, COMM_RATE_DUR_DEF = ?, COVERAGE_IND = ?, PREMIUM_IND = ?, MIN_PREM_END_DUR = ?, COI_BEG_DUR = ?, COI_END_DUR = ?, TABLE_SUBSET = ?, CHRBK_IND = ?, CHRBK_MAX_DUR = ?, CHRBK_BASIS = ?, CHRBK_CNTRL = ?, CHRBK_DUR_DEF = ?, AGE_DEF = ?, HIGH_WATER_IND = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND BASE_PLAN_CODE = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBAO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND BASE_PLAN_CODE = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

}
/*------------End  TOBAOTableDescp.java-----------*/
