/*
 * Modifications: Technical Enhancement #T0092
 * Modifications: Technical Enhancement #T0106
 */

package com.csc.fsg.life.xg;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.db.ApplicationConfig;
import com.csc.fsg.life.xg.db.EnvironmentFactory;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

public class LoginServlet extends HttpServlet {

	private static final long serialVersionUID = 3726600315117959949L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG); 

	public void init(ServletConfig config) throws ServletException {
		// Let base class do its thing.
		super.init(config);
		try {
			WebApplicationContext wac = WebApplicationContextUtils.getRequiredWebApplicationContext(getServletContext());
			EnvironmentFactory.setAppContext(wac);
			EnvironmentFactory.setApplicationConfig((ApplicationConfig) wac.getBean("xmlgConfig"));
			String serverDocRoot = config.getServletContext().getRealPath("/");
			EnvironmentInitializer.setServerDocRoot(serverDocRoot);
			EnvironmentInitializer.init(this.getClass().getClassLoader());
		} catch (Throwable e) {
			log.error("", e);
		}
	}
}
