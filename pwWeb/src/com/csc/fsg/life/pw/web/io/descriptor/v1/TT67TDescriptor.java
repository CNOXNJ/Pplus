/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TT67T*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class TT67TDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  SEX_CODE,  SPECIAL_CLASS_CODE,  PREMIUM_CLASS_CODE,  MAXIMUM_AGE,  MAX_DURATION,  NET_SNGL_PREM_FCTR,  REPL_COST_NSP_FCTR   FROM ";

	public void initialize() {
		setRowClass(TT67TRow.class);
		setTableName("TT67T");
		setTableId("T67");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/traditionLifeBusinessRules/tt67.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/traditionLifeBusinessRules/tt67.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/traditionLifeBusinessRules/tt67.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSexCode","setSexCode","SEX_CODE,1,4,1,0,true|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt67.htm#SEX_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSpecialClassCode","setSpecialClassCode","SPECIAL_CLASS_CODE,1,5,2,0,true|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt67.htm#SPECIAL_CLASS_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPremiumClassCode","setPremiumClassCode","PREMIUM_CLASS_CODE,1,6,1,0,true|,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt67.htm#PREMIUM_CLASS_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaximumAge","setMaximumAge","MAXIMUM_AGE,3,7,3,0,true|,0,INTEGER,0,null,null,null,help/traditionLifeBusinessRules/tt67.htm#MAXIMUM_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxDuration","setMaxDuration","MAX_DURATION,3,8,3,0,true|,0,INTEGER,0,null,null,null,help/traditionLifeBusinessRules/tt67.htm#MAX_DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getNetSnglPremFctr","setNetSnglPremFctr","NET_SNGL_PREM_FCTR,3,9,11,7,false|,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/tt67.htm#NET_SNGL_PREM_FCTR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getReplCostNspFctr","setReplCostNspFctr","REPL_COST_NSP_FCTR,3,10,11,7,false|,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/tt67.htm#REPL_COST_NSP_FCTR"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TT67T WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  CHAR(MAXIMUM_AGE)  CONCAT  CHAR(MAX_DURATION)  >= ?  ) ";
					else 
						pagingWhere = ".TT67T WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  CHAR(MAXIMUM_AGE)  CONCAT  CHAR(MAX_DURATION)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".TT67T WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  CHAR(MAXIMUM_AGE)  CONCAT  CHAR(MAX_DURATION)  >= ?  ) ";
					else 
						pagingWhere = ".TT67T WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  CHAR(MAXIMUM_AGE)  CONCAT  CHAR(MAX_DURATION)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE , SEX_CODE , SPECIAL_CLASS_CODE , PREMIUM_CLASS_CODE , MAXIMUM_AGE , MAX_DURATION"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TT67T WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  CHAR(MAXIMUM_AGE)  CONCAT  CHAR(MAX_DURATION)  < ?  ) ";
				else 
					pagingWhere = ".TT67T WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  CHAR(MAXIMUM_AGE)  CONCAT  CHAR(MAX_DURATION)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , SEX_CODE DESC  , SPECIAL_CLASS_CODE DESC  , PREMIUM_CLASS_CODE DESC  , MAXIMUM_AGE DESC  , MAX_DURATION DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TT67T ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, SEX_CODE, SPECIAL_CLASS_CODE, PREMIUM_CLASS_CODE, MAXIMUM_AGE, MAX_DURATION, NET_SNGL_PREM_FCTR, REPL_COST_NSP_FCTR )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TT67T ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, SEX_CODE = ?, SPECIAL_CLASS_CODE = ?, PREMIUM_CLASS_CODE = ?, MAXIMUM_AGE = ?, MAX_DURATION = ?, NET_SNGL_PREM_FCTR = ?, REPL_COST_NSP_FCTR = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND SEX_CODE = ?  AND SPECIAL_CLASS_CODE = ?  AND PREMIUM_CLASS_CODE = ?  AND MAXIMUM_AGE = ?  AND MAX_DURATION = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TT67T ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND SEX_CODE = ?  AND SPECIAL_CLASS_CODE = ?  AND PREMIUM_CLASS_CODE = ?  AND MAXIMUM_AGE = ?  AND MAX_DURATION = ? ");
		return sb.toString();
	}

}
/*------------End  TT67TTableDescp.java-----------*/
