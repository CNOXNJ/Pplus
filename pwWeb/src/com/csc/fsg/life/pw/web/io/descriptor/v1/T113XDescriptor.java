/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T113X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T113XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  FAV_CODE,  FAV_EFFECTIVE_DATE,  FAV_FUND_NUMBER,  FAV_TERM_DATE,  FAV_NB_TERM_DATE,  FAV_FACTOR,  FAV_CALC_IND,  FAV_USE_INDICATOR,  FAV_DESCRIPTION,  ASSUM_INT_RATE_TBL   FROM ";

	public void initialize() {
		setRowClass(T113XRow.class);
		setTableName("T113X");
		setTableId("113");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/payoutBusinessRules/T113X.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFavCode","setFavCode","FAV_CODE,1,2,6,0,true|,0,CHAR,0,null,null,null,help/payoutBusinessRules/T113X.htm#FAV_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFavEffectiveDate","setFavEffectiveDate","FAV_EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,help/payoutBusinessRules/T113X.htm#FAV_EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFavFundNumber","setFavFundNumber","FAV_FUND_NUMBER,3,4,8,0,true|,0,CHAR,0,null,null,null,help/payoutBusinessRules/T113X.htm#FAV_FUND_NUMBER"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFavTermDate","setFavTermDate","FAV_TERM_DATE,91,5,10,0,false|,0,DATE,4,null,null,null,help/payoutBusinessRules/T113X.htm#FAV_TERM_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFavNbTermDate","setFavNbTermDate","FAV_NB_TERM_DATE,91,6,10,0,false|,0,DATE,4,null,null,null,help/payoutBusinessRules/T113X.htm#FAV_NB_TERM_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFavFactor","setFavFactor","FAV_FACTOR,3,7,11,8,false|,0,DOUBLE,4,null,null,null,help/payoutBusinessRules/T113X.htm#FAV_FACTOR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFavCalcInd","setFavCalcInd","FAV_CALC_IND,1,8,1,0,false|,0,CHAR,4,null,null,null,help/payoutBusinessRules/T113X.htm#FAV_CALC_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFavUseIndicator","setFavUseIndicator","FAV_USE_INDICATOR,1,9,1,0,false|,0,CHAR,0,null,null,null,help/payoutBusinessRules/T113X.htm#FAV_USE_INDICATOR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFavDescription","setFavDescription","FAV_DESCRIPTION,1,10,50,0,false|,0,CHAR,4,null,null,null,help/payoutBusinessRules/T113X.htm#FAV_DESCRIPTION"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAssumIntRateTbl","setAssumIntRateTbl","ASSUM_INT_RATE_TBL,1,11,16,0,false|,0,CHAR,2,null,null,null,help/payoutBusinessRules/T113X.htm#ASSUM_INT_RATE_TBL"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T113X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  FAV_CODE CONCAT  CHAR(FAV_EFFECTIVE_DATE)  CONCAT  CHAR(FAV_FUND_NUMBER)  >= ?  ) ";
					else 
						pagingWhere = ".T113X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  FAV_CODE CONCAT  CHAR(FAV_EFFECTIVE_DATE)  CONCAT  CHAR(FAV_FUND_NUMBER)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T113X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  FAV_CODE CONCAT  CHAR(FAV_EFFECTIVE_DATE)  CONCAT  CHAR(FAV_FUND_NUMBER)  >= ?  ) ";
					else 
						pagingWhere = ".T113X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  FAV_CODE CONCAT  CHAR(FAV_EFFECTIVE_DATE)  CONCAT  CHAR(FAV_FUND_NUMBER)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , FAV_CODE , FAV_EFFECTIVE_DATE , FAV_FUND_NUMBER"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T113X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  FAV_CODE CONCAT  CHAR(FAV_EFFECTIVE_DATE)  CONCAT  CHAR(FAV_FUND_NUMBER)  < ?  ) ";
				else 
					pagingWhere = ".T113X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  FAV_CODE CONCAT  CHAR(FAV_EFFECTIVE_DATE)  CONCAT  CHAR(FAV_FUND_NUMBER)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , FAV_CODE DESC  , FAV_EFFECTIVE_DATE DESC  , FAV_FUND_NUMBER DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T113X ( ");
		sb.append("COMPANY_CODE, FAV_CODE, FAV_EFFECTIVE_DATE, FAV_FUND_NUMBER, FAV_TERM_DATE, FAV_NB_TERM_DATE, FAV_FACTOR, FAV_CALC_IND, FAV_USE_INDICATOR, FAV_DESCRIPTION, ASSUM_INT_RATE_TBL )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T113X ");
		sb.append(" SET COMPANY_CODE = ?, FAV_CODE = ?, FAV_EFFECTIVE_DATE = ?, FAV_FUND_NUMBER = ?, FAV_TERM_DATE = ?, FAV_NB_TERM_DATE = ?, FAV_FACTOR = ?, FAV_CALC_IND = ?, FAV_USE_INDICATOR = ?, FAV_DESCRIPTION = ?, ASSUM_INT_RATE_TBL = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND FAV_CODE = ?  AND FAV_EFFECTIVE_DATE = ?  AND FAV_FUND_NUMBER = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T113X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND FAV_CODE = ?  AND FAV_EFFECTIVE_DATE = ?  AND FAV_FUND_NUMBER = ? ");
		return sb.toString();
	}

}
/*------------End  T113XTableDescp.java-----------*/
