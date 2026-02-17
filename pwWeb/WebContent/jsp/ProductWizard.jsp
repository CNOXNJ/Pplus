<%@ page language="java" session="true" errorPage="error.jsp" buffer="16kb"%>
<%@ page import="com.csc.fsg.life.pw.common.*"%>
<%@ page import="com.csc.fsg.life.pw.web.config.*"%>

<%@ include file="loginTest.jsp"%>

<%
	User user = (User) session.getAttribute("pwUser");
	String system = user.getProductSelected();
	ProductObject productObj = ProductManager.getInstance().getProduct(system);
%>

<HTML>
<HEAD>
<TITLE><%=productObj.getName()%></TITLE>
<script src="pwjsp.js"></SCRIPT>
<script src="deployJava.js"></script>
</HEAD>

<BODY STYLE="margin: 0px 0px 0px 0px">

	<script>
	
		 var attributes = 
		{ 
			name:'wizard',
			codebase:'.',
			code:'com.csc.fsg.life.pw.client.ProductWizardApplet',
			archive: 'pwClient.jar,pwCommon.jar,lifeCommon.jar,looks-2.2.1.jar,forms-1.2.1.jar,commons-logging-1.1.1.jar,jcalendar-1.3.2.jar,sunxacml-1.2.jar',
			width:'100%',
			height:'100%'
		}

		var parameters = 
		{
			 user: '<%=user.getUserId()%>',
			 contextpath: '<%=request.getContextPath()%>',
			 colorTheme: '<%=productObj.getColorTheme()%>',
			 system: '<%=user.getProductSelected()%>',
			 productName: '<%=productObj.getName()%>',
			 productVersion: '<%=productObj.getVersion()%>',
			 v1mode: <%=productObj.getInstallBean().isV1mode()%>,
			 draggable: true

		}

		var version = '1.6.0'

		deployJava.runApplet(attributes, parameters, version); 
			
		//deployJava.createWebStartLaunchButton("app/launch.jnlp", "1.6.0");

	 </script>

</BODY>
</HTML>
