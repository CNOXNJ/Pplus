<!-- Modifications: Technical Enhancement ENH#884 -->
<%@page import="com.csc.fsg.life.xg.db.*" errorPage="error.jsp"%>

<%@page import="com.csc.fsg.life.om.OMConfigBean"%>
<%@page import="com.csc.fsg.life.xg.common.XgVersion"%>
<html>
<head>
<title>Output Management System</title>
<%! OMConfigBean omConfigBean; %>
<%
    omConfigBean = OMConfigBean.getBean();
//    if(!omConfigBean.isOmStart())
//        throw new Exception("OM is turned OFF, set the 'omStart' flag to ON in om-config.xml");
    
%>
<script type="text/javascript" language="JavaScript">

function submit(){
}
</script>
</head>
<body class="xg.css">
<center>
<table height="100%" border="0" width="100%" cellspacing="0px"
	style="border: 2px solid #000000; padding: 0px;">
	<jsp:include page="header.jsp" />
	<tr>
		<td>
			<table align="center" border="0">
				<tbody>
					<tr>
						<td style="width: 555px; height: 51px;" align="center">
							<h1>OM Polling Configuration</h1>
						</td>
					</tr>
					<tr>
						<td>
							<form name="event" method="post" action="../servlet/OMSchedulerServlet">

								<table border="0" height="60%">
									<tr>
										<td align="left"><b>Poll Frequency</b></td>
										<td width="297"><input name="SLEEP-TIME" type="text" size="30" value="<%=omConfigBean.getPollSleepTime() %>" /></td>
									</tr>
									<tr>
										<td align="left"><b>Units</b></td>
										<td width="297">
											<select name="UNITS">
												<% if(omConfigBean.getPollUnits().equals("sec") ){
													%>
												<option value="min">Minutes</option>
												<option value="sec" selected="selected">Seconds</option>
												<option value="hr">Hours</option>
													<%
													} else if(omConfigBean.getPollUnits().equals("min") ){%>
												<option value="min" selected="selected">Minutes</option>
												<option value="sec">Seconds</option>
												<option value="hr">Hours</option>
													<%
													} else {%>
												<option value="min">Minutes</option>
												<option value="sec">Seconds</option>
												<option value="hr" selected="selected">Hours</option>
													<%
													}%>
											</select>
										</td>
									</tr>
									<tr></tr><tr></tr><tr></tr>
									<tr>
										<td align="right"></td>
										<td width="297" valign="bottom">
											<input type="submit" name="Restart Polling" value="(Re)Start" />
											<input type="submit" name="Stop" value="Stop" />
										</td>
									</tr>
									<tr></tr><tr></tr><tr></tr>
									<tr>
										<td><b><i><font color="grey">Poller is currently <%=omConfigBean.currentStatus() %>.</font></i></b></td>
									</tr>
								</table>
							</form>
						</td>
					</tr>
				</tbody>
			</table>
		</td>
	</tr>
	<jsp:include page="footer.jsp" /></table>
</center>
</body>
</html>
