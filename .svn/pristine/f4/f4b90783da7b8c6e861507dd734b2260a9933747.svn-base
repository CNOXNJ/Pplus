/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T085X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T085XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  EFFECTIVE_DATE,  MX_ISSUE_AGE,  MX_ATAN_AGE,  MX_COV_DUR,  SEX_CODE,  DTH_BNFT_UNIT_VAL,  CON_AMT_PER_UNIT,  CON_FAM_SPSE_CPU,  CON_FAM_CHILD_CPU,  PUAR_IND,  PUAR_SCH_MAX_FACE,  PUAR_UNSCH_MX_FACE   FROM ";

	public void initialize() {
		setRowClass(T085XRow.class);
		setTableName("T085X");
		setTableId("085");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/085.htm#COMPANY_CODE|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/085.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/085.htm#PRODUCT_PREFIX|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/085.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/085.htm#TABLE_SUBSET|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/085.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|U,0,DATE,0,null,null,null,help/universalLifeBusinessRules/085.htm#EFFECTIVE_DATE|T,0,DATE,0,null,null,null,help/universalLifeBusinessRules/085.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMxIssueAge","setMxIssueAge","MX_ISSUE_AGE,3,5,3,0,true|U,0,INTEGER,0,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#MX_ISSUE_AGE|T,0,INTEGER,0,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#MX_ISSUE_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMxAtanAge","setMxAtanAge","MX_ATAN_AGE,3,6,3,0,true|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/085.htm#MX_ATAN_AGE|T,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/085.htm#MX_ATAN_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMxCovDur","setMxCovDur","MX_COV_DUR,3,7,4,0,true|U,0,INTEGER,2,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#MX_COV_DUR|T,0,INTEGER,0,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#MX_COV_DUR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSexCode","setSexCode","SEX_CODE,1,8,1,0,true|U,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#SEX_CODE|T,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#SEX_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDthBnftUnitVal","setDthBnftUnitVal","DTH_BNFT_UNIT_VAL,3,9,11,2,false|U,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/085.htm#DTH_BNFT_UNIT_VAL|T,0,DOUBLE,2,null,null,null,help/universalLifeBusinessRules/085.htm#DTH_BNFT_UNIT_VAL"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getConAmtPerUnit","setConAmtPerUnit","CON_AMT_PER_UNIT,3,10,7,2,false|U,0,DOUBLE,2,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#CON_AMT_PER_UNIT|T,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#CON_AMT_PER_UNIT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getConFamSpseCpu","setConFamSpseCpu","CON_FAM_SPSE_CPU,3,11,7,2,false|U,0,DOUBLE,2,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#CON_FAM_SPSE_CPU|T,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#CON_FAM_SPSE_CPU"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getConFamChildCpu","setConFamChildCpu","CON_FAM_CHILD_CPU,3,12,7,2,false|U,0,DOUBLE,2,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#CON_FAM_CHILD_CPU|T,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#CON_FAM_CHILD_CPU"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPuarInd","setPuarInd","PUAR_IND,1,13,1,0,false|U,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#PUAR_IND|T,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#PUAR_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPuarSchMaxFace","setPuarSchMaxFace","PUAR_SCH_MAX_FACE,3,14,7,2,false|U,0,DOUBLE,2,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#PUAR_SCH_MAX_FACE|T,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#PUAR_SCH_MAX_FACE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPuarUnschMxFace","setPuarUnschMxFace","PUAR_UNSCH_MX_FACE,3,15,7,2,false|U,0,DOUBLE,2,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#PUAR_UNSCH_MX_FACE|T,0,DOUBLE,0,null,null,null,help/traditionLifeBusinessRules/ttb8.htm#PUAR_UNSCH_MX_FACE"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T085X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MX_ISSUE_AGE)  CONCAT  CHAR(MX_ATAN_AGE)  CONCAT  CHAR(MX_COV_DUR)  CONCAT  SEX_CODE >= ?  ) ";
					else 
						pagingWhere = ".T085X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MX_ISSUE_AGE)  CONCAT  CHAR(MX_ATAN_AGE)  CONCAT  CHAR(MX_COV_DUR)  CONCAT  SEX_CODE > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T085X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MX_ISSUE_AGE)  CONCAT  CHAR(MX_ATAN_AGE)  CONCAT  CHAR(MX_COV_DUR)  CONCAT  SEX_CODE >= ?  ) ";
					else 
						pagingWhere = ".T085X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MX_ISSUE_AGE)  CONCAT  CHAR(MX_ATAN_AGE)  CONCAT  CHAR(MX_COV_DUR)  CONCAT  SEX_CODE > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , EFFECTIVE_DATE , MX_ISSUE_AGE , MX_ATAN_AGE , MX_COV_DUR , SEX_CODE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T085X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MX_ISSUE_AGE)  CONCAT  CHAR(MX_ATAN_AGE)  CONCAT  CHAR(MX_COV_DUR)  CONCAT  SEX_CODE < ?  ) ";
				else 
					pagingWhere = ".T085X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MX_ISSUE_AGE)  CONCAT  CHAR(MX_ATAN_AGE)  CONCAT  CHAR(MX_COV_DUR)  CONCAT  SEX_CODE < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , MX_ISSUE_AGE DESC  , MX_ATAN_AGE DESC  , MX_COV_DUR DESC  , SEX_CODE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T085X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, EFFECTIVE_DATE, MX_ISSUE_AGE, MX_ATAN_AGE, MX_COV_DUR, SEX_CODE, DTH_BNFT_UNIT_VAL, CON_AMT_PER_UNIT, CON_FAM_SPSE_CPU, CON_FAM_CHILD_CPU, PUAR_IND, PUAR_SCH_MAX_FACE, PUAR_UNSCH_MX_FACE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T085X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, MX_ISSUE_AGE = ?, MX_ATAN_AGE = ?, MX_COV_DUR = ?, SEX_CODE = ?, DTH_BNFT_UNIT_VAL = ?, CON_AMT_PER_UNIT = ?, CON_FAM_SPSE_CPU = ?, CON_FAM_CHILD_CPU = ?, PUAR_IND = ?, PUAR_SCH_MAX_FACE = ?, PUAR_UNSCH_MX_FACE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND MX_ISSUE_AGE = ?  AND MX_ATAN_AGE = ?  AND MX_COV_DUR = ?  AND SEX_CODE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T085X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND MX_ISSUE_AGE = ?  AND MX_ATAN_AGE = ?  AND MX_COV_DUR = ?  AND SEX_CODE = ? ");
		return sb.toString();
	}

}
/*------------End  T085XTableDescp.java-----------*/
