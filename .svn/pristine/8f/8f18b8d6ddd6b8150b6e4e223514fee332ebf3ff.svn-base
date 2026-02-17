/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone.annuity;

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
import com.csc.fsg.life.pw.client.wizards.clone.ClonePlan;
import com.csc.fsg.life.pw.client.wizards.clone.FirstScreen;

/* Modifications: T0091 */

/**
 * Class AC_TableSubset
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AC_TableSubset extends JPanel implements ActionListener {

	private JButton _print = null;

	private JButton _treeView = null;

	private JLabel description = null;

	private JScrollPane _tableScrollPane = null;

	private JTable _table = null;

	private DefaultTableModel _tableModel = null;

	private ProductWizardApplet _applet = null;

	private FirstScreen _firstScreen;

	private ClonePlan _clonePlan;

	private JPanel _mainPanel;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor AC_TableSubset
	 */

	public AC_TableSubset() {

		super();
		initialize();
	}

	/**
	 * Constructor AC_TableSubset
	 * 
	 * @param applet
	 * @param tableModel
	 * @param fs
	 */

	public AC_TableSubset(ProductWizardApplet applet,
	        DefaultTableModel tableModel, FirstScreen fs) {

		super();
		_tableModel = tableModel;
		_applet = applet;
		_firstScreen = fs;
		_clonePlan = _firstScreen.getClonePlan();
		initialize();

	}

	private JScrollPane getTableScrollPane() {

		if (_tableScrollPane == null) {
			try {
				_tableScrollPane = new JScrollPane();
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
				String temp = _clonePlan.containsNewSubsets() ? "all"
				        : "the following";

				description
				        .setText("Plan "
				                + _clonePlan.getPlanName()
				                + " is ready to be created. After finishing the wizard, please apply the WIP project.");
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return description;
	}

	private JButton getPrint() {

		if (_print == null) {
			try {
				_print = new JButton();
				_print.setText("Print");
				_print.addActionListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _print;
	}

	private JTable getTable() {

		if (_table == null) {
			try {
				_table = new JTable(_tableModel);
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

	private JButton getTreeView() {

		if (_treeView == null) {
			try {
				_treeView = new JButton("Finish and Go To Tree View");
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
			setName("AC_TableSubset");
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
			        .getResource("AC_TableSubset.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	/**
	 * Method main
	 * 
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			AC_TableSubset aAC_TableSubset;

			aAC_TableSubset = new AC_TableSubset();
			frame.setContentPane(aAC_TableSubset);
			frame.setSize(aAC_TableSubset.getSize());
			frame.addWindowListener(new java.awt.event.WindowAdapter() {

				public void windowClosing(java.awt.event.WindowEvent e) {
					System.exit(0);
				}
			});
			frame.setVisible(true);
			java.awt.Insets insets = frame.getInsets();

			frame.setSize(frame.getWidth() + insets.left + insets.right, frame
			        .getHeight()
			        + insets.top + insets.bottom);
			frame.setVisible(true);
		} catch (Throwable exception) {
			System.err.println("Exception occurred in main() of JPanel");
			exception.printStackTrace(System.out);
		}
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		if ((e.getSource()).equals(_treeView)) {
			(_firstScreen.getButtonsPanl()).sendDataToWip();
			_applet.setViewMode(AppletConstants.VIEW_WITH_CHANGES); // WMA TT
			// SPR# 1100
			_applet.addEnvironmentFrame("plan", _clonePlan
			        .getEnvironmentElement(), _clonePlan.getParameters());
		} else if (e.getSource().equals(_print)) {
			try {
				PrintUtilities.printComponent(_table, description.getText());
			} catch (SecurityException se) {
			}
		}
	}
}
