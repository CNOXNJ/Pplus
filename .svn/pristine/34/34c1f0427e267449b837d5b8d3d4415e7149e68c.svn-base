/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T031E*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T031EDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  POL_INCREASE_CODE,  SEX_CODE,  UNDER_BASIS_CODE,  SPECIAL_CLASS_CODE,  MAX_ISSUE_AGE,  MAX_DURATION,  MAX_ATTAINED_AGE,  MAX_COVERAGE_UNITS,  NO_LAPSE_IND,  FLAT_FEE,  CHG_PER_UNIT_COV,  PCT_COST_OF_RISK,  CONTAGION_FACTOR   FROM ";

	public void initialize() {
		setRowClass(T031ERow.class);
		setTableName("T031E");
		setTableId("031");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/031.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/031.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/universalLifeBusinessRules/031.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPolIncreaseCode","setPolIncreaseCode","POL_INCREASE_CODE,1,4,1,0,true|,0,CHAR,4,null,null,null,help/universalLifeBusinessRules/031.htm#POL_INCREASE_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSexCode","setSexCode","SEX_CODE,1,5,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/031.htm#SEX_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUnderBasisCode","setUnderBasisCode","UNDER_BASIS_CODE,1,6,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/031.htm#UNDER_BASIS_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSpecialClassCode","setSpecialClassCode","SPECIAL_CLASS_CODE,1,7,2,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/031.htm#SPECIAL_CLASS_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxIssueAge","setMaxIssueAge","MAX_ISSUE_AGE,3,8,3,0,true|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/031.htm#MAX_ISSUE_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxDuration","setMaxDuration","MAX_DURATION,3,9,3,0,true|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/031.htm#MAX_DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxAttainedAge","setMaxAttainedAge","MAX_ATTAINED_AGE,3,10,3,0,true|,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/031.htm#MAX_ATTAINED_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxCoverageUnits","setMaxCoverageUnits","MAX_COVERAGE_UNITS,3,11,11,5,true|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/031.htm#MAX_COVERAGE_UNITS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getNoLapseInd","setNoLapseInd","NO_LAPSE_IND,1,12,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/031.htm#NO_LAPSE_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlatFee","setFlatFee","FLAT_FEE,3,13,7,2,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/031.htm#FLAT_FEE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChgPerUnitCov","setChgPerUnitCov","CHG_PER_UNIT_COV,3,14,8,5,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/031.htm#CHG_PER_UNIT_COV"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPctCostOfRisk","setPctCostOfRisk","PCT_COST_OF_RISK,3,15,5,2,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/031.htm#PCT_COST_OF_RISK"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getContagionFactor","setContagionFactor","CONTAGION_FACTOR,3,16,8,5,false|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/031.htm#CONTAGION_FACTOR"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T031E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POL_INCREASE_CODE CONCAT  SEX_CODE CONCAT  UNDER_BASIS_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_ATTAINED_AGE)  CONCAT  CHAR(MAX_COVERAGE_UNITS)  CONCAT  NO_LAPSE_IND >= ?  ) ";
					else 
						pagingWhere = ".T031E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POL_INCREASE_CODE CONCAT  SEX_CODE CONCAT  UNDER_BASIS_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_ATTAINED_AGE)  CONCAT  CHAR(MAX_COVERAGE_UNITS)  CONCAT  NO_LAPSE_IND > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T031E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POL_INCREASE_CODE CONCAT  SEX_CODE CONCAT  UNDER_BASIS_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_ATTAINED_AGE)  CONCAT  CHAR(MAX_COVERAGE_UNITS)  CONCAT  NO_LAPSE_IND >= ?  ) ";
					else 
						pagingWhere = ".T031E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POL_INCREASE_CODE CONCAT  SEX_CODE CONCAT  UNDER_BASIS_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_ATTAINED_AGE)  CONCAT  CHAR(MAX_COVERAGE_UNITS)  CONCAT  NO_LAPSE_IND > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE , POL_INCREASE_CODE , SEX_CODE , UNDER_BASIS_CODE , SPECIAL_CLASS_CODE , MAX_ISSUE_AGE , MAX_DURATION , MAX_ATTAINED_AGE , MAX_COVERAGE_UNITS , NO_LAPSE_IND"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T031E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POL_INCREASE_CODE CONCAT  SEX_CODE CONCAT  UNDER_BASIS_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_ATTAINED_AGE)  CONCAT  CHAR(MAX_COVERAGE_UNITS)  CONCAT  NO_LAPSE_IND < ?  ) ";
				else 
					pagingWhere = ".T031E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  POL_INCREASE_CODE CONCAT  SEX_CODE CONCAT  UNDER_BASIS_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  CHAR(MAX_ISSUE_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(MAX_ATTAINED_AGE)  CONCAT  CHAR(MAX_COVERAGE_UNITS)  CONCAT  NO_LAPSE_IND < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , POL_INCREASE_CODE DESC  , SEX_CODE DESC  , UNDER_BASIS_CODE DESC  , SPECIAL_CLASS_CODE DESC  , MAX_ISSUE_AGE DESC  , MAX_DURATION DESC  , MAX_ATTAINED_AGE DESC  , MAX_COVERAGE_UNITS DESC  , NO_LAPSE_IND DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T031E ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, POL_INCREASE_CODE, SEX_CODE, UNDER_BASIS_CODE, SPECIAL_CLASS_CODE, MAX_ISSUE_AGE, MAX_DURATION, MAX_ATTAINED_AGE, MAX_COVERAGE_UNITS, NO_LAPSE_IND, FLAT_FEE, CHG_PER_UNIT_COV, PCT_COST_OF_RISK, CONTAGION_FACTOR )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T031E ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, POL_INCREASE_CODE = ?, SEX_CODE = ?, UNDER_BASIS_CODE = ?, SPECIAL_CLASS_CODE = ?, MAX_ISSUE_AGE = ?, MAX_DURATION = ?, MAX_ATTAINED_AGE = ?, MAX_COVERAGE_UNITS = ?, NO_LAPSE_IND = ?, FLAT_FEE = ?, CHG_PER_UNIT_COV = ?, PCT_COST_OF_RISK = ?, CONTAGION_FACTOR = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND POL_INCREASE_CODE = ?  AND SEX_CODE = ?  AND UNDER_BASIS_CODE = ?  AND SPECIAL_CLASS_CODE = ?  AND MAX_ISSUE_AGE = ?  AND MAX_DURATION = ?  AND MAX_ATTAINED_AGE = ?  AND MAX_COVERAGE_UNITS = ?  AND NO_LAPSE_IND = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T031E ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND POL_INCREASE_CODE = ?  AND SEX_CODE = ?  AND UNDER_BASIS_CODE = ?  AND SPECIAL_CLASS_CODE = ?  AND MAX_ISSUE_AGE = ?  AND MAX_DURATION = ?  AND MAX_ATTAINED_AGE = ?  AND MAX_COVERAGE_UNITS = ?  AND NO_LAPSE_IND = ? ");
		return sb.toString();
	}

}
/*------------End  T031ETableDescp.java-----------*/
