package com.csc.fsg.life.xg.ws.mq;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.rpc.Call;
import javax.xml.rpc.ServiceException;
import javax.xml.rpc.handler.HandlerInfo;
import javax.xml.rpc.handler.HandlerRegistry;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.Name;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPBodyElement;
import javax.xml.soap.SOAPElement;
import javax.xml.soap.SOAPEnvelope;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPHeader;
import javax.xml.soap.SOAPHeaderElement;
import javax.xml.soap.SOAPMessage;
import javax.xml.transform.Result;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;

import org.apache.axis.client.Service;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.ApplicationContext;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.tools.xml.XmlWriter;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.db.EnvironmentFactory;
import com.csc.fsg.life.xg.ws.XMLGEvent;
import com.csc.fsg.life.xg.ws.XMLGEventConfig;
import com.csc.fsg.life.xg.ws.XMLGEventRequest;
import com.csc.fsg.life.xg.ws.XMLGRequestContext;

/**
 * The Class XGWebService.
 */
public class XGWebService {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	/** The Constant VANTAGE_NAMESPACE. */
	public static final String VANTAGE_NAMESPACE = "http://vantage";

	/** The Constant VANTAGE_ACTOR. */
	public static final String VANTAGE_ACTOR = "LifeWebService";
	private static String CLOSE_SOAP = "</soap:Body></soap:Envelope>";
	private static String BODY_TAG = "<soap:Body>";

	private long requestExpiryTimeout = -1;

	/**
	 * Instantiates a new xG web service.
	 * 
	 * @param requestExpiryTimeout the request expiry timeout
	 */
	public XGWebService(long requestExpiryTimeout) {
		this.requestExpiryTimeout = requestExpiryTimeout;
	}

	/**
	 * Invoke service.
	 * 
	 * @param requestBytes the request bytes
	 * 
	 * @return the string
	 * 
	 * @throws ServiceException the service exception
	 * @throws Exception the exception
	 */
	public String invokeService(byte[] requestBytes) throws ServiceException,
			Exception {

		if (log.isDebugEnabled()) {
			log.debug(System.getProperty("java.class.path"));
		}
		Properties headerProps = new Properties();
		InputStream request = new ByteArrayInputStream(requestBytes);
		InputStream is = processSOAP(request, headerProps);
		if (is == null)
			throw new XGJmsException(
					"Could not extract the message body from request");

		// headerProps.getProperty("Trans_name");
		String serviceTrx = headerProps.getProperty("Application_specific");
		if (serviceTrx == null || serviceTrx.trim().length() == 0)
			throw new XGJmsException(
					"Unable to find the Webservice from the request Header");

		String ep = serviceTrx;
		String oe = serviceTrx;

		int indexOfDelim = oe.indexOf(";");
		if (indexOfDelim > 0) {
			ep = oe.substring(0, indexOfDelim);
		}

		log.info("Webservices endPoint " + ep);

		QName epQname = new QName(ep);
		QName vantageQname = new QName(VANTAGE_NAMESPACE, VANTAGE_ACTOR);
		QName opQname = new QName(VANTAGE_NAMESPACE, "service");

		// ServiceFactory factory = ServiceFactory.newInstance();
		// Service service = factory.createService(epQname);
		Service service = new Service(epQname);

		Call call = service.createCall();
		call.setTargetEndpointAddress(ep);
		call.setProperty(Call.OPERATION_STYLE_PROPERTY, "document");
		call.setProperty(Call.USERNAME_PROPERTY, "user");
		call.setProperty(Call.PASSWORD_PROPERTY, "pwd");
		call.setOperationName(opQname);
		if (indexOfDelim > 0) {

			String headerArgs[] = oe.split(";");
			// Initialize i at 1 instead of 0 to skip the end point parameter
			for (int i = 1; i < headerArgs.length; i++) {

				if (headerArgs[i].indexOf("=") > 0) {
					String ParameterArg[] = headerArgs[i].split("=");
					if (ParameterArg[0] != null)
						if (ParameterArg[0].equalsIgnoreCase("operator_id")) {
							call.setProperty(Call.USERNAME_PROPERTY,
									ParameterArg[1]);
						}
					addHeader(call, ParameterArg[0], ParameterArg[1]);
				}
			}
		}

		HandlerRegistry reg = service.getHandlerRegistry();
		List handlers = reg.getHandlerChain(vantageQname);
		Map handlerConfig = new HashMap();
		handlerConfig.put("timedata", new TimeData());
		handlers.add(new HandlerInfo(ClientHandler.class, handlerConfig, null));

		org.apache.axis.client.Call axisCall = (org.apache.axis.client.Call) call;
		axisCall.setTimeout(Integer.valueOf(60 * 3 * 1000));
		axisCall.setPortName(vantageQname);
		initHeaders(call);

		org.apache.axis.message.SOAPBodyElement[] input = new org.apache.axis.message.SOAPBodyElement[1];
		input[0] = new org.apache.axis.message.SOAPBodyElement(is);
		input[0].setNamespaceURI(VANTAGE_NAMESPACE);

		List results = (List) call.invoke(input);
		if (results.size() == 0)
			throw new XGJmsException("No results returned from service");

		Iterator itt = results.iterator();
		Object nextChild = itt.next();
		if (nextChild instanceof org.apache.axis.message.MessageElement) {
			org.apache.axis.message.MessageElement messageElement = (org.apache.axis.message.MessageElement) nextChild;
			nextChild = messageElement.getAsDOM();

			// org.apache.axis.message.MessageElement body =
			// (org.apache.axis.message.MessageElement)messageElement.
			// getParentElement();
			// org.apache.axis.message.MessageElement envelope =
			// (org.apache.axis.message.MessageElement)body.getParentElement();
			// log.info(""+envelope.toString());
			// return envelope.toString();
		}
		Element resultDocument = (Element) nextChild;

		String soapMsg = new String(requestBytes);
		int bodyIndex = soapMsg.indexOf(BODY_TAG);
		soapMsg = soapMsg.substring(0, bodyIndex);
		StringBuffer response = new StringBuffer(soapMsg);
		response.append(BODY_TAG);
		XmlWriter xmlWriter = new XmlWriter();
		xmlWriter.printDOM(resultDocument, response);
		response.append(CLOSE_SOAP);
		if (log.isDebugEnabled()) {
			log.debug(response.toString());
		}

		return response.toString();

	}

