/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T049X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T049XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  SEQUENCE_NUMBER,  ERROR_IND,  TABLE_TYPE,  SELECT_PERIOD,  START_AGE,  END_AGE,  MORT_RATE_DEF_IND   FROM ";

	public void initialize() {
		setRowClass(T049XRow.class);
		setTableName("T049X");
		setTableId("049");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/architectureCommonTables/049.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/049.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSequenceNumber","setSequenceNumber","SEQUENCE_NUMBER,3,3,3,0,true|,0,INTEGER,0,null,null,null,help/architectureCommonTables/049.htm#SEQUENCE_NUMBER"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getErrorInd","setErrorInd","ERROR_IND,1,4,1,0,false|,0,CHAR,4,null,null,null,help/architectureCommonTables/049.htm#T049X"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableType","setTableType","TABLE_TYPE,1,5,3,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/049.htm#TABLE_TYPE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSelectPeriod","setSelectPeriod","SELECT_PERIOD,3,6,3,0,false|,0,INTEGER,0,null,null,null,help/architectureCommonTables/049.htm#SELECT_PERIOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStartAge","setStartAge","START_AGE,3,7,3,0,false|,0,INTEGER,0,null,null,null,help/architectureCommonTables/049.htm#START_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEndAge","setEndAge","END_AGE,3,8,3,0,false|,0,INTEGER,0,null,null,null,help/architectureCommonTables/049.htm#END_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMortRateDefInd","setMortRateDefInd","MORT_RATE_DEF_IND,1,9,1,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/049.htm#MORT_RATE_DEF_IND"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T049X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(SEQUENCE_NUMBER)  >= ?  ) ";
					else 
						pagingWhere = ".T049X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(SEQUENCE_NUMBER)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T049X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(SEQUENCE_NUMBER)  >= ?  ) ";
					else 
						pagingWhere = ".T049X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(SEQUENCE_NUMBER)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , SEQUENCE_NUMBER"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T049X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(SEQUENCE_NUMBER)  < ?  ) ";
				else 
					pagingWhere = ".T049X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(SEQUENCE_NUMBER)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , SEQUENCE_NUMBER DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T049X ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, SEQUENCE_NUMBER, ERROR_IND, TABLE_TYPE, SELECT_PERIOD, START_AGE, END_AGE, MORT_RATE_DEF_IND )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T049X ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, SEQUENCE_NUMBER = ?, ERROR_IND = ?, TABLE_TYPE = ?, SELECT_PERIOD = ?, START_AGE = ?, END_AGE = ?, MORT_RATE_DEF_IND = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND SEQUENCE_NUMBER = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T049X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND SEQUENCE_NUMBER = ? ");
		return sb.toString();
	}

}
/*------------End  T049XTableDescp.java-----------*/
