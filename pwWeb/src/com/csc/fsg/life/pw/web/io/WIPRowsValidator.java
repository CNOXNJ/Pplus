package com.csc.fsg.life.pw.web.io;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Map;
import java.util.Iterator;
import java.util.Set;
import java.util.Vector;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.util.PWDate;
import com.csc.fsg.life.pw.common.rules.DateRule;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.web.actions.table.MergedDataAssistent;
import com.csc.fsg.life.pw.web.actions.tree.PlanMergeAssistent;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.RowManager;
import com.csc.fsg.life.pw.web.io.descriptor.wma.*;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;
import com.csc.fsg.life.pw.web.utils.DBConnMgr;
import com.csc.fsg.life.pw.web.utils.sql.SQLBuilderMERGEDX;

/* Modifications: ENH915, ENH629, WMABASEIXI-3501 */
// ENH915, ENH629: added class
// WMABASEIXI-3501 - several bug fixes and message changes

/**
 * Server-side cross table edit validation
 */
public class WIPRowsValidator 
{
	private static Log _log = PWServerLogManager.getLog(WIPRowsValidator.class.getPackage().getName());
	
	protected WIPRows wiprows;
	protected String environment = null;
	protected String company = null;
	private Connection wipConn = null;
	protected WIPValidatorFunds fundCache;
	StringBuffer errors = new StringBuffer();
	private boolean needABL10Check = false;
	private Set<String> subsets125 = null;
	private Set<Integer> wipFundsValidated = new HashSet<Integer>();
	
	public WIPRowsValidator(WIPRows wiprows, Connection wipConn)
	{
		this.wiprows = wiprows;
		this.wipConn = wipConn;
		environment = wiprows.get(0).getEnvironment();
		company = wiprows.get(0).getCompanyCode();
	}
	
	public void validate(StringBuffer results)
		throws Exception	
	{
		_log.debug("WIP validate...");
		
		// Build fund cache with existing funds, modified by WIP rows being saved
		// NOTE: this isn't populated until needed
		fundCache = new WIPValidatorFunds( environment, company, wiprows );
		
		// Validate each WIP row
		for (int i = 0; i < wiprows.size(); i++)
		{
			WIPRow wipRow = (WIPRow) wiprows.get(i);
			if (wipRow instanceof CommonWIPRow) {
				validateCommonWIPRow( (CommonWIPRow) wipRow,  i);
			}
		}
		
		if ( needABL10Check )
			abl10Check();
		
		//if (errorCount > 0)
		//	throw new WIPRowsValidationException("Validation failed.", errorCount);
		if(errors.length() > 0)
			results.append("-3" + Constants.STAB +"The change(s) failed because of the following reason(s): "+Constants.SEOL + errors.toString()+Constants.SEOL);
			
		//_log.debug("WIP validated.");				
	}
	
	protected void validateCommonWIPRow (CommonWIPRow wiprow,  int rowIndex)
		throws Exception
	{
		if (wiprow.getTableId().equals("009"))
			validateRowT009X(wiprow, rowIndex);
				
		else if (wiprow.getTableId().equals("010"))
			validateRowT010X(wiprow, rowIndex);
	}
	
