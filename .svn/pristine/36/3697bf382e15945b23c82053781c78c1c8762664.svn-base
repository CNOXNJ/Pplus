/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TW67X*/
package com.csc.fsg.life.pw.web.io.descriptor.wma;

import com.csc.fsg.life.pw.web.io.*;

public class TW67XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  PRODUCT_SUFFIX,  PLAN_CODE,  ISSUE_STATE,  LINE_OF_BUSINESS,  PYMT_PUR_SER_CD,  EFFECTIVE_DATE,  MALE_MORT_TBL,  FEMALE_MORT_TBL,  INT_RATE_TBL,  MALE_FACTOR_TBL,  FEMALE_FACTOR_TBL   FROM ";

	public void initialize() {
		setRowClass(TW67XRow.class);
		setTableName("TW67X");
		setTableId("W67");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductSuffix","setProductSuffix","PRODUCT_SUFFIX,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPlanCode","setPlanCode","PLAN_CODE,1,4,6,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIssueState","setIssueState","ISSUE_STATE,1,5,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLineOfBusiness","setLineOfBusiness","LINE_OF_BUSINESS,1,6,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPymtPurSerCd","setPymtPurSerCd","PYMT_PUR_SER_CD,1,7,5,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,8,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaleMortTbl","setMaleMortTbl","MALE_MORT_TBL,1,9,16,0,false|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFemaleMortTbl","setFemaleMortTbl","FEMALE_MORT_TBL,1,10,16,0,false|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIntRateTbl","setIntRateTbl","INT_RATE_TBL,1,11,16,0,false|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaleFactorTbl","setMaleFactorTbl","MALE_FACTOR_TBL,1,12,16,0,false|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFemaleFactorTbl","setFemaleFactorTbl","FEMALE_FACTOR_TBL,1,13,16,0,false|,0,CHAR,1,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TW67X WHERE ( COMPANY_CODE = :company_code ) AND ( PRODUCT_PREFIX = :product_prefix ) AND  ( (PRODUCT_SUFFIX > :product_suffix) OR  (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE > :plan_code) OR  (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE > :issue_state) OR  (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS > :line_of_business) OR  (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS = :line_of_business AND PYMT_PUR_SER_CD > :pymt_pur_ser_cd) OR  (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS = :line_of_business AND PYMT_PUR_SER_CD = :pymt_pur_ser_cd AND EFFECTIVE_DATE > :effective_date) OR (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS = :line_of_business AND PYMT_PUR_SER_CD = :pymt_pur_ser_cd AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".TW67X WHERE ( COMPANY_CODE = :company_code ) AND ( PRODUCT_PREFIX = :product_prefix ) AND  ( (PRODUCT_SUFFIX > :product_suffix) OR  (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE > :plan_code) OR  (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE > :issue_state) OR  (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS > :line_of_business) OR  (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS = :line_of_business AND PYMT_PUR_SER_CD > :pymt_pur_ser_cd) OR  (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS = :line_of_business AND PYMT_PUR_SER_CD = :pymt_pur_ser_cd AND EFFECTIVE_DATE > :effective_date)) ";
				else 
					 if (locator) 
						pagingWhere = ".TW67X WHERE ( COMPANY_CODE = :company_code ) AND  ( (PRODUCT_PREFIX > :product_prefix) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX > :product_suffix) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE > :plan_code) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE > :issue_state) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS > :line_of_business) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS = :line_of_business AND PYMT_PUR_SER_CD > :pymt_pur_ser_cd) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS = :line_of_business AND PYMT_PUR_SER_CD = :pymt_pur_ser_cd AND EFFECTIVE_DATE > :effective_date) OR (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS = :line_of_business AND PYMT_PUR_SER_CD = :pymt_pur_ser_cd AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".TW67X WHERE ( COMPANY_CODE = :company_code ) AND  ( (PRODUCT_PREFIX > :product_prefix) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX > :product_suffix) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE > :plan_code) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE > :issue_state) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS > :line_of_business) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS = :line_of_business AND PYMT_PUR_SER_CD > :pymt_pur_ser_cd) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS = :line_of_business AND PYMT_PUR_SER_CD = :pymt_pur_ser_cd AND EFFECTIVE_DATE > :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , PRODUCT_SUFFIX , PLAN_CODE , ISSUE_STATE , LINE_OF_BUSINESS , PYMT_PUR_SER_CD , EFFECTIVE_DATE DESC"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TW67X WHERE ( COMPANY_CODE = :company_code ) AND ( PRODUCT_PREFIX = :product_prefix ) AND  ( (PRODUCT_SUFFIX < :product_suffix) OR  (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE < :plan_code) OR  (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE < :issue_state) OR  (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS < :line_of_business) OR  (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS = :line_of_business AND PYMT_PUR_SER_CD < :pymt_pur_ser_cd) OR  (PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS = :line_of_business AND PYMT_PUR_SER_CD = :pymt_pur_ser_cd AND EFFECTIVE_DATE < :effective_date)) ";
				else 
					pagingWhere = ".TW67X WHERE ( COMPANY_CODE = :company_code ) AND  ( (PRODUCT_PREFIX < :product_prefix) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX < :product_suffix) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE < :plan_code) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE < :issue_state) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS < :line_of_business) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS = :line_of_business AND PYMT_PUR_SER_CD < :pymt_pur_ser_cd) OR  (PRODUCT_PREFIX = :product_prefix AND PRODUCT_SUFFIX = :product_suffix AND PLAN_CODE = :plan_code AND ISSUE_STATE = :issue_state AND LINE_OF_BUSINESS = :line_of_business AND PYMT_PUR_SER_CD = :pymt_pur_ser_cd AND EFFECTIVE_DATE < :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , PRODUCT_SUFFIX DESC  , PLAN_CODE DESC  , ISSUE_STATE DESC  , LINE_OF_BUSINESS DESC  , PYMT_PUR_SER_CD DESC  , EFFECTIVE_DATE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TW67X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, PRODUCT_SUFFIX, PLAN_CODE, ISSUE_STATE, LINE_OF_BUSINESS, PYMT_PUR_SER_CD, EFFECTIVE_DATE, MALE_MORT_TBL, FEMALE_MORT_TBL, INT_RATE_TBL, MALE_FACTOR_TBL, FEMALE_FACTOR_TBL )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TW67X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, PRODUCT_SUFFIX = ?, PLAN_CODE = ?, ISSUE_STATE = ?, LINE_OF_BUSINESS = ?, PYMT_PUR_SER_CD = ?, EFFECTIVE_DATE = ?, MALE_MORT_TBL = ?, FEMALE_MORT_TBL = ?, INT_RATE_TBL = ?, MALE_FACTOR_TBL = ?, FEMALE_FACTOR_TBL = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND PRODUCT_SUFFIX = ?  AND PLAN_CODE = ?  AND ISSUE_STATE = ?  AND LINE_OF_BUSINESS = ?  AND PYMT_PUR_SER_CD = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TW67X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND PRODUCT_SUFFIX = ?  AND PLAN_CODE = ?  AND ISSUE_STATE = ?  AND LINE_OF_BUSINESS = ?  AND PYMT_PUR_SER_CD = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

}
/*------------End  TW67XTableDescp.java-----------*/
