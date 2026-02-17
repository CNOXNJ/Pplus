package com.csc.fsg.life.pw.client.wizards;

import java.util.*;

import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.common.rules.*;

/* Modifications: ENH629 */
// ENH629: added class

public class FundCrossEdits {
	
	public StringBuffer validate(Map<String, String> map) {
		
		StringBuffer errors = new StringBuffer();
		
		try {
			DataAccessObj da = new DataAccessObj();
			da.setMap(map);
			
			RulesMgr rmgr = new RulesMgr("T009X");
			
			BaseRule rule = rmgr.getRules("FUND_STATUS");
			if (!rule.check(1, da))
				errors.append(rule.getErrorMessage()+"\n");
			
			rule = rmgr.getRules("FUND_TERM_DT");
			if (!rule.check(1, da))
				errors.append(rule.getErrorMessage()+"\n");

			rule = rmgr.getRules("FUND_TYPE");
			if (!rule.check(1, da))
				errors.append(rule.getErrorMessage()+"\n");
			
			rule = rmgr.getRules("HARD_CLOSE_EFF_DATE");
			if (!rule.check(1, da))
				errors.append(rule.getErrorMessage()+"\n");
			
			rule = rmgr.getRules("NEW_BUS_TERM_DT");
			if (!rule.check(1, da))
				errors.append(rule.getErrorMessage()+"\n");

			rule = rmgr.getRules("RFEE_SUBSET_PTR");
			if (!rule.check(1, da))
				errors.append(rule.getErrorMessage()+"\n");
		} catch (Throwable e) {
	
			errors.append("Cross Edits Check Failed\n"+e.getMessage());
		}
		
		
		return errors;
	}
	
	
	class DataAccessObj implements IDataAccess {
		
		Map<String, String> map = new HashMap<String, String>();
		
		public Object getEditValue(int row, String column) throws Exception{
			return map.get(column);
		}
		
		public void setEditValue(int row, String column, String value) throws Exception{
			map.put(column, value);
		}
		
		public void setMap(Map<String, String> map){
			this.map = map;
		}
		
		public int getDefaultFund() throws Exception{
			return ClientConfig.getInstance().getDefaultFund();	
		}
		public int getMaxFundNumber() throws Exception{
			return ClientConfig.getInstance().getMaxFundNumber();
		}
	}
	
}
