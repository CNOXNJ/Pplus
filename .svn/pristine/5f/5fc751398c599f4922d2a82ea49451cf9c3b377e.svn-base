package com.csc.fsg.life.xg.common;

import java.io.Serializable;

/**
 * This class maintains user specific data.
 */
public class UserData implements Serializable {

	private static final long serialVersionUID = -1545066767617125011L;

	/** The Constant UPDATE. */
	public static final String UPDATE = "UPDATE";

	/** The Constant INQUIRY. */
	public static final String INQUIRY = "INQUIRY";

	private String username = null;
	private String environment = null;
	private String userRole = null;

	/**
	 * Instantiates a new user data.
	 * 
	 * @param username the username
	 * @param environment the environment
	 * @param userRole the user role
	 */
	public UserData(String username, String environment, String userRole) {
		this.username = username;
		this.environment = environment;
		this.userRole = userRole;
	}

	/**
	 * Gets the username.
	 * 
	 * @return the username
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * Gets the environment.
	 * 
	 * @return the environment
	 */
	public String getEnvironment() {
		return environment;
	}

	/**
	 * Sets the username.
	 * 
	 * @param username the new username
	 */
	public void setUsername(String username) {
		this.username = username;
	}

	/**
	 * Sets the environment.
	 * 
	 * @param environment the new environment
	 */
	public void setEnvironment(String environment) {
		this.environment = environment;
	}

	/**
	 * Gets the user role.
	 * 
	 * @return the userRole
	 */
	public String getUserRole() {
		return userRole;
	}

	/**
	 * Sets the user role.
	 * 
	 * @param userRole the userRole to set
	 */
	public void setUserRole(String userRole) {
		this.userRole = userRole;
	}

	/**
	 * Checks for update auth.
	 * 
	 * @return the updateAuth
	 */
	public boolean hasUpdateAuth() {
		return userRole.equalsIgnoreCase(UPDATE);
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	public String toString() {

		final String INDENT = ", ";
		StringBuffer retValue = new StringBuffer();
		retValue.append("UserData [ ");
		retValue.append(super.toString()).append(INDENT);
		retValue.append("environment = ").append(this.environment).append(INDENT);
		retValue.append("username = ").append(this.username).append(INDENT);
		retValue.append("userRole = ").append(this.userRole);
		retValue.append(" ]");
		return retValue.toString();
	}
}
