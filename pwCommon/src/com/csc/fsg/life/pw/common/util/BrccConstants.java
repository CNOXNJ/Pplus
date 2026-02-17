/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.util;

/**
 * Class BrccConstants
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class BrccConstants {

	public static final String A_SURRND = "A_SURRND";

	public static final String AVLOAD = "AVLOAD";

	public static final String BRCCPROCESS = "BRCCPROCESS";

	public static final String SPL_CLASS = "SPECIAL_CLASS_CD";

	public static final String PRM_CLASS = "PREMIUM_CLASS_CD";

	public static final String TRX_CODE = "TRANSACTION_CODE";

	public static final String POL_TYPE = "POLICY_TYPE";

	public static final String SEX = "SEX_CODE";

	public static final String CALC_TYPE = "CALC_TYPE_IND";

	public static final String AGE = "AGE";

	public static final String DURATION = "DURATION";

	public static final String POL_EFFECTIVE_DATE = "Effective_Date";

	public static final String FACE_AMOUNT = "Face_Amount";

	public static final String U_TG_TAMRA = "U_TG_TAMRA";

	public static final String U_SURRDS = "U_SURRDS";

	public static final String U_SURRDS_SALES = "U_SURRDS";

	public static final String U_SURRDS_ADMIN = "U_SURRDS";

	public static final String U_PG_TAMRA = "U_PG_TAMRA";

	public static final String U_PG_TAMRA_SALES = "U_PG_TAMRA";

	public static final String U_PG_TAMRA_ADMIN = "U_PG_TAMRA";

	public static final String U_MLTY = "U_MLTY";

	public static final String U_TGTS = "U_TGTS";

	public static final String U_TGTS_COMM = "U_TGTS";

	public static final String U_TGTS_MIN_PAY = "U_TGTS";

	public static final String U_TGTS_PAY_LD = "U_TGTS";

	public static final String U_TGTS_SURRND = "U_TGTS";

	public static final String U_LOADS = "U_LOADS";

	public static final String U_LOADS_RISK = "U_LOADS_RISK";

	public static final String U_LOADS_RISK_SALES = "U_LOADS_RISK";

	public static final String U_LOADS_RISK_ADMIN = "U_LOADS_RISK";

	public static final String U_LOADS_ANNY = "U_LOADS_ANNY";

	public static final String U_LOADS_ANNY_SALES = "U_LOADS_ANNY";

	public static final String U_LOADS_ANNY_ADMIN = "U_LOADS_ANNY";

	public static final String U_LOADS_INCREASE = "U_LOADS_INCREASE";

	public static final String U_LOADS_INCREASE_SALES = "U_LOADS_INCREASE";

	public static final String U_LOADS_INCREASE_ADMIN = "U_LOADS_INCREASE";

	public static final String T_CSH_VAL = "T_CSH_VAL";

	public static final String T_DVNDS = "T_DVNDS";

	public static final String T_DVNDS_DECL = "T_DVNDS";

	public static final String T_DVNDS_PAID_ADDN = "T_DVNDS";

	public static final String T_DVNDS_PAID_ADDN_TERM = "T_DVNDS";

	public static final String T_DVNDS_SEP_LOAN = "T_DVNDS";

	public static final String T_DVNDS_TERM = "T_DVNDS";

	public static final String T_PRM = "T_PRM";

	public static final String T_PRM_ANN = "T_PRM";

	public static final String T_PRM_WAIV = "T_PRM";

	public static final String UL = "UL";

	public static final String TRAD = "Trad";

	public static final String ANNUITY = "Annuity";

	public static final int AGE_DUR_START = 0;

	public static final int AGE_END = 131;

	public static final int DUR_MONTHS_END = 12;

	// SPR 2411
	// public static final int DURATION_END = 130;
	public static final int DURATION_END = 131;

	public static final int WILDCARD_VAL = 999;

	public static final String Tabular_Guideline_TAMRA = "Tabular Guideline/TAMRA";

	public static final String Projection_Guideline_TAMRA_MPT = "Projection Guideline/TAMRA/MPT";

	public static final String Projection_Guideline_TAMRA_MPT_SALES = "Projection Guideline/TAMRA/MPT  SALES";

	public static final String Projection_Guideline_TAMRA_MPT_ADMIN = "Projection Guideline/TAMRA/MPT  ADMIN";

	public static final String Mortality = "Mortality";

	public static final String Surrenders = "Surrenders";

	public static final String Surrenders_SALES = "Surrenders  SALES";

	public static final String Surrenders_ADMIN = "Surrenders  ADMIN";

	public static final String Targets = "Targets";

	public static final String Targets_COMMISSION = "Targets COMMISSION";

	public static final String Targets_MINIMUM_PAYMENTS = "Targets  MINIMUM PAYMENTS";

	public static final String Targets_PAYMENT_LOADS = "Targets  PAYMENT LOADS";

	public static final String Targets_SURRENDER = "Targets  SURRENDER";

	public static final String Loads = "Loads";

	public static final String Loads_RISK = "Loads  RISK";

	public static final String Loads_RISK_SALES = "Loads  RISK  SALES";

	public static final String Loads_RISK_ADMIN = "Loads  RISK  ADMIN";

	public static final String Loads_RISK_PER_GUAR_COI = "Loads  RISK PERCENT OF GUARANTEED COI";

	public static final String Loads_RISK_CONTAGION_FACTOR = "Loads  RISK CONTAGION FACTOR";

	public static final String Loads_ANNIVERSARY = "Loads  ANNIVERSARY";

	public static final String Loads_ANNIVERSARY_SALES = "Loads  ANNIVERSARY  SALES";

	public static final String Loads_ANNIVERSARY_ADMIN = "Loads  ANNIVERSARY  ADMIN";

	public static final String Loads_INCREASE = "Loads  INCREASE";

	public static final String Loads_INCREASE_SALES = "Loads  INCREASE  SALES";

	public static final String Loads_INCREASE_ADMIN = "Loads  INCREASE  ADMIN";

	public static final String CashValue = "Cash Value";

	public static final String Dividends = "Dividends";

	public static final String Dividends_Declared = "Dividends Declared";

	public static final String Dividends_Paid_up_additions = "Dividends  Paid_up_additions";

	public static final String Dividends_Paid_up_additions_terminal = "Dividends  Paid up additions terminal";

	public static final String Dividends_Separate_Loan = "Dividends  Separate Loan";

	public static final String Dividends_Terminal = "Dividends  Terminal";

	public static final String Premiums = "Premiums";

	public static final String Premiums_Annual_Premiums_Paid_per_unit = "Premiums  Annual Premiums Paid per unit";

	public static final String Premiums_Waiver_premiums_paid_per_unit = "Premiums  Waiver Premiums Paid per unit";

	// public static final String HIGHVALUES = Constants.HIGHVALUES_1_BYTE;
	public static final String fileName = "BrccReport.rtf";

	public static final String PACKAGE = "com.csc.fsg.life.pw.web.actions.brcc.nodes.";

	// TAMRA
	public static final String AGGREGATE = "AGG";

	public static final String SELECT_ULT = "S&U";

	public static final String U_TG_TAMRA_RIDER = "U_TG_TAMRA_RIDER";

	public static final String SPL_CLASS_FILTERNAME = "Special Class";

	public static final String PRM_CLASS_FILTERNAME = "Premium Class";

	public static final String TRX_CODE_FILTERNAME = "Transaction Code";

	public static final String POL_TYPE_FILTERNAME = "Policy Type";

	public static final String SEX_FILTERNAME = "Sex";

	public static final String CALC_TYPE_FILTERNAME = "Calculation Type";

	public static final String AGE_FILTERNAME = "Age";

	public static final String DURATION_FILTERNAME = "Duration";

	public static final String POL_EFFECTIVE_DATE_FILTERNAME = "Policy Effective Date";

	public static final String FACE_AMOUNT_FILTERNAME = "Face Amount";

	public static final String U_PG_TAMRA_ADMIN_SALES = "U_PG_TAMRA_ADMIN_SALES";

	private BrccConstants() { /* this class cannot be instantiated */
	}

}
