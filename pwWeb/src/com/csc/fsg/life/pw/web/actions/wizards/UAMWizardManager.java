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
import com.csc.fsg.life.pw.common.stream.FundAllocation;
import com.csc.fsg.life.pw.common.stream.UAMSendData;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;

import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.*;

import java.util.*;
import java.io.*;

import com.csc.fsg.life.pw.common.util.*;

import org.apache.commons.logging.Log;

/* Modifications: T0103, T0091,T0120 */

/**
 * Class UAMWizardManager: Server-side for the Update Allocation Model Wizard.
 */

public class UAMWizardManager implements WizardManager {

	private static Log _log = PWServerLogManager.getLog(UAMWizardManager.class
	        .getPackage().getName());
	
	private Environment environment;

	private String company;

	private User user;

	private String projectName;

	private DBConnMgr dbConnMgr;

	private static final String AM_MODEL_TABLE_ID = "W64";

	private static final String AM_ALLOC_TABLE_ID = "W66";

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

	public String buildTableDescriptor(String tableId) {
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
	 * Constructor UAMWizardManager
	 */

	public UAMWizardManager() {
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
		HashMap parameters = getParameters(parameterStream);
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

			// toSend = cts.vectorToString(ea.getFundNumbers(params.trim()));
			if (dbConnMgr == null) {
				dbConnMgr = DBConnMgr.getInstance();
			}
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
			} else if (field.equals(WizardConstants.MODEL_FIELD)) {
				toSend = getModelCodes(planCriteria);
			} else if (field.equals(WizardConstants.MODELNAME_FIELD)) {
				toSend = getModelNames(planCriteria, parameters);
			} else if (field.equals(WizardConstants.ACTIVEFUND_FIELD)) {
				toSend = getFunds(planCriteria);
			} else if (field.equals(WizardConstants.ALLOCTYPE_FIELD)) {
				toSend = getAllocationTypes(planCriteria);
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
	
	public String getModelCodes(PlanCriteriaTO planCriteria) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getModelCodes(planCriteria);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}
	
	public String getModelNames(PlanCriteriaTO planCriteria, HashMap parameters) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getModelNames(planCriteria, parameters);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}

