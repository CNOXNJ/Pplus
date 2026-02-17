/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.web.actions.brcc;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.StringTokenizer;
import java.util.Vector;


import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.web.actions.brcc.nodes.IBrccNode;
import com.csc.fsg.life.pw.web.environment.Environment;
import com.csc.fsg.life.pw.web.io.Row;

/* Modifications: T0103, T0091 */

/**
 * Class BrccUnit
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BrccUnit implements IBrccUnit {

	private String path = null;

	private IBrccRequest ibrcc;

	private IBrccNode iBrccNode;

	private LinkedList<IBrccNode> nodeList;

	private BrccNodeManager brccManager;

	private ArrayList linkValues = null;

	private ArrayList<String> tables = null;

	private String travPath;

	private boolean faceAmtHVFlag = false;

	private boolean targetPlan = false;

	private ArrayList calc = null;

	private Vector<Row> rowVect97 = null;

	/**
	 * Constructor BrccUnit
	 * 
	 * @param traversalPath
	 * @param categTypes
	 * @param brccReqHandle
	 * @throws Exception
	 */

	public BrccUnit(String traversalPath, String categTypes,
	        IBrccRequest brccReqHandle) throws Exception {

	
			travPath = traversalPath;
			path = getTraversalPath();
			ibrcc = brccReqHandle;
			linkValues = new ArrayList();
			nodeList = new LinkedList<IBrccNode>();
			faceAmtHVFlag = brccReqHandle.getFaceAmtHVCheck();
			initialize();
	
	}

	/**
	 * Method initialize
	 * 
	 * @throws Exception
	 */

	public void initialize() throws Exception {

	
			StringTokenizer st = new StringTokenizer(path, Constants.SPIPE);

			tables = new ArrayList<String>();

			while (st.hasMoreElements()) {
				tables.add(st.nextToken());
			}

			pushLinkValuesToNext(linkValues);
		
	}

	/**
	 * Method getLinkValues
	 * 
	 * @return
	 */

	public ArrayList getLinkValues() {
		return linkValues;
	}

	/**
	 * Method pushLinkValuesToNext
	 * 
	 * @param al
	 * @throws Exception
	 */

	public void pushLinkValuesToNext(ArrayList al) throws Exception {

	
			
			linkValues = al;
			brccManager = BrccNodeManager.getInstance();
			iBrccNode = brccManager.getBrccNode(getEnvironment().getId(),tables.get(nodeList
			        .size()));
			iBrccNode.setCurrentNodeTblID(tables.get(nodeList.size()));

			if ((nodeList.size() + 1) < tables.size()) {
				iBrccNode.setNextNodeTblID(tables
				        .get(nodeList.size() + 1).trim());
			}
			nodeList.add(iBrccNode);
			iBrccNode.setUnitHandle(this);
			iBrccNode.triggerBrccNodeProcess();
	
	}

	private String getTraversalPath() {

		String traversalPath = travPath.substring(
		        travPath.lastIndexOf("*") + 1, travPath.length());

		return traversalPath;
	}

	/**
	 * Method getCheckboxName
	 * 
	 * @return
	 */

	public String getCheckboxName() {

		String cbname = travPath
		        .substring(0, travPath.indexOf(Constants.SPIPE));

		return cbname;
	}

	/**
	 * Method getVariance
	 * 
	 * @return
	 */

	public String getVariance() {

		String variance = travPath.substring(
		        travPath.indexOf(Constants.SPIPE) + 1, travPath.indexOf("*"));

		return variance;
	}

	// refactor plan key.
	public PlanCriteriaTO getPlanCriteria() {
		return ibrcc.getPlanCriteria();
	}
	/**
	 * Method getEnvironment
	 * 
	 * @return
	 */

	public Environment getEnvironment() {
		return ibrcc.getEnvironment();
	}

	/**
	 * Method getCompanyCode
	 * 
	 * @return
	 */

	public String getCompanyCode() {
		return getPlanCriteria().getCompanyCode();
	}

	/**
	 * Method getProductPrefix
	 * 
	 * @return
	 */

	public String getProductPrefix() {
		return getPlanCriteria().getProductPrefix();
	}

	/**
	 * Method getPlanCode
	 * 
	 * @return
	 */

	public String getPlanCode() {
		return getPlanCriteria().getPlanCode();
	}

	/**
	 * Method getLob
	 * 
	 * @return
	 */

	public String getLineOfBusiness() {
		return getPlanCriteria().getLineOfBusiness();
	}

	/**
	 * Method getIssueState
	 * 
	 * @return
	 */

	public String getIssueState() {
		return getPlanCriteria().getIssueState();
	}

	/**
	 * Method getEffectiveDate
	 * 
	 * @return
	 */

	public String getEffectiveDate() {
		return getPlanCriteria().getEffectiveDate();
	}

	/**
	 * Method getCategorySelection
	 * 
	 * @return
	 */

	public String getCategorySelection() {
		return ibrcc.getCategorySelection();
	}

	/**
	 * Method getFilterParameter
	 * 
	 * @param filter
	 * @return
	 */

	public String[] getFilterParameter(String filter) {
		return ibrcc.getFilterParameter(filter);
	}

	/**
	 * Method setLinkValues
	 * 
	 * @param al
	 */

	public void setLinkValues(ArrayList al) {
		linkValues = al;
	}

	/**
	 * Method getBrccRtf
	 * 
	 * @return
	 */

	public BrccRtf getBrccRtf() {
		return ibrcc.getBrccRtf();
	}

	/**
	 * Method setSuccessFlag
	 * 
	 * @param successFlag
	 * @throws Exception
	 */

	public void setSuccessFlag(boolean successFlag) throws Exception {
		ibrcc.setSuccessFlag(successFlag);
	}

	/**
	 * Method getFaceAmtHVCheck
	 * 
	 * @return
	 */

	public boolean getFaceAmtHVCheck() {
		return faceAmtHVFlag;
	}

	/**
	 * Method getTableZeroVariance
	 * 
	 * @return
	 */

	public String getTableZeroVariance() {
		return ibrcc.getTableZeroVariance();
	}

	/**
	 * Method get97DurWritten
	 * 
	 * @return
	 */

	public boolean get97DurWritten() {
		return ibrcc.get97DurWritten();
	}

	/**
	 * Method set97DurWritten
	 * 
	 * @param durWritten97
	 */

	public void set97DurWritten(boolean durWritten97) {
		ibrcc.set97DurWritten(durWritten97);
	}

	/*
	 * public boolean get24DurWritten(){return ibrcc.get24DurWritten();} public
	 * void set24DurWritten(boolean
	 * durWritten24){ibrcc.set24DurWritten(durWritten24);}
	 */

	/**
	 * Method getPolFaceAmt
	 * 
	 * @return
	 */

	public String getPolFaceAmt() {
		return ibrcc.getPolFaceAmt();
	}

	/**
	 * Method setTargetPlan
	 * 
	 * @param targetPlan
	 */

	public void setTargetPlan(boolean targetPlan) {
		this.targetPlan = targetPlan;
	}

	/**
	 * Method getTargetPlan
	 * 
	 * @return
	 */

	public boolean getTargetPlan() {
		return this.targetPlan;
	}

	/**
	 * Method setCalcCostOfRisk
	 * 
	 * @param calc
	 */

	public void setCalcCostOfRisk(ArrayList calc) {
		this.calc = calc;
	}

	/**
	 * Method getCalcCostOfRisk
	 * 
	 * @return
	 */

	public ArrayList getCalcCostOfRisk() {
		return calc;
	}

	/**
	 * Method setRowsFor97
	 * 
	 * @param rowVect97
	 */

	public void setRowsFor97(Vector<Row> rowVect97) {
		this.rowVect97 = rowVect97;
	}

	/**
	 * Method getRowsFor97
	 * 
	 * @return
	 */

	public Vector<Row> getRowsFor97() {
		return rowVect97;
	}
}
