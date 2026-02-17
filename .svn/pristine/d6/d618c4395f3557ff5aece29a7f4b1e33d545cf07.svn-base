/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T025X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T025XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  ISSUE_STATE,  RCPT_PERD_STRT_DT,  INT_RT_EFF_DT,  SETTL_DATE_IND,  INTEREST_RATE   FROM ";

	public void initialize() {
		setRowClass(T025XRow.class);
		setTableName("T025X");
		setTableId("025");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|A,0,CHAR,1,null,null,null,help/payoutBusinessRules/025.htm#COMPANY_CODE|U,0,CHAR,1,null,null,null,help/payoutBusinessRules/025.htm#COMPANY_CODE|T,0,CHAR,1,null,null,null,help/payoutBusinessRules/025.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|A,0,CHAR,1,null,null,null,help/payoutBusinessRules/025.htm#PRODUCT_PREFIX|U,0,CHAR,1,null,null,null,help/payoutBusinessRules/025.htm#PRODUCT_PREFIX|T,0,CHAR,1,null,null,null,help/payoutBusinessRules/025.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|A,0,CHAR,1,null,null,null,help/payoutBusinessRules/025.htm#TABLE_SUBSET|U,0,CHAR,1,null,null,null,help/payoutBusinessRules/025.htm#TABLE_SUBSET|T,0,CHAR,1,null,null,null,help/payoutBusinessRules/025.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIssueState","setIssueState","ISSUE_STATE,1,4,3,0,true|A,0,CHAR,0,null,null,null,help/payoutBusinessRules/025.htm#ISSUE_STATE|U,0,CHAR,0,null,null,null,help/payoutBusinessRules/025.htm#ISSUE_STATE|T,0,CHAR,0,null,null,null,help/payoutBusinessRules/025.htm#ISSUE_STATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRcptPerdStrtDt","setRcptPerdStrtDt","RCPT_PERD_STRT_DT,91,5,10,0,true|A,0,DATE,0,null,null,null,help/payoutBusinessRules/025.htm#RCPT_PERD_STRT_DT|U,0,DATE,0,null,null,null,help/payoutBusinessRules/025.htm#RCPT_PERD_STRT_DT|T,0,DATE,0,null,null,null,help/payoutBusinessRules/025.htm#RCPT_PERD_STRT_DT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getIntRtEffDt","setIntRtEffDt","INT_RT_EFF_DT,91,6,10,0,true|A,0,DATE,0,null,null,null,help/payoutBusinessRules/025.htm#INT_RT_EFF_DT|U,0,DATE,0,null,null,null,help/payoutBusinessRules/025.htm#INT_RT_EFF_DT|T,0,DATE,0,null,null,null,help/payoutBusinessRules/025.htm#INT_RT_EFF_DT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSettlDateInd","setSettlDateInd","SETTL_DATE_IND,1,7,1,0,true|A,0,CHAR,2,null,null,null,help/payoutBusinessRules/025.htm#SETTL_DATE_IND|U,0,CHAR,2,null,null,null,help/payoutBusinessRules/025.htm#SETTL_DATE_IND|T,0,CHAR,2,null,null,null,help/payoutBusinessRules/025.htm#SETTL_DATE_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getInterestRate","setInterestRate","INTEREST_RATE,3,8,5,3,false|A,0,DOUBLE,0,null,null,null,help/payoutBusinessRules/025.htm#INTEREST_RATE|U,0,DOUBLE,0,null,null,null,help/payoutBusinessRules/025.htm#INTEREST_RATE|T,0,DOUBLE,0,null,null,null,help/payoutBusinessRules/025.htm#INTEREST_RATE"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T025X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(RCPT_PERD_STRT_DT)  CONCAT  CHAR(INT_RT_EFF_DT)  CONCAT  SETTL_DATE_IND >= ?  ) ";
					else 
						pagingWhere = ".T025X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(RCPT_PERD_STRT_DT)  CONCAT  CHAR(INT_RT_EFF_DT)  CONCAT  SETTL_DATE_IND > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T025X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(RCPT_PERD_STRT_DT)  CONCAT  CHAR(INT_RT_EFF_DT)  CONCAT  SETTL_DATE_IND >= ?  ) ";
					else 
						pagingWhere = ".T025X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(RCPT_PERD_STRT_DT)  CONCAT  CHAR(INT_RT_EFF_DT)  CONCAT  SETTL_DATE_IND > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , ISSUE_STATE , RCPT_PERD_STRT_DT , INT_RT_EFF_DT , SETTL_DATE_IND"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T025X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(RCPT_PERD_STRT_DT)  CONCAT  CHAR(INT_RT_EFF_DT)  CONCAT  SETTL_DATE_IND < ?  ) ";
				else 
					pagingWhere = ".T025X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  ISSUE_STATE CONCAT  CHAR(RCPT_PERD_STRT_DT)  CONCAT  CHAR(INT_RT_EFF_DT)  CONCAT  SETTL_DATE_IND < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , ISSUE_STATE DESC  , RCPT_PERD_STRT_DT DESC  , INT_RT_EFF_DT DESC  , SETTL_DATE_IND DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T025X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, ISSUE_STATE, RCPT_PERD_STRT_DT, INT_RT_EFF_DT, SETTL_DATE_IND, INTEREST_RATE )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T025X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, ISSUE_STATE = ?, RCPT_PERD_STRT_DT = ?, INT_RT_EFF_DT = ?, SETTL_DATE_IND = ?, INTEREST_RATE = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND ISSUE_STATE = ?  AND RCPT_PERD_STRT_DT = ?  AND INT_RT_EFF_DT = ?  AND SETTL_DATE_IND = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T025X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND ISSUE_STATE = ?  AND RCPT_PERD_STRT_DT = ?  AND INT_RT_EFF_DT = ?  AND SETTL_DATE_IND = ? ");
		return sb.toString();
	}

}
/*------------End  T025XTableDescp.java-----------*/
