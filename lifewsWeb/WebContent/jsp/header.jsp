<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@page import="com.csc.fsg.life.xg.common.XgVersion"%>

	<tr height="30px" class="logintitlebar">
		<td width="100%">
			<table cellpadding="2" border="0" width="100%"
				style="border-bottom: solid 2px red;">
				<tr>
					<td width="80"><a href="http://www.csc.com/"><img
						border="0" alt="CSC Home Page"
						src="../images/cscloginlogo.gif"></img></a>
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