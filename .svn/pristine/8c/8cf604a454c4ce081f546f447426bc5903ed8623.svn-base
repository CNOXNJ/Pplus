package com.csc.fsg.life.pw.web.io;

import java.util.Vector;


import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.IOTokenizer;

/* Modifications: T0103, T0091 */

/**
 */
public class PlanKey {

	public static String getUndelimPlanKey(String delimPlanKey, String envId,
	        String delim) throws Exception {
		int numberOfKeyFields = PlanTO.PLAN_KEYS;
		StringBuffer processedKey = new StringBuffer();
		IOTokenizer tokenizer = new IOTokenizer(delimPlanKey, delim);
		int numberOfColumns = tokenizer.countTokens();
		
		Vector<ColumnDescriptor> cds = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr().getTableDescriptor(
		        "000").getColumnDescriptors();

	
		if (numberOfColumns != numberOfKeyFields) {
			throw new Exception("No of Columns are not matched ");
		}

		// first 8 fields constitute plankey for T000X
		for (int count = 0; count < numberOfKeyFields; count++) {
			ColumnDescriptor cd = cds.get(count);
			processedKey.append(padColumnValue(tokenizer.nextToken(), cd,
			        envId));
		}
	
		return processedKey.toString();
	}

	private static String padColumnValue(String columnValue,
	        ColumnDescriptor cd, String schema) throws Exception {

		StringBuffer returnValue = new StringBuffer();

		int originalColumnLength = cd.getColumnSize();
		UtilMethods.appendTrailingSpaces(returnValue, columnValue,
		        originalColumnLength);
		return returnValue.toString();
	}

}
