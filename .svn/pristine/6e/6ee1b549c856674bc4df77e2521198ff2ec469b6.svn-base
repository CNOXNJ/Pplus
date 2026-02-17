/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary.utils;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Vector;

import com.csc.fsg.life.pw.web.environment.*;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.web.io.*;

import com.csc.fsg.life.pw.web.utils.HighValueHandler;

/* Modifications: T0103, T0091 */

/**
 * Class SummaryUtils
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public final class SummaryUtils {

	private SummaryUtils() {
	}

	

	public static Vector<String> toVector(String toVector) throws Exception {

		// CscAssert.enable(57, true);
		// CscAssert.affirm(57, toVector != null,
		// "method parameter cannot be null");

		if (toVector == null)
			throw new Exception("method parameter cannot be null");

		Vector<String> v = new Vector<String>();

		v.add(toVector);
		return v;
	}

	/**
	 * Method hasTablePtrId
	 * 
	 * @param planRows
	 * @param table_ptr_id
	 * @return
	 */

	public static boolean hasTablePtrId(ArrayList<Object> planRows, String table_ptr_id) {

		for (int i = 0; i < planRows.size(); i++) {

			if (((PlanRow) planRows.get(i)).getTablePtrId().trim()
			        .equalsIgnoreCase(table_ptr_id.trim())) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Method returnPlanRowForTablePTRID
	 * 
	 * @param planRows
	 * @param table_ptr_id
	 * @return
	 */

	public static PlanRow returnPlanRowForTablePTRID(ArrayList<Object> planRows,
	        String table_ptr_id) {

		PlanRow pRow = null;

		for (int i = 0; i < planRows.size(); i++) {
			pRow = (PlanRow) planRows.get(i);
			if (pRow.getTablePtrId().trim().equalsIgnoreCase(
			        table_ptr_id.trim())) {
				return pRow;
			}
		}
		return null;
	}

	/**
	 * Method returnPlanRowsForTablePTRID
	 * 
	 * @param planRows
	 * @param table_ptr_id
	 * @return
	 */

	public static Vector<PlanRow> returnPlanRowsForTablePTRID(ArrayList<Object> planRows,
	        String table_ptr_id) {

		PlanRow pRow = null;
		Vector<PlanRow> pRowVector = new Vector<PlanRow>();

		for (int i = 0; i < planRows.size(); i++) {
			pRow = (PlanRow) planRows.get(i);
			if (pRow.getTablePtrId().trim().equalsIgnoreCase(table_ptr_id)) {
				pRowVector.add(pRow);
			}
		}
		return pRowVector;
	}

	/**
	 * Method returnXAPlanRowsForTablePTRID
	 * 
	 * @param xaPlanRows
	 * @param table_ptr_id
	 * @return
	 */

	public static Vector<Row> returnXAPlanRowsForTablePTRID(ArrayList<Object> xaPlanRows,
	        String table_ptr_id) throws Exception {

		Row xaRow = null;
		Vector<Row> xaRowVector = new Vector<Row>();

		for (int i = 0; i < xaPlanRows.size(); i++) {
			xaRow = (Row) xaPlanRows.get(i);
			if (xaRow.getValueOf(FieldNames.T000XA_PRIMARY_TABLE_ID).trim().equalsIgnoreCase(table_ptr_id)) {
				xaRowVector.add(xaRow);
			}
		}
		return xaRowVector;
	}

	/**
	 * Method returnPlanRowForTablePTRID
	 * 
	 * @param planRows
	 * @param table_ptr_id
	 * @param table_ptr_var
	 * @return
	 */

	public static PlanRow returnPlanRowForTablePTRID(ArrayList<Object> planRows,
	        String table_ptr_id, String table_ptr_var) {

		PlanRow pRow = null;

		for (int i = 0; i < planRows.size(); i++) {

			pRow = (PlanRow) planRows.get(i);

			if (pRow.getTablePtrId().trim().equalsIgnoreCase(table_ptr_id)) {

				if (pRow.getTablePtrVar().trim()
				        .equalsIgnoreCase(table_ptr_var)) {
					return pRow;
				}
			}
		}
		return null;
	}

	// New Method replacing old returnPlanRowForEXTTablePTRID method */

	/**
	 * Method returnXAPlanRowForEXTTablePTRID
	 * 
	 * @param xaPlanRows
	 * @param sec_table_id
	 * @param primary_id
	 * @param primary_subset
	 * @return
	 */

	public static Row returnXAPlanRowForEXTTablePTRID(
	        ArrayList<Object> xaPlanRows, String sec_table_id, String primary_id,
	        String primary_subset) throws Exception{

		Row xaRow = null;

		for (int i = 0; i < xaPlanRows.size(); i++) {
			xaRow = (Row) xaPlanRows.get(i);

			if (xaRow.getValueOf(FieldNames.T000XA_SECONDARY_TABLE_ID).trim().equalsIgnoreCase(
			        sec_table_id)
			        && xaRow.getValueOf(FieldNames.T000XA_PRIMARY_TABLE_ID).trim().equalsIgnoreCase(
			                primary_id)
			        && xaRow.getValueOf(FieldNames.T000XA_PRIMARY_PTR_SUBSET).trim().equalsIgnoreCase(
			                primary_subset)) {
				return xaRow;
			}
		}
		return null;
	}

	/**
	 * Method isHighValue
	 * 
	 * @param str
	 * @return
	 */

	// public static boolean isHighValue(String str) {
	//
	// int count = str.indexOf(Constants.HIGHVALUES_1_BYTE);
	//
	// if (count < 0) {
	// return false;
	// }
	// return true;
	// }
	/**
	 * Method dispAllIFHighValues
	 * 
	 * @param str
	 * @return
	 */

	public static String dispAllIFHighValues(String str) {

		if (HighValueHandler.isAllAsterisks(str)) {
			str = "All";
		}

		return str;
	}

	/**
	 * Method dispAllIFHighValues
	 * 
	 * @param str
	 * @param count
	 * @return
	 */

	public static String dispAllIFHighValues(String str, int count) {

		if (HighValueHandler.isAllAsterisks(str) && (count > 1)) {
			str = "All Others";
		} else if (HighValueHandler.isAllAsterisks(str) && (count <= 1)) {
			str = "All";
		}

		return str;
	}

	/**
	 * Method convertHighValue
	 * 
	 * @param str
	 * @return
	 */

	// public static String convertHighValue(String str) {
	// return str.replace(Constants.HIGHVALUES_1_BYTE.charAt(0), '*');
	// }
	/**
	 * Method mulAndCurr
	 * 
	 * @param Cons
	 * @param mul
	 * @return
	 */

	public static String mulAndCurr(String Cons, int mul) {

		double minPolAmt = 0;
		String s = "";

		try {
			minPolAmt = Double.parseDouble(Cons);
			minPolAmt *= mul;
			// WMA TT SPR #247 - ensure two decimal digits shown
			DecimalFormat df = new DecimalFormat("$#,###,##0.00");

			s = df.format(minPolAmt).toString();
		} catch (NumberFormatException ne) {
	
		}
		return s;

	}

	/**
	 * Method toCurrency - convert String to currency String
	 * 
	 * @param sMoney
	 * @return
	 */

	public static String toCurrency(String sMoney) {

		double dMoney = 0;
		String ret = "";

	
			dMoney = Double.parseDouble(sMoney);
			// WMA TT SPR #247 - ensure two decimal digits shown
			DecimalFormat df = new DecimalFormat("$#,###,##0.00");

			ret = df.format(dMoney).toString();
	
		return ret;

	}

	
	public static Row getRow(PlanCriteriaTO planCriteria) throws Exception {
		Row row = null;
		Vector<Row> rows = getRows(planCriteria);
		if (!rows.isEmpty())
			row = getRows(planCriteria).get(0);
		return row;
	}

	public static Vector<Row> getRows(PlanCriteriaTO planCriteria) throws Exception{
		Vector<Row> rows = null;
	
			// CscAssert.enable(67, true);
			// CscAssert.affirm(67, (planCriteria.getEnvironment().length() > 0), "Schema cannot be null");
			
			TableFilter tableFilter = new TableFilter();
			tableFilter.setCompanyCode(planCriteria.getCompanyCode());
			tableFilter.setProductPrefix(planCriteria.getProductPrefix());
			tableFilter.setTableSubset(planCriteria.getTablePtrSubset());
			Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
			TableDescriptor td = environment.getTableDescMgr().getTableDescriptor(planCriteria.getTablePtrId());
			rows = td.getTableRows(environment,tableFilter);
	
		return rows;
	}

	// refactor plan key.
	/* @deprecated use getRow(PlanCriteriaTO).
	public static Row getRow(Environment environment, String comp_code, String prod_code,
	        String effDate, String tableId, String tableSubset) {

		Row row = null;

		try {
						        
			TableFilter tbFilter = new TableFilter();
			tbFilter.setCompanyCode(comp_code);
			tbFilter.setProductPrefix(prod_code.substring(0, 1));
			if (tableSubset != null) 
				tbFilter.setTableSubset(tableSubset.trim());
			
			Vector rows = environment.getTableDescMgr().getTableDescriptor(tableId).getTableRows(environment,tbFilter);
			row = (Row) rows.get(0);

		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}

		return row;
	}

	*/
	
	// refactor plan key.
	/* @deprecated use getRows(PlanCriteriaTO).
	public static Vector getRows(Environment environment, String comp_code,
	        String prod_code, String effDate, String tableId, String tableSubset) {

		Vector rows = null;

		try {

			TableFilter tbFilter = new TableFilter();
			tbFilter.setCompanyCode(comp_code);
			tbFilter.setProductPrefix(prod_code.substring(0, 1));
			if (tableSubset != null) 
				tbFilter.setTableSubset(tableSubset.trim());
	
			rows = environment.getTableDescMgr().getTableDescriptor(tableId).getTableRows(environment,tbFilter);
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}

		return rows;
	}

	public static Vector getRows(Environment environment, String comp_code,
	        String prod_code, String effDate, String tableId,
	        String tableSubset, String cond) {

		Vector rows = null;

		try {

			rows = environment.getTableDescMgr().getTableDescriptor(tableId)
			        .getTableRowsGivenCond(environment, cond.toString());

		} catch (Exception e) {
			throw WrapperException.wrap(e);
		}

		return rows;
	}
	*/

	public static Vector<Row> getRows(Environment environment, String tableId, String cond) throws Exception {

		Vector<Row> rows = null;

		
		
			TableDescriptor td = environment.getTableDescMgr()
			        .getTableDescriptor(tableId);
			rows = td
			        .getTableRowsGivenCond(environment, cond.toString());
		

		return rows;
	}

	/**
	 * Method isChecked
	 * 
	 * @param key
	 * @param ind
	 * @return
	 */

	public static String isChecked(String key, String ind) {

		if (key.equalsIgnoreCase(ind)) {

			return "Yes";
		} else {

			return "No";
		}

	}

	/**
	 * Method isAllOrAllOthers
	 * 
	 * @param count
	 * @return
	 */

	public static String isAllOrAllOthers(int count) {

		if (count > 0) {
			return "All Others";
		} else {
			return "All";
		}
	}

	/**
	 * Method isHighValueOrAsterix
	 * 
	 * @param str
	 * @return
	 */

	// public static boolean isHighValueOrAsterix(String str) {
	//
	// if (isHighValue(str) | (str.indexOf('*') >= 0)) {
	// return true;
	// }
	//
	// return false;
	//
	// }
	/**
	 * Method hasZero
	 * 
	 * @param tSet
	 * @return
	 */

	public static boolean hasZero(TreeSet<Integer> tSet) {

		Iterator<Integer> i = tSet.iterator();

		while (i.hasNext()) {
			if (i.next().intValue() == 0) {
				return true;
			}
		}
		return false;
	}

	/**
	 * Method filterTable25OnStates
	 * 
	 * @param t025xRows
	 * @param declIntRTEffdate
	 * @return
	 */

	public static Vector<Row> filterTable25OnStates(Vector<Row> t025xRows,
	        String declIntRTEffdate) throws Exception{

		Vector<Row> finalRows = new Vector<Row>();
		Vector<String> distinctStates = new Vector<String>();
		Vector<Row> tempRows = null;
		Row t025Row = null;
		String state = null;

		if ((t025xRows == null) || (t025xRows.size() <= 0)) {
			return finalRows;
		}

		for (int i = 0; i < t025xRows.size(); i++) {
			state = t025xRows.get(i).getValueOf(FieldNames.T025X_ISSUE_STATE).trim();

			if (!distinctStates.contains(state)) {
				distinctStates.add(state);
			}
		}

		for (int j = 0; j < distinctStates.size(); j++) {

			state = distinctStates.get(j).trim();

			tempRows = new Vector<Row>();
			for (int k = 0; k < t025xRows.size(); k++) {
				t025Row = t025xRows.get(k);
				if (t025Row.getValueOf(FieldNames.T025X_ISSUE_STATE).trim().equals(state)) {
					tempRows.add(t025Row);

				}
			}
			if (tempRows.size() > 0) {

				Vector<Row> retRows = filterTableT025XRows(tempRows,
				        declIntRTEffdate);

				if (retRows.size() > 0) {

					for (int m = 0; m < retRows.size(); m++) {
						t025Row = retRows.get(m);
						finalRows.add(retRows.get(m));
					}
				}
			}
			tempRows = null;
		}

		return finalRows;

	}

	/**
	 * Method filterTableT025XRows
	 * 
	 * @param t025xRows
	 * @param declIntRTEffDate
	 * @return
	 */

	public static Vector<Row> filterTableT025XRows(Vector<Row> t025xRows,
	        String declIntRTEffDate) throws Exception{

		Vector<Row> filteredT025XRows = new Vector<Row>();
		String distDeclIntEffDate = null;
		int enteredDate = 0;
		int distinctDate = 0;
		int error = 0;


			if (t025xRows != null) {

				TreeMap<Integer, String> distinctDeclIntEffDates = new TreeMap<Integer, String>();
				Vector<String> includeDeclIntEffDates = new Vector<String>();
				declIntRTEffDate = declIntRTEffDate.substring(0, 4)
				        + declIntRTEffDate.substring(5, 7)
				        + declIntRTEffDate.substring(8);
				enteredDate = Integer.parseInt(declIntRTEffDate);

				for (int i = 0; i < t025xRows.size(); i++) {
					distDeclIntEffDate = t025xRows.get(i)
					        .getValueOf(FieldNames.T025X_INT_RT_EFF_DT);
					String iDate = distDeclIntEffDate.substring(0, 4)
					        + distDeclIntEffDate.substring(5, 7)
					        + distDeclIntEffDate.substring(8);
					distinctDate = Integer.parseInt(iDate);
					error = enteredDate - distinctDate;
					distinctDeclIntEffDates.put(new Integer(error),
					        distDeclIntEffDate);
				}

				TreeSet<Integer> tSet = new TreeSet<Integer>(distinctDeclIntEffDates.keySet());
				boolean hasZero = hasZero(tSet);
				Integer err = null;
				Iterator<Integer> iter = tSet.iterator();

				if (hasZero) {
					while (iter.hasNext()) {
						err = iter.next();
						if (err.intValue() == 0) {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
							break;
						} else {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
						}
					}
				} else {

					while (iter.hasNext()) {
						err = iter.next();
						if (err.intValue() > 0) {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
							break;
						} else {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
						}
					}
				}
				err = null;
				iter = null;
				tSet = null;
				distinctDeclIntEffDates = null;

				Row t025Row = null;

				for (int i = 0; i < t025xRows.size(); i++) {
					t025Row = t025xRows.get(i);
					if (includeDeclIntEffDates
					        .contains(t025Row.getValueOf(FieldNames.T025X_INT_RT_EFF_DT))) {
						filteredT025XRows.add(t025Row);
					}
				}
			}
	
		return filteredT025XRows;
	}

	/**
	 * Method filterTableT038XRows
	 * 
	 * @param t038xRows
	 * @param declIntRTEffDate
	 * @return
	 */

	public static Vector<Row> filterTableT038XRows(Vector<Row> t038xRows,
	        String declIntRTEffDate) throws Exception {

		Vector<Row> filteredT038XRows = new Vector<Row>();
		String distDeclIntEffDate = null;
		int enteredDate = 0;
		int distinctDate = 0;
		int error = 0;
		Row t038xRow = null;

		
			if (t038xRows != null) {

				TreeMap<Integer, String> distinctDeclIntEffDates = new TreeMap<Integer, String>();
				Vector<String> includeDeclIntEffDates = new Vector<String>();
				declIntRTEffDate = declIntRTEffDate.substring(0, 4)
				        + declIntRTEffDate.substring(5, 7)
				        + declIntRTEffDate.substring(8);
				enteredDate = Integer.parseInt(declIntRTEffDate);

				for (int i = 0; i < t038xRows.size(); i++) {
					distDeclIntEffDate = t038xRows.get(i)
					        .getValueOf(FieldNames.T038X_EFFECTIVE_DATE);
					String iDate = distDeclIntEffDate.substring(0, 4)
					        + distDeclIntEffDate.substring(5, 7)
					        + distDeclIntEffDate.substring(8);
					distinctDate = Integer.parseInt(iDate);
					error = enteredDate - distinctDate;
					distinctDeclIntEffDates.put(new Integer(error),
					        distDeclIntEffDate);
				}

				TreeSet<Integer> tSet = new TreeSet<Integer>(distinctDeclIntEffDates.keySet());
				boolean hasZero = hasZero(tSet);
				Integer err = null;
				Iterator<Integer> iter = tSet.iterator();

				if (hasZero) {
					while (iter.hasNext()) {
						err = iter.next();
						if (err.intValue() == 0) {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
							break;
						} else {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
						}
					}
				} else {

					while (iter.hasNext()) {
						err = iter.next();
						if (err.intValue() > 0) {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
							break;
						} else {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
						}
					}
				}
				err = null;
				iter = null;
				tSet = null;
				distinctDeclIntEffDates = null;

				for (int i = 0; i < t038xRows.size(); i++) {
					t038xRow = t038xRows.get(i);
					if (includeDeclIntEffDates.contains(t038xRow
					        .getValueOf(FieldNames.T038X_EFFECTIVE_DATE))) {
						filteredT038XRows.add(t038xRow);
					}
				}
			}
		
		return filteredT038XRows;
	}

	/**
	 * Method filterTableT024XRows
	 * 
	 * @param t024xRows
	 * @param declIntRTEffDate
	 * @return
	 */

	public static Vector<Row> filterTableT024XRows(Vector<Row> t024xRows,
	        String declIntRTEffDate) throws Exception {

		Vector<Row> filteredT024XRows = new Vector<Row>();
		String distDeclIntEffDate = null;
		int enteredDate = 0;
		int distinctDate = 0;
		int error = 0;
		Row t024xRow = null;

	
			if (t024xRows != null) {

				TreeMap<Integer, String> distinctDeclIntEffDates = new TreeMap<Integer, String>();
				Vector<String> includeDeclIntEffDates = new Vector<String>();


				if (declIntRTEffDate.indexOf("-")!=-1)
					declIntRTEffDate = declIntRTEffDate.replaceAll("-","");
				enteredDate = Integer.parseInt(declIntRTEffDate);

				for (int i = 0; i < t024xRows.size(); i++) {
					distDeclIntEffDate = t024xRows.get(i)
					        .getValueOf(FieldNames.T024X_EFFECTIVE_DATE);
					String iDate = distDeclIntEffDate.substring(0, 4)
					        + distDeclIntEffDate.substring(5, 7)
					        + distDeclIntEffDate.substring(8);
					distinctDate = Integer.parseInt(iDate);
					error = enteredDate - distinctDate;
					distinctDeclIntEffDates.put(new Integer(error),
					        distDeclIntEffDate);
				}

				TreeSet<Integer> tSet = new TreeSet<Integer>(distinctDeclIntEffDates.keySet());
				boolean hasZero = hasZero(tSet);
				Integer err = null;
				Iterator<Integer> iter = tSet.iterator();

				if (hasZero) {
					while (iter.hasNext()) {
						err = iter.next();
						if (err.intValue() == 0) {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
							break;
						} else {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
						}
					}
				} else {

					while (iter.hasNext()) {
						err = iter.next();
						if (err.intValue() > 0) {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
							break;
						} else {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
						}
					}
				}
				err = null;
				iter = null;
				tSet = null;
				distinctDeclIntEffDates = null;

				for (int i = 0; i < t024xRows.size(); i++) {
					t024xRow = t024xRows.get(i);
					if (includeDeclIntEffDates.contains(t024xRow
					        .getValueOf(FieldNames.T024X_EFFECTIVE_DATE))) {
						filteredT024XRows.add(t024xRow);
					}
				}
			}
		
		return filteredT024XRows;
	}

	/**
	 * Method filterTableTT24TRows
	 * 
	 * @param tt24tRows
	 * @param declIntRTEffDate
	 * @return
	 */

	public static Vector<Row> filterTableTT24TRows(Vector<Row> tt24tRows,
	        String declIntRTEffDate) throws Exception {

		Vector<Row> filteredTT24TRows = new Vector<Row>();
		String distDeclIntEffDate = null;
		int enteredDate = 0;
		int distinctDate = 0;
		int error = 0;
		Row tt24tRow = null;

		
			if (tt24tRows != null) {

				TreeMap<Integer, String> distinctDeclIntEffDates = new TreeMap<Integer, String>();
				Vector<String> includeDeclIntEffDates = new Vector<String>();

				if (declIntRTEffDate.indexOf("-")!=-1)
					declIntRTEffDate = declIntRTEffDate.replaceAll("-","");
				
				enteredDate = Integer.parseInt(declIntRTEffDate);

				for (int i = 0; i < tt24tRows.size(); i++) {
					distDeclIntEffDate = tt24tRows.get(i)
					        .getValueOf(FieldNames.TT24T_EFFECTIVE_DATE);
					String iDate = distDeclIntEffDate.substring(0, 4)
					        + distDeclIntEffDate.substring(5, 7)
					        + distDeclIntEffDate.substring(8);
					distinctDate = Integer.parseInt(iDate);
					error = enteredDate - distinctDate;
					distinctDeclIntEffDates.put(new Integer(error),
					        distDeclIntEffDate);
				}

				TreeSet<Integer> tSet = new TreeSet<Integer>(distinctDeclIntEffDates.keySet());
				boolean hasZero = hasZero(tSet);
				Integer err = null;
				Iterator<Integer> iter = tSet.iterator();

				if (hasZero) {
					while (iter.hasNext()) {
						err = iter.next();
						if (err.intValue() == 0) {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
							break;
						} else {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
						}
					}
				} else {

					while (iter.hasNext()) {
						err = iter.next();
						if (err.intValue() > 0) {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
							break;
						} else {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
						}
					}
				}
				err = null;
				iter = null;
				tSet = null;
				distinctDeclIntEffDates = null;

				for (int i = 0; i < tt24tRows.size(); i++) {
					tt24tRow = tt24tRows.get(i);
					if (includeDeclIntEffDates.contains(tt24tRow
					        .getValueOf(FieldNames.TT24T_EFFECTIVE_DATE))) {
						filteredTT24TRows.add(tt24tRow);
					}
				}
			}
	
		return filteredTT24TRows;
	}

	/**
	 * Method getRecentEffDateT4Rows
	 * 
	 * @param t004eRows
	 * @param declIntRTEffDate
	 * @return
	 */

	public static Vector<Row> getRecentEffDateT4Rows(Vector<Row> t004eRows,
	        String declIntRTEffDate) throws Exception{

		Vector<Row> filteredT004ERows = new Vector<Row>();
		String distDeclIntEffDate = null;
		int enteredDate = 0;
		int distinctDate = 0;
		int error = 0;

	
			if (t004eRows != null) {

				TreeMap<Integer, String> distinctDeclIntEffDates = new TreeMap<Integer, String>();
				Vector<String> includeDeclIntEffDates = new Vector<String>();

				declIntRTEffDate = declIntRTEffDate.substring(0, 4)
				        + declIntRTEffDate.substring(5, 7)
				        + declIntRTEffDate.substring(8, 10);
				enteredDate = Integer.parseInt(declIntRTEffDate);

				for (int i = 0; i < t004eRows.size(); i++) {
					distDeclIntEffDate = t004eRows.get(i)
					        .getValueOf(FieldNames.T004E_EFFECTIVE_DATE);
					String iDate = distDeclIntEffDate.substring(0, 4)
					        + distDeclIntEffDate.substring(5, 7)
					        + distDeclIntEffDate.substring(8, 10);
					distinctDate = Integer.parseInt(iDate);
					error = enteredDate - distinctDate;
					distinctDeclIntEffDates.put(new Integer(error),
					        distDeclIntEffDate);
				}

				TreeSet<Integer> tSet = new TreeSet<Integer>(distinctDeclIntEffDates.keySet());
				boolean hasZero = hasZero(tSet);
				Integer err = null;
				Iterator<Integer> iter = tSet.iterator();

				if (hasZero) {
					while (iter.hasNext()) {
						err = iter.next();
						if (err.intValue() == 0) {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
							break;
						} else {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
						}
					}
				} else {

					while (iter.hasNext()) {
						err = iter.next();
						if (err.intValue() > 0) {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
							break;
						} else {
							includeDeclIntEffDates
							        .addElement(distinctDeclIntEffDates
							                .get(err));
						}
					}
				}
				err = null;
				iter = null;
				tSet = null;
				distinctDeclIntEffDates = null;

				Row t004Row = null;

				for (int i = 0; i < t004eRows.size(); i++) {
					t004Row = t004eRows.get(i);
					if (includeDeclIntEffDates.contains(t004Row
					        .getValueOf(FieldNames.T004E_EFFECTIVE_DATE))) {
						filteredT004ERows.add(t004Row);
					}
				}
			}
	
		return filteredT004ERows;

	}

	/**
	 * Method reconvert
	 * 
	 * @param s
	 * @return
	 */

	// public static String reconvert(String s) {
	//
	// if (isHighValueOrAsterix(s)) {
	// return s.replace('*', Constants.HIGHVALUES_1_BYTE.charAt(0));
	// }
	// return s;
	// }
	/**
	 * Method getPrimaryPtrSubsetsFromXA
	 * 
	 * @param XAPlanRows
	 * @return
	 */

	public static ArrayList<String> getPrimaryPtrSubsetsFromXA(ArrayList<Object> XAPlanRows) throws Exception {

		ArrayList<String> al = new ArrayList<String>();
		Row xaRow = null;

		for (int i = 0; i < XAPlanRows.size(); i++) {
			xaRow = (Row) XAPlanRows.get(i);
			if (xaRow.getValueOf(FieldNames.T000XA_PRIMARY_TABLE_ID).equals("024")
			        && xaRow.getValueOf(FieldNames.T000XA_SECONDARY_TABLE_ID).equals("025")) {
				String ptrSubset = xaRow.getValueOf(FieldNames.T000XA_PRIMARY_PTR_SUBSET);

				if (!al.contains(ptrSubset)) {

					al.add(ptrSubset);
				}
			}
		}
		return al;

	}

	/**
	 * Method getTablePtrSubsetsFromX
	 * 
	 * @param planRows
	 * @return
	 */

	public static ArrayList<String> getTablePtrSubsetsFromX(ArrayList<Object> planRows) {

		ArrayList<String> al = new ArrayList<String>();
		PlanRow pRow = null;

		for (int i = 0; i < planRows.size(); i++) {
			pRow = (PlanRow) planRows.get(i);
			if (pRow.getTablePtrId().equals("024")) {
				String ptrSubset = pRow.getTablePtrSubset();

				if (!al.contains(ptrSubset)) {

					al.add(ptrSubset);
				}
			}
		}
		return al;
	}
}
