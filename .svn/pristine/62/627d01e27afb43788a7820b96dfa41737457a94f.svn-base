/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone.payout;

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
import com.csc.fsg.life.pw.client.wizards.clone.payout.PAY_Fees;
import com.csc.fsg.life.pw.client.wizards.clone.payout.PAY_Funds;
import com.csc.fsg.life.pw.client.wizards.clone.payout.PAY_PlanFeature;
import com.csc.fsg.life.pw.client.wizards.clone.payout.PAY_Reserves;
import com.csc.fsg.life.pw.client.wizards.clone.payout.PAY_Tax;
import com.csc.fsg.life.pw.client.wizards.clone.IWizardOptionalPanel;

/* Modifications: T0091, T0111, WMABASEIXI-4681  */

/**
 * Class PayoutClonePlan
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PayoutClonePlan implements ItemListener {

	//private JCheckBox _reservesProjections = null;

	private JCheckBox _noChanges = null;

	private JCheckBox _stateAvailability = null;

	private JCheckBox _planFeature = null;

	private JCheckBox _taxes = null;

	private JCheckBox _fees = null;

	private JCheckBox _funds = null;

	private JCheckBox _payout = null;

	private JCheckBox _rates = null;

	private JPanel _categoriesPanel = null;

	private JPanel _payoutPanel;

	private PAY_Fees payoutFees = null;

	private PAY_Funds payoutFunds = null;

	private PAY_PlanFeature payoutPlanFeature = null;

	//private PAY_Reserves payoutReserves = null;

	private PAY_Tax payoutTax = null;

	private PAY_Payout payoutPayout = null;

	private PAY_Rates payoutRates = null;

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
	 * Constructor PayoutClonePlan
	 * 
	 * @param sc
	 * @param applet
	 */

	public PayoutClonePlan(FirstScreen sc, ProductWizardApplet applet) {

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
	 * Constructor PayoutClonePlan
	 */

	public PayoutClonePlan() {

		super();
		initialize();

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

//	private JCheckBox getReservesProjections() {
//
//		if (_reservesProjections == null) {
//			try {
//				_reservesProjections = new JCheckBox();
//				_reservesProjections.addItemListener(this);
//			} catch (java.lang.Throwable ivjExc) {
//				handleException(ivjExc);
//			}
//		}
//		return _reservesProjections;
//	}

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

	private JCheckBox getPayout() {

		if (_payout == null) {
			try {
				_payout = new JCheckBox();
				_payout.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _payout;
	}

	private JCheckBox getRates() {

		if (_rates == null) {
			try {
				_rates = new JCheckBox();
				_rates.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _rates;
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
		} else if (e.getSource().equals(_fees)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				payoutFees = new PAY_Fees(_applet);
				addPanel(payoutFees);
			} else {
				removePanel(payoutFees);
			}
		} else if (e.getSource().equals(_funds)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				payoutFunds = new PAY_Funds(_applet);
				addPanel(payoutFunds);
			} else {
				removePanel(payoutFunds);
			}
		} else if (e.getSource().equals(_taxes)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				payoutTax = new PAY_Tax(_applet);
				addPanel(payoutTax);
			} else {
				removePanel(payoutTax);
			}
		} else if (e.getSource().equals(_payout)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				payoutPayout = new PAY_Payout(_applet);
				addPanel(payoutPayout);
			} else {
				removePanel(payoutPayout);
			}
		} else if (e.getSource().equals(_rates)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				payoutRates = new PAY_Rates(_applet);
				addPanel(payoutRates);
			} else {
				removePanel(payoutRates);
			}
		} else if (e.getSource().equals(_planFeature)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				_next.setEnabled(true);
				payoutPlanFeature = new PAY_PlanFeature(_applet);
				addPanel(payoutPlanFeature);
			} else {
				removePanel(payoutPlanFeature);
			}
		} 
//		else if (e.getSource().equals(_reservesProjections)) {
//			if (e.getStateChange() == ItemEvent.SELECTED) {
//				_next.setEnabled(true);
//				payoutReserves = new PAY_Reserves(_applet);
//				addPanel(payoutReserves);
//			} else {
//				removePanel(payoutReserves);
//			}
//		}
	}

	private void addPanel(JPanel panel) {
		panels.add(panel);
	}

	private void removePanel(JPanel panel) {
		panels.remove(panel);
		if (panels.size() == 0) {
			if (isStateAvailable) {
				_next.setEnabled(true);
			} else {
				_next.setEnabled(false);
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
		compMap.put("taxesChk", getTaxes());
		compMap.put("payoutChk", getPayout());
		compMap.put("ratesChk", getRates());
//		compMap.put("projectionChk", getReservesProjections());
		return compMap;
	}

	public JPanel getMainPanel() {
		if (_payoutPanel == null) {
			_payoutPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("PayoutClonePlan.pls.txt"), initMap());
		}
		return _payoutPanel;
	}

	private void enableCheckOptions(boolean enable) {
		_stateAvailability.setEnabled(enable);
//		_reservesProjections.setEnabled(enable);
		_planFeature.setEnabled(enable);
		_taxes.setEnabled(enable);
		_fees.setEnabled(enable);
		_funds.setEnabled(enable);
		_payout.setEnabled(enable);
		_rates.setEnabled(enable);
	}

	/**
	 * Method getCategoriesPanel
	 * 
	 * @return
	 */

	public JPanel getCategoriesPanel() {
		_categoriesPanel = PanelBuilderFactory.createPanel(getClass()
		        .getResource("PayoutCategoriesPanel.pls.txt"), new HashMap<String, Object>());
		for (int i = 0; i < panels.size(); i++) {
			Object cc = PanelBuilderFactory.createCellConstraints(1, 2 * (i + 2));
			IWizardOptionalPanel panel = (IWizardOptionalPanel) panels.get(i);
			_categoriesPanel.add(panel.getMainPanel(), cc);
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
		getStateAvailability().setSelected(false);
	//	getReservesProjections().setSelected(false);
		getFunds().setSelected(false);
		getFees().setSelected(false);
		getNoChanges().setSelected(false);
		getPlanFeature().setSelected(false);
		getTaxes().setSelected(false);
		getPayout().setSelected(false);
		getRates().setSelected(false);
	}

	/**
	 * Method main
	 * 
	 * @param args
	 */

}
