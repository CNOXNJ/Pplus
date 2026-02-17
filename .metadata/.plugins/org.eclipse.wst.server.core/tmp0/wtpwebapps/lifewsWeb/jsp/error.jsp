<%@ page language="java" isErrorPage="true" import="java.util.*"%>
<%@ page import="java.io.*"%>
<%!
	Enumeration _enum = null;
	String _values[] = null;

	protected String getStackTrace(Throwable t) {

		String s = null;
		ByteArrayOutputStream bos = new ByteArrayOutputStream(512);
		PrintWriter pw = new PrintWriter(bos);

		try {
			t.printStackTrace(pw);
			pw.flush();

			s = bos.toString();
			pw.close();
			bos.close();
		} catch (IOException e) {
		}
		return s;
	}
	%>

<HTML>
<HEAD>
<TITLE>Output Management</TITLE>
<H2 align="center"><FONT color="red">Output Management Error Page</FONT></H2>
</HEAD>
<BODY>
<H4><FONT color="blue">Exception Details</FONT></H4>
<BR><CENTER>
<%=((exception != null) ? exception.getMessage() : "")%></CENTER>
<HR>
<H4><FONT color="blue">Stack Trace</FONT></H4>
<CENTER><TEXTAREA NAME="comments" COLS=120 ROWS=10>
<%=((exception != null) ? getStackTrace(exception) : "")%>
</TEXTAREA></CENTER>
<HR>
<H4><FONT color="blue">Server Detail</FONT></H4>
<%=application.getServerInfo()%>&nbsp;running on&nbsp;
<%=request.getServerName()%>:<%=request.getServerPort()%>
<HR>
<H4><FONT color="blue">Request Parameters</FONT></H4>
<%
String name;
			_enum = request.getParameterNames();

			while (_enum.hasMoreElements()) {
				name = (String) _enum.nextElement();
				_values = request.getParameterValues(name);

				for (int i = 0; i < _values.length; i++) {

					%>
<BR>
<%=name + "(" + i + "): " + _values[i]%>
<%
}
			}

		%>

</BODY>
</HTML>
