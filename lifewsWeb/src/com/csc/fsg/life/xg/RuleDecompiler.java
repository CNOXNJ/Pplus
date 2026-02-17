package com.csc.fsg.life.xg;

import java.io.*;

import javax.servlet.http.*;

import org.apache.commons.logging.*;

import com.csc.fsg.life.xg.common.log.LogConstants;
import com.csc.fsg.life.xg.serverutils.FileUtil;
import com.csc.fsg.life.xg.servlet.EnvironmentInitializer;

public class RuleDecompiler extends HttpServlet {

	private static final long serialVersionUID = -6343041068069204883L;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);

	/**
	 * The servlet container calls this method for each request received. There
	 * should be no need to override this.
	 * 
	 * @param request Request
	 * @param response Response
	 */
	public void service(HttpServletRequest request, HttpServletResponse response) {

		BufferedReader out = null;
		try {
			// Get the rule/func class name.
			String rule = request.getParameter("rule");
			log.info("Reporting on rule/function: '" + rule + "'");

			String[] cmd = new String[3];

			cmd[0] = EnvironmentInitializer.getMapperEnv().getXmlgDir()
					+ "jad.exe";
			cmd[1] = "-p";
			cmd[2] = EnvironmentInitializer.getMapperEnv().getSrcFunctionsDir()
					+ rule + ".class";

			Process proc = Runtime.getRuntime().exec(cmd);
			out = new BufferedReader(new InputStreamReader(
					proc.getInputStream()));
			StringBuffer buf = new StringBuffer(1024);
			String line = out.readLine();
			while (line != null) {
				buf.append(line);
				buf.append("\n");
				line = out.readLine();
			}

			Writer servlet_out = response.getWriter();
			servlet_out.write("<pre>");
			servlet_out.write(buf.toString());
			servlet_out.write("</pre>");
		} catch (Exception e) {
			log.error("", e);
		} finally {
			try {
				FileUtil.safeClose(out);
			} catch (IOException e) {
				log.error("Exception closing the IO", e);
			}
		}
	}
}
