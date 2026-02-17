/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T010X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T010XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  STATUTORY_CODE,  STATE_CODE,  LINE_OF_BUSINESS,  EFFECTIVE_DATE,  MEMO_CODE,  FUND_NUMBER,  TERMINATION_DATE   FROM ";

	public void initialize() {
		setRowClass(T010XRow.class);
		setTableName("T010X");
		setTableId("010");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|A,0,CHAR,1,null,null,null,help/annuityBusinessRules/a10.htm#COMPANY_CODE|U,0,CHAR,1,null,null,null,help/annuityBusinessRules/a10.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|A,0,CHAR,1,null,null,null,help/annuityBusinessRules/a10.htm#PRODUCT_PREFIX|U,0,CHAR,1,null,null,null,help/annuityBusinessRules/a10.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|A,0,CHAR,1,null,null,null,help/annuityBusinessRules/a10.htm#TABLE_SUBSET|U,0,CHAR,1,null,null,null,help/annuityBusinessRules/a10.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStatutoryCode","setStatutoryCode","STATUTORY_CODE,1,4,3,0,true|A,0,CHAR,0,null,null,null,help/annuityBusinessRules/a10.htm#STATUTORY_CODE|U,0,CHAR,0,null,null,null,help/annuityBusinessRules/a10.htm#STATUTORY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateCode","setStateCode","STATE_CODE,1,5,3,0,true|A,0,CHAR,0,null,null,null,help/payoutBusinessRules/010.htm#STATE_CODE|U,0,CHAR,0,null,null,null,help/payoutBusinessRules/010.htm#STATE_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLineOfBusiness","setLineOfBusiness","LINE_OF_BUSINESS,1,6,3,0,true|A,0,CHAR,0,null,null,null,help/annuityBusinessRules/a10.htm#LINE_OF_BUSINESS|U,0,CHAR,0,null,null,null,help/annuityBusinessRules/a10.htm#LINE_OF_BUSINESS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,7,10,0,true|A,0,DATE,0,null,null,null,help/annuityBusinessRules/a10.htm#EFFECTIVE_DATE|U,0,DATE,0,null,null,null,help/annuityBusinessRules/a10.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,8,2,0,true|A,0,CHAR,0,null,null,null,help/annuityBusinessRules/a10.htm#MEMO_CODE|U,0,CHAR,2,null,null,null,help/annuityBusinessRules/a10.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber","setFundNumber","FUND_NUMBER,3,9,8,0,true|A,0,CHAR,0,null,null,null,help/payoutBusinessRules/010.htm#FUND_NUMBER|U,0,CHAR,0,null,null,null,help/payoutBusinessRules/010.htm#FUND_NUMBER"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTerminationDate","setTerminationDate","TERMINATION_DATE,91,10,10,0,false|A,0,DATE,0,null,null,null,help/payoutBusinessRules/010.htm#TERMINATION_DATE|U,0,DATE,0,null,null,null,help/payoutBusinessRules/010.htm#TERMINATION_DATE"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T010X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  LINE_OF_BUSINESS CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE CONCAT  CHAR(FUND_NUMBER)  >= ?  ) ";
					else 
						pagingWhere = ".T010X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  LINE_OF_BUSINESS CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE CONCAT  CHAR(FUND_NUMBER)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T010X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  LINE_OF_BUSINESS CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE CONCAT  CHAR(FUND_NUMBER)  >= ?  ) ";
					else 
						pagingWhere = ".T010X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  LINE_OF_BUSINESS CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE CONCAT  CHAR(FUND_NUMBER)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , STATUTORY_CODE , STATE_CODE , LINE_OF_BUSINESS , EFFECTIVE_DATE , MEMO_CODE , FUND_NUMBER"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T010X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  LINE_OF_BUSINESS CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE CONCAT  CHAR(FUND_NUMBER)  < ?  ) ";
				else 
					pagingWhere = ".T010X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  LINE_OF_BUSINESS CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE CONCAT  CHAR(FUND_NUMBER)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , STATUTORY_CODE DESC  , STATE_CODE DESC  , LINE_OF_BUSINESS DESC  , EFFECTIVE_DATE DESC  , MEMO_CODE DESC  , FUND_NUMBER DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T010X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, STATUTORY_CODE, STATE_CODE, LINE_OF_BUSINESS, EFFECTIVE_DATE, MEMO_CODE, FUND_NUMBER, TERMINATION_DATE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T010X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, STATUTORY_CODE = ?, STATE_CODE = ?, LINE_OF_BUSINESS = ?, EFFECTIVE_DATE = ?, MEMO_CODE = ?, FUND_NUMBER = ?, TERMINATION_DATE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND STATUTORY_CODE = ?  AND STATE_CODE = ?  AND LINE_OF_BUSINESS = ?  AND EFFECTIVE_DATE = ?  AND MEMO_CODE = ?  AND FUND_NUMBER = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T010X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND STATUTORY_CODE = ?  AND STATE_CODE = ?  AND LINE_OF_BUSINESS = ?  AND EFFECTIVE_DATE = ?  AND MEMO_CODE = ?  AND FUND_NUMBER = ? ");
		return sb.toString();
	}

}
/*------------End  T010XTableDescp.java-----------*/
