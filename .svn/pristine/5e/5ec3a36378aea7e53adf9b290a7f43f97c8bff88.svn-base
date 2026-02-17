/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.clone;


import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.StringTokenizer;
import java.util.TreeMap;
import java.util.Vector;

import com.csc.fsg.life.pw.common.StructureNode;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.WIPProperties;
import com.csc.fsg.life.pw.web.avm.AVKey;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.config.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.StructureTableCache;
import com.csc.fsg.life.pw.web.io.WIPRows;

/* Modifications: ENH761, T0103, T0091,HAVMENH, ENH962 */

/**
 * Class NewCloneHelper
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ClonePlanHelper {

	/**
	 * Constructor NewCloneHelper
	 */

	public ClonePlanHelper() {
	}

	/**
	 * Method loadData
	 * 
	 * @param envSchema
	 * @return
	 * @throws Exception
	 */

	public String loadData(Environment environment, String company, String product)
	        throws Exception {

		StringBuffer sb = null;
		String resultData = null;

		String ioData = getIOData(environment);

		String stateCode = getAllowValues(environment.getId(),company,product,null,PlanCriteriaTO.ISSUE_STATE_NAME); //chck the table name
		String productCode = getAllowValues(environment.getId(),company,null,null,PlanCriteriaTO.PRODUCT_CODE_NAME);

		StringBuffer av = new StringBuffer();
		av.append(PlanCriteriaTO.ISSUE_STATE_NAME).append(Constants.STAB).append(stateCode).append(Constants.SEOL);
		av.append(PlanCriteriaTO.PRODUCT_CODE_NAME).append(Constants.STAB).append(productCode).append(Constants.SEOL);

		String projectNames = getProjectNames(environment);

		sb = new StringBuffer();
		sb.append(projectNames).append(Constants.SEOL);
		sb.append(ioData).append(Constants.SEOL);
		sb.append(av);
		resultData = sb.toString();

		return resultData;
	}

	private String getIOData(Environment environment) throws Exception {

	

		StringBuffer sb = new StringBuffer();
		sb.append(PlanCriteriaTO.LINE_OF_BUSINESS_NAME).append(Constants.STAB);
		sb.append("***").append(Constants.STAB);
		sb.append(vectorToString(environment.getAssistent().getLOBCodes(null)));
		return sb.toString();

	}

	private static String getAllowValues(String envId, String company,
	        String product, String tableName, String fieldName)
	        throws Exception {
	
			AVKey avKey = new AVKey();
			avKey.setEnvironment(envId);
			avKey.setFieldName(fieldName);

			// table is null for state code and product code
			avKey.setKey(true);

			Hashtable<String, String> codeNValues = AVManager.getAllowableValues(avKey);

			if (!codeNValues.isEmpty() && fieldName.equals("PRODUCT_CODE")) {

				Environment environment = EnvironmentManager.getInstance().getEnvironment(envId);
				InstallConfigBean installBean = ProductManager.getInstance().getProduct(environment.getProductSystem()).getInstallBean();
				
				Iterator<String> productCodes = codeNValues.keySet().iterator();
				String productCode = null;
				while (productCodes.hasNext()) {
					productCode = productCodes.next();
					if ((productCode.length() > 0) && !productCode.equals("**")) {
						if (!installBean
						        .isProductInstalled(productCode.substring(0, 1))) {
							productCodes.remove();
						}
					}
				}
			}

		return mapToString(codeNValues);
	}

	private String getProjectNames(Environment environment) throws Exception {

		WIPProperties wipProp = WIPProperties.getInstance();
		StringBuffer sb = new StringBuffer();
		sb.append(PlanCriteriaTO.PROJECT_NAME).append(Constants.STAB);
		sb.append(aListToString(WIPRows.getDistinctItemsFromWIP(environment,
		        wipProp.getProjectName(Constants.PLAN_WIP), false)));
		return sb.toString();
	}

	private static String mapToString(Hashtable<String, String> hash){

		if (hash == null || hash.isEmpty()) {
			return "";
		}

		/** To Sort */
		TreeMap<String, String> map = new TreeMap<String, String>(hash);

		StringBuffer toSend = new StringBuffer();

		Iterator<String> keys = map.keySet().iterator();
		String key = null;
		String value = null;
		String av = null;
		while (keys.hasNext()) {
			// toSend=toSend.append(keys.next().toString().trim()+"\t");

			key = keys.next().toString().trim();
			value = map.get(key);
			// key = convertToHighValue(key);
			av = key + " - " + value;

			if (av.startsWith("*")) {
				toSend = toSend.insert(0, av + "\t");
			} else {
				toSend = toSend.append(av + "\t");
			}

		}
		return toSend.toString();
	}

	private String vectorToString(Vector<String> v) throws Exception {

		StringBuffer toSend = new StringBuffer();
		ListIterator<String> list = v.listIterator();

		if (v.isEmpty()) {
			return "";
		}
		while (list.hasNext()) {
			toSend.append(list.next().toString().trim() + "\t");
		}
		return toSend.toString();
	}

	private String aListToString(ArrayList aList) throws Exception {

		StringBuffer toSend = new StringBuffer();
		ListIterator list = aList.listIterator();

		if (aList.isEmpty()) {
			return "";
		}
		while (list.hasNext()) {
			toSend.append(list.next().toString().trim() + "\t");
		}
		return toSend.toString().toUpperCase();
	}

	/**
	 * Method getTraslatedNames
	 * 
	 * @param treeMap
	 * @return
	 * @throws Exception
	 */

	public String getTraslatedNames(String envId, TreeMap<String, String> treeMap)
	        throws Exception {

		StringBuffer sb = new StringBuffer("");
		String tableId = null;
		String variation = null;
		String planType = null;
		String productPrefix = null;
		String levelInd = null;
		String ddlName = null;
		String translatedName1 = null;
		String translatedName = null;
		// WMA TT SPR# 273
		String parentTable = null;
		StructureTableCache stc = null;

		if (treeMap != null) {
			Iterator<String> names = treeMap.keySet().iterator();
			int i = 0;
			StringTokenizer tokenizer;

			while (names.hasNext()) { // WMA TT SPR# 273
				tokenizer = new StringTokenizer(names.next(), "-");
				parentTable = tokenizer.nextToken();
				levelInd = tokenizer.nextToken();
				ddlName = tokenizer.nextToken();
				tableId = ddlName.substring(1, ddlName.length() - 1);
				variation = tokenizer.nextToken();
				planType = tokenizer.nextToken();
				productPrefix = tokenizer.nextToken();
				if (!(variation.trim().equals(""))) {
					stc = StructureTableCache.getInstance();
					// ENH962 - new params for getNodeTranslation (no envId)
					translatedName1 = stc.getNodeTranslation(
					        productPrefix, planType, tableId, variation,
					        levelInd);
				}

				try {
					translatedName = AVManager.getTableName(envId, ddlName);
				} catch (Exception e) {
					// throw WrapperException.wrap(e);
					translatedName = ddlName;
				}

				if ((i++) == 0) { // WMA TT SPR# 273
					if (translatedName1 != null) {
						sb.append(parentTable + " - " + levelInd + " - "
						        + ddlName + " - " + translatedName1.trim()
						        + " " + translatedName);
					} else {
						sb.append(parentTable + " - " + levelInd + " - "
						        + ddlName + " - " + translatedName);
					}
				} else {
					if (translatedName1 != null) {
						sb.append("\n" + parentTable + " - " + levelInd + " - "
						        + ddlName + " - " + translatedName1.trim()
						        + " " + translatedName);
					} else {
						sb.append("\n" + parentTable + " - " + levelInd + " - "
						        + ddlName + " - " + translatedName);
					}
				}
				translatedName1 = null;
			}
		}
		return sb.toString();
	}

	public TreeMap<String, String> parseTables(String data) throws Exception {

		TreeMap<String, String> tMap = new TreeMap<String, String>();
		String line;
		StringTokenizer tokenizer = new StringTokenizer(data, "\t");

		while (tokenizer.hasMoreTokens()) {
			line = tokenizer.nextToken();
			tMap.put(line, "");
		}
		return tMap;
	}

	/**
	 * Method convertToHighValue
	 * 
	 * @param value
	 * @return
	 */

	// public static String convertToHighValue(String value) {
	// char highValue = (Constants.HIGHVALUES_FROM_MAINFRAME.toCharArray())[0];
	// return value.replace(highValue, '*');
	// }
}
