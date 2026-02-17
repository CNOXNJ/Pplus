package com.csc.fsg.life.xg.api;

/**
 * Respresents the output returned from running a transformation via XML
 * Gateway.
 */
public class XGEngineOutput {

	/** The result obj. */
	private Object resultObj;

	/**
	 * Returns eitehr a DOM document or a list of CopybookData objects.
	 * 
	 * @return the result
	 */
	public Object getResult() {
		return resultObj;
	}

	/**
	 * Sets the result.
	 * 
	 * @param result the result
	 */
	public void setResult(Object result) {
		this.resultObj = result;
	}
}