	protected void validateRowT009X(CommonWIPRow wiprow, int rowIndex)
		throws Exception	
	{
		if ( (wiprow.getWipActionAttrMask() & Constants.TABLE_ATTR_DELETE) != 0 ||
				wiprow.getOperation().equals(Constants.DELETE_OPERATION) ) {
			return;
		}
		
		RowManager rowManager = new RowManager(environment);
		T009XRow row9 = (T009XRow) rowManager.getBlankRow("009");
		row9.setColumns(wiprow.getNewConcatKey()+wiprow.getNewData(), Constants.STAB);
		
		if ( "A".equals(row9.getFundType()) && 
				(wiprow.getOperation().equals(Constants.INSERT_OPERATION) || wiprow.getOperation().equals(Constants.UPDATE_OPERATION)) ) {
			needABL10Check = true;
		}
		
		Integer fundNum = WIPValidatorFunds.getIntFundNumber(row9.getFundNumber());
		wipFundsValidated.add(fundNum);

		String subset125 = row9.getRfeeSubsetPtr().trim();
		if ( !subset125.equals("N/A") && !subset125Exists(subset125) ) {
			buildReturnError(rowIndex, "RFEE Subset Pointer for Fund " + fundNum + " is not valid (" + subset125.trim() + ").");
		}
		
		Integer hardCloseFundNum = WIPValidatorFunds.getIntFundNumber(row9.getHardCloseSuccessorFund());
		if ( WIPValidatorFunds.isFundPopulated(hardCloseFundNum) ) {
			// This is a non-surviving fund - validate against hard close fund info in cache
			T009XRow hardCloseFund = fundCache.getFund(hardCloseFundNum);
			
			if ( hardCloseFund == null ) {	
				String msg = "No T009X entry for the Fund " + fundNum  
					+ " Hard Close Successor Fund (" + hardCloseFundNum + ").";
				buildReturnError(rowIndex, msg);
			} else {
				doHardClosedFundEdits(rowIndex, fundNum, hardCloseFundNum, row9, hardCloseFund);
			}
		}
		
		Integer liqFundNum = WIPValidatorFunds.getIntFundNumber(row9.getLiquidationSuccessorFund());
		if ( WIPValidatorFunds.isFundPopulated(liqFundNum) ) {
			// This is a non-surviving fund - validate against liquidation fund info in cache
			T009XRow liqFund = fundCache.getFund(liqFundNum);
			
			if ( liqFund == null ) {	
				String msg = "No T009X entry for the Fund " + fundNum  
					+ " Liquidation Successor Fund (" + liqFundNum + ").";
				buildReturnError(rowIndex, msg);
			} else {
				doLiquidationFundEdits(rowIndex, fundNum, liqFundNum, row9, liqFund);
			}
		}
		
		PWDate leDate = new PWDate(row9.getLiquidationEffDate());
		PWDate hceDate = new PWDate(row9.getHardCloseEffDate());
		
		Iterator<T009XRow> it = fundCache.getFundIterator();
		while ( it.hasNext() ) {
			T009XRow itRow9 = it.next();
			Integer itFundNum = WIPValidatorFunds.getIntFundNumber(itRow9.getFundNumber());
			if ( itFundNum.equals(fundNum) )
				continue;
			if ( wipFundsValidated.contains(itFundNum) )
				continue;	// avoid duplicate messages
			
			// row9 may be a hard closed successor fund
			boolean foundSuccessee = WIPValidatorFunds.isEqualFunds(itRow9.getHardCloseSuccessorFund(), row9.getFundNumber());
			if (foundSuccessee) {
				doHardClosedFundEdits(rowIndex, itFundNum, fundNum, itRow9, row9);
			}

			// row9 may be a liquidation successor fund
			foundSuccessee = WIPValidatorFunds.isEqualFunds(itRow9.getLiquidationSuccessorFund(), row9.getFundNumber());
			if (foundSuccessee) {
				doLiquidationFundEdits(rowIndex, itFundNum, fundNum, itRow9, row9);
			}
			
			PWDate itLeDate = new PWDate(itRow9.getLiquidationEffDate());
			if ( leDate.isPopulated() && itLeDate.equals(leDate) ) {
				doLiquidationDateEdits(rowIndex, fundNum, itFundNum, row9, itRow9);
			}
			
			PWDate itHceDate = new PWDate(itRow9.getHardCloseEffDate());
			if ( hceDate.isPopulated() && itHceDate.equals(hceDate) ) {
				doHardClosedDateEdits(rowIndex, fundNum, itFundNum, row9, itRow9);
			}
			
			if ( leDate.isPopulated() && itHceDate.equals(leDate) ) {
				doOriginatorAndMemoCodeEdits(rowIndex, fundNum, itFundNum, row9, itRow9);
			}
		}
	}
	
