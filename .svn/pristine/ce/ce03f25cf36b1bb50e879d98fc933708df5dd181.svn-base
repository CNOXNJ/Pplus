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
	self.resizeTo(700,400);
}

function getParams()
{
	arrayAsAString = self.opener.getAuditFilter();
	realJsString = arrayAsAString + "";
	arrayFromJava = realJsString.split("|");
	
	for( i = 0;i < arrayFromJava.length;i++)
	{
		index = arrayFromJava[ i ].indexOf( "=");
		if( index != -1)
		{
			key = arrayFromJava[i].substring(0,index);
			value = arrayFromJava[i].substring(index+1);
			if( !value ==(""))
			{
				keyValue = "document.csc_export."+key+".value='"+value+"'";
				eval(keyValue);
			}	
		}
	}
}

function resetForm(){
  document.all.csc_export.reset();
  // V1 SPR 97 - get parameters again
  getParams();
}

</SCRIPT>

<TITLE>Export Audit/Error</TITLE>
</HEAD>

<BODY onload="onLoadHandler()">

<FORM NAME="csc_export" METHOD="post" ACTION="<%=request.getContextPath()%>/action">
<INPUT TYPE="hidden" NAME="Environment"/>
<INPUT TYPE="hidden" NAME="Packages" />
<INPUT TYPE="hidden" NAME='Source'/>
<INPUT TYPE="hidden" NAME='Projects'/>
<INPUT TYPE="hidden" NAME='Users'/>
<INPUT TYPE="hidden" NAME='Tables'/>
<INPUT TYPE="hidden" NAME='StDate'/>
<INPUT TYPE="hidden" NAME='EndDate'/>
<INPUT TYPE="hidden" NAME='SortBy'/>
<INPUT TYPE="hidden" NAME="INC_RES" VALUE="true"/>
<INPUT TYPE="hidden" NAME='action' VALUE='com.csc.fsg.life.pw.web.actions.rcm.AuditErrorExportAction'/>

<%
 String errors = request.getParameter("errors");
 String content = com.csc.fsg.life.pw.web.utils.ExportJspBean.getContent("Export Audit Log", false, false, errors);%>
<%=content%>


</FORM>
</BODY>
</HTML>
