/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.clone;

import com.csc.fsg.life.pw.web.avm.*;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.HighValueHandler;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;

import java.util.*;
import java.util.Map.Entry;

/* Modifications: T0103, T0091 */

/**
 * Class CloneAssistent
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CloneWizardFilterAssistent {

	
	private Environment environment = null;
	
	public CloneWizardFilterAssistent(Environment environment){
		this.environment = environment;
	}

	private Hashtable<String, String> convertHighValues(String[] planKeyArray) {
		Hashtable<String, String> planKeyHash = new Hashtable<String, String>();
		String key;
		for (String element : planKeyArray) {
			key = element;
			if (HighValueHandler.isAllAsterisks(key))
				planKeyHash.put(key, "HIGHVALUES");
			else
				planKeyHash.put(key, key);
		}
		return planKeyHash;
	}

	private Hashtable<String, String> convertHighValues(Hashtable<String, String> planKeyHashTmp) {
		Hashtable<String, String> planKeyHash = new Hashtable<String, String>();
		Iterator iterator = planKeyHashTmp.entrySet().iterator();
		Entry entry;
		String key;
		for (;iterator.hasNext();) {
		    entry = (Entry) iterator.next();
		    key = (String) entry.getKey();
			if (HighValueHandler.isAllAsterisks(key.trim()))
				planKeyHash.put(key.trim(), "HIGHVALUES");
			else
				planKeyHash.put(key, (String) entry.getValue());
		}
		return planKeyHash;
	}

	public String formatToKeyNamePairs(TreeMap<String, String> planKeyTree) {
		StringBuffer sb = new StringBuffer();
		Iterator iterator = planKeyTree.entrySet().iterator();
		Entry entry;
		String key;
		String value;
		for (;iterator.hasNext();) {
		    entry = (Entry) iterator.next();
		    key = (String) entry.getKey();
		    value = (String) entry.getValue();
		    if (value == null)
		    	value = key;
			sb.append(key + "-" + value + "\t" + key + "\n");
		}
		return sb.toString();
	}

	private String formatToNamesOnly(TreeMap<String, String> planKeyTree) {
		StringBuffer sb = new StringBuffer();
		Iterator iterator = planKeyTree.entrySet().iterator();
		Entry entry;
		for (;iterator.hasNext();) {
		    entry = (Entry) iterator.next();
			sb.append((String) entry.getValue() + "\t" + (String) entry.getKey() + "\n");
		}
		return sb.toString();
	}
	
	public String getCompanyCodes(PlanCriteriaTO planCriteria) throws Exception {
		Hashtable<String, String> planKeyHashTmp = environment.getAssistent().getCompanyCodesAndNames();
		ArrayList planKeyList = new FilterPlanTable(environment).getNextPlanKey(planCriteria);
		
		Hashtable<String, String> planKeyHash = new Hashtable<String, String>();
		String key;
		String name;
		for (int i = 0; i < planKeyList.size(); i++) {
			key = (String) planKeyList.get(i);
			name = planKeyHashTmp.get(key);
			planKeyHash.put(key, name);
		}
		return formatToKeyNamePairs(new TreeMap<String, String>(planKeyHash));
	}

	public Hashtable<String, String>  getCompanyCodesNew(PlanCriteriaTO planCriteria) throws Exception {
		Hashtable<String, String> planKeyHashTmp = environment.getAssistent().getCompanyCodesAndNames();
		Object[] planKeyList = planKeyHashTmp.keySet().toArray();
		
		Hashtable<String, String> planKeyHash = new Hashtable<String, String>();
		String key;
		String name;
		for (Object element : planKeyList) {
			key = (String) element;
			name = planKeyHashTmp.get(key);
			planKeyHash.put(key, name);
		}
		return planKeyHash;
		//return this.formatToKeyNamePairs(new TreeMap<String, String>(planKeyHash));
	}
	
	public String getProductCodes(PlanCriteriaTO planCriteria) throws Exception {
		ArrayList planKeyListTmp = new FilterPlanTable(environment).getNextPlanKey(planCriteria);

		ArrayList<String> planKeyList = new ArrayList<String>();
		String productCode, productPrefix, productSuffix;
		String planType = planCriteria.getPlanType();
		for (int i = 0; i < planKeyListTmp.size(); i++) {
			productCode = (String) planKeyListTmp.get(i);
			productPrefix = productCode.substring(0, 1);
			productSuffix = productCode.substring(1, 2);
			if (planType.equals("B")) {
				if (productPrefix.equals("A") 
					|| productPrefix.equals("U")
					|| productPrefix.equals("T")) {
					if (!productSuffix.equals("*")) {
						planKeyList.add(productCode);
					}
				}
			} else if (planType.equals("R")) {
				if (productPrefix.equals("T")) {
					if (!productSuffix.equals("*")) {
						planKeyList.add(productCode);
					}
				} else if (productPrefix.equals("U")) {
					planKeyList.add(productCode);
				}
			} else if (planType.equals("W")) {
				if ( productPrefix.equals("A") && !productSuffix.equals("*") ) {
					planKeyList.add(productCode);
				}
			}
		}
		Hashtable<String, String> planKeyHash = AVUtils.getProductNames(environment.getId(),planCriteria.getCompanyCode(),planKeyList);
	
		return formatToKeyNamePairs(new TreeMap<String, String>(planKeyHash));
	}	

	public String getPlanCodes(PlanCriteriaTO planCriteria) throws Exception {
		String[] planKeyArray = WizUtils.asStringArray(
				new FilterPlanTable(environment).getNextPlanKey(planCriteria));
		return formatToKeyNamePairs(new TreeMap<String, String>(convertHighValues(planKeyArray)));
	}	
	
	public String getClientIds(PlanCriteriaTO planCriteria) throws Exception {
		String[] planKeyArray = WizUtils.asStringArray(
				new FilterPlanTable(environment).getNextPlanKey(planCriteria));
		return formatToKeyNamePairs(new TreeMap<String, String>(convertHighValues(planKeyArray)));
	}

	public String getAssetAccounts(PlanCriteriaTO planCriteria) throws Exception {
		String[] planKeyArray = WizUtils.asStringArray(
				new FilterPlanTable(environment).getNextPlanKey(planCriteria));
		return formatToKeyNamePairs(new TreeMap<String, String>(convertHighValues(planKeyArray)));
	}

	public String getIssueStates(PlanCriteriaTO planCriteria) throws Exception {
		String[] planKeyArray = WizUtils.asStringArray(
				new FilterPlanTable(environment).getNextPlanKey(planCriteria));
		
		Hashtable<String, String> planKeyHash = AVUtils.getIssueStateNames(environment.getId(),planCriteria.getCompanyCode(),planCriteria.getProductCode(),"T000X",planKeyArray);
		
		return formatToKeyNamePairs(new TreeMap<String, String>(convertHighValues(planKeyHash)));
	}

	public String getLinesOfBusiness(PlanCriteriaTO planCriteria) throws Exception {
		environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
		Hashtable<String, String> planKeyHashTmp = environment.getAssistent().getLOBCodesAndNames(null);
		String[] planKeyArray = WizUtils.asStringArray(
				new FilterPlanTable(environment).getNextPlanKey(planCriteria));

		Hashtable<String, String> planKeyHash = new Hashtable<String, String>();
		String key;
		String name;
		for (String element : planKeyArray) {
			key = element;
			if (HighValueHandler.isAllAsterisks(key))
				name = "HIGHVALUES";
			else if ( planKeyHashTmp.containsKey(key) )
				name = planKeyHashTmp.get(key);
			else
				name = key;
			planKeyHash.put(key, name);
		}
		
		return formatToKeyNamePairs(new TreeMap<String, String>(planKeyHash));
	}

	public String getEffectiveDates(PlanCriteriaTO planCriteria) throws Exception {
		String[] planKeyArray = WizUtils.asStringArray(
				new FilterPlanTable(environment).getNextPlanKey(planCriteria));
		
		Hashtable<String, String> planKeyHash = new Hashtable<String, String>();
		String key;
		for (String element : planKeyArray) {
			key = element;
			planKeyHash.put(key, key);
		}
		return this.formatToNamesOnly(new TreeMap<String, String>(planKeyHash));
	}

	public String getCount(PlanCriteriaTO planCriteria) throws Exception {
		planCriteria.setViewChanges(true);
		ArrayList<Object> rows = new PlanTableStream(planCriteria).mergePlanTable();
		
		if (rows != null) {
			return "" + rows.size();
		} else {
			return "0";
		}
	}

	// refactor plan key.
	/*
	public String sendCompanyCodes(String environment, String planType)
	        throws Exception {

		StringBuffer _sb = new StringBuffer();
		Hashtable companyCodesAndNames = environment.getAssistent().getCompanyCodesAndNames();
		ArrayList companyCodes = (new FilterPlanTable(environment))
		        .getCompaniesForPlanType(planType);
		String company_code = "";
		String company_name = "";

		for (int i = 0; i < companyCodes.size(); i++) {
			company_code = (String) companyCodes.get(i);
			if (!companyCodesAndNames.containsKey(company_code))
				continue;
			company_name = (String) companyCodesAndNames.get(company_code);
			_sb.append(company_code.trim() + "-" + company_name);
			_sb.append(Constants.STAB);
			_sb.append(company_code.trim());
			_sb.append(Constants.SEOL);
		}
		return _sb.toString();
	}

	public String sendNewCompanyCodes(String planType)
	        throws Exception {

		StringBuffer _sb = new StringBuffer();
		TreeMap companyCodesAndNames = new TreeMap(environment.getAssistent().getCompanyCodesAndNames());
		
		Iterator companyCodes = companyCodesAndNames.keySet().iterator();
		String company_code = "";
		String company_name = "";

		while(companyCodes.hasNext()) {
			company_code = (String) companyCodes.next();
			company_name = (String) companyCodesAndNames.get(company_code);
			_sb.append(company_code.trim() + "-" + company_name);
			_sb.append(Constants.STAB);
			_sb.append(company_code.trim());
			_sb.append(Constants.SEOL);
		}
		return _sb.toString();
	}

	public String sendProductCodes(String planType,
	        String company) throws Exception {

		StringBuffer _sb = new StringBuffer();
		// EnvironmentAgent ea =
		// EnvironmentManager.getInstance().getEnvironmentAgentGivenSchemaName(environment);
		ArrayList productsForPlanType = new FilterPlanTable(environment)
		        .getProductsForPlanType(company, planType);

		Hashtable productCodesAndNames = filterProductCodesAndGetNames(
		         company, productsForPlanType, planType);
		TreeMap tMap = new TreeMap(productCodesAndNames);
		Iterator keys = tMap.keySet().iterator();

		String key = "";

		for (; keys.hasNext(); _sb.append(Constants.SEOL)) {
			key = (String) keys.next();
			_sb.append(key.trim() + "-" + ((String) tMap.get(key)).trim());
			_sb.append(Constants.STAB);
			_sb.append(key.trim());
		}

		return _sb.toString();
	}

	private Hashtable filterProductCodesAndGetNames(
	        String company, ArrayList productCodes, String planType) {
		String productPrefix = null;
		String productSuffix = null;
		ArrayList summaryProductCodes = new ArrayList();

		for (int i = 0; i < productCodes.size(); i++) {

			productPrefix = ((String) productCodes.get(i)).substring(0, 1);
			productSuffix = ((String) productCodes.get(i)).substring(1, 2);

			// if (productSuffix.equals(Constants.HIGHVALUES_FROM_MAINFRAME))
			// productSuffix = "*";

			if (planType.trim().equalsIgnoreCase("B")) {
				if (productPrefix.equalsIgnoreCase("A")
				        || productPrefix.equalsIgnoreCase("U")
				        || productPrefix.equalsIgnoreCase("T")) {
					if (!productSuffix.equals("*")) {
						summaryProductCodes.add(productPrefix + productSuffix);
					}
				}
			} else if (planType.trim().equalsIgnoreCase("R")) {
				if (productPrefix.equalsIgnoreCase("T")) {
					if (!productSuffix.equals("*")) {
						summaryProductCodes.add(productPrefix + productSuffix);
					}
				} else if (productPrefix.equalsIgnoreCase("U")) {
					summaryProductCodes.add(productPrefix + productSuffix);
				}
			} else if (planType.trim().equalsIgnoreCase("W")) {
				if (productPrefix.equalsIgnoreCase("A")
				        && !productSuffix.equals("*")) {
					summaryProductCodes.add(productPrefix + productSuffix);
				}
			}
		}

		return AVUtils.getProductNames(environment.getId(), company, summaryProductCodes);

	}

	public String sendPlanCodes( String planType,
	        String company, String product) throws Exception {

		StringBuffer _sb = new StringBuffer();
		Hashtable planCodesAndNames = convertPlanCodes(WizUtils
		        .asStringArray((new FilterPlanTable(environment))
		                .getPlanCodesForPlanType(company, product.substring(0,
		                        1), product.substring(1, 2), planType)));
		TreeMap tMap = new TreeMap(planCodesAndNames);
		Iterator keys = tMap.keySet().iterator();
		String key = "";

		for (; keys.hasNext(); _sb.append(Constants.SEOL)) {
			key = (String) keys.next();
			_sb.append(key.trim() + "-" + ((String) tMap.get(key)).trim());
			_sb.append(Constants.STAB);
			_sb.append(key.trim());
		}
		return _sb.toString();
	}

	private Hashtable convertPlanCodes(String[] planCodes) {

		Hashtable convertedPlanCodesWithNames = new Hashtable();
		String key = null;

		for (int i = 0; i < planCodes.length; i++) {
			key = planCodes[i];
			// if (key.startsWith(Constants.HIGHVALUES_1_BYTE)) {
			if (HighValueHandler.isAllAsterisks(key)) {
				// key = key.replace(Constants.HIGHVALUES_1_BYTE.charAt(0),
				// '*');
				convertedPlanCodesWithNames.put(key, "HIGHVALUES");
			} else {
				convertedPlanCodesWithNames.put(key, key);
			}
		}
		return convertedPlanCodesWithNames;
	}

	public String sendIssueStates(String planType,
	        String company, String product, String plancode) throws Exception {

		StringBuffer _sb = new StringBuffer();

		String[] issueStates = WizUtils.asStringArray((new FilterPlanTable(
		        environment)).getIssueStatesForPlanType(company, product
		        .substring(0, 1), product.substring(1, 2), plancode, planType));

		Hashtable issueStatesAndNames = AVUtils.getIssueStateNames(environment.getId(),
		        company, product, "T000X", issueStates);
		TreeMap tMap = new TreeMap(issueStatesAndNames);
		Iterator keys = tMap.keySet().iterator();
		String key = "";

		for (; keys.hasNext(); _sb.append(Constants.SEOL)) {
			key = (String) keys.next();

			if (key.trim().equals("*"))
				_sb.append(key.trim() + "-" + "HIGHVALUES");
			else
				_sb.append(key.trim() + "-" + ((String) tMap.get(key)).trim());

			_sb.append(Constants.STAB);
			_sb.append(key.trim());
		}
		return _sb.toString();
	}


	public String sendLOBs( String planType, String company,
	        String product, String plancode, String issueState)
	        throws Exception {

		StringBuffer _sb = new StringBuffer();
		Hashtable lob = new Hashtable();

		lob = convertLOB(WizUtils.asStringArray((new FilterPlanTable(
		        environment)).getLobForPlanType(company, product
		        .substring(0, 1), product.substring(1, 2), plancode,
		        issueState, planType)));
		TreeMap tMap = new TreeMap(lob);
		Iterator keys = tMap.keySet().iterator();
		String key = "";

		for (; keys.hasNext(); _sb.append(Constants.SEOL)) {
			key = (String) keys.next();
			_sb.append(key.trim() + "-" + ((String) tMap.get(key)).trim());
			_sb.append(Constants.STAB);
			_sb.append(key);
		}
		return _sb.toString();
	}

	private Hashtable convertLOB(String[] lob)
	        throws Exception {

		Hashtable allLobCodesAndNames = environment.getAssistent()
		        .getLOBCodesAndNames(null);
		Hashtable convertedLobAndNames = new Hashtable();
		String key = null;

		for (int i = 0; i < lob.length; i++) {
			key = lob[i];
			// if (key.startsWith(Constants.HIGHVALUES_1_BYTE)) {
			if (HighValueHandler.isAllAsterisks(key)) {
				// key = key.replace(Constants.HIGHVALUES_1_BYTE.charAt(0),
				// '*');
				convertedLobAndNames.put(key, "HIGHVALUES");
			} else {
				String name = (String) allLobCodesAndNames.get(key);

				if (name == null) {
					name = key;
				}

				convertedLobAndNames.put(key, name);
			}
		}
		return convertedLobAndNames;
	}

	public String sendEffectiveDates( String planType,
	        String company, String product, String plancode, String issuestate,
	        String lob) throws Exception {

		StringBuffer _sb = new StringBuffer();
		String planEffectiveDate[] = WizUtils
		        .asStringArray((new FilterPlanTable(environment))
		                .getEffectiveDatesForPlanType(company, product
		                        .substring(0, 1), product.substring(1, 2),
		                        plancode, issuestate, lob, planType));

		for (int i = 0; i < planEffectiveDate.length; i++) {
			_sb.append(planEffectiveDate[i].trim());
			_sb.append(Constants.STAB);
			_sb.append(planEffectiveDate[i].trim());
			_sb.append(Constants.SEOL);
		}
		return _sb.toString();
	}

	public String getCount(String planType, String company,
	        String product, String plancode, String issuestate, String lob,
	        String effDate) throws Exception {

		PlanRow planRow = (PlanRow) (new RowManager(environment.getId()))
		        .getBlankRow("000");

		planRow.setCompanyCode(company);
		planRow.setProductPrefix(product.substring(0, 1));
		// planRow.setProductSuffix(getHighValue(product.substring(1, 2)));
		planRow.setProductSuffix(product.substring(1, 2));
		planRow.setPlanCode(plancode);
		// planRow.setIssueState(getHighValue(issuestate));
		// planRow.setLineOfBusiness(getHighValue(lob));
		planRow.setIssueState(issuestate);
		planRow.setLineOfBusiness(lob);
		planRow.setEffectiveDate(effDate);
		planRow.setPlanType(planType);
		PlanTableStream pts = new PlanTableStream(environment);
		ArrayList vector = pts.getPlanTableRowsWithMerging(planRow
		        .getPlanKey(Constants.SPIPE));

		if (vector != null) {
			return "" + vector.size();
		} else {
			return "0";
		}
	}

	
	*/
}
