package com.csc.fsg.life.xg.ws.mq;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

import javax.jms.Queue;
import javax.jms.QueueConnectionFactory;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.xg.common.log.LogConstants;

/**
 * The Class MQManager.
 */
public class MQManager {

	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private static Map<String, MQManager> mqManagers = new HashMap<String, MQManager>();
	private QueueConnectionFactory reqQConFactory = null;;
	private Queue reqQueue = null;
	private QueueConnectionFactory resQConFactory = null;;
	private Queue resQueue = null;
	private MQListener listener = null;
	// key from jms-config.xml
	private String qKey;

	private MQManager(String queueKey) throws Exception {

		this.qKey = queueKey;
		initIOQueues();
	}

	/**
	 * Gets the single instance of MQManager.
	 * 
	 * @param queueKey the queue key
	 * 
	 * @return single instance of MQManager
	 * 
	 * @throws Exception the exception
	 */
	public static synchronized MQManager getInstance(String queueKey)
			throws Exception {

		MQManager mqManagerInstance = mqManagers.get(queueKey);
		if (mqManagerInstance == null) {
			mqManagerInstance = new MQManager(queueKey);
			mqManagers.put(queueKey, mqManagerInstance);
		}
		return mqManagerInstance;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#clone()
	 */
	protected Object clone() throws CloneNotSupportedException {

		throw new CloneNotSupportedException("MQManager is a singleton class");
	}

	private void initIOQueues() throws NamingException {

		try {
			InitialContext ctx = new InitialContext();

			XGJmsConfigBean bean = XGJmsConfig.getConfigBean();
			Map<String, XGJmsResourcesBean> jmsResources = bean
					.getJmsResources();
			XGJmsResourcesBean resourcesBean = jmsResources.get(qKey);
			reqQConFactory = (QueueConnectionFactory) ctx.lookup(resourcesBean
					.getJmsWsReqQConnFactory());
			reqQueue = (Queue) ctx.lookup(resourcesBean.getJmsWsReqQueue());

			resQConFactory = (QueueConnectionFactory) ctx.lookup(resourcesBean
					.getJmsWsResQConnFactory());
			resQueue = (Queue) ctx.lookup(resourcesBean.getJmsWsResQueue());
			log.info("Initialized WS Queues succesfully");
		} catch (NamingException e) {
			throw new NamingException("Error while initializing the Queues "
					+ e.getMessage());
		}
	}

	private void startRequestListener() throws Exception {

		QueueConfig qc = new QueueConfig();
		qc.queueKey = qKey;
		qc.reqQConFactory = reqQConFactory;
		qc.resQConFactory = resQConFactory;
		qc.reqQueue = reqQueue;
		qc.resQueue = resQueue;

		ThreadFactory tf = Executors.defaultThreadFactory();

		Thread listenerThread = null;
		// if (XGJmsConfig.getConfigBean().isDebug()) {
		// MQTestListener mqt = MQTestListener.getInstance();
		// System.out.println("Initialized Test Q listener");
		// listenerThread = tf.newThread(mqt);
		// } else {
		listener = new MQListener(qc);
		log.info("Initialized Q reader listener");
		listenerThread = tf.newThread(listener);
		// }
		listenerThread.start();
	}

	/**
	 * The Class QueueConfig.
	 */
	class QueueConfig {

		/** The req q con factory. */
		public QueueConnectionFactory resQConFactory, reqQConFactory;

		/** The req queue. */
		public Queue resQueue, reqQueue;

		/** The queue key. */
		public String queueKey;
	}

	private void stopRequestListener() throws Exception {

		if (listener != null)
			listener.quit();
	}

	/**
	 * Start.
	 * 
	 * @throws Exception the exception
	 */
	public void start() throws Exception {

		if (listener == null)
			startRequestListener();
		else if (!listener.isRunning())
			startRequestListener();
		else
			throw new Exception("Listener is already running");
	}

	/**
	 * Stop.
	 * 
	 * @throws Exception the exception
	 */
	public void stop() throws Exception {

		stopRequestListener();
	}
}
