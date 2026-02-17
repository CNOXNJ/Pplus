/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone.annuity;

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
 * Class AnnuityClonePlan
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AnnuityClonePlan implements ItemListener {

	private JCheckBox _reservesProjections = null;

	private JCheckBox _newBusiness = null;

	private JCheckBox _noChanges = null;

	private JCheckBox _planFeature = null;

	private JCheckBox _riderBenifit = null;

	private JCheckBox _stateAvailability = null;

	private JCheckBox _taxes = null;

	private JCheckBox _fees = null;

	private JCheckBox _funds = null;

	private JPanel _categoriesPanel = null;

	private JPanel _annuityPanel;

	private AC_Fees annuityFees = null;

	private AC_Funds annuityFunds = null;

	private AC_NewBusiness annuityNewBusiness = null;

	private AC_PlanFeature annuityPlanFeature = null;

	private AC_Reserves annuityReserves = null;

	private AC_RiderBnf annuityRiderBenifit = null;

	private AC_Tax annuityTax = null;

	private ArrayList<JPanel> panels;

	private FirstScreen _firstScreen = null;

	private ButtonsPanl buttonsPanel = null;

	private JButton _next;

//	private JButton _finish;
//
//	private JButton _reset;
//
//	private JButton _back;

	public boolean isNoChanges = false;

	public boolean isStateAvailable = false;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor AnnuityClonePlan
	 * 
	 * @param sc
	 * @param applet
	 */

	public AnnuityClonePlan(FirstScreen sc, ProductWizardApplet applet) {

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

	/**
	 * Constructor AnnuityClonePlan
	 */

	public AnnuityClonePlan() {

		super();
		initialize();

	}

	private JCheckBox getFees() {

		if (_fees == null) {
			try {
				_fees = new JCheckBox();
				_fees.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _fees;
	}

	private JCheckBox getFunds() {

		if (_funds == null) {
			try {
				_funds = new JCheckBox();
				_funds.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _funds;
	}

	private JCheckBox getNewBusiness() {

		if (_newBusiness == null) {
			try {
				_newBusiness = new JCheckBox();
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
				_noChanges = new JCheckBox();
				_noChanges.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _noChanges;
	}

	private JCheckBox getPlanFeature() {

		if (_planFeature == null) {
			try {
				_planFeature = new JCheckBox();
				_planFeature.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _planFeature;
	}

	private JCheckBox getReservesProjections() {

		if (_reservesProjections == null) {
			try {
				_reservesProjections = new JCheckBox();
				_reservesProjections.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _reservesProjections;
	}

	private JCheckBox getRiderBenifit() {

		if (_riderBenifit == null) {
			try {
				_riderBenifit = new JCheckBox();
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
				_stateAvailability = new JCheckBox();
				_stateAvailability.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _stateAvailability;
	}

	private JCheckBox getTaxes() {

		if (_taxes == null) {
			try {
				_taxes = new JCheckBox();
				_taxes.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _taxes;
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
				annuityFees = new AC_Fees(_applet);
				panels.add(annuityFees);
			} else {
				panels.remove(annuityFees);
				if (panels.size() == 0) {
					if (isStateAvailable) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_funds)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				annuityFunds = new AC_Funds(_applet);
				panels.add(annuityFunds);
			} else {
				panels.remove(annuityFunds);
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
		} else if (e.getSource().equals(_taxes)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				annuityTax = new AC_Tax(_applet);
				panels.add(annuityTax);
			} else {
				panels.remove(annuityTax);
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
				annuityPlanFeature = new AC_PlanFeature(_applet);
				panels.add(annuityPlanFeature);
			} else {
				panels.remove(annuityPlanFeature);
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
				annuityNewBusiness = new AC_NewBusiness(_applet);
				panels.add(annuityNewBusiness);
			} else {
				panels.remove(annuityNewBusiness);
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
				annuityRiderBenifit = new AC_RiderBnf(_applet);
				panels.add(annuityRiderBenifit);
			} else {
				panels.remove(annuityRiderBenifit);
				if (panels.size() == 0) {
					if (isStateAvailable) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_reservesProjections)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				annuityReserves = new AC_Reserves(_applet);
				panels.add(annuityReserves);
			} else {
				panels.remove(annuityReserves);
				if (panels.size() == 0) {
					if (isStateAvailable) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		}
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("noChanges", getNoChanges());
		compMap.put("stateAvailability", getStateAvailability());
		compMap.put("fundsChk", getFunds());
		compMap.put("loadChargesChk", getFees());
		compMap.put("planFeaturesChk", getPlanFeature());
		compMap.put("riderBenefitsChk", getRiderBenifit());
		compMap.put("taxesChkBox", getTaxes());
		compMap.put("newBusiness", getNewBusiness());
		compMap.put("stateChkBox", getStateAvailability());
		compMap.put("projectionChk", getReservesProjections());
		return compMap;
	}

	public JPanel getMainPanel() {
		if (_annuityPanel == null) {
			_annuityPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("AnnuityClonePlan.pls.txt"), initMap());
		}
		return _annuityPanel;
	}

	private void enableCheckOptions(boolean enable) {

		_reservesProjections.setEnabled(enable);
		_newBusiness.setEnabled(enable);
		_planFeature.setEnabled(enable);
		_riderBenifit.setEnabled(enable);
		_stateAvailability.setEnabled(enable);
		_taxes.setEnabled(enable);
		_fees.setEnabled(enable);
		_funds.setEnabled(enable);
	}

	/**
	 * Method getCategoriesPanel
	 * 
	 * @return
	 */

	public JPanel getCategoriesPanel() {
		_categoriesPanel = PanelBuilderFactory.createPanel(getClass()
		        .getResource("AnnuityCategoriesPanel.pls.txt"), new HashMap<String, Object>());
		for (int i = 0; i < panels.size(); i++) {
			Object cc = PanelBuilderFactory.createCellConstraints(1, 2 * (i + 2));
			_categoriesPanel.add(panels.get(i), cc);
		}
		return _categoriesPanel;
	}

	/**
	 * Method getPanels
	 * 
	 * @return
	 */

	public ArrayList<JPanel> getPanels() {
		return panels;
	}

	/**
	 * Method resetAll
	 */

	public void resetAll() {

		getReservesProjections().setSelected(false);
		getNewBusiness().setSelected(false);
		getFunds().setSelected(false);
		getFees().setSelected(false);
		getNoChanges().setSelected(false);
		getPlanFeature().setSelected(false);
		getRiderBenifit().setSelected(false);
		getStateAvailability().setSelected(false);
		getTaxes().setSelected(false);
	}

	/**
	 * Method main
	 * 
	 * @param args
	 */

}
