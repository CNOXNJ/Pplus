/*
 * Technical Enhancement #T0107 (Re-Mapper)
 */
 package com.csc.fsg.life.xg.dbtable;

import java.io.Serializable;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import com.csc.fsg.life.common.Constants;

public class RemapDataSource implements Serializable{

	private static final long serialVersionUID = 5322274150346636683L;
	private static final String SRC_NAME = "source";
	private static final String TARGET_NAME = "target";
	private static final String SRC_SYSTEM = "srcSystem";
	private static final String TARGET_SYSTEM = "trgSystem";
	private static final String CREATED_USER = "createdUser";
	private static final String CREATION_TIME = "creationTime";
	public static final String LAST_USER = "lastUser";
	public static final String LAST_MODIFIED = "lastModified";
	public static final String STATUS = "status";
	public static final String STATUS_PENDING = "P";
	public static final String STATUS_EXECUTED = "D";
	public static final String DELIM = "-";
	private static final String TRG_TYPE = "trgType";
	private static final String SRC_TYPE = "srcType";

	private String srcSystem;
	private String trgSystem;
	private String srcName;
	private String trgName;
	private String srcType;
	private String trgType;

	private String createdUser;
	private String creationTime;
	private String lastUser;
	private String lastModified;
	private String status;

	private String remappings;
	private String usedPaths;
	
	public static String COPYBOOK_TO_XML = "Copybook TO XML";
	public static String XML_TO_COPYBOOK = "XML TO Copybook";
	public static String COPYBOOK_TO_COPYBOOK = "Copybook TO Copybook";
	public static String XML_TO_XML = "XML TO XML";
	
	public String description = "";

	public String getSourceIdentifier() {
		StringBuffer id = new StringBuffer();
		id.append(srcName).append(DELIM).append(srcSystem);
		return id.toString();
	}
	public String getTargetIdentifier() {
		StringBuffer id = new StringBuffer();
		id.append(trgName).append(DELIM).append(trgSystem);
		return id.toString();
	}
	/**
	 * @return the srcSystem
	 */
	public String getSrcSystem() {
		return srcSystem;
	}
	/**
	 * @param srcSystem the srcSystem to set
	 */
	public void setSrcSystem(String srcSystem) {
		this.srcSystem = srcSystem;
	}
	/**
	 * @return the trgSystem
	 */
	public String getTrgSystem() {
		return trgSystem;
	}
	/**
	 * @param trgSystem the trgSystem to set
	 */
	public void setTrgSystem(String trgSystem) {
		this.trgSystem = trgSystem;
	}
	/**
	 * @return the srcName
	 */
	public String getSrcName() {
		return srcName;
	}
	/**
	 * @param srcName the srcName to set
	 */
	public void setSrcName(String srcName) {
		this.srcName = srcName;
	}
	/**
	 * @return the trgName
	 */
	public String getTrgName() {
		return trgName;
	}
	/**
	 * @param trgName the trgName to set
	 */
	public void setTrgName(String trgName) {
		this.trgName = trgName;
	}
	/**
	 * @return the type
	 */
	public String getType() {
		if( srcType.equals(Constants.SCHEMA) && trgType.equals(Constants.SCHEMA))
			return XML_TO_XML;
		if( srcType.equals(Constants.SCHEMA) && trgType.equals(Constants.COPYBOOK))
			return XML_TO_COPYBOOK;
		if( srcType.equals(Constants.COPYBOOK) && trgType.equals(Constants.SCHEMA))
			return COPYBOOK_TO_XML;
		if( srcType.equals(Constants.COPYBOOK) && trgType.equals(Constants.COPYBOOK))
			return COPYBOOK_TO_COPYBOOK;
		return "";
	}

	/**
	 * @return the remappings
	 */
	public String getRemappings() {
		return remappings;
	}
	/**
	 * @param remappings the remappings to set
	 */
	public void setRemappings(String remappings) {
		this.remappings = remappings;
	}
	/**
	 * @return the usedPaths
	 */
	public String getUsedPaths() {
		return usedPaths;
	}
	/**
	 * @param usedPaths the usedPaths to set
	 */
	public void setUsedPaths(String usedPaths) {
		this.usedPaths = usedPaths;
	}

