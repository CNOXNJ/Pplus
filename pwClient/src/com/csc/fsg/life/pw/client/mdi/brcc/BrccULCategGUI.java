/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi.brcc;

import java.util.HashMap;
import java.util.Map;

import javax.swing.JCheckBox;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.common.util.BrccConstants;

/* Modifications: T0091 */

/**
 * Class BrccULCategGUI
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class BrccULCategGUI {

	private JPanel universalPanel = null;

	private String panelName = "UniversalPanel";

	public JCheckBox tabGuidelineCBox = null;

	public JCheckBox projectionCBox = null;

	public JCheckBox projsalesCBox = null;

	public JCheckBox projadminCBox = null;

	public JCheckBox mortalityCBox = null;

	public JCheckBox ulsurrenderCBox = null;

	public JCheckBox ulsurrsalesCBox = null;

	public JCheckBox ulsurradminCBox = null;

	public JCheckBox targetsCBox = null;

	public JCheckBox commissionCBox = null;

	public JCheckBox minpaymentCBox = null;

	public JCheckBox paymentloadCBox = null;

	public JCheckBox surrenderCBox = null;

	public JCheckBox loadsCBox = null;

	public JCheckBox riskCBox = null;

	public JCheckBox risksalesCBox = null;

	public JCheckBox riskadminCBox = null;

	public JCheckBox anniversaryCBox = null;

	public JCheckBox anniversarysalesCBox = null;

	public JCheckBox anniversaryadminCBox = null;

	public JCheckBox increaseCBox = null;

	public JCheckBox increasesalesCBox = null;

	public JCheckBox increaseadminCBox = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor BrccULCategGUI
	 */

	public BrccULCategGUI() {
		super();
		initialize();
	}

	private void initialize() {
		getUniversalPanel();
	}

	private void handleException(java.lang.Throwable exception, String panelName) {

		_log.error(exception.getMessage(), exception);
	}

	/**
	 * Method getTabGuidelineCBox
	 * 
	 * @return
	 */

	public JCheckBox getTabGuidelineCBox() {

		if (tabGuidelineCBox == null) {
			try {
				tabGuidelineCBox = new JCheckBox("Tabular Guideline/TAMRA");
				tabGuidelineCBox.setName(BrccConstants.Tabular_Guideline_TAMRA);
				tabGuidelineCBox.setActionCommand(BrccConstants.U_TG_TAMRA);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return tabGuidelineCBox;
	}

	/**
	 * Method getProjectionCBox
	 * 
	 * @return
	 */

	public JCheckBox getProjectionCBox() {

		if (projectionCBox == null) {
			try {
				projectionCBox = new JCheckBox("Projection Guideline/TAMRA/MPT");
				projectionCBox
				        .setName(BrccConstants.Projection_Guideline_TAMRA_MPT);
				projectionCBox.setActionCommand(BrccConstants.U_PG_TAMRA);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return projectionCBox;
	}

	/**
	 * Method getProjsalesCBox
	 * 
	 * @return
	 */

	public JCheckBox getProjsalesCBox() {

		if (projsalesCBox == null) {
			try {
				projsalesCBox = new JCheckBox("Sales");
				projsalesCBox
				        .setName(BrccConstants.Projection_Guideline_TAMRA_MPT_SALES);
				projsalesCBox
				        .setActionCommand(BrccConstants.U_PG_TAMRA_ADMIN_SALES);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return projsalesCBox;
	}

	/**
	 * Method getProjadminCBox
	 * 
	 * @return
	 */

	public JCheckBox getProjadminCBox() {

		if (projadminCBox == null) {
			try {
				projadminCBox = new JCheckBox("Admin");
				projadminCBox
				        .setName(BrccConstants.Projection_Guideline_TAMRA_MPT_ADMIN);
				projadminCBox
				        .setActionCommand(BrccConstants.U_PG_TAMRA_ADMIN_SALES);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return projadminCBox;
	}

	/**
	 * Method getMortalityCBox
	 * 
	 * @return
	 */

	public JCheckBox getMortalityCBox() {

		if (mortalityCBox == null) {
			try {
				mortalityCBox = new JCheckBox("Mortality");
				mortalityCBox.setName(BrccConstants.Mortality);
				mortalityCBox.setActionCommand(BrccConstants.U_MLTY);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return mortalityCBox;
	}

	/**
	 * Method getULsurrenderCBox
	 * 
	 * @return
	 */

	public JCheckBox getULsurrenderCBox() {

		if (ulsurrenderCBox == null) {
			try {
				ulsurrenderCBox = new JCheckBox("Surrenders");
				ulsurrenderCBox.setName(BrccConstants.Surrenders);
				ulsurrenderCBox.setActionCommand(BrccConstants.U_SURRDS);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return ulsurrenderCBox;
	}

	/**
	 * Method getULsurrsalesCBox
	 * 
	 * @return
	 */

	public JCheckBox getULsurrsalesCBox() {

		if (ulsurrsalesCBox == null) {
			try {
				ulsurrsalesCBox = new JCheckBox("Sales");
				ulsurrsalesCBox.setName(BrccConstants.Surrenders_SALES);
				ulsurrsalesCBox.setActionCommand(BrccConstants.U_SURRDS_SALES);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return ulsurrsalesCBox;
	}

	/**
	 * Method getULsurradminCBox
	 * 
	 * @return
	 */

	public JCheckBox getULsurradminCBox() {

		if (ulsurradminCBox == null) {
			try {
				ulsurradminCBox = new JCheckBox("Admin");
				ulsurradminCBox.setName(BrccConstants.Surrenders_ADMIN);
				ulsurradminCBox.setActionCommand(BrccConstants.U_SURRDS_ADMIN);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return ulsurradminCBox;
	}

	/**
	 * Method getTargetsCBox
	 * 
	 * @return
	 */

	public JCheckBox getTargetsCBox() {

		if (targetsCBox == null) {
			try {
				targetsCBox = new JCheckBox("Targets");
				targetsCBox.setName(BrccConstants.Targets);
				targetsCBox.setActionCommand(BrccConstants.U_TGTS);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return targetsCBox;
	}

	/**
	 * Method getCommissionCBox
	 * 
	 * @return
	 */

	public JCheckBox getCommissionCBox() {

		if (commissionCBox == null) {
			try {
				commissionCBox = new JCheckBox("Commission");
				commissionCBox.setName(BrccConstants.Targets_COMMISSION);
				commissionCBox.setActionCommand(BrccConstants.U_TGTS_COMM);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return commissionCBox;
	}

	/**
	 * Method getMinpaymentCBox
	 * 
	 * @return
	 */

	public JCheckBox getMinpaymentCBox() {

		if (minpaymentCBox == null) {
			try {
				minpaymentCBox = new JCheckBox("Minimum Payments");
				minpaymentCBox.setName(BrccConstants.Targets_MINIMUM_PAYMENTS);
				minpaymentCBox.setActionCommand(BrccConstants.U_TGTS_MIN_PAY);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return minpaymentCBox;
	}

	/**
	 * Method getPaymentloadCBox
	 * 
	 * @return
	 */

	public JCheckBox getPaymentloadCBox() {

		if (paymentloadCBox == null) {
			try {
				paymentloadCBox = new JCheckBox("Payment Loads");
				paymentloadCBox.setName(BrccConstants.Targets_PAYMENT_LOADS);
				paymentloadCBox.setActionCommand(BrccConstants.U_TGTS_PAY_LD);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return paymentloadCBox;
	}

	/**
	 * Method getSurrenderCBox
	 * 
	 * @return
	 */

	public JCheckBox getSurrenderCBox() {

		if (surrenderCBox == null) {
			try {
				surrenderCBox = new JCheckBox("Surrender");
				surrenderCBox.setName(BrccConstants.Targets_SURRENDER);
				surrenderCBox.setActionCommand(BrccConstants.U_TGTS_SURRND);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return surrenderCBox;
	}

	/**
	 * Method getLoadsCBox
	 * 
	 * @return
	 */

	public JCheckBox getLoadsCBox() {

		if (loadsCBox == null) {
			try {
				loadsCBox = new JCheckBox("Loads");
				loadsCBox.setName(BrccConstants.Loads);
				loadsCBox.setActionCommand(BrccConstants.U_LOADS);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return loadsCBox;
	}

	/**
	 * Method getRiskCBox
	 * 
	 * @return
	 */

	public JCheckBox getRiskCBox() {

		if (riskCBox == null) {
			try {
				riskCBox = new JCheckBox("Risk");
				riskCBox.setName(BrccConstants.Loads_RISK);
				riskCBox.setActionCommand(BrccConstants.U_LOADS_RISK);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return riskCBox;
	}

	/**
	 * Method getRisksalesCBox
	 * 
	 * @return
	 */

	public JCheckBox getRisksalesCBox() {

		if (risksalesCBox == null) {
			try {
				risksalesCBox = new JCheckBox("Sales");
				risksalesCBox.setName(BrccConstants.Loads_RISK_SALES);
				risksalesCBox
				        .setActionCommand(BrccConstants.U_LOADS_RISK_SALES);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return risksalesCBox;
	}

	/**
	 * Method getRiskadminCBox
	 * 
	 * @return
	 */

	public JCheckBox getRiskadminCBox() {

		if (riskadminCBox == null) {
			try {
				riskadminCBox = new JCheckBox("Admin");
				riskadminCBox.setName(BrccConstants.Loads_RISK_ADMIN);
				riskadminCBox
				        .setActionCommand(BrccConstants.U_LOADS_RISK_ADMIN);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return riskadminCBox;
	}

	/**
	 * Method getAnniversaryCBox
	 * 
	 * @return
	 */

	public JCheckBox getAnniversaryCBox() {

		if (anniversaryCBox == null) {
			try {
				anniversaryCBox = new JCheckBox("Anniversary");
				anniversaryCBox.setName(BrccConstants.Loads_ANNIVERSARY);
				anniversaryCBox.setActionCommand(BrccConstants.U_LOADS_ANNY);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return anniversaryCBox;
	}

	/**
	 * Method getAnniversarysalesCBox
	 * 
	 * @return
	 */

	public JCheckBox getAnniversarysalesCBox() {

		if (anniversarysalesCBox == null) {
			try {
				anniversarysalesCBox = new JCheckBox("Sales");
				anniversarysalesCBox
				        .setName(BrccConstants.Loads_ANNIVERSARY_SALES);
				anniversarysalesCBox
				        .setActionCommand(BrccConstants.U_LOADS_ANNY_SALES);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return anniversarysalesCBox;
	}

	/**
	 * Method getAnniversaryadminCBox
	 * 
	 * @return
	 */

	public JCheckBox getAnniversaryadminCBox() {

		if (anniversaryadminCBox == null) {
			try {
				anniversaryadminCBox = new JCheckBox("Admin");
				anniversaryadminCBox
				        .setName(BrccConstants.Loads_ANNIVERSARY_ADMIN);
				anniversaryadminCBox
				        .setActionCommand(BrccConstants.U_LOADS_ANNY_ADMIN);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return anniversaryadminCBox;
	}

	/**
	 * Method getIncreaseCBox
	 * 
	 * @return
	 */

	public JCheckBox getIncreaseCBox() {

		if (increaseCBox == null) {
			try {
				increaseCBox = new JCheckBox("Increase");
				increaseCBox.setName(BrccConstants.Loads_INCREASE);
				increaseCBox.setActionCommand(BrccConstants.U_LOADS_INCREASE);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return increaseCBox;
	}

	/**
	 * Method getIncreasesalesCBox
	 * 
	 * @return
	 */

	public JCheckBox getIncreasesalesCBox() {

		if (increasesalesCBox == null) {
			try {
				increasesalesCBox = new JCheckBox("Sales");
				increasesalesCBox.setName(BrccConstants.Loads_INCREASE_SALES);
				increasesalesCBox
				        .setActionCommand(BrccConstants.U_LOADS_INCREASE_SALES);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return increasesalesCBox;
	}

	/**
	 * Method getIncreaseadminCBox
	 * 
	 * @return
	 */

	public JCheckBox getIncreaseadminCBox() {

		if (increaseadminCBox == null) {
			try {
				increaseadminCBox = new JCheckBox("Admin");
				increaseadminCBox.setName(BrccConstants.Loads_INCREASE_ADMIN);
				increaseadminCBox
				        .setActionCommand(BrccConstants.U_LOADS_INCREASE_ADMIN);
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return increaseadminCBox;
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("tabularCBox", getTabGuidelineCBox());
		compMap.put("projectionCBox", getProjectionCBox());
		compMap.put("projSalesCBox", getProjsalesCBox());
		compMap.put("projAdminCBox", getProjadminCBox());
		compMap.put("mortalityCBox", getMortalityCBox());
		compMap.put("surrendersCBox", getULsurrenderCBox());
		compMap.put("surrSalesCBox", getULsurrsalesCBox());
		compMap.put("surrAdminCBox", getULsurradminCBox());
		compMap.put("targetsCBox", getTargetsCBox());
		compMap.put("commissionCBox", getCommissionCBox());
		compMap.put("minPymtCBox", getMinpaymentCBox());
		compMap.put("pymtLoadCBox", getPaymentloadCBox());
		compMap.put("surrenderCBox", getSurrenderCBox());
		compMap.put("loadsCBox", getLoadsCBox());
		compMap.put("riskCBox", getRiskCBox());
		compMap.put("riskSalesCBox", getRisksalesCBox());
		compMap.put("riskAdminCBox", getRiskadminCBox());
		compMap.put("annivCBox", getAnniversaryCBox());
		compMap.put("annivSalesCBox", getAnniversarysalesCBox());
		compMap.put("annivAdminCBox", getAnniversaryadminCBox());
		compMap.put("increaseCBox", getIncreaseCBox());
		compMap.put("increaseSalesCBox", getIncreasesalesCBox());
		compMap.put("increaseAdminCBox", getIncreaseadminCBox());

		return compMap;
	}

	public JPanel getUniversalPanel() {
		if (universalPanel == null) {
			try {
				universalPanel = PanelBuilderFactory.createPanel(getClass()
				        .getResource("BrccULCategGUI.pls.txt"), initMap());
			} catch (java.lang.Throwable exception) {
				handleException(exception, panelName);
			}
		}
		return universalPanel;
	}

}
