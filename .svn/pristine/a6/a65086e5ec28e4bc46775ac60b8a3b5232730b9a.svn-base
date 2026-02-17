package com.csc.fsg.life.xg;

import java.io.IOException;
import java.util.*;

import javax.servlet.*;
import javax.servlet.http.*;

import org.apache.commons.logging.*;
import org.w3c.dom.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.engine.utils.DatabaseCache;
import com.csc.fsg.life.xg.serverutils.MapsUtil;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;
import com.csc.fsg.life.xg.servlet.translation.TranslationHelper;

public class MapManager extends HttpServlet {

	private static final long serialVersionUID = 4401684643029723246L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	public void init(ServletConfig config) {
	}

	/**
	 * The servlet container calls this method for each request received. There
	 * should be no need to override this.
	 * 
	 * @param request Request
	 * @param response Response
	 */
	public void service(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		//Check to see if request was to clear for the Translation
		String clearCacheTranslation = request.getParameter("clearTranslation");
		if ((clearCacheTranslation != null) && (clearCacheTranslation.trim().length() > 0)) {
			TranslationHelper.clearTranslation();
		}
		
		// First check to see if a request to clear a map was sent.
		String mapToClear = request.getParameter("clear");
		if ((mapToClear != null) && (mapToClear.trim().length() > 0)) {
			DatabaseCache.removeMapFromCache(mapToClear);
		}

		Set<String> labelList = new TreeSet<String>();
		try {
			NodeList allMaps = MapsUtil.getInstance(EnvironmentInitializer.getMapperEnv().getEnvKey()).getMapNodes();
			for (int i = 0; i < allMaps.getLength(); i++) {
				Element mapNode = (Element) allMaps.item(i);
				labelList.add(mapNode.getAttribute("name"));
			}
		} catch (Exception e) {
			log.error("Exception while processing the Map Manager", e);
			throw new ServletException(e);
		}

		request.setAttribute("maps", labelList);

		// Get the cached maps.
		Set<String> cachedMaps = DatabaseCache.getMapLabelsFromCache();
		request.setAttribute("cached_maps", cachedMaps);

		// Forward to the JSP page.
		String path = "/maps.jsp";
		RequestDispatcher dispatcher = request.getRequestDispatcher(path);
		if (dispatcher == null) {
			response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Path not found: "
					+ path);
		} else {
			dispatcher.forward(request, response);
		}
	}
}