	private void doHardClosedFundEdits(int rowIndex, Integer fund, Integer hcFund,
			T009XRow row9, T009XRow hcRow9) throws Exception {
		
		if ( !hcRow9.getFundType().equals(row9.getFundType()) ) {
			buildReturnError(rowIndex, "Fund " + fund + " and its Hard Close Successor Fund "
					+ hcFund + " must have the same Fund Type.");
		}
		
		PWDate hceDate = new PWDate(row9.getHardCloseEffDate());
		PWDate ftDate = new PWDate(hcRow9.getFundTermDt());
		if ( ftDate.isPopulated() && !ftDate.after(hceDate) ) {
			buildReturnError(rowIndex, "Successor Fund " +hcFund+" Termination Date must be later than the Hard Close Effective Date for Fund " + fund + ".");
		}
		
		PWDate nbtDate = new PWDate(hcRow9.getNewBusTermDt());
		if ( nbtDate.isPopulated() && !nbtDate.after(hceDate) ) {
			buildReturnError(rowIndex, "Successor Fund " +hcFund+" New Business Termination Date must be later than the Hard Close Effective Date for Fund " + fund + ".");
		}
		
		PWDate liqeDate = new PWDate(hcRow9.getLiquidationEffDate());
		if ( liqeDate.isPopulated() && !liqeDate.after(hceDate) ) {
			buildReturnError(rowIndex, "Successor Fund " +hcFund+" Liquidation Effective Date must be later than the Hard Close Effective Date for Fund " + fund + ".");
		}

		PWDate hchceDate = new PWDate(hcRow9.getHardCloseEffDate());
		if ( hchceDate.isPopulated() && !hchceDate.after(hceDate) ) {
			buildReturnError(rowIndex, "Successor Fund " +hcFund+" Hard Close Effective Date must be later than the Hard Close Effective Date for Fund " + fund + ".");
		}

		PWDate feDate = new PWDate(hcRow9.getFundEffDt());
		if ( feDate.after(hceDate) ) {
			buildReturnError(rowIndex, "Successor Fund " +hcFund+" Effective Date must not be later than the Hard Close Effective Date for Fund " + fund + ".");
		}
	}

	private void doLiquidationFundEdits(int rowIndex, Integer fund, Integer lFund,
			T009XRow row9, T009XRow lRow9) throws Exception {
		
		if ( !lRow9.getFundType().equals(row9.getFundType()) ) {
			buildReturnError(rowIndex, "Successor Fund " + fund + " and its Liquidation Successor Fund "
					+ lFund + " must have the same Fund Type");
		}
		
		PWDate leDate = new PWDate(row9.getLiquidationEffDate());
		PWDate ftDate = new PWDate(lRow9.getFundTermDt());
		if ( ftDate.isPopulated() && !ftDate.after(leDate) ) {
			buildReturnError(rowIndex, "Successor Fund " +lFund+" Termination Date must be later than the Liquidation Effective Date for Fund " + fund + ".");
		}
		
		PWDate nbtDate = new PWDate(lRow9.getNewBusTermDt());
		if ( nbtDate.isPopulated() && !nbtDate.after(leDate) ) {
			buildReturnError(rowIndex, "Successor Fund " +lFund+" New Business Termination Date must be later than the Liquidation Effective Date for Fund " + fund + ".");
		}

		PWDate hceDate = new PWDate(lRow9.getHardCloseEffDate());
		if ( hceDate.isPopulated() && !hceDate.after(leDate) ) {
			buildReturnError(rowIndex, "Successor Fund " +lFund+" Hard Close Effective Date must be later than the Liquidation Effective Date for Fund " + fund + ".");
		}
		
		PWDate liqeDate = new PWDate(lRow9.getLiquidationEffDate());
		if ( liqeDate.isPopulated() && !liqeDate.after(leDate) ) {
			buildReturnError(rowIndex, "Successor Fund " +lFund+" Liquidation Effective Date must be later than the Liquidation Effective Date for Fund " + fund + ".");
		}

		PWDate feDate = new PWDate(lRow9.getFundEffDt());
		if ( feDate.after(leDate) ) {
			buildReturnError(rowIndex, "Successor Fund " +lFund+" Effective Date must not be later than the Liquidation Effective Date for Fund " + fund + ".");
		}
	}

