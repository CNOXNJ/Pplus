package com.csc.fsg.life.pw.web.actions.importexport;

import java.util.Vector;

import com.csc.fsg.life.pw.web.controller.IResponse;
import com.csc.fsg.life.pw.common.util.IOTokenizer;

/* Modifications: T0103 */
// T0103 - IOTokenizer moved to common

public class ExportUtils {

	public static final int STRINGBUFFER_ROWSIZE = 32768;

	public static final int FORMAT_HTML = 0;

	public static final int FORMAT_TSV = 1;

	public static final int FORMAT_CSV = 2;

	public static final int FORMAT_XML = 3;

	public static final int FORMAT_RESULTSET_TEMPLATE = 4;

	public static final int DESTINATION_BROWSER = 0;

	public static final int DESTINATION_EXCEL = 1;

	public static final int DESTINATION_LOTUS = 2;

	// public static final char HIGHVALUE_CHAR =
	// Constants.HIGHVALUES_1_BYTE.charAt(0);
	// public static final char CHAR2REPLACE = '*';

	private ExportUtils() {
		super();
	}

	public static int getDestination(String s) {

		int i = DESTINATION_BROWSER;

		if (s.equalsIgnoreCase("excel")) {
			i = DESTINATION_EXCEL;
		} else if (s.equalsIgnoreCase("lotus")) {
			i = DESTINATION_LOTUS;
		}

		return i;
	}

	public static int getFormat(String s) {

		int i = -1;

		if (s.equals("html")) {
			i = FORMAT_HTML;
		} else if (s.equals("tsv")) {
			i = FORMAT_TSV;
		} else if (s.equals("csv")) {
			i = FORMAT_CSV;
		} else if (s.equals("xml")) {
			i = FORMAT_XML;
		} else if (s.equals("template")) {
			i = FORMAT_RESULTSET_TEMPLATE;
		}

		return i;
	}

	public static void outputXML(Vector IntUpdateAllData, IResponse out) {

		StringBuffer sb = new StringBuffer(ExportUtils.STRINGBUFFER_ROWSIZE);
		String FirstRow = (String) IntUpdateAllData.elementAt(0);
		IOTokenizer ColumnNamesToken = new IOTokenizer(FirstRow, "\t");
		int cols = ColumnNamesToken.countTokens();
		String[] ColumnNames = new String[cols];

		sb.append("<table columns=\"" + (cols) + "\">\r\n");
		sb.append("<r>\r\n");

		for (int i = 0; i < cols; i++) {
			ColumnNames[i] = ColumnNamesToken.nextToken();
			sb.append("<h name=\"");
			sb.append(ColumnNames[i]);
			sb.append("\" java-sql-type=\"");
			sb.append("VARCHAR");
			sb.append("\" db-type=\"");
			sb.append("VARCHAR");
			sb.append("\"/>\r\n");
		}
		sb.append("</r>\r\n");

		out.println(sb.toString());

		For: for (int j = 1; j < IntUpdateAllData.size(); j++) {

			sb.setLength(0);
			sb.append("<r>\r\n");
			String datarow = (String) IntUpdateAllData.elementAt(j);
			IOTokenizer datarowToken = new IOTokenizer(datarow, "\t");

			if (datarowToken.countTokens() < cols - 1) {
				out.println("Not a Valid Row ");
				continue For;
			}

			for (int i = 0; i < cols; i++) {
				sb.append("<c>");
				sb.append(datarowToken.nextToken());
				sb.append("</c>\r\n");
			}
			sb.append("</r>\r\n");
			out.println(sb.toString());
		}

		sb.append("</table>\r\n");
		out.println(sb.toString());
	}

	public static void setResponseAttributes(IResponse res, int format,
			int destination, String tablename) {

		String filename = null;
		String contentType;

		switch (destination) {

			case ExportUtils.DESTINATION_EXCEL:
				contentType = "application/vnd.ms-excel";
				break;
			case ExportUtils.DESTINATION_LOTUS:
				contentType = "application/vnd.lotus-1-2-3";
				break;
			default:
				switch (format) {

					case ExportUtils.FORMAT_HTML:
						contentType = "text/html";
						break;
					case ExportUtils.FORMAT_TSV:
						filename = tablename + ".txt";
						contentType = "text/tab-separated-values";
						break;
					case ExportUtils.FORMAT_CSV:
						filename = tablename + ".csv";
						contentType = "text/x-comma-separated-values";
						break;
					case ExportUtils.FORMAT_XML:
						contentType = "text/xml";
						break;
					case ExportUtils.FORMAT_RESULTSET_TEMPLATE:
						filename = tablename + ".txt";
						contentType = "text/tab-separated-values";
						break;
					default:
						contentType = "text/plain";
						break;
				}
				break;
		}

		res.setContentType(contentType);

		if (filename != null) {
			res.setHeaderInfo("Content-Disposition", "attachment; filename=\""
					+ filename + "\"");
		}

		// res.setHeaderInfo("Accept-Encoding", "x-gzip");

		if (format == ExportUtils.FORMAT_XML) {
			res.println("<?xml version=\"1.0\" encoding=\"UTF-8\" ?>\r\n");
		}
	}

	public static String sqlTypeAsString(int type) {

		String s = null;

		switch (type) {

			case java.sql.Types.ARRAY:
				s = "ARRAY";
				break;
			case java.sql.Types.BIGINT:
				s = "BIGINT";
				break;
			case java.sql.Types.BINARY:
				s = "BINARY";
				break;
			case java.sql.Types.BIT:
				s = "BIT";
				break;
			case java.sql.Types.BLOB:
				s = "BLOB";
				break;
			case java.sql.Types.CHAR:
				s = "CHAR";
				break;
			case java.sql.Types.CLOB:
				s = "CLOB";
				break;
			case java.sql.Types.DATE:
				s = "DATE";
				break;
			case java.sql.Types.DECIMAL:
				s = "DECIMAL";
				break;
			case java.sql.Types.DISTINCT:
				s = "DISTINCT";
				break;
			case java.sql.Types.DOUBLE:
				s = "DOUBLE";
				break;
			case java.sql.Types.FLOAT:
				s = "FLOAT";
				break;
			case java.sql.Types.INTEGER:
				s = "INTEGER";
				break;
			case java.sql.Types.JAVA_OBJECT:
				s = "JAVA_OBJECT";
				break;
			case java.sql.Types.LONGVARBINARY:
				s = "LONGVARBINARY";
				break;
			case java.sql.Types.LONGVARCHAR:
				s = "LONGVARCHAR";
				break;
			case java.sql.Types.NULL:
				s = "NULL";
				break;
			case java.sql.Types.NUMERIC:
				s = "NUMERIC";
				break;
			case java.sql.Types.OTHER:
				s = "OTHER";
				break;
			case java.sql.Types.REAL:
				s = "REAL";
				break;
			case java.sql.Types.REF:
				s = "REF";
				break;
			case java.sql.Types.SMALLINT:
				s = "SMALLINT";
				break;
			case java.sql.Types.STRUCT:
				s = "STRUCT";
				break;
			case java.sql.Types.TIME:
				s = "TIME";
				break;
			case java.sql.Types.TIMESTAMP:
				s = "TIMESTAMP";
				break;
			case java.sql.Types.TINYINT:
				s = "TINYINT";
				break;
			case java.sql.Types.VARBINARY:
				s = "VARBINARY";
				break;
			case java.sql.Types.VARCHAR:
				s = "VARCHAR";
				break;
		}

		return s;
	}

}
