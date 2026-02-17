package com.csc.fsg.life.pw.web.utils;

import java.io.UnsupportedEncodingException;
import java.sql.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderT000X;

/* Modifications: T0103, T0116, CCCV-E768 */

public final class HighValueHandler {
	
	private static Log _log = PWServerLogManager.getLog(HighValueHandler.class
	        .getPackage().getName());
	
	private static final byte ASTERISK_BYTE = (byte) 0x2A;

	private static final char ASTERISK = '*';

	private HighValueHandler() {
		super();
	}

	public static String convertHVToAsterisk(String s, String envId) {

		if (s == null || s.length() == 0)
			return s;
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		byte HIGHVALUE_BYTE_FROM_DB = environment.getHIGHVALUE_BYTE_RECEIVED();

		byte bytes[] =encode(s, environment);
			
		for (int i = 0; i < bytes.length; i++) {
			if ((byte) (bytes[i] & 0xff) == HIGHVALUE_BYTE_FROM_DB)
				bytes[i] = ASTERISK_BYTE;
		}

		return new String(bytes);
	}

	public static String convertAsteriskToHV(String s, String envId) {
		
		if (s == null || s.length() == 0)
			return s;

// SHK
//		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);

		char[] bytes = new char[s.length()];
		s.getChars(0, s.length(), bytes, 0);
		for (int i = 0; i < bytes.length; i++) {
			if ((bytes[i]) == '*')
				bytes[i] = 0x9f;
		}
		return new String(bytes);
/*		
		String encoding = getEncoding(environment);
		
		String str = null;
		try {
			str = new String(bytes);
		} catch (UnsupportedEncodingException us) {
			us.printStackTrace();

			str = new String(bytes);
		}
		return str;
*/
// SHK
	}

	public static String getHighValues(int noOfChars, String environment) {
		if (noOfChars <= 0)
			return null;
		return convertAsteriskToHV(getAsterisks(noOfChars), environment);
	}

	public static String getAsterisks(int noOfChars) {
		if (noOfChars <= 0)
			return null;

		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < noOfChars; i++)
			sb.append(ASTERISK);

		return sb.toString().trim();
	}

	public static boolean isAllAsterisks(String s) {
		if (s == null || s.trim().length() == 0)
			return false;
		return s.trim().equals(getAsterisks(s.trim().length()));
	}

	// T0116 - rewrite to use TPWEV table, and to read first, write if necessary
	public static byte retrieveHighValue(Connection conn, String schema,String environmentId)
		throws Exception {

		PreparedStatement iStmt = null;
		Statement stmt = null;
		ResultSet rs = null;

		byte hvByte = (byte) 0xff;
		byte[] hvBytes = new byte[3];
		for (int i = 0; i < 3; i++)
			hvBytes[i] = hvByte;

		String sqlDel = "DELETE FROM " + schema
				+ ".TOB1O WHERE COMPANY_CODE = 'ZZZ'";

		String sql = "INSERT INTO " + schema
				+ ".TOB1O (COMPANY_CODE, USER_AREA) " + "VALUES ('ZZZ', ?)";
		try {
			stmt = conn.createStatement();
			stmt.execute(sqlDel);

			iStmt = conn.prepareStatement(sql);
// SHK 2/28/2012 127409
			iStmt.setString(1, new String(hvBytes));
// SHK 2/28/2012 127409
			iStmt.execute();

			sql = "SELECT USER_AREA FROM " + schema
					+ ".TOB1O WHERE COMPANY_CODE = 'ZZZ'";
// SHK 2/28/2012 127409
			sql = "SELECT DISTINCT STAT_COMP_CODE FROM " + schema + ".TOB3O WHERE COMPANY_CODE = '000'";
// SHK 2/28/2012 127409
			rs = stmt.executeQuery(sql);

			String highValueString = null;
			while (rs.next())
				highValueString = rs.getString(1);

			hvBytes = encode(highValueString, EnvironmentManager.getInstance()
					.getEnvironment(environmentId));

			stmt.execute(sqlDel);

			_log.info("Highvalue char/byte from " + schema + " is "
					+ highValueString + "/" + Integer.toHexString(hvBytes[0]));

		} catch (Exception ex) {
			throw WrapperException.wrap(ex,
					"Exception while retrieving high Values " + environmentId);
		} finally {

			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			Utils.closePreparedStatement(iStmt);
		}
		return hvBytes[0];
	}
	
	public static String getEncoding(Environment env){
		String encoding = env.getHighValueEncoding();
		if (encoding==null) 
			encoding = System.getProperty("file.encoding");
		return encoding;
	}
	
	public static byte[] encode(String str,Environment env){
		byte[] bytes = null;
		try{
			bytes = str.getBytes(getEncoding(env));
		}catch (UnsupportedEncodingException us) {
			us.printStackTrace();
			bytes = str.getBytes();
		}
		return bytes;
	}
	

}
