/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TH13H*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class TH13HDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  ISSUE_STATE,  EFFECTIVE_DATE,  MAX_RIDER_ISS_AGE,  FAV_SUBSET,  CHARGE_FREQUENCY,  DEDUCTION_FUND_TYP,  AMT_PER_UNIT_SUBST,  FLAT_AMOUNT_SUBSET,  FLAT_PERCNT_SUBSET,  PERCENT_CHRG_BASIS,  FUND_STRGY_EXL_SUB   FROM ";

	public void initialize() {
		setRowClass(TH13HRow.class);
		setTableName("TH13H");
		setTableId("H13");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/hcc/h13.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/hcc/h13.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIssueState","setIssueState","ISSUE_STATE,1,3,3,0,true|,0,CHAR,0,null,null,null,help/hcc/h13.htm#ISSUE_STATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|,0,DATE,0,null,null,null,help/hcc/h13.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxRiderIssAge","setMaxRiderIssAge","MAX_RIDER_ISS_AGE,3,5,3,0,true|,0,INTEGER,0,null,null,null,help/hcc/h13.htm#MAX_RIDER_ISS_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFavSubset","setFavSubset","FAV_SUBSET,1,6,16,0,false|,0,CHAR,0,H21,null,null,help/hcc/h13.htm#FAV_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChargeFrequency","setChargeFrequency","CHARGE_FREQUENCY,1,7,2,0,false|,0,CHAR,0,null,null,null,help/hcc/h13.htm#CHARGE_FREQUENCY"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDeductionFundTyp","setDeductionFundTyp","DEDUCTION_FUND_TYP,1,8,1,0,false|,0,CHAR,4,null,null,null,help/hcc/h13.htm#DEDUCTION_FUND_TYP"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAmtPerUnitSubst","setAmtPerUnitSubst","AMT_PER_UNIT_SUBST,1,9,16,0,false|,0,CHAR,0,H23,null,null,help/hcc/h13.htm#AMT_PER_UNIT_SUBST"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlatAmountSubset","setFlatAmountSubset","FLAT_AMOUNT_SUBSET,1,10,16,0,false|,0,CHAR,0,H22,1,null,help/hcc/h13.htm#FLAT_AMOUNT_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlatPercntSubset","setFlatPercntSubset","FLAT_PERCNT_SUBSET,1,11,16,0,false|,0,CHAR,0,H22,2,null,help/hcc/h13.htm#FLAT_PERCNT_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPercentChrgBasis","setPercentChrgBasis","PERCENT_CHRG_BASIS,1,12,1,0,false|,0,CHAR,4,null,null,null,help/hcc/h13.htm#PERCENT_CHRG_BASIS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundStrgyExlSub","setFundStrgyExlSub","FUND_STRGY_EXL_SUB,1,13,16,0,false|,0,CHAR,0,null,null,null,help/hcc/h13.htm#FUND_STRGY_EXL_SUB"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TH13H WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_RIDER_ISS_AGE)  >= ?  ) ";
					else 
						pagingWhere = ".TH13H WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_RIDER_ISS_AGE)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TH13H WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_RIDER_ISS_AGE)  >= ?  ) ";
					else 
						pagingWhere = ".TH13H WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_RIDER_ISS_AGE)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , ISSUE_STATE , EFFECTIVE_DATE , MAX_RIDER_ISS_AGE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TH13H WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_RIDER_ISS_AGE)  < ?  ) ";
				else 
					pagingWhere = ".TH13H WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAX_RIDER_ISS_AGE)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , ISSUE_STATE DESC  , EFFECTIVE_DATE DESC  , MAX_RIDER_ISS_AGE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TH13H ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, ISSUE_STATE, EFFECTIVE_DATE, MAX_RIDER_ISS_AGE, FAV_SUBSET, CHARGE_FREQUENCY, DEDUCTION_FUND_TYP, AMT_PER_UNIT_SUBST, FLAT_AMOUNT_SUBSET, FLAT_PERCNT_SUBSET, PERCENT_CHRG_BASIS, FUND_STRGY_EXL_SUB )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TH13H ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, ISSUE_STATE = ?, EFFECTIVE_DATE = ?, MAX_RIDER_ISS_AGE = ?, FAV_SUBSET = ?, CHARGE_FREQUENCY = ?, DEDUCTION_FUND_TYP = ?, AMT_PER_UNIT_SUBST = ?, FLAT_AMOUNT_SUBSET = ?, FLAT_PERCNT_SUBSET = ?, PERCENT_CHRG_BASIS = ?, FUND_STRGY_EXL_SUB = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND ISSUE_STATE = ?  AND EFFECTIVE_DATE = ?  AND MAX_RIDER_ISS_AGE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TH13H ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND ISSUE_STATE = ?  AND EFFECTIVE_DATE = ?  AND MAX_RIDER_ISS_AGE = ? ");
		return sb.toString();
	}

}
/*------------End  TH13HTableDescp.java-----------*/
