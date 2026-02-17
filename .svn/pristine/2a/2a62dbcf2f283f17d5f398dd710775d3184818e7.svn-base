package com.csc.fsg.life.pw.web.actions;

import java.util.*;

import com.csc.fsg.life.pw.common.util.WIPProperties;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.WIPRows;

public class ProjectsAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();
		String envId = BaseAction.getRequestParam(req, "environment");
		WIPProperties wipProps = WIPProperties.getInstance();
		
		Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
		ArrayList<String> al = WIPRows.getDistinctItemsFromWIP(environment, wipProps
		        .getProjectName(), false);
		Collections.sort(al);
		StringBuffer toSend = new StringBuffer(2048);
		toSend.append("PROJECTS\n");
		for ( String project : al ) {
			toSend.append(project);
			toSend.append("\n");
		}
		out.print(toSend.toString());
	}

}