	private void doHardClosedDateEdits(int rowIndex, Integer fund, Integer itFund,
			T009XRow row9, T009XRow itRow9) throws Exception {
		if ( !itRow9.getHardCloseOriginatorCode().trim().equals(row9.getHardCloseOriginatorCode().trim()) ) {
			buildReturnError(rowIndex, "Funds with the same Hard Close Effective Date must have the same Hard Close Originator Code"
					+ " - Funds [" + fund + "," + itFund + "]");
		}
		if ( !itRow9.getHardCloseMemoCode().trim().equals(row9.getHardCloseMemoCode().trim()) ) {
			buildReturnError(rowIndex, "Funds with the same Hard Close Effective Date must have the same Hard Close Memo Code"
					+ " - Funds [" + fund + "," + itFund + "]");
		}
	}
	
	private void doLiquidationDateEdits(int rowIndex, Integer fund, Integer itFund,
			T009XRow row9, T009XRow itRow9) throws Exception {
		if ( !itRow9.getLiquidationOriginatorCode().trim().equals(row9.getLiquidationOriginatorCode().trim()) ) {
			buildReturnError(rowIndex, "Funds with the same Liquidation Effective Date must have the same Liquidation Originator Code"
					+ " - Funds [" + fund + "," + itFund + "]");
		}
		if ( !itRow9.getLiquidationMemoCode().trim().equals(row9.getLiquidationMemoCode().trim()) ) {
			buildReturnError(rowIndex, "Funds with the same Liquidation Effective Date must have the same Liquidation Memo Code"
					+ " - Funds [" + fund + "," + itFund + "]");
		}
	}

	private void doOriginatorAndMemoCodeEdits(int rowIndex, Integer fund, Integer itFund,
			T009XRow row9, T009XRow itRow9) throws Exception {
		if ( !itRow9.getHardCloseOriginatorCode().trim().equals(row9.getLiquidationOriginatorCode().trim()) ) {
			buildReturnError(rowIndex, "Fund " + fund + " Liquidation Effective Date is the same as Fund " + itFund
					+ " Hard Close Effective Date but Fund " + fund + " Liquidation Originator Code does not equal Fund "
					+ itFund + " Hard Close Originator Code.");
		}
		if ( !itRow9.getHardCloseMemoCode().trim().equals(row9.getLiquidationMemoCode().trim()) ) {
			buildReturnError(rowIndex, "Fund " + fund + " Liquidation Effective Date is the same as Fund " + itFund
					+ " Hard Close Effective Date but Fund " + fund + " Liquidation Memo Code does not equal Fund "
					+ itFund + " Hard Close Memo Code.");
		}
	}
	
