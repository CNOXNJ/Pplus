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
import com.csc.fsg.life.pw.client.wizards.clone.RiderButtonsPanel;

/* Modifications: T0091, T0111 */

/**
 * Class TraditionalRider
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TraditionalRider implements ItemListener {

	private JCheckBox _acceleratedBenifit = null;

	private JCheckBox _stateAvailability = null;

	private JCheckBox _deathBenifit = null;

	private JCheckBox _modePremium = null;

	private JCheckBox _newBusiness = null;

	private JCheckBox _guaranteedPurchage = null;

	private JCheckBox _noChanges = null;

	private JCheckBox _paidUpAdditions = null;

	private JCheckBox _planFeature = null;

	private JCheckBox _riderInformation = null;

	private JPanel _categoriesPanel = null;

	private JPanel _tradPanel;

	private ArrayList<JPanel> panels;

	private RiderButtonsPanel buttonsPanel = null;

	private ProductWizardApplet _applet = null;

	private TLR_AcceleratedBenifit traditionalAcceleratedBenifit = null;

	private TLR_ModePremium traditionalModePremium = null;

	private TLR_NewBusiness traditionalNewBusiness = null;

	private TLR_PlanFeature traditionalPlanFeature = null;

	private TLR_DeathBenefit traditionalDeathBenefit = null;

	private TLR_RiderInfo traditionalRiderInfo = null;

	private TLR_PaidAddition traditionalPaidAddition = null;

	private JButton _next;

//	private JButton _finish;
//
//	private JButton _reset;
//
//	private JButton _back;

	public boolean isNoChanges = false;

	public boolean isStateAvailable = false;

	public boolean isGPO = false;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor TraditionalRider
	 */

	public TraditionalRider() {

		super();
		initialize();
	}

	/**
	 * Constructor TraditionalRider
	 * 
	 * @param btnPanel
	 * @param applet
	 */

	public TraditionalRider(RiderButtonsPanel btnPanel,
			ProductWizardApplet applet) {

		super();
		buttonsPanel = btnPanel;
		_applet = applet;
		_next = buttonsPanel.getNextBtn();
//		_back = buttonsPanel.getBackBtn();
//		_finish = buttonsPanel.getFinishBtn();
//		_reset = buttonsPanel.getResetBtn();
		initialize();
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

	private JCheckBox getDeathBenifit() {

		if (_deathBenifit == null) {
			try {
				_deathBenifit = new JCheckBox();
				_deathBenifit.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _deathBenifit;
	}

	private JCheckBox getModePremium() {

		if (_modePremium == null) {
			try {
				_modePremium = new JCheckBox();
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
				_newBusiness = new JCheckBox();
				_newBusiness.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _newBusiness;
	}

	private JCheckBox getGuaranteedPurchage() {

		if (_guaranteedPurchage == null) {
			try {
				_guaranteedPurchage = new JCheckBox();
				_guaranteedPurchage.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _guaranteedPurchage;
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

	private JCheckBox getPaidUpAdditions() {

		if (_paidUpAdditions == null) {
			try {
				_paidUpAdditions = new JCheckBox();
				_paidUpAdditions.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _paidUpAdditions;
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

	private JCheckBox getRiderInformation() {

		if (_riderInformation == null) {
			try {
				_riderInformation = new JCheckBox();
				_riderInformation.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _riderInformation;
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("noChanges", getNoChanges());
		compMap.put("riderFeature", getPlanFeature());
		compMap.put("riderInformation", getRiderInformation());
		compMap.put("modePremInfo", getModePremium());
		compMap.put("deathBenefit", getDeathBenifit());
		compMap.put("paidUpAddRider", getPaidUpAdditions());
		compMap.put("accBenefitRider", getAcceleratedBenifit());
		compMap.put("newBusiness", getNewBusiness());
		compMap.put("stateChkBox", getStateAvailability());
		compMap.put("gpoChkBox", getGuaranteedPurchage());
		return compMap;
	}

	public JPanel getMainPanel() {
		if (_tradPanel == null) {
			_tradPanel = PanelBuilderFactory.createPanel(getClass()
					.getResource("TraditionalRider.pls.txt"), initMap());
		}
		return _tradPanel;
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
				_next.setEnabled(true);
				traditionalAcceleratedBenifit = new TLR_AcceleratedBenifit(
						_applet);
				panels.add(traditionalAcceleratedBenifit);
			} else {
				panels.remove(traditionalAcceleratedBenifit);
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_deathBenifit)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				traditionalDeathBenefit = new TLR_DeathBenefit(_applet);
				panels.add(traditionalDeathBenefit);
			} else {
				panels.remove(traditionalDeathBenefit);
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_planFeature)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				traditionalPlanFeature = new TLR_PlanFeature(_applet);
				panels.add(traditionalPlanFeature);
			} else {
				panels.remove(traditionalPlanFeature);
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_newBusiness)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				traditionalNewBusiness = new TLR_NewBusiness(_applet);
				panels.add(traditionalNewBusiness);
			} else {
				panels.remove(traditionalNewBusiness);
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_paidUpAdditions)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				traditionalPaidAddition = new TLR_PaidAddition(_applet);
				panels.add(traditionalPaidAddition);
			} else {
				panels.remove(traditionalPaidAddition);
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_guaranteedPurchage)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				isGPO = true;
				_next.setEnabled(true);
			} else {
				isGPO = false;
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_modePremium)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				traditionalModePremium = new TLR_ModePremium(_applet);
				panels.add(traditionalModePremium);
			} else {
				panels.remove(traditionalModePremium);
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO) {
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
					if (isStateAvailable || isGPO) {
						_next.setEnabled(true);
					} else {
						_next.setEnabled(false);
					}
				}
			}
		} else if (e.getSource().equals(_riderInformation)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				traditionalRiderInfo = new TLR_RiderInfo(_applet);
				panels.add(traditionalRiderInfo);
			} else {
				panels.remove(traditionalRiderInfo);
				if (panels.size() == 0) {
					if (isStateAvailable || isGPO) {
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
		_guaranteedPurchage.setEnabled(enable);
		_modePremium.setEnabled(enable);
		_newBusiness.setEnabled(enable);
		_planFeature.setEnabled(enable);
		_paidUpAdditions.setEnabled(enable);
		_stateAvailability.setEnabled(enable);
		_riderInformation.setEnabled(enable);
		_deathBenifit.setEnabled(enable);
	}

	/**
	 * Method getCategoriesPanel
	 * 
	 * @return
	 */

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
		getModePremium().setSelected(false);
		getNewBusiness().setSelected(false);
		getNoChanges().setSelected(false);
		getPaidUpAdditions().setSelected(false);
		getPlanFeature().setSelected(false);
		getDeathBenifit().setSelected(false);
		getStateAvailability().setSelected(false);
		getGuaranteedPurchage().setSelected(false);
		getRiderInformation().setSelected(false);
	}

}
