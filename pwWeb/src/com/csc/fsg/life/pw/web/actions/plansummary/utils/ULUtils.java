/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary.utils;

import java.util.Vector;


import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.web.actions.plansummary.SummaryException;
import com.csc.fsg.life.pw.web.io.*;

/* Modifications: T0103, T0091 */

/**
 * Class ULUtils
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULUtils extends CommonUtils {

	private Vector<Row> _T019ERowsForVarA = null;

	private Vector<Row> _T019ERowsForVarS = null;

	/**
	 * Method getT019ERows
	 * 
	 * @param var
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT019ERows(char var) throws  Exception {

		String subset = null;

	
			if (var == 'A') {
				if (_T019ERowsForVarA == null) {
					
						subset = getTableSubsetForVar("019", 'A');

						if (subset != null) {
							// refactor plan key.
							PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
							planCriteria.setTablePtrId("019");
							planCriteria.setTablePtrSubset(subset);
							_T019ERowsForVarA = SummaryUtils.getRows(planCriteria);
							//_T019ERowsForVarA = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "019",subset);
						}
					

				}
				return _T019ERowsForVarA;
			} else if (var == 'S') {
				if (_T019ERowsForVarS == null) {
				
						subset = getTableSubsetForVar("019", 'S');

						if (subset != null) {
							// refactor plan key.
							PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
							planCriteria.setTablePtrId("019");
							planCriteria.setTablePtrSubset(subset);
							_T019ERowsForVarS = SummaryUtils.getRows(planCriteria);
							//_T019ERowsForVarS = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "019", subset);
						}
					
				}

				return _T019ERowsForVarS;
			}
	
		return null;
	}

	private Vector<Row> _T020ERowsForVarA = null;

	private Vector<Row> _T020ERowsForVarS = null;

	/**
	 * Method getT020ERows
	 * 
	 * @param var
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT020ERows(char var) throws SummaryException, Exception  {

		String subset = null;

		if (var == 'A') {
			if (_T020ERowsForVarA == null) {
			
					subset = getTableSubsetForVar("020", 'A');

					if (subset != null) {
						// refactor plan key.
						PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
						planCriteria.setTablePtrId("020");
						planCriteria.setTablePtrSubset(subset);
						_T020ERowsForVarA = SummaryUtils.getRows(planCriteria);
						//_T020ERowsForVarA = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "020", subset);
					}
			

			}
			return _T020ERowsForVarA;
		} else if (var == 'S') {
			if (_T020ERowsForVarS == null) {
			
					subset = getTableSubsetForVar("020", 'S');

					if (subset != null) {
						// refactor plan key.
						PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
						planCriteria.setTablePtrId("020");
						planCriteria.setTablePtrSubset(subset);
						_T020ERowsForVarS = SummaryUtils.getRows(planCriteria);
						//_T020ERowsForVarS = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "020", subset);
					}
			
			}

			return _T020ERowsForVarS;
		}

		return null;
	}

	private Vector<Row> _T004ERows = null;

	/**
	 * Method getT004ERows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT004ERows() throws SummaryException , Exception {

		if (_T004ERows == null) {
		
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("004");
				planCriteria.setTablePtrSubset(getTableSubset("004"));
				_T004ERows = SummaryUtils.getRows(planCriteria);
				//_T004ERows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "004", getTableSubset("004"));
	
		}

		return _T004ERows;
	}

	private Vector<Row> _T028ERows = null;

	/**
	 * Method getT028ERows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT028ERows() throws SummaryException , Exception {

		String subset = null;

		if (_T028ERows == null) {
		
				subset = getTableSubset("028");

				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("028");
					planCriteria.setTablePtrSubset(subset);
					_T028ERows = SummaryUtils.getRows(planCriteria);
					//_T028ERows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "028", getTableSubset("028"));
				}
		
		}
		return _T028ERows;
	}

	private Vector<Row> _T013ERows = null;

	/**
	 * Method getT013ERows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT013ERows() throws SummaryException , Exception {

		if (_T013ERows == null) {
	
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("013");
				planCriteria.setTablePtrSubset(getTableSubset("013"));
				_T013ERows = SummaryUtils.getRows(planCriteria);
				//_T013ERows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "013", getTableSubset("013"));
			
		}
		return _T013ERows;
	}

	private Vector<Row> _T033ERows = null;

	/**
	 * Method getT033ERows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT033ERows() throws SummaryException, Exception  {

		if (_T033ERows == null) {
		
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("033");
				planCriteria.setTablePtrSubset(getTableSubset("033"));
				_T033ERows = SummaryUtils.getRows(planCriteria);
				//_T033ERows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "033", getTableSubset("033"));
		
		}
		return _T033ERows;
	}

	/**
	 * Method get24SubsetsFrom38
	 * 
	 * @param loanLimits
	 * @return
	 * @throws SummaryException
	 */

	public Vector<String> get24SubsetsFrom38(boolean loanLimits)
	        throws SummaryException, Exception  {

		Row t038xRow = null;
		String subset38 = null;
		Vector<String> distinct38Subsets = null;

	
			Vector<Row> t038Rows = SummaryUtils.filterTableT038XRows(getT038XRows(),
			        get_declIntRateEffDate());

			distinct38Subsets = new Vector<String>();

			if ((t038Rows != null) && (t038Rows.size() > 0)) {

				for (int i = 0; i < t038Rows.size(); i++) {
					t038xRow = t038Rows.get(i);

					if (loanLimits) {
						subset38 = t038xRow.getValueOf(FieldNames.T038X_LOAN_INT_SPEC_TBL).trim();
					} else {
						subset38 = t038xRow.getValueOf(FieldNames.T038X_COLL_INT_SPEC_TBL).trim();
					}

					if (!distinct38Subsets.contains(subset38)) {
						distinct38Subsets.add(subset38);
					}
				}
			}
	
		return distinct38Subsets;
	}

	/**
	 * Method get25SubsetsFrom24
	 * 
	 * @param loanLimits
	 * @param distinct38Subsets
	 * @param fundNumber
	 * @return
	 * @throws SummaryException
	 */

	public Vector<String> get25SubsetsFrom24(boolean loanLimits,
	        Vector<String> distinct38Subsets, String fundNumber)
	        throws SummaryException , Exception {

		Vector<Row> t024xRows = getT024XRows();
		Row t024xRow = null;
		String tableSubset = null;
		Vector<Row> rowsWithSubset = new Vector<Row>();
		Vector<String> distinct25Subsets = new Vector<String>();

	
			if (t024xRows != null) {
				for (int j = 0; j < t024xRows.size(); j++) {
					t024xRow = t024xRows.get(j);
					String subset24 = t024xRow.getTableSubset().trim();
					String fund24 = t024xRow.getValueOf(FieldNames.T024X_FUND_NUMBER).trim();

					if (!(fund24.equals(fundNumber.trim()) && distinct38Subsets
					        .contains(subset24.trim()))) {
						continue;
					} else {
						rowsWithSubset.add(t024xRow);
					}

				}
			}
			Vector<Row> finalRows = null;

			if (rowsWithSubset.size() > 0) {
				finalRows = SummaryUtils.filterTableT024XRows(rowsWithSubset,
				        get_declIntRateEffDate());
			}

			if ((finalRows != null) && (finalRows.size() > 0)) {
				for (int i = 0; i < finalRows.size(); i++) {
					t024xRow = finalRows.get(i);

					tableSubset = t024xRow.getValueOf(FieldNames.T024X_DCLR_INT_RT_TBL).trim();
					if (!distinct25Subsets.contains(tableSubset)) {
						distinct25Subsets.add(tableSubset);
					}
				}
			}

	
		return distinct25Subsets;

	}

	/**
	 * Method getFinal25Rows
	 * 
	 * @param t025xRows
	 * @param subsets
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getFinal25Rows(Vector<Row> t025xRows, Vector<String> subsets)
	        throws SummaryException , Exception {

		Vector<Row> temp25Rows = new Vector<Row>();
		Vector<Row> final25Rows = new Vector<Row>();
		Row t025xRow = null;

	
			for (int k = 0; k < t025xRows.size(); k++) {
				t025xRow = t025xRows.get(k);
				if (subsets.contains(t025xRow.getTableSubset().trim())) {
					temp25Rows.add(t025xRow);
				}
			}

			if (temp25Rows.size() > 0) {
				final25Rows = SummaryUtils.filterTable25OnStates(temp25Rows,
				        get_declIntRateEffDate());
				temp25Rows = null;
			}

		

		return final25Rows;
	}

	private Vector<Row> _T032ERows = null;

	/**
	 * Method getT032ERows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT032ERows() throws SummaryException , Exception {

		if (_T032ERows == null) {
	
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("032");
				planCriteria.setTablePtrSubset(getTableSubset("032"));
				_T032ERows = SummaryUtils.getRows(planCriteria);
				//_T032ERows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "032", getTableSubset("032"));
		
		}
		return _T032ERows;
	}

	private Row _T034ERow = null;

	/**
	 * Method getT034ERows
	 * 
	 * @param effDate
	 * @param tableSubset
	 * @return
	 * @throws SummaryException
	 */

	public Row getT034ERows(String effDate, String tableSubset)
	        throws  Exception {

		if (_T034ERow == null) {
	
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("034");
				planCriteria.setEffectiveDate(effDate);
				planCriteria.setTablePtrSubset(tableSubset);
				_T034ERow = SummaryUtils.getRow(planCriteria);
				//_T034ERow = (T034ERow) SummaryUtils.getRow(get_schema(), get_companyCode(), get_productCode(), effDate, "034", tableSubset);
		
		}
		return _T034ERow;
	}

	private Row _T043ERow = null;

	/**
	 * Method getT043ERows
	 * 
	 * @param effDate
	 * @param tableSubset
	 * @return
	 * @throws SummaryException
	 */

	public Row getT043ERows(String effDate, String tableSubset)
	        throws  Exception {

		if (_T043ERow == null) {
		
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("043");
				planCriteria.setEffectiveDate(effDate);
				planCriteria.setTablePtrSubset(tableSubset);
				_T043ERow = SummaryUtils.getRow(planCriteria);
				//_T043ERow = (T043ERow) SummaryUtils.getRow(get_schema(), get_companyCode(), get_productCode(), effDate, "043", tableSubset);
			
		}

		return _T043ERow;
	}

	private Row _T042ERow = null;

	/**
	 * Method getT042ERows
	 * 
	 * @param effDate
	 * @param tableSubset
	 * @return
	 * @throws SummaryException
	 */

	public Row getT042ERows(String effDate, String tableSubset)
	        throws  Exception {

		if (_T042ERow == null) {
		
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("042");
				planCriteria.setEffectiveDate(effDate);
				planCriteria.setTablePtrSubset(tableSubset);
				_T042ERow = SummaryUtils.getRow(planCriteria);
				//_T042ERow = (T042ERow) SummaryUtils.getRow(get_schema(), get_companyCode(), get_productCode(), effDate, "042", tableSubset);
		
		}
		return _T042ERow;
	}

	/**
	 * Method getT032ERows
	 * 
	 * @param var
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT032ERows(String var) throws SummaryException, Exception  {

		Vector<Row> t032eRows = new Vector<Row>();
		String subset = null;

		
			PlanRow pRow = SummaryUtils.returnPlanRowForTablePTRID(
			        getPlanRows(), "032", var);

			if (pRow != null) {
				subset = pRow.getTablePtrSubset();
			}

			if (subset != null) {
				for (int i = 0; i < getT032ERows().size(); i++) {
					Row t032eRow = getT032ERows().elementAt(i);

					if (t032eRow.getTableSubset().trim().equals(subset.trim())) {
						t032eRows.add(t032eRow);
					}

				}

			}
	

		return t032eRows;
	}

	/**
	 * Method getT031ERows
	 * 
	 * @param var
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT031ERows(String var) throws SummaryException, Exception  {

		Vector<Row> t031eRows = new Vector<Row>();
		String subset = null;

	
			PlanRow pRow = SummaryUtils.returnPlanRowForTablePTRID(
			        getPlanRows(), "031", var);

			if (pRow != null) {
				subset = pRow.getTablePtrSubset();
			}

			if (subset != null) {
				for (int i = 0; i < getT031ERows().size(); i++) {
					Row t031eRow = getT031ERows().elementAt(i);

					if (t031eRow.getTableSubset().trim().equals(subset.trim())) {
						t031eRows.add(t031eRow);
					}

				}

			}
		

		return t031eRows;
	}

	private Vector<Row> _T031ERows = null;

	/**
	 * Method getT031ERows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT031ERows() throws SummaryException, Exception  {

		if (_T031ERows == null) {
			
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("031");
				planCriteria.setTablePtrSubset(getTableSubset("031"));
				_T031ERows = SummaryUtils.getRows(planCriteria);
				//_T031ERows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "031", getTableSubset("031"));
			
		}
		return _T031ERows;
	}

} // end of class