	protected void validateRowT010X(CommonWIPRow wiprow, int rowIndex)
		throws Exception	
	{
		RowManager rowManager = new RowManager(environment);
		T010XRow row10 = (T010XRow) rowManager.getBlankRow("010");
		row10.setColumns(wiprow.getNewConcatKey()+wiprow.getNewData(), Constants.STAB);
		
		String row10key = WIPValidatorFunds.getRow10Key(row10);
		
		if ( (wiprow.getWipActionAttrMask() & Constants.TABLE_ATTR_DELETE) == 0 &&
				!wiprow.getOperation().equals(Constants.DELETE_OPERATION) ) {

			Integer row10Fund = WIPValidatorFunds.getIntFundNumber(row10.getFundNumber());
			T009XRow row9 = fundCache.getFund(row10Fund);
			if ( row9 == null ) {
				String msg = "No T009X entry for fund " + row10Fund + ".";
				buildReturnError(rowIndex, msg );
				return;
			}
	
			PWDate nbTermDateV = new PWDate(row9.getNewBusTermDt());
			PWDate effDateV = new PWDate(row10.getEffectiveDate());
			if ( nbTermDateV.isPopulated() && !nbTermDateV.after(effDateV) ) {
				String msg = "T010X entry " + row10key + ": New Business Termination Date in T009X for fund "
					+ row10Fund + " must be later than the "
					+ "effective date for the fund.";
				buildReturnError(rowIndex, msg );
			}
			
			if ( row9.getFundStatus().equals("H") || row9.getFundStatus().equals("S") ) {
				PWDate closeDateV = new PWDate(row9.getHardCloseEffDate());
				if ( closeDateV.isPopulated() && !closeDateV.after(effDateV) ) {
					String msg = "T010X entry " + row10key + ": Hard Close Date in T009X for Fund "
						+ row10Fund + " must be later than the "
						+ "effective date for the fund.";
					buildReturnError(rowIndex, msg );
				}
			}
	
			PWDate date9V = new PWDate(row9.getFundTermDt());
			PWDate date10V = new PWDate(row10.getTerminationDate());
			if ( date9V.isPopulated() && date10V.isPopulated() && !date10V.before(date9V) ) {
				String msg = "T010X entry " + row10key + ": Termination Date for Fund "
					+ row10Fund + " must be less than the "
					+ "Termination Date in the T009X entry.";
				buildReturnError(rowIndex, msg );
			}
		}
			
		if ( fundCache.isT010XSubsetInCache(row10.getTableSubset()) )
			return;  // already did this subset
		Map<String, Map<Integer,T010XRow>> subsetFunds = fundCache.cacheT010XSubset(row10.getTableSubset(), wiprows);

		Iterator<String> itSubset = subsetFunds.keySet().iterator();
		Set<Integer> ablFunds = new HashSet<Integer>();
		while ( itSubset.hasNext() ) {
			String subsetKey = itSubset.next();
			Map<Integer,T010XRow> fundMap = subsetFunds.get(subsetKey);
			Iterator<Integer> itFund = fundMap.keySet().iterator();
			while (itFund.hasNext()) {
				Integer fund = itFund.next();
				//T010XRow fundRow10 = (T010XRow) fundMap.get(fund);

				T009XRow fundRow9 = fundCache.getFund(fund);
				if ( fundRow9 != null ) {
					Integer succFund = WIPValidatorFunds.getIntFundNumber(fundRow9.getHardCloseSuccessorFund());
					if ( WIPValidatorFunds.isFundPopulated(succFund) ) {
						if (!fundMap.containsKey(succFund)) {
							String msg = "T010X entry " + subsetKey + "contains Fund " + fund + 
										" but not its Hard Closed Successor Fund " + succFund + ".";
							buildReturnError(rowIndex, msg );
						}
					}
					succFund = WIPValidatorFunds.getIntFundNumber(fundRow9.getLiquidationSuccessorFund());
					if ( WIPValidatorFunds.isFundPopulated(succFund) ) {
						if (!fundMap.containsKey(succFund)) {
							String msg = "T010X entry " + subsetKey + "contains Fund " + fund + 
										" but not its Liquidation Successor Fund " + succFund + ".";
							buildReturnError(rowIndex, msg );
						}
					}
					if ( "A".equals(fundRow9.getFundType()) )
						ablFunds.add(fund);
				}
			}
		}
		if ( ablFunds.size() > 1 ) {
			String msg = "T010X subset contains more than one fund of type 'A' (ABL)";
			buildReturnError(rowIndex, msg );
		}
	}
	
