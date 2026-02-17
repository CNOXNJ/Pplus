<%@ page language="java" session="true" errorPage="error.jsp"
	buffer="16kb"%>
<%@ include file="loginTest.jsp"%>

<HTML>
<HEAD>

<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<META HTTP-EQUIV="Cache-Control" CONTENT="no-store">

<SCRIPT LANGUAGE="JavaScript" TYPE="text/javascript">

function onLoadHandler() {
	getParams();	
	self.focus();
	self.resizeTo(700,400);
}

function getParams(){
 document.csc_export.envId.value = self.opener.getExportSource();
 document.csc_export.projects.value = self.opener.getExportProjects();
 document.csc_export.tables.value = self.opener.getExportTableIds();
 document.csc_export.users.value = self.opener.getExportUserIds();
}

function resetForm(){
  document.all.csc_export.reset();
  // V1 SPR 97 - get parameters again
  getParams();
}

</SCRIPT>

<TITLE>WIP Export</TITLE>
</HEAD>

<BODY onload="onLoadHandler()">

<FORM NAME="csc_export" METHOD="post" ACTION="<%=request.getContextPath()%>/action">

<INPUT TYPE="hidden" NAME='action' VALUE='com.csc.fsg.life.pw.web.actions.rcm.RCMExportAction' />
<INPUT TYPE="hidden" NAME='envId' />
<INPUT TYPE="hidden" NAME='projects' />
<INPUT TYPE="hidden" NAME='tables' />
<INPUT TYPE="hidden" NAME='users' />
<INPUT TYPE="hidden" NAME="INC_RES" VALUE="true"/>

<% 
String errors = request.getParameter("errors");
String content = com.csc.fsg.life.pw.web.utils.ExportJspBean.getContent("WIP Export", false, false, errors);%>
<%=content%>

</FORM>
</BODY>
</HTML>
