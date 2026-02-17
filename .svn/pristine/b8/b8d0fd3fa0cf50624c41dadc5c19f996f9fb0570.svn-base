/*
 * Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg.treemodels.copybook;

import java.io.IOException;
import java.io.Serializable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.convert.*;
import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.treemodels.*;

/**
 * The Class CopyBook.
 */
public class CopyBook implements Serializable, ITreeModelUserObject {

	private static final long serialVersionUID = 2436487317147308297L;
	private transient Log log = LogFactory.getLog(LogConstants.COMMON_LOG);
	
	private String id = null;
	private String name = null;
	private String userDefinedName = null;
	private String system = null;
	private String description = null;
	private boolean ascii = false;
	private transient Converter converter;

	private int occurenceIndex = -1;

	/**
	 * Instantiates a new copy book.
	 */
	public CopyBook() {
		super();
		// DEFAULT Converter
		converter = new CICSConverter();
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	public String toString() {
		return name + "-" + system;
	}

	/**
	 * Gets the description.
	 * 
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Gets the identifier.
	 * 
	 * @return the identifier
	 */
	public String getIdentifier() {
		if( id == null )
			return name+"-"+system;
		return id;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.csc.fsg.life.xg.treemodels.ITreeModelUserObject#getName()
	 */
	public String getName() {
		return name;
	}

	/**
	 * Gets the system.
	 * 
	 * @return the system
	 */
	public String getSystem() {
		return system;
	}

	/**
	 * Sets the description.
	 * 
	 * @param description the new description
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * Sets the identifier.
	 * 
	 * @param id the new identifier
	 */
	public void setIdentifier(String id) {
		this.id = id;
	}

	/**
	 * Sets the name.
	 * 
	 * @param name the new name
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * Sets the system.
	 * 
	 * @param system the new system
	 */
	public void setSystem(String system) {
		this.system = system;
	}

	/**
	 * Checks if is ascii.
	 * 
	 * @return true, if is ascii
	 */
	public boolean isAscii() {
		return ascii;
	}

	/**
	 * Sets the ascii.
	 * 
	 * @param ascii the new ascii
	 */
	public void setAscii(boolean ascii) {
		this.ascii = ascii;
	}

	/**
	 * Gets the user defined name.
	 * 
	 * @return the user defined name
	 */
	public String getUserDefinedName() {
		return userDefinedName;
	}

	/**
	 * Sets the user defined name.
	 * 
	 * @param userDefinedName the new user defined name
	 */
	public void setUserDefinedName(String userDefinedName) {
		this.userDefinedName = userDefinedName;
	}

	/**
	 * Gets the occurence index.
	 * 
	 * @return the occurence index
	 */
	public int getOccurenceIndex() {
		return occurenceIndex;
	}

	/**
	 * Sets the occurence index.
	 * 
	 * @param occurenceIndex the new occurence index
	 */
	public void setOccurenceIndex(int occurenceIndex) {
		this.occurenceIndex = occurenceIndex;
	}

	/**
	 * Gets the converter.
	 * 
	 * @return the converter
	 */
	public Converter getConverter() {
		return converter;
	}

	/**
	 * Sets the converter.
	 * 
	 * @param converter the new converter
	 */
	public void setConverter(Converter converter) {
		if (converter != null) {
			log.info("DEFAULT Converter updated to :" + converter.getClass());
			this.converter = converter;
		} else
			log.info("NO VALUE SPECIFIED FOR CONVERTER... USING DEFAULT CicsConverter ");
	}
	
	/**
	 * Reads object. Method gets called automatically by JVM when the object
	 * gets deserialized.
	 * 
	 * @param in the in
	 * 
	 * @throws IOException Signals that an I/O exception has occurred.
	 * @throws ClassNotFoundException the class not found exception
	 */
	private void readObject(java.io.ObjectInputStream in) throws IOException,
			ClassNotFoundException {

		in.defaultReadObject();
		log = LogFactory.getLog(LogConstants.COMMON_LOG);
	}
}
