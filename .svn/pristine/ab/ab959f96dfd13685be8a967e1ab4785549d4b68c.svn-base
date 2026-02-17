/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.wizards;

import java.io.BufferedReader;
import java.io.StringReader;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.StringTokenizer;
import java.util.Vector;

import org.apache.commons.logging.Log;


import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanRowTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.WIPProperties;
import com.csc.fsg.life.pw.web.avm.PlanNameAssistent;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.WIPRows;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0103, T0091, T0120, WMABASEIXI-4679*/

/**
 * Class PACWizardManager
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PACWizardManager implements WizardManager {

	private static Log log = PWServerLogManager.getLog(PACWizardManager.class
	        .getName());

	private boolean debug = false;
	private User user;
	private String projectName;
	private ConvertToString cts = new ConvertToString();

	private Environment environment = null;
	

	public PACWizardManager() {
		debug = log.isDebugEnabled();
	}



	public String getProjectName() {
		return projectName;
	}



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

	public String getData(String field, String params) throws Exception {

		if (params == null) {
			return "Error!\nNull Parameter";
		}

		// AllowVal ao = AllowVal.getInstance();
		String LOBCodeData = "";
		String ProdCodeData = "";
		String toSend = "";

		Connection planConn = null;
		
		try {
			
			planConn = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.APPL);

			if (debug) {
				log.debug("IN PAC GET DATA the param is" + params);
			}

			if (field.equals("PRODUCT_CODE")) {
				String LOBCodes = cts.hashToString(environment.getAssistent()
				        .getLOBCodesAndNames(params));

				LOBCodeData = "LOB_CODE\tLINE OF BUSINESS\t***-All Lines of Business"
				        + "\t" + LOBCodes;

				// WMABASEIXI-4679 - filter product list
				Hashtable<String, String> avList = WizardUtils.getAVList(environment.getId(),
						params, null, null, "PRODUCT_CODE");
				Hashtable<String, String> productList = new Hashtable<String, String>();
				for ( String key : avList.keySet() ) {
					if ( key.startsWith("*") || key.startsWith("A") || key.startsWith("U") || key.startsWith("T") ) {
						productList.put(key, avList.get(key));
					}
				}
				String pcode = cts.hashToString(productList);

				ProdCodeData = "PRODUCT_CODE\tPRODUCT" + "\t" + pcode;
				toSend = LOBCodeData + "\n" + ProdCodeData;
			}

			if (field.equals("PLAN_CODE")) {

				String plan = null;
				StringBuffer pcode = new StringBuffer();
				StringTokenizer tab = new StringTokenizer(params, "\t");
				String company = tab.nextToken();
				String product = tab.nextToken();

				if (debug) {
					log.debug("The company and product selected are" + company
					        + " " + product);
				}

				PlanRowRetriever ppr = new PlanRowRetriever(environment);
				PlanCriteriaTO planCriteria = new PlanCriteriaTO();
				planCriteria.setEnvironment(environment.getId());
				planCriteria.setCompanyCode(company);
				planCriteria.setProductCode(product);
				ArrayList<PlanRowTO> planRows = ppr.getPlanRowsFor(planCriteria);
				//ArrayList planRows = ppr.getPlanRowsFor(company, product,
				//        "NONE");

				// Hashtable ht = new Hashtable();

				if (debug) {
					log.debug("The no of plan rows obtained are"
					        + planRows.size());
				}

				String planCode, planName;
				ArrayList<String> planCodes = new ArrayList<String>();
				int size = planRows.size();

				for (int i = 0; i < size; i++) {
					PlanRowTO planRow = planRows.get(i);
					planCode = planRow.getPlanCode();

					if (planCodes.contains(planCode)) {
						continue;
					}
					planName = PlanNameAssistent.getPlanName(new PlanTO(planRow), planConn);
					if ((planName == null)) {
						planName = planRow.getPlanCode();
						}
						pcode.append(planCode + "-" + planName + "\t");
						planCodes.add(planCode);
					}

				toSend = "PLAN_CODE\tPLAN\t******-All Plans\t"
				        + pcode.toString() + "\n";
			}

		} catch (java.lang.Throwable ivjExc) {
			toSend = "Error.\n" + ivjExc.getMessage()
			        + " while getting Data for the Selected Company ";
		} finally {
	
			DBConnMgr.getInstance().releaseConnection(planConn);
	
		}
		return toSend;
	}

	/**
	 * Method loadData
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String loadData() throws Exception {

		String ioData = null;
		String allowableValues = null;
		String projectNames = null;
		String toSend = "";

		ioData = getIOData();
		allowableValues = getAllowables();
		projectNames = getProjectNames();
		toSend = projectNames + "\n" + ioData + "\n" + allowableValues;

		return toSend;
	}

	/**
	 * Method getIOData
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String getIOData() throws Exception {

		String compCodeData = "";

		Hashtable<String, String>companies = WizardUtils.getCompaniesWithTableUpdatable(environment.getAssistent().getCompanyCodesAndNames(),user,environment.getId(),"016");
		String companyCodes = cts
		        .hashToString(companies);
	
		//String companyCodes = cts
		  //      .hashToString(environment.getAssistent().getCompanyCodesAndNames());

		compCodeData = "COMPANY_CODE\tCOMPANY\t" + "\t" + companyCodes;
		if (debug) {
			log.debug("Got Company Codes" + companyCodes);
		}
	
		return compCodeData + "\n";
	}

	/**
	 * Method getProjectNames
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String getProjectNames() throws Exception {

		String wipData = null;

	

		if (debug) {
			log.debug("In getProjectNames method, Trying to get data");
		}
		String projNames = cts.alToString(WIPRows.getDistinctItemsFromWIP(
		        environment, WIPProperties.getInstance().getProjectName(),
		        false));

		wipData = "Project_Name" + "\t" + projNames;
		
		return wipData;
	}

	/**
	 * Method getAllowables
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String getAllowables()  {

		String sendAllow = "";

	
			// AllowVal ao = AllowVal.getInstance();
		String helpURL = WizardUtils.getHelpURL(environment.getId(),"COMPANY_CODE", "T016X");

		if (debug) {
			log.debug("Got URL for Help Links " + helpURL);
		}
		sendAllow = "HELP" + "\t" + helpURL + "\n";
		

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

		DaysInDateRange dr = null;
		boolean dupEntry = false;
		Vector<String> entries = new Vector<String>(100, 100);

		entries.add(new String(" "));
		String tabDes = "0\t8\tT016X\t016\n";
		String dataRows = null;
		String wipDes = null;
		String res = "";
		StringBuffer dupMsg = new StringBuffer("Duplicate entries removed\n");
		StringBuffer errRow = new StringBuffer(
		        "Exception(s) while sending to Wip\n\n\nRow Number            Error\n");
		StringBuffer wipRows = null;
		StringBuffer sbf = null;

		int count = 0;
		int dupCount = 0;

		if (debug) {
			log.debug("Trying to Save Data to WIP...");
		}

		if (appData == null) {
			if (debug) {
				log.debug("NO DATA FROM APPLET");
			}
			return "NO DATA FROM APPLET";
		}

		if (debug) {
			log.debug("Start Saving to WIP at :" + System.currentTimeMillis());
		}
		if (debug) {
			log.debug("The Data Posted from Applet is " + appData);
		}

		Vector rows = new Vector();
		StringTokenizer row = new StringTokenizer(appData, "\n");

		while (row.hasMoreElements()) {
			rows.add(row.nextToken());
		}

		// WIPSaveAssistent wsa=new WIPSaveAssistent();
		WIPRows wr = null;
		Hashtable ht = null;

		if (debug) {
			log.debug("The No of Rows Selected.." + rows.size());
		}

	

			for (int rowno = 0; rowno < rows.size(); rowno++) {
				StringTokenizer st = new StringTokenizer((String) rows
				        .elementAt(rowno), "\t");

				ht = new Hashtable();

				while (st.hasMoreElements()) {
					ht.put(st.nextToken(), st.nextToken());
				}

				Vector<String> days = new Vector<String>();
				int dates[] = new int[7];

				dates[1] = Integer.parseInt((String) ht.get("STYEAR"));
				dates[2] = Integer.parseInt((String) ht.get("STMONTH"));
				dates[3] = Integer.parseInt((String) ht.get("STDATE"));

				dates[4] = Integer.parseInt((String) ht.get("EYEAR"));
				dates[5] = Integer.parseInt((String) ht.get("EMONTH"));
				dates[6] = Integer.parseInt((String) ht.get("EDATE"));

				dr = new DaysInDateRange(dates[1], dates[3], dates[2],
				        dates[4], dates[6], dates[5]);
				days = dr.getDays();

				BufferedReader bfr = null;

				wipDes = environment.getId() + "\t" + ht.get("COMPANY_CODE") + "\t"
				        + "  " + "\t" + getProjectName() + "\t" + user.getUserId()
				        + "\n";
				wipRows = new StringBuffer();
				wipRows.append(tabDes + wipDes);

				for (int dayno = 0; dayno < days.size(); dayno++) {

					int dno = dayno + 1;

					dataRows = "1\tINSERT\t"
					        + dno
					        + "\tC\t"
					        + ht.get("COMPANY_CODE")
					        + "\t"
					        + ht.get("PRODUCT_PREFIX")
					        + "\t"
					        + ht.get("PRODUCT_SUFFIX")
					        + "\t"
					        + ht.get("PLAN_NAME")
					        + "\t"
					        + ht.get("LOB_CODE")
					        + "\t"
					        + dr.getExtDay(days.elementAt(dayno),
					                (String) ht.get("PAY_DATE")) + "\t"
					        + ht.get("CR_IND") + "\t" + days.elementAt(dayno)
					        + "\t111111111\n";
					String compRow = ht.get("COMPANY_CODE")
					        + "\t"
					        + ht.get("PRODUCT_PREFIX")
					        + "\t"
					        + ht.get("PRODUCT_SUFFIX")
					        + "\t"
					        + ht.get("PLAN_NAME")
					        + "\t"
					        + ht.get("LOB_CODE")
					        + "\t"
					        + dr.getExtDay(days.elementAt(dayno),
					                (String) ht.get("PAY_DATE")) + "\t"
					        + ht.get("CR_IND") + "\t" + days.elementAt(dayno)
					        + "\t111111111\n";

					compRow = compRow.trim();

					for (int chk = 0; chk < entries.size(); chk++) {
						String prRow = entries.elementAt(chk);

						prRow = prRow.trim();
						if (compRow.equals(prRow)) {
							dupEntry = true;
							dupCount++;
						}
					}

					if (!dupEntry) {
						if (debug) {
							log.debug("The Row Sending to WIP" + tabDes
							        + wipDes + dataRows);
						}

						entries.add(compRow);
						wipRows.append(dataRows);

					} else {
						if (debug) {
							log.debug("Duplicate Entry in Row " + (rowno + 1)
							        + "for the Date" + days.elementAt(dayno));
						}
						dupMsg
						        .append(" on Day " + days.elementAt(dayno)
						                + "\n");
						dupEntry = false;
						if (debug) {
							log.debug("Duplicate Entry Found\n" + "Row:"
							        + (rowno + 1) + " on Day "
							        + days.elementAt(dayno));
						}
					}

				}

				bfr = new BufferedReader(new StringReader(wipRows.toString()));
				wr = new WIPRows(bfr);
				res = wr.saveToWIP();

				sbf = new StringBuffer();
				boolean isError = cts.parseResults(res, sbf);
				if (isError) {
					count++;
					errRow.append(sbf.toString());
					if (debug) {
						log.debug("Exception While Sending to WIP \n"
						        + sbf.toString());
					}
				}
				sbf = null;
				ht = null;
				bfr.close();
				WIPRows.destroy(wr);
			}

			if (dupCount == 0) {
				if (count == 0) {
					res = "Success!";
				} else {
					res = errRow.toString();
				}
				if (debug) {
					log.debug(res);
				}
			} else {
				res = dupMsg.toString();
				if (count == 0) {
					res = res
					        + "Remaining Entries are Sent to WIP Successfully.";
				} else {
					res = res + "\n" + errRow.toString();
				}
				dupCount = 0;
				if (debug) {
					log.debug(res);
				}

			}
		
		
		return res;
	}

	/**
	 * Method validateData
	 * 
	 * @param ht
	 * @return
	 */

	public boolean validateData(Hashtable ht) {

	
		if (ht.isEmpty()) {
			return false;
		}

		if ((ht.get("COMPANY_CODE") == null)
		        || (ht.get("PRODUCT_PREFIX") == null)
		        || (ht.get("PRODUCT_SUFFIX") == null)
		        || (ht.get("LOB_CODE") == null)
		        || (ht.get("FREQUENCY") == null)
		        || (ht.get("STYEAR") == null)
		        || (ht.get("STMONTH") == null)
		        || (ht.get("STDATE") == null) || (ht.get("EDATE") == null)
		        || (ht.get("EMONTH") == null)
		        || (ht.get("EYEAR  ") == null)) {
			return false;
		}

	
		return true;

	}

}
