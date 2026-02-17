package com.csc.fsg.life.pw.web.actions;

import java.util.HashMap;

import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.actions.table.*;

public class TableFilterAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();
		String filterType = getRequestParam(req, "filter");
		String viewType = getRequestParam(req, "changes");
		ITableManager tm = TableManagerFactory.getTableManager(filterType,
		        viewType);
		StringBuffer data = tm.getData(req, reqObj.getUser()
		        .getHighestAuthority());
		out.print(data.toString());
	}
}
