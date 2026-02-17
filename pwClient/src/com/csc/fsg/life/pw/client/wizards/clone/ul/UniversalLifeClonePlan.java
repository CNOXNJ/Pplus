/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone.ul;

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
 * Class UniversalLifeClonePlan
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class UniversalLifeClonePlan implements ItemListener {
	private JCheckBox _compliance = null;

	private JCheckBox _costInsr = null;

	private JCheckBox _fees = null;

	private JCheckBox _funds = null;

	private JCheckBox _newBusiness = null;

	private JCheckBox _noChanges = null;

	private JCheckBox _planFeature = null;

	private JCheckBox _reserveProjection = null;

	private JCheckBox _riderBenifit = null;

	private JCheckBox _stateAvailability = null;

	private JCheckBox _targetProcessing = null;

	private JPanel _categoriesPanel = null;

	private ArrayList<JPanel> panels;

	private ProductWizardApplet _applet = null;

	private FirstScreen _firstScreen = null;

	private ButtonsPanl buttonsPanel = null;

	private JButton _next;

//	private JButton _finish;
//
//	private JButton _reset;
//
//	private JButton _back;

	private JPanel _universalLifePanel = null;

	private ULC_Compliance universalCompliance = null;

	private ULC_Fees universalFees = null;

	private ULC_Funds universalFunds = null;

	private ULC_NewBusiness universalNewBusiness = null;

	private ULC_PlanFeature universalPlanFeature = null;

	private ULC_ResrProjections universalReserves = null;

	private ULC_RiderBnf universalRiderBenifit = null;

	private ULC_TargetProc universalTarget = null;

	private ULC_CostOfInsurance universalCOI = null;

	public boolean isNoChanges = false;

	public boolean isStateAvailable = false;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor UniversalLifeClonePlan
	 */

	public UniversalLifeClonePlan() {

		super();
		initialize();
	}

	/**
	 * Constructor UniversalLifeClonePlan
	 * 
	 * @param sc
	 * @param applet
	 */

	public UniversalLifeClonePlan(FirstScreen sc, ProductWizardApplet applet) {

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

	private JCheckBox getCompliance() {

		if (_compliance == null) {
			try {
				_compliance = new JCheckBox();
				_compliance.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _compliance;
	}

	private JCheckBox getCostInsr() {

		if (_costInsr == null) {
			try {
				_costInsr = new JCheckBox();
				_costInsr.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _costInsr;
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

	private JCheckBox getReserveProjection() {

		if (_reserveProjection == null) {
			try {
				_reserveProjection = new JCheckBox();
				_reserveProjection.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _reserveProjection;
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

	private JCheckBox getTargetProcessing() {

		if (_targetProcessing == null) {
			try {
				_targetProcessing = new JCheckBox();
				_targetProcessing.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _targetProcessing;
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
		compMap.put("fundsChk", getFunds());
		compMap.put("loadChargesChk", getFees());
		compMap.put("planFeaturesChk", getPlanFeature());
		compMap.put("riderBenefitsChk", getRiderBenifit());
		compMap.put("costOfInsuranceChk", getCostInsr());
		compMap.put("targetProcessingChk", getTargetProcessing());
		compMap.put("tamraChk", getCompliance());
		compMap.put("newBusiness", getNewBusiness());
		compMap.put("projectionChk", getReserveProjection());

		return compMap;
	}

	public JPanel getMainPanel() {
		if (_universalLifePanel == null) {
			_universalLifePanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("UniversalLifeClonePlan.pls.txt"), initMap());
		}
		return _universalLifePanel;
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
		} else if (e.getSource().equals(_compliance)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				universalCompliance = new ULC_Compliance(_applet);
				panels.add(universalCompliance);

			} else {
				panels.remove(universalCompliance);
				if (panels.size() == 0) {
					if (isStateAvailable) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}

			}
		} else if (e.getSource().equals(_costInsr)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				universalCOI = new ULC_CostOfInsurance(_applet);
				panels.add(universalCOI);

			} else {
				panels.remove(universalCOI);
				if (panels.size() == 0) {
					if (isStateAvailable) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}

			}
		} else if (e.getSource().equals(_fees)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				universalFees = new ULC_Fees(_applet);
				panels.add(universalFees);
			} else {
				panels.remove(universalFees);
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
				universalFunds = new ULC_Funds(_applet);
				panels.add(universalFunds);
			} else {
				panels.remove(universalFunds);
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
		} else if (e.getSource().equals(_planFeature)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				universalPlanFeature = new ULC_PlanFeature(_applet);
				panels.add(universalPlanFeature);
			} else {
				panels.remove(universalPlanFeature);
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
				universalNewBusiness = new ULC_NewBusiness(_applet);
				panels.add(universalNewBusiness);
			} else {
				panels.remove(universalNewBusiness);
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
				universalRiderBenifit = new ULC_RiderBnf(_applet);
				panels.add(universalRiderBenifit);
			} else {
				panels.remove(universalRiderBenifit);
				if (panels.size() == 0) {
					if (isStateAvailable) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}

			}
		} else if (e.getSource().equals(_reserveProjection)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				universalReserves = new ULC_ResrProjections(_applet);
				panels.add(universalReserves);
			} else {
				if (panels.size() == 0) {
					if (isStateAvailable) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
				panels.remove(universalReserves);
			}
		} else if (e.getSource().equals(_targetProcessing)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				universalTarget = new ULC_TargetProc(_applet);
				panels.add(universalTarget);
			} else {
				if (panels.size() == 0) {
					if (isStateAvailable) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
				panels.remove(universalTarget);
			}
		}
	}

	private void enableCheckOptions(boolean enable) {

		_reserveProjection.setEnabled(enable);
		_newBusiness.setEnabled(enable);
		_planFeature.setEnabled(enable);
		_riderBenifit.setEnabled(enable);
		_stateAvailability.setEnabled(enable);
		_fees.setEnabled(enable);
		_funds.setEnabled(enable);
		_compliance.setEnabled(enable);
		_costInsr.setEnabled(enable);
		_targetProcessing.setEnabled(enable);
	}

	/**
	 * Method getCategoriesPanel
	 * 
	 * @return
	 */

	public JPanel getCategoriesPanel() {

		_categoriesPanel = PanelBuilderFactory
		        .createPanel(getClass().getResource(
		                "UniversalCategoriesPanel.pls.txt"), new HashMap<String, Object>());
		for (int i = 0; i < panels.size(); i++) {
			Object cc = PanelBuilderFactory.createCellConstraints(1, 2 * (i + 2));
			_categoriesPanel.add(panels.get(i), cc);
		}
		return _categoriesPanel;
	}

	/**
	 * Method resetAll
	 */

	public void resetAll() {

		getReserveProjection().setSelected(false);
		getNewBusiness().setSelected(false);
		getFunds().setSelected(false);
		getFees().setSelected(false);
		getNoChanges().setSelected(false);
		getPlanFeature().setSelected(false);
		getRiderBenifit().setSelected(false);
		getStateAvailability().setSelected(false);
		getCompliance().setSelected(false);
		getCostInsr().setSelected(false);
		getTargetProcessing().setSelected(false);

	}
}
