/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TW51X*/
package com.csc.fsg.life.pw.web.io.descriptor.wma;

import com.csc.fsg.life.pw.web.io.*;

public class TW51XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  DURATION,  INTEREST_RATE,  LN_1_PLUS_I,  SUMM_LN_1_PLUS_I,  PRESENT_VALUE_I,  V_SUPER_T   FROM ";

	public void initialize() {
		setRowClass(TW51XRow.class);
		setTableName("TW51X");
		setTableId("W51");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDuration","setDuration","DURATION,3,3,3,0,true|,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getInterestRate","setInterestRate","INTEREST_RATE,3,4,5,3,false|,0,DOUBLE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLn1PlusI","setLn1PlusI","LN_1_PLUS_I,3,5,13,11,false|,0,DOUBLE,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSummLn1PlusI","setSummLn1PlusI","SUMM_LN_1_PLUS_I,3,6,13,11,false|,0,DOUBLE,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPresentValueI","setPresentValueI","PRESENT_VALUE_I,3,7,10,8,false|,0,DOUBLE,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVSuperT","setVSuperT","V_SUPER_T,3,8,10,8,false|,0,DOUBLE,1,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TW51X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(DURATION)  >= ?  ) ";
					else 
						pagingWhere = ".TW51X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(DURATION)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TW51X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(DURATION)  >= ?  ) ";
					else 
						pagingWhere = ".TW51X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(DURATION)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , DURATION"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TW51X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(DURATION)  < ?  ) ";
				else 
					pagingWhere = ".TW51X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(DURATION)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , DURATION DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TW51X ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, DURATION, INTEREST_RATE, LN_1_PLUS_I, SUMM_LN_1_PLUS_I, PRESENT_VALUE_I, V_SUPER_T )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TW51X ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, DURATION = ?, INTEREST_RATE = ?, LN_1_PLUS_I = ?, SUMM_LN_1_PLUS_I = ?, PRESENT_VALUE_I = ?, V_SUPER_T = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND DURATION = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TW51X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND DURATION = ? ");
		return sb.toString();
	}

}
/*------------End  TW51XTableDescp.java-----------*/
