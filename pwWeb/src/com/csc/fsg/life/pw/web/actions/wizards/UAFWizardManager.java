/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.wizards;

import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.wizards.WizardConstants;
import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.stream.ListStream;
import com.csc.fsg.life.pw.common.stream.T010XStream;
import com.csc.fsg.life.pw.common.stream.Table010XRow;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;

import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

import java.util.*;
import java.io.*;

import com.csc.fsg.life.pw.common.util.*;

import org.apache.commons.logging.Log;

/* Modifications: T0103, T0091, WMABASEIXI-3501,T0120 */

/**
 * Class UAFWizardManager: Server-side for the Update Available Funds Wizard.
 */

public class UAFWizardManager implements WizardManager {

	private static Log _log = PWServerLogManager.getLog(UAFWizardManager.class
	        .getPackage().getName());

	private Environment environment;

	private String company;

	private User user;

	private String projectName;

	private static final String AF_TABLE_ID = "010";

	public static String buildWIPDescriptor(String envSchema, String company,
	        String subset, String project, String userId) {
		StringBuffer sb = new StringBuffer();
		sb.append(envSchema + "\t");
		sb.append(company + "\t");
		sb.append(subset + "\t"); // subset name - not applicable for common
		// tables
		sb.append(project + "\t");
		sb.append(userId + "\n");
		return sb.toString();
	}

	public  String buildTableDescriptor(String tableId) {
		int nbrCols;
		String ddlName;
		TableDescriptor td = environment.getTableDescMgr()
		        .getTableDescriptor(tableId);
		nbrCols = td.getNumberOfColumns();
		ddlName = td.getDDLName();
		StringBuffer sb = new StringBuffer();
		sb.append("0\t");
		sb.append(nbrCols + "\t");
		sb.append(ddlName + "\t");
		sb.append(tableId + "\n");
		return sb.toString();
	}

	/**
	 * Constructor UAFWizardManager
	 */

	public UAFWizardManager() {
	}

	
	/**
	 * Method getProjectName
	 * 
	 * @return
	 */

	public String getProjectName() {
		return projectName;
	}

	
	/**
	 * Returns the company.
	 * 
	 * @return String
	 */
	public String getCompany() {
		return company;
	}

	/**
	 * Method getUserId
	 * 
	 * @return
	 */

	public User getUser() {
		return user;
	}

	/**
	 * Method setParam
	 * 
	 * @param projectName
	 * @param userId
	 * @param envSchema
	 */

	public void setParam(String projectName, User user, Environment environment,
	        String activeCompany) {

		this.company = activeCompany;
		this.projectName = projectName;
		this.user = user;
		this.environment = environment;
	}

	private HashMap getParameters(String parameterStream) {
		HashMap parameters = new HashMap();
		parameterStream = parameterStream.replaceFirst("\\{", "").replaceFirst("\\}", "");
		StringTokenizer tokenizer = new StringTokenizer(parameterStream, ",");
		String[] hashMapEntry;
		while (tokenizer.hasMoreTokens()) {
			hashMapEntry = tokenizer.nextToken().split("=");
			parameters.put(hashMapEntry[0].trim(), hashMapEntry[1].trim());
		}
		return parameters;
	}

