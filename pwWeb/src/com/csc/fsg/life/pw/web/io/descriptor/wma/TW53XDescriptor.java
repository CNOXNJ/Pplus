/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TW53X*/
package com.csc.fsg.life.pw.web.io.descriptor.wma;

import com.csc.fsg.life.pw.web.io.*;

public class TW53XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  TABLE_PURPOSE,  PYMT_PUR_SER_CD,  TABLE_TYPE,  STARTING_AGE,  ENDING_AGE,  ISSUE_AGE,  INT_ASM_TBL,  MORT_ASM_TBL   FROM ";

	public void initialize() {
		setRowClass(TW53XRow.class);
		setTableName("TW53X");
		setTableId("W53");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTablePurpose","setTablePurpose","TABLE_PURPOSE,1,3,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPymtPurSerCd","setPymtPurSerCd","PYMT_PUR_SER_CD,1,4,5,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableType","setTableType","TABLE_TYPE,1,5,3,0,true|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStartingAge","setStartingAge","STARTING_AGE,5,6,5,0,true|,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEndingAge","setEndingAge","ENDING_AGE,5,7,5,0,false|,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIssueAge","setIssueAge","ISSUE_AGE,3,8,3,0,false|,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIntAsmTbl","setIntAsmTbl","INT_ASM_TBL,1,9,16,0,false|,0,CHAR,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMortAsmTbl","setMortAsmTbl","MORT_ASM_TBL,1,10,16,0,false|,0,CHAR,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TW53X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  TABLE_PURPOSE CONCAT  PYMT_PUR_SER_CD CONCAT  TABLE_TYPE CONCAT  CHAR(STARTING_AGE)  >= ?  ) ";
					else 
						pagingWhere = ".TW53X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  TABLE_PURPOSE CONCAT  PYMT_PUR_SER_CD CONCAT  TABLE_TYPE CONCAT  CHAR(STARTING_AGE)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TW53X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  TABLE_PURPOSE CONCAT  PYMT_PUR_SER_CD CONCAT  TABLE_TYPE CONCAT  CHAR(STARTING_AGE)  >= ?  ) ";
					else 
						pagingWhere = ".TW53X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  TABLE_PURPOSE CONCAT  PYMT_PUR_SER_CD CONCAT  TABLE_TYPE CONCAT  CHAR(STARTING_AGE)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , TABLE_PURPOSE , PYMT_PUR_SER_CD , TABLE_TYPE , STARTING_AGE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TW53X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  TABLE_PURPOSE CONCAT  PYMT_PUR_SER_CD CONCAT  TABLE_TYPE CONCAT  CHAR(STARTING_AGE)  < ?  ) ";
				else 
					pagingWhere = ".TW53X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  TABLE_PURPOSE CONCAT  PYMT_PUR_SER_CD CONCAT  TABLE_TYPE CONCAT  CHAR(STARTING_AGE)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , TABLE_PURPOSE DESC  , PYMT_PUR_SER_CD DESC  , TABLE_TYPE DESC  , STARTING_AGE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TW53X ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, TABLE_PURPOSE, PYMT_PUR_SER_CD, TABLE_TYPE, STARTING_AGE, ENDING_AGE, ISSUE_AGE, INT_ASM_TBL, MORT_ASM_TBL )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TW53X ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, TABLE_PURPOSE = ?, PYMT_PUR_SER_CD = ?, TABLE_TYPE = ?, STARTING_AGE = ?, ENDING_AGE = ?, ISSUE_AGE = ?, INT_ASM_TBL = ?, MORT_ASM_TBL = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND TABLE_PURPOSE = ?  AND PYMT_PUR_SER_CD = ?  AND TABLE_TYPE = ?  AND STARTING_AGE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TW53X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND TABLE_PURPOSE = ?  AND PYMT_PUR_SER_CD = ?  AND TABLE_TYPE = ?  AND STARTING_AGE = ? ");
		return sb.toString();
	}

}
/*------------End  TW53XTableDescp.java-----------*/
