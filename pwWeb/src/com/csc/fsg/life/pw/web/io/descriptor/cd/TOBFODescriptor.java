/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TOBFO*/
package com.csc.fsg.life.pw.web.io.descriptor.cd;

import com.csc.fsg.life.pw.web.io.*;

public class TOBFODescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  STATE_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  LICENSE_LOA   FROM ";

	public void initialize() {
		setRowClass(TOBFORow.class);
		setTableName("TOBFO");
		setTableId("OBF");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateCode","setStateCode","STATE_CODE,1,2,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,3,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|,0,DATE,0,null,,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getLicenseLoa","setLicenseLoa","LICENSE_LOA,1,5,3,0,true|,0,CHAR,0,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TOBFO WHERE ( COMPANY_CODE = :company_code ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND EFFECTIVE_DATE = :effective_date AND LICENSE_LOA > :license_loa) OR (STATE_CODE = :state_code AND EFFECTIVE_DATE = :effective_date AND LICENSE_LOA = :license_loa ) ) ";
					else 
						pagingWhere = ".TOBFO WHERE ( COMPANY_CODE = :company_code ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND EFFECTIVE_DATE = :effective_date AND LICENSE_LOA > :license_loa)) ";
				else 
					 if (locator) 
						pagingWhere = ".TOBFO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND TABLE_SUBSET > :table_subset) OR  (STATE_CODE = :state_code AND TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND LICENSE_LOA > :license_loa) OR (STATE_CODE = :state_code AND TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND LICENSE_LOA = :license_loa ) ) ";
					else 
						pagingWhere = ".TOBFO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE > :state_code) OR  (STATE_CODE = :state_code AND TABLE_SUBSET > :table_subset) OR  (STATE_CODE = :state_code AND TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE > :effective_date) OR  (STATE_CODE = :state_code AND TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND LICENSE_LOA > :license_loa)) ";
		 order = " ORDER BY COMPANY_CODE , STATE_CODE , TABLE_SUBSET , EFFECTIVE_DATE DESC , LICENSE_LOA"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TOBFO WHERE ( COMPANY_CODE = :company_code ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (STATE_CODE < :state_code) OR  (STATE_CODE = :state_code AND EFFECTIVE_DATE < :effective_date) OR  (STATE_CODE = :state_code AND EFFECTIVE_DATE = :effective_date AND LICENSE_LOA < :license_loa)) ";
				else 
					pagingWhere = ".TOBFO WHERE ( COMPANY_CODE = :company_code ) AND  ( (STATE_CODE < :state_code) OR  (STATE_CODE = :state_code AND TABLE_SUBSET < :table_subset) OR  (STATE_CODE = :state_code AND TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE < :effective_date) OR  (STATE_CODE = :state_code AND TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND LICENSE_LOA < :license_loa)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , STATE_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , LICENSE_LOA DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TOBFO ( ");
		sb.append("COMPANY_CODE, STATE_CODE, TABLE_SUBSET, EFFECTIVE_DATE, LICENSE_LOA )");
		sb.append(" VALUES (?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TOBFO ");
		sb.append(" SET COMPANY_CODE = ?, STATE_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, LICENSE_LOA = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATE_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND LICENSE_LOA = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TOBFO ");
		sb.append(" WHERE COMPANY_CODE = ?  AND STATE_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND LICENSE_LOA = ? ");
		return sb.toString();
	}

}
/*------------End  TOBFOTableDescp.java-----------*/
