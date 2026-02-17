package com.csc.fsg.life.pw.web.utils;

/* Modifications: WMABASEIXI-3751 */
// WMABASEIXI-3751 - added class

public class ReportJspBean {
	
	public static String getContent(String type, String rowCount, String errors)
	{
		StringBuffer sb = new StringBuffer();
		
		int numRows = Integer.parseInt(rowCount);

		appendTitle(sb,type);
		appendText(sb, numRows, type, errors);
		appendButtons(sb);
		appendWarning(sb, numRows);
	
		return sb.toString();
	}


	private static void appendButtons(StringBuffer sb) {
		sb.append("<br>");
		sb.append("<CENTER>\n");
		sb.append("<TABLE border=\"0\">\n");
		sb.append("<tr>\n");
		sb.append("<td align=center style=\"font-weight: bold; font-size: 9pt; font-family: verdana; color: black; width=\"420\" height=\"15\">\n");
		sb.append("<input type=\"submit\" value= \"Generate Report\"/>\n");
		sb.append("</td>\n");
		sb.append("<td align=center style=\"font-weight: bold; font-size: 9pt; font-family: verdana; color: black; width=\"420\" height=\"15\">\n");
		sb.append("<input type=\"button\" value=\"Cancel\" onclick=\"window.close()\"/>\n");
		sb.append("</td>\n");
		sb.append("</tr>\n");
		sb.append("</TABLE>\n");
		sb.append("</CENTER>\n");
	}

	private static void appendText(StringBuffer sb, int numRows, String reportType, String errors) {
		if ( errors != null ) {
			sb.append(errors).append("<br>");
		}
		
		sb.append("<center><TABLE>\n")
		.append("<TR align=\"left\" valign=\"top\">\n")
		.append("<TD style=\"text-align: left; font-size: 9pt;;font-family: verdana; color: black;vertical-align: middle\">\n")
		.append("This will generate a report on " + numRows + " " + reportType + " row(s).")
		.append("</TD></TR></TABLE></center>\n");
	}

	private static void appendWarning(StringBuffer sb, int numRows) {
		if ( numRows > 2000 ) {
			sb.append("<P>\n")
				.append("<CENTER>\n")
				.append("<TABLE border=\"1\">\n")
				.append("<TR align=\"left\" valign=\"top\" bgcolor=\"silver\" >\n")
				.append("<TD bgcolor=\"silver\" style=\"text-align: left; font-size: 9pt;;font-family: verdana; color: black;vertical-align: middle\" width=\"885\" height=\"50\">\n")
				.append("WARNING: Long delays may occur when opening a report this large in the browser."
				+ "  It is suggested that you choose the \"Save\" option and not the \"Open\" option when prompted.")
				.append("</TD></TR></TABLE>\n")
				.append("</CENTER>\n");
		}
	}

	private static void appendTitle(StringBuffer sb,String reportType) {
		
		sb.append("<CENTER>\n");
		sb.append("<TABLE border=\"0\" cellpadding=\"2\" cellspacing=\"0\" width=\"100%\">\n");
		sb.append("<TR align=\"left\" valign=\"top\" bgcolor=\"black\" >\n");
		sb.append("<TD style=\"font-weight: bold; text-align: right; font-size: 5pt;font-family: verdana; color: white\" height=\"20\">\n");
		sb.append("<I>Performance</I><BR>\n");
		sb.append("</TD>\n");
		sb.append("<TD style=\"font-weight: bold; text-align: left; font-size: 9pt; font-style:italic;font-family: verdana; color: white\" height=\"20\">\n");
		sb.append("<I>Plus</I> - COMPENSATION DESIGNER</TD>\n");
		sb.append("</TR>\n");
		sb.append("</TABLE>\n");

		sb.append("<TABLE border=\"1\" width=\"100%\">\n");
		sb.append("<TR align=\"left\" valign=\"top\" bgcolor=\"silver\" >\n");
		sb.append("<TD bgcolor=\"silver\" style=\"font-weight: bold; text-align: center; font-size: 9pt; font-style:italic;font-family: verdana; color: black;vertical-align: middle\" height=\"25\">\n");
		sb.append(reportType).append(" Report");
		sb.append("</TD>\n");
		sb.append("</TR>\n");
		sb.append("</TABLE>\n");
		sb.append("</CENTER>\n");

		sb.append("<BR>\n");
	}	
}
