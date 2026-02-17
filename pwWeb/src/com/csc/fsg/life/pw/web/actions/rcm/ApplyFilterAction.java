package com.csc.fsg.life.pw.web.actions.rcm;

import java.util.HashMap;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.WIPTableFilter;
import com.csc.fsg.life.pw.web.actions.rcm.beans.*;

public class ApplyFilterAction extends BaseAction {

	private boolean isChangesOnly(HashMap req) throws Exception {
		if ((getRequestParam(req, "changes") != null)
		        && getRequestParam(req, "changes").trim().equals("only")) {
			return true;
		}
		return false;
	}

	private void bindEnvironmentsToSession(IRequest reqObj, String userId)
	        throws Exception {
		HashMap req = reqObj.getRequest();
		String env = getRequestParam(req, "Environment");
		String targetEnv = getRequestParam(req, "targetEnv");
		String envCombination;

		if (targetEnv != null)
			envCombination = env + " - " + targetEnv;
		else
			envCombination = env;

		HttpSessionListener sessionListener = new HttpSessionListener(userId,
		        reqObj.getRemoteAddr());
		reqObj.setAttribute(envCombination, sessionListener,
		        IRequest.SCOPE_SESSION);
	}

	private void unBindEnvironmentsFromSession(IRequest reqObj)
	        throws Exception {
		HashMap req = reqObj.getRequest();
		String env = getRequestParam(req, "Environment");
		String targetEnv = getRequestParam(req, "targetEnv");
		String envCombination;

		if (targetEnv != null)
			envCombination = env + " - " + targetEnv;
		else
			envCombination = env;

		reqObj.removeAttribute(envCombination, 1);
	}

	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();

		try {
//			reqObj.setAttribute("WIP_SCHEMA", DBConnMgr.APPL,
//			        IRequest.SCOPE_SESSION);
			String userId = reqObj.getUser().getUserId().toUpperCase();

			if (!isChangesOnly(req))
				bindEnvironmentsToSession(reqObj, userId);

			String sourceEnvId = getRequestParam(req, "Environment");
			String targetEnvId = getRequestParam(req, "targetEnv");
			String packageName = getRequestParam(req, "Package");
			WIPTableFilter wipFilter = null;

			if (targetEnvId == null)
				wipFilter = (new WIPFilterMaker())
				        .getWIPFilterFromRCMFilterCriteria(req);
			else{
				wipFilter = (new WIPFilterMaker())
				        .getAuditFilterFromRCMFilterCriteria(req,reqObj.getUser());
				sourceEnvId = wipFilter.getEnvironment();
			}

			Environment sourceEnvironment = EnvironmentManager.getInstance().getEnvironment(sourceEnvId);
			Environment targetEnvironment = EnvironmentManager.getInstance().getEnvironment(targetEnvId);
			
			ApplyFilterBean applyFilterHelper = new ApplyFilterBean(
					sourceEnvironment, targetEnvironment, wipFilter);

			if (isChangesOnly(req))
				applyFilterHelper.setChangesOnly(true);

			applyFilterHelper.setCurrentUser(userId);
			applyFilterHelper.setPackageName(packageName);
			applyFilterHelper.printTreeStream(out,reqObj.getUser());

		} catch (Exception e) {
			unBindEnvironmentsFromSession(reqObj);
			throw e;
		}

	}
}
