/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.table;

import java.awt.datatransfer.Clipboard;

import javax.swing.Action;
import javax.swing.JLabel;
import javax.swing.JScrollPane;

import com.csc.fsg.life.pw.common.AssertionException;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.util.BooleanChangeSupport;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.client.util.WaitCursor;
import com.csc.fsg.life.pw.common.EnvironmentElement;

/**
 * Interface ICscTable
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public interface ICscTable {

	/**
	 * Method getEnvFrame
	 * 
	 * @return
	 */

	public EnvironmentFrame getEnvFrame();

	/**
	 * Method enableSaveButton
	 * 
	 * @param b
	 */

	public void enableSaveButton(boolean b);

	/**
	 * Method getFilterType
	 * 
	 * @return
	 */

	public String getFilterType();

	/**
	 * Method getSchema
	 * 
	 * @return
	 */

	public String getSchema();

	/**
	 * Method getPromotionTarget
	 * 
	 * @return
	 */

	public String getPromotionTarget();

	/**
	 * Method getClipboard
	 * 
	 * @return
	 */

	public Clipboard getClipboard();

	/**
	 * Method getTree
	 * 
	 * @return
	 */

	public CscTree getTree();

	/**
	 * Method getTableScrollPane
	 * 
	 * @return
	 */

	public JScrollPane getTableScrollPane();

	/**
	 * Method getApplet
	 * 
	 * @return
	 */

	public ProductWizardApplet getApplet();

	/**
	 * Method getWaitCursor
	 * 
	 * @return
	 */

	public WaitCursor getWaitCursor();

	/**
	 * Method getHttpComm
	 * 
	 * @return
	 */

	public HttpComm getHttpComm();

	/**
	 * Method getEnvironmentElement
	 * 
	 * @return
	 */

	public EnvironmentElement getEnvironmentElement();

	/**
	 * Method getProject
	 * 
	 * @return
	 */

	public String getProject();

	/**
	 * Method getServerUrl
	 * 
	 * @return
	 */

	public String getServerUrl();

	/**
	 * Method getStatusBar
	 * 
	 * @return
	 */

	public JLabel getStatusBar();

	/**
	 * Method getViewMode
	 * 
	 * @return
	 * @throws AssertionException
	 */

	public String getViewMode();

	/**
	 * Method getBooleanChangeSupport
	 * 
	 * @return
	 */

	public BooleanChangeSupport getBooleanChangeSupport();

	/**
	 * Method getAction
	 * 
	 * @param id
	 * @return
	 */

	public Action getAction(int id);

	/**
	 * Method setIsPlanAlreadyExists
	 * 
	 * @param b
	 */

	public void setIsPlanAlreadyExists(boolean b);

	/**
	 * Method getIsPlanAlreadyExists
	 * 
	 * @return
	 */

	public boolean getIsPlanAlreadyExists();

	/**
	 * Method enableNextButton
	 * 
	 * @return
	 */
	public void enableNextButton(boolean b);

	/**
	 * Method enablePreviousButton
	 * 
	 * @return
	 */
	public void enablePreviousButton(boolean b);

	/**
	 * Method getNane
	 * 
	 * @return String tableName
	 */
	public String getName();

	/**
	 * Method restoreStatus
	 * 
	 * @return
	 */

	public void restoreStatus(); // WMA TT SPR# 534
}
