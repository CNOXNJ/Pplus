<%@ page language="java" contentType="text/html" %>
<%@ page import="com.csc.fsg.life.pw.web.avm.AVManager" %>
<%@ page import="com.csc.fsg.life.pw.common.*" %>
<HTML>
 <HEAD>
  <TITLE>AVM</TITLE>
 </HEAD>
 <BODY>
  <%
	try{
		User pwUser = (User) session.getAttribute( "pwUser" );
	  	response.sendRedirect(response.encodeRedirectURL(AVManager.getAVURL(pwUser.getProductSelected()))+"?system=WMA"+"&appKey="+pwUser.getAppKey());
	}catch(Exception e){
		e.printStackTrace();
	}
  %>
 </BODY>
</HTML>