	protected void abl10Check()	throws WIPRowsException {
		PlanMergeAssistent pma = null;
		Statement stmt = null;
		ResultSet rs = null;
		try {
			PlanCriteriaTO mergePlanCriteria = new PlanCriteriaTO();
			mergePlanCriteria.setEnvironment(environment);
			mergePlanCriteria.setCompanyCode(company);
			mergePlanCriteria.setProductPrefix("A");
			mergePlanCriteria.setProductSuffix("5");
			mergePlanCriteria.setTablePtrId("010");
			mergePlanCriteria.setViewChanges(true);	
			pma = new PlanMergeAssistent(wipConn, mergePlanCriteria);
			
			String sql = new SQLBuilderMERGEDX(environment).buildSelectTableStatement();
			stmt = wipConn.createStatement();
			rs = stmt.executeQuery(sql);
			Set<String> subsetsToCheck = new HashSet<String>();
			while ( rs.next() ) {
				String subset = rs.getString("TABLE_PTR_SUBSET");
				subsetsToCheck.add(subset);
			}
			
			for ( String subset10 : subsetsToCheck ) {
				Map<String, Map<Integer,T010XRow>> subsetFunds = fundCache.cacheT010XSubset(subset10, wiprows);
				Iterator<String> itSubset = subsetFunds.keySet().iterator();
				Set<Integer> ablFunds = new HashSet<Integer>();
				while ( itSubset.hasNext() ) {
					Map<Integer,T010XRow> fundMap = subsetFunds.get(itSubset.next());
					Iterator<Integer> itFund = fundMap.keySet().iterator();
					while (itFund.hasNext()) {
						Integer fund = itFund.next();
						T009XRow fundRow9 = fundCache.getFund(fund);
						if ( fundRow9 != null ) {
							if ( "A".equals(fundRow9.getFundType()) )
								ablFunds.add(fund);
						}
					}
				}
				if ( ablFunds.size() > 1 ) {
					String msg = "T010X subset " + subset10 + " contains more than one fund of type 'A' (ABL)";
					errors.append(msg + "\n");
				}
			}
		} catch (Exception e) {
			throw new WIPRowsException(e.toString());		
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			try {
				if ( pma != null )
					pma.clean(wipConn);
			} catch(Exception e) {				
			}
		}
	}
	
	private void get125Subsets() throws Exception {
		subsets125 = new HashSet<String>();
		get125FromWIP(wipConn, environment, company, subsets125);
		get125FromSource(environment, company, subsets125);
	}
	
	private void get125FromWIP(Connection connection, String environment,
			String companyCode, Set<String> subset125) throws Exception {
		WIPTableFilter wtf = new WIPTableFilter();
		Vector<String> tableIds = new Vector<String>();
		tableIds.addElement("125");
		wtf.setTableIds(tableIds);
		wtf.setCompanyCode(companyCode);
		wtf.setEnvironment(environment);
		
		ArrayList wipRows = new MergedDataAssistent().getWIPRows(connection, wtf, "ORDER BY EBCDIC_KEY asc");
		if(!wipRows.isEmpty()){
			for (int i = 0; i < wipRows.size(); i++) {
				CommonWIPRow wipRow = (CommonWIPRow) wipRows.get(i);
				T125XRow t125Row = (T125XRow) (new RowManager(environment)).getBlankRow("125");
				t125Row.setColumnValues(wipRow.getKeyAndDataConcatenated(true),"");
				subset125.add(t125Row.getTableSubset().trim());
			}
		}
	}

	private void get125FromSource(String environment, String companyCode,Set<String> subset125) throws Exception {
		Environment env = EnvironmentManager.getInstance().getEnvironment(environment);
		String query = "SELECT DISTINCT "+ FieldNames.T125X_TABLE_SUBSET +" FROM "+env.getSchema()+".T125X"+" WHERE COMPANY_CODE = '"+ companyCode+"'";
		_log.debug("Query to get source rows: " + query);	
		
		Connection sourceConn = null;
		Statement st = null;
		ResultSet rs = null;
		try {
			sourceConn = DBConnMgr.getInstance().getConnection(environment, DBConnMgr.BUSINESS_RULES);
			st = sourceConn.createStatement();
			rs = st.executeQuery(query);
			while(rs.next()){
				subset125.add(rs.getString(FieldNames.T125X_TABLE_SUBSET).trim());
			}
		
		}finally{
			Utils.closeResultSet(rs);
			Utils.closeStatement(st);
			DBConnMgr.getInstance().releaseConnection(sourceConn);
		}
	}	
	
	private boolean subset125Exists(String subset) throws Exception {
		boolean exists = false;
		if ( subsets125 == null )
			get125Subsets();
		exists = subsets125.contains(subset);
		return exists;
	}
	
	protected void buildReturnError(int rowIndex, String msg) 
	{
		//errors.append("Row " + (rowIndex+1) + ": " + msg + "\n");
		errors.append(msg + "\n");
		_log.error(msg);
	}	
}
