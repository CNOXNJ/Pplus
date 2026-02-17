/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc;

import java.io.Serializable;
import java.sql.Connection;
import java.util.TreeMap;

import com.csc.fsg.life.pw.web.environment.Environment;

import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.lowagie.text.Document;

/* Modifications: T0103, T0091 */

/**
 * Interface IBrccRequest
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public interface IBrccRequest {

	// refactor plan key.
	public PlanCriteriaTO getPlanCriteria();

	/**
	 * Method getEnvironment
	 * 
	 * @return
	 */

	public Environment getEnvironment();

	/*
	public String getCompanyCode();
	public String getProduct();
	public String getPlanCode();
	public String getLineOfBusiness();
	public String getIssueState();
	public String getEffectiveDate();
	 */

	/**
	 * Method getCategorySelection
	 * 
	 * @return
	 */

	public String getCategorySelection();

	/**
	 * Method getFilterParameter
	 * 
	 * @param filter
	 * @return
	 */

	public String[] getFilterParameter(String filter);

	/**
	 * Method getRTFDocument
	 * 
	 * @return
	 */

	public Document getRTFDocument();

	/**
	 * Method getAVConnection
	 * 
	 * @return
	 * @throws Exception
	 */

	// public Connection getAVConnection()
	// throws Exception;
	/**
	 * Method getTraversalPathAsHash
	 * 
	 * @return
	 * @throws Exception
	 */

	public TreeMap<String, Serializable> getTraversalPathAsHash() throws Exception;

	/**
	 * Method getBrccRtf
	 * 
	 * @return
	 */

	public BrccRtf getBrccRtf();

	/**
	 * Method getTableZeroVariance
	 * 
	 * @return
	 */

	public String getTableZeroVariance();

	/**
	 * Method setSuccessFlag
	 * 
	 * @param successFlag
	 * @throws Exception
	 */

	public void setSuccessFlag(boolean successFlag) throws Exception;

	/**
	 * Method getFaceAmtHVCheck
	 * 
	 * @return
	 */

	public boolean getFaceAmtHVCheck();

	/**
	 * Method get97DurWritten
	 * 
	 * @return
	 */

	public boolean get97DurWritten();

	/**
	 * Method set97DurWritten
	 * 
	 * @param b
	 */

	public void set97DurWritten(boolean b);

	/*
	 * public boolean get24DurWritten(); public void set24DurWritten(boolean b);
	 */

	/**
	 * Method getPolFaceAmt
	 * 
	 * @return
	 */

	public String getPolFaceAmt();

}
