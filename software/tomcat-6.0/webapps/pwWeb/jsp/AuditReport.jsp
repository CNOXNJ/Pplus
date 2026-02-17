<%@ page language="java" session="true" errorPage="error.jsp" buffer="16kb"%>
<%@ include file="loginTest.jsp"%>

<!- Modifications: ENH960 -->

<HTML>
<HEAD>

<META HTTP-EQUIV="Pragma" CONTENT="no-cache">
<META HTTP-EQUIV="Cache-Control" CONTENT="no-store">

<SCRIPT LANGUAGE="JavaScript" TYPE="text/javascript">

function getParams()
{
	arrayAsAString = self.opener.getAuditFilter();
	realJsString = arrayAsAString + "";
	arrayFromJava = realJsString.split("|");

	submit = false;
	for( i = 0;i < arrayFromJava.length;i++)
	{
		index = arrayFromJava[ i ].indexOf( "=");
		if( index != -1)
		{
			key = arrayFromJava[i].substring(0,index);
			value = arrayFromJava[i].substring(index+1);
			if( !value ==(""))
			{
				keyValue = "document.auditReport."+key+".value='"+value+"'";
				eval(keyValue);
			}	
		}
	}
}

</SCRIPT>

<TITLE>Audit Report</TITLE>
</HEAD>

<BODY onload="getParams()">

<FORM NAME="auditReport" METHOD="post" ACTION="<%=request.getContextPath()%>/action">
<INPUT TYPE="hidden" NAME="Environment"/>
<INPUT TYPE="hidden" NAME="Packages" />
<INPUT TYPE="hidden" NAME='Source'/>
<INPUT TYPE="hidden" NAME='Projects'/>
<INPUT TYPE="hidden" NAME='Users'/>
<INPUT TYPE="hidden" NAME='Tables'/>
<INPUT TYPE="hidden" NAME='StDate'/>
<INPUT TYPE="hidden" NAME='EndDate'/>
<INPUT TYPE="hidden" NAME='SortBy'/>
<INPUT TYPE="hidden" NAME="format" VALUE="report"/>
<INPUT TYPE="hidden" NAME="INC_RES" VALUE="true"/>
<INPUT TYPE="hidden" NAME='action' VALUE='com.csc.fsg.life.pw.web.actions.rcm.AuditErrorExportAction'/>

<%
String errors = request.getParameter("errors");
String rowCount = request.getParameter("rowCount");
String content = com.csc.fsg.life.pw.web.utils.ReportJspBean.getContent("Audit", rowCount, errors);%>
<%=content%>

</FORM>
</BODY>
</HTML>
