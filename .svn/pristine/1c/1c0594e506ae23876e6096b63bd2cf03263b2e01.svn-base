/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TA19F*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class TA19FDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  TRANSACTION_CODE,  SEX_CODE,  MAXIMUM_ISSUE_AGE,  MX_PLCY_DUR,  CUM_PREM_TO_DT,  DURATION_PREMIUM,  ROLLOVER_IND,  MEMO_CODE,  CUM_PREM_IND,  DUR_PREM_IND,  LOAD_PCT_IND,  LOAD_PERCENT,  FLAT_DOLLAR_SFEE,  PCT_DOLLAR_SFEE   FROM ";

	public void initialize() {
		setRowClass(TA19FRow.class);
		setTableName("TA19F");
		setTableId("A19");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/annuityBusinessRules/a19.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/annuityBusinessRules/a19.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/annuityBusinessRules/a19.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTransactionCode","setTransactionCode","TRANSACTION_CODE,1,4,4,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a19.htm#TRANSACTION_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSexCode","setSexCode","SEX_CODE,1,5,1,0,true|,0,CHAR,2,null,null,null,help/annuityBusinessRules/a19.htm#SEX_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaximumIssueAge","setMaximumIssueAge","MAXIMUM_ISSUE_AGE,3,6,3,0,true|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a19.htm#MAXIMUM_ISSUE_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMxPlcyDur","setMxPlcyDur","MX_PLCY_DUR,3,7,2,0,true|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a19.htm#MX_PLCY_DUR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCumPremToDt","setCumPremToDt","CUM_PREM_TO_DT,3,8,11,2,true|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a19.htm#CUM_PREM_TO_DT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDurationPremium","setDurationPremium","DURATION_PREMIUM,3,9,11,2,true|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a19.htm#DURATION_PREMIUM"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRolloverInd","setRolloverInd","ROLLOVER_IND,1,10,1,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a19.htm#ROLLOVER_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,11,2,0,true|,0,CHAR,4,null,null,null,help/annuityBusinessRules/a19.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCumPremInd","setCumPremInd","CUM_PREM_IND,1,12,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a19.htm#CUM_PREM_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDurPremInd","setDurPremInd","DUR_PREM_IND,1,13,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a19.htm#DUR_PREM_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLoadPctInd","setLoadPctInd","LOAD_PCT_IND,1,14,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a19.htm#LOAD_PCT_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLoadPercent","setLoadPercent","LOAD_PERCENT,3,15,7,5,false|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a19.htm#LOAD_PERCENT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlatDollarSfee","setFlatDollarSfee","FLAT_DOLLAR_SFEE,3,16,7,2,false|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a19.htm#FLAT_DOLLAR_SFEE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPctDollarSfee","setPctDollarSfee","PCT_DOLLAR_SFEE,3,17,6,3,false|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a19.htm#PCT_DOLLAR_SFEE"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TA19F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MX_PLCY_DUR)  CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(DURATION_PREMIUM)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".TA19F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MX_PLCY_DUR)  CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(DURATION_PREMIUM)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TA19F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MX_PLCY_DUR)  CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(DURATION_PREMIUM)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".TA19F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MX_PLCY_DUR)  CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(DURATION_PREMIUM)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE , TRANSACTION_CODE , SEX_CODE , MAXIMUM_ISSUE_AGE , MX_PLCY_DUR , CUM_PREM_TO_DT , DURATION_PREMIUM , ROLLOVER_IND , MEMO_CODE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TA19F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MX_PLCY_DUR)  CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(DURATION_PREMIUM)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE < ?  ) ";
				else 
					pagingWhere = ".TA19F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MX_PLCY_DUR)  CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(DURATION_PREMIUM)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , TRANSACTION_CODE DESC  , SEX_CODE DESC  , MAXIMUM_ISSUE_AGE DESC  , MX_PLCY_DUR DESC  , CUM_PREM_TO_DT DESC  , DURATION_PREMIUM DESC  , ROLLOVER_IND DESC  , MEMO_CODE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TA19F ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, TRANSACTION_CODE, SEX_CODE, MAXIMUM_ISSUE_AGE, MX_PLCY_DUR, CUM_PREM_TO_DT, DURATION_PREMIUM, ROLLOVER_IND, MEMO_CODE, CUM_PREM_IND, DUR_PREM_IND, LOAD_PCT_IND, LOAD_PERCENT, FLAT_DOLLAR_SFEE, PCT_DOLLAR_SFEE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TA19F ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, TRANSACTION_CODE = ?, SEX_CODE = ?, MAXIMUM_ISSUE_AGE = ?, MX_PLCY_DUR = ?, CUM_PREM_TO_DT = ?, DURATION_PREMIUM = ?, ROLLOVER_IND = ?, MEMO_CODE = ?, CUM_PREM_IND = ?, DUR_PREM_IND = ?, LOAD_PCT_IND = ?, LOAD_PERCENT = ?, FLAT_DOLLAR_SFEE = ?, PCT_DOLLAR_SFEE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND TRANSACTION_CODE = ?  AND SEX_CODE = ?  AND MAXIMUM_ISSUE_AGE = ?  AND MX_PLCY_DUR = ?  AND CUM_PREM_TO_DT = ?  AND DURATION_PREMIUM = ?  AND ROLLOVER_IND = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TA19F ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND TRANSACTION_CODE = ?  AND SEX_CODE = ?  AND MAXIMUM_ISSUE_AGE = ?  AND MX_PLCY_DUR = ?  AND CUM_PREM_TO_DT = ?  AND DURATION_PREMIUM = ?  AND ROLLOVER_IND = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

}
/*------------End  TA19FTableDescp.java-----------*/
