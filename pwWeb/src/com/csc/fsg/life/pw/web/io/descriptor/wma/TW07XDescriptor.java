/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TW07X*/
package com.csc.fsg.life.pw.web.io.descriptor.wma;

import com.csc.fsg.life.pw.web.io.*;

public class TW07XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  EFFECTIVE_DATE,  PLAN_CODE   FROM ";

	public void initialize() {
		setRowClass(TW07XRow.class);
		setTableName("TW07X");
		setTableId("W07");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|A,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|A,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|A,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|A,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPlanCode","setPlanCode","PLAN_CODE,1,5,6,0,true|A,0,CHAR,0,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TW07X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  PLAN_CODE >= ?  ) ";
					else 
						pagingWhere = ".TW07X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  PLAN_CODE > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TW07X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  PLAN_CODE >= ?  ) ";
					else 
						pagingWhere = ".TW07X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  PLAN_CODE > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , EFFECTIVE_DATE , PLAN_CODE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TW07X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  PLAN_CODE < ?  ) ";
				else 
					pagingWhere = ".TW07X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  PLAN_CODE < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , PLAN_CODE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TW07X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, EFFECTIVE_DATE, PLAN_CODE )");
		sb.append(" VALUES (?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TW07X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, PLAN_CODE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND PLAN_CODE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TW07X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND PLAN_CODE = ? ");
		return sb.toString();
	}

}
/*------------End  TW07XTableDescp.java-----------*/
