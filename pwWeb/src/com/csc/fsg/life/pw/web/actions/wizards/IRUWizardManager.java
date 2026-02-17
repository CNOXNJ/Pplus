/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

/* Programmer : Tushar Gadhave */

package com.csc.fsg.life.pw.web.actions.wizards;

import java.sql.Connection;
import java.util.*;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.web.avm.PlanNameAssistent;
import com.csc.fsg.life.pw.web.config.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.*;

/* Modifications: ENH761, T0103, T0091, ENH946, ENH961,T0120,CCCV-E-ISSUE_STATE */
// ENH946 - remove UL-specific fund handling
// ENH961 - improve exception handling

/**
 * Class IRUWizardManager
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class IRUWizardManager implements WizardManager {

	private Environment environment = null;

	private String company;

	private Vector<PlanRowTO> planRows;

	//private Vector vctPlanRowsWithName;

	private Vector<String> intUpdateAllData;

	private static final String DASH = "~";

	private User user = null;

	public String loadData() throws Exception {

		String ioData = null;
		StringBuffer helpToSend = new StringBuffer();

		helpToSend.append("HelpURL\t ");

	
		helpToSend.append("COMPANY_CODE\t "
		        + WizardUtils.getHelpURL(environment.getId(),"COMPANY_CODE", "T000X") + "\t ");
		helpToSend
		        .append("PRODUCT_CODE\t "
		                + WizardUtils.getHelpURL(environment.getId(),"PRODUCT_PREFIX", "T000X")
		                + "\t ");
		helpToSend.append("PLAN_CODE\t "
		        + WizardUtils.getHelpURL(environment.getId(),"PLAN_CODE", "T000X") + "\t ");
		helpToSend.append("ISSUE_STATE\t "
		        + WizardUtils.getHelpURL(environment.getId(),"ISSUE_STATE", "T000X") + "\t ");
		helpToSend.append("FUND_NUMBER_010\t "
		        + WizardUtils.getHelpURL(environment.getId(),"FUND_NUMBER_001", "T010X")
		        + "\t ");
		helpToSend.append("ISSUE_STATE_025\t "
		        + WizardUtils.getHelpURL(environment.getId(),"ISSUE_STATE", "T025X") + "\t ");
		helpToSend.append("INT_RT_EFF_DT_025\t "
		        + WizardUtils.getHelpURL(environment.getId(),"INT_RT_EFF_DT", "T025X") + "\t ");
		helpToSend.append("RCPT_PERD_STRT_DT_025\t "
		        + WizardUtils.getHelpURL(environment.getId(),"RCPT_PERD_STRT_DT", "T025X")
		        + "\t ");
		helpToSend.append("INTEREST_RATE_025\t "
		        + WizardUtils.getHelpURL(environment.getId(),"INTEREST_RATE", "T025X") + "\t ");
		ioData = getIOData();
	
		return ioData + "\n" + helpToSend.toString() + "\n";
	}

	/**
	 * Method getIntUpdateAllData
	 * 
	 * @return
	 */

	public Vector<String> getIntUpdateAllData() {
		return intUpdateAllData;
	}

	/**
	 * Method parseParams
	 * 
	 * @param data
	 * @return
	 */

	public Vector<String[]> parseParams(String data) throws Exception {

		Vector<String[]> paramList = new Vector<String[]>();
		IOTokenizer lineToken = new IOTokenizer(data, "\n");

		
		while (lineToken.hasMoreTokens()) {
			String line = lineToken.nextToken();
			IOTokenizer elementToken = new IOTokenizer(line, "\t");
			String params[] = new String[elementToken.countTokens()];
			int cnt = -1;

			while (elementToken.hasMoreTokens()) {

				if (cnt > -1) {
					params[cnt] = (elementToken.nextToken())
					        .trim();
				}
				cnt++;
			}

			paramList.addElement(params);
		}
		
		return paramList;
	}

	/**
	 * Method getData
	 * 
	 * @param field
	 * @param params
	 * @return
	 */

	public String getData(String field, String params) throws Exception {

		if (field.trim().equalsIgnoreCase("Products")) {
		
			ConvertToString cts = new ConvertToString();
			StringTokenizer str = new StringTokenizer(params, "\t");
			String company = str.nextToken();
	

			String pcode = cts.hashToString(WizardUtils.getAVList(environment.getId()
			        , company, null, null, "PRODUCT_CODE"));

			StringBuffer sbf = new StringBuffer();

			str = new StringTokenizer(pcode, "\t");

			InstallConfigBean installBean = ProductManager.getInstance().getProduct(environment.getProductSystem()).getInstallBean();
			
			while (str.hasMoreTokens()) {
				String prod = str.nextToken();

				if (((prod.substring(0, 1).startsWith("A")) && installBean.getAnnuity())
				        || ((prod.substring(0, 1).startsWith("U")) && installBean.getUl())) {
					sbf.append(prod + "\t");
				}
			}
			pcode = sbf.toString();
			pcode = pcode.replace('-', '~');

			return "PRODUCT_CODE\t" + pcode + "\n";

	
		}

		intUpdateAllData = new Vector<String>();
		String result = "No Data Found";
		Vector<String[]> resultData = null;

	
			if (params != null) {
				resultData = parseParams(params.trim());
			}
	

	

			if (field.trim().equalsIgnoreCase("Plans")) {
				String[] companyCode = resultData.elementAt(0);
				String[] productCode = resultData.elementAt(1);

				if ((companyCode == null) || (productCode == null)) {
					throw new Exception(
					        "CompanyCode or ProductCode Null while Getting Plans");
				}
				PlanCriteriaTO planCriteria = new PlanCriteriaTO();
				planCriteria.setEnvironment(environment.getId());
				planCriteria.setCompanyCode(companyCode[1]);
				planCriteria.setProductCode(productCode[1]);
				String planCodeAndName = getPlanCodeAndName(new PlanCriteriaTO(planCriteria), "Plans");
				String init = "NODATA";

				if ((planCodeAndName != null)
				        && (planCodeAndName.trim().length() > 0)) {
					init = "PLANS\t****** " + DASH + " All Plans\t"
					        + planCodeAndName;
				}
				return init;
			} else if (field.equalsIgnoreCase("IssueState")) {

				String[] companyCode = resultData.elementAt(0);
				String[] productCode = resultData.elementAt(1);
				String stateName = "";
			
				ArrayList issueStates = new ArrayList();

				PlanCriteriaTO planCriteria = new PlanCriteriaTO();
				planCriteria.setEnvironment(environment.getId());
				planCriteria.setCompanyCode(companyCode[1]);
				if (productCode[1].trim().equals("**")) {
					planCriteria.setProductCode("A*");
					ArrayList tmpProducts = environment.getAssistent().getIssueStates(planCriteria);

					int prodsize = tmpProducts.size();

					for (int i = 0; i < prodsize; i++) {
						issueStates.add(tmpProducts.get(i));
					}

					planCriteria.setProductCode("U*");
					tmpProducts = environment.getAssistent().getIssueStates(planCriteria);
					prodsize = tmpProducts.size();
					for (int i = 0; i < prodsize; i++) {
						issueStates.add(tmpProducts.get(i));
					}
				} else {
					planCriteria.setProductCode(productCode[1]);
					issueStates = environment.getAssistent().getIssueStates(planCriteria);
				}

				String issueStateAndName = "";

				if (issueStates != null) {
					// Hashtable getAllIssueStateAndName =
					// getAllowables("T011X","STATE_CODE");
					Hashtable<String, String> getAllIssueStateAndName = WizardUtils.getAVList(
							environment.getId(), company, null, null, "STATE_CODE");

					if (getAllIssueStateAndName != null) {
						if (hashToString(getAllIssueStateAndName).equals("")) {
							getAllIssueStateAndName = null;
						}
					}

					for (int i = 0; i < issueStates.size(); i++) {

						String stateCode = (String) issueStates.get(i);

						if (stateCode != null) {
							if (getAllIssueStateAndName != null) {
								stateName = (getAllIssueStateAndName
								        .get(stateCode.trim()));
							} else {
								stateName = "";
							}
						}

						issueStateAndName += stateCode + DASH + stateName
						        + "\t";
					}

					getAllIssueStateAndName = null;
				}

				String init = "NODATA";

				if ((issueStateAndName.trim().length() > 0)) {
					init = "ISSUE_STATE\t" + issueStateAndName;
				}

				issueStates = null;
				return (init);

			} else if (field.equalsIgnoreCase("SettlDateInd")) {

				String[] companyCode = resultData.elementAt(0);
				String[] productCode = resultData.elementAt(1);
				
				if (productCode[1].startsWith("U"))
					return "SettlDateInd\t*" + DASH + "Not a Factor\t";
				
				String results;
				Hashtable<String, String> sdiCodeAndName = WizardUtils.getAVList(environment.getId(),
				        companyCode[1], productCode[1], "T025X",
				        "SETTL_DATE_IND");
				if (sdiCodeAndName != null && sdiCodeAndName.size() > 0) {
					results = "SettlDateInd\t*" + DASH + "Not a Factor\t";
					ArrayList choices = new ArrayList();
					UpdateInterestRateHelper helper = new UpdateInterestRateHelper(
							environment);
					Set sdiSet = sdiCodeAndName.entrySet();
					Iterator it = sdiSet.iterator();
					while (it.hasNext()) {
						Map.Entry entry = (Map.Entry) it.next();
						String code = (String) entry.getKey();
						if (!code.equals("*")
						        && helper.settlDateCodeExistsInT025X(companyCode[1],
						                productCode[1], code)) {
							choices.add(code + DASH + entry.getValue() + "\t");
						}
					}
					Collections.sort(choices);
					it = choices.iterator();
					while (it.hasNext()) {
						results += (String) it.next();
					}
				} else {
					results = "NODATA";
				}
				return (results);

			} else if (field.equalsIgnoreCase("Funds")) {

				String[] companyCode = resultData.elementAt(0);
				String[] productCode = resultData.elementAt(1);
				String[] plansOrState = resultData.elementAt(2);
				
				
				ProductObject prodObj = ProductManager.getInstance().getProduct(environment.getProductSystem());
				int maxFundDigits = Integer.parseInt(prodObj.getMaxFundDigits());

				Vector<PlanRowTO> uniquePlans = new Vector<PlanRowTO>();

				PlanCriteriaTO planCriteria = new PlanCriteriaTO();
				planCriteria.setEnvironment(environment.getId());
				planCriteria.setCompanyCode(companyCode[1]);
				planCriteria.setProductCode(productCode[1]);
				getPlanCodeAndName(new PlanCriteriaTO(planCriteria), "Funds");
				//getPlanCodeAndName(CompanyCode[1], ProductCode[1], "Funds", ea.getSchemaName());

				if ((plansOrState[0] != null)
				        && (plansOrState[0].trim().equalsIgnoreCase("Plans"))) {
					uniquePlans = getPlansFromArray(plansOrState);
					//uniquePlans = getPlansFromArray(plansOrState,
					//       vctPlanRowsWithName, "Funds");
				} else if ((plansOrState[0] != null)
				        && (plansOrState[0].trim()
				                .equalsIgnoreCase("ISSUE_STATE"))) {
					uniquePlans = getPlanInfo(planCriteria, plansOrState);
					//uniquePlans = getPlanInfo(companyCode, productCode,
					//        plansOrState, vctPlanRowsWithName, "Funds");
				} else {
					throw new Exception(
					        "Issue_State or Plan information is incorrect ");
				}

				Vector<String> allFunds = getAllFunds(uniquePlans);

				Vector<String> tmpFundCode = new Vector<String>(getFundCode(allFunds,maxFundDigits).keySet());
				Vector<String> FundCode = new Vector<String>();

				for (int i = 0; i < tmpFundCode.size(); i++) {
					String fundNo = tmpFundCode.elementAt(i);

					fundNo = fundNo.substring(0, fundNo.indexOf(DASH));
					if (!FundCode.contains(fundNo)) {
						FundCode.add(fundNo);
					}
				}

				String fundCodeAndName = "";
				UpdateInterestRateHelper helper = new UpdateInterestRateHelper(environment);
				        
				Hashtable getAllFundNumberAndName = helper
				        .getFundNoNameFromT009X();

				if (getAllFundNumberAndName != null) {
					if (hashToString(getAllFundNumberAndName).equals("")) {
						getAllFundNumberAndName = null;
					}
				}

				
				for (int i = 0; i < FundCode.size(); i++) {
					String fundCode = FundCode.elementAt(i);
					String fundName = "";

					if (getAllFundNumberAndName != null) {
						fundName = ((String) getAllFundNumberAndName
						        .get(fundCode.trim()));
					} else {
						fundName = "";
					}
					
				//	fundCode = Utils.rightJustify(fundCode,maxFundDigits);
					
					if ((fundName != null) && (fundName.trim().length() > 0)) {
						fundCodeAndName += fundCode + DASH + fundName + "\t";
					} else {
						fundCodeAndName += fundCode + DASH + " " + "\t";
					}

				}

				String init = "NODATA";

				if ((fundCodeAndName.trim().length() > 0)) {
					init = "Funds\t***" + DASH + "All Funds\t"
					        + fundCodeAndName;
				}

				uniquePlans = null;
				allFunds = null;
				// tmpFundCode = null;
				FundCode = null;
				getAllFundNumberAndName = null;
				return (init);
			} else if (field.equalsIgnoreCase("IssueSState")) {

				String[] companyCode = resultData.elementAt(0);
				String[] productCode = resultData.elementAt(1);
				String[] plansOrState = resultData.elementAt(2);
				String[] funds = resultData.elementAt(3);

				Vector<PlanRowTO> uniquePlans = new Vector<PlanRowTO>();
				PlanCriteriaTO planCriteria = new PlanCriteriaTO();
				planCriteria.setEnvironment(environment.getId());
				planCriteria.setCompanyCode(companyCode[1]);
				planCriteria.setProductCode(productCode[1]);
				getPlanCodeAndName(new PlanCriteriaTO(planCriteria), "IssueState");
				//getPlanCodeAndName(companyCode[1], productCode[1],
				//       "IssueState");

				if ((plansOrState[0] != null)
				        && (plansOrState[0].trim().equalsIgnoreCase("Plans"))) {
					uniquePlans = getPlansFromArray(plansOrState);
					//uniquePlans = getPlansFromArray(plansOrState,
					//        vctPlanRowsWithName, "IssueSState");
				} else if ((plansOrState[0] != null)
				        && (plansOrState[0].trim()
				                .equalsIgnoreCase("ISSUE_STATE"))) {
					uniquePlans = getPlanInfo(planCriteria, plansOrState);
					//uniquePlans = getPlanInfo(companyCode, productCode,
					//        plansOrState, vctPlanRowsWithName, "IssueSState");
				} else {
					throw new Exception(
					        "Issue_State or Plan information is incorrect ");
				}

				Vector<PlanRowTO> plansWithFund = getPlanWith10and24Pointers(uniquePlans);
				Vector<String> allFunds = getAllFunds(plansWithFund);
				Vector<String> allFundCode = getFundCode(allFunds);
				Vector<String> fundCode = getUserSelectedFundNoWithTableSubset(
				        allFundCode, funds);
				Vector<Row> all024Rows = getFundFrom024(uniquePlans);
				Vector userSelectFundRow = getUserSelectFundRow(fundCode,
				        all024Rows);
				Vector<String> issueState = getIssueState(userSelectFundRow, null,
				        "IssueSState");
				String issueStateAndName = "";
				String stateName = "";
			
				Hashtable<String, String> getAllIssueStateAndName = WizardUtils.getAVList(
						environment.getId(), company, null, null, "STATE_CODE");

				if (getAllIssueStateAndName != null) {
					if (hashToString(getAllIssueStateAndName).equals("")) {
						getAllIssueStateAndName = null;
					}
				}

				for (int i = 0; i < issueState.size(); i++) {
					String stateCode = issueState.elementAt(i);

					if (stateCode != null) {
					    if (getAllIssueStateAndName!=null){
							stateName = (getAllIssueStateAndName
							        .get(stateCode.trim()));
						    }else{
						        stateName = stateCode;
						    }
					}
					issueStateAndName += stateCode + DASH + stateName + "\t";

				}

				String init = "NODATA";

				if ( (issueStateAndName.trim().length() > 0)) {
					init = "IssueSState\t" + issueStateAndName;
				}

				allFunds = null;
				allFundCode = null;
				fundCode = null;
				all024Rows = null;
				userSelectFundRow = null;
				issueState = null;

				return (init);

			} else if (field.equalsIgnoreCase("Finish")) {

				String[] companyCode = resultData.elementAt(0);
				String[] productCode = resultData.elementAt(1);
				String[] plansOrState = resultData.elementAt(2);
				String[] funds = resultData.elementAt(3);
				String[] issueSState = resultData.elementAt(4);
				String[] settlDateInd = resultData.elementAt(5);
				String[] otherInfo = resultData.elementAt(6);

				Vector<PlanRowTO> uniquePlans = new Vector<PlanRowTO>();

				String choice = null;

				if (plansOrState[0] != null) {
					choice = plansOrState[0].trim();
				}

				PlanCriteriaTO planCriteria = new PlanCriteriaTO();
				planCriteria.setEnvironment(environment.getId());
				planCriteria.setCompanyCode(companyCode[1]);
				planCriteria.setProductCode(productCode[1]);
				getPlanCodeAndName(new PlanCriteriaTO(planCriteria), "Finish");

				if (choice.equalsIgnoreCase("Plans")) {
					uniquePlans = getPlansFromArray(plansOrState);
				} else {
					uniquePlans = getPlanInfo(planCriteria, plansOrState);
				}

				Vector<String> plansWithFund = getAllPlanAndFunds(planCriteria, uniquePlans);

				Vector<Row> all024Rows = getFundFrom024(uniquePlans);

				Vector<PlanRowTO> plansWithFundPointer = getPlanWith10and24Pointers(uniquePlans);

				Vector<String> allFunds = getAllFunds(plansWithFundPointer);

				Vector<String> allFundCode = getFundCode(allFunds);

				Vector<String> fundCode = getUserSelectedFundNoWithTableSubset(
				        allFundCode, funds);

				Vector userSelectFundRow = getUserSelectFundRow(fundCode,
				        all024Rows);

				Vector<String> issueState = getIssueState(userSelectFundRow,
				        issueSState, "Finish");

				Vector<String> finalData = getFinalData(plansWithFund, issueState,
				        settlDateInd, otherInfo);

				intUpdateAllData = finalData;
			}

	

		resultData = null;
		return result;
	}

	private Vector<String> getUserSelectedFundNoWithTableSubset(Vector<String> allFundCode,
	        String[] userSelectedFundNo) {

		Vector<String> valueToReturn = new Vector<String>();
		boolean isAllFunds = false;

		for (String element : userSelectedFundNo) {
			if (element.equals("***")) {
				isAllFunds = true;
			}
		}

		for (String element : userSelectedFundNo) {
			for (int j = 0; j < allFundCode.size(); j++) {
				String fundNo = allFundCode.elementAt(j);

				 fundNo = fundNo.substring(0, fundNo.indexOf(DASH));

				if (isAllFunds || element.equals(fundNo)) {
					valueToReturn.add(allFundCode.elementAt(j));
				}
			}
		}

		return valueToReturn;
	}

	private Vector<String> getFinalData(Vector<String> plansWithFund, Vector<String> issueState,
	        String[] settlDateInds, String[] otherInfo) {

		String tempdata = otherInfo[1];
		String interestFromDate = "";
		String interestToDate = "";
		String receiptFromDate = "";
		String receiptToDate = "";
		long lngInterestFromDate = 0;
		long lngInterestToDate = 0;
		long lngReceiptFromDate = 0;
		long lngReceiptToDate = 0;

		GregorianCalendar chkInterestFromDate = new GregorianCalendar();
		GregorianCalendar chkInterestToDate = new GregorianCalendar();
		GregorianCalendar chkReceiptFromDate = new GregorianCalendar();
		GregorianCalendar chkReceiptToDate = new GregorianCalendar();

		if (tempdata.trim().equals("InterestRateDate")) {
			interestFromDate = otherInfo[2];
			interestToDate = otherInfo[3];

			lngInterestFromDate = Long.parseLong(interestFromDate.substring(0,
			        4)
			        + interestFromDate.substring(5, 7)
			        + interestFromDate.substring(8, 10));
			lngInterestToDate = Long.parseLong(interestToDate.substring(0, 4)
			        + interestToDate.substring(5, 7)
			        + interestToDate.substring(8, 10));

			chkInterestFromDate = new GregorianCalendar(Integer
			        .parseInt(interestFromDate.substring(0, 4)), Integer
			        .parseInt(interestFromDate.substring(5, 7)), Integer
			        .parseInt(interestFromDate.substring(8, 10)));
			chkInterestToDate = new GregorianCalendar(Integer
			        .parseInt(interestToDate.substring(0, 4)), Integer
			        .parseInt(interestToDate.substring(5, 7)), Integer
			        .parseInt(interestToDate.substring(8, 10)));
		} else {
			receiptFromDate = otherInfo[2];
			receiptToDate = otherInfo[3];

			lngReceiptFromDate = Long.parseLong(receiptFromDate.substring(0, 4)
			        + receiptFromDate.substring(5, 7)
			        + receiptFromDate.substring(8, 10));
			lngReceiptToDate = Long.parseLong(receiptToDate.substring(0, 4)
			        + receiptToDate.substring(5, 7)
			        + receiptToDate.substring(8, 10));

			chkReceiptFromDate = new GregorianCalendar(Integer
			        .parseInt(receiptFromDate.substring(0, 4)), Integer
			        .parseInt(receiptFromDate.substring(5, 7)), Integer
			        .parseInt(receiptFromDate.substring(8, 10)));
			chkReceiptToDate = new GregorianCalendar(Integer
			        .parseInt(receiptToDate.substring(0, 4)), Integer
			        .parseInt(receiptToDate.substring(5, 7)), Integer
			        .parseInt(receiptToDate.substring(8, 10)));
		}

		tempdata = otherInfo[4];
		String mostRecent = otherInfo[5];

		tempdata = otherInfo[6];
		String renewalEffDate = otherInfo[7];

		tempdata = otherInfo[8];
		String renewalIntRate = otherInfo[9];

		tempdata = otherInfo[10];
		String initialIntRate = otherInfo[11];
		Vector<String> valueToReturn = new Vector<String>();
		// String rowToAdd = "";
		String finalHeaderRow = null;

		renewalEffDate = renewalEffDate.substring(0, 4) + "-"
		        + renewalEffDate.substring(5, 7) + "-"
		        + renewalEffDate.substring(8, 10);
		String t000CompanyCode, t000ProductPrefix, t000ProductSuffix, t000TablePtrSubset, t000PlanCode, t000EffectiveDate, t000lob, t000IssueState, t000TablePtrId, t010CompanyCode, t010ProductPrefix, t010ProductSuffix, t010TablePtrSubset, t010StatutoryCode, t010lob, t010FundNumber, planRowData;
		String planHeader = "COMPANY_CODE" + "\t" + "ProductPrefix" + "\t"
		        + "ProductSuffix" + "\t" + "TABLE_PTR_SUBSET" + "\t"
		        + "PLAN_CODE" + "\t" + "EFFECTIVE_DATE" + "\t"
		        + "LINE_OF_BUSINESS" + "\t" + "ISSUE_STATE_000" + "\t";

		planHeader += "COMPANY_CODE" + "\t" + "ProductPrefix" + "\t"
		        + "ProductSuffix" + "\t" + "TABLE_PTR_SUBSET" + "\t"
		        + "STATUTORY_CODE" + "\t" + "LINE_OF_BUSINESS" + "\t"
		        + "FUND_NUMBER" + "\t";
		String fundHeader = "COMPANY_CODE" + "\t" + "ProductPrefix" + "\t"
		        + "ProductSuffix" + "\t" + "TABLE_SUBSET_024" + "\t"
		        + "FUND_NUMBER" + "\t" + "DECL_INT_RT_TBL" + "\t"
		        + "GUARANTEE_DURATION" + "\t" + "MF_THRESHOLD_TBL" + "\t"
		        + "FUND_TYPE" + "\t";

		fundHeader += "TABLE_SUBSET_AD3" + "\t" + "GUARANTEE_DURATION" + "\t"
		        + "DCLR_INT_RT_TBL" + "\t";
		fundHeader += "COMPANY_CODE" + "\t" + "ProductPrefix" + "\t"
		        + "TABLE_SUBSET" + "\t" + "ISSUE_STATE_025" + "\t"
		        + "RCPT_PERD_STRT_DT" + "\t" + "INT_RT_EFF_DT" + "\t"
		        + "SETTL_DATE_IND" + "\t" + "INTEREST_RATE" + "\t"
		        + "THRESHOLD_AMOUNT" + "\t" + "EFFECTIVE_DATE" + "\t";
		String userInputHeader = "NEW_INT_EFF_DATE\tNEW_RATE\tInitialIntRate\t";
		String newColumnAdded = "NEW_$_IND";

		Hashtable<String, Boolean> sharedPool = new Hashtable<String, Boolean>();
		boolean isRateGiven = false;

		int plansWithFundSize = plansWithFund.size();
		int issueStateSize = issueState.size();

		if (Double.parseDouble(renewalIntRate) == 0.0) {
			isRateGiven = false;
		} else {
			isRateGiven = true;
		}

		for (int i = 0; i < plansWithFundSize; i++) {

			planRowData = plansWithFund.elementAt(i);

			IOTokenizer planRowToken = new IOTokenizer(planRowData, "\t");

			t000CompanyCode = planRowToken.nextToken();
			t000ProductPrefix = planRowToken.nextToken();
			t000ProductSuffix = planRowToken.nextToken();
			t000TablePtrSubset = planRowToken.nextToken();

			t000PlanCode = planRowToken.nextToken();
			t000EffectiveDate = planRowToken.nextToken();
			t000lob = planRowToken.nextToken();
			t000IssueState = planRowToken.nextToken();
			t010CompanyCode = planRowToken.nextToken();
			t010ProductPrefix = planRowToken.nextToken();
			t010ProductSuffix = planRowToken.nextToken();
			t010TablePtrSubset = planRowToken.nextToken();
			t010StatutoryCode = planRowToken.nextToken();
			t010lob = planRowToken.nextToken();
			t010FundNumber = planRowToken.nextToken();

			String fundRow, t024CompanyCode, t024ProductPrefix, t024ProductSuffix, t024TableSubset, t024FundNumber, t024DeclIntRtTbl, t024GuaranteeDuration, t024MoneyTableSubset, t024FundType, tAD3TableSubset, tAD3GuranteeDuration, tAD3Table025Pointer, t025CompanyCode, t025ProductPrefix, t025TablePtrSubset, t025IssueState, t025RcptPerStartDate, t025IntRtEffDt, t025SettlDateInd, t025IntRate;

			String tAD3ThresholdAmount, t024EffectiveDate, newDlrInd;

			newDlrInd = "N";

			Boolean isShared = new Boolean(false);

			for (int j = 0; j < issueStateSize; j++) {
				fundRow = issueState.elementAt(j);
				IOTokenizer fundRowToken = new IOTokenizer(fundRow, "\t");

				t024CompanyCode = fundRowToken.nextToken();
				t024ProductPrefix = fundRowToken.nextToken();
				t024ProductSuffix = fundRowToken.nextToken();
				t024TableSubset = fundRowToken.nextToken();
				t024FundNumber = fundRowToken.nextToken();

				t024DeclIntRtTbl = fundRowToken.nextToken();
				t024GuaranteeDuration = fundRowToken.nextToken();
				t024MoneyTableSubset = fundRowToken.nextToken();
				t024FundType = fundRowToken.nextToken();

				tAD3TableSubset = fundRowToken.nextToken();
				tAD3GuranteeDuration = fundRowToken.nextToken();
				tAD3Table025Pointer = fundRowToken.nextToken();

				t025CompanyCode = fundRowToken.nextToken();
				t025ProductPrefix = fundRowToken.nextToken();
				t025TablePtrSubset = fundRowToken.nextToken();
				t025IssueState = fundRowToken.nextToken();
				t025RcptPerStartDate = fundRowToken.nextToken();
				t025IntRtEffDt = fundRowToken.nextToken();
				t025SettlDateInd = fundRowToken.nextToken();
				t025IntRate = fundRowToken.nextToken();
				tAD3ThresholdAmount = fundRowToken.nextToken();
				t024EffectiveDate = fundRowToken.nextToken();
				if (!isRateGiven) {
					renewalIntRate = t025IntRate;
				}

				GregorianCalendar dtRcptPerStartDate = new GregorianCalendar(
				        Integer.parseInt(t025RcptPerStartDate.substring(0, 4)),
				        Integer.parseInt(t025RcptPerStartDate.substring(5, 7)),
				        Integer.parseInt(t025RcptPerStartDate.substring(8, 10)));
				GregorianCalendar dtIntRtEffDt = new GregorianCalendar(Integer
				        .parseInt(t025IntRtEffDt.substring(0, 4)), Integer
				        .parseInt(t025IntRtEffDt.substring(5, 7)), Integer
				        .parseInt(t025IntRtEffDt.substring(8, 10)));

				if ((dtIntRtEffDt.getTime()).compareTo(dtRcptPerStartDate
				        .getTime()) == 0) {
					newDlrInd = "Y";
				} else {
					newDlrInd = "N";
				}

				String Sharedkey = t000CompanyCode + t025TablePtrSubset
				        + t000ProductPrefix;
				String SharedBy = " ";

				if (sharedPool.containsKey(Sharedkey)) {
					isShared = sharedPool.get(Sharedkey);
				} else {
					try {
						WhereUsedAssistent wua = new WhereUsedAssistent(environment);
						// refactor plan key.
						PlanCriteriaTO planCriteria = new PlanCriteriaTO();
						planCriteria.setEnvironment(environment.getId());
						planCriteria.setCompanyCode(t000CompanyCode);
						planCriteria.setProductPrefix(t000ProductPrefix);
						planCriteria.setTablePtrId("025");
						planCriteria.setTablePtrSubset(t025TablePtrSubset);
						boolean shared = wua.isSharedSubset(planCriteria);
						isShared = new Boolean(shared);
						sharedPool.put(Sharedkey, isShared);
					} catch (Exception e) {
						throw WrapperException.wrap(e);
					}
				}

				if (isShared.booleanValue()) {
					SharedBy = "Y\t";
				} else {
					SharedBy = "N\t";
				}

				String NewColumnsToAdd = newDlrInd;

				if (t024CompanyCode.equals(t010CompanyCode)
				        && t024ProductPrefix.equals(t010ProductPrefix)
				        && t024FundNumber.equals(t010FundNumber)
				        && t024TableSubset.equals(t000TablePtrSubset)) {

					if (finalHeaderRow == null) {
						finalHeaderRow = planHeader + fundHeader
						        + userInputHeader + "Shared\t" + newColumnAdded;
						valueToReturn.addElement(finalHeaderRow);
					}

					StringBuffer bufFinalUserInputRow = new StringBuffer();

					bufFinalUserInputRow.append(renewalEffDate);
					bufFinalUserInputRow.append("\t");
					bufFinalUserInputRow.append(renewalIntRate);
					bufFinalUserInputRow.append("\t");
					bufFinalUserInputRow.append(initialIntRate);
					bufFinalUserInputRow.append("\t");

					String FinalUserInputRow = bufFinalUserInputRow.toString();

					StringBuffer bufFinalDataRow = new StringBuffer();

					bufFinalDataRow.append(planRowData);
					bufFinalDataRow.append(fundRow);
					bufFinalDataRow.append(FinalUserInputRow);
					bufFinalDataRow.append(SharedBy);
					bufFinalDataRow.append(NewColumnsToAdd);

					String finalDataRow = bufFinalDataRow.toString();
					boolean addToVector = true;

					if (otherInfo[1].trim().equals("InterestRateDate")) {

						GregorianCalendar chkIntRateEffDate = new GregorianCalendar(
						        Integer
						                .parseInt(t025IntRtEffDt
						                        .substring(0, 4)), Integer
						                .parseInt(t025IntRtEffDt
						                        .substring(5, 7)), Integer
						                .parseInt(t025IntRtEffDt.substring(8,
						                        10)));

						if (isDateBetween(chkIntRateEffDate,
						        chkInterestFromDate, chkInterestToDate)) {
							addToVector = true;
						} else {
							addToVector = false;
						}
					} else if (otherInfo[1].trim().equals("ReceiptStartDate")) {

						GregorianCalendar chkRcptPerStartDate = new GregorianCalendar(
						        Integer.parseInt(t025RcptPerStartDate
						                .substring(0, 4)), Integer
						                .parseInt(t025RcptPerStartDate
						                        .substring(5, 7)), Integer
						                .parseInt(t025RcptPerStartDate
						                        .substring(8, 10)));

						if (isDateBetween(chkRcptPerStartDate,
						        chkReceiptFromDate, chkReceiptToDate)) {
							addToVector = true;
						} else {
							addToVector = false;
						}
					}

					// filter on Settlment Date Indicator
					if ((addToVector == true)) {
						addToVector = false;
						for (int si = 1; si < settlDateInds.length; si++) {
							if (settlDateInds[si].equals("*")
							        || settlDateInds[si]
							                .equals(t025SettlDateInd)) {
								addToVector = true;
								break;
							}
						}
					}

					if ((addToVector == true)) {
						valueToReturn.addElement(finalDataRow);
					}
				}
			}
		}

		if (mostRecent.trim().equalsIgnoreCase("true")) {

			MainFor: for (int i = 1; i < valueToReturn.size(); i++) {

				String tmpRowData = valueToReturn.elementAt(i);

				IOTokenizer tmpToken = new IOTokenizer(tmpRowData, "\t");

				t000PlanCode = "";
				t000IssueState = "";
				String t000Lob = "";
				String t000EffDate = "";

				t000TablePtrSubset = "";
				String t010Lob = "";
				String t010FundNo = "";
				String t010FundType = "";

				for (int j = 0; j < 27; j++) {
					String strtmpToken = tmpToken.nextToken();

					if ((strtmpToken != null) && (strtmpToken.length() != 0)) {
						strtmpToken = strtmpToken.trim();
					}

					if (j == 3) {
						t000TablePtrSubset = strtmpToken;
					} else if (j == 4) {
						t000PlanCode = strtmpToken;
					} else if (j == 5) {
						t000EffDate = strtmpToken;
					} else if (j == 6) {
						t000Lob = strtmpToken;
					} else if (j == 7) {
						t000IssueState = strtmpToken;
					} else if (j == 13) {
						t010Lob = strtmpToken;
					} else if (j == 14) {
						t010FundNo = strtmpToken;
					} else if (j == 23) {
						t010FundType = strtmpToken;
					}

				}

				// String t025CompanyCode = tmpToken.nextToken();
				// String t025ProductPrefix = tmpToken.nextToken();
				// String t025ProductSuffix = tmpToken.nextToken();
				String t025TablePtrSubset = tmpToken.nextToken();
				String t025IssueState = tmpToken.nextToken();

				String t025RcptPerStartDate = tmpToken.nextToken();

				// String t025IntRtEffDt = tmpToken.nextToken();

				for (int k = i + 1; k < valueToReturn.size(); k++) {

					String intRowData = valueToReturn.elementAt(k);
					IOTokenizer intToken = new IOTokenizer(intRowData, "\t");
					// String NewDate = "";

					String tmpPlanCode = "";
					String tmpStateCode = "";
					String tmpLob = "";
					String tmpEffDate = "";
					String tmpTableSubset = "";
					String tmp10Lob = "";
					String tmpFundNo = "0";
					String tmpFundType = "";

					for (int j = 0; j < 27; j++) {
						String strToken = intToken.nextToken();

						if ((strToken != null) && (strToken.length() != 0)) {
							strToken = strToken.trim();
						}

						if (j == 3) {
							tmpTableSubset = strToken;
						} else if (j == 4) {
							tmpPlanCode = strToken;
						} else if (j == 5) {
							tmpEffDate = strToken;
						} else if (j == 6) {
							tmpLob = strToken;
						} else if (j == 7) {
							tmpStateCode = strToken;
						} else if (j == 13) {
							tmp10Lob = strToken;
						} else if (j == 14) {
							tmpFundNo = strToken;
						} else if (j == 23) {
							tmpFundType = strToken;
						}
					}

					String tmpTablePtrSubset = intToken.nextToken().trim();
					String tmpIssueState = intToken.nextToken().trim();
					String tmpRcptPerStartDate = intToken.nextToken().trim();

					if (t000PlanCode.trim().equals(tmpPlanCode)
					        && t000IssueState.trim().equals(tmpStateCode)
					        && t000Lob.trim().equals(tmpLob)
					        && t000EffDate.trim().equals(tmpEffDate)
					        && t000TablePtrSubset.trim().equals(tmpTableSubset)
					        && t010Lob.trim().equals(tmp10Lob)
					        && t010FundNo.trim().equals(tmpFundNo)
					        && t010FundType.trim().equals(tmpFundType)
					        && t025TablePtrSubset.trim().equals(
					                tmpTablePtrSubset)
					        && t025IssueState.trim().equals(tmpIssueState))
					// t025RcptPerStartDate.trim().equals(tmpRcptPerStartDate))
					{

						GregorianCalendar chkOldIntRate = new GregorianCalendar(
						        Integer.parseInt(t025RcptPerStartDate.trim()
						                .substring(0, 4)), Integer
						                .parseInt(t025RcptPerStartDate.trim()
						                        .substring(4, 6)), Integer
						                .parseInt(t025RcptPerStartDate.trim()
						                        .substring(6, 8)));
						GregorianCalendar chkNewIntRate = new GregorianCalendar(
						        Integer.parseInt(tmpRcptPerStartDate.trim()
						                .substring(0, 4)), Integer
						                .parseInt(tmpRcptPerStartDate.trim()
						                        .substring(4, 6)), Integer
						                .parseInt(tmpRcptPerStartDate.trim()
						                        .substring(6, 8)));

						if ((chkNewIntRate.getTime()).compareTo(chkOldIntRate
						        .getTime()) < 0) {
							valueToReturn.remove(k);
							--k;
						} else if ((chkNewIntRate.getTime())
						        .compareTo(chkOldIntRate.getTime()) > 0) {
							valueToReturn.remove(i);
							--i;
							continue MainFor;
						}

					}
				}
			}
		}

		return valueToReturn;

	}

	private boolean isDateBetween(GregorianCalendar check,
	        GregorianCalendar from, GregorianCalendar to) {

		if (((check.getTime()).compareTo(from.getTime()) >= 0)
		        && ((check.getTime()).compareTo(to.getTime()) <= 0)) {
			return true;
		} else {
			return false;
		}

	}

	private Vector<String> getIssueState(Vector userSelectFundRowWithType,
	        String[] issueSState, String purpose) throws Exception {

		Vector<String> valueToReturn = new Vector<String>();
		Vector<String> valueForFinal = new Vector<String>();

		UpdateInterestRateHelper helper = new UpdateInterestRateHelper(environment);
		Hashtable<String, Vector<Row>> t025RowsPool = new Hashtable<String, Vector<Row>>();
		Hashtable<String, Vector<Row>> tAD3RowsPool = new Hashtable<String, Vector<Row>>();

		
			int fundsize = userSelectFundRowWithType.size();

			MainFor: for (int i = 0; i < fundsize; i++) {
				String FundRow024 = (String) userSelectFundRowWithType
				        .elementAt(i);

				if (FundRow024 != null) {
					IOTokenizer t024row = new IOTokenizer(FundRow024, "\t");
					int lastToken = t024row.countTokens();

					if (lastToken < 29) {
						continue MainFor;
					}

					String fundType = "";
					String companyCode = t024row.nextToken();
					String productPrefix = t024row.nextToken();
					String productSuffix = t024row.nextToken();
					String tableSubset = t024row.nextToken();
					String fundNumber = t024row.nextToken();
					String effDate = t024row.nextToken();
					String guaranteeDuration = "";
					String moneyTableSubset = "";
					String declIntRtTbl = "";
					String table025Pointer = "";

					for (int j = 6; j < (lastToken); j++) {
						String tmpToken = t024row.nextToken();

						if (j == 7) {
							declIntRtTbl = tmpToken;
						}

						if (j == 18) {
							guaranteeDuration = tmpToken;
						}

						if (j == 22) {
							moneyTableSubset = tmpToken;
						}

						fundType = tmpToken;
					}

					table025Pointer = declIntRtTbl;
					Vector<Row> table025Row = new Vector<Row>();
					String ad3TableSubset, t025key, tAD3key, tAD3ThresholdAmount;

					Vector<Row> tableAd3 = new Vector<Row>();

					if (fundType.trim().equals("M")) {
						tAD3key = companyCode.trim() + moneyTableSubset.trim();
						if (tAD3RowsPool.containsKey(tAD3key)) {
							tableAd3 = tAD3RowsPool.get(tAD3key);
						} else {
							tableAd3 = helper.getRowsFromTAD3F(companyCode
							        .trim(), moneyTableSubset.trim());
							tAD3RowsPool.put(tAD3key, tableAd3);
						}

						Row tableAD3row;
						int tablead3size = tableAd3.size();

						for (int l = 0; l < tablead3size; l++) {
							tableAD3row = tableAd3.elementAt(l);

							ad3TableSubset = tableAD3row.getTableSubset();
							guaranteeDuration = tableAD3row
							        .getValueOf(FieldNames.TAD3F_GUARANTEE_DURATION);
							table025Pointer = tableAD3row.getValueOf(FieldNames.TAD3F_DECL_TBL_NUMBER);

							tAD3ThresholdAmount = tableAD3row
							        .getValueOf(FieldNames.TAD3F_THRESHOLD_AMOUNT);

							t025key = companyCode.trim() + productPrefix.trim()
							        + table025Pointer.trim();

							if (t025RowsPool.containsKey(t025key)) {
								table025Row = t025RowsPool
								        .get(t025key);
							} else {
								table025Row = helper
								        .getRowsFromT025X(companyCode.trim(),
								                productPrefix.trim(),
								                table025Pointer.trim());
								t025RowsPool.put(t025key, table025Row);
							}

							StringBuffer bufTableAD3Row = new StringBuffer();

							bufTableAD3Row.append(ad3TableSubset.trim());
							bufTableAD3Row.append("\t");
							bufTableAD3Row.append(guaranteeDuration.trim());
							bufTableAD3Row.append("\t");
							bufTableAD3Row.append(table025Pointer.trim());
							bufTableAD3Row.append("\t");

							String tableAD3Row = bufTableAD3Row.toString();
							String newColumnsToAdd = tAD3ThresholdAmount.trim()
							        + "\t" + effDate.trim() + "\t";
							StringBuffer bufTabel24Row = new StringBuffer();

							bufTabel24Row.append(companyCode.trim());
							bufTabel24Row.append("\t");
							bufTabel24Row.append(productPrefix.trim());
							bufTabel24Row.append("\t");
							bufTabel24Row.append(productSuffix.trim());
							bufTabel24Row.append("\t");
							bufTabel24Row.append(tableSubset.trim());
							bufTabel24Row.append("\t");
							bufTabel24Row.append(fundNumber.trim());
							bufTabel24Row.append("\t");
							bufTabel24Row.append(declIntRtTbl.trim());
							bufTabel24Row.append("\t");
							bufTabel24Row.append(guaranteeDuration.trim());
							bufTabel24Row.append("\t");
							bufTabel24Row.append(moneyTableSubset.trim());
							bufTabel24Row.append("\t");
							bufTabel24Row.append(fundType.trim());
							bufTabel24Row.append("\t");

							String Tabel24Row = bufTabel24Row.toString();

							if (table025Row != null) {
								int table25Size = table025Row.size();

								for (int m = 0; m < table25Size; m++) {
									Row row025 = table025Row
									        .elementAt(m);

									if (purpose.trim().equals("Finish")) {
										String t025TabbedRow = getTabbedRow025(
										        row025, issueSState);

										StringBuffer bufFinalDataRow = new StringBuffer();

										bufFinalDataRow.append(Tabel24Row);
										bufFinalDataRow.append(tableAD3Row);
										bufFinalDataRow.append(t025TabbedRow);
										bufFinalDataRow.append(newColumnsToAdd);

										String finalDataRow = bufFinalDataRow
										        .toString();

										if (t025TabbedRow != null) {
											if (!valueForFinal
											        .contains(finalDataRow)) {
												valueForFinal
												        .addElement(finalDataRow);
											}
										}
									} else {
										String strIssueState = row025
										        .getValueOf(FieldNames.T025X_ISSUE_STATE);

										if (!valueToReturn
										        .contains(strIssueState)) {
											valueToReturn
											        .addElement(strIssueState);
										}
									}
								}
							}
						}
					} else {
						StringBuffer bufTabel24Row = new StringBuffer();

						bufTabel24Row.append(companyCode.trim());
						bufTabel24Row.append("\t");
						bufTabel24Row.append(productPrefix.trim());
						bufTabel24Row.append("\t");
						bufTabel24Row.append(productSuffix.trim());
						bufTabel24Row.append("\t");
						bufTabel24Row.append(tableSubset.trim());
						bufTabel24Row.append("\t");
						bufTabel24Row.append(fundNumber.trim());
						bufTabel24Row.append("\t");
						bufTabel24Row.append(declIntRtTbl.trim());
						bufTabel24Row.append("\t");
						bufTabel24Row.append(guaranteeDuration.trim());
						bufTabel24Row.append("\t");
						bufTabel24Row.append(moneyTableSubset.trim());
						bufTabel24Row.append("\t");
						bufTabel24Row.append(fundType.trim());
						bufTabel24Row.append("\t");

						String Tabel24Row = bufTabel24Row.toString();

						t025key = companyCode.trim() + productPrefix.trim()
						        + table025Pointer.trim();

						if (t025RowsPool.containsKey(t025key)) {
							table025Row = t025RowsPool.get(t025key);
						} else {
							table025Row = helper.getRowsFromT025X(companyCode
							        .trim(), productPrefix.trim(),
							        table025Pointer.trim());
							t025RowsPool.put(t025key, table025Row);
						}
						int t25size = table025Row.size();

						
							for (int m = 0; m < t25size; m++) {
								Row row025 = table025Row
								        .elementAt(m);

								if (row025 != null) {
									String tmpIssueState = row025
									        .getValueOf(FieldNames.T025X_ISSUE_STATE);

									if (!valueToReturn.contains(tmpIssueState)) {
										valueToReturn.addElement(tmpIssueState);
									}

									if (purpose.trim().equals("Finish")) {
										String t025TabbedRow = getTabbedRow025(
										        row025, issueSState);

										if (t025TabbedRow != null) {
											String tableAD3Row = "N/A\tN/A\tN/A\t";
											String newColumnsToAdd = "N/A\t"
											        + effDate.trim() + "\t";

											StringBuffer bufFinalDataRow = new StringBuffer();

											bufFinalDataRow.append(Tabel24Row);
											bufFinalDataRow.append(tableAD3Row);
											bufFinalDataRow
											        .append(t025TabbedRow);
											bufFinalDataRow
											        .append(newColumnsToAdd);

											String finalDataRow = bufFinalDataRow
											        .toString();

											if (!valueForFinal
											        .contains(finalDataRow)) {
												valueForFinal
												        .addElement(finalDataRow);
											}
										}
									}
								}
							}
						
					}
				}
			}

			if (purpose.trim().equals("Finish")) {
				// IOTokenizer token = new
				// IOTokenizer((String)ValueForFinal.elementAt(0),"\t");
				return valueForFinal;
			} else {
				return valueToReturn;
			}
	

		//return null;
	}

	private String getTabbedRow025(Row row025, String[] issueSState) throws Exception {

		String companyCode = row025.getCompanyCode();
		String productPrefix = row025.getProductPrefix();
		String tableSubset = row025.getTableSubset();
		String issueState = row025.getValueOf(FieldNames.T025X_ISSUE_STATE);
		String rcpt_perd_strt_dt = row025.getValueOf(FieldNames.T025X_RCPT_PERD_STRT_DT);
		String int_rt_eff_dt = row025.getValueOf(FieldNames.T025X_INT_RT_EFF_DT);
		String settl_date_ind = row025.getValueOf(FieldNames.T025X_SETTL_DATE_IND);
		String interest_rate = row025.getValueOf(FieldNames.T025X_INTEREST_RATE);

		String valueToReturn = null;

		if (issueSState != null) {
			for (String element : issueSState) {
				if ((element.trim().equalsIgnoreCase("**"))
				        || (element.trim().equalsIgnoreCase(issueState
				                .trim()))) {
					StringBuffer buf = new StringBuffer();

					buf.append(companyCode);
					buf.append("\t");
					buf.append(productPrefix);
					buf.append("\t");
					buf.append(tableSubset);
					buf.append("\t");
					buf.append(issueState);
					buf.append("\t");
					buf.append(rcpt_perd_strt_dt);
					buf.append("\t");
					buf.append(int_rt_eff_dt);
					buf.append("\t");
					buf.append(settl_date_ind);
					buf.append("\t");
					buf.append(interest_rate);
					buf.append("\t");

					return buf.toString();
				}
			}
		}
		return valueToReturn;
	}

	private Vector getUserSelectFundRow(Vector<String> funds, Vector<Row> all024Rows) throws Exception {

		Vector valueToReturn = new Vector();
		UpdateInterestRateHelper helper = new UpdateInterestRateHelper(environment);
		Row table24row = null;

//		String COMPANY_CODE, PRODUCT_PREFIX, PRODUCT_SUFFIX, TABLE_SUBSET, FUND_NUMBER, EFFECTIVE_DATE, 
//		MEMO_CODE, DCLR_INT_RT_TBL, GUAR_INT_RT_TBL, EXCS_INT_EXCL_TBL, INTEREST_IND, 
//		ANNIVERSARY_IND, INT_CALC_MTHD, LEAP_YEAR_DAYS, ROLLOVER_FREQUENCY, ROLLOVER_PERIOD, 
//		NEW_MONEY_IND, GUARANTEE_TYPE, GUARANTEE_DURATION, BONUS_INTEREST_TBL, ROLLOVER_PERCENT,
//		INTEREST_METHOD, MF_THRESHOLD_TBL, SECURE_PERIOD, INCLUSION_PERIOD, EXCLUSION_PERIOD, BONUS_RATE;

		Vector<String> vecT24SelRow = new Vector<String>();
		int fundSize = funds.size();
		int All024RowsSize = all024Rows.size();

		for (int i = 0; i < fundSize; i++) {

			for (int j = 0; j < All024RowsSize; j++) {
				table24row = all024Rows.elementAt(j);

				String company_code = table24row.getCompanyCode();
				String product_prefix = table24row.getProductPrefix();
				String product_suffix = "";// Table24row.getProductSuffix();
				String table_subset = table24row.getTableSubset();
				String fund_number = table24row.getValueOf(FieldNames.T024X_FUND_NUMBER);
				String effective_date = table24row.getValueOf(FieldNames.T024X_EFFECTIVE_DATE);
				String memo_code = table24row.getValueOf(FieldNames.T024X_MEMO_CODE);
				String dclr_int_rt_tbl = table24row.getValueOf(FieldNames.T024X_DCLR_INT_RT_TBL);
				String guar_int_rt_tbl = table24row.getValueOf(FieldNames.T024X_GUAR_INT_RT_TBL);
				String excs_int_excl_tbl = table24row.getValueOf(FieldNames.T024X_EXCS_INT_EXCL_TBL);
				String interest_ind = table24row.getValueOf(FieldNames.T024X_INTEREST_IND);
				String anniversary_ind = table24row.getValueOf(FieldNames.T024X_ANNIVERSARY_IND);
				String int_calc_mthd = table24row.getValueOf(FieldNames.T024X_INT_CALC_MTHD);
				String leap_year_days = table24row.getValueOf(FieldNames.T024X_LEAP_YEAR_DAYS);
				String rollover_freq = table24row.getValueOf(FieldNames.T024X_ROLLOVER_FREQUENCY);
				String rollover_period = table24row.getValueOf(FieldNames.T024X_ROLLOVER_PERIOD);
				String new_money_ind = table24row.getValueOf(FieldNames.T024X_NEW_MONEY_IND);
				String guarantee_type = table24row.getValueOf(FieldNames.T024X_GUARANTEE_TYPE);
				String guarantee_dur = table24row.getValueOf(FieldNames.T024X_GUARANTEE_DURATION);
				String bonus_int_tbl = table24row.getValueOf(FieldNames.T024X_BONUS_INTEREST_TBL);
				String rollover_pct = table24row.getValueOf(FieldNames.T024X_ROLLOVER_PERCENT);
				String interest_method = table24row.getValueOf(FieldNames.T024X_INTEREST_METHOD);
				String mf_thrshold_tbl = table24row.getValueOf(FieldNames.T024X_MF_THRESHOLD_TBL);
				String secure_period = table24row.getValueOf(FieldNames.T024X_SECURE_PERIOD);
				String inclusion_period = table24row.getValueOf(FieldNames.T024X_INCLUSION_PERIOD);
				String exclusion_period = table24row.getValueOf(FieldNames.T024X_EXCLUSION_PERIOD);
				String bonus_rate = table24row.getValueOf(FieldNames.T024X_BONUS_RATE);

				if ((excs_int_excl_tbl != null)
				        && excs_int_excl_tbl.trim().equals("")) {
					excs_int_excl_tbl = "   ";
				}

				if ((new_money_ind != null) && new_money_ind.trim().equals("")) {
					new_money_ind = "   ";
				}

				if ((bonus_int_tbl != null)
				        && bonus_int_tbl.trim().equals("")) {
					bonus_int_tbl = "   ";
				}

				String fundRow = company_code + "\t" + product_prefix + "\t"
				        + product_suffix + "\t" + table_subset + "\t"
				        + fund_number + "\t" + effective_date + "\t"
				        + memo_code + "\t" + dclr_int_rt_tbl + "\t"
				        + guar_int_rt_tbl + "\t" + excs_int_excl_tbl + "\t"
				        + interest_ind + "\t" + anniversary_ind + "\t"
				        + int_calc_mthd + "\t" + leap_year_days + "\t"
				        + rollover_freq + "\t" + rollover_period + "\t"
				        + new_money_ind + "\t" + guarantee_type + "\t"
				        + guarantee_dur + "\t" + bonus_int_tbl + "\t"
				        + rollover_pct + "\t" + interest_method + "\t"
				        + mf_thrshold_tbl + "\t" + secure_period + "\t"
				        + inclusion_period + "\t" + exclusion_period + "\t"
				        + bonus_rate + "\t";

				if ((fund_number != null) && (funds.elementAt(i) != null)) {
					String strFundRow = funds.elementAt(i);
					int dashIndex = strFundRow.indexOf(DASH);
					String userFundNo = strFundRow.substring(0, dashIndex);
					String userTableSubset = strFundRow.substring(++dashIndex);

					if (fund_number.trim().equals(userFundNo.trim())) {
						if (table_subset.trim().equals(userTableSubset.trim())) {
							if (!vecT24SelRow.contains(fundRow)) {
								vecT24SelRow.addElement(fundRow);
							}
						}
					}
				}
			}
		}

		Collections.sort(vecT24SelRow);
		String companyCode = "";
		Vector<Row> vecTable09Rows = new Vector<Row>();
		String fundRow = null;
		IOTokenizer token = null;
		String vecCompanyCode, vecProductPrefix, vecProductSuffix, vecTableSubset, vecFundNumber;

	
		for (int i = 0; i < vecT24SelRow.size(); i++) {
			fundRow = vecT24SelRow.elementAt(i);
			token = new IOTokenizer(fundRow, "\t");
			if (token.countTokens() > 26) {

				vecCompanyCode = token.nextToken();
				vecProductPrefix = token.nextToken();
				vecProductSuffix = token.nextToken();
				vecTableSubset = token.nextToken();
				vecFundNumber = token.nextToken();

				if (!vecCompanyCode.trim().equals(companyCode.trim())) {
					companyCode = vecCompanyCode;
					vecTable09Rows = helper.getRowsFromT009X(companyCode,
					        null);
				}

				for (int k = 0; k < vecTable09Rows.size(); k++) {
					Row Table09Row = vecTable09Rows
					        .elementAt(k);
					String tmpFundNo = Table09Row.getValueOf(FieldNames.T009X_FUND_NUMBER).trim();

					if ((tmpFundNo != null)
					        && vecFundNumber.trim().equals(tmpFundNo)) {
						String fundType = Table09Row.getValueOf(FieldNames.T009X_FUND_TYPE).trim();

						if (fundType.equalsIgnoreCase("F")
						        || fundType.equalsIgnoreCase("M")) {
							if (!valueToReturn.contains(fundRow + "\t"
							        + fundType)) {
								valueToReturn.addElement(fundRow + "\t"
								        + fundType);
							}
						}
					}
				}

			}
		}
	

		return valueToReturn;
	}

	private Vector<Row> getFundFrom024(Vector<PlanRowTO> planRows) throws Exception{

		Vector<Row> rows = new Vector<Row>();
		Vector<String> keys = new Vector<String>();
		UpdateInterestRateHelper helper = new UpdateInterestRateHelper(environment);
		String companyCode, productPrefix, tablePtrSubset, key;

		for (int i = 0; i < planRows.size(); i++) {
			PlanRowTO planRow = planRows.elementAt(i);
			if (!planRow.getTablePtrId().equals("024")) {
				continue;
			}
			
			key = planRow.getCompanyCode() + DASH 
				+ planRow.getProductPrefix() + DASH 
				+ planRow.getTablePtrSubset() + DASH;

			if (!keys.contains(key)) {
				keys.addElement(key);
			}
		}

	
		for (int i = 0; i < keys.size(); i++) {
		
			IOTokenizer token = new IOTokenizer(keys.elementAt(i), DASH);
		
			companyCode = token.nextToken();
			productPrefix = token.nextToken();
			tablePtrSubset = token.nextToken();
			Vector<Row> v = helper.getRowsFromT024X(companyCode, productPrefix,
											   tablePtrSubset);
		
			for (int j = 0; j < v.size(); j++) {
				if (!rows.contains(v.elementAt(j))) {
					rows.addElement(v.elementAt(j));
				}
			}
		}
	
		return rows;

	}
	/*
	private Vector getFundFrom024(Vector PlanData, String Purpose) {

		Vector valueToReturn = new Vector();
		Vector tmpT000Row = new Vector();
		UpdateInterestRateHelper helper = new UpdateInterestRateHelper(environment);
		String companyCode, productPrefix, productSuffix, tableSubset, tablePtrId, concat;

		tablePtrId = "";

		For: for (int i = 0; i < planData.size(); i++) {
			String planRow = (String) planData.elementAt(i);
			IOTokenizer row = new IOTokenizer(planRow, "\t");

			if (row.countTokens() < 8) {
				continue For;
			}

			companyCode = row.nextToken();
			productPrefix = row.nextToken();
			productSuffix = row.nextToken();

			for (int k = 3; k < 7; k++) {
				row.nextToken();
			}

			tableSubset = row.nextToken();
			tablePtrId = row.nextToken();

			if (!tablePtrId.trim().equalsIgnoreCase("024")) {
				continue;
			}

			concat = companyCode + DASH + productPrefix + DASH + tableSubset
			        + DASH;

			if (!tmpT000Row.contains(concat)) {
				tmpT000Row.addElement(concat);
			}
		}

		try {
			for (int i = 0; i < tmpT000Row.size(); i++) {

				IOTokenizer token = new IOTokenizer((String) tmpT000Row
				        .elementAt(i), DASH);

				companyCode = token.nextToken();
				productPrefix = token.nextToken();
				tableSubset = token.nextToken();
				Vector v = helper.getRowsFromT024X(companyCode, productPrefix,
				        tableSubset);

				for (int j = 0; j < v.size(); j++) {
					if (!valueToReturn.contains((Row) v.elementAt(j))) {
						valueToReturn.addElement((Row) v.elementAt(j));
					}
				}
			}
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}

		return valueToReturn;

	}
	*/
	
	private String getPlanCodeAndName(PlanCriteriaTO planCriteria, String purpose) throws Exception {
		StringBuffer planNameKeys = new StringBuffer("");
		
		Vector<String> planRowNameKeys = new Vector<String>();
		Vector<PlanRowTO> planRows = new Vector<PlanRowTO>();
		PlanRowRetriever prr = new PlanRowRetriever(environment);
		Connection planConn = null;
		DBConnMgr dbConnMgr = null;
		try {
			dbConnMgr = DBConnMgr.getInstance();
			planConn = dbConnMgr.getConnection(environment.getId(), DBConnMgr.APPL);

			if (planCriteria.getProductCode().equalsIgnoreCase(Constants.WIZARD_ALL_PRODUCTS)) {
				planCriteria.setProductCode("**");
			}

			ArrayList<PlanRowTO> planRowsTmp = prr.getPlanRowsForIRU(planCriteria, purpose);
			if (planRowsTmp.size() <= 0) {
				throw new Exception("No Plan Rows found");
			}

			PlanRowTO planRow = null;
			String planName;

			Vector<String> planRowKeys = new Vector<String>();
			String planRowKey = null;
			String planRowNameKey = null;
			for (int i = 0; i < planRowsTmp.size(); i++) {
				planRow = planRowsTmp.get(i);
				
				if (purpose.trim().equalsIgnoreCase("Plans")) {
					planRowKey = planRow.getPlanKey("|");
				} else {
					planRowKey = planRow.getPlanRowKey("|");
				}
				if (planRowKeys.contains(planRowKey)) {
					continue;
				} else {
					planRowKeys.add(planRowKey);
				}

				planName = PlanNameAssistent.getPlanName(new PlanTO(planRow), planConn);
				if ((planName == null)) {
					planName = planRow.getPlanCode();
				}
				planRow.setPlanName(planName);
				planRowNameKey = planRow.getPlanRowNameKey("|");
				if (!planRowNameKeys.contains(planRowNameKey)) {
					planRowNameKeys.addElement(planRowNameKey);
					planRows.add(planRow);
					planNameKeys.append(planName + DASH 
							+ planRow.getPlanCode() + DASH
							+ planRow.getIssueState() + DASH 
							+ planRow.getLineOfBusiness() + DASH
							+ planRow.getEffectiveDate() + DASH 
							+ planRow.getCompanyCode() + DASH
							+ planRow.getProductCode() + "\t");
				}
			}
			planRowsTmp = null;
			planRow = null;
			planRowKeys = null;
			planRowKey = null;
			planRowNameKey = null;

			
			}finally{
				dbConnMgr.releaseConnection(planConn);				
			}

			this.planRows = planRows;
			planRows = null;
			planRowNameKeys = null;
			prr = null;
			return planNameKeys.toString();
		}

	/*
	private String getPlanCodeAndName(String companyCode, String productCode,
	        String purpose) throws Exception {

		StringBuffer valueToReturn = new StringBuffer("");

		Vector tmpPlans = new Vector();
		PlanRowRetriever prr = new PlanRowRetriever(environment);
		Connection planConn = null;
	
		try {
	
			planConn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
			ArrayList vctPlanRows = new ArrayList();

			if (productCode.equalsIgnoreCase(Constants.WIZARD_ALL_PRODUCTS)) {
				productCode = "**";
			}

			vctPlanRows = prr.getPlanRowsForIRU(companyCode, productCode,
			        purpose);
			int rows = vctPlanRows.size();

			if (rows <= 0) {
				throw new Exception(
				        "No Plan Rows found in getAllRowsForCompanyCodeAndProductWithWildCard");
			}

			Vector compareString = new Vector();

			String product_code, plan_code, issue_state, lob, effective_date, plan_type, table_ptr_id, table_ptr_subset;

			String concat = "";

			String planRow = null;
			IOTokenizer str = null;

			// AllowVal ao = AllowVal.getInstance();

			for (int i = 0; i < rows; i++) {

				planRow = (String) vctPlanRows.get(i);

				str = new IOTokenizer(planRow, "\t");
				product_code = str.nextToken();
				plan_code = str.nextToken();
				issue_state = str.nextToken();
				lob = str.nextToken();
				effective_date = str.nextToken();
				plan_type = str.nextToken();
				table_ptr_id = str.nextToken();
				table_ptr_subset = str.nextToken();

				if (purpose.trim().equalsIgnoreCase("Plans")) {
					concat = companyCode + DASH + product_code + DASH
					        + plan_code + DASH + issue_state + DASH + lob
					        + DASH + effective_date + DASH + plan_type;
				} else if (purpose.trim().equalsIgnoreCase("Funds")) {
					concat = companyCode + DASH + product_code + DASH
					        + plan_code + DASH + issue_state + DASH + lob
					        + DASH + effective_date + DASH + plan_type + DASH
					        + table_ptr_id + DASH + table_ptr_subset;
				} else if (purpose.trim().equalsIgnoreCase("IssueState")) {
					concat = companyCode + DASH + product_code + DASH
					        + plan_code + DASH + issue_state + DASH + lob
					        + DASH + effective_date + DASH + plan_type + DASH
					        + table_ptr_id + DASH + table_ptr_subset;
				} else if (purpose.trim().equalsIgnoreCase("Finish")) {
					concat = companyCode + DASH + product_code + DASH
					        + plan_code + DASH + issue_state + DASH + lob
					        + DASH + effective_date + DASH + plan_type + DASH
					        + table_ptr_id + DASH + table_ptr_subset;
				}

				if (compareString.contains(concat)) {
					continue;
				} else {
					compareString.add(concat);
				}

				PlanObject po = new PlanObject();
				po.setEnvironment(environment.getId());
				po.setCompany(companyCode);
				po.setProductCode(product_code);
				po.setPlanCode(plan_code);
				po.setIssueState(issue_state);
				po.setLOB(lob);
				po.setEffectiveDate(effective_date);
				po.setPlanType(plan_type);

				String planName = PlanNameAssistent.getPlanName(po, planConn);

				if ((planName == null)) {
					planName = plan_code;
				}

				String planWithNames = companyCode + "\t" + product_code + "\t"
				        + plan_code + "\t" + planName + "\t" + plan_type + "\t"
				        + issue_state + "\t" + lob + "\t" + effective_date
				        + "\t" + table_ptr_id + "\t" + table_ptr_subset + "\t";

				if (!tmpPlans.contains(planWithNames)) {
					tmpPlans.addElement(planWithNames);
					valueToReturn.append(planName + DASH + plan_code + DASH
					        + issue_state + DASH + lob + DASH + effective_date
					        + DASH + companyCode + DASH + product_code + "\t");
				}

			}

			vctPlanRows = null;

		} catch (Exception e) {
			throw e;
		} finally {
			try {
				
				DBConnMgr.getInstance().releaseConnection(planConn);
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		vctPlanRowsWithName = new Vector();
		vctPlanRowsWithName = tmpPlans;
		tmpPlans = null;
		return valueToReturn.toString();
	}
	*/
	
	private Vector<String> getAllFunds(Vector<PlanRowTO> planRows) throws Exception{

		UpdateInterestRateHelper helper = new UpdateInterestRateHelper(environment);
		Vector<String> AllFunds = new Vector<String>();
		Hashtable<String, Vector<Row>> htT10Rows = new Hashtable<String, Vector<Row>>();

	
		String companyCode, productPrefix, tablePtrSubset, tablePtrId;
		Vector<Row> FundRow = new Vector<Row>();

		for (int i = 0; i < planRows.size(); i++) {
			PlanRowTO planRow = planRows.elementAt(i);
			companyCode = planRow.getCompanyCode();
			productPrefix = planRow.getProductPrefix();
			tablePtrId = planRow.getTablePtrId();
			tablePtrSubset = planRow.getTablePtrSubset();
			
			String key = companyCode + productPrefix + tablePtrSubset;

			if (htT10Rows.containsKey(key)) {
				FundRow = htT10Rows.get(key);
			} else {
				FundRow = helper.getRowsFromT010X(companyCode, productPrefix, tablePtrSubset);
				htT10Rows.put(key, FundRow);
			}

			for (int j = 0; j < FundRow.size(); j++) {
				Row T10row = FundRow.elementAt(j);

				String T010XTabbedRow = T10row.getColumnsAsString(Constants.STAB)
										+ "\t" + tablePtrId;

				if (!AllFunds.contains(T010XTabbedRow)) {
					AllFunds.addElement(T010XTabbedRow);
				}
			}
		}

	
		return AllFunds;
	}
	/*
	private Vector getAllFunds(Vector PlanData, String Purpose) {

		UpdateInterestRateHelper helper = new UpdateInterestRateHelper(environment);
		Vector allFunds = new Vector();
		Hashtable htT10Rows = new Hashtable();

		try {
			String vecCompanyCode, vecProductPrefix, vecProductSuffix, vecTablePtr10Subset, vecTablePtrIdOr24Subset;
			Vector fundRow = new Vector();

			For: for (int i = 0; i < planData.size(); i++) {
				String planRow = (String) planData.elementAt(i);

				IOTokenizer row = new IOTokenizer(planRow, "\t");

				if (row.countTokens() < 4) {
					continue For;
				}

				vecCompanyCode = row.nextToken();
				vecProductPrefix = row.nextToken();
				vecProductSuffix = row.nextToken();

				for (int k = 3; k < 7; k++) {
					row.nextToken();
				}

				vecTablePtr10Subset = row.nextToken();
				vecTablePtrIdOr24Subset = row.nextToken();

				String key = vecCompanyCode.trim() + vecProductPrefix.trim()
				        + vecTablePtr10Subset.trim();

				if (htT10Rows.containsKey(key)) {
					fundRow = (Vector) htT10Rows.get(key);
				} else {
					fundRow = helper
					        .getRowsFromT010X(vecCompanyCode.trim(),
					                vecProductPrefix.trim(),
					                vecTablePtr10Subset.trim());
					htT10Rows.put(key, fundRow);
				}

				FundFor: for (int j = 0; j < fundRow.size(); j++) {
					Row T10row = (Row) fundRow.elementAt(j);

					String t010XTabbedRow = T10row
					        .getColumnsAsString(Constants.STAB)
					        + "\t" + vecTablePtrIdOr24Subset;

					if (!allFunds.contains(t010XTabbedRow)) {
						allFunds.addElement(t010XTabbedRow);
					}
				}
			}

		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}
		return allFunds;
	}
	*/

	private Vector<PlanRowTO> getPlanWith10and24Pointers(Vector<PlanRowTO> planRowsTmp) {
		Vector<PlanRowTO> planRows = new Vector<PlanRowTO>();
		Vector<String> planRowKeys = new Vector<String>();

		for (int i = 0; i < planRowsTmp.size(); i++) {
			PlanRowTO planRow10Ptr = planRowsTmp.elementAt(i);
			if (!planRow10Ptr.getTablePtrId().equals("010")) {
				continue;
			}

			for (int j = 0; j < planRowsTmp.size(); j++) {
				PlanRowTO planRow24Ptr = planRowsTmp.elementAt(j);
				if (!planRow24Ptr.getTablePtrId().equals("024")) {
					continue;
				}

				PlanTO plan10Ptr = new PlanTO(planRow10Ptr);
				PlanTO plan24Ptr = new PlanTO(planRow24Ptr);
				if (plan24Ptr.equals(plan10Ptr)) {
					PlanRowTO planRow = new PlanRowTO(planRow10Ptr);
					planRow.setTablePtrId(planRow24Ptr.getTablePtrSubset());
					String planRowKey = planRow.getPlanRowKey("|");
					if (!planRowKeys.contains(planRowKey)) {
						planRowKeys.add(planRowKey);
						planRows.add(planRow);
					}
				}
			}
		}
		planRowKeys = null;
		return planRows;
			}

	private Vector<String> getAllPlanAndFunds(PlanCriteriaTO planCriteria, Vector<PlanRowTO> planRowsTmp)throws Exception {

		UpdateInterestRateHelper helper = new UpdateInterestRateHelper(environment);

		Vector<String> fundAndPlanRowForEachFundNumber = new Vector<String>();
		Vector<Row> fundRow = new Vector<Row>();
		Vector<Row> vecTable09Rows = null; 

	//	try {

			vecTable09Rows = helper.getRowsFromT009X(planCriteria.getCompanyCode(), null);

			//Collections.sort(planRowsTmp);

			Vector<PlanRowTO> planRows = getPlanWith10and24Pointers(planRowsTmp);

			for (int i = 0; i < planRows.size(); i++) {
				PlanRowTO planRow = planRows.elementAt(i);
				String planInfoForT10 = planRow.getCompanyCode() + "\t"
										+ planRow.getProductPrefix() + "\t"
										+ planRow.getProductSuffix() + "\t"
										+ planRow.getTablePtrSubset() + "\t"
										+ planRow.getPlanCode() + "\t"
										+ planRow.getEffectiveDate() + "\t"
										+ planRow.getLineOfBusiness() + "\t"
										+ planRow.getIssueState() + "\t";
				fundRow = helper.getRowsFromT010X(planRow.getCompanyCode(),
												  planRow.getProductPrefix(),
												  planRow.getTablePtrId());

				for (int k = 0; k < fundRow.size(); k++) {

					Row T10row = fundRow.elementAt(k);
					String nFundNumber = T10row.getValueOf(FieldNames.T010X_FUND_NUMBER);

					if ((nFundNumber != null)
					        && (!nFundNumber.trim().equals("0"))) {
						String fndCompanyCode = T10row.getCompanyCode();
						String fndProductPrefix = T10row.getProductPrefix();
						String fndProductSuffix = "";// T10row.getProductSuffix();
						String fndTablePtrSubset = T10row.getTableSubset();
						String fndStatutoryCode = T10row.getValueOf(FieldNames.T010X_STATUTORY_CODE);
						String fndlob = T10row.getValueOf(FieldNames.T010X_LINE_OF_BUSINESS);
						String fndFundNumber = nFundNumber;

						String fndToAdd = fndCompanyCode.trim() + "\t"
						        + fndProductPrefix.trim() + "\t"
						        + fndProductSuffix.trim() + "\t"
						        + fndTablePtrSubset.trim() + "\t"
						        + fndStatutoryCode.trim() + "\t"
						        + fndlob.trim() + "\t" + fndFundNumber.trim()
						        + "\t";
						String rowToAdd = planInfoForT10 + fndToAdd;

						for (int l = 0; l < vecTable09Rows.size(); l++) {
							Row Table09Row = vecTable09Rows
							        .elementAt(l);
							String tmpFundNo = Table09Row.getValueOf(FieldNames.T009X_FUND_NUMBER)
							        .trim();

							if ((tmpFundNo != null)
							        && fndFundNumber.trim().equals(tmpFundNo)) {
								String fundType = Table09Row.getValueOf(FieldNames.T009X_FUND_TYPE)
								        .trim();

								if (fundType.equalsIgnoreCase("F")
								        || fundType.equalsIgnoreCase("M")) {
									if (!fundAndPlanRowForEachFundNumber
									        .contains(rowToAdd)) {
										fundAndPlanRowForEachFundNumber
										        .addElement(rowToAdd);
									}
				}
					}
				}
			}
		}
	}
		//} catch (Exception e) {}
		
		Collections.sort(fundAndPlanRowForEachFundNumber);

		return fundAndPlanRowForEachFundNumber;
	}
	/*
	private Vector getAllPlanAndFunds(Vector tmpPlanData, String companyCode) {

		UpdateInterestRateHelper helper = new UpdateInterestRateHelper(environment);

		Vector fundAndPlanRowForEachFundNumber = new Vector();
		Vector fundRow = new Vector();
		Vector vecTable09Rows = null;

		try {

			vecTable09Rows = helper.getRowsFromT009X(companyCode, null);

			Collections.sort(tmpPlanData);

			Vector planData = getPlanWith10and24Pointers(tmpPlanData);

			for (int i = 0; i < planData.size(); i++) {
				String planRow = (String) planData.elementAt(i);
				IOTokenizer row = new IOTokenizer(planRow, "\t");

				String iCompanyCode = row.nextToken();
				String iProductPrefix = row.nextToken();
				String iProductSuffix = row.nextToken();
				String iPlanCode = row.nextToken();
				String iEffectiveDate = row.nextToken();
				String ilob = row.nextToken();
				String iIssueState = row.nextToken();
				String t010TablePtrSubset = row.nextToken();
				String t024TablePtrSubset = row.nextToken();

				String planInfoForT10 = iCompanyCode.trim() + "\t"
				        + iProductPrefix.trim() + "\t" + iProductSuffix.trim()
				        + "\t" + t024TablePtrSubset.trim() + "\t"
				        + iPlanCode.trim() + "\t" + iEffectiveDate.trim()
				        + "\t" + ilob.trim() + "\t" + iIssueState.trim() + "\t";

				fundRow = helper.getRowsFromT010X(iCompanyCode.trim(),
				        iProductPrefix.trim(), t010TablePtrSubset.trim());

				for (int k = 0; k < fundRow.size(); k++) {

					Row T10row = (Row) fundRow.elementAt(k);
					String nFundNumber = T10row.getValueOf(FieldNames.T010X_FUND_NUMBER);

					if ((nFundNumber != null)
					        && (!nFundNumber.trim().equals("0"))) {
						String fndCompanyCode = T10row.getCompanyCode();
						String fndProductPrefix = T10row.getProductPrefix();
						String fndProductSuffix = "";// T10row.getProductSuffix();
						String fndTablePtrSubset = T10row.getTableSubset();
						String fndStatutoryCode = T10row.getValueOf(FieldNames.T010X_STATUTORY_CODE);
						String fndlob = T10row.getValueOf(FieldNames.T010X_LINE_OF_BUSINESS);
						String fndFundNumber = nFundNumber;

						String fndToAdd = fndCompanyCode.trim() + "\t"
						        + fndProductPrefix.trim() + "\t"
						        + fndProductSuffix.trim() + "\t"
						        + fndTablePtrSubset.trim() + "\t"
						        + fndStatutoryCode.trim() + "\t"
						        + fndlob.trim() + "\t" + fndFundNumber.trim()
						        + "\t";
						String rowToAdd = planInfoForT10 + fndToAdd;

						for (int l = 0; l < vecTable09Rows.size(); l++) {
							Row Table09Row = (Row) vecTable09Rows
							        .elementAt(l);
							String tmpFundNo = Table09Row.getValueOf(FieldNames.T009X_FUND_NUMBER)
							        .trim();

							if ((tmpFundNo != null)
							        && fndFundNumber.trim().equals(tmpFundNo)) {
								String fundType = Table09Row.getValueOf(FieldNames.T009X_FUND_TYPE)
								        .trim();

								if (fundType.equalsIgnoreCase("F")
								        || fundType.equalsIgnoreCase("M")) {
									if (!fundAndPlanRowForEachFundNumber
									        .contains(rowToAdd)) {
										fundAndPlanRowForEachFundNumber
										        .addElement(rowToAdd);
									}
								}
							}
						}

					}
				}
			}
		} catch (Exception e) {
		}

		return fundAndPlanRowForEachFundNumber;
	}
	*/

	private TreeMap<String, String> getFundCode(Vector<String> allFundRows,int maxFundDigits) throws Exception{

		TreeMap<String, String> valueToReturn = new TreeMap<String, String>();
		Vector<Row> vecTable09Rows = new Vector<Row>();
		String companyCode = "";
		UpdateInterestRateHelper helper = new UpdateInterestRateHelper(environment);

	

			for (int i = 0; i < allFundRows.size(); i++) {

				String fundRow = allFundRows.elementAt(i);

				String[] tokens = fundRow.split("\t");
				String vecCompanyCode = tokens[0];
				String fundNumber = tokens[8];
				String t024TableSubset = tokens[10].trim();

				if (!vecCompanyCode.trim().equals(companyCode.trim())) {
					companyCode = vecCompanyCode;
					vecTable09Rows = helper.getRowsFromT009X(companyCode, null);
				}

				for (int k = 0; k < vecTable09Rows.size(); k++) {
					Row table09Row = vecTable09Rows.elementAt(k);
					String tmpFundNo = table09Row.getValueOf(FieldNames.T009X_FUND_NUMBER).trim();

					if ((tmpFundNo != null) && fundNumber.trim().equals(tmpFundNo)) 
					{
						String fundType = table09Row.getValueOf(FieldNames.T009X_FUND_TYPE).trim();
						if (fundType.equalsIgnoreCase("F")  || fundType.equalsIgnoreCase("M")) 
						{
							fundNumber = Utils.rightJustify(fundNumber,maxFundDigits);
							String fndToAdd = fundNumber + DASH  + t024TableSubset;
							if (!valueToReturn.containsKey(fndToAdd)) {
								valueToReturn.put(fndToAdd,fndToAdd);
							}
						}
						break;
					}
				}
				
			}
	

		return valueToReturn;
	}
	
	
	private Vector<String> getFundCode(Vector<String> allFundRows) throws Exception {
	
			Vector<String> valueToReturn = new Vector<String>();
			Vector<Row> vecTable09Rows = new Vector<Row>();
			String companyCode = "";
			UpdateInterestRateHelper helper = new UpdateInterestRateHelper(environment);
	
	
	
				for (int i = 0; i < allFundRows.size(); i++) {
	
					String fundRow = allFundRows.elementAt(i);
	
					String[] tokens = fundRow.split("\t");
					String vecCompanyCode = tokens[0];
					String fundNumber = tokens[8];
					String t024TableSubset = tokens[10].trim();
	
					if (!vecCompanyCode.trim().equals(companyCode.trim())) {
						companyCode = vecCompanyCode;
						vecTable09Rows = helper.getRowsFromT009X(companyCode, null);
					}
	
					for (int k = 0; k < vecTable09Rows.size(); k++) {
						Row table09Row = vecTable09Rows
						        .elementAt(k);
						String tmpFundNo = table09Row.getValueOf(FieldNames.T009X_FUND_NUMBER).trim();
	
						if ((tmpFundNo != null)
						        && fundNumber.trim().equals(tmpFundNo)) {
							String fundType = table09Row.getValueOf(FieldNames.T009X_FUND_TYPE).trim();
	
							if (fundType.equalsIgnoreCase("F")
							        || fundType.equalsIgnoreCase("M")) {
								String fndToAdd = fundNumber + DASH
								        + t024TableSubset;
								if (!valueToReturn.contains(fndToAdd)) {
									valueToReturn.addElement(fndToAdd);
								}
							}
							break;
						}
					}
					
				}
	
			return valueToReturn;
	}

	private Vector<PlanRowTO> getPlanInfo(PlanCriteriaTO planCriteria, String[] states)throws Exception {
		Vector<PlanRowTO> planRows = new Vector<PlanRowTO>();
		Vector<String> planRowKeys = new Vector<String>();
		Vector<PlanRowTO> planRowsTmp = this.planRows;
		String companyCode = planCriteria.getCompanyCode();
		String productCode = planCriteria.getProductCode();
		boolean isAllStates = false;

	//	try {
			for (String state : states) {
				if (state.trim().startsWith("**")) {
					isAllStates = true;
					break;
				}
			}
			
			for (int i = 1; i < states.length; i++) {

	
				for (int j = 0; j < planRowsTmp.size(); j++) {
					PlanRowTO planRow = planRowsTmp.elementAt(j);
					boolean isRowToAdd = false;
					boolean isAllProducts = false;

					if (productCode.equals("**")) {
						isAllProducts = true;
					}

					if (states[i] != null) {
						if (planCriteria.getProductSuffix().equals("*")) {
							if (planRow.getCompanyCode().equals(companyCode) && 
									(
										isAllProducts ||
										planRow.getProductPrefix().equals(planCriteria.getProductPrefix())
									) && 
								planRow.getIssueState().equals(states[i])) {
								isRowToAdd = true;
							}
						} else if (planRow.getCompanyCode().equals(companyCode)
								&& planRow.getProductCode().equals(productCode)
								&& planRow.getIssueState().equals(states[i])) {
								isRowToAdd = true;
							}

						if (isRowToAdd || isAllStates) {
							String planRowKey = planRow.getPlanRowKey("\t");
							if (!planRowKeys.contains(planRowKey)) {
								planRowKeys.addElement(planRowKey);
								planRows.addElement(planRow);
							}
						}
					}
				}
			}
	//	} catch (Exception e) {}
		return planRows;
	}
	/*
	private Vector getPlanInfo(String[] CompanyCode, String[] ProductCode,
							   String[] State, Vector AllPlans,
							   String Purpose) {

		String company = companyCode[1].trim();
		String product = productCode[1].trim();
		Vector valueToReturn = new Vector();
		boolean isAllStates = false;

		try {
			for (int i = 0; i < state.length; i++) {
				if (state[i].trim().startsWith("**")) {
					isAllStates = true;
					break;
				}
			}
			MainFor: for (int i = 1; i < state.length; i++) {

				For: for (int j = 0; j < allPlans.size(); j++) {

					String row = (String) allPlans.elementAt(j);
					IOTokenizer AllPlanToken = new IOTokenizer(row, "\t");

					String vecCompanyCode = AllPlanToken.nextToken(); // company
					String vecProductCode = AllPlanToken.nextToken(); // product_code
					String vecPlanCode = AllPlanToken.nextToken(); // PlanCode
					String planName = AllPlanToken.nextToken(); 
					String planType = AllPlanToken.nextToken();
					String vecIssueState = AllPlanToken.nextToken(); // issue_state
					String veclob = AllPlanToken.nextToken(); // lob
					String vecEffectiveDate = AllPlanToken.nextToken(); // effective_date
					String vecTablePtrId = AllPlanToken.nextToken(); // table_ptr_id
					String vecTablePtrSubset = AllPlanToken.nextToken(); // table_ptr_subset

					String productPrefix = null;
					boolean isRowToAdd = false;
					boolean isAllProducts = false;

					if (product.trim().substring(1).equals(
					        HighValueHandler.getAsterisks(1))) {
						productPrefix = product.trim().substring(0, 1);
					}

					if (product.trim().equals("**")) {
						isAllProducts = true;
					}

					if (state[i] != null) {
						if (productPrefix != null) {
							if (vecCompanyCode.trim().equalsIgnoreCase(company)
							        && (vecProductCode.trim().substring(0, 1)
							                .equalsIgnoreCase(productPrefix) || isAllProducts)
							        && vecIssueState.trim().equalsIgnoreCase(
							                state[i])) {
								isRowToAdd = true;
							}
						} else if (vecCompanyCode.trim().equalsIgnoreCase(
						        company)
						        && vecProductCode.trim().equalsIgnoreCase(
						                product)
						        && vecIssueState.trim().equalsIgnoreCase(
						                state[i])) {
							isRowToAdd = true;
						}

						if (isRowToAdd || isAllStates) {
							StringBuffer bufaddToVector = new StringBuffer();

							bufaddToVector.append(vecCompanyCode);
							bufaddToVector.append("\t");
							bufaddToVector.append(vecProductCode.trim()
							        .substring(0, 1));
							bufaddToVector.append("\t");
							bufaddToVector.append(vecProductCode.trim()
							        .substring(1, 2));
							bufaddToVector.append("\t");
							bufaddToVector.append(vecPlanCode);
							bufaddToVector.append("\t");
							bufaddToVector.append(vecEffectiveDate);
							bufaddToVector.append("\t");
							bufaddToVector.append(veclob);
							bufaddToVector.append("\t");
							bufaddToVector.append(vecIssueState);
							bufaddToVector.append("\t");
							bufaddToVector.append(vecTablePtrSubset);
							bufaddToVector.append("\t");
							bufaddToVector.append(vecTablePtrId);
							bufaddToVector.append("\t");

							String addToVector = bufaddToVector.toString();

							if (!valueToReturn.contains(addToVector)) {
								valueToReturn.addElement(addToVector);
							}
						}
					}
				}
			}
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}
		return valueToReturn;
	}
	*/
	
	private Vector<PlanRowTO> getPlansFromArray(String[] Plans) {
		Vector<PlanRowTO> planRows = new Vector<PlanRowTO>();
		Vector<String> planRowKeys = new Vector<String>();
		Vector<PlanRowTO> planRowsTmp = this.planRows;
		boolean isAllPlans = false;

	
		for (int i = 1; i < Plans.length; i++) {
			if (Plans[i].startsWith("******")) {
				isAllPlans = true;
				break;
			}
		}
	//	try {

			For:
			for (int i = 1; i < Plans.length; i++) {
				if ((Plans[i] != null) && (planRowsTmp != null)) {
					IOTokenizer PlanToken = new IOTokenizer(Plans[i].replaceAll("---", "~"), "~");
					String planName = "";
					String planCode = "";
					String issueState = "";
					String lineOfBusiness = "";
					String effectiveDate = "";
					String companyCode = "";
					String productCode = "";

					if (!isAllPlans) {
						if (PlanToken.countTokens() < 7) {
							continue For;
						}
						planName = PlanToken.nextToken();             // PlanName
						planCode = PlanToken.nextToken();                    // PlanCode
						issueState = PlanToken.nextToken();                  // issue_state
						lineOfBusiness = PlanToken.nextToken();                         // lob
						effectiveDate = PlanToken.nextToken();               // effective_date
						companyCode = PlanToken.nextToken();                 // company
						productCode = PlanToken.nextToken();                 // product_code
					}

					for (int j = 0; j < planRowsTmp.size(); j++) {

						PlanRowTO planRow = planRowsTmp.elementAt(j);
						if (isAllPlans || (
								planRow.getCompanyCode().equals(companyCode) &&
								planRow.getProductCode().equals(productCode) &&
								planRow.getPlanCode().equals(planCode) &&
								planRow.getPlanName().equals(planName) &&
								planRow.getIssueState().equals(issueState) &&
								planRow.getLineOfBusiness().equals(lineOfBusiness) &&
								planRow.getEffectiveDate().equals(effectiveDate) )) {

							String planRowKey = planRow.getPlanRowKey("\t");
							if (!planRowKeys.contains(planRowKey)) {
								planRowKeys.addElement(planRowKey);
								planRows.addElement(planRow);
							}
						}
					}
				}
			}
	//	} catch (Exception e) {}

		return planRows;
	}
	/*
	private Vector getPlansFromArray(String[] Plans, Vector AllPlans,
									 String Purpose) {

		Vector ValueToReturn = new Vector();
		boolean isAllPlans = false;

		AllFor: for (int i = 1; i < plans.length; i++) {
			if (plans[i].startsWith("******")) {
				isAllPlans = true;
				break;
			}
		}
		try {

			For: for (int i = 1; i < plans.length; i++) {
				if ((plans[i] != null) && (allPlans != null)) {
					IOTokenizer planToken = new IOTokenizer(plans[i], "---");
					String strPlanName = "";
					String strPlanCode = "";
					String strIssueState = "";
					String strlob = "";
					// String strusrArea = "";
					String strEffectiveDate = "";
					String strCompanyCode = "";
					String strProductCode = "";

					if (!isAllPlans) {
						if (planToken.countTokens() < 7) {
							continue For;
						}

						strPlanName = planToken.nextToken().trim(); // PlanName
						strPlanCode = planToken.nextToken(); // PlanCode
						strIssueState = planToken.nextToken(); // issue_state
						strlob = planToken.nextToken(); // lob
						// strusrArea = PlanToken.nextToken(); // user area
						strEffectiveDate = planToken.nextToken(); // effective_date
						strCompanyCode = planToken.nextToken(); // company
						strProductCode = planToken.nextToken(); // product_code

						// if (strlob != null) {
						// if (strlob.trim().equals("***")) {
						// strlob = Constants.HIGHVALUES_3_BYTES;
						// }
						// }
						//
						// if (strIssueState != null) {
						// if (strIssueState.trim().equals("***")) {
						// strIssueState = Constants.HIGHVALUES_3_BYTES;
						// }
						// }
					}

					for (int j = 0; j < allPlans.size(); j++) {

						String tmpPlanRow = (String) allPlans.elementAt(j);

						IOTokenizer allPlanToken = new IOTokenizer(tmpPlanRow,
						        "\t");

						String vecCompanyCode = allPlanToken.nextToken(); // company
						String vecProductCode = allPlanToken.nextToken(); // product_code
						String vecPlanCode = allPlanToken.nextToken(); // PlanCode
						String vecPlanName = allPlanToken.nextToken(); // PlanName
						allPlanToken.nextToken(); //plan type
						String vecIssueState = allPlanToken.nextToken(); // issue_state
						String veclob = allPlanToken.nextToken(); // lob
						String vecEffectiveDate = allPlanToken.nextToken(); // effective_date
						String vecTablePtrId = allPlanToken.nextToken(); // table_ptr_id
						String vecTablePtrSubset = allPlanToken.nextToken(); // table_ptr_subset

						if ((vecCompanyCode.trim().equalsIgnoreCase(
						        strCompanyCode.trim())
						        && vecProductCode.trim().equalsIgnoreCase(
						                strProductCode.trim())
						        && vecPlanCode.trim().equalsIgnoreCase(
						                strPlanCode.trim())
						        && vecPlanName.trim().equalsIgnoreCase(
						                strPlanName.trim())
						        && vecIssueState.trim().equalsIgnoreCase(
						                strIssueState.trim())
						        && veclob.trim()
						                .equalsIgnoreCase(strlob.trim()) && vecEffectiveDate
						        .trim().equalsIgnoreCase(
						                strEffectiveDate.trim()))
						        || isAllPlans) {

							StringBuffer bufaddToVector = new StringBuffer();

							bufaddToVector.append(vecCompanyCode);
							bufaddToVector.append("\t");
							bufaddToVector.append(vecProductCode.trim()
							        .substring(0, 1));
							bufaddToVector.append("\t");
							bufaddToVector.append(vecProductCode.trim()
							        .substring(1, 2));
							bufaddToVector.append("\t");
							bufaddToVector.append(vecPlanCode);
							bufaddToVector.append("\t");
							bufaddToVector.append(vecEffectiveDate);
							bufaddToVector.append("\t");
							bufaddToVector.append(veclob);
							bufaddToVector.append("\t");
							bufaddToVector.append(vecIssueState);
							bufaddToVector.append("\t");
							bufaddToVector.append(vecTablePtrSubset);
							bufaddToVector.append("\t");
							bufaddToVector.append(vecTablePtrId);
							bufaddToVector.append("\t");

							String addToVector = bufaddToVector.toString();

							if (!ValueToReturn.contains(addToVector)) {
								ValueToReturn.addElement(addToVector);
							}
						}
					}
				}
			}
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}

		return ValueToReturn;

	}
	*/

	private String getIOData() throws Exception {

	
		Hashtable<String, String>companies = WizardUtils.getCompaniesWithViewAuthority(environment.getAssistent().getCompanyCodesAndNames(),user,environment.getId());
		return "COMPANY_CODE" + "\t" + new ConvertToString().hashToString(companies)+"\n";
		
//		String compCodeData = "";
//		
//		TreeMap<String, String> temp = new TreeMap<String, String>(environment.getAssistent().getCompanyCodesAndNames());
//		
//		String companyCodes = hashToString(temp);
//
//		compCodeData = "COMPANY_CODE\t" + companyCodes;
//		
//
//		return compCodeData + "\n";
	}


	public String hashToString(Hashtable ht) throws Exception {

		StringBuffer toSend = new StringBuffer();

	
		Enumeration hashKeys = ht.keys();

		if (ht.isEmpty()) {
			return "";

		}

		while (hashKeys.hasMoreElements()) {
			String key = (String) hashKeys.nextElement();
			String value = (String) ht.get(key);

			if (key != null) {
				key = key.trim();
			}

			if (value != null) {
				value = value.trim();
				if (value.equalsIgnoreCase("null")) {
					toSend = toSend.append(key + "\t");
				} else {
					toSend = toSend.append(key + DASH + value + "\t");
				}
			} else {
				toSend = toSend.append(key + "\t");
			}
		}
		

		return toSend.toString();
	}
	
	public String hashToString(TreeMap ht) throws Exception {

		StringBuffer toSend = new StringBuffer();

	
		Iterator hashKeys = ht.keySet().iterator();

		if (ht.isEmpty()) {
			return "";

		}

		while (hashKeys.hasNext()) {
			String key = (String) hashKeys.next();
			String value = (String) ht.get(key);

			if (key != null) {
				key = key.trim();
			}

			if (value != null) {
				value = value.trim();
				if (value.equalsIgnoreCase("null")) {
					toSend = toSend.append(key + "\t");
				} else {
					toSend = toSend.append(key + DASH + value + "\t");
				}
			} else {
				toSend = toSend.append(key + "\t");
			}
		}
		

		return toSend.toString();
	}

	
	public String saveToWip(String wipdata) throws InvalidDataException {
		return "";
	}


	public void setParam(String projectName, User user, Environment environment,
	        String activeCompany) {

		this.company = activeCompany;
		this.environment = environment;
		this.user = user;
	}

	public Environment getEnvironment() {
		return environment;
	}
	public void setEnvironment(Environment environment) {
		this.environment = environment;
	}
}
