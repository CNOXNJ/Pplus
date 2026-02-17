<%@ page language="java" session="true" errorPage="error.jsp" buffer="16kb" %>
<jsp:useBean id="import_tablename" class="java.lang.String" scope="session" />

<!-- Modifications: ENH961 -->

<%@ include file="loginTest.jsp" %>
<HTML>
<HEAD>
<TITLE>Import Done</TITLE>
<SCRIPT LANGUAGE="JavaScript" TYPE="text/javascript">
<!--
function onLoadHandler()
{
   self.opener.notifyApplet();
   self.close();
}
//-->
</SCRIPT>
</HEAD>
<BODY ONLOAD="onLoadHandler()">
</BODY></HTML>
