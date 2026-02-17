package com.csc.fsg.life.webapp.lib;

/**
 * This class gets well known URIs for the underlying application.
 **/
public interface UriLookup {

	/**
	 * Return the base context Uri. Usually there is no need to use this
	 * directly, but it is provided.
	 * 
	 * @return String representing the base context Uri
	 */
	public String getContextUri();

	/**
	 * Return the action Uri. This is used to trigger a new OTA action.
	 * 
	 * @return String representing the action Uri
	 */
	public String getActionUri();

	/**
	 * Return the scripts Uri. This is used to find the javascript scripts.
	 * 
	 * @return String representing the Uri that contains the JS scripts.
	 */
	public String getScriptUri();

	/**
	 * Return the stylesheet Uri. This is used to find the stylesheets.
	 * 
	 * @return String representing the Uri that contains the stylesheets
	 */
	public String getStylesheetUri();

	/**
	 * Return the image Uri. This is used to find images.
	 * 
	 * @return String representing the Uri that contains the images.
	 */
	public String getImageUri();
}
