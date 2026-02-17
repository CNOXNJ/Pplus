/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.wizards;

import java.sql.Connection;
import java.util.*;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.IOTokenizer;
import com.csc.fsg.life.pw.web.avm.PlanNameAssistent;
import com.csc.fsg.life.pw.web.config.*;
import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.*;

/* Modifications: ENH761, T0103, T0091, CCCV-E501, ENH961 ,T0120*/
// CCCV-E501 - remove commented references to productSystem
// ENH961 - improve exception handling

/**
 * Class IRTWizardManager
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class IRTWizardManager implements WizardManager {

	private Environment environment;

	//private String company;

	private Vector<PlanRowTO> planRows;
	//private ArrayList vctPlanRows = null;

	//private Vector vctPlanRowsWithName = null;

	private Vector<String> resIntAllData = null;

	private static final String DASH = "~";

	private User user = null;
	public IRTWizardManager() {
	}

	
	public String loadData() throws EmptyDataException {

		String ioData = null;
		// AllowVal ao = AllowVal.getInstance();
		String helpToSend = "HelpURL\t ";

		try {
			ioData = getIOData();
			helpToSend += "COMPANY_CODE\t "
			        + WizardUtils.getHelpURL(environment.getId(),"COMPANY_CODE", "T000X") + "\t ";
			helpToSend += "PRODUCT_CODE\t "
			        + WizardUtils.getHelpURL(environment.getId(),"PRODUCT_PREFIX", "T060X") + "\t ";
			helpToSend += "ISSUE_YEAR\t "
			        + WizardUtils.getHelpURL(environment.getId(),"ISSUE_YEAR", "T060X") + "\t ";
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
		return ioData + "\n" + helpToSend + "\n";
	}

	/**
	 * Method getResIntAllData
	 * 
	 * @return
	 */

	public Vector<String> getResIntAllData() {
		return resIntAllData;
	}

	private Vector<String[]> parseParams(String data) {

		Vector<String[]> paramList = new Vector<String[]>();
		StringTokenizer lineToken = new StringTokenizer(data, "\n");

		try {
			while (lineToken.hasMoreTokens()) {
				String line = lineToken.nextToken();
				StringTokenizer elementToken = new StringTokenizer(line, "\t");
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
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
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

	public String getData(String field, String params) {

		if (field.trim().equalsIgnoreCase("Products")) {
			try {
				ConvertToString cts = new ConvertToString();
				StringTokenizer str = new StringTokenizer(params, "\t");
				String company = str.nextToken();
		
				String pcode = cts.hashToString(WizardUtils.getAVList(environment.getId(), company, null, null, "PRODUCT_CODE"));
				StringBuffer sbf = new StringBuffer();

				str = new StringTokenizer(pcode, "\t");
				while (str.hasMoreTokens()) {
					String prod = str.nextToken();

					if ((prod.substring(0, 1).startsWith("A"))) {
						//no payouts
						if (!prod.substring(1,2).equals("5"))
							sbf.append(prod + "\t");
					}
				}
				pcode = sbf.toString();
				pcode = pcode.replace('-', '~');

				return "PRODUCT_CODE\t" + pcode + "\n";

			} catch (Exception e) {
				handleException(e);
			}
		}

		resIntAllData = new Vector<String>();
		String result = "No Data Found";
		Vector<String[]> resultData = null;

		if (params != null) {
			resultData = parseParams(params.trim());
		}

		try {

			if (field.trim().equalsIgnoreCase("Plans")) {
				String[] companyCode = resultData.elementAt(0);
				String[] productCode = resultData.elementAt(1);

				if ((companyCode == null) && (productCode == null)) {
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
					init = "PLANS\t" + "******" + DASH + "All Plans" + "\t"
					        + planCodeAndName;
				}
				return init;
			} else if (field.equalsIgnoreCase("Funds")) {
				String[] companyCode = resultData.elementAt(0);
				String[] productCode = resultData.elementAt(1);
				String[] plans = resultData.elementAt(2);

				Vector<PlanRowTO> uniquePlans = new Vector<PlanRowTO>();

				PlanCriteriaTO planCriteria = new PlanCriteriaTO();
				planCriteria.setEnvironment(environment.getId());
				planCriteria.setCompanyCode(companyCode[1]);
				planCriteria.setProductCode(productCode[1]);
				getPlanCodeAndName(new PlanCriteriaTO(planCriteria), "Funds");

				if ((plans[0] != null)
				        && (plans[0].trim().equalsIgnoreCase("Plans"))) {
					uniquePlans = getPlansFromArray(plans);
					//uniquePlans = getPlansFromArray(Plans, vctPlanRowsWithName,"Funds");
				} else {
					throw new Exception("Plan information is incorrect ");
				}

				// For Table 010
				Vector<Row> allFunds = getAllFunds(uniquePlans);
				Vector<String> FundCode = getFundCode(allFunds);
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
				
					ProductObject prodObj = ProductManager.getInstance().getProduct(environment.getProductSystem());
					String defaultFund = String.valueOf(prodObj.getDefaultFund());
					if (fundCode.trim().equalsIgnoreCase(defaultFund)) {
						fundName = "Default Fund";

					}

					if ((fundName != null) && (fundName.trim().length() > 0)) {
						fundCodeAndName += fundCode + DASH + fundName + "\t";
					} // if
					else {

						fundCodeAndName += fundCode + DASH + " " + "\t";
					}

				} // for

				String init = "NODATA";

				if ( (fundCodeAndName.trim().length() > 0)) {
					init = "Funds" + "\t" + fundCodeAndName;
				}

				return init;

			} // Funds
			else if (field.equalsIgnoreCase("Finish")) {

				String[] companyCode = resultData.elementAt(0);
				String[] productCode = resultData.elementAt(1);
				String[] plans = resultData.elementAt(2);
				String[] funds = resultData.elementAt(3);
				String[] otherInfo = resultData.elementAt(4);

				Vector<PlanRowTO> uniquePlans = new Vector<PlanRowTO>();

				PlanCriteriaTO planCriteria = new PlanCriteriaTO();
				planCriteria.setEnvironment(environment.getId());
				planCriteria.setCompanyCode(companyCode[1]);
				planCriteria.setProductCode(productCode[1]);
				getPlanCodeAndName(new PlanCriteriaTO(planCriteria), "Finish");
				//getPlanCodeAndName(CompanyCode[1], ProductCode[1], "Finish", ea.getSchemaName());

				if ((plans[0] != null)
				        && (plans[0].trim().equalsIgnoreCase("Plans"))) {
					uniquePlans = getPlansFromArray(plans);
					//uniquePlans = getPlansFromArray(plans, vctPlanRowsWithName,
					//        "Finish");
				} else {
					throw new Exception("Plan information is incorrect ");
				}

				Vector<String> finalData = getFinalData(uniquePlans, funds, otherInfo);

				resIntAllData = finalData;

			}
		} catch (Exception ec) {
			handleException(ec);
		}

		return result;
	}

	private String getPlanCodeAndName(PlanCriteriaTO planCriteria, String purpose)  throws Exception{
		Vector<String> planRowNameKeys = new Vector<String>();
		Vector<PlanRowTO> planRows = new Vector<PlanRowTO>();
		StringBuffer planNameKeys = new StringBuffer("");
		PlanRowRetriever prr = new PlanRowRetriever(environment);
		Connection planConn = null;
		DBConnMgr dbConnMgr = null;
		try {
			dbConnMgr = DBConnMgr.getInstance();
			planConn = dbConnMgr.getConnection(environment.getId(),DBConnMgr.APPL);

			if (planCriteria.getProductCode().equalsIgnoreCase(Constants.WIZARD_ALL_PRODUCTS)) {
				planCriteria.setProductCode("**");
			}
			ArrayList<PlanRowTO> planRowsTmp = prr.getPlanRowsForIRT(planCriteria);
			if (planRowsTmp.size() <= 0) {
				throw new Exception("No Plan Rows found.");
			}

			PlanRowTO planRow = null;
			String planName;
			Vector<String> planRowKeys = new Vector<String>();
			String planRowKey = null;
			String planRowNameKey = null;
			for (int i = 0; i < planRowsTmp.size(); i++) {
				planRow = planRowsTmp.get(i);
				planRowKey = null;
				if (purpose.trim().equalsIgnoreCase("Plans")) {
					planRowKey = planRow.getPlanKey("|");
				} else if (
						purpose.trim().equalsIgnoreCase("Funds") &&
						planRow.getTablePtrId() != null &&
						planRow.getTablePtrId().equals("A59")
					) {
					planRowKey = planRow.getPlanRowKey("|");
				} else if (
						purpose.trim().equalsIgnoreCase("Finish") &&
						planRow.getTablePtrId() != null &&
							(
								planRow.getTablePtrId().equals("A59") ||
								planRow.getTablePtrId().equals("024")
							)
						) {
					planRowKey = planRow.getPlanRowKey("|");
				}
				if (planRowKey == null) {
					continue;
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

		
		} finally {
		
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
	        String purpose) {

		String valueToReturn = "";
		Vector tmpPlans = new Vector();
		PlanRowRetriever ppr = new PlanRowRetriever(environment);
		Connection planConn = null;
		DBConnMgr dbConnMgr = null;
		try {
			dbConnMgr = DBConnMgr.getInstance();
			planConn = dbConnMgr.getConnection(environment.getId(),DBConnMgr.APPL);
			vctPlanRows = new ArrayList();
			vctPlanRows.add("All Plans");

			if (productCode.equalsIgnoreCase(Constants.WIZARD_ALL_PRODUCTS)) {
				productCode = "**";
			}
			vctPlanRows = ppr.getPlanRowsForIRT(companyCode.trim(), productCode
			        .trim());

			if (vctPlanRows.size() <= 0) {
				throw new Exception(
				        "No Plan Rows found in getAllRowsForCompanyCodeAndProductWithWildCard");
			}

			vctPlanRows.trimToSize();
			vctPlanRowsWithName = new Vector();

			int Rows = vctPlanRows.size();

			String product_code, plan_code, issue_state, lob, effective_date, plan_type, table_ptr_id, table_ptr_subset;
			String concat = " ";
			Vector compareString = new Vector();
			// AllowVal ao = AllowVal.getInstance();
			IOTokenizer str = null;
			String planRow = null;

			for (int i = 0; i < Rows; i++) {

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

				str = null;
				if (purpose.trim().equalsIgnoreCase("Plans")) {
					concat = companyCode + DASH + product_code + DASH
					        + plan_code + DASH + issue_state + DASH + lob
					        + DASH + effective_date + DASH + plan_type;
				} else if (purpose.trim().equalsIgnoreCase("Funds")) {
					if ((table_ptr_id != null)
					        && (table_ptr_id.trim().equalsIgnoreCase("A59"))) {
						concat = companyCode + DASH + product_code + DASH
						        + plan_code + DASH + issue_state + DASH + lob
						        + DASH + effective_date + DASH + plan_type
						        + DASH + table_ptr_id + DASH + table_ptr_subset;
					} else {
						continue;
					}
				} else if (purpose.trim().equalsIgnoreCase("Finish")) {
					if ((table_ptr_id != null)
					        && (table_ptr_id.trim().equalsIgnoreCase("A59") || table_ptr_id
					                .trim().equalsIgnoreCase("024"))) {
						concat = companyCode + DASH + product_code + DASH
						        + plan_code + DASH + issue_state + DASH + lob
						        + DASH + effective_date + DASH + plan_type
						        + DASH + table_ptr_id + DASH + table_ptr_subset;

					} else {
						continue;
					}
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

				String planName = null;

				try {

					planName = PlanNameAssistent.getPlanName(po, planConn);
				} catch (Exception e) {
					throw WrapperException.wrap(e);
				} finally {
					String PlanWithNames = "";

					if ((planName != null) && (planName.trim().length() > 0)) {
						PlanWithNames = companyCode + "\t " + product_code
						        + "\t " + plan_code + "\t " + planName + "\t "
						        + plan_type + "\t " + issue_state + "\t " + lob
						        + "\t " + effective_date + "\t " + table_ptr_id
						        + "\t " + table_ptr_subset + "\t ";
						valueToReturn += planName + DASH + plan_code + DASH
						        + issue_state + DASH + lob + DASH
						        + effective_date + DASH + companyCode + DASH
						        + product_code + "\t";
					} else {
						PlanWithNames = companyCode + "\t " + product_code
						        + "\t " + plan_code + "\t " + plan_code + "\t "
						        + plan_type + "\t " + issue_state + "\t " + lob
						        + "\t " + effective_date + "\t " + table_ptr_id
						        + "\t " + table_ptr_subset + "\t ";
						valueToReturn += plan_code + DASH + plan_code + DASH
						        + issue_state + DASH + lob + DASH
						        + effective_date + DASH + companyCode + DASH
						        + product_code + "\t";
					}

					if (!tmpPlans.contains(PlanWithNames)) {
						tmpPlans.addElement(PlanWithNames);
					}
				}
			}
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		} finally {
			try {
				if (planConn != null)
					dbConnMgr.releaseConnection(planConn);
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}
		vctPlanRowsWithName = tmpPlans;
		return valueToReturn;
	} // m-getPlanCodeAndName
	*/
	
	private Vector<Row> getAllFunds(Vector<PlanRowTO> planRows) throws Exception{
		ReserveInterestRateHelper helper = new ReserveInterestRateHelper(environment);
		Vector<Row> AllFunds = new Vector<Row>();
		Hashtable<String, Vector<Row>> htT59Rows = new Hashtable<String, Vector<Row>>();


			String companyCode, productPrefix, productSuffix, tablePtrSubset;
			Vector<Row> FundRow = new Vector<Row>();

			for (int i = 0; i < planRows.size(); i++) {
				PlanRowTO planRow = planRows.elementAt(i);
				companyCode = planRow.getCompanyCode();
				productPrefix = planRow.getProductPrefix();
				productSuffix = planRow.getProductSuffix();
				tablePtrSubset = planRow.getTablePtrSubset();
				
				String key = companyCode + tablePtrSubset;

				if (htT59Rows.containsKey(key)) {
					FundRow = htT59Rows.get(key);
				} else {
					FundRow = helper.getRowsFromTA59F(companyCode, tablePtrSubset);
					htT59Rows.put(key, FundRow);
				}

				Vector<Row> fundRow60 = new Vector<Row>();
				Vector<Row> tmpFundRow60 = new Vector<Row>();

				Hashtable<String, Vector<Row>> htT60Rows = new Hashtable<String, Vector<Row>>();
				String t59CompanyCode, t59TableSubset;

				for (int j = 0; j < FundRow.size(); j++) {
					Row T59row = FundRow.elementAt(j);

					t59CompanyCode = T59row.getCompanyCode();
					t59TableSubset = T59row.getValueOf(FieldNames.TA59F_INTEREST_RATE_TBL);
					String key60 = t59CompanyCode.trim()
					        + t59TableSubset.trim();

					if (htT60Rows.containsKey(key60)) {
						tmpFundRow60 = htT60Rows.get(key60);
						fundRow60 = getT060WithProduct(tmpFundRow60, null,
						        productPrefix.trim(), productSuffix.trim());

					} else {

						tmpFundRow60 = helper.getRowsFromT060X(t59CompanyCode
						        .trim(), t59TableSubset.trim());
						htT60Rows.put(key60, tmpFundRow60);
						fundRow60 = getT060WithProduct(tmpFundRow60, null,
						        productPrefix.trim(), productSuffix.trim());
					}

					for (int k = 0; k < fundRow60.size(); k++) {
						Row t060Xrow = fundRow60.elementAt(k);

						if (!AllFunds.contains(t060Xrow)) {
							AllFunds.addElement(t060Xrow);
						}

					} // for
				}
			}
	
		return AllFunds;
	}

	/*
	private Vector getAllFunds(Vector PlanData) {

		ReserveInterestRateHelper helper = new ReserveInterestRateHelper(environment);
		Vector allFunds = new Vector();

		try {
			// Input: CompanyCode\tProductPrefix\tProductSuffix\tTablePtrSubset
			String vecCompanyCode, vecProductPrefix, vecProductSuffix, vecTablePtrSubset;
			Vector fundRow = new Vector();
			Hashtable htT59Rows = new Hashtable();

			For: for (int i = 0; i < planData.size(); i++) {
				String planRow = (String) planData.elementAt(i);
				StringTokenizer row = new StringTokenizer(planRow, "\t");

				if (row.countTokens() < 4) {
					continue For;
				}

				vecCompanyCode = row.nextToken();
				vecProductPrefix = row.nextToken();
				vecProductSuffix = row.nextToken();
				vecTablePtrSubset = row.nextToken();
				String key = vecCompanyCode.trim() + vecTablePtrSubset.trim();

				if (htT59Rows.containsKey(key)) {
					fundRow = (Vector) htT59Rows.get(key);
				} else {
					fundRow = helper.getRowsFromTA59F(vecCompanyCode.trim(),
					        vecTablePtrSubset.trim());
					htT59Rows.put(key, fundRow);
				}

				Vector fundRow60 = new Vector();
				Vector tmpFundRow60 = new Vector();

				Hashtable htT60Rows = new Hashtable();
				String t59CompanyCode, t59TableSubset;

				for (int j = 0; j < fundRow.size(); j++) {
					Row T59row = (Row) fundRow.elementAt(j);

					t59CompanyCode = T59row.getCompanyCode();
					t59TableSubset = T59row.getValueOf(FieldNames.TA59F_INTEREST_RATE_TBL);
					String key60 = t59CompanyCode.trim()
					        + t59TableSubset.trim();

					if (htT60Rows.containsKey(key60)) {
						tmpFundRow60 = (Vector) htT60Rows.get(key60);
						fundRow60 = getT060WithProduct(tmpFundRow60, null,
						        vecProductPrefix.trim(), vecProductSuffix
						                .trim());

					} else {

						tmpFundRow60 = helper.getRowsFromT060X(t59CompanyCode
						        .trim(), t59TableSubset.trim());
						htT60Rows.put(key60, tmpFundRow60);
						fundRow60 = getT060WithProduct(tmpFundRow60, null,
						        vecProductPrefix.trim(), vecProductSuffix
						                .trim());
					}

					for (int k = 0; k < fundRow60.size(); k++) {
						Row t060Xrow = (Row) fundRow60.elementAt(k);

						if (!allFunds.contains(t060Xrow)) {
							allFunds.addElement(t060Xrow);
						}

					} // for

				} // for
			} // for

		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}
		return allFunds;
	} // m-getAllFunds
	*/

	private Vector<Row> getT060WithProduct(Vector<Row> tmpFundRow60, String[] funds,
	        String productPrefix, String productSuffix) throws Exception {

		boolean prefixMatch = false;
		Vector<Row> retVal = new Vector<Row>();

		for (int i = 0; i < tmpFundRow60.size(); i++) {
			Row row = tmpFundRow60.elementAt(i);

			if (productPrefix == null) {
				prefixMatch = true;
			} else {

				// if (productPrefix.trim().equals(getHighValueChar(1))) {
				if (HighValueHandler.isAllAsterisks(productPrefix)) {
					prefixMatch = true;
				} else {
					if (productPrefix.trim().equals(
					        row.getProductPrefix().trim())) {
						prefixMatch = true;
					} else {
						prefixMatch = false;
					}
				}
			}

			boolean suffixMatch = false;

			if (productSuffix == null) {
				suffixMatch = true;
			} else {

				
				if (HighValueHandler.isAllAsterisks(productSuffix)) {
					suffixMatch = true;
				}
				
			}

			// Do not check for suffix while matching rows in table 10
			suffixMatch = true;

			if (funds == null) {
				if (prefixMatch && suffixMatch) {
					retVal.addElement(row);
				}
			} else {
				for (String fund : funds) {
					if (prefixMatch && suffixMatch) {
						if (fund.trim().equals(row.getValueOf(FieldNames.T060X_FUND_NUMBER))) {
							retVal.addElement(row);

						}
					}
				}
			}
		}

		retVal.trimToSize();

		if (funds != null) {
			int SameRows = 0;

			for (int i = 0; i < retVal.size(); i++) {
				Row rowFirst = retVal.elementAt(i);
				int maxYear = Integer.parseInt(rowFirst.getValueOf(FieldNames.T060X_ISSUE_YEAR).trim());

				if (i != retVal.size() - 1) {

					Row rowSecond = retVal.elementAt(++i);

					--i;
					// println("getT060WithProduct inside if");
					if (rowFirst.getCompanyCode().trim().equals(
					        rowSecond.getCompanyCode().trim())
					        && rowFirst.getProductPrefix().trim().equals(
					                rowSecond.getProductPrefix().trim())
					        // &&
					        // rowFirst.getProductSuffix().trim().equals(rowSecond.getProductSuffix().trim())
					        && rowFirst.getTableSubset().trim().equals(
					                rowSecond.getTableSubset().trim())
					        && rowFirst.getValueOf(FieldNames.T060X_FUND_NUMBER).trim().equals(
					                rowSecond.getValueOf(FieldNames.T060X_FUND_NUMBER).trim())
					        && rowFirst.getValueOf(FieldNames.T060X_EFFECTIVE_DATE).trim().equals(
					                rowSecond.getValueOf(FieldNames.T060X_EFFECTIVE_DATE).trim())
					        && rowFirst.getValueOf(FieldNames.T060X_ISSUE_STATE).trim().equals(
					                rowSecond.getValueOf(FieldNames.T060X_ISSUE_STATE).trim())) {

					

							int currYear = Integer.parseInt(rowSecond
							        .getValueOf(FieldNames.T060X_ISSUE_YEAR).trim());

							if (maxYear > currYear) {
								retVal.remove(i + 1);
								--i;
							} else {
								String fMaxPolicyYear = rowFirst
								        .getValueOf(FieldNames.T060X_MAX_POLICY_YEAR).trim();
								String sMaxPolicyYear = rowSecond
								        .getValueOf(FieldNames.T060X_MAX_POLICY_YEAR).trim();

								if ((maxYear == currYear)
								        && (fMaxPolicyYear
								                .equals(sMaxPolicyYear))) {
									retVal.remove(i);
									i = i - (SameRows + 1);
									SameRows = 0;

								}

								if ((maxYear == currYear)
								        && (!fMaxPolicyYear
								                .equals(sMaxPolicyYear))) {
									++SameRows;
								}

								if (maxYear != currYear) {
									retVal.remove(i);
									i = i - (SameRows + 1);
									SameRows = 0;

								}
							}

						
					}
				}
			}
		}

		return retVal;

	} // m-getT060WithProduct

	private Vector<PlanRowTO> getPlanWith59and24Pointers(Vector<PlanRowTO> planRowsTmp) throws Exception{
		Vector<PlanRowTO> planRows = new Vector<PlanRowTO>();
		Vector<String> planRowKeys = new Vector<String>();

		for (int i = 0; i < planRowsTmp.size(); i++) {
			PlanRowTO planRowA59Ptr = planRowsTmp.elementAt(i);
			if (!planRowA59Ptr.getTablePtrId().equals("A59")) {
				continue;
			}
			/*
			String PlanRow = (String) planRowsTmp.elementAt(i);
			StringTokenizer row = new StringTokenizer(PlanRow, "\t");
			if (row.countTokens() < 8) {
				// println("Finish : not 8 params passed from plan data");
				continue MainFor;
			}

			String iCompanyCode = row.nextToken();
			String iProductPrefix = row.nextToken();
			String iProductSuffix = row.nextToken();
			String iTablePtrSubset = row.nextToken();
			String iPlanCode = row.nextToken();
			String iEffectiveDate = row.nextToken();
			String ilob = row.nextToken();
			String iIssueState = row.nextToken();
			String iTablePtrId = row.nextToken();

			if (!iTablePtrId.trim().equals("A59")) {
				continue;
			}
			*/
			for (int j = 0; j < planRowsTmp.size(); j++) {
				PlanRowTO planRow24Ptr = planRowsTmp.elementAt(j);
				if (!planRow24Ptr.getTablePtrId().equals("024")) {
					continue;
				}
				/*
				String tmpPlanRow = (String) planRowsTmp.elementAt(j);
				StringTokenizer tmprow = new StringTokenizer(tmpPlanRow, "\t");

				if (tmprow.countTokens() < 8) {
					continue SubFor;
				}

				String companyCode = tmprow.nextToken();
				String productPrefix = tmprow.nextToken();
				String productSuffix = tmprow.nextToken();
				String tablePtrSubset = tmprow.nextToken();
				String planCode = tmprow.nextToken();
				String effectiveDate = tmprow.nextToken();
				String lob = tmprow.nextToken();
				String issueState = tmprow.nextToken();
				String tablePtrId = tmprow.nextToken();

				if (!tablePtrId.trim().equals("024")) {
					continue;
				}
				*/
				PlanTO planA59Ptr = new PlanTO(planRowA59Ptr);
				PlanTO plan24Ptr = new PlanTO(planRow24Ptr);
				if (plan24Ptr.equals(planA59Ptr)) {
					PlanRowTO planRow = new PlanRowTO(planRowA59Ptr);
					planRow.setTablePtrId(planRow24Ptr.getTablePtrSubset());
					String planRowKey = planRow.getPlanRowKey("|");
					if (!planRowKeys.contains(planRowKey)) {
						planRowKeys.add(planRowKey);
						planRows.add(planRow);
					}
				}
				/*

				if (companyCode.equals(iCompanyCode)
				        && productPrefix.equals(iProductPrefix)
				        && productSuffix.equals(iProductSuffix)
				        && planCode.equals(iPlanCode)
				        && effectiveDate.equals(iEffectiveDate)
				        && lob.equals(ilob) && issueState.equals(iIssueState)) {
					String planInfo = iCompanyCode.trim() + "\t"
					        + iProductPrefix.trim() + "\t"
					        + iProductSuffix.trim() + "\t" + iPlanCode.trim()
					        + "\t" + iEffectiveDate.trim() + "\t" + ilob.trim()
					        + "\t" + iIssueState.trim() + "\t"
					        + iTablePtrSubset.trim() + "\t"
					        + tablePtrSubset.trim() + "\t";

					if (!valueToReturn.contains(planInfo)) {
						valueToReturn.add(planInfo);
					}
				} // if
				*/
			} // for

		} // mainfor

		planRowKeys = null;
		return planRows;
	} // m-getPlanWith59and24Pointers

	private Vector<String> getFinalData(Vector<PlanRowTO> planRowsTmp, String[] funds,
	        String[] otherInfo) throws Exception {

		String issueYear = otherInfo[2];

		Vector<PlanRowTO> planRows = getPlanWith59and24Pointers(planRowsTmp);

		ReserveInterestRateHelper helper = new ReserveInterestRateHelper(environment);
		Vector<String> valueToReturn = new Vector<String>();

		String finalHeader = "COMPANY_CODE\t" + "PLAN_CODE\t"
		        + "PRODUCT_CODE\t" + "ISSUE_STATE_000\t" + "LINE_OF_BUSINESS\t"
		        + "EFFECTIVE_DATE_000\t" + "TABLE_SUBSET\t" + "SHARED_BY\t"
		        + "FUND_TYPE\t" + "FUND_NUMBER\t" + "FAV_CODE\t"
		        + "EFFECTIVE_DATE\t" + "ISSUE_STATE\t" + "ISSUE_YEAR\t"
		        + "NEW_ISSUE_YEAR\t" + "MAX_POLICY_YEAR\t"
		        + "MAX_POLICY_DURATION\t" + "GUARANTEE_DURATION\t"
		        + "GUAR_INTEREST_RATE\t" + "NEW_GUAR_INT_RATE\t"
		        + "STAT_INTEREST_RATE\t" + "NEW_STAT_INT_RATE\t"
		        + "GAAP_INTEREST_RATE\t" + "NEW_GAAP_INT_RATE\t"
		        + "TAX_INTEREST_RATE\t" + "NEW_TAX_INT_RATE";

		valueToReturn.addElement(finalHeader);



			Vector<Row> fundRow = new Vector<Row>();
			Hashtable<String, Vector<Row>> htT59Rows = new Hashtable<String, Vector<Row>>();
			Hashtable<String, Vector<Row>> htT60Rows = new Hashtable<String, Vector<Row>>();
			Hashtable<String, Vector<Row>> htT24Rows = new Hashtable<String, Vector<Row>>();
			Hashtable<String, Vector<Row>> htT009Rows = new Hashtable<String, Vector<Row>>();
			Boolean isShared = new Boolean(false);
			Hashtable<String, Boolean> sharedPool = new Hashtable<String, Boolean>();

			for (int i = 0; i < planRows.size(); i++) {
				PlanRowTO planRow = planRows.elementAt(i);
				/*
				String PlanRow = (String) planRows.elementAt(i);
				StringTokenizer row = new StringTokenizer(PlanRow, "\t");
				if (row.countTokens() < 8) {
					continue MainFor;
				}

				String iCompanyCode = row.nextToken();
				String iProductPrefix = row.nextToken();
				String iProductSuffix = row.nextToken();
				String iPlanCode = row.nextToken();
				String iEffectiveDate = row.nextToken();
				iEffectiveDate = convertDateToOutput(iEffectiveDate);
				String ilob = row.nextToken();
				String iIssueState = row.nextToken();

				String tA59TablePtrSubset = row.nextToken();
				String t024TablePtrSubset = row.nextToken();
				*/
				
				String companyCode = planRow.getCompanyCode();
				String productPrefix = planRow.getProductPrefix();
				String productSuffix = planRow.getProductSuffix();
				String planCode = planRow.getPlanCode();
				String issueState = planRow.getIssueState();
				String lineOfBusiness = planRow.getLineOfBusiness();
				String effectiveDate = planRow.getEffectiveDate();
				String tablePtrId = planRow.getTablePtrId();
				String tablePtrSubset = planRow.getTablePtrSubset();
				
				String key = companyCode + tablePtrSubset;

				//String key = iCompanyCode.trim() + tA59TablePtrSubset.trim();

				if (htT59Rows.containsKey(key)) {
					fundRow = htT59Rows.get(key);
				} else {
					fundRow = helper.getRowsFromTA59F(companyCode, tablePtrSubset);
					htT59Rows.put(key, fundRow);
				}

				String t59CompanyCode = "";
				String t59TableSubset = "";

				String t60FundNumber = "0";
				String t60Fav_Code = "";
				String t60TableSubset = "";
				String t60EffectiveDate = "";
				String t60IssueState = "";
				String t60IssueYear = "0";
				String t60MaxPolicyYear = "0";
				String t60GuarInterestRate = "0";
				String t60StatInterestRate = "0";
				String t60GaapInterestRate = "0";
				String t60TaxInterestRate = "0";

				for (int j = 0; j < fundRow.size(); j++) {

					Vector<Row> tmpFundRow60 = new Vector<Row>();
					Vector<Row> fundRow60 = new Vector<Row>();

					Row T59row = fundRow.elementAt(j);

					t59CompanyCode = T59row.getCompanyCode();
					t59TableSubset = T59row.getValueOf(FieldNames.TA59F_INTEREST_RATE_TBL);

					String key60 = t59CompanyCode.trim()
					        + t59TableSubset.trim();

					if (htT60Rows.containsKey(key60)) {
						tmpFundRow60 = htT60Rows.get(key60);
						fundRow60 = getT060WithProduct(tmpFundRow60, funds,
						        productPrefix, productSuffix);
					} else {
						tmpFundRow60 = helper.getRowsFromT060X(t59CompanyCode
						        .trim(), t59TableSubset.trim());
						htT60Rows.put(key60, tmpFundRow60);
						fundRow60 = getT060WithProduct(tmpFundRow60, funds,
						        productPrefix, productSuffix);
					}

					Vector<Row> tmpFundRow24 = new Vector<Row>();
					Vector<Row> fundRow024 = new Vector<Row>();
					Vector<Row> fundTypeRow09 = new Vector<Row>();

					for (int k = 0; k < fundRow60.size(); k++) {
						Row t060Xrow = fundRow60.elementAt(k);

						t60FundNumber = t060Xrow.getValueOf(FieldNames.T060X_FUND_NUMBER).trim();
						t60Fav_Code = t060Xrow.getValueOf(FieldNames.T060X_FAV_CODE).trim();
						t60EffectiveDate = t060Xrow.getValueOf(FieldNames.T060X_EFFECTIVE_DATE).trim();
						t60EffectiveDate = convertDateToOutput(t60EffectiveDate);
						t60IssueState = t060Xrow.getValueOf(FieldNames.T060X_ISSUE_STATE).trim();
						t60IssueYear = t060Xrow.getValueOf(FieldNames.T060X_ISSUE_YEAR).trim();
						t60MaxPolicyYear = t060Xrow.getValueOf(FieldNames.T060X_MAX_POLICY_YEAR).trim();

						t60GuarInterestRate = t060Xrow.getValueOf(FieldNames.T060X_GUAR_INTEREST_RATE)
						        .trim();
						t60StatInterestRate = t060Xrow.getValueOf(FieldNames.T060X_STAT_INTEREST_RATE)
						        .trim();
						t60GaapInterestRate = t060Xrow.getValueOf(FieldNames.T060X_GAAP_INTEREST_RATE)
						        .trim();
						t60TaxInterestRate = t060Xrow.getValueOf(FieldNames.T060X_TAX_INTEREST_RATE)
						        .trim();
						t60TableSubset = t060Xrow.getTableSubset().trim();

						String key09 = companyCode.trim();
						String t09FundType = "";

						if (htT009Rows.containsKey(key09)) {
							fundTypeRow09 = htT009Rows.get(key09);
						} else {
							fundTypeRow09 = helper.getRowsFromT009X(
							        companyCode.trim(), null);
							htT009Rows.put(key09, fundTypeRow09);
						}
						for (int l = 0; l < fundTypeRow09.size(); l++) {
							Row t009Xrow = fundTypeRow09
							        .elementAt(l);

							if ((t009Xrow.getValueOf(FieldNames.T009X_FUND_NUMBER) != null)
							        && (t009Xrow.getValueOf(FieldNames.T009X_FUND_NUMBER)
							                .equals(t60FundNumber.trim()))) {
								t09FundType = t009Xrow.getValueOf(FieldNames.T009X_FUND_TYPE);

								break;
							}
						} // for T009

						String key24 = companyCode + tablePtrSubset;

						String t24GuarDura = "0";

						if (htT24Rows.containsKey(key24)) {
							tmpFundRow24 = htT24Rows.get(key24);
							fundRow024 = getT024WithProduct(tmpFundRow24,
							        productPrefix, t60FundNumber.trim());

						} else {
							tmpFundRow24 = helper.getRowsFromT024X(companyCode, tablePtrSubset);
							htT24Rows.put(key24, tmpFundRow24);
							fundRow024 = getT024WithProduct(tmpFundRow24,
							        productPrefix, t60FundNumber.trim());
						}
						// If u get more than one row get the recent one depand
						// on effective date

						GregorianCalendar effDate = null;
						GregorianCalendar tmpDate = null;
						String tmpt24EffDate = "";

						for (int l = 0; l < fundRow024.size(); l++) {
							Row t024Xrow = fundRow024
							        .elementAt(l);

							tmpt24EffDate = t024Xrow.getValueOf(FieldNames.T024X_EFFECTIVE_DATE);

							if ((tmpt24EffDate != null)
							        && (tmpt24EffDate.trim().length() >= 7)) {
								tmpt24EffDate = tmpt24EffDate.trim();
								tmpDate = new GregorianCalendar(
								        Integer.parseInt(tmpt24EffDate
								                .substring(0, 4)), Integer
								                .parseInt(tmpt24EffDate
								                        .substring(5, 7)),
								        Integer.parseInt(tmpt24EffDate
								                .substring(9)));

								if (effDate != null) {
									if ((tmpDate.getTime()).after((effDate
									        .getTime()))) {
										t24GuarDura = t024Xrow
										        .getValueOf(FieldNames.T024X_GUARANTEE_DURATION);
										effDate = tmpDate;
									}
								} else {
									t24GuarDura = t024Xrow
									        .getValueOf(FieldNames.T024X_GUARANTEE_DURATION);
									effDate = tmpDate;
								}
							}
						} // for T024
						// }//for T060

						String Sharedkey = companyCode.trim()
						        + tablePtrSubset.trim()
						        + productPrefix.trim();

						String SharedBy = "";

						if (sharedPool.containsKey(Sharedkey)) {
							isShared = sharedPool.get(Sharedkey);
						} else {
						
								// refactor plan key.
								PlanCriteriaTO planCriteria = new PlanCriteriaTO();
								planCriteria.setEnvironment(environment.getId());
								planCriteria.setCompanyCode(companyCode);
								planCriteria.setProductPrefix(productPrefix);
								planCriteria.setTablePtrId("A59");
								planCriteria.setTablePtrSubset(tablePtrId);
								WhereUsedAssistent wua = new WhereUsedAssistent(environment);
								boolean shared = wua.isSharedSubset(planCriteria);
								isShared = new Boolean(shared);
								sharedPool.put(Sharedkey, isShared);
						
						}

						if (isShared.booleanValue()) {
							SharedBy = "Y";
						} else {
							SharedBy = "N";
						}

						String uNewIssueYear = issueYear;

						String uMaxPoiDur = t60MaxPolicyYear;

						String uCurrGuarRate = t60GuarInterestRate;
						String uNewGuarRate = t60GuarInterestRate;

						String uCurrStateRate = t60StatInterestRate;
						String uNewStateRate = t60StatInterestRate;

						String uCurrGaapRate = t60GaapInterestRate;
						String uNewGaapRate = t60GaapInterestRate;

						String uCurrTaxRate = t60TaxInterestRate;
						String uNewTaxRate = t60TaxInterestRate;

						String finalData = companyCode + "\t" + planCode
								+ "\t" + productPrefix + productSuffix + "\t"
								+ issueState + "\t" + lineOfBusiness + "\t"
								+ effectiveDate + "\t" + t60TableSubset + "\t"
						        + SharedBy + "\t" + t09FundType + "\t"
						        + t60FundNumber + "\t" + t60Fav_Code + "\t"
						        + t60EffectiveDate + "\t" + t60IssueState
						        + "\t" + t60IssueYear + "\t" + uNewIssueYear
						        + "\t" + t60MaxPolicyYear + "\t" + uMaxPoiDur
						        + "\t" + t24GuarDura + "\t" + uCurrGuarRate
						        + "\t" + uNewGuarRate + "\t" + uCurrStateRate
						        + "\t" + uNewStateRate + "\t" + uCurrGaapRate
						        + "\t" + uNewGaapRate + "\t" + uCurrTaxRate
						        + "\t" + uNewTaxRate;

						if (!valueToReturn.contains(finalData)) {
							valueToReturn.addElement(finalData);

						}
					} // for T060
				} // for T060
			} // for PLan

			for (int m = 0; m < valueToReturn.size(); m++) {
				String tmp = valueToReturn.elementAt(m);
				StringTokenizer t = new StringTokenizer(tmp, "\t");
			}

		
		return valueToReturn;
	} // m-getFinalData

	/*
	 * Output format can't look like a date or Excel will convert it
	 */
	private String convertDateToOutput(String dbDate) {
		return dbDate.substring(0, 4) + dbDate.substring(5, 7)
		        + dbDate.substring(8);
	}

	private Vector<Row> getT024WithProduct(Vector<Row> tmpFundRow24,
	        String productPrefix, String t60FundNumber) throws Exception{

		Vector<Row> retVal = new Vector<Row>();

		for (int i = 0; i < tmpFundRow24.size(); i++) {
			Row row = tmpFundRow24.elementAt(i);

			boolean prefixMatch = false;

			if (productPrefix == null) {
				prefixMatch = true;
			} else {
				// **
				// if (productPrefix.trim().equals(getHighValueChar(1))) {
				if (HighValueHandler.isAllAsterisks(productPrefix)) {
					prefixMatch = true;
				} else {
					if (productPrefix.trim().equals(
					        row.getProductPrefix().trim())) {
						prefixMatch = true;
					} else {
						prefixMatch = false;
					}
				}
			}

			if (prefixMatch) {
				if (t60FundNumber.trim().equals(row.getValueOf(FieldNames.T024X_FUND_NUMBER).trim())) {
					retVal.addElement(row);
				}
			}

		}

		return retVal;

	} // m-getT024WithProduct

	private Vector<String> getFundCode(Vector<Row> allFundRows) throws Exception {

		// input will be a row of T060X
		// output : all unique fund numbers
		Vector<String> valueToReturn = new Vector<String>();

	

			for (int i = 0; i < allFundRows.size(); i++) {
				Row row = allFundRows.elementAt(i);
				String FundNumber = row.getValueOf(FieldNames.T060X_FUND_NUMBER).trim();

				if (!valueToReturn.contains(FundNumber)) {
					valueToReturn.addElement(FundNumber);
				}
			} // for
	
		return valueToReturn;
	} // m-getFundCode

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

		//try {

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

		Vector valueToReturn = new Vector();

		AllFor: for (int i = 1; i < plans.length; i++) {
			StringTokenizer planToken = new StringTokenizer(plans[i], "---");
			String strFirstEle = planToken.nextToken(); // First Element

			if (strFirstEle.trim().equals("******")) {

				for (int j = 0; j < allPlans.size(); j++) {
					StringTokenizer allPlanToken = new StringTokenizer(
					        (String) allPlans.elementAt(j), "\t");

					if (allPlanToken.countTokens() < 11) {
						continue AllFor;
					}

					String vecCompanyCode = allPlanToken.nextToken(); // company
					String vecProductCode = allPlanToken.nextToken(); // product_code
					String vecPlanCode = allPlanToken.nextToken(); // PlanCode
					allPlanToken.nextToken();
					allPlanToken.nextToken();
					String vecIssueState = allPlanToken.nextToken(); // issue_state
					String veclob = allPlanToken.nextToken(); // lob
					String vecEffectiveDate = allPlanToken.nextToken(); // effective_date
					String vecTablePtrId = allPlanToken.nextToken(); // table_ptr_id
					String vecTablePtrSubset = allPlanToken.nextToken(); // table_ptr_subset
					String addToVector = "";

					if (purpose.trim().equals("Finish")) {
						addToVector = vecCompanyCode + "\t "
						        + vecProductCode.trim().substring(0, 1) + "\t "
						        + vecProductCode.trim().substring(1, 2) + "\t "
						        + vecTablePtrSubset + "\t " + vecPlanCode
						        + "\t " + vecEffectiveDate + "\t " + veclob
						        + "\t " + vecIssueState + "\t " + vecTablePtrId
						        + "\t ";
					} else {
						addToVector = vecCompanyCode + "\t"
						        + vecProductCode.trim().substring(0, 1) + "\t"
						        + vecProductCode.trim().substring(1, 2) + "\t"
						        + vecTablePtrSubset + "\t";
					}

					if (!valueToReturn.contains(addToVector)) {
						valueToReturn.addElement(addToVector);
					}
				}
				return valueToReturn;
			}
		}

		// If No ****** found than continue with searching data

		try {
			For: for (int i = 1; i < plans.length; i++) {
				if ((plans[i] != null) && (allPlans != null)) {

					IOTokenizer planToken = new IOTokenizer(plans[i],
					        "---");

					if (planToken.countTokens() < 7) {
						continue For;
					}

					String strPlanName = planToken.nextToken(); // PlanName
					String strPlanCode = planToken.nextToken(); // PlanCode
					String strIssueState = planToken.nextToken(); // issue_state
					String strlob = planToken.nextToken(); // lob
					String strEffectiveDate = planToken.nextToken(); // effective_date
					String strCompanyCode = planToken.nextToken(); // company
					String strProductCode = planToken.nextToken(); // product_code

					//  not needed as on 0619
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

					for (int j = 0; j < allPlans.size(); j++) {

						StringTokenizer allPlanToken = new StringTokenizer(
						        (String) allPlans.elementAt(j), "\t");

						if (allPlanToken.countTokens() < 11) {

							continue For;
						}

						String vecCompanyCode = allPlanToken.nextToken(); // company
						String vecProductCode = allPlanToken.nextToken(); // product_code
						String vecPlanCode = allPlanToken.nextToken(); // PlanCode
						String vecPlanName = allPlanToken.nextToken(); // PlanName
						allPlanToken.nextToken();
						String vecIssueState = allPlanToken.nextToken(); // issue_state
						String veclob = allPlanToken.nextToken(); // lob
						String vecEffectiveDate = allPlanToken.nextToken(); // effective_date
						String vecTablePtrId = allPlanToken.nextToken(); // table_ptr_id
						String vecTablePtrSubset = allPlanToken.nextToken(); // table_ptr_subset

						if (vecCompanyCode.trim().equalsIgnoreCase(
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
						                .equalsIgnoreCase(strlob.trim())
						        && vecEffectiveDate.trim().equalsIgnoreCase(
						                strEffectiveDate.trim())) {

							String addToVector = "";

							if (purpose.trim().equals("Finish")) {
								addToVector = vecCompanyCode + "\t "
								        + vecProductCode.trim().substring(0, 1)
								        + "\t "
								        + vecProductCode.trim().substring(1, 2)
								        + "\t " + vecTablePtrSubset + "\t "
								        + vecPlanCode + "\t "
								        + vecEffectiveDate + "\t " + veclob
								        + "\t " + vecIssueState + "\t "
								        + vecTablePtrId + "\t ";
							} else {
								addToVector = vecCompanyCode + "\t"
								        + vecProductCode.trim().substring(0, 1)
								        + "\t"
								        + vecProductCode.trim().substring(1, 2)
								        + "\t" + vecTablePtrSubset + "\t";
							}

							if (!valueToReturn.contains(addToVector)) {
								valueToReturn.addElement(addToVector);
							}
							// break;
						} // if
					} // for

				} // if
			} // for

		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}

		return valueToReturn;

	} // m-getPlansFromArray
	*/

	private String getIOData() throws Exception{

		ReserveInterestRateHelper helper = new ReserveInterestRateHelper(environment);
		Hashtable<String, String>companies = WizardUtils.getCompaniesWithViewAuthority(helper.getCompanyCodesAndNames(),user,environment.getId());
		return "COMPANY_CODE" + "\t" + new ConvertToString().hashToString(companies)+"\n";
		
//		String compCodeData = "";
//		ReserveInterestRateHelper helper = new ReserveInterestRateHelper(environment);
//
//	
//		String companyCodes = hashToString(helper.getCompanyCodesAndNames());
//
//		compCodeData = "COMPANY_CODE\t" + companyCodes;
//		
//	
//
//		return compCodeData + "\n";
	} // m-getIOData

	

	public String hashToString(Hashtable ht)  {

		StringBuffer toSend = new StringBuffer();

	
		Enumeration hashKeys = ht.keys();

		if (ht.isEmpty()) {
			return "";
			// throw new EmptyDataException("No Data From Tables");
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
		} // while
		

		return toSend.toString();
	} // m-hashToString

	

	/**
	 * Method vectorToString
	 * 
	 * @param v
	 * @return
	 * @throws EmptyDataException
	 */

	public String vectorToString(Vector v) throws EmptyDataException{

		StringBuffer toSend = new StringBuffer();

	

		if (v.isEmpty()) {
			throw new EmptyDataException("NO Data from Tables");
		}

		for (int vecIndex = 0; vecIndex < v.size(); vecIndex++) {

			toSend.append(v.elementAt(vecIndex).toString() + "\t");
		}
	
		return toSend.toString();
	}

	
	private void handleException(java.lang.Throwable excep) {
		throw WrapperException.wrap(excep);
	}

	/**
	 * Method saveToWip
	 * 
	 * @param wipdata
	 * @return
	 * @throws InvalidDataException
	 */

	public String saveToWip(String wipdata) throws InvalidDataException {
		return "";
	}

	/**
	 * Method setParam
	 * 
	 * @param projectName
	 * @param userId
	 * @param envName
	 */

	public void setParam(String projectName, User user, Environment environment,
	        String activeCompany) {

	//	this.company = activeCompany;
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
