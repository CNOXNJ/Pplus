/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T097X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T097XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  EFFECTIVE_DATE,  DURATION,  CALC_TYPE_IND,  LINE_OF_BUSINESS,  FUND_NUMBER,  TOLERANCE_AMOUNT,  CURR_GUAR_RT_IND,  REN_PREM_INCL,  GUAR_INT_PROJ,  EFF_RATE_OF_RTN,  SPECIAL_CLASS,  ADMIN_PAYMENT,  SALES_PAYMENT,  ADMIN_PAY_TARGET,  SALES_PAY_TARGET,  TRANSACTION_FEE,  INTEREST_SPEC,  FIT_GUAR_INT_RATE,  COST_OF_RISK,  ADMIN_RISK_LOAD,  SALES_RISK_LOAD,  PCT_GUAR_COI,  CONTAGION_FACTOR,  ADMIN_SURR_SPEC,  SALES_SURR_SPEC,  ADMIN_INCREASE,  SALES_INCREASE,  ADMIN_ANNIVERSARY,  SALES_ANNIVERSARY,  SURRENDER_PENALTY,  ADMIN_CHARGE_LOAD,  SALES_CHARGE_LOAD,  ANNUITY_FACTOR,  POSTING_METHOD,  ANNUITY_TAX,  PREM_WAIV_PLAN   FROM ";

	public void initialize() {
		setRowClass(T097XRow.class);
		setTableName("T097X");
		setTableId("097");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|A,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/097.htm#COMPANY_CODE|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/097.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|A,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/097.htm#PRODUCT_PREFIX|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/097.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|A,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/097.htm#TABLE_SUBSET|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/097.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|A,0,DATE,0,null,null,null,help/universalLifeBusinessRules/097.htm#EFFECTIVE_DATE|U,0,DATE,0,null,null,null,help/universalLifeBusinessRules/097.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDuration","setDuration","DURATION,3,5,3,0,true|A,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/097.htm#DURATION|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/097.htm#DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCalcTypeInd","setCalcTypeInd","CALC_TYPE_IND,1,6,1,0,true|A,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/097.htm#CALC_TYPE_IND|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/097.htm#CALC_TYPE_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLineOfBusiness","setLineOfBusiness","LINE_OF_BUSINESS,1,7,3,0,true|A,0,CHAR,0,null,null,null,help/annuityBusinessRules/a97.htm#LINE_OF_BUSINESS|U,0,CHAR,2,null,null,null,help/annuityBusinessRules/a97.htm#LINE_OF_BUSINESS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber","setFundNumber","FUND_NUMBER,3,8,8,0,false|A,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/097.htm#FUND_NUMBER|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/097.htm#FUND_NUMBER"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getToleranceAmount","setToleranceAmount","TOLERANCE_AMOUNT,3,9,5,2,false|A,0,DOUBLE,2,null,null,null,help/universalLifeBusinessRules/097.htm#TOLERANCE_AMOUNT|U,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/097.htm#TOLERANCE_AMOUNT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCurrGuarRtInd","setCurrGuarRtInd","CURR_GUAR_RT_IND,1,10,1,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#CURR_GUAR_RT_IND|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/097.htm#CURR_GUAR_RT_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRenPremIncl","setRenPremIncl","REN_PREM_INCL,1,11,1,0,false|A,0,CHAR,2,null,null,null,help/annuityBusinessRules/a97.htm#REN_PREM_INCL|U,0,CHAR,2,null,null,null,help/annuityBusinessRules/a97.htm#REN_PREM_INCL"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getGuarIntProj","setGuarIntProj","GUAR_INT_PROJ,1,12,1,0,false|A,0,CHAR,0,null,null,null,help/annuityBusinessRules/a97.htm#GUAR_INT_PROJ|U,0,CHAR,2,null,null,null,help/annuityBusinessRules/a97.htm#GUAR_INT_PROJ"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffRateOfRtn","setEffRateOfRtn","EFF_RATE_OF_RTN,1,13,1,0,false|A,0,CHAR,0,null,null,null,help/annuityBusinessRules/a97.htm#EFF_RATE_OF_RTN|U,0,CHAR,2,null,null,null,help/annuityBusinessRules/a97.htm#EFF_RATE_OF_RTN"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSpecialClass","setSpecialClass","SPECIAL_CLASS,1,14,16,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#SPECIAL_CLASS|U,0,CHAR,0,012,null,null,help/universalLifeBusinessRules/097.htm#SPECIAL_CLASS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdminPayment","setAdminPayment","ADMIN_PAYMENT,1,15,16,0,false|A,0,CHAR,0,A19,1,null,help/universalLifeBusinessRules/097.htm#ADMIN_PAYMENT|U,0,CHAR,0,019,1,null,help/universalLifeBusinessRules/097.htm#ADMIN_PAYMENT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSalesPayment","setSalesPayment","SALES_PAYMENT,1,16,16,0,false|A,0,CHAR,0,A19,2,null,help/universalLifeBusinessRules/097.htm#SALES_PAYMENT|U,0,CHAR,0,019,2,null,help/universalLifeBusinessRules/097.htm#SALES_PAYMENT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdminPayTarget","setAdminPayTarget","ADMIN_PAY_TARGET,1,17,16,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#ADMIN_PAY_TARGET|U,0,CHAR,0,020,1,null,help/universalLifeBusinessRules/097.htm#ADMIN_PAY_TARGET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSalesPayTarget","setSalesPayTarget","SALES_PAY_TARGET,1,18,16,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#SALES_PAY_TARGET|U,0,CHAR,0,020,2,null,help/universalLifeBusinessRules/097.htm#SALES_PAY_TARGET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTransactionFee","setTransactionFee","TRANSACTION_FEE,1,19,16,0,false|A,0,CHAR,0,A22,null,null,help/universalLifeBusinessRules/097.htm#TRANSACTION_FEE|U,0,CHAR,0,022,null,null,help/universalLifeBusinessRules/097.htm#TRANSACTION_FEE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getInterestSpec","setInterestSpec","INTEREST_SPEC,1,20,16,0,false|A,0,CHAR,0,024,null,null,help/universalLifeBusinessRules/097.htm#INTEREST_SPEC|U,0,CHAR,0,024,null,null,help/universalLifeBusinessRules/097.htm#INTEREST_SPEC"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFitGuarIntRate","setFitGuarIntRate","FIT_GUAR_INT_RATE,1,21,16,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#FIT_GUAR_INT_RATE|U,0,CHAR,0,026,null,null,help/universalLifeBusinessRules/097.htm#FIT_GUAR_INT_RATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCostOfRisk","setCostOfRisk","COST_OF_RISK,1,22,16,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#COST_OF_RISK|U,0,CHAR,0,028,null,null,help/universalLifeBusinessRules/097.htm#COST_OF_RISK"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdminRiskLoad","setAdminRiskLoad","ADMIN_RISK_LOAD,1,23,16,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#ADMIN_RISK_LOAD|U,0,CHAR,0,031,1,null,help/universalLifeBusinessRules/097.htm#ADMIN_RISK_LOAD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSalesRiskLoad","setSalesRiskLoad","SALES_RISK_LOAD,1,24,16,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#SALES_RISK_LOAD|U,0,CHAR,0,031,2,null,help/universalLifeBusinessRules/097.htm#SALES_RISK_LOAD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPctGuarCoi","setPctGuarCoi","PCT_GUAR_COI,1,25,16,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#PCT_GUAR_COI|U,0,CHAR,0,031,3,null,help/universalLifeBusinessRules/097.htm#PCT_GUAR_COI"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getContagionFactor","setContagionFactor","CONTAGION_FACTOR,1,26,16,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#CONTAGION_FACTOR|U,0,CHAR,0,031,4,null,help/universalLifeBusinessRules/097.htm#CONTAGION_FACTOR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdminSurrSpec","setAdminSurrSpec","ADMIN_SURR_SPEC,1,27,16,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#ADMIN_SURR_SPEC|U,0,CHAR,0,032,1,null,help/universalLifeBusinessRules/097.htm#ADMIN_SURR_SPEC"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSalesSurrSpec","setSalesSurrSpec","SALES_SURR_SPEC,1,28,16,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#SALES_SURR_SPEC|U,0,CHAR,0,032,2,null,help/universalLifeBusinessRules/097.htm#SALES_SURR_SPEC"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdminIncrease","setAdminIncrease","ADMIN_INCREASE,1,29,16,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#ADMIN_INCREASE|U,0,CHAR,0,037,1,null,help/universalLifeBusinessRules/097.htm#ADMIN_INCREASE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSalesIncrease","setSalesIncrease","SALES_INCREASE,1,30,16,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#SALES_INCREASE|U,0,CHAR,0,037,2,null,help/universalLifeBusinessRules/097.htm#SALES_INCREASE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdminAnniversary","setAdminAnniversary","ADMIN_ANNIVERSARY,1,31,16,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#ADMIN_ANNIVERSARY|U,0,CHAR,0,054,1,null,help/universalLifeBusinessRules/097.htm#ADMIN_ANNIVERSARY"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSalesAnniversary","setSalesAnniversary","SALES_ANNIVERSARY,1,32,16,0,false|A,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/097.htm#SALES_ANNIVERSARY|U,0,CHAR,0,054,2,null,help/universalLifeBusinessRules/097.htm#SALES_ANNIVERSARY"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSurrenderPenalty","setSurrenderPenalty","SURRENDER_PENALTY,1,33,16,0,false|A,0,CHAR,0,AB1,null,null,help/annuityBusinessRules/a97.htm#SURRENDER_PENALTY|U,0,CHAR,2,null,null,null,help/annuityBusinessRules/a97.htm#SURRENDER_PENALTY"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdminChargeLoad","setAdminChargeLoad","ADMIN_CHARGE_LOAD,1,34,16,0,false|A,0,CHAR,0,AB3,1,null,help/annuityBusinessRules/a97.htm#ADMIN_CHARGE_LOAD|U,0,CHAR,2,null,null,null,help/annuityBusinessRules/a97.htm#ADMIN_CHARGE_LOAD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSalesChargeLoad","setSalesChargeLoad","SALES_CHARGE_LOAD,1,35,16,0,false|A,0,CHAR,0,AB3,2,null,help/annuityBusinessRules/a97.htm#SALES_CHARGE_LOAD|U,0,CHAR,2,null,null,null,help/annuityBusinessRules/a97.htm#SALES_CHARGE_LOAD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAnnuityFactor","setAnnuityFactor","ANNUITY_FACTOR,1,36,16,0,false|A,0,CHAR,0,AE3,null,null,help/annuityBusinessRules/a97.htm#ANNUITY_FACTOR|U,0,CHAR,2,null,null,null,help/annuityBusinessRules/a97.htm#ANNUITY_FACTOR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPostingMethod","setPostingMethod","POSTING_METHOD,1,37,16,0,false|A,0,CHAR,0,023,null,null,help/annuityBusinessRules/a97.htm#POSTING_METHOD|U,0,CHAR,2,null,null,null,help/annuityBusinessRules/a97.htm#POSTING_METHOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAnnuityTax","setAnnuityTax","ANNUITY_TAX,1,38,16,0,false|A,0,CHAR,0,AB6,null,null,help/annuityBusinessRules/a97.htm#ANNUITY_TAX|U,0,CHAR,2,null,null,null,help/annuityBusinessRules/a97.htm#ANNUITY_TAX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPremWaivPlan","setPremWaivPlan","PREM_WAIV_PLAN,1,39,16,0,false|A,0,CHAR,0,AB7,null,null,help/annuityBusinessRules/a97.htm#PREM_WAIV_PLAN|U,0,CHAR,2,null,null,null,help/annuityBusinessRules/a97.htm#PREM_WAIV_PLAN"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T097X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(DURATION)  CONCAT  CALC_TYPE_IND CONCAT  LINE_OF_BUSINESS >= ?  ) ";
					else 
						pagingWhere = ".T097X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(DURATION)  CONCAT  CALC_TYPE_IND CONCAT  LINE_OF_BUSINESS > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T097X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(DURATION)  CONCAT  CALC_TYPE_IND CONCAT  LINE_OF_BUSINESS >= ?  ) ";
					else 
						pagingWhere = ".T097X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(DURATION)  CONCAT  CALC_TYPE_IND CONCAT  LINE_OF_BUSINESS > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , EFFECTIVE_DATE , DURATION , CALC_TYPE_IND , LINE_OF_BUSINESS"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T097X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(DURATION)  CONCAT  CALC_TYPE_IND CONCAT  LINE_OF_BUSINESS < ?  ) ";
				else 
					pagingWhere = ".T097X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(DURATION)  CONCAT  CALC_TYPE_IND CONCAT  LINE_OF_BUSINESS < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , DURATION DESC  , CALC_TYPE_IND DESC  , LINE_OF_BUSINESS DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T097X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, EFFECTIVE_DATE, DURATION, CALC_TYPE_IND, LINE_OF_BUSINESS, FUND_NUMBER, TOLERANCE_AMOUNT, CURR_GUAR_RT_IND, REN_PREM_INCL, GUAR_INT_PROJ, EFF_RATE_OF_RTN, SPECIAL_CLASS, ADMIN_PAYMENT, SALES_PAYMENT, ADMIN_PAY_TARGET, SALES_PAY_TARGET, TRANSACTION_FEE, INTEREST_SPEC, FIT_GUAR_INT_RATE, COST_OF_RISK, ADMIN_RISK_LOAD, SALES_RISK_LOAD, PCT_GUAR_COI, CONTAGION_FACTOR, ADMIN_SURR_SPEC, SALES_SURR_SPEC, ADMIN_INCREASE, SALES_INCREASE, ADMIN_ANNIVERSARY, SALES_ANNIVERSARY, SURRENDER_PENALTY, ADMIN_CHARGE_LOAD, SALES_CHARGE_LOAD, ANNUITY_FACTOR, POSTING_METHOD, ANNUITY_TAX, PREM_WAIV_PLAN )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T097X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, DURATION = ?, CALC_TYPE_IND = ?, LINE_OF_BUSINESS = ?, FUND_NUMBER = ?, TOLERANCE_AMOUNT = ?, CURR_GUAR_RT_IND = ?, REN_PREM_INCL = ?, GUAR_INT_PROJ = ?, EFF_RATE_OF_RTN = ?, SPECIAL_CLASS = ?, ADMIN_PAYMENT = ?, SALES_PAYMENT = ?, ADMIN_PAY_TARGET = ?, SALES_PAY_TARGET = ?, TRANSACTION_FEE = ?, INTEREST_SPEC = ?, FIT_GUAR_INT_RATE = ?, COST_OF_RISK = ?, ADMIN_RISK_LOAD = ?, SALES_RISK_LOAD = ?, PCT_GUAR_COI = ?, CONTAGION_FACTOR = ?, ADMIN_SURR_SPEC = ?, SALES_SURR_SPEC = ?, ADMIN_INCREASE = ?, SALES_INCREASE = ?, ADMIN_ANNIVERSARY = ?, SALES_ANNIVERSARY = ?, SURRENDER_PENALTY = ?, ADMIN_CHARGE_LOAD = ?, SALES_CHARGE_LOAD = ?, ANNUITY_FACTOR = ?, POSTING_METHOD = ?, ANNUITY_TAX = ?, PREM_WAIV_PLAN = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND DURATION = ?  AND CALC_TYPE_IND = ?  AND LINE_OF_BUSINESS = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T097X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND DURATION = ?  AND CALC_TYPE_IND = ?  AND LINE_OF_BUSINESS = ? ");
		return sb.toString();
	}

}
/*------------End  T097XTableDescp.java-----------*/
