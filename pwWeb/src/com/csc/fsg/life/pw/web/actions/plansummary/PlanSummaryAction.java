package com.csc.fsg.life.pw.web.actions.plansummary;

import java.io.*;
import java.util.HashMap;



import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.web.actions.importexport.ExportAction;
import com.csc.fsg.life.pw.web.actions.plansummary.rtfwriter.*;
import com.csc.fsg.life.pw.web.controller.*;


/* Modifications: T0103 , V-E190, V-E105 */

public class PlanSummaryAction extends BaseAction {

	/*private static Log _log = PWServerLogManager.getLog(PlanSummaryAction.class
	        .getPackage().getName());*/

	public void process(IRequest reqObj, IResponse res) throws Exception {

		RTFWriter writer = null;
		HashMap req = reqObj.getRequest();

		try {

			// refactor plan key.
			String planCriteriaStream = getRequestParam(req, PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
			String product = new PlanCriteriaTO(new MapStream(planCriteriaStream)).getProductCode();

			if (product == null) {
				throw new Exception("Product Code not Found");
			}

			writer = RTFFactory.getWriter(product);
			writer.setParameters(req);

			if (writer.isPlanFromWIP()) {
				ExportAction.printHTMLMessage("Plan Summary","Selected Plan is in the WIP.<BR>Plan Summary cannot be generated for WIP plans.",res);
			} else {
				writer.generateFile();
				writer.releaseConnection();
				res.setContentType("application/msword");
			//	WMABASEIXI-2527
			//	res.setHeaderInfo("Content-Disposition","attachment; filename=\"" + "PlanSummary.doc" + "\";");
				writer.writeToResponse(res);
			}

		} catch (java.lang.Throwable e) {
			StringWriter sw = new StringWriter();
			e.printStackTrace(new PrintWriter(sw));
			ExportAction.printHTMLMessage("Plan Summary Error",sw.toString(),res);
			sw.close();
		} finally {
			if (writer != null) {
				writer.deleteFile();
			}
		}

	}

}
