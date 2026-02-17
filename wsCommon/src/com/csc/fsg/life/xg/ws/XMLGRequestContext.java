/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.xg.ws;

/**
 * @author mgandham
 */
public class XMLGRequestContext {

	private String serviceName = null;
	private String transactionType = null;
	private String system = null;
	private String className = null;
	private String db = null;
	private String documentation = null;

	public String getClassName() {

		return className;
	}
	public void setClassName(String className) {

		this.className = className;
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
	public String getDb() {

		return db;
	}
	public void setDb(String db) {

		this.db = db;
	}
	public String getDocumentation() {
		return documentation;
	}
	public void setDocumentation(String documentation) {
		this.documentation = documentation;
	}
}
