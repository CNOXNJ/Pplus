package com.csc.fsg.life.pw.web.actions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;

import com.csc.fsg.life.pw.common.PolicyConstants;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.stream.ListStream;
import com.csc.fsg.life.pw.web.controller.BaseAction;
import com.csc.fsg.life.pw.web.controller.IRequest;
import com.csc.fsg.life.pw.web.controller.IResponse;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.TableDescriptor;

/* Modifications: T0091, WMABASEIXI-4699 */
// WMABASEIXI-4699 - check update authority

/**
 * 
 * Respond to client with list of available tables.
 * This is environment and product prefix dependent.
 * If requested, provide only subset tables.
 *
 */
// V1 SPR 44
public class ListTablesAction extends BaseAction {

	public void process(IRequest reqObj, IResponse out) throws Exception {
		HashMap req = reqObj.getRequest();
		String envId = BaseAction.getRequestParam(req, "environment");
		String company = BaseAction.getRequestParam(req, "company");
		String productPrefix = BaseAction.getRequestParam(req, "productPrefix");
		String subsetTables = BaseAction.getRequestParam(req, "subsetTables");
		
		List<String> tableDDLNames = new ArrayList<String>();

	
		Hashtable<String, TableDescriptor> tbD = EnvironmentManager.getInstance().getEnvironment(envId).getTableDescMgr()
				.getTableDescriptors();

		Iterator<TableDescriptor> iterator = tbD.values().iterator();
		String ddlName = null;

		while (iterator.hasNext()) {
			TableDescriptor td = iterator.next();
			if ( reqObj.getUser().isPermitted(envId, company, td.getTableId(), PolicyConstants.UPDATE) ) {
				ddlName = td.getDDLName();
				String prodPrefix = SpecialHandling.getInstance().getProductPrefix(ddlName);
				if (prodPrefix==null || prodPrefix.equals(productPrefix) || prodPrefix.equals("C") ) {
					if ( subsetTables != null && subsetTables.equals("true") ) {
						if ( SpecialHandling.getInstance().isPlanRelatedSubsetTable(ddlName) )
							tableDDLNames.add(ddlName);
					} else {
						tableDDLNames.add(ddlName);
					}
				}
			}
		}
	

		Collections.sort(tableDDLNames);
		ListStream ls = new ListStream(tableDDLNames);
		out.print(ls.toStream());
	}

}
