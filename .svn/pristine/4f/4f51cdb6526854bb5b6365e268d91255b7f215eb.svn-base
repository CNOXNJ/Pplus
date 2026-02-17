/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary.utils;

import java.util.Arrays;
import java.util.Hashtable;
// rpy start 07/26/2002 2:40:16 PM spr HCC 54
import java.util.*;
// rpy end 07/26/2002 2:40:16 PM spr HCC 54
import java.util.Vector;

import com.csc.fsg.life.pw.common.util.InstallConfigBean;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.web.actions.plansummary.CSCRtfTable;
import com.csc.fsg.life.pw.web.actions.plansummary.SummaryContent;
import com.csc.fsg.life.pw.web.actions.plansummary.SummaryException;
import com.csc.fsg.life.pw.web.io.*;

import com.csc.fsg.life.pw.web.utils.HighValueHandler;
import com.csc.fsg.life.pw.web.avm.*;
import com.csc.fsg.life.pw.web.config.*;
import com.lowagie.text.Table;
import com.csc.fsg.life.exceptions.WrapperException;

/* Modifications: T0103, T0091,HAVMENH, WMABASEIXI-2230 */

/**
 * Class CommonUtils
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CommonUtils extends SummaryContent {

	/**
	 * Method displayStateAvail
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Table displayStateAvail() throws SummaryException, Exception  {

		CSCRtfTable table = null;

	
			table = new CSCRtfTable(2);
			String statCode = null;

			table
			        .addCSCHeaderCell("STATE AVAILABILITY", table.subHeading,
			                1, 2);

			for (int i = 0; i < getStatCodes().size(); i++) {
				statCode = getStatCodes().get(i);

				table.addCSCCell("STATUTORY COMPANY:"
				        + SummaryUtils.dispAllIFHighValues(statCode,
				                getStatCodes().size()));

				Object[] issueStates = getIssueStates(statCode).toArray();

				Arrays.sort(issueStates);

				String states = "";

				for (Object issueState : issueStates) {

					states += ((String) issueState).trim() + ", ";

				}
				states = states.substring(0, states.length() - 2);

				table.addCSCCell(states.toUpperCase());

			}
		

		return table.getCSCTable();
	}

	private Vector<Row> _T039XRows = null;

	/**
	 * Method getT039XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT039XRows() throws SummaryException , Exception {

		if (_T039XRows == null) {
	
				String subset = getTableSubset("039");

				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("039");
					planCriteria.setTablePtrSubset(subset);
					_T039XRows = SummaryUtils.getRows(planCriteria);
					//_T039XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "039", subset);
				}
		
		}

		return _T039XRows;
	}

	private Vector<Row> _T038XRows = null;

	/**
	 * Method getT038XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT038XRows() throws SummaryException , Exception {

		if (_T038XRows == null) {
		
				String subset = getTableSubset("038");

				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("038");
					planCriteria.setTablePtrSubset(subset);
					_T038XRows = SummaryUtils.getRows(planCriteria);
					//_T038XRows = SummaryUtils.getRows(get_schema(),get_companyCode(),get_productCode(), "","038", subset );
				}
		

		}
		return _T038XRows;
	}

	private Hashtable _codeAndTrans;

	/**
	 * Method getDistinctLobCodesAndTransFromT010X
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Hashtable getDistinctLobCodesAndTransFromT010X()
	        throws SummaryException , Exception {

		boolean hasHighVal = false;

		if (_codeAndTrans == null) {
			
				_codeAndTrans = new Hashtable();

				for (int i = 0; i < getT010XRows().size(); i++) {
					String lobCode = getT010XRows().get(i)
					        .getValueOf(FieldNames.T010X_LINE_OF_BUSINESS);

					if (lobCode != null) {
						if (!HighValueHandler.isAllAsterisks(lobCode)) {
							if (_codeAndTrans.get(lobCode) == null) {
								_codeAndTrans.put(lobCode,
								        getSpecificLOBTrans(lobCode));
							}
						} else {
							hasHighVal = true;
						}
					}
				}
				if ((_codeAndTrans.size() > 1) && hasHighVal) {
					_codeAndTrans.put(HighValueHandler.getAsterisks(3),
					        "All Others");
				}
				if ((_codeAndTrans.size() == 0) && hasHighVal) {
					_codeAndTrans.put(HighValueHandler.getAsterisks(3), "All");
				}
			
		}

		return _codeAndTrans;
	}

	/**
	 * Method getFundNumber
	 * 
	 * @param t010xRow
	 * @param j
	 * @return
	 * @throws SummaryException
	 */

	public String getFundNumber(Row t010xRow, int j)
	        throws  Exception   {

		String fundNumber = null;
		StringBuffer sb = new StringBuffer();
		StringBuffer sb1 = new StringBuffer();

		sb1.append(j);

		if (sb1.length() == 1) {
			sb1.append("00").reverse();
		}
		if ((sb1.length() == 2) && (sb1.charAt(1) == '0')) {
			sb1.reverse().append("0");
		}
		if (sb1.length() == 2) {
			sb1.append("0").reverse();
		}

		sb.append("getFundNumber").append(sb1);

	

		fundNumber = (String) t010xRow.getClass().getMethod(sb.toString(),
					(Class[])null).invoke(t010xRow, (Object[])null);
	

		return fundNumber;
	}

	/**
	 * Method getFundInfo
	 * 
	 * @param fundNumber
	 * @param getterMethod
	 * @return
	 * @throws SummaryException
	 */

	public String getFundInfo(String fundNumber, String getterMethod)
	        throws SummaryException , Exception {

		Row t009xRow = null;

		

			for (int i = 0; i < getT009XRowsForCompany().size(); i++) {
				if (getT009XRowsForCompany().get(i)
				        .getValueOf(FieldNames.T009X_FUND_NUMBER).trim().equalsIgnoreCase(fundNumber)) {
					t009xRow = getT009XRowsForCompany().get(i);
					break;
				}

			}

		
				if (t009xRow != null) {
					String retString = (String) t009xRow.getClass().getMethod(
					        getterMethod, (Class[])null).invoke(t009xRow, (Object[])null);

					return retString;
				}
		
		return null;
	}

	/**
	 * Method getFundName
	 * 
	 * @param fundNumber
	 * @return
	 * @throws SummaryException
	 */

	public String getFundName(String fundNumber) throws SummaryException, Exception  {

		Row t009xRow = null;

		
			for (int i = 0; i < getT009XRowsForCompany().size(); i++) {
				t009xRow = getT009XRowsForCompany().get(i);
				if (t009xRow.getValueOf(FieldNames.T009X_FUND_NUMBER).trim()
				        .equalsIgnoreCase(fundNumber)) {
					return t009xRow.getValueOf(FieldNames.T009X_FUND_NAME);
				}
			}
		
		return fundNumber;
	}

	private Vector<Row> _T008XRows = null;

	/**
	 * Method getT008XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT008XRows() throws  Exception {

		if (_T008XRows == null) {
			
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("008");
				_T008XRows = SummaryUtils.getRows(planCriteria);
				//_T008XRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), get_effDate(), "008", "");
				
		}
		return _T008XRows;
	}

	private Vector<Row> _T010XRows = null;

	/**
	 * Method getT010XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT010XRows() throws SummaryException, Exception  {

		if (_T010XRows == null) {
		
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("010");
				planCriteria.setTablePtrSubset(getTableSubset("010"));
				_T010XRows = SummaryUtils.getRows(planCriteria);
				//_T010XRows = SummaryUtils.getRows(get_schema(),get_companyCode(),get_productCode(), "", "010",getTableSubset("010"));
			
		}
		return _T010XRows;
	}

	/**
	 * Method getSpecificLOBTrans
	 * 
	 * @param lobCode
	 * @return
	 * @throws SummaryException
	 */

	public String getSpecificLOBTrans(String lobCode) throws Exception {

		String lobCodeTrans = lobCode;

		try {
			Vector<Row> t008xRows = getT008XRows();
			for ( Row t008xRow : t008xRows ) {
				if (t008xRow.getValueOf(FieldNames.T008X_LOB_CODE).equals(lobCode)) {
					lobCodeTrans = t008xRow.getValueOf(FieldNames.T008X_LOB_NAME);		
					break;
				}
			}
		} catch (Exception e) {
			throw WrapperException.wrap(e);
		} finally {
			if (lobCodeTrans == null) {
				lobCodeTrans = lobCode;
			}
		}

		return lobCodeTrans;
	}

	/**
	 * Method getT007XRow
	 * 
	 * @param date
	 * @return
	 * @throws SummaryException
	 */

	public Row getT007XRow(String date) throws SummaryException, Exception  {

		
			if (getT007XRows() != null) {
				for (int i = 0; i < getT007XRows().size(); i++) {
					if (getT007XRows().get(i).getValueOf(FieldNames.T007X_EFFECTIVE_DATE)
					        .trim().equalsIgnoreCase(date.trim())) {
						return getT007XRows().get(i);
					}
				}
			}
	
		return null;
	}

	private Vector<Row> _T007XRows = null;

	/**
	 * Method getT007XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT007XRows() throws SummaryException, Exception  {

		if (_T007XRows == null) {
		
				if (getTableSubset("007") != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("007");
					planCriteria.setTablePtrSubset(getTableSubset("007"));
					_T007XRows = SummaryUtils.getRows(planCriteria);
					//_T007XRows = SummaryUtils.getRows(get_schema(),get_companyCode(),get_productCode(), "","007",getTableSubset("007"));
				}
			

		}
		return _T007XRows;
	}

	/**
	 * Method getT024XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT024XRows() throws Exception  {

		
			if (_T024xRows == null) {
				/*
				 * StringBuffer cond = new StringBuffer(); cond.append(" where
				 * company_code =
				 * '").append(get_companyCode().toUpperCase().trim()).append("'
				 * "); cond.append(" and PRODUCT_PREFIX =
				 * '").append(get_productCode().trim().charAt(0)).append("'");
				 * cond.append(" and ( PRODUCT_SUFFIX=
				 * '").append(get_productCode().trim().charAt(1)).append("'").append("
				 * OR PRODUCT_SUFFIX='"+ Constants.HIGHVALUES_1_BYTE + "' )");
				 * _T024xRows = SummaryUtils.getRows(get_schema(),
				 * get_companyCode(), get_productCode(), "", "024", "",
				 * cond.toString());
				 */

				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("024");
				_T024xRows = SummaryUtils.getRows(planCriteria);
			}
		

		return _T024xRows;
	}

	/**
	 * Method getT024XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT024XRows(String tableSubset) throws  Exception  {

		Vector<Row> T024xSubsetRows = null;

		
			/*
			 * StringBuffer cond = new StringBuffer(); cond.append(" where
			 * COMPANY_CODE =
			 * '").append(get_companyCode().toUpperCase().trim()).append("' ");
			 * cond.append(" and TABLE_SUBSET =
			 * '").append(tableSubset.toUpperCase().trim()).append("' ");
			 * cond.append(" and PRODUCT_PREFIX =
			 * '").append(get_productCode().trim().charAt(0)).append("'");
			 * cond.append(" and ( PRODUCT_SUFFIX=
			 * '").append(get_productCode().trim().charAt(1)).append("'").append("
			 * OR PRODUCT_SUFFIX='"+ Constants.HIGHVALUES_1_BYTE + "' )");
			 * T024xSubsetRows = SummaryUtils.getRows(get_schema(),
			 * get_companyCode(), get_productCode(), "", "024", tableSubset,
			 * cond.toString());
			 */
			// refactor plan key.
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
			planCriteria.setTablePtrId("024");
			planCriteria.setTablePtrSubset(tableSubset);
			T024xSubsetRows = SummaryUtils.getRows(planCriteria);
		

		return _T024xRows;
	}

	private Vector<Row> _T025xRows = null;

	/**
	 * Method getT025XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT025XRows() throws SummaryException , Exception {

		
			if (_T025xRows == null) {

				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("025");
				planCriteria.setTablePtrSubset(getTableSubset("025"));
				_T025xRows = SummaryUtils.getRows(planCriteria);
				/*
				StringBuffer cond = new StringBuffer();

				cond.append(" where company_code = '").append(
				        get_companyCode().trim()).append("' ");

				cond.append(" and PRODUCT_PREFIX= '").append(
				        get_productCode().charAt(0)).append("'");

				_T025xRows = SummaryUtils.getRows(getEnvironment(),
				        get_companyCode(), get_productCode(), "", "025",
				        getTableSubset("025"), cond.toString());
				*/
			}
		

		return _T025xRows;

	}

	private Vector<Row> _T024xRows = null;

	private Vector<Row> _T024xRowsFor25 = null;

	/**
	 * Method getT024XRowsFor25
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT024XRowsFor25() throws SummaryException, Exception  {

	
			if (_T024xRowsFor25 == null) {
				/*
				 * StringBuffer cond = new StringBuffer(); cond.append(" where
				 * company_code =
				 * '").append(get_companyCode().toUpperCase().trim()).append("'
				 * "); cond.append(" and PRODUCT_PREFIX =
				 * '").append(get_productCode().trim().charAt(0)).append("'");
				 * cond.append(" and ( PRODUCT_SUFFIX=
				 * '").append(get_productCode().trim().charAt(1)).append("'").append("
				 * OR PRODUCT_SUFFIX='"+ Constants.HIGHVALUES_1_BYTE + "' )");
				 * cond.append(" and TABLE_SUBSET =
				 * '").append(getTableSubsetExt025("024").trim()).append("'");
				 * _T024xRowsFor25 = SummaryUtils.getRows(get_schema(),
				 * get_companyCode(), get_productCode(), "", "024", "",
				 * cond.toString());
				 */
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("024");
				planCriteria.setTablePtrSubset(getTableSubsetExt025("024").trim());
				_T024xRowsFor25 = SummaryUtils.getRows(planCriteria);
			}

	

		return _T024xRowsFor25;
	}

	private Vector<Row> _T036XRows = null;

	/**
	 * Method getT036XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT036XRows() throws SummaryException, Exception  {

		
			if (_T036XRows == null) {
				String subset = getTableSubset("036");

				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("036");
					planCriteria.setTablePtrSubset(subset);
					_T036XRows = SummaryUtils.getRows(planCriteria);
					//_T036XRows = SummaryUtils.getRows(get_schema(),get_companyCode(),get_productCode(), "", "036", subset );
				}
			}
	

		return _T036XRows;
	}

	private Vector<Row> _T040XRows = null;

	/**
	 * Method getT040XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT040XRows() throws SummaryException, Exception  {

		String subset = null;

		if (_T040XRows == null) {
		
				subset = getTableSubset("040");

				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("040");
					planCriteria.setTablePtrSubset(subset);
					_T040XRows = SummaryUtils.getRows(planCriteria);
					//_T040XRows = SummaryUtils.getRows(get_schema(),get_companyCode(),get_productCode(), "","040", subset );
				}
		
		}
		return _T040XRows;
	}

	private Vector<Row> _T0c5xRows = null;

	/**
	 * Method getT0C5XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT0C5XRows() throws SummaryException, Exception  {

		if (_T0c5xRows == null) {

		
				String subset = getTableSubset("0C5");

				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("0C5");
					planCriteria.setTablePtrSubset(subset);
					_T0c5xRows = SummaryUtils.getRows(planCriteria);
					//_T0c5xRows = SummaryUtils.getRows(get_schema(),get_companyCode(),get_productCode(), "", "0C5", subset);
				}
			
		}

		return _T0c5xRows;
	}

	/**
	 * Method getT009XRowsForCompany
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT009XRowsForCompany() throws SummaryException , Exception {
		// WMABASEIXI-2230 Don't keep calling init when we have non-null empty list
		if ( T009XRowsForCompany == null )
			initT009XRowsForCompany();
		return T009XRowsForCompany;
	}

	private Vector<Row> T009XRowsForCompany = new Vector<Row>();

	/**
	 * Method initT009XRowsForCompany
	 * 
	 * @throws SummaryException
	 */

	public void initT009XRowsForCompany() throws SummaryException , Exception {

	
			// refactor plan key.
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
			planCriteria.setTablePtrId("009");
			planCriteria.setTablePtrSubset(getTableSubset("009"));
			T009XRowsForCompany = SummaryUtils.getRows(planCriteria);
			//T009XRowsForCompany = SummaryUtils.getRows(get_schema(),get_companyCode(), get_productCode(), "","009",getTableSubset("009"));
	

	}

	/**
	 * Method sortVector
	 * 
	 * @param vec
	 * @throws SummaryException
	 */

	public void sortVector(Vector vec) throws  Exception  {

	
			int[] a = new int[vec.size()];

			for (int i = 0; i < vec.size(); i++) {
				a[i] = Integer.parseInt((String) vec.get(i));
			}
			java.util.Arrays.sort(a);
			vec.clear();
			for (int element : a) {
				vec.add(element + "");
			}
		

	}

	/**
	 * Method getTH01HRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getTH01HRows() throws SummaryException , Exception {

		Vector<Row> rows = null;
		InstallConfigBean installBean = ProductManager.getInstance().getProduct(getEnvironment().getProductSystem()).getInstallBean();
		if (installBean.getHcc()) {
			
				String subset = getTableSubset("H01");

				if (subset != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("H01");
					planCriteria.setTablePtrSubset(subset);
					rows = SummaryUtils.getRows(planCriteria);
					//rows = SummaryUtils.getRows(get_schema(),get_companyCode(),get_productCode(), "", "H01",subset );
				}
			
		}

		return rows;
	}

	/**
	 * Method getDistinctEffDatesFromTH01HRows
	 * 
	 * @param rows
	 * @return
	 */

	public Vector getDistinctEffDatesFromTH01HRows(Vector<Row> rows) throws Exception{

		Vector d = null;

		if (rows != null) {
			d = new Vector();

			for (int i = 0; i < rows.size(); i++) {
				if (!d.contains(rows.get(i).getValueOf(FieldNames.TH01H_EFFECTIVE_DATE)
				        .trim())) {
					d.addElement(rows.get(i).getValueOf(FieldNames.TH01H_EFFECTIVE_DATE));
				}
			}
		}
		return d;
	}

	/**
	 * Method getTH01HRows
	 * 
	 * @param effDate
	 * @param rows
	 * @return
	 */

	public Vector<Row> getTH01HRows(String effDate, Vector<Row> rows) throws Exception{

		Vector<Row> d = null;

		if (rows != null) {
			d = new Vector<Row>();
			effDate.trim();
			Row row = null;

			for (int i = 0; i < rows.size(); i++) {
				row = rows.get(i);
				if (row.getValueOf(FieldNames.TH01H_EFFECTIVE_DATE).trim().equals(effDate)) {
					d.add(row);
				}

			}
		}
		return d;
	}

	// rpy start 07/26/2002 2:19:40 PM spr HCC 54

	/**
	 * Method getDistinctTH01HRows
	 * 
	 * @param effDate
	 * @param rows
	 * @return
	 */

	public Vector<Row> getDistinctTH01HRows(String effDate, Vector<Row> rows) throws Exception{

		Vector<Row> d = null;

		if (rows != null) {
			d = new Vector<Row>();
			HashMap riderTypes = new HashMap();

			effDate.trim();
			Row row = null;

			for (int i = 0; i < rows.size(); i++) {
				row = rows.get(i);
				if (row.getValueOf(FieldNames.TH01H_EFFECTIVE_DATE).trim().equals(effDate)
				        && !riderTypes.containsKey(row.getValueOf(FieldNames.TH01H_HCC_RIDER_TYPE))) {
					d.add(row);
					riderTypes.put(row.getValueOf(FieldNames.TH01H_HCC_RIDER_TYPE), "");
				}
			}
		}

		Collections.sort(d, new Comparator() {

			public int compare(Object a, Object b) {
			    int i = -1;
				try {
                    i = (((Row) a).getValueOf(FieldNames.TH01H_HCC_RIDER_TYPE))
                            .compareToIgnoreCase(((Row) b)
                                    .getValueOf(FieldNames.TH01H_HCC_RIDER_TYPE));
                } catch (Exception e) {
                   throw WrapperException.wrap(e);
                }
				return i;
			}
		});
		return d;
	}

	// rpy end 07/26/2002 2:19:40 PM spr HCC 54

	private Vector<Row> _T012XRows = null;

	/**
	 * Method getT012XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT012XRows() throws SummaryException , Exception {

		if (getTableSubset("012") != null) {
			if (_T012XRows == null) {
			
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("012");
					planCriteria.setTablePtrSubset(getTableSubset("012"));
					_T012XRows = SummaryUtils.getRows(planCriteria);
					//_T012XRows = SummaryUtils.getRows(get_schema(),get_companyCode(),get_productCode(), "","012",getTableSubset("012"));
			
			}
		}
		return _T012XRows;
	}

	/**
	 * Method merge
	 * 
	 * @param v1
	 * @param v2
	 * @return
	 */

	public Vector<String> merge(Vector v1, Vector v2) {

		Vector<String> merged = new Vector<String>();

		add(v1, merged);
		add(v2, merged);
		return merged;
	}

	/**
	 * Method getDistinctEffDatesFromT007XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector getDistinctEffDatesFromT007XRows() throws SummaryException, Exception  {

		Vector d = new Vector();

		
			if (getT007XRows() != null) {
				for (int i = 0; i < getT007XRows().size(); i++) {
					if (!d.contains(getT007XRows().get(i)
					        .getValueOf(FieldNames.T007X_EFFECTIVE_DATE).trim())) {
						d.addElement(getT007XRows().get(i)
						        .getValueOf(FieldNames.T007X_EFFECTIVE_DATE));
					}
				}
			}
	
		return d;
	}

	/**
	 * Method getDistinctT024XSubsets
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<String> getDistinctT024XSubsets() throws SummaryException , Exception {

		Vector<String> distinctSubsets = new Vector<String>();

	
			Vector<Row> xaPlanRowsT038X = SummaryUtils
			        .returnXAPlanRowsForTablePTRID(getXAPlanRows(), "038");
			Row xaRow = null;

			if ((xaPlanRowsT038X != null) && !xaPlanRowsT038X.isEmpty()) {
				for (int i = 0; i < xaPlanRowsT038X.size(); i++) {
					xaRow = xaPlanRowsT038X.get(i);
					String extTableSubset = null;

					if (xaRow.getValueOf(FieldNames.T000XA_SECONDARY_TABLE_ID).equals("024")) {
						extTableSubset = xaRow.getValueOf(FieldNames.T000XA_SECNDRY_PTR_SUBSET);

						if (!distinctSubsets.contains(extTableSubset)) {
							distinctSubsets.add(extTableSubset);
						}

					}
				}

			}
		
		return distinctSubsets;
	}

	/**
	 * Method getLoanAccFundNumberfromT010XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public String getLoanAccFundNumberfromT010XRows() throws SummaryException , Exception {

		
			Vector<Row> t010XRows = getT010XRows();

			if ((t010XRows != null) && !t010XRows.isEmpty()) {
				Iterator<Row> it = t010XRows.iterator();
				Row row10 = null;
				String fundNum = null;
				while (it.hasNext()) {
					Row tmpRow10 = it.next();
					fundNum = tmpRow10.getValueOf(FieldNames.T010X_FUND_NUMBER);
					String fundType = getFundInfo(fundNum, "getFundType");
					if (fundType!=null && fundType.equals("L")) {
						row10 = tmpRow10;
						break;
					}
				}
				if (row10 != null)
					return fundNum;
			}
	
		return null;
	}

	/**
	 * Method getLoanCollFundNumberfromT010XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public String getLoanCollFundNumberfromT010XRows() throws SummaryException, Exception  {

		
			Vector<Row> t010XRows = getT010XRows();

			if ((t010XRows != null) && !t010XRows.isEmpty()) {
				Iterator<Row> it = t010XRows.iterator();
				Row row10 = null;
				String fundNum = null;
				while (it.hasNext()) {
					Row tmpRow10 = it.next();
					fundNum = tmpRow10.getValueOf(FieldNames.T010X_FUND_NUMBER);
					String fundType = getFundInfo(fundNum, "getFundType");
					if (fundType!=null && fundType.equals("C")) {
						row10 = tmpRow10;
						break;
					}
				}
				if (row10 != null)
					return fundNum;
			}
	
		return null;
	}

	/**
	 * Method getT011XRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getT011XRows() throws SummaryException, Exception  {

	
			if (_T011XRows == null) {
				initT011XRows();
			}
	

		return _T011XRows;
	}

	/**
	 * Method initT011XRows
	 * 
	 * @throws SummaryException
	 */

	public void initT011XRows() throws SummaryException , Exception {

		String subset = null;

	
			subset = getTableSubset("011");

			if (subset != null) {
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("011");
				planCriteria.setTablePtrSubset(subset);
				_T011XRows = SummaryUtils.getRows(planCriteria);
				//_T011XRows = SummaryUtils.getRows(get_schema(),get_companyCode(),get_productCode(), "", "011",subset );
			}
	
	}

	/**
	 * Method getIssueStates
	 * 
	 * @param statCompCode
	 * @return
	 * @throws SummaryException
	 */

	public Vector getIssueStates(String statCompCode) throws SummaryException , Exception {

		Vector<String> distinctStateCodes = new Vector<String>();
		String issueState = null;


			if ((getT011XRows() != null) && !getT011XRows().isEmpty()) {
				for (int i = 0; i < getT011XRows().size(); i++) {
					if (statCompCode.trim().equalsIgnoreCase(
					        getT011XRows().get(i)
					                .getValueOf(FieldNames.T011X_STATUTORY_CODE).trim())) {
						issueState = getT011XRows().get(i)
						        .getValueOf(FieldNames.T011X_STATE_CODE).trim();
						if (!distinctStateCodes.contains(issueState)) {
							distinctStateCodes.add(issueState);
						}
					}
				}
			}
	

		// return convertIssueStates(distinctStateCodes);
		String[] codes = new String[distinctStateCodes.size()];
		distinctStateCodes.copyInto(codes);

		Hashtable codesNNames = AVUtils.getIssueStateNames(getEnvironment().getId(),
		        getData().getCompanyCode(), getData().getProductCode(), "T011X", codes);

		Vector stateNames = new Vector();

		Set set = codesNNames.keySet();
		Iterator it = set.iterator();
		while (it.hasNext())
			stateNames.add(it.next());

		return stateNames;
	}

	/**
	 * Method getStatCodes
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<String> getStatCodes() throws SummaryException , Exception {

		Vector<String> distinctStatCodes = new Vector<String>();

		String statCode = null;

		
			if ((getT011XRows() != null) && !getT011XRows().isEmpty()) {
				int size = getT011XRows().size();

				for (int i = 0; i < size; i++) {
					statCode = getT011XRows().get(i)
					        .getValueOf(FieldNames.T011X_STATUTORY_CODE).trim();
					if (!distinctStatCodes.contains(statCode)) {
						distinctStatCodes.add(statCode);
					}

				}
			}
	

		return distinctStatCodes;
	}

	private Vector<Row> _T011XRows = null;

	private Vector<Row> _T026XRows = null;

	/**
	 * Method getT026XRows
	 * 
	 * @return
	 */

	public Vector<Row> getT026XRows() throws Exception {

	
			if (_T026XRows == null) {
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("026");
				_T026XRows = SummaryUtils.getRows(planCriteria);
				//_T026XRows = SummaryUtils.getRows(get_schema(),get_companyCode(),get_productCode(), "", "026","" );
			}
	

		return _T026XRows;
	}

	/**
	 * Method add
	 * 
	 * @param v
	 * @param m
	 */

	public void add(Vector v, Vector<String> m) {

		if (v != null) {
			String s = null;

			for (int i = 0; i < v.size(); i++) {
				s = (String) v.get(i);
				if (!m.contains(s)) {
					m.add(s);
				}
			}
		}
	}

	/**
	 * Method formatDate
	 * 
	 * @param date
	 * @return
	 */

	public String formatDate(String date) {

		if (date.indexOf("-") != -1) {
			return date.replace('-', '/');
		}
		String yy = date.substring(0, 4);
		String mm = date.substring(4, 6);
		String dd = date.substring(6, date.length());

		return mm + "/" + dd + "/" + yy;
	}

	public Hashtable<String, String> getAllowablevalues(String ddlName, String tableName) throws Exception {
	
	
		AVKey key = new AVKey(getEnvironment().getId(), getData().getCompanyCode(),
		        getData().getProductCode(), tableName, null, ddlName);

		if (tableName != null) {
			
			String tableId = TableDescriptorManager.getTableId(tableName);
			ColumnDescriptor cd = getEnvironment().getTableDescMgr().getTableDescriptor(tableId)
			        .getColumnDescriptor(ddlName);
			if (cd != null)
				key.setKey(cd.isKey());
		} else {
			key.setKey(true); // For product codes,company codes and state
			// codes
		}

		return AVManager.getAllowableValues(key);
			
	}

	public String getCodeTrans(Hashtable av, String code) {
		String trans = code;
		if (av != null) {
			trans = (String) av.get(code);
			if (trans == null)
				trans = code;

			// if (SummaryUtils.isHighValue(trans))
			if (HighValueHandler.isAllAsterisks(trans))
				trans = "All";
		}
		return trans;
	}
}
