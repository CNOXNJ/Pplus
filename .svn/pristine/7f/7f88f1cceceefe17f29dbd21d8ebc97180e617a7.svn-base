/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TW47X*/
package com.csc.fsg.life.pw.web.io.descriptor.wma;

import com.csc.fsg.life.pw.web.io.*;

public class TW47XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  STATUTORY_CODE,  LOB_CODE,  PYMT_PUR_SER_CD,  PLAN_CODE,  EFFECTIVE_DATE,  START_YEAR,  RESERVE_TYPE,  RESERVE_PERIOD,  TABLE_TYPE,  AGE_CALC_RULE,  MALE_MORT_TBL,  FEMALE_MORT_TBL,  INT_RATE_TBL,  AGE_ADJ_TBL,  MALE_FACTOR_TBL,  FEMALE_FACTOR_TBL,  ANNUAL_EXPENSE   FROM ";

	public void initialize() {
		setRowClass(TW47XRow.class);
		setTableName("TW47X");
		setTableId("W47");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStatutoryCode","setStatutoryCode","STATUTORY_CODE,1,2,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLobCode","setLobCode","LOB_CODE,1,3,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPymtPurSerCd","setPymtPurSerCd","PYMT_PUR_SER_CD,1,4,5,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPlanCode","setPlanCode","PLAN_CODE,1,5,6,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,6,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStartYear","setStartYear","START_YEAR,3,7,4,0,true|,0,INTEGER,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getReserveType","setReserveType","RESERVE_TYPE,1,8,4,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getReservePeriod","setReservePeriod","RESERVE_PERIOD,3,9,1,0,true|,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableType","setTableType","TABLE_TYPE,1,10,3,0,false|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAgeCalcRule","setAgeCalcRule","AGE_CALC_RULE,1,11,1,0,false|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaleMortTbl","setMaleMortTbl","MALE_MORT_TBL,1,12,16,0,false|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFemaleMortTbl","setFemaleMortTbl","FEMALE_MORT_TBL,1,13,16,0,false|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIntRateTbl","setIntRateTbl","INT_RATE_TBL,1,14,16,0,false|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAgeAdjTbl","setAgeAdjTbl","AGE_ADJ_TBL,1,15,16,0,false|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaleFactorTbl","setMaleFactorTbl","MALE_FACTOR_TBL,1,16,16,0,false|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFemaleFactorTbl","setFemaleFactorTbl","FEMALE_FACTOR_TBL,1,17,16,0,false|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAnnualExpense","setAnnualExpense","ANNUAL_EXPENSE,3,18,7,2,false|,0,DOUBLE,0,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TW47X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  STATUTORY_CODE CONCAT  LOB_CODE CONCAT  PYMT_PUR_SER_CD CONCAT  PLAN_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(START_YEAR)  CONCAT  RESERVE_TYPE CONCAT  CHAR(RESERVE_PERIOD)  >= ?  ) ";
					else 
						pagingWhere = ".TW47X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  STATUTORY_CODE CONCAT  LOB_CODE CONCAT  PYMT_PUR_SER_CD CONCAT  PLAN_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(START_YEAR)  CONCAT  RESERVE_TYPE CONCAT  CHAR(RESERVE_PERIOD)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TW47X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  STATUTORY_CODE CONCAT  LOB_CODE CONCAT  PYMT_PUR_SER_CD CONCAT  PLAN_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(START_YEAR)  CONCAT  RESERVE_TYPE CONCAT  CHAR(RESERVE_PERIOD)  >= ?  ) ";
					else 
						pagingWhere = ".TW47X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  STATUTORY_CODE CONCAT  LOB_CODE CONCAT  PYMT_PUR_SER_CD CONCAT  PLAN_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(START_YEAR)  CONCAT  RESERVE_TYPE CONCAT  CHAR(RESERVE_PERIOD)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , STATUTORY_CODE , LOB_CODE , PYMT_PUR_SER_CD , PLAN_CODE , EFFECTIVE_DATE , START_YEAR , RESERVE_TYPE , RESERVE_PERIOD"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TW47X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  STATUTORY_CODE CONCAT  LOB_CODE CONCAT  PYMT_PUR_SER_CD CONCAT  PLAN_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(START_YEAR)  CONCAT  RESERVE_TYPE CONCAT  CHAR(RESERVE_PERIOD)  < ?  ) ";
				else 
					pagingWhere = ".TW47X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  STATUTORY_CODE CONCAT  LOB_CODE CONCAT  PYMT_PUR_SER_CD CONCAT  PLAN_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(START_YEAR)  CONCAT  RESERVE_TYPE CONCAT  CHAR(RESERVE_PERIOD)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , STATUTORY_CODE DESC  , LOB_CODE DESC  , PYMT_PUR_SER_CD DESC  , PLAN_CODE DESC  , EFFECTIVE_DATE DESC  , START_YEAR DESC  , RESERVE_TYPE DESC  , RESERVE_PERIOD DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TW47X ( ");
		sb.append("COMPANY_CODE, STATUTORY_CODE, LOB_CODE, PYMT_PUR_SER_CD, PLAN_CODE, EFFECTIVE_DATE, START_YEAR, RESERVE_TYPE, RESERVE_PERIOD, TABLE_TYPE, AGE_CALC_RULE, MALE_MORT_TBL, FEMALE_MORT_TBL, INT_RATE_TBL, AGE_ADJ_TBL, MALE_FACTOR_TBL, FEMALE_FACTOR_TBL, ANNUAL_EXPENSE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TW47X ");
		sb.append(" SET COMPANY_CODE = ?, STATUTORY_CODE = ?, LOB_CODE = ?, PYMT_PUR_SER_CD = ?, PLAN_CODE = ?, EFFECTIVE_DATE = ?, START_YEAR = ?, RESERVE_TYPE = ?, RESERVE_PERIOD = ?, TABLE_TYPE = ?, AGE_CALC_RULE = ?, MALE_MORT_TBL = ?, FEMALE_MORT_TBL = ?, INT_RATE_TBL = ?, AGE_ADJ_TBL = ?, MALE_FACTOR_TBL = ?, FEMALE_FACTOR_TBL = ?, ANNUAL_EXPENSE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATUTORY_CODE = ?  AND LOB_CODE = ?  AND PYMT_PUR_SER_CD = ?  AND PLAN_CODE = ?  AND EFFECTIVE_DATE = ?  AND START_YEAR = ?  AND RESERVE_TYPE = ?  AND RESERVE_PERIOD = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TW47X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATUTORY_CODE = ?  AND LOB_CODE = ?  AND PYMT_PUR_SER_CD = ?  AND PLAN_CODE = ?  AND EFFECTIVE_DATE = ?  AND START_YEAR = ?  AND RESERVE_TYPE = ?  AND RESERVE_PERIOD = ? ");
		return sb.toString();
	}

}
/*------------End  TW47XTableDescp.java-----------*/
