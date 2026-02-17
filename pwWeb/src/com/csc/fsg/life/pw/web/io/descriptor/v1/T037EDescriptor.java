/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T037E*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T037EDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  MAX_INCR_ISSUE_AGE,  MAX_TOT_POL_UNITS,  MAX_INCREASE_UNITS,  CHG_PER_UNIT_INCR,  FLAT_DOLLAR_AMT   FROM ";

	public void initialize() {
		setRowClass(T037ERow.class);
		setTableName("T037E");
		setTableId("037");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/037.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/037.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/universalLifeBusinessRules/037.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxIncrIssueAge","setMaxIncrIssueAge","MAX_INCR_ISSUE_AGE,3,4,3,0,true|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/037.htm#MAX_INCR_ISSUE_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxTotPolUnits","setMaxTotPolUnits","MAX_TOT_POL_UNITS,3,5,11,5,true|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/037.htm#MAX_TOT_POL_UNITS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxIncreaseUnits","setMaxIncreaseUnits","MAX_INCREASE_UNITS,3,6,11,5,true|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/037.htm#MAX_INCREASE_UNITS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChgPerUnitIncr","setChgPerUnitIncr","CHG_PER_UNIT_INCR,3,7,8,5,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/037.htm#CHG_PER_UNIT_INCR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlatDollarAmt","setFlatDollarAmt","FLAT_DOLLAR_AMT,3,8,7,2,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/037.htm#FLAT_DOLLAR_AMT"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T037E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_INCR_ISSUE_AGE)  CONCAT  CHAR(MAX_TOT_POL_UNITS)  CONCAT  CHAR(MAX_INCREASE_UNITS)  >= ?  ) ";
					else 
						pagingWhere = ".T037E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_INCR_ISSUE_AGE)  CONCAT  CHAR(MAX_TOT_POL_UNITS)  CONCAT  CHAR(MAX_INCREASE_UNITS)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T037E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_INCR_ISSUE_AGE)  CONCAT  CHAR(MAX_TOT_POL_UNITS)  CONCAT  CHAR(MAX_INCREASE_UNITS)  >= ?  ) ";
					else 
						pagingWhere = ".T037E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_INCR_ISSUE_AGE)  CONCAT  CHAR(MAX_TOT_POL_UNITS)  CONCAT  CHAR(MAX_INCREASE_UNITS)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE , MAX_INCR_ISSUE_AGE , MAX_TOT_POL_UNITS , MAX_INCREASE_UNITS"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T037E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_INCR_ISSUE_AGE)  CONCAT  CHAR(MAX_TOT_POL_UNITS)  CONCAT  CHAR(MAX_INCREASE_UNITS)  < ?  ) ";
				else 
					pagingWhere = ".T037E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_INCR_ISSUE_AGE)  CONCAT  CHAR(MAX_TOT_POL_UNITS)  CONCAT  CHAR(MAX_INCREASE_UNITS)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , MAX_INCR_ISSUE_AGE DESC  , MAX_TOT_POL_UNITS DESC  , MAX_INCREASE_UNITS DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T037E ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, MAX_INCR_ISSUE_AGE, MAX_TOT_POL_UNITS, MAX_INCREASE_UNITS, CHG_PER_UNIT_INCR, FLAT_DOLLAR_AMT )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T037E ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, MAX_INCR_ISSUE_AGE = ?, MAX_TOT_POL_UNITS = ?, MAX_INCREASE_UNITS = ?, CHG_PER_UNIT_INCR = ?, FLAT_DOLLAR_AMT = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND MAX_INCR_ISSUE_AGE = ?  AND MAX_TOT_POL_UNITS = ?  AND MAX_INCREASE_UNITS = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T037E ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND MAX_INCR_ISSUE_AGE = ?  AND MAX_TOT_POL_UNITS = ?  AND MAX_INCREASE_UNITS = ? ");
		return sb.toString();
	}

}
/*------------End  T037ETableDescp.java-----------*/
