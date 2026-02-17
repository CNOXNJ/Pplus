/*
 * Created on Feb 21, 2006
 */
package com.csc.fsg.life.xg.db;

import javax.sql.DataSource;

import com.csc.fsg.life.context.UserContext;

/**
 * @author mgandham
 */
public class EnvironmentBean {

	// VARIABLES INITIALIZED BY SPRING
	private String dbSchema = null;
	private String xmlgWorkDir = null;
	private String defaultUserName = null;
	private String defaultPassword = null;
	private boolean mapperDB = false;
	private DataSource jndiDataSource = null;
	private String description = null;

	private UserContext userContext;

	// VARIABLES NOT INITIALIZED BY SPRING
	private String name = null;

	public DataSource getJndiDataSource() {

		return jndiDataSource;
	}

	public void setJndiDataSource(DataSource jndiDataSource) {

		this.jndiDataSource = jndiDataSource;
	}

	public String getDbSchema() {

		return dbSchema;
	}

	public void setDbSchema(String dbSchema) {

		this.dbSchema = dbSchema;
	}

	public String getXmlgWorkDir() {

		return xmlgWorkDir;
	}

	public void setXmlgWorkDir(String xmlgWorkDir) {

		this.xmlgWorkDir = xmlgWorkDir;
	}

	public String getName() {

		return name;
	}

	public void setName(String envName) {

		this.name = envName;
	}

	public boolean isMapperDB() {

		return mapperDB;
	}

	public void setMapperDB(boolean mapperDB) {

		this.mapperDB = mapperDB;
	}

	public String getDefaultUserName() {

		return defaultUserName;
	}

	public String getDefaultPassword() {

		return defaultPassword;
	}

	public void setDefaultPassword(String defaultPassword) {

		this.defaultPassword = defaultPassword;
	}

	public void setDefaultUserName(String defaultUserName) {

		this.defaultUserName = defaultUserName;
	}

	/**
	 * @return Returns the description.
	 */
	public String getDescription() {

		return description;
	}

	/**
	 * @param description The description to set.
	 */
	public void setDescription(String description) {

		this.description = description;
	}

	/**
	 * @param userContext the userContext to set
	 */
	public void setUserContext(UserContext userContext) {
		this.userContext = userContext;
	}

	/**
	 * @return the userContext
	 */
	public UserContext getUserContext() {
		return userContext;
	}
}
