<%@ page language="java" session="true" errorPage="error.jsp" buffer="16kb" import="java.util.*"%>

<%@ include file="loginTest.jsp" %>
<HTML>
<HEAD>
<TITLE>Import Errors</TITLE>
<SCRIPT LANGUAGE="JavaScript" TYPE="text/javascript">
function onLoadHandler()
{
   self.focus();
}
</SCRIPT>
</HEAD>
<BODY ONLOAD="onLoadHandler()">
<center><u><H3>IMPORT ERRORS</H3></u>
<br>

<%

long errorLimit = 1000;

Vector errorVector = ( Vector )session.getAttribute("ERRORS");

int size = errorVector.size();
if (size >errorLimit ){
	out.print("<H4>Displaying the first "+ errorLimit +" of "+size+" errors. </H4>");
	size = 1000;
}

out.print("<TABLE border ='1' width = '700'>");
out.print("<TR><TD><B>ROW</B></TD><TD><B>COLUMN_NAME</B></TD><TD><B>FIELD_VALUE</B></TD><TD><B>ALLOWABLE VALUES</B></TD></TR>");

for( int i=0;i<size;i++)
{
	Vector errorRow = (Vector)errorVector.elementAt(i);
	
	String rowNum = (String)errorRow.elementAt( 0 );
	String column = (String)errorRow.elementAt( 1 );
	String field = (String)errorRow.elementAt( 2 );
	String aValues = (String)errorRow.elementAt( 3 );
	
	out.print("<TR><td bgcolor=white>"+rowNum+"</td>");
	out.print("<td bgcolor=white>"+column+"</td>");
	out.print("<td bgcolor=white>"+field+"</td>");
	out.print("<td bgcolor=white>"+aValues+"</td></TR>");
}
%>
</TABLE>
</center>
</BODY>
</HTML>