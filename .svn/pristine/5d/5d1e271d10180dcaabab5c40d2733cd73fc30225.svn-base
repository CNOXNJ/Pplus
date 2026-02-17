package com.csc.fsg.life.biz.service.mq;

import java.util.HashMap;
import java.util.Map;

import javax.jms.Queue;
import javax.jms.QueueConnectionFactory;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import com.csc.fsg.life.xg.ws.mq.XGJmsConfig;
import com.csc.fsg.life.xg.ws.mq.XGJmsConfigBean;
import com.csc.fsg.life.xg.ws.mq.XGJmsResourcesBean;

/**
 * A factory for creating MQConnection objects.
 */
public class MQConnectionFactory {

	private static Map<String, MQConnectionFactory> mqManagers = new HashMap<String, MQConnectionFactory>();
	private QueueConnectionFactory reqQConFactory = null;;
	private Queue reqQueue = null;
	private QueueConnectionFactory resQConFactory = null;;
	private Queue resQueue = null;
	private long queueReadTimeout = 3000L;
	private String qKey;

	/**
	 * Instantiates a new mQ connection factory.
	 * 
	 * @param queueKey the queue key
	 * 
	 * @throws Exception the exception
	 */
	private MQConnectionFactory(String queueKey) throws Exception {

		this.qKey = queueKey;
		initIOQueues();
	}

	/**
	 * Gets the single instance of MQConnectionFactory.
	 * 
	 * @param queueKey the queue key
	 * 
	 * @return single instance of MQConnectionFactory
	 * 
	 * @throws Exception the exception
	 */
	public synchronized static MQConnectionFactory getInstance(String queueKey)
			throws Exception {

		MQConnectionFactory instance = mqManagers.get(queueKey);
		if (instance == null) {
			instance = new MQConnectionFactory(queueKey);
			mqManagers.put(queueKey, instance);
		}
		return instance;
	}

	/**
	 * Inits the io queues.
	 * 
	 * @throws NamingException the naming exception
	 */
	private void initIOQueues() throws NamingException {

		try {
			InitialContext ctx = new InitialContext();

			XGJmsConfigBean bean = XGJmsConfig.getConfigBean();
			Map<String, XGJmsResourcesBean> jmsResources = bean
					.getJmsResources();
			XGJmsResourcesBean resourcesBean = jmsResources.get(qKey);

			reqQConFactory = (QueueConnectionFactory) ctx.lookup(resourcesBean
					.getJmsReposReqQConnFactory());
			reqQueue = (Queue) ctx.lookup(resourcesBean.getJmsReposReqQueue());

			resQConFactory = (QueueConnectionFactory) ctx.lookup(resourcesBean
					.getJmsReposResQConnFactory());
			resQueue = (Queue) ctx.lookup(resourcesBean.getJmsReposResQueue());
			queueReadTimeout = bean.getQueueReadTimeout();
		} catch (NamingException e) {
			throw new NamingException("Error while initializing the Queues "
					+ e.getMessage());
		}

	}

	/**
	 * Gets the req q con factory.
	 * 
	 * @return the req q con factory
	 */
	public QueueConnectionFactory getReqQConFactory() {

		return reqQConFactory;
	}

	/**
	 * Gets the req queue.
	 * 
	 * @return the req queue
	 */
	public Queue getReqQueue() {

		return reqQueue;
	}

	/**
	 * Gets the res q con factory.
	 * 
	 * @return the res q con factory
	 */
	public QueueConnectionFactory getResQConFactory() {

		return resQConFactory;
	}

	/**
	 * Gets the res queue.
	 * 
	 * @return the res queue
	 */
	public Queue getResQueue() {

		return resQueue;
	}

	/**
	 * Gets the queue read timeout.
	 * 
	 * @return the queue read timeout
	 */
	public long getQueueReadTimeout() {

		return queueReadTimeout;
	}

	/**
	 * Sets the queue read timeout.
	 * 
	 * @param queueReadTimeout the new queue read timeout
	 */
	public void setQueueReadTimeout(long queueReadTimeout) {

		this.queueReadTimeout = queueReadTimeout;
	}
}
