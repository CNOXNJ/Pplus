/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary;

import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Date;
import java.util.Map.Entry;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.exceptions.WrapperException;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.actions.plansummary.utils.SummaryUtils;
import com.csc.fsg.life.pw.web.avm.PlanNameAssistent;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.lowagie.text.Table;

/* Modifications: T0103, T0091 */

/**
 * Class SummaryContent
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class SummaryContent {

	public Connection connection = null;

	public Environment environment = null;

	// refactor plan key.
	protected PlanCriteriaTO planCriteria;
	/*
	public String _schema = null;
	public String _companyCode = null;

	public String _productCode = null;

	public String _planCode = null;

	public String _lob = null;

	public String _issueState = null;

	public String _effDate = null;

	public String _planType = "B";
	*/

	// Always call using getter methods
	protected ArrayList<Object> _planRows = null;

	// New variable --Table0 changes
	protected ArrayList<Object> _xaPlanRows = null;

	private static final String DISPLAY_DATE_FORMAT = "yyyy-MM-dd";

	private String _declIntRateEffDate = null;

	private Date _asOfDate = null;

//	private final static boolean DEBUG = false;

	private static Log _log = PWServerLogManager.getLog(SummaryContent.class
	        .getPackage().getName());

	/**
	 * Constructor SummaryContent
	 */

	public SummaryContent() {
	}

	
	// refactor plan key.
	/*
	public String get_companyCode() {
		return _companyCode;
	}
	public void set_companyCode(String companyCode) {
		_companyCode = companyCode;
	}
	public String get_productCode() {
		return _productCode;
	}
	public void set_productCode(String productCode) {
		_productCode = productCode;
	}
	public String get_planCode() {
		return _planCode;
	}
	public void set_planCode(String planCode) {
		_planCode = planCode;
	}
	public String get_lob() {
		return _lob;
	}
	public void set_lob(String lob) {
		_lob = lob;
	}
	public String get_issueState() {
		return _issueState;
	}
	public void set_issueState(String issueState) {
		_issueState = issueState;
	}
	public String get_effDate() {
		return _effDate;
	}
	public void set_effDate(String effDate) {
		_effDate = effDate;
	}
	public String get_planType() {
		return _planType;
	}
	public void set_planType(String planType) {
		_planType = planType;
	}
	*/

	/**
	 * Method get_declIntRateEffDate
	 * 
	 * @return
	 */

	public String get_declIntRateEffDate() {
		return _declIntRateEffDate;
	}

	/**
	 * Method set_declIntRateEffDate
	 * 
	 * @param declIntRateEffDate
	 */

	public void set_declIntRateEffDate(String declIntRateEffDate) {
		_declIntRateEffDate = declIntRateEffDate;

		SimpleDateFormat fmt = new SimpleDateFormat(Constants.DB_DATE_FORMAT);
		try {
			_asOfDate = fmt.parse(_declIntRateEffDate);
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}
	}

	public Date get_asOfDate() {
		return _asOfDate;
	}

	/**
	 * Method getPlanRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public ArrayList<Object> getPlanRows() throws SummaryException,Exception {

		if (_planRows == null) {
			initPlanRows();
		}
		return _planRows;
	}

	/**
	 * Method initPlanRows
	 * 
	 * @throws SummaryException
	 */

	public void initPlanRows() throws SummaryException,Exception {

		

			_planRows = new PlanTableStream(planCriteria).mergePlanTable();
		

	}

	/* New methods for Table0 Changes */

	/**
	 * Method getXAPlanRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public ArrayList<Object> getXAPlanRows() throws SummaryException,Exception {

	
			if (_xaPlanRows == null) {
				initXAPlanRows();
			}

		return _xaPlanRows;
	}

	/**
	 * Method initXAPlanRows
	 * 
	 * @throws SummaryException
	 */

	public void initXAPlanRows() throws SummaryException ,Exception{

	

			_xaPlanRows = new PlanTableStream(planCriteria).getIndexTableRowsWithOutMerging(getIndexKey());
	
	
	}

	/* New Methods End */

	
	public Table displayProductName() throws SummaryException,Exception {

		// added by rakesh
		CSCRtfTable table = null;

	
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("PRODUCT", table.subHeading, 1, 1);
			table.addCSCCell("");

			// refactor plan key.
			PlanTO plan = new PlanTO(planCriteria);
			/*
			PlanObject pnc = new PlanObject();

			pnc.setEnvironment(environment.getId());

			pnc.setCompany(_companyCode);

			pnc.setProductCode(_productCode);

			pnc.setPlanCode(_planCode);

			pnc.setIssueState(_issueState);
			// if (!_issueState.equals("***")) {
			// pnc.setIssueState(_issueState);
			// } else {
			// pnc.setIssueState(Constants.HIGHVALUES_3_BYTES);
			// }
			pnc.setLOB(_lob);
			// if (!_lob.equals("***")) {
			// pnc.setLOB(_lob);
			// } else {
			// pnc.setLOB(Constants.HIGHVALUES_3_BYTES);
			// }

			pnc.setEffectiveDate(_effDate);
			pnc.setPlanType(_planType);
			*/

			String planCodeTrans = null;

		

				planCodeTrans = PlanNameAssistent.getPlanName(plan);
		

			table.addCSCCell("PRODUCT NAME");
			if (planCodeTrans != null) {
				table.addCSCCell(planCodeTrans);
			} else {
				table.addCSCCell(plan.getPlanCode());
			}

			table.addCSCCell("AS OF");
			SimpleDateFormat fmt = new SimpleDateFormat(DISPLAY_DATE_FORMAT);
			table.addCSCCell(fmt.format(get_asOfDate()));

			table.addCSCCell("");
			table.addCSCCell("");

	

		return table.getCSCTable();
	}

	/**
	 * Method displayAsOfDate
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayAsOfDate() throws SummaryException,Exception {

		CSCRtfTable table = null;

	
			table = new CSCRtfTable(2);
			table.addCSCHeaderCell("AS OF", table.subHeading, 1, 1);

			SimpleDateFormat fmt = new SimpleDateFormat(DISPLAY_DATE_FORMAT);
			table.addCSCCell(fmt.format(get_asOfDate()));


		return table.getCSCTable();
	}

	/**
	 * Method getTableSubsetExt025
	 * 
	 * @param tableId
	 * @return
	 * @throws SummaryException
	 */

	public String getTableSubsetExt025(String tableId) throws SummaryException,Exception {

	

			ArrayList<String> planPtrs = SummaryUtils
			        .getTablePtrSubsetsFromX(getPlanRows());
			ArrayList<String> xaPtrs = SummaryUtils
			        .getPrimaryPtrSubsetsFromXA(getXAPlanRows());

			int pPtrSize = planPtrs.size();
			int xaPtrSize = xaPtrs.size();

			if ((pPtrSize > 0) && (xaPtrSize > 0)) {
				for (int i = 0; i < planPtrs.size(); i++) {
					String ptr = planPtrs.get(i);

					if (xaPtrs.contains(ptr)) {
						return ptr;
					}
				}
			}
	

		return null;
	}

	/**
	 * Method getTableSubset
	 * 
	 * @param tableId
	 * @return
	 * @throws SummaryException
	 */

	public String getTableSubset(String tableId) throws SummaryException ,Exception{

	
			PlanRow pRow = SummaryUtils.returnPlanRowForTablePTRID(
			        getPlanRows(), tableId);

			if (pRow != null) {
				return pRow.getTablePtrSubset();
			}

	

		return null;
	}

	/**
	 * Method getTableSubsetForVar
	 * 
	 * @param tableId
	 * @param var
	 * @return
	 * @throws SummaryException
	 */

	public String getTableSubsetForVar(String tableId, char var)
	        throws SummaryException,Exception {

		PlanRow pRow = null;
		String varS = (new StringBuffer().append(var)).toString();

	
			pRow = SummaryUtils.returnPlanRowForTablePTRID(getPlanRows(),
			        tableId, varS);
	
		if (pRow != null) {
			return pRow.getTablePtrSubset();
		} else {
			return null;
		}
		
	}

	/**
	 * Method isPRowForVarThere
	 * 
	 * @param tableId
	 * @param var
	 * @return
	 * @throws SummaryException
	 */

	public boolean isPRowForVarThere(String tableId, String var)
	        throws SummaryException,Exception {

		PlanRow pRow = null;

		try {
			pRow = SummaryUtils.returnPlanRowForTablePTRID(getPlanRows(),
			        tableId, var);

		}finally {
			if (pRow != null) {
				return true;
			}

		}

		return false;
	}

	/**
	 * Method printReqParms
	 */

	public void printReqParms() {

		HashMap planKeyHash = planCriteria.toHashMap();
		Iterator iterator = planKeyHash.entrySet().iterator();
		Entry entry;
		for (;iterator.hasNext();) {
		    entry = (Entry) iterator.next();
			_log.debug((String) entry.getKey() + " = " + (String) entry.getValue());
		}
		_log.debug("declIntRateEffDate" + " = " + get_declIntRateEffDate());
	
	}

	/**
	 * Method printPlanRows
	 * 
	 * @throws SummaryException
	 */

	
	private HashMap getIndexKey() {

		HashMap treeKey = new HashMap();

		treeKey.put("schema", planCriteria.getEnvironment());
		treeKey.put(PlanCriteriaTO.COMPANY_CODE_KEY, planCriteria.getCompanyCode());
		treeKey.put(PlanCriteriaTO.PRODUCT_PREFIX_KEY, planCriteria.getProductPrefix());
		return treeKey;
	}

	/**
	 * Method isPlanFromWip
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public boolean isPlanFromWip() throws SummaryException,Exception {

	
			if (getPlanRows().size() == 0) {
				return true;
			}
	

		return false;
	}

	/**
	 * Method getExtSubsetForExtTableId
	 * 
	 * @param tableId
	 * @param ExtTableId
	 * @return
	 * @throws SummaryException
	 */

	public String getExtSubsetForExtTableId(String tableId, String ExtTableId)
	        throws SummaryException,Exception {

	
			PlanRow planRow = SummaryUtils.returnPlanRowForTablePTRID(
			        getPlanRows(), tableId);

			if (planRow != null) {
				Row tRow = SummaryUtils.returnXAPlanRowForEXTTablePTRID(
				        getXAPlanRows(), ExtTableId, tableId, planRow
				                .getTablePtrSubset());

				if (tRow != null) {
					return tRow.getValueOf(FieldNames.T000XA_SECNDRY_PTR_SUBSET);
				}
			}
		

		return null;
	}

	public Environment getEnvironment() {
		return environment;
	}
	public void setEnvironment(Environment environment) {
		this.environment = environment;
	}
	
	public PlanCriteriaTO getData() {
		return planCriteria;
	}

	public void setData(PlanCriteriaTO plan) {
		this.planCriteria = plan;
	}

}
