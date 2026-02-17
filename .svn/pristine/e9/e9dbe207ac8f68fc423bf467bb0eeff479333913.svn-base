/*
 * Modifications: Technical Enhancement #T0092 
 * Modifications: Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.ws;

import java.io.*;
import java.util.*;

import javax.xml.parsers.*;
import javax.xml.rpc.*;

import org.apache.commons.logging.*;
import org.w3c.dom.*;
import org.xml.sax.SAXException;

import com.csc.fsg.life.xg.common.log.LogConstants;

public class PublicTestClient {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	public static void main(String argv[]) throws IOException, SAXException,
			ParserConfigurationException, ServiceException {
		String ep = "http://ehrpsnt01:9082/lifews/services/ClientSearch";

		ServiceFactory factory = ServiceFactory.newInstance();
		Service service = factory.createService(new javax.xml.namespace.QName(
				ep));
		Call call = service.createCall();

		// Set the endpoint on the call.
		call.setTargetEndpointAddress(ep);

		// NOTE: AXIS specific
		((org.apache.axis.client.Call) call).setTimeout(Integer.valueOf(
				60 * 3 * 1000)); // Up the timeout.

		// Set the operation to use.
		call.setOperationName(new javax.xml.namespace.QName("http://vantage",
				"service"));

		// Set the calling style to "document" for literal encoding.
		call.setProperty(Call.OPERATION_STYLE_PROPERTY, "document");

		Document doc = getInputDocument(argv[0]);
		Element requestDoc = doc.getDocumentElement();

		// Build the parameter array's
		// NOTE: must use SOAPBodyElement with AXIS 1.1, is this an AXIS bug?
		// NOTE: mus set the namespace URI on th first input element - AXIS bug?
		org.apache.axis.message.SOAPBodyElement[] input = new org.apache.axis.message.SOAPBodyElement[1];
		input[0] = new org.apache.axis.message.SOAPBodyElement(requestDoc);
		input[0].setNamespaceURI("http://vantage");

		// Invoke the service.
		long startTime = System.currentTimeMillis();
		List results = (List) call.invoke(input);
		long endTime = System.currentTimeMillis();

		// The first result is the result document.
		Iterator itt = results.iterator();
		Object nextChild = itt.next();
		if (nextChild instanceof org.apache.axis.message.MessageElement) {
			try {
				nextChild = ((org.apache.axis.message.MessageElement) nextChild).getAsDOM();
			} catch (Exception e) {
				// Should never happen.
				log.error("", e);
			}
		}
		// Element resultDoc = (Element)nextChild;
		Element resultDocument = (Element) nextChild;

		log.info("Service Time: " + ((endTime - startTime) / 1000.0));
	}

	public static Document getInputDocument(String inputFile)
			throws IOException, SAXException, ParserConfigurationException {
		// Build doc from body ...
		DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
		DocumentBuilder builder = factory.newDocumentBuilder();
		Document doc = builder.parse(new File(inputFile));

		return doc;
	}
}
