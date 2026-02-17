/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree.dnd;

import com.csc.fsg.life.pw.client.tree.*;

/**
 * Class ChangeNodeInfo
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ChangeNodeInfo extends java.lang.Object implements Cloneable {

	public final static int DELETE = 4;

	public final static int INSERT = 1;

	// Fiona - 7th Feb
	public final static int UPDATE = 2;

	private String planKeyInfo = "";

	private String nodePertainedInfo = "";

	private String hashEntryKey = "";

	private int operation;

	private String extendedTableId = "";

	private String extendedSubsetId = "";

	// Fiona - 7th Feb
	private String destinationPlanKeyInfo = "";

	public CscTreeNode _treeNode;

	/**
	 * Method setNode
	 * 
	 * @param tNode
	 */

	public void setNode(CscTreeNode tNode) {
		_treeNode = tNode;
	}

	/**
	 * Method getNode
	 * 
	 * @return
	 */

	public CscTreeNode getNode() {
		return _treeNode;
	}

	/**
	 * Method setXtableId
	 * 
	 * @param tblId
	 */

	public void setXtableId(String tblId) {
		extendedTableId = tblId;
	}

	/**
	 * Method setXsubsetId
	 * 
	 * @param tblSubsetId
	 */

	public void setXsubsetId(String tblSubsetId) {
		extendedSubsetId = tblSubsetId;
	}

	/**
	 * Method getXtableId
	 * 
	 * @return
	 */

	public String getXtableId() {
		return extendedTableId;
	}

	/**
	 * Method getXsubsetId
	 * 
	 * @return
	 */

	public String getXsubsetId() {
		return extendedSubsetId;
	}

	/**
	 * Method setPlanKeyInfo
	 * 
	 * @param planKey
	 */

	public void setPlanKeyInfo(String planKey) {
		planKeyInfo = planKey;
	}

	/**
	 * Method setHashEntryKey
	 * 
	 * @param hashKey
	 */

	public void setHashEntryKey(String hashKey) {
		hashEntryKey = hashKey;
	}

	/**
	 * Method setNodePertainedInfo
	 * 
	 * @param nodeRelatedInfo
	 */

	public void setNodePertainedInfo(String nodeRelatedInfo) {
		nodePertainedInfo = nodeRelatedInfo;
	}

	/**
	 * Method getNodePertainedInfo
	 * 
	 * @return
	 */

	public String getNodePertainedInfo() {
		return nodePertainedInfo;
	}

	/**
	 * Method getPlanKeyInfo
	 * 
	 * @return
	 */

	public String getPlanKeyInfo() {
		return planKeyInfo;
	}

	/**
	 * Method getHashEntryKey
	 * 
	 * @return
	 */

	public String getHashEntryKey() {
		return hashEntryKey;
	}

	/**
	 * Method setDBoperation
	 * 
	 * @param dbOperation
	 */

	public void setDBoperation(int dbOperation) {
		operation = dbOperation;
	}

	/**
	 * Method getOperation
	 * 
	 * @return
	 */

	public int getOperation() {
		return operation;
	}

	// Fiona! - 7th Feb

	/**
	 * Method setDestPlanKeyInfo
	 * 
	 * @param destPlanKeyInfo
	 */

	public void setDestPlanKeyInfo(String destPlanKeyInfo) {
		destinationPlanKeyInfo = destPlanKeyInfo;
	}

	/**
	 * Method getDestPlanKeyInfo
	 * 
	 * @return
	 */

	public String getDestPlanKeyInfo() {
		return destinationPlanKeyInfo;
	}

	/**
	 * Method toString
	 * 
	 * @return
	 */

	public String toString() {

		return planKeyInfo + "~" + nodePertainedInfo + "~" + hashEntryKey + "~"
		        + operation;
	}

	/**
	 * Method replicate
	 * 
	 * @param repl
	 */

	public void replicate(ChangeNodeInfo repl) {

		planKeyInfo = repl.getPlanKeyInfo();

		nodePertainedInfo = repl.getNodePertainedInfo();
		hashEntryKey = repl.getHashEntryKey();
		operation = repl.getOperation();
		extendedTableId = repl.getXtableId();
		extendedSubsetId = repl.getXsubsetId();
	}

}
