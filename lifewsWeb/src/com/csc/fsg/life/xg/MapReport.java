package com.csc.fsg.life.xg;

import java.io.Writer;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.*;
import javax.xml.transform.stream.StreamSource;

import org.apache.commons.logging.*;
import org.w3c.dom.Document;

import com.csc.fsg.life.tools.xml.XmlWriter;
import com.csc.fsg.life.xg.common.log.LogConstants;

public class MapReport extends HttpServlet {

	private static final long serialVersionUID = -3532285761483953802L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	private static Transformer transformer = null;

	public void init(ServletConfig config) {
		try {
			// Build the XSL transformer (done once for a stylesheet).
			String xsl = "com/csc/fsg/life/xg/map.xsl";
			TransformerFactory tFactory = TransformerFactory.newInstance();
			ClassLoader cl = getClass().getClassLoader();
			java.net.URL url = cl.getResource(xsl);
			xsl = url.getFile();
			transformer = tFactory.newTransformer(new StreamSource(xsl));
		} catch (Exception e) {
			log.error("Error initializing XSL Transformer.", e);
		}
	}

	/**
	 * The servlet container calls this method for each request received. There
	 * should be no need to override this.
	 * 
	 * @param request Request
	 * @param response Response
	 */
	public void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException {
		try {
			// Get the map name and export the map to XML
			String map = request.getParameter("map");
			log.info("Reporting on map: '" + map + "'");
			MapExporter tool = new MapExporter(map);
			Document doc = tool.export();

			// Transform to an HTML report.
			DOMSource source = new DOMSource(doc);
			DOMResult result = new DOMResult();
			transformer.transform(source, result);

			// Write the report to the response.
			XmlWriter writer = new XmlWriter((Document) result.getNode());
			StringBuffer sb = new StringBuffer();
			writer.printDOM(result.getNode(), sb);
			Writer out = response.getWriter();
			out.write(sb.toString());
		} catch (Throwable e) {
			log.error("Exception in Map Report", e);
			throw new ServletException(e);
		}
	}
}
