/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T011X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T011XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  STATUTORY_CODE,  STATE_CODE,  MEMO_CODE,  APPROVAL_DATE,  FREE_LOOK_SUR_IND   FROM ";

	public void initialize() {
		setRowClass(T011XRow.class);
		setTableName("T011X");
		setTableId("011");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|A,0,CHAR,1,null,null,null,help/annuityBusinessRules/a11.htm#COMPANY_CODE|U,0,CHAR,1,null,null,null,help/annuityBusinessRules/a11.htm#COMPANY_CODE|H,0,CHAR,1,null,null,null,help/annuityBusinessRules/a11.htm#COMPANY_CODE|T,0,CHAR,1,null,null,null,help/annuityBusinessRules/a11.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|A,0,CHAR,1,null,null,null,help/annuityBusinessRules/a11.htm#T011X|U,0,CHAR,1,null,null,null,help/annuityBusinessRules/a11.htm#T011X|H,0,CHAR,1,null,null,null,help/annuityBusinessRules/a11.htm#T011X|T,0,CHAR,1,null,null,null,help/annuityBusinessRules/a11.htm#T011X"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|A,0,CHAR,1,null,null,null,help/annuityBusinessRules/a11.htm#TABLE_SUBSET|U,0,CHAR,1,null,null,null,help/annuityBusinessRules/a11.htm#TABLE_SUBSET|H,0,CHAR,1,null,null,null,help/annuityBusinessRules/a11.htm#TABLE_SUBSET|T,0,CHAR,1,null,null,null,help/annuityBusinessRules/a11.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStatutoryCode","setStatutoryCode","STATUTORY_CODE,1,4,3,0,true|A,0,CHAR,0,null,null,null,help/annuityBusinessRules/a11.htm#STATUTORY_CODE|U,0,CHAR,0,null,null,null,help/annuityBusinessRules/a11.htm#STATUTORY_CODE|H,0,CHAR,0,null,null,null,help/annuityBusinessRules/a11.htm#STATUTORY_CODE|T,0,CHAR,0,null,null,null,help/annuityBusinessRules/a11.htm#STATUTORY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateCode","setStateCode","STATE_CODE,1,5,3,0,true|A,0,CHAR,0,null,null,null,help/annuityBusinessRules/a11.htm#STATE_CODE|U,0,CHAR,0,null,null,null,help/annuityBusinessRules/a11.htm#STATE_CODE|H,0,CHAR,0,null,null,null,help/annuityBusinessRules/a11.htm#STATE_CODE|T,0,CHAR,0,null,null,null,help/annuityBusinessRules/a11.htm#STATE_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,6,2,0,true|A,0,CHAR,4,null,null,null,help/annuityBusinessRules/a11.htm#MEMO_CODE|U,0,CHAR,2,null,null,null,help/annuityBusinessRules/a11.htm#MEMO_CODE|H,0,CHAR,4,null,null,null,help/annuityBusinessRules/a11.htm#MEMO_CODE|T,0,CHAR,2,null,null,null,help/annuityBusinessRules/a11.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getApprovalDate","setApprovalDate","APPROVAL_DATE,91,7,10,0,false|A,0,DATE,0,null,null,null,help/annuityBusinessRules/a11.htm#APPROVAL_DATE|U,0,DATE,0,null,null,null,help/annuityBusinessRules/a11.htm#APPROVAL_DATE|H,0,DATE,0,null,null,null,help/annuityBusinessRules/a11.htm#APPROVAL_DATE|T,0,DATE,0,null,null,null,help/annuityBusinessRules/a11.htm#APPROVAL_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFreeLookSurInd","setFreeLookSurInd","FREE_LOOK_SUR_IND,1,8,1,0,false|A,0,CHAR,0,null,null,null,help/annuityBusinessRules/a11.htm#FREE_LOOK_SUR_IND|U,0,CHAR,0,null,null,null,help/annuityBusinessRules/a11.htm#FREE_LOOK_SUR_IND|H,0,CHAR,0,null,null,null,help/annuityBusinessRules/a11.htm#FREE_LOOK_SUR_IND|T,0,CHAR,2,null,null,null,help/annuityBusinessRules/a11.htm#FREE_LOOK_SUR_IND"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T011X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".T011X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  MEMO_CODE > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T011X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  MEMO_CODE >= ?  ) ";
					else 
						pagingWhere = ".T011X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  MEMO_CODE > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , STATUTORY_CODE , STATE_CODE , MEMO_CODE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T011X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  MEMO_CODE < ?  ) ";
				else 
					pagingWhere = ".T011X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  STATUTORY_CODE CONCAT  STATE_CODE CONCAT  MEMO_CODE < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , STATUTORY_CODE DESC  , STATE_CODE DESC  , MEMO_CODE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T011X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, STATUTORY_CODE, STATE_CODE, MEMO_CODE, APPROVAL_DATE, FREE_LOOK_SUR_IND )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T011X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, STATUTORY_CODE = ?, STATE_CODE = ?, MEMO_CODE = ?, APPROVAL_DATE = ?, FREE_LOOK_SUR_IND = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND STATUTORY_CODE = ?  AND STATE_CODE = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T011X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND STATUTORY_CODE = ?  AND STATE_CODE = ?  AND MEMO_CODE = ? ");
		return sb.toString();
	}

}
/*------------End  T011XTableDescp.java-----------*/
