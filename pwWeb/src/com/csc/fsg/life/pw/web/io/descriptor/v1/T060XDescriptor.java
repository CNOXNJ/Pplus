/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T060X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T060XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  FUND_NUMBER,  FAV_CODE,  EFFECTIVE_DATE,  ISSUE_STATE,  ISSUE_YEAR,  MAX_POLICY_YEAR,  GUAR_INTEREST_RATE,  STAT_INTEREST_RATE,  GAAP_INTEREST_RATE,  TAX_INTEREST_RATE   FROM ";

	public void initialize() {
		setRowClass(T060XRow.class);
		setTableName("T060X");
		setTableId("060");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|A,0,CHAR,1,null,null,null,help/annuityBusinessRules/a60.htm#COMPANY_CODE|U,0,CHAR,1,null,null,null,help/annuityBusinessRules/a60.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|A,0,CHAR,1,null,null,null,help/annuityBusinessRules/a60.htm#PRODUCT_PREFIX|U,0,CHAR,1,null,null,null,help/annuityBusinessRules/a60.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|A,0,CHAR,1,null,null,null,help/annuityBusinessRules/a60.htm#TABLE_SUBSET|U,0,CHAR,1,null,null,null,help/annuityBusinessRules/a60.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber","setFundNumber","FUND_NUMBER,3,4,8,0,true|A,0,CHAR,0,null,null,null,help/annuityBusinessRules/a60.htm#FUND_NUMBER|U,0,CHAR,0,null,null,null,help/annuityBusinessRules/a60.htm#FUND_NUMBER"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFavCode","setFavCode","FAV_CODE,1,5,6,0,true|A,0,CHAR,4,null,null,null,help/payoutBusinessRules/060.htm#FAV_CODE|U,0,CHAR,4,null,null,null,help/payoutBusinessRules/060.htm#FAV_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,6,10,0,true|A,0,DATE,0,null,null,null,help/annuityBusinessRules/a60.htm#EFFECTIVE_DATE|U,0,DATE,0,null,null,null,help/annuityBusinessRules/a60.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIssueState","setIssueState","ISSUE_STATE,1,7,3,0,true|A,0,CHAR,2,null,null,null,help/annuityBusinessRules/a60.htm#ISSUE_STATE|U,0,CHAR,4,null,null,null,help/annuityBusinessRules/a60.htm#ISSUE_STATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIssueYear","setIssueYear","ISSUE_YEAR,3,8,4,0,true|A,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a60.htm#ISSUE_YEAR|U,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a60.htm#ISSUE_YEAR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxPolicyYear","setMaxPolicyYear","MAX_POLICY_YEAR,3,9,3,0,true|A,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a60.htm#MAX_POLICY_YEAR|U,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a60.htm#MAX_POLICY_YEAR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getGuarInterestRate","setGuarInterestRate","GUAR_INTEREST_RATE,3,10,5,3,false|A,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a60.htm#GUAR_INTEREST_RATE|U,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a60.htm#GUAR_INTEREST_RATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStatInterestRate","setStatInterestRate","STAT_INTEREST_RATE,3,11,5,3,false|A,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a60.htm#STAT_INTEREST_RATE|U,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a60.htm#STAT_INTEREST_RATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getGaapInterestRate","setGaapInterestRate","GAAP_INTEREST_RATE,3,12,5,3,false|A,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a60.htm#GAAP_INTEREST_RATE|U,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a60.htm#GAAP_INTEREST_RATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTaxInterestRate","setTaxInterestRate","TAX_INTEREST_RATE,3,13,5,3,false|A,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a60.htm#TAX_INTEREST_RATE|U,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a60.htm#TAX_INTEREST_RATE"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T060X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  FAV_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  ISSUE_STATE CONCAT  CHAR(ISSUE_YEAR)  CONCAT  CHAR(MAX_POLICY_YEAR)  >= ?  ) ";
					else 
						pagingWhere = ".T060X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  FAV_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  ISSUE_STATE CONCAT  CHAR(ISSUE_YEAR)  CONCAT  CHAR(MAX_POLICY_YEAR)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T060X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  FAV_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  ISSUE_STATE CONCAT  CHAR(ISSUE_YEAR)  CONCAT  CHAR(MAX_POLICY_YEAR)  >= ?  ) ";
					else 
						pagingWhere = ".T060X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  FAV_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  ISSUE_STATE CONCAT  CHAR(ISSUE_YEAR)  CONCAT  CHAR(MAX_POLICY_YEAR)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , FUND_NUMBER , FAV_CODE , EFFECTIVE_DATE , ISSUE_STATE , ISSUE_YEAR , MAX_POLICY_YEAR"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T060X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  FAV_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  ISSUE_STATE CONCAT  CHAR(ISSUE_YEAR)  CONCAT  CHAR(MAX_POLICY_YEAR)  < ?  ) ";
				else 
					pagingWhere = ".T060X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  FAV_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  ISSUE_STATE CONCAT  CHAR(ISSUE_YEAR)  CONCAT  CHAR(MAX_POLICY_YEAR)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , FUND_NUMBER DESC  , FAV_CODE DESC  , EFFECTIVE_DATE DESC  , ISSUE_STATE DESC  , ISSUE_YEAR DESC  , MAX_POLICY_YEAR DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T060X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, FUND_NUMBER, FAV_CODE, EFFECTIVE_DATE, ISSUE_STATE, ISSUE_YEAR, MAX_POLICY_YEAR, GUAR_INTEREST_RATE, STAT_INTEREST_RATE, GAAP_INTEREST_RATE, TAX_INTEREST_RATE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T060X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, FUND_NUMBER = ?, FAV_CODE = ?, EFFECTIVE_DATE = ?, ISSUE_STATE = ?, ISSUE_YEAR = ?, MAX_POLICY_YEAR = ?, GUAR_INTEREST_RATE = ?, STAT_INTEREST_RATE = ?, GAAP_INTEREST_RATE = ?, TAX_INTEREST_RATE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND FUND_NUMBER = ?  AND FAV_CODE = ?  AND EFFECTIVE_DATE = ?  AND ISSUE_STATE = ?  AND ISSUE_YEAR = ?  AND MAX_POLICY_YEAR = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T060X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND FUND_NUMBER = ?  AND FAV_CODE = ?  AND EFFECTIVE_DATE = ?  AND ISSUE_STATE = ?  AND ISSUE_YEAR = ?  AND MAX_POLICY_YEAR = ? ");
		return sb.toString();
	}

}
/*------------End  T060XTableDescp.java-----------*/
