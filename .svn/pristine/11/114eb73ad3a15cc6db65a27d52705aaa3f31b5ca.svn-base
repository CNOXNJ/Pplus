/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T210B*/
package com.csc.fsg.life.pw.web.io.descriptor.wma;

import com.csc.fsg.life.pw.web.io.*;

public class T210BDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  STATUTORY_CODE,  LINE_OF_BUSINESS,  EFFECTIVE_DATE,  FUND_NUMBER_001,  FUND_NUMBER_002,  FUND_NUMBER_003,  FUND_NUMBER_004,  FUND_NUMBER_005,  FUND_NUMBER_006,  FUND_NUMBER_007,  FUND_NUMBER_008,  FUND_NUMBER_009,  FUND_NUMBER_010,  FUND_NUMBER_011,  FUND_NUMBER_012,  FUND_NUMBER_013,  FUND_NUMBER_014,  FUND_NUMBER_015,  FUND_NUMBER_016,  FUND_NUMBER_017,  FUND_NUMBER_018,  FUND_NUMBER_019,  FUND_NUMBER_020   FROM ";

	public void initialize() {
		setRowClass(T210BRow.class);
		setTableName("T210B");
		setTableId("210");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStatutoryCode","setStatutoryCode","STATUTORY_CODE,1,3,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLineOfBusiness","setLineOfBusiness","LINE_OF_BUSINESS,1,4,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,5,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber001","setFundNumber001","FUND_NUMBER_001,3,6,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber002","setFundNumber002","FUND_NUMBER_002,3,7,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber003","setFundNumber003","FUND_NUMBER_003,3,8,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber004","setFundNumber004","FUND_NUMBER_004,3,9,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber005","setFundNumber005","FUND_NUMBER_005,3,10,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber006","setFundNumber006","FUND_NUMBER_006,3,11,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber007","setFundNumber007","FUND_NUMBER_007,3,12,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber008","setFundNumber008","FUND_NUMBER_008,3,13,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber009","setFundNumber009","FUND_NUMBER_009,3,14,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber010","setFundNumber010","FUND_NUMBER_010,3,15,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber011","setFundNumber011","FUND_NUMBER_011,3,16,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber012","setFundNumber012","FUND_NUMBER_012,3,17,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber013","setFundNumber013","FUND_NUMBER_013,3,18,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber014","setFundNumber014","FUND_NUMBER_014,3,19,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber015","setFundNumber015","FUND_NUMBER_015,3,20,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber016","setFundNumber016","FUND_NUMBER_016,3,21,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber017","setFundNumber017","FUND_NUMBER_017,3,22,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber018","setFundNumber018","FUND_NUMBER_018,3,23,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber019","setFundNumber019","FUND_NUMBER_019,3,24,8,0,false|,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFundNumber020","setFundNumber020","FUND_NUMBER_020,3,25,8,0,false|,0,INTEGER,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T210B WHERE ( COMPANY_CODE = :company_code ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (STATUTORY_CODE > :statutory_code) OR  (STATUTORY_CODE = :statutory_code AND LINE_OF_BUSINESS > :line_of_business) OR  (STATUTORY_CODE = :statutory_code AND LINE_OF_BUSINESS = :line_of_business AND EFFECTIVE_DATE > :effective_date) OR (STATUTORY_CODE = :statutory_code AND LINE_OF_BUSINESS = :line_of_business AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".T210B WHERE ( COMPANY_CODE = :company_code ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (STATUTORY_CODE > :statutory_code) OR  (STATUTORY_CODE = :statutory_code AND LINE_OF_BUSINESS > :line_of_business) OR  (STATUTORY_CODE = :statutory_code AND LINE_OF_BUSINESS = :line_of_business AND EFFECTIVE_DATE > :effective_date)) ";
				else 
					 if (locator) 
						pagingWhere = ".T210B WHERE ( COMPANY_CODE = :company_code ) AND  ( (TABLE_SUBSET > :table_subset) OR  (TABLE_SUBSET = :table_subset AND STATUTORY_CODE > :statutory_code) OR  (TABLE_SUBSET = :table_subset AND STATUTORY_CODE = :statutory_code AND LINE_OF_BUSINESS > :line_of_business) OR  (TABLE_SUBSET = :table_subset AND STATUTORY_CODE = :statutory_code AND LINE_OF_BUSINESS = :line_of_business AND EFFECTIVE_DATE > :effective_date) OR (TABLE_SUBSET = :table_subset AND STATUTORY_CODE = :statutory_code AND LINE_OF_BUSINESS = :line_of_business AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".T210B WHERE ( COMPANY_CODE = :company_code ) AND  ( (TABLE_SUBSET > :table_subset) OR  (TABLE_SUBSET = :table_subset AND STATUTORY_CODE > :statutory_code) OR  (TABLE_SUBSET = :table_subset AND STATUTORY_CODE = :statutory_code AND LINE_OF_BUSINESS > :line_of_business) OR  (TABLE_SUBSET = :table_subset AND STATUTORY_CODE = :statutory_code AND LINE_OF_BUSINESS = :line_of_business AND EFFECTIVE_DATE > :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , STATUTORY_CODE , LINE_OF_BUSINESS , EFFECTIVE_DATE DESC"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T210B WHERE ( COMPANY_CODE = :company_code ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (STATUTORY_CODE < :statutory_code) OR  (STATUTORY_CODE = :statutory_code AND LINE_OF_BUSINESS < :line_of_business) OR  (STATUTORY_CODE = :statutory_code AND LINE_OF_BUSINESS = :line_of_business AND EFFECTIVE_DATE < :effective_date)) ";
				else 
					pagingWhere = ".T210B WHERE ( COMPANY_CODE = :company_code ) AND  ( (TABLE_SUBSET < :table_subset) OR  (TABLE_SUBSET = :table_subset AND STATUTORY_CODE < :statutory_code) OR  (TABLE_SUBSET = :table_subset AND STATUTORY_CODE = :statutory_code AND LINE_OF_BUSINESS < :line_of_business) OR  (TABLE_SUBSET = :table_subset AND STATUTORY_CODE = :statutory_code AND LINE_OF_BUSINESS = :line_of_business AND EFFECTIVE_DATE < :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , STATUTORY_CODE DESC  , LINE_OF_BUSINESS DESC  , EFFECTIVE_DATE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T210B ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, STATUTORY_CODE, LINE_OF_BUSINESS, EFFECTIVE_DATE, FUND_NUMBER_001, FUND_NUMBER_002, FUND_NUMBER_003, FUND_NUMBER_004, FUND_NUMBER_005, FUND_NUMBER_006, FUND_NUMBER_007, FUND_NUMBER_008, FUND_NUMBER_009, FUND_NUMBER_010, FUND_NUMBER_011, FUND_NUMBER_012, FUND_NUMBER_013, FUND_NUMBER_014, FUND_NUMBER_015, FUND_NUMBER_016, FUND_NUMBER_017, FUND_NUMBER_018, FUND_NUMBER_019, FUND_NUMBER_020 )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T210B ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, STATUTORY_CODE = ?, LINE_OF_BUSINESS = ?, EFFECTIVE_DATE = ?, FUND_NUMBER_001 = ?, FUND_NUMBER_002 = ?, FUND_NUMBER_003 = ?, FUND_NUMBER_004 = ?, FUND_NUMBER_005 = ?, FUND_NUMBER_006 = ?, FUND_NUMBER_007 = ?, FUND_NUMBER_008 = ?, FUND_NUMBER_009 = ?, FUND_NUMBER_010 = ?, FUND_NUMBER_011 = ?, FUND_NUMBER_012 = ?, FUND_NUMBER_013 = ?, FUND_NUMBER_014 = ?, FUND_NUMBER_015 = ?, FUND_NUMBER_016 = ?, FUND_NUMBER_017 = ?, FUND_NUMBER_018 = ?, FUND_NUMBER_019 = ?, FUND_NUMBER_020 = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND STATUTORY_CODE = ?  AND LINE_OF_BUSINESS = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T210B ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND STATUTORY_CODE = ?  AND LINE_OF_BUSINESS = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

}
/*------------End  T210BTableDescp.java-----------*/
