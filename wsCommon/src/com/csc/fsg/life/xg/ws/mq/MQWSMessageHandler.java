package com.csc.fsg.life.xg.ws.mq;

import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.jms.BytesMessage;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.TextMessage;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.ws.mq.MQManager.QueueConfig;

/**
 * The Class MQWSMessageHandler.
 */
public class MQWSMessageHandler implements Runnable {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private Message input = null;
	private QueueConfig qConfig;

	/**
	 * Instantiates a new mQWS message handler.
	 * 
	 * @param config the config
	 */
	public MQWSMessageHandler(QueueConfig config) {
		this.qConfig = config;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Runnable#run()
	 */
	public void run() {

		String jmsmessageID = null;
		String jmsCorrelationID = null;
		MQMessageWriter writer = null;
		try {

			if (input == null)
				return;

			writer = new MQMessageWriter(qConfig.resQConFactory,
					qConfig.resQueue);

			byte[] request = null;
			jmsCorrelationID = input.getJMSCorrelationID();
			jmsmessageID = input.getJMSMessageID();
			long messageExpiryTime = input.getJMSExpiration();

			log.info("Processing the message ID:" + jmsmessageID);

			if (input instanceof TextMessage) {
				String req = ((TextMessage) input).getText();
				if (XGJmsConfig.getConfigBean().isDebug())
					log.info("Request is :" + req);
				request = req.getBytes();
			} else if (input instanceof BytesMessage) {

				BytesMessage bInMsg = (BytesMessage) input;
				request = readBytesMessage(bInMsg);
			} else {
				throw new XGJmsException("Message Type not supported");
			}

			QueueMonitor.getInstance().addToWSRequestQueue(jmsmessageID,
					new String(request));
			XGJmsConfigBean bean = XGJmsConfig.getConfigBean();
			String response = null;
			XGWebService service = new XGWebService(messageExpiryTime);
			if (bean.isWebservice()) {
				response = service.invokeService(request);
			} else {
				response = service.invokeEvent(request, qConfig.queueKey);
			}
			writer.writeMessage(response, jmsmessageID);
			QueueMonitor.getInstance().addToWSResponseQueue(jmsmessageID,
					response);

		} catch (Throwable e) {
			log.error("", e);
			if (jmsmessageID != null)
				writer.writeMessage(getErrorResponse(jmsmessageID),
						jmsmessageID);
		}
	}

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
		// now we know the message length
		// so reset and read in one go.
		byte[] messageBytes = new byte[msgLength];
		// if msgLength <= BUF_SIZE, then we already
		// have the contents
		if (msgLength <= BUF_SIZE) {
			System.arraycopy(data, 0, messageBytes, 0, msgLength);
		} else {
			bytesMessage.reset(); // reset cursor to beginning
			bytesMessage.readBytes(messageBytes);
		}
		return messageBytes;
	}

	private String getErrorResponse(String messageId) {

		Date date = new Date();
		Format formatter = new SimpleDateFormat("hh:mm:ss a");
		String time = formatter.format(date);

		StringBuffer errorInfo = new StringBuffer();
		errorInfo
				.append("<?xml version=\"1.0\"?><TXLife><TXLifeResponse><TransRefGUID>XXX</TransRefGUID><TransType tc=\"XXX\"/><TransExeDate>"
						+ date
						+ "</TransExeDate><TransExeTime>"
						+ time
						+ "</TransExeTime><TransResult><ResultCode tc=\"5\"/><ResultInfo><ResultInfoCode tc=\"300\"/><ResultInfoDesc>MQ processing Error. Please check the Server logs</ResultInfoDesc></ResultInfo></TransResult></TXLifeResponse></TXLife>");

		return errorInfo.toString();
	}

	/**
	 * Sets the message.
	 * 
	 * @param message the message
	 */
	public void setMessage(Message message) {
		this.input = message;
	}
}