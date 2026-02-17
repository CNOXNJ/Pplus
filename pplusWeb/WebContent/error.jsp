<%@page pageEncoding="UTF-8"%>
<%@ page import="java.util.List,java.io.PrintWriter,org.apache.myfaces.shared_tomahawk.util.ExceptionUtils" isErrorPage="true" %>
<html>
	<head>
	  <meta HTTP-EQUIV="Content-Type" CONTENT="text/html;charset=UTF-8" />
	  <title>CSC-FSG PerformancePlus - Error Message</title>
	  <link rel="stylesheet" type="text/css" href="<%=request.getContextPath()%>/css/cscStyle.css" />
	  
	  <script>
			var detailsVisible = false;
			var expandImg = "<%=request.getContextPath()%>/images/common/expand.gif";
			var collapseImg = "<%=request.getContextPath()%>/images/common/collapse.gif";
			function toggleDetails() {
				if (!detailsVisible) {
					document.getElementById('errorDetails').style.display = "";
					document.getElementById('detailsImage').src = collapseImg;
					detailsVisible = true;
				} else {
					document.getElementById('errorDetails').style.display = "none";
					document.getElementById('detailsImage').src = expandImg;
					detailsVisible = false;
				}
			}
		</script>
	</head>
	<body class="errorviewbody">
		<table cellborder="0" cellpadding="0" border="0" width="100%" style="background-color: #000; border-bottom: 2 solid #000000;">
			<tr>
				<td align="right" width="120"><span class="appname">PerformancePlus</span></td>
				<td align="right" style="margin-left: 15px">               
					<input type="image" id="back" style="margin-right: 10px" src="<%=request.getContextPath()%>/images/common/iconbar/icon_exit.gif" title="Logout" onclick="document.location='/login.jsf'"/>
				</td>
			</tr>
		</table>
	<div class="globalError" style="padding-top: 10">An unexpected processing error has occurred.</div>
	<br/><br/>
	<div>
		<a href="#" style="font: 10pt Verdana;font-weight: bold" onclick="toggleDetails()">
			<img id="detailsImage" src="<%=request.getContextPath()%>/images/common/expand.gif" style="border: 0;"/>
			<span>Click for details:</span>
		</a>
		<br/><br/>
		<div id="errorDetails" align="center" style="display:none;">
			<textarea readonly="true" rows="25" style="width: 90%; font: 9pt Verdana;">
<%
if (exception != null)
{
	List exceptions = ExceptionUtils.getExceptions(exception);
	Throwable throwable = (Throwable) exceptions.get(exceptions.size()-1);
	String exceptionMessage = ExceptionUtils.getExceptionMessage(exceptions);

	PrintWriter pw = new PrintWriter(out);		
	throwable.printStackTrace(pw);
%>
<%
}
else
{
	%>Unknown error<%
}
%>
			</textarea>
		</div>
	</div>
	</body>
</html>