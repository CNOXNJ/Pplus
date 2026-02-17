/*
* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL
* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR
* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF
* CSC FINANCIAL SERVICES GROUP.
*/
/*------------Starting  T021X*/
package com.csc.fsg.life.pw.web.io.descriptor.wma;

import com.csc.fsg.life.pw.web.io.*;

public class T021XDescriptor extends TableDescriptor{

	private static final String pagingSql = "SELECT COMPANY_CODE,  PRODUCT_PREFIX,  TABLE_SUBSET,  EFFECTIVE_DATE,  MAX_AMT_AVAILABLE,  UNSCHED_ADJ_RULE,  MIN_AVAIL_UNS_OFF,  WAITING_PERIOD,  TOT_REF_OFF_ALLWD,  TOTAL_OFF_ALLWD,  CONS_OFF_REF_ALLWD,  DECR_TERM_CODE,  OFFERING_DAYS,  AVAILABLE_DAYS,  MIN_ISSUE_AGE,  MAX_ISSUE_AGE,  OFFERING_BASIS,  NUMBER_OF_OCCURS,  OFFER_AGE_DUR_01,  MAX_OFFER_PCT_01,  OFFERING_AMT_01,  MINIMUM_AMT_01,  OFFER_AGE_DUR_02,  MAX_OFFER_PCT_02,  OFFERING_AMT_02,  MINIMUM_AMT_02,  OFFER_AGE_DUR_03,  MAX_OFFER_PCT_03,  OFFERING_AMT_03,  MINIMUM_AMT_03,  OFFER_AGE_DUR_04,  MAX_OFFER_PCT_04,  OFFERING_AMT_04,  MINIMUM_AMT_04,  OFFER_AGE_DUR_05,  MAX_OFFER_PCT_05,  OFFERING_AMT_05,  MINIMUM_AMT_05,  OFFER_AGE_DUR_06,  MAX_OFFER_PCT_06,  OFFERING_AMT_06,  MINIMUM_AMT_06,  OFFER_AGE_DUR_07,  MAX_OFFER_PCT_07,  OFFERING_AMT_07,  MINIMUM_AMT_07,  OFFER_AGE_DUR_08,  MAX_OFFER_PCT_08,  OFFERING_AMT_08,  MINIMUM_AMT_08,  OFFER_AGE_DUR_09,  MAX_OFFER_PCT_09,  OFFERING_AMT_09,  MINIMUM_AMT_09,  OFFER_AGE_DUR_10,  MAX_OFFER_PCT_10,  OFFERING_AMT_10,  MINIMUM_AMT_10,  OFFER_AGE_DUR_11,  MAX_OFFER_PCT_11,  MINIMUM_AMT_11,  OFFER_AGE_DUR_12,  MAX_OFFER_PCT_12,  MINIMUM_AMT_12,  OFFER_AGE_DUR_13,  MAX_OFFER_PCT_13,  MINIMUM_AMT_13,  OFFER_AGE_DUR_14,  MAX_OFFER_PCT_14,  MINIMUM_AMT_14,  OFFER_AGE_DUR_15,  MAX_OFFER_PCT_15,  MINIMUM_AMT_15,  OFFER_AGE_DUR_16,  MAX_OFFER_PCT_16,  MINIMUM_AMT_16,  OFFER_AGE_DUR_17,  MAX_OFFER_PCT_17,  MINIMUM_AMT_17,  OFFER_AGE_DUR_18,  MAX_OFFER_PCT_18,  MINIMUM_AMT_18,  OFFER_AGE_DUR_19,  MAX_OFFER_PCT_19,  MINIMUM_AMT_19,  OFFER_AGE_DUR_20,  MAX_OFFER_PCT_20,  MINIMUM_AMT_20,  OFFER_AGE_DUR_21,  MAX_OFFER_PCT_21,  MINIMUM_AMT_21,  OFFER_AGE_DUR_22,  MAX_OFFER_PCT_22,  MINIMUM_AMT_22,  OFFER_AGE_DUR_23,  MAX_OFFER_PCT_23,  MINIMUM_AMT_23,  OFFER_AGE_DUR_24,  MAX_OFFER_PCT_24,  MINIMUM_AMT_24,  OFFER_AGE_DUR_25,  MAX_OFFER_PCT_25,  MINIMUM_AMT_25,  OFFER_AGE_DUR_26,  MAX_OFFER_PCT_26,  MINIMUM_AMT_26,  OFFER_AGE_DUR_27,  MAX_OFFER_PCT_27,  MINIMUM_AMT_27,  OFFER_AGE_DUR_28,  MAX_OFFER_PCT_28,  MINIMUM_AMT_28,  OFFER_AGE_DUR_29,  MAX_OFFER_PCT_29,  MINIMUM_AMT_29,  OFFER_AGE_DUR_30,  MAX_OFFER_PCT_30,  MINIMUM_AMT_30,  OFFER_AGE_DUR_31,  MAX_OFFER_PCT_31,  MINIMUM_AMT_31,  OFFER_AGE_DUR_32,  MAX_OFFER_PCT_32,  MINIMUM_AMT_32,  OFFER_AGE_DUR_33,  MAX_OFFER_PCT_33,  MINIMUM_AMT_33,  OFFER_AGE_DUR_34,  MAX_OFFER_PCT_34,  MINIMUM_AMT_34,  OFFER_AGE_DUR_35,  MAX_OFFER_PCT_35,  MINIMUM_AMT_35,  OFFER_AGE_DUR_36,  MAX_OFFER_PCT_36,  MINIMUM_AMT_36,  OFFER_AGE_DUR_37,  MAX_OFFER_PCT_37,  MINIMUM_AMT_37,  OFFER_AGE_DUR_38,  MAX_OFFER_PCT_38,  MINIMUM_AMT_38,  OFFER_AGE_DUR_39,  MAX_OFFER_PCT_39,  MINIMUM_AMT_39,  OFFER_AGE_DUR_40,  MAX_OFFER_PCT_40,  MINIMUM_AMT_40,  OFFER_AGE_DUR_41,  MAX_OFFER_PCT_41,  MINIMUM_AMT_41,  OFFER_AGE_DUR_42,  MAX_OFFER_PCT_42,  MINIMUM_AMT_42,  OFFER_AGE_DUR_43,  MAX_OFFER_PCT_43,  MINIMUM_AMT_43,  OFFER_AGE_DUR_44,  MAX_OFFER_PCT_44,  MINIMUM_AMT_44,  OFFER_AGE_DUR_45,  MAX_OFFER_PCT_45,  MINIMUM_AMT_45,  OFFER_AGE_DUR_46,  MAX_OFFER_PCT_46,  MINIMUM_AMT_46,  OFFER_AGE_DUR_47,  MAX_OFFER_PCT_47,  MINIMUM_AMT_47,  OFFER_AGE_DUR_48,  MAX_OFFER_PCT_48,  MINIMUM_AMT_48,  OFFER_AGE_DUR_49,  MAX_OFFER_PCT_49,  MINIMUM_AMT_49,  OFFER_AGE_DUR_50,  MAX_OFFER_PCT_50,  MINIMUM_AMT_50   FROM ";

