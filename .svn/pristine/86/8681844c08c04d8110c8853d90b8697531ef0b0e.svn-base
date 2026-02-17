/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T066X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T066XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  EFFECTIVE_DATE,  SEX_CODE,  SPECIAL_CLASS_CODE,  PREMIUM_CLASS_CODE,  MAX_AGE,  MAX_DURATION,  BEGIN_DURATION,  END_DURATION,  MAX_FACE_AMOUNT,  CSH_VAL_PER_THOUS   FROM ";

	public void initialize() {
		setRowClass(T066XRow.class);
		setTableName("T066X");
		setTableId("066");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/066.htm#COMPANY_CODE|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/066.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/066.htm#PRODUCT_PREFIX|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/066.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/066.htm#TABLE_SUBSET|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/066.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|U,0,DATE,0,null,null,null,help/universalLifeBusinessRules/066.htm#EFFECTIVE_DATE|T,0,DATE,0,null,null,null,help/universalLifeBusinessRules/066.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSexCode","setSexCode","SEX_CODE,1,5,1,0,true|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/066.htm#SEX_CODE|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/066.htm#SEX_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSpecialClassCode","setSpecialClassCode","SPECIAL_CLASS_CODE,1,6,2,0,true|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/066.htm#SPECIAL_CLASS_CODE|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/066.htm#SPECIAL_CLASS_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPremiumClassCode","setPremiumClassCode","PREMIUM_CLASS_CODE,1,7,1,0,true|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/066.htm#PREMIUM_CLASS_CODE|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/066.htm#PREMIUM_CLASS_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxAge","setMaxAge","MAX_AGE,3,8,3,0,true|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/066.htm#MAX_AGE|T,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/066.htm#MAX_AGE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxDuration","setMaxDuration","MAX_DURATION,3,9,3,0,true|U,0,INTEGER,2,null,null,null,help/traditionLifeBusinessRules/tt66.htm#MAX_DURATION|T,0,INTEGER,0,null,null,null,help/traditionLifeBusinessRules/tt66.htm#MAX_DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBeginDuration","setBeginDuration","BEGIN_DURATION,3,10,3,0,true|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/066.htm#BEGIN_DURATION|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/066.htm#BEGIN_DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEndDuration","setEndDuration","END_DURATION,3,11,3,0,true|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/066.htm#END_DURATION|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/066.htm#END_DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxFaceAmount","setMaxFaceAmount","MAX_FACE_AMOUNT,3,12,8,0,true|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/066.htm#MAX_FACE_AMOUNT|T,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/066.htm#MAX_FACE_AMOUNT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCshValPerThous","setCshValPerThous","CSH_VAL_PER_THOUS,3,13,8,4,false|U,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/066.htm#CSH_VAL_PER_THOUS|T,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/066.htm#CSH_VAL_PER_THOUS"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T066X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  CHAR(MAX_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(BEGIN_DURATION)  CONCAT  CHAR(END_DURATION)  CONCAT  CHAR(MAX_FACE_AMOUNT)  >= ?  ) ";
					else 
						pagingWhere = ".T066X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  CHAR(MAX_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(BEGIN_DURATION)  CONCAT  CHAR(END_DURATION)  CONCAT  CHAR(MAX_FACE_AMOUNT)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T066X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  CHAR(MAX_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(BEGIN_DURATION)  CONCAT  CHAR(END_DURATION)  CONCAT  CHAR(MAX_FACE_AMOUNT)  >= ?  ) ";
					else 
						pagingWhere = ".T066X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  CHAR(MAX_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(BEGIN_DURATION)  CONCAT  CHAR(END_DURATION)  CONCAT  CHAR(MAX_FACE_AMOUNT)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , EFFECTIVE_DATE , SEX_CODE , SPECIAL_CLASS_CODE , PREMIUM_CLASS_CODE , MAX_AGE , MAX_DURATION , BEGIN_DURATION , END_DURATION , MAX_FACE_AMOUNT"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T066X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  CHAR(MAX_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(BEGIN_DURATION)  CONCAT  CHAR(END_DURATION)  CONCAT  CHAR(MAX_FACE_AMOUNT)  < ?  ) ";
				else 
					pagingWhere = ".T066X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  SEX_CODE CONCAT  SPECIAL_CLASS_CODE CONCAT  PREMIUM_CLASS_CODE CONCAT  CHAR(MAX_AGE)  CONCAT  CHAR(MAX_DURATION)  CONCAT  CHAR(BEGIN_DURATION)  CONCAT  CHAR(END_DURATION)  CONCAT  CHAR(MAX_FACE_AMOUNT)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , SEX_CODE DESC  , SPECIAL_CLASS_CODE DESC  , PREMIUM_CLASS_CODE DESC  , MAX_AGE DESC  , MAX_DURATION DESC  , BEGIN_DURATION DESC  , END_DURATION DESC  , MAX_FACE_AMOUNT DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T066X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, EFFECTIVE_DATE, SEX_CODE, SPECIAL_CLASS_CODE, PREMIUM_CLASS_CODE, MAX_AGE, MAX_DURATION, BEGIN_DURATION, END_DURATION, MAX_FACE_AMOUNT, CSH_VAL_PER_THOUS )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T066X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, SEX_CODE = ?, SPECIAL_CLASS_CODE = ?, PREMIUM_CLASS_CODE = ?, MAX_AGE = ?, MAX_DURATION = ?, BEGIN_DURATION = ?, END_DURATION = ?, MAX_FACE_AMOUNT = ?, CSH_VAL_PER_THOUS = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND SEX_CODE = ?  AND SPECIAL_CLASS_CODE = ?  AND PREMIUM_CLASS_CODE = ?  AND MAX_AGE = ?  AND MAX_DURATION = ?  AND BEGIN_DURATION = ?  AND END_DURATION = ?  AND MAX_FACE_AMOUNT = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T066X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND SEX_CODE = ?  AND SPECIAL_CLASS_CODE = ?  AND PREMIUM_CLASS_CODE = ?  AND MAX_AGE = ?  AND MAX_DURATION = ?  AND BEGIN_DURATION = ?  AND END_DURATION = ?  AND MAX_FACE_AMOUNT = ? ");
		return sb.toString();
	}

}
/*------------End  T066XTableDescp.java-----------*/
