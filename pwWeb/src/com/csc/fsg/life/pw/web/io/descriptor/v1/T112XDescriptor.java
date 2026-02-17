/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T112X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T112XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  PRODUCT_SUFFIX,  STATE_CODE,  EFFECTIVE_DATE,  FILING_STATUS,  NUM_EXEMPTIONS,  QUALIFIED_IND,  TRANSACTION_CODE,  DISTRIBUTION_CODE,  MEMO_CODE,  TAXABLE_GAIN_AMT,  MAND_INDICATOR,  OVERRIDE_INDICATOR,  TAX_METHOD,  BANDING_METHOD,  FLAT_AMOUNT,  WITHHOLDING_PCT,  OVER_AMOUNT,  STD_DEDUCT_AMT,  STD_DEDUCT_PCT,  STD_DEDUCT_MIN_AMT,  STD_DEDUCT_MAX_AMT,  EXEMPTION_AMT,  ADDL_EXEMPT_AMT,  MIN_WITHHOLD_AMT,  MIN_CHECK_AMT   FROM ";

	public void initialize() {
		setRowClass(T112XRow.class);
		setTableName("T112X");
		setTableId("112");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,help/architectureCommonTables/112.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/112.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductSuffix","setProductSuffix","PRODUCT_SUFFIX,1,3,1,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/112.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStateCode","setStateCode","STATE_CODE,1,4,3,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/112.htm#STATE_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,5,10,0,true|,0,DATE,0,null,null,null,help/architectureCommonTables/112.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFilingStatus","setFilingStatus","FILING_STATUS,1,6,1,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/112.htm#FILING_STATUS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getNumExemptions","setNumExemptions","NUM_EXEMPTIONS,3,7,2,0,true|,0,INTEGER,0,null,null,null,help/architectureCommonTables/112.htm#NUM_EXEMPTIONS"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getQualifiedInd","setQualifiedInd","QUALIFIED_IND,1,8,1,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/112.htm#QUALIFIED_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTransactionCode","setTransactionCode","TRANSACTION_CODE,1,9,4,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/112.htm#TRANSACTION_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDistributionCode","setDistributionCode","DISTRIBUTION_CODE,1,10,1,0,true|,0,CHAR,0,null,null,null,help/architectureCommonTables/112.htm#DISTRIBUTION_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMemoCode","setMemoCode","MEMO_CODE,1,11,2,0,true|,0,CHAR,4,null,null,null,help/architectureCommonTables/112.htm#MEMO_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTaxableGainAmt","setTaxableGainAmt","TAXABLE_GAIN_AMT,3,12,11,2,true|,0,DOUBLE,0,null,null,null,help/architectureCommonTables/112.htm#TAXABLE_GAIN_AMT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMandIndicator","setMandIndicator","MAND_INDICATOR,1,13,1,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/112.htm#MAND_INDICATOR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOverrideIndicator","setOverrideIndicator","OVERRIDE_INDICATOR,1,14,1,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/112.htm#OVERRIDE_INDICATOR"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTaxMethod","setTaxMethod","TAX_METHOD,1,15,1,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/112.htm#TAX_METHOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBandingMethod","setBandingMethod","BANDING_METHOD,1,16,1,0,false|,0,CHAR,0,null,null,null,help/architectureCommonTables/112.htm#BANDING_METHOD"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlatAmount","setFlatAmount","FLAT_AMOUNT,3,17,11,2,false|,0,DOUBLE,0,null,null,null,help/architectureCommonTables/112.htm#FLAT_AMOUNT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getWithholdingPct","setWithholdingPct","WITHHOLDING_PCT,3,18,5,3,false|,0,DOUBLE,0,null,null,null,help/architectureCommonTables/112.htm#WITHHOLDING_PCT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOverAmount","setOverAmount","OVER_AMOUNT,3,19,11,2,false|,0,DOUBLE,0,null,null,null,help/architectureCommonTables/112.htm#OVER_AMOUNT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStdDeductAmt","setStdDeductAmt","STD_DEDUCT_AMT,3,20,11,2,false|,0,DOUBLE,0,null,null,null,help/architectureCommonTables/112.htm#STD_DEDUCT_AMT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStdDeductPct","setStdDeductPct","STD_DEDUCT_PCT,3,21,5,3,false|,0,DOUBLE,0,null,null,null,help/architectureCommonTables/112.htm#STD_DEDUCT_PCT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStdDeductMinAmt","setStdDeductMinAmt","STD_DEDUCT_MIN_AMT,3,22,11,2,false|,0,DOUBLE,0,null,null,null,help/architectureCommonTables/112.htm#STD_DEDUCT_MIN_AMT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getStdDeductMaxAmt","setStdDeductMaxAmt","STD_DEDUCT_MAX_AMT,3,23,11,2,false|,0,DOUBLE,0,null,null,null,help/architectureCommonTables/112.htm#STD_DEDUCT_MAX_AMT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getExemptionAmt","setExemptionAmt","EXEMPTION_AMT,3,24,11,2,false|,0,DOUBLE,0,null,null,null,help/architectureCommonTables/112.htm#EXEMPTION_AMT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAddlExemptAmt","setAddlExemptAmt","ADDL_EXEMPT_AMT,3,25,11,2,false|,0,DOUBLE,0,null,null,null,help/architectureCommonTables/112.htm#ADDL_EXEMPT_AMT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinWithholdAmt","setMinWithholdAmt","MIN_WITHHOLD_AMT,3,26,11,2,false|,0,DOUBLE,0,null,null,null,help/architectureCommonTables/112.htm#MIN_WITHHOLD_AMT"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinCheckAmt","setMinCheckAmt","MIN_CHECK_AMT,3,27,11,2,false|,0,DOUBLE,0,null,null,null,help/architectureCommonTables/112.htm#MIN_CHECK_AMT"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T112X WHERE ( COMPANY_CODE = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  PRODUCT_SUFFIX CONCAT  STATE_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  FILING_STATUS CONCAT  CHAR(NUM_EXEMPTIONS)  CONCAT  QUALIFIED_IND CONCAT  TRANSACTION_CODE CONCAT  DISTRIBUTION_CODE CONCAT  MEMO_CODE CONCAT  CHAR(TAXABLE_GAIN_AMT)  >= ?  ) ";
					else 
						pagingWhere = ".T112X WHERE ( COMPANY_CODE = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  PRODUCT_SUFFIX CONCAT  STATE_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  FILING_STATUS CONCAT  CHAR(NUM_EXEMPTIONS)  CONCAT  QUALIFIED_IND CONCAT  TRANSACTION_CODE CONCAT  DISTRIBUTION_CODE CONCAT  MEMO_CODE CONCAT  CHAR(TAXABLE_GAIN_AMT)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T112X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  PRODUCT_SUFFIX CONCAT  STATE_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  FILING_STATUS CONCAT  CHAR(NUM_EXEMPTIONS)  CONCAT  QUALIFIED_IND CONCAT  TRANSACTION_CODE CONCAT  DISTRIBUTION_CODE CONCAT  MEMO_CODE CONCAT  CHAR(TAXABLE_GAIN_AMT)  >= ?  ) ";
					else 
						pagingWhere = ".T112X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  PRODUCT_SUFFIX CONCAT  STATE_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  FILING_STATUS CONCAT  CHAR(NUM_EXEMPTIONS)  CONCAT  QUALIFIED_IND CONCAT  TRANSACTION_CODE CONCAT  DISTRIBUTION_CODE CONCAT  MEMO_CODE CONCAT  CHAR(TAXABLE_GAIN_AMT)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , PRODUCT_SUFFIX , STATE_CODE , EFFECTIVE_DATE , FILING_STATUS , NUM_EXEMPTIONS , QUALIFIED_IND , TRANSACTION_CODE , DISTRIBUTION_CODE , MEMO_CODE , TAXABLE_GAIN_AMT"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T112X WHERE ( COMPANY_CODE = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  PRODUCT_SUFFIX CONCAT  STATE_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  FILING_STATUS CONCAT  CHAR(NUM_EXEMPTIONS)  CONCAT  QUALIFIED_IND CONCAT  TRANSACTION_CODE CONCAT  DISTRIBUTION_CODE CONCAT  MEMO_CODE CONCAT  CHAR(TAXABLE_GAIN_AMT)  < ?  ) ";
				else 
					pagingWhere = ".T112X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  PRODUCT_SUFFIX CONCAT  STATE_CODE CONCAT  CHAR(EFFECTIVE_DATE)  CONCAT  FILING_STATUS CONCAT  CHAR(NUM_EXEMPTIONS)  CONCAT  QUALIFIED_IND CONCAT  TRANSACTION_CODE CONCAT  DISTRIBUTION_CODE CONCAT  MEMO_CODE CONCAT  CHAR(TAXABLE_GAIN_AMT)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , PRODUCT_SUFFIX DESC  , STATE_CODE DESC  , EFFECTIVE_DATE DESC  , FILING_STATUS DESC  , NUM_EXEMPTIONS DESC  , QUALIFIED_IND DESC  , TRANSACTION_CODE DESC  , DISTRIBUTION_CODE DESC  , MEMO_CODE DESC  , TAXABLE_GAIN_AMT DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T112X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, PRODUCT_SUFFIX, STATE_CODE, EFFECTIVE_DATE, FILING_STATUS, NUM_EXEMPTIONS, QUALIFIED_IND, TRANSACTION_CODE, DISTRIBUTION_CODE, MEMO_CODE, TAXABLE_GAIN_AMT, MAND_INDICATOR, OVERRIDE_INDICATOR, TAX_METHOD, BANDING_METHOD, FLAT_AMOUNT, WITHHOLDING_PCT, OVER_AMOUNT, STD_DEDUCT_AMT, STD_DEDUCT_PCT, STD_DEDUCT_MIN_AMT, STD_DEDUCT_MAX_AMT, EXEMPTION_AMT, ADDL_EXEMPT_AMT, MIN_WITHHOLD_AMT, MIN_CHECK_AMT )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T112X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, PRODUCT_SUFFIX = ?, STATE_CODE = ?, EFFECTIVE_DATE = ?, FILING_STATUS = ?, NUM_EXEMPTIONS = ?, QUALIFIED_IND = ?, TRANSACTION_CODE = ?, DISTRIBUTION_CODE = ?, MEMO_CODE = ?, TAXABLE_GAIN_AMT = ?, MAND_INDICATOR = ?, OVERRIDE_INDICATOR = ?, TAX_METHOD = ?, BANDING_METHOD = ?, FLAT_AMOUNT = ?, WITHHOLDING_PCT = ?, OVER_AMOUNT = ?, STD_DEDUCT_AMT = ?, STD_DEDUCT_PCT = ?, STD_DEDUCT_MIN_AMT = ?, STD_DEDUCT_MAX_AMT = ?, EXEMPTION_AMT = ?, ADDL_EXEMPT_AMT = ?, MIN_WITHHOLD_AMT = ?, MIN_CHECK_AMT = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND PRODUCT_SUFFIX = ?  AND STATE_CODE = ?  AND EFFECTIVE_DATE = ?  AND FILING_STATUS = ?  AND NUM_EXEMPTIONS = ?  AND QUALIFIED_IND = ?  AND TRANSACTION_CODE = ?  AND DISTRIBUTION_CODE = ?  AND MEMO_CODE = ?  AND TAXABLE_GAIN_AMT = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T112X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND PRODUCT_SUFFIX = ?  AND STATE_CODE = ?  AND EFFECTIVE_DATE = ?  AND FILING_STATUS = ?  AND NUM_EXEMPTIONS = ?  AND QUALIFIED_IND = ?  AND TRANSACTION_CODE = ?  AND DISTRIBUTION_CODE = ?  AND MEMO_CODE = ?  AND TAXABLE_GAIN_AMT = ? ");
		return sb.toString();
	}

}
/*------------End  T112XTableDescp.java-----------*/
