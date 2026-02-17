/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T041E*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T041EDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  DEFAULT_OPTION,  ADV_LETTER_DAYS,  EXTENDED_BASIS,  EXTENDED_LIMIT,  GUAR_CVG_IND,  TERMINATION_BASIS,  DEATH_BEN_BASIS,  TERM_INIT_METHOD   FROM ";

	public void initialize() {
		setRowClass(T041ERow.class);
		setTableName("T041E");
		setTableId("041");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/041.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/041.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/universalLifeBusinessRules/041.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDefaultOption","setDefaultOption","DEFAULT_OPTION,1,4,1,0,false|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/041.htm#DEFAULT_OPTION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdvLetterDays","setAdvLetterDays","ADV_LETTER_DAYS,3,5,3,0,false|,0,DOUBLE,4,null,null,null,help/universalLifeBusinessRules/041.htm#ADV_LETTER_DAYS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getExtendedBasis","setExtendedBasis","EXTENDED_BASIS,1,6,1,0,false|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/041.htm#EXTENDED_BASIS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getExtendedLimit","setExtendedLimit","EXTENDED_LIMIT,3,7,3,0,false|,0,DOUBLE,4,null,null,null,help/universalLifeBusinessRules/041.htm#EXTENDED_LIMIT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getGuarCvgInd","setGuarCvgInd","GUAR_CVG_IND,1,8,1,0,false|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/041.htm#GUAR_CVG_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTerminationBasis","setTerminationBasis","TERMINATION_BASIS,1,9,2,0,false|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/041.htm#TERMINATION_BASIS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDeathBenBasis","setDeathBenBasis","DEATH_BEN_BASIS,1,10,2,0,false|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/041.htm#DEATH_BEN_BASIS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTermInitMethod","setTermInitMethod","TERM_INIT_METHOD,1,11,1,0,false|,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/041.htm#TERM_INIT_METHOD"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T041E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  >= ?  ) ";
					else 
						pagingWhere = ".T041E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T041E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  >= ?  ) ";
					else 
						pagingWhere = ".T041E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T041E WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  < ?  ) ";
				else 
					pagingWhere = ".T041E WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T041E ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, DEFAULT_OPTION, ADV_LETTER_DAYS, EXTENDED_BASIS, EXTENDED_LIMIT, GUAR_CVG_IND, TERMINATION_BASIS, DEATH_BEN_BASIS, TERM_INIT_METHOD )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T041E ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, DEFAULT_OPTION = ?, ADV_LETTER_DAYS = ?, EXTENDED_BASIS = ?, EXTENDED_LIMIT = ?, GUAR_CVG_IND = ?, TERMINATION_BASIS = ?, DEATH_BEN_BASIS = ?, TERM_INIT_METHOD = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T041E ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

}
/*------------End  T041ETableDescp.java-----------*/
