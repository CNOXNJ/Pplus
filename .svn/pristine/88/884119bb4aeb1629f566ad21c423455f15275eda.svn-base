/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone.Trad;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.wizards.clone.ButtonsPanl;
import com.csc.fsg.life.pw.client.wizards.clone.FirstScreen;

/* Modifications: T0091, T0111 */

/**
 * Class TraditionalLifeClonePlan
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TraditionalLifeClonePlan // extends JPanel
        implements ItemListener {

	private JCheckBox _taxes = null;

	private JCheckBox _fees = null;

	private JCheckBox _newBusiness = null;

	private JCheckBox _noChanges = null;

	private JCheckBox _planFeature = null;

	private JCheckBox _riderBenifit = null;

	private JCheckBox _stateAvailability = null;

	private JCheckBox _modePremium = null;

	private JCheckBox _nonForfieture = null;

	private JPanel _tradLifePanel = null;

	private JPanel _categoriesPanel = null;

	private ArrayList<JPanel> panels;

	private FirstScreen _firstScreen = null;

	private ProductWizardApplet _applet = null;

	private TLC_Fees traditionalFees = null;

	private TLC_ModePremiumInf traditionalModePremium = null;

	private TLC_NewBusiness traditionalNewBusiness = null;

	private TLC_PlanFeature traditionalPlanFeature = null;

	private TLC_NonForfeiture traditionalNonForfeiture = null;

	private TLC_RiderBnf traditionalRiderBenifit = null;

	private TLC_Tax traditionalTax = null;

	private ButtonsPanl buttonsPanel = null;

	private JButton _next;

//	private JButton _finish;
//
//	private JButton _reset;
//
//	private JButton _back;

	public boolean isNoChanges = false;

	public boolean isStateAvailable = false;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor TraditionalLifeClonePlan
	 */

	public TraditionalLifeClonePlan() {

		super();
		initialize();

	}

	/**
	 * Constructor TraditionalLifeClonePlan
	 * 
	 * @param sc
	 * @param applet
	 */

	public TraditionalLifeClonePlan(FirstScreen sc, ProductWizardApplet applet) {

		super();
		initialize();
		_firstScreen = sc;
		_applet = applet;
		buttonsPanel = _firstScreen.getButtonsPanl();
		_next = buttonsPanel.getNextBtn();
//		_back = buttonsPanel.getBackBtn();
//		_finish = buttonsPanel.getFinishBtn();
//		_reset = buttonsPanel.getResetBtn();

	}

	private JCheckBox getTaxes() {

		if (_taxes == null) {
			try {
				_taxes = new JCheckBox("");
				_taxes.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _taxes;
	}

	private JCheckBox getFees() {

		if (_fees == null) {
			try {
				_fees = new JCheckBox("");
				_fees.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _fees;
	}

	private JCheckBox getModePremium() {

		if (_modePremium == null) {
			try {
				_modePremium = new JCheckBox("");
				_modePremium.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _modePremium;
	}

	private JCheckBox getNewBusiness() {

		if (_newBusiness == null) {
			try {
				_newBusiness = new JCheckBox("");
				_newBusiness.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _newBusiness;
	}

	private JCheckBox getNoChanges() {

		if (_noChanges == null) {
			try {
				_noChanges = new JCheckBox("");
				_noChanges.setEnabled(true);
				_noChanges.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _noChanges;
	}

	private JCheckBox getNonForfieture() {

		if (_nonForfieture == null) {
			try {
				_nonForfieture = new JCheckBox("");
				_nonForfieture.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _nonForfieture;
	}

	private JCheckBox getPlanFeature() {

		if (_planFeature == null) {
			try {
				_planFeature = new JCheckBox("");
				_planFeature.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _planFeature;
	}

	private JCheckBox getRiderBenifit() {

		if (_riderBenifit == null) {
			try {
				_riderBenifit = new JCheckBox("");
				_riderBenifit.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _riderBenifit;
	}

	private JCheckBox getStateAvailability() {

		if (_stateAvailability == null) {
			try {
				_stateAvailability = new JCheckBox("");
				_stateAvailability.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _stateAvailability;
	}

	private void handleException(java.lang.Throwable exception) {

		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			if (panels == null) {
				panels = new ArrayList<JPanel>();
			} else {
				_next.setEnabled(true);
			}
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("noChanges", getNoChanges());
		compMap.put("stateAvailability", getStateAvailability());
		compMap.put("loadChargesChk", getFees());
		compMap.put("planFeaturesChk", getPlanFeature());
		compMap.put("riderBenefitsChk", getRiderBenifit());
		compMap.put("modePremium", getModePremium());
		compMap.put("nonForfieture", getNonForfieture());
		compMap.put("taxesChk", getTaxes());
		compMap.put("newBusiness", getNewBusiness());
		return compMap;
	}

	public JPanel getMainPanel() {
		if (_tradLifePanel == null) {
			_tradLifePanel = PanelBuilderFactory
			        .createPanel(getClass().getResource(
			                "TraditionalLifeClonePlan.pls.txt"), initMap());
		}
		return _tradLifePanel;
	}

	public JPanel getCategoriesPanel() {
		_categoriesPanel = PanelBuilderFactory.createPanel(getClass()
		        .getResource("TraditionalCategoriesPanel.pls.txt"),
		        new HashMap<String, Object>());
		for (int i = 0; i < panels.size(); i++) {
			Object cc = PanelBuilderFactory.createCellConstraints(1, 2 * (i + 2));
			_categoriesPanel.add(panels.get(i), cc);
		}
		return _categoriesPanel;
	}

	/**
	 * Method itemStateChanged
	 * 
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) {

		if (e.getSource().equals(_noChanges)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				enableCheckOptions(false);
				isNoChanges = true;
				_next.setEnabled(true);
			} else {
				enableCheckOptions(true);
				isNoChanges = false;

				if (panels.size() == 0) {
					_next.setEnabled(false);
				}
			}
		} else if (e.getSource().equals(_fees)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				traditionalFees = new TLC_Fees(_applet);
				panels.add(traditionalFees);

			} else {
				panels.remove(traditionalFees);
				if (panels.size() == 0) {
					if (isStateAvailable) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_taxes)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				traditionalTax = new TLC_Tax(_applet);
				panels.add(traditionalTax);
			} else {
				panels.remove(traditionalTax);
				if (panels.size() == 0) {
					if (isStateAvailable) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_planFeature)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				traditionalPlanFeature = new TLC_PlanFeature(_applet);
				panels.add(traditionalPlanFeature);
			} else {
				panels.remove(traditionalPlanFeature);
				if (panels.size() == 0) {
					if (isStateAvailable) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_newBusiness)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				traditionalNewBusiness = new TLC_NewBusiness(_applet);
				panels.add(traditionalNewBusiness);
			} else {
				panels.remove(traditionalNewBusiness);
				if (panels.size() == 0) {
					if (isStateAvailable) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_riderBenifit)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				traditionalRiderBenifit = new TLC_RiderBnf(_applet);
				panels.add(traditionalRiderBenifit);
			} else {
				panels.remove(traditionalRiderBenifit);
				if (panels.size() == 0) {
					if (isStateAvailable) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_nonForfieture)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				traditionalNonForfeiture = new TLC_NonForfeiture(_applet);
				panels.add(traditionalNonForfeiture);
			} else {
				panels.remove(traditionalNonForfeiture);
				if (panels.size() == 0) {
					if (isStateAvailable) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_modePremium)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				traditionalModePremium = new TLC_ModePremiumInf(_applet);
				panels.add(traditionalModePremium);
			} else {
				panels.remove(traditionalModePremium);
				if (panels.size() == 0) {
					if (isStateAvailable) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_stateAvailability)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				isStateAvailable = true;
				_next.setEnabled(true);
			} else {
				isStateAvailable = false;
				if (panels.size() == 0) {
					_next.setEnabled(false);
				}
			}
		}
	}

	private void enableCheckOptions(boolean enable) {

		_nonForfieture.setEnabled(enable);
		_modePremium.setEnabled(enable);
		_newBusiness.setEnabled(enable);
		_planFeature.setEnabled(enable);
		_riderBenifit.setEnabled(enable);
		_stateAvailability.setEnabled(enable);
		_taxes.setEnabled(enable);
		_fees.setEnabled(enable);
	}

	public void resetAll() {

		getFees().setSelected(false);
		getModePremium().setSelected(false);
		getNewBusiness().setSelected(false);
		getNoChanges().setSelected(false);
		getNonForfieture().setSelected(false);
		getPlanFeature().setSelected(false);
		getRiderBenifit().setSelected(false);
		getStateAvailability().setSelected(false);
		getTaxes().setSelected(false);
	}

}
