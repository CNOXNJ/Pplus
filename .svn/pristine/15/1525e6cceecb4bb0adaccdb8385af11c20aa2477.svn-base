/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree;

import java.awt.datatransfer.Clipboard;

import javax.swing.Action;
import javax.swing.JScrollPane;

import com.csc.fsg.life.pw.common.AssertionException;
import com.csc.fsg.life.common.util.DataException;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.table.CscTable;
import com.csc.fsg.life.pw.client.table.ICscTable;
import com.csc.fsg.life.pw.client.util.BooleanChangeSupport;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.client.util.WaitCursor;
import com.csc.fsg.life.pw.common.EnvironmentElement;

/**
 * Interface ICscTree
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public interface ICscTree {

	/**
	 * Method setTable
	 * 
	 * @param table
	 * @throws DataException
	 * @throws Exception
	 */

	public void setTable(CscTable table) throws DataException, Exception;

	/**
	 * Method getTableInterface
	 * 
	 * @return
	 */

	public ICscTable getTableInterface();

	/**
	 * Method enableSaveButton
	 * 
	 * @param b
	 */

	public void enableSaveButton(boolean b);

	/**
	 * Method getClipboard
	 * 
	 * @return
	 */

	public Clipboard getClipboard();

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
	 * Method getEnvFrame
	 * 
	 * @return
	 */

	public EnvironmentFrame getEnvFrame();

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
	 * Method getViewMode
	 * 
	 * @return
	 * @throws AssertionException
	 */

	public String getViewMode() throws AssertionException;

	/**
	 * Method getFilterType
	 * 
	 * @return
	 */

	public String getFilterType();

	/**
	 * Method getServerUrl
	 * 
	 * @return
	 */

	public String getServerUrl();

	/**
	 * Method setCurrentTablename
	 * 
	 * @param name
	 */

	public void setCurrentTablename(String name);

	/**
	 * Method setCurrentSubsetName
	 * 
	 * @param name
	 */

	public void setCurrentSubsetName(String name);

	/**
	 * Method setCurrentCompanyCode
	 * 
	 * @param name
	 */

	public void setCurrentCompanyCode(String name);

	/**
	 * Method getTreeScrollPane
	 * 
	 * @return
	 */

	public JScrollPane getTreeScrollPane();

	/**
	 * Method buildTable
	 * 
	 * @param input
	 * @param delim
	 * @throws Exception
	 */

	public void buildTable(StringBuffer input, char delim) throws Exception;

	/**
	 * Method buildTable
	 * 
	 * @param input
	 * @param delim
	 * @param behavior
	 * @throws Exception
	 */

	public void buildTable(StringBuffer input, char delim, int behavior)
	        throws Exception;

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
	 * Method getSchema
	 * 
	 * @return
	 */

	public String getSchema();

	/**
	 * Method isStaticServerDataStream
	 * 
	 * @return
	 */

	// public boolean isStaticServerDataStream();
}
