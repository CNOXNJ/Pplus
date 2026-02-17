/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T046E*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T046EDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  MAX_POLICY_DUR,  PREF_LN_CALC_METH,  MIN_NUMBER_MONTHS,  PREF_LOAN_CAP_METH,  LN_REPY_METH_IND,  PREF_LOAN_INT_TBL,  PREF_COLL_INT_TBL,  LOAN_TREAT_NLG,  PCT_INIT_PREM_TBL,  PCT_INIT_PREM_FND,  PCT_INIT_PREM,  MAX_PREF_LOAN_ALOW,  PREF_ACT_REQ_DUR   FROM ";

	public void initialize() {
		setRowClass(T046ERow.class);
		setTableName("T046E");
		setTableId("046");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/046.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/046.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/universalLifeBusinessRules/046.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxPolicyDur","setMaxPolicyDur","MAX_POLICY_DUR,3,4,3,0,true|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/046.htm#MAX_POLICY_DUR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPrefLnCalcMeth","setPrefLnCalcMeth","PREF_LN_CALC_METH,1,5,1,0,false|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/046.htm#PREF_LN_CALC_METH"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinNumberMonths","setMinNumberMonths","MIN_NUMBER_MONTHS,3,6,3,0,false|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/046.htm#MIN_NUMBER_MONTHS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPrefLoanCapMeth","setPrefLoanCapMeth","PREF_LOAN_CAP_METH,1,7,1,0,false|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/046.htm#PREF_LOAN_CAP_METH"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLnRepyMethInd","setLnRepyMethInd","LN_REPY_METH_IND,1,8,1,0,false|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/046.htm#LN_REPY_METH_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPrefLoanIntTbl","setPrefLoanIntTbl","PREF_LOAN_INT_TBL,1,9,16,0,false|,0,CHAR,0,024,1,null,help/universalLifeBusinessRules/046.htm#PREF_LOAN_INT_TBL"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPrefCollIntTbl","setPrefCollIntTbl","PREF_COLL_INT_TBL,1,10,16,0,false|,0,CHAR,0,024,2,null,help/universalLifeBusinessRules/046.htm#PREF_COLL_INT_TBL"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLoanTreatNlg","setLoanTreatNlg","LOAN_TREAT_NLG,1,11,1,0,false|,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/046.htm#LOAN_TREAT_NLG"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPctInitPremTbl","setPctInitPremTbl","PCT_INIT_PREM_TBL,1,12,16,0,false|,0,CHAR,0,024,3,null,help/universalLifeBusinessRules/046.htm#PCT_INIT_PREM_TBL"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPctInitPremFnd","setPctInitPremFnd","PCT_INIT_PREM_FND,3,13,3,0,false|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/046.htm#PCT_INIT_PREM_FND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPctInitPrem","setPctInitPrem","PCT_INIT_PREM,3,14,5,2,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/046.htm#PCT_INIT_PREM"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxPrefLoanAlow","setMaxPrefLoanAlow","MAX_PREF_LOAN_ALOW,3,15,3,0,false|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/046.htm#MAX_PREF_LOAN_ALOW"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPrefActReqDur","setPrefActReqDur","PREF_ACT_REQ_DUR,3,16,3,0,false|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/046.htm#PREF_ACT_REQ_DUR"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T046E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_POLICY_DUR)  >= ?  ) ";
					else 
						pagingWhere = ".T046E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_POLICY_DUR)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T046E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_POLICY_DUR)  >= ?  ) ";
					else 
						pagingWhere = ".T046E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_POLICY_DUR)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE , MAX_POLICY_DUR"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T046E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_POLICY_DUR)  < ?  ) ";
				else 
					pagingWhere = ".T046E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_POLICY_DUR)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , MAX_POLICY_DUR DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T046E ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, MAX_POLICY_DUR, PREF_LN_CALC_METH, MIN_NUMBER_MONTHS, PREF_LOAN_CAP_METH, LN_REPY_METH_IND, PREF_LOAN_INT_TBL, PREF_COLL_INT_TBL, LOAN_TREAT_NLG, PCT_INIT_PREM_TBL, PCT_INIT_PREM_FND, PCT_INIT_PREM, MAX_PREF_LOAN_ALOW, PREF_ACT_REQ_DUR )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T046E ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, MAX_POLICY_DUR = ?, PREF_LN_CALC_METH = ?, MIN_NUMBER_MONTHS = ?, PREF_LOAN_CAP_METH = ?, LN_REPY_METH_IND = ?, PREF_LOAN_INT_TBL = ?, PREF_COLL_INT_TBL = ?, LOAN_TREAT_NLG = ?, PCT_INIT_PREM_TBL = ?, PCT_INIT_PREM_FND = ?, PCT_INIT_PREM = ?, MAX_PREF_LOAN_ALOW = ?, PREF_ACT_REQ_DUR = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND MAX_POLICY_DUR = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T046E ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND MAX_POLICY_DUR = ? ");
		return sb.toString();
	}

}
/*------------End  T046ETableDescp.java-----------*/
