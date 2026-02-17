/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T014X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T014XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  STATUTORY_CODE,  PRODUCT_CODE,  ITEM_ID,  PLAN_CODE,  LOB_CODE,  MEMO_CODE,  SOURCE_CODE,  CHECK_REASON,  WITHOLDING_REASON,  DEDUCTION_CODE,  FUND_FAMILY,  FUND_NUMBER,  POLICY_DUR_START,  POLICY_DUR_END,  MANAGEMENT_CODE,  OCCUR_NUMBER,  DEBIT_CREDIT_IND,  GEN_LDGR_ACCT_NO,  GEN_LDGR_ACCT_NM,  PRINT_IND   FROM ";

	public void initialize() {
		setRowClass(T014XRow.class);
		setTableName("T014X");
		setTableId("014");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/architectureCommonTables/014.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStatutoryCode","setStatutoryCode","STATUTORY_CODE,1,2,3,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/014.htm#STATUTORY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductCode","setProductCode","PRODUCT_CODE,1,3,2,0,true|,0,CHAR,4,null,null,null,help/payoutBusinessRules/014.htm#PRODUCT_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getItemId","setItemId","ITEM_ID,1,4,5,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/014.htm#ITEM_ID"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPlanCode","setPlanCode","PLAN_CODE,1,5,6,0,true|,0,CHAR,4,null,null,null,help/payoutBusinessRules/014.htm#PLAN_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLobCode","setLobCode","LOB_CODE,1,6,3,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/014.htm#LOB_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,7,2,0,true|,0,CHAR,4,null,null,null,help/architectureCommonTables/014.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSourceCode","setSourceCode","SOURCE_CODE,1,8,2,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/014.htm#SOURCE_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCheckReason","setCheckReason","CHECK_REASON,1,9,2,0,true|,0,CHAR,2,null,null,null,help/payoutBusinessRules/014.htm#CHECK_REASON"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getWitholdingReason","setWitholdingReason","WITHOLDING_REASON,1,10,2,0,true|,0,CHAR,2,null,null,null,help/payoutBusinessRules/014.htm#WITHOLDING_REASON"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDeductionCode","setDeductionCode","DEDUCTION_CODE,1,11,2,0,true|,0,CHAR,2,null,null,null,help/payoutBusinessRules/014.htm#DEDUCTION_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundFamily","setFundFamily","FUND_FAMILY,1,12,2,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/014.htm#FUND_FAMILY"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber","setFundNumber","FUND_NUMBER,3,13,8,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/014.htm#FUND_NUMBER"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPolicyDurStart","setPolicyDurStart","POLICY_DUR_START,3,14,3,0,true|,0,INTEGER,0,null,null,null,help/architectureCommonTables/014.htm#POLICY_DUR_START"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPolicyDurEnd","setPolicyDurEnd","POLICY_DUR_END,3,15,3,0,true|,0,INTEGER,0,null,null,null,help/architectureCommonTables/014.htm#POLICY_DUR_END"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getManagementCode","setManagementCode","MANAGEMENT_CODE,1,16,2,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/014.htm#MANAGEMENT_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOccurNumber","setOccurNumber","OCCUR_NUMBER,1,17,1,0,true|,0,CHAR,4,null,null,null,help/architectureCommonTables/014.htm#OCCUR_NUMBER"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDebitCreditInd","setDebitCreditInd","DEBIT_CREDIT_IND,1,18,1,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/014.htm#DEBIT_CREDIT_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getGenLdgrAcctNo","setGenLdgrAcctNo","GEN_LDGR_ACCT_NO,1,19,10,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/014.htm#GEN_LDGR_ACCT_NO"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getGenLdgrAcctNm","setGenLdgrAcctNm","GEN_LDGR_ACCT_NM,1,20,30,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/014.htm#GEN_LDGR_ACCT_NM"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPrintInd","setPrintInd","PRINT_IND,1,21,1,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/014.htm#PRINT_IND"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T014X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  STATUTORY_CODE CONCAT  PRODUCT_CODE CONCAT  ITEM_ID CONCAT  PLAN_CODE CONCAT  LOB_CODE CONCAT  MEMO_CODE CONCAT  SOURCE_CODE CONCAT  CHECK_REASON CONCAT  WITHOLDING_REASON CONCAT  DEDUCTION_CODE CONCAT  FUND_FAMILY CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(POLICY_DUR_START)  CONCAT  CHAR(POLICY_DUR_END)  CONCAT  MANAGEMENT_CODE CONCAT  OCCUR_NUMBER >= ?  ) ";
					else 
						pagingWhere = ".T014X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  STATUTORY_CODE CONCAT  PRODUCT_CODE CONCAT  ITEM_ID CONCAT  PLAN_CODE CONCAT  LOB_CODE CONCAT  MEMO_CODE CONCAT  SOURCE_CODE CONCAT  CHECK_REASON CONCAT  WITHOLDING_REASON CONCAT  DEDUCTION_CODE CONCAT  FUND_FAMILY CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(POLICY_DUR_START)  CONCAT  CHAR(POLICY_DUR_END)  CONCAT  MANAGEMENT_CODE CONCAT  OCCUR_NUMBER > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T014X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  STATUTORY_CODE CONCAT  PRODUCT_CODE CONCAT  ITEM_ID CONCAT  PLAN_CODE CONCAT  LOB_CODE CONCAT  MEMO_CODE CONCAT  SOURCE_CODE CONCAT  CHECK_REASON CONCAT  WITHOLDING_REASON CONCAT  DEDUCTION_CODE CONCAT  FUND_FAMILY CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(POLICY_DUR_START)  CONCAT  CHAR(POLICY_DUR_END)  CONCAT  MANAGEMENT_CODE CONCAT  OCCUR_NUMBER >= ?  ) ";
					else 
						pagingWhere = ".T014X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  STATUTORY_CODE CONCAT  PRODUCT_CODE CONCAT  ITEM_ID CONCAT  PLAN_CODE CONCAT  LOB_CODE CONCAT  MEMO_CODE CONCAT  SOURCE_CODE CONCAT  CHECK_REASON CONCAT  WITHOLDING_REASON CONCAT  DEDUCTION_CODE CONCAT  FUND_FAMILY CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(POLICY_DUR_START)  CONCAT  CHAR(POLICY_DUR_END)  CONCAT  MANAGEMENT_CODE CONCAT  OCCUR_NUMBER > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , STATUTORY_CODE , PRODUCT_CODE , ITEM_ID , PLAN_CODE , LOB_CODE , MEMO_CODE , SOURCE_CODE , CHECK_REASON , WITHOLDING_REASON , DEDUCTION_CODE , FUND_FAMILY , FUND_NUMBER , POLICY_DUR_START , POLICY_DUR_END , MANAGEMENT_CODE , OCCUR_NUMBER"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T014X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  STATUTORY_CODE CONCAT  PRODUCT_CODE CONCAT  ITEM_ID CONCAT  PLAN_CODE CONCAT  LOB_CODE CONCAT  MEMO_CODE CONCAT  SOURCE_CODE CONCAT  CHECK_REASON CONCAT  WITHOLDING_REASON CONCAT  DEDUCTION_CODE CONCAT  FUND_FAMILY CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(POLICY_DUR_START)  CONCAT  CHAR(POLICY_DUR_END)  CONCAT  MANAGEMENT_CODE CONCAT  OCCUR_NUMBER < ?  ) ";
				else 
					pagingWhere = ".T014X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  STATUTORY_CODE CONCAT  PRODUCT_CODE CONCAT  ITEM_ID CONCAT  PLAN_CODE CONCAT  LOB_CODE CONCAT  MEMO_CODE CONCAT  SOURCE_CODE CONCAT  CHECK_REASON CONCAT  WITHOLDING_REASON CONCAT  DEDUCTION_CODE CONCAT  FUND_FAMILY CONCAT  CHAR(FUND_NUMBER)  CONCAT  CHAR(POLICY_DUR_START)  CONCAT  CHAR(POLICY_DUR_END)  CONCAT  MANAGEMENT_CODE CONCAT  OCCUR_NUMBER < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , STATUTORY_CODE DESC  , PRODUCT_CODE DESC  , ITEM_ID DESC  , PLAN_CODE DESC  , LOB_CODE DESC  , MEMO_CODE DESC  , SOURCE_CODE DESC  , CHECK_REASON DESC  , WITHOLDING_REASON DESC  , DEDUCTION_CODE DESC  , FUND_FAMILY DESC  , FUND_NUMBER DESC  , POLICY_DUR_START DESC  , POLICY_DUR_END DESC  , MANAGEMENT_CODE DESC  , OCCUR_NUMBER DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T014X ( ");
		sb.append("COMPANY_CODE, STATUTORY_CODE, PRODUCT_CODE, ITEM_ID, PLAN_CODE, LOB_CODE, MEMO_CODE, SOURCE_CODE, CHECK_REASON, WITHOLDING_REASON, DEDUCTION_CODE, FUND_FAMILY, FUND_NUMBER, POLICY_DUR_START, POLICY_DUR_END, MANAGEMENT_CODE, OCCUR_NUMBER, DEBIT_CREDIT_IND, GEN_LDGR_ACCT_NO, GEN_LDGR_ACCT_NM, PRINT_IND )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T014X ");
		sb.append(" SET COMPANY_CODE = ?, STATUTORY_CODE = ?, PRODUCT_CODE = ?, ITEM_ID = ?, PLAN_CODE = ?, LOB_CODE = ?, MEMO_CODE = ?, SOURCE_CODE = ?, CHECK_REASON = ?, WITHOLDING_REASON = ?, DEDUCTION_CODE = ?, FUND_FAMILY = ?, FUND_NUMBER = ?, POLICY_DUR_START = ?, POLICY_DUR_END = ?, MANAGEMENT_CODE = ?, OCCUR_NUMBER = ?, DEBIT_CREDIT_IND = ?, GEN_LDGR_ACCT_NO = ?, GEN_LDGR_ACCT_NM = ?, PRINT_IND = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATUTORY_CODE = ?  AND PRODUCT_CODE = ?  AND ITEM_ID = ?  AND PLAN_CODE = ?  AND LOB_CODE = ?  AND MEMO_CODE = ?  AND SOURCE_CODE = ?  AND CHECK_REASON = ?  AND WITHOLDING_REASON = ?  AND DEDUCTION_CODE = ?  AND FUND_FAMILY = ?  AND FUND_NUMBER = ?  AND POLICY_DUR_START = ?  AND POLICY_DUR_END = ?  AND MANAGEMENT_CODE = ?  AND OCCUR_NUMBER = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T014X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATUTORY_CODE = ?  AND PRODUCT_CODE = ?  AND ITEM_ID = ?  AND PLAN_CODE = ?  AND LOB_CODE = ?  AND MEMO_CODE = ?  AND SOURCE_CODE = ?  AND CHECK_REASON = ?  AND WITHOLDING_REASON = ?  AND DEDUCTION_CODE = ?  AND FUND_FAMILY = ?  AND FUND_NUMBER = ?  AND POLICY_DUR_START = ?  AND POLICY_DUR_END = ?  AND MANAGEMENT_CODE = ?  AND OCCUR_NUMBER = ? ");
		return sb.toString();
	}

}
/*------------End  T014XTableDescp.java-----------*/