	/**
	 * Invoke event.
	 * 
	 * @param requestBytes the request bytes
	 * @param queueKey the queue key
	 * 
	 * @return the string
	 * 
	 * @throws ServiceException the service exception
	 * @throws Exception the exception
	 */
	public String invokeEvent(byte[] requestBytes, String queueKey)
			throws ServiceException, Exception {

		long startTime = System.currentTimeMillis();

		log.info(Constants.NEXTLINE);

		Properties headerProps = new Properties();
		InputStream request = new ByteArrayInputStream(requestBytes);
		InputStream is = processSOAP(request, headerProps);
		if (is == null)
			throw new XGJmsException(
					"Could not extract the message body from request");

		String serviceTrx = headerProps.getProperty("Application_specific");
		// headerProps.getProperty("Trans_name");
		if (serviceTrx == null || serviceTrx.trim().length() == 0)
			throw new XGJmsException(
					"Unable to find the Webservice from the request Header");

		String oe = serviceTrx;
		String ep = serviceTrx;

		Map headers = new HashMap();
		headers.put("timedata", new TimeData());

		int indexOfDelim = oe.indexOf(";");
		if (indexOfDelim > 0) {

			String headerArgs[] = oe.split(";");
			// Initializing i at 1 instead of 0 to skip the end point parameter
			for (int i = 1; i < headerArgs.length; i++) {

				if (headerArgs[i].indexOf("=") > 0) {
					String ParameterArg[] = headerArgs[i].split("=");
					if (ParameterArg[0] != null)
						headers.put(ParameterArg[0], ParameterArg[1]);
				}
			}
			ep = oe.substring(0, indexOfDelim);
		}

		String reqService = ep.substring(ep.lastIndexOf("/") + 1);
		if (reqService.indexOf("?") != -1)
			reqService = reqService.substring(0, reqService.indexOf("?"));
		log.info("Starting XMLG Event: " + reqService);

		ApplicationContext appContext = EnvironmentFactory.getAppContext();
		XMLGEventConfig eventConfig = (XMLGEventConfig) appContext
				.getBean("xmlgEventConfig");
		XMLGRequestContext reqContext = eventConfig.getEvents().get(reqService);

		if (reqContext == null)
			throw new Exception("UNDEFINED SERVICE: " + reqService);
		XMLGEventRequest requestContext = new XMLGEventRequest(reqContext);
		requestContext.setUserName("user");
		requestContext.setPassword("pwd");
		requestContext.setJmsQueueKey(queueKey);
		if (headers.get("operator_id") != null) {
			requestContext.setUserName((String) headers.get("operator_id"));
		}

		XMLGEvent event = new XMLGEvent(headers, requestContext);

		DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = dbf.newDocumentBuilder();
		Document inputDoc = builder.parse(is);
		Document resultDocument = event.service(inputDoc);

		if (resultDocument == null)
			throw new XGJmsException("No results returned from service");

		String soapMsg = new String(requestBytes);
		int bodyIndex = soapMsg.indexOf(BODY_TAG);
		soapMsg = soapMsg.substring(0, bodyIndex);
		StringBuffer response = new StringBuffer(soapMsg);
		response.append(BODY_TAG);
		XmlWriter xmlWriter = new XmlWriter();
		xmlWriter.printDOM(resultDocument.getDocumentElement(), response);
		// response.append(getXMLText(resultDocument));
		response.append(CLOSE_SOAP);

		if (log.isDebugEnabled()) {
			log.debug(response.toString());
		}
		// Dump performance header information into SOAP headers
		long eventTime = (System.currentTimeMillis() - startTime);
		log.info(reqService + " XMLG Service time: " + eventTime + " msec");

		return response.toString();
	}

