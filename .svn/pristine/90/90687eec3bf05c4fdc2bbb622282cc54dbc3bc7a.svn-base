package com.csc.fsg.life.pw.web.actions.rcm;

import java.util.HashMap;

import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.WIPTableFilter;
import com.csc.fsg.life.pw.web.actions.rcm.beans.*;

public class ExcludeAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();

		WIPFilterMaker filterMaker = new WIPFilterMaker();
		WIPTableFilter filter = filterMaker.getWIPFilter(req);
		String sourceEnvId = getRequestParam(req, "Environment");
		String targetEnvId = getRequestParam(req, "TargetEnv");
		String rowIndices = getRequestParam(req, "RowIndex");
		String requester = getRequestParam(req, "ROWFLAG");
		String operation = getRequestParam(req, "OPERATION");

		
		Environment sourceEnvironment = EnvironmentManager.getInstance().getEnvironment(sourceEnvId);
		Environment targetEnvironment = EnvironmentManager.getInstance().getEnvironment(targetEnvId);
		
		ExcludeBean excludeHelper = new ExcludeBean(sourceEnvironment, targetEnvironment,
		        filter);

		String view = getRequestParam(req, "changes");
		if ((view != null) && view.trim().equals("only"))
			excludeHelper.setChangesOnly(true);

		excludeHelper.setOperationOnWIP(operation);
		excludeHelper.setRequester(requester);
		excludeHelper.setSelectedRowIndices(rowIndices);

		out.print(excludeHelper.exclude());

	}
}
