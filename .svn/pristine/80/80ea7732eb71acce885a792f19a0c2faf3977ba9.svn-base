package com.csc.fsg.life.xg.exceptions;

/**
 * The Class XGExceptionBuilder.
 */
public class XGExceptionBuilder {

	/**
	 * Constructor for XGExceptionBuilder.
	 */
	public XGExceptionBuilder() {

		super();
	}

	/**
	 * Builds the XG exception.
	 * 
	 * @param th the Throwable
	 * @param modName the mod name
	 * @param methodName the method name
	 * @param reason the reason
	 * @param severity the severity
	 * 
	 * @return the XG exception
	 */
	public static XGException buildXGException(Throwable th, String modName,
	        String methodName, String reason, int severity) {

		ExceptionObject eo = new ExceptionObject();
		XGException xgException = new XGException();

		if (!(th instanceof XGException)) {
			eo.setException(th);
		}
		eo.setModuleName(modName);
		eo.setMethodName(methodName);
		eo.setReason(reason);
		eo.setSeverity(severity);
		xgException.addException(eo);
		return xgException;
	}
}
