<%@page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@page import="com.csc.fsg.life.xg.common.XgVersion"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1" />
<title>Test Client</title>
<LINK REL="STYLESHEET" HREF="../css/cscStyle.css"
	TYPE="text/css">

<script type="text/javascript">
	function messageDisplay(){
	    <%
		String outContent = request.getParameter("outContent");
		if ((outContent != null) && (outContent.trim().length() > 0)) {
		%>
			document.form.OutContent.value = <%= outContent%>
		<%
		}
		%>
	}
</script>

</head>
<body onload="messageDisplay()">
<table border="0" width="100%" cellspacing="0px"
	style="border: 2px solid #000000; padding: 0px;">
	
	<jsp:include page="header.jsp" />
	<tr>
		<td>
			<form>
				<table align="center">
					<tr> 
						<td width="100%" align="left" style="padding-top:25px"
							class="loginMessageText2" rowspan="1" colspan="2"><span
							style="font-size: 14pt; font-weight: bold; font-style: italic; color: black; font-variant: small-caps">
							XMLGateway Test Client</span>
						</td>
					</tr>
					<tr><td/><br/></tr>
					<tr>
						<td>
							<table>
								<tr>
									<td>User:</td>
									<td><input id="User" /></td>
									<td>Password:</td>
									<td><input id="Password" type="password" /></td>
									<td>Service:</td>
									<td><input id="Service" /></td>
									<td><input type="submit" value="Run" /></td>
								</tr>
							</table>
						</td>
					</tr>
					<tr> <td>Input Content:	</td></tr>
					<tr>
						<td>
							<textarea id="InputContent" style="height: 266px; width: 100%"></textarea>
						</td>
					</tr>
					<tr> <td>Output Content:</td></tr>
					<tr>
						<td>
							<textarea id="OutContent" style="height: 280px; width: 100%"></textarea>
						</td>
					</tr>
				</table>
			</form>
		</td>
	</tr>
	<jsp:include page="footer.jsp" />
</table>
</body>
</html>