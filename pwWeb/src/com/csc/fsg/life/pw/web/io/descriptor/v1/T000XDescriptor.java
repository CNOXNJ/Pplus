/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T000X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T000XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  PRODUCT_SUFFIX,  PLAN_CODE,  ISSUE_STATE,  LINE_OF_BUSINESS,  EFFECTIVE_DATE,  PLAN_TYPE,  TABLE_PTR_ID,  TABLE_PTR_VAR,  TABLE_PTR_SUBSET   FROM ";

	public void initialize() {
		setRowClass(PlanRow.class);
		setTableName("T000X");
		setTableId("000");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|A,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#COMPANY_CODE|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#COMPANY_CODE|H,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#COMPANY_CODE|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#COMPANY_CODE|N,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|A,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#PRODUCT_PREFIX|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#PRODUCT_PREFIX|H,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#PRODUCT_PREFIX|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#PRODUCT_PREFIX|N,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductSuffix","setProductSuffix","PRODUCT_SUFFIX,1,3,1,0,true|A,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#PRODUCT_PREFIX|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#PRODUCT_PREFIX|H,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#PRODUCT_PREFIX|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#PRODUCT_PREFIX|N,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPlanCode","setPlanCode","PLAN_CODE,1,4,6,0,true|A,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#PLAN_CODE|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#PLAN_CODE|H,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#PLAN_CODE|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#PLAN_CODE|N,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#PLAN_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIssueState","setIssueState","ISSUE_STATE,1,5,3,0,true|A,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#ISSUE_STATE|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#ISSUE_STATE|H,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#ISSUE_STATE|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#ISSUE_STATE|N,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#ISSUE_STATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLineOfBusiness","setLineOfBusiness","LINE_OF_BUSINESS,1,6,3,0,true|A,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#LINE_OF_BUSINESS|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#LINE_OF_BUSINESS|H,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#LINE_OF_BUSINESS|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#LINE_OF_BUSINESS|N,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/003.htm#LINE_OF_BUSINESS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,7,10,0,true|A,0,DATE,0,null,null,null,help/universalLifeBusinessRules/003.htm#EFFECTIVE_DATE|U,0,DATE,0,null,null,null,help/universalLifeBusinessRules/003.htm#EFFECTIVE_DATE|H,0,DATE,0,null,null,null,help/universalLifeBusinessRules/003.htm#EFFECTIVE_DATE|T,0,DATE,0,null,null,null,help/universalLifeBusinessRules/003.htm#EFFECTIVE_DATE|N,0,DATE,0,null,null,null,help/universalLifeBusinessRules/003.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPlanType","setPlanType","PLAN_TYPE,1,8,1,0,true|A,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#PLAN_TYPE|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#PLAN_TYPE|H,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#PLAN_TYPE|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#PLAN_TYPE|N,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#PLAN_TYPE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTablePtrId","setTablePtrId","TABLE_PTR_ID,1,9,3,0,true|A,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#TABLE_PTR_ID|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#TABLE_PTR_ID|H,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#TABLE_PTR_ID|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#TABLE_PTR_ID|N,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#TABLE_PTR_ID"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTablePtrVar","setTablePtrVar","TABLE_PTR_VAR,1,10,1,0,true|A,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#TABLE_PTR_VAR|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#TABLE_PTR_VAR|H,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#TABLE_PTR_VAR|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#TABLE_PTR_VAR|N,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#TABLE_PTR_VAR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTablePtrSubset","setTablePtrSubset","TABLE_PTR_SUBSET,1,11,16,0,true|A,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#TABLE_PTR_SUBSET|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#TABLE_PTR_SUBSET|H,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#TABLE_PTR_SUBSET|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#TABLE_PTR_SUBSET|N,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/003.htm#TABLE_PTR_SUBSET"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T000X WHERE ( COMPANY_CODE = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  PRODUCT_SUFFIX CONCAT  PLAN_CODE CONCAT  ISSUE_STATE CONCAT  LINE_OF_BUSINESS CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  PLAN_TYPE CONCAT  TABLE_PTR_ID CONCAT  TABLE_PTR_VAR CONCAT  TABLE_PTR_SUBSET >= ?  ) ";
					else 
						pagingWhere = ".T000X WHERE ( COMPANY_CODE = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  PRODUCT_SUFFIX CONCAT  PLAN_CODE CONCAT  ISSUE_STATE CONCAT  LINE_OF_BUSINESS CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  PLAN_TYPE CONCAT  TABLE_PTR_ID CONCAT  TABLE_PTR_VAR CONCAT  TABLE_PTR_SUBSET > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T000X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  PRODUCT_SUFFIX CONCAT  PLAN_CODE CONCAT  ISSUE_STATE CONCAT  LINE_OF_BUSINESS CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  PLAN_TYPE CONCAT  TABLE_PTR_ID CONCAT  TABLE_PTR_VAR CONCAT  TABLE_PTR_SUBSET >= ?  ) ";
					else 
						pagingWhere = ".T000X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  PRODUCT_SUFFIX CONCAT  PLAN_CODE CONCAT  ISSUE_STATE CONCAT  LINE_OF_BUSINESS CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  PLAN_TYPE CONCAT  TABLE_PTR_ID CONCAT  TABLE_PTR_VAR CONCAT  TABLE_PTR_SUBSET > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , PRODUCT_SUFFIX , PLAN_CODE , ISSUE_STATE , LINE_OF_BUSINESS , EFFECTIVE_DATE , PLAN_TYPE , TABLE_PTR_ID , TABLE_PTR_VAR , TABLE_PTR_SUBSET"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T000X WHERE ( COMPANY_CODE = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  PRODUCT_SUFFIX CONCAT  PLAN_CODE CONCAT  ISSUE_STATE CONCAT  LINE_OF_BUSINESS CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  PLAN_TYPE CONCAT  TABLE_PTR_ID CONCAT  TABLE_PTR_VAR CONCAT  TABLE_PTR_SUBSET < ?  ) ";
				else 
					pagingWhere = ".T000X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  PRODUCT_SUFFIX CONCAT  PLAN_CODE CONCAT  ISSUE_STATE CONCAT  LINE_OF_BUSINESS CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  PLAN_TYPE CONCAT  TABLE_PTR_ID CONCAT  TABLE_PTR_VAR CONCAT  TABLE_PTR_SUBSET < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , PRODUCT_SUFFIX DESC  , PLAN_CODE DESC  , ISSUE_STATE DESC  , LINE_OF_BUSINESS DESC  , EFFECTIVE_DATE DESC  , PLAN_TYPE DESC  , TABLE_PTR_ID DESC  , TABLE_PTR_VAR DESC  , TABLE_PTR_SUBSET DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T000X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, PRODUCT_SUFFIX, PLAN_CODE, ISSUE_STATE, LINE_OF_BUSINESS, EFFECTIVE_DATE, PLAN_TYPE, TABLE_PTR_ID, TABLE_PTR_VAR, TABLE_PTR_SUBSET )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T000X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, PRODUCT_SUFFIX = ?, PLAN_CODE = ?, ISSUE_STATE = ?, LINE_OF_BUSINESS = ?, EFFECTIVE_DATE = ?, PLAN_TYPE = ?, TABLE_PTR_ID = ?, TABLE_PTR_VAR = ?, TABLE_PTR_SUBSET = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND PRODUCT_SUFFIX = ?  AND PLAN_CODE = ?  AND ISSUE_STATE = ?  AND LINE_OF_BUSINESS = ?  AND EFFECTIVE_DATE = ?  AND PLAN_TYPE = ?  AND TABLE_PTR_ID = ?  AND TABLE_PTR_VAR = ?  AND TABLE_PTR_SUBSET = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T000X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND PRODUCT_SUFFIX = ?  AND PLAN_CODE = ?  AND ISSUE_STATE = ?  AND LINE_OF_BUSINESS = ?  AND EFFECTIVE_DATE = ?  AND PLAN_TYPE = ?  AND TABLE_PTR_ID = ?  AND TABLE_PTR_VAR = ?  AND TABLE_PTR_SUBSET = ? ");
		return sb.toString();
	}

}
/*------------End  T000XTableDescp.java-----------*/
