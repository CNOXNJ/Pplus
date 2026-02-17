/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TA22F*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class TA22FDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  TRANSACTION_CODE,  PAYMENT_MODE,  PAYMENT_METHOD,  CUM_PREM_TO_DT,  MAX_TRX_FEE_TO_DT,  MEMO_CODE,  TRX_FEE_AMT,  TRX_FEE_PCT   FROM ";

	public void initialize() {
		setRowClass(TA22FRow.class);
		setTableName("TA22F");
		setTableId("A22");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/annuityBusinessRules/a22.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/annuityBusinessRules/a22.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/annuityBusinessRules/a22.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTransactionCode","setTransactionCode","TRANSACTION_CODE,1,4,4,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a22.htm#TRANSACTION_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPaymentMode","setPaymentMode","PAYMENT_MODE,3,5,2,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a22.htm#PAYMENT_MODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPaymentMethod","setPaymentMethod","PAYMENT_METHOD,1,6,1,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/a22.htm#PAYMENT_METHOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCumPremToDt","setCumPremToDt","CUM_PREM_TO_DT,3,7,11,2,true|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a22.htm#CUM_PREM_TO_DT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxTrxFeeToDt","setMaxTrxFeeToDt","MAX_TRX_FEE_TO_DT,3,8,11,2,true|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a22.htm#MAX_TRX_FEE_TO_DT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,9,2,0,true|,0,CHAR,4,null,null,null,help/annuityBusinessRules/a22.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTrxFeeAmt","setTrxFeeAmt","TRX_FEE_AMT,3,10,7,2,false|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a22.htm#TRX_FEE_AMT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTrxFeePct","setTrxFeePct","TRX_FEE_PCT,3,11,6,3,false|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a22.htm#TRX_FEE_PCT"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TA22F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  TRANSACTION_CODE CONCAT  CHAR(PAYMENT_MODE)  CONCAT  PAYMENT_METHOD CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(MAX_TRX_FEE_TO_DT)  CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".TA22F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  TRANSACTION_CODE CONCAT  CHAR(PAYMENT_MODE)  CONCAT  PAYMENT_METHOD CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(MAX_TRX_FEE_TO_DT)  CONCAT  MEMO_CODE > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TA22F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  TRANSACTION_CODE CONCAT  CHAR(PAYMENT_MODE)  CONCAT  PAYMENT_METHOD CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(MAX_TRX_FEE_TO_DT)  CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".TA22F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  TRANSACTION_CODE CONCAT  CHAR(PAYMENT_MODE)  CONCAT  PAYMENT_METHOD CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(MAX_TRX_FEE_TO_DT)  CONCAT  MEMO_CODE > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE , TRANSACTION_CODE , PAYMENT_MODE , PAYMENT_METHOD , CUM_PREM_TO_DT , MAX_TRX_FEE_TO_DT , MEMO_CODE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TA22F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  TRANSACTION_CODE CONCAT  CHAR(PAYMENT_MODE)  CONCAT  PAYMENT_METHOD CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(MAX_TRX_FEE_TO_DT)  CONCAT  MEMO_CODE < ?  ) ";
				else 
					pagingWhere = ".TA22F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  TRANSACTION_CODE CONCAT  CHAR(PAYMENT_MODE)  CONCAT  PAYMENT_METHOD CONCAT  CHAR(CUM_PREM_TO_DT)  CONCAT  CHAR(MAX_TRX_FEE_TO_DT)  CONCAT  MEMO_CODE < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , TRANSACTION_CODE DESC  , PAYMENT_MODE DESC  , PAYMENT_METHOD DESC  , CUM_PREM_TO_DT DESC  , MAX_TRX_FEE_TO_DT DESC  , MEMO_CODE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TA22F ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, TRANSACTION_CODE, PAYMENT_MODE, PAYMENT_METHOD, CUM_PREM_TO_DT, MAX_TRX_FEE_TO_DT, MEMO_CODE, TRX_FEE_AMT, TRX_FEE_PCT )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TA22F ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, TRANSACTION_CODE = ?, PAYMENT_MODE = ?, PAYMENT_METHOD = ?, CUM_PREM_TO_DT = ?, MAX_TRX_FEE_TO_DT = ?, MEMO_CODE = ?, TRX_FEE_AMT = ?, TRX_FEE_PCT = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND TRANSACTION_CODE = ?  AND PAYMENT_MODE = ?  AND PAYMENT_METHOD = ?  AND CUM_PREM_TO_DT = ?  AND MAX_TRX_FEE_TO_DT = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TA22F ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND TRANSACTION_CODE = ?  AND PAYMENT_MODE = ?  AND PAYMENT_METHOD = ?  AND CUM_PREM_TO_DT = ?  AND MAX_TRX_FEE_TO_DT = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

}
/*------------End  TA22FTableDescp.java-----------*/