	public void initialize() {
		setRowClass(T021XRow.class);
		setTableName("T021X");
		setTableId("021");
		super.initialize();
	}

	public void initializeColumnDescriptors() {
		super.initializeColumnDescriptors();
		addColumnDescriptor(new	ColumnDescriptor	(this,"getCompanyCode","setCompanyCode","COMPANY_CODE,1,1,3,0,true|U,0,CHAR,1,null,null,null,null|T,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getProductPrefix","setProductPrefix","PRODUCT_PREFIX,1,2,1,0,true|U,0,CHAR,1,null,null,null,null|T,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTableSubset","setTableSubset","TABLE_SUBSET,1,3,16,0,true|U,0,CHAR,1,null,null,null,null|T,0,CHAR,1,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getEffectiveDate","setEffectiveDate","EFFECTIVE_DATE,91,4,10,0,true|U,0,DATE,0,null,null,null,null|T,0,DATE,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxAmtAvailable","setMaxAmtAvailable","MAX_AMT_AVAILABLE,3,5,7,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getUnschedAdjRule","setUnschedAdjRule","UNSCHED_ADJ_RULE,3,6,1,0,false|U,0,INTEGER,0,null,null,null,null|T,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinAvailUnsOff","setMinAvailUnsOff","MIN_AVAIL_UNS_OFF,3,7,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getWaitingPeriod","setWaitingPeriod","WAITING_PERIOD,3,8,2,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTotRefOffAllwd","setTotRefOffAllwd","TOT_REF_OFF_ALLWD,3,9,2,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getTotalOffAllwd","setTotalOffAllwd","TOTAL_OFF_ALLWD,3,10,2,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getConsOffRefAllwd","setConsOffRefAllwd","CONS_OFF_REF_ALLWD,3,11,2,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getDecrTermCode","setDecrTermCode","DECR_TERM_CODE,1,12,1,0,false|U,0,CHAR,2,null,null,null,null|T,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferingDays","setOfferingDays","OFFERING_DAYS,3,13,3,0,false|U,0,INTEGER,0,null,null,null,null|T,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getAvailableDays","setAvailableDays","AVAILABLE_DAYS,3,14,3,0,false|U,0,INTEGER,0,null,null,null,null|T,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinIssueAge","setMinIssueAge","MIN_ISSUE_AGE,3,15,3,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxIssueAge","setMaxIssueAge","MAX_ISSUE_AGE,3,16,3,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferingBasis","setOfferingBasis","OFFERING_BASIS,1,17,1,0,false|U,0,CHAR,0,null,null,null,null|T,0,CHAR,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getNumberOfOccurs","setNumberOfOccurs","NUMBER_OF_OCCURS,3,18,2,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,0,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur01","setOfferAgeDur01","OFFER_AGE_DUR_01,3,19,3,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct01","setMaxOfferPct01","MAX_OFFER_PCT_01,3,20,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferingAmt01","setOfferingAmt01","OFFERING_AMT_01,3,21,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt01","setMinimumAmt01","MINIMUM_AMT_01,3,22,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur02","setOfferAgeDur02","OFFER_AGE_DUR_02,3,23,3,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct02","setMaxOfferPct02","MAX_OFFER_PCT_02,3,24,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferingAmt02","setOfferingAmt02","OFFERING_AMT_02,3,25,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt02","setMinimumAmt02","MINIMUM_AMT_02,3,26,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur03","setOfferAgeDur03","OFFER_AGE_DUR_03,3,27,3,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct03","setMaxOfferPct03","MAX_OFFER_PCT_03,3,28,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferingAmt03","setOfferingAmt03","OFFERING_AMT_03,3,29,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt03","setMinimumAmt03","MINIMUM_AMT_03,3,30,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur04","setOfferAgeDur04","OFFER_AGE_DUR_04,3,31,3,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct04","setMaxOfferPct04","MAX_OFFER_PCT_04,3,32,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferingAmt04","setOfferingAmt04","OFFERING_AMT_04,3,33,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt04","setMinimumAmt04","MINIMUM_AMT_04,3,34,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur05","setOfferAgeDur05","OFFER_AGE_DUR_05,3,35,3,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct05","setMaxOfferPct05","MAX_OFFER_PCT_05,3,36,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferingAmt05","setOfferingAmt05","OFFERING_AMT_05,3,37,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt05","setMinimumAmt05","MINIMUM_AMT_05,3,38,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur06","setOfferAgeDur06","OFFER_AGE_DUR_06,3,39,3,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct06","setMaxOfferPct06","MAX_OFFER_PCT_06,3,40,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferingAmt06","setOfferingAmt06","OFFERING_AMT_06,3,41,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt06","setMinimumAmt06","MINIMUM_AMT_06,3,42,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur07","setOfferAgeDur07","OFFER_AGE_DUR_07,3,43,3,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct07","setMaxOfferPct07","MAX_OFFER_PCT_07,3,44,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferingAmt07","setOfferingAmt07","OFFERING_AMT_07,3,45,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt07","setMinimumAmt07","MINIMUM_AMT_07,3,46,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur08","setOfferAgeDur08","OFFER_AGE_DUR_08,3,47,3,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct08","setMaxOfferPct08","MAX_OFFER_PCT_08,3,48,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferingAmt08","setOfferingAmt08","OFFERING_AMT_08,3,49,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt08","setMinimumAmt08","MINIMUM_AMT_08,3,50,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur09","setOfferAgeDur09","OFFER_AGE_DUR_09,3,51,3,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct09","setMaxOfferPct09","MAX_OFFER_PCT_09,3,52,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferingAmt09","setOfferingAmt09","OFFERING_AMT_09,3,53,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt09","setMinimumAmt09","MINIMUM_AMT_09,3,54,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur10","setOfferAgeDur10","OFFER_AGE_DUR_10,3,55,3,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct10","setMaxOfferPct10","MAX_OFFER_PCT_10,3,56,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferingAmt10","setOfferingAmt10","OFFERING_AMT_10,3,57,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,2,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt10","setMinimumAmt10","MINIMUM_AMT_10,3,58,6,0,false|U,0,INTEGER,4,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur11","setOfferAgeDur11","OFFER_AGE_DUR_11,3,59,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct11","setMaxOfferPct11","MAX_OFFER_PCT_11,3,60,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt11","setMinimumAmt11","MINIMUM_AMT_11,3,61,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur12","setOfferAgeDur12","OFFER_AGE_DUR_12,3,62,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct12","setMaxOfferPct12","MAX_OFFER_PCT_12,3,63,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt12","setMinimumAmt12","MINIMUM_AMT_12,3,64,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur13","setOfferAgeDur13","OFFER_AGE_DUR_13,3,65,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct13","setMaxOfferPct13","MAX_OFFER_PCT_13,3,66,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt13","setMinimumAmt13","MINIMUM_AMT_13,3,67,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur14","setOfferAgeDur14","OFFER_AGE_DUR_14,3,68,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct14","setMaxOfferPct14","MAX_OFFER_PCT_14,3,69,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt14","setMinimumAmt14","MINIMUM_AMT_14,3,70,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur15","setOfferAgeDur15","OFFER_AGE_DUR_15,3,71,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct15","setMaxOfferPct15","MAX_OFFER_PCT_15,3,72,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt15","setMinimumAmt15","MINIMUM_AMT_15,3,73,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur16","setOfferAgeDur16","OFFER_AGE_DUR_16,3,74,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct16","setMaxOfferPct16","MAX_OFFER_PCT_16,3,75,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt16","setMinimumAmt16","MINIMUM_AMT_16,3,76,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur17","setOfferAgeDur17","OFFER_AGE_DUR_17,3,77,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct17","setMaxOfferPct17","MAX_OFFER_PCT_17,3,78,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt17","setMinimumAmt17","MINIMUM_AMT_17,3,79,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur18","setOfferAgeDur18","OFFER_AGE_DUR_18,3,80,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct18","setMaxOfferPct18","MAX_OFFER_PCT_18,3,81,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt18","setMinimumAmt18","MINIMUM_AMT_18,3,82,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur19","setOfferAgeDur19","OFFER_AGE_DUR_19,3,83,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct19","setMaxOfferPct19","MAX_OFFER_PCT_19,3,84,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt19","setMinimumAmt19","MINIMUM_AMT_19,3,85,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur20","setOfferAgeDur20","OFFER_AGE_DUR_20,3,86,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct20","setMaxOfferPct20","MAX_OFFER_PCT_20,3,87,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt20","setMinimumAmt20","MINIMUM_AMT_20,3,88,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur21","setOfferAgeDur21","OFFER_AGE_DUR_21,3,89,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct21","setMaxOfferPct21","MAX_OFFER_PCT_21,3,90,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt21","setMinimumAmt21","MINIMUM_AMT_21,3,91,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur22","setOfferAgeDur22","OFFER_AGE_DUR_22,3,92,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct22","setMaxOfferPct22","MAX_OFFER_PCT_22,3,93,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt22","setMinimumAmt22","MINIMUM_AMT_22,3,94,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur23","setOfferAgeDur23","OFFER_AGE_DUR_23,3,95,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct23","setMaxOfferPct23","MAX_OFFER_PCT_23,3,96,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt23","setMinimumAmt23","MINIMUM_AMT_23,3,97,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur24","setOfferAgeDur24","OFFER_AGE_DUR_24,3,98,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct24","setMaxOfferPct24","MAX_OFFER_PCT_24,3,99,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt24","setMinimumAmt24","MINIMUM_AMT_24,3,100,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur25","setOfferAgeDur25","OFFER_AGE_DUR_25,3,101,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct25","setMaxOfferPct25","MAX_OFFER_PCT_25,3,102,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt25","setMinimumAmt25","MINIMUM_AMT_25,3,103,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur26","setOfferAgeDur26","OFFER_AGE_DUR_26,3,104,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct26","setMaxOfferPct26","MAX_OFFER_PCT_26,3,105,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt26","setMinimumAmt26","MINIMUM_AMT_26,3,106,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur27","setOfferAgeDur27","OFFER_AGE_DUR_27,3,107,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct27","setMaxOfferPct27","MAX_OFFER_PCT_27,3,108,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt27","setMinimumAmt27","MINIMUM_AMT_27,3,109,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur28","setOfferAgeDur28","OFFER_AGE_DUR_28,3,110,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct28","setMaxOfferPct28","MAX_OFFER_PCT_28,3,111,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt28","setMinimumAmt28","MINIMUM_AMT_28,3,112,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur29","setOfferAgeDur29","OFFER_AGE_DUR_29,3,113,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct29","setMaxOfferPct29","MAX_OFFER_PCT_29,3,114,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt29","setMinimumAmt29","MINIMUM_AMT_29,3,115,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur30","setOfferAgeDur30","OFFER_AGE_DUR_30,3,116,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct30","setMaxOfferPct30","MAX_OFFER_PCT_30,3,117,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt30","setMinimumAmt30","MINIMUM_AMT_30,3,118,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur31","setOfferAgeDur31","OFFER_AGE_DUR_31,3,119,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct31","setMaxOfferPct31","MAX_OFFER_PCT_31,3,120,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt31","setMinimumAmt31","MINIMUM_AMT_31,3,121,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur32","setOfferAgeDur32","OFFER_AGE_DUR_32,3,122,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct32","setMaxOfferPct32","MAX_OFFER_PCT_32,3,123,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt32","setMinimumAmt32","MINIMUM_AMT_32,3,124,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur33","setOfferAgeDur33","OFFER_AGE_DUR_33,3,125,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct33","setMaxOfferPct33","MAX_OFFER_PCT_33,3,126,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt33","setMinimumAmt33","MINIMUM_AMT_33,3,127,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur34","setOfferAgeDur34","OFFER_AGE_DUR_34,3,128,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct34","setMaxOfferPct34","MAX_OFFER_PCT_34,3,129,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt34","setMinimumAmt34","MINIMUM_AMT_34,3,130,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur35","setOfferAgeDur35","OFFER_AGE_DUR_35,3,131,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct35","setMaxOfferPct35","MAX_OFFER_PCT_35,3,132,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt35","setMinimumAmt35","MINIMUM_AMT_35,3,133,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur36","setOfferAgeDur36","OFFER_AGE_DUR_36,3,134,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct36","setMaxOfferPct36","MAX_OFFER_PCT_36,3,135,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt36","setMinimumAmt36","MINIMUM_AMT_36,3,136,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur37","setOfferAgeDur37","OFFER_AGE_DUR_37,3,137,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct37","setMaxOfferPct37","MAX_OFFER_PCT_37,3,138,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt37","setMinimumAmt37","MINIMUM_AMT_37,3,139,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur38","setOfferAgeDur38","OFFER_AGE_DUR_38,3,140,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct38","setMaxOfferPct38","MAX_OFFER_PCT_38,3,141,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt38","setMinimumAmt38","MINIMUM_AMT_38,3,142,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur39","setOfferAgeDur39","OFFER_AGE_DUR_39,3,143,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct39","setMaxOfferPct39","MAX_OFFER_PCT_39,3,144,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt39","setMinimumAmt39","MINIMUM_AMT_39,3,145,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur40","setOfferAgeDur40","OFFER_AGE_DUR_40,3,146,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct40","setMaxOfferPct40","MAX_OFFER_PCT_40,3,147,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt40","setMinimumAmt40","MINIMUM_AMT_40,3,148,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur41","setOfferAgeDur41","OFFER_AGE_DUR_41,3,149,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct41","setMaxOfferPct41","MAX_OFFER_PCT_41,3,150,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt41","setMinimumAmt41","MINIMUM_AMT_41,3,151,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur42","setOfferAgeDur42","OFFER_AGE_DUR_42,3,152,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct42","setMaxOfferPct42","MAX_OFFER_PCT_42,3,153,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt42","setMinimumAmt42","MINIMUM_AMT_42,3,154,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur43","setOfferAgeDur43","OFFER_AGE_DUR_43,3,155,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct43","setMaxOfferPct43","MAX_OFFER_PCT_43,3,156,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt43","setMinimumAmt43","MINIMUM_AMT_43,3,157,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur44","setOfferAgeDur44","OFFER_AGE_DUR_44,3,158,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct44","setMaxOfferPct44","MAX_OFFER_PCT_44,3,159,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt44","setMinimumAmt44","MINIMUM_AMT_44,3,160,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur45","setOfferAgeDur45","OFFER_AGE_DUR_45,3,161,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct45","setMaxOfferPct45","MAX_OFFER_PCT_45,3,162,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt45","setMinimumAmt45","MINIMUM_AMT_45,3,163,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur46","setOfferAgeDur46","OFFER_AGE_DUR_46,3,164,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct46","setMaxOfferPct46","MAX_OFFER_PCT_46,3,165,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt46","setMinimumAmt46","MINIMUM_AMT_46,3,166,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur47","setOfferAgeDur47","OFFER_AGE_DUR_47,3,167,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct47","setMaxOfferPct47","MAX_OFFER_PCT_47,3,168,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt47","setMinimumAmt47","MINIMUM_AMT_47,3,169,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur48","setOfferAgeDur48","OFFER_AGE_DUR_48,3,170,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct48","setMaxOfferPct48","MAX_OFFER_PCT_48,3,171,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt48","setMinimumAmt48","MINIMUM_AMT_48,3,172,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur49","setOfferAgeDur49","OFFER_AGE_DUR_49,3,173,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct49","setMaxOfferPct49","MAX_OFFER_PCT_49,3,174,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt49","setMinimumAmt49","MINIMUM_AMT_49,3,175,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getOfferAgeDur50","setOfferAgeDur50","OFFER_AGE_DUR_50,3,176,3,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMaxOfferPct50","setMaxOfferPct50","MAX_OFFER_PCT_50,3,177,5,2,false|U,0,DOUBLE,2,null,null,null,null|T,0,DOUBLE,4,null,null,null,null"));
		addColumnDescriptor(new	ColumnDescriptor	(this,"getMinimumAmt50","setMinimumAmt50","MINIMUM_AMT_50,3,178,6,0,false|U,0,INTEGER,2,null,null,null,null|T,0,INTEGER,4,null,null,null,null"));
	}

