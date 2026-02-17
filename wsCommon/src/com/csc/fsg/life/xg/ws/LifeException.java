/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.xg.ws;

import javax.xml.rpc.ServiceException;

import com.csc.fsg.life.biz.exception.WebServiceException;

public class LifeException extends ServiceException {

	private static final long serialVersionUID = 3672132777328271437L;
	private String mapName = "";

	public LifeException(WebServiceException wse) {
		this(wse.getMap(), wse);
	}

	/**
	 * Constructor for LifeException
	 */
	public LifeException(String mapName, Throwable cause) {
		super(cause);
		this.mapName = mapName;
	}

	/**
	 * Constructor for LifeException
	 */
	public LifeException(String mapName) {
		super();
		this.mapName = mapName;
	}

	public String getMap() {
		return mapName;
	}
}
