/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TW48X*/
package com.csc.fsg.life.pw.web.io.descriptor.wma;

import com.csc.fsg.life.pw.web.io.*;

public class TW48XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  START_YEAR,  SEX_CODE,  LOW_PUR_YEAR,  HIGH_PUR_YEAR,  AGE_SETBACK   FROM ";

	public void initialize() {
		setRowClass(TW48XRow.class);
		setTableName("TW48X");
		setTableId("W48");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStartYear","setStartYear","START_YEAR,3,3,4,0,true|,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSexCode","setSexCode","SEX_CODE,1,4,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLowPurYear","setLowPurYear","LOW_PUR_YEAR,3,5,4,0,true|,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getHighPurYear","setHighPurYear","HIGH_PUR_YEAR,3,6,4,0,true|,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAgeSetback","setAgeSetback","AGE_SETBACK,3,7,3,0,false|,0,INTEGER,0,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TW48X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(START_YEAR)  CONCAT  SEX_CODE CONCAT  CHAR(LOW_PUR_YEAR)  CONCAT  CHAR(HIGH_PUR_YEAR)  >= ?  ) ";
					else 
						pagingWhere = ".TW48X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(START_YEAR)  CONCAT  SEX_CODE CONCAT  CHAR(LOW_PUR_YEAR)  CONCAT  CHAR(HIGH_PUR_YEAR)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TW48X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(START_YEAR)  CONCAT  SEX_CODE CONCAT  CHAR(LOW_PUR_YEAR)  CONCAT  CHAR(HIGH_PUR_YEAR)  >= ?  ) ";
					else 
						pagingWhere = ".TW48X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(START_YEAR)  CONCAT  SEX_CODE CONCAT  CHAR(LOW_PUR_YEAR)  CONCAT  CHAR(HIGH_PUR_YEAR)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , START_YEAR , SEX_CODE , LOW_PUR_YEAR , HIGH_PUR_YEAR"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TW48X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(START_YEAR)  CONCAT  SEX_CODE CONCAT  CHAR(LOW_PUR_YEAR)  CONCAT  CHAR(HIGH_PUR_YEAR)  < ?  ) ";
				else 
					pagingWhere = ".TW48X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(START_YEAR)  CONCAT  SEX_CODE CONCAT  CHAR(LOW_PUR_YEAR)  CONCAT  CHAR(HIGH_PUR_YEAR)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , START_YEAR DESC  , SEX_CODE DESC  , LOW_PUR_YEAR DESC  , HIGH_PUR_YEAR DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TW48X ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, START_YEAR, SEX_CODE, LOW_PUR_YEAR, HIGH_PUR_YEAR, AGE_SETBACK )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TW48X ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, START_YEAR = ?, SEX_CODE = ?, LOW_PUR_YEAR = ?, HIGH_PUR_YEAR = ?, AGE_SETBACK = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND START_YEAR = ?  AND SEX_CODE = ?  AND LOW_PUR_YEAR = ?  AND HIGH_PUR_YEAR = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TW48X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND START_YEAR = ?  AND SEX_CODE = ?  AND LOW_PUR_YEAR = ?  AND HIGH_PUR_YEAR = ? ");
		return sb.toString();
	}

}
/*------------End  TW48XTableDescp.java-----------*/
