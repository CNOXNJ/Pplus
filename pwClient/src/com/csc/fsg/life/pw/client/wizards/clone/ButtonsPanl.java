/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.Hashtable;
import java.util.Vector;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TLC_Fees;
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TLC_ModePremiumInf;
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TLC_NewBusiness;
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TLC_NonForfeiture;
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TLC_PlanFeature;
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TLC_RiderBnf;
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TLC_Tax;
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TraditionalLifeClonePlan;
import com.csc.fsg.life.pw.client.wizards.clone.annuity.AC_Fees;
import com.csc.fsg.life.pw.client.wizards.clone.annuity.AC_Funds;
import com.csc.fsg.life.pw.client.wizards.clone.annuity.AC_NewBusiness;
import com.csc.fsg.life.pw.client.wizards.clone.annuity.AC_PlanFeature;
import com.csc.fsg.life.pw.client.wizards.clone.annuity.AC_Reserves;
import com.csc.fsg.life.pw.client.wizards.clone.annuity.AC_RiderBnf;
import com.csc.fsg.life.pw.client.wizards.clone.annuity.AC_TableSubset;
import com.csc.fsg.life.pw.client.wizards.clone.annuity.AC_Tax;
import com.csc.fsg.life.pw.client.wizards.clone.annuity.AnnuityClonePlan;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULC_Compliance;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULC_CostOfInsurance;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULC_Fees;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULC_Funds;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULC_NewBusiness;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULC_PlanFeature;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULC_ResrProjections;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULC_RiderBnf;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULC_TargetProc;
import com.csc.fsg.life.pw.client.wizards.clone.ul.UniversalLifeClonePlan;
import com.csc.fsg.life.pw.client.wizards.clone.payout.*;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: T0103, T0091, T0111, ENH961, CCCV-E814 */
// CCCV-E814 - use dispose to close frame

