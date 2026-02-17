package com.csc.fsg.life.webapp.pplus.webservice;

import java.util.Map;
import java.util.TreeMap;

/**
 * This class holds the application specific options;
 * Options can be changed and added as it is configured via Spring
 *
 */
public class CyberLifeConfigBean {
	
	private boolean WSEnabled;
	private String endpoint;
	private String inputXML;
	private Map compCodes = new TreeMap();
	
	public String getEndpoint() {
		return endpoint;
	}
	public void setEndpoint(String endpoint) {
		this.endpoint = endpoint;
	}
	public String getInputXML() {
		return inputXML;
	}
	public void setInputXML(String inputXML) {
		this.inputXML = inputXML;
	}
	public boolean isWSEnabled() {
		return WSEnabled;
	}
	public void setWSEnabled(boolean WSEnabled) {
		this.WSEnabled = WSEnabled;
	}	
	public Map getCompCodes() {
		return compCodes;
	}
	public void setCompCodes(Map compCodes) {
		this.compCodes = compCodes;
	}	
	public String getCompCode(String key)
	{
		return (String)compCodes.get(key);
	}
}