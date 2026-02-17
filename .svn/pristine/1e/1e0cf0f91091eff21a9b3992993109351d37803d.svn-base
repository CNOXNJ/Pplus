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
import com.csc.fsg.life.pw.common.util.IOTokenizer;
import com.csc.fsg.life.pw.web.avm.PlanNameAssistent;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.*;

/* Modifications: T0103, T0091,T0120 */

/**
 * Class ASUWizardManager
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ASUWizardManager implements WizardManager {

	/*private static Log log = PWServerLogManager.getLog(ASUWizardManager.class
	        .getName());*/

	private Environment environment = null;
	private String company = null;
	private User user = null;
	private String projBasis = null;
	private Vector subsets[] = null;
	private Vector<String> finalVector = new Vector<String>();

	public Vector<String> getDataVector() {
		return finalVector;
	}

	
	/**
	 * Method getUserId
	 * 
	 * @return
	 */

	public User getUser() {
		return user;
	}
	

	public void setParam(String projectName, User user, Environment environment,
	        String activeCompany) {

		this.user = user;
		this.company = activeCompany;
		this.environment = environment;
	}

	/**
	 * Method getData
	 * 
	 * @param field
	 * @param params
	 * @return
	 */

	public String getData(String field, String params) {

		if (params == null) {
			return "Error!\nNull Parameter";
		}
	
		String result = "";

		try {

			if (field.equals("SUBSET")) {
				IOTokenizer st = new IOTokenizer(params, "\n");

				Vector<String> selPlans = new Vector<String>();

				while (st.hasMoreTokens()) {
					String nxtToken = st.nextToken();
					selPlans.add(nxtToken);
				}

				getSubsetsFrom00(selPlans);

			}

			if (field.equals("PLAN_NAME")) {
				StringTokenizer st = new StringTokenizer(params, "\t");
				String company = st.nextToken();
				String product = st.nextToken();
				PlanCriteriaTO planCriteria = new PlanCriteriaTO();
				planCriteria.setEnvironment(environment.getId());
				planCriteria.setCompanyCode(company);
				planCriteria.setProductCode(product);
				result = getPlanCodeAndName(planCriteria);
			}

			if (field.equals("PRODUCT_CODE")) {
				result = getAllowables();
			}

		} catch (java.lang.Throwable ivjExc) {
			result = "Error!\nException While getting  products/plancodes "
			        + ivjExc.getMessage();
			throw WrapperException.wrap(ivjExc);
		}

		return result;
	}

	/**
	 * Method loadData
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String loadData() throws EmptyDataException {

		String ioData = null;
		String url = null;

		String toSend = "";

		try {
			ioData = getIOData();
			url = getURL();
			toSend = ioData + "\n" + url;
		} catch (java.lang.Throwable ivjExc) {
			toSend = "Error!\nException While getting   companies"
			        + ivjExc.getMessage() + "\n";
		}

		return toSend;
	}

	/**
	 * Method getURL
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String getURL() throws EmptyDataException {

		String sendURL = "";

		try {

			// AllowVal ao = AllowVal.getInstance();
			String compCode = WizardUtils.getHelpURL(environment.getId(),"COMPANY_CODE", "T026X");
			String prodCode = WizardUtils.getHelpURL(environment.getId(),"PRODUCT_PREFIX", "T026X");
			String basis = WizardUtils.getHelpURL(environment.getId(),"EXCS_INT_EXCL_TBL", "T065E");

			sendURL = "URL\t" + compCode + "\t" + prodCode + "\t" + basis;
		} catch (Exception et) {
			throw new EmptyDataException(et.getMessage());
		}

		return sendURL + "\n";

	}

	/**
	 * Method getIOData
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String getIOData() throws EmptyDataException {

	//	String CompCodeData = "";

		try {
			
			
			Hashtable<String, String>companies = WizardUtils.getCompaniesWithViewAuthority(environment.getAssistent().getCompanyCodesAndNames(),user,environment.getId());
			return "COMPANY_CODE" + "\t" + new ConvertToString().hashToString(companies)+"\n";
			
//			String companyCodes = new ConvertToString()
//			        .hashToString(environment.getAssistent().getCompanyCodesAndNames());
//
//			CompCodeData = "COMPANY_CODE" + "\t" + companyCodes;
	
		} catch (Exception ec) {
			throw new EmptyDataException(ec.getMessage());
		}

//		return CompCodeData + "\n";
	}

	/**
	 * Method getAllowables
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String getAllowables() throws Exception {

		String sendAllow = "";


		

			String pcode = new ConvertToString().hashToString(WizardUtils.getAVList(environment.getId(),
			        company, null, null, "PRODUCT_CODE"));

			sendAllow = "PRODUCT_CODE\t" + pcode;


		return sendAllow + "\n";

	}

	/**
	 * Method saveToWip
	 * 
	 * @param appData
	 * @return
	 * @throws InvalidDataException
	 */

	public String saveToWip(String appData) throws InvalidDataException {
		return "";
	}

	private String getPlanCodeAndName(PlanCriteriaTO planCriteria) throws Exception{
		StringBuffer planNameKeys = new StringBuffer("");
		PlanRowRetriever prr = new PlanRowRetriever(environment);
		Connection planConn = null;
		DBConnMgr dbConnMgr = null;
		try {
			dbConnMgr = DBConnMgr.getInstance();
			planConn = dbConnMgr.getConnection(environment.getId(),DBConnMgr.APPL);

			planCriteria.setPlanType("B");
			ArrayList<PlanRowTO> planRows = prr.getPlanRowsFor(planCriteria);

			if (planRows.size() == 0) {
				return "NO-PLANS";
			}

			PlanRowTO planRow = null;
			String planName;
			Vector<String> planRowKeys = new Vector<String>();
			String planRowKey = null;
			for (int i = 0; i < planRows.size(); i++) {
				planRow = planRows.get(i);
				if (HighValueHandler.isAllAsterisks(planRow.getProductSuffix())) {
					continue;
				}
				planRowKey = planRow.getProductCode() + "\t" 
							+ planRow.getPlanCode() + "\t" 
							+ planRow.getIssueState() + "\t" 
							+ planRow.getLineOfBusiness() + "\t" 
							+ planRow.getEffectiveDate();
				
				if (planRowKeys.contains(planRowKey)) {
					continue;
				} else {
					planRowKeys.add(planRowKey);
				}
				
				planName = PlanNameAssistent.getPlanName(new PlanTO(planRow), planConn);
				if ((planName == null)) {
					planName = planRow.getPlanCode();
				}
				planNameKeys.append(planName + "\t" + planRowKey + "\n");
			}

		
		} finally {
			DBConnMgr.getInstance().releaseConnection(planConn);
		}
		prr = null;
		return planNameKeys.toString();
	}
	/*
	private String getPlanCodeAndName(String companyCode, String productCode) {

		StringBuffer toSend = new StringBuffer("");

		PlanRowRetriever prr = new PlanRowRetriever(environment);
		Connection planConn = null;
		DBConnMgr dbConnMgr = null;
		try {
			dbConnMgr = DBConnMgr.getInstance();
			planConn = dbConnMgr.getConnection(environment.getId(),DBConnMgr.APPL);
			ArrayList vctPlanRows = prr.getPlanRowsFor(companyCode,
			        productCode, "B");
			int planRowSize = vctPlanRows.size();

			if (planRowSize == 0) {
				return "NO-PLANS";
			}

			String product_code, plan_code, issue_state, lob, effective_date, concat;
			Vector compareString = new Vector();

			String planRow = null;
			IOTokenizer str = null;

			String planName = null;

			for (int i = 0; i < planRowSize; i++) {

				planRow = (String) vctPlanRows.get(i);
				str = new IOTokenizer(planRow, "\t");
				product_code = str.nextToken();
				String sufProd = product_code.trim().substring(1, 2);

				// if (sufProd.trim().equals(Constants.HIGHVALUES_1_BYTE)) {
				if (HighValueHandler.isAllAsterisks(sufProd)) {
					str = null;
					continue;
				}
				plan_code = str.nextToken();
				issue_state = str.nextToken();
				lob = str.nextToken();
				effective_date = str.nextToken();
				str = null;
				concat = product_code + "\t" + plan_code + "\t" + issue_state
				        + "\t" + lob + "\t" + effective_date;

				if (compareString.contains(concat.trim())) {
					continue;
				}
				compareString.add(concat.trim());

				PlanObject po = new PlanObject();
				po.setEnvironment(environment.getId());
				po.setCompany(companyCode);
				po.setProductCode(product_code);
				po.setPlanCode(plan_code);
				po.setIssueState(issue_state);
				po.setLOB(lob);
				po.setEffectiveDate(effective_date);
				po.setPlanType("B");

				planName = PlanNameAssistent.getPlanName(po, planConn);

				if (planName == null) {
					planName = plan_code;
				}

				toSend.append(planName + "\t" + concat + "\n");

				concat = null;
			}

			compareString = null;
			vctPlanRows = null;

		} catch (Exception e) {
			throw WrapperException.wrap(e);
		} finally {
			try {
				if (planConn != null)
					DBConnMgr.getInstance().releaseConnection(planConn);
			} catch (Exception e) {
				throw WrapperException.wrap(e);
			}
		}

		return toSend.toString();
	}

	/* Get Subsets for Table T065E From Plan table for selected Plans */

	private void getSubsetsFrom00(Vector<String> selectedPlans)
	        throws Exception {

		Vector<String> selPlans = selectedPlans;
		Vector<String> newselPlans = new Vector<String>();

		subsets = new Vector[selPlans.size() + 1]; // to hold subsets for each
		// plan
		IOTokenizer strTok = new IOTokenizer(selPlans.elementAt(0),
		        "\t");
		String compCode = strTok.nextToken().trim();

		PlanRowRetriever prr = new PlanRowRetriever(environment);
		PlanCriteriaTO planCriteria = new PlanCriteriaTO();
		planCriteria.setEnvironment(environment.getId());
		planCriteria.setCompanyCode(compCode);
		planCriteria.setProductPrefix("U");
		planCriteria.setPlanType("B");
		planCriteria.setTablePtrId("065");
		planCriteria.setTablePtrVar("Z");
		ArrayList<PlanRowTO> subsetRows = prr.getPlanSubsetsFor(planCriteria);

		int subsetRowsSize = subsetRows.size();

		for (int i = 0; i < selPlans.size(); i++) {

			String splan = selPlans.elementAt(i);

			IOTokenizer st = new IOTokenizer(splan, "\t");

			compCode = st.nextToken().trim();
			String planName = st.nextToken();
			String prodCode = st.nextToken().trim();
			String planCode = st.nextToken().trim();
			String stateCode = st.nextToken().trim();
			String lob = st.nextToken().trim();
			String effDate = st.nextToken().trim();

			projBasis = st.nextToken().trim();

			String comp = prodCode + planCode + lob + stateCode + effDate;

			//String newSelPlan = compCode + "\t" + planCode + "\t" + prodCode
			//        + "\t" + lob + "\t" + stateCode + "\t" + effDate;
			String newSelPlan = compCode + "\t" 
								+ prodCode + "\t" 
								+ planCode + "\t" 
								+ stateCode + "\t"
								+ lob + "\t" 
								+ effDate;

			newselPlans.addElement(newSelPlan);

			subsets[i] = new Vector();
			String planRowKey = null;
			for (int j = 0; j < subsetRowsSize; j++) {
				PlanRowTO planRow = subsetRows.get(j);
				if (HighValueHandler.isAllAsterisks(planRow.getProductSuffix())) {
					continue;
				}
				planRowKey = planRow.getCompanyCode() + "\t"
							+ planRow.getProductCode() + "\t"
							+ planRow.getPlanCode() + "\t"
							+ planRow.getIssueState()  + "\t"
							+ planRow.getLineOfBusiness() + "\t"
							+ planRow.getEffectiveDate();
				if (planRowKey.equals(newSelPlan)) {
					String subset = planRow.getTablePtrSubset();
					if ((!subsets[i].contains(subset)) && ((!subset.equals("")))) {
						subsets[i].add(subset);
						}
				}
			}

		}

		selPlans = null;
		subsetRows = null;
		getBasesFrom65(compCode, newselPlans);
	}

	/* Get the Subsets from Table T065E */

	private void getBasesFrom65(String compCode, Vector<String> SelectedPlansWithSubsets)
	        throws Exception {

		Vector<String> newselPlans = SelectedPlansWithSubsets;
		Vector<String> selPlans65 = new Vector<String>();

		Vector<Row> rows65 = new AnualStatementHelper(environment).getRowsFromT065E(compCode, null); // getting all
		// rows from 65

		Long recent = null;
		Long ln = null;
		ArrayList<Row> al = null;

		HashSet<String> allBases = new HashSet<String>();
		HashSet<String> repeatedBases = new HashSet<String>();

		for (int k = 0; k < newselPlans.size(); k++) {

			for (int m = 0; m < subsets[k].size(); m++) {
				al = new ArrayList<Row>();
				recent = new Long(0L);
				String sbst = ((String) subsets[k].elementAt(m)).trim();

				for (int n = 0; n < rows65.size(); n++) {
					Row row = rows65.elementAt(n);

					if ((k == 0) && (m == 0)) {
						String allbs = getAllBasesForRow(row);
						StringTokenizer bs = new StringTokenizer(allbs, "-");

						while (bs.hasMoreTokens()) {
							String nxtBase = bs.nextToken().trim();

							if (!allBases.add(nxtBase)) {
								repeatedBases.add(nxtBase);
							}
						}
					}

					if (!row.getTableSubset().trim().equals(sbst)) {
						continue;
					} else {
						String efftDate = row.getValueOf(FieldNames.T065E_EFFECTIVE_DATE);
						efftDate = efftDate.substring(0, 4)
						        + efftDate.substring(5, 7)
						        + efftDate.substring(8, 10);
						ln = new Long(Long.parseLong(efftDate, 10));
						if (ln.compareTo(recent) > 0) {
							al.clear();
							al.add(row);
							recent = ln;
							ln = null;
						}
					}
				}

				allBases = null;

				Row row = al.get(0);
				String fixBasis1 = row.getValueOf(FieldNames.T065E_FIX_FND_INT_01);
				String fixBasis2 = row.getValueOf(FieldNames.T065E_FIX_FND_INT_02);
				String fixBasis3 = row.getValueOf(FieldNames.T065E_FIX_FND_INT_03);
				String varBasis1 = row.getValueOf(FieldNames.T065E_VAR_FND_PRJ_01);
				String varBasis2 = row.getValueOf(FieldNames.T065E_VAR_FND_PRJ_02);
				String varBasis3 = row.getValueOf(FieldNames.T065E_VAR_FND_PRJ_03);

				String newPlan = "";
				String plan = newselPlans.elementAt(k);
				String share = "N";

				if (projBasis.equals("Basis 1")
				        || projBasis.equals("All Bases")) {
					if ((fixBasis1 != null) && !fixBasis1.equals("N/A")) {
						if (repeatedBases.contains(fixBasis1)) {
							share = "Y";
						}
						newPlan = plan + "\t" + "1" + "\t" + "Fixed" + "\t"
						        + fixBasis1 + "\t" + share;
						selPlans65.add(newPlan);
						share = "N";
					}
					if ((varBasis1 != null) && !varBasis1.equals("N/A")) {
						if (repeatedBases.contains(varBasis1)) {
							share = "Y";
						}
						newPlan = plan + "\t" + "1" + "\t" + "Variable" + "\t"
						        + varBasis1 + "\t" + share;
						selPlans65.add(newPlan);
						share = "N";
					}

				}

				if (projBasis.equals("Basis 2")
				        || projBasis.equals("All Bases")) {
					if ((fixBasis2 != null) && !fixBasis2.equals("N/A")) {
						if (repeatedBases.contains(fixBasis2)) {
							share = "Y";
						}
						newPlan = plan + "\t" + "2" + "\t" + "Fixed" + "\t"
						        + fixBasis2 + "\t" + share;
						selPlans65.add(newPlan);
						share = "N";
					}
					if ((varBasis2 != null) && !varBasis2.equals("N/A")) {
						if (repeatedBases.contains(varBasis2)) {
							share = "Y";
						}
						newPlan = plan + "\t" + "2" + "\t" + "Variable" + "\t"
						        + varBasis2 + "\t" + share;
						selPlans65.add(newPlan);
						share = "N";
					}
				}

				if (projBasis.equals("Basis 3")
				        || projBasis.equals("All Bases")) {
					if ((fixBasis3 != null) && !fixBasis3.equals("N/A")) {
						if (repeatedBases.contains(fixBasis3)) {
							share = "Y";
						}
						newPlan = plan + "\t" + "3" + "\t" + "Fixed" + "\t"
						        + fixBasis3 + "\t" + share;
						selPlans65.add(newPlan);
						share = "N";
					}
					if ((varBasis3 != null) && !varBasis3.equals("N/A")) {
						if (repeatedBases.contains(varBasis3)) {
							share = "Y";
						}
						newPlan = plan + "\t" + "3" + "\t" + "Variable" + "\t"
						        + varBasis3 + "\t" + share;
						selPlans65.add(newPlan);
						share = "N";
					}
				}

				al = null;

			}
			subsets[k].setSize(0);
		}
		subsets = null;
		rows65 = null;
		newselPlans = null;
		repeatedBases = null;
		getTableSubsetsFrom26(compCode, selPlans65);

	}

	/* Get the required Columns From Table T026X */

	private void getTableSubsetsFrom26(String compCode,
	        Vector<String> selectedRowsFrom65) throws Exception {

		String tabset = null;
		String finalRow = "";
		Vector<String> selPlans65 = selectedRowsFrom65;

		HashMap hm = null;
		

		Vector<Row> rows26 = new AnualStatementHelper(environment).getRowsFromT026X(compCode, "U", null);

		for (int i = 0; i < selPlans65.size(); i++) {
			String fRow = selPlans65.elementAt(i);

			hm = new HashMap();

			StringTokenizer st = new StringTokenizer(fRow, "\t");

			for (int tokCount = 0; tokCount < 9; tokCount++) {
				tabset = st.nextToken().trim();
			}

			Long recent = new Long(0L);

			if (!tabset.equals("N/A")) {

				for (int n = 0; n < rows26.size(); n++) {

					Row row = rows26.elementAt(n);

					if (!row.getTableSubset().trim().equals(tabset)) {
						continue;
					} else {
						String effDate = row.getValueOf(FieldNames.T026X_EFFECTIVE_DATE);
						effDate = effDate.substring(0, 4)
						        + effDate.substring(5, 7)
						        + effDate.substring(8, 10);
						Long ln = new Long(Long.parseLong(effDate, 10));

						if (ln.compareTo(recent) > 0) {
							hm.clear();
							hm.put(row, null);
							recent = ln;
						} else {
							if (ln.compareTo(recent) == 0) {
								hm.put(row, null);
							}
						}
						ln = null;
					}
				}

				if (!hm.isEmpty()) {
					TreeMap tm = new TreeMap();

					Set<Row> set = hm.keySet();
					Iterator<Row> it = set.iterator();
					Vector<String> compData = new Vector<String>();

					while (it.hasNext()) {
						Row row = it.next();

						String effDate = checkAndTrim(row.getValueOf(FieldNames.T026X_EFFECTIVE_DATE));
						String maxDur = checkAndTrim(row.getValueOf(FieldNames.T026X_MAXIMUM_DURATION));

						String compString = effDate + maxDur;

						if (!compData.contains(compString)) {
							String issueState = checkAndTrim(row
							        .getValueOf(FieldNames.T026X_ISSUE_STATE));
							String mxCal = checkAndTrim(row.getValueOf(FieldNames.T026X_MX_CAL_YY));
							String guarInt = checkAndTrim(row.getValueOf(FieldNames.T026X_GUAR_INT_RT));

							if (maxDur.trim().length() == 1) {
								maxDur = "00" + maxDur;
							}
							if (maxDur.trim().length() == 2) {
								maxDur = "0" + maxDur;
							}
							tm.put(maxDur, issueState + "\t" + effDate + "\t"
							        + maxDur + "\t" + mxCal + "\t" + guarInt
							        + "\t" + "0");
							compData.add(compString);
						}
					}
					compData = null;
					Set<String> treeSet = tm.keySet();
					Iterator<String> treeIt = treeSet.iterator();

					while (treeIt.hasNext()) {
						finalRow = fRow + "\t" + (String) tm.get(treeIt.next());
						// finalRow = finalRow.replace(HIGHVALUE, ASTERISK);
						finalVector.addElement(finalRow);
					}
					tm = null;
				}
			}
			hm = null;
		}

		String header = "COMPANY_CODE\tPRODUCT_CODE\tPLAN_CODE\tISSUE_STATE_000\tLINE_OF_BUSINESS\tEFFECTIVE_DATE_000\tPROJECT_BASIS\tFUND_TYPE\tTABLE_SUBSET\tSHARED\tISSUE_STATE\tEFFECTIVE_DATE\tMAXIMUM_DURATION\tMX_CAL_YY\tGUAR_INT_RT\tNEW_GUAR_INT_RT";

		finalVector.add(0, header);

		selPlans65 = null;
		rows26 = null;

	}

	private String getAllBasesForRow(Row row) throws Exception{

		StringBuffer sb = new StringBuffer();

		sb.append(row.getValueOf(FieldNames.T065E_FIX_FND_INT_01) + "-" + row.getValueOf(FieldNames.T065E_FIX_FND_INT_01) + "-"
		        + row.getValueOf(FieldNames.T065E_FIX_FND_INT_01) + "-");
		sb.append(row.getValueOf(FieldNames.T065E_VAR_FND_PRJ_01) + "-" + row.getValueOf(FieldNames.T065E_VAR_FND_PRJ_01) + "-"
		        + row.getValueOf(FieldNames.T065E_VAR_FND_PRJ_01));
		return sb.toString();
	}

	private String checkAndTrim(String sts) {

		if (sts == null) {
			return "";
		} else {
			return sts.trim();
		}
	}

	public Environment getEnvironment() {
		return environment;
	}
	public void setEnvironment(Environment environment) {
		this.environment = environment;
	}
}
