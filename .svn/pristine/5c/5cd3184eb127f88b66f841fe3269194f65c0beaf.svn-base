/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TTB4T*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class TTB4TDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  POLICY_STATUS,  SEX,  TRX_CODE,  PREMIUM_CLASS_CODE,  RTD_SPCL_PRM_CLASS,  MAX_AGE,  MAX_DURATION,  DIVIDEND_DECLARED,  PDUP_PCT_INCREASE,  PUAR_FLAT_CHARGE   FROM ";

	public void initialize() {
		setRowClass(TTB4TRow.class);
		setTableName("TTB4T");
		setTableId("TB4");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/traditionLifeBusinessRules/ttb4.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/traditionLifeBusinessRules/ttb4.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/traditionLifeBusinessRules/ttb4.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPolicyStatus","setPolicyStatus","POLICY_STATUS,1,4,1,0,true|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttb4.htm#POLICY_STATUS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSex","setSex","SEX,1,5,1,0,true|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttb4.htm#SEX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTrxCode","setTrxCode","TRX_CODE,1,6,4,0,true|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttb4.htm#TRX_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPremiumClassCode","setPremiumClassCode","PREMIUM_CLASS_CODE,1,7,1,0,true|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttb4.htm#PREMIUM_CLASS_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRtdSpclPrmClass","setRtdSpclPrmClass","RTD_SPCL_PRM_CLASS,1,8,2,0,true|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttb4.htm#RTD_SPCL_PRM_CLASS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxAge","setMaxAge","MAX_AGE,3,9,3,0,true|,0,INTEGER,0,null,null,null,help/traditionLifeBusinessRules/ttb4.htm#MAX_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxDuration","setMaxDuration","MAX_DURATION,3,10,3,0,true|,0,INTEGER,0,null,null,null,help/traditionLifeBusinessRules/ttb4.htm#MAX_DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDividendDeclared","setDividendDeclared","DIVIDEND_DECLARED,3,11,8,5,false|,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/ttb4.htm#DIVIDEND_DECLARED"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPdupPctIncrease","setPdupPctIncrease","PDUP_PCT_INCREASE,3,12,5,2,false|,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/ttb4.htm#PDUP_PCT_INCREASE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPuarFlatCharge","setPuarFlatCharge","PUAR_FLAT_CHARGE,3,13,7,2,false|,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/ttb4.htm#PUAR_FLAT_CHARGE"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TTB4T WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_STATUS CONCAT  SEX CONCAT  TRX_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  RTD_SPCL_PRM_CLASS CONCAT  CHAR(MAX_AGE)  CONCAT  CHAR(MAX_DURATION)  >= ?  ) ";
					else 
						pagingWhere = ".TTB4T WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_STATUS CONCAT  SEX CONCAT  TRX_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  RTD_SPCL_PRM_CLASS CONCAT  CHAR(MAX_AGE)  CONCAT  CHAR(MAX_DURATION)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TTB4T WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_STATUS CONCAT  SEX CONCAT  TRX_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  RTD_SPCL_PRM_CLASS CONCAT  CHAR(MAX_AGE)  CONCAT  CHAR(MAX_DURATION)  >= ?  ) ";
					else 
						pagingWhere = ".TTB4T WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_STATUS CONCAT  SEX CONCAT  TRX_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  RTD_SPCL_PRM_CLASS CONCAT  CHAR(MAX_AGE)  CONCAT  CHAR(MAX_DURATION)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE , POLICY_STATUS , SEX , TRX_CODE , PREMIUM_CLASS_CODE , RTD_SPCL_PRM_CLASS , MAX_AGE , MAX_DURATION"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TTB4T WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_STATUS CONCAT  SEX CONCAT  TRX_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  RTD_SPCL_PRM_CLASS CONCAT  CHAR(MAX_AGE)  CONCAT  CHAR(MAX_DURATION)  < ?  ) ";
				else 
					pagingWhere = ".TTB4T WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POLICY_STATUS CONCAT  SEX CONCAT  TRX_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  RTD_SPCL_PRM_CLASS CONCAT  CHAR(MAX_AGE)  CONCAT  CHAR(MAX_DURATION)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , POLICY_STATUS DESC  , SEX DESC  , TRX_CODE DESC  , PREMIUM_CLASS_CODE DESC  , RTD_SPCL_PRM_CLASS DESC  , MAX_AGE DESC  , MAX_DURATION DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TTB4T ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, POLICY_STATUS, SEX, TRX_CODE, PREMIUM_CLASS_CODE, RTD_SPCL_PRM_CLASS, MAX_AGE, MAX_DURATION, DIVIDEND_DECLARED, PDUP_PCT_INCREASE, PUAR_FLAT_CHARGE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TTB4T ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, POLICY_STATUS = ?, SEX = ?, TRX_CODE = ?, PREMIUM_CLASS_CODE = ?, RTD_SPCL_PRM_CLASS = ?, MAX_AGE = ?, MAX_DURATION = ?, DIVIDEND_DECLARED = ?, PDUP_PCT_INCREASE = ?, PUAR_FLAT_CHARGE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND POLICY_STATUS = ?  AND SEX = ?  AND TRX_CODE = ?  AND PREMIUM_CLASS_CODE = ?  AND RTD_SPCL_PRM_CLASS = ?  AND MAX_AGE = ?  AND MAX_DURATION = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TTB4T ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND POLICY_STATUS = ?  AND SEX = ?  AND TRX_CODE = ?  AND PREMIUM_CLASS_CODE = ?  AND RTD_SPCL_PRM_CLASS = ?  AND MAX_AGE = ?  AND MAX_DURATION = ? ");
		return sb.toString();
	}

}
/*------------End  TTB4TTableDescp.java-----------*/
