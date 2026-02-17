/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T051X1*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T051X1Descriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  INTEREST_RATE_SEQ,  INT_RATE,  LN_1_PLUS_I,  SUMM_LN_1_PLUS_I,  PRESENT_VALUE_I,  V_SUPER_T   FROM ";

	public void initialize() {
		setRowClass(T051X1Row.class);
		setTableName("T051X1");
		setTableId("51X");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/architectureCommonTables/051.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/architectureCommonTables/051.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getInterestRateSeq","setInterestRateSeq","INTEREST_RATE_SEQ,3,3,3,0,true|,0,INTEGER,1,null,null,null,help/architectureCommonTables/051.htm#INTEREST_RATE_SEQ"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIntRate","setIntRate","INT_RATE,3,4,5,3,false|,0,DOUBLE,0,null,null,null,help/architectureCommonTables/051.htm#INT_RATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLn1PlusI","setLn1PlusI","LN_1_PLUS_I,3,5,13,11,false|,0,DOUBLE,2,null,null,null,help/architectureCommonTables/051.htm#LN_1_PLUS_I"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSummLn1PlusI","setSummLn1PlusI","SUMM_LN_1_PLUS_I,3,6,13,11,false|,0,DOUBLE,2,null,null,null,help/architectureCommonTables/051.htm#SUMM_LN_1_PLUS_I"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPresentValueI","setPresentValueI","PRESENT_VALUE_I,3,7,10,8,false|,0,DOUBLE,2,null,null,null,help/architectureCommonTables/051.htm#PRESENT_VALUE_I"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVSuperT","setVSuperT","V_SUPER_T,3,8,10,8,false|,0,DOUBLE,2,null,null,null,help/architectureCommonTables/051.htm#V_SUPER_T"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T051X1 WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(INTEREST_RATE_SEQ)  >= ?  ) ";
					else 
						pagingWhere = ".T051X1 WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(INTEREST_RATE_SEQ)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T051X1 WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(INTEREST_RATE_SEQ)  >= ?  ) ";
					else 
						pagingWhere = ".T051X1 WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(INTEREST_RATE_SEQ)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , INTEREST_RATE_SEQ"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T051X1 WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(INTEREST_RATE_SEQ)  < ?  ) ";
				else 
					pagingWhere = ".T051X1 WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(INTEREST_RATE_SEQ)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , INTEREST_RATE_SEQ DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T051X1 ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, INTEREST_RATE_SEQ, INT_RATE, LN_1_PLUS_I, SUMM_LN_1_PLUS_I, PRESENT_VALUE_I, V_SUPER_T )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T051X1 ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, INTEREST_RATE_SEQ = ?, INT_RATE = ?, LN_1_PLUS_I = ?, SUMM_LN_1_PLUS_I = ?, PRESENT_VALUE_I = ?, V_SUPER_T = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND INTEREST_RATE_SEQ = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T051X1 ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND INTEREST_RATE_SEQ = ? ");
		return sb.toString();
	}

}
/*------------End  T051X1TableDescp.java-----------*/
