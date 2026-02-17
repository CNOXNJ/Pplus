/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TAB6F*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class TAB6FDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  STATUTORY_CODE,  STATE_CODE,  AREA_CODE,  TRANSACTION_CODE,  LOB_CODE,  DURATION,  MEMO_CODE,  EFFECTIVE_DATE,  TAX_METHOD,  STATE_TAX_RATE,  AREA_TAX_RATE   FROM ";

	public void initialize() {
		setRowClass(TAB6FRow.class);
		setTableName("TAB6F");
		setTableId("AB6");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/annuityBusinessRules/ab6.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/annuityBusinessRules/ab6.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStatutoryCode","setStatutoryCode","STATUTORY_CODE,1,3,3,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab6.htm#STATUTORY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateCode","setStateCode","STATE_CODE,1,4,3,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab6.htm#STATE_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAreaCode","setAreaCode","AREA_CODE,1,5,6,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab6.htm#AREA_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTransactionCode","setTransactionCode","TRANSACTION_CODE,1,6,4,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab6.htm#TRANSACTION_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLobCode","setLobCode","LOB_CODE,1,7,3,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab6.htm#LOB_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDuration","setDuration","DURATION,3,8,2,0,true|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/ab6.htm#DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,9,2,0,true|,0,CHAR,4,null,null,null,help/annuityBusinessRules/ab6.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,10,10,0,true|,0,DATE,0,null,null,null,help/annuityBusinessRules/ab6.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTaxMethod","setTaxMethod","TAX_METHOD,1,11,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab6.htm#TAX_METHOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateTaxRate","setStateTaxRate","STATE_TAX_RATE,3,12,5,3,false|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/ab6.htm#STATE_TAX_RATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAreaTaxRate","setAreaTaxRate","AREA_TAX_RATE,3,13,5,3,false|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/ab6.htm#AREA_TAX_RATE"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TAB6F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  AREA_CODE CONCAT  TRANSACTION_CODE CONCAT  LOB_CODE CONCAT  CHAR(DURATION)  CONCAT  MEMO_CODE CONCAT  CHAR(EFFECTIVE_DATE)  >= ?  ) ";
					else 
						pagingWhere = ".TAB6F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  AREA_CODE CONCAT  TRANSACTION_CODE CONCAT  LOB_CODE CONCAT  CHAR(DURATION)  CONCAT  MEMO_CODE CONCAT  CHAR(EFFECTIVE_DATE)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TAB6F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  AREA_CODE CONCAT  TRANSACTION_CODE CONCAT  LOB_CODE CONCAT  CHAR(DURATION)  CONCAT  MEMO_CODE CONCAT  CHAR(EFFECTIVE_DATE)  >= ?  ) ";
					else 
						pagingWhere = ".TAB6F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  AREA_CODE CONCAT  TRANSACTION_CODE CONCAT  LOB_CODE CONCAT  CHAR(DURATION)  CONCAT  MEMO_CODE CONCAT  CHAR(EFFECTIVE_DATE)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , STATUTORY_CODE , STATE_CODE , AREA_CODE , TRANSACTION_CODE , LOB_CODE , DURATION , MEMO_CODE , EFFECTIVE_DATE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TAB6F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  AREA_CODE CONCAT  TRANSACTION_CODE CONCAT  LOB_CODE CONCAT  CHAR(DURATION)  CONCAT  MEMO_CODE CONCAT  CHAR(EFFECTIVE_DATE)  < ?  ) ";
				else 
					pagingWhere = ".TAB6F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  AREA_CODE CONCAT  TRANSACTION_CODE CONCAT  LOB_CODE CONCAT  CHAR(DURATION)  CONCAT  MEMO_CODE CONCAT  CHAR(EFFECTIVE_DATE)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , STATUTORY_CODE DESC  , STATE_CODE DESC  , AREA_CODE DESC  , TRANSACTION_CODE DESC  , LOB_CODE DESC  , DURATION DESC  , MEMO_CODE DESC  , EFFECTIVE_DATE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TAB6F ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, STATUTORY_CODE, STATE_CODE, AREA_CODE, TRANSACTION_CODE, LOB_CODE, DURATION, MEMO_CODE, EFFECTIVE_DATE, TAX_METHOD, STATE_TAX_RATE, AREA_TAX_RATE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TAB6F ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, STATUTORY_CODE = ?, STATE_CODE = ?, AREA_CODE = ?, TRANSACTION_CODE = ?, LOB_CODE = ?, DURATION = ?, MEMO_CODE = ?, EFFECTIVE_DATE = ?, TAX_METHOD = ?, STATE_TAX_RATE = ?, AREA_TAX_RATE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND STATUTORY_CODE = ?  AND STATE_CODE = ?  AND AREA_CODE = ?  AND TRANSACTION_CODE = ?  AND LOB_CODE = ?  AND DURATION = ?  AND MEMO_CODE = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TAB6F ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND STATUTORY_CODE = ?  AND STATE_CODE = ?  AND AREA_CODE = ?  AND TRANSACTION_CODE = ?  AND LOB_CODE = ?  AND DURATION = ?  AND MEMO_CODE = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

}
/*------------End  TAB6FTableDescp.java-----------*/
