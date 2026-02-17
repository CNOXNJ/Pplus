/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T071X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T071XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  EFFECTIVE_DATE,  SEX_CODE,  PREMIUM_CLASS_CD,  ISSUE_AGE,  POLICY_YEAR,  TABLE_TYPE,  SELECT_PERIOD,  START_AGE,  END_AGE,  LAST_ULT_AGE,  TABLE_COMP_IND,  RECORD_TYPE,  L_Q_IND,  NO_LIVING,  PROB_DYING   FROM ";

	public void initialize() {
		setRowClass(T071XRow.class);
		setTableName("T071X");
		setTableId("071");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/071.htm#COMPANY_CODE|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/071.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/071.htm#PRODUCT_PREFIX|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/071.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/071.htm#TABLE_SUBSET|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/071.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|U,0,DATE,0,null,null,null,help/universalLifeBusinessRules/071.htm#EFFECTIVE_DATE|T,0,DATE,0,null,null,null,help/universalLifeBusinessRules/071.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSexCode","setSexCode","SEX_CODE,1,5,1,0,true|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/071.htm#SEX_CODE|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/071.htm#SEX_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPremiumClassCd","setPremiumClassCd","PREMIUM_CLASS_CD,1,6,1,0,true|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/071.htm#PREMIUM_CLASS_CD|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/071.htm#PREMIUM_CLASS_CD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIssueAge","setIssueAge","ISSUE_AGE,3,7,3,0,true|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/071.htm#ISSUE_AGE|T,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/071.htm#ISSUE_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPolicyYear","setPolicyYear","POLICY_YEAR,3,8,3,0,true|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/071.htm#POLICY_YEAR|T,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/071.htm#POLICY_YEAR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableType","setTableType","TABLE_TYPE,1,9,3,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/071.htm#TABLE_TYPE|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/071.htm#TABLE_TYPE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSelectPeriod","setSelectPeriod","SELECT_PERIOD,3,10,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/071.htm#SELECT_PERIOD|T,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/071.htm#SELECT_PERIOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStartAge","setStartAge","START_AGE,3,11,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/071.htm#START_AGE|T,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/071.htm#START_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEndAge","setEndAge","END_AGE,3,12,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/071.htm#END_AGE|T,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/071.htm#END_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLastUltAge","setLastUltAge","LAST_ULT_AGE,3,13,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/071.htm#LAST_ULT_AGE|T,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/071.htm#LAST_ULT_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableCompInd","setTableCompInd","TABLE_COMP_IND,1,14,1,0,false|U,0,CHAR,4,null,null,null,help/universalLifeBusinessRules/071.htm#TABLE_COMP_IND|T,0,CHAR,4,null,null,null,help/universalLifeBusinessRules/071.htm#TABLE_COMP_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRecordType","setRecordType","RECORD_TYPE,1,15,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/071.htm#RECORD_TYPE|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/071.htm#RECORD_TYPE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLQInd","setLQInd","L_Q_IND,1,16,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/071.htm#L_Q_IND|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/071.htm#L_Q_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getNoLiving","setNoLiving","NO_LIVING,3,17,16,8,false|U,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/071.htm#NO_LIVING|T,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/071.htm#NO_LIVING"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProbDying","setProbDying","PROB_DYING,3,18,9,8,false|U,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/071.htm#PROB_DYING|T,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/071.htm#PROB_DYING"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T071X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  PREMIUM_CLASS_CD CONCAT  CHAR(ISSUE_AGE)  CONCAT  CHAR(POLICY_YEAR)  >= ?  ) ";
					else 
						pagingWhere = ".T071X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  PREMIUM_CLASS_CD CONCAT  CHAR(ISSUE_AGE)  CONCAT  CHAR(POLICY_YEAR)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T071X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  PREMIUM_CLASS_CD CONCAT  CHAR(ISSUE_AGE)  CONCAT  CHAR(POLICY_YEAR)  >= ?  ) ";
					else 
						pagingWhere = ".T071X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  PREMIUM_CLASS_CD CONCAT  CHAR(ISSUE_AGE)  CONCAT  CHAR(POLICY_YEAR)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , EFFECTIVE_DATE , SEX_CODE , PREMIUM_CLASS_CD , ISSUE_AGE , POLICY_YEAR"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T071X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  PREMIUM_CLASS_CD CONCAT  CHAR(ISSUE_AGE)  CONCAT  CHAR(POLICY_YEAR)  < ?  ) ";
				else 
					pagingWhere = ".T071X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  PREMIUM_CLASS_CD CONCAT  CHAR(ISSUE_AGE)  CONCAT  CHAR(POLICY_YEAR)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , SEX_CODE DESC  , PREMIUM_CLASS_CD DESC  , ISSUE_AGE DESC  , POLICY_YEAR DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T071X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, EFFECTIVE_DATE, SEX_CODE, PREMIUM_CLASS_CD, ISSUE_AGE, POLICY_YEAR, TABLE_TYPE, SELECT_PERIOD, START_AGE, END_AGE, LAST_ULT_AGE, TABLE_COMP_IND, RECORD_TYPE, L_Q_IND, NO_LIVING, PROB_DYING )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T071X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, SEX_CODE = ?, PREMIUM_CLASS_CD = ?, ISSUE_AGE = ?, POLICY_YEAR = ?, TABLE_TYPE = ?, SELECT_PERIOD = ?, START_AGE = ?, END_AGE = ?, LAST_ULT_AGE = ?, TABLE_COMP_IND = ?, RECORD_TYPE = ?, L_Q_IND = ?, NO_LIVING = ?, PROB_DYING = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND SEX_CODE = ?  AND PREMIUM_CLASS_CD = ?  AND ISSUE_AGE = ?  AND POLICY_YEAR = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T071X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND SEX_CODE = ?  AND PREMIUM_CLASS_CD = ?  AND ISSUE_AGE = ?  AND POLICY_YEAR = ? ");
		return sb.toString();
	}

}
/*------------End  T071XTableDescp.java-----------*/