	/**
	 * Gets the xML text.
	 * 
	 * @param document the document
	 * 
	 * @return the xML text
	 * 
	 * @throws Exception the exception
	 */
	public static final String getXMLText(org.w3c.dom.Document document)
			throws Exception {

		javax.xml.transform.Source source = new DOMSource(document
				.getDocumentElement());

		// Result result = new StreamResult(new OutputStreamWriter(System.out));
		StringWriter sw = new StringWriter();
		Result result = new StreamResult(sw);

		// Write the DOM document to the file
		TransformerFactory xformerFac = TransformerFactory.newInstance();
		Transformer xformer = xformerFac.newTransformer();
		xformer.transform(source, result);
		return sw.toString();
	}

	private void initHeaders(javax.xml.rpc.Call call) {

		HeaderFields hf = new HeaderFields();
		// read from header properties file
		hf.debugLevel = 1;
		hf.map = null;
		hf.mroindicator = null;
		hf.mrocontrolregion = null;
		hf.filecodes = null;
		hf.db = null;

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
	}

	private void addHeader(javax.xml.rpc.Call call, String name, String value) {

		org.apache.axis.message.SOAPHeaderElement header = new org.apache.axis.message.SOAPHeaderElement(
				VANTAGE_NAMESPACE, name, value);
		header.setActor(VANTAGE_ACTOR);
		((org.apache.axis.client.Call) call).addHeader(header);
	}

	/**
	 * The Class TimeData.
	 */
	public static class TimeData {

		/** The client web service time. */
		public long clientWebServiceTime = 0;

		/** The web service time. */
		public long webServiceTime = 0;

		/** The service time. */
		public long serviceTime = 0;
	}

	/**
	 * The Class HeaderFields.
	 */
	public static class HeaderFields {

		/** The debug level. */
		public int debugLevel = 0;

		/** The mroindicator. */
		public String mroindicator = null;

		/** The mrocontrolregion. */
		public String mrocontrolregion = null;

		/** The filecodes. */
		public String filecodes = null;

		/** The db. */
		public String db = null;

		/** The map. */
		public String map = null;
	}

	private InputStream processSOAP(InputStream reqStream,
			Properties headerProps) {

		InputStream bodyStream = null;
		try {
			MessageFactory messageFactory = MessageFactory.newInstance();
			SOAPMessage message = messageFactory.createMessage();
			StreamSource preppedMsgSrc = new StreamSource(reqStream);
			message.getSOAPPart().setContent(preppedMsgSrc);
			message.saveChanges();

			SOAPEnvelope envelope = message.getSOAPPart().getEnvelope();
			SOAPBody body = envelope.getBody();
			SOAPHeader header = envelope.getHeader();

			Iterator headers = header.getChildElements();
			while (headers.hasNext()) {
				SOAPHeaderElement nextHeader = (SOAPHeaderElement) headers
						.next();
				Iterator attributes = nextHeader.getChildElements();

				while (attributes.hasNext()) {
					SOAPElement attr = (SOAPElement) attributes.next();
					Iterator iterator = attr.getAllAttributes();
					while (iterator.hasNext()) {
						Name nextHeaderName = (Name) iterator.next();
						String localName = nextHeaderName.getLocalName();
						String attributeValue = attr
								.getAttributeValue(nextHeaderName);
						headerProps.put(localName, attributeValue);
					}
					String elemName = attr.getElementName().getLocalName();
					String elemValue = attr.getValue();
					if (elemValue != null) {
						int index = elemValue.indexOf(" ");
						if (index != -1) {
							elemValue = elemValue.substring(index);
						}
						elemValue = elemValue.trim();
						headerProps.put(elemName, elemValue);
					}
					if (elemValue != null) {
						headerProps.put(elemName, elemValue);
					}
				}
			}

			Iterator iter = body.getChildElements();
			SOAPBodyElement bodyElement = (SOAPBodyElement) iter.next();
			bodyStream = new ByteArrayInputStream(bodyElement.toString()
					.getBytes());

		} catch (SOAPException e) {
			log.error("", e);
		}
		return bodyStream;
	}
}