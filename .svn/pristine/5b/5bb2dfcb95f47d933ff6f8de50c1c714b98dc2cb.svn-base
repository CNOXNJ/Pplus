/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T040X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T040XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  FUND_NUMBER,  EFFECTIVE_DATE,  MEMO_CODE,  MIN_REMAIN_BAL,  MIN_PERCENT_REMAIN,  MIN_REMAIN_UNITS,  EXCL_TXFR_FROM_IND   FROM ";

	public void initialize() {
		setRowClass(T040XRow.class);
		setTableName("T040X");
		setTableId("040");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|A,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/040.htm#COMPANY_CODE|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/040.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|A,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/040.htm#PRODUCT_PREFIX|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/040.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|A,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/040.htm#TABLE_SUBSET|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/040.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber","setFundNumber","FUND_NUMBER,3,4,8,0,true|A,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/040.htm#FUND_NUMBER|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/040.htm#FUND_NUMBER"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,5,10,0,true|A,0,DATE,0,null,null,null,help/universalLifeBusinessRules/040.htm#EFFECTIVE_DATE|U,0,DATE,0,null,null,null,help/universalLifeBusinessRules/040.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,6,2,0,true|A,0,CHAR,4,null,null,null,help/universalLifeBusinessRules/040.htm#MEMO_CODE|U,0,CHAR,4,null,null,null,help/universalLifeBusinessRules/040.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinRemainBal","setMinRemainBal","MIN_REMAIN_BAL,3,7,11,2,false|A,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/040.htm#MIN_REMAIN_BAL|U,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/040.htm#MIN_REMAIN_BAL"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinPercentRemain","setMinPercentRemain","MIN_PERCENT_REMAIN,3,8,5,2,false|A,0,DOUBLE,2,null,null,null,help/universalLifeBusinessRules/040.htm#MIN_PERCENT_REMAIN|U,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/040.htm#MIN_PERCENT_REMAIN"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinRemainUnits","setMinRemainUnits","MIN_REMAIN_UNITS,3,9,11,4,false|A,0,DOUBLE,2,null,null,null,help/payoutBusinessRules/040.htm#MIN_REMAIN_UNITS|U,0,DOUBLE,2,null,null,null,help/payoutBusinessRules/040.htm#MIN_REMAIN_UNITS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getExclTxfrFromInd","setExclTxfrFromInd","EXCL_TXFR_FROM_IND,1,10,1,0,false|A,0,CHAR,2,null,null,null,help/payoutBusinessRules/040.htm#EXCL_TXFR_FROM_IND|U,0,CHAR,2,null,null,null,help/payoutBusinessRules/040.htm#EXCL_TXFR_FROM_IND"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T040X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".T040X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T040X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".T040X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , FUND_NUMBER , EFFECTIVE_DATE , MEMO_CODE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T040X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE < ?  ) ";
				else 
					pagingWhere = ".T040X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , FUND_NUMBER DESC  , EFFECTIVE_DATE DESC  , MEMO_CODE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T040X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, FUND_NUMBER, EFFECTIVE_DATE, MEMO_CODE, MIN_REMAIN_BAL, MIN_PERCENT_REMAIN, MIN_REMAIN_UNITS, EXCL_TXFR_FROM_IND )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T040X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, FUND_NUMBER = ?, EFFECTIVE_DATE = ?, MEMO_CODE = ?, MIN_REMAIN_BAL = ?, MIN_PERCENT_REMAIN = ?, MIN_REMAIN_UNITS = ?, EXCL_TXFR_FROM_IND = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND FUND_NUMBER = ?  AND EFFECTIVE_DATE = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T040X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND FUND_NUMBER = ?  AND EFFECTIVE_DATE = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

}
/*------------End  T040XTableDescp.java-----------*/
