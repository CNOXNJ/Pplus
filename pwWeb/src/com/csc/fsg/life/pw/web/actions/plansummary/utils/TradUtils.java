/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.plansummary.utils;

import java.util.Hashtable;
import java.util.Vector;


import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.web.actions.plansummary.SummaryException;
import com.csc.fsg.life.pw.web.io.*;

/* Modifications: T0103, T0091 */

/**
 * Class TradUtils
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TradUtils extends CommonUtils {

	/**
	 * Constructor TradUtils
	 */

	public TradUtils() {
	}

	private Row _tT04TRow = null;

	private Vector<Row> _TT74T = null;

	private Vector<Row> ttb3tRows = null;

	private Vector<Row> _TT82TRows = null;

	private StringBuffer _descp = new StringBuffer();

	private Vector<Row> rows = null;

	/**
	 * Method getTTB3TRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getTTB3TRows() throws SummaryException , Exception {

		if (ttb3tRows == null) {
		
				if (getTableSubset("TB3") != null) {
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("TB3");
					planCriteria.setTablePtrSubset(getTableSubset("TB3"));
					ttb3tRows = SummaryUtils.getRows(planCriteria);
					//ttb3tRows = SummaryUtils.getRows(get_schema(),get_companyCode(),get_productCode(),"","TB3",getTableSubset("TB3"));
				}
		

		}
		return ttb3tRows;
	}

	/**
	 * Method getT085XRow
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Row getT085XRow() throws SummaryException , Exception {

		Row t085XRow = null;

	
			// refactor plan key.
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
			planCriteria.setTablePtrId("085");
			planCriteria.setTablePtrSubset(getTableSubset("085"));
			t085XRow = SummaryUtils.getRow(planCriteria);
			//t085XRow = (T085XRow) SummaryUtils.getRow(get_schema(),get_companyCode(),get_productCode(),"","085",getTableSubset("085"));
	

		return t085XRow;
	}

	/**
	 * Method getTT76TRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getTT76TRows() throws SummaryException, Exception  {

		rows = null;
	
			if (getTableSubsetForVar("T76", 'B') != null) {
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("T76");
				planCriteria.setTablePtrSubset(getTableSubsetForVar("T76", 'B'));
				rows = SummaryUtils.getRows(planCriteria);
				//rows = SummaryUtils.getRows(get_schema(), get_companyCode(),get_productCode(),"","T76",getTableSubsetForVar("T76", 'B'));
			}
	

		return rows;

	}

	/**
	 * Method getTT73TRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getTT73TRows() throws SummaryException, Exception  {

		rows = null;
	
			// refactor plan key.
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
			planCriteria.setTablePtrId("T73");
			planCriteria.setTablePtrSubset(getTableSubset("T73"));
			rows = SummaryUtils.getRows(planCriteria);
			//rows = SummaryUtils.getRows(get_schema(),get_companyCode(),get_productCode(),"","T73",getTableSubset("T73"));
	

		return rows;
	}

	/**
	 * Method getTT74TRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getTT74TRows() throws SummaryException , Exception {

	
			if (_TT74T == null) {
				initTT74TRows();
			}
	
		return _TT74T;
	}

	/**
	 * Method initTT74TRows
	 * 
	 * @throws SummaryException
	 */

	public void initTT74TRows() throws SummaryException, Exception  {

	
			if (getTableSubset("T74") != null) {
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("T74");
				planCriteria.setTablePtrSubset(getTableSubset("T74"));
				_TT74T = SummaryUtils.getRows(planCriteria);
				//_TT74T = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "T74",getTableSubset("T74") );
		}
	

	}

	/**
	 * Method getTT82TRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getTT82TRows() throws SummaryException , Exception {

		if (getTableSubset("T82") != null) {
			if (_TT82TRows == null) {
			
					// refactor plan key.
					PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
					planCriteria.setTablePtrId("T82");
					planCriteria.setTablePtrSubset(getTableSubset("T82"));
					_TT82TRows = SummaryUtils.getRows(planCriteria);
					//_TT82TRows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "T82", getTableSubset("T82"));
				
			}
		}
		return _TT82TRows;
	}

	/**
	 * Method getTT04TRow
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Row getTT04TRow() throws SummaryException , Exception {

		if (_tT04TRow == null) {
		
				// refactor plan key.
				PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
				planCriteria.setTablePtrId("T04");
				planCriteria.setTablePtrSubset(getTableSubset("T04"));
				_tT04TRow = SummaryUtils.getRow(planCriteria);
				//_tT04TRow = (TT04TRow) SummaryUtils.getRow(get_schema(),get_companyCode(),get_productCode(),"","T04",getTableSubset("T04"));
		

		}
		return _tT04TRow;
	}

	/**
	 * Method getPremiumClassCodeTrans
	 * 
	 * @param code
	 * @return
	 * @throws SummaryException
	 */

	// public String getPremiumClassCodeTrans(String code)
	// throws SummaryException {
	//
	// String trans = null;
	//		
	// return getCodeTrans("PREMIUM_CLASS_CODE",code);
	//
	// // try {
	// //// trans =
	// AllowVal.getInstance().getCodeTranslation("PREMIUM_CLASS_CODE",code,
	// null);
	// // AVKey key = new
	// AVKey(get_schema(),get_companyCode(),get_productCode(),null,null,"PREMIUM_CLASS_CODE");
	// // Hashtable codeNValues = AVManager.getAllowableValues(key);
	// // trans = (String)codeNValues.get(code);
	// // } catch (Exception e) {
	// // }
	// // if (trans == null) {
	// // trans = code;
	// // if (SummaryUtils.isHighValue(trans)) {
	// // trans = "ALL";
	// // }
	// //
	// // }
	// //
	// // return trans;
	//
	// }
	/**
	 * Method getPremiumClasses
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<String> getPremiumClasses() throws SummaryException , Exception {

		Vector<String> distinctPreClasses = new Vector<String>();
		Hashtable h = new Hashtable();
		String preClasee = null;

	
			for (int i = 0; i < getTT74TRows().size(); i++) {
				preClasee = getTT74TRows().get(i)
				        .getValueOf(FieldNames.TT74T_PREMIUM_CLASS_CODE).trim();
				if (h.get(preClasee) == null) {
					h.put(preClasee, " ");
					distinctPreClasses.add(preClasee);
				}
			}
	
		return distinctPreClasses;
	}

	/**
	 * Method get_descp
	 * 
	 * @return
	 */

	public String get_descp() {
		return _descp.toString();
	}

	/**
	 * Method getDeathBenefitAmtInd
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public String getDeathBenefitAmtInd() throws SummaryException , Exception {

		StringBuffer sb = new StringBuffer();

	
			char deathBenAmtInd = getTT04TRow().getValueOf(FieldNames.TT04T_DEATH_BEN_AMT_IND)
			        .toUpperCase().charAt(0);

			switch (deathBenAmtInd) {

				case '1':
					sb.append(" The death benefit is");
					sb.append(" level. ");
					break;
				case 'X':
					sb.append(" There is no death benefit for this plan. ");
					break;
				default:
					sb.append(" The death benefit is ");
					sb.append(" non-level. ");
			}
	
		return sb.toString();
	}

	/**
	 * Method getLevelInd
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public String getLevelInd() throws SummaryException, Exception {

		StringBuffer sb = new StringBuffer();

	
			sb.append(" .").append("The premiums are");

			char levelInd = getTT04TRow().getValueOf(FieldNames.TT04T_LEVEL_PREM_IND).toUpperCase()
			        .charAt(0);

			switch (levelInd) {

				case 'L':
					sb.append(" level");
					break;
				case 'N':
					sb.append(" non-level");
					break;
			}
			char premTermBasis = getTT04TRow().getValueOf(FieldNames.TT04T_PREM_TERM_BASIS).toUpperCase()
			        .charAt(0);

			switch (premTermBasis) {

				case 'A':
				case 'F':
					sb.append(" to the insured's age of ").append(
					        getTT04TRow().getValueOf(FieldNames.TT04T_PREM_TERM_AGE));
					break;
				case 'D':
					sb.append(" for ").append(getTT04TRow().getValueOf(FieldNames.TT04T_PREM_TERM_AGE))
					        .append(" years. ");
					break;
			}
		
		return sb.toString();
	}

	/**
	 * Method getCovTerm
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public String getCovTerm() throws SummaryException, Exception  {

		StringBuffer sb = new StringBuffer();

	
			char covTermBasis = getTT04TRow().getValueOf(FieldNames.TT04T_COV_TERM_BASIS).toUpperCase()
			        .charAt(0);

			switch (covTermBasis) {

				case 'A':
				case 'F':
					sb.append(" to the insured's age of ").append(
					        getTT04TRow().getValueOf(FieldNames.TT04T_COV_TERM_AGE));
					break;
				case 'D':
					sb.append(" for ").append(getTT04TRow().getValueOf(FieldNames.TT04T_COV_TERM_AGE))
					        .append(" years ");
					break;
			}
	
		return sb.toString();
	}

	/**
	 * Method getWholeLife
	 * 
	 * @return
	 * @throws SummaryException
	 */

	// public String getWholeLife() throws SummaryException
	// {
	// String insClassCode = null;
	// insClassCode = ;
	// //wholeLife = AllowVal.getInstance().getCodeTranslation("INS_CLASS_CODE",
	// insClassCode, null);
	// return getCodeTrans("INS_CLASS_CODE", getTT04TRow().getInsClassCode());
	// }
	/**
	 * Method getTT24TRows
	 * 
	 * @return
	 * @throws SummaryException
	 */

	public Vector<Row> getTT24TRows() throws  Exception  {

		Vector<Row> rows = null;

	
			// refactor plan key.
			PlanCriteriaTO planCriteria = new PlanCriteriaTO(getData());
			planCriteria.setTablePtrId("T24");
			rows = SummaryUtils.getRows(planCriteria);
			//rows = SummaryUtils.getRows(get_schema(), get_companyCode(), get_productCode(), "", "T24", null);
	

		return rows;

	}

}
