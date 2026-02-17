/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.util.HashMap;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;
import com.csc.fsg.life.pw.client.util.ListChooser;

/**
 * Class ChangesOnlyGUI
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/* Modifications: T0091,ENHUI */

public class ChangesOnlyGUI {
	protected JPanel _changesOnlyPanel;

	protected JComboBox _environments = null;

	protected JButton _openButton = null;

	protected JButton _resetButton = null;

	protected JLabel busRulesLbl = null;

	protected JLabel envLabel = null;

	protected JPanel envPanel = null;

	protected JPanel filterPanel = null;

	protected JLabel projectLbl = null;

	protected JLabel userIdLbl = null;

	//protected HyperLinkLabel filterLinkLbl = null;

	//protected HyperLinkLabel envLinkLbl = null;

	protected ListChooser busRulesList = null;

	protected ListChooser userIdList = null;

	protected ListChooser projectsList = null;

	private ProductWizardApplet _parent;

	protected JPanel mainPanel = null;

	protected JScrollPane _scrollPane = null;

	protected JScrollPane listPane = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ChangesOnlyGUI
	 * 
	 * @param parent
	 */
	public ChangesOnlyGUI(ProductWizardApplet parent) {
		super();
		_parent = parent;
		initialize();
	}

	private JComboBox get_environments() {

		if (_environments == null) {
			try {
				_environments = new JComboBox();
				_environments.setName("_environments");
				// _environments.setBackground(java.awt.Color.white);
				// _environments.setBounds(305, 5, 372, 25);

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

	private JButton get_resetButton() {
		if (_resetButton == null) {
			try {
				_resetButton = new JButton("Reset");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _resetButton;
	}

	private JPanel getbusRulesList() {
		if (busRulesList == null)
			busRulesList = new ListChooser(532, 103);

		return busRulesList.getMainPanel();
	}

//	private JLabel getenvLinkLabel() {
//
//		if (envLinkLbl == null) {
//			try {
//				String envURL = ClientConfig.getInstance().getChangesOnlyHelpFileURL()+"#ENVSELECTION";
//
//				envLinkLbl = new HyperLinkLabel("Environment Selection",
//				        _parent, envURL);
//				// envLinkLbl.setBounds(10, 5, 211, 16);
//			} catch (java.lang.Throwable Exc) {
//				handleException(Exc);
//			}
//		}
//		return envLinkLbl;
//	}
//
//	private JLabel getfilterLinkLabel() {
//
//		if (filterLinkLbl == null) {
//			try {
//				String filterURL = ClientConfig.getInstance().getChangesOnlyHelpFileURL()+"#FILTEROPTIONS";
//
//				filterLinkLbl = new HyperLinkLabel("Filter Options", _parent,
//				        filterURL);
//				// filterLinkLbl.setBounds(10, 63, 211, 15);
//			} catch (java.lang.Throwable Exc) {
//				handleException(Exc);
//			}
//		}
//		return filterLinkLbl;
//	}

	private JPanel getprojectsList() {
		if (projectsList == null)
			projectsList = new ListChooser(532, 103);

		return projectsList.getMainPanel();
	}

	private JPanel getuserIdList() {
		if (userIdList == null)
			userIdList = new ListChooser(532, 103);

		return userIdList.getMainPanel();
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {
		// try
		// {
		// setName("ChangesOnlyGUI");
		// add(getMainPanel());
		// }
		// catch (java.lang.Throwable Exc)
		// {
		// handleException(Exc);
		// }
		getScrollPane();
	}

	private JScrollPane getScrollPane() {
		if (_scrollPane == null)
			_scrollPane = PanelBuilderFactory.createScrollablePanel(getClass()
			        .getResource("ChangesOnlyGUI.pls.txt"), initMap());

		return _scrollPane;
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		//compMap.put("envSelLabel", getenvLinkLabel());
		compMap.put("envCombo", get_environments());
		//compMap.put("filterOptLabel", getfilterLinkLabel());
		compMap.put("projList", getprojectsList());
		compMap.put("rulesList", getbusRulesList());
		compMap.put("userIdList", getuserIdList());
		compMap.put("commandPanel", getCommandPanel());
		return compMap;
	}

	private JPanel getCommandPanel() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("goButton", get_openButton());
		compMap.put("resetButton", get_resetButton());

		return new PanelBuilderFactory().create(
		        getClass().getResource("GoReset.pls.txt"), compMap).getPanel();
	}

	public JComponent getChangesOnlyPanel() {
		return _scrollPane;
	}
}