	public String getData(String field, String parameterStream) {
		// refactor plan key.
		HashMap parameters = this.getParameters(parameterStream);
		PlanCriteriaTO planCriteria = null;
		String planCriteriaStream = (String) parameters.get(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY);
		if (planCriteriaStream != null) {
			planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
		}
		else {
			return WizardConstants.ERROR + "\nNull Parameter";
		}
		String toSend = null;

		try {
			if (field.equals(PlanCriteriaTO.PROJECT_NAME_KEY)) {
				toSend = getProjectNames();
			} else if (field.equals(PlanCriteriaTO.COMPANY_CODE_KEY)) {
				toSend = getCompanyCodes(planCriteria);
			} else if (field.equals(PlanCriteriaTO.PRODUCT_CODE_KEY)) {
				toSend = getProductCodes(planCriteria);
			} else if (field.equals(PlanCriteriaTO.PLAN_CODE_KEY)) {
				toSend = getPlanCodes(planCriteria);
			} else if (field.equals(PlanCriteriaTO.ISSUE_STATE_KEY)) {
				toSend = getIssueStates(planCriteria);
			} else if (field.equals(PlanCriteriaTO.LINE_OF_BUSINESS_KEY)) {
				toSend = getLinesOfBusiness(planCriteria);
			} else if (field.equals(PlanCriteriaTO.EFFECTIVE_DATE_KEY)) {
				toSend = getEffectiveDates(planCriteria);
			} else if (field.equals(WizardConstants.STATCO_FIELD)) {
				toSend = getStatutoryCodes(planCriteria);
			} else if (field.equals(WizardConstants.MEMCODE_FIELD)) {
				toSend = getMemoCodes(planCriteria);
			} else if (field.equals(WizardConstants.ALLLOBS_FIELD)) {
				toSend = getAllLinesOfBusiness(planCriteria);
			} else if (field.equals(WizardConstants.AVMSTATE_FIELD)) {
				toSend = getStateCodes(planCriteria);
			} else if (field.equals(WizardConstants.ALLFUNDS_FIELD)) {
				toSend = getAllFunds(planCriteria);
			} else if (field.equals(WizardConstants.SUBSET_FIELD)) {
				toSend = getSubsets(planCriteria);
			} else if (field.equals(WizardConstants.AVAILFUND_FIELD)) {
				toSend = getAvailableFunds(planCriteria, parameters);
			} else {
				toSend = WizardConstants.ERROR + "\nInvalid Request Field ("
				        + field + ")";
			}
		} catch (Exception ecp) {
			toSend = WizardConstants.ERROR + "\nException while getting data: "
			        + ecp.getMessage();
		}
		return toSend;
	}

	/**
	 * Method loadData
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String loadData() throws EmptyDataException {

		String toSend = "";
		return toSend;
	}

	public String getCompanyCodes(PlanCriteriaTO planCriteria) throws EmptyDataException {
		String planKeyStream = "";
		try {
			Hashtable<String, String> planKeyHash = new WizardAssistant(environment).getCompanyCodes(planCriteria);
			planKeyHash = WizardUtils.getCompaniesWithTableUpdatable(planKeyHash, user, environment.getId(), "009");
			planKeyStream =  new MapStream(planKeyHash).toStream();
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}

	public String getProductCodes(PlanCriteriaTO planCriteria) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getProductCodes(planCriteria);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}

	public String getPlanCodes(PlanCriteriaTO planCriteria) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getPlanCodes(planCriteria);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}

	
	public String getIssueStates(PlanCriteriaTO planCriteria) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getIssueStates(planCriteria);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}
	
	public String getLinesOfBusiness(PlanCriteriaTO planCriteria) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getLinesOfBusiness(planCriteria);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}
	
	public String getEffectiveDates(PlanCriteriaTO planCriteria) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getEffectiveDates(planCriteria);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}

	public String getStatutoryCodes(PlanCriteriaTO planCriteria) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getStatutoryCodes(planCriteria);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}

	public String getMemoCodes(PlanCriteriaTO planCriteria) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getMemoCodes(planCriteria);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}

	public String getAllLinesOfBusiness(PlanCriteriaTO planCriteria) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getAllLinesOfBusiness(planCriteria);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}
	
	public String getStateCodes(PlanCriteriaTO planCriteria) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getStateCodes(planCriteria);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}
	
	public String getAllFunds(PlanCriteriaTO planCriteria) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getAllFunds(planCriteria);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}
	
	public String getSubsets(PlanCriteriaTO planCriteria) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getSubsets(planCriteria);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}

	public String getAvailableFunds(PlanCriteriaTO planCriteria, HashMap parameters) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getAvailableFunds(planCriteria, parameters);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}

	/**
	 * Method getProjectNames
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String getProjectNames() throws EmptyDataException {

		String wipData = "";

		try {
			ArrayList<String> items = WIPRows.getDistinctItemsFromWIP(environment,
			        WIPProperties.getInstance().getProjectName(), false);
			ListStream ls = new ListStream(items);
			wipData = ls.toStream();
		} catch (java.lang.Throwable ivjExc) {
			throw new EmptyDataException(ivjExc.getMessage());
		}

		return wipData;
	}


	/**
	 * Method saveToWip
	 * 
	 * @param appData
	 * @return
	 * @throws InvalidDataException
	 */