	public String getPagingSQL(String schemaName,boolean isSubsetMode,boolean isNext, boolean locator) {
		String pagingWhere = null;
		String order = null;
		 if (isNext) {		
				 if (isSubsetMode) 
					 if (locator) 
						pagingWhere = ".T021X WHERE ( COMPANY_CODE = :company_code ) AND ( PRODUCT_PREFIX = :product_prefix ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (EFFECTIVE_DATE > :effective_date) OR (EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".T021X WHERE ( COMPANY_CODE = :company_code ) AND ( PRODUCT_PREFIX = :product_prefix ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (EFFECTIVE_DATE > :effective_date)) ";
				else 
					 if (locator) 
						pagingWhere = ".T021X WHERE ( COMPANY_CODE = :company_code ) AND  ( (PRODUCT_PREFIX > :product_prefix) OR  (PRODUCT_PREFIX = :product_prefix AND TABLE_SUBSET > :table_subset) OR  (PRODUCT_PREFIX = :product_prefix AND TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE > :effective_date) OR (PRODUCT_PREFIX = :product_prefix AND TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE = :effective_date ) ) ";
					else 
						pagingWhere = ".T021X WHERE ( COMPANY_CODE = :company_code ) AND  ( (PRODUCT_PREFIX > :product_prefix) OR  (PRODUCT_PREFIX = :product_prefix AND TABLE_SUBSET > :table_subset) OR  (PRODUCT_PREFIX = :product_prefix AND TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE > :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE , PRODUCT_PREFIX , TABLE_SUBSET , EFFECTIVE_DATE DESC"; 
		}
		else {		
				 if (isSubsetMode) 
					pagingWhere = ".T021X WHERE ( COMPANY_CODE = :company_code ) AND ( PRODUCT_PREFIX = :product_prefix ) AND ( TABLE_SUBSET = :table_subset ) AND  ( (EFFECTIVE_DATE < :effective_date)) ";
				else 
					pagingWhere = ".T021X WHERE ( COMPANY_CODE = :company_code ) AND  ( (PRODUCT_PREFIX < :product_prefix) OR  (PRODUCT_PREFIX = :product_prefix AND TABLE_SUBSET < :table_subset) OR  (PRODUCT_PREFIX = :product_prefix AND TABLE_SUBSET = :table_subset AND EFFECTIVE_DATE < :effective_date)) ";
		 order = " ORDER BY COMPANY_CODE DESC  , PRODUCT_PREFIX DESC  , TABLE_SUBSET DESC  , EFFECTIVE_DATE DESC ";
		}
		return new String ( pagingSql+schemaName+pagingWhere+order);
	}
	public String prepareInsertStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("INSERT INTO ").append(schemaName);
		sb.append(".T021X ( ");
		sb.append("COMPANY_CODE, PRODUCT_PREFIX, TABLE_SUBSET, EFFECTIVE_DATE, MAX_AMT_AVAILABLE, UNSCHED_ADJ_RULE, MIN_AVAIL_UNS_OFF, WAITING_PERIOD, TOT_REF_OFF_ALLWD, TOTAL_OFF_ALLWD, CONS_OFF_REF_ALLWD, DECR_TERM_CODE, OFFERING_DAYS, AVAILABLE_DAYS, MIN_ISSUE_AGE, MAX_ISSUE_AGE, OFFERING_BASIS, NUMBER_OF_OCCURS, OFFER_AGE_DUR_01, MAX_OFFER_PCT_01, OFFERING_AMT_01, MINIMUM_AMT_01, OFFER_AGE_DUR_02, MAX_OFFER_PCT_02, OFFERING_AMT_02, MINIMUM_AMT_02, OFFER_AGE_DUR_03, MAX_OFFER_PCT_03, OFFERING_AMT_03, MINIMUM_AMT_03, OFFER_AGE_DUR_04, MAX_OFFER_PCT_04, OFFERING_AMT_04, MINIMUM_AMT_04, OFFER_AGE_DUR_05, MAX_OFFER_PCT_05, OFFERING_AMT_05, MINIMUM_AMT_05, OFFER_AGE_DUR_06, MAX_OFFER_PCT_06, OFFERING_AMT_06, MINIMUM_AMT_06, OFFER_AGE_DUR_07, MAX_OFFER_PCT_07, OFFERING_AMT_07, MINIMUM_AMT_07, OFFER_AGE_DUR_08, MAX_OFFER_PCT_08, OFFERING_AMT_08, MINIMUM_AMT_08, OFFER_AGE_DUR_09, MAX_OFFER_PCT_09, OFFERING_AMT_09, MINIMUM_AMT_09, OFFER_AGE_DUR_10, MAX_OFFER_PCT_10, OFFERING_AMT_10, MINIMUM_AMT_10, OFFER_AGE_DUR_11, MAX_OFFER_PCT_11, MINIMUM_AMT_11, OFFER_AGE_DUR_12, MAX_OFFER_PCT_12, MINIMUM_AMT_12, OFFER_AGE_DUR_13, MAX_OFFER_PCT_13, MINIMUM_AMT_13, OFFER_AGE_DUR_14, MAX_OFFER_PCT_14, MINIMUM_AMT_14, OFFER_AGE_DUR_15, MAX_OFFER_PCT_15, MINIMUM_AMT_15, OFFER_AGE_DUR_16, MAX_OFFER_PCT_16, MINIMUM_AMT_16, OFFER_AGE_DUR_17, MAX_OFFER_PCT_17, MINIMUM_AMT_17, OFFER_AGE_DUR_18, MAX_OFFER_PCT_18, MINIMUM_AMT_18, OFFER_AGE_DUR_19, MAX_OFFER_PCT_19, MINIMUM_AMT_19, OFFER_AGE_DUR_20, MAX_OFFER_PCT_20, MINIMUM_AMT_20, OFFER_AGE_DUR_21, MAX_OFFER_PCT_21, MINIMUM_AMT_21, OFFER_AGE_DUR_22, MAX_OFFER_PCT_22, MINIMUM_AMT_22, OFFER_AGE_DUR_23, MAX_OFFER_PCT_23, MINIMUM_AMT_23, OFFER_AGE_DUR_24, MAX_OFFER_PCT_24, MINIMUM_AMT_24, OFFER_AGE_DUR_25, MAX_OFFER_PCT_25, MINIMUM_AMT_25, OFFER_AGE_DUR_26, MAX_OFFER_PCT_26, MINIMUM_AMT_26, OFFER_AGE_DUR_27, MAX_OFFER_PCT_27, MINIMUM_AMT_27, OFFER_AGE_DUR_28, MAX_OFFER_PCT_28, MINIMUM_AMT_28, OFFER_AGE_DUR_29, MAX_OFFER_PCT_29, MINIMUM_AMT_29, OFFER_AGE_DUR_30, MAX_OFFER_PCT_30, MINIMUM_AMT_30, OFFER_AGE_DUR_31, MAX_OFFER_PCT_31, MINIMUM_AMT_31, OFFER_AGE_DUR_32, MAX_OFFER_PCT_32, MINIMUM_AMT_32, OFFER_AGE_DUR_33, MAX_OFFER_PCT_33, MINIMUM_AMT_33, OFFER_AGE_DUR_34, MAX_OFFER_PCT_34, MINIMUM_AMT_34, OFFER_AGE_DUR_35, MAX_OFFER_PCT_35, MINIMUM_AMT_35, OFFER_AGE_DUR_36, MAX_OFFER_PCT_36, MINIMUM_AMT_36, OFFER_AGE_DUR_37, MAX_OFFER_PCT_37, MINIMUM_AMT_37, OFFER_AGE_DUR_38, MAX_OFFER_PCT_38, MINIMUM_AMT_38, OFFER_AGE_DUR_39, MAX_OFFER_PCT_39, MINIMUM_AMT_39, OFFER_AGE_DUR_40, MAX_OFFER_PCT_40, MINIMUM_AMT_40, OFFER_AGE_DUR_41, MAX_OFFER_PCT_41, MINIMUM_AMT_41, OFFER_AGE_DUR_42, MAX_OFFER_PCT_42, MINIMUM_AMT_42, OFFER_AGE_DUR_43, MAX_OFFER_PCT_43, MINIMUM_AMT_43, OFFER_AGE_DUR_44, MAX_OFFER_PCT_44, MINIMUM_AMT_44, OFFER_AGE_DUR_45, MAX_OFFER_PCT_45, MINIMUM_AMT_45, OFFER_AGE_DUR_46, MAX_OFFER_PCT_46, MINIMUM_AMT_46, OFFER_AGE_DUR_47, MAX_OFFER_PCT_47, MINIMUM_AMT_47, OFFER_AGE_DUR_48, MAX_OFFER_PCT_48, MINIMUM_AMT_48, OFFER_AGE_DUR_49, MAX_OFFER_PCT_49, MINIMUM_AMT_49, OFFER_AGE_DUR_50, MAX_OFFER_PCT_50, MINIMUM_AMT_50 )");
		sb.append(" VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ? )");
		return sb.toString();
	}

	
	public String prepareUpdateStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("UPDATE ").append(schemaName);
		sb.append(".T021X ");
		sb.append(" SET COMPANY_CODE = ?, PRODUCT_PREFIX = ?, TABLE_SUBSET = ?, EFFECTIVE_DATE = ?, MAX_AMT_AVAILABLE = ?, UNSCHED_ADJ_RULE = ?, MIN_AVAIL_UNS_OFF = ?, WAITING_PERIOD = ?, TOT_REF_OFF_ALLWD = ?, TOTAL_OFF_ALLWD = ?, CONS_OFF_REF_ALLWD = ?, DECR_TERM_CODE = ?, OFFERING_DAYS = ?, AVAILABLE_DAYS = ?, MIN_ISSUE_AGE = ?, MAX_ISSUE_AGE = ?, OFFERING_BASIS = ?, NUMBER_OF_OCCURS = ?, OFFER_AGE_DUR_01 = ?, MAX_OFFER_PCT_01 = ?, OFFERING_AMT_01 = ?, MINIMUM_AMT_01 = ?, OFFER_AGE_DUR_02 = ?, MAX_OFFER_PCT_02 = ?, OFFERING_AMT_02 = ?, MINIMUM_AMT_02 = ?, OFFER_AGE_DUR_03 = ?, MAX_OFFER_PCT_03 = ?, OFFERING_AMT_03 = ?, MINIMUM_AMT_03 = ?, OFFER_AGE_DUR_04 = ?, MAX_OFFER_PCT_04 = ?, OFFERING_AMT_04 = ?, MINIMUM_AMT_04 = ?, OFFER_AGE_DUR_05 = ?, MAX_OFFER_PCT_05 = ?, OFFERING_AMT_05 = ?, MINIMUM_AMT_05 = ?, OFFER_AGE_DUR_06 = ?, MAX_OFFER_PCT_06 = ?, OFFERING_AMT_06 = ?, MINIMUM_AMT_06 = ?, OFFER_AGE_DUR_07 = ?, MAX_OFFER_PCT_07 = ?, OFFERING_AMT_07 = ?, MINIMUM_AMT_07 = ?, OFFER_AGE_DUR_08 = ?, MAX_OFFER_PCT_08 = ?, OFFERING_AMT_08 = ?, MINIMUM_AMT_08 = ?, OFFER_AGE_DUR_09 = ?, MAX_OFFER_PCT_09 = ?, OFFERING_AMT_09 = ?, MINIMUM_AMT_09 = ?, OFFER_AGE_DUR_10 = ?, MAX_OFFER_PCT_10 = ?, OFFERING_AMT_10 = ?, MINIMUM_AMT_10 = ?, OFFER_AGE_DUR_11 = ?, MAX_OFFER_PCT_11 = ?, MINIMUM_AMT_11 = ?, OFFER_AGE_DUR_12 = ?, MAX_OFFER_PCT_12 = ?, MINIMUM_AMT_12 = ?, OFFER_AGE_DUR_13 = ?, MAX_OFFER_PCT_13 = ?, MINIMUM_AMT_13 = ?, OFFER_AGE_DUR_14 = ?, MAX_OFFER_PCT_14 = ?, MINIMUM_AMT_14 = ?, OFFER_AGE_DUR_15 = ?, MAX_OFFER_PCT_15 = ?, MINIMUM_AMT_15 = ?, OFFER_AGE_DUR_16 = ?, MAX_OFFER_PCT_16 = ?, MINIMUM_AMT_16 = ?, OFFER_AGE_DUR_17 = ?, MAX_OFFER_PCT_17 = ?, MINIMUM_AMT_17 = ?, OFFER_AGE_DUR_18 = ?, MAX_OFFER_PCT_18 = ?, MINIMUM_AMT_18 = ?, OFFER_AGE_DUR_19 = ?, MAX_OFFER_PCT_19 = ?, MINIMUM_AMT_19 = ?, OFFER_AGE_DUR_20 = ?, MAX_OFFER_PCT_20 = ?, MINIMUM_AMT_20 = ?, OFFER_AGE_DUR_21 = ?, MAX_OFFER_PCT_21 = ?, MINIMUM_AMT_21 = ?, OFFER_AGE_DUR_22 = ?, MAX_OFFER_PCT_22 = ?, MINIMUM_AMT_22 = ?, OFFER_AGE_DUR_23 = ?, MAX_OFFER_PCT_23 = ?, MINIMUM_AMT_23 = ?, OFFER_AGE_DUR_24 = ?, MAX_OFFER_PCT_24 = ?, MINIMUM_AMT_24 = ?, OFFER_AGE_DUR_25 = ?, MAX_OFFER_PCT_25 = ?, MINIMUM_AMT_25 = ?, OFFER_AGE_DUR_26 = ?, MAX_OFFER_PCT_26 = ?, MINIMUM_AMT_26 = ?, OFFER_AGE_DUR_27 = ?, MAX_OFFER_PCT_27 = ?, MINIMUM_AMT_27 = ?, OFFER_AGE_DUR_28 = ?, MAX_OFFER_PCT_28 = ?, MINIMUM_AMT_28 = ?, OFFER_AGE_DUR_29 = ?, MAX_OFFER_PCT_29 = ?, MINIMUM_AMT_29 = ?, OFFER_AGE_DUR_30 = ?, MAX_OFFER_PCT_30 = ?, MINIMUM_AMT_30 = ?, OFFER_AGE_DUR_31 = ?, MAX_OFFER_PCT_31 = ?, MINIMUM_AMT_31 = ?, OFFER_AGE_DUR_32 = ?, MAX_OFFER_PCT_32 = ?, MINIMUM_AMT_32 = ?, OFFER_AGE_DUR_33 = ?, MAX_OFFER_PCT_33 = ?, MINIMUM_AMT_33 = ?, OFFER_AGE_DUR_34 = ?, MAX_OFFER_PCT_34 = ?, MINIMUM_AMT_34 = ?, OFFER_AGE_DUR_35 = ?, MAX_OFFER_PCT_35 = ?, MINIMUM_AMT_35 = ?, OFFER_AGE_DUR_36 = ?, MAX_OFFER_PCT_36 = ?, MINIMUM_AMT_36 = ?, OFFER_AGE_DUR_37 = ?, MAX_OFFER_PCT_37 = ?, MINIMUM_AMT_37 = ?, OFFER_AGE_DUR_38 = ?, MAX_OFFER_PCT_38 = ?, MINIMUM_AMT_38 = ?, OFFER_AGE_DUR_39 = ?, MAX_OFFER_PCT_39 = ?, MINIMUM_AMT_39 = ?, OFFER_AGE_DUR_40 = ?, MAX_OFFER_PCT_40 = ?, MINIMUM_AMT_40 = ?, OFFER_AGE_DUR_41 = ?, MAX_OFFER_PCT_41 = ?, MINIMUM_AMT_41 = ?, OFFER_AGE_DUR_42 = ?, MAX_OFFER_PCT_42 = ?, MINIMUM_AMT_42 = ?, OFFER_AGE_DUR_43 = ?, MAX_OFFER_PCT_43 = ?, MINIMUM_AMT_43 = ?, OFFER_AGE_DUR_44 = ?, MAX_OFFER_PCT_44 = ?, MINIMUM_AMT_44 = ?, OFFER_AGE_DUR_45 = ?, MAX_OFFER_PCT_45 = ?, MINIMUM_AMT_45 = ?, OFFER_AGE_DUR_46 = ?, MAX_OFFER_PCT_46 = ?, MINIMUM_AMT_46 = ?, OFFER_AGE_DUR_47 = ?, MAX_OFFER_PCT_47 = ?, MINIMUM_AMT_47 = ?, OFFER_AGE_DUR_48 = ?, MAX_OFFER_PCT_48 = ?, MINIMUM_AMT_48 = ?, OFFER_AGE_DUR_49 = ?, MAX_OFFER_PCT_49 = ?, MINIMUM_AMT_49 = ?, OFFER_AGE_DUR_50 = ?, MAX_OFFER_PCT_50 = ?, MINIMUM_AMT_50 = ? ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

	
	public String prepareDeleteStmt(String schemaName) {
		StringBuffer sb = new StringBuffer();
		sb.append("DELETE FROM ").append(schemaName);
		sb.append(".T021X ");
		sb.append(" WHERE COMPANY_CODE = ?  AND PRODUCT_PREFIX = ?  AND TABLE_SUBSET = ?  AND EFFECTIVE_DATE = ? ");
		return sb.toString();
	}

}
/*------------End  T021XTableDescp.java-----------*/
