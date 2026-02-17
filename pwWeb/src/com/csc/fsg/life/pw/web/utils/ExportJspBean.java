package com.csc.fsg.life.pw.web.utils;

/* Modifications: WMABASEIXI-3751, WMABASEIXI-4516 */
// WMABASEIXI-3751 - remove HTML option if not sql, title width tweak
// WMABASEIXI-4516 - add showHtml option instead of using sql boolean

public class ExportJspBean {
	
	public static String getContent(String title,boolean sql,boolean showHtml,String errors)
	{
		StringBuffer sb = new StringBuffer();
		sb.append("<CENTER>\n");
		appendTitle(sb,title);
		if (errors!=null){
			appendTextAreaWindow(sb,errors);
		}else{
			
			if (sql)
				appendTextAreaWindow(sb,errors);
			appendFormatsWindow(sb, showHtml);
			appendButtonsWindow(sb,sql);
			appendWarning(sb);
		}

		sb.append("</CENTER>\n");
		
		return sb.toString();
	}


	private static void appendButtonsWindow(StringBuffer sb,boolean sql) {
		sb.append("<TABLE border=\"0\">\n");
		sb.append("<tr>\n");
		sb.append("<td bgcolor=\"white\" align=center style=\"font-weight: bold; font-size: 9pt; font-family: verdana; color: black; width=\"420\" height=\"15\">\n");
		sb.append("<input type=\"submit\" value= \"Export\"/>\n");
		sb.append("</td>\n");
		sb.append("<td bgcolor=\"white\" align=center style=\"font-weight: bold; font-size: 9pt; font-family: verdana; color: black; width=\"420\" height=\"15\">\n");

		// V1 SPR 97 - call resetForm in all versions
		//if (sql)
			sb.append("<input type=\"button\" value=\"Reset\" onclick=\"resetForm()\"/>\n");
		//else
		//	sb.append("<input type=\"reset\" value=\"Reset\"/>\n");
		sb.append("</td>\n");
		sb.append("</tr>\n");
		sb.append("</TABLE>\n");
	}

	private static void appendFormatsWindow(StringBuffer sb, boolean showHtml) {
		sb.append("<TABLE border=\"1\">\n");
		
		sb.append("<TR align=\"left\" valign=\"top\" bgcolor=\"silver\" >\n");
	 	sb.append("<TD bgcolor=\"silver\" style=\"font-weight: bold; text-align: center; font-size: 9pt; font-style:italic;font-family: verdana; color: black;vertical-align: middle\" width=\"420\" height=\"15\">\n");
		sb.append("Select the Export format</TD>\n");
		sb.append("</TR>\n");
		
		sb.append("<tr>\n");
		sb.append("<td bgcolor=\"white\" style=\"font-weight: bold; font-size: 9pt; font-family: verdana; color: black; width=\"420\" height=\"15\">\n");
		sb.append("<input type=\"radio\" name=\"format\" value=\"tsv\" checked=\"checked\">\nTab separated text file");
		sb.append("</td>\n");
		sb.append("</tr>\n");
		
		sb.append("<tr>\n");
		sb.append("<td bgcolor=\"white\" style=\"font-weight: bold; font-size: 9pt; font-family: verdana; color: black; width=\"420\" height=\"15\">\n");
		sb.append("<input type=\"radio\" name=\"format\" value=\"csv\">\n Comma separated text file</td>\n");
		sb.append("</tr>\n");
		
		sb.append("<tr>\n");
		sb.append("<td bgcolor=\"white\" style=\"font-weight: bold; font-size: 9pt; font-family: verdana; color: black; width=\"420\" height=\"15\">\n");
		sb.append("<input type=\"radio\" name=\"format\" value=\"excel\" >\nOpen text file in Microsoft Excel©");
		sb.append("</td>\n");
		sb.append("</tr>\n");

		if ( showHtml ) {
			sb.append("<tr>\n");	
			sb.append("<td bgcolor=\"white\" style=\"font-weight: bold; font-size: 9pt; font-family: verdana; color: black; width=\"420\" height=\"15\">\n");
			sb.append("<input type=\"radio\" name=\"format\" value=\"html\" >\nOpen HTML document in Browser");
			sb.append("</td>\n");
			sb.append("</tr>\n");
		}

		sb.append("</TABLE>\n");
		sb.append("<BR>\n");
	}

