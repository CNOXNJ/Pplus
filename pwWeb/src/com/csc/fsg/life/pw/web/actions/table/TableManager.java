package com.csc.fsg.life.pw.web.actions.table;

import java.util.HashMap;

import com.csc.fsg.life.pw.web.controller.BaseAction;

/**
 * @author smunigun
 */
public class TableManager {

	private TableManager() {
	}

	public static StringBuffer getData(HashMap req, int userAuthority)
	        throws Exception {
		StringBuffer sb = new StringBuffer();
		String filterType = BaseAction.getRequestParam(req, "filter");
		String viewType = BaseAction.getRequestParam(req, "changes");
		ITableManager manager = TableManagerFactory.getTableManager(filterType,
		        viewType);
		sb = manager.getData(req, userAuthority);
		return sb;
	}

}
