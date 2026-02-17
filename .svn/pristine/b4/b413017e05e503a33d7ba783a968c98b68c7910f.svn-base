/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TAB1F*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class TAB1FDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  TRX_CODE,  FUND_NUMBER,  EFFECTIVE_DATE,  POL_YR_DURATION,  CAL_YR_DURATION,  MAX_ISSUE_AGE,  YRS_TO_MATURITY,  COMPARISON_CODE,  USER_COMP_DATA,  MEMO_CODE,  PNLTY_BASE_AMT,  PNLTY_BASE_IND,  SUR_PNLTY_METHOD,  USER_METHOD,  SUR_PNLTY_CALC_TBL,  SUR_LIMITS_TBL,  VALUE_BASE_IND,  MIN_RETURN_IND,  ADMIN_FEE_IND,  DLR_REQ_FORM_IND,  PCT_REQ_FORM_IND,  POL_GUAR_INT_TBL   FROM ";

	public void initialize() {
		setRowClass(TAB1FRow.class);
		setTableName("TAB1F");
		setTableId("AB1");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/annuityBusinessRules/ab1.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/annuityBusinessRules/ab1.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTrxCode","setTrxCode","TRX_CODE,1,3,4,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab1.htm#TRX_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber","setFundNumber","FUND_NUMBER,3,4,8,0,true|,0,CHAR,2,null,null,null,help/annuityBusinessRules/ab1.htm#FUND_NUMBER"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,5,10,0,true|,0,DATE,0,null,null,null,help/annuityBusinessRules/ab1.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPolYrDuration","setPolYrDuration","POL_YR_DURATION,3,6,3,0,true|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/ab1.htm#POL_YR_DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCalYrDuration","setCalYrDuration","CAL_YR_DURATION,3,7,3,0,true|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/ab1.htm#CAL_YR_DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxIssueAge","setMaxIssueAge","MAX_ISSUE_AGE,3,8,3,0,true|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/ab1.htm#MAX_ISSUE_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getYrsToMaturity","setYrsToMaturity","YRS_TO_MATURITY,3,9,3,0,true|,0,INTEGER,0,null,null,null,help/annuityBusinessRules/ab1.htm#YRS_TO_MATURITY"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getComparisonCode","setComparisonCode","COMPARISON_CODE,1,10,2,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab1.htm#COMPARISON_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserCompData","setUserCompData","USER_COMP_DATA,1,11,9,0,true|,0,CHAR,4,null,null,null,help/annuityBusinessRules/ab1.htm#USER_COMP_DATA"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,12,2,0,true|,0,CHAR,4,null,null,null,help/annuityBusinessRules/ab1.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPnltyBaseAmt","setPnltyBaseAmt","PNLTY_BASE_AMT,3,13,9,2,true|,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/ab1.htm#PNLTY_BASE_AMT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPnltyBaseInd","setPnltyBaseInd","PNLTY_BASE_IND,1,14,1,0,true|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab1.htm#PNLTY_BASE_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSurPnltyMethod","setSurPnltyMethod","SUR_PNLTY_METHOD,1,15,2,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab1.htm#SUR_PNLTY_METHOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUserMethod","setUserMethod","USER_METHOD,1,16,2,0,false|,0,CHAR,4,null,null,null,help/annuityBusinessRules/ab1.htm#USER_METHOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSurPnltyCalcTbl","setSurPnltyCalcTbl","SUR_PNLTY_CALC_TBL,1,17,16,0,false|,0,CHAR,0,AB2,null,null,help/annuityBusinessRules/ab1.htm#SUR_PNLTY_CALC_TBL"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSurLimitsTbl","setSurLimitsTbl","SUR_LIMITS_TBL,1,18,16,0,false|,0,CHAR,0,A33,null,null,help/annuityBusinessRules/ab1.htm#SUR_LIMITS_TBL"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getValueBaseInd","setValueBaseInd","VALUE_BASE_IND,1,19,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab1.htm#VALUE_BASE_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinReturnInd","setMinReturnInd","MIN_RETURN_IND,1,20,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab1.htm#MIN_RETURN_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdminFeeInd","setAdminFeeInd","ADMIN_FEE_IND,1,21,1,0,false|,0,CHAR,4,null,null,null,help/annuityBusinessRules/ab1.htm#USER_COMP_DATA"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDlrReqFormInd","setDlrReqFormInd","DLR_REQ_FORM_IND,1,22,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab1.htm#DLR_REQ_FORM_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPctReqFormInd","setPctReqFormInd","PCT_REQ_FORM_IND,1,23,1,0,false|,0,CHAR,0,null,null,null,help/annuityBusinessRules/ab1.htm#PCT_REQ_FORM_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPolGuarIntTbl","setPolGuarIntTbl","POL_GUAR_INT_TBL,1,24,16,0,false|,0,CHAR,2,026,null,null,help/annuityBusinessRules/ab1.htm#POL_GUAR_INT_TBL"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TAB1F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  TRX_CODE CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(POL_YR_DURATION)  CONCAT  CHAR(CAL_YR_DURATION)  CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(YRS_TO_MATURITY)  CONCAT  COMPARISON_CODE CONCAT  USER_COMP_DATA CONCAT  MEMO_CODE CONCAT  CHAR(PNLTY_BASE_AMT)  CONCAT  PNLTY_BASE_IND >= ?  ) ";
					else 
						pagingWhere = ".TAB1F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  TRX_CODE CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(POL_YR_DURATION)  CONCAT  CHAR(CAL_YR_DURATION)  CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(YRS_TO_MATURITY)  CONCAT  COMPARISON_CODE CONCAT  USER_COMP_DATA CONCAT  MEMO_CODE CONCAT  CHAR(PNLTY_BASE_AMT)  CONCAT  PNLTY_BASE_IND > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TAB1F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  TRX_CODE CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(POL_YR_DURATION)  CONCAT  CHAR(CAL_YR_DURATION)  CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(YRS_TO_MATURITY)  CONCAT  COMPARISON_CODE CONCAT  USER_COMP_DATA CONCAT  MEMO_CODE CONCAT  CHAR(PNLTY_BASE_AMT)  CONCAT  PNLTY_BASE_IND >= ?  ) ";
					else 
						pagingWhere = ".TAB1F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  TRX_CODE CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(POL_YR_DURATION)  CONCAT  CHAR(CAL_YR_DURATION)  CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(YRS_TO_MATURITY)  CONCAT  COMPARISON_CODE CONCAT  USER_COMP_DATA CONCAT  MEMO_CODE CONCAT  CHAR(PNLTY_BASE_AMT)  CONCAT  PNLTY_BASE_IND > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , TRX_CODE , FUND_NUMBER , EFFECTIVE_DATE , POL_YR_DURATION , CAL_YR_DURATION , MAX_ISSUE_AGE , YRS_TO_MATURITY , COMPARISON_CODE , USER_COMP_DATA , MEMO_CODE , PNLTY_BASE_AMT , PNLTY_BASE_IND"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TAB1F WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  TRX_CODE CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(POL_YR_DURATION)  CONCAT  CHAR(CAL_YR_DURATION)  CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(YRS_TO_MATURITY)  CONCAT  COMPARISON_CODE CONCAT  USER_COMP_DATA CONCAT  MEMO_CODE CONCAT  CHAR(PNLTY_BASE_AMT)  CONCAT  PNLTY_BASE_IND < ?  ) ";
				else 
					pagingWhere = ".TAB1F WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  TRX_CODE CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(POL_YR_DURATION)  CONCAT  CHAR(CAL_YR_DURATION)  CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(YRS_TO_MATURITY)  CONCAT  COMPARISON_CODE CONCAT  USER_COMP_DATA CONCAT  MEMO_CODE CONCAT  CHAR(PNLTY_BASE_AMT)  CONCAT  PNLTY_BASE_IND < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , TRX_CODE DESC  , FUND_NUMBER DESC  , EFFECTIVE_DATE DESC  , POL_YR_DURATION DESC  , CAL_YR_DURATION DESC  , MAX_ISSUE_AGE DESC  , YRS_TO_MATURITY DESC  , COMPARISON_CODE DESC  , USER_COMP_DATA DESC  , MEMO_CODE DESC  , PNLTY_BASE_AMT DESC  , PNLTY_BASE_IND DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TAB1F ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, TRX_CODE, FUND_NUMBER, EFFECTIVE_DATE, POL_YR_DURATION, CAL_YR_DURATION, MAX_ISSUE_AGE, YRS_TO_MATURITY, COMPARISON_CODE, USER_COMP_DATA, MEMO_CODE, PNLTY_BASE_AMT, PNLTY_BASE_IND, SUR_PNLTY_METHOD, USER_METHOD, SUR_PNLTY_CALC_TBL, SUR_LIMITS_TBL, VALUE_BASE_IND, MIN_RETURN_IND, ADMIN_FEE_IND, DLR_REQ_FORM_IND, PCT_REQ_FORM_IND, POL_GUAR_INT_TBL )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TAB1F ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, TRX_CODE = ?, FUND_NUMBER = ?, EFFECTIVE_DATE = ?, POL_YR_DURATION = ?, CAL_YR_DURATION = ?, MAX_ISSUE_AGE = ?, YRS_TO_MATURITY = ?, COMPARISON_CODE = ?, USER_COMP_DATA = ?, MEMO_CODE = ?, PNLTY_BASE_AMT = ?, PNLTY_BASE_IND = ?, SUR_PNLTY_METHOD = ?, USER_METHOD = ?, SUR_PNLTY_CALC_TBL = ?, SUR_LIMITS_TBL = ?, VALUE_BASE_IND = ?, MIN_RETURN_IND = ?, ADMIN_FEE_IND = ?, DLR_REQ_FORM_IND = ?, PCT_REQ_FORM_IND = ?, POL_GUAR_INT_TBL = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND TRX_CODE = ?  AND FUND_NUMBER = ?  AND EFFECTIVE_DATE = ?  AND POL_YR_DURATION = ?  AND CAL_YR_DURATION = ?  AND MAX_ISSUE_AGE = ?  AND YRS_TO_MATURITY = ?  AND COMPARISON_CODE = ?  AND USER_COMP_DATA = ?  AND MEMO_CODE = ?  AND PNLTY_BASE_AMT = ?  AND PNLTY_BASE_IND = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TAB1F ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND TRX_CODE = ?  AND FUND_NUMBER = ?  AND EFFECTIVE_DATE = ?  AND POL_YR_DURATION = ?  AND CAL_YR_DURATION = ?  AND MAX_ISSUE_AGE = ?  AND YRS_TO_MATURITY = ?  AND COMPARISON_CODE = ?  AND USER_COMP_DATA = ?  AND MEMO_CODE = ?  AND PNLTY_BASE_AMT = ?  AND PNLTY_BASE_IND = ? ");
		return sb.toString();
	}

}
/*------------End  TAB1FTableDescp.java-----------*/
