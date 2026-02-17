package com.csc.fsg.life.pw.web.actions.rcm;

import java.util.HashMap;

import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.actions.rcm.beans.*;

/* Modifications: ENH874, WMABASEIXI-4717 */

public class AuditInfoAction extends BaseAction {

	// ENH874 - rewrite to support audit paging
	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();
		AuditInfoBean auditInfoHelper = null;
		StringBuffer tableData = null;
		String source = getRequestParam(req, "Source");
		String sortOrder = getRequestParam(req, "SortBy");

		if (source.equals(Constants.AUDIT)) {
			String pagingMode = BaseAction.getRequestParam(req, "PAGING_MODE");
			String pagingKey = BaseAction.getRequestParam(req, "PAGING_KEY");
			String sPageNumber = BaseAction.getRequestParam(req, "PAGE_NUMBER");
			String sNumPages = BaseAction.getRequestParam(req, "NUM_PAGES");
			String sNumRows = BaseAction.getRequestParam(req, "NUM_ROWS");

			AuditTableFilter auditFilter = (new WIPFilterMaker())
			        .getAuditFilterFromRCMFilterCriteria(req,reqObj.getUser());
	        Environment environment = EnvironmentManager.getInstance().getEnvironment(auditFilter.getEnvironment());
		    auditFilter.setPagingSize(environment.getProps().getPagingSize());
			auditFilter.setSortString(sortOrder);
			if (pagingMode != null)
				auditFilter.setPagingMode(pagingMode);

			if (pagingKey != null)
				auditFilter.setKeyForPaging(pagingKey);
			else
				auditFilter.setInitTableOpen(true);
			
			if ( sPageNumber != null )
				auditFilter.setPageNumber(Integer.parseInt(sPageNumber));
			
			if ( sNumPages != null )
				auditFilter.setNumPages(Integer.parseInt(sNumPages));
			
			if ( sNumRows != null )
				auditFilter.setNumRows(Integer.parseInt(sNumRows));

			try {
				auditInfoHelper = new AuditInfoBean(null, null, auditFilter);
				tableData = auditInfoHelper.getAuditDataForView(" ORDER BY " + sortOrder);
				if (tableData != null)
					out.print(tableData.toString());
			} catch (InfoException ex) {
				// WMABASEIXI-4717 - just catch InfoException
				out.print("ERROR" + ex.getMessage());
			}
		} else {
			if ((sortOrder.trim()).length() != 0)
				sortOrder = " order by " + sortOrder;
			WIPTableFilter wipFilter = (new WIPFilterMaker())
			        .getWIPFilterFromRCMFilterCriteria(req);
			auditInfoHelper = new AuditInfoBean(null, null, wipFilter);
			tableData = auditInfoHelper.getErrorDataForView(sortOrder);
			if (tableData != null)
				out.print(tableData.toString());
		}

	}

}
