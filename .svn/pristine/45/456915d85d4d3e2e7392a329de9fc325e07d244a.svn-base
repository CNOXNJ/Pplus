package com.csc.fsg.life.pw.web.actions.brcc;

import java.sql.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.HighValueHandler;
import org.apache.commons.logging.Log;

public class BrccUtils {

	private static Log _log = PWServerLogManager.getLog(BrccUtils.class
	        .getPackage().getName());

	public static int getOccurenceNo(String s, char toFind) {
		if (s == null || s.indexOf(toFind) == -1)
			return -1;

		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			if (s.charAt(i) == toFind)
				count++;
		}
		return count;
	}

	public static void setParams(String envId, PreparedStatement ps,
	        String query) throws Exception {

		_log.debug(" Query -> " + query);

		int params = getOccurenceNo(query, '?');
		for (int i = 0; i < params; i++)
			ps.setString(i + 1, "%" + HighValueHandler.getHighValues(1, envId)+ "%");

	}

}
