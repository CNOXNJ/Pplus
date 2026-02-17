<%@ page language="java" session="true" errorPage="error.jsp" buffer="16kb"%>
<%@ include file="loginTest.jsp"%>

<HTML>
<HEAD>

<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<META HTTP-EQUIV="Cache-Control" CONTENT="no-store">

<SCRIPT LANGUAGE="JavaScript" TYPE="text/javascript">
function onLoadHandler() {
	getParams();	
	self.focus();
	self.resizeTo(700,420);
}

function getParams(){
 document.csc_export.params.value = self.opener.getASUData();
}

function resetForm(){
  document.all.csc_export.reset();
  // V1 SPR 97 - get parameters again
  getParams();
}

</SCRIPT>

<TITLE>Export-Annual Statement Interest Rates</TITLE>
</HEAD>

<BODY onload="onLoadHandler()">
<FORM NAME="csc_export" METHOD="post" ACTION="<%=request.getContextPath()%>/action">
<INPUT TYPE="hidden" NAME='action' VALUE='com.csc.fsg.life.pw.web.actions.importexport.ASUExportAction' />
<INPUT TYPE="hidden" NAME='params' />
<INPUT TYPE="hidden" NAME="INC_RES" VALUE="true"/>

<% 
String errors = request.getParameter("errors");
String content = com.csc.fsg.life.pw.web.utils.ExportJspBean.getContent("Export-Annual Statement Interest Rates", false, true, errors);%>
<%=content%>

</FORM>
</BODY>
</HTML>
