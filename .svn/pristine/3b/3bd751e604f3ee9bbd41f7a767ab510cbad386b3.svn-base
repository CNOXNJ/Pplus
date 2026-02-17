package com.csc.fsg.life.pw.web.actions.rcm;

import java.util.HashMap;

import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.actions.rcm.beans.*;

/* Modifications: ENH874 */

// ENH874 - new class to support audit purge
public class AuditPurgeAction extends BaseAction {
	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();
		AuditPurgeBean auditPurgeHelper = null;

		AuditTableFilter auditFilter = (new WIPFilterMaker())
			        .getAuditFilterFromRCMFilterCriteria(req,reqObj.getUser());
		auditPurgeHelper = new AuditPurgeBean(auditFilter);
		int numRows = auditPurgeHelper.purge();
		out.print("" + numRows);
	}

}
