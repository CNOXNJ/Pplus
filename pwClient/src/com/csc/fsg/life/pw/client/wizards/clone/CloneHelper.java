/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone;
/* Modifications: ENH761 */
import java.io.*;
import java.util.*;

import javax.swing.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.common.util.*;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;

/* Modifications: T0103, T0091, ENH961 ,T0120*/

/**
 * Class CloneHelper
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CloneHelper {

	private static final String FILLER = "    "; // WMA TT SPR#273

	private ProductWizardApplet _applet = null;

	private HttpComm _httpComm = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * @param applet
	 */

	public CloneHelper(ProductWizardApplet applet) {

		_applet = applet;
		_httpComm = _applet.getHttpComm();
	}

	public NVPair[] getNextPlanKey(PlanCriteriaTO planCriteria) {
		StringBuffer sb = new StringBuffer(4096);
		NVPair results[] = null;
		try {
			_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
			_httpComm.addFormParameter(Actions.ACTION, Actions.CloneAction);
			int rc = _httpComm.postForm(sb, false);
			
			if (rc == 200) {
				results = parseData(sb);
			} 
			else{
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
			}
		} catch (Exception e) {
			results = null;
			CscModalDialog.showError( getNextPlanKeyErrorMessage(planCriteria), "Communication Error");
		}
		return results;
	}

	private String getNextPlanKeyErrorMessage(PlanCriteriaTO planCriteria) {
		String s = null;
		if (planCriteria.getCompanyCode() == null)
			s = "Error getting companies";
		else if (planCriteria.getProductCode() == null)
			s = "Error getting products";
		else if (planCriteria.getPlanCode() == null)
			s = "Error getting plans";
		else if (planCriteria.getIssueState() == null)
			s = "Error getting issue states";
		else if (planCriteria.getLineOfBusiness() == null)
			s = "Error getting LOBs";
		else if (planCriteria.getEffectiveDate() == null)
			s = "Error getting plan effective dates";
		return s;
	}

	/**
	 * Method applySecurity
	 * 
	 * @param companies
	 * @param schema
	 * @param forZero
	 * @return
	 */

