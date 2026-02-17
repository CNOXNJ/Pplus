package com.csc.fsg.life.xg.ws.mq;

import java.util.Iterator;
import java.util.Map;

import javax.xml.namespace.QName;
import javax.xml.rpc.handler.GenericHandler;
import javax.xml.rpc.handler.HandlerInfo;
import javax.xml.rpc.handler.MessageContext;
import javax.xml.rpc.handler.soap.SOAPMessageContext;
import javax.xml.soap.Name;
import javax.xml.soap.SOAPEnvelope;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPHeader;
import javax.xml.soap.SOAPHeaderElement;
import javax.xml.soap.SOAPMessage;
import javax.xml.soap.SOAPPart;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;

/**
 * The Class ClientHandler.
 */
public class ClientHandler extends GenericHandler {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * javax.xml.rpc.handler.GenericHandler#init(javax.xml.rpc.handler.HandlerInfo
	 * )
	 */
	public void init(HandlerInfo config) {

		Map m = config.getHandlerConfig();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see javax.xml.rpc.handler.GenericHandler#getHeaders()
	 */
	public QName[] getHeaders() {

		return null;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * javax.xml.rpc.handler.GenericHandler#handleResponse(javax.xml.rpc.handler
	 * .MessageContext)
	 */
	public boolean handleResponse(MessageContext context) {

		try {
			SOAPMessageContext soapContext = (SOAPMessageContext) context;
			SOAPMessage message = soapContext.getMessage();
			SOAPPart sp = message.getSOAPPart();
			SOAPEnvelope se = sp.getEnvelope();
			SOAPHeader header = se.getHeader();
			for (Iterator itt = header.examineHeaderElements("LifeWebService"); itt
					.hasNext();) {
				SOAPHeaderElement nextHeader = (SOAPHeaderElement) itt.next();
				Name nextHeaderName = nextHeader.getElementName();
				String localName = nextHeaderName.getLocalName();
				String headerValue = nextHeader.getValue();
			}
		} catch (SOAPException se) {
			log.error("", se);
		}
		return true;
	}
}
