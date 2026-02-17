/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.wizards;

import java.io.BufferedReader;
import java.io.StringReader;
import java.util.Hashtable;
import java.util.StringTokenizer;

import org.apache.commons.logging.Log;


import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.util.WIPProperties;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.WIPRows;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/**
 * Class LOBWizardManager
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
/* Modifications : HAVMENH ,T0120*/

public class LOBWizardManager implements WizardManager {

	private static Log log = PWServerLogManager.getLog(LOBWizardManager.class
	        .getName());

	private boolean debug = false;
	private String company = null;
	private User user = null;
	private String res = "";
	private ConvertToString cts = new ConvertToString();
	private Environment environment;

	/**
	 * Constructor LOBWizardManager
	 */

	public LOBWizardManager() {
		debug = log.isDebugEnabled();
	}

	

	public String getData(String field, String params) {
		return "";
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

	public void setParam(String projectName, User user,  Environment environment,
	        String activeCompany) {

		this.user = user;
		this.environment = environment;
		this.company = activeCompany;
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
		String ldata = null;

		if (debug) {
			log.debug("In Load data method, Trying to get data");
		}

	
		ioData = getIOData();
		if (debug) {
			log.debug("Got data from IO" + ioData);
		}
		allowableValues = getAllowables();
		if (debug) {
			log.debug("Got data from Allowable Values" + allowableValues);
		}
		projectNames = getProjectNames();
		if (debug) {
			log.debug("Got Project Names" + projectNames);
		}
		if (debug) {
			log
			        .debug("In Load data method, Trying to send data"
			                + projectNames + "\n" + ioData + "\n"
			                + allowableValues);
		}
		ldata = projectNames + "\n" + ioData + "\n" + allowableValues;
	

	return ldata;

	}

	/**
	 * Method getIOData
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String getIOData() throws Exception {

		String CompCodeData = "";
		String LOBCodeData = "";

		if (debug) {
			log.debug("In getIOData method, Trying to get data");
		}


		Hashtable<String, String>companies = WizardUtils.getCompaniesWithTableUpdatable(environment.getAssistent().getCompanyCodesAndNames(),user,environment.getId(),"008");
		String companyCodes = cts.hashToString(companies);

		CompCodeData = "COMPANY_CODE" + "\t" + companyCodes;
		if (debug) {
			log.debug("Got Company Codes" + companyCodes);
		}
		String LOBCodes = cts.vectorToString(environment.getAssistent().getLOBCodes(null));

		LOBCodeData = "LOB_CODE" + "\t" + LOBCodes;
		if (debug) {
			log.debug("Got Lob Codes" + LOBCodes);
		}
	

		return CompCodeData + "\n" + LOBCodeData;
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
		if (debug) {
			log.debug("Got Project Names" + projNames);
		}
	
		return wipData;
	}

	/**
	 * Method getAllowables
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String getAllowables() throws Exception {

		String sendAllow = "";

	

		String atype = cts.hashToString(WizardUtils.getAVList(environment.getId(),
		        company, null, "T008X", "ANNUITY_TYPE"));
		String qualInd = cts.hashToString(WizardUtils.getAVList(environment.getId(),
		        company, null, "T008X", "QUAL_IND"));
		String groupInd = cts.hashToString(WizardUtils.getAVList(environment.getId(),
		        company, null, "T008X", "GROUP_INDICATOR"));
		String penInd = cts.hashToString(WizardUtils.getAVList(environment.getId(),
		        company, null, "T008X", "PENSION_INDICATOR"));
		String defImmedInd = cts.hashToString(WizardUtils.getAVList(
				environment.getId(), company, null, "T008X", "DEFERRED_IMMED_IND"));

		String helpURL = WizardUtils.getHelpURL(environment.getId(),"COMPANY_CODE", "T008X");

		sendAllow = "ANNUITY_TYPE" + "\t" + atype + "\n" + "QUAL_IND"
		        + "\t" + qualInd + "\n" + "GROUP_INDICATOR" + "\t"
		        + groupInd + "\n" + "PENSION_INDICATOR" + "\t" + penInd
		        + "\n" + "DEFERRED_IMMED_IND" + "\t" + defImmedInd + "\n"
		        + "HELP" + "\t" + helpURL;
	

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

		String tabDes = "0\t9\tT008X\t008\n";
		String dataRows = null;
		String wipDes = null;
		StringBuffer sbf = null;

		if (appData == null) {
			if (debug) {
				log.debug("NO DATA FROM APPLET");
			}
			return "Error!\nNO DATA FROM APPLET";
		}

		if (debug) {
			log.debug("The Data Posted from Applet is " + appData);
		}

	
			StringTokenizer st = new StringTokenizer(appData, "\t");
			Hashtable ht = new Hashtable();

			while (st.hasMoreElements()) {
				ht.put(st.nextToken(), st.nextToken());
			}
			boolean valid = validateData(ht);

			if (valid) {

				String compCode = (String) ht.get("COMPANY_CODE");
				String lobCode = (String) ht.get("LOB_CODE");
				String lobName = (String) ht.get("LOB_NAME");
				String lobNameAbbr = (String) ht.get("LOB_NM_ABBRV");
				String qualInd = (String) ht.get("QUAL_IND");
				String grpInd = (String) ht.get("GROUP_INDICATOR");
				String penInd = (String) ht.get("PENSION_INDICATOR");
				String annuity = (String) ht.get("ANNUITY_TYPE");
				String deferredInd = (String) ht.get("DEFERRED_IMMED_IND");

				dataRows = "1\tINSERT\t0\tC\t" + compCode + "\t" + lobCode
				        + "\t" + lobName + "\t" + lobNameAbbr + "\t" + qualInd
				        + "\t" + grpInd + "\t" + penInd + "\t" + annuity + "\t"
				        + deferredInd + "\t" + "111111111\n";
				wipDes = environment.getId() + "\t" + compCode + "\t" + "  " + "\t"
				        + ht.get("PROJECT_NAME") + "\t" + user.getUserId() + "\n";

				if (debug) {
					log.debug("The Data Sending to WIP is " + tabDes + wipDes
					        + dataRows);
				}

				BufferedReader bfr = new BufferedReader(new StringReader(tabDes
				        + wipDes + dataRows));
				WIPRows wr = new WIPRows(bfr);

				res = wr.saveToWIP();
				if (debug) {
					log.debug("The Response from the WIP is " + res);
				}
			
				bfr.close();
			

				sbf = new StringBuffer();
				boolean isError = cts.parseResults(res, sbf);
				if (isError) {
					res = sbf.toString();
				} else {
					res = "Success";
				}
				sbf = null;

				WIPRows.destroy(wr);
			} else {
				if (debug) {
					log.debug("Insufficient Data from Applet");
				}
				res = "Error!\nInsufficient Data from Applet\n";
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
			        || (ht.get("LOB_CODE") == null)
			        || (ht.get("LOB_NAME") == null)
			        || (ht.get("LOB_NM_ABBRV") == null)
			        || (ht.get("QUAL_IND") == null)
			        || (ht.get("GROUP_INDICATOR") == null)
			        || (ht.get("PENSION_INDICATOR") == null)
			        || (ht.get("ANNUITY_TYPE") == null)
			        || (ht.get("ENVIRONMENT") == null)
			        || (ht.get("PROJECT_NAME") == null)) {
				return false;
			}

	
		return true;

	}

	
}
