package com.csc.fsg.life.xg.ws.mq;

import java.util.HashMap;
import java.util.Map;

import com.csc.fsg.life.common.Constants;

/**
 * The Class XGJmsConfigBean.
 */
public class XGJmsConfigBean {

	private Map<String, XGJmsResourcesBean> jmsResources = new HashMap<String, XGJmsResourcesBean>();
	private long queueReadTimeout = -1;
	private long queueReadDelay = 10; // DEFAULT 10ms
	private long cicsMessageExpiry = 1000; // DEFAULT 1000ms
	private int threadPoolSize = 5; // DEFAULT
	private boolean webservice;
	private boolean debug;
	private boolean jmsStart;

	/**
	 * Gets the cics message expiry.
	 * 
	 * @return the cics message expiry
	 */
	public long getCicsMessageExpiry() {

		return cicsMessageExpiry;
	}

	/**
	 * Sets the cics message expiry.
	 * 
	 * @param cics_message_expiry the new cics message expiry
	 */
	public void setCicsMessageExpiry(long cics_message_expiry) {

		this.cicsMessageExpiry = cics_message_expiry;
	}

	/**
	 * Checks if is webservice.
	 * 
	 * @return true, if is webservice
	 */
	public boolean isWebservice() {

		return webservice;
	}

	/**
	 * Sets the webservice.
	 * 
	 * @param webservice the new webservice
	 */
	public void setWebservice(boolean webservice) {

		this.webservice = webservice;
	}

	/**
	 * Gets the queue read delay.
	 * 
	 * @return the queue read delay
	 */
	public long getQueueReadDelay() {

		return queueReadDelay;
	}

	/**
	 * Gets the jms resources.
	 * 
	 * @return the jms resources
	 */
	public Map<String, XGJmsResourcesBean> getJmsResources() {

		return jmsResources;
	}

	/**
	 * Sets the jms resources.
	 * 
	 * @param jms_resources the jms_resources
	 */
	public void setJmsResources(Map<String, XGJmsResourcesBean> jms_resources) {

		this.jmsResources = jms_resources;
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
	 * @param queue_read_timeout the new queue read timeout
	 */
	public void setQueueReadTimeout(long queue_read_timeout) {

		this.queueReadTimeout = queue_read_timeout;
	}

	/**
	 * Sets the queue read delay.
	 * 
	 * @param queue_read_delay the new queue read delay
	 */
	public void setQueueReadDelay(long queue_read_delay) {

		this.queueReadDelay = queue_read_delay;
	}

	/**
	 * Gets the thread pool size.
	 * 
	 * @return the thread pool size
	 */
	public int getThreadPoolSize() {

		return threadPoolSize;
	}

	/**
	 * Sets the thread pool size.
	 * 
	 * @param thread_pool_size the new thread pool size
	 */
	public void setThreadPoolSize(int thread_pool_size) {

		this.threadPoolSize = thread_pool_size;
	}

	/**
	 * Checks if is debug.
	 * 
	 * @return Returns the debug.
	 */
	public boolean isDebug() {
		return debug;
	}

	/**
	 * Sets the debug.
	 * 
	 * @param debug The debug to set.
	 */
	public void setDebug(boolean debug) {
		this.debug = debug;
	}

	/**
	 * Checks if is jms start.
	 * 
	 * @return true, if is jms start
	 */
	public boolean isJmsStart() {
		return jmsStart;
	}

	/**
	 * Sets the jms start.
	 * 
	 * @param jmsStart the new jms start
	 */
	public void setJmsStart(boolean jmsStart) {
		this.jmsStart = jmsStart;
	}

	/**
	 * Constructs a <code>String</code> with all attributes in name = value
	 * format.
	 * 
	 * @return a <code>String</code> representation of this object.
	 */
	public String toString() {

		final String INDENT = ", ";
		StringBuilder retValue = new StringBuilder();
		retValue.append("XGJmsConfigBean [ ").append(Constants.NEXTLINE);
		retValue.append(super.toString()).append(INDENT);
		retValue.append("jmsResources = ").append(this.jmsResources).append(
				INDENT);
		retValue.append("queueReadTimeout = ").append(this.queueReadTimeout)
				.append(INDENT);
		retValue.append("queueReadDelay = ").append(this.queueReadDelay)
				.append(INDENT);
		retValue.append("cicsMessageExpiry = ").append(this.cicsMessageExpiry)
				.append(INDENT);
		retValue.append("threadPoolSize = ").append(this.threadPoolSize)
				.append(INDENT);
		retValue.append("webservice = ").append(this.webservice).append(INDENT);
		retValue.append("debug = ").append(this.debug).append(INDENT);
		retValue.append("jmsStart = ").append(this.jmsStart).append(INDENT);
		retValue.append(" ]");
		return retValue.toString();
	}

}
