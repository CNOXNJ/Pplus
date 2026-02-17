/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.wizards;

import com.csc.fsg.life.pw.web.actions.brcc.BrccUtils;
import com.csc.fsg.life.pw.web.avm.*;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.environment.EnvironmentManager;
import com.csc.fsg.life.pw.web.io.*;
import com.csc.fsg.life.pw.web.utils.*;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.Utils;
import com.csc.fsg.life.pw.common.wizards.WizardConstants;

import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.stream.ListStream;
import com.csc.fsg.life.pw.common.stream.FundBean;
import com.csc.fsg.life.pw.common.stream.FundStream;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.Map.Entry;

/* Modifications: T0103, T0091, CCCV-E501, CCCV-E768 ,T0120*/
// CCCV-E501 - remove commented code

/**
 * Class WizardAssistant: Gather data needed by Wizard actions and serialize it
 * using an IPWStream subclass.
 */

public class WizardAssistant {

	private Environment environment;
	
	public WizardAssistant(Environment environment){
		this.environment = environment;
	}

	private Hashtable<String, String> convertHighValues(String[] planKeyArray) {
		Hashtable<String, String> planKeyHash = new Hashtable<String, String>();
		String key;
		for (String element : planKeyArray) {
			key = element;
			if (HighValueHandler.isAllAsterisks(key))
				planKeyHash.put(key, "HIGHVALUES");
			else
				planKeyHash.put(key, key);
		}
		return planKeyHash;
	}

	private Hashtable convertHighValues(Hashtable<String, String> planKeyHashTmp) {
		Hashtable<String, String> planKeyHash = new Hashtable<String, String>();
		Iterator iterator = planKeyHashTmp.entrySet().iterator();
		Entry entry;
		String key;
		for (;iterator.hasNext();) {
		    entry = (Entry) iterator.next();
		    key = (String) entry.getKey();
			if (HighValueHandler.isAllAsterisks(key.trim()))
				planKeyHash.put(key.trim(), "HIGHVALUES");
			else
				planKeyHash.put(key, (String) entry.getValue());
		}
		return planKeyHash;
	}

	public Hashtable<String, String> getCompanyCodes(PlanCriteriaTO planCriteria) throws Exception {
		Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
		Hashtable<String, String> planKeyHashTmp = environment.getAssistent().getCompanyCodesAndNames();
		ArrayList planKeyList = new FilterPlanTable(environment).getNextPlanKey(planCriteria);
		
		Hashtable<String, String> planKeyHash = new Hashtable<String, String>();
		String key;
		String name;
		for (int i = 0; i < planKeyList.size(); i++) {
			key = (String) planKeyList.get(i);
			name = planKeyHashTmp.get(key);
			planKeyHash.put(key, name);
		}
		return planKeyHash;
		//return new MapStream(planKeyHash).toStream();
	}

	public String getProductCodes(PlanCriteriaTO planCriteria) throws Exception {
		Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
		ArrayList<String> planKeyListTmp = new FilterPlanTable(environment).getNextPlanKey(planCriteria);

		ArrayList<String> planKeyList = new ArrayList<String>();
		String productCode, productPrefix, productSuffix;
		String planType = planCriteria.getPlanType();
		for (int i = 0; i < planKeyListTmp.size(); i++) {
			productCode = planKeyListTmp.get(i);
			productPrefix = productCode.substring(0, 1);
			productSuffix = productCode.substring(1, 2);
			if (planType.equals("B")) {
				if (productPrefix.equals("A") 
					|| productPrefix.equals("U")
					|| productPrefix.equals("T")) {
					if (!productSuffix.equals("*")) {
						planKeyList.add(productCode);
					}
				}
			} else if (planType.equals("R")) {
				if (productPrefix.equals("T")) {
					if (!productSuffix.equals("*")) {
						planKeyList.add(productCode);
					}
				} else if (productPrefix.equals("U")) {
					planKeyList.add(productCode);
				}
			} else if (planType.equals("W")) {
				if ( productPrefix.equals("A") && !productSuffix.equals("*") ) {
					planKeyList.add(productCode);
				}
			}
		}
		Hashtable<String, String> planKeyHash = AVUtils.getProductNames(environment.getId(),planCriteria.getCompanyCode(),planKeyList);
	
		return new MapStream(planKeyHash).toStream();
	}	

	public String getPlanCodes(PlanCriteriaTO planCriteria) throws Exception {
		Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
		ArrayList planKeyList = new FilterPlanTable(environment).getNextPlanKey(planCriteria);
		String[] planKeyArray = WizUtils.asStringArray(planKeyList);
		return new MapStream(convertHighValues(planKeyArray)).toStream();
	}	
	