	private static void appendTextAreaWindow(StringBuffer sb,String errors) {
		sb.append("<TABLE border=\"1\">\n");
		sb.append("<TR align=\"left\" valign=\"top\" bgcolor=\"silver\" >\n");
		sb.append("<TD bgcolor=\"silver\" style=\"font-weight: bold; text-align: center; font-size: 9pt; font-style:italic;font-family: verdana; color: black;vertical-align: middle\" width=\"400\" height=\"15\">\n");
		if (errors==null)
			sb.append("SQL");
		else
			sb.append("Errors");
		sb.append("</TD>\n");
		sb.append("</TR>\n");
		sb.append("<TR align=\"left\" valign=\"top\" bgcolor=\"white\" >\n");
	 	sb.append("<TD bgcolor=\"white\" style=\"font-weight: normal; font-size: 9pt; font-family: verdana; color: black width=\"400\" height=\"50\">\n");
		sb.append("<TEXTAREA cols=\"53\" , rows=\"5\" name=\"");
		if (errors==null)
			sb.append("sql");
		else
			sb.append("errors");
		sb.append("\">\n");
		if (errors!=null) 
			sb.append(errors);
		sb.append("</TEXTAREA>\n");
		sb.append("</TD>\n");
		sb.append("</TR>\n");
		sb.append("</TABLE>\n");
		sb.append("<BR>\n");
	}

	
	private static void appendTitle(StringBuffer sb,String exportTitle) {
		
		sb.append("<TABLE border=\"0\" cellpadding=\"2\" cellspacing=\"0\" width=\"100%\">\n");
		sb.append("<TR align=\"left\" valign=\"top\" bgcolor=\"black\" >\n");
		sb.append("<TD style=\"font-weight: bold; text-align: right; font-size: 5pt;font-family: verdana; color: white\" height=\"20\">\n");
		sb.append("<I>Performance</I><BR>\n");
		sb.append("</TD>\n");
		sb.append("<TD style=\"font-weight: bold; text-align: left; font-size: 9pt; font-style:italic;font-family: verdana; color: white\" height=\"20\">\n");
		sb.append("<I>Plus</I>- COMPENSATION DESIGNER</TD>\n");
		sb.append("</TR>\n");
		sb.append("</TABLE>\n");

		sb.append("<TABLE border=\"1\" width=\"100%\">\n");
		sb.append("<TR align=\"left\" valign=\"top\" bgcolor=\"silver\" >\n");
		sb.append("<TD bgcolor=\"silver\" style=\"font-weight: bold; text-align: center; font-size: 9pt; font-style:italic;font-family: verdana; color: black;vertical-align: middle\" height=\"25\">\n");
		sb.append(exportTitle);
		sb.append("</TD>\n");
		sb.append("</TR>\n");
		sb.append("</TABLE>\n");

		sb.append("<BR>\n");
	}
	
	private static void appendWarning(StringBuffer sb) {
		sb.append("<P>\n")
			.append("<CENTER>\n")
			.append("<TABLE border=\"1\">\n")
			.append("<TR align=\"left\" valign=\"top\" bgcolor=\"silver\" >\n")
			.append("<TD bgcolor=\"silver\" style=\"text-align: left; font-size: 9pt;;font-family: verdana; color: black;vertical-align: middle\" width=\"885\" height=\"50\">\n")
			.append("WARNING: In case you are exporting more than 65535 rows, it is suggested that you do not use the \"Open text file in Microsoft Excel©\" option." )
			.append("</TD></TR></TABLE>\n")
			.append("</CENTER>\n");
	}
}
