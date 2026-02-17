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
import javax.swing.JTextField;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;
import com.csc.fsg.life.pw.client.util.ListChooser;
import com.csc.fsg.life.pw.client.util.WizardCustomDocument;

/**
 * Insert the type's description here. Creation date: (03/26/2001 2:40:36 PM)
 * 
 * @author: Muralidhar Reddy
 */

/* Modifications: T0091 ,ENHUI*/

public class PackageFilterGUI {

	protected ProductWizardApplet _parent;

	protected boolean _showSourceEnv;

	protected JComboBox _sourceEnvironments = null;

	protected JComboBox _targetEnvironments = null;

	protected JButton _goButton = null;

	protected JButton _resetButton = null;

//	protected HyperLinkLabel _filterLinkLbl = null;
//
//	protected HyperLinkLabel _envLinkLbl = null;
//
//	protected HyperLinkLabel _packageLinkLbl = null;

	protected ListChooser _packageList = null;

	protected ListChooser _projectsList = null;

	protected JTextField _packageName = null;

	protected JLabel busRulesLbl = null;

	protected JLabel envLabel = null;

	protected JPanel envPanel = null;

	protected JPanel filterPanel = null;

	protected JLabel projectLbl = null;

	protected JLabel packageLbl = null;

	protected JPanel mainPanel = null;

	protected JScrollPane _scrollPane = null;

	protected JScrollPane listPane = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ChangesOnlyGUI
	 * 
	 * @param parent
	 */
	public PackageFilterGUI(ProductWizardApplet parent, boolean showSrcEnv) {
		super();
		_parent = parent;
		_showSourceEnv = showSrcEnv;
		initialize();
	}

	public PackageFilterGUI() {
		super();
		initialize();
	}

	private JComboBox get_sourceEnvironments() {
		if (_sourceEnvironments == null) {
			try {
				_sourceEnvironments = new JComboBox();
				_sourceEnvironments.setName("_sourceEnvironments");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _sourceEnvironments;
	}

	private JComboBox get_targetEnvironments() {
		if (_targetEnvironments == null) {
			try {
				_targetEnvironments = new JComboBox();
				_targetEnvironments.setName("_targetEnvironments");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _targetEnvironments;
	}

	private JButton get_goButton() {
		if (_goButton == null) {
			try {
				_goButton = new JButton("Go");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _goButton;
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

	private JTextField get_packageName() {
		if (_packageName == null) {
			_packageName = new JTextField();
			_packageName.setName("_packageName");
			_packageName.setDocument(new WizardCustomDocument(
			        WizardCustomDocument.PROJECTNAME, 30, true));
		}
		return _packageName;
	}

//	private JLabel getenvLinkLabel() {
//		if (_envLinkLbl == null) {
//			try {
//				String envURL = ClientConfig.getInstance().getRCMHelpFileURL() 
//				        + "#ACEnvironmentSelection";
//				_envLinkLbl = new HyperLinkLabel("Environment Selection",
//				        _parent, envURL);
//			} catch (java.lang.Throwable Exc) {
//				handleException(Exc);
//			}
//		}
//		return _envLinkLbl;
//	}
//
//	private JLabel getfilterLinkLabel() {
//		if (_filterLinkLbl == null) {
//			try {
//				String filterURL = ClientConfig.getInstance().getRCMHelpFileURL() 
//				        + "#ACApplyFilterOptions";
//				_filterLinkLbl = new HyperLinkLabel("Filter Options", _parent,
//				        filterURL);
//			} catch (java.lang.Throwable Exc) {
//				handleException(Exc);
//			}
//		}
//		return _filterLinkLbl;
//	}
//
//	private JLabel getpackageLinkLabel() {
//		if (_packageLinkLbl == null) {
//			try {
//				String filterURL = ClientConfig.getInstance().getRCMHelpFileURL()  + "#ACPackageName";
//				_packageLinkLbl = new HyperLinkLabel("Package Name", _parent,
//				        filterURL);
//			} catch (java.lang.Throwable Exc) {
//				handleException(Exc);
//			}
//		}
//		return _packageLinkLbl;
//	}

	protected JPanel get_projectsList() {
		if (_projectsList == null)
			_projectsList = new ListChooser(532, 103);

		return _projectsList.getMainPanel();
	}

	protected JPanel get_packageList() {
		if (_packageList == null)
			_packageList = new ListChooser(532, 103);

		return _packageList.getMainPanel();
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {
		getScrollPane();
	}

	private JScrollPane getScrollPane() {
		if (_scrollPane == null) {
			if (_showSourceEnv)
				_scrollPane = PanelBuilderFactory.createScrollablePanel(
				        getClass().getResource(
				                "PackageFilterGUI_Promote.pls.txt"), initMap());
			else
				_scrollPane = PanelBuilderFactory.createScrollablePanel(
				        getClass().getResource(
				                "PackageFilterGUI_Changes.pls.txt"), initMap());
		}
		return _scrollPane;
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		//compMap.put("envSelLabel", getenvLinkLabel());
		compMap.put("srcEnvCombo", get_sourceEnvironments());
		compMap.put("tgtEnvCombo", get_targetEnvironments());
		//compMap.put("pkgNameLabel", getpackageLinkLabel());
		compMap.put("pkgNameText", get_packageName());
		//compMap.put("filterOptLabel", getfilterLinkLabel());
		compMap.put("packageList", get_packageList());
		compMap.put("projList", get_projectsList());
		compMap.put("commandPanel", getCommandPanel());
		return compMap;
	}

	private JPanel getCommandPanel() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("goButton", get_goButton());
		compMap.put("resetButton", get_resetButton());

		return new PanelBuilderFactory().create(
		        getClass().getResource("GoReset.pls.txt"), compMap).getPanel();
	}

	protected JComponent getPackageFilterPanel() {
		return _scrollPane;
	}

}