	public String saveToWip(String appData) throws InvalidDataException {

		if (appData == null) {
			_log.debug("NO DATA FROM APPLET");
			return WizardConstants.ERROR + "\nNO DATA FROM APPLET";
		}

		if (_log.isDebugEnabled()) {
			_log.debug("The Data Posted from Applet is " + appData);
		}

		company = appData.substring(0, appData.indexOf('\t'));
		
		String tabDes = buildTableDescriptor(AF_TABLE_ID);
		String wipDes = buildWIPDescriptor(environment.getId(), getCompany(), null,
		        getProjectName(), user.getUserId());

		// send * to WIP
		// appData = Utils.replaceWCAsterisks(appData);

		T010XStream stream = new T010XStream();
		stream.fromStream(appData);
		List afRows = stream.getRows();

		ArrayList<String> wipRows = buildAFRows(afRows);
		String toSend = doSave(tabDes, wipDes, wipRows); // save the alloc
		// model rows

		return toSend;
	}

	private ArrayList<String> buildAFRows(List afRows) {
		ArrayList<String> wipRows = new ArrayList<String>();
		Iterator it = afRows.iterator();
		int rownum = 1;
		while (it.hasNext()) {
			String srow = buildAFRow((Table010XRow) (it.next()), rownum++);
			wipRows.add(srow);
		}
		return wipRows;
	}

	private String buildAFRow(Table010XRow row, int rownum) {
		StringBuffer sb = new StringBuffer();

		sb.append(Constants.TABLE_ATTR_INSERT).append(Constants.STAB);
		sb.append(Constants.INSERT_OPERATION).append(Constants.STAB);
		sb.append(rownum).append(Constants.STAB);
		sb.append(row.getProductPrefix()).append(Constants.STAB);
		sb.append(row.getCompanyCode()).append(Constants.STAB);
		sb.append(row.getProductPrefix()).append(Constants.STAB);
		sb.append(row.getTableSubset()).append(Constants.STAB);
		sb.append(row.getStatutoryCode()).append(Constants.STAB);
		sb.append(row.getStateCode()).append(Constants.STAB);
		sb.append(row.getLob()).append(Constants.STAB);
		sb.append(row.getEffectiveDate()).append(Constants.STAB);
		sb.append(row.getMemoCode()).append(Constants.STAB);
		sb.append(row.getFundNumber()).append(Constants.STAB);
		sb.append(row.getTerminationDate()).append(Constants.STAB);
		sb.append("11111111111").append(Constants.SEOL); // changed column
		// indicators

		return sb.toString();
	}

	private String doSave(String tabDes, String wipDes, ArrayList<String> rows) {

		String res;
		String ddlname = tabDes.substring(tabDes.indexOf(Constants.STAB, 3),
		        tabDes.lastIndexOf(Constants.STAB));
		WIPRows wipRows = null;
		BufferedReader bfr = null;

		try {
			bfr = new BufferedReader(new StringReader(tabDes + wipDes
			        + convertToStream(rows)));
			wipRows = new WIPRows(bfr);
			// WMABASEIXI-3501 - use saveToWIP instead of saveToWIPAsBatch to get server-side edits
			res = wipRows.saveToWIP();
			StringBuffer sb = new StringBuffer();
			boolean isError = new ConvertToString().parseResults(res, sb);
			if ( isError ) {
				res = sb.toString();
			} else {
				res = "Success\n";
			}
		} catch (Exception e) {
			res = e.getMessage();
		} finally {
			try {
				if (bfr != null) {
					bfr.close();
				}
				if (wipRows != null) {
					WIPRows.destroy(wipRows);
				}
			} catch (Exception ignore) {
				handleException(ignore);
			}
		}
		return res;
	}

	private String convertToStream(ArrayList<String> rows) {
		StringBuffer sb = new StringBuffer();
		for (int i = 0; i < rows.size(); i++) {
			sb.append(rows.get(i));
		}
		return sb.toString();
	}

	private void handleException(java.lang.Throwable excep) {
		_log.error("", excep);
	}
	
	/*
	private String getMemCodes(Map parms) throws EmptyDataException {

		String toSend = "";

		try {
			WizardAssistant wa = new WizardAssistant(environment);
			toSend = wa.sendMemCodes((String) (parms
					.get(WizardConstants.COMPANY_FIELD)), (String) (parms
					.get(WizardConstants.PRODUCT_FIELD)));
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}

		return toSend;
	}
	*/
	

}
