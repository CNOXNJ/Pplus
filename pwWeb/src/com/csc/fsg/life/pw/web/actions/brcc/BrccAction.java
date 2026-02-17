package com.csc.fsg.life.pw.web.actions.brcc;

import java.io.*;
import java.util.HashMap;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.util.BrccConstants;

import com.csc.fsg.life.pw.web.controller.*;

/* Modifications  V-E190, V-E105 */
public class BrccAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();
		String operation = null;
		try {
			BrccHelper brccHelper = new BrccHelper();
			operation = getRequestParam(req, "OPERATION");
			if (operation.equals(BrccConstants.AVLOAD)) {
				String filterValues = brccHelper.processAVRequest(req);
				out.println(filterValues);
			} else if (operation.equals(BrccConstants.BRCCPROCESS)) {
			//	WMABASEIXI-2527
			//	out.setHeaderInfo("Content-Disposition","attachment; filename=\"" + "BRCCReport.doc" + "\";");
				BrccRequestManager brm = new BrccRequestManager(req, 1);
				brm.triggerContinuityCheckProcess();
				out.setContentType("application/msword");
				out.println(getStream());
			}
		} catch (Exception e) {
			
			if (operation.equals(BrccConstants.AVLOAD))
				throw WrapperException.wrap(e);

			StringWriter sw = new StringWriter();
			e.printStackTrace(new PrintWriter(sw));
			out.setContentType("text/html");
			out.println("<HTML>");
			out.println("<HEAD><TITLE>BRCC Information Page</TITLE></HEAD>");
			out.println("<BODY>");
			out
			        .println("<H1 align = center ><font color = green>BRCC Report</font></H1>");
			out.println("<H2><font color = red>");
			out
			        .println("Error Writing Business Continuity Check Report .<BR></font></H2>");
			out.println(sw.toString());
			out.println("</BODY></HTML>");
			sw.close();
		}

	}

	private String getStream() throws Exception {
		String str = "";
		StringBuffer sb = new StringBuffer();
		File file = null;
		BufferedReader bis = null;
		try {

			file = new File(BrccConstants.fileName);
			bis = new BufferedReader(new FileReader(file));

			while ((str = bis.readLine()) != null)
				sb.append(str);
		

		} finally {
			if (bis!=null)
				bis.close();
			if (file != null)
				file.delete();
		}
		return sb.toString();
	}

}
