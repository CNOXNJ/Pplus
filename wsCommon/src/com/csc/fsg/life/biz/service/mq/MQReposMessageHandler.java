package com.csc.fsg.life.biz.service.mq;

import javax.jms.BytesMessage;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.Queue;
import javax.jms.QueueConnection;
import javax.jms.QueueConnectionFactory;
import javax.jms.QueueReceiver;
import javax.jms.QueueSender;
import javax.jms.QueueSession;
import javax.jms.Session;
import javax.jms.TextMessage;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.ws.mq.QueueMonitor;
import com.csc.fsg.life.xg.ws.mq.XGJmsConfig;
import com.csc.fsg.life.xg.ws.mq.XGJmsConfigBean;

/**
 * The Class MQReposMessageHandler.
 */
public class MQReposMessageHandler {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private QueueConnectionFactory qconFactory;
	private Queue inputQueue;
	private Queue outputQueue;
	private long timeOut = 3000L;

	/**
	 * Instantiates a new mQ repos message handler.
	 * 
	 * @param jmsQueueKey the jms queue key
	 * 
	 * @throws Exception the exception
	 */
	public MQReposMessageHandler(String jmsQueueKey) throws Exception {
		MQConnectionFactory factory = MQConnectionFactory
				.getInstance(jmsQueueKey);
		qconFactory = factory.getReqQConFactory();
		inputQueue = factory.getReqQueue();
		outputQueue = factory.getResQueue();
		timeOut = factory.getQueueReadTimeout();
		log.info("CICS Queue and QCF configurations are loaded.");
	}

	/**
	 * Handle.
	 * 
	 * @param request the request
	 * 
	 * @return the byte[]
	 * 
	 * @throws Exception the exception
	 */
	public byte[] handle(byte[] request) throws Exception {
		QueueConnection qcon = null;
		QueueSession qsession = null;
		QueueSender qsender = null;
		QueueReceiver qreceiver = null;

		byte[] response = null;

		try {

			qcon = qconFactory.createQueueConnection();
			qsession = qcon.createQueueSession(false, Session.AUTO_ACKNOWLEDGE);
			qsender = qsession.createSender(inputQueue);
			qcon.start();

			log.info("Input CICS Queue " + inputQueue.getQueueName()
					+ " initialized.");
			String messageId = writeMessage(request, qsession, qsender);
			QueueMonitor.getInstance().addToCICSRequestQueue(messageId,
					new String(request));
			log.info("Succesfully Written Message to Repos Queue.\n");

			String selector = "JMSCorrelationID='" + messageId + "'";
			qreceiver = qsession.createReceiver(outputQueue, selector);

			log.info("Output CICS Queue " + outputQueue.getQueueName()
					+ " initialized.");
			log.info("Reading message with ID: " + messageId);

			response = readMessage(qreceiver);
			QueueMonitor.getInstance().addToCICSResponseQueue(messageId,
					new String(response));
			log.info("Succesfully read the XGRepos response ");

		} catch (Exception e) {
			e.printStackTrace();
			throw new Exception("MQ Error:" + e.getMessage());
		} finally {
			try {
				if (qsender != null)
					qsender.close();
				if (qreceiver != null)
					qreceiver.close();
				if (qsession != null)
					qsession.close();
				if (qcon != null)
					qcon.close();
			} catch (Exception e1) {
				// IGNORE
			}
		}
		return response;
	}

	/**
	 * Read message.
	 * 
	 * @param qreceiver the qreceiver
	 * 
	 * @return the byte[]
	 * 
	 * @throws JMSException the JMS exception
	 * @throws Exception the exception
	 */
	private byte[] readMessage(QueueReceiver qreceiver) throws JMSException,
			Exception {
		byte[] response = null;

		Message receivedMessage = qreceiver.receive(timeOut);
		if (receivedMessage == null) {
			throw new Exception(" No response in Remote CICS Q for " + timeOut
					+ " ms");
		}

		if (receivedMessage instanceof TextMessage) {
			response = ((TextMessage) receivedMessage).getText().getBytes();

		} else if (receivedMessage instanceof BytesMessage) {

			BytesMessage bInMsg = (BytesMessage) receivedMessage;
			long length = 385180;

			if (length > Integer.MAX_VALUE)
				throw new Exception("Response Message is too long to read");

			byte[] message = new byte[(int) length];
			bInMsg.readBytes(message);
			// response = new String(message);
			response = message;
		}
		return response;
	}

