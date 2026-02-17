/*
 * Created on May 10, 2006
 */
package com.csc.fsg.life.xg;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.rpc.Call;
import javax.xml.rpc.Service;
import javax.xml.rpc.handler.HandlerInfo;
import javax.xml.rpc.handler.HandlerRegistry;

import org.apache.axis.utils.DOM2Writer;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.csc.fsg.life.xg.common.log.LogConstants;

/**
 * @author mgandham
 */
public class TestServiceServlet extends HttpServlet {

	private static final long serialVersionUID = 7115820695006363529L;
	public static final boolean DEBUG = false;
	public static final String vantageNamespace = "http://vantage";
	public static final String vantageActor = "LifeWebService";
	private final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	public void processFormRequest(HttpServletRequest req,
			HttpServletResponse res) throws Exception {

	}

	public void processTSVRequest(BufferedReader br, HttpServletRequest req,
			HttpServletResponse res) throws Exception {

	}

	public void doPost(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {

		try {
			String response = process(req);
			res.sendRedirect("lifewsWeb/jsp/ServiceTester.jsp?outContent=" + response);
		} catch (Exception e) {
			try {
				res.sendRedirect("lifewsWeb/jsp/serviceTester.jsp?OutContent=" + e.getMessage());
			} catch (Exception e1) {
				// IGNORE FOR NOW
			}
		}
	}


	public String process(HttpServletRequest req) {

		String retValue = null;
		try {
			// First three arguements are fixed, the rest are optional.
			String user = req.getParameter("User");
			String pwd = req.getParameter("Password");
			String service = req.getParameter("Service");
			String testFiles = req.getParameter("InputContent");
			String ep = getEndpointUrl(req) + "/services/" + service;
			HeaderFields hf = new HeaderFields();
			hf.debugLevel = 0;

			if (testFiles != null) {
				long startTime = System.currentTimeMillis();

				TimeData d = new TimeData();
				Element resultDocument = processDoc(testFiles, ep, user, pwd, hf, d);

				long endTime = System.currentTimeMillis();
				double thisTime = ((endTime - startTime) / 1000.0);
				log.info("Service Time: " + thisTime);
				retValue = dumpDOM(resultDocument);
			}
		} catch (Exception ex) {
			retValue = ex.getMessage();
			log.error("", ex);
		}
		return retValue;
	}

	/**
	 * processDoc() - this method is taking in a mapping name or service name
	 * and send up to mainframe and return the data stream in XML format
	 * 
	 * @author unknown
	 * @author Stephanie L. (modified by)
	 * @param ep %HOST% = HOST=%SERVER%/%SERVICE% - see the run.bat file for
	 *        specific info
	 * @param user username for accessing the mainframe
	 * @param pwd password for accessing the mainframe
	 * @param debugLevel for debugging purposes
	 * @param map the request map name. This can be found under the
	 *        server-config.wsdd file
	 * @return returning an xml data stream from the mainframe providing with an
	 *         input request.
	 */
	public Element processDoc(String inputFileName, String ep, String user,
			String pwd, HeaderFields hf, TimeData data) throws Exception {

		log.info("EndPoint: " + ep);
		// ServiceFactory factory = ServiceFactory.newInstance();
		// QName epQname = new QName(ep);
		QName vantageQname = new QName(vantageNamespace, vantageActor);
		QName opQname = new QName(vantageNamespace, "service");
		// Service service = factory.createService(epQname);
		Service service = new org.apache.axis.client.Service();
		Call call = service.createCall();

		// Set up handlers to get SOAP headers off of the response.
		HandlerRegistry reg = service.getHandlerRegistry();
		List handlers = reg.getHandlerChain(vantageQname);
		Map handlerConfig = new HashMap();
		handlerConfig.put("timedata", data);
		handlers.add(new HandlerInfo(ClientHandler.class, handlerConfig, null));

		// Set the endpoint on the call.
		call.setTargetEndpointAddress(ep);

		// NOTE: AXIS specific
		org.apache.axis.client.Call axisCall = (org.apache.axis.client.Call) call;
		axisCall.setTimeout(new Integer(60 * 3 * 1000)); // Up the timeout.

		// Set the operation to use.
		call.setOperationName(opQname);
		axisCall.setPortName(vantageQname);

		// Set the calling style to "document" for literal encoding.
		call.setProperty(Call.OPERATION_STYLE_PROPERTY, "document");
		call.setProperty(Call.USERNAME_PROPERTY, user);
		call.setProperty(Call.PASSWORD_PROPERTY, pwd);

		// Add applicable headers.
		if (hf.debugLevel > 0)
			addHeader(call, "debuglevel", "" + hf.debugLevel);
		if (hf.map != null)
			addHeader(call, "map", hf.map);
		if (hf.mroindicator != null)
			addHeader(call, "mroindicator", hf.mroindicator);
		if (hf.mrocontrolregion != null)
			addHeader(call, "mrocontrolregion", hf.mrocontrolregion);
		if (hf.filecodes != null)
			addHeader(call, "filecodes", hf.filecodes);
		if (hf.db != null)
			addHeader(call, "db", hf.db);

		Document doc = getInputDocument(inputFileName);
		Element requestDoc = doc.getDocumentElement();

		// Build the parameter array's
		// NOTE: must use SOAPBodyElement with AXIS 1.1, is this an AXIS bug?
		// NOTE: mus set the namespace URI on th first input element - AXIS bug?
		org.apache.axis.message.SOAPBodyElement[] input = new org.apache.axis.message.SOAPBodyElement[1];
		input[0] = new org.apache.axis.message.SOAPBodyElement(requestDoc);
		input[0].setNamespaceURI(vantageNamespace);

		// Invoke the service.
		long startTime = System.currentTimeMillis();
		List results = (List) call.invoke(input);
		long endTime = System.currentTimeMillis();
		data.clientWebServiceTime = (endTime - startTime);

		// Check that results have been received
		if (results.size() == 0)
			throw new Exception("No results returned from service");
		// The first result is the result document.
		Iterator itt = results.iterator();
		Object nextChild = itt.next();
		if (nextChild instanceof org.apache.axis.message.MessageElement)
			nextChild = ((org.apache.axis.message.MessageElement) nextChild).getAsDOM();
		// Element resultDoc = (Element)nextChild;
		Element resultDocument = (Element) nextChild;

		// log.info("Service Time: " +((endTime - startTime) /
		// 1000.0));

		return resultDocument;
	}

	private void addHeader(Call call, String name, String value) {

		org.apache.axis.message.SOAPHeaderElement header = new org.apache.axis.message.SOAPHeaderElement(
				vantageNamespace, name, value);
		header.setActor(vantageActor);
		((org.apache.axis.client.Call) call).addHeader(header);
	}

	public Document getInputDocument(String inputFile) throws IOException,
			SAXException, ParserConfigurationException {

		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document doc = builder.parse(new InputSource(
				new StringReader(inputFile)));

		// Dump document for debugging.
		if (DEBUG)
			dumpDOM(doc.getDocumentElement());

		return doc;
	}

	public String dumpDOM(Element root) {

		StringWriter sw = new StringWriter();
		DOM2Writer.serializeAsXML(root, sw,
		// new OutputStreamWriter(System.out),
		false, true);
		return sw.toString();
	}

	public static String getEndpointUrl(HttpServletRequest req) {

		String scheme = req.getScheme(); // http
		String serverName = req.getServerName(); // hostname.com
		int serverPort = req.getServerPort(); // 80
		String contextPath = req.getContextPath(); // /mywebapp

		// Reconstruct original requesting URL
		String url = scheme + "://" + serverName + ":" + serverPort
				+ contextPath;
		return url;
	}

	public static class TimeData {

		public long clientWebServiceTime = 0;
		public long webServiceTime = 0;
		public long serviceTime = 0;
	}

	public static class HeaderFields {

		public int debugLevel = 0;
		public String mroindicator = null;
		public String mrocontrolregion = null;
		public String filecodes = null;
		public String db = null;
		public String map = null;
	}

}
