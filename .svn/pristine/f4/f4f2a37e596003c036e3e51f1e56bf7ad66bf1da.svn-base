/**
 * 
 */
package com.csc.fsg.life.webapp.pplus.producer;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.collections.map.HashedMap;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.context.MessageSource;


/**
 * @author COGLO9
 *
 */
public class LicenseIndicatorUtility {
	private String propertyFileLoc="/tomcatconfigs/pplusfiles/PPLUS/licensing.properties";
	private Properties prop=null;
	final Log log = LogFactory.getLog(LicenseIndicatorUtility.class);
	
	public Properties getProp() {
		return prop;
	}
	public void setProp(Properties prop) {
		this.prop = prop;
	}
	public LicenseIndicatorUtility() {
		FileInputStream fis=null;
		
		try {
			fis=new FileInputStream(propertyFileLoc);
			prop=new Properties();
			prop.load(fis);
			System.out.println("loaded property file :"+prop);
		} catch (FileNotFoundException e) {
			log.error(e);
		} catch (IOException e) {
			log.error(e);
		}
		
	}

	public boolean getPropertySwitch(){
		return Boolean.parseBoolean(prop.getProperty("readSwitch"));
	}
	
	public String getLicenseIndicator(String errorCode){
		String licIndicator=null;
		licIndicator=prop.getProperty(errorCode);
		return licIndicator;
	}
	
}
