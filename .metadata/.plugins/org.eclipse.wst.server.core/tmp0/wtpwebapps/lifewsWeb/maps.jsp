
<%@page import="com.csc.fsg.life.xg.common.XgVersion"%>
<html>

<%@ page import="java.util.*" %>

<head>
	
<script>

function clearMap(map) {

	document.mainform.clear.value = map;
	document.mainform.submit();
}
function clearTranslationFunction(){
	
	document.mainform.clearTranslation.value = "ClearTranslation";
	document.mainform.submit();
}

</script>
	
</head>

<body style="margin: 0; padding: 0" class="loginbody">
<p/>	
<form name="mainform" action="MapManager" method="post">

<%
	Set<String> maps = (Set<String>)request.getAttribute("maps");
    Set<String> cachedMaps = (Set<String>)request.getAttribute("cached_maps");
    if (maps != null){
%>
<table height="100%" border="0" width="100%" cellspacing="0px"
	style="border: 2px solid #000000; padding: 0px;">
	<tr height="30px" class="logintitlebar">
		<td width="100%">
			<table cellpadding="2" border="0" width="100%"
				style="border-bottom: solid 2px red;">
				<tr>
					<td width="80"><a href="http://www.csc.com/"><img
						border="0" alt="CSC Home Page"
						src="images/cscloginlogo.gif"></img></a>
					</td>
					<td align="left">
						<span style="font-size: 16pt; font-weight: bold; color: black; font-variant: small-caps">XMLGateway</span>
					</td>
					<td align="right" style='padding-left: 2px'>
						<span style="font-size: 8pt; font-weight: bold; color: black; font-variant: small-caps; padding-left: 15"><%=XgVersion.getImplementationVersion()%></span>
					</td>
				</tr>
			</table>
		</td>
	</tr>
	<tr align="center"><td><input type="submit" value="Refresh"/> <input type="button" value="Clear Translation Cache" onclick="clearTranslationFunction()"/></td></tr>
	<tr><td><input name="clear" type="hidden" value=""/><input name="clearTranslation" type="hidden" value=""/></td></tr>
	<tr>
		<td>
     		<table align="center" border="1" cellpadding="0" cellspacing="0">
	 			<tr>
					 <th align="center">Cached</th>
					 <th align="center">Map</th>
					 <th align="center">Action</th>
	 			</tr>
				<%
				for(String nextMapLabel : maps) {
			
					String nextMapCachedStr = "";
					if (cachedMaps.contains(nextMapLabel))
						nextMapCachedStr = "checked";
				%>
	    		<tr>
		  			<td><input type="checkbox" <%= nextMapCachedStr %> disabled="disabled" />  </td>
		  			<td><a href="MapReport?map=<%= nextMapLabel %>"><%= nextMapLabel %></a> </td>
		  			<td>
			 		<% if (nextMapCachedStr.length() > 0) {
				 
						String clearStr = "clearMap('" + nextMapLabel + "');";
			 		%>
			   			<input type="button" value="Clear Cache" onclick="<%= clearStr %>"/>
			 		<%
					}
			 		%>
			 		&nbsp;
		  			</td>
				</tr>
				<%
				}
				%>
			</table>
		</td>
	</tr>
	<tr height="30%">
		<td valign="bottom" style="padding-bottom:10px" colspan="2"
			align="center" rowspan="1">&#169;Copyright 2009, CSC. All rights reserved.</td>
	</tr>
</table>
<%	 
	} else {
%>
No maps found
<%		
	}
%>

</form>
</body>
</html>
