<%-- Technical Enhancement #T0107 (Re-Mapper) --%>
<%-- Technical Enhancement #T0106 --%>
<%-- Technical Enhancement #T0118 --%>

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1" session="true" buffer="16kb"%>

<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">

<%@page import="com.csc.fsg.life.webapp.xg.common.SessionData"%>
<%@page import="com.csc.fsg.life.xg.serverutils.DataSourceUtil"%>
<%@page import="java.util.Iterator"%>

<%@page import="com.csc.fsg.life.common.Constants"%>
<%@page import="java.util.Set"%>
<%@page import="com.csc.fsg.life.xg.common.XgVersion"%><HTML>
<HEAD>
<META HTTP-EQUIV="Content-Type" CONTENT="text/html; charset=ISO-8859-1">
<TITLE>XMLGateway</TITLE>
<LINK REL="STYLESHEET" HREF="../css/cscStyle.css"
	TYPE="text/css">

<SCRIPT LANGUAGE="javascript"
	SRC="scripts/dataSourceManager.js"></SCRIPT>
<script type="text/javascript">
	function messageDisplay(){
	    <%
		String msg = request.getParameter("msg");
		if ((msg != null) && (msg.trim().length() > 0)) {
			if (msg.indexOf("successfully") != -1){
    	%>
				self.opener.document.applets.xmlgateway.updateDataSourceManager();
    			closeWindow();
		<%
			} else {
		%>
				alert("<%= msg %>");
				return;
		<%
			}
		}
		%>
	}
</script>
<%
	SessionData sd = (SessionData) (new SessionData().get(request));
	String envKey = sd.getUserData().getEnvironment();
%>
</HEAD>
<BODY onload="onLoadMain(), messageDisplay()"
	style="margin: 0; padding: 0" class="mainbody">
<FORM name="mainForm" ACTION="../servlet/DataSourceServlet"
	enctype="multipart/form-data" method="POST" onsubmit="return submitPage()"><INPUT
	type="hidden" name="operation" value="">
<INPUT
	type="hidden" name="labelVal" value="">
<table height="100%" border="0" width="100%" cellspacing="0px"
	style="border: 2px solid #000000; padding: 0px;">
	<jsp:include page="header.jsp" />
	<tr>
		<td width="100%" align="left" style="padding-top:25px"
			class="loginMessageText2" rowspan="1" colspan="2"><span
			style="font-size: 14pt; font-weight: bold; font-style: italic; color: black; font-variant: small-caps">XMLGateway
		Data Source</span></td>
	</tr>
	<tr>
		<td colspan="2" rowspan="1">

		<table align="center" border="0" bordercolor="#666666"
			bgcolor="#ffffff" rules="none" frame="box" cellpadding="5"
			cellspacing="0" width="210">
			<tr>
				<td colspan="2" align="center" rowspan="1"></td>
			</tr>
			<tr>
				<td class="textLabelRequired" rowspan="1" colspan="1">System</td>
				<td rowspan="1" colspan="1"><select name="system"
					onchange="enableNewSystem(this)">
					<OPTION VALUE="" selected="selected"></OPTION>
					<%
						DataSourceUtil dao = DataSourceUtil.getInstance(envKey);
						Set<String> sysList = dao.getSystems();
						Iterator<String> systems = sysList.iterator();						
						while(systems.hasNext()){
							String sysName =  systems.next();
					%>
					<OPTION VALUE='<%=sysName %>'><%=sysName%></OPTION>
					<%
					}
						if( !sysList.contains(Constants.REMAPPER_SYSTEM) ){
					%>
					<OPTION VALUE='<%=Constants.REMAPPER_SYSTEM%>'><%=Constants.REMAPPER_SYSTEM%></OPTION>
					<% } %>
				</select> Or</td>
			</tr>
			<tr>
				<td class="textLabel" rowspan="1" colspan="1">New System</td>
				<td rowspan="1" colspan="1">
					<input style="text-transform: uppercase" type='text' value=''	name='newSystem' size='44' maxlength='25'
					onkeyup='enableSystem(this)'>
				</td>
			</tr>
			<tr>
				<td class="textLabelRequired" rowspan="1" colspan="1">DataSource</td>
				<td><input type='file' value='' name='dataSource' size='44'
					maxlength='60' onchange='enableButtons()'></td>
			</tr>
			<tr>
				<td class="textLabel" rowspan="1" colspan="1">Label</td>
				<td><input type='text' value='' name='label' size='44'
					maxlength='25' onblur='''></td>
			</tr>
			<tr>
				<td class="textLabel" rowspan="1" colspan="1">Alias Path</td>
				<td><input type='text' value='' name='aliasPath' size='44'
					maxlength='60' onblur=''></td>
			</tr>
			<tr>
				<td id="schemaRoot" class="textLabel" rowspan="1" colspan="1">Schema Root</td>
				<td><input type='text' value='' name='schemaRoot' size='44'
					maxlength='60' onkeyup="enterSchemaDetails()"></td>
			</tr>
			<tr>
				<td class="textLabel" rowspan="1" colspan="1">Description</td>
				<td><input type='text' value='' name='description' size='44'
					maxlength='60' onblur=''></td>
			</tr>
			<tr>
				<td />
				<td align="center"><input value="Add" type="submit"
					class="button" name="dsBtn" id="dsBtn" /><input value="Cancel"
					type="button" class="button" onclick="closeWindow()"
					name="cancelBtn" id="cancelBtn" /> 
				</td>
			</tr>
		</table>
		</td>
	</tr>
	<jsp:include page="footer.jsp" />
</table>
</form>
</body>
</html>
