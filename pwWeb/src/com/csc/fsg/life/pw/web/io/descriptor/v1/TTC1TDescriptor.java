/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TTC1T*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class TTC1TDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  LOB_CODE,  COST_BASIS_POL_VAL,  PUA_IMPACT,  ACCUM_DIV_IMPACT,  ACCUM_DIVINT_IMP,  ACCUM_DIVINT_WTH,  PREMIUM_RED_IMP,  CASH_DVD_IMPACT,  ONEYR_TERMDIV_IMP,  DIVAPPL_TO_LOANS,  DIVAPPLTOLOANS_INT,  DIVAPPLTO_PAYMENTS,  DIVAPPLTO_ANNUITY,  TERMINAL_DIVS,  PUA_WITHDRAWALS,  DVD_LOANS,  ACCUM_DVD_WTH,  PAY_MEC_REV_DAYS,  NPAY_MEC_REV_DAYS,  REIN_MAT_CHG_DAYS,  FLEX_RID_DVD_IMP   FROM ";

	public void initialize() {
		setRowClass(TTC1TRow.class);
		setTableName("TTC1T");
		setTableId("TC1");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLobCode","setLobCode","LOB_CODE,1,4,3,0,true|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#LOB_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCostBasisPolVal","setCostBasisPolVal","COST_BASIS_POL_VAL,1,5,1,0,true|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#COST_BASIS_POL_VAL"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPuaImpact","setPuaImpact","PUA_IMPACT,1,6,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#PUA_IMPACT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAccumDivImpact","setAccumDivImpact","ACCUM_DIV_IMPACT,1,7,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#ACCUM_DIV_IMPACT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAccumDivintImp","setAccumDivintImp","ACCUM_DIVINT_IMP,1,8,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#ACCUM_DIVINT_IMP"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAccumDivintWth","setAccumDivintWth","ACCUM_DIVINT_WTH,1,9,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#ACCUM_DIVINT_WTH"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPremiumRedImp","setPremiumRedImp","PREMIUM_RED_IMP,1,10,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#PREMIUM_RED_IMP"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCashDvdImpact","setCashDvdImpact","CASH_DVD_IMPACT,1,11,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#CASH_DVD_IMPACT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOneyrTermdivImp","setOneyrTermdivImp","ONEYR_TERMDIV_IMP,1,12,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#ONEYR_TERMDIV_IMP"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDivapplToLoans","setDivapplToLoans","DIVAPPL_TO_LOANS,1,13,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#DIVAPPL_TO_LOANS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDivappltoloansInt","setDivappltoloansInt","DIVAPPLTOLOANS_INT,1,14,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#DIVAPPLTOLOANS_INT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDivappltoPayments","setDivappltoPayments","DIVAPPLTO_PAYMENTS,1,15,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#DIVAPPLTO_PAYMENTS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDivappltoAnnuity","setDivappltoAnnuity","DIVAPPLTO_ANNUITY,1,16,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#DIVAPPLTO_ANNUITY"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTerminalDivs","setTerminalDivs","TERMINAL_DIVS,1,17,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#TERMINAL_DIVS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPuaWithdrawals","setPuaWithdrawals","PUA_WITHDRAWALS,1,18,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#PUA_WITHDRAWALS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDvdLoans","setDvdLoans","DVD_LOANS,1,19,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#DVD_LOANS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAccumDvdWth","setAccumDvdWth","ACCUM_DVD_WTH,1,20,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#ACCUM_DVD_WTH"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPayMecRevDays","setPayMecRevDays","PAY_MEC_REV_DAYS,3,21,3,0,false|,0,INTEGER,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#PAY_MEC_REV_DAYS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getNpayMecRevDays","setNpayMecRevDays","NPAY_MEC_REV_DAYS,3,22,3,0,false|,0,INTEGER,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#NPAY_MEC_REV_DAYS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getReinMatChgDays","setReinMatChgDays","REIN_MAT_CHG_DAYS,3,23,3,0,false|,0,INTEGER,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#REIN_MAT_CHG_DAYS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlexRidDvdImp","setFlexRidDvdImp","FLEX_RID_DVD_IMP,1,24,1,0,false|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttc1.htm#FLEX_RID_DVD_IMP"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TTC1T WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LOB_CODE CONCAT  COST_BASIS_POL_VAL >= ?  ) ";
					else 
						pagingWhere = ".TTC1T WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LOB_CODE CONCAT  COST_BASIS_POL_VAL > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TTC1T WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LOB_CODE CONCAT  COST_BASIS_POL_VAL >= ?  ) ";
					else 
						pagingWhere = ".TTC1T WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LOB_CODE CONCAT  COST_BASIS_POL_VAL > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE , LOB_CODE , COST_BASIS_POL_VAL"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TTC1T WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LOB_CODE CONCAT  COST_BASIS_POL_VAL < ?  ) ";
				else 
					pagingWhere = ".TTC1T WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  LOB_CODE CONCAT  COST_BASIS_POL_VAL < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , LOB_CODE DESC  , COST_BASIS_POL_VAL DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TTC1T ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, LOB_CODE, COST_BASIS_POL_VAL, PUA_IMPACT, ACCUM_DIV_IMPACT, ACCUM_DIVINT_IMP, ACCUM_DIVINT_WTH, PREMIUM_RED_IMP, CASH_DVD_IMPACT, ONEYR_TERMDIV_IMP, DIVAPPL_TO_LOANS, DIVAPPLTOLOANS_INT, DIVAPPLTO_PAYMENTS, DIVAPPLTO_ANNUITY, TERMINAL_DIVS, PUA_WITHDRAWALS, DVD_LOANS, ACCUM_DVD_WTH, PAY_MEC_REV_DAYS, NPAY_MEC_REV_DAYS, REIN_MAT_CHG_DAYS, FLEX_RID_DVD_IMP )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TTC1T ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, LOB_CODE = ?, COST_BASIS_POL_VAL = ?, PUA_IMPACT = ?, ACCUM_DIV_IMPACT = ?, ACCUM_DIVINT_IMP = ?, ACCUM_DIVINT_WTH = ?, PREMIUM_RED_IMP = ?, CASH_DVD_IMPACT = ?, ONEYR_TERMDIV_IMP = ?, DIVAPPL_TO_LOANS = ?, DIVAPPLTOLOANS_INT = ?, DIVAPPLTO_PAYMENTS = ?, DIVAPPLTO_ANNUITY = ?, TERMINAL_DIVS = ?, PUA_WITHDRAWALS = ?, DVD_LOANS = ?, ACCUM_DVD_WTH = ?, PAY_MEC_REV_DAYS = ?, NPAY_MEC_REV_DAYS = ?, REIN_MAT_CHG_DAYS = ?, FLEX_RID_DVD_IMP = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND LOB_CODE = ?  AND COST_BASIS_POL_VAL = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TTC1T ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND LOB_CODE = ?  AND COST_BASIS_POL_VAL = ? ");
		return sb.toString();
	}

}
/*------------End  TTC1TTableDescp.java-----------*/
