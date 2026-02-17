<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">

<%@page import="com.csc.fsg.life.xg.common.XgVersion"%><html>
<%@ include file="/jsp/global.jsp"%>
<%@page import="com.csc.fsg.life.xg.servlet.*"%>
<%@page import="com.csc.fsg.life.xg.db.*"%>

<%
	boolean retry = (request.getParameter("retry") != null && request.getParameter("retry").equals("yes"));
	boolean expired = (request.getParameter("expired") != null && request.getParameter("expired").equals("yes"));
	boolean logout = (request.getParameter("logout") != null && request.getParameter("logout").equals("yes"));

	// Session is invalidated on failed login, so have to use request params
	String username = request.getParameter("username");
	if (username == null)
		username = "";
	String password = request.getParameter("password");
	if (password == null)
		password = "";

	String alertMsg = "Login failed.  Please try again.";
	if (request.getParameter("error") != null) {
		alertMsg += "\\n\\n" + request.getParameter("error");
	}
%>

<head>
<title>CSC-FSG XML Gateway</title>
<LINK REL="STYLESHEET" HREF="../../css/cscStyle.css" TYPE="text/css">

<script language="javascript">

function init() {

	<%	if (expired) { %>
			if ( self != window.top ) {
				//alert("busting...");
				window.top.location = "../../action/common/Login?expired=yes";
			
			} else {
				alert("Your session has expired.  Please login.");
			}
	<%	} else if (retry) { %>
			alert("<%=alertMsg%>");
	<%	} else if (logout) { %>
			alert("Logout successful.");
	<%	} %>

	enableButtons();
	setDimensions();
	out();
}

function enableButtons() {

    if (document.loginform.username.value == "" || document.loginform.password.value == "")
        document.loginform.xgbutton.disabled = true;
    else
        document.loginform.xgbutton.disabled = false;
}

function out() {
	window.status = "Enter login info and press a button.";
}

function xgbuttonclick() {
	login("XG");
}

function login(product) {

    if(document.loginform.username.value == "") {
        
		alert("Please enter User Name");
		document.loginform.username.focus();
		return;
	} else if(document.loginform.password.value == "") {

		alert("Please enter Password");
		document.loginform.password.focus();
		return;
    }
    document.loginform.submit();
}
function setDimensions(){
	document.loginform.screenWidth.value = screen.availWidth;
	document.loginform.screenHeight.value = screen.availHeight;
}
</script>

</head>
<%
	ApplicationConfig appConfig = EnvironmentFactory.getApplicationConfig();
	Map<String, EnvironmentBean> dataSources = appConfig.getDataSources();
	Set<String> envList = dataSources.keySet();
%>

<body onload="init();document.loginform.username.focus()"
	style="margin: 0; padding: 0" class="loginbody">

<form name="loginform" method="post" onSubmit="login(); return false;"
	action="<%=actionURL%>/common/Login"><input TYPE="hidden"
	name="search" value="0"> <input TYPE="hidden"
	name="screenWidth" value=""> <input TYPE="hidden"
	name="screenHeight" value="">

<table height="100%" border="0" width="100%" cellspacing="0px"
	style="border: 2px solid #000000; padding: 0px;">
	<!--<jsp:include page="header.jsp" />-->
	<tr height="30px" class="logintitlebar">

		<td width="100%">
		<table cellpadding="2" border="0" width="100%"
			style="border-bottom: solid 2px red;">
			<tr>
				<td width="80"><a href="http://www.csc.com/"><img
					border="0" alt="CSC Home Page"
					src="../../images/cscloginlogo.gif"></img></a>
				</td>
				<td align="left"><span style="font-size: 16pt; font-weight: bold; color: black; font-variant: small-caps">XMLGateway</span>
				</td>
				<td align="right" style='padding-left: 2px'>
				<span style="font-size: 8pt; font-weight: bold; color: black; font-variant: small-caps; padding-left: 15"><%=XgVersion.getImplementationVersion()%></span>
				</td>
			</tr>
		</table>
		</td>
	</tr>
	<tr><td style="padding-top:140px"><br/></td></tr>
	<tr>
		<td>
			<table align="center" border="0" cellpadding="10" cellspacing="0" width="210">
				<tr>
					<td align="right" class="loginMessageText">Logon to	</td>
					<td align="left">
						<span style="font-size: 16pt; font-weight: bold; font-style: italic; color: black; font-variant: small-caps">XMLGateway</span>
					</td>
				</tr>
				<tr>
					<td align="center" class="loginMessageText2" style='padding-top:10px' colspan="2">
						Please enter your User Name and Password.
					</td>
				</tr>
				<tr>
					<td class="loginsubheaderTitle" rowspan="1" colspan="1">User Name</td>
					<td rowspan="1" colspan="1"><input id="username"
						name="username" type="text" value="<%=username%>" maxlength="16"
						size="20" onkeyup="enableButtons()" /></td>
				</tr>
				<tr>
					<td class="loginsubheaderTitle" rowspan="1" colspan="1">Password</td>
					<td rowspan="1" colspan="1"><input type="password"
						id="password" name="password" maxlength="16" size="20"
						value="<%=password%>" onkeyup="enableButtons()" /></td>
				</tr>
				<tr>
					<td class="loginsubheaderTitle" rowspan="1" colspan="1">Environment</td>
					<td rowspan="1" colspan="1">
						<SELECT name="environment"
							id="environment" name="environment" size="1">
							<%
								for(String envKey : envList){
									EnvironmentBean envBean = appConfig.getEnvironmentBean(envKey);
									if (envKey != null)
							%>
							<OPTION VALUE='<%=envKey %>'><%=envBean.getDescription()%></OPTION>
							<%
							}
							%>
						</SELECT></td>
				</tr>
				<tr>
					<td align="center" colspan="2" rowspan="1"><input type="button"
						id="xgbutton" id="xgbutton" value="Log In" class="button"
						onmouseover="window.status='Enter XMLGateway main page.'"
						onmouseout="out()" onclick="xgbuttonclick()" /></td>
				</tr>
			</table>
		</td>
	</tr>
	<jsp:include page="footer.jsp" />
</table>
</form>
</body>
</html>