	public static RemapDataSource buildFromXMLElement(Element remap) {
		RemapDataSource remapDataSource = new RemapDataSource();
		remapDataSource.setSrcName(remap.getAttribute(SRC_NAME));
		remapDataSource.setSrcSystem(remap.getAttribute(SRC_SYSTEM));
		remapDataSource.setSrcType(remap.getAttribute(SRC_TYPE));
		remapDataSource.setTrgName(remap.getAttribute(TARGET_NAME));
		remapDataSource.setTrgSystem(remap.getAttribute(TARGET_SYSTEM));
		remapDataSource.setTrgType(remap.getAttribute(TRG_TYPE));
		remapDataSource.setLastModified(remap.getAttribute(LAST_MODIFIED));
		remapDataSource.setCreationTime(remap.getAttribute(CREATION_TIME));
		remapDataSource.setCreatedUser(remap.getAttribute(CREATED_USER));
		remapDataSource.setLastUser(remap.getAttribute(LAST_USER));
		return remapDataSource;
	}

	public Element toXMLElement(Document remapDOM) {
		Element remapElement = remapDOM.createElement("remap");
		remapElement.setAttribute(SRC_NAME, srcName);
		remapElement.setAttribute(SRC_SYSTEM, srcSystem);
		remapElement.setAttribute(SRC_TYPE, srcType);
		remapElement.setAttribute(TARGET_NAME, trgName);
		remapElement.setAttribute(TARGET_SYSTEM, trgSystem);
		remapElement.setAttribute(TRG_TYPE, trgType);
		remapElement.setAttribute(CREATION_TIME, creationTime);
		remapElement.setAttribute(LAST_MODIFIED, lastModified);
		remapElement.setAttribute(LAST_USER, lastUser);
		remapElement.setAttribute(CREATED_USER, createdUser);
		remapElement.setAttribute(STATUS, STATUS_PENDING);
		
		return remapElement;
	}

	/**
	 * @return the createdUser
	 */
	public String getCreatedUser() {
		return createdUser;
	}
	/**
	 * @param createdUser the createdUser to set
	 */
	public void setCreatedUser(String createdUser) {
		this.createdUser = createdUser;
	}
	/**
	 * @return the creationTime
	 */
	public String getCreationTime() {
		return creationTime;
	}
	/**
	 * @param creationTime the creationTime to set
	 */
	public void setCreationTime(String creationTime) {
		this.creationTime = creationTime;
	}
	/**
	 * @return the lastUser
	 */
	public String getLastUser() {
		return lastUser;
	}
	/**
	 * @param lastUser the lastUser to set
	 */
	public void setLastUser(String lastUser) {
		this.lastUser = lastUser;
	}
	/**
	 * @return the lastModified
	 */
	public String getLastModified() {
		return lastModified;
	}
	/**
	 * @param lastModified the lastModified to set
	 */
	public void setLastModified(String lastModified) {
		this.lastModified = lastModified;
	}
	/**
	 * @return the status
	 */
	public String getStatus() {
		return status;
	}
	/**
	 * @param status the status to set
	 */
	public void setStatus(String status) {
		this.status = status;
	}

	public String getIdentifier() {
		StringBuffer id = new StringBuffer();
		id.append(srcName).append(DELIM).append(srcSystem);
		id.append(DELIM);
		id.append(trgName).append(DELIM).append(trgSystem);
		id.append(DELIM).append(creationTime);
		return id.toString();
	}
	/**
	 * @return the srcType
	 */
	public String getSrcType() {
		return srcType;
	}
	/**
	 * @param srcType the srcType to set
	 */
	public void setSrcType(String srcType) {
		this.srcType = srcType;
	}
	/**
	 * @return the trgType
	 */
	public String getTrgType() {
		return trgType;
	}
	/**
	 * @param trgType the trgType to set
	 */
	public void setTrgType(String trgType) {
		this.trgType = trgType;
	}
}
