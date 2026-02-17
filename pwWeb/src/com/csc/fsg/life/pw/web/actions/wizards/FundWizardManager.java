/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.wizards;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.StringTokenizer;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.commons.logging.Log;


import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.WIPProperties;
import com.csc.fsg.life.pw.web.actions.table.MergedDataAssistent;
import com.csc.fsg.life.pw.web.avm.AVManager;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.common.util.IOTokenizer;
import com.csc.fsg.life.pw.web.io.TableDescriptor;
import com.csc.fsg.life.pw.web.io.WIPRows;
import com.csc.fsg.life.pw.web.io.WIPRowsValidator;
import com.csc.fsg.life.pw.web.io.WIPTableFilter;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0103, T0091, T0094, ENH629, WMABASEIXI-3501,T0120 */
// T0103 - IOTokenizer moved to common
// WMABASEIXI-3501 - added column names to load data

/**
 * Class FundWizardManager
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FundWizardManager implements WizardManager {

	private static Log log = PWServerLogManager.getLog(FundWizardManager.class
	        .getName());

	private boolean debug = false;

	private Environment environment;

	private String company;

	private User user;

	private String projectName;

	private String helpURL;

	private ConvertToString cts = new ConvertToString();

	private ArrayList fundNumbers;

	public static final String FUND_TABLE_ID = "009";

	public static final String FAVRU_TABLE_ID = "113";

	public static final String ACTIVE_STATUS = "A";

	public static final String DEFAULT_DATE = "9999-12-31";

	public static final String FAV_DEFAULT_DATE = "9999-12-31";

	public static final String SPACE = " ";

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

	private  String buildTableDescriptor(String tableId) {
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
	 * Constructor FundWizardManager
	 */

	public FundWizardManager() {
		debug = log.isDebugEnabled();
	}

	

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
	 * Returns the fundNumbers.
	 * 
	 * @return ArrayList
	 */
	public ArrayList getFundNumbers() {
		return fundNumbers;
	}

	/**
	 * Sets the fundNumbers.
	 * 
	 * @param fundNumbers
	 *            The fundNumbers to set
	 */
	public void setFundNumbers(ArrayList fundNumbers) {
		this.fundNumbers = fundNumbers;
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
		String toSend = null;

		try {

		
			toSend = cts.vectorToString(getMergedFundNumbers(params.trim()));
	

		} catch (Exception ecp) {
			toSend = "Error!\nException While getting  Fund Numbers"
			        + ecp.getMessage();
		}
		return toSend;
	}

	private Vector<String> getMergedFundNumbers(String company) throws Exception{
		Vector<String> fundNumbers = new Vector<String>();
		Vector<String> fundNoFundTypeVFM = new Vector<String>();
		TreeMap tempFund = new TreeMap();
		WIPTableFilter filter = new WIPTableFilter();
		ArrayList<Object> rows;
	
		Connection wipCon = null;

		try {
	
			wipCon = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
			MergedDataAssistent merge = new MergedDataAssistent();
			filter.setEnvironment(environment.getId());
			filter.setCompanyCode(company);
			Vector<String> ids = new Vector<String>();
			ids.add("009");
			filter.setTableIds(ids);
			rows = new ArrayList<Object>(merge.getAllMergedRows(filter));
			for (int i = 0; i < rows.size(); i++) {
				Row row = null;
				if (rows.get(i) instanceof CommonWIPRow) {
					CommonWIPRow wipRow = (CommonWIPRow) rows.get(i);
					row = (new RowManager(environment.getId())).getBlankRow("009");
					row.setColumns(wipRow.getKeyAndDataConcatenated(true));
				} else {
					row = (Row) rows.get(i);
				}
				String fundNumber = row.getValueOf(FieldNames.T009X_FUND_NUMBER);
				if (fundNumber.indexOf("+") != -1) {
					fundNumber = fundNumber
					        .substring(fundNumber.indexOf("+") + 1);
				}
				tempFund.put(fundNumber, "");
				
				String fundType = row.getValueOf(FieldNames.T009X_FUND_TYPE);
				if(fundType.equals("F") || fundType.equals("M") || fundType.equals("V"))
					fundNoFundTypeVFM.add(fundNumber);
			}
			Iterator<String> iter = tempFund.keySet().iterator();
			while (iter.hasNext()) {
				fundNumbers.add(iter.next());
			}
			fundNumbers.add("fundNoFundTypeVFM");
			fundNumbers.add("0");
			fundNumbers.addAll(fundNoFundTypeVFM);
	
		} finally {
				tempFund = null;
				DBConnMgr.getInstance().releaseConnection(wipCon);
		}
		return fundNumbers;
	}

	/**
	 * Method loadData
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String loadData() throws EmptyDataException {

		String ioData = null;
		String allowableValues = null;
		String projectNames = null;
		String toSend = "";

		try {
		
			ioData = getIOData();
			allowableValues = getAllowables();
			projectNames = getProjectNames();
			toSend = projectNames + "\n" + ioData + "\n" + allowableValues
					+ "\n" + getColumnNames()
			        + "\nhelpurl\t" + helpURL;
		} catch (java.lang.Throwable ivjExc) {
			toSend = "Error!\nException While getting  ProjectNames and companies"
			        + ivjExc.getMessage() + "\n";
		}
		return toSend;
	}

	/**
	 * Method getIOData
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String getIOData() throws Exception {

		String CompCodeData = "";

	
		Hashtable<String, String>companies = WizardUtils.getCompaniesWithTableUpdatable(environment.getAssistent().getCompanyCodesAndNames(),user,environment.getId(),"009");
		String companyCodes = cts.hashToString(companies);

		CompCodeData = "COMPANY_CODE\t" + companyCodes;
		if (debug) {
			log.debug("Got Company Codes" + companyCodes);
		}

	
		return CompCodeData + "\n";
	}

	public String getColumnNames() throws Exception {
		TableDescriptor td = environment.getTableDescMgr().getTableDescriptor("009");
		StringBuffer sb = new StringBuffer();
		sb.append("COLUMN_NAMES").append("\t");
		Vector<ColumnDescriptor> cds = td.getColumnDescriptors();
		for ( ColumnDescriptor cd : cds ) {
			sb.append("\t").append(cd.getDbColumnName());
			sb.append("\t").append(AVManager.getColumnName(environment.getId(), "T009X", cd.getDbColumnName()));
		}
		return sb.toString();
	}
	
	/**
	 * Method getProjectNames
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String getProjectNames() throws EmptyDataException {

		String wipData = null;

		try {

			if (debug) {
				log.debug("In getProjectNames method, Trying to get data");
			}
			String projNames = cts.alToString(WIPRows.getDistinctItemsFromWIP(
			        environment, WIPProperties.getInstance().getProjectName(),
			        false));

			wipData = "Project_Name" + "\t" + projNames;
		} catch (java.lang.Throwable ivjExc) {
			throw new EmptyDataException(ivjExc.getMessage());
		}

		return wipData;
	}

	/**
	 * Method getAllowables
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String getAllowables() throws EmptyDataException {
		StringBuffer sb = new StringBuffer();
		String sendAllow = "";
		try {
			String ftype = cts.hashToString(WizardUtils.getAVList(environment.getId(),
			        company, null, "T009X", "FUND_TYPE"));
			String taxStatus = cts.hashToString(WizardUtils.getAVList(
					environment.getId(), company, null, "T009X", "TAX_STATUS"));
			String favCode = cts.hashToString(WizardUtils.getAVList(environment.getId(),
			        company, null, "T113X", "FAV_CODE"));
			String favCalcInd = cts.hashToString(WizardUtils.getAVList(
					environment.getId(), company, null, "T113X", "FAV_CALC_IND"));
			String favUseInd = cts.hashToString(WizardUtils.getAVList(
					environment.getId(), company, null, "T113X", "FAV_USE_INDICATOR"));
			String fstatus = cts.hashToString(WizardUtils.getAVList(environment.getId(),
			        company, null, "T009X", "FUND_STATUS"));

			String favFactor[] = new String[2];
			Hashtable<String, String> hash = WizardUtils.getAVList(environment.getId(), company, null,
			        "T113X", "FAV_FACTOR");
			if (hash == null || hash.isEmpty())
				throw new EmptyDataException();

			favFactor[0] = hash.get(AVManager.MIN_VALUES);
			favFactor[1] = hash.get(AVManager.MAX_VALUES);

			sb.append("FUND_TYPE\t" + ftype + "\n");
			sb.append("FUND_STATUS\t" + fstatus + "\n");
			sb.append("TAX_STATUS\t" + taxStatus + "\n");
			sb.append("FAV_CODE\t" + favCode + "\n");
			sb.append("FAV_CALC_IND\t" + favCalcInd + "\n");
			sb.append("FAV_USE_INDICATOR\t" + favUseInd + "\n");

			if (favFactor.length > 0) {
				sb.append("FAV_FACTOR\t");
				for (String element : favFactor)
					sb.append(element + "\t");
			}

			sendAllow = sb.toString();

			helpURL = WizardUtils.getHelpURL(environment.getId(),"COMPANY_CODE", "T009X");
			StringTokenizer remHash = new StringTokenizer(helpURL, "#");
			helpURL = remHash.nextToken();

		} catch (Exception et) {
			throw new EmptyDataException(et.getMessage());
		}

		return sendAllow;

	}

	/**
	 * Method saveToWip
	 * 
	 * @param appData
	 * @return
	 * @throws InvalidDataException
	 */

	public String saveToWip(String appData) throws Exception {

		if (appData == null) {
			if (debug) {
				log.debug("NO DATA FROM APPLET");
			}
			return "Error!\nNO DATA FROM APPLET";
		} else if (debug) {
			log.debug("The Data Posted from Applet is " + appData);
		}

		String tabDes = buildTableDescriptor(FUND_TABLE_ID);
		String favTabDes = buildTableDescriptor(FAVRU_TABLE_ID);
		String wipDes = buildWIPDescriptor(environment.getId(), getCompany(), null,
		        getProjectName(), user.getUserId());
		StringBuffer response = new StringBuffer();

		Vector fundRows = new Vector();
		Vector favRows = new Vector();
		parseStream(appData, fundRows, favRows); // parse stream into rows

		response.append(doSave(tabDes, wipDes, parseFundRows(fundRows))); // save
		// the
		// fund
		// rows
		if (!favRows.isEmpty() // if we have fav rows to save
		        && ((response.toString()).indexOf("Success") != -1)) { // and
			// if
			// first
			// save
			// is
			// successful
			response.append(doSave(favTabDes, wipDes, parseFavRows(favRows))); // save
			// the
			// fav
			// rows
		}

		return response.toString();
	}

	private void parseStream(String appData, Vector fundRows, Vector favRows) {
		StringTokenizer rowTokenizer = new StringTokenizer(appData, "\n");
		while (rowTokenizer.hasMoreTokens()) {
			String row = rowTokenizer.nextToken();
			String id = row.substring(0, row.indexOf("~"));
			if (id.equalsIgnoreCase("T009X")) {
				fundRows.add(row.substring(row.indexOf("~") + 1));
			} else {
				favRows.add(row.substring(row.indexOf("~") + 1));
			}
		}
	}

	private ArrayList<String> parseFundRows(Vector fundRows) {
		ArrayList<String> rows = new ArrayList<String>();
		setFundNumbers(new ArrayList()); // used to accumulate distinct fund
		// numbers
		Hashtable ht;
		for (int rowno = 0; rowno < fundRows.size(); rowno++) { // parse row
			// data into
			// hashtable
			IOTokenizer st = new IOTokenizer(
			        (String) fundRows.elementAt(rowno), "\t");
			ht = new Hashtable();
			while (st.hasMoreTokens()) {
				ht.put(st.nextToken(), st.nextToken());
			}
			rows.add(buildFundRow(ht, rowno));
		}
		return rows;
	}

	private ArrayList<String> parseFavRows(Vector favRows) {
		ArrayList<String> rows = new ArrayList<String>();
		Hashtable ht;
		for (int rowno = 0; rowno < favRows.size(); rowno++) { // parse row
			// data into
			// hashtable
			IOTokenizer st = new IOTokenizer((String) favRows.elementAt(rowno),
			        "\t");
			ht = new Hashtable();
			while (st.hasMoreTokens()) {
				ht.put(st.nextToken(), st.nextToken());
			}
			for (int i = 0; i < getFundNumbers().size(); i++) {
				String fundNumberNDate = (String) getFundNumbers().get(i);
				String fundNumber = fundNumberNDate.substring(0,
				        fundNumberNDate.indexOf("|"));
				String fundEffDate = fundNumberNDate.substring(fundNumberNDate
				        .indexOf("|") + 1);
				rows.add(buildFavRow(ht, rowno, fundNumber, fundEffDate));
			}
		}
		return rows;
	}

	private String buildFundRow(Hashtable ht, int rowno) {
		StringBuffer sb = new StringBuffer();
		int rownoplus1 = rowno + 1;
		String fundType = (String) ht.get("FUND_TYPE");
		String accountCode = "";
		String regCode = "";

		if (fundType.equals("V")) {
			accountCode = "S";
			regCode = "R";
			getFundNumbers().add(
			        ht.get("FUND_NUMBER") + "|" + ht.get("EFF_DATE")); // save
			// for
			// fav
			// table
		} else {
			accountCode = "G";
			regCode = "U";
		}

		sb.append(Constants.TABLE_ATTR_INSERT).append(Constants.STAB);
		sb.append(Constants.INSERT_OPERATION).append(Constants.STAB);
		sb.append(rownoplus1).append(Constants.STAB);
		sb.append(Constants.COMMON_TABLE_PREFIX).append(Constants.STAB);
		sb.append(ht.get("COMPANY_CODE")).append(Constants.STAB);
		sb.append(ht.get("FUND_NUMBER")).append(Constants.STAB);
		sb.append(ht.get("TAX_STATUS")).append(Constants.STAB);
		sb.append(ht.get("FUND_TYPE")).append(Constants.STAB);
		sb.append(ht.get("FUND_STATUS")).append(Constants.STAB);
		sb.append(regCode).append(Constants.STAB);
		sb.append(accountCode).append(Constants.STAB);
		sb.append(ht.get("FUND_NAME")).append(Constants.STAB);
		sb.append(ht.get("ABR_FUND_NAME")).append(Constants.STAB);
		sb.append(ht.get("EFF_DATE")).append(Constants.STAB);
		sb.append(ht.get("FUND_TERM_DT")).append(Constants.STAB);
		sb.append(ht.get("NEW_BUS_TERM_DT")).append(Constants.STAB);
		sb.append(ht.get("FUND_FAM_CODE")).append(Constants.STAB);
		sb.append(ht.get("FUND_ST_CODE")).append(Constants.STAB);
		sb.append(ht.get("REBAL")).append(Constants.STAB);
		sb.append(ht.get("RFEE_SUBSET_PTR")).append(Constants.STAB);
		sb.append(ht.get("HARD_CLOSE_EFF_DATE")).append(Constants.STAB);
		sb.append(ht.get("HARD_CLOSE_ORIGINATOR_CODE")).append(Constants.STAB);
		sb.append(ht.get("HARD_CLOSE_MEMO_CODE")).append(Constants.STAB);
		sb.append(((String)ht.get("HARD_CLOSE_SUCCESSOR_FUND")).trim()).append(Constants.STAB);
		sb.append(ht.get("LIQUIDATION_EFF_DATE")).append(Constants.STAB);
		sb.append(ht.get("LIQUIDATION_ORIGINATOR_CODE")).append(Constants.STAB);
		sb.append(ht.get("LIQUIDATION_MEMO_CODE")).append(Constants.STAB);
		sb.append(((String)ht.get("LIQUIDATION_SUCCESSOR_FUND")).trim()).append(Constants.STAB);
		sb.append("1111111111111111").append(Constants.SEOL); 
		return sb.toString();
	}

	private String buildFavRow(Hashtable ht, int rowno, String fundNumber,
	        String fundEffDate) {
		StringBuffer sb = new StringBuffer();
		int rownoplus1 = rowno + 1;
		sb.append(Constants.TABLE_ATTR_INSERT).append(Constants.STAB);
		sb.append(Constants.INSERT_OPERATION).append(Constants.STAB);
		sb.append(rownoplus1).append(Constants.STAB);
		sb.append(Constants.COMMON_TABLE_PREFIX).append(Constants.STAB);
		sb.append(getCompany()).append(Constants.STAB);
		sb.append(ht.get("FAV_CODE")).append(Constants.STAB);
		sb.append(fundEffDate).append(Constants.STAB);
		sb.append(fundNumber).append(Constants.STAB); // FAV_FUND_NUMBER
		sb.append(FAV_DEFAULT_DATE).append(Constants.STAB); // FAV_TERM_DATE
		sb.append(FAV_DEFAULT_DATE).append(Constants.STAB); // FAV_NB_TERM_DATE
		sb.append(ht.get("FAV_FACTOR")).append(Constants.STAB);
		sb.append(ht.get("FAV_CALC_IND")).append(Constants.STAB);
		sb.append(ht.get("FAV_USE_INDICATOR")).append(Constants.STAB);
		sb.append(ht.get("FAV_DESCRIPTION")).append(Constants.STAB);
		sb.append("001").append(Constants.STAB);
		sb.append("1111111111111111").append(Constants.SEOL); // changed
		// column
		// indicators
		return sb.toString();
	}

	private String doSave(String tabDes, String wipDes, ArrayList<String> rows) throws IOException {

		String res;
		String ddlname = tabDes.substring(tabDes.indexOf(Constants.STAB, 3),
		        tabDes.lastIndexOf(Constants.STAB));
		WIPRows wipRows = null;
		BufferedReader bfr = null;
		Connection connection = null;
		try {
			bfr = new BufferedReader(new StringReader(tabDes + wipDes
			        + convertToStream(rows)));
			wipRows = new WIPRows(bfr);
			
			if (ddlname.trim().equals("T009X")){
				connection = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);
				StringBuffer t009message = new StringBuffer();
				WIPRowsValidator validator = new WIPRowsValidator(wipRows, connection);
				validator.validate(t009message);
				if (t009message.length()>0)
					return t009message.toString();
			}
			
			wipRows.saveToWIPAsBatch();
			res = (ddlname + "~Success\n");

		} catch (Exception e) {
			res = (ddlname + "~" + e.getMessage());
		} finally {
				DBConnMgr.getInstance().releaseConnection(connection);
				if (bfr != null) {
					bfr.close();
				}
				if (wipRows != null) {
					WIPRows.destroy(wipRows);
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

	
}
