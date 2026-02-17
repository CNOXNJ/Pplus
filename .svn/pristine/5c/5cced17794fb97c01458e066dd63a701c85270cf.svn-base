/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

/*
 * Program : Healper class for IO operations for Updating Interest Rate
 * Programmer : Tushar Gadhave Start Date : 05/22/2001 End Date : 05/31/2001 BA :
 * Kathe H. Tables Used : T000, T009X, TAD3F, T010X, T024X, T025X Total 250
 * Lines Classes Depends are 1. IntRateUpdate.java 2. IntRateInternalFrame.java
 * 3. IRUWizardManager.java 4. UpdateInterestRateHealper.java 5.
 * UpdExportServlet.java 6. ListChooserUpd.java 7. UpdExport.jsp
 */

package com.csc.fsg.life.pw.web.actions.wizards;

import java.sql.*;
import java.util.Hashtable;
import java.util.Vector;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.biz.exception.WrapperException;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;

/* Modifications: T0103, T0091, CCCV-E768 */

/**
 * Class UpdateInterestRateHelper
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class UpdateInterestRateHelper extends WizObject {

	private Environment environment;

	private static Log _log = PWServerLogManager
	        .getLog(UpdateInterestRateHelper.class.getPackage().getName());

	// if set to false no output will be displayed to consol.
	boolean verbos = false;

	/**
	 * Constructor UpdateInterestRateHelper
	 * 
	 * @param envAgent
	 */

	public UpdateInterestRateHelper(Environment environment) {

		super();
		this.environment = environment;
	}

	/**
	 * Method getFundNoNameFromT009X
	 * 
	 * @return
	 */

	public Hashtable getFundNoNameFromT009X() throws Exception {

	
		Hashtable retVal = new Hashtable();
		
		TableFilter tableFilter = new TableFilter();
		Vector<Row> rows = environment.getTableDescMgr().getTableDescriptor("009").getTableRows(environment,tableFilter);

		for (int i = 0; i < rows.size(); i++) {
			Row row = rows.elementAt(i);

			String fundnumberindb = row.getValueOf(FieldNames.T009X_FUND_NUMBER);
			String fundname = row.getValueOf(FieldNames.T009X_FUND_NAME);

			if (fundnumberindb != null) {
				if (!retVal.containsKey(fundnumberindb.trim())) {
					retVal.put(fundnumberindb.trim(), fundname);
				}
			}
		}

		println("outside getFundNoNameFromT009X");
		return retVal;
	}

	// shivar@lycos.com
	// 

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

	/**
	 * Method getRowsFromT010X
	 * 
	 * @param companyCode
	 * @param ProductPrefix
	 * @param subset
	 * @return
	 */

	public Vector<Row> getRowsFromT010X(String companyCode, String productPrefix,
	        String subset) throws Exception {

		TableFilter tableFilter = new TableFilter();
		tableFilter.setCompanyCode(companyCode);
		tableFilter.setProductPrefix(productPrefix);
		tableFilter.setTableSubset(subset);
		Vector<Row> rows = environment.getTableDescMgr().getTableDescriptor("010").getTableRows(environment,tableFilter);

		return rows;

		/*
		 * for (int i = 0; i < rows.size(); i++) { T010XRow row = (T010XRow)
		 * rows.elementAt(i); retVal.addElement(row); } return retVal;
		 */

	}

	/**
	 * Method getRowsFromT024X
	 * 
	 * @param companyCode
	 * @param productPrefix
	 * @param subset
	 * @return
	 */

	public Vector<Row> getRowsFromT024X(String companyCode, String productPrefix,
	        String subset) throws Exception {

		TableFilter tableFilter = new TableFilter();
		tableFilter.setCompanyCode(companyCode);
		tableFilter.setProductPrefix(productPrefix);
		tableFilter.setTableSubset(subset);
		return environment.getTableDescMgr().getTableDescriptor("024").getTableRows(environment,tableFilter);
	}

	/**
	 * Method getRowsFromT025X
	 * 
	 * @param companyCode
	 * @param ProductPrefix
	 * @param subset
	 * @return
	 */

	public Vector<Row> getRowsFromT025X(String companyCode, String productPrefix,
	        String subset) throws Exception {

		TableFilter tableFilter = new TableFilter();
		tableFilter.setCompanyCode(companyCode);
		tableFilter.setProductPrefix(productPrefix);
		tableFilter.setTableSubset(subset);
		return environment.getTableDescMgr().getTableDescriptor("025").getTableRows(environment,tableFilter);

	}

	/**
	 * Method getRowsFromTAD3F
	 * 
	 * @param companyCode
	 * @param subset
	 * @return
	 */

	public Vector<Row> getRowsFromTAD3F(String companyCode, String subset)
	        throws Exception {

		TableFilter tableFilter = new TableFilter();
		tableFilter.setCompanyCode(companyCode);
		tableFilter.setTableSubset(subset);
		return environment.getTableDescMgr().getTableDescriptor("AD3").getTableRows(environment,tableFilter);
	}

	public boolean settlDateCodeExistsInT025X(String company, String product, String code) throws Exception {
		
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;

		StringBuffer sb = new StringBuffer();
		sb.append("Select SETTL_DATE_IND from ").append(environment.getSchema())
		        .append(".T025X");
		sb.append(" WHERE COMPANY_CODE = '").append(company).append("'");
		sb.append(" AND PRODUCT_PREFIX = '").append(product.substring(0, 1))
		        .append("'");
		sb.append(" AND SETTL_DATE_IND = '").append(code).append("'");

		boolean ret = false;
		try {
			con = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
			stmt = con.createStatement();
			rs = stmt.executeQuery(sb.toString());
			if (rs.next()) {
				ret = true;
			}
		} catch (Exception e) {
			
			//e.printStackTrace();
			_log.info(Utils.getStackTrace(e));
		//	throw WrapperException.wrap(e);
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(con);
		}

		return ret;
	}

	/**
	 * Method println
	 * 
	 * @param str
	 */

	public void println(String str) {

		if (verbos) {
			_log.debug(str);
		}
	} // m-//println

}
