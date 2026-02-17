package com.csc.fsg.life.xg.ws.mq;

import javax.jms.BytesMessage;
import javax.jms.JMSException;
import javax.jms.Queue;
import javax.jms.QueueConnection;
import javax.jms.QueueConnectionFactory;
import javax.jms.QueueSender;
import javax.jms.QueueSession;
import javax.jms.Session;
import javax.jms.TextMessage;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;

/**
 * The Class MQMessageWriter.
 */
public class MQMessageWriter {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private QueueConnectionFactory qconFactory;
	private Queue queue;

	/**
	 * Instantiates a new mQ message writer.
	 * 
	 * @param qconFactory the qcon factory
	 * @param queue the queue
	 */
	public MQMessageWriter(QueueConnectionFactory qconFactory, Queue queue) {

		this.qconFactory = qconFactory;
		this.queue = queue;
	}

	/**
	 * Write message.
	 * 
	 * @param response the response
	 * @param jmsCorrelationID the jms correlation id
	 */
	public void writeMessage(Object response, String jmsCorrelationID) {

		QueueConnection qcon = null;
		QueueSession qsession = null;
		QueueSender qsender = null;

		try {
			qcon = qconFactory.createQueueConnection();
			qsession = qcon.createQueueSession(false, Session.AUTO_ACKNOWLEDGE);
			qsender = qsession.createSender(queue);
			qcon.start();

			if (response instanceof String) {
				if (XGJmsConfig.getConfigBean().isDebug())
					System.out.println("Response is " + response);
				TextMessage textmsg = qsession.createTextMessage();
				textmsg.setText((String) response);
				textmsg.setJMSCorrelationID(jmsCorrelationID);
				qsender.send(textmsg);
			} else if (response instanceof byte[]) {
				BytesMessage byteMessage = qsession.createBytesMessage();
				byteMessage.writeBytes((byte[]) response);
				byteMessage.setJMSCorrelationID(jmsCorrelationID);
				qsender.send(byteMessage);
			} else {
				throw new XGJmsException("Response type not supported");
			}

			log.info("Message written to the response queue.Message ID is "
					+ jmsCorrelationID);

		} catch (JMSException e) {
			log.error("", e);
		} catch (XGJmsException e) {
			log.error("", e);
		} finally {
			try {
				qsender.close();
				qsession.close();
				qcon.close();
			} catch (Exception e1) {
				log.error("", e1);
			}
		}
	}
}
