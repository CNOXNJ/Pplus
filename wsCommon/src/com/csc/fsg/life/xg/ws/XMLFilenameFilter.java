/*
 * Modifications: Technical Enhancement #T0092
 */
package com.csc.fsg.life.xg.ws;

import java.io.File;
import java.io.FilenameFilter;

/**
 
 * This class is being used by TestClient.java and UnitTestClient.java
 * Filter to XML files. 
 */
public class XMLFilenameFilter implements FilenameFilter {

	/**
	 * Constructor for XMLFilenameFilter.
	 */
	public XMLFilenameFilter() {
		super();
	}

	/**
	 * @see java.io.FilenameFilter#accept(File, String)
	 * Filter to XML files. 
	 */
	public boolean accept(File dir, String name) {
		String nameLC = name.toLowerCase();
		if (nameLC.endsWith(".xml"))
			return true;
		return false;
	}
	
	

}
