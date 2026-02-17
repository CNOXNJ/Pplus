package com.csc.fsg.life.webapp.xg.common;

import com.csc.fsg.life.webapp.lib.*;
import javax.servlet.*;
import javax.servlet.http.*;


/**
   This class gets well known URIs for the xg
   application.  Right now they are static, but it is
   expected that in the future these URIs may be
   different for each request (esp in regards to
   Locale support)
**/
public class XGUriLookup implements UriLookup
{
	private HttpServletRequest request;
	private ServletContext     context;

    
	/** Construct a UriLookup object by passing in the context & request.
	 * In jsp this is a matter of passing in the implicit "application"
	 * and "request" objects.
	 *
	 * @param context The "application" context info for this page.
	 * @param request The "request" information that drove us to this page.
	 */
	public XGUriLookup(ServletContext context, HttpServletRequest request)
	{
		this.request = request;
		this.context = context;
	}

	/** Return the base context Uri.  Usually there is no need to use
	 * this directly, but it is provided.
	 *
	 * @return String representing the base context Uri
	 */
	public String getContextUri()
	{
		return "../..";
	}

	/** Return the action Uri.  This is used to trigger a new PP
	 * action.
	 * @return String representing the action Uri
	 */
	public String getActionUri()
	{
		return getContextUri() + "/action";
	}

	/** Return the scripts Uri.  This is used to find the javascript
	 * scripts.
	 * @return String representing the Uri that contains the JS scripts.
	 */
	public String getScriptUri()
	{
		return getContextUri() + "/jsp/scripts";
	}

	/** Return the stylesheet Uri.  This is used to find the stylesheets.
	 * @return String representing the Uri that contains the stylesheets
	 */
	public String getStylesheetUri()
	{
		return getContextUri() + "/html/stylesheet";
	}

	/** Return the image Uri.  This is used to find images.
	 * @return String representing the Uri that contains the images.
	 */
	public String getImageUri()
	{
		return getContextUri() + "/images";
	}
}
