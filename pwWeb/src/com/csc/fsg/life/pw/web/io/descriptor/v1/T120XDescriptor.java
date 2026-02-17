/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T120X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T120XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  EFFECTIVE_DATE,  CHILD_MAX_ISS_AGE,  CHILD_EXP_AGE,  CHILD_EXP_NTC_DAYS,  CHILD_EXP_DT_RULE   FROM ";

	public void initialize() {
		setRowClass(T120XRow.class);
		setTableName("T120X");
		setTableId("120");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|U,0,CHAR,1,null,null,null,help/payoutBusinessRules/120.htm#COMPANY_CODE|T,0,CHAR,1,null,null,null,help/payoutBusinessRules/120.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|U,0,CHAR,1,null,null,null,help/payoutBusinessRules/120.htm#PRODUCT_PREFIX|T,0,CHAR,1,null,null,null,help/payoutBusinessRules/120.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|U,0,CHAR,1,null,null,null,help/payoutBusinessRules/120.htm#TABLE_SUBSET|T,0,CHAR,1,null,null,null,help/payoutBusinessRules/120.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|U,0,DATE,0,null,null,null,help/payoutBusinessRules/120.htm#EFFECTIVE_DATE|T,0,DATE,0,null,null,null,help/payoutBusinessRules/120.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChildMaxIssAge","setChildMaxIssAge","CHILD_MAX_ISS_AGE,5,5,5,0,false|U,0,INTEGER,0,null,null,null,help/payoutBusinessRules/120.htm#CHILD_MAX_ISS_AGE|T,0,INTEGER,0,null,null,null,help/payoutBusinessRules/120.htm#CHILD_MAX_ISS_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChildExpAge","setChildExpAge","CHILD_EXP_AGE,5,6,5,0,false|U,0,INTEGER,0,null,null,null,help/payoutBusinessRules/120.htm#CHILD_EXP_AGE|T,0,INTEGER,0,null,null,null,help/payoutBusinessRules/120.htm#CHILD_EXP_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChildExpNtcDays","setChildExpNtcDays","CHILD_EXP_NTC_DAYS,5,7,5,0,false|U,0,INTEGER,0,null,null,null,help/payoutBusinessRules/120.htm#CHILD_EXP_NTC_DAYS|T,0,INTEGER,0,null,null,null,help/payoutBusinessRules/120.htm#CHILD_EXP_NTC_DAYS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChildExpDtRule","setChildExpDtRule","CHILD_EXP_DT_RULE,1,8,1,0,false|U,0,CHAR,0,null,null,null,help/payoutBusinessRules/120.htm#CHILD_EXP_DT_RULE|T,0,CHAR,0,null,null,null,help/payoutBusinessRules/120.htm#CHILD_EXP_DT_RULE"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T120X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  >= ?  ) ";
					else 
						pagingWhere = ".T120X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T120X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  >= ?  ) ";
					else 
						pagingWhere = ".T120X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , EFFECTIVE_DATE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T120X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  < ?  ) ";
				else 
					pagingWhere = ".T120X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T120X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, EFFECTIVE_DATE, CHILD_MAX_ISS_AGE, CHILD_EXP_AGE, CHILD_EXP_NTC_DAYS, CHILD_EXP_DT_RULE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T120X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, CHILD_MAX_ISS_AGE = ?, CHILD_EXP_AGE = ?, CHILD_EXP_NTC_DAYS = ?, CHILD_EXP_DT_RULE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T120X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

}
/*------------End  T120XTableDescp.java-----------*/
