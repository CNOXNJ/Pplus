/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.xg.ws;

import java.util.Map;

/**
 * @author mgandham
 */
public class XMLGEventConfig {

	private Map<String, XMLGRequestContext> events = null;

	public Map<String, XMLGRequestContext> getEvents() {

		return events;
	}

	public void setEvents(Map<String, XMLGRequestContext> events) {

		this.events = events;
	}
}
