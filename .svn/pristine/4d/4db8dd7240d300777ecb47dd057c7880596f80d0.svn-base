/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T020E*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T020EDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  UNDERWRITING_BASIS,  TRANSACTION_CODE,  SEX_CODE,  MAXIMUM_ISSUE_AGE,  MAXIMUM_SEG_DUR,  MAXIMUM_SEG_CU,  ROLLOVER_IND,  MEMO_CODE,  LD_PCT_TGT_AMT,  LD_PCT_EXC_TGT_AMT   FROM ";

	public void initialize() {
		setRowClass(T020ERow.class);
		setTableName("T020E");
		setTableId("020");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/020.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/020.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/universalLifeBusinessRules/020.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUnderwritingBasis","setUnderwritingBasis","UNDERWRITING_BASIS,1,4,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/020.htm#UNDERWRITING_BASIS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTransactionCode","setTransactionCode","TRANSACTION_CODE,1,5,4,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/020.htm#TRANSACTION_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSexCode","setSexCode","SEX_CODE,1,6,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/020.htm#SEX_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaximumIssueAge","setMaximumIssueAge","MAXIMUM_ISSUE_AGE,3,7,3,0,true|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/020.htm#MAXIMUM_ISSUE_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaximumSegDur","setMaximumSegDur","MAXIMUM_SEG_DUR,3,8,3,0,true|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/020.htm#MAXIMUM_SEG_DUR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaximumSegCu","setMaximumSegCu","MAXIMUM_SEG_CU,3,9,11,5,true|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/020.htm#MAXIMUM_SEG_CU"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRolloverInd","setRolloverInd","ROLLOVER_IND,1,10,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/020.htm#ROLLOVER_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,11,2,0,true|,0,CHAR,4,null,null,null,help/universalLifeBusinessRules/020.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLdPctTgtAmt","setLdPctTgtAmt","LD_PCT_TGT_AMT,3,12,7,5,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/020.htm#LD_PCT_TGT_AMT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLdPctExcTgtAmt","setLdPctExcTgtAmt","LD_PCT_EXC_TGT_AMT,3,13,7,5,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/020.htm#LD_PCT_EXC_TGT_AMT"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T020E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  UNDERWRITING_BASIS CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MAXIMUM_SEG_DUR)  CONCAT  CHAR(MAXIMUM_SEG_CU)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".T020E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  UNDERWRITING_BASIS CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MAXIMUM_SEG_DUR)  CONCAT  CHAR(MAXIMUM_SEG_CU)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T020E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  UNDERWRITING_BASIS CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MAXIMUM_SEG_DUR)  CONCAT  CHAR(MAXIMUM_SEG_CU)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".T020E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  UNDERWRITING_BASIS CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MAXIMUM_SEG_DUR)  CONCAT  CHAR(MAXIMUM_SEG_CU)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE , UNDERWRITING_BASIS , TRANSACTION_CODE , SEX_CODE , MAXIMUM_ISSUE_AGE , MAXIMUM_SEG_DUR , MAXIMUM_SEG_CU , ROLLOVER_IND , MEMO_CODE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T020E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  UNDERWRITING_BASIS CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MAXIMUM_SEG_DUR)  CONCAT  CHAR(MAXIMUM_SEG_CU)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE < ?  ) ";
				else 
					pagingWhere = ".T020E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  UNDERWRITING_BASIS CONCAT  TRANSACTION_CODE CONCAT  SEX_CODE CONCAT  CHAR(MAXIMUM_ISSUE_AGE)  CONCAT  CHAR(MAXIMUM_SEG_DUR)  CONCAT  CHAR(MAXIMUM_SEG_CU)  CONCAT  ROLLOVER_IND CONCAT  MEMO_CODE < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , UNDERWRITING_BASIS DESC  , TRANSACTION_CODE DESC  , SEX_CODE DESC  , MAXIMUM_ISSUE_AGE DESC  , MAXIMUM_SEG_DUR DESC  , MAXIMUM_SEG_CU DESC  , ROLLOVER_IND DESC  , MEMO_CODE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T020E ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, UNDERWRITING_BASIS, TRANSACTION_CODE, SEX_CODE, MAXIMUM_ISSUE_AGE, MAXIMUM_SEG_DUR, MAXIMUM_SEG_CU, ROLLOVER_IND, MEMO_CODE, LD_PCT_TGT_AMT, LD_PCT_EXC_TGT_AMT )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T020E ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, UNDERWRITING_BASIS = ?, TRANSACTION_CODE = ?, SEX_CODE = ?, MAXIMUM_ISSUE_AGE = ?, MAXIMUM_SEG_DUR = ?, MAXIMUM_SEG_CU = ?, ROLLOVER_IND = ?, MEMO_CODE = ?, LD_PCT_TGT_AMT = ?, LD_PCT_EXC_TGT_AMT = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND UNDERWRITING_BASIS = ?  AND TRANSACTION_CODE = ?  AND SEX_CODE = ?  AND MAXIMUM_ISSUE_AGE = ?  AND MAXIMUM_SEG_DUR = ?  AND MAXIMUM_SEG_CU = ?  AND ROLLOVER_IND = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T020E ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND UNDERWRITING_BASIS = ?  AND TRANSACTION_CODE = ?  AND SEX_CODE = ?  AND MAXIMUM_ISSUE_AGE = ?  AND MAXIMUM_SEG_DUR = ?  AND MAXIMUM_SEG_CU = ?  AND ROLLOVER_IND = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

}
/*------------End  T020ETableDescp.java-----------*/
