/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

/*
 * Program : Healper class for IO operations for Updating Reserve Interest Rate
 * Programmer : Deb / Tushar Gadhave Start Date : 05/22/2001 End Date :
 * 05/31/2001 BA : Kathe H. Tables Used : T000, TA59F, T009X, T024X Total 196
 * Lines Classes Depends are 1. ResIntRate.java 2. ResIntRateInternalFrame.java
 * 3. IRTWizardManager.java 4. ReserveInterestRateHealper.java 5.
 * UpdExportServlet.java 6. ListChooserUpd.java 7. UpdExport.jsp
 */

package com.csc.fsg.life.pw.web.actions.wizards;

import java.util.Hashtable;
import java.util.Vector;

import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;

/* Modifications: T0091 */

/**
 * Class ReserveInterestRateHelper
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ReserveInterestRateHelper extends WizObject {

	private Environment environment;

	/**
	 * Constructor ReserveInterestRateHelper
	 * 
	 * @param envAgent
	 */

	public ReserveInterestRateHelper(Environment environment) {

		super();
		this.environment = environment;
	}

	/*  */

	/**
	 * Method getRowsFromT060X
	 * 
	 * @param companyCode
	 * @param subset
	 * @return
	 */

	public Vector<Row> getRowsFromT060X(String companyCode, String subset)
	        throws Exception {

		Vector<Row> retVal = new Vector<Row>();

		TableFilter tableFilter = new TableFilter();
		tableFilter.setCompanyCode(companyCode);
		tableFilter.setTableSubset(subset);
		Vector<Row> rows = environment.getTableDescMgr().getTableDescriptor("060").getTableRows(environment,tableFilter);
				
		for (int i = 0; i < rows.size(); i++) {
			Row row = rows.elementAt(i);

			retVal.addElement(row);

		}

		return retVal;
	}

	/**
	 * Method getRowsFromT060X
	 * 
	 * @param companyCode
	 * @param productPrefix
	 * @param productSuffix
	 * @param subset
	 * @return
	 */

	public Vector<Row> getRowsFromT060X(String companyCode, String productPrefix,
	        String productSuffix, String subset) throws Exception {

		Vector<Row> retVal = new Vector<Row>();

		TableFilter tableFilter = new TableFilter();
		tableFilter.setCompanyCode(companyCode);
		tableFilter.setTableSubset(subset);
		tableFilter.setProductPrefix(productPrefix);
		Vector<Row> rows = environment.getTableDescMgr().getTableDescriptor("060").getTableRows(environment,tableFilter);

		for (int i = 0; i < rows.size(); i++) {
			Row row = rows.elementAt(i);

			boolean prefixMatch = false;

			if (productPrefix == null) {
				prefixMatch = true;
			} else {
				if (productPrefix.trim().equals("*")) {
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
				if (productSuffix.trim().equals("*")) {
					suffixMatch = true;
				}
				// else {
				// if
				// (row.getProductSuffix().trim().equals(Constants.HIGHVALUES_1_BYTE))
				// {
				// suffixMatch = true;
				// } else {
				// if
				// (productSuffix.trim().equals(row.getProductSuffix().trim()))
				// {
				// suffixMatch = true;
				// } else {
				// suffixMatch = false;
				// }
				// }
				// }
			}

			if (prefixMatch && suffixMatch) {
				retVal.addElement(row);
			}

		} // for

		return retVal;
	}

	/**
	 * Method getRowsFromTA59F
	 * 
	 * @param companyCode
	 * @param tableSubset
	 * @return
	 */

	public Vector<Row> getRowsFromTA59F(String companyCode, String tableSubset)
	        throws Exception {

		TableFilter tableFilter = new TableFilter();
		tableFilter.setCompanyCode(companyCode);
		tableFilter.setTableSubset(tableSubset);
		return environment.getTableDescMgr().getTableDescriptor("A59").getTableRows(environment,tableFilter);
	}

	/**
	 * Method getRowsFromT009X
	 * 
	 * @param companyCode
	 * @param fundNumber
	 * @return
	 */

	public Vector<Row> getRowsFromT009X(String companyCode, String fundNumber)
	        throws Exception {

		Vector<Row> retVal = new Vector<Row>();

		TableFilter tableFilter = new TableFilter();
		tableFilter.setCompanyCode(companyCode);
		Vector<Row> rows = environment.getTableDescMgr().getTableDescriptor("009").getTableRows(environment,tableFilter);

		for (int i = 0; i < rows.size(); i++) {
			Row row = rows.elementAt(i);

			String fundnumberindb = row.getValueOf(FieldNames.T009X_FUND_NUMBER);

			if (fundnumberindb != null) {
				if (fundNumber != null) {
					if (fundnumberindb.trim().equals(fundNumber.trim())) {
						retVal.addElement(row);
					}
				} else {
					retVal.addElement(row);
				}
			}

		}
		return retVal;
	}

	// public Vector getRowsFromT024X( String companyCode, String
	// productPrefix,String subset,String FundCode) {

	/**
	 * Method getRowsFromT024X
	 * 
	 * @param companyCode
	 * @param subset
	 * @return
	 */

	public Vector<Row> getRowsFromT024X(String companyCode, String subset)
	        throws Exception {

		Vector<Row> retVal = new Vector<Row>();

		TableFilter tableFilter = new TableFilter();
		tableFilter.setCompanyCode(companyCode);
		tableFilter.setTableSubset(subset);
		Vector<Row> rows = environment.getTableDescMgr().getTableDescriptor("024").getTableRows(environment,tableFilter);

		for (int i = 0; i < rows.size(); i++) {
			Row row = rows.elementAt(i);

			retVal.addElement(row);

		}
		return retVal;
	}

	/**
	 * Method getCompanyCodesAndNames
	 * 
	 * @return
	 */

	public Hashtable<String, String> getCompanyCodesAndNames() throws Exception {

		return environment.getAssistent().getCompanyCodesAndNames();
//		Hashtable retVal = new Hashtable();
//		TableFilter filter = new TableFilter();
//
//		filter.setEnvironment(environment.getId());
//		filter.setTableId("001");
//		envAgent.filterTable(filter, 1);
//
//		Vector rows = filter.getRows();
//
//		for (int i = 0; i < rows.size(); i++) {
//			Row row = (Row) rows.elementAt(i);
//			retVal.put(row.getCompanyCode(), row.getValueOf(FieldNames.T001X_COMPANY_NAME));
//		}
//		return retVal;
	}

}
