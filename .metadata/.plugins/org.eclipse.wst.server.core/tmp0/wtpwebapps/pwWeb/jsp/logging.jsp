<%@ page language="java" session="true" errorPage="error.jsp" buffer="16kb" %>
<%@ page import="com.csc.fsg.life.pw.web.log.*" %>
<jsp:useBean id="logging_errmsg" class="java.lang.String" scope="session"/>
<%
response.setHeader( "Pragma", "no-cache");
response.setHeader( "Cache-Control", "no-store");
%>
<%@ include file="loginTest.jsp" %>
<HTML>
<HEAD>
<LINK REL="STYLESHEET" HREF="../css/security.css" TYPE="text/css">
<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<META HTTP-EQUIV="Cache-Control" CONTENT="no-store">
<SCRIPT LANGUAGE="JavaScript" TYPE="text/javascript">
<!--

function onLoadHandler()
{
}

function isFormValid( f )
{
   return true;
}

//-->
</SCRIPT>

<TITLE>Logging Levels</TITLE></HEAD>
<BODY ONLOAD="onLoadHandler()">
<CENTER>
<H3>SERVER LOGGING LEVELS</H3>

<%

if( logging_errmsg.length() != 0 )
{
%>
<H3><%= logging_errmsg %></H3>

<%
}

session.removeAttribute( "logging_errmsg" );
%>

<%
String levels[] = { "OFF", "ERROR", "WARN", "INFO", "DEBUG", "TRACE" };
String systems[] = { "General", "RCM", "IO", "Import/Export", "SQL" };
String selected[] = { "OFF", "OFF", "OFF", "OFF", "OFF" };

selected[0] = PWServerLogManager.getLevel("general");
selected[1] = PWServerLogManager.getLevel("com.csc.fsg.life.pw.web.actions.rcm");
selected[2] = PWServerLogManager.getLevel("com.csc.fsg.life.pw.web.io");
selected[3] = PWServerLogManager.getLevel("com.csc.fsg.life.pw.web.actions.importexport");
selected[4] = PWServerLogManager.getLevel("com.csc.fsg.life.pw.web.utils.SqlPW");
%>

<FORM NAME="csc_logging" METHOD="post" ACTION="../action" ONSUBMIT="return isFormValid(this)">
<INPUT TYPE="hidden" NAME='action' VALUE='com.csc.fsg.life.pw.web.actions.LoggingAction'/>
<TABLE ALIGN="center" BORDER="3"  bgcolor="#CCCCCC">
<%
for (int i=0; i < systems.length; i++) {
%>
	<TR>
	<TD ALIGN="right">&nbsp;<B><%=systems[i]%></B>&nbsp;</TD>
	<TD>
	<SELECT NAME="<%=systems[i]%>Level">
	<%
	for (int j=0; j < levels.length; j++) {
	%>
		<OPTION VALUE="<%= levels[j] %>" <% if (selected[i].equals(levels[j])) {%>SELECTED<%}%>><%= levels[j] %></OPTION>
	<%
	}
	%>	
	</SELECT>
	</TD>
	</TR>
<%
}
%>	
</TABLE>

<P><INPUT TYPE="submit" style="HEIGHT: 26px; WIDTH: 141px" VALUE="Set Levels">

</FORM>
</CENTER>

</BODY></HTML>
