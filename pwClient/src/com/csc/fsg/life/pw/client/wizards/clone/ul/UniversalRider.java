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
import com.csc.fsg.life.pw.client.wizards.clone.RiderButtonsPanel;

/* Modifications: T0091, T0111 */

/**
 * Class UniversalRider
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class UniversalRider implements ItemListener {

	private JCheckBox _compliance = null;

	private JCheckBox _costOfLiving = null;

	private JCheckBox _acceleratedBenifit = null;

	private JCheckBox _costOfInsurance = null;

	private JCheckBox _deathBenefit = null;

	private JCheckBox _guaranteedPurchase = null;

	private JCheckBox _newBusiness = null;

	private JCheckBox _noChanges = null;

	private JCheckBox _projections = null;

	private JCheckBox _planFeature = null;

	private JCheckBox _stateAvailability = null;

	private JCheckBox _targetProcessing = null;

	private ArrayList<JPanel> panels;

	private RiderButtonsPanel buttonsPanel = null;

	private JButton _next;

//	private JButton _finish;
//
//	private JButton _reset;
//
//	private JButton _back;

	private ULR_COI universalCOI = null;

	private ULR_Compliance universalCompliance = null;

	private ULR_NewBusiness universalNewBusiness = null;

	private ULR_PlanFeature universalPlanFeature = null;

	private ULR_DeathBenefit universalDeathBenefit = null;

	private ULR_ProjectionInfo universalProjection = null;

	private ULR_TargetProcessing universalProcessing = null;

	private JPanel _categoriesPanel = null;

	public boolean isNoChanges = false;

	public boolean isStateAvailable = false;

	public boolean isGPO = false;

	public boolean isCOLA = false;

	public boolean isAcceleratedBRP = false;

	private ProductWizardApplet _applet = null;

	private JPanel _ulPanel;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor UniversalRider
	 */

	public UniversalRider() {

		super();
		initialize();
	}

	/**
	 * Constructor UniversalRider
	 * 
	 * @param btnPanel
	 * @param applet
	 */

	public UniversalRider(RiderButtonsPanel btnPanel, ProductWizardApplet applet) {

		super();
		buttonsPanel = btnPanel;
		_applet = applet;
		_next = buttonsPanel.getNextBtn();
//		_back = buttonsPanel.getBackBtn();
//		_finish = buttonsPanel.getFinishBtn();
//		_reset = buttonsPanel.getResetBtn();
		initialize();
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

	private JCheckBox getCostOfLiving() {

		if (_costOfLiving == null) {
			try {
				_costOfLiving = new JCheckBox();
				_costOfLiving.addItemListener(this);

			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _costOfLiving;
	}

	private JCheckBox getAcceleratedBenifit() {

		if (_acceleratedBenifit == null) {
			try {
				_acceleratedBenifit = new JCheckBox();
				_acceleratedBenifit.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _acceleratedBenifit;
	}

	private JCheckBox getCostOfInsurance() {

		if (_costOfInsurance == null) {
			try {
				_costOfInsurance = new JCheckBox();
				_costOfInsurance.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _costOfInsurance;
	}

	private JCheckBox getDeathBenefit() {

		if (_deathBenefit == null) {
			try {
				_deathBenefit = new JCheckBox();
				_deathBenefit.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _deathBenefit;
	}

	private JCheckBox getGuaranteedPurchase() {

		if (_guaranteedPurchase == null) {
			try {
				_guaranteedPurchase = new JCheckBox();
				_guaranteedPurchase.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _guaranteedPurchase;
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

	private JCheckBox getProjections() {

		if (_projections == null) {
			try {
				_projections = new JCheckBox();
				_projections.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _projections;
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

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("noChanges", getNoChanges());
		compMap.put("riderFeature", getPlanFeature());
		compMap.put("insuranceCost", getCostOfInsurance());
		compMap.put("trgtProcessing", getTargetProcessing());
		compMap.put("deathBenefit", getDeathBenefit());
		compMap.put("tamraChk", getCompliance());
		compMap.put("newBusiness", getNewBusiness());
		compMap.put("projections", getProjections());
		compMap.put("stateChkBox", getStateAvailability());
		compMap.put("gpoChkBox", getGuaranteedPurchase());
		compMap.put("colaChkBox", getCostOfLiving());
		compMap.put("abRiderChkBox", getAcceleratedBenifit());
		return compMap;
	}

	public JPanel getMainPanel() {
		if (_ulPanel == null) {
			_ulPanel = PanelBuilderFactory.createPanel(getClass().getResource(
					"UniversalRider.pls.txt"), initMap());
		}
		return _ulPanel;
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
		} else if (e.getSource().equals(_acceleratedBenifit)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				isAcceleratedBRP = true;
				_next.setEnabled(true);
			} else {
				isAcceleratedBRP = false;
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO || isAcceleratedBRP || isCOLA) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_deathBenefit)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				universalDeathBenefit = new ULR_DeathBenefit(_applet);
				panels.add(universalDeathBenefit);
			} else {
				panels.remove(universalDeathBenefit);
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO || isAcceleratedBRP || isCOLA) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_planFeature)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				universalPlanFeature = new ULR_PlanFeature(_applet);
				panels.add(universalPlanFeature);
			} else {
				panels.remove(universalPlanFeature);
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO || isAcceleratedBRP || isCOLA) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_newBusiness)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				universalNewBusiness = new ULR_NewBusiness(_applet);
				panels.add(universalNewBusiness);
			} else {
				panels.remove(universalNewBusiness);
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO || isAcceleratedBRP || isCOLA) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_targetProcessing)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				universalProcessing = new ULR_TargetProcessing(_applet);
				panels.add(universalProcessing);
			} else {
				panels.remove(universalProcessing);
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO || isAcceleratedBRP || isCOLA) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_guaranteedPurchase)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				isGPO = true;
				_next.setEnabled(true);
			} else {
				isGPO = false;
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO || isAcceleratedBRP || isCOLA) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_projections)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				universalProjection = new ULR_ProjectionInfo(_applet);
				panels.add(universalProjection);
			} else {
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO || isAcceleratedBRP || isCOLA) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
				panels.remove(universalProjection);
			}
		} else if (e.getSource().equals(_stateAvailability)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				isStateAvailable = true;
				_next.setEnabled(true);
			} else {
				isStateAvailable = false;
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO || isAcceleratedBRP || isCOLA) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_costOfInsurance)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {

				_next.setEnabled(true);
				universalCOI = new ULR_COI(_applet);
				panels.add(universalCOI);
			} else {
				panels.remove(universalCOI);
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO || isAcceleratedBRP || isCOLA) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_costOfLiving)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				isCOLA = true;
				_next.setEnabled(true);
			} else {
				isCOLA = false;
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO || isAcceleratedBRP || isCOLA) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_compliance)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				universalCompliance = new ULR_Compliance(_applet);
				panels.add(universalCompliance);
			} else {
				panels.remove(universalCompliance);
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO || isAcceleratedBRP || isCOLA) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		}
	}

	private void enableCheckOptions(boolean enable) {

		_acceleratedBenifit.setEnabled(enable);
		_guaranteedPurchase.setEnabled(enable);
		_projections.setEnabled(enable);
		_newBusiness.setEnabled(enable);
		_planFeature.setEnabled(enable);
		_targetProcessing.setEnabled(enable);
		_stateAvailability.setEnabled(enable);
		_deathBenefit.setEnabled(enable);
		_costOfInsurance.setEnabled(enable);
		_costOfLiving.setEnabled(enable);
		_compliance.setEnabled(enable);
	}

	public JPanel getCategoriesPanel() {

		_categoriesPanel = PanelBuilderFactory.createPanel(getClass()
				.getResource("RiderCategoriesPanel.pls.txt"), new HashMap<String, Object>());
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

		getAcceleratedBenifit().setSelected(false);
		getNewBusiness().setSelected(false);
		getNoChanges().setSelected(false);
		getPlanFeature().setSelected(false);
		getDeathBenefit().setSelected(false);
		getStateAvailability().setSelected(false);
		getGuaranteedPurchase().setSelected(false);
		getCompliance().setSelected(false);
		getCostOfInsurance().setSelected(false);
		getCostOfLiving().setSelected(false);
		getProjections().setSelected(false);
		getTargetProcessing().setSelected(false);
	}

}
