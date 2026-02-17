/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi.brcc;

import java.util.HashMap;
import java.util.Map;
import javax.swing.JCheckBox;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.PlanClientDO;

/* Modifications: T0103, T0091, ENH961 */

/**
 * Class CntyCheckMainGUI
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CntyCheckMainGUI {

	// refactor plan key.
	protected PlanClientDO planClientData = null;
	/*
	protected JComboBox _environments = null;
	protected JComboBox _companies = null;
	protected JComboBox _products = null;
	protected JComboBox _plans = null;
	protected JComboBox _states = null;
	protected JComboBox _lobs = null;
	protected JComboBox _effDates = null;
	*/

	protected JButton _nextButton = null;

	protected JPanel _brccPanel = null;

	protected JScrollPane _scrollPane = null;

	protected ProductWizardApplet _parent;
	
	public JCheckBox saveCBox = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor CntyCheckMainGUI
	 * 
	 * @param parent
	 */

	public CntyCheckMainGUI(ProductWizardApplet parent) {
		super();
		_parent = parent;
		planClientData = new PlanClientDO();
		initialize();
	}

	// refactor plan key.
	/*
	protected JComboBox get_companies() {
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
	protected JComboBox get_effDates() {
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
	protected JComboBox get_lobs() {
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

	/**
	 * Method get_nextButton
	 * 
	 * @return
	 */

	public JButton get_nextButton() {
		if (_nextButton == null) {
			try {
				_nextButton = new JButton("Next");
				_nextButton.setName("_nextButton");
				_nextButton.setEnabled(false);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return _nextButton;
	}

	// SPR 2395

	/**
	 * Method get_cancelButton
	 * 
	 * @return
	 */


	// refactor plan key.
	/*
	protected JComboBox get_plans() {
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
	protected JComboBox get_products() {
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
	protected JComboBox get_states() {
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

	/**
	 * Method getMainPanel
	 * 
	 * @return
	 */

	protected JPanel getMainPanel() {
		if (_brccPanel == null)
			_brccPanel = new JPanel();
		return _brccPanel;
	}

	public JPanel getSelectionPanel() {
		return PanelBuilderFactory.createPanelWithEmptyBorder(getClass()
		        .getResource("CntyCheckMainGUI_Selection.pls.txt"),
		        initSelectionMap());
	}

	private JPanel getCommandPanel() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("nextButton", get_nextButton());

		return new PanelBuilderFactory().create(
		        getClass().getResource("Next.pls.txt"), compMap)
		        .getPanel();
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {
		getScrollPane();
	}

	protected Map<String, Object> initSelectionMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.putAll(planClientData.toHashMap("Combo"));
		compMap.put("saveCBox" , get_saveCheckBox());
		return compMap;		
		// refactor plan key.
		//return planClientData.toHashMap("Combo");
		/*
		Map compMap = new HashMap();

		compMap.put("envCombo", get_environments());
		compMap.put("compCombo", get_companies());
		compMap.put("prodCombo", get_products());
		compMap.put("planCombo", get_plans());
		compMap.put("issStCombo", get_states());
		compMap.put("lobCombo", get_lobs());
		compMap.put("effDateCombo", get_effDates());

		return compMap;
		*/
	}

	protected Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("selectionPanel", getSelectionPanel());
		compMap.put("productPanel", getMainPanel());
		compMap.put("commandPanel", getCommandPanel());

		return compMap;
	}

	/**
	 * Method getScrollPane
	 * 
	 * @return
	 */

	private JScrollPane getScrollPane() {
		if (_scrollPane == null)
			_scrollPane = PanelBuilderFactory.createScrollablePanel(getClass()
			        .getResource("CntyCheckMainGUI.pls.txt"), initMap());

		return _scrollPane;
	}

	public JComponent getComponent() {
		return getScrollPane();
	}
	
	protected JCheckBox get_saveCheckBox() {
		if (saveCBox == null) {
			try {
				saveCBox = new JCheckBox("Remember my selections", true);
			} catch (java.lang.Throwable Exc) {
				handleException(Exc);
			}
		}
		return saveCBox;
	}
}
