/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T038X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T038XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  EFFECTIVE_DATE,  MEMO_CODE,  SELECTION_NUMBER,  ADV_ARR_IND,  COLL_INT_CRED_FREQ,  PRIOR_ANNIV_DAYS,  LOAN_INT_EXT_DAYS,  INT_DUE_GRACE_PRD,  RATE_CHNG_OVRRIDE,  LOAN_INT_SPEC_TBL,  COLL_INT_SPEC_TBL,  GRCE_END_PROC_IND,  STRT_DT_403B_RULE,  PRE_59_HALF_NOTICE,  LN_REPAY_METHOD,  LN_REFND_DISB_IND,  VP_EXIST_LOAN_RULE,  LN_UNDER_PAY_AMT,  LN_OVER_PAY_AMT,  LOAN_INTEREST_IND   FROM ";

	public void initialize() {
		setRowClass(T038XRow.class);
		setTableName("T038X");
		setTableId("038");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|A,0,CHAR,1,null,null,null,help/annuityBusinessRules/a38.htm#COMPANY_CODE|U,0,CHAR,1,null,null,null,help/annuityBusinessRules/a38.htm#COMPANY_CODE|T,0,CHAR,1,null,null,null,help/annuityBusinessRules/a38.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|A,0,CHAR,1,null,null,null,help/annuityBusinessRules/a38.htm#PRODUCT_PREFIX|U,0,CHAR,1,null,null,null,help/annuityBusinessRules/a38.htm#PRODUCT_PREFIX|T,0,CHAR,1,null,null,null,help/annuityBusinessRules/a38.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|A,0,CHAR,1,null,null,null,help/annuityBusinessRules/a38.htm#TABLE_SUBSET|U,0,CHAR,1,null,null,null,help/annuityBusinessRules/a38.htm#TABLE_SUBSET|T,0,CHAR,1,null,null,null,help/annuityBusinessRules/a38.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|A,0,DATE,0,null,null,null,help/annuityBusinessRules/a38.htm#EFFECTIVE_DATE|U,0,DATE,0,null,null,null,help/annuityBusinessRules/a38.htm#EFFECTIVE_DATE|T,0,DATE,0,null,null,null,help/annuityBusinessRules/a38.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,5,2,0,true|A,0,CHAR,4,null,null,null,help/annuityBusinessRules/a38.htm#MEMO_CODE|U,0,CHAR,2,null,null,null,help/annuityBusinessRules/a38.htm#MEMO_CODE|T,0,CHAR,2,null,null,null,help/annuityBusinessRules/a38.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSelectionNumber","setSelectionNumber","SELECTION_NUMBER,1,6,3,0,true|A,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt38.htm#SELECTION_NUMBER|U,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt38.htm#SELECTION_NUMBER|T,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt38.htm#SELECTION_NUMBER"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdvArrInd","setAdvArrInd","ADV_ARR_IND,1,7,3,0,false|A,0,CHAR,0,null,null,null,help/annuityBusinessRules/a38.htm#ADV_ARR_IND|U,0,CHAR,0,null,null,null,help/annuityBusinessRules/a38.htm#ADV_ARR_IND|T,0,CHAR,0,null,null,null,help/annuityBusinessRules/a38.htm#ADV_ARR_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCollIntCredFreq","setCollIntCredFreq","COLL_INT_CRED_FREQ,1,8,1,0,false|A,0,CHAR,0,null,null,null,help/annuityBusinessRules/a38.htm#COLL_INT_CRED_FREQ|U,0,CHAR,0,null,null,null,help/annuityBusinessRules/a38.htm#COLL_INT_CRED_FREQ|T,0,CHAR,2,null,null,null,help/annuityBusinessRules/a38.htm#COLL_INT_CRED_FREQ"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPriorAnnivDays","setPriorAnnivDays","PRIOR_ANNIV_DAYS,3,9,2,0,false|A,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a38.htm#PRIOR_ANNIV_DAYS|U,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a38.htm#PRIOR_ANNIV_DAYS|T,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a38.htm#PRIOR_ANNIV_DAYS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLoanIntExtDays","setLoanIntExtDays","LOAN_INT_EXT_DAYS,3,10,3,0,false|A,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a38.htm#LOAN_INT_EXT_DAYS|U,0,INTEGER,2,null,null,null,help/annuityBusinessRules/a38.htm#LOAN_INT_EXT_DAYS|T,0,INTEGER,2,null,null,null,help/annuityBusinessRules/a38.htm#LOAN_INT_EXT_DAYS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIntDueGracePrd","setIntDueGracePrd","INT_DUE_GRACE_PRD,3,11,3,0,false|A,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a38.htm#INT_DUE_GRACE_PRD|U,0,INTEGER,2,null,null,null,help/annuityBusinessRules/a38.htm#INT_DUE_GRACE_PRD|T,0,INTEGER,2,null,null,null,help/annuityBusinessRules/a38.htm#INT_DUE_GRACE_PRD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRateChngOvrride","setRateChngOvrride","RATE_CHNG_OVRRIDE,1,12,1,0,false|A,0,CHAR,0,null,null,null,help/annuityBusinessRules/a38.htm#RATE_CHNG_OVRRIDE|U,0,CHAR,0,null,null,null,help/annuityBusinessRules/a38.htm#RATE_CHNG_OVRRIDE|T,0,CHAR,0,null,null,null,help/annuityBusinessRules/a38.htm#RATE_CHNG_OVRRIDE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLoanIntSpecTbl","setLoanIntSpecTbl","LOAN_INT_SPEC_TBL,1,13,16,0,false|A,0,CHAR,0,024,1,null,help/annuityBusinessRules/a38.htm#LOAN_INT_SPEC_TBL|U,0,CHAR,0,024,1,null,help/annuityBusinessRules/a38.htm#LOAN_INT_SPEC_TBL|T,0,CHAR,0,T24,null,null,help/annuityBusinessRules/a38.htm#LOAN_INT_SPEC_TBL"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCollIntSpecTbl","setCollIntSpecTbl","COLL_INT_SPEC_TBL,1,14,16,0,false|A,0,CHAR,0,024,2,null,help/annuityBusinessRules/a38.htm#COLL_INT_SPEC_TBL|U,0,CHAR,0,024,2,null,help/annuityBusinessRules/a38.htm#COLL_INT_SPEC_TBL|T,0,CHAR,2,null,null,null,help/annuityBusinessRules/a38.htm#COLL_INT_SPEC_TBL"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getGrceEndProcInd","setGrceEndProcInd","GRCE_END_PROC_IND,1,15,1,0,false|A,0,CHAR,0,null,null,null,help/annuityBusinessRules/a38.htm#GRCE_END_PROC_IND|U,0,CHAR,2,null,null,null,help/annuityBusinessRules/a38.htm#GRCE_END_PROC_IND|T,0,CHAR,2,null,null,null,help/annuityBusinessRules/a38.htm#GRCE_END_PROC_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStrtDt403bRule","setStrtDt403bRule","STRT_DT_403B_RULE,91,16,10,0,false|A,0,DATE,0,null,null,null,help/annuityBusinessRules/a38.htm#STRT_DT_403B_RULE|U,0,DATE,2,null,null,null,help/annuityBusinessRules/a38.htm#STRT_DT_403B_RULE|T,0,DATE,2,null,null,null,help/annuityBusinessRules/a38.htm#STRT_DT_403B_RULE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPre59HalfNotice","setPre59HalfNotice","PRE_59_HALF_NOTICE,3,17,3,0,false|A,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a38.htm#PRE_59_HALF_NOTICE|U,0,INTEGER,2,null,null,null,help/annuityBusinessRules/a38.htm#PRE_59_HALF_NOTICE|T,0,INTEGER,2,null,null,null,help/annuityBusinessRules/a38.htm#PRE_59_HALF_NOTICE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLnRepayMethod","setLnRepayMethod","LN_REPAY_METHOD,1,18,4,0,false|A,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt38.htm#LN_REPAY_METHOD|U,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt38.htm#LN_REPAY_METHOD|T,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt38.htm#LN_REPAY_METHOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLnRefndDisbInd","setLnRefndDisbInd","LN_REFND_DISB_IND,1,19,1,0,false|A,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt38.htm#LN_REFND_DISB_IND|U,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt38.htm#LN_REFND_DISB_IND|T,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt38.htm#LN_REFND_DISB_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getVpExistLoanRule","setVpExistLoanRule","VP_EXIST_LOAN_RULE,1,20,1,0,false|A,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt38.htm#VP_EXIST_LOAN_RULE|U,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt38.htm#VP_EXIST_LOAN_RULE|T,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt38.htm#VP_EXIST_LOAN_RULE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLnUnderPayAmt","setLnUnderPayAmt","LN_UNDER_PAY_AMT,3,21,11,2,false|A,0,DOUBLE,2,null,null,null,help/traditionLifeBusinessRules/tt38.htm#LN_UNDER_PAY_AMT|U,0,DOUBLE,2,null,null,null,help/traditionLifeBusinessRules/tt38.htm#LN_UNDER_PAY_AMT|T,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/tt38.htm#LN_UNDER_PAY_AMT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLnOverPayAmt","setLnOverPayAmt","LN_OVER_PAY_AMT,3,22,11,2,false|A,0,DOUBLE,2,null,null,null,help/traditionLifeBusinessRules/tt38.htm#LN_OVER_PAY_AMT|U,0,DOUBLE,2,null,null,null,help/traditionLifeBusinessRules/tt38.htm#LN_OVER_PAY_AMT|T,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/tt38.htm#LN_OVER_PAY_AMT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLoanInterestInd","setLoanInterestInd","LOAN_INTEREST_IND,1,23,1,0,false|A,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt38.htm#LOAN_INTEREST_IND|U,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt38.htm#LOAN_INTEREST_IND|T,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt38.htm#LOAN_INTEREST_IND"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T038X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE CONCAT  SELECTION_NUMBER >= ?  ) ";
					else 
						pagingWhere = ".T038X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE CONCAT  SELECTION_NUMBER > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T038X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE CONCAT  SELECTION_NUMBER >= ?  ) ";
					else 
						pagingWhere = ".T038X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE CONCAT  SELECTION_NUMBER > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , EFFECTIVE_DATE , MEMO_CODE , SELECTION_NUMBER"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T038X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE CONCAT  SELECTION_NUMBER < ?  ) ";
				else 
					pagingWhere = ".T038X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  MEMO_CODE CONCAT  SELECTION_NUMBER < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , MEMO_CODE DESC  , SELECTION_NUMBER DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T038X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, EFFECTIVE_DATE, MEMO_CODE, SELECTION_NUMBER, ADV_ARR_IND, COLL_INT_CRED_FREQ, PRIOR_ANNIV_DAYS, LOAN_INT_EXT_DAYS, INT_DUE_GRACE_PRD, RATE_CHNG_OVRRIDE, LOAN_INT_SPEC_TBL, COLL_INT_SPEC_TBL, GRCE_END_PROC_IND, STRT_DT_403B_RULE, PRE_59_HALF_NOTICE, LN_REPAY_METHOD, LN_REFND_DISB_IND, VP_EXIST_LOAN_RULE, LN_UNDER_PAY_AMT, LN_OVER_PAY_AMT, LOAN_INTEREST_IND )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T038X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, MEMO_CODE = ?, SELECTION_NUMBER = ?, ADV_ARR_IND = ?, COLL_INT_CRED_FREQ = ?, PRIOR_ANNIV_DAYS = ?, LOAN_INT_EXT_DAYS = ?, INT_DUE_GRACE_PRD = ?, RATE_CHNG_OVRRIDE = ?, LOAN_INT_SPEC_TBL = ?, COLL_INT_SPEC_TBL = ?, GRCE_END_PROC_IND = ?, STRT_DT_403B_RULE = ?, PRE_59_HALF_NOTICE = ?, LN_REPAY_METHOD = ?, LN_REFND_DISB_IND = ?, VP_EXIST_LOAN_RULE = ?, LN_UNDER_PAY_AMT = ?, LN_OVER_PAY_AMT = ?, LOAN_INTEREST_IND = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND MEMO_CODE = ?  AND SELECTION_NUMBER = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T038X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND MEMO_CODE = ?  AND SELECTION_NUMBER = ? ");
		return sb.toString();
	}

}
/*------------End  T038XTableDescp.java-----------*/
