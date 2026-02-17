package com.csc.fsg.life.xg.ws.mq;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;

/**
 * The listener interface for receiving MQTest events. The class that is
 * interested in processing a MQTest event implements this interface, and the
 * object created with that class is registered with a component using the
 * component's <code>addMQTestListener<code> method. When
 * the MQTest event occurs, that object's appropriate
 * method is invoked.
 * 
 * @see MQTestEvent
 */
public class MQTestListener implements Runnable {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private String testMessage = "<soap:Envelope xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\" soap:encodingStyle=\"http://www.w3.org/2001/12/soap-encoding\"><soap:Header><h:EIB_header xmlns:h=\"http://www.axa-equitable.com/schemas/EIB_header\"><h:Transaction Trans_name=\"CSAServiceRequest\" Timeout=\"100000\"/> <wsse:Security xmlns:wsse=\"http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd\"><wsse:BinarySecurityToken></wsse:BinarySecurityToken></wsse:Security><h:Application_specific>http://20.17.157.162:9082/lifews/services/Tx212</h:Application_specific></h:EIB_header></soap:Header><soap:Body><TXLife><TXLifeRequest><TransRefGUID>X</TransRefGUID><TransType tc=\"212\" >Retreive Interest Rates</TransType><TransSubType tc=\"21211\" ></TransSubType><OLifE Version=\"2.8.92\" ><Holding id=\"Holding_1\" ><HoldingTypeCode tc=\"2\" >Policy_1</HoldingTypeCode><HoldingTypeCode tc=\"1\" >Active</HoldingTypeCode><AsOfDate>2006-11-01</AsOfDate><Policy><PolNumber>803002057</PolNumber><CarrierCode>EQC</CarrierCode><ProductType tc=\"10\" ></ProductType></Policy></Holding></OLifE></TXLifeRequest></TXLife></soap:Body></soap:Envelope>";
	private List<String> messages = new ArrayList<String>();
	private boolean quit = false;
	private ExecutorService threadPool = Executors.newFixedThreadPool(10);

	private static MQTestListener mqt = null;

	/**
	 * Gets the single instance of MQTestListener.
	 * 
	 * @return single instance of MQTestListener
	 */
	public static MQTestListener getInstance() {
		if (mqt == null)
			mqt = new MQTestListener();
		return mqt;
	}

	private MQTestListener() {
		// startMessageWriter();
	}

	private void startMessageWriter() {
		MessageWriter mw = new MessageWriter();
		ThreadFactory tf = Executors.defaultThreadFactory();
		Thread writerThread = tf.newThread(mw);
		writerThread.start();
	}

	/**
	 * The Class MessageWriter.
	 */
	class MessageWriter implements Runnable {

		/** The stop. */
		boolean stop = false;

		/*
		 * (non-Javadoc)
		 * 
		 * @see java.lang.Runnable#run()
		 */
		public void run() {

			try {
				while (!stop) {
					messages.add(testMessage);
					if (messages.size() > 4) {
						stop = true;
						quit = true;
					}
					Thread.sleep(30000);
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		};
	}

	private void listen() {

		try {
			log.info("Listner started.Ready to receive messages ");

			synchronized (this) {
				while (!quit) {
					try {
						onMessage();
						Thread.sleep(500);
					} catch (Throwable e) {
						handleException(e);
					}
				}
			}

			if (quit)
				log.info("Listener exiting...quit received.");
		} catch (Exception e) {
			handleException(e);
		} finally {
		}
	}

	private void onMessage() {

		Iterator<String> iter = messages.iterator();
		if (!iter.hasNext())
			return;
		String msg = iter.next();
		try {
			MessageHandler mh = new MessageHandler(msg);
			threadPool.execute(mh);
			messages.remove(msg);
		} catch (Exception e) {
			log.error("", e);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Runnable#run()
	 */
	public void run() {

		listen();
	}

	private void handleException(Throwable e) {

		log.error("", e);
	}

	/**
	 * Quit.
	 */
	public void quit() {

		this.quit = true;
		synchronized (this) {
			this.notifyAll();
		}
	}

	/**
	 * The Class MessageHandler.
	 */
	class MessageHandler implements Runnable {

		/** The message. */
		String message = null;

		/**
		 * Instantiates a new message handler.
		 * 
		 * @param message the message
		 */
		public MessageHandler(String message) {
			this.message = message;
		}

		/*
		 * (non-Javadoc)
		 * 
		 * @see java.lang.Runnable#run()
		 */
		public void run() {
			try {
				String response = new XGWebService(0).invokeEvent(message
						.getBytes(), "queue1");
				if (log.isDebugEnabled()) {
					log.debug(response);
				}
			} catch (Throwable e) {
				log.error("", e);
			}
		}
	}

	/**
	 * Adds the message.
	 * 
	 * @param s the s
	 */
	public void addMessage(String s) {
		messages.add(s);
	}
}
