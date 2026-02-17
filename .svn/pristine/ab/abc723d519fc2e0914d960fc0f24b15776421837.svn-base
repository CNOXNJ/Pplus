package com.csc.fsg.life.xg.ws.mq;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.Queue;
import javax.jms.QueueConnection;
import javax.jms.QueueConnectionFactory;
import javax.jms.QueueReceiver;
import javax.jms.QueueSession;
import javax.jms.Session;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.ws.mq.MQManager.QueueConfig;

/**
 * The listener interface for receiving MQ events. The class that is interested
 * in processing a MQ event implements this interface, and the object created
 * with that class is registered with a component using the component's
 * <code>addMQListener<code> method. When
 * the MQ event occurs, that object's appropriate
 * method is invoked.
 * 
 * @see MQEvent
 */
public class MQListener implements Runnable {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private boolean quit = false;
	private QueueConnectionFactory qconFactory;
	private Queue queue;
	private QueueConfig qConfig;

	// private MQWSMessageHandler handler;
	private boolean running = true;
	// private MQMessageWriter writer = null;
	private ExecutorService threadPool = null;

	/**
	 * Instantiates a new mQ listener.
	 * 
	 * @param qc the qc
	 */
	public MQListener(QueueConfig qc) {
		this.qconFactory = qc.reqQConFactory;
		this.queue = qc.reqQueue;
		this.qConfig = qc;
		this.threadPool = Executors.newFixedThreadPool(XGJmsConfig
				.getConfigBean().getThreadPoolSize());
	}

	private void listen() {

		QueueConnection qcon = null;
		QueueSession qsession = null;
		QueueReceiver qreceiver = null;

		try {

			boolean keepTrying = true;
			while (keepTrying) {
				try {
					qcon = qconFactory.createQueueConnection();
					qsession = qcon.createQueueSession(false,
							Session.AUTO_ACKNOWLEDGE);
					qcon.start();
					qreceiver = qsession.createReceiver(queue);
					log.info(queue.getQueueName()
							+ " : Queue Objects are Initialized");
					keepTrying = false;
				} catch (Throwable th) {
					log.error(queue.getQueueName()
							+ " : Q listener initialization failed: ", th);
					log
							.info("Closing the Q receiver, Q session and the Q connection, retrying...");
					closeQs(qcon, qsession, qreceiver);
				}
			}

			XGJmsConfigBean bean = XGJmsConfig.getConfigBean();
			long readDelay = bean.getQueueReadDelay();
			log.info("Listner started.Ready to receive messages from "
					+ queue.getQueueName() + " ...");

			synchronized (this) {
				while (!quit) {
					try {
						Message message = qreceiver.receive();
						onMessage(message);
						Thread.sleep(readDelay);
					} catch (Throwable e) {
						log
								.error(
										queue.getQueueName()
												+ " : Received Exception while retrieving the Q data : ",
										e);
						// Close stale queue objects
						log
								.info("Closing the Q receiver, Q session and the Q connection, retrying...");
						closeQs(qcon, qsession, qreceiver);
						keepTrying = true;
						while (keepTrying) {
							try {
								// reinitialize
								qcon = qconFactory.createQueueConnection();
								qsession = qcon.createQueueSession(false,
										Session.AUTO_ACKNOWLEDGE);
								qcon.start();
								qreceiver = qsession.createReceiver(queue);
								log.info(queue.getQueueName()
										+ " : Queue Objects are reinitialized");
								keepTrying = false;
							} catch (Throwable th) {
								log
										.error(
												queue.getQueueName()
														+ " : Q listener reinitialization failed: ",
												th);
								log
										.info("Closing the Q receiver, Q session and the Q connection, retrying...");
								closeQs(qcon, qsession, qreceiver);
							}
						}
					}
				}
			}

			if (quit)
				log.info("Listener exiting...quit received.");
		} catch (JMSException e) {
			handleException(e);
		} finally {
			try {
				log
						.info("Closing the Q receiver, Q session and the Q connection");
				if (qreceiver != null)
					qreceiver.close();
				if (qsession != null)
					qsession.close();
				if (qcon != null)
					qcon.close();
			} catch (JMSException e1) {
				handleException(e1);
			}
		}
	}

	private void closeQs(QueueConnection qcon, QueueSession qsession,
			QueueReceiver qreceiver) {

		try {
			if (qreceiver != null) {
				qreceiver.close();
			}
			if (qsession != null) {
				qsession.close();
			}
			if (qcon != null) {
				qcon.close();
			}
		} catch (JMSException e1) {
			// IGNORE
		}
	}

	private void onMessage(Message message) {
		MQWSMessageHandler handler = new MQWSMessageHandler(qConfig);
		handler.setMessage(message);
		threadPool.execute(handler);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Runnable#run()
	 */
	public void run() {
		listen();
		running = false;
		log.info("MQ Listener stopped");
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
	 * Checks if is running.
	 * 
	 * @return true, if is running
	 */
	public boolean isRunning() {
		return running;
	}
}
