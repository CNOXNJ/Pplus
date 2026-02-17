package com.csc.fsg.life.pw.web.actions.rcm;

import java.util.HashMap;

import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.WIPTableFilter;
import com.csc.fsg.life.pw.web.actions.rcm.beans.*;

public class UnLockRowsAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();

		WIPFilterMaker filterMaker = new WIPFilterMaker();
		WIPTableFilter wipFilter = filterMaker.getWIPFilter(req);

		String sourceEnvId = getRequestParam(req, "Environment");
		String targetEnvId = getRequestParam(req, "TargetEnv");
		String userName = reqObj.getUser().getUserId();

		Environment sourceEnvironment = EnvironmentManager.getInstance().getEnvironment(sourceEnvId);
		Environment targetEnvironment = EnvironmentManager.getInstance().getEnvironment(targetEnvId);
		
		UnLockRowsBean unlockHelper = new UnLockRowsBean(sourceEnvironment,
				targetEnvironment, wipFilter);
		unlockHelper.setCurrentUser(userName);
		unlockHelper.unLockRows();

		String envCombination;
		if ((targetEnvId != null)
		        && (!(sourceEnvId.trim().equals(targetEnvId.trim()))))
			envCombination = sourceEnvId + " - " + targetEnvId;
		else
			envCombination = sourceEnvId;

		HttpSessionListener listener = (HttpSessionListener) reqObj
		        .getAttribute(envCombination, IRequest.SCOPE_SESSION);
		if (listener != null)
			listener.setUnLockRequest(true);

		out.println("success");
	}
}
