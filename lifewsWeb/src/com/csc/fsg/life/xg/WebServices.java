package com.csc.fsg.life.xg;

import java.io.PrintWriter;
import java.util.*;
import java.util.Map.Entry;

import javax.servlet.*;
import javax.servlet.http.*;

import org.apache.axis.*;
import org.apache.axis.description.*;
import org.apache.axis.transport.http.AxisServlet;

import com.csc.fsg.life.xg.common.XgVersion;

/**
 * @author mgandham
 */
public class WebServices extends AxisServlet {

	private static final long serialVersionUID = 1901330163767760772L;

	public void init(ServletConfig config) throws ServletException {

		super.init(config);
	}

	protected void reportAvailableServices(HttpServletResponse response,
			PrintWriter writer, HttpServletRequest request)
			throws ConfigurationException, AxisFault {

		AxisEngine engine = getEngine();
		response.setContentType("text/html");
		insertHeader(writer);
		Iterator<ServiceDesc> i;
		try {
			i = engine.getConfig().getDeployedServices();
		} catch (ConfigurationException configException) {
			if (configException.getContainedException() instanceof AxisFault)
				throw (AxisFault) configException.getContainedException();
			throw configException;
		}
		String baseURL = getWebappBase(request) + "/services/";
		writer.println("<BR><TABLE align=\"CENTER\" border=\"1\"><TH>SERVICE</TH><TH>DESCRIPTION</TH><TH>METHOD</TH>");

		Map<String, ServiceDesc> hash = new TreeMap<String, ServiceDesc>();
		while (i.hasNext()) {
			ServiceDesc sd = i.next();
			hash.put(sd.getName(), sd);
		}
		Set<Entry<String, ServiceDesc>> entries = hash.entrySet();
		for (Entry<String, ServiceDesc> entry : entries) {
			
			StringBuffer sb = new StringBuffer();
			sb.append("<TR><TD>");
			String name = entry.getKey();
			sb.append(name);
			sb.append(" <a class=\"A\" href=\"");
			sb.append(baseURL);
			sb.append(name);
			sb.append("?wsdl\"><i>(wsdl)</i></a></TD>");
			writer.println(sb.toString());

			ServiceDesc serviceDesc = entry.getValue();
			String desc = serviceDesc.getDocumentation();
			if (desc != null)
				writer.println("<TD>" + desc + "</TD>");
			else
				writer.println("<TD>" + name + "</TD>");

			ArrayList<OperationDesc> operations = serviceDesc.getOperations();
			if (!operations.isEmpty()) {
				writer.println("<TD>");
				for (OperationDesc operationDesc : operations) {
					writer.println(operationDesc.getName());
				}
				writer.println("</TD>");
			}
			writer.println("</TR>");
		}
		writer.println("</TABLE>");
		insertFooter(writer);
	}

	private void insertHeader(PrintWriter writer) {

		writer.println("<!DOCTYPE html PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\" \"http://www.w3.org/TR/html4/loose.dtd\">");
		writer.println("<HTML><HEAD><META HTTP-EQUIV=\"Content-Type\" CONTENT=\"text/html; charset=ISO-8859-1\">");
		writer.println("<TITLE>XMLGateway</TITLE>");
		writer.println("<LINK REL=\"STYLESHEET\" HREF=\"css/cscStyle.css\" TYPE=\"text/css\">");
		writer.println("</HEAD>");
		writer.println("<BODY style=\"margin: 0; padding: 0\" class=\"mainbody\">");

		writer.println("<table height=\"100%\" border=\"0\" width=\"100%\" cellspacing=\"0px\" style=\"border: 2px solid #000000; padding: 0px;\">");
		writer.println("<tr height=\"30px\" class=\"logintitlebar\">");
		writer.println("<td width=\"100%\">");
		
		writer.println("<table cellpadding=\"2\" border=\"0\" width=\"100%\" style=\"border-bottom: solid 2px red;\">");
		writer.println("<tr>");
		writer.println("<td width=\"80\"><a href=\"http://www.csc.com/\"><img border=\"0\" alt=\"CSC Home Page\" src=\"images/cscloginlogo.gif\"></img></a>");
		writer.println("</td>");
		writer.println("<td align=\"left\"><span style=\"font-size: 16pt; font-weight: bold; color: black; font-variant: small-caps\">XMLGateway</span>");
		writer.println("</td>");
		writer.println("<td align=\"right\" style='padding-left: 2px'>");
		writer.println("<span style=\"font-size: 8pt; font-weight: bold; color: black; font-variant: small-caps; padding-left: 15\">" + XgVersion.getImplementationVersion()+ "</span>");
		writer.println("</td>");
		writer.println("</tr>");
		writer.println("</table>");
		
		writer.println("</td>");
		writer.println("</tr>");
		writer.println("<tr><td>");
	}

	private void insertFooter(PrintWriter writer) {

		writer.println("</td></tr>");
		writer.println("<tr height=\"30%\">");
		writer.println("<td valign=\"bottom\" style=\"padding-bottom:10px\" colspan=\"2\" align=\"center\" rowspan=\"1\"><br/>&#169;Copyright 2009, CSC. All rights reserved.</td>");
		writer.println("</tr>");
		writer.println("</table></body></html>");

	}
}