/**
 * Class ButtonsPanl
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ButtonsPanl extends CloneButtonsPanel {

	private FirstScreen _firstScreen = null;

	private ClonePlan _clonePlan = null;

	private ProductWizardApplet _applet = null;

	private HttpComm _httpComm = null;

	private CloneMainFrame cfm = null;

	private AnnuityClonePlan annClonePlan = null;

	private PayoutClonePlan payoutClonePlan = null;

	private UniversalLifeClonePlan universalLifePlan = null;

	private TraditionalLifeClonePlan traditionalLifePlan = null;

	/** tracks the screens in cloning process. */

	private Vector<Component> trackPlan;

	private boolean annuityFlag = false;

	private boolean payoutFlag = false;

	private boolean universalFlag = false;

	private boolean traditionalFlag = false;

	/** stores the categories under which no options are selected */

	private Hashtable<String, Boolean> editFlags;

	/** tells location of control and current screen */

	private int trackingNumber = 0;

	/** Check the no. of screens opened so far. */

	private int panelCount = 0;

	private AC_Fees annuityFees = null;

	private AC_Funds annuityFunds = null;

	private AC_NewBusiness annuityNewBusiness = null;

	private AC_PlanFeature annuityPlanFeature = null;

	private AC_Reserves annuityReserves = null;

	private AC_RiderBnf annuityRiderBenifit = null;

	private AC_Tax annuityTax = null;

	private TLC_Fees traditionalFees = null;

	private TLC_ModePremiumInf traditionalModePremium = null;

	private TLC_NewBusiness traditionalNewBusiness = null;

	private TLC_PlanFeature traditionalPlanFeature = null;

	private TLC_NonForfeiture traditionalNonForfeiture = null;

	private TLC_RiderBnf traditionalRiderBenifit = null;

	private TLC_Tax traditionalTax = null;

	private ULC_Compliance univCompliance = null;

	private ULC_Fees universalFees = null;

	private ULC_Funds universalFunds = null;

	private ULC_NewBusiness universalNewBusiness = null;

	private ULC_PlanFeature universalPlanFeature = null;

	private ULC_ResrProjections universalReserves = null;

	private ULC_RiderBnf universalRiderBenifit = null;

	private ULC_TargetProc universalTarget = null;

	private ULC_CostOfInsurance universalCOI = null;

	private JPanel catPanel = null;

	private String tableNames;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * @param applet
	 * @param cmf
	 */

	public ButtonsPanl(ProductWizardApplet applet, CloneMainFrame cmf) {

		super();
		cfm = cmf;
		_applet = applet;
		_httpComm = _applet.getHttpComm();
		trackPlan = new Vector<Component>();
		trackPlan.setSize(4);
	}

	/**
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		_firstScreen = cfm.getFirstScreen();
		_clonePlan = _firstScreen.getClonePlan();
		JPanel panel = _firstScreen.getPanelInScroll();

		if (e.getActionCommand().equals("Back")) {
			JPanel jpanel = null;

			if (trackingNumber == 3) {
				if (catPanel == null) {
					cfm.setTitle("Clone A Plan");
					jpanel = (JPanel) trackPlan.elementAt(0);
					previousPanel(jpanel, panel, true, false, true, false);
					trackingNumber -= 3;
				} else {
					boolean noChanges = false;
					if (annuityFlag)
						noChanges = annClonePlan.isNoChanges;
					else if (payoutFlag)
						noChanges = payoutClonePlan.isNoChanges;
					else if (traditionalFlag)
						noChanges = traditionalLifePlan.isNoChanges;
					else if (universalFlag)
						noChanges = universalLifePlan.isNoChanges;
					if (noChanges || (catPanel.getComponentCount() <= 2)) {
						JPanel apanel = (JPanel) trackPlan.elementAt(1);
						previousPanel(apanel, panel, true, true, true, false);
						trackingNumber -= 2;
					} else {
						jpanel = (JPanel) trackPlan.elementAt(2);
						previousPanel(jpanel, panel, true, true, true, false);
						trackingNumber--;
					}
				}
			} else if (trackingNumber == 2) {
				JPanel apanel = (JPanel) trackPlan.elementAt(1);
				previousPanel(apanel, panel, true, true, true, false);
				trackingNumber--;
			} else if (trackingNumber == 1) {
				cfm.setTitle("Clone A Plan");
				jpanel = (JPanel) trackPlan.elementAt(0);
				previousPanel(jpanel, panel, true, false, true, false);
				trackingNumber--;
			}
		} else if (e.getActionCommand().equals("Next")) {
			
			if (trackingNumber == 0) {
				
				// refactor plan key
				if ((_clonePlan.getPlanCriteria().getProductPrefix()).equalsIgnoreCase("A")
						&& (_clonePlan.getPlanCriteria().getProductPrefix())
						.equalsIgnoreCase(_clonePlan.getPlanCriteriaNew().getProductPrefix())) {
					
					String ops = _clonePlan.getPlanCriteria().getProductSuffix();
					String nps = _clonePlan.getPlanCriteriaNew().getProductSuffix();
					
					if ( ( ops.equals("5") || nps.equals("5") ) &&  !ops.equals(nps)){
						CscModalDialog.showError("Cloning across the Product is not allowed.",
								"Clone A Plan Wizard");
						return;
					}
					
					if (doesPlanExist(_applet, _clonePlan)) {
						if (cfm.isPayout()) {
							setProcessFlags(false, false, false, true);
							cfm.setTitle("Clone A Plan - Payout");
						} else {
							setProcessFlags(true, false, false, false);
							cfm.setTitle("Clone A Plan - Annuity");
						}
						if (panelCount > 0
								&& trackPlan.elementAt(trackingNumber) != null) {
							trackPlan.remove(trackingNumber);
						} else {
							panelCount = 1;
						}
						trackPlan.add(trackingNumber, panel.getComponent(0));

						if (_clonePlan.containsNewSubsets()) {
							tableNames = null;
							catPanel = null;
							finishPanel(panel, tableNames);
							trackingNumber += 3;
						} else if (payoutFlag) {
							payoutClonePlan = new PayoutClonePlan(_firstScreen,
									_applet);
							nextPanel(payoutClonePlan.getMainPanel(), panel,
									true, true, false, false);
							trackingNumber++;
						} else {
							annClonePlan = new AnnuityClonePlan(_firstScreen,
									_applet);
							nextPanel(annClonePlan.getMainPanel(), panel, true,
									true, false, false);
							trackingNumber++;
						}

					} else {
						CscModalDialog.showError("The plan you have selected already exists in this environment.\n Please change at least one key field.\n",
										"Clone Wizard");
					}
				} else if ((_clonePlan.getPlanCriteria().getProductPrefix()).equalsIgnoreCase("U")
						&& (_clonePlan.getPlanCriteria().getProductPrefix())
						.equalsIgnoreCase(_clonePlan.getPlanCriteriaNew().getProductPrefix())) {
					if (doesPlanExist(_applet, _clonePlan)) {

						setProcessFlags(false, true, false, false);
						cfm.setTitle("Clone A Plan - Universal Life");
						if (panelCount > 0
								&& trackPlan.elementAt(trackingNumber) != null) {
							trackPlan.remove(trackingNumber);
						} else {
							panelCount = 1;
						}
						trackPlan.add(trackingNumber, panel.getComponent(0));

						if (_clonePlan.containsNewSubsets()) {
							tableNames = null;
							catPanel = null;
							finishPanel(panel, tableNames);
							trackingNumber += 3;
						} else {
							universalLifePlan = new UniversalLifeClonePlan(
									_firstScreen, _applet);
							nextPanel(universalLifePlan.getMainPanel(), panel,
									true, true, false, false);
							trackingNumber++;
						}
					} else {
						CscModalDialog.showError("The plan you have selected already exists in this environment.\n Please change at least one key field.\n",
										"Clone Wizard");
					}
				} else if ((_clonePlan.getPlanCriteria().getProductPrefix()).equalsIgnoreCase("T")
						&& (_clonePlan.getPlanCriteria().getProductPrefix())
						.equalsIgnoreCase(_clonePlan.getPlanCriteriaNew().getProductPrefix())) {
					if (doesPlanExist(_applet, _clonePlan)) {

						setProcessFlags(false, false, true, false);
						cfm.setTitle("Clone A Plan - Traditional Life");
						if (panelCount > 0
								&& trackPlan.elementAt(trackingNumber) != null) {
							trackPlan.remove(trackingNumber);
						} else {
							panelCount = 1;
						}
						trackPlan.add(trackingNumber, panel.getComponent(0));

						if (_clonePlan.containsNewSubsets()) {
							tableNames = null;
							catPanel = null;
							finishPanel(panel, tableNames);
							trackingNumber += 3;
						} else {
							traditionalLifePlan = new TraditionalLifeClonePlan(
									_firstScreen, _applet);
							nextPanel(traditionalLifePlan.getMainPanel(),
									panel, true, true, false, false);
							trackingNumber++;
						}
					} else {
						CscModalDialog.showError("The plan you have selected already exists in this environment.\n Please change at least one key field.\n",
						"Clone Wizard");

					}
				} else {
					CscModalDialog.showError("Cloning across the Product is not allowed.",
					"Clone A Plan Wizard");
				}
			} else if (trackingNumber == 1) {
				if (annuityFlag) {
					if (panelCount > 1
							&& trackPlan.elementAt(trackingNumber) != null) {
						trackPlan.remove(trackingNumber);
					} else {
						panelCount = 2;
					}
					trackPlan.add(trackingNumber, panel.getComponent(0));
					if (!annClonePlan.isNoChanges) {

						catPanel = annClonePlan.getCategoriesPanel();
						if (catPanel.getComponentCount() > 2) {
							nextPanel(catPanel, panel, true, true, true, false);
							trackingNumber++;
						} else {

							tableNames = getTableIds(null);
							finishPanel(panel, tableNames);
							trackingNumber += 2;
						}
					} else {
						catPanel = annClonePlan.getCategoriesPanel();
						tableNames = null;
						finishPanel(panel, tableNames);
						trackingNumber += 2;
					}
				} else if (payoutFlag) {
					if (panelCount > 1
							&& trackPlan.elementAt(trackingNumber) != null) {
						trackPlan.remove(trackingNumber);
					} else {
						panelCount = 2;
					}
					trackPlan.add(trackingNumber, panel.getComponent(0));
					if (!payoutClonePlan.isNoChanges) {

						catPanel = payoutClonePlan.getCategoriesPanel();

						if (catPanel.getComponentCount() > 2) {
							nextPanel(catPanel, panel, true, true, true, false);
							trackingNumber++;
						} else {
							tableNames = getTableIdsForPayout(null);
							finishPanel(panel, tableNames);
							trackingNumber += 2;
						}
					} else {
						catPanel = payoutClonePlan.getCategoriesPanel();
						tableNames = null;
						finishPanel(panel, tableNames);
						trackingNumber += 2;
					}
				} else if (traditionalFlag) {
					if (panelCount > 1
							&& trackPlan.elementAt(trackingNumber) != null) {
						trackPlan.remove(trackingNumber);
					} else {
						panelCount = 2;
					}
					trackPlan.add(trackingNumber, panel.getComponent(0));
					if (!traditionalLifePlan.isNoChanges) {

						catPanel = traditionalLifePlan.getCategoriesPanel();

						if (catPanel.getComponentCount() > 2) {
							nextPanel(catPanel, panel, true, true, true, false);
							trackingNumber++;
						} else {
							tableNames = getTableIdsForTraditional(null);
							finishPanel(panel, tableNames);
							trackingNumber += 2;
						}
					} else {
						catPanel = traditionalLifePlan.getCategoriesPanel();
						tableNames = null;
						finishPanel(panel, tableNames);
						trackingNumber += 2;
					}
				} else if (universalFlag) {

					// for back tracking of panels
					if (panelCount > 1
							&& trackPlan.elementAt(trackingNumber) != null) {
						trackPlan.remove(trackingNumber);
					} else {
						panelCount = 2;
					}
					trackPlan.add(trackingNumber, panel.getComponent(0));
					if (!universalLifePlan.isNoChanges) {

						catPanel = universalLifePlan.getCategoriesPanel();

						if (catPanel.getComponentCount() > 1) {
							nextPanel(catPanel, panel, true, true, true, false);
							trackingNumber++;
						} else {
							tableNames = getTableIdsForUniversal(null);
							finishPanel(panel, tableNames);
							trackingNumber += 2;
						}
					} else {
						catPanel = universalLifePlan.getCategoriesPanel();
						tableNames = null;
						finishPanel(panel, tableNames);
						trackingNumber += 2;
					}
				}
			} else if (trackingNumber == 2) {
				if (annuityFlag) {
					JPanel p = ((JPanel) panel.getComponent(0));

					// for back tracking of panels
					if (panelCount > 2
							&& trackPlan.elementAt(trackingNumber) != null) {
						trackPlan.remove(trackingNumber);
					} else {
						panelCount = 3;
					}
					trackPlan.add(trackingNumber, p);

					ArrayList<Component> catPanels = new ArrayList<Component>();

					for (int i = 2; i < p.getComponentCount(); i++) {
						catPanels.add(p.getComponent(i));
					}

					tableNames = getTableIds(catPanels);

					if (getEdits(editFlags).length() > 0) {
						CscModalDialog.showInfo(getEdits(editFlags), "Information");
					}

					finishPanel(panel, tableNames);
					trackingNumber++;
				}
				if (payoutFlag) {
					JPanel p = ((JPanel) panel.getComponent(0));

					// for back tracking of panels
					if (panelCount > 2
							&& trackPlan.elementAt(trackingNumber) != null) {
						trackPlan.remove(trackingNumber);
					} else {
						panelCount = 3;
					}
					trackPlan.add(trackingNumber, p);

					/*
					 * ArrayList catPanels = new ArrayList(); for (int i = 2; i <
					 * p.getComponentCount(); i++) {
					 * catPanels.add(p.getComponent(i)); }
					 */
					ArrayList<JPanel> catPanels = payoutClonePlan.getPanels();

					tableNames = getTableIdsForPayout(catPanels);

					if (getEdits(editFlags).length() > 0) {
						CscModalDialog.showInfo(getEdits(editFlags), "Information");
					}

					finishPanel(panel, tableNames);
					trackingNumber++;
				}
				if (universalFlag) {
					JPanel p = ((JPanel) panel.getComponent(0));

					// for back tracking of panels
					if (panelCount > 2
							&& trackPlan.elementAt(trackingNumber) != null) {
						trackPlan.remove(trackingNumber);
					} else {
						panelCount = 3;
					}
					trackPlan.add(trackingNumber, p);

					ArrayList<Component> catPanels = new ArrayList<Component>();

					for (int i = 2; i < p.getComponentCount(); i++) {
						catPanels.add(p.getComponent(i));
					}

					tableNames = getTableIdsForUniversal(catPanels);

					if (getEdits(editFlags).length() > 0) {
						CscModalDialog.showInfo(getEdits(editFlags), "Information");
					}

					finishPanel(panel, tableNames);
					trackingNumber++;
				}
				if (traditionalFlag) {
					JPanel p = ((JPanel) panel.getComponent(0));

					// for back tracking of panels
					if (panelCount > 2
							&& trackPlan.elementAt(trackingNumber) != null) {
						trackPlan.remove(trackingNumber);
					} else {
						panelCount = 3;
					}
					trackPlan.add(trackingNumber, p);

					ArrayList<Component> catPanels = new ArrayList<Component>();

					for (int i = 2; i < p.getComponentCount(); i++) {
						catPanels.add(p.getComponent(i));
					}
					tableNames = getTableIdsForTraditional(catPanels);

					if (getEdits(editFlags).length() > 0) {
						CscModalDialog.showInfo(getEdits(editFlags), "Information");
					}

					finishPanel(panel, tableNames);
					trackingNumber++;
				}
			}
		} else if (e.getActionCommand().equals("Finish")) {

			sendDataToWip();
		} else if (e.getActionCommand().equals("Reset")) {
			if (trackingNumber == 0) {
				_clonePlan.resetAll();
			} else if (trackingNumber == 1) {
				if (annuityFlag) {
					annClonePlan.resetAll();
				}
				if (payoutFlag) {
					payoutClonePlan.resetAll();
				}
				if (universalFlag) {
					universalLifePlan.resetAll();
				}
				if (traditionalFlag) {
					traditionalLifePlan.resetAll();
				}
			} else if (trackingNumber == 2) {
				JPanel p = ((JPanel) panel.getComponent(0));
				ArrayList<Component> categoryPanels = new ArrayList<Component>();

				for (int i = 1; i < p.getComponentCount(); i++) {
					if (p.getComponent(i) instanceof JPanel)
						categoryPanels.add(p.getComponent(i));
				}
				if (annuityFlag) {
					resetAnnuityPanels(categoryPanels);
				}
				if (payoutFlag) {
					resetPayoutPanels(payoutClonePlan.getPanels());
				}
				if (universalFlag) {
					resetUniversalPanels(categoryPanels);
				}
				if (traditionalFlag) {
					resetTraditionalPanels(categoryPanels);
				}
			}
		} else if (e.getActionCommand().equals("Cancel")) {
			int userResponse = CscModalDialog.askYesNo("Do you want to cancel the wizard?", "Cancel Wizard", CscModalDialog.QUESTION_MESSAGE);
			if (userResponse == CscModalDialog.OPTION_YES) {
				cfm.dispose();
				cfm = null;
			}
		}
	}

	/**
	 * @param isAnnuity
	 * @param isUniversal
	 * @param isTraditional
	 */

	private void setProcessFlags(boolean isAnnuity, boolean isUniversal,
			boolean isTraditional, boolean isPayout) {

		annuityFlag = isAnnuity;
		universalFlag = isUniversal;
		traditionalFlag = isTraditional;
		payoutFlag = isPayout;
	}

	/**
	 * @param viewPanel
	 * @param containerPanel
	 * @param isReset
	 * @param isBack
	 * @param isNext
	 * @param isFinish
	 */

	private void nextPanel(JPanel viewPanel, JPanel containerPanel,
			boolean isReset, boolean isBack, boolean isNext, boolean isFinish) {

		containerPanel.removeAll();
		Object cc = PanelBuilderFactory.createCellConstraints(1, 1);
		containerPanel.add(viewPanel, cc);
		_firstScreen.getMainScroll().setViewportView(containerPanel);
		getResetBtn().setEnabled(isReset);
		getBackBtn().setEnabled(isBack);
		getNextBtn().setEnabled(isNext);
		getFinishBtn().setEnabled(isFinish);
	}

	/**
	 * @param viewPanel
	 * @param containerPanel
	 * @param isReset
	 * @param isBack
	 * @param isNext
	 * @param isFinish
	 */

	private void previousPanel(JPanel viewPanel, JPanel containerPanel,
			boolean isReset, boolean isBack, boolean isNext, boolean isFinish) {

		containerPanel.removeAll();
		Object cc = PanelBuilderFactory.createCellConstraints(1, 1);
		containerPanel.add(viewPanel, cc);
		_firstScreen.getMainScroll().setViewportView(containerPanel);
		getBackBtn().setEnabled(isBack);
		getResetBtn().setEnabled(isReset);
		getNextBtn().setEnabled(isNext);
		getFinishBtn().setEnabled(isFinish);

		// trackPlan.remove(viewPanel);
	}

	private void finishPanel(JPanel containerPanel, String tableIds) {

		DefaultTableModel tableModel = new DefaultTableModel();

		if (tableIds != null) {
			CloneHelper helper = new CloneHelper(_applet);
			String tableTranslations = helper.getTableTranslations(_httpComm,
					tableIds, _clonePlan.getPlanCriteriaNew());
			tableModel.setDataVector(CloneHelper
					.getTableData(tableTranslations), new String[] { "Table" });
		}

		AC_TableSubset finishScreen = new AC_TableSubset(_applet, tableModel,
				_firstScreen);

		nextPanel(finishScreen.getMainPanel(), containerPanel, false, true,
				false, true);

	}

	/**
	 * gets table ids corresponding to the selected checkboxes on each category
	 * for Annuity plan
	 * 
	 * @param categories
	 */

	private String getTableIds(ArrayList<Component> categories) {

		StringBuffer ddlNames = new StringBuffer("");
		String value = "";

		editFlags = new Hashtable<String, Boolean>();
		if (categories != null) {
			for (int i = 0; i < categories.size(); i++) {
				JPanel temp = (JPanel) categories.get(i);
				String s = temp.getClass().getName();

				if (CloneConstants.ANNUITY_FEES.equals(s)) {
					annuityFees = (AC_Fees) temp;
					value = annuityFees.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Fees, Loads and Charges Information",
								new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ANNUITY_FUNDS.equals(s)) {
					annuityFunds = (AC_Funds) temp;
					value = annuityFunds.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Fund Information", new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ANNUITY_NEW_BUSINESS.equals(s)) {
					annuityNewBusiness = (AC_NewBusiness) temp;
					value = annuityNewBusiness.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("New Business and Underwriting",
								new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ANNUITY_PLAN_FEATURE.equals(s)) {
					annuityPlanFeature = (AC_PlanFeature) temp;
					value = annuityPlanFeature.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Plan Feature", new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ANNUITY_RESERVES.equals(s)) {
					annuityReserves = (AC_Reserves) temp;
					value = annuityReserves.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Reserves/Projections",
								new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ANNUITY_RIDER.equals(s)) {
					annuityRiderBenifit = (AC_RiderBnf) temp;
					value = annuityRiderBenifit.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Rider/Benefit Information", new Boolean(
								false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ANNUITY_TAX.equals(s)) {
					annuityTax = (AC_Tax) temp;
					value = annuityTax.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Tax Information", new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				}
			}
		}
		if (annClonePlan.isStateAvailable) {
			// WMA TT SPR# 273
			ddlNames.append("T011X-1-T011X- -B-A").append(Constants.STAB);
		}
		return ddlNames.toString();
	}

	/**
	 * gets table ids corresponding to the selected checkboxes on each category
	 * for Payout plan
	 * 
	 * @param categories
	 */

	private String getTableIdsForPayout(ArrayList<JPanel> categories) {

		StringBuffer ddlNames = new StringBuffer("");
		String value = "";

		editFlags = new Hashtable<String, Boolean>();
		if (categories != null) {
			for (int i = 0; i < categories.size(); i++) {
				IWizardOptionalPanel panel = (IWizardOptionalPanel) categories
						.get(i);
				value = panel.getTableNames();
				if ((value != null) && (value.length() == 0)) {
					editFlags.put(panel.getCategory(), new Boolean(false));
				}
				ddlNames.append(value).append(Constants.STAB);
			}
		}
		if (payoutClonePlan.isStateAvailable) {
			// WMA TT SPR# 273
			ddlNames.append("T011X-1-T011X- -B-A").append(Constants.STAB);
		}
		return ddlNames.toString();
	}

	/**
	 * gets table ids corresponding to the selected checkboxes on each category
	 * for Traditional life
	 * 
	 * @param categories
	 */

	private String getTableIdsForTraditional(ArrayList<Component> categories) {

		StringBuffer ddlNames = new StringBuffer("");
		String value = "";
		editFlags = new Hashtable<String, Boolean>();
		if (categories != null) {
			for (int i = 0; i < categories.size(); i++) {
				JPanel temp = (JPanel) categories.get(i);
				String s = temp.getClass().getName();

				if (CloneConstants.TRB_FEES.equals(s)) {
					traditionalFees = (TLC_Fees) temp;
					value = traditionalFees.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Fees, Loads and Charges Information",
								new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.TRB_MODE_PREMIUM.equals(s)) {
					traditionalModePremium = (TLC_ModePremiumInf) temp;
					value = traditionalModePremium.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Mode Premium Information", new Boolean(
								false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.TRB_NEW_BUSINESS.equals(s)) {
					traditionalNewBusiness = (TLC_NewBusiness) temp;
					value = traditionalNewBusiness.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("New Business and Underwriting",
								new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.TRB_PLAN_FEATURE.equals(s)) {
					traditionalPlanFeature = (TLC_PlanFeature) temp;
					value = traditionalPlanFeature.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Plan Feature Information", new Boolean(
								false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.TRB_RIDER_BENIFIT.equals(s)) {
					traditionalRiderBenifit = (TLC_RiderBnf) temp;
					value = traditionalRiderBenifit.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Rider/Benefit Information", new Boolean(
								false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.TRB_TAX.equals(s)) {
					traditionalTax = (TLC_Tax) temp;
					value = traditionalTax.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Tax Information", new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.TRB_NON_FORFEITURE.equals(s)) {
					traditionalNonForfeiture = (TLC_NonForfeiture) temp;
					value = traditionalNonForfeiture.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Non-Forfeiture Options", new Boolean(
								false));
					}
					ddlNames.append(value).append(Constants.STAB);
				}
			}
		}
		if (traditionalLifePlan.isStateAvailable) {
			// WMA TT SPR# 273
			ddlNames.append("T011X-1-T011X- -B-T").append(Constants.STAB);
		}
		return ddlNames.toString();
	}

	/**
	 * gets table ids corresponding to selected checkboxes on each category for
	 * Universal Life
	 * 
	 * @param categories
	 */

	private String getTableIdsForUniversal(ArrayList<Component> categories) {

		String value = "";

		editFlags = new Hashtable<String, Boolean>();
		StringBuffer ddlNames = new StringBuffer("");

		if (categories != null) {
			for (int i = 0; i < categories.size(); i++) {
				JPanel temp = (JPanel) categories.get(i);
				String s = temp.getClass().getName();

				if (CloneConstants.ULB_FEES.equals(s)) {
					universalFees = (ULC_Fees) temp;
					value = universalFees.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Fees, Load and Charges Information",
								new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ULB_COMPLIANCE.equals(s)) {
					univCompliance = (ULC_Compliance) temp;
					value = univCompliance.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put(
								"Compliance (TAMRA/Guideline) Information",
								new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ULB_COST_OF_INSURANCE.equals(s)) {
					universalCOI = (ULC_CostOfInsurance) temp;
					value = universalCOI.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Cost of Insurance", new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ULB_PLAN_FEATURE.equals(s)) {
					universalPlanFeature = (ULC_PlanFeature) temp;
					value = universalPlanFeature.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Plan Feature Information", new Boolean(
								false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ULB_RIDER_BENIFIT.equals(s)) {
					universalRiderBenifit = (ULC_RiderBnf) temp;
					value = universalRiderBenifit.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Rider/Benefit Information", new Boolean(
								false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ULB_FUNDS.equals(s)) {
					universalFunds = (ULC_Funds) temp;
					value = universalFunds.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Fund Information", new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ULB_NEW_BUSINESS.equals(s)) {
					universalNewBusiness = (ULC_NewBusiness) temp;
					value = universalNewBusiness.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("New Business and Underwriting",
								new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ULB_RESERVE_PROJECTIONS.equals(s)) {
					universalReserves = (ULC_ResrProjections) temp;
					value = universalReserves.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Reserves/Projections",
								new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ULB_TARGET_PROC.equals(s)) {
					universalTarget = (ULC_TargetProc) temp;
					value = universalTarget.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Target Processing", new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				}
			}
		}
		if (universalLifePlan.isStateAvailable) {
			// WMA TT SPR# 273
			ddlNames.append("T011X-1-T011X- -B-U").append(Constants.STAB);
		}
		if ((_firstScreen.getClonePlan()).isTefraGuideLines) {
			// WMA TT SPR# 273
			ddlNames.append("T047X-1-T047X- -B-U").append(Constants.STAB);
		}
		return ddlNames.toString();

	}

	/**
	 * Method sendDataToWip
	 */

	public void sendDataToWip() {

		try {
			_clonePlan = _firstScreen.getClonePlan();
			save(_applet, _clonePlan, tableNames);

		} catch (Exception e) {
			CscModalDialog.showError("Exception Sending Data to WIP:\n" + e.getMessage(),
					"Clone Wizard");
			_log.error(e.getMessage(), e);
		} finally {
			cfm.dispose();
			cfm = null;
		}
	}

	/**
	 * reset the checkboxes that are selected for Annuity categories
	 * 
	 * @param tables
	 */

	private void resetAnnuityPanels(ArrayList<Component> tables) {

		if (tables != null) {
			for (int i = 0; i < tables.size(); i++) {
				JPanel temp = (JPanel) tables.get(i);
				String s = temp.getClass().getName();

				if (CloneConstants.ANNUITY_FEES.equals(s)) {
					annuityFees = (AC_Fees) temp;
					annuityFees.resetAll();
				} else if (CloneConstants.ANNUITY_FUNDS.equals(s)) {
					annuityFunds = (AC_Funds) temp;
					annuityFunds.resetAll();
				} else if (CloneConstants.ANNUITY_NEW_BUSINESS.equals(s)) {
					annuityNewBusiness = (AC_NewBusiness) temp;
					annuityNewBusiness.resetAll();
				} else if (CloneConstants.ANNUITY_PLAN_FEATURE.equals(s)) {
					annuityPlanFeature = (AC_PlanFeature) temp;
					annuityPlanFeature.resetAll();
				} else if (CloneConstants.ANNUITY_RESERVES.equals(s)) {
					annuityReserves = (AC_Reserves) temp;
					annuityReserves.resetAll();
				} else if (CloneConstants.ANNUITY_RIDER.equals(s)) {
					annuityRiderBenifit = (AC_RiderBnf) temp;
					annuityRiderBenifit.resetAll();
				} else if (CloneConstants.ANNUITY_TAX.equals(s)) {
					annuityTax = (AC_Tax) temp;
					annuityTax.resetAll();
				}
			}
		}
	}

	/**
	 * reset the checkboxes that are selected for Annuity categories
	 * 
	 * @param tables
	 */

	private void resetPayoutPanels(ArrayList<JPanel> tables) {

		if (tables != null) {
			for (int i = 0; i < tables.size(); i++) {
				IWizardOptionalPanel panel = (IWizardOptionalPanel) tables
						.get(i);
				panel.resetAll();
			}
		}
	}

	/**
	 * reset the checkboxes that are selected for Traditional categories
	 * 
	 * @param tables
	 */

	private void resetTraditionalPanels(ArrayList<Component> tables) {

		if (tables != null) {
			for (int i = 0; i < tables.size(); i++) {
				JPanel temp = (JPanel) tables.get(i);
				String s = temp.getClass().getName();

				if (CloneConstants.TRB_FEES.equals(s)) {
					traditionalFees = (TLC_Fees) temp;
					traditionalFees.resetAll();
				} else if (CloneConstants.TRB_MODE_PREMIUM.equals(s)) {
					traditionalModePremium = (TLC_ModePremiumInf) temp;
					traditionalModePremium.resetAll();
				} else if (CloneConstants.TRB_NEW_BUSINESS.equals(s)) {
					traditionalNewBusiness = (TLC_NewBusiness) temp;
					traditionalNewBusiness.resetAll();
				} else if (CloneConstants.TRB_PLAN_FEATURE.equals(s)) {
					traditionalPlanFeature = (TLC_PlanFeature) temp;
					traditionalPlanFeature.resetAll();
				} else if (CloneConstants.TRB_RIDER_BENIFIT.equals(s)) {
					traditionalRiderBenifit = (TLC_RiderBnf) temp;
					traditionalRiderBenifit.resetAll();
				} else if (CloneConstants.TRB_TAX.equals(s)) {
					traditionalTax = (TLC_Tax) temp;
					traditionalTax.resetAll();
				} else if (CloneConstants.TRB_NON_FORFEITURE.equals(s)) {
					traditionalNonForfeiture = (TLC_NonForfeiture) temp;
					traditionalNonForfeiture.resetAll();
				}
			}
		}
	}

	/**
	 * reset the checkboxes that are selected for Universal categories
	 * 
	 * @param tables
	 */

	private void resetUniversalPanels(ArrayList<Component> tables) {

		if (tables != null) {
			for (int i = 0; i < tables.size(); i++) {
				JPanel temp = (JPanel) tables.get(i);
				String s = temp.getClass().getName();

				if (CloneConstants.ULB_FEES.equals(s)) {
					universalFees = (ULC_Fees) temp;
					universalFees.resetAll();
				} else if (CloneConstants.ULB_COMPLIANCE.equals(s)) {
					univCompliance = (ULC_Compliance) temp;
					univCompliance.resetAll();
				} else if (CloneConstants.ULB_COST_OF_INSURANCE.equals(s)) {
					universalCOI = (ULC_CostOfInsurance) temp;
					universalCOI.resetAll();
				} else if (CloneConstants.ULB_PLAN_FEATURE.equals(s)) {
					universalPlanFeature = (ULC_PlanFeature) temp;
					universalPlanFeature.resetAll();
				} else if (CloneConstants.ULB_RIDER_BENIFIT.equals(s)) {
					universalRiderBenifit = (ULC_RiderBnf) temp;
					universalRiderBenifit.resetAll();
				} else if (CloneConstants.ULB_FUNDS.equals(s)) {
					universalFunds = (ULC_Funds) temp;
					universalFunds.resetAll();
				} else if (CloneConstants.ULB_NEW_BUSINESS.equals(s)) {
					universalNewBusiness = (ULC_NewBusiness) temp;
					universalNewBusiness.resetAll();
				} else if (CloneConstants.ULB_RESERVE_PROJECTIONS.equals(s)) {
					universalReserves = (ULC_ResrProjections) temp;
					universalReserves.resetAll();
				} else if (CloneConstants.ULB_TARGET_PROC.equals(s)) {
					universalTarget = (ULC_TargetProc) temp;
					universalTarget.resetAll();
				}
			}
		}
	}
}
