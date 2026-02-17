/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T055X1*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T055X1Descriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  FACTOR_TABLE_NO,  FACTOR_RECORD_NO,  FACTOR_POLICY_YEAR,  NO_LIVING,  V_SUPER_T,  LN_V_SUPER_T,  D_SUB_X,  N_SUB_X,  PRESENT_VALUE_I,  M_SUB_X,  M_PRIME_SUB_X   FROM ";

	public void initialize() {
		setRowClass(T055X1Row.class);
		setTableName("T055X1");
		setTableId("55X");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/architectureCommonTables/055.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFactorTableNo","setFactorTableNo","FACTOR_TABLE_NO,1,2,16,0,true|,0,CHAR,1,null,null,null,help/architectureCommonTables/055.htm#FACTOR_TABLE_NO"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFactorRecordNo","setFactorRecordNo","FACTOR_RECORD_NO,5,3,5,0,true|,0,INTEGER,1,null,null,null,help/architectureCommonTables/055.htm#FACTOR_RECORD_NO"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFactorPolicyYear","setFactorPolicyYear","FACTOR_POLICY_YEAR,1,4,3,0,true|,0,CHAR,1,null,null,null,help/architectureCommonTables/055.htm#FACTOR_POLICY_YEAR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getNoLiving","setNoLiving","NO_LIVING,3,5,17,8,false|,0,DOUBLE,2,null,null,null,help/architectureCommonTables/055.htm#NO_LIVING"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVSuperT","setVSuperT","V_SUPER_T,3,6,10,8,false|,0,DOUBLE,1,null,null,null,help/architectureCommonTables/055.htm#V_SUPER_T"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLnVSuperT","setLnVSuperT","LN_V_SUPER_T,3,7,13,11,false|,0,DOUBLE,1,null,null,null,help/architectureCommonTables/055.htm#LN_V_SUPER_T"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDSubX","setDSubX","D_SUB_X,3,8,17,8,false|,0,DOUBLE,1,null,null,null,help/architectureCommonTables/055.htm#D_SUB_X"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getNSubX","setNSubX","N_SUB_X,3,9,17,8,false|,0,DOUBLE,1,null,null,null,help/architectureCommonTables/055.htm#N_SUB_X"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPresentValueI","setPresentValueI","PRESENT_VALUE_I,3,10,10,8,false|,0,DOUBLE,1,null,null,null,help/architectureCommonTables/055.htm#PRESENT_VALUE_I"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMSubX","setMSubX","M_SUB_X,3,11,17,8,false|,0,DOUBLE,1,null,null,null,help/architectureCommonTables/055.htm#M_SUB_X"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMPrimeSubX","setMPrimeSubX","M_PRIME_SUB_X,3,12,17,8,false|,0,DOUBLE,1,null,null,null,help/architectureCommonTables/055.htm#M_PRIME_SUB_X"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T055X1 WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  FACTOR_TABLE_NO CONCAT  CHAR(FACTOR_RECORD_NO)  CONCAT  FACTOR_POLICY_YEAR >= ?  ) ";
					else 
						pagingWhere = ".T055X1 WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  FACTOR_TABLE_NO CONCAT  CHAR(FACTOR_RECORD_NO)  CONCAT  FACTOR_POLICY_YEAR > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T055X1 WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  FACTOR_TABLE_NO CONCAT  CHAR(FACTOR_RECORD_NO)  CONCAT  FACTOR_POLICY_YEAR >= ?  ) ";
					else 
						pagingWhere = ".T055X1 WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  FACTOR_TABLE_NO CONCAT  CHAR(FACTOR_RECORD_NO)  CONCAT  FACTOR_POLICY_YEAR > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , FACTOR_TABLE_NO , FACTOR_RECORD_NO , FACTOR_POLICY_YEAR"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T055X1 WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  FACTOR_TABLE_NO CONCAT  CHAR(FACTOR_RECORD_NO)  CONCAT  FACTOR_POLICY_YEAR < ?  ) ";
				else 
					pagingWhere = ".T055X1 WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  FACTOR_TABLE_NO CONCAT  CHAR(FACTOR_RECORD_NO)  CONCAT  FACTOR_POLICY_YEAR < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , FACTOR_TABLE_NO DESC  , FACTOR_RECORD_NO DESC  , FACTOR_POLICY_YEAR DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T055X1 ( ");
		sb.append("COMPANY_CODE, FACTOR_TABLE_NO, FACTOR_RECORD_NO, FACTOR_POLICY_YEAR, NO_LIVING, V_SUPER_T, LN_V_SUPER_T, D_SUB_X, N_SUB_X, PRESENT_VALUE_I, M_SUB_X, M_PRIME_SUB_X )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T055X1 ");
		sb.append(" SET COMPANY_CODE = ?, FACTOR_TABLE_NO = ?, FACTOR_RECORD_NO = ?, FACTOR_POLICY_YEAR = ?, NO_LIVING = ?, V_SUPER_T = ?, LN_V_SUPER_T = ?, D_SUB_X = ?, N_SUB_X = ?, PRESENT_VALUE_I = ?, M_SUB_X = ?, M_PRIME_SUB_X = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND FACTOR_TABLE_NO = ?  AND FACTOR_RECORD_NO = ?  AND FACTOR_POLICY_YEAR = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T055X1 ");
		sb.append(" WHERE COMPANY_CODE = ?  AND FACTOR_TABLE_NO = ?  AND FACTOR_RECORD_NO = ?  AND FACTOR_POLICY_YEAR = ? ");
		return sb.toString();
	}

}
/*------------End  T055X1TableDescp.java-----------*/
