package com.csc.fsg.life.pw.web.actions;

import com.csc.fsg.life.pw.web.controller.*;

public class SessionAction extends BaseAction {

	public void process(IRequest request, IResponse out) throws Exception {
		out.print(request.getSession().getSessionID());
	}
}
