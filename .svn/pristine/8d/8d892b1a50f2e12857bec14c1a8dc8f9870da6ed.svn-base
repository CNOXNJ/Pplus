/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T026X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T026XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  ISSUE_STATE,  EFFECTIVE_DATE,  MAXIMUM_DURATION,  MX_CAL_YY,  GUAR_INT_RT   FROM ";

	public void initialize() {
		setRowClass(T026XRow.class);
		setTableName("T026X");
		setTableId("026");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|A,0,CHAR,1,null,null,null,help/annuityBusinessRules/a26.htm#COMPANY_CODE|U,0,CHAR,1,null,null,null,help/annuityBusinessRules/a26.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|A,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/026.htm#PRODUCT_PREFIX|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/026.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|A,0,CHAR,1,null,null,null,help/annuityBusinessRules/a26.htm#TABLE_SUBSET|U,0,CHAR,1,null,null,null,help/annuityBusinessRules/a26.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIssueState","setIssueState","ISSUE_STATE,1,4,3,0,true|A,0,CHAR,0,null,null,null,help/annuityBusinessRules/a26.htm#ISSUE_STATE|U,0,CHAR,0,null,null,null,help/annuityBusinessRules/a26.htm#ISSUE_STATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,5,10,0,true|A,0,DATE,0,null,null,null,help/annuityBusinessRules/a26.htm#EFFECTIVE_DATE|U,0,DATE,0,null,null,null,help/annuityBusinessRules/a26.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaximumDuration","setMaximumDuration","MAXIMUM_DURATION,3,6,3,0,true|A,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a26.htm#MAXIMUM_DURATION|U,0,INTEGER,0,null,null,null,help/annuityBusinessRules/a26.htm#MAXIMUM_DURATION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMxCalYy","setMxCalYy","MX_CAL_YY,3,7,5,0,true|A,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/026.htm#MX_CAL_YY|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/026.htm#MX_CAL_YY"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getGuarIntRt","setGuarIntRt","GUAR_INT_RT,3,8,5,3,false|A,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a26.htm#GUAR_INT_RT|U,0,DOUBLE,0,null,null,null,help/annuityBusinessRules/a26.htm#GUAR_INT_RT"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T026X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAXIMUM_DURATION)  CONCAT  CHAR(MX_CAL_YY)  >= ?  ) ";
					else 
						pagingWhere = ".T026X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAXIMUM_DURATION)  CONCAT  CHAR(MX_CAL_YY)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T026X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAXIMUM_DURATION)  CONCAT  CHAR(MX_CAL_YY)  >= ?  ) ";
					else 
						pagingWhere = ".T026X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAXIMUM_DURATION)  CONCAT  CHAR(MX_CAL_YY)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , ISSUE_STATE , EFFECTIVE_DATE , MAXIMUM_DURATION , MX_CAL_YY"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T026X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAXIMUM_DURATION)  CONCAT  CHAR(MX_CAL_YY)  < ?  ) ";
				else 
					pagingWhere = ".T026X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MAXIMUM_DURATION)  CONCAT  CHAR(MX_CAL_YY)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , ISSUE_STATE DESC  , EFFECTIVE_DATE DESC  , MAXIMUM_DURATION DESC  , MX_CAL_YY DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T026X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, ISSUE_STATE, EFFECTIVE_DATE, MAXIMUM_DURATION, MX_CAL_YY, GUAR_INT_RT )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T026X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, ISSUE_STATE = ?, EFFECTIVE_DATE = ?, MAXIMUM_DURATION = ?, MX_CAL_YY = ?, GUAR_INT_RT = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND ISSUE_STATE = ?  AND EFFECTIVE_DATE = ?  AND MAXIMUM_DURATION = ?  AND MX_CAL_YY = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T026X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND ISSUE_STATE = ?  AND EFFECTIVE_DATE = ?  AND MAXIMUM_DURATION = ?  AND MX_CAL_YY = ? ");
		return sb.toString();
	}

}
/*------------End  T026XTableDescp.java-----------*/
