/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T048E*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T048EDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  COV_PLAN_CODE,  CALC_TYPE_IND,  SPECIAL_CLASS_CODE,  RATING_FACTOR,  LEV_VAR_IND,  RDR_BENE_SPEC_CLS,  RDR_BENE_COST_RISK,  RDR_BENE_ADM_LOAD,  RDR_BENE_SALE_LOAD   FROM ";

	public void initialize() {
		setRowClass(T048ERow.class);
		setTableName("T048E");
		setTableId("048");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/048.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/048.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/universalLifeBusinessRules/048.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCovPlanCode","setCovPlanCode","COV_PLAN_CODE,1,4,6,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/048.htm#COV_PLAN_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCalcTypeInd","setCalcTypeInd","CALC_TYPE_IND,1,5,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/048.htm#CALC_TYPE_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSpecialClassCode","setSpecialClassCode","SPECIAL_CLASS_CODE,1,6,2,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/048.htm#SPECIAL_CLASS_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRatingFactor","setRatingFactor","RATING_FACTOR,3,7,6,5,true|,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/048.htm#RATING_FACTOR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLevVarInd","setLevVarInd","LEV_VAR_IND,1,8,1,0,true|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/048.htm#LEV_VAR_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRdrBeneSpecCls","setRdrBeneSpecCls","RDR_BENE_SPEC_CLS,1,9,16,0,false|,0,CHAR,0,012,null,null,help/universalLifeBusinessRules/048.htm#RDR_BENE_SPEC_CLS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRdrBeneCostRisk","setRdrBeneCostRisk","RDR_BENE_COST_RISK,1,10,16,0,false|,0,CHAR,0,028,null,null,help/universalLifeBusinessRules/048.htm#RDR_BENE_COST_RISK"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRdrBeneAdmLoad","setRdrBeneAdmLoad","RDR_BENE_ADM_LOAD,1,11,16,0,false|,0,CHAR,0,031,1,null,help/universalLifeBusinessRules/048.htm#RDR_BENE_ADM_LOAD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRdrBeneSaleLoad","setRdrBeneSaleLoad","RDR_BENE_SALE_LOAD,1,12,16,0,false|,0,CHAR,0,031,2,null,help/universalLifeBusinessRules/048.htm#RDR_BENE_SALE_LOAD"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T048E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  COV_PLAN_CODE CONCAT  CALC_TYPE_IND CONCAT  SPECIAL_CLASS_CODE CONCAT  CHAR(RATING_FACTOR)  CONCAT  LEV_VAR_IND >= ?  ) ";
					else 
						pagingWhere = ".T048E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  COV_PLAN_CODE CONCAT  CALC_TYPE_IND CONCAT  SPECIAL_CLASS_CODE CONCAT  CHAR(RATING_FACTOR)  CONCAT  LEV_VAR_IND > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T048E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  COV_PLAN_CODE CONCAT  CALC_TYPE_IND CONCAT  SPECIAL_CLASS_CODE CONCAT  CHAR(RATING_FACTOR)  CONCAT  LEV_VAR_IND >= ?  ) ";
					else 
						pagingWhere = ".T048E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  COV_PLAN_CODE CONCAT  CALC_TYPE_IND CONCAT  SPECIAL_CLASS_CODE CONCAT  CHAR(RATING_FACTOR)  CONCAT  LEV_VAR_IND > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE , COV_PLAN_CODE , CALC_TYPE_IND , SPECIAL_CLASS_CODE , RATING_FACTOR , LEV_VAR_IND"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T048E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  COV_PLAN_CODE CONCAT  CALC_TYPE_IND CONCAT  SPECIAL_CLASS_CODE CONCAT  CHAR(RATING_FACTOR)  CONCAT  LEV_VAR_IND < ?  ) ";
				else 
					pagingWhere = ".T048E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  COV_PLAN_CODE CONCAT  CALC_TYPE_IND CONCAT  SPECIAL_CLASS_CODE CONCAT  CHAR(RATING_FACTOR)  CONCAT  LEV_VAR_IND < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , COV_PLAN_CODE DESC  , CALC_TYPE_IND DESC  , SPECIAL_CLASS_CODE DESC  , RATING_FACTOR DESC  , LEV_VAR_IND DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T048E ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, COV_PLAN_CODE, CALC_TYPE_IND, SPECIAL_CLASS_CODE, RATING_FACTOR, LEV_VAR_IND, RDR_BENE_SPEC_CLS, RDR_BENE_COST_RISK, RDR_BENE_ADM_LOAD, RDR_BENE_SALE_LOAD )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T048E ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, COV_PLAN_CODE = ?, CALC_TYPE_IND = ?, SPECIAL_CLASS_CODE = ?, RATING_FACTOR = ?, LEV_VAR_IND = ?, RDR_BENE_SPEC_CLS = ?, RDR_BENE_COST_RISK = ?, RDR_BENE_ADM_LOAD = ?, RDR_BENE_SALE_LOAD = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND COV_PLAN_CODE = ?  AND CALC_TYPE_IND = ?  AND SPECIAL_CLASS_CODE = ?  AND RATING_FACTOR = ?  AND LEV_VAR_IND = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T048E ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND COV_PLAN_CODE = ?  AND CALC_TYPE_IND = ?  AND SPECIAL_CLASS_CODE = ?  AND RATING_FACTOR = ?  AND LEV_VAR_IND = ? ");
		return sb.toString();
	}

}
/*------------End  T048ETableDescp.java-----------*/
