package com.csc.fsg.life.webapp.filter;

import java.io.*;

import javax.servlet.*;
import javax.servlet.http.*;

import org.apache.commons.fileupload.servlet.*;
import org.apache.myfaces.webapp.filter.*;

/* Modifications: ENH907 */

/**
 * This class provides logic blocking processing of multipart requests, i.e.
 * requests where the http content type header starts with the string
 * <code>multipart/</code>. This is required to resolve conflict between
 * RichFaces' implementation of the file upload logic supporting the
 * &lt;rich:fileUpload&gt; tag with that used by MyFaces custom extensions' tag
 * &lt;t:inputFileUpload&gt;.
 * <p>
 * The documented filter configuration for applications using both Tomahawk and
 * RichFaces frameworks, and which need to utilize &lt;rich:fileUpload&gt;, is
 * to set up the RichFaces filter first, followed by MyFaces Extensions filter.
 * Such setup indeed makes &lt;rich:fileUpload&gt; work, however at the same
 * time it breaks the &lt;rich:suggestionbox&gt; tag (at least in version 3.3).
 * <p>
 * This problem is resolved by extending the standard MyFaces extension filter
 * and providing additional step, which prevents the filter from processing any
 * requests involving file uploads. Of course, this renders the Tomahawk file
 * upload unusable, but at the same time allows RichFaces upload work with other
 * Tomahawk tags.
 * <p>
 * This customized filter must be used only for Faces Servlet-bound requests.
 * The requests mapped to MyFaces Extensions resources must still be retrieved
 * using the original filter class and mapping, because of check for hard-coded
 * class name in
 * <code>org.apache.myfaces.shared_tomahawk.webapp.webxml.WebXml</code>, in
 * method <code>public List getFacesExtensionsFilterMappings()</code>.
 * <p>
 * Here is the required filter configuration, as should be declared in web.xml:
 * 
 * <pre>
 * &lt;filter&gt;
 * 	&lt;filter-name&gt;customExtensionsFilter&lt;/filter-name&gt;
 * 	&lt;filter-class&gt;com.csc.fsg.life.webapp.filter.CustomExtensionsFilter&lt;/filter-class&gt;
 * &lt;/filter&gt;
 * &lt;filter-mapping&gt;
 * 	&lt;filter-name&gt;customExtensionsFilter&lt;/filter-name&gt;
 * 	&lt;servlet-name&gt;Faces Servlet&lt;/servlet-name&gt;
 * &lt;/filter-mapping&gt;
 * 
 * &lt;filter&gt;
 * 	&lt;display-name&gt;RichFaces Filter&lt;/display-name&gt;
 * 	&lt;filter-name&gt;richfacesFilter&lt;/filter-name&gt;
 * 	&lt;filter-class&gt;org.ajax4jsf.Filter&lt;/filter-class&gt;
 * 	&lt;init-param&gt;
 *              ...
 * 	&lt;/init-param&gt;
 * 	&lt;init-param&gt;
 *              ...
 * 	&lt;/init-param&gt;
 * &lt;/filter&gt;
 * &lt;filter-mapping&gt;
 * 	&lt;filter-name&gt;richfacesFilter&lt;/filter-name&gt;
 * 	&lt;servlet-name&gt;Faces Servlet&lt;/servlet-name&gt;
 * 	&lt;dispatcher&gt;REQUEST&lt;/dispatcher&gt;
 * 	&lt;dispatcher&gt;FORWARD&lt;/dispatcher&gt;
 * 	&lt;dispatcher&gt;INCLUDE&lt;/dispatcher&gt;
 * 	&lt;dispatcher&gt;ERROR&lt;/dispatcher&gt;
 * &lt;/filter-mapping&gt;
 * 
 * &lt;filter&gt;
 * 	&lt;filter-name&gt;extensionsFilter&lt;/filter-name&gt;
 * 	&lt;filter-class&gt;org.apache.myfaces.webapp.filter.ExtensionsFilter&lt;/filter-class&gt;
 * &lt;/filter&gt;
 * &lt;filter-mapping&gt;
 * 	&lt;filter-name&gt;extensionsFilter&lt;/filter-name&gt;
 * 	&lt;url-pattern&gt;/faces/myFacesExtensionResource/*&lt;/url-pattern&gt;
 * &lt;/filter-mapping&gt;
 * </pre>
 */
public class CustomExtensionsFilter
	extends ExtensionsFilter
{
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
		throws IOException, ServletException
	{
		if (ServletFileUpload.isMultipartContent((HttpServletRequest) request))
		{
			chain.doFilter(request, response);
			return;
		}

		super.doFilter(request, response, chain);
	}
}
