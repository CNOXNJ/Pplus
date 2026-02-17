package com.csc.fsg.life.pw.web.config;

import java.util.*;

import com.csc.fsg.life.pw.common.DefaultPep;

/**
 * Class PWConfigBean: Configuration bean loaded through Spring Framework
 */
public class PWConfigBean {

	private String clientLogLevel = "INFO";
	private Properties jdkLogProps = null;
	private Map defaultPlan = null;
	private String avmEnvironment = null;
	private String useGzip = "true";
	private String host = null;
	private DefaultPep defaultPep = null;
	private boolean trackConn = false;
	
	
	private static PWConfigBean pwConfigBean = null;
		        
	 private PWConfigBean() {
	 	pwConfigBean = this;
	}

	public static PWConfigBean getInstance() {
		if (pwConfigBean==null)
			pwConfigBean = new PWConfigBean();
		return pwConfigBean;
	}
	
	public String getClientLogLevel() {
		return clientLogLevel;
	}

	public Properties getJdkLogProps() {
		return jdkLogProps;
	}

	public Map getDefaultPlan() {
		return defaultPlan;
	}
	
	public void setClientLogLevel(String string) {
		clientLogLevel = string;
	}

	public void setJdkLogProps(Properties props) {
		jdkLogProps = props;
	}

	public void setDefaultPlan(Map m) {
		defaultPlan = m;
	}


	public String getAvmEnvironment() {
		return avmEnvironment;
	}

	public void setAvmEnvironment(String s) {
		avmEnvironment = s;
	}
	
	public String getUseGzip() {
		return useGzip;
	}

	public void setUseGzip(String useGzip) {
		this.useGzip = useGzip;
	}

	public String getHost() {
		return host;
	}

	public void setHost(String host) {
		this.host = host;
	}

	
	public DefaultPep getDefaultPep() {
		return defaultPep;
	}
	
	public void setDefaultPep(DefaultPep defaultPep) {
		this.defaultPep = defaultPep;
	}
	  
	public boolean isTrackConn() {
		return trackConn;
	}
	public void setTrackConn(boolean trackConn) {
		this.trackConn = trackConn;
	}
}