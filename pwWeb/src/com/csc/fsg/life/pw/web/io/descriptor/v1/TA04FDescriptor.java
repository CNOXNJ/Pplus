/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TA04F*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class TA04FDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  LINE_OF_BUSINESS,  MEMO_CODE,  PLAN_DESCRIPTION,  AGE_DEF_CDE,  AGE_DEF_TIMING_CDE,  YEAR_INDICATOR,  MAXIMUM_YEAR_PYMT,  MINIMUM_PAYMENT,  BLENDED_RATE_IND,  OUT_FND_TRNS_YR_IN,  NUM_ALLOW_TRANS_YR,  NUM_OUT_FREE_TR_YR,  CANADIAN_MIN_DB_PC,  CANADIAN_MIN_MB_PC,  BYPASS_VAR_PROC_IN,  FUTURE_VALUE_DAYS,  ANNUITY_LEAD_DAYS,  AUTO_ANNUITY_IND,  ANN_STATE_TYPE,  TAMRA_403B_PROCESS,  FUTURE_PROCESS_DAY,  MRD_INDICATOR,  MRD_NOTICE_DAYS,  MRD_INTERVAL_DAYS,  CAN_TKC_MIN_DIST_D,  COMPARE_IND,  COMPARE_PERIOD,  COMPARE_DURATION,  MAX_CONTINUE_DUR,  CONTINGENT_ANN_IND,  EIA_INDICATOR   FROM ";

	public void initialize() {
		setRowClass(TA04FRow.class);
		setTableName("TA04F");
		setTableId("A04");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/annuityBusinessRules/a04.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/annuityBusinessRules/a04.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/annuityBusinessRules/a04.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLineOfBusiness","setLineOfBusiness","LINE_OF_BUSINESS,1,4,3,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a04.htm#LINE_OF_BUSINESS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,5,2,0,true|,0,CHAR,4,null,null,null,help/annuityBusinessRules/a04.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPlanDescription","setPlanDescription","PLAN_DESCRIPTION,1,6,20,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a04.htm#PLAN_DESCRIPTION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAgeDefCde","setAgeDefCde","AGE_DEF_CDE,1,7,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a04.htm#AGE_DEF_CDE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAgeDefTimingCde","setAgeDefTimingCde","AGE_DEF_TIMING_CDE,1,8,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a04.htm#AGE_DEF_TIMING_CDE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getYearIndicator","setYearIndicator","YEAR_INDICATOR,1,9,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a04.htm#YEAR_INDICATOR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaximumYearPymt","setMaximumYearPymt","MAXIMUM_YEAR_PYMT,3,10,10,2,false|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a04.htm#MAXIMUM_YEAR_PYMT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumPayment","setMinimumPayment","MINIMUM_PAYMENT,3,11,10,2,false|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a04.htm#MINIMUM_PAYMENT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBlendedRateInd","setBlendedRateInd","BLENDED_RATE_IND,1,12,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a04.htm#BLENDED_RATE_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOutFndTrnsYrIn","setOutFndTrnsYrIn","OUT_FND_TRNS_YR_IN,1,13,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a04.htm#OUT_FND_TRNS_YR_IN"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getNumAllowTransYr","setNumAllowTransYr","NUM_ALLOW_TRANS_YR,3,14,3,0,false|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a04.htm#NUM_ALLOW_TRANS_YR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getNumOutFreeTrYr","setNumOutFreeTrYr","NUM_OUT_FREE_TR_YR,3,15,3,0,false|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a04.htm#NUM_OUT_FREE_TR_YR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCanadianMinDbPc","setCanadianMinDbPc","CANADIAN_MIN_DB_PC,3,16,3,1,false|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a04.htm#CANADIAN_MIN_DB_PC"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCanadianMinMbPc","setCanadianMinMbPc","CANADIAN_MIN_MB_PC,3,17,3,1,false|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a04.htm#CANADIAN_MIN_MB_PC"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBypassVarProcIn","setBypassVarProcIn","BYPASS_VAR_PROC_IN,1,18,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a04.htm#BYPASS_VAR_PROC_IN"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFutureValueDays","setFutureValueDays","FUTURE_VALUE_DAYS,3,19,3,0,false|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a04.htm#FUTURE_VALUE_DAYS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAnnuityLeadDays","setAnnuityLeadDays","ANNUITY_LEAD_DAYS,3,20,3,0,false|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a04.htm#ANNUITY_LEAD_DAYS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAutoAnnuityInd","setAutoAnnuityInd","AUTO_ANNUITY_IND,1,21,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a04.htm#AUTO_ANNUITY_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAnnStateType","setAnnStateType","ANN_STATE_TYPE,1,22,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a04.htm#ANN_STATE_TYPE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTamra403bProcess","setTamra403bProcess","TAMRA_403B_PROCESS,1,23,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a04.htm#TAMRA_403B_PROCESS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFutureProcessDay","setFutureProcessDay","FUTURE_PROCESS_DAY,3,24,3,0,false|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a04.htm#FUTURE_PROCESS_DAY"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMrdIndicator","setMrdIndicator","MRD_INDICATOR,1,25,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a04.htm#MRD_INDICATOR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMrdNoticeDays","setMrdNoticeDays","MRD_NOTICE_DAYS,3,26,3,0,false|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a04.htm#MRD_NOTICE_DAYS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMrdIntervalDays","setMrdIntervalDays","MRD_INTERVAL_DAYS,3,27,3,0,false|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a04.htm#MRD_INTERVAL_DAYS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCanTkcMinDistD","setCanTkcMinDistD","CAN_TKC_MIN_DIST_D,3,28,3,0,false|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a04.htm#CAN_TKC_MIN_DIST_D"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompareInd","setCompareInd","COMPARE_IND,1,29,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a04.htm#COMPARE_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getComparePeriod","setComparePeriod","COMPARE_PERIOD,3,30,3,0,false|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a04.htm#COMPARE_PERIOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompareDuration","setCompareDuration","COMPARE_DURATION,3,31,3,0,false|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a04.htm#COMPARE_DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxContinueDur","setMaxContinueDur","MAX_CONTINUE_DUR,3,32,3,0,false|,0,INTEGER,0,null,null,null,help/payoutBusinessRules/A04.htm#MAX_CONTINUE_DUR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getContingentAnnInd","setContingentAnnInd","CONTINGENT_ANN_IND,1,33,1,0,false|,0,CHAR,0,null,null,null,help/payoutBusinessRules/A04.htm#CONTINGENT_ANN_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEiaIndicator","setEiaIndicator","EIA_INDICATOR,1,34,1,0,false|,0,CHAR,2,null,null,null,help/payoutBusinessRules/A04.htm#EIA_INDICATOR"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TA04F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LINE_OF_BUSINESS CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".TA04F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LINE_OF_BUSINESS CONCAT  MEMO_CODE > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TA04F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LINE_OF_BUSINESS CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".TA04F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LINE_OF_BUSINESS CONCAT  MEMO_CODE > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE , LINE_OF_BUSINESS , MEMO_CODE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TA04F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LINE_OF_BUSINESS CONCAT  MEMO_CODE < ?  ) ";
				else 
					pagingWhere = ".TA04F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LINE_OF_BUSINESS CONCAT  MEMO_CODE < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , LINE_OF_BUSINESS DESC  , MEMO_CODE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TA04F ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, LINE_OF_BUSINESS, MEMO_CODE, PLAN_DESCRIPTION, AGE_DEF_CDE, AGE_DEF_TIMING_CDE, YEAR_INDICATOR, MAXIMUM_YEAR_PYMT, MINIMUM_PAYMENT, BLENDED_RATE_IND, OUT_FND_TRNS_YR_IN, NUM_ALLOW_TRANS_YR, NUM_OUT_FREE_TR_YR, CANADIAN_MIN_DB_PC, CANADIAN_MIN_MB_PC, BYPASS_VAR_PROC_IN, FUTURE_VALUE_DAYS, ANNUITY_LEAD_DAYS, AUTO_ANNUITY_IND, ANN_STATE_TYPE, TAMRA_403B_PROCESS, FUTURE_PROCESS_DAY, MRD_INDICATOR, MRD_NOTICE_DAYS, MRD_INTERVAL_DAYS, CAN_TKC_MIN_DIST_D, COMPARE_IND, COMPARE_PERIOD, COMPARE_DURATION, MAX_CONTINUE_DUR, CONTINGENT_ANN_IND, EIA_INDICATOR )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TA04F ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, LINE_OF_BUSINESS = ?, MEMO_CODE = ?, PLAN_DESCRIPTION = ?, AGE_DEF_CDE = ?, AGE_DEF_TIMING_CDE = ?, YEAR_INDICATOR = ?, MAXIMUM_YEAR_PYMT = ?, MINIMUM_PAYMENT = ?, BLENDED_RATE_IND = ?, OUT_FND_TRNS_YR_IN = ?, NUM_ALLOW_TRANS_YR = ?, NUM_OUT_FREE_TR_YR = ?, CANADIAN_MIN_DB_PC = ?, CANADIAN_MIN_MB_PC = ?, BYPASS_VAR_PROC_IN = ?, FUTURE_VALUE_DAYS = ?, ANNUITY_LEAD_DAYS = ?, AUTO_ANNUITY_IND = ?, ANN_STATE_TYPE = ?, TAMRA_403B_PROCESS = ?, FUTURE_PROCESS_DAY = ?, MRD_INDICATOR = ?, MRD_NOTICE_DAYS = ?, MRD_INTERVAL_DAYS = ?, CAN_TKC_MIN_DIST_D = ?, COMPARE_IND = ?, COMPARE_PERIOD = ?, COMPARE_DURATION = ?, MAX_CONTINUE_DUR = ?, CONTINGENT_ANN_IND = ?, EIA_INDICATOR = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND LINE_OF_BUSINESS = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TA04F ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND LINE_OF_BUSINESS = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

}
/*------------End  TA04FTableDescp.java-----------*/