	/**
	 * Read bytes message.
	 * 
	 * @param bytesMessage the bytes message
	 * 
	 * @return the byte[]
	 * 
	 * @throws JMSException the JMS exception
	 */
	private byte[] readBytesMessage(BytesMessage bytesMessage)
			throws JMSException {
		int msgLength = 0;
		int BUF_SIZE = 50000;
		byte[] data = new byte[BUF_SIZE];
		while (true) {
			int len = bytesMessage.readBytes(data);
			if (len > 0)
				msgLength += len;
			else
				break;
		}
		// now we know the message length, so reset and read in one go.
		byte[] messageBytes = new byte[msgLength];
		// if msgLength <= BUF_SIZE, then we already have the contents
		if (msgLength <= BUF_SIZE) {
			System.arraycopy(data, 0, messageBytes, 0, msgLength);
		} else {
			bytesMessage.reset(); // reset cursor to beginning
			bytesMessage.readBytes(messageBytes);
		}
		return messageBytes;
	}

	/**
	 * Write message.
	 * 
	 * @param request the request
	 * @param qsession the qsession
	 * @param qsender the qsender
	 * 
	 * @return the string
	 * 
	 * @throws JMSException the JMS exception
	 * @throws Exception the exception
	 */
	private String writeMessage(Object request, QueueSession qsession,
			QueueSender qsender) throws JMSException, Exception {

		/*
		 * The JMSTimestamp header field is set by the Message Queue client
		 * runtime to the time it delivers the message to the broker, expressed
		 * as a long integer in standard Java format (milliseconds since
		 * midnight, January 1, 1970 UTC). The message’s lifetime, specified
		 * when the message is sent, is added to this value and the result is
		 * stored in the JMSExpiration header field. (The default lifetime value
		 * of 0, represented by the static constant
		 * Message.DEFAULT_TIME_TO_LIVE, denotes an unlimited lifetime.In this
		 * case, the expiration time is also set to 0 to indicate that the
		 * message never expires.)
		 */
		String messageId = null;
		XGJmsConfigBean bean = XGJmsConfig.getConfigBean();
		long expiry_time = bean.getCicsMessageExpiry();
		log.info("Setting expiry time on message:" + expiry_time);
		long testExpiry = -1;
		if (request instanceof String) {

			TextMessage textmsg = qsession.createTextMessage();
			textmsg.setJMSReplyTo(outputQueue);
			textmsg.setText((String) request);
			textmsg.setJMSExpiration(expiry_time);
			testExpiry = textmsg.getJMSExpiration();
			qsender.send(textmsg, Message.DEFAULT_DELIVERY_MODE,
					Message.DEFAULT_PRIORITY, expiry_time);
			messageId = textmsg.getJMSMessageID();
		} else if (request instanceof byte[]) {

			BytesMessage byteMessage = qsession.createBytesMessage();
			byteMessage.setJMSReplyTo(outputQueue);
			byteMessage.setJMSExpiration(expiry_time);
			byteMessage.writeBytes((byte[]) request);
			testExpiry = byteMessage.getJMSExpiration();
			qsender.send(byteMessage, Message.DEFAULT_DELIVERY_MODE,
					Message.DEFAULT_PRIORITY, expiry_time);
			messageId = byteMessage.getJMSMessageID();
		} else {
			throw new Exception("Response type not supported");
		}
		log.info("JMS Expiry time value on message:" + testExpiry);
		return messageId;
	}

	/**
	 * Gets the time out.
	 * 
	 * @return the time out
	 */
	public long getTimeOut() {
		return timeOut;
	}

	/**
	 * Sets the time out.
	 * 
	 * @param timeOut the new time out
	 */
	public void setTimeOut(long timeOut) {
		this.timeOut = timeOut;
	}
}
