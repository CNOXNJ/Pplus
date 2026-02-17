package com.csc.fsg.life.pw.web.io;

import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.Vector;
import java.util.Collection;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.actions.table.MergedDataAssistent;
import com.csc.fsg.life.pw.web.io.Row;
import com.csc.fsg.life.pw.web.io.RowManager;
import com.csc.fsg.life.pw.web.io.WIPTableFilter;
import com.csc.fsg.life.pw.web.io.descriptor.wma.T009XRow;
import com.csc.fsg.life.pw.web.io.descriptor.wma.T010XRow;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/* Modifications: ENH915, ENH629, WMABASEIXI-3501 */
// ENH915, ENH629: added class
// WMABASEIXI-3501 - several bug fixes

/**
 * WIP validator fund cache 
 */
class WIPValidatorFunds
{
	private static Log _log = PWServerLogManager.getLog(WIPValidatorFunds.class.getPackage().getName());
	protected Map<Integer, T009XRow> rows009 = null;
	protected Map<String, Map<String, Map<Integer,T010XRow>>> T010XCache = new HashMap<String, Map<String, Map<Integer,T010XRow>>>();
	
	protected String company;
	protected String environment;
	protected WIPRows wiprows;
	
	WIPValidatorFunds(String env, String comp, WIPRows wiprows)
		throws Exception
	{
		company = comp;
		environment = env;
		this.wiprows = wiprows;
	}
	
	protected void init()
	{
		if (rows009 == null) {
			rows009 = fetch(wiprows);
		}
	}
	
	protected Map<Integer, T009XRow> fetch(WIPRows wiprows)
	{
		Map<Integer, T009XRow> funds = new TreeMap<Integer, T009XRow>();

		MergedDataAssistent mda = new MergedDataAssistent();
		WIPTableFilter wtf = new WIPTableFilter();

		Vector<String> tableIds = new Vector<String>();

		tableIds.addElement("009");
		wtf.setTableIds(tableIds);
		wtf.setCompanyCode(company); 
		wtf.setEnvironment(environment);
		
		//
		// Build the cache from a merged view of table 9
		//
		try {
			Collection<Object> mergedRows = mda.getAllMergedRows(wtf);
			Iterator<Object> iter = mergedRows.iterator();
	
			RowManager rowManager = new RowManager(environment);
					
			while (iter.hasNext()) {
				Object rowobj = iter.next();
				Row row = null;
				if (rowobj instanceof CommonWIPRow) {
					CommonWIPRow wiprow = (CommonWIPRow) rowobj;
					row = rowManager.getBlankRow("009");
					row.setColumns(wiprow.getNewConcatKey()+wiprow.getNewData(), Constants.STAB);
				}
				else
					row = (Row) rowobj;
					
				if (row instanceof T009XRow) {
					T009XRow row9 = (T009XRow) row;
					Integer iFund = getIntFundNumber(row9.getFundNumber());
					funds.put( iFund, row9 );
				}
			}
			
			//
			// Now modify the cache by modifying any rows that are about to be saved
			//
			
			_log.debug("adjust cache using rows about to be saved...");
			for (int i = 0; i < wiprows.size(); i++)
			{
				WIPRow wipRow = (WIPRow) wiprows.get(i);
				if (wipRow instanceof CommonWIPRow && wipRow.getTableId().equals("009")) {
					T009XRow row9 = (T009XRow) rowManager.getBlankRow("009");
					row9.setColumns(wipRow.getNewConcatKey()+wipRow.getNewData(), Constants.STAB);
					
					Integer iFund = getIntFundNumber(row9.getFundNumber());
					if ( (wipRow.getWipActionAttrMask() & Constants.TABLE_ATTR_DELETE) != 0 ||
							wipRow.getOperation().equals(Constants.DELETE_OPERATION) ) {
						_log.debug("Delete from cache: " + row9);
						funds.remove(iFund);
					}
					else if ( wipRow.getOperation().equals(Constants.UPDATE_OPERATION) ) {
						_log.debug("Update (replace row in cache): " + row9);
						T009XRow oldRow9 = (T009XRow) rowManager.getBlankRow("009");
						oldRow9.setColumns(wipRow.getOldConcatKey()+wipRow.getOldData(), Constants.STAB);
						Integer oldFund = getIntFundNumber(oldRow9.getFundNumber());
						funds.remove(oldFund);
						funds.put(iFund, row9);
					}
					else if ( wipRow.getOperation().equals(Constants.INSERT_OPERATION) ) {
						_log.debug("Insert (replace row in cache): " + row9);
						funds.put(iFund, row9);
					}				
				}
			}
		}
		catch (Exception e) {
			// Exception logged but ignored...  
			_log.error("Exception while trying to validate WIP Rows: ", e);
		}
		
		return funds;
	}	
	
	public static Integer getIntFundNumber(String sFund) throws Exception
	{
		if ( sFund == null )
			return null;
		
		if ( sFund.startsWith("+") )
			sFund = sFund.substring(1);
		return new Integer(sFund);
	}
	
	public static boolean isFundPopulated(Integer fund)
	{
		return (fund != null) && (fund.intValue() != 0) && (fund.intValue() != 99999999);
	}
	
