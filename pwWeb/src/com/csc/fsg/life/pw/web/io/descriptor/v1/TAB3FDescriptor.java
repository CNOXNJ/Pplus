/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TAB3F*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class TAB3FDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  FUND_NUMBER,  EFFECTIVE_DATE,  MAXIMUM_ISSUE_AGE,  MAX_POL_DURATION,  PAYMENT_MODE,  PAYMENT_METHOD,  CUM_CONTRIBUTIONS,  MEMO_CODE,  ADMIN_SLS_FEE_TMNG,  CHARGE_INDICATOR,  ADMIN_SLS_PCT_CHG,  ADMIN_SLS_FLAT_CHG   FROM ";

	public void initialize() {
		setRowClass(TAB3FRow.class);
		setTableName("TAB3F");
		setTableId("AB3");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/annuityBusinessRules/ab3.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/annuityBusinessRules/ab3.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber","setFundNumber","FUND_NUMBER,3,3,8,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab3.htm#FUND_NUMBER"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|,0,DATE,0,null,null,null,help/annuityBusinessRules/ab3.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaximumIssueAge","setMaximumIssueAge","MAXIMUM_ISSUE_AGE,3,5,3,0,true|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/ab3.htm#MAXIMUM_ISSUE_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxPolDuration","setMaxPolDuration","MAX_POL_DURATION,3,6,3,0,true|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/ab3.htm#MAX_POL_DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPaymentMode","setPaymentMode","PAYMENT_MODE,1,7,2,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab3.htm#PAYMENT_MODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPaymentMethod","setPaymentMethod","PAYMENT_METHOD,1,8,1,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab3.htm#PAYMENT_METHOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCumContributions","setCumContributions","CUM_CONTRIBUTIONS,3,9,12,2,true|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/ab3.htm#CUM_CONTRIBUTIONS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,10,2,0,true|,0,CHAR,4,null,null,null,help/annuityBusinessRules/ab3.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdminSlsFeeTmng","setAdminSlsFeeTmng","ADMIN_SLS_FEE_TMNG,1,11,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab3.htm#ADMIN_SLS_FEE_TMNG"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChargeIndicator","setChargeIndicator","CHARGE_INDICATOR,1,12,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab3.htm#CHARGE_INDICATOR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdminSlsPctChg","setAdminSlsPctChg","ADMIN_SLS_PCT_CHG,3,13,6,3,false|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/ab3.htm#ADMIN_SLS_PCT_CHG"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdminSlsFlatChg","setAdminSlsFlatChg","ADMIN_SLS_FLAT_CHG,3,14,9,2,false|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/ab3.htm#ADMIN_SLS_FLAT_CHG"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TAB3F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MAX_POL_DURATION)  CONCAT  PAYMENT_MODE CONCAT  PAYMENT_METHOD CONCAT  CHAR(CUM_CONTRIBUTIONS)  CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".TAB3F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MAX_POL_DURATION)  CONCAT  PAYMENT_MODE CONCAT  PAYMENT_METHOD CONCAT  CHAR(CUM_CONTRIBUTIONS)  CONCAT  MEMO_CODE > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TAB3F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MAX_POL_DURATION)  CONCAT  PAYMENT_MODE CONCAT  PAYMENT_METHOD CONCAT  CHAR(CUM_CONTRIBUTIONS)  CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".TAB3F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MAX_POL_DURATION)  CONCAT  PAYMENT_MODE CONCAT  PAYMENT_METHOD CONCAT  CHAR(CUM_CONTRIBUTIONS)  CONCAT  MEMO_CODE > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , FUND_NUMBER , EFFECTIVE_DATE , MAXIMUM_ISSUE_AGE , MAX_POL_DURATION , PAYMENT_MODE , PAYMENT_METHOD , CUM_CONTRIBUTIONS , MEMO_CODE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TAB3F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MAX_POL_DURATION)  CONCAT  PAYMENT_MODE CONCAT  PAYMENT_METHOD CONCAT  CHAR(CUM_CONTRIBUTIONS)  CONCAT  MEMO_CODE < ?  ) ";
				else 
					pagingWhere = ".TAB3F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MAX_POL_DURATION)  CONCAT  PAYMENT_MODE CONCAT  PAYMENT_METHOD CONCAT  CHAR(CUM_CONTRIBUTIONS)  CONCAT  MEMO_CODE < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , FUND_NUMBER DESC  , EFFECTIVE_DATE DESC  , MAXIMUM_ISSUE_AGE DESC  , MAX_POL_DURATION DESC  , PAYMENT_MODE DESC  , PAYMENT_METHOD DESC  , CUM_CONTRIBUTIONS DESC  , MEMO_CODE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TAB3F ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, FUND_NUMBER, EFFECTIVE_DATE, MAXIMUM_ISSUE_AGE, MAX_POL_DURATION, PAYMENT_MODE, PAYMENT_METHOD, CUM_CONTRIBUTIONS, MEMO_CODE, ADMIN_SLS_FEE_TMNG, CHARGE_INDICATOR, ADMIN_SLS_PCT_CHG, ADMIN_SLS_FLAT_CHG )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TAB3F ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, FUND_NUMBER = ?, EFFECTIVE_DATE = ?, MAXIMUM_ISSUE_AGE = ?, MAX_POL_DURATION = ?, PAYMENT_MODE = ?, PAYMENT_METHOD = ?, CUM_CONTRIBUTIONS = ?, MEMO_CODE = ?, ADMIN_SLS_FEE_TMNG = ?, CHARGE_INDICATOR = ?, ADMIN_SLS_PCT_CHG = ?, ADMIN_SLS_FLAT_CHG = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND FUND_NUMBER = ?  AND EFFECTIVE_DATE = ?  AND MAXIMUM_ISSUE_AGE = ?  AND MAX_POL_DURATION = ?  AND PAYMENT_MODE = ?  AND PAYMENT_METHOD = ?  AND CUM_CONTRIBUTIONS = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TAB3F ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND FUND_NUMBER = ?  AND EFFECTIVE_DATE = ?  AND MAXIMUM_ISSUE_AGE = ?  AND MAX_POL_DURATION = ?  AND PAYMENT_MODE = ?  AND PAYMENT_METHOD = ?  AND CUM_CONTRIBUTIONS = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

}
/*------------End  TAB3FTableDescp.java-----------*/
