/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.util.HashMap;
import java.util.Map;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;

/**
 * Class EntireTableFilterGUI
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/* Modifications: T0091, ENH961 */

public class EntireTableFilterGUI {

	protected JComboBox _companies = null;

	protected JComboBox _environments = null;

	protected JButton _openButton = null;

	protected JList _tables = null;
	
	protected JScrollPane tablesScroll = null;

	protected JComboBox _views = null;

	protected JScrollPane _scrollPane = null;

	protected JPanel optionPanel = null;

	protected ProductWizardApplet _parent = null;

	protected JCheckBox _saveCBox = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor EntireTableFilterGUI
	 */

	public EntireTableFilterGUI() {
		super();
		initialize();
	}

	private Map<String, Object> initOptionMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("saveCBox", get_saveCheckBox());
		compMap.put("goButton", get_openButton());

		return compMap;
	}

	/**
	 * Constructor EntireTableFilterGUI
	 */

	public EntireTableFilterGUI(ProductWizardApplet parent) {
		super();
		_parent = parent;
		initialize();
	}

	private JComboBox get_companies() {
		if (_companies == null) {
			try {
				_companies = new JComboBox();
				_companies.setName("_companies");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _companies;
	}

	public JComboBox get_environments() {
		if (_environments == null) {
			try {
				_environments = new JComboBox();
				_environments.setName("_environments");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _environments;
	}

	private JButton get_openButton() {
		if (_openButton == null) {
			try {
				_openButton = new JButton("Go");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _openButton;
	}

	private JCheckBox get_saveCheckBox() {
		if (_saveCBox == null) {
			try {
				_saveCBox = new JCheckBox("Remember my selections", true);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _saveCBox;
	}

	private JList get_tables() {
		if (_tables == null) {
			try {
				_tables = new JList();
				_tables.setName("_tablesList");
				_tables.setModel(new DefaultListModel());
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _tables;
	}

	private JScrollPane getTablesScroll() {
		if (tablesScroll == null) {
			try {
				tablesScroll = new JScrollPane(get_tables());
				tablesScroll.setName("_tablesScroll");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return tablesScroll;
	} 
	
	private JComboBox get_views() {
		if (_views == null) {
			try {
				_views = new JComboBox();
				_views.setName("_views");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _views;
	}

	/**
	 * Called whenever the part throws an exception.
	 * 
	 * @param exception
	 *            java.lang.Throwable
	 */

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	/**
	 * Initialize the class.
	 */

	private void initialize() {
		try {
			getScrollPane();
		} catch (java.lang.Throwable Exc) {
			handleException(Exc);
		}
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("rulesCombo", get_views());
		compMap.put("envCombo", get_environments());
		compMap.put("compCombo", get_companies());
		compMap.put("tablePane", getTablesScroll());
		// compMap.put("goButton", get_openButton());
		compMap.put("optionPanel", get_options());
		return compMap;
	}

	private JScrollPane getScrollPane() {
		if (_scrollPane == null)
			_scrollPane = PanelBuilderFactory.createScrollablePanel(getClass()
					.getResource("EntireTableFilterGUI.pls.txt"), initMap());

		return _scrollPane;
	}

	private JPanel get_options() {
		if (optionPanel == null) {
			optionPanel = PanelBuilderFactory.createPanelWithEmptyBorder(
					getClass().getResource(
							"EntireTableFilterGUI_Options.pls.txt"),
					initOptionMap());
		}
		return optionPanel;
	}

	public JComponent getEntireTableFilterPanel() {
		return _scrollPane;
	}

	/**
	 * main entrypoint - starts the part when it is run as an application
	 * 
	 * @param args
	 *            java.lang.String[]
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			// EntireTableFilterGUI aEntireTable;

			// aEntireTable = new EntireTableFilterGUI();
			// frame.setContentPane(aEntireTable);
			// frame.setSize(aEntireTable.getSize());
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
}
