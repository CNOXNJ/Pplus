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
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TLR_AcceleratedBenifit;
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TLR_DeathBenefit;
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TLR_ModePremium;
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TLR_NewBusiness;
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TLR_PaidAddition;
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TLR_PlanFeature;
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TLR_RiderInfo;
import com.csc.fsg.life.pw.client.wizards.clone.Trad.TraditionalRider;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULR_COI;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULR_Compliance;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULR_DeathBenefit;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULR_NewBusiness;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULR_PlanFeature;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULR_ProjectionInfo;
import com.csc.fsg.life.pw.client.wizards.clone.ul.ULR_TargetProcessing;
import com.csc.fsg.life.pw.client.wizards.clone.ul.UniversalRider;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: T0103, T0091, T0111, ENH961, CCCV-E814 */
// CCCV-E814 - use dispose to close frame

/**
 * Class RiderButtonsPanel
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class RiderButtonsPanel extends CloneButtonsPanel {

	private JPanel catPanel = null;

	private CloneRiderScr _cloneRiderScr = null;

	private CloneRider _cloneRider = null;

	private CloneRiderInternalFrame riderInternalFrame = null;

	private TraditionalRider traditionalRider = null;

	private UniversalRider universalRider = null;

	private ProductWizardApplet _applet = null;

	private HttpComm _httpComm = null;

	private boolean traditionalFlag = false;

	private boolean universalFlag = false;

	/** tells location of control and current screen */

	private int trackingNumber = 0;

	private String tableNames;

	/** tracks the screens in cloning process. */
	private Vector<Component> trackRider = null;

	/** Check the no. of screens opened so far. */

	private int riderPanelCount = 0;

	private Hashtable<String, Boolean> editFlags;

	private TLR_AcceleratedBenifit traditionalAcceleratedBenifit = null;

	private TLR_ModePremium traditionalModePremium = null;

	private TLR_NewBusiness traditionalNewBusiness = null;

	private TLR_PlanFeature traditionalPlanFeature = null;

	private TLR_DeathBenefit traditionalDeathBenefit = null;

	private TLR_RiderInfo traditionalRiderInfo = null;

	private TLR_PaidAddition traditionalPaidAddition = null;

	private ULR_COI universalCOI = null;

	private ULR_Compliance universalCompliance = null;

	private ULR_NewBusiness universalNewBusiness = null;

	private ULR_PlanFeature universalPlanFeature = null;

	private ULR_DeathBenefit universalDeathBenefit = null;

	private ULR_ProjectionInfo universalProjection = null;

	private ULR_TargetProcessing universalProcessing = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor RiderButtonsPanel
	 */

	public RiderButtonsPanel() {
		super();
	}

	/**
	 * @param applet
	 * @param cif
	 */

	public RiderButtonsPanel(ProductWizardApplet applet,
			CloneRiderInternalFrame cif) {

		super();
		_applet = applet;
		riderInternalFrame = cif;
		_httpComm = _applet.getHttpComm();
		trackRider = new Vector<Component>();
		trackRider.setSize(4);
	}

	/**
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		_cloneRiderScr = riderInternalFrame.getCloneRiderScr();
		_cloneRider = _cloneRiderScr.getCloneRider();
		JPanel panel = _cloneRiderScr.getPanelInScroll();

		if (e.getActionCommand().equals("Back")) {
			JPanel jpanel = null;

			if (trackingNumber == 3) {
				if (catPanel == null) {
					riderInternalFrame.setTitle("Clone A Rider/Benefit");
					jpanel = (JPanel) trackRider.elementAt(0);
					previousPanel(jpanel, panel, true, false, true, false);
					trackingNumber -= 3;
				} else {
					if (traditionalFlag) {
						if (!traditionalRider.isNoChanges) {
							if (catPanel.getComponentCount() > 2) {

								jpanel = (JPanel) trackRider.elementAt(2);
								previousPanel(jpanel, panel, true, true, true,
										false);
								trackingNumber--;

							} else {

								JPanel apanel = (JPanel) trackRider
										.elementAt(1);

								previousPanel(apanel, panel, true, true, true,
										false);
								trackingNumber -= 2;
							}
						} else {

							JPanel apanel = (JPanel) trackRider.elementAt(1);

							previousPanel(apanel, panel, true, true, true,
									false);
							trackingNumber -= 2;
						}
					} else if (universalFlag) {
						if (!universalRider.isNoChanges) {
							if (catPanel.getComponentCount() > 2) {

								jpanel = (JPanel) trackRider.elementAt(2);
								previousPanel(jpanel, panel, true, true, true,
										false);
								trackingNumber--;
							} else {

								JPanel apanel = (JPanel) trackRider
										.elementAt(1);

								previousPanel(apanel, panel, true, true, true,
										false);
								trackingNumber -= 2;
							}
						} else {

							JPanel apanel = (JPanel) trackRider.elementAt(1);

							previousPanel(apanel, panel, true, true, true,
									false);
							trackingNumber -= 2;
						}
					}
				}
			} else if (trackingNumber == 2) {
				if (traditionalFlag) {

					JPanel apanel = (JPanel) trackRider.elementAt(1);

					previousPanel(apanel, panel, true, true, true, false);
					trackingNumber--;

				} else if (universalFlag) {

					JPanel apanel = (JPanel) trackRider.elementAt(1);

					previousPanel(apanel, panel, true, true, true, false);
					trackingNumber--;
				}
			} else if (trackingNumber == 1) {
				riderInternalFrame.setTitle("Clone A Rider/Benefit");
				if (traditionalFlag) {

					jpanel = (JPanel) trackRider.elementAt(0);
					previousPanel(jpanel, panel, true, false, true, false);
					trackingNumber--;

				} else if (universalFlag) {

					jpanel = (JPanel) trackRider.elementAt(0);
					previousPanel(jpanel, panel, true, false, true, false);
					trackingNumber--;

				}
			}
		} else if (e.getActionCommand().equals("Next")) {
			if (trackingNumber == 0) {
				if (riderPanelCount > 0
						&& trackRider.elementAt(trackingNumber) != null) {
					trackRider.remove(trackingNumber);
				} else {
					riderPanelCount = 1;
				}
				trackRider.add(trackingNumber, panel.getComponent(0));

				if ((_cloneRider.getPlanCriteria().getProductPrefix()).equalsIgnoreCase("T")
						&& (_cloneRider.getPlanCriteria().getProductPrefix())
						.equalsIgnoreCase(_cloneRider.getPlanCriteriaNew().getProductPrefix())) {
					if (doesPlanExist(_applet, _cloneRider)) {

						setProcessFlags(false, true);
						riderInternalFrame
								.setTitle("Clone A Rider/Benefit - Traditional Life");

						if (_cloneRider.containsNewSubsets()) {
							tableNames = null;
							finishPanel(panel, tableNames);
							catPanel = null;
							trackingNumber += 3;
						} else {

							traditionalRider = new TraditionalRider(this,
									_applet);
							nextPanel(traditionalRider.getMainPanel(), panel,
									true, true, false, false);
							trackingNumber++;
						}
					} else {
						CscModalDialog.showError("The plan you have selected already exists in this environment.\n Please change at least one key field.\n",
										"Clone Wizard");
					}
				} else if ((_cloneRider.getPlanCriteria().getProductPrefix()).equalsIgnoreCase("U")
						&& (_cloneRider.getPlanCriteria().getProductPrefix())
						.equalsIgnoreCase(_cloneRider.getPlanCriteriaNew().getProductPrefix())) {
					if (doesPlanExist(_applet, _cloneRider)) {

						setProcessFlags(true, false);
						riderInternalFrame
								.setTitle("Clone A Rider/Benefit - Universal Life");

						if (_cloneRider.containsNewSubsets()) {
							tableNames = null;
							finishPanel(panel, tableNames);
							catPanel = null;
							trackingNumber += 3;
						} else {
							universalRider = new UniversalRider(this, _applet);
							nextPanel(universalRider.getMainPanel(), panel,
									true, true, false, false);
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
				if (traditionalFlag) {
					if (riderPanelCount > 1
							&& trackRider.elementAt(trackingNumber) != null) {
						trackRider.remove(trackingNumber);
					} else {
						riderPanelCount = 2;
					}
					trackRider.add(trackingNumber, panel.getComponent(0));
					if (!traditionalRider.isNoChanges) {

						catPanel = traditionalRider.getCategoriesPanel();
						if (catPanel.getComponentCount() > 2) {
							nextPanel(catPanel, panel, true, true, true, false);
							trackingNumber++;

						} else {
							tableNames = getTableIdsForTraditional(null);
							finishPanel(panel, tableNames);
							trackingNumber += 2;
						}
					} else {
						catPanel = traditionalRider.getCategoriesPanel();
						tableNames = null;
						finishPanel(panel, tableNames);
						trackingNumber += 2;
					}
				} else if (universalFlag) {
					if (riderPanelCount > 1
							&& trackRider.elementAt(trackingNumber) != null) {
						trackRider.remove(trackingNumber);
					} else {
						riderPanelCount = 2;
					}
					trackRider.add(trackingNumber, panel.getComponent(0));
					if (!universalRider.isNoChanges) {
						panel.removeAll();
						catPanel = universalRider.getCategoriesPanel();
						if (catPanel.getComponentCount() > 2) {
							nextPanel(catPanel, panel, true, true, true, false);
							trackingNumber++;
						} else {
							tableNames = getTableIdsForUniversal(null);
							finishPanel(panel, tableNames);
							trackingNumber += 2;
						}
					} else {
						catPanel = universalRider.getCategoriesPanel();
						tableNames = null;
						finishPanel(panel, tableNames);
						trackingNumber += 2;
					}
				}
			} else if (trackingNumber == 2) {
				if (traditionalFlag) {
					JPanel p = ((JPanel) panel.getComponent(0));

					if (riderPanelCount > 2
							&& trackRider.elementAt(trackingNumber) != null) {
						trackRider.remove(trackingNumber);
					} else {
						riderPanelCount = 3;
					}
					trackRider.add(trackingNumber, p);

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

				} else if (universalFlag) {
					JPanel p = ((JPanel) panel.getComponent(0));

					if (riderPanelCount > 2
							&& trackRider.elementAt(trackingNumber) != null) {
						trackRider.remove(trackingNumber);
					} else {
						riderPanelCount = 3;
					}
					trackRider.add(trackingNumber, p);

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
			}
		} else if (e.getActionCommand().equals("Finish")) {
			sendDataToWip();
		} else if (e.getActionCommand().equals("Reset")) {
			if (trackingNumber == 0) {
				_cloneRider.resetAll();
			} else if (trackingNumber == 1) {
				if (universalFlag) {
					universalRider.resetAll();
				}
				if (traditionalFlag) {
					traditionalRider.resetAll();
				}
			} else if (trackingNumber == 2) {
				if (traditionalFlag) {
					JPanel p = ((JPanel) panel.getComponent(0));
					ArrayList<Component> categoryPanels = new ArrayList<Component>();

					for (int i = 1; i < p.getComponentCount(); i++) {
						categoryPanels.add(p.getComponent(i));
					}
					resetTraditionalPanels(categoryPanels);
				} else if (universalFlag) {
					JPanel p = ((JPanel) panel.getComponent(0));
					ArrayList<Component> categoryPanels = new ArrayList<Component>();

					for (int i = 1; i < p.getComponentCount(); i++) {
						categoryPanels.add(p.getComponent(i));
					}
					resetUniversalPanels(categoryPanels);
				}
			}
		} else if (e.getActionCommand().equals("Cancel")) {
			int userResponse = CscModalDialog.askYesNo("Do you want to cancel the wizard?", "Cancel Wizard", CscModalDialog.QUESTION_MESSAGE);
			if (userResponse == CscModalDialog.OPTION_YES) {
				riderInternalFrame.dispose();
				riderInternalFrame = null;
			}
		}
	}

	private void setProcessFlags(boolean isUniversal, boolean isTraditional) {

		universalFlag = isUniversal;
		traditionalFlag = isTraditional;
	}

	/**
	 * @param viewPanel
	 * @param panel
	 * @param isReset
	 * @param isBack
	 * @param isNext
	 * @param isFinish
	 */

	private void nextPanel(JPanel viewPanel, JPanel panel, boolean isReset,
			boolean isBack, boolean isNext, boolean isFinish) {

		panel.removeAll();
		Object cc = PanelBuilderFactory.createCellConstraints(1, 1);
		panel.add(viewPanel, cc);
		_cloneRiderScr.getMainScroll().setViewportView(panel);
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
		_cloneRiderScr.getMainScroll().setViewportView(containerPanel);
		getResetBtn().setEnabled(isReset);
		getBackBtn().setEnabled(isBack);
		getNextBtn().setEnabled(isNext);
		getFinishBtn().setEnabled(isFinish);

		// trackRider.remove(viewPanel);
	}

	private void finishPanel(JPanel containerPanel, String tableIds) {

		DefaultTableModel tableModel = new DefaultTableModel();

		if (tableIds != null) {
			CloneHelper helper = new CloneHelper(_applet);
			String tableTranslations = helper.getTableTranslations(_httpComm,
					tableIds, _cloneRider.getPlanCriteriaNew());
			tableModel.setDataVector(CloneHelper
					.getTableData(tableTranslations), new String[] { "Table" });
		}

		RiderTableSubset riderTableSubset = new RiderTableSubset(_applet,
				tableModel, _cloneRiderScr);

		nextPanel(riderTableSubset.getMainPanel(), containerPanel, false, true,
				false, true);

	}

	/**
	 * @param categories
	 */

	private String getTableIdsForTraditional(ArrayList<Component> categories) {

		String value = "";

		editFlags = new Hashtable<String, Boolean>();
		StringBuffer ddlNames = new StringBuffer("");

		if (categories != null) {
			for (int i = 0; i < categories.size(); i++) {
				JPanel temp = (JPanel) categories.get(i);
				String s = temp.getClass().getName();
				if (CloneConstants.TRR_ACCELERATED_BENIFIT.equals(s)) {
					traditionalAcceleratedBenifit = (TLR_AcceleratedBenifit) temp;
					value = traditionalAcceleratedBenifit.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Accelerated Benefit Rider", new Boolean(
								false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.TRR_MODE_PREMIUM.equals(s)) {
					traditionalModePremium = (TLR_ModePremium) temp;
					value = traditionalModePremium.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Mode Premium Information", new Boolean(
								false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.TRR_NEW_BUSINESS.equals(s)) {
					traditionalNewBusiness = (TLR_NewBusiness) temp;
					value = traditionalNewBusiness.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("New Business and Underwriting",
								new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.TRR_PLAN_FEATURE.equals(s)) {
					traditionalPlanFeature = (TLR_PlanFeature) temp;
					value = traditionalPlanFeature.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Plan Feature Information", new Boolean(
								false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.TRR_RIDER_INFO.equals(s)) {
					traditionalRiderInfo = (TLR_RiderInfo) temp;
					value = traditionalRiderInfo.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Rider/Benefit Information", new Boolean(
								false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.TRR_PAID_ADDITION.equals(s)) {
					traditionalPaidAddition = (TLR_PaidAddition) temp;
					value = traditionalPaidAddition.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Paid-up Additions Rider Information",
								new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.TRR_DEATH_BENEFIT.equals(s)) {
					traditionalDeathBenefit = (TLR_DeathBenefit) temp;
					value = traditionalDeathBenefit.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Death Benefit Information", new Boolean(
								false));
					}
					ddlNames.append(value).append(Constants.STAB);
				}
			}
		}
		if (traditionalRider.isStateAvailable) {
			// WMA TT SPR# 273
			ddlNames.append("T011X-1-T011X- -R-T").append(Constants.STAB);
		}
		if (traditionalRider.isGPO) {
			// WMA TT SPR# 273
			ddlNames.append("T021X-1-T021X- -R-T").append(Constants.STAB);
		}
		return ddlNames.toString();
	}

	/**
	 * @param categories
	 */

	private String getTableIdsForUniversal(ArrayList<Component> categories) {

		StringBuffer ddlNames = new StringBuffer("");
		String value = "";

		editFlags = new Hashtable<String, Boolean>();
		if (categories != null) {
			for (int i = 0; i < categories.size(); i++) {
				JPanel temp = (JPanel) categories.get(i);
				String s = temp.getClass().getName();

				if (CloneConstants.ULR_COI.equals(s)) {
					universalCOI = (ULR_COI) temp;
					value = universalCOI.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Cost of Insurance Information",
								new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ULR_COMPLIANCE.equals(s)) {
					universalCompliance = (ULR_Compliance) temp;
					value = universalCompliance.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put(
								"Compliance (TAMRA/Guideline) Information",
								new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ULR_NEW_BUSINESS.equals(s)) {
					universalNewBusiness = (ULR_NewBusiness) temp;
					value = universalNewBusiness.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("New Business and Underwriting",
								new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ULR_PLAN_FEATURE.equals(s)) {
					universalPlanFeature = (ULR_PlanFeature) temp;
					value = universalPlanFeature.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Rider/Benefit Plan Feature Information",
								new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ULR_PROJECTION.equals(s)) {
					universalProjection = (ULR_ProjectionInfo) temp;
					value = universalProjection.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Projection Information", new Boolean(
								false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ULR_TARGET_PROCESSING.equals(s)) {
					universalProcessing = (ULR_TargetProcessing) temp;
					value = universalProcessing.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Target Processing", new Boolean(false));
					}
					ddlNames.append(value).append(Constants.STAB);
				} else if (CloneConstants.ULR_DEATH_BENEFIT.equals(s)) {
					universalDeathBenefit = (ULR_DeathBenefit) temp;
					value = universalDeathBenefit.getTableNames();
					if ((value != null) && (value.length() == 0)) {
						editFlags.put("Death Benefit Information", new Boolean(
								false));
					}
					ddlNames.append(value).append(Constants.STAB);
				}
			}
		}
		if (universalRider.isStateAvailable) {
			// WMA TT SPR# 273
			ddlNames.append("T011X-1-T011X- -R-U").append(Constants.STAB);
		}
		if (universalRider.isGPO) {
			// WMA TT SPR# 273
			ddlNames.append("T021X-1-T021X- -R-U").append(Constants.STAB);
		}
		if (universalRider.isCOLA) {
			// WMA TT SPR# 273
			ddlNames.append("T064E-1-T064E- -R-U").append(Constants.STAB);
		}
		if (universalRider.isAcceleratedBRP) {
			// WMA TT SPR# 273
			ddlNames.append("T035E-1-T035E- -R-U").append(Constants.STAB);
		}
		return ddlNames.toString();
	}

	/**
	 * Method sendDataToWip
	 */

	protected void sendDataToWip() {

		try {
			_cloneRider = _cloneRiderScr.getCloneRider();
			save(_applet, _cloneRider, tableNames);

		} catch (Exception e) {
			CscModalDialog.showError("Exception Sending Data to WIP:\n" + e.getMessage(),"Clone Wizard");
			_log.error(e.getMessage(), e);
		} finally {
			riderInternalFrame.dispose();
			riderInternalFrame = null;
		}
	}

	/**
	 * @param tables
	 */

	private void resetTraditionalPanels(ArrayList<Component> tables) {

		if (tables != null) {
			for (int i = 0; i < tables.size(); i++) {
				JPanel temp = (JPanel) tables.get(i);
				String s = temp.getClass().getName();

				if (CloneConstants.TRR_ACCELERATED_BENIFIT.equals(s)) {
					traditionalAcceleratedBenifit = (TLR_AcceleratedBenifit) temp;
					traditionalAcceleratedBenifit.resetAll();
				} else if (CloneConstants.TRR_MODE_PREMIUM.equals(s)) {
					traditionalModePremium = (TLR_ModePremium) temp;
					traditionalModePremium.resetAll();
				} else if (CloneConstants.TRR_NEW_BUSINESS.equals(s)) {
					traditionalNewBusiness = (TLR_NewBusiness) temp;
					traditionalNewBusiness.resetAll();
				} else if (CloneConstants.TRR_PLAN_FEATURE.equals(s)) {
					traditionalPlanFeature = (TLR_PlanFeature) temp;
					traditionalPlanFeature.resetAll();
				} else if (CloneConstants.TRR_RIDER_INFO.equals(s)) {
					traditionalRiderInfo = (TLR_RiderInfo) temp;
					traditionalRiderInfo.resetAll();
				} else if (CloneConstants.TRR_PAID_ADDITION.equals(s)) {
					traditionalPaidAddition = (TLR_PaidAddition) temp;
					traditionalPaidAddition.resetAll();
				} else if (CloneConstants.TRR_DEATH_BENEFIT.equals(s)) {
					traditionalDeathBenefit = (TLR_DeathBenefit) temp;
					traditionalDeathBenefit.resetAll();
				}
			}
		}
	}

	/**
	 * @param tables
	 */

	private void resetUniversalPanels(ArrayList<Component> tables) {

		if (tables != null) {
			for (int i = 0; i < tables.size(); i++) {
				JPanel temp = (JPanel) tables.get(i);
				String s = temp.getClass().getName();

				if (CloneConstants.ULR_COI.equals(s)) {
					universalCOI = (ULR_COI) temp;
					universalCOI.resetAll();
				} else if (CloneConstants.ULR_COMPLIANCE.equals(s)) {
					universalCompliance = (ULR_Compliance) temp;
					universalCompliance.resetAll();
				} else if (CloneConstants.ULR_NEW_BUSINESS.equals(s)) {
					universalNewBusiness = (ULR_NewBusiness) temp;
					universalNewBusiness.resetAll();
				} else if (CloneConstants.ULR_PLAN_FEATURE.equals(s)) {
					universalPlanFeature = (ULR_PlanFeature) temp;
					universalPlanFeature.resetAll();
				} else if (CloneConstants.ULR_PROJECTION.equals(s)) {
					universalProjection = (ULR_ProjectionInfo) temp;
					universalProjection.resetAll();
				} else if (CloneConstants.ULR_TARGET_PROCESSING.equals(s)) {
					universalProcessing = (ULR_TargetProcessing) temp;
					universalProcessing.resetAll();
				} else if (CloneConstants.ULR_DEATH_BENEFIT.equals(s)) {
					universalDeathBenefit = (ULR_DeathBenefit) temp;
					universalDeathBenefit.resetAll();
				}
			}
		}
	}
}
