/*
 * Modifications: Technical Enhancement #T0092
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.ws;

import javax.xml.soap.SOAPMessage;

import org.apache.axis.*;
import org.apache.axis.handlers.BasicHandler;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;

public class DebugHandler extends BasicHandler {

	private static final long serialVersionUID = -1041364682328714862L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	public void invoke(MessageContext msgContext) throws AxisFault {
		/**
		 * Log an access each time we get invoked.
		 */
		try {
			log.info("Dumping the request message.");
			SOAPMessage message = msgContext.getMessage();
			message.writeTo(System.out);
		} catch (Exception e) {
			throw AxisFault.makeFault(e);
		}
	}
}
