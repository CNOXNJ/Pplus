/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T009X;

/**
 * @author Anudeep Jain
 */

import java.util.GregorianCalendar;

import com.csc.fsg.life.pw.common.rules.*;

/* Modifications: WMABASEIXI-3875 */

/**
 * Class FUND_STATUS
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
public class FUND_STATUS extends StringRule {

	private static final String NEW_BUS_TERM_DT = "NEW_BUS_TERM_DT";
	private static final String FUND_TERM_DT = "FUND_TERM_DT";
	private static final String LIQUIDATION_EFF_DATE = "LIQUIDATION_EFF_DATE";
	private static final String FUND_TYPE = "FUND_TYPE";
	private static final String LIQUIDATION_SUCCESSOR_FUND = "LIQUIDATION_SUCCESSOR_FUND";
	private static final String LIQUIDATION_ORIGINATOR_CODE = "LIQUIDATION_ORIGINATOR_CODE";
	private static final String LIQUIDATION_MEMO_CODE = "LIQUIDATION_MEMO_CODE";
	private static final String HARD_CLOSE_SUCCESSOR_FUND = "HARD_CLOSE_SUCCESSOR_FUND";
	private static final String HARD_CLOSE_ORIGINATOR_CODE = "HARD_CLOSE_ORIGINATOR_CODE";
	private static final String HARD_CLOSE_EFF_DATE = "HARD_CLOSE_EFF_DATE";
	private static final String HARD_CLOSE_MEMO_CODE = "HARD_CLOSE_MEMO_CODE";
	
	/**
	 * Constructor FUND_STATUS
	 * 
	 * @param table
	 * @param column
	 */
	public FUND_STATUS(String table, String column) {
		super(table, column);
	}

	/**
	 * Method check
	 * 
	 * @param row
	 * @param da
	 * @return
	 * @throws Exception
	 */
	public boolean check(int row, IDataAccess da) throws Exception {

		super.check(row, da);


		GregorianCalendar high_Dt = DateRule.createCalendar(DateRule.parseDate("9999-12-31"));
		GregorianCalendar cal_NBT_Dt = DateRule.createCalendar(DateRule.parseDate(da.getEditValue(row, NEW_BUS_TERM_DT).toString()));
		Object obj_Fund_Status = da.getEditValue(row, _column);
		GregorianCalendar cal_Fund_T_Dt = DateRule.createCalendar(DateRule.parseDate(da.getEditValue(row, FUND_TERM_DT).toString()));
		GregorianCalendar cal_Liq_Eff_Dt = DateRule.createCalendar(DateRule.parseDate(da.getEditValue(row, LIQUIDATION_EFF_DATE).toString()));
		Object obj_Fund_Type = da.getEditValue(row, FUND_TYPE);
		Object obj_Liq_Suc_Fund = da.getEditValue(row, LIQUIDATION_SUCCESSOR_FUND).toString().trim();
		Object obj_Liq_O_Code = da.getEditValue(row, LIQUIDATION_ORIGINATOR_CODE);
		Object obj_Liq_M_Code = da.getEditValue(row, LIQUIDATION_MEMO_CODE);
		Object obj_Hard_Close_Succ_Fund = da.getEditValue(row, HARD_CLOSE_SUCCESSOR_FUND).toString().trim();
		Object obj_Hard_Close_Ori_Code = da.getEditValue(row, HARD_CLOSE_ORIGINATOR_CODE);
		GregorianCalendar cal_Hard_Close_Eff_Dt = DateRule.createCalendar(DateRule.parseDate(da.getEditValue(row, HARD_CLOSE_EFF_DATE).toString()));
		Object obj_Hard_Close_M_Code = da.getEditValue(row, HARD_CLOSE_MEMO_CODE);

		
		if (isEqual(obj_Fund_Status, "C") || isEqual(obj_Fund_Status, "M")) {

			if(cal_NBT_Dt.equals(high_Dt)){
				_error.append("If " + _column);
				_error.append(" is 'C' or 'M', then ");
				_error.append(NEW_BUS_TERM_DT);
				_error.append(" cannot be 12/31/9999 (N/A).");
				return false;
			}
			if(cal_Fund_T_Dt.equals(high_Dt)){
				_error.append("If " + _column);
				_error.append(" is 'C' or 'M', then ");
				_error.append(FUND_TERM_DT);
				_error.append(" cannot be 12/31/9999 (N/A).");
				return false;
			}
			if(cal_Liq_Eff_Dt.equals(high_Dt)){
				_error.append("If " + _column);
				_error.append(" is 'C' or 'M', then ");
				_error.append(LIQUIDATION_EFF_DATE);
				_error.append(" cannot be 12/31/9999 (N/A).");
				return false;
			}
			if(isEqual(obj_Liq_Suc_Fund,"0")){
				_error.append("If " + _column);
				_error.append(" is 'C' or 'M', then ");
				_error.append(LIQUIDATION_SUCCESSOR_FUND);
				_error.append(" cannot be 000.");
				return false;
			}
			if(isBlank(obj_Liq_O_Code)){
				_error.append("If " + _column);
				_error.append(" is 'C' or 'M', then ");
				_error.append(LIQUIDATION_ORIGINATOR_CODE);
				_error.append(" cannot be blank.");
				return false;
			}
		}else{
			if(!cal_Liq_Eff_Dt.equals(high_Dt)){			
				_error.append("If " + _column);
				_error.append(" is not 'C' nor 'M', then ");
				_error.append(LIQUIDATION_EFF_DATE);
				_error.append(" must be 12/31/9999 (N/A).");
				return false;
			}
			if(!isEqual(obj_Liq_Suc_Fund,"0")){
				_error.append("If " + _column);
				_error.append(" is not 'C' nor 'M', then ");
				_error.append(LIQUIDATION_SUCCESSOR_FUND);
				_error.append(" must be 000.");
				return false;
			}
			if(!isBlank(obj_Liq_O_Code)){
				_error.append("If " + _column);
				_error.append(" is not 'C' nor 'M', then ");
				_error.append(LIQUIDATION_ORIGINATOR_CODE);
				_error.append(" must be blank.");
				return false;
			}
			if(!isBlank(obj_Liq_M_Code)){
				_error.append("If " + _column);
				_error.append(" is not 'C' nor 'M', then ");
				_error.append(LIQUIDATION_MEMO_CODE);
				_error.append(" must be blank.");
				return false;
			}
		}
		
		if (isEqual(obj_Fund_Status, "C") || isEqual(obj_Fund_Status, "M") || isEqual(obj_Fund_Status, "N")) {
			// WMABASEIXI-3875 - allow 'I' funds to be closed
			if(!isEqual(obj_Fund_Type,"I") && !isEqual(obj_Fund_Type,"V") && !isEqual(obj_Fund_Type,"F") && !isEqual(obj_Fund_Type,"M")){
				_error.append("If " + _column);
				_error.append(" is 'C', 'M' or 'N', then ");
				_error.append(FUND_TYPE);
				_error.append(" must be 'F', 'I', 'M', or 'V'.");
				return false;
			}
		}else{
			if(!cal_Hard_Close_Eff_Dt.equals(high_Dt)){	
				_error.append("If " + _column);
				_error.append(" is not 'C' nor 'M' nor 'N', then ");
				_error.append(HARD_CLOSE_EFF_DATE);
				_error.append(" must be 12/31/9999 (N/A).");
				return false;
			}
			if(!isEqual(obj_Hard_Close_Succ_Fund,"0")){
				_error.append("If " + _column);
				_error.append(" is not 'C' nor 'M' nor 'N', then ");
				_error.append(HARD_CLOSE_SUCCESSOR_FUND);
				_error.append(" must be '000'.");
				return false;
			}
			if(!isBlank(obj_Hard_Close_Ori_Code)){
				_error.append("If " + _column);
				_error.append(" is not 'C' nor 'M' nor 'N', then ");
				_error.append(HARD_CLOSE_ORIGINATOR_CODE);
				_error.append(" must be Blank.");
				return false;
			}
			if(!isBlank(obj_Hard_Close_M_Code)){
				_error.append("If " + _column);
				_error.append(" is not 'C' nor 'M' nor 'N', then ");
				_error.append(HARD_CLOSE_MEMO_CODE);
				_error.append(" must be Blank.");
				return false;
			}
		}
		
		if(isEqual(obj_Fund_Status, "N")){
			if(!cal_Liq_Eff_Dt.equals(high_Dt)){
				_error.append("If " + _column);
				_error.append(" is 'N', then ");
				_error.append(LIQUIDATION_EFF_DATE);
				_error.append(" must be 12/31/9999 (N/A).");
				return false;
			}
			if(!isEqual(obj_Liq_Suc_Fund,"0")){
				_error.append("If " + _column);
				_error.append(" is 'N', then ");
				_error.append(LIQUIDATION_SUCCESSOR_FUND);
				_error.append(" must be 000.");
				return false;
			}
			if(!isBlank(obj_Liq_O_Code)){
				_error.append("If " + _column);
				_error.append(" is 'N', then ");
				_error.append(LIQUIDATION_ORIGINATOR_CODE);
				_error.append(" must be blank.");
				return false;
			}
			if(!isBlank(obj_Liq_M_Code)){
				_error.append("If " + _column);
				_error.append(" is 'N', then ");
				_error.append(LIQUIDATION_MEMO_CODE);
				_error.append(" must be blank.");
				return false;
			}
			if(cal_Hard_Close_Eff_Dt.equals(high_Dt)){	
				_error.append("If " + _column);
				_error.append(" is 'N', then ");
				_error.append(HARD_CLOSE_EFF_DATE);
				_error.append(" cannot be 12/31/9999 (N/A).");
				return false;
			}
			if(isEqual(obj_Hard_Close_Succ_Fund,"0")){
				_error.append("If " + _column);
				_error.append(" is 'N', then ");
				_error.append(HARD_CLOSE_SUCCESSOR_FUND);
				_error.append(" cannot be 000.");
				return false;
			}
			if(isBlank(obj_Hard_Close_Ori_Code)){
				_error.append("If " + _column);
				_error.append(" is 'N', then ");
				_error.append(HARD_CLOSE_ORIGINATOR_CODE);
				_error.append(" cannot be blank.");
				return false;
			}
		}
		return true;
	}
}
