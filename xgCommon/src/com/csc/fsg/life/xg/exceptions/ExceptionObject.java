package com.csc.fsg.life.xg.exceptions;

import com.csc.fsg.life.common.Constants;

/**
 * ExceptionObject.
 * 
 * @author Muralidhar R Gandham
 */

public class ExceptionObject {

	private String moduleName;
	private Throwable exception;
	private String methodName;
	private String reason;
	private int severity;

	/**
	 * Default constructor.
	 */
	public ExceptionObject() {

	}

	/**
	 * Returns moduleName.
	 * 
	 * @return String
	 */
	public String getModuleName() {

		return moduleName;
	}

	/**
	 * Sets moduleName where error occured.
	 * 
	 * @param modName Module Name.
	 */
	public void setModuleName(String modName) {

		this.moduleName = modName;
	}

	/**
	 * Returns exception.
	 * 
	 * @return String
	 */
	public Throwable getException() {

		return exception;
	}

	/**
	 * Sets exception.
	 * 
	 * @param throwable a String value.
	 */
	public void setException(Throwable throwable) {

		this.exception = throwable;
	}

	/**
	 * Returns methodName.
	 * 
	 * @return String
	 */
	public String getMethodName() {

		return methodName;
	}

	/**
	 * Sets methodName.
	 * 
	 * @param methodNam a String value.
	 */
	public void setMethodName(String methodNam) {

		this.methodName = methodNam;
	}

	/**
	 * Returns reason.
	 * 
	 * @return String
	 */
	public String getReason() {

		return reason;
	}

	/**
	 * Sets reason.
	 * 
	 * @param exReason Exception reason.
	 */
	public void setReason(String exReason) {

		this.reason = exReason;
	}

	/**
	 * Returns severity.
	 * 
	 * @return int
	 */
	public int getSeverity() {

		return severity;
	}

	/**
	 * Sets severity.
	 * 
	 * @param exSeverity Severity of the exception.
	 */
	public void setSeverity(int exSeverity) {

		this.severity = exSeverity;
	}

	/**
	 * Forms the string containing values of member variables in the Bean.
	 * 
	 * @return String containing member variable values.
	 */
	public String toString() {

		StringBuffer sb = new StringBuffer();
		sb.append("Member variables value for ").append(this.getClass().getName());
		sb.append(" - Begin");
		sb.append(Constants.NEXTLINE);
		sb.append("moduleName = " + moduleName);
		sb.append(Constants.NEXTLINE);
		sb.append("exception = " + exception);
		sb.append(Constants.NEXTLINE);
		sb.append("methodName = " + methodName);
		sb.append("reason = " + reason);
		sb.append(Constants.NEXTLINE);
		sb.append("severity = " + severity);
		sb.append(Constants.NEXTLINE);
		sb.append("Member variables value for " + this.getClass().getName());
		sb.append(" - End");

		return sb.toString();
	}
}
