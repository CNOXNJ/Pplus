/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T027E*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T027EDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  FUND_VALUE_BASE,  BASE_MNY_INT_RT   FROM ";

	public void initialize() {
		setRowClass(T027ERow.class);
		setTableName("T027E");
		setTableId("027");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/027.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/027.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundValueBase","setFundValueBase","FUND_VALUE_BASE,3,3,11,2,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/027.htm#FUND_VALUE_BASE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBaseMnyIntRt","setBaseMnyIntRt","BASE_MNY_INT_RT,3,4,5,3,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/027.htm#BASE_MNY_INT_RT"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T027E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET >= ?  ) ";
					else 
						pagingWhere = ".T027E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T027E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET >= ?  ) ";
					else 
						pagingWhere = ".T027E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T027E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET < ?  ) ";
				else 
					pagingWhere = ".T027E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T027E ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, FUND_VALUE_BASE, BASE_MNY_INT_RT )");
		sb.append(" VALUES (?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T027E ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, FUND_VALUE_BASE = ?, BASE_MNY_INT_RT = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T027E ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ? ");
		return sb.toString();
	}

}
/*------------End  T027ETableDescp.java-----------*/
