/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc;

import java.util.*;

import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.Row;

import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;

/* Modifications: T0103, T0091 */

/**
 * Interface IBrccUnit
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public interface IBrccUnit {

	// refactor plan key.
	public PlanCriteriaTO getPlanCriteria();

	/**
	 * Method getEnvironment
	 * 
	 * @return
	 */

	public Environment getEnvironment();

	/**
	 * Method getCompanyCode
	 * 
	 * @return
	 */

	public String getCompanyCode();

	/**
	 * Method getProductPrefix
	 * 
	 * @return
	 */

	public String getProductPrefix();

	/**
	 * Method getPlanCode
	 * 
	 * @return
	 */

	public String getPlanCode();

	/**
	 * Method getLineOfBusiness 
	 * @return
	 */

	public String getLineOfBusiness();

	/**
	 * Method getIssueState
	 * 
	 * @return
	 */

	public String getIssueState();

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
	 * Method getEffectiveDate
	 * 
	 * @return
	 */

	public String getEffectiveDate();

	/**
	 * Method pushLinkValuesToNext
	 * 
	 * @param al
	 * @throws Exception
	 */

	public void pushLinkValuesToNext(ArrayList al) throws Exception;

	/**
	 * Method getLinkValues
	 * 
	 * @return
	 */

	public ArrayList getLinkValues();

	/**
	 * Method getCheckboxName
	 * 
	 * @return
	 */

	public String getCheckboxName();

	/**
	 * Method getVariance
	 * 
	 * @return
	 */

	public String getVariance();

	/**
	 * Method getBrccRtf
	 * 
	 * @return
	 */

	public BrccRtf getBrccRtf();

	/**
	 * Method setSuccessFlag
	 * 
	 * @param successFlag
	 * @throws Exception
	 */

	public void setSuccessFlag(boolean successFlag) throws Exception;

	/**
	 * Method getLocalConnection
	 * 
	 * @return
	 * @throws Exception
	 */

	// public Connection getLocalConnection()
	// throws Exception;
	/**
	 * Method getFaceAmtHVCheck
	 * 
	 * @return
	 */

	public boolean getFaceAmtHVCheck();

	/**
	 * Method getTableZeroVariance
	 * 
	 * @return
	 */

	public String getTableZeroVariance();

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

	/**
	 * Method setTargetPlan
	 * 
	 * @param b
	 */

	public void setTargetPlan(boolean b);

	/**
	 * Method getTargetPlan
	 * 
	 * @return
	 */

	public boolean getTargetPlan();

	/**
	 * Method getCalcCostOfRisk
	 * 
	 * @return
	 */

	public ArrayList getCalcCostOfRisk();

	/**
	 * Method setCalcCostOfRisk
	 * 
	 * @param calc
	 */

	public void setCalcCostOfRisk(ArrayList calc);

	/**
	 * Method setRowsFor97
	 * 
	 * @param rowVect97
	 */

	public void setRowsFor97(Vector<Row> rowVect97);

	/**
	 * Method getRowsFor97
	 * 
	 * @return
	 */

	public Vector<Row> getRowsFor97();
}
