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

import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;

/* Modifications: T0091 */

/**
 * Class AC_PlanFeature
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AC_PlanFeature extends JPanel implements ItemListener {

	private JCheckBox _planProcessing = null;

	private JCheckBox _loanSpec = null;

	private JCheckBox _loanLimits = null;

	private JCheckBox _costAverageSpec = null;

	private JCheckBox _IRSLoanLimits = null;

	private JCheckBox _annuityFactor = null;

	private JCheckBox _scheduleQInterest = null;

	// Requirement BR-WIZ6
	private JCheckBox _mva = null;

	private JCheckBox _equityIndex = null;

	private JCheckBox _availPayout = null;

	private JCheckBox _allocModel = null;

	// end - Requirement BR-WIZ6

	private JPanel _mainPanel = null;

	private HyperLinkLabel _planProcessingLink = null;

	private HyperLinkLabel _loanSpecLink = null;

	private HyperLinkLabel _loanLimitsLink = null;

	private HyperLinkLabel _costAverageSpecLink = null;

	private HyperLinkLabel _IRSLoanLimitsLink = null;

	private HyperLinkLabel _annuityFactorLink = null;

	private HyperLinkLabel _scheduleQInterestLink = null;

	// Requirement BR-WIZ6
	private HyperLinkLabel _mvaLink = null;

	private HyperLinkLabel _equityIndexLink = null;

	//private HyperLinkLabel _availPayoutLink = null;

	private HyperLinkLabel _allocModelLink = null;

	// end - Requirement BR-WIZ6

	public static final String PLAN_PROCESSING = "TA04F";

	public static final String LOAN_SPEC = "T038X";

	public static final String LOAN_LIMITS = "T039X";

	public static final String COST_AVE_SPEC = "T0C5X";

	public static final String IRS_LOAN_LIMITS = "TAD2F";

	public static final String ANNUITY_FACTOR = "TAE3F";

	public static final String SCHEDULE_Q_INTEREST = "TAE4F";

	// Requirement BR-WIZ6
	public static final String MVA = "T0D4X";

	public static final String EQUITY_INDEX = "T0C8X";

//	public static final String AVAILABLE_PAYOUT = "TW07X";

	public static final String ALLOCATION_MODEL = "TW64X";

	// end - Requirement BR-WIZ6

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor AC_PlanFeature
	 */

	public AC_PlanFeature() {

		super();
		initialize();
	}

	/**
	 * Constructor AC_PlanFeature
	 *
	 * @param applet
	 */

	public AC_PlanFeature(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getPlanProcessing() {

		if (_planProcessing == null) {
			try {
				_planProcessing = new JCheckBox();
				_planProcessing.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _planProcessing;
	}

	private JCheckBox getLoanSpec() {

		if (_loanSpec == null) {
			try {
				_loanSpec = new JCheckBox();

				_loanSpec.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _loanSpec;
	}

	private JCheckBox getLoanLimits() {

		if (_loanLimits == null) {
			try {
				_loanLimits = new JCheckBox();
				_loanLimits.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _loanLimits;
	}

	private JCheckBox getCostAverageSpec() {

		if (_costAverageSpec == null) {
			try {
				_costAverageSpec = new JCheckBox();
				_costAverageSpec.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _costAverageSpec;
	}

	private JCheckBox getIRSLoanLimits() {

		if (_IRSLoanLimits == null) {
			try {
				_IRSLoanLimits = new JCheckBox();
				_IRSLoanLimits.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _IRSLoanLimits;
	}

	private JCheckBox getAnnuityFactor() {

		if (_annuityFactor == null) {
			try {
				_annuityFactor = new JCheckBox();
				_annuityFactor.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _annuityFactor;
	}

	private JCheckBox getScheduleQInterest() {

		if (_scheduleQInterest == null) {
			try {
				_scheduleQInterest = new JCheckBox();
				_scheduleQInterest.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _scheduleQInterest;
	}

	// Requirement BR-WIZ6
	private JCheckBox getMva() {

		if (_mva == null) {
			try {
				_mva = new JCheckBox();
				_mva.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _mva;
	}

	private JCheckBox getEquityIndex() {

		if (_equityIndex == null) {
			try {
				_equityIndex = new JCheckBox();
				_equityIndex.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _equityIndex;
	}

	private JCheckBox getAvailPayout() {

		if (_availPayout == null) {
			try {
				_availPayout = new JCheckBox();
				_availPayout.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _availPayout;
	}

	private JCheckBox getAllocModel() {

		if (_allocModel == null) {
			try {
				_allocModel = new JCheckBox();
				_allocModel.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _allocModel;
	}

	// end - Requirement BR-WIZ6

	private HyperLinkLabel getPlanProcessingLink() {

		if (_planProcessingLink == null) {
			try {
				_planProcessingLink = new HyperLinkLabel(
				        "Plan Processing Features", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TA04F.htm");
				_planProcessingLink.setName("_planProcessingLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _planProcessingLink;
	}

	private HyperLinkLabel getCostAverageSpecLink() {

		if (_costAverageSpecLink == null) {
			try {
				_costAverageSpecLink = new HyperLinkLabel("Cost Averaging",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T0C5X.htm");
				_costAverageSpecLink.setName("_costAverageSpecLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _costAverageSpecLink;
	}

	private HyperLinkLabel getLoanSpecLink() {

		if (_loanSpecLink == null) {
			try {
				_loanSpecLink = new HyperLinkLabel("Loan Processing", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TA38F.htm");
				_loanSpecLink.setName("_loanSpecLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _loanSpecLink;
	}

	private HyperLinkLabel getLoanLimitsLink() {

		if (_loanLimitsLink == null) {
			try {
				_loanLimitsLink = new HyperLinkLabel("Loan Amounts", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TA39F.htm");
				_loanLimitsLink.setName("_loanLimitsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _loanLimitsLink;
	}

	private HyperLinkLabel getIRSLoanLimitsLink() {

		if (_IRSLoanLimitsLink == null) {
			try {
				_IRSLoanLimitsLink = new HyperLinkLabel(
				        "IRS Qualified Loan Limit", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TAD2F.htm");
				_IRSLoanLimitsLink.setName("_IRSLoanLimitsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _IRSLoanLimitsLink;
	}

	private HyperLinkLabel getScheduleQInterestLink() {

		if (_scheduleQInterestLink == null) {
			try {
				_scheduleQInterestLink = new HyperLinkLabel("Schedule Q",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TAE4F.htm");
				_scheduleQInterestLink.setName("_scheduleQInterestLink ");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _scheduleQInterestLink;
	}

	// Requirement BR-WIZ6
	private HyperLinkLabel getMvaLink() {

		if (_mvaLink == null) {
			try {
				_mvaLink = new HyperLinkLabel("Market Value Adjustment",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T0D4X.htm");
				_mvaLink.setName("_mvaLink ");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _mvaLink;
	}

	private HyperLinkLabel getEquityIndexLink() {

		if (_equityIndexLink == null) {
			try {
				_equityIndexLink = new HyperLinkLabel("Equity Index", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T0C8X.htm");
				_equityIndexLink.setName("_equityIndexLink ");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _equityIndexLink;
	}

//	private HyperLinkLabel getAvailPayoutLink() {
//
//		if (_availPayoutLink == null) {
//			try {
//				_availPayoutLink = new HyperLinkLabel("Available Payout",
//				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TW07X.htm");
//				_availPayoutLink.setName("_availPayoutLink ");
//			} catch (java.lang.Throwable exc) {
//				handleException(exc);
//			}
//		}
//		return _availPayoutLink;
//	}

	private HyperLinkLabel getAllocModelLink() {

		if (_allocModelLink == null) {
			try {
				_allocModelLink = new HyperLinkLabel("Allocation Model",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TW64X.htm");
				_allocModelLink.setName("_allocModelLink ");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _allocModelLink;
	}

	// end - Requirement BR-WIZ6

	private HyperLinkLabel getAnnuityFactorLink() {

		if (_annuityFactorLink == null) {
			try {
				_annuityFactorLink = new HyperLinkLabel("Annuity Factors",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TAE3F.htm");
				_annuityFactorLink.setName("_annuityFactorLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _annuityFactorLink;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("AC_PlanFeature.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("planProcessingChk", getPlanProcessing());
		compMap.put("planProcessingLink", getPlanProcessingLink());
		compMap.put("costAverageSpecChk", getCostAverageSpec());
		compMap.put("costAverageSpecLink", getCostAverageSpecLink());
		compMap.put("loanSpecChk", getLoanSpec());
		compMap.put("loanSpecLink", getLoanSpecLink());
		compMap.put("loanLimitsChk", getLoanLimits());
		compMap.put("loanLimitsLink", getLoanLimitsLink());
		compMap.put("IRSLoanLimitsChk", getIRSLoanLimits());
		compMap.put("IRSLoanLimitsLink", getIRSLoanLimitsLink());
		compMap.put("scheduleQInterestChk", getScheduleQInterest());
		compMap.put("scheduleQInterestLink", getScheduleQInterestLink());
		compMap.put("annuityFactorChk", getAnnuityFactor());
		compMap.put("annuityFactorLink", getAnnuityFactorLink());
		// Requirement BR-WIZ6
		compMap.put("mvaChk", getMva());
		compMap.put("mvaLink", getMvaLink());
		compMap.put("equityIndexChk", getEquityIndex());
		compMap.put("equityIndexLink", getEquityIndexLink());
		compMap.put("availPayoutChk", getAvailPayout());
//		compMap.put("availPayoutLink", getAvailPayoutLink());
		compMap.put("allocModelChk", getAllocModel());
		compMap.put("allocModelLink", getAllocModelLink());
		// end - Requirement BR-WIZ6
		return compMap;
	}

	private void handleException(Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("AC_PlanFeature");
			add(getMainPanel());
		} catch (Throwable ivjExc) {
			handleException(ivjExc);
		}

	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) { // WMA TT SPR# 273

		JCheckBox checkBox = (JCheckBox) e.getSource();

		if (checkBox.equals(_planProcessing)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PLAN_PROCESSING + "-1-" + PLAN_PROCESSING + "- -B-A"));
			} else {
				tables
				        .remove((PLAN_PROCESSING + "-1-" + PLAN_PROCESSING + "- -B-A"));
			}
		} else if (checkBox.equals(_loanSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((LOAN_SPEC + "-1-" + LOAN_SPEC + "- -B-A"));
			} else {
				tables.remove((LOAN_SPEC + "-1-" + LOAN_SPEC + "- -B-A"));
			}
		} else if (checkBox.equals(_loanLimits)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((LOAN_LIMITS + "-1-" + LOAN_LIMITS + "- -B-A"));
			} else {
				tables.remove((LOAN_LIMITS + "-1-" + LOAN_LIMITS + "- -B-A"));
			}
		} else if (checkBox.equals(_costAverageSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((COST_AVE_SPEC + "-1-" + COST_AVE_SPEC + "- -B-A"));
			} else {
				tables
				        .remove((COST_AVE_SPEC + "-1-" + COST_AVE_SPEC + "- -B-A"));
			}
		} else if (checkBox.equals(_IRSLoanLimits)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((IRS_LOAN_LIMITS + "-1-" + IRS_LOAN_LIMITS + "- -B-A"));
			} else {
				tables
				        .remove((IRS_LOAN_LIMITS + "-1-" + IRS_LOAN_LIMITS + "- -B-A"));
			}
		} else if (checkBox.equals(_annuityFactor)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((ANNUITY_FACTOR + "-1-" + ANNUITY_FACTOR + "- -B-A"));
			} else {
				tables
				        .remove((ANNUITY_FACTOR + "-1-" + ANNUITY_FACTOR + "- -B-A"));
			}
		} else if (checkBox.equals(_scheduleQInterest)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((SCHEDULE_Q_INTEREST + "-1-" + SCHEDULE_Q_INTEREST + "- -B-A"));
			} else {
				tables.remove((SCHEDULE_Q_INTEREST + "-1-"
				        + SCHEDULE_Q_INTEREST + "- -B-A"));
			}
			// Requirement BR-WIZ6
		} else if (checkBox.equals(_mva)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((MVA + "-1-" + MVA + "- -B-A"));
			} else {
				tables.remove((MVA + "-1-" + MVA + "- -B-A"));
			}
		} else if (checkBox.equals(_equityIndex)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((EQUITY_INDEX + "-1-" + EQUITY_INDEX + "- -B-A"));
			} else {
				tables.remove((EQUITY_INDEX + "-1-" + EQUITY_INDEX + "- -B-A"));
			}
//		} else if (checkBox.equals(_availPayout)) {
//			if (e.getStateChange() == ItemEvent.SELECTED) {
//				tables
//				        .add((AVAILABLE_PAYOUT + "-1-" + AVAILABLE_PAYOUT + "- -B-A"));
//			} else {
//				tables
//				        .remove((AVAILABLE_PAYOUT + "-1-" + AVAILABLE_PAYOUT + "- -B-A"));
//			}
		} else if (checkBox.equals(_allocModel)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((ALLOCATION_MODEL + "-1-" + ALLOCATION_MODEL + "- -B-A"));
			} else {
				tables
				        .remove((ALLOCATION_MODEL + "-1-" + ALLOCATION_MODEL + "- -B-A"));
			}
			// end - Requirement BR-WIZ6
		}

	}

	/**
	 * Method getTableNames
	 *
	 * @return
	 */

	public String getTableNames() {

		tableNames = new StringBuffer("");
		if (tables != null) {
			for (int i = 0; i < tables.size(); i++) {
				if (i == 0) {
					tableNames.append(tables.get(i));
				} else {
					tableNames.append("\t" + tables.get(i));
				}
			}
		}
		return tableNames.toString();
	}

	/**
	 * Method resetAll
	 */

	public void resetAll() {

		getAnnuityFactor().setSelected(false);
		getCostAverageSpec().setSelected(false);
		getIRSLoanLimits().setSelected(false);
		getLoanLimits().setSelected(false);
		getLoanSpec().setSelected(false);
		getPlanProcessing().setSelected(false);
		getScheduleQInterest().setSelected(false);
		// Requirement BR-WIZ6
		getMva().setSelected(false);
		getEquityIndex().setSelected(false);
		getAvailPayout().setSelected(false);
		getAllocModel().setSelected(false);
		// end - Requirement BR-WIZ6

	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(String[] args) {

		try {
			JFrame frame = new JFrame();
			AC_PlanFeature aClonePlan;

			aClonePlan = new AC_PlanFeature();
			frame.setContentPane(aClonePlan);
			frame.setSize(aClonePlan.getSize());
			frame.addWindowListener(new java.awt.event.WindowAdapter() {

				public void windowClosing(java.awt.event.WindowEvent e) {
					System.exit(0);
				}
			});
			frame.setVisible(true);
			java.awt.Insets insets = frame.getInsets();

			frame.setSize(frame.getWidth() + insets.left + insets.right, frame
			        .getHeight()
			        + insets.top + insets.bottom);
			frame.setVisible(true);
		} catch (Throwable exception) {
			System.err.println("Exception occurred in main() of JPanel");
			exception.printStackTrace(System.out);
		}
	}

}
