/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T036X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T036XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  EFFECTIVE_DATE,  MX_PLCY_DUR,  MAX_INCREASE_UNITS,  MAX_INCREASE_PCT,  MIN_INCREASE_UNITS,  MIN_INCREASE_PCT,  MAX_DECREASE_UNITS,  MAX_DECREASE_PCT,  MIN_DECREASE_UNITS,  MIN_DECREASE_PCT   FROM ";

	public void initialize() {
		setRowClass(T036XRow.class);
		setTableName("T036X");
		setTableId("036");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/036.htm#COMPANY_CODE|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/036.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/036.htm#PRODUCT_PREFIX|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/036.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/036.htm#TABLE_SUBSET|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/036.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|U,0,DATE,0,null,null,null,help/universalLifeBusinessRules/036.htm#EFFECTIVE_DATE|T,0,DATE,0,null,null,null,help/universalLifeBusinessRules/036.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMxPlcyDur","setMxPlcyDur","MX_PLCY_DUR,3,5,3,0,true|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/036.htm#MX_PLCY_DUR|T,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/036.htm#MX_PLCY_DUR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxIncreaseUnits","setMaxIncreaseUnits","MAX_INCREASE_UNITS,3,6,11,5,false|U,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MAX_INCREASE_UNITS|T,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MAX_INCREASE_UNITS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxIncreasePct","setMaxIncreasePct","MAX_INCREASE_PCT,3,7,5,2,false|U,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MAX_INCREASE_PCT|T,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MAX_INCREASE_PCT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinIncreaseUnits","setMinIncreaseUnits","MIN_INCREASE_UNITS,3,8,11,5,false|U,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MIN_INCREASE_UNITS|T,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MIN_INCREASE_UNITS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinIncreasePct","setMinIncreasePct","MIN_INCREASE_PCT,3,9,5,2,false|U,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MIN_INCREASE_PCT|T,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MIN_INCREASE_PCT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxDecreaseUnits","setMaxDecreaseUnits","MAX_DECREASE_UNITS,3,10,11,5,false|U,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MAX_DECREASE_UNITS|T,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MAX_DECREASE_UNITS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxDecreasePct","setMaxDecreasePct","MAX_DECREASE_PCT,3,11,5,2,false|U,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MAX_DECREASE_PCT|T,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MAX_DECREASE_PCT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinDecreaseUnits","setMinDecreaseUnits","MIN_DECREASE_UNITS,3,12,11,5,false|U,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MIN_DECREASE_UNITS|T,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MIN_DECREASE_UNITS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinDecreasePct","setMinDecreasePct","MIN_DECREASE_PCT,3,13,5,2,false|U,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MIN_DECREASE_PCT|T,0,DOUBLE,0,null,null,null,help/universalLifeBusinessRules/036.htm#MIN_DECREASE_PCT"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T036X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MX_PLCY_DUR)  >= ?  ) ";
					else 
						pagingWhere = ".T036X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MX_PLCY_DUR)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T036X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MX_PLCY_DUR)  >= ?  ) ";
					else 
						pagingWhere = ".T036X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MX_PLCY_DUR)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , EFFECTIVE_DATE , MX_PLCY_DUR"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T036X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MX_PLCY_DUR)  < ?  ) ";
				else 
					pagingWhere = ".T036X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  CHAR(MX_PLCY_DUR)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , MX_PLCY_DUR DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T036X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, EFFECTIVE_DATE, MX_PLCY_DUR, MAX_INCREASE_UNITS, MAX_INCREASE_PCT, MIN_INCREASE_UNITS, MIN_INCREASE_PCT, MAX_DECREASE_UNITS, MAX_DECREASE_PCT, MIN_DECREASE_UNITS, MIN_DECREASE_PCT )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T036X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, MX_PLCY_DUR = ?, MAX_INCREASE_UNITS = ?, MAX_INCREASE_PCT = ?, MIN_INCREASE_UNITS = ?, MIN_INCREASE_PCT = ?, MAX_DECREASE_UNITS = ?, MAX_DECREASE_PCT = ?, MIN_DECREASE_UNITS = ?, MIN_DECREASE_PCT = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND MX_PLCY_DUR = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T036X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND MX_PLCY_DUR = ? ");
		return sb.toString();
	}

}
/*------------End  T036XTableDescp.java-----------*/
