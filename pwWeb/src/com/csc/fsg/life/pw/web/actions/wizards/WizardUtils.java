
package com.csc.fsg.life.pw.web.actions.wizards;

import java.util.*;

import com.csc.fsg.life.pw.common.PolicyConstants;
import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.web.avm.*;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.*;


/* Modifications: T0091, HAVMENH,T0120 */

public class WizardUtils {

	public static Hashtable<String, String> getCompaniesWithTableUpdatable(Hashtable<String, String>allCompanies,User user,String env,String tableId){
		Hashtable<String, String> updatableCompanies = getCompaniesWithUpdateAuthority(allCompanies, user, env);
		Hashtable<String, String> filteredCompanies = new Hashtable<String, String>();
		for (Map.Entry<String, String> entry : updatableCompanies.entrySet()) {
			if (user.isPermitted(env, entry.getKey(),tableId,PolicyConstants.UPDATE))
				filteredCompanies.put(entry.getKey(), entry.getValue());			
		}
		return filteredCompanies;
	}
	
	public static Hashtable<String, String> getCompaniesWithViewAuthority(Hashtable<String, String>allCompanies,User user,String env){
		return filterCompaniesByAuthoriyt(allCompanies, user, env, PolicyConstants.VIEW);
	}
	
	public static Hashtable<String, String> getCompaniesWithUpdateAuthority(Hashtable<String, String>allCompanies,User user,String env){
		Hashtable<String, String> viewCompanies = getCompaniesWithViewAuthority(allCompanies, user, env);
		return filterCompaniesByAuthoriyt(viewCompanies, user, env, PolicyConstants.UPDATE);
	}
	
	private static Hashtable<String, String> filterCompaniesByAuthoriyt(Hashtable<String, String>allCompanies,User user,String env,String action){
		Hashtable<String, String> filteredCompanies = new Hashtable<String, String>();
		for (Map.Entry<String, String> entry : allCompanies.entrySet()) {
			if (user.isPermitted(env, entry.getKey(),action))
					filteredCompanies.put(entry.getKey(), entry.getValue());			
		}
		return filteredCompanies;
	}
	
	public static String getHelpURL(String environment,String fieldName, String tableName) {
		return getHelpURL(environment,fieldName, tableName, "");
	}

	private static String getHelpURL(String environment,String fieldName, String tableName,
	        String productPrefix) {
		TableDescriptorManager tdm = EnvironmentManager.getInstance().getEnvironment(environment).getTableDescMgr();
		String id = TableDescriptorManager.getTableId(tableName);
		TableDescriptor td = tdm.getTableDescriptor(id);
		Vector<ColumnDescriptor> cds = td.getColumnDescriptors();
		for (int i = 0; i < cds.size(); i++) {
			ColumnDescriptor cd = cds.get(i);
			if (cd.getDbColumnName().equals(fieldName))
				return cd.getHelpURL(environment);
		}

		return null;
	}

	public static Hashtable<String, String> getAVList(String environment, String company,
	        String product, String table, String field) throws Exception {
	

		AVKey key = new AVKey(environment, company, product, table, null, field);
		
		if (table != null) 
		{
			TableDescriptorManager tdm = EnvironmentManager.getInstance().getEnvironment(environment).getTableDescMgr();
			String tableId = TableDescriptorManager.getTableId(table);
			ColumnDescriptor cd = tdm.getTableDescriptor(tableId).getColumnDescriptor(field);
			if (cd != null)
				key.setKey(cd.isKey());
		} else {
			key.setKey(true); // For product codes
		}

		return AVManager.getAllowableValues(key);
	

	}

}
