<%@page import="com.csc.fsg.life.xg.db.*" errorPage="error.jsp"%>

<%@page import="com.csc.fsg.life.om.OMConfigBean"%>
<%@page import="com.csc.fsg.life.xg.common.XgVersion"%><html>
<head>
<title>Output Management System</title>
<%! OMConfigBean omConfigBean; %>
<%
    omConfigBean = OMConfigBean.getBean();
    //if(!omConfigBean.isOmStart())
    //    throw new Exception("OM is turned OFF, set the 'omStart' flag to ON in om-config.xml");
    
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
						<td style="width: 555px;; height: 51px;" align="center">
						<h1>Output Management System</h1>
						</td>
					</tr>
					<tr>
						<td>
						<form name="event" method="post" action="../servlet/EventHandlerServlet">
			
						<table border="0">
							<tr>
								<td align="left"><b>Company Code</b></td>
								<td width="297"><input name="companyCode" type="text" size="30" value="<%=omConfigBean.getCompanyCode() %>" /></td>
							</tr>
							<tr>
								<td align="left"><b>Master Id</b></td>
								<td width="297"><input name="masterId" type="text" size="30" value="<%=omConfigBean.getMasterId() %>"/></td>
							</tr>
							<tr>
								<td align="left"><b>Product Code</b></td>
								<td width="297"><input name="productCode" type="text" size="30" value="<%=omConfigBean.getProductCode() %>"/></td>
							</tr>
							<tr>
								<td align="left"><b>Plan Code</b></td>
								<td width="297"><input name="planCode" type="text" size="30" value="<%=omConfigBean.getPlanCode() %>"/></td>
							</tr>
							<tr>
								<td align="left"><b>Statutory Company Code</b></td>
								<td width="297"><input name="statCompany" type="text" size="30" value="<%=omConfigBean.getStatCompany() %>"/></td>
							</tr>
							<tr>
								<td align="left"><b>Transaction Code</b></td>
								<td width="297"><input name="trxCode" type="text" size="30" value="<%=omConfigBean.getTrxCode() %>"/></td>
							</tr>
							<tr>
								<td align="left"><b>Process Indicator</b></td>
								<td width="297"><input name="xmlProcessInd" type="text" size="30" value="<%=omConfigBean.getXmlProcessInd() %>"/></td>
							</tr>
							<tr>
								<td align="left"><b>Time Stamp</b></td>
								<td width="297"><input type="text" name="timeStamp" size="30" value=""/></td>
							</tr>
							<tr>
								<td align="right"></td>
								<td width="297" valign="bottom"><input type="reset"
									value="Reset" /><input type="submit" name="Submit" value="Submit" /></td>
							</tr>
						</table>
						</form>
						</td>
					</tr>
				</tbody>
			</table>
		</td>
	</tr>
	<jsp:include page="footer.jsp" />
</table>
</center>
</body>
</html>
