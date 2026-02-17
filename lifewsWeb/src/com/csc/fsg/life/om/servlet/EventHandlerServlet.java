package com.csc.fsg.life.om.servlet;

import java.io.*;
import java.sql.Timestamp;

import javax.servlet.Servlet;
import javax.servlet.http.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.om.*;
import com.csc.fsg.life.om.dao.model.XMINDXModel;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

/**
 * Servlet implementation class for Servlet: EventHandlerServlet
 */
public class EventHandlerServlet extends HttpServlet implements Servlet {

	private static final long serialVersionUID = -1023682948498683674L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	public EventHandlerServlet() {

		super();
	}

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws IOException {

		try {
			log.info("Performing an event for debugging.");

			XMINDXModel xmIndx = new XMINDXModel();
			setXMIndxMainModel(request, xmIndx);

			new EventHandler(xmIndx).run();
			// TODO - Create custom response here
			createResponse(request, response);
		} catch (Exception e) {
			log.error("", e);
			createErrorResponse(request, response, e.getMessage());
		}
	}

	private void createResponse(HttpServletRequest req, HttpServletResponse res)
			throws IOException {

		PrintWriter writer = res.getWriter();
		writer.println("<html>");
		writer.println("<title>Output Management</title>");
		writer.println("<h2>Output Management</h2>");
		writer.println("<body>Output has successfully been created in "
				+ EnvironmentInitializer.getMapperEnv().getOmDir());
		writer.println("<BR>Server info :" + req.getServerName());
		writer.print(":" + req.getServerPort());
		writer.println("</body></html>");
	}

	private void createErrorResponse(HttpServletRequest req,
			HttpServletResponse res, String message) throws IOException {

		PrintWriter writer = res.getWriter();
		writer.println("<html>");
		writer.println("<title>Output Management</title>");
		writer.println("<h2>Output Management</h2>");
		writer.println("<body>Error processing the request " + message);
		writer.println("</body></html>");
	}

	private void setXMIndxMainModel(HttpServletRequest request,
			XMINDXModel xmIndx) throws Exception {

		xmIndx.setCompanyCode(request.getParameter("companyCode"));
		xmIndx.setMasterId(request.getParameter("masterId"));
		xmIndx.setProductCode(request.getParameter("productCode"));
		xmIndx.setStatCompany(request.getParameter("statCompany"));
		xmIndx.setPlanCode(request.getParameter("planCode"));
		xmIndx.setTransactionCode(request.getParameter("trxCode"));
		xmIndx.setXmlProcessSw(request.getParameter("xmlProcessInd"));

		String strTS = request.getParameter("timeStamp");
		if (strTS == null || strTS.trim().length() == 0)
			throw new Exception(
					"\n\nThis utility is to test one record or set of records with "
							+ "one Timestamp. \nSpecify a valid timestamp !!!"
							+ "\nTimestamp format must be yyyy-mm-dd hh:mm:ss.fffffffff ");

		xmIndx.setTimeStamp(Timestamp.valueOf(strTS.trim()));
	}
}