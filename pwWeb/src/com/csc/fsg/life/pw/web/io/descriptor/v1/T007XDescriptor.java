/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T007X*/
package com.csc.fsg.life.pw.web.io.descriptor.v1;

import com.csc.fsg.life.pw.web.io.*;

public class T007XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  EFFECTIVE_DATE,  PREM_WAIVER_IND,  ACCDT_DTH_BENE_IND,  GRNT_PURCH_OPT_IND,  COLA_IND,  ADDTL_INS_IND,  FAMILY_IND,  CHILD_IND,  SPOUSE_IND,  PRIMARY_INS_IND,  PUA_IND,  FLEX_TERM_IND,  POLICY_CONT_IND,  POL_SPLIT_OPT_IND,  ACC_BENE_IND,  TERM_IND,  ABR_RIDER_IND,  PW_NO_LPS_GUAR_MN,  PW_INC_LPS_GUAR_MN,  ADB_NO_LPS_GUAR_MN,  ADB_INC_LPS_GUAR_M,  GPO_NO_LPS_GUAR_MN,  GPO_INC_LPS_GUAR_M,  COL_NO_LPS_GUAR_MN,  COL_INC_LPS_GUAR_M,  ADI_NO_LPS_GUAR_MN,  ADI_INC_LPS_GUAR_M,  FAM_NO_LPS_GUAR_MN,  FAM_INC_LPS_GUAR_M,  CHI_NO_LPS_GUAR_MN,  CHI_INC_LPS_GUAR_M,  SPS_NO_LPS_GUAR_MN,  SPS_INC_LPS_GUAR_M,  TR_NO_LPS_GUAR_MN,  TR_INCR_LPS_GUAR_M,  AR_NO_LPS_GUAR_MN,  AR_INCR_LPS_GUAR_M   FROM ";

	public void initialize() {
		setRowClass(T007XRow.class);
		setTableName("T007X");
		setTableId("007");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/007.htm#COMPANY_CODE|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/007.htm#COMPANY_CODE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#PRODUCT_PREFIX|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/007.htm#PRODUCT_PREFIX"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|U,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/007.htm#TABLE_SUBSET|T,0,CHAR,1,null,null,null,help/universalLifeBusinessRules/007.htm#TABLE_SUBSET"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|U,0,DATE,0,null,null,null,help/universalLifeBusinessRules/007.htm#EFFECTIVE_DATE|T,0,DATE,0,null,null,null,help/universalLifeBusinessRules/007.htm#EFFECTIVE_DATE"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPremWaiverInd","setPremWaiverInd","PREM_WAIVER_IND,1,5,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#PREM_WAIVER_IND|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#PREM_WAIVER_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAccdtDthBeneInd","setAccdtDthBeneInd","ACCDT_DTH_BENE_IND,1,6,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#ACCDT_DTH_BENE_IND|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#ACCDT_DTH_BENE_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getGrntPurchOptInd","setGrntPurchOptInd","GRNT_PURCH_OPT_IND,1,7,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#GRNT_PURCH_OPT_IND|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#GRNT_PURCH_OPT_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getColaInd","setColaInd","COLA_IND,1,8,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#COLA_IND|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/007.htm#COLA_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAddtlInsInd","setAddtlInsInd","ADDTL_INS_IND,1,9,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#ADDTL_INS_IND|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#ADDTL_INS_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFamilyInd","setFamilyInd","FAMILY_IND,1,10,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#FAMILY_IND|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#FAMILY_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChildInd","setChildInd","CHILD_IND,1,11,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#CHILD_IND|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#CHILD_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSpouseInd","setSpouseInd","SPOUSE_IND,1,12,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#SPOUSE_IND|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#SPOUSE_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPrimaryInsInd","setPrimaryInsInd","PRIMARY_INS_IND,1,13,1,0,false|U,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt07.htm#PRIMARY_INS_IND|T,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt07.htm#PRIMARY_INS_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPuaInd","setPuaInd","PUA_IND,1,14,1,0,false|U,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt07.htm#PUA_IND|T,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt07.htm#PUA_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFlexTermInd","setFlexTermInd","FLEX_TERM_IND,1,15,1,0,false|U,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt07.htm#FLEX_TERM_IND|T,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt07.htm#FLEX_TERM_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPolicyContInd","setPolicyContInd","POLICY_CONT_IND,1,16,1,0,false|U,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt07.htm#POLICY_CONT_IND|T,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt07.htm#POLICY_CONT_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPolSplitOptInd","setPolSplitOptInd","POL_SPLIT_OPT_IND,1,17,1,0,false|U,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt07.htm#POL_SPLIT_OPT_IND|T,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt07.htm#POL_SPLIT_OPT_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAccBeneInd","setAccBeneInd","ACC_BENE_IND,1,18,1,0,false|U,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/007.htm#ACC_BENE_IND|T,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#ACC_BENE_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTermInd","setTermInd","TERM_IND,1,19,1,0,false|U,0,CHAR,0,null,null,null,help/universalLifeBusinessRules/007.htm#TERM_IND|T,0,CHAR,2,null,null,null,help/universalLifeBusinessRules/007.htm#TERM_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAbrRiderInd","setAbrRiderInd","ABR_RIDER_IND,1,20,1,0,false|U,0,CHAR,0,null,null,null,help/traditionLifeBusinessRules/tt07.htm#ABR_RIDER_IND|T,0,CHAR,2,null,null,null,help/traditionLifeBusinessRules/tt07.htm#ABR_RIDER_IND"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPwNoLpsGuarMn","setPwNoLpsGuarMn","PW_NO_LPS_GUAR_MN,3,21,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#PW_NO_LPS_GUAR_MN|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#PW_NO_LPS_GUAR_MN"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getPwIncLpsGuarMn","setPwIncLpsGuarMn","PW_INC_LPS_GUAR_MN,3,22,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#PW_INC_LPS_GUAR_MN|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#PW_INC_LPS_GUAR_MN"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdbNoLpsGuarMn","setAdbNoLpsGuarMn","ADB_NO_LPS_GUAR_MN,3,23,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#ADB_NO_LPS_GUAR_MN|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#ADB_NO_LPS_GUAR_MN"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdbIncLpsGuarM","setAdbIncLpsGuarM","ADB_INC_LPS_GUAR_M,3,24,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#ADB_INC_LPS_GUAR_M|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#ADB_INC_LPS_GUAR_M"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getGpoNoLpsGuarMn","setGpoNoLpsGuarMn","GPO_NO_LPS_GUAR_MN,3,25,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#GPO_NO_LPS_GUAR_MN|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#GPO_NO_LPS_GUAR_MN"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getGpoIncLpsGuarM","setGpoIncLpsGuarM","GPO_INC_LPS_GUAR_M,3,26,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#GPO_INC_LPS_GUAR_M|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#GPO_INC_LPS_GUAR_M"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getColNoLpsGuarMn","setColNoLpsGuarMn","COL_NO_LPS_GUAR_MN,3,27,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#COL_NO_LPS_GUAR_MN|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#COL_NO_LPS_GUAR_MN"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getColIncLpsGuarM","setColIncLpsGuarM","COL_INC_LPS_GUAR_M,3,28,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#COL_INC_LPS_GUAR_M|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#COL_INC_LPS_GUAR_M"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdiNoLpsGuarMn","setAdiNoLpsGuarMn","ADI_NO_LPS_GUAR_MN,3,29,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#ADI_NO_LPS_GUAR_MN|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#ADI_NO_LPS_GUAR_MN"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAdiIncLpsGuarM","setAdiIncLpsGuarM","ADI_INC_LPS_GUAR_M,3,30,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#ADI_INC_LPS_GUAR_M|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#ADI_INC_LPS_GUAR_M"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFamNoLpsGuarMn","setFamNoLpsGuarMn","FAM_NO_LPS_GUAR_MN,3,31,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#FAM_NO_LPS_GUAR_MN|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#FAM_NO_LPS_GUAR_MN"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getFamIncLpsGuarM","setFamIncLpsGuarM","FAM_INC_LPS_GUAR_M,3,32,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#FAM_INC_LPS_GUAR_M|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#FAM_INC_LPS_GUAR_M"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChiNoLpsGuarMn","setChiNoLpsGuarMn","CHI_NO_LPS_GUAR_MN,3,33,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#CHI_NO_LPS_GUAR_MN|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#CHI_NO_LPS_GUAR_MN"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getChiIncLpsGuarM","setChiIncLpsGuarM","CHI_INC_LPS_GUAR_M,3,34,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#CHI_INC_LPS_GUAR_M|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#CHI_INC_LPS_GUAR_M"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSpsNoLpsGuarMn","setSpsNoLpsGuarMn","SPS_NO_LPS_GUAR_MN,3,35,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#SPS_NO_LPS_GUAR_MN|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#SPS_NO_LPS_GUAR_MN"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getSpsIncLpsGuarM","setSpsIncLpsGuarM","SPS_INC_LPS_GUAR_M,3,36,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#SPS_INC_LPS_GUAR_M|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#SPS_INC_LPS_GUAR_M"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTrNoLpsGuarMn","setTrNoLpsGuarMn","TR_NO_LPS_GUAR_MN,3,37,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#TR_NO_LPS_GUAR_MN|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#TR_NO_LPS_GUAR_MN"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTrIncrLpsGuarM","setTrIncrLpsGuarM","TR_INCR_LPS_GUAR_M,3,38,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#TR_INCR_LPS_GUAR_M|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#TR_INCR_LPS_GUAR_M"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getArNoLpsGuarMn","setArNoLpsGuarMn","AR_NO_LPS_GUAR_MN,3,39,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#AR_NO_LPS_GUAR_MN|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#AR_NO_LPS_GUAR_MN"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getArIncrLpsGuarM","setArIncrLpsGuarM","AR_INCR_LPS_GUAR_M,3,40,3,0,false|U,0,INTEGER,0,null,null,null,help/universalLifeBusinessRules/007.htm#AR_INCR_LPS_GUAR_M|T,0,INTEGER,2,null,null,null,help/universalLifeBusinessRules/007.htm#AR_INCR_LPS_GUAR_M"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T007X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  >= ?  ) ";
					else 
						pagingWhere = ".T007X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  > ?  ) ";
				else 
					 if (locator) 
						pagingWhere = ".T007X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  >= ?  ) ";
					else 
						pagingWhere = ".T007X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  > ?  ) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , EFFECTIVE_DATE"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T007X WHERE ( COMPANY_CODE = ? ) AND ( TABLE_SUBSET = ? ) AND ( PRODUCT_PREFIX = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  < ?  ) ";
				else 
					pagingWhere = ".T007X WHERE ( COMPANY_CODE = ? ) AND (  COMPANY_CODE CONCAT  PRODUCT_PREFIX CONCAT  TABLE_SUBSET CONCAT  CHAR(EFFECTIVE_DATE)  < ?  ) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T007X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, EFFECTIVE_DATE, PREM_WAIVER_IND, ACCDT_DTH_BENE_IND, GRNT_PURCH_OPT_IND, COLA_IND, ADDTL_INS_IND, FAMILY_IND, CHILD_IND, SPOUSE_IND, PRIMARY_INS_IND, PUA_IND, FLEX_TERM_IND, POLICY_CONT_IND, POL_SPLIT_OPT_IND, ACC_BENE_IND, TERM_IND, ABR_RIDER_IND, PW_NO_LPS_GUAR_MN, PW_INC_LPS_GUAR_MN, ADB_NO_LPS_GUAR_MN, ADB_INC_LPS_GUAR_M, GPO_NO_LPS_GUAR_MN, GPO_INC_LPS_GUAR_M, COL_NO_LPS_GUAR_MN, COL_INC_LPS_GUAR_M, ADI_NO_LPS_GUAR_MN, ADI_INC_LPS_GUAR_M, FAM_NO_LPS_GUAR_MN, FAM_INC_LPS_GUAR_M, CHI_NO_LPS_GUAR_MN, CHI_INC_LPS_GUAR_M, SPS_NO_LPS_GUAR_MN, SPS_INC_LPS_GUAR_M, TR_NO_LPS_GUAR_MN, TR_INCR_LPS_GUAR_M, AR_NO_LPS_GUAR_MN, AR_INCR_LPS_GUAR_M )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T007X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, PREM_WAIVER_IND = ?, ACCDT_DTH_BENE_IND = ?, GRNT_PURCH_OPT_IND = ?, COLA_IND = ?, ADDTL_INS_IND = ?, FAMILY_IND = ?, CHILD_IND = ?, SPOUSE_IND = ?, PRIMARY_INS_IND = ?, PUA_IND = ?, FLEX_TERM_IND = ?, POLICY_CONT_IND = ?, POL_SPLIT_OPT_IND = ?, ACC_BENE_IND = ?, TERM_IND = ?, ABR_RIDER_IND = ?, PW_NO_LPS_GUAR_MN = ?, PW_INC_LPS_GUAR_MN = ?, ADB_NO_LPS_GUAR_MN = ?, ADB_INC_LPS_GUAR_M = ?, GPO_NO_LPS_GUAR_MN = ?, GPO_INC_LPS_GUAR_M = ?, COL_NO_LPS_GUAR_MN = ?, COL_INC_LPS_GUAR_M = ?, ADI_NO_LPS_GUAR_MN = ?, ADI_INC_LPS_GUAR_M = ?, FAM_NO_LPS_GUAR_MN = ?, FAM_INC_LPS_GUAR_M = ?, CHI_NO_LPS_GUAR_MN = ?, CHI_INC_LPS_GUAR_M = ?, SPS_NO_LPS_GUAR_MN = ?, SPS_INC_LPS_GUAR_M = ?, TR_NO_LPS_GUAR_MN = ?, TR_INCR_LPS_GUAR_M = ?, AR_NO_LPS_GUAR_MN = ?, AR_INCR_LPS_GUAR_M = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T007X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

}
/*------------End  T007XTableDescp.java-----------*/