//	protected NVPair[] applySecurity(NVPair[] companies, String schema,
//	        boolean forZero) {
//
//		ArrayList<NVPair> filteredValues = new ArrayList<NVPair>();
//		NVPair company = null;
//		// int auth = 0;
//		boolean permitted = false;
//
//		for (NVPair companie : companies) {
//			company = companie;
//			if (forZero) {
//				// auth = _applet.getUser().getAuthority(schema,
//				// company.getValue(),
//				// "000");
//				permitted = _applet.getUser().isPermitted(schema,
//				        company.getValue(), "000", PolicyConstants.UPDATE);
//			} else {
//				// auth = _applet.getUser().getAuthority(schema,
//				// company.getValue());
//				permitted = _applet.getUser().isPermitted(schema,
//				        company.getValue(), PolicyConstants.UPDATE);
//			}
//			// if ((auth != 0) && (auth != 1)) {
//			if (permitted) {
//				filteredValues.add(company);
//			}
//		}
//		NVPair[] retValue = new NVPair[filteredValues.size()];
//
//		for (int j = 0; j < filteredValues.size(); j++) {
//			retValue[j] = filteredValues.get(j);
//		}
//		return retValue;
//	}

	/**
	 * @param sb
	 * @return
	 * @exception IOException
	 */

	public NVPair[] parseData(StringBuffer sb) throws IOException {

		String s;
		BufferedReader br = null;
		ArrayList<NVPair> al = new ArrayList<NVPair>();

		try {
			br = new BufferedReader(new StringReader(sb.toString()));

			while ((s = br.readLine()) != null) {
				int start = 0;
				int end = s.indexOf(Constants.HTAB);

				String name = s.substring(start, end);

				start = ++end;
				String value = s.substring(start);

				al.add(new NVPair(name, value));
			}
		} finally {
			if (br != null) {
				br.close();
			}
		}

		NVPair nvp[] = new NVPair[al.size()];

		for (int i = 0; i < al.size(); i++) {
			nvp[i] = al.get(i);
		}

		return nvp;
	}

	/**
	 * @param combo
	 * @param nvp
	 */

	public void appendToComboBox(JComboBox combo, NVPair[] nvp) {

		if (nvp != null) {
			for (NVPair element : nvp) {
				combo.addItem(element);
			}

			combo.setEnabled(true);
		}
	}

	public String getData(PlanCriteriaTO planCriteria) {
		String data = "";
		
		try {
			StringBuffer results = new StringBuffer();
			_httpComm = _applet.getHttpComm();
			_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
			_httpComm.addFormParameter("TYPE", "LOAD");
			_httpComm.addFormParameter(Actions.ACTION, Actions.ClonePlanAction);
			int rc = _httpComm.postForm(results, false);
			
			if (rc==200){
				data = results.toString();
			}
			else
			{
				CscModalDialog.showError(_httpComm.getMessage(), "Error loading the data");
				data = "";
			}
		} catch (Throwable t) {
			CscModalDialog.showError(t.getMessage(), "Error loading the data");
			data = "";
		}
		return data;
	}

	/**
	 * @param _newMonths
	 * @param _newDays
	 * @param _newYears
	 */

	public void fillDates(JComboBox _newMonths, JComboBox _newDays,
	        JComboBox _newYears) {

		DateValidation dv = new DateValidation();

		_newMonths.removeAllItems();
		for (int i = 1; i < 13; i++) {
			if (i < 10) {
				_newMonths.addItem("0" + i);
			} else {
				_newMonths.addItem("" + i);
			}
		}
		_newMonths.setSelectedIndex(dv.getMonth() - 1);
		_newDays.removeAllItems();
		for (int i = 1; i <= dv.getDays(dv.getMonth()); i++) {
			if (i < 10) {
				_newDays.addItem("0" + i);
			} else {
				_newDays.addItem("" + i);
			}
		}
		_newDays.setSelectedIndex(dv.getDay() - 1);
		_newYears.removeAllItems();
		for (int i = 1900; i < dv.getYear() + 5; i++) {
			_newYears.addItem("" + i);
		}
		_newYears.setSelectedIndex(dv.getYear() - 1900);
	}

	/**
	 * @param environment
	 */

	public void fillEnvironments(JComboBox environment) {

		try {
			environment.removeAllItems();
			EnvironmentElement prompt = new EnvironmentElement(0,
					PlanClientDO.ENVIRONMENT_PROMPT, "");

			environment.addItem(prompt);
			Vector<EnvironmentElement> env = _applet.getAuthorizedEnvironments();

			for (int i = 0; i < env.size(); i++) {
				environment.addItem(env.elementAt(i));
			}
			environment.setSelectedIndex(0);
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
		}
	}

	public  String getTableTranslations(HttpComm httpComm, String ddlNames, PlanCriteriaTO planCriteria) {
		String data = "";

		try {
		
			StringBuffer results = new StringBuffer();
			httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
			httpComm.addFormParameter("TABLES", ddlNames);
			httpComm.addFormParameter("TYPE", "LOAD");
			httpComm.addFormParameter(Actions.ACTION, Actions.ClonePlanAction);
			int rc = httpComm.postForm(results, false);
	
			if (rc==200){
				data = results.toString();
			}
			else
			{
				CscModalDialog.showError(httpComm.getMessage(), "Error loading the data");
				data = "";
			}
		
		} catch (Throwable t) {
			CscModalDialog.showError(t.getMessage(), "Error loading the data");
			data = "";												
		}
		return data;
	}

	/**
	 * @param data
	 * @return
	 */

	public static Object[][] getTableData(String data) {

		StringTokenizer tokenizer = new StringTokenizer(data, Constants.SEOL);
		ArrayList<String> v = new ArrayList<String>();

		while (tokenizer.hasMoreTokens()) {
			String line = tokenizer.nextToken();

			v.add(line);
		}
		Object[][] obj = new Object[v.size()][1];

		for (int i = 0; i < v.size(); i++) {
			obj[i][0] = formatRow(v.get(i)); // WMA TT SPR# 273
		}
		return obj;
	}

	// WMA TT SPR# 273: Add indentation for subordinate tables.
	private static String formatRow(Object obj) {
		StringTokenizer tokenizer = new StringTokenizer((String) obj, "-");
		StringBuffer displayData = new StringBuffer("");
		tokenizer.nextToken(); // Discard Parent Table value
		// Use level value to insert leading spaces (indentation)
		int levelInt = Integer.valueOf(tokenizer.nextToken().trim()).intValue();
		for (; levelInt > 1; levelInt--)
			displayData.append(FILLER);
		displayData.append(tokenizer.nextToken().trim() + " - "); // ddlName
		displayData.append(tokenizer.nextToken().trim()); // translatedName
		return displayData.toString();
	}
}
