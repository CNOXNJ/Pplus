/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TT79T*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class TT79TDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  LOB,  MEMO_CODE,  SOURCE_CODE,  STATE,  BILL_OPTION_CODE,  BILLING_FREQUENCY,  TOLERANCE_RULE,  UNDER_AMOUNT,  UNDER_PERCENT,  OVER_AMOUNT,  OVER_PERCENT,  OVERAGE_PROC_RULE,  OMB_PYMT_TOLERANCE,  OMB_RFND_TOLERANCE   FROM ";

	public void initialize() {
		setRowClass(TT79TRow.class);
		setTableName("TT79T");
		setTableId("T79");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/traditionLifeBusinessRules/tt79.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/traditionLifeBusinessRules/tt79.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/traditionLifeBusinessRules/tt79.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLob","setLob","LOB,1,4,3,0,true|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt79.htm#LOB"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,5,2,0,true|,0,CHAR,4,null,null,null,help/traditionLifeBusinessRules/tt79.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSourceCode","setSourceCode","SOURCE_CODE,1,6,2,0,true|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt79.htm#SOURCE_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getState","setState","STATE,1,7,3,0,true|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt79.htm#STATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBillOptionCode","setBillOptionCode","BILL_OPTION_CODE,1,8,1,0,true|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt79.htm#BILL_OPTION_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBillingFrequency","setBillingFrequency","BILLING_FREQUENCY,1,9,2,0,true|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt79.htm#BILLING_FREQUENCY"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getToleranceRule","setToleranceRule","TOLERANCE_RULE,1,10,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt79.htm#TOLERANCE_RULE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUnderAmount","setUnderAmount","UNDER_AMOUNT,3,11,6,2,false|,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/tt79.htm#UNDER_AMOUNT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUnderPercent","setUnderPercent","UNDER_PERCENT,3,12,5,2,false|,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/tt79.htm#UNDER_PERCENT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOverAmount","setOverAmount","OVER_AMOUNT,3,13,6,2,false|,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/tt79.htm#OVER_AMOUNT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOverPercent","setOverPercent","OVER_PERCENT,3,14,5,2,false|,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/tt79.htm#OVER_PERCENT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOverageProcRule","setOverageProcRule","OVERAGE_PROC_RULE,1,15,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt79.htm#OVERAGE_PROC_RULE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOmbPymtTolerance","setOmbPymtTolerance","OMB_PYMT_TOLERANCE,3,16,6,2,false|,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/tt79.htm#OMB_PYMT_TOLERANCE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOmbRfndTolerance","setOmbRfndTolerance","OMB_RFND_TOLERANCE,3,17,6,2,false|,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/tt79.htm#OMB_RFND_TOLERANCE"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TT79T WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LOB CONCAT  MEMO_CODE CONCAT  SOURCE_CODE CONCAT  STATE CONCAT  BILL_OPTION_CODE CONCAT  BILLING_FREQUENCY >= ?  ) ";
					else 
						pagingWhere = ".TT79T WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LOB CONCAT  MEMO_CODE CONCAT  SOURCE_CODE CONCAT  STATE CONCAT  BILL_OPTION_CODE CONCAT  BILLING_FREQUENCY > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TT79T WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LOB CONCAT  MEMO_CODE CONCAT  SOURCE_CODE CONCAT  STATE CONCAT  BILL_OPTION_CODE CONCAT  BILLING_FREQUENCY >= ?  ) ";
					else 
						pagingWhere = ".TT79T WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LOB CONCAT  MEMO_CODE CONCAT  SOURCE_CODE CONCAT  STATE CONCAT  BILL_OPTION_CODE CONCAT  BILLING_FREQUENCY > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE , LOB , MEMO_CODE , SOURCE_CODE , STATE , BILL_OPTION_CODE , BILLING_FREQUENCY"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TT79T WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LOB CONCAT  MEMO_CODE CONCAT  SOURCE_CODE CONCAT  STATE CONCAT  BILL_OPTION_CODE CONCAT  BILLING_FREQUENCY < ?  ) ";
				else 
					pagingWhere = ".TT79T WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LOB CONCAT  MEMO_CODE CONCAT  SOURCE_CODE CONCAT  STATE CONCAT  BILL_OPTION_CODE CONCAT  BILLING_FREQUENCY < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , LOB DESC  , MEMO_CODE DESC  , SOURCE_CODE DESC  , STATE DESC  , BILL_OPTION_CODE DESC  , BILLING_FREQUENCY DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TT79T ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, LOB, MEMO_CODE, SOURCE_CODE, STATE, BILL_OPTION_CODE, BILLING_FREQUENCY, TOLERANCE_RULE, UNDER_AMOUNT, UNDER_PERCENT, OVER_AMOUNT, OVER_PERCENT, OVERAGE_PROC_RULE, OMB_PYMT_TOLERANCE, OMB_RFND_TOLERANCE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TT79T ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, LOB = ?, MEMO_CODE = ?, SOURCE_CODE = ?, STATE = ?, BILL_OPTION_CODE = ?, BILLING_FREQUENCY = ?, TOLERANCE_RULE = ?, UNDER_AMOUNT = ?, UNDER_PERCENT = ?, OVER_AMOUNT = ?, OVER_PERCENT = ?, OVERAGE_PROC_RULE = ?, OMB_PYMT_TOLERANCE = ?, OMB_RFND_TOLERANCE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND LOB = ?  AND MEMO_CODE = ?  AND SOURCE_CODE = ?  AND STATE = ?  AND BILL_OPTION_CODE = ?  AND BILLING_FREQUENCY = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TT79T ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND LOB = ?  AND MEMO_CODE = ?  AND SOURCE_CODE = ?  AND STATE = ?  AND BILL_OPTION_CODE = ?  AND BILLING_FREQUENCY = ? ");
		return sb.toString();
	}

}
/*------------End  TT79TTableDescp.java-----------*/
