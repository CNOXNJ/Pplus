/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.xg.ws;

import javax.xml.rpc.ServiceException;

public class RequestMapException extends ServiceException {

	private static final long serialVersionUID = -4398797695710848522L;
	private String mapName = "";

	/**
	 * Constructor for RequestMapException
	 */
	public RequestMapException(String mapName, Throwable cause) {
		super(cause);
		this.mapName = mapName;
	}

	/**
	 * Constructor for RequestMapException
	 */
	public RequestMapException(String mapName) {
		super();
		this.mapName = mapName;
	}

	public String getMap() {
		return mapName;
	}
}
