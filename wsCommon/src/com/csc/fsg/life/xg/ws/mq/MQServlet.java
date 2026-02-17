package com.csc.fsg.life.xg.ws.mq;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;
import java.util.Set;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;

/**
 * The Class MQServlet.
 */
public class MQServlet extends HttpServlet {

	private static final long serialVersionUID = -3662912504260727021L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	/**
	 * Instantiates a new mQ servlet.
	 */
	public MQServlet() {

		super();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.servlet.GenericServlet#init(javax.servlet.ServletConfig)
	 */
	public void init(ServletConfig arg0) throws ServletException {

		super.init(arg0);
		try {
			PrintWriter printWriter = new PrintWriter(System.out);
			startListener(printWriter);
			printWriter.flush();

		} catch (Exception e) {
			log.error("MQ Listener failed to start", e);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * javax.servlet.http.HttpServlet#doGet(javax.servlet.http.HttpServletRequest
	 * , javax.servlet.http.HttpServletResponse)
	 */
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		PrintWriter out = null;
		try {

			out = resp.getWriter();
			String command = req.getParameter("command");

			if (command == null) {
				out.println("Unknown command: Usage command=[start,stop]");
				return;
			}

			if (command.equalsIgnoreCase("start")) {
				startListener(out);
			} else if (command.equalsIgnoreCase("stop")) {
				stopListener(out);
			} else if (command.equalsIgnoreCase("add")) {
				addMessage(out);
			} else {
				out.println("Unknown command: Usage[start,stop]");
			}
		} catch (Exception e) {

			if (out != null)
				out.println("Error " + e.getMessage());
		}
	}

	/**
	 * @param out
	 */
	private void addMessage(PrintWriter out) {

		String testMessage = "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\" soap:encodingStyle=\"http://www.w3.org/2001/12/soap-encoding\"><soap:Header><h:EIB_header xmlns:h=\"http://www.axa-equitable.com/schemas/EIB_header\"><h:Transaction Trans_name=\"CSAServiceRequest\" Timeout=\"100000\"/> <wsse:Security xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\"><wsse:BinarySecurityToken></wsse:BinarySecurityToken></wsse:Security><h:Application_specific>http://20.17.157.162:9082/lifews/services/Tx212</h:Application_specific></h:EIB_header></soap:Header><soap:Body><TXLife><TXLifeRequest><TransRefGUID>X</TransRefGUID><TransType tc=\"212\" >Retreive Interest Rates</TransType><TransSubType tc=\"21211\" ></TransSubType><OLifE Version=\"2.8.92\" ><Holding id=\"Holding_1\" ><HoldingTypeCode tc=\"2\" >Policy_1</HoldingTypeCode><HoldingTypeCode tc=\"1\" >Active</HoldingTypeCode><AsOfDate>2006-11-01</AsOfDate><Policy><PolNumber>803002057</PolNumber><CarrierCode>EQC</CarrierCode><ProductType tc=\"10\" ></ProductType></Policy></Holding></OLifE></TXLifeRequest></TXLife></soap:Body></soap:Envelope>";
		MQTestListener.getInstance().addMessage(testMessage);
	}

	private void stopListener(PrintWriter out) throws Exception {

		try {
			XGJmsConfigBean bean = XGJmsConfig.getConfigBean();
			Map<String, XGJmsResourcesBean> jmsResources = bean
					.getJmsResources();
			Set<String> queueKeys = jmsResources.keySet();

			for (String queueKey : queueKeys) {

				MQManager mqManager = MQManager.getInstance(queueKey);
				mqManager.stop();
				out.println("Listener stopped: " + queueKey);
			}
		} catch (Exception e) {
			log.error("", e);
			out.println(e.getMessage());
		}
	}

	private void startListener(PrintWriter out) throws Exception {

		try {
			XGJmsConfigBean bean = XGJmsConfig.getConfigBean();
			if (!bean.isJmsStart()) {
				return;
			}
			log.info("Starting the Listener");
			Map<String, XGJmsResourcesBean> jmsResources = bean
					.getJmsResources();
			Set<String> queueKeys = jmsResources.keySet();

			for (String queueKey : queueKeys) {

				MQManager mqManager = MQManager.getInstance(queueKey);
				mqManager.start();
				out.println("Listener started: " + queueKey);
			}

		} catch (Exception e) {
			log.error("", e);
			out.println(e.getMessage());
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * javax.servlet.http.HttpServlet#doPost(javax.servlet.http.HttpServletRequest
	 * , javax.servlet.http.HttpServletResponse)
	 */
	protected void doPost(HttpServletRequest arg0, HttpServletResponse arg1)
			throws ServletException, IOException {

		doGet(arg0, arg1);
	}
}