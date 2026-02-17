/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.xg.ws;

/**
 * @author mgandham
 */
public class XMLGEventRequest {

	private String userName = null;
	private String password = null;
	private String serviceName = null;
	private String transactionType = null;
	private String system = null;
	private String className = null;
	private String db = null;
	private String jmsQueueKey = null;

	public XMLGEventRequest(XMLGRequestContext context){
		serviceName = context.getServiceName();
		transactionType = context.getTransactionType();
		system = context.getSystem();
		className = context.getClassName();
		db = context.getDb();
	}
	
	public String getClassName() {

		return className;
	}
	public void setClassName(String className) {

		this.className = className;
	}
	public String getPassword() {

		return password;
	}
	public void setPassword(String password) {

		this.password = password;
	}
	public String getServiceName() {

		return serviceName;
	}
	public void setServiceName(String serviceName) {

		this.serviceName = serviceName;
	}
	public String getSystem() {

		return system;
	}
	public void setSystem(String system) {

		this.system = system;
	}
	public String getTransactionType() {

		return transactionType;
	}
	public void setTransactionType(String transactionType) {

		this.transactionType = transactionType;
	}
	public String getUserName() {

		return userName;
	}
	public void setUserName(String userName) {

		this.userName = userName;
	}
	public String getDb() {

		return db;
	}
	public void setDb(String db) {

		this.db = db;
	}

	/**
	 * Sets the jms queue key.
	 * 
	 * @param queueKey the new jms queue key
	 */
	public void setJmsQueueKey(String queueKey) {
		jmsQueueKey = queueKey;
	}
	
	/**
	 * @return the jmsQueueKey
	 */
	public String getJmsQueueKey() {
	
		return jmsQueueKey;
	}
}
