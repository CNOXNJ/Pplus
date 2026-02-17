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
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.KeyStroke;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.action.ActionColorTheme;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.PlanClientDO;

/* Modifications: T0103, T0091 */

/**
 * Class PlanFilterGUI
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PlanFilterGUI {
	
	// refactor plan key.
	protected PlanClientDO planClientData = new PlanClientDO();
	/*
	protected JComboBox _companies = null;

	protected JComboBox _effDates = null;

	protected JComboBox _environments = null;

	protected JComboBox _lobs = null;

	protected JComboBox _plans = null;

	protected JComboBox _products = null;

	protected JComboBox _states = null;
	*/

	protected JComboBox _views = null;

	protected JLabel projectsLbl = null;

	protected JList projectsList = null;

	protected JScrollPane projectsScroll = null;

	protected JButton _openButton = null;

	protected JCheckBox _saveCBox = null;
	
	protected JCheckBox _orphanCBox = null;

	protected JPanel optionPanel = null;

	protected JPanel mainPanel = null;

	protected JScrollPane scrollPane = null;

	protected ProductWizardApplet _parent;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor PlanFilterGUI
	 * 
	 * @param parent
	 */

	public PlanFilterGUI(ProductWizardApplet parent) {
		super();
		_parent = parent;
		initialize();
	}

	private JComboBox get_views() {
		if (_views == null) {
			try {
				_views = new JComboBox();
				_views.setName("_views");
				// add hidden magic for bringing up color dialog
				_views.getInputMap().put(
				        KeyStroke.getKeyStroke("control shift C"), "myAction");
				_views.getActionMap().put("myAction",
				        new ActionColorTheme("Color...", _parent));
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _views;
	}

	// refactor plan key.
	/*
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

	private JComboBox get_effDates() {

		if (_effDates == null) {
			try {
				_effDates = new JComboBox();
				_effDates.setName("_effDates");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _effDates;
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

	private JComboBox get_lobs() {

		if (_lobs == null) {
			try {
				_lobs = new JComboBox();
				_lobs.setName("_lobs");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _lobs;
	}
	*/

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
	
	private JCheckBox get_orphansCheckBox() {
		if (_orphanCBox == null) {
			try {
				_orphanCBox = new JCheckBox("Show orphan subsets", false);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _orphanCBox;
	}

	// refactor plan key.
	/*
	private JComboBox get_plans() {

		if (_plans == null) {
			try {
				_plans = new JComboBox();
				_plans.setName("_plans");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _plans;
	}

	private JComboBox get_products() {

		if (_products == null) {
			try {
				_products = new JComboBox();
				_products.setName("_products");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _products;
	}

	private JComboBox get_states() {

		if (_states == null) {
			try {
				_states = new JComboBox();
				_states.setName("_states");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _states;
	}
	*/

	private JList getprojectsList() {

		if (projectsList == null) {
			try {
				projectsList = new JList();
				projectsList.setName("projectsList");
				projectsList.setModel(new DefaultListModel());
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return projectsList;
	}

	private JScrollPane getprojectsScroll() {
		if (projectsScroll == null) {
			try {
				projectsScroll = new JScrollPane(getprojectsList());
				projectsScroll.setName("projectsScroll");
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return projectsScroll;
	}

	private Map<String, Object> initMap() {
		// refactor plan key.
		Map<String, Object> compMap = planClientData.toHashMap("Combo");
		compMap.put("rulesCombo", get_views());
		compMap.put("projPane", getprojectsScroll());
		compMap.put("orphanCBox", get_orphansCheckBox());
		compMap.put("optionPanel", get_options());
		get_orphansCheckBox().setEnabled(false);
		return compMap;
		/*
		Map compMap = new HashMap();
		compMap.put("rulesCombo", get_views());
		compMap.put("envCombo", get_environments());
		compMap.put("compCombo", get_companies());
		if (!ClientConfig.getInstance().isCompDesigner()){
		compMap.put("prodCombo", get_products());
		compMap.put("planCombo", get_plans());
		compMap.put("issStCombo", get_states());
		compMap.put("lobCombo", get_lobs());
		compMap.put("effDateCombo", get_effDates());
		}
		compMap.put("projPane", getprojectsScroll());
		compMap.put("orphanCBox", get_orphansCheckBox());
		compMap.put("optionPanel", get_options());
		get_orphansCheckBox().setEnabled(false);
		return compMap;
		*/
	}

	private Map<String, Object> initOptionMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("saveCBox", get_saveCheckBox());
		compMap.put("goButton", get_openButton());

		return compMap;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {
		getScrollPane();
	}

	private JScrollPane getScrollPane() {
		String guiFile =  "PlanFilterGUI.pls.txt";
		if (ClientConfig.getInstance().isCompDesigner())
			guiFile =  "CDFilterGUI.pls.txt";
		if (scrollPane == null)
			scrollPane = PanelBuilderFactory.createScrollablePanel(getClass()
			        .getResource(guiFile), initMap());

		return scrollPane;
	}

	private JPanel get_options() {
		if (optionPanel == null) {
			optionPanel = PanelBuilderFactory.createPanelWithEmptyBorder(
			        getClass().getResource("PlanFilterGUI_Options.pls.txt"),
			        initOptionMap());
		}
		return optionPanel;
	}

	/**
	 * Method main
	 * 
	 * @param args
	 */

	public static void main(java.lang.String[] args) {
		return;
	}
}
