<%@ page import="com.csc.fsg.life.pw.web.config.*" %>
<%@ page import="java.util.*" %>
<!-- SHK 07/10/2013 136543 -->
<jsp:useBean id="pwVersion" class="com.csc.fsg.life.pw.web.config.PwVersion" scope="request"/>
<!-- SHK 07/10/2013 136543 -->
<%-- $header$ --%>
<html>

<%
   boolean retry = ( request.getParameter("retry") != null && request.getParameter("retry").equals("yes") );
   //boolean retry = false;
   String imageURL = "../images";
	
	String appKey = request.getParameter("appKey") ;
	if (appKey==null || appKey.length() > 64)
   		appKey = "";

   String alertMsg = "Login failed.";
   String error = request.getParameter("error");
   if (error != null) {
	   if ( error.matches("[\\w\\s%\\.]*") )
		alertMsg += "\\n\\n[" + error + "] \\nPlease try again.";
   }
   // SHK 07/10/2014 136543
   pwVersion.init();
   // SHK 07/10/2014 136543
 %>

<head>


<title>CSC-COMPENSATION DESIGNER </title>
<LINK REL="STYLESHEET" HREF="../css/cscStyle.css" TYPE="text/css">

<script language="javascript">

var sso = <%= request.getParameter("appKey")!=null && request.getParameter("appKey").trim().length()>0%>;

function getScreenDimensions(f)
{
	f.screen_width.value = screen.availWidth;
	f.screen_height.value = screen.availHeight;
	return true;
}

function init()
{
    <% if (retry) { %>
    	alert("<%=alertMsg%>");
    <% } %>
    enableButtons(false);
    out();
}

function enableButtons(disableEnv)
{
	statepw  = document.loginform.username.value == "";
	document.loginform.pwbutton.disabled = statepw;
}

function out()
{
	window.status = "Enter User Name and Password and press 'Log In' button.";
}

function changeToUpperCase()
{
	document.loginform.username.value = document.loginform.username.value.toUpperCase();
}

function entsub()
{
  if (window.event && window.event.keyCode == 13)
	  pwbuttonclick();
  else
    return true;
}

function pwbuttonclick()
{
	login("PW");
}


function login(product)
{
	getScreenDimensions(document.loginform);

	if (!sso) {
		document.loginform.userid.value = document.loginform.username.value;
		document.loginform.passwd.value = document.loginform.password.value;
		document.loginform.region.value = "VCSTST51";
	}
	if(!sso && document.loginform.userid.value == "")
	{
		alert("Please enter User Name");
		document.loginform.username.focus();
		return;
	}

	else if(!sso && document.loginform.passwd.value == "")
	{
		alert("Please enter the Password.");
		document.loginform.password.focus();
		return;
	}
	else if (product = "PW") {
		document.loginform.action = "../action?action=com.csc.fsg.life.pw.web.actions.SecurityAction";
		document.loginform.submit();
	}

}//-- end of login()

window.onload = function() {
	if (sso) {
		pwbuttonclick();
	} else {
		init();
		document.loginform.username.focus();
		
	}
}
</script>
</head>

<body  style="margin:0; padding:0" class="loginbody">

<form name="loginform" method="post">
    <input TYPE="hidden" name="search" value="0"/>
	<INPUT TYPE="hidden" NAME="passwd" />
	<INPUT TYPE="hidden" NAME="userid" />
	<INPUT TYPE="hidden" NAME="pwaction" VALUE="LOGIN" />
	<INPUT TYPE="hidden" NAME="screen_width" />
	<INPUT TYPE="hidden" NAME="screen_height" />
	<INPUT TYPE="hidden" NAME="region" />
	<INPUT TYPE="hidden" NAME="appKey" VALUE= "<%=appKey%>" />
	<INPUT TYPE="hidden" NAME="pw" VALUE="Go To PW" />
	
<% if (request.getParameter("appKey")==null || request.getParameter("appKey").trim().length()==0) {  %>

	<table id="layoutTable" height="100%" border="0" width="100%" cellspacing="0" cellpadding="0" style="border: solid 2px black">
		<tr height="30px" class="titlebar">
			<td width="100%">
				<table cellpadding="2" border="0" width="100%" style="border-bottom: solid 2px red;">
					<tr>
					    <td width="80">
					     <a href="http://www.csc.com/"><img border="0" alt="CSC Home Page" src="<%=imageURL%>/cscloginlogo.gif"></img></a>
					    </td>
					    <td align="left" class="loginMessageText3">
						   <img border="0" src="<%=imageURL%>/pplus.jpg"/>
						   Compensation Designer&nbsp;&nbsp;09.1.0
						   </td>
						   <!-- SHK 07/10/2013 136543 -->
	    					<td align="right" style='padding-left:2px'>
								<%= pwVersion.getImplementationVersion() %>
							</td>
							<!-- SHK 07/10/2013 136543 -->
						</tr>
				</table>
			</td>
	</tr>
	<tr>
 		<td>
			<table align="center" border="0" cellpadding="10" cellspacing="0" width="400">
                <tr>
		    		<td class="loginMessageText">&nbsp;&nbsp;&nbsp;COMPENSATION DESIGNER</td>
			 	</tr>
			</table>
		</td>
	</tr>
	<tr>
		<td align="center" class="loginMessageText2" style="padding-top:10px">
				Please enter your User Name and Password.</span>
		</td>
	</tr>
	<tr>
		<td colspan="2" rowspan="1" style="padding-top:10px">

		<table align="center" border="0" bordercolor="#666666"
			bgcolor="#ffffff" rules="none" frame="box" cellpadding="10"
			cellspacing="0" width="320">
			<tr>
				<td colspan="2" align="center" rowspan="1"></td>
			</tr>
			<tr>
				<td class="loginsubheaderTitle" >User Name:</td>
				<td ><input name="username" type="text" maxlength="16"
					size="20" onkeyup="enableButtons()" onblur="changeToUpperCase()" /></td>
			</tr>
			<tr>

				<td class="loginsubheaderTitle" >Password:</td>
				<td ><input type="password"
					id="password" name="password" maxlength="16" size="20"
					onkeyup="enableButtons()" onkeypress="return entsub()" /></td>
			</tr>
			
			
			<% if (ProductManager.getInstance().getProducts().keySet().size()>1){ %>
							<tr>
								<td><span class="label">Product</span></td>
								<td>
									<select name="combo" size="1" >
									    <% 
									    	Iterator products = ProductManager.getInstance().getProducts().keySet().iterator();
									    	while (products.hasNext()){
											String product = (String)products.next();
									    %>
									  	  <option value="<%=product%>"><%=product%></option>
									    <%
									    }
									    %>
								    </select>
								</td>
							</tr>
			<% }%>
			
			<tr>
				<td align="center" colspan="2" rowspan="1"><input type="button"
					id="pwbutton"  value="Log In" class="button"
					onmouseover="window.status='Launch PW application.'"
					onmouseout="out()" onclick="pwbuttonclick()" /></td>
									
			</tr>
		</table>
		</td>
	</tr>

	<tr height="30%">
		<td valign="bottom" style="padding-bottom:10px" colspan="2"
			align="center" rowspan="1">&#169;Copyright 2008, CSC. All rights reserved.</td>
	</tr>
</table>
	<% } %>
</form>
</body>
</html>
