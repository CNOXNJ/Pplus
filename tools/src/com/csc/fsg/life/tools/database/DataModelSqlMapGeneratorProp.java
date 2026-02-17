package com.csc.fsg.life.tools.database;

import java.io.File;
import java.util.*;

import javax.sql.*;

public class DataModelSqlMapGeneratorProp {

	private DataSource jndiDataSource;
	private String dataModelPackageName;
	private String dataAccessObjectPackageName;
	private String basePackage;
	private String velocityTemplateLocation;
	private Map sqlToJavaDataType = new HashMap();
	private String checkedInSourceLocation;
	private String checkedInSqlMapDir;
	private String sourceLocation;
	private String sqlMapLocation;
	private String databaseSchema;
	private IDatabaseGen generator;
	private String dataSectionLocation;
	private String rootDir;

	public String getDataModelPackageName() {
		return dataModelPackageName;
	}

	public void setDataModelPackageName(String dataModelPackageName) {
		this.dataModelPackageName = dataModelPackageName;
	}

	public DataSource getJndiDataSource() {
		return jndiDataSource;
	}

	public void setJndiDataSource(DataSource jndiDataSource) {
		this.jndiDataSource = jndiDataSource;
	}

	public Map getSqlToJavaDataType() {
		return sqlToJavaDataType;
	}

	public void setSqlToJavaDataType(Map sqlToJavaDataType) {
		this.sqlToJavaDataType = sqlToJavaDataType;
	}

	public String getVelocityTemplateLocation() {
		return rootDir + File.separator + velocityTemplateLocation;
	}

	public void setVelocityTemplateLocation(String velocityTemplateLocation) {
		this.velocityTemplateLocation = velocityTemplateLocation;
	}

	public String getSourceLocation() {
		return rootDir + File.separator + sourceLocation;
	}

	public void setSourceLocation(String sourceLocation) {
		this.sourceLocation = sourceLocation;
	}

	public String getSqlMapLocation() {
		return rootDir + File.separator + sqlMapLocation;
	}

	public void setSqlMapLocation(String sqlMapLocation) {
		this.sqlMapLocation = sqlMapLocation;
	}

	public String getDatabaseSchema() {
		return databaseSchema;
	}

	public void setDatabaseSchema(String databaseSchema) {
		this.databaseSchema = databaseSchema;
	}

	public IDatabaseGen getGenerator() {
		return generator;
	}

	public void setGenerator(IDatabaseGen generator) {
		this.generator = generator;
	}

	public String getDataSectionLocation() {
		return rootDir + File.separator + dataSectionLocation;
	}

	public void setDataSectionLocation(String dataSectionLocation) {
		this.dataSectionLocation = dataSectionLocation;
	}

	public String getDataAccessObjectPackageName() {
		return dataAccessObjectPackageName;
	}

	public void setDataAccessObjectPackageName(
			String dataAccessObjectPackageName) {
		this.dataAccessObjectPackageName = dataAccessObjectPackageName;
	}

	/**
	 * @return Returns the basePackage.
	 */
	public String getBasePackage() {
		return basePackage;
	}

	/**
	 * @param basePackage
	 *            The basePackage to set.
	 */
	public void setBasePackage(String basePackage) {
		this.basePackage = basePackage;
	}

	/**
	 * @return the checkedInSourceLocation
	 */
	public String getCheckedInSourceLocation() {
		return rootDir + File.separator + checkedInSourceLocation;
	}

	/**
	 * @param checkedInSourceLocation
	 *            the checkedInSourceLocation to set
	 */
	public void setCheckedInSourceLocation(String checkedInSourceLocation) {
		this.checkedInSourceLocation = checkedInSourceLocation;
	}

	/**
	 * @return the checkedInSqlMap
	 */
	public String getCheckedInSqlMapDir() {
		return rootDir + File.separator + checkedInSqlMapDir;
	}

	/**
	 * @param checkedInSqlMap
	 *            the checkedInSqlMap to set
	 */
	public void setCheckedInSqlMapDir(String checkedInSqlMapDir) {
		this.checkedInSqlMapDir = checkedInSqlMapDir;
	}

	public String getRootDir() {
		return rootDir;
	}

	public void setRootDir(String rootDir) {
		this.rootDir = rootDir;
	}
}
