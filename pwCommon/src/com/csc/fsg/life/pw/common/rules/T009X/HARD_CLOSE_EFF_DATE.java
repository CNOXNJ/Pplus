/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.common.rules.T009X;

/**
 * @author Anudeep Jain
 */

import com.csc.fsg.life.pw.common.rules.*;
import java.util.*;

/**
 * Class HARD_CLOSE_EFF_DATE
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
 /* Modifications: ENH629, WMABASEIXI-3501 */
public class HARD_CLOSE_EFF_DATE extends DateRule {

	private static final String LIQUIDATION_EFF_DATE = "LIQUIDATION_EFF_DATE";
	private static final String HARD_CLOSE_ORIGINATOR_CODE = "HARD_CLOSE_ORIGINATOR_CODE";
	private static final String HARD_CLOSE_MEMO_CODE = "HARD_CLOSE_MEMO_CODE";
	private static final String HARD_CLOSE_SUCCESSOR_FUND = "HARD_CLOSE_SUCCESSOR_FUND";
	private static final String NEW_BUS_TERM_DT = "NEW_BUS_TERM_DT";
	private static final String FUND_STATUS = "FUND_STATUS";
	private static final String FUND_TERM_DT = "FUND_TERM_DT";
	
	/**
	 * Constructor HARD_CLOSE_EFF_DATE
	 * 
	 * @param table
	 * @param column
	 */
	public HARD_CLOSE_EFF_DATE(String table, String column) {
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
		Object obj_Hard_Close_Ori_Code = da.getEditValue(row, HARD_CLOSE_ORIGINATOR_CODE);
		Object obj_Hard_Close_M_Code = da.getEditValue(row, HARD_CLOSE_MEMO_CODE);
		Object obj_Hard_Close_Succ_Fund = da.getEditValue(row, HARD_CLOSE_SUCCESSOR_FUND).toString().trim();
		Object obj_Fund_Status = da.getEditValue(row, FUND_STATUS);
		GregorianCalendar high_Dt = DateRule.createCalendar(DateRule.parseDate("9999-12-31"));
		GregorianCalendar cal_Liq_Eff_Dt = DateRule.createCalendar(DateRule.parseDate(da.getEditValue(row, LIQUIDATION_EFF_DATE).toString()));
		GregorianCalendar cal_Hard_C_Eff_Dt = DateRule.createCalendar(DateRule.parseDate(da.getEditValue(row, _column).toString()));
		GregorianCalendar cal_NBT_Dt = DateRule.createCalendar(DateRule.parseDate(da.getEditValue(row, NEW_BUS_TERM_DT).toString()));
		GregorianCalendar cal_Fund_T_Dt = DateRule.createCalendar(DateRule.parseDate(da.getEditValue(row, FUND_TERM_DT).toString()));
		
		if(cal_Hard_C_Eff_Dt.equals(high_Dt)){	
			if(!isBlank(obj_Hard_Close_M_Code)){
				_error.append(HARD_CLOSE_MEMO_CODE);
				_error.append(" must be blank if ");
				_error.append(_column);
				_error.append(" is 12/31/9999 (N/A).");
				return false;
			}
			if(!isBlank(obj_Hard_Close_Ori_Code)){
				_error.append(HARD_CLOSE_ORIGINATOR_CODE);
				_error.append(" must be blank if ");
				_error.append(_column);
				_error.append(" is 12/31/9999 (N/A).");
				return false;
			}
			if(!isEqual(obj_Hard_Close_Succ_Fund,"0")){
				_error.append("If " + _column);
				_error.append(" is 12/31/9999 (N/A) then ");
				_error.append(HARD_CLOSE_SUCCESSOR_FUND);
				_error.append(" must be 000.");
				return false;
			}
		}else{
			// WMABASEIXI-3501 - fix date logic
			if(!cal_Liq_Eff_Dt.after(cal_Hard_C_Eff_Dt)){
				_error.append(LIQUIDATION_EFF_DATE + " must be later than ");
				_error.append(_column);
				return false;
			}
			if(isBlank(obj_Hard_Close_Ori_Code)){
				_error.append(HARD_CLOSE_ORIGINATOR_CODE);
				_error.append(" cannot be blank if there is a ");
				_error.append(_column);
				return false;
			}
			if(isEqual(obj_Hard_Close_Succ_Fund,"0")){
				_error.append("If " + _column);
				_error.append(" is not 12/31/9999 (N/A) then ");
				_error.append(HARD_CLOSE_SUCCESSOR_FUND);
				_error.append(" cannot be 000.");
				return false;
			}
		}
		
		if(isEqual(obj_Fund_Status, "N") ){
			if(!cal_NBT_Dt.equals(high_Dt) || !cal_Hard_C_Eff_Dt.equals(high_Dt)){
				if(cal_NBT_Dt.equals(cal_Hard_C_Eff_Dt) || cal_Hard_C_Eff_Dt.before(cal_NBT_Dt)){
					_error.append(NEW_BUS_TERM_DT + " must be less than ");
					_error.append(_column);
					return false;
				}
			}
			if(!cal_Fund_T_Dt.equals(high_Dt) || !cal_Hard_C_Eff_Dt.equals(high_Dt)){
				if(cal_Fund_T_Dt.equals(cal_Hard_C_Eff_Dt) || cal_Hard_C_Eff_Dt.before(cal_Fund_T_Dt)){
					_error.append(FUND_TERM_DT + " must be less than ");
					_error.append(_column);
					return false;
				}
			}
		}
		
		return true;
	}
}