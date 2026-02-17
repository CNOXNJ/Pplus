/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBQO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOBQODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  VARIATION_CODE_1,  VARIATION_CODE_2,  TRX_TYPE,  PAY_CODE,  DURATION,  AGENT_ROLE_CODE,  LEVEL_INDICATOR,  PREMIUM_CATEGORY,  EFFECTIVE_DATE,  USER_AREA,  DETAIL_COMP_ELEMNT   FROM ";

	public void initialize() {
		setRowClass(TOBQORow.class);
		setTableName("TOBQO");
		setTableId("OBQ");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode1","setVariationCode1","VARIATION_CODE_1,1,2,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVariationCode2","setVariationCode2","VARIATION_CODE_2,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTrxType","setTrxType","TRX_TYPE,1,4,4,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPayCode","setPayCode","PAY_CODE,1,5,4,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDuration","setDuration","DURATION,3,6,2,0,true|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAgentRoleCode","setAgentRoleCode","AGENT_ROLE_CODE,1,7,2,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLevelIndicator","setLevelIndicator","LEVEL_INDICATOR,3,8,2,0,true|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPremiumCategory","setPremiumCategory","PREMIUM_CATEGORY,1,9,1,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,10,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserArea","setUserArea","USER_AREA,1,11,8,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDetailCompElemnt","setDetailCompElemnt","DETAIL_COMP_ELEMNT,1,12,6,0,false|,0,CHAR,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBQO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE > :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE > :pay_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION > :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE > :agent_role_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR > :level_indicator) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY > :premium_category) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY = :premium_category AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY = :premium_category AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area) OR (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY = :premium_category AND EFFECTIVE_DATE = :effective_date AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBQO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE > :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE > :pay_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION > :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE > :agent_role_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR > :level_indicator) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY > :premium_category) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY = :premium_category AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY = :premium_category AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBQO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE > :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE > :pay_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION > :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE > :agent_role_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR > :level_indicator) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY > :premium_category) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY = :premium_category AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY = :premium_category AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area) OR (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY = :premium_category AND EFFECTIVE_DATE = :effective_date AND USER_AREA = :user_area ) ) ";
					else 
						pagingWhere = ".TOBQO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 > :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 > :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE > :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE > :pay_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION > :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE > :agent_role_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR > :level_indicator) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY > :premium_category) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY = :premium_category AND EFFECTIVE_DATE > :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY = :premium_category AND EFFECTIVE_DATE = :effective_date AND USER_AREA > :user_area)) ";
		 order = " ORDER BY COMPANY_CODE , VARIATION_CODE_1 , VARIATION_CODE_2 , TRX_TYPE , PAY_CODE , DURATION , AGENT_ROLE_CODE , LEVEL_INDICATOR , PREMIUM_CATEGORY , EFFECTIVE_DATE DESC , USER_AREA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBQO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 < :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE < :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE < :pay_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION < :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE < :agent_role_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR < :level_indicator) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY < :premium_category) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY = :premium_category AND EFFECTIVE_DATE < :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY = :premium_category AND EFFECTIVE_DATE = :effective_date AND USER_AREA < :user_area)) ";
				else 
					pagingWhere = ".TOBQO WHERE ( COMPANY_CODE = :company_code ) AND  ( (VARIATION_CODE_1 < :variation_code_1) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 < :variation_code_2) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE < :trx_type) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE < :pay_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION < :duration) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE < :agent_role_code) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR < :level_indicator) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY < :premium_category) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY = :premium_category AND EFFECTIVE_DATE < :effective_date) OR  (VARIATION_CODE_1 = :variation_code_1 AND VARIATION_CODE_2 = :variation_code_2 AND TRX_TYPE = :trx_type AND PAY_CODE = :pay_code AND DURATION = :duration AND AGENT_ROLE_CODE = :agent_role_code AND LEVEL_INDICATOR = :level_indicator AND PREMIUM_CATEGORY = :premium_category AND EFFECTIVE_DATE = :effective_date AND USER_AREA < :user_area)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , VARIATION_CODE_1 DESC  , VARIATION_CODE_2 DESC  , TRX_TYPE DESC  , PAY_CODE DESC  , DURATION DESC  , AGENT_ROLE_CODE DESC  , LEVEL_INDICATOR DESC  , PREMIUM_CATEGORY DESC  , EFFECTIVE_DATE DESC  , USER_AREA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBQO ( ");
		sb.append("COMPANY_CODE, VARIATION_CODE_1, VARIATION_CODE_2, TRX_TYPE, PAY_CODE, DURATION, AGENT_ROLE_CODE, LEVEL_INDICATOR, PREMIUM_CATEGORY, EFFECTIVE_DATE, USER_AREA, DETAIL_COMP_ELEMNT )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBQO ");
		sb.append(" SET COMPANY_CODE = ?, VARIATION_CODE_1 = ?, VARIATION_CODE_2 = ?, TRX_TYPE = ?, PAY_CODE = ?, DURATION = ?, AGENT_ROLE_CODE = ?, LEVEL_INDICATOR = ?, PREMIUM_CATEGORY = ?, EFFECTIVE_DATE = ?, USER_AREA = ?, DETAIL_COMP_ELEMNT = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND TRX_TYPE = ?  AND PAY_CODE = ?  AND DURATION = ?  AND AGENT_ROLE_CODE = ?  AND LEVEL_INDICATOR = ?  AND PREMIUM_CATEGORY = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBQO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND VARIATION_CODE_1 = ?  AND VARIATION_CODE_2 = ?  AND TRX_TYPE = ?  AND PAY_CODE = ?  AND DURATION = ?  AND AGENT_ROLE_CODE = ?  AND LEVEL_INDICATOR = ?  AND PREMIUM_CATEGORY = ?  AND EFFECTIVE_DATE = ?  AND USER_AREA = ? ");
		return sb.toString();
	}

}
/*------------End  TOBQOTableDescp.java-----------*/
