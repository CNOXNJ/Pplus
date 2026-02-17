/*
 * Modifications: Technical Enhancement ENH#884
 */
package com.csc.fsg.life.om.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Timer;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.om.OMConfigBean;
import com.csc.fsg.life.om.OMTask;
import com.csc.fsg.life.om.OMUtils;
import com.csc.fsg.life.om.dao.model.XMINDXModel;
import com.csc.fsg.life.xg.common.log.LogConstants;

public class OMSchedulerServlet extends HttpServlet {

	private static final long serialVersionUID = -1619681240028681016L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private Timer timer = null;
	private OMConfigBean omConfigBean = null;
	private XMINDXModel xmIndx = null;

	public void init() throws ServletException {

		super.init();

		try {
			omConfigBean = OMConfigBean.getBean();
			if (!omConfigBean.isOmStart()) {
				log.info("OutputManagement is Turned OFF. To enable, set the 'omStart' flag to ON in om-config.xml");
				return;
			}

			initXMIndxKeys(xmIndx);

			timer = new Timer();
			// Set the timer
			int pollSleepTime = omConfigBean.getPollSleepTimeInMillis();
			int pollStartDelay = omConfigBean.getPollStartDelayInMillis();
			OMTask timerTask = new OMTask(xmIndx);
			timer.scheduleAtFixedRate(timerTask, pollStartDelay, pollSleepTime);
			omConfigBean.setCurrentlyRunning(true);

		} catch (Exception e) {
			log.error("", e);
		}
	}

	protected void doPost(HttpServletRequest request,
			HttpServletResponse response) throws IOException {

		try {
			if( timer != null ) timer.cancel();
			omConfigBean.setCurrentlyRunning(false);
			log.info("OutputManagement poller interrupted: "+request.getRemoteAddr());

			String stop = request.getParameter("Stop");
			if( stop != null){
				createResponse(request, response, " OutputManagement poller STOPPED successfully");
				return;
			}
//			String restart = request.getParameter("Restart Polling");
			String pollUnits =  request.getParameter("UNITS");
			String pollTime =  request.getParameter("SLEEP-TIME");
			
			omConfigBean.setPollSleepTime(pollTime);
			omConfigBean.setPollUnits(pollUnits);
			
			int pollSleepTime = omConfigBean.getPollSleepTimeInMillis();
			int pollStartDelay = omConfigBean.getPollStartDelayInMillis();

			timer = new Timer();
			OMTask timerTask = new OMTask(xmIndx);
			timer.scheduleAtFixedRate(timerTask, pollStartDelay, pollSleepTime);
			omConfigBean.setCurrentlyRunning(true);
			log.info("OutputManagement polling frequency updated successfully");
			String message = "OutputManagement polling frequency UPDATED successfully";
			createResponse(request, response, message);
		} catch (Exception e) {
			log.error("", e);
			createErrorResponse(request, response, e.getMessage());
		}
	}

	private void createResponse(HttpServletRequest req, HttpServletResponse res, String message)
			throws IOException {

		PrintWriter writer = res.getWriter();
		writer.println("<html>");
		writer.println("<title>Output Management</title>");
		writer.println("<center><h2>Output Management</h2></center>");
		writer.println("<h3>Status</h3>");
		writer.println("<body><font color=\"green\">"+message);
		writer.println("<BR>Server info :" + req.getServerName());
		writer.print(":" + req.getServerPort());
		writer.println("</font></body></html>");
	}

	private void createErrorResponse(HttpServletRequest req,
			HttpServletResponse res, String message) throws IOException {

		PrintWriter writer = res.getWriter();
		writer.println("<html>");
		writer.println("<title>Output Management</title>");
		writer.println("<center><h2>Output Management</h2></center>");
		writer.println("<h3>Status</h3>");
		writer.println("<body><font color=\"red\">Error processing the request " + message);
		writer.println("</font></body></html>");
	}

	public void destroy() {

		super.destroy();
		OMUtils.stopTimer(timer);
		log.info("Timer Stopped.");
	}

	private void initXMIndxKeys(XMINDXModel xmIndx) {

		xmIndx = new XMINDXModel();
		xmIndx.setCompanyCode(omConfigBean.getCompanyCode());
		xmIndx.setMasterId(omConfigBean.getMasterId());
		xmIndx.setProductCode(omConfigBean.getProductCode());
		xmIndx.setStatCompany(omConfigBean.getStatCompany());
		xmIndx.setPlanCode(omConfigBean.getPlanCode());
		xmIndx.setTransactionCode(omConfigBean.getTrxCode());
		xmIndx.setXmlProcessSw(omConfigBean.getXmlProcessInd());
	}
}
