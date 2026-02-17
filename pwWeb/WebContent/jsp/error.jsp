<%@ page language="java" isErrorPage="true" import="java.util.*" %>
<%@ page import="java.io.*" %>
<%!
Enumeration _enum = null;
String _values[] = null;

   protected String getStackTrace( Throwable t )
   {
	  String s = null;
	  ByteArrayOutputStream bos = new ByteArrayOutputStream( 512 );
	  PrintWriter pw = new PrintWriter( bos );

	  try
	  {
		 t.printStackTrace( pw );
		 pw.flush();

		 s = bos.toString();
		 pw.close();
		 bos.close();
	  }
	  catch( IOException e )
	  {
	  }

	  return s;
   }

%>

<HTML>
<HEAD><TITLE>Error Page</TITLE></HEAD>
<BODY>
<H4>Exception Details</H4>
<%= ((exception != null) ? exception.toString() : "" ) %>
<BR><BR><%= ((exception != null) ? exception.getMessage() : "" ) %>
<HR>
<H4>Stack Trace</H4>
<%= ((exception != null) ? getStackTrace( exception ) : "" ) %>
<HR>
<H4>Server Detail</H4>
<%= application.getServerInfo()%>&nbsp;running on&nbsp;<%= request.getServerName()%>:<%= request.getServerPort()%>
<HR>
<H4>Request Parameters</H4>
<%
   String name;
   _enum = request.getParameterNames();

   while( _enum.hasMoreElements() )
   {
      name = (String) _enum.nextElement();
      _values = request.getParameterValues( name );

      for( int i=0; i < _values.length; i++ )
      {
%>
<BR><%= name + "(" + i + "): " + _values[i] %>
<%
      }
   }
%>

</BODY></HTML>
