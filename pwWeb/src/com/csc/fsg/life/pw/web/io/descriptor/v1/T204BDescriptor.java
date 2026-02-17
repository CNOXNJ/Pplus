/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T204B*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T204BDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  INT_CREDIT_FREQ,  INT_CREDIT_BASIS,  FUTURE_DAYS,  TRD_AUTO_ANN_BILL,  AUTO_SUSP_CLEAR   FROM ";

	public void initialize() {
		setRowClass(T204BRow.class);
		setTableName("T204B");
		setTableId("204");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/architectureCommonTables/204.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/architectureCommonTables/204.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/architectureCommonTables/204.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIntCreditFreq","setIntCreditFreq","INT_CREDIT_FREQ,1,4,2,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/204.htm#INT_CREDIT_FREQ"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIntCreditBasis","setIntCreditBasis","INT_CREDIT_BASIS,1,5,1,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/204.htm#INT_CREDIT_BASIS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFutureDays","setFutureDays","FUTURE_DAYS,3,6,3,0,false|,0,INTEGER,0,null,null,null,help/architectureCommonTables/204.htm#FUTURE_DAYS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTrdAutoAnnBill","setTrdAutoAnnBill","TRD_AUTO_ANN_BILL,1,7,1,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/204.htm#TRD_AUTO_ANN_BILL"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAutoSuspClear","setAutoSuspClear","AUTO_SUSP_CLEAR,1,8,1,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/204.htm#AUTO_SUSP_CLEAR"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T204B WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  >= ?  ) ";
					else 
						pagingWhere = ".T204B WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T204B WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  >= ?  ) ";
					else 
						pagingWhere = ".T204B WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T204B WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  < ?  ) ";
				else 
					pagingWhere = ".T204B WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T204B ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, INT_CREDIT_FREQ, INT_CREDIT_BASIS, FUTURE_DAYS, TRD_AUTO_ANN_BILL, AUTO_SUSP_CLEAR )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T204B ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, INT_CREDIT_FREQ = ?, INT_CREDIT_BASIS = ?, FUTURE_DAYS = ?, TRD_AUTO_ANN_BILL = ?, AUTO_SUSP_CLEAR = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T204B ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

}
/*------------End  T204BTableDescp.java-----------*/
