/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  TTB4T*/
package com.csc.fsg.life.pw.web.io.descriptor.wma;

import com.csc.fsg.life.pw.web.io.*;

public class TTB4TDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  TABLE_SUBSET,  EFFECTIVE_DATE,  POLICY_STATUS,  SEX,  TRX_CODE,  PREMIUM_CLASS_CODE,  RTD_SPCL_PRM_CLASS,  MAX_AGE,  MAX_DURATION,  MAX_FACE_AMOUNT,  DIVIDEND_DECLARED,  PDUP_PCT_INCREASE,  PUAR_FLAT_CHARGE,  BAS_FLATCHG_PR_PAY,  BAS_FLATCHG_NONPRM   FROM ";

	public void initialize() {
		setRowClass(TTB4TRow.class);
		setTableName("TTB4T");
		setTableId("TB4");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,2,16,0,true|,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,3,10,0,true|,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPolicyStatus","setPolicyStatus","POLICY_STATUS,1,4,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSex","setSex","SEX,1,5,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTrxCode","setTrxCode","TRX_CODE,1,6,4,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPremiumClassCode","setPremiumClassCode","PREMIUM_CLASS_CODE,1,7,1,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getRtdSpclPrmClass","setRtdSpclPrmClass","RTD_SPCL_PRM_CLASS,1,8,2,0,true|,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxAge","setMaxAge","MAX_AGE,3,9,3,0,true|,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxDuration","setMaxDuration","MAX_DURATION,3,10,3,0,true|,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxFaceAmount","setMaxFaceAmount","MAX_FACE_AMOUNT,3,11,8,0,true|,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDividendDeclared","setDividendDeclared","DIVIDEND_DECLARED,3,12,8,5,false|,0,DOUBLE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPdupPctIncrease","setPdupPctIncrease","PDUP_PCT_INCREASE,3,13,5,2,false|,0,DOUBLE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPuarFlatCharge","setPuarFlatCharge","PUAR_FLAT_CHARGE,3,14,7,2,false|,0,DOUBLE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBasFlatchgPrPay","setBasFlatchgPrPay","BAS_FLATCHG_PR_PAY,3,15,9,2,false|,0,DOUBLE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getBasFlatchgNonprm","setBasFlatchgNonprm","BAS_FLATCHG_NONPRM,3,16,9,2,false|,0,DOUBLE,0,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".TTB4T WHERE ( COMPANY_CODE = :company_code ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (EFFECTIVE_DATE > :effective_date) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS > :policy_status) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX > :sex) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE > :trx_code) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE > :premium_class_code) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS > :rtd_spcl_prm_class) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE > :max_age) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE = :max_age AND MAX_DURATION > :max_duration) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE = :max_age AND MAX_DURATION = :max_duration AND MAX_FACE_AMOUNT > :max_face_amount) OR (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE = :max_age AND MAX_DURATION = :max_duration AND MAX_FACE_AMOUNT = :max_face_amount ) ) ";
					else 
						pagingWhere = ".TTB4T WHERE ( COMPANY_CODE = :company_code ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (EFFECTIVE_DATE > :effective_date) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS > :policy_status) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX > :sex) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE > :trx_code) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE > :premium_class_code) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS > :rtd_spcl_prm_class) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE > :max_age) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE = :max_age AND MAX_DURATION > :max_duration) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE = :max_age AND MAX_DURATION = :max_duration AND MAX_FACE_AMOUNT > :max_face_amount)) ";
				else 
					 if (locator) 
						pagingWhere = ".TTB4T WHERE ( COMPANY_CODE = :company_code ) AND  ( (TABLE_SUBSET > :table_subset) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE > :effective_date) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS > :policy_status) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX > :sex) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE > :trx_code) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE > :premium_class_code) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS > :rtd_spcl_prm_class) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE > :max_age) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE = :max_age AND MAX_DURATION > :max_duration) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE = :max_age AND MAX_DURATION = :max_duration AND MAX_FACE_AMOUNT > :max_face_amount) OR (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE = :max_age AND MAX_DURATION = :max_duration AND MAX_FACE_AMOUNT = :max_face_amount ) ) ";
					else 
						pagingWhere = ".TTB4T WHERE ( COMPANY_CODE = :company_code ) AND  ( (TABLE_SUBSET > :table_subset) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE > :effective_date) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS > :policy_status) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX > :sex) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE > :trx_code) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE > :premium_class_code) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS > :rtd_spcl_prm_class) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE > :max_age) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE = :max_age AND MAX_DURATION > :max_duration) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE = :max_age AND MAX_DURATION = :max_duration AND MAX_FACE_AMOUNT > :max_face_amount)) ";
		 order = " ORDER BY COMPANY_CODE , TABLE_SUBSET , EFFECTIVE_DATE DESC , POLICY_STATUS , SEX , TRX_CODE , PREMIUM_CLASS_CODE , RTD_SPCL_PRM_CLASS , MAX_AGE , MAX_DURATION , MAX_FACE_AMOUNT"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".TTB4T WHERE ( COMPANY_CODE = :company_code ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (EFFECTIVE_DATE < :effective_date) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS < :policy_status) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX < :sex) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE < :trx_code) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE < :premium_class_code) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS < :rtd_spcl_prm_class) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE < :max_age) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE = :max_age AND MAX_DURATION < :max_duration) OR  (EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE = :max_age AND MAX_DURATION = :max_duration AND MAX_FACE_AMOUNT < :max_face_amount)) ";
				else 
					pagingWhere = ".TTB4T WHERE ( COMPANY_CODE = :company_code ) AND  ( (TABLE_SUBSET < :table_subset) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE < :effective_date) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS < :policy_status) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX < :sex) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE < :trx_code) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE < :premium_class_code) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS < :rtd_spcl_prm_class) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE < :max_age) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE = :max_age AND MAX_DURATION < :max_duration) OR  (TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date AND POLICY_STATUS = :policy_status AND SEX = :sex AND TRX_CODE = :trx_code AND PREMIUM_CLASS_CODE = :premium_class_code AND RTD_SPCL_PRM_CLASS = :rtd_spcl_prm_class AND MAX_AGE = :max_age AND MAX_DURATION = :max_duration AND MAX_FACE_AMOUNT < :max_face_amount)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC  , POLICY_STATUS DESC  , SEX DESC  , TRX_CODE DESC  , PREMIUM_CLASS_CODE DESC  , RTD_SPCL_PRM_CLASS DESC  , MAX_AGE DESC  , MAX_DURATION DESC  , MAX_FACE_AMOUNT DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".TTB4T ( ");
		sb.append("COMPANY_CODE, TABLE_SUBSET, EFFECTIVE_DATE, POLICY_STATUS, SEX, TRX_CODE, PREMIUM_CLASS_CODE, RTD_SPCL_PRM_CLASS, MAX_AGE, MAX_DURATION, MAX_FACE_AMOUNT, DIVIDEND_DECLARED, PDUP_PCT_INCREASE, PUAR_FLAT_CHARGE, BAS_FLATCHG_PR_PAY, BAS_FLATCHG_NONPRM )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".TTB4T ");
		sb.append(" SET COMPANY_CODE = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, POLICY_STATUS = ?, SEX = ?, TRX_CODE = ?, PREMIUM_CLASS_CODE = ?, RTD_SPCL_PRM_CLASS = ?, MAX_AGE = ?, MAX_DURATION = ?, MAX_FACE_AMOUNT = ?, DIVIDEND_DECLARED = ?, PDUP_PCT_INCREASE = ?, PUAR_FLAT_CHARGE = ?, BAS_FLATCHG_PR_PAY = ?, BAS_FLATCHG_NONPRM = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND POLICY_STATUS = ?  AND SEX = ?  AND TRX_CODE = ?  AND PREMIUM_CLASS_CODE = ?  AND RTD_SPCL_PRM_CLASS = ?  AND MAX_AGE = ?  AND MAX_DURATION = ?  AND MAX_FACE_AMOUNT = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".TTB4T ");
		sb.append(" WHERE COMPANY_CODE = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ?  AND POLICY_STATUS = ?  AND SEX = ?  AND TRX_CODE = ?  AND PREMIUM_CLASS_CODE = ?  AND RTD_SPCL_PRM_CLASS = ?  AND MAX_AGE = ?  AND MAX_DURATION = ?  AND MAX_FACE_AMOUNT = ? ");
		return sb.toString();
	}

}
/*------------End  TTB4TTableDescp.java-----------*/
