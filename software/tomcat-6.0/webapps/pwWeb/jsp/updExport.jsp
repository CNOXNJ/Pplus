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

 	   var tmpStr = new String(window.location.href);
	   var qindex= tmpStr.indexOf('?');
	   var wizardName=tmpStr.substring(qindex+1,(qindex+1+16));
   
	   if(wizardName.match("IRUWizardManager")) {
		   	document.csc_export.params.value = self.opener.getIntRateUpdateWizardParams();
	   }else if(wizardName.match("IRTWizardManager")) {
	   		document.csc_export.params.value = self.opener.getResIntWizardParams();
	   }

}

function resetForm(){
  document.all.csc_export.reset();
  // V1 SPR 97 - get parameters again
  getParams();
}

</SCRIPT>
<TITLE>Export-Interest Rates</TITLE>
</HEAD>

<BODY onload="onLoadHandler()">
<FORM NAME="csc_export" METHOD="post" ACTION="<%=request.getContextPath()%>/action">
<INPUT TYPE="hidden" NAME='action' VALUE='com.csc.fsg.life.pw.web.actions.importexport.UpdExportAction' />
<INPUT TYPE="hidden" NAME="INC_RES" VALUE="true"/>
<INPUT TYPE="hidden" NAME="params">


<% 
String errors = request.getParameter("errors");
String content = com.csc.fsg.life.pw.web.utils.ExportJspBean.getContent("Export-Interest Rates", false, true, errors);%>
<%=content%>


</FORM>
</BODY>
</HTML>
