<%@page import="java.util.*"%>
<%@page import="com.csc.fsg.life.webapp.xg.common.*"%>
<%@page import="com.csc.fsg.life.webapp.xg.lib.action.*"%>
<%@page import="com.csc.fsg.life.webapp.lib.*"%>

<%
long jspStartTime = System.currentTimeMillis();
%>

<SCRIPT>
  var globalStartTime = new Date().getTime();
</SCRIPT>

<%!/**
	 * Simple method to quote a string.
	 */
	public String quoteMe(String me) {

		return "'" + me + "'";
	}

	/** Simple method to replace all occurances of a character
	 * to a string within a string.
	 */
	public String replaceCharWithString(String in, char charToChange,
			String result) {

		StringBuffer sb = new StringBuffer(in.length());

		for (int i = 0; i < in.length(); i++) {
			char curChar = in.charAt(i);
			if (curChar == charToChange) {
				sb.append(result);
			} else {
				sb.append(curChar);
			}
		}

		return sb.toString();
	}

	/** Replace all occurances of ' with \'
	 */
	public String escapeSingleQuotes(String in) {

		return replaceCharWithString(in, '\'', "\\'");
	}
%>

<%
	UriLookup ulu = new XGUriLookup(application, request);
	String contextURL = ulu.getContextUri();
	String imageURL = ulu.getImageUri();
	String scriptURL = ulu.getScriptUri();
	String actionURL = ulu.getActionUri();
	String stylesheetURL = ulu.getStylesheetUri();
%>

<script>
var contextURL = "<%= contextURL %>";
var actionURL = "<%= actionURL %>";
</script>

