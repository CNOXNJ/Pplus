package com.csc.fsg.life.pw.web.utils;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Properties;
import java.util.StringTokenizer;

import com.csc.fsg.life.exceptions.WrapperException;

/* Modifications: T0091 */

public final class RowDescUtils {

	private static Properties props = new Properties();

	public static final String DESCLAIMER = "/*\n* THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL"
			+ "\n* SERVICES GROUP. IT MAY NOT BE COPIED IN WHOLE OR"
			+ "\n* IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF"
			+ "\n* CSC FINANCIAL SERVICES GROUP." + "\n*/";
	static {
		try {
			InputStream ls = RowDescUtils.class
					.getResourceAsStream("RowDescGen.properties");
			if (ls == null)
				throw new FileNotFoundException(
						"RowDescGen.properties not found.");
			props.load(ls);
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}
	}

	public static final String BR_DRIVER = props.getProperty("BR_DRIVER",
			"COM.ibm.db2.jdbc.app.DB2Driver");

	public static final String BR_URL = props.getProperty("BR_URL",
			"jdbc:db2:DB2G");

	public static String BR_USER = props.getProperty("BR_USER", "");

	public static String BR_PASSWORD = props.getProperty("BR_PASSWORD", "");

	public static String BR_SCHEMA = props.getProperty("BR_SCHEMA", "");

	public static String OUTPUT_DIR = props.getProperty("OUT_PATH", "");

	public static String DN_USER = props.getProperty("DN_USER", "");

	public static String DN_PASSWORD = props.getProperty("DN_PASSWORD", "");

	public static String DN_SCHEMA = props.getProperty("DN_SCHEMA", "");

	public static String DN_DBURL = props.getProperty("DN_URL", "");
	
	public static String PRODUCT_SYSTEM = props.getProperty("PRODUCT_SYSTEM", "WMA");

	public static final String DN_DRIVER = props.getProperty("DN_DRIVER",
			"COM.ibm.db2.jdbc.app.DB2Driver");

	public static final ArrayList<String> getTableList(String TABLE_LIST) {

		StringTokenizer st = new StringTokenizer(TABLE_LIST, ",");
		ArrayList<String> tableList = new ArrayList<String>();
		int count = 0;
		while (st.hasMoreTokens()) {
			tableList.add(st.nextToken());
			count++;
		}
		return tableList;
	}

	public static final ArrayList<String> getTableList() throws IOException {

		InputStream ls = RowDescUtils.class.getResourceAsStream("Tables.txt");
		if (ls == null)
			throw new FileNotFoundException("Tables.txt not found.");

		boolean blockComment = false;
		ArrayList<String> tableList = new ArrayList<String>();
		BufferedReader br = new BufferedReader(new InputStreamReader(ls));

		while (true) {
			String line = br.readLine();
			if (line == null) { // end of file
				break;
			}
			if (!line.startsWith("#")) { // ignore
				if (!blockComment) {
					if (line.startsWith("//")) { // force end-of-file
						break;
					}
					int index = line.indexOf("/*");
					if (index != -1) {
						blockComment = true;
						String table = line.substring(0, index);
						if (table != null && !(table.trim().equals("")))
							tableList.add(table.trim());
					} else {
						if (line.trim().length() != 0) { // ignore comments
							tableList.add(line);
						} else {
							continue;
						}
					}

				} else {
					int index = line.indexOf("*/");
					if (index != -1) {
						blockComment = false;
						String table = line.substring(index + ("*/".length()));
						if (table != null && !(table.trim().equals("")))
							tableList.add(table.trim());
					} else {
						continue;
					}
				}
			}

		}
		br.close();
		return tableList;
	}

}