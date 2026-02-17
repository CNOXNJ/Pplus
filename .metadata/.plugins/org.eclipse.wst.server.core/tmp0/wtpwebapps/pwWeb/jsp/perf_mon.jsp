<%@ include file="loginTest.jsp" %>
<%@ page import="com.csc.fsg.life.pw.common.util.*" %>
<%@ page import="com.csc.fsg.life.pw.web.config.AppConfig" %>

<%
	String system = PWConfig.getConfig().getProductSystem();
	String product = ProductInfo.getProductName(system);
%>
 
<html>
<head>
<title><%= product %> Performance Monitor</title>
</head>
<body>

<script>
function resetTime()
{
	document.perfmon.mode.value = 'reset';
	document.perfmon.submit();
}

function refresh()
{
	document.perfmon.mode.value = 'refresh';
	document.perfmon.submit();
}
</script>

<center>
<h2>SQL Monitor</h2>
<form name='perfmon' action='/pw/Log?cmd=sql' method='post'>
<input type="hidden" name="mode" value="" />
<p><b>Time since last reset: </b><%= com.csc.fsg.life.pw.web.utils.SqlPWMonitor.inst().getTimeSinceReset() %>
<input type='button' value='Reset'   onclick='resetTime()' >
<input type='button' value='Refresh' onclick='refresh()' >


<table border="1">
<thead>
<th>SQL ID</th>
<th>Hits</th>
<th>Min(ms)</th>
<th>Avg(ms)</th>
<th>Max(ms)</th>
<th>Total(s)</th>
</thead>
<%=  com.csc.fsg.life.pw.web.utils.SqlPWMonitor.inst().display() %>
</table>

</form>
</center>

</body>
</html>
