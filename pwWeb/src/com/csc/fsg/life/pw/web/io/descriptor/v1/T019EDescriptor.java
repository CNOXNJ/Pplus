/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T019E*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T019EDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  UNDERWRITING_BASIS,  TRANSACTION_CODE,  SEX_CODE,  MAX_ISSUE_AGE,  MAX_PLCY_DUR,  MAX_PLCY_CVG_UNIT,  CUM_PREM_TO_DT,  DURATION_PREMIUM,  ROLLOVER_IND,  MEMO_CODE,  CUM_PREM_IND,  DUR_PREM_IND,  CHARGE_PER_1000,  LD_PCT_CUM_PREM,  LOAD_PCT_DURATION,  SETUP_FEE,  PMT_LD_UP_TO_TRGT,  PMT_LD_EXCS_TRGT   FROM ";

	public void initialize() {
		setRowClass(T019ERow.class);
		setTableName("T019E");
		setTableId("019");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/019.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/019.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/universalLifeBusinessRules/019.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUnderwritingBasis","setUnderwritingBasis","UNDERWRITING_BASIS,1,4,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/019.htm#UNDERWRITING_BASIS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTransactionCode","setTransactionCode","TRANSACTION_CODE,1,5,4,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/019.htm#TRANSACTION_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSexCode","setSexCode","SEX_CODE,1,6,1,0,true|,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/019.htm#SEX_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxIssueAge","setMaxIssueAge","MAX_ISSUE_AGE,3,7,3,0,true|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/019.htm#MAX_ISSUE_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxPlcyDur","setMaxPlcyDur","MAX_PLCY_DUR,3,8,3,0,true|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/019.htm#MAX_PLCY_DUR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxPlcyCvgUnit","setMaxPlcyCvgUnit","MAX_PLCY_CVG_UNIT,3,9,11,5,true|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/019.htm#MAX_PLCY_CVG_UNIT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCumPremToDt","setCumPremToDt","CUM_PREM_TO_DT,3,10,11,2,true|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/019.htm#CUM_PREM_TO_DT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDurationPremium","setDurationPremium","DURATION_PREMIUM,3,11,11,2,true|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/019.htm#DURATION_PREMIUM"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRolloverInd","setRolloverInd","ROLLOVER_IND,1,12,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/019.htm#ROLLOVER_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,13,2,0,true|,0,CHAR,4,null,null,null,help/universalLifeBusinessRules/019.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCumPremInd","setCumPremInd","CUM_PREM_IND,1,14,1,0,false|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/019.htm#CUM_PREM_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDurPremInd","setDurPremInd","DUR_PREM_IND,1,15,1,0,false|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/019.htm#DUR_PREM_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChargePer1000","setChargePer1000","CHARGE_PER_1000,3,16,7,5,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/019.htm#CHARGE_PER_1000"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLdPctCumPrem","setLdPctCumPrem","LD_PCT_CUM_PREM,3,17,7,5,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/019.htm#LD_PCT_CUM_PREM"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLoadPctDuration","setLoadPctDuration","LOAD_PCT_DURATION,3,18,7,5,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/019.htm#LOAD_PCT_DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSetupFee","setSetupFee","SETUP_FEE,3,19,7,2,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/019.htm#SETUP_FEE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPmtLdUpToTrgt","setPmtLdUpToTrgt","PMT_LD_UP_TO_TRGT,3,20,7,5,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/019.htm#PMT_LD_UP_TO_TRGT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPmtLdExcsTrgt","setPmtLdExcsTrgt","PMT_LD_EXCS_TRGT,3,21,7,5,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/019.htm#PMT_LD_EXCS_TRGT"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T019E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  UNDERWRITING_BASIS CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_PLCY_DUR)  CONCAT  CHAR(MAX_PLCY_CVG_UNIT)  CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(DURATION_PREMIUM)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".T019E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  UNDERWRITING_BASIS CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_PLCY_DUR)  CONCAT  CHAR(MAX_PLCY_CVG_UNIT)  CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(DURATION_PREMIUM)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T019E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  UNDERWRITING_BASIS CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_PLCY_DUR)  CONCAT  CHAR(MAX_PLCY_CVG_UNIT)  CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(DURATION_PREMIUM)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".T019E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  UNDERWRITING_BASIS CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_PLCY_DUR)  CONCAT  CHAR(MAX_PLCY_CVG_UNIT)  CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(DURATION_PREMIUM)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE , UNDERWRITING_BASIS , TRANSACTION_CODE , SEX_CODE , MAX_ISSUE_AGE , MAX_PLCY_DUR , MAX_PLCY_CVG_UNIT , CUM_PREM_TO_DT , DURATION_PREMIUM , ROLLOVER_IND , MEMO_CODE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T019E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  UNDERWRITING_BASIS CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_PLCY_DUR)  CONCAT  CHAR(MAX_PLCY_CVG_UNIT)  CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(DURATION_PREMIUM)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE < ?  ) ";
				else 
					pagingWhere = ".T019E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  UNDERWRITING_BASIS CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_PLCY_DUR)  CONCAT  CHAR(MAX_PLCY_CVG_UNIT)  CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(DURATION_PREMIUM)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , UNDERWRITING_BASIS DESC  , TRANSACTION_CODE DESC  , SEX_CODE DESC  , MAX_ISSUE_AGE DESC  , MAX_PLCY_DUR DESC  , MAX_PLCY_CVG_UNIT DESC  , CUM_PREM_TO_DT DESC  , DURATION_PREMIUM DESC  , ROLLOVER_IND DESC  , MEMO_CODE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T019E ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, UNDERWRITING_BASIS, TRANSACTION_CODE, SEX_CODE, MAX_ISSUE_AGE, MAX_PLCY_DUR, MAX_PLCY_CVG_UNIT, CUM_PREM_TO_DT, DURATION_PREMIUM, ROLLOVER_IND, MEMO_CODE, CUM_PREM_IND, DUR_PREM_IND, CHARGE_PER_1000, LD_PCT_CUM_PREM, LOAD_PCT_DURATION, SETUP_FEE, PMT_LD_UP_TO_TRGT, PMT_LD_EXCS_TRGT )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T019E ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, UNDERWRITING_BASIS = ?, TRANSACTION_CODE = ?, SEX_CODE = ?, MAX_ISSUE_AGE = ?, MAX_PLCY_DUR = ?, MAX_PLCY_CVG_UNIT = ?, CUM_PREM_TO_DT = ?, DURATION_PREMIUM = ?, ROLLOVER_IND = ?, MEMO_CODE = ?, CUM_PREM_IND = ?, DUR_PREM_IND = ?, CHARGE_PER_1000 = ?, LD_PCT_CUM_PREM = ?, LOAD_PCT_DURATION = ?, SETUP_FEE = ?, PMT_LD_UP_TO_TRGT = ?, PMT_LD_EXCS_TRGT = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND UNDERWRITING_BASIS = ?  AND TRANSACTION_CODE = ?  AND SEX_CODE = ?  AND MAX_ISSUE_AGE = ?  AND MAX_PLCY_DUR = ?  AND MAX_PLCY_CVG_UNIT = ?  AND CUM_PREM_TO_DT = ?  AND DURATION_PREMIUM = ?  AND ROLLOVER_IND = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T019E ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND UNDERWRITING_BASIS = ?  AND TRANSACTION_CODE = ?  AND SEX_CODE = ?  AND MAX_ISSUE_AGE = ?  AND MAX_PLCY_DUR = ?  AND MAX_PLCY_CVG_UNIT = ?  AND CUM_PREM_TO_DT = ?  AND DURATION_PREMIUM = ?  AND ROLLOVER_IND = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

}
/*------------End  T019ETableDescp.java-----------*/
