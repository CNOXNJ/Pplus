/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.AppletConstants;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.PrintUtilities;

/* Modifications: T0091 */

/**
 * Class RiderTableSubset
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class RiderTableSubset extends JPanel implements ActionListener {

	private JButton _print = null;

	private JButton _treeView = null;

	private JLabel description = null;

	private JScrollPane _tableScrollPane = null;

	private JTable _table = null;

	private DefaultTableModel _tableModel = null;

	private ProductWizardApplet _applet = null;

	private CloneRiderScr _cloneRiderScr;

	private CloneRider _cloneRider;

	private JPanel _mainPanel;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor RiderTableSubset
	 */

	public RiderTableSubset() {

		super();
		initialize();
	}

	/**
	 * Constructor RiderTableSubset
	 * 
	 * @param applet
	 * @param tableModel
	 * @param cloneRiderScr
	 */

	public RiderTableSubset(ProductWizardApplet applet,
	        DefaultTableModel tableModel, CloneRiderScr cloneRiderScr) {

		super();
		_tableModel = tableModel;
		_applet = applet;
		_cloneRiderScr = cloneRiderScr;
		_cloneRider = _cloneRiderScr.getCloneRider();
		initialize();

	}

	private javax.swing.JScrollPane getTableScrollPane() {

		if (_tableScrollPane == null) {
			try {
				_tableScrollPane = new javax.swing.JScrollPane();
				_tableScrollPane.setName("JScrollPane1");
				_tableScrollPane
				        .setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
				_tableScrollPane
				        .setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_AS_NEEDED);
				getTableScrollPane().setViewportView(getTable());

			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _tableScrollPane;
	}

	private JLabel getDescription() {

		if (description == null) {
			try {
				description = new JLabel();
				description.setName("JLabel");
				String temp = _cloneRider.containsNewSubsets() ? "all"
				        : "the following";

				description
				        .setText("Plan "
				                + _cloneRider.getPlanName()
				                + " is ready to be created. After finishing the wizard, please apply the WIP project.");
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return description;
	}

	private javax.swing.JButton getPrint() {

		if (_print == null) {
			try {
				_print = new javax.swing.JButton("Print");
				_print.setName("Print");
				_print.addActionListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _print;
	}

	private javax.swing.JTable getTable() {

		if (_table == null) {
			try {
				_table = new javax.swing.JTable(_tableModel);
				_table.setName("ScrollPaneTable");
				_table.setShowGrid(false);
				getTableScrollPane().setColumnHeaderView(
				        _table.getTableHeader());

				// Use Java 1.2.2 compliant helper method in ProductWizardApplet
				// class
				_applet.setViewportBackingStoreEnabled(getTableScrollPane()
				        .getViewport());

				// Equivalent Java 1.3.0 method
				_table.setEnabled(false);
				_table.setRowSelectionAllowed(false);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _table;
	}

	private javax.swing.JButton getTreeView() {

		if (_treeView == null) {
			try {
				_treeView = new javax.swing.JButton(
				        "Finish and Go To Tree View");
				_treeView.setName("TreeView");
				_treeView.addActionListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _treeView;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			setName("RiderTableSubset");

		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("description", getDescription());
		compMap.put("scrollPane", getTableScrollPane());
		compMap.put("printButton", getPrint());
		compMap.put("treeView", getTreeView());
		return compMap;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("RiderTableSubset.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		if ((e.getSource()).equals(_treeView)) {
			(_cloneRiderScr.getRiderButtonsPanl()).sendDataToWip();
			_applet.setViewMode(AppletConstants.VIEW_WITH_CHANGES); // WMA TT
			// SPR# 1100
			_applet.addEnvironmentFrame("plan", _cloneRider
			        .getEnvironmentElement(), _cloneRider.getParameters());
		} else if (e.getSource().equals(_print)) {
			try {
				PrintUtilities.printComponent(_table, description.getText());
			} catch (SecurityException se) {
			}
		}
	}
}
