/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T034E*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T034EDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  POLICY_TYPE,  SEX_CODE,  SPECIAL_CLASS,  UNDERWRITE_BASIS,  PREMIUM_CLASS,  MEMO_CODE,  MAX_ISSUE_AGE,  MAX_DURATION,  MAX_COVG_UNITS,  MAX_CUM_GROSS_PAY,  INH_CHARGE_IND,  CHG_PER_UNIT_COVG   FROM ";

	public void initialize() {
		setRowClass(T034ERow.class);
		setTableName("T034E");
		setTableId("034");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/034.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/034.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/universalLifeBusinessRules/034.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPolicyType","setPolicyType","POLICY_TYPE,1,4,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/034.htm#POLICY_TYPE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSexCode","setSexCode","SEX_CODE,1,5,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/034.htm#SEX_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSpecialClass","setSpecialClass","SPECIAL_CLASS,1,6,2,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/034.htm#SPECIAL_CLASS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUnderwriteBasis","setUnderwriteBasis","UNDERWRITE_BASIS,1,7,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/034.htm#UNDERWRITE_BASIS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPremiumClass","setPremiumClass","PREMIUM_CLASS,1,8,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/034.htm#PREMIUM_CLASS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,9,2,0,true|,0,CHAR,4,null,null,null,help/universalLifeBusinessRules/034.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxIssueAge","setMaxIssueAge","MAX_ISSUE_AGE,3,10,3,0,true|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/034.htm#MAX_ISSUE_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxDuration","setMaxDuration","MAX_DURATION,3,11,4,0,true|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/034.htm#MAX_DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxCovgUnits","setMaxCovgUnits","MAX_COVG_UNITS,3,12,11,5,true|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/034.htm#MAX_COVG_UNITS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxCumGrossPay","setMaxCumGrossPay","MAX_CUM_GROSS_PAY,3,13,11,2,true|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/034.htm#MAX_CUM_GROSS_PAY"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getInhChargeInd","setInhChargeInd","INH_CHARGE_IND,1,14,1,0,false|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/034.htm#INH_CHARGE_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChgPerUnitCovg","setChgPerUnitCovg","CHG_PER_UNIT_COVG,3,15,8,5,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/034.htm#CHG_PER_UNIT_COVG"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T034E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_TYPE CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS CONCAT  UNDERWRITE_BASIS CONCAT  PREMIUM_CLASS CONCAT  MEMO_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_COVG_UNITS)  CONCAT  CHAR(MAX_CUM_GROSS_PAY)  >= ?  ) ";
					else 
						pagingWhere = ".T034E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_TYPE CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS CONCAT  UNDERWRITE_BASIS CONCAT  PREMIUM_CLASS CONCAT  MEMO_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_COVG_UNITS)  CONCAT  CHAR(MAX_CUM_GROSS_PAY)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T034E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_TYPE CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS CONCAT  UNDERWRITE_BASIS CONCAT  PREMIUM_CLASS CONCAT  MEMO_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_COVG_UNITS)  CONCAT  CHAR(MAX_CUM_GROSS_PAY)  >= ?  ) ";
					else 
						pagingWhere = ".T034E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_TYPE CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS CONCAT  UNDERWRITE_BASIS CONCAT  PREMIUM_CLASS CONCAT  MEMO_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_COVG_UNITS)  CONCAT  CHAR(MAX_CUM_GROSS_PAY)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE , POLICY_TYPE , SEX_CODE , SPECIAL_CLASS , UNDERWRITE_BASIS , PREMIUM_CLASS , MEMO_CODE , MAX_ISSUE_AGE , MAX_DURATION , MAX_COVG_UNITS , MAX_CUM_GROSS_PAY"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T034E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_TYPE CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS CONCAT  UNDERWRITE_BASIS CONCAT  PREMIUM_CLASS CONCAT  MEMO_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_COVG_UNITS)  CONCAT  CHAR(MAX_CUM_GROSS_PAY)  < ?  ) ";
				else 
					pagingWhere = ".T034E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_TYPE CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS CONCAT  UNDERWRITE_BASIS CONCAT  PREMIUM_CLASS CONCAT  MEMO_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_COVG_UNITS)  CONCAT  CHAR(MAX_CUM_GROSS_PAY)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , POLICY_TYPE DESC  , SEX_CODE DESC  , SPECIAL_CLASS DESC  , UNDERWRITE_BASIS DESC  , PREMIUM_CLASS DESC  , MEMO_CODE DESC  , MAX_ISSUE_AGE DESC  , MAX_DURATION DESC  , MAX_COVG_UNITS DESC  , MAX_CUM_GROSS_PAY DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T034E ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, POLICY_TYPE, SEX_CODE, SPECIAL_CLASS, UNDERWRITE_BASIS, PREMIUM_CLASS, MEMO_CODE, MAX_ISSUE_AGE, MAX_DURATION, MAX_COVG_UNITS, MAX_CUM_GROSS_PAY, INH_CHARGE_IND, CHG_PER_UNIT_COVG )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T034E ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, POLICY_TYPE = ?, SEX_CODE = ?, SPECIAL_CLASS = ?, UNDERWRITE_BASIS = ?, PREMIUM_CLASS = ?, MEMO_CODE = ?, MAX_ISSUE_AGE = ?, MAX_DURATION = ?, MAX_COVG_UNITS = ?, MAX_CUM_GROSS_PAY = ?, INH_CHARGE_IND = ?, CHG_PER_UNIT_COVG = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND POLICY_TYPE = ?  AND SEX_CODE = ?  AND SPECIAL_CLASS = ?  AND UNDERWRITE_BASIS = ?  AND PREMIUM_CLASS = ?  AND MEMO_CODE = ?  AND MAX_ISSUE_AGE = ?  AND MAX_DURATION = ?  AND MAX_COVG_UNITS = ?  AND MAX_CUM_GROSS_PAY = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T034E ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND POLICY_TYPE = ?  AND SEX_CODE = ?  AND SPECIAL_CLASS = ?  AND UNDERWRITE_BASIS = ?  AND PREMIUM_CLASS = ?  AND MEMO_CODE = ?  AND MAX_ISSUE_AGE = ?  AND MAX_DURATION = ?  AND MAX_COVG_UNITS = ?  AND MAX_CUM_GROSS_PAY = ? ");
		return sb.toString();
	}

}
/*------------End  T034ETableDescp.java-----------*/
