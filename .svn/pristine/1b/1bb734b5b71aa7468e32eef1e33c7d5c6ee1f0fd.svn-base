/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T043E*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T043EDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  POLICY_TYPE,  SEX_CODE,  SPECIAL_CLASS,  UNDERWRITING_BASIS,  PREMIUM_CLASS,  MEMO_CODE,  MAX_ISSUE_AGE,  MAX_DURATION,  MAX_COVERAGE_UNITS,  MAX_CUM_GROSS_PAY,  INHIBIT_CHARGE_IND,  PCT_SURR_LOAD_TRGT   FROM ";

	public void initialize() {
		setRowClass(T043ERow.class);
		setTableName("T043E");
		setTableId("043");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/043.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/043.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/universalLifeBusinessRules/043.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPolicyType","setPolicyType","POLICY_TYPE,1,4,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/043.htm#POLICY_TYPE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSexCode","setSexCode","SEX_CODE,1,5,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/043.htm#SEX_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSpecialClass","setSpecialClass","SPECIAL_CLASS,1,6,2,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/043.htm#SPECIAL_CLASS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUnderwritingBasis","setUnderwritingBasis","UNDERWRITING_BASIS,1,7,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/043.htm#UNDERWRITING_BASIS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPremiumClass","setPremiumClass","PREMIUM_CLASS,1,8,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/043.htm#PREMIUM_CLASS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,9,2,0,true|,0,CHAR,4,null,null,null,help/universalLifeBusinessRules/043.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxIssueAge","setMaxIssueAge","MAX_ISSUE_AGE,3,10,3,0,true|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/043.htm#MAX_ISSUE_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxDuration","setMaxDuration","MAX_DURATION,3,11,4,0,true|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/043.htm#MAX_DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxCoverageUnits","setMaxCoverageUnits","MAX_COVERAGE_UNITS,3,12,11,5,true|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/043.htm#MAX_COVERAGE_UNITS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxCumGrossPay","setMaxCumGrossPay","MAX_CUM_GROSS_PAY,3,13,11,2,true|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/043.htm#MAX_CUM_GROSS_PAY"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getInhibitChargeInd","setInhibitChargeInd","INHIBIT_CHARGE_IND,1,14,1,0,false|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/043.htm#INHIBIT_CHARGE_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPctSurrLoadTrgt","setPctSurrLoadTrgt","PCT_SURR_LOAD_TRGT,3,15,5,2,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/043.htm#PCT_SURR_LOAD_TRGT"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T043E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_TYPE CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS CONCAT  UNDERWRITING_BASIS CONCAT  PREMIUM_CLASS CONCAT  MEMO_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_COVERAGE_UNITS)  CONCAT  CHAR(MAX_CUM_GROSS_PAY)  >= ?  ) ";
					else 
						pagingWhere = ".T043E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_TYPE CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS CONCAT  UNDERWRITING_BASIS CONCAT  PREMIUM_CLASS CONCAT  MEMO_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_COVERAGE_UNITS)  CONCAT  CHAR(MAX_CUM_GROSS_PAY)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T043E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_TYPE CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS CONCAT  UNDERWRITING_BASIS CONCAT  PREMIUM_CLASS CONCAT  MEMO_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_COVERAGE_UNITS)  CONCAT  CHAR(MAX_CUM_GROSS_PAY)  >= ?  ) ";
					else 
						pagingWhere = ".T043E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_TYPE CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS CONCAT  UNDERWRITING_BASIS CONCAT  PREMIUM_CLASS CONCAT  MEMO_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_COVERAGE_UNITS)  CONCAT  CHAR(MAX_CUM_GROSS_PAY)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE , POLICY_TYPE , SEX_CODE , SPECIAL_CLASS , UNDERWRITING_BASIS , PREMIUM_CLASS , MEMO_CODE , MAX_ISSUE_AGE , MAX_DURATION , MAX_COVERAGE_UNITS , MAX_CUM_GROSS_PAY"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T043E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_TYPE CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS CONCAT  UNDERWRITING_BASIS CONCAT  PREMIUM_CLASS CONCAT  MEMO_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_COVERAGE_UNITS)  CONCAT  CHAR(MAX_CUM_GROSS_PAY)  < ?  ) ";
				else 
					pagingWhere = ".T043E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_TYPE CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS CONCAT  UNDERWRITING_BASIS CONCAT  PREMIUM_CLASS CONCAT  MEMO_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_COVERAGE_UNITS)  CONCAT  CHAR(MAX_CUM_GROSS_PAY)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , POLICY_TYPE DESC  , SEX_CODE DESC  , SPECIAL_CLASS DESC  , UNDERWRITING_BASIS DESC  , PREMIUM_CLASS DESC  , MEMO_CODE DESC  , MAX_ISSUE_AGE DESC  , MAX_DURATION DESC  , MAX_COVERAGE_UNITS DESC  , MAX_CUM_GROSS_PAY DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T043E ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, POLICY_TYPE, SEX_CODE, SPECIAL_CLASS, UNDERWRITING_BASIS, PREMIUM_CLASS, MEMO_CODE, MAX_ISSUE_AGE, MAX_DURATION, MAX_COVERAGE_UNITS, MAX_CUM_GROSS_PAY, INHIBIT_CHARGE_IND, PCT_SURR_LOAD_TRGT )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T043E ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, POLICY_TYPE = ?, SEX_CODE = ?, SPECIAL_CLASS = ?, UNDERWRITING_BASIS = ?, PREMIUM_CLASS = ?, MEMO_CODE = ?, MAX_ISSUE_AGE = ?, MAX_DURATION = ?, MAX_COVERAGE_UNITS = ?, MAX_CUM_GROSS_PAY = ?, INHIBIT_CHARGE_IND = ?, PCT_SURR_LOAD_TRGT = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND POLICY_TYPE = ?  AND SEX_CODE = ?  AND SPECIAL_CLASS = ?  AND UNDERWRITING_BASIS = ?  AND PREMIUM_CLASS = ?  AND MEMO_CODE = ?  AND MAX_ISSUE_AGE = ?  AND MAX_DURATION = ?  AND MAX_COVERAGE_UNITS = ?  AND MAX_CUM_GROSS_PAY = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T043E ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND POLICY_TYPE = ?  AND SEX_CODE = ?  AND SPECIAL_CLASS = ?  AND UNDERWRITING_BASIS = ?  AND PREMIUM_CLASS = ?  AND MEMO_CODE = ?  AND MAX_ISSUE_AGE = ?  AND MAX_DURATION = ?  AND MAX_COVERAGE_UNITS = ?  AND MAX_CUM_GROSS_PAY = ? ");
		return sb.toString();
	}

}
/*------------End  T043ETableDescp.java-----------*/
