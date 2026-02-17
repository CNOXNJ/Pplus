<%@ page language="java" session="true" errorPage="error.jsp"
	buffer="16kb"%>
<%@ include file="loginTest.jsp"%>

<!- Modifications: ENH960 -->

<HTML>
<HEAD>

<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<META HTTP-EQUIV="Cache-Control" CONTENT="no-store">

<SCRIPT LANGUAGE="JavaScript" TYPE="text/javascript">

function getParams(){
	document.rcmReport.envId.value = self.opener.getExportSource();
	document.rcmReport.projects.value = self.opener.getExportProjects();
	document.rcmReport.tables.value = self.opener.getExportTableIds();
	document.rcmReport.users.value = self.opener.getExportUserIds();
}

</SCRIPT>

<TITLE>WIP Report</TITLE>
</HEAD>

<BODY onload="getParams()">

<FORM NAME="rcmReport" METHOD="post" ACTION="<%=request.getContextPath()%>/action">

<INPUT TYPE="hidden" NAME='action' VALUE='com.csc.fsg.life.pw.web.actions.rcm.RCMExportAction' />
<INPUT TYPE="hidden" NAME='envId' />
<INPUT TYPE="hidden" NAME='projects' />
<INPUT TYPE="hidden" NAME='tables' />
<INPUT TYPE="hidden" NAME='users' />
<INPUT TYPE="hidden" NAME="format" VALUE="report"/>
<INPUT TYPE="hidden" NAME="INC_RES" VALUE="true"/>

<%
String errors = request.getParameter("errors");
String rowCount = request.getParameter("rowCount");
String content = com.csc.fsg.life.pw.web.utils.ReportJspBean.getContent("WIP", rowCount, errors);%>
<%=content%>

</FORM>
</BODY>
</HTML>
