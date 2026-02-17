/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.xg;

import java.util.*;

import javax.xml.rpc.handler.*;
import javax.xml.rpc.handler.soap.SOAPMessageContext;
import javax.xml.soap.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;


public class ClientHandler extends GenericHandler {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private TestClientServlet.TimeData td;

	public void init(HandlerInfo config) {
		log.debug("init handler");
		Map m = config.getHandlerConfig();
		td = (TestClientServlet.TimeData) m.get("timedata");
	}

	public javax.xml.namespace.QName[] getHeaders() {
		return null;
	}

	/**
	 * Extract the time information from the SOAP headers.
	 */
	public boolean handleResponse(MessageContext context) {
		try {
			SOAPMessageContext soapContext = (SOAPMessageContext) context;
			SOAPMessage message = soapContext.getMessage();
			SOAPPart sp = message.getSOAPPart();
			SOAPEnvelope se = sp.getEnvelope();
			SOAPHeader header = se.getHeader();
			for (Iterator itt = header.examineHeaderElements("LifeWebService"); itt.hasNext();) {
				SOAPHeaderElement nextHeader = (SOAPHeaderElement) itt.next();
				Name nextHeaderName = nextHeader.getElementName();
				String localName = nextHeaderName.getLocalName();
				String headerValue = nextHeader.getValue();
				log.info(localName + " -> " + headerValue);
				if (localName.equals("webServiceTime")) {
					td.webServiceTime = Long.parseLong(headerValue);
				} else if (localName.equals("serviceTime")) {
					td.serviceTime = Long.parseLong(headerValue);
				}

			}
		} catch (SOAPException se) {
			log.error("", se);
		}
		return true;
	}
}