	public String getFunds(PlanCriteriaTO planCriteria) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getFunds(planCriteria);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}
	
	public String getAllocationTypes(PlanCriteriaTO planCriteria) throws EmptyDataException {
		String planKeyStream = "";
		try {
			planKeyStream = new WizardAssistant(environment).getAllocationTypes(planCriteria);
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}
		return planKeyStream;
	}

	// refactor plan key.
	/*
	public String getCompanies(Map parms)
		throws EmptyDataException {

		String compCodeData = "";

		try {
			WizardAssistant wa = new WizardAssistant(environment);
			compCodeData = wa.sendCompanyCodes((String) (parms
			        .get(WizardConstants.PLANTYPE_FIELD)));
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}

		return compCodeData;
	}
	*/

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

	// refactor plan key.
	/*
	public String getProducts(Map parms) throws EmptyDataException {

		String toSend = "";

		try {
			WizardAssistant wa = new WizardAssistant(environment);
			toSend = wa.sendProductCodes( (String) (parms
			        .get(WizardConstants.PLANTYPE_FIELD)), (String) (parms
			        .get(WizardConstants.COMPANY_FIELD)));
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}

		return toSend;
	}

	public String getPlans(Map parms) throws EmptyDataException {

		String toSend = "";

		try {
			WizardAssistant wa = new WizardAssistant(environment);
			toSend = wa.sendPlanCodes( (String) (parms
			        .get(WizardConstants.PLANTYPE_FIELD)), (String) (parms
			        .get(WizardConstants.COMPANY_FIELD)), (String) (parms
			        .get(WizardConstants.PRODUCT_FIELD)));
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}

		return toSend;
	}

	public String getStates(Map parms) throws EmptyDataException {

		String toSend = "";

		try {
			WizardAssistant wa = new WizardAssistant(environment);
			toSend = wa.sendIssueStates((String) (parms
			        .get(WizardConstants.PLANTYPE_FIELD)), (String) (parms
			        .get(WizardConstants.COMPANY_FIELD)), (String) (parms
			        .get(WizardConstants.PRODUCT_FIELD)), (String) (parms
			        .get(WizardConstants.PLAN_FIELD)));
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}

		return toSend;
	}

	public String getLobs(Map parms) throws EmptyDataException {

		String toSend = "";

		try {
			WizardAssistant wa = new WizardAssistant(environment);
			toSend = wa.sendLOBs( (String) (parms
			        .get(WizardConstants.PLANTYPE_FIELD)), (String) (parms
			        .get(WizardConstants.COMPANY_FIELD)), (String) (parms
			        .get(WizardConstants.PRODUCT_FIELD)), (String) (parms
			        .get(WizardConstants.PLAN_FIELD)), (String) (parms
			        .get(WizardConstants.STATE_FIELD)));
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}

		return toSend;
	}

	public String getEffDates(Map parms) throws EmptyDataException {

		String toSend = "";

		try {
			WizardAssistant wa = new WizardAssistant(environment);
			toSend = wa.sendEffectiveDates( (String) (parms
			        .get(WizardConstants.PLANTYPE_FIELD)), (String) (parms
			        .get(WizardConstants.COMPANY_FIELD)), (String) (parms
			        .get(WizardConstants.PRODUCT_FIELD)), (String) (parms
			        .get(WizardConstants.PLAN_FIELD)), (String) (parms
			        .get(WizardConstants.STATE_FIELD)), (String) (parms
			        .get(WizardConstants.LOB_FIELD)));
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}

		return toSend;
	}

	public String getModels(Map parms) throws EmptyDataException {

		String toSend = "";

		try {
			WizardAssistant wa = new WizardAssistant(environment);
			toSend = wa.sendModels( (String) (parms
			        .get(WizardConstants.PLANTYPE_FIELD)), (String) (parms
			        .get(WizardConstants.COMPANY_FIELD)), (String) (parms
			        .get(WizardConstants.PRODUCT_FIELD)), (String) (parms
			        .get(WizardConstants.PLAN_FIELD)), (String) (parms
			        .get(WizardConstants.STATE_FIELD)), (String) (parms
			        .get(WizardConstants.LOB_FIELD)), (String) (parms
			        .get(WizardConstants.EFFDATE_FIELD)));
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}

		return toSend;
	}

	public String getModelNames(Map parms) throws EmptyDataException {

		String toSend = "";

		try {
			WizardAssistant wa = new WizardAssistant(environment);
			toSend = wa.sendModelNames( (String) (parms
			        .get(WizardConstants.PLANTYPE_FIELD)), (String) (parms
			        .get(WizardConstants.COMPANY_FIELD)), (String) (parms
			        .get(WizardConstants.PRODUCT_FIELD)), (String) (parms
			        .get(WizardConstants.PLAN_FIELD)), (String) (parms
			        .get(WizardConstants.STATE_FIELD)), (String) (parms
			        .get(WizardConstants.LOB_FIELD)), (String) (parms
			        .get(WizardConstants.EFFDATE_FIELD)), (String) (parms
			        .get(WizardConstants.MODEL_FIELD)));
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}

		return toSend;
	}

	public String getFunds(Map parms) throws EmptyDataException {

		String toSend = "";

		try {
			WizardAssistant wa = new WizardAssistant(environment);
			toSend = wa.sendFunds( (String) (parms
			        .get(WizardConstants.PLANTYPE_FIELD)), (String) (parms
			        .get(WizardConstants.COMPANY_FIELD)), (String) (parms
			        .get(WizardConstants.PRODUCT_FIELD)), (String) (parms
			        .get(WizardConstants.PLAN_FIELD)), (String) (parms
			        .get(WizardConstants.STATE_FIELD)), (String) (parms
			        .get(WizardConstants.LOB_FIELD)), (String) (parms
			        .get(WizardConstants.EFFDATE_FIELD)));
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}

		return toSend;
	}

	public String getAllocTypes(Map parms) throws EmptyDataException {

		String toSend = "";

		try {
			WizardAssistant wa = new WizardAssistant(environment);
			toSend = wa.sendAllocTypes( (String) (parms
			        .get(WizardConstants.COMPANY_FIELD)), (String) (parms
			        .get(WizardConstants.PRODUCT_FIELD)));
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}

		return toSend;
	}
	*/

	/**
	 * Method saveToWip
	 * 
	 * @param appData
	 * @return
	 * @throws InvalidDataException
	 */

	public String saveToWip(String appData) throws Exception {

		if (appData == null) {
			_log.debug("NO DATA FROM APPLET");
			return WizardConstants.ERROR + "\nNO DATA FROM APPLET";
		}

		if (_log.isDebugEnabled()) {
			_log.debug("The Data Posted from Applet is " + appData);
		}

		UAMSendData sendData = new UAMSendData();
		sendData.fromStream(appData);
		sendData.getPlanCriteria().setEnvironment(environment.getId());

		WIPRows wipRows = new WIPRows();

		// check if TW64X subset exists
		FilterPlanTable fpt = new FilterPlanTable(environment);
		ArrayList subsets = null;
		try {
			PlanCriteriaTO planCriteria = sendData.getPlanCriteria();
			planCriteria.setTablePtrId(AM_MODEL_TABLE_ID);
			subsets = new FilterPlanTable(environment).getSubsets(planCriteria);
		} catch (Exception e) {
			handleException(e);
		}

		String subset64 = null;
		if (subsets == null || subsets.size() < 1)
			subset64 = createW64Subset(sendData, wipRows);
		else
			subset64 = (String) subsets.get(0);

		createAllocations(sendData, subset64, wipRows, "NA");
		createAllocations(sendData, subset64, wipRows, "RB");
		createAllocations(sendData, subset64, wipRows, "GC");

		try {
			wipRows.saveToWIPAsBatch();
		} catch (Exception e) {
			handleException(e);
			return "TW64X~" + e;
		}

		return "TW64X~Success";
	}

	private String createW64Subset(UAMSendData sendData, WIPRows wipRows) {
		int new_subset = UniqueNumberGenerator.getUniqueNumber();
		String newSubset = Integer.toString(new_subset);

		PlanWIPRow planWIPRow = (PlanWIPRow) WIPRowFactory
		        .createWIPRowOfType(Constants.PLAN_WIP);
		// refactor plan key.
		PlanRowTO planRow = new PlanRowTO(sendData.getPlanCriteria());
		planRow.setTablePtrId(AM_MODEL_TABLE_ID);
		planRow.setTablePtrSubset(newSubset);
		planRow.setTablePtrVar("");
		planWIPRow.setDataNew(planRow);
		planWIPRow.setDataOld(planRow);
		planWIPRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
		planWIPRow.setOperation(Constants.INSERT_OPERATION);
		planWIPRow.setProjectName(getProjectName());
		/*
		planRow.setEnvironment(environment.getId());
		planRow.setCompanyCode(sendData.getCompanyCode());
		planRow.setProductPrefix(sendData.getProductCode().substring(0, 1));
		planRow.setProductSuffix(sendData.getProductCode().substring(1, 2));
		planRow.setPlanCode(sendData.getPlanCode());
		// planRow.setIssueState(
		// Utils.replaceWCAsterisks(sendData.getIssueState()) );
		// planRow.setLob( Utils.replaceWCAsterisks(sendData.getLob()) );
		planRow.setIssueState(sendData.getIssueState());
		planRow.setLob(sendData.getLob());
		planRow.setEffDate(sendData.getPlanEffDate());
		planRow.setPlanType(sendData.getPlanType());
		planRow.setTablePtrId(AM_MODEL_TABLE_ID);
		planRow.setTablePtrSubset(newSubset);
		planRow.setTablePtrVar("");
		planRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
		planRow.setOperation(Constants.INSERT_OPERATION);
		planRow.setProjectName(getProjectName());

		planRow.setOldCompanyCode(sendData.getCompanyCode());
		planRow.setOldProductPrefix(sendData.getProductCode().substring(0, 1));
		planRow.setOldProductSuffix(sendData.getProductCode().substring(1, 2));
		planRow.setOldPlanCode(sendData.getPlanCode());
		// planRow.setOldIssueState(
		// Utils.replaceWCAsterisks(sendData.getIssueState()) );
		// planRow.setOldLob( Utils.replaceWCAsterisks(sendData.getLob()) );
		planRow.setOldIssueState(sendData.getIssueState());
		planRow.setOldLob(sendData.getLob());
		planRow.setOldEffDate(sendData.getPlanEffDate());
		planRow.setOldPlanType(sendData.getPlanType());
		planRow.setOldPtrId(AM_MODEL_TABLE_ID);
		planRow.setOldPtrSubset(newSubset);
		planRow.setOldPtrVar("");
		*/
		wipRows.add(planWIPRow);

		return newSubset;
	}

	private void createAllocations(UAMSendData sd, String subset64,
	        WIPRows wipRows, String trx) throws Exception{
		ArrayList allocations = null;
		if (trx == "NA") {
			allocations = sd.getPaymentFunds();
		} else if (trx == "RB") {
			allocations = sd.getAssetFunds();
		} else if (trx == "GC") {
			allocations = sd.getDcaFunds();
		}

		if (allocations == null || allocations.size() < 1)
			return;

		int newSubset = UniqueNumberGenerator.getUniqueNumber();
		String subset66 = Integer.toString(newSubset);

		// create a W64 row containing W66 subset
		String tabDes = buildTableDescriptor(AM_MODEL_TABLE_ID);
		String wipDes = buildWIPDescriptor(environment.getId(), getCompany(), null,
		        getProjectName(), user.getUserId());
		String row64 = buildW64Row(sd, subset64, subset66, trx);
		ArrayList<String> rows = new ArrayList<String>();
		rows.add(row64);
		WIPRows tmpWipRows = null;
		BufferedReader bfr = null;
		bfr = new BufferedReader(new StringReader(tabDes + wipDes
		        + convertToStream(rows)));
		tmpWipRows = new WIPRows(bfr);
		wipRows.addAll(tmpWipRows);
		bfr.close();
		WIPRows.destroy(tmpWipRows);
		tmpWipRows = null;
	

		// create index row for W64 -> W66
		WIPRow indexRow = createIndexRow(sd, subset64, subset66);
		wipRows.add(indexRow);

		// create W66 row for each allocation
		tabDes = buildTableDescriptor(AM_ALLOC_TABLE_ID);
		rows = buildW66Rows(sd, allocations, subset66);
		bfr = new BufferedReader(new StringReader(tabDes + wipDes
		        + convertToStream(rows)));
		tmpWipRows = new WIPRows(bfr);
		wipRows.addAll(tmpWipRows);
		bfr.close();
		WIPRows.destroy(tmpWipRows);
		tmpWipRows = null;
		

	}

	private String buildW64Row(UAMSendData sd, String subset64,
	        String subset66, String trx) {
		StringBuffer sb = new StringBuffer();

		sb.append(Constants.TABLE_ATTR_INSERT).append(Constants.STAB);
		sb.append(Constants.INSERT_OPERATION).append(Constants.STAB);
		sb.append(1).append(Constants.STAB);
		sb.append(Constants.ANNUITY_TABLE_PREFIX).append(Constants.STAB);
		sb.append(sd.getPlanCriteria().getCompanyCode()).append(Constants.STAB);
		sb.append(Constants.ANNUITY_TABLE_PREFIX).append(Constants.STAB);
		sb.append(subset64).append(Constants.STAB);
		sb.append(trx).append(Constants.STAB);
		sb.append(sd.getModelEffDate()).append(Constants.STAB);
		sb.append(sd.getModelCode()).append(Constants.STAB);
		sb.append(sd.getModelName()).append(Constants.STAB);
		sb.append(subset66).append(Constants.STAB);
		sb.append("11111111").append(Constants.SEOL); // changed column
		// indicators

		return sb.toString();
	}

	private WIPRow createIndexRow(UAMSendData sd, String subset64,
	        String subset66) throws Exception{
		// set up old concat key
		StringBuffer oldOCK = new StringBuffer();
		TableDescriptor td = environment.getTableDescMgr()
		        .getTableDescriptor(Constants.SUBSET_TABLE_ID);
		Vector<ColumnDescriptor> columndescriptors = td.getColumnDescriptors();

		StringBuffer retValue = null;

		ColumnDescriptor cd = columndescriptors.get(0);
		retValue = setColumnLengths(cd,  sd.getPlanCriteria().getCompanyCode());
		oldOCK.append(retValue.toString());

		cd = columndescriptors.get(1);
		retValue = setColumnLengths(cd,  sd.getPlanCriteria().getProductCode()
		        .substring(0, 1));
		oldOCK.append(retValue.toString());

		cd = columndescriptors.get(2);
		retValue = setColumnLengths(cd,  AM_MODEL_TABLE_ID);
		oldOCK.append(retValue.toString());

		cd = columndescriptors.get(3);
		retValue = setColumnLengths(cd,  subset64);
		oldOCK.append(retValue.toString());

		cd = columndescriptors.get(4);
		retValue = setColumnLengths(cd,  AM_ALLOC_TABLE_ID);
		oldOCK.append(retValue.toString());

		cd = columndescriptors.get(5);
		retValue = setColumnLengths(cd,  subset66);
		oldOCK.append(retValue.toString());

		cd = columndescriptors.get(6);
		retValue = setColumnLengths(cd,  "");
		oldOCK.append(retValue.toString());

		// set up index row
		IndexWIPRow indexRow = (IndexWIPRow) WIPRowFactory
		        .createWIPRowOfType(Constants.INDEX_WIP);
		indexRow.setEnvironment(environment.getId());
		indexRow.setCompanyCode(sd.getPlanCriteria().getCompanyCode());
		indexRow.setProductPrefix(sd.getPlanCriteria().getProductPrefix());
		indexRow.setProjectName(getProjectName());
		indexRow.setChangeUserId(user.getUserId());

		indexRow.setParentTableId(AM_MODEL_TABLE_ID);
		indexRow.setParentTableSubset(subset64);
		indexRow.setChildTableId(AM_ALLOC_TABLE_ID);
		indexRow.setChildTableSubset(subset66);
		indexRow.setChildTableVar("");
		indexRow.setOldConcatKey(oldOCK.toString());
		indexRow.setWipActionAttrMask(Constants.TABLE_ATTR_INSERT);
		indexRow.setOperation("INSERT");

		return indexRow;
	}

	protected final StringBuffer setColumnLengths(ColumnDescriptor cd,
	        String columnValue) throws Exception{

		StringBuffer retValue = new StringBuffer();
		
		int originalColumnLength = cd.getColumnSize();
		int apendType = UtilMethods
		        .getAppendType(cd.getDataType());

		if (apendType == UtilMethods.APPEND_ZEROS)
			UtilMethods.appendLeadingZeros(retValue, columnValue,
			        originalColumnLength);
		else
			UtilMethods.appendTrailingSpaces(retValue, columnValue,
			        originalColumnLength);
		
		return retValue;
	}

	private ArrayList<String> buildW66Rows(UAMSendData sd, List allocs, String subset66) {
		ArrayList<String> rows = new ArrayList<String>();
		Iterator it = allocs.iterator();
		int rownum = 1;
		while (it.hasNext()) {
			String srow = buildW66Row(sd, (FundAllocation) (it.next()),
			        subset66, rownum++);
			rows.add(srow);
		}
		return rows;
	}

	private String buildW66Row(UAMSendData sd, FundAllocation fa,
	        String subset66, int rownum) {
		StringBuffer sb = new StringBuffer();

		sb.append(Constants.TABLE_ATTR_INSERT).append(Constants.STAB);
		sb.append(Constants.INSERT_OPERATION).append(Constants.STAB);
		sb.append(rownum).append(Constants.STAB);
		sb.append(Constants.ANNUITY_TABLE_PREFIX).append(Constants.STAB);
		sb.append(sd.getPlanCriteria().getCompanyCode()).append(Constants.STAB);
		sb.append(Constants.ANNUITY_TABLE_PREFIX).append(Constants.STAB);
		sb.append(subset66).append(Constants.STAB);
		sb.append(sd.getModelEffDate()).append(Constants.STAB);
		sb.append(fa.getFundNumber()).append(Constants.STAB);
		sb.append(fa.getAllocType()).append(Constants.STAB);
		sb.append(fa.getAllocPct()).append(Constants.STAB);
		sb.append("1111111").append(Constants.SEOL); // changed column
		// indicators

		return sb.toString();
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

}
