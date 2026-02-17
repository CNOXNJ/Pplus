/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T088X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T088XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  EFFECTIVE_DATE,  MAX_NBR_INSUREDS,  PCR_DAYS,  JOINT_EQ_AGE_CALC,  AVG_AGE_LIMIT,  MAX_IND_ISSUE_AGE,  MIN_IND_ISSUE_AGE,  CONTAGION_AGE_METH,  PERCENT_COI_METHOD,  PAYMENT_LOAD_METH,  PAY_LOAD_TARG_METH,  RISK_LOAD_METHOD,  SURR_CHARGE_METH,  SURR_TARGET_METH,  CORRIDOR_METHOD,  COMM_LD_TARG_METH,  MIN_PAY_TARG_METH,  INCREASE_LOAD_METH,  ANNIV_LOAD_METHOD,  MIN_COVERAGE_UNITS,  GAAP_RSRV_AGE_METH,  COST_OF_INSUR_METH,  MATURE_AGE_CALC   FROM ";

	public void initialize() {
		setRowClass(T088XRow.class);
		setTableName("T088X");
		setTableId("088");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/088.htm#COMPANY_CODE|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/088.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/088.htm#PRODUCT_PREFIX|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/088.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/088.htm#TABLE_SUBSET|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/088.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|U,0,DATE,0,null,null,null,help/universalLifeBusinessRules/088.htm#EFFECTIVE_DATE|T,0,DATE,0,null,null,null,help/universalLifeBusinessRules/088.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxNbrInsureds","setMaxNbrInsureds","MAX_NBR_INSUREDS,3,5,2,0,false|U,0,INTEGER,2,null,null,null,help/traditionLifeBusinessRules/tt88.htm#MAX_NBR_INSUREDS|T,0,INTEGER,0,null,null,null,help/traditionLifeBusinessRules/tt88.htm#MAX_NBR_INSUREDS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPcrDays","setPcrDays","PCR_DAYS,3,6,3,0,false|U,0,INTEGER,2,null,null,null,help/traditionLifeBusinessRules/tt88.htm#PCR_DAYS|T,0,INTEGER,0,null,null,null,help/traditionLifeBusinessRules/tt88.htm#PCR_DAYS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getJointEqAgeCalc","setJointEqAgeCalc","JOINT_EQ_AGE_CALC,1,7,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#JOINT_EQ_AGE_CALC|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#JOINT_EQ_AGE_CALC"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAvgAgeLimit","setAvgAgeLimit","AVG_AGE_LIMIT,3,8,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/088.htm#AVG_AGE_LIMIT|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/088.htm#AVG_AGE_LIMIT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxIndIssueAge","setMaxIndIssueAge","MAX_IND_ISSUE_AGE,3,9,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/088.htm#MAX_IND_ISSUE_AGE|T,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/088.htm#MAX_IND_ISSUE_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinIndIssueAge","setMinIndIssueAge","MIN_IND_ISSUE_AGE,3,10,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/088.htm#MIN_IND_ISSUE_AGE|T,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/088.htm#MIN_IND_ISSUE_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getContagionAgeMeth","setContagionAgeMeth","CONTAGION_AGE_METH,1,11,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#CONTAGION_AGE_METH|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#CONTAGION_AGE_METH"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPercentCoiMethod","setPercentCoiMethod","PERCENT_COI_METHOD,1,12,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#PERCENT_COI_METHOD|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#PERCENT_COI_METHOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPaymentLoadMeth","setPaymentLoadMeth","PAYMENT_LOAD_METH,1,13,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#PAYMENT_LOAD_METH|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#PAYMENT_LOAD_METH"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPayLoadTargMeth","setPayLoadTargMeth","PAY_LOAD_TARG_METH,1,14,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#PAY_LOAD_TARG_METH|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#PAY_LOAD_TARG_METH"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRiskLoadMethod","setRiskLoadMethod","RISK_LOAD_METHOD,1,15,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#RISK_LOAD_METHOD|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#RISK_LOAD_METHOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSurrChargeMeth","setSurrChargeMeth","SURR_CHARGE_METH,1,16,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#SURR_CHARGE_METH|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#SURR_CHARGE_METH"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSurrTargetMeth","setSurrTargetMeth","SURR_TARGET_METH,1,17,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#SURR_TARGET_METH|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#SURR_TARGET_METH"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCorridorMethod","setCorridorMethod","CORRIDOR_METHOD,1,18,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#CORRIDOR_METHOD|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#CORRIDOR_METHOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCommLdTargMeth","setCommLdTargMeth","COMM_LD_TARG_METH,1,19,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#COMM_LD_TARG_METH|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#COMM_LD_TARG_METH"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinPayTargMeth","setMinPayTargMeth","MIN_PAY_TARG_METH,1,20,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#MIN_PAY_TARG_METH|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#MIN_PAY_TARG_METH"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIncreaseLoadMeth","setIncreaseLoadMeth","INCREASE_LOAD_METH,1,21,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#INCREASE_LOAD_METH|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#INCREASE_LOAD_METH"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAnnivLoadMethod","setAnnivLoadMethod","ANNIV_LOAD_METHOD,1,22,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#ANNIV_LOAD_METHOD|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#ANNIV_LOAD_METHOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinCoverageUnits","setMinCoverageUnits","MIN_COVERAGE_UNITS,1,23,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#MIN_COVERAGE_UNITS|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#MIN_COVERAGE_UNITS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getGaapRsrvAgeMeth","setGaapRsrvAgeMeth","GAAP_RSRV_AGE_METH,1,24,1,0,false|U,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#GAAP_RSRV_AGE_METH|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#GAAP_RSRV_AGE_METH"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCostOfInsurMeth","setCostOfInsurMeth","COST_OF_INSUR_METH,1,25,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#COST_OF_INSUR_METH|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#COST_OF_INSUR_METH"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMatureAgeCalc","setMatureAgeCalc","MATURE_AGE_CALC,1,26,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/088.htm#MATURE_AGE_CALC|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/088.htm#MATURE_AGE_CALC"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T088X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  >= ?  ) ";
					else 
						pagingWhere = ".T088X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T088X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  >= ?  ) ";
					else 
						pagingWhere = ".T088X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , EFFECTIVE_DATE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T088X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  < ?  ) ";
				else 
					pagingWhere = ".T088X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T088X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, EFFECTIVE_DATE, MAX_NBR_INSUREDS, PCR_DAYS, JOINT_EQ_AGE_CALC, AVG_AGE_LIMIT, MAX_IND_ISSUE_AGE, MIN_IND_ISSUE_AGE, CONTAGION_AGE_METH, PERCENT_COI_METHOD, PAYMENT_LOAD_METH, PAY_LOAD_TARG_METH, RISK_LOAD_METHOD, SURR_CHARGE_METH, SURR_TARGET_METH, CORRIDOR_METHOD, COMM_LD_TARG_METH, MIN_PAY_TARG_METH, INCREASE_LOAD_METH, ANNIV_LOAD_METHOD, MIN_COVERAGE_UNITS, GAAP_RSRV_AGE_METH, COST_OF_INSUR_METH, MATURE_AGE_CALC )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T088X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, MAX_NBR_INSUREDS = ?, PCR_DAYS = ?, JOINT_EQ_AGE_CALC = ?, AVG_AGE_LIMIT = ?, MAX_IND_ISSUE_AGE = ?, MIN_IND_ISSUE_AGE = ?, CONTAGION_AGE_METH = ?, PERCENT_COI_METHOD = ?, PAYMENT_LOAD_METH = ?, PAY_LOAD_TARG_METH = ?, RISK_LOAD_METHOD = ?, SURR_CHARGE_METH = ?, SURR_TARGET_METH = ?, CORRIDOR_METHOD = ?, COMM_LD_TARG_METH = ?, MIN_PAY_TARG_METH = ?, INCREASE_LOAD_METH = ?, ANNIV_LOAD_METHOD = ?, MIN_COVERAGE_UNITS = ?, GAAP_RSRV_AGE_METH = ?, COST_OF_INSUR_METH = ?, MATURE_AGE_CALC = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T088X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

}
/*------------End  T088XTableDescp.java-----------*/
