package com.csc.fsg.life.pw.web.actions;

import java.util.*;
import java.util.Map.Entry;

import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.web.actions.wizards.WizardUtils;
import com.csc.fsg.life.pw.web.controller.*;
import com.csc.fsg.life.pw.web.io.EntireTableFilterContext;

/* Modifications: T0091,T0120 */

public final class EntireTableAction extends BaseAction {

	private String sendCompanyCodes(
	        EntireTableFilterContext entireTableFilterContext,User user, String env) throws Exception {

		StringBuffer sb = new StringBuffer();

		Hashtable companyCodesAndNames = WizardUtils.getCompaniesWithViewAuthority(entireTableFilterContext.get_companyCodesAndNames(), user, env);
		
		
		Iterator iterator = (new TreeMap<String, String>(companyCodesAndNames)).entrySet().iterator();
		Entry entry;
		String company_code = null;
		String company_name = null;

		for (;iterator.hasNext();) {
			entry = (Entry) iterator.next();
			company_code = (String) entry.getKey();
			company_name = (String) (String) entry.getValue();
			sb.append(company_code + "-" + company_name);
			sb.append("\t");
			sb.append(company_code);
			sb.append("\n");
		}

		return sb.toString();
	}

	private String sendStream(EntireTableFilterContext entireTableFilterContext)
	        throws Exception {

		StringBuffer sb = new StringBuffer();

		sb.setLength(0);
		return entireTableFilterContext.toStreamETC();
	}

	private String sendTableDDLNames(
	        EntireTableFilterContext entireTableFilterContext) throws Exception {

		StringBuffer sb = new StringBuffer();
		sb.setLength(0);

		TreeMap<String, String> tables = new TreeMap<String, String>(entireTableFilterContext
		        .get_tableDDLNames());
		Iterator<String> keys = tables.keySet().iterator();
		String key = null;

		for (; keys.hasNext();) {
			key = keys.next();
			sb.append(key + "-" + tables.get(key));
			sb.append("\t");
			sb.append(key);
			sb.append("\n");
		}
		return sb.toString();
	}

	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();

		EntireTableFilterContext entireTableFilterContext = new EntireTableFilterContext(
		        reqObj);
		String environment[] = getRequestParams(req, "environment");
		String company[] = getRequestParams(req, "company");
		String table = getRequestParam(req, "table");

		if ((environment != null) && (company != null) && (table != null))
			out.print(sendStream(entireTableFilterContext));
		else if ((environment != null) && (company != null))
			out.print(sendTableDDLNames(entireTableFilterContext));
		else if (environment != null)
			out.print(sendCompanyCodes(entireTableFilterContext,reqObj.getUser(),environment[0]));

	}

}
