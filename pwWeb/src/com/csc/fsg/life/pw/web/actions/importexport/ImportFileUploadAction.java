package com.csc.fsg.life.pw.web.actions.importexport;

import java.util.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/* Modifications: ENH961 */
// ENH961 - rewritten.  Now simply uploads file and stores info in session.

public class ImportFileUploadAction extends BaseAction {

	private static Log _log = PWServerLogManager.getLog(ImportFileUploadAction.class.getPackage().getName());

	public void process(IRequest reqObj, IResponse res) throws Exception {
		HashMap req = reqObj.getRequest();

		try {

			String schema = getRequestParam(req, "import_source");
			String company = getRequestParam(req, "import_company");
			String productprefix = getRequestParam(req, "product_prefix");
			String tablename = getRequestParam(req, "tablename");
			String subsetname = getRequestParam(req, "subsetname");
			String delim = getRequestParam(req, "delim");
			String importtarget = getRequestParam(req, "import_target");
			String action = getRequestParam(req, "act");
			String dirImp = getRequestParam(req, "dirImp");
			String fileName = getRequestParam(req, "file_name");
			String projectName = getRequestParam(req, "projectname");
			
			reqObj.setAttribute(ImportConstants.ATTR_IMPORT_SCHEMA, schema, IRequest.SCOPE_SESSION);
			reqObj.setAttribute(ImportConstants.ATTR_IMPORT_TARGET, importtarget, IRequest.SCOPE_SESSION);
			reqObj.setAttribute(ImportConstants.ATTR_IMPORT_COMPANY_CODE, company, IRequest.SCOPE_SESSION);
			reqObj.setAttribute(ImportConstants.ATTR_IMPORT_PRODUCT_PREFIX, productprefix, IRequest.SCOPE_SESSION);
			reqObj.setAttribute(ImportConstants.ATTR_IMPORT_FILE, fileName, IRequest.SCOPE_SESSION);
			reqObj.setAttribute(ImportConstants.ATTR_IMPORT_TABLENAME, tablename, IRequest.SCOPE_SESSION);
			reqObj.setAttribute(ImportConstants.ATTR_IMPORT_SUBSETNAME, subsetname, IRequest.SCOPE_SESSION);
			reqObj.setAttribute(ImportConstants.ATTR_IMPORT_DELIM, delim, IRequest.SCOPE_SESSION);
			reqObj.setAttribute(ImportConstants.ATTR_IMPORT_DIRECT, dirImp, IRequest.SCOPE_SESSION);
			reqObj.setAttribute(ImportConstants.ATTR_IMPORT_ACTION, action, IRequest.SCOPE_SESSION);
			reqObj.setAttribute(ImportConstants.ATTR_IMPORT_PROJECT, projectName, IRequest.SCOPE_SESSION);

			res.setRedirectURL(reqObj.getContextPath()+"/jsp/importdone.jsp");

		} catch (Exception e) {
			_log.error("Import error", e);
		}
	}
}