	public String getIssueStates(PlanCriteriaTO planCriteria) throws Exception {
		Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
		ArrayList planKeyList = new FilterPlanTable(environment).getNextPlanKey(planCriteria);
		String[] planKeyArray = WizUtils.asStringArray(planKeyList);
		
		Hashtable<String, String> planKeyHash = AVUtils.getIssueStateNames(environment.getId(),planCriteria.getCompanyCode(),planCriteria.getProductCode(),"T000X",planKeyArray);
		
		return new MapStream(convertHighValues(planKeyHash)).toStream();
	}

	public String getLinesOfBusiness(PlanCriteriaTO planCriteria) throws Exception {
		Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
		Hashtable planKeyHashTmp = environment.getAssistent().getLOBCodesAndNames(planCriteria.getCompanyCode());
		ArrayList planKeyList = new FilterPlanTable(environment).getNextPlanKey(planCriteria);
		String[] planKeyArray = WizUtils.asStringArray(planKeyList);

		Hashtable<String, String> planKeyHash = new Hashtable<String, String>();
		String key;
		String name;
		for (String element : planKeyArray) {
			key = element;
			if (HighValueHandler.isAllAsterisks(key))
				name = "HIGHVALUES";
			else
				name = (String) planKeyHashTmp.get(key);
			//SPR 6587
			if (name==null)
				name = key;
			planKeyHash.put(key, name);
		}
		
		return new MapStream(planKeyHash).toStream();
	}

	public String getEffectiveDates(PlanCriteriaTO planCriteria) throws Exception {
		Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
		ArrayList planKeyList = new FilterPlanTable(environment).getNextPlanKey(planCriteria);
		String[] planKeyArray = WizUtils.asStringArray(planKeyList);
		
		ListStream ls = new ListStream();
		for (String element : planKeyArray) {
			ls.add(element);
		}
		return ls.toStream();
	}

	public String getModelCodes(PlanCriteriaTO planCriteria) throws Exception {
		Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
		planCriteria.setTablePtrId("W64");
		ArrayList subsets = new FilterPlanTable(environment).getSubsets(planCriteria);
		
		if ( subsets == null || subsets.size() < 1 )
			return "";
		
		// now get models for company and subsets
 		Connection con = null;
		Statement stmt = null;
		java.sql.ResultSet rs = null;

		StringBuffer sb = new StringBuffer();
		sb.append("Select DISTINCT( MODEL_CODE ) from ").append(environment.getSchema()).append(".TW64X");
		sb.append(" WHERE COMPANY_CODE = '").append(planCriteria.getCompanyCode()).append("' AND TABLE_SUBSET IN (");
		Iterator it = subsets.iterator();
		while ( it.hasNext() ) {
			String subset = (String) it.next();
			sb.append(" '").append(subset).append("'");
			if ( it.hasNext() )
				sb.append(",");
		}
		sb.append(" )");
		
		ListStream ls = new ListStream();
		try {
			con = DBConnMgr.getInstance().getConnection(environment.getId(),DBConnMgr.BUSINESS_RULES);
			stmt = con.createStatement();
			rs = stmt.executeQuery(sb.toString());
			while (rs.next()) {
				ls.add( rs.getString(1).trim() );
			}
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(con);
		}
		
		
		return ls.toStream();
	}

