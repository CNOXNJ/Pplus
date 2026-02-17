/*
 * Modifications: Technical Enhancement #T0106
 */
package com.csc.fsg.life.xg.exceptions;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.logging.*;

import com.csc.fsg.life.common.Constants;
import com.csc.fsg.life.xg.common.log.LogConstants;

/**
 * The Class XGException.
 */
public class XGException extends Exception {

	private static final long serialVersionUID = 2939139416109628795L;
	private transient Log log = LogFactory.getLog(LogConstants.COMMON_LOG);

	private List<ExceptionObject> exceptions = new ArrayList<ExceptionObject>();
	private List<String> messages = new ArrayList<String>();

	/**
	 * Constructor for XGException.
	 */
	public XGException() {

	}

	/**
	 * The Constructor.
	 * 
	 * @param msg the message
	 */
	public XGException(String msg) {

		super(msg);
	}

	/**
	 * @param cause
	 */
	public XGException(Throwable cause) {
		super(cause);
		
	}

	/**
	 * @param message
	 * @param cause
	 */
	public XGException(String message, Throwable cause) {
		super(message, cause);
		
	}


	/**
	 * Adds the exception.
	 * 
	 * @param eo the ExceptionObject
	 */
	public void addException(ExceptionObject eo) {

		exceptions.add(eo);
	}

	/**
	 * Adds the message.
	 * 
	 * @param msg the message
	 */
	public void addMessage(String msg) {

		messages.add(0, msg);
	}

	/**
	 * Gets the full message.
	 * 
	 * @return the full message
	 */
	public String getFullMessage() {

		String indent = "";
		StringBuffer msg = new StringBuffer();
		msg.append(getMessage() + Constants.NEXTLINE);
		for (Iterator<String> msgItt = messages.iterator(); msgItt.hasNext(); indent += "   ") {
			msg.append(indent + msgItt.next() + Constants.NEXTLINE);
		}
		return msg.toString();
	}

	/**
	 * Prints the stack trace.
	 */
	public void printStackTrace() {

		super.printStackTrace();

		ExceptionObject tempEx = null;
		Iterator<ExceptionObject> it = exceptions.iterator();
		log.error("**********ERROR STACK TRACE**********");
		log.error(Constants.NEXTLINE);
		
		String indent = Constants.EMPTY_STRING;
		for (Iterator<String> msgItt = messages.iterator(); msgItt.hasNext(); indent += "   ") {
			log.error(indent + msgItt.next());
		}
		log.error("");

		while (it.hasNext()) {
			tempEx = it.next();
			log.error("MODULE_NAME : " + tempEx.getModuleName());
			log.error("METHOD_NAME : " + tempEx.getMethodName());
			log.error("REASON : " + tempEx.getReason());
			log.error("SEVERITY : " + tempEx.getSeverity());
			Throwable ex = tempEx.getException();
			if (ex != null) {
				log.error("", ex);
			} else {
				log.error("TRACE UNAVAILABLE");
			}
			log.error("________________________________________");
		}
		log.error("**********END OF STACK TRACE**********");
		log.error(Constants.NEXTLINE);
		// exceptions.clear();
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
