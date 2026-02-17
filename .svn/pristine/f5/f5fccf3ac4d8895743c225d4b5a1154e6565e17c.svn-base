/*
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg;

import java.text.SimpleDateFormat;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;

public class StringHelper {

	public StringHelper() {
		super();
	}

	public static String replaceAll( String original, String find, String replacement) {
		if( original == null || find == null || replacement == null)
			return null;

		int i = 0;
		if ((i = original.indexOf(find)) > -1)
			return original.substring(0, i)
				+ replacement
				+ replaceAll(
					original.substring(i + find.length()),
					find,
					replacement);
		return original;
	}
	
	
	 /**	
	 * This method takes a string returns a boolean indicating:
	 *   TRUE if all characters in the string are numeric (0-9)
	 *   FALSE if any characters in the string are not numeric
	 * Added it on 4/12/2004
	 */
	public static boolean isNumeric(String string) throws UnsupportedOperationException
	{

		boolean imNumeric = true;

		for (int i = 0; i < string.length() && imNumeric == true; i++) {
			if(string.charAt(i) < '0' || string.charAt(i) > '9') 
				imNumeric = false;
		}

		return imNumeric;
	}
	
	
	/**
	 * This method takes a string returns a boolean indicating:  
	 * TRUE if all characters in the string are in date format
	 * FALSE if any characters in the string are not in date format
	 * Date format define as 
	 * 
	 * 		"mm-dd-yyyy",
	 *		"yyyy-mm-dd",
	 * 		"dd-mm-yyyy",
	 *		"mm/dd/yyyy",
	 * 		"yyyy/mm/dd",
	 *		"dd/mm/yyyy",....etc.  see below 
	 */
	
	public static boolean checkDate(String dateStringFormat){
		final Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
		String[] dateFormats = {
			"yyyy-mm-dd",
			"yyyy-dd-mm",
			"mm-dd-yyyy",
			"dd-mm-yyyy", //Asian date format start with date, month and year
			"mm-dd-yy",
			"dd-mm-yy", //Asian date format start with date, month and year
			"yy-mm-dd",
			"yy-dd-mm",
			"yyyy/mm/dd",
			"yyyy/dd/mm",
			"mm/dd/yyyy",
			"dd/mm/yyyy", //Asian date format start with date, month and year
			"mm/dd/yy",
			"dd/mm/yy", //Asian date format start with date, month and year
			"yy/mm/dd",
			"yy/dd/mm",	
		};
		
		boolean isDate = false;
		for (String dateFormat : dateFormats) {
			isDate = isValidDate(dateFormat, dateStringFormat);
			if(isDate)
				break;
			
		}//end for
		
		if(isDate){
			log.info("Date field:  " +  dateStringFormat);
		}else{
			log.info("Not a date field  " + dateStringFormat);
		}
		return isDate;
	}
	
	public static boolean isValidDate(String format, String s){
		
		SimpleDateFormat dateFormat = new SimpleDateFormat(format);
		boolean isDate = true;
		
		try {
            dateFormat.parse(s);
        } catch (Exception e) {
            isDate = false;
        }
		return isDate;
	}
}
