
package com.csc.fsg.life.pw.web.actions.wizards;

import java.io.BufferedReader;
import java.io.StringReader;
import java.util.Hashtable;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.Vector;


import com.csc.fsg.life.pw.common.PolicyConstants;
import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.util.WIPProperties;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.WIPRows;
import com.lowagie.text.pdf.hyphenation.TernaryTree.Iterator;


/* Modifications: T0091,HAVMENH,T0120,WMABASEIXI-4679 */

/**
 * Class DBWizardManager
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class DBWizardManager implements WizardManager {

	/*private static Log log = PWServerLogManager.getLog(DBWizardManager.class
	        .getName());*/

	private String company = null;
	
	private String projectName;
	
	private Environment environment;
	
	private User user = null;
	
	private ConvertToString cts = new ConvertToString();

	public DBWizardManager() {
	}

	public String getProjectName() {
		return projectName;
	}
	
	

	public void setParam(String projectName, User user, Environment environment,
	        String activeCompany) {

		this.projectName = projectName;
		this.user = user;
		this.environment = environment;
		this.company = activeCompany;
	}


	public String getData(String field, String params) {

		if (params == null) 
			return "Error!\nNull Parameter";
		
		String LOBCodeData = "";
		String ProdCodeData = "";
		String toSend = "";

		try {
	
			String LOBCodes = cts.hashToString(environment.getAssistent().getLOBCodesAndNames(params));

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

		} catch (java.lang.Throwable ivjExc) {
			toSend = "Error.\n"
			        + ivjExc.getMessage()
			        + " while getting  products and lobcodes for the Company Selected";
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

		String ioData = null;
		String allowableValues = null;
		String projectNames = null;
		String toSend = "";

		try {
			ioData = getIOData();
			allowableValues = getAllowables();
			projectNames = getProjectNames();
			toSend = projectNames + "\n" + ioData + "\n" + allowableValues;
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

		Hashtable<String, String>companies = WizardUtils.getCompaniesWithTableUpdatable(environment.getAssistent().getCompanyCodesAndNames(),user,environment.getId(),"018");;
		return "COMPANY_CODE\tCOMPANY\t" + "\t" + cts.hashToString(companies);
		
	}
	
	

	/**
	 * Method getProjectNames
	 * 
	 * @return
	 * @throws EmptyDataException
	 */

	public String getProjectNames() throws Exception {

		String wipData = null;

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

	public String getAllowables() throws Exception {

		String sendAllow = "";

		
	
		String bfreq = cts.hashToString(WizardUtils.getAVList(environment.getId(),
		        company, null, "T018X", "BILLING_FREQUENCY"));

		String helpURL = WizardUtils.getHelpURL(environment.getId(),"COMPANY_CODE", "T018X");

		sendAllow = "BILLING_FREQUENCY\tFREQUENCY" + "\t" + bfreq + "\n"
		        + "HELP" + "\t" + helpURL + "\n";
	

		return sendAllow;
	}

	/**
	 * Method saveToWip
	 * 
	 * @param appData
	 * @return
	 * @throws InvalidDataException
	 */

	public String saveToWip(String appData) throws InvalidDataException {

		/* WipRowCollection for saving to WIP (New Way) */

		StringBuffer sbf = null;
		StringBuffer wipRows = null;
		WIPRows wr = null;

		boolean dupEntry = false;
		Vector<String> entries = new Vector<String>(100, 100);

		entries.add(new String(" "));
		String tabDes = "0\t8\tT018X\t018\n";
		String dataRows = null;
		String wipDes = null;
		String res = "";
		StringBuffer dupMsg = new StringBuffer("Duplicate entries removed \n");
		StringBuffer errRow = new StringBuffer(
		        "Exception(s) while sending to Wip\n\n\n Row Number           Error  \n");

		int count = 0;
		int dupCount = 0;

		if (appData == null) {
			return "Error!\nNO DATA FROM APPLET";
		}

		Vector rows = new Vector();
		StringTokenizer row = new StringTokenizer(appData, "\n");

		while (row.hasMoreElements()) {
			rows.add(row.nextToken());
		}

		// WIPSaveAssistent wsa=new WIPSaveAssistent();
		Hashtable ht = null;
		DaysInDateRange dr = null;


		try {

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

				dr = new DaysInDateRange(dates[1], dates[2], dates[3],
				        dates[4], dates[5], dates[6]);
				days = dr.getDays();

				BufferedReader bfr = null;

				wipDes = environment.getId() + "\t" + ht.get("COMPANY_CODE") + "\t"
				        + "  " + "\t" + getProjectName() + "\t" + user.getUserId()
				        + "\n";
				wipRows = new StringBuffer();
				wipRows.append(tabDes + wipDes);

				for (int dayno = 0; dayno < days.size(); dayno++) {

					int dno = dayno + 1;

					dataRows = "1\tINSERT\t" + dno + "\tC\t"
					        + ht.get("COMPANY_CODE") + "\t"
					        + ht.get("PRODUCT_PREFIX") + "\t"
					        + ht.get("PRODUCT_SUFFIX") + "\t"
					        + ht.get("LOB_CODE") + "\t" + ht.get("FREQUENCY")
					        + "\t" + days.elementAt(dayno) + "\t"
					        + days.elementAt(dayno) + "\t" + "0"
					        + "\t111111111\n";

					String compRow = ht.get("COMPANY_CODE") + "\t"
					        + ht.get("PRODUCT_PREFIX") + "\t"
					        + ht.get("PRODUCT_SUFFIX") + "\t"
					        + ht.get("LOB_CODE") + "\t" + ht.get("FREQUENCY")
					        + "\t" + days.elementAt(dayno) + "\t" + "\t"
					        + days.elementAt(dayno) + "\t" + "0"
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
						
						wipRows.append(dataRows);
						entries.add(compRow);
					} else {
						
						dupMsg.append("on Day " + days.elementAt(dayno) + "\n");
						dupEntry = false;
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
				
				}
				sbf = null;
				ht = null;
				bfr.close();
				wipRows = null;
				WIPRows.destroy(wr);

			}

			if (dupCount == 0) {
				if (count == 0) {
					res = "Success!";
				} else {
					res = errRow.toString();
				}
			
			} else {
				res = dupMsg.toString();
				if (count == 0) {
					res = res
					        + "\nRemaining Entries are Sent to WIP Successfully.";
				} else {
					res = res + "\n" + errRow.toString();
				}
				dupCount = 0;
			
			}

		} catch (java.lang.Throwable ivjExc) {
			res = "Error!\nWhile Sending Data to WIP\n" + ivjExc.getMessage();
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