	public static boolean isEqualFunds(String fund1, String fund2) throws Exception
	{
		Integer i1 = getIntFundNumber(fund1);
		Integer i2 = getIntFundNumber(fund2);
		return (i1 != null) && (i2 != null) && i1.equals(i2);
	}
	
	public Iterator<T009XRow> getFundIterator()
	{
		init();
		return rows009.values().iterator();
	}
	
	public T009XRow getFund(Integer fund)
	{
		init();
		return rows009.get(fund);
	}
	
	public boolean isT010XSubsetInCache(String subset)
	{
		return T010XCache.containsKey(subset);
	}
	
	public Map<String, Map<Integer,T010XRow>> cacheT010XSubset(String subset, WIPRows wiprows)
	{
		MergedDataAssistent mda = new MergedDataAssistent();
	
		WIPTableFilter wtf = new WIPTableFilter();
		Vector<String> tableIds = new Vector<String>();
		tableIds.addElement("010");
		wtf.setTableIds(tableIds);
		wtf.setCompanyCode(company); 
		wtf.setEnvironment(environment);
		wtf.setSubsetName(subset);

		Map<String, Map<Integer,T010XRow>> subsetFunds = new TreeMap<String, Map<Integer,T010XRow>>();
		
		try {
			Collection<Object> mergedRows = mda.getAllMergedRows(wtf);

			Iterator<Object> iter = mergedRows.iterator();			
			RowManager rowManager = new RowManager(environment);
					
			while (iter.hasNext()) {
				Object rowobj = iter.next();
				Row row = null;
				if (rowobj instanceof CommonWIPRow) {
					CommonWIPRow wiprow = (CommonWIPRow) rowobj;
					row = rowManager.getBlankRow("010");
					row.setColumns(wiprow.getNewConcatKey()+wiprow.getNewData(), Constants.STAB);
				} else {
					row = (Row) rowobj;
				}
					
				if (row instanceof T010XRow) {
					T010XRow row10 = (T010XRow) row;
					String key = getRow10Key(row10);
					if ( !subsetFunds.containsKey(key) )
						subsetFunds.put(key, new HashMap<Integer,T010XRow>());
					Map<Integer,T010XRow> fundMap = subsetFunds.get(key);
					Integer iFund = getIntFundNumber(row10.getFundNumber());
					fundMap.put(iFund, row10);
				}
			}
			
			//
			// Now modify the cache by modifying any rows that are about to be saved
			//
			
			_log.debug("adjust cache using rows about to be saved...");
			for (int i = 0; i < wiprows.size(); i++)
			{
				WIPRow wipRow = (WIPRow) wiprows.get(i);
				if (wipRow instanceof CommonWIPRow && wipRow.getTableId().equals("010")) {
					T010XRow row10 = (T010XRow) rowManager.getBlankRow("010");
					row10.setColumns(wipRow.getNewConcatKey()+wipRow.getNewData(), Constants.STAB);
					Integer iFund = getIntFundNumber(row10.getFundNumber());
					
					String key = getRow10Key(row10);
					if ( (wipRow.getWipActionAttrMask() & Constants.TABLE_ATTR_DELETE) != 0 ||
							wipRow.getOperation().equals(Constants.DELETE_OPERATION) ) {
						Map<Integer,T010XRow> fundMap = subsetFunds.get(key);
						if ( fundMap != null )
							fundMap.remove(iFund);
					}
					else if ( wipRow.getOperation().equals(Constants.UPDATE_OPERATION) ) {
						T010XRow oldRow10 = (T010XRow) rowManager.getBlankRow("010");
						oldRow10.setColumns(wipRow.getOldConcatKey()+wipRow.getOldData(), Constants.STAB);
						Integer oldFund = getIntFundNumber(oldRow10.getFundNumber());
						if ( !subsetFunds.containsKey(key) )
							subsetFunds.put(key, new HashMap<Integer,T010XRow>());
						Map<Integer,T010XRow> fundMap = subsetFunds.get(key);
						fundMap.remove(oldFund);
						fundMap.put(iFund, row10);
					}
					else if ( wipRow.getOperation().equals(Constants.INSERT_OPERATION) ) {
						if ( !subsetFunds.containsKey(key) )
							subsetFunds.put(key, new HashMap<Integer,T010XRow>());
						Map<Integer,T010XRow> fundMap = subsetFunds.get(key);
						fundMap.put(iFund, row10);
					}				
				}
			}
	
			T010XCache.put(subset, subsetFunds);
		} catch (Exception e) {
			// Exception logged but ignored...  
			_log.error("Exception while trying to validate T010X WIP Rows: ", e);
		}
		
		return subsetFunds;
	}
	
	public static String getRow10Key(T010XRow row)
	{
		// get concat key except fund num
		// WMABASEIXI-3501 - trim values
		return "[" + row.getStatutoryCode().trim() + "," + row.getStateCode().trim()
			+ "," + row.getLineOfBusiness().trim() + "," + row.getEffectiveDate()
			+ "," + row.getMemoCode().trim() + "] ";
	}
}

