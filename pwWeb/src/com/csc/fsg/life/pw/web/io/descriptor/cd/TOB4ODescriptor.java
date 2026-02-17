/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOB4O*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOB4ODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  VARIATION_CODE_1,  VARIATION_CODE_2,  ADV_PLAN_CODE,  EFFECTIVE_DATE,  COV_PLAN_CODE,  TRX_TYPE,  DURATION,  LEVEL_CODE,  AGENT_ROLE_CODE,  USER_AREA,  ADVANCE_BASIS,  BILL_OPT_CD_1,  BILL_OPT_CD_2,  BILL_OPT_CD_3,  BILL_OPT_CD_4,  BILL_OPT_CD_5,  BILL_OPT_CD_6,  PCT_MON_USE_CODE,  ADVANCE_PCT,  ADVANCE_MON   FROM ";

	public void initialize() {
		setRowClass(TOB4ORow.class);
		setTableName("TOB4O");
		setTableId("OB4");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode1","setVariationCode1","VARIATION_CODE_1,1,2,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode2","setVariationCode2","VARIATION_CODE_2,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdvPlanCode","setAdvPlanCode","ADV_PLAN_CODE,1,4,6,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,5,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCovPlanCode","setCovPlanCode","COV_PLAN_CODE,1,6,6,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTrxType","setTrxType","TRX_TYPE,1,7,4,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDuration","setDuration","DURATION,3,8,2,0,true|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLevelCode","setLevelCode","LEVEL_CODE,3,9,2,0,true|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAgentRoleCode","setAgentRoleCode","AGENT_ROLE_CODE,1,10,2,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,11,8,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdvanceBasis","setAdvanceBasis","ADVANCE_BASIS,1,12,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBillOptCd1","setBillOptCd1","BILL_OPT_CD_1,1,13,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBillOptCd2","setBillOptCd2","BILL_OPT_CD_2,1,14,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBillOptCd3","setBillOptCd3","BILL_OPT_CD_3,1,15,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBillOptCd4","setBillOptCd4","BILL_OPT_CD_4,1,16,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBillOptCd5","setBillOptCd5","BILL_OPT_CD_5,1,17,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBillOptCd6","setBillOptCd6","BILL_OPT_CD_6,1,18,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPctMonUseCode","setPctMonUseCode","PCT_MON_USE_CODE,1,19,1,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdvancePct","setAdvancePct","ADVANCE_PCT,3,20,5,2,false|,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdvanceMon","setAdvanceMon","ADVANCE_MON,3,21,2,0,false|,0,INTEGER,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOB4O WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE > :adv_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE > :cov_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE > :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION > :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE > :level_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE = :level_code AND AGENT_ROLE_CODE > :agent_role_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE = :level_code AND AGENT_ROLE_CODE = :agent_role_code AND USER_AREA > :user_area) OR (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE = :level_code AND AGENT_ROLE_CODE = :agent_role_code AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOB4O WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE > :adv_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE > :cov_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE > :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION > :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE > :level_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE = :level_code AND AGENT_ROLE_CODE > :agent_role_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE = :level_code AND AGENT_ROLE_CODE = :agent_role_code AND USER_AREA > :user_area)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOB4O WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE > :adv_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE > :cov_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE > :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION > :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE > :level_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE = :level_code AND AGENT_ROLE_CODE > :agent_role_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE = :level_code AND AGENT_ROLE_CODE = :agent_role_code AND USER_AREA > :user_area) OR (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE = :level_code AND AGENT_ROLE_CODE = :agent_role_code AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOB4O WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE > :adv_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE > :cov_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE > :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION > :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE > :level_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE = :level_code AND AGENT_ROLE_CODE > :agent_role_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE = :level_code AND AGENT_ROLE_CODE = :agent_role_code AND USER_AREA > :user_area)) ";
		 order = " ORDER BY COMPANY_CODE , VARIATION_CODE_1 , VARIATION_CODE_2 , ADV_PLAN_CODE , EFFECTIVE_DATE DESC , COV_PLAN_CODE , TRX_TYPE , DURATION , LEVEL_CODE , AGENT_ROLE_CODE , USER_AREA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOB4O WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 < :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE < :adv_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE < :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE < :cov_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE < :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION < :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE < :level_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE = :level_code AND AGENT_ROLE_CODE < :agent_role_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE = :level_code AND AGENT_ROLE_CODE = :agent_role_code AND USER_AREA < :user_area)) ";
				else 
					pagingWhere = ".TOB4O WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 < :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE < :adv_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE < :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE < :cov_plan_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE < :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION < :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE < :level_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE = :level_code AND AGENT_ROLE_CODE < :agent_role_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND ADV_PLAN_CODE = :adv_plan_code AND EFFECTIVE_DATE = :effective_date AND COV_PLAN_CODE = :cov_plan_code AND TRX_TYPE = :trx_type AND DURATION = :duration AND LEVEL_CODE = :level_code AND AGENT_ROLE_CODE = :agent_role_code AND USER_AREA < :user_area)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , VARIATION_CODE_1 DESC  , VARIATION_CODE_2 DESC  , ADV_PLAN_CODE DESC  , EFFECTIVE_DATE DESC  , COV_PLAN_CODE DESC  , TRX_TYPE DESC  , DURATION DESC  , LEVEL_CODE DESC  , AGENT_ROLE_CODE DESC  , USER_AREA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOB4O ( ");
		sb.append("COMPANY_CODE, VARIATION_CODE_1, VARIATION_CODE_2, ADV_PLAN_CODE, EFFECTIVE_DATE, COV_PLAN_CODE, TRX_TYPE, DURATION, LEVEL_CODE, AGENT_ROLE_CODE, USER_AREA, ADVANCE_BASIS, BILL_OPT_CD_1, BILL_OPT_CD_2, BILL_OPT_CD_3, BILL_OPT_CD_4, BILL_OPT_CD_5, BILL_OPT_CD_6, PCT_MON_USE_CODE, ADVANCE_PCT, ADVANCE_MON )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOB4O ");
		sb.append(" SET COMPANY_CODE = ?, VARIATION_CODE_1 = ?, VARIATION_CODE_2 = ?, ADV_PLAN_CODE = ?, EFFECTIVE_DATE = ?, COV_PLAN_CODE = ?, TRX_TYPE = ?, DURATION = ?, LEVEL_CODE = ?, AGENT_ROLE_CODE = ?, USER_AREA = ?, ADVANCE_BASIS = ?, BILL_OPT_CD_1 = ?, BILL_OPT_CD_2 = ?, BILL_OPT_CD_3 = ?, BILL_OPT_CD_4 = ?, BILL_OPT_CD_5 = ?, BILL_OPT_CD_6 = ?, PCT_MON_USE_CODE = ?, ADVANCE_PCT = ?, ADVANCE_MON = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND ADV_PLAN_CODE = ?  AND EFFECTIVE_DATE = ?  AND COV_PLAN_CODE = ?  AND TRX_TYPE = ?  AND DURATION = ?  AND LEVEL_CODE = ?  AND AGENT_ROLE_CODE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOB4O ");
		sb.append(" WHERE COMPANY_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND ADV_PLAN_CODE = ?  AND EFFECTIVE_DATE = ?  AND COV_PLAN_CODE = ?  AND TRX_TYPE = ?  AND DURATION = ?  AND LEVEL_CODE = ?  AND AGENT_ROLE_CODE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

}
/*------------End  TOB4OTableDescp.java-----------*/