	public String getModelNames(PlanCriteriaTO planCriteria, HashMap parameters) throws Exception {
		Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
		planCriteria.setTablePtrId("W64");
		ArrayList subsets = new FilterPlanTable(environment).getSubsets(planCriteria);
		
		if ( subsets == null || subsets.size() < 1 )
			return "";
		
		// now get model names and trx for model, company and subsets
 		Connection con = null;
		Statement stmt = null;
		java.sql.ResultSet rs = null;

		String modelCode = (String) parameters.get(WizardConstants.MODEL_FIELD);
		StringBuffer sb = new StringBuffer();
		sb.append("Select DISTINCT MODEL_NAME, TRANSACTION_CODE from ").append(environment.getSchema()).append(".TW64X");
		sb.append(" WHERE COMPANY_CODE = '").append(planCriteria.getCompanyCode()).append("' AND TABLE_SUBSET IN (");
		Iterator it = subsets.iterator();
		while ( it.hasNext() ) {
			String subset = (String) it.next();
			sb.append(" '").append(subset).append("'");
			if ( it.hasNext() )
				sb.append(",");
		}
		sb.append(" )");
		sb.append(" AND MODEL_CODE = '").append(modelCode).append("'");
		
		ListStream ls = new ListStream();
		try {
			con = DBConnMgr.getInstance().getConnection(environment.getId(), DBConnMgr.BUSINESS_RULES);
			stmt = con.createStatement();
			rs = stmt.executeQuery(sb.toString());
			while (rs.next()) {
				ls.add( rs.getString(1).trim() + "-" + rs.getString(2).trim() );
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(con);
		}
		
		
		return ls.toStream();
	}

	public String getFunds(PlanCriteriaTO planCriteria) throws Exception {
		Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
		planCriteria.setTablePtrId("010");
		ArrayList subsets = new FilterPlanTable(environment).getSubsets(planCriteria);
		
		if ( subsets == null || subsets.size() < 1 )
			return "";
		
		// now get funds for company, product prefix and subsets
 		Connection con = null;
		Statement stmt = null;
		java.sql.ResultSet rs = null;

		StringBuffer sb = new StringBuffer();
		String t9 = environment.getSchema() + ".T009X";
		String t10 = environment.getSchema() + ".T010X";
		sb.append("Select DISTINCT ").append(t10).append(".FUND_NUMBER, FUND_NAME, EFFECTIVE_DATE");
		sb.append(" from ").append(t10).append(", ").append(t9);
		sb.append(" WHERE ").append(t10).append(".COMPANY_CODE = '").append(planCriteria.getCompanyCode());
		sb.append("' AND TABLE_SUBSET IN (");
		Iterator it = subsets.iterator();
		while ( it.hasNext() ) {
			String subset = (String) it.next();
			sb.append(" '").append(subset).append("'");
			if ( it.hasNext() )
				sb.append(",");
		}
		sb.append(" )");
		sb.append(" AND PRODUCT_PREFIX = '").append(planCriteria.getProductPrefix()).append("'");
		sb.append(" AND TERMINATION_DATE > CURRENT_DATE");
		sb.append(" AND ").append(t10).append(".FUND_NUMBER = ").append(t9).append(".FUND_NUMBER");
		sb.append(" AND ").append(t10).append(".COMPANY_CODE = ").append(t9).append(".COMPANY_CODE");

		FundStream fs = new FundStream();
		try {
			con = DBConnMgr.getInstance().getConnection(environment.getId(), DBConnMgr.BUSINESS_RULES);
			stmt = con.createStatement();
			rs = stmt.executeQuery(sb.toString());
			while (rs.next()) {
				FundBean fund = new FundBean();
				fund.setNumber(rs.getString(1).trim());
				fund.setName(rs.getString(2).trim());
				fund.setEffDate(rs.getString(3).trim());
				
				// check for fund already added with different eff date
				List fundList = fs.getFunds();
				boolean found = false; 
				Iterator fundit = fundList.iterator();
				while ( fundit.hasNext() ) {
					FundBean fb = (FundBean) fundit.next();
					if ( fb.getNumber().equals(fund.getNumber()) ) {
						SimpleDateFormat displayFmt = new SimpleDateFormat(Constants.DB_DATE_FORMAT);
						java.util.Date fundDate = displayFmt.parse(fund.getEffDate());
						java.util.Date fbDate = displayFmt.parse(fb.getEffDate());
						// If this one is earlier change bean eff date
						if ( fundDate.before(fbDate) )
							fb.setEffDate(fund.getEffDate());
						found = true;
						break;
					}
				}
				if ( !found )
					fs.addFund(fund);
			}
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(con);
		}
		
		
		return fs.toStream();
	}

	public String getAllocationTypes(PlanCriteriaTO planCriteria) throws Exception {
		Hashtable<String, String> fundKeyHash = new Hashtable<String, String>();
		fundKeyHash.put("B", "Both");
		fundKeyHash.put("D", "Destination");
		fundKeyHash.put("S", "Source");
		return new MapStream(fundKeyHash).toStream();
	}

	public String getStatutoryCodes(PlanCriteriaTO planCriteria) throws Exception {
		Hashtable<String, String> fundKeyHash = WizardUtils.getAVList(
				planCriteria.getEnvironment(), planCriteria.getCompanyCode(),
				planCriteria.getProductCode(), null, "STATUTORY_COMPANY");
		if ( fundKeyHash == null ) {
			fundKeyHash = new Hashtable<String, String>();
			fundKeyHash.put("***", "Not a factor");
		}
		return new MapStream(fundKeyHash).toStream();
	}
	
	public String getMemoCodes(PlanCriteriaTO planCriteria) throws Exception {

		Hashtable<String, String> ht = WizardUtils.getAVList(
				planCriteria.getEnvironment(), planCriteria.getCompanyCode(),
				planCriteria.getProductCode(), null, "MEMO_CODE");

		if (ht == null) {
			ht = new Hashtable<String, String>();
			ht.put("**", "Not a factor");
		}

		return new MapStream(ht).toStream();
	}

	public String getAllLinesOfBusiness(PlanCriteriaTO planCriteria) throws Exception {
		Hashtable<String, String> fundKeyHash = new Hashtable<String, String>();
		fundKeyHash.put("***", "HIGHVALUES");
		Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
		Hashtable<String, String> fundKeyHashTmp = environment.getAssistent().getLOBCodesAndNames(planCriteria.getCompanyCode());
		fundKeyHash.putAll(fundKeyHashTmp);
		return new MapStream(fundKeyHash).toStream();
	}

	public String getStateCodes(PlanCriteriaTO planCriteria) throws Exception {
		Hashtable<String, String> fundKeyHash = WizardUtils.getAVList(
				planCriteria.getEnvironment(), planCriteria.getCompanyCode(),
				planCriteria.getProductCode(), null, "STATE_CODE");
		if ( fundKeyHash == null ) {
			fundKeyHash = new Hashtable<String, String>();
			fundKeyHash.put("***", "HIGHVALUES");
		}
		return new MapStream(fundKeyHash).toStream();
	}

	public String getAllFunds(PlanCriteriaTO planCriteria) throws Exception {
		Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
		// get funds for company
		Connection con = null;
		Statement stmt = null;
		java.sql.ResultSet rs = null;

		StringBuffer sb = new StringBuffer();
		sb.append("Select FUND_NUMBER, FUND_NAME  from ").append(environment.getSchema()).append(".T009X");
		sb.append(" WHERE COMPANY_CODE = '").append(planCriteria.getCompanyCode()).append("'");

		MapStream ms = new MapStream();
		try {
			con = DBConnMgr.getInstance().getConnection(environment.getId(), DBConnMgr.BUSINESS_RULES);
			stmt = con.createStatement();
			rs = stmt.executeQuery(sb.toString());
			while (rs.next()) {
				ms.put( rs.getString(1).trim(), rs.getString(2).trim() );
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(stmt);
			DBConnMgr.getInstance().releaseConnection(con);
		}
				
		return ms.toStream();
	}

	public String getSubsets(PlanCriteriaTO planCriteria) throws Exception {
		Environment environment = EnvironmentManager.getInstance().getEnvironment(planCriteria.getEnvironment());
		ArrayList<String> subsets = new FilterPlanTable(environment).getSubsets(planCriteria);
		return new ListStream(subsets).toStream();
	}

	public String getAvailableFunds(PlanCriteriaTO planCriteria, HashMap parameters) throws Exception {
		// get funds for T010X key
 		Connection con = null;
 		PreparedStatement ps = null;
		ResultSet rs = null;

		String subset = (String) parameters.get(WizardConstants.SUBSET_FIELD);
		String statutoryCode = (String) parameters.get(WizardConstants.STATCO_FIELD);
		String stateCode = (String) parameters.get(PlanCriteriaTO.ISSUE_STATE_KEY);
		String lineOfBusiness = (String) parameters.get(PlanCriteriaTO.LINE_OF_BUSINESS_KEY);
		String effectiveDate = (String) parameters.get(PlanCriteriaTO.EFFECTIVE_DATE_KEY);
		StringBuffer sb = new StringBuffer();
		sb.append("Select FUND_NUMBER from ").append(environment.getSchema()).append(".T010X");
		sb.append(" WHERE COMPANY_CODE = '").append(planCriteria.getCompanyCode()).append("'");
		sb.append(" AND PRODUCT_PREFIX = '").append(planCriteria.getProductPrefix()).append("'");
		sb.append(" AND TABLE_SUBSET = '").append(subset).append("'");
		if ( statutoryCode.startsWith("*") )
			sb.append(" AND STATUTORY_CODE LIKE ? ");
		else
			sb.append(" AND STATUTORY_CODE = '").append(statutoryCode).append("'");
		if ( stateCode.startsWith("*") )
			sb.append(" AND STATE_CODE LIKE ? ");
		else
			sb.append(" AND STATE_CODE = '").append(stateCode).append("'");
		if ( lineOfBusiness.startsWith("*") )
			sb.append(" AND LINE_OF_BUSINESS LIKE ? ");
		else
			sb.append(" AND LINE_OF_BUSINESS = '").append(lineOfBusiness).append("'");
		sb.append(" AND EFFECTIVE_DATE = '").append(effectiveDate).append("'");

		ListStream ls = new ListStream();
		try {			
			con = DBConnMgr.getInstance().getConnection(environment.getId(), DBConnMgr.BUSINESS_RULES);
			ps = con.prepareStatement(sb.toString());
			BrccUtils.setParams(environment.getId(),ps,sb.toString());
			rs = ps.executeQuery();
			
			while (rs.next()) 
					ls.add( rs.getString(1).trim() );			
		}  finally {
			Utils.closeResultSet(rs);
			Utils.closeStatement(ps);
			DBConnMgr.getInstance().releaseConnection(con);
		}
				
		return ls.toStream();
	}
}
