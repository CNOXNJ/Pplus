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

import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;

/* Modifications: T0091 */

/**
 * Class ULC_PlanFeature
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ULC_PlanFeature extends JPanel implements ItemListener {

	private JCheckBox _planProcessing = null;

	private JCheckBox _minimumCoverage = null;

	private JCheckBox _surrenderWithdrawal = null;

	private JCheckBox _increaseDecreaseLimits = null;

	private JCheckBox _loanSpec = null;

	private JCheckBox _loanLimits = null;

	private JCheckBox _preferredLoanSpec = null;

	private JCheckBox _reinStatement = null;

	private JCheckBox _annualReproposal = null;

	private JCheckBox _reproposal = null;

	private JCheckBox _jointPlanProcessing = null;

	private JCheckBox _costAverageSpec = null;

	private JCheckBox _cashValue = null;

	private JCheckBox _mortalityFactors = null;

	private HyperLinkLabel _planProcessingLink = null;

	private HyperLinkLabel _jointPlanProcessingLink = null;

	private HyperLinkLabel _minimumCoverageLink = null;

	private HyperLinkLabel _loanSpecLink = null;

	private HyperLinkLabel _loanLimitsLink = null;

	private HyperLinkLabel _costAverageSpecLink = null;

	private HyperLinkLabel _preferredLoanSpecLink = null;

	private HyperLinkLabel _surrenderWithdrawalLink = null;

	private HyperLinkLabel _increaseDecreaseLimitsLink = null;

	private HyperLinkLabel _reinStatementLink = null;

	private HyperLinkLabel _annualReproposalLink = null;

	private HyperLinkLabel _cashValueLink = null;

	private HyperLinkLabel _mortalityFactorsLink = null;

	private HyperLinkLabel _reproposalLink = null;

	private JPanel _mainPanel = null;

	public static final String PLAN_PROCESSING = "T004E";

	public static final String MINIMUM_COVERAGE = "T013E";

	public static final String SURRENDER_WITHDRAWAL = "T033E";

	public static final String INCREASE_DECREASE_LIMITS = "T036X";

	public static final String LOAN_SPEC = "T038X";

	public static final String LOAN_LIMITS = "T039X";

	public static final String PREFERRED_LOAN_SPEC = "T046E";

	public static final String REIN_STATEMENT = "T056E";

	public static final String REPROPOSAL = "T065E";

	public static final String JOINT_PLAN_PROCESSING = "T088X";

	public static final String COST_AVERAGE_SPEC = "T0C5X";

	public static final String CASH_VALUE = "T066X";

	public static final String MORTALITY_FACTORS = "T071X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ULC_PlanFeature
	 */

	public ULC_PlanFeature() {

		super();
		initialize();
	}

	/**
	 * Constructor ULC_PlanFeature
	 *
	 * @param applet
	 */

	public ULC_PlanFeature(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getPlanProcessing() {

		if (_planProcessing == null) {
			try {
				_planProcessing = new JCheckBox();
				_planProcessing.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _planProcessing;
	}

	private JCheckBox getMinimumCoverage() {

		if (_minimumCoverage == null) {
			try {
				_minimumCoverage = new JCheckBox();
				_minimumCoverage.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _minimumCoverage;
	}

	private JCheckBox getSurrenderWithdrawal() {

		if (_surrenderWithdrawal == null) {
			try {
				_surrenderWithdrawal = new JCheckBox();
				_surrenderWithdrawal.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _surrenderWithdrawal;
	}

	private JCheckBox getIncreaseDecreaseLimits() {

		if (_increaseDecreaseLimits == null) {
			try {
				_increaseDecreaseLimits = new JCheckBox();
				_increaseDecreaseLimits.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _increaseDecreaseLimits;
	}

	private JCheckBox getLoanSpec() {

		if (_loanSpec == null) {
			try {
				_loanSpec = new JCheckBox();
				_loanSpec.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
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
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _loanLimits;
	}

	private JCheckBox getPreferredLoanSpec() {

		if (_preferredLoanSpec == null) {
			try {
				_preferredLoanSpec = new JCheckBox();
				_preferredLoanSpec.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _preferredLoanSpec;
	}

	private JCheckBox getReinStatement() {

		if (_reinStatement == null) {
			try {
				_reinStatement = new JCheckBox();
				_reinStatement.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _reinStatement;
	}

	private JCheckBox getAnnualReproposal() {

		if (_annualReproposal == null) {
			try {
				_annualReproposal = new JCheckBox();
				_annualReproposal.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _annualReproposal;
	}

	private JCheckBox getReproposal() {

		if (_reproposal == null) {
			try {
				_reproposal = new JCheckBox();
				_reproposal.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _reproposal;
	}

	private JCheckBox getJointPlanProcessing() {

		if (_jointPlanProcessing == null) {
			try {
				_jointPlanProcessing = new JCheckBox();
				_jointPlanProcessing.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _jointPlanProcessing;
	}

	private JCheckBox getCostAverageSpec() {

		if (_costAverageSpec == null) {
			try {
				_costAverageSpec = new JCheckBox();
				_costAverageSpec.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _costAverageSpec;
	}

	private JCheckBox getCashValue() {

		if (_cashValue == null) {
			try {
				_cashValue = new JCheckBox();
				_cashValue.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _cashValue;
	}

	private JCheckBox getMortalityFactors() {

		if (_mortalityFactors == null) {
			try {
				_mortalityFactors = new JCheckBox();
				_mortalityFactors.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _mortalityFactors;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ULC_PlanFeature.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private HyperLinkLabel getPlanProcessingLink() {

		if (_planProcessingLink == null) {
			try {
				_planProcessingLink = new HyperLinkLabel(
				        "Plan Processing Features", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T004E.htm");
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
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T0C5X.htm#COST_AVG_TYPE");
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
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T039X.htm");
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
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T039X.htm#MAX_LOAN_AMOUNT");
				_loanLimitsLink.setName("_loanLimitsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _loanLimitsLink;
	}

	private HyperLinkLabel getPreferredLoanSpecLink() {

		if (_preferredLoanSpecLink == null) {
			try {
				_preferredLoanSpecLink = new HyperLinkLabel(
				        "Preferred Loan Processing", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T046E.htm");
				_preferredLoanSpecLink.setName("_preferredLoanSpecLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _preferredLoanSpecLink;
	}

	private HyperLinkLabel getSurrenderWithdrawalLink() {

		if (_surrenderWithdrawalLink == null) {
			try {
				_surrenderWithdrawalLink = new HyperLinkLabel(
				        "Surrender/Withdrawal Limits", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T033E.htm#MAX_SURR_AMOUNT");
				_surrenderWithdrawalLink.setName("_surrenderWithdrawalLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _surrenderWithdrawalLink;
	}

	private HyperLinkLabel getIncreaseDecreaseLimitsLink() {

		if (_increaseDecreaseLimitsLink == null) {
			try {
				_increaseDecreaseLimitsLink = new HyperLinkLabel(
				        "Increase/Decrease Limits", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T036X.htm");
				_increaseDecreaseLimitsLink
				        .setName("_increaseDecreaseLimitsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _increaseDecreaseLimitsLink;
	}

	private HyperLinkLabel getReinStatementLink() {

		if (_reinStatementLink == null) {
			try {
				_reinStatementLink = new HyperLinkLabel("Reinstatement",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T056E.htm");
				_reinStatementLink.setName("_reinStatementLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _reinStatementLink;
	}

	private HyperLinkLabel getMinimumCoverageLink() {

		if (_minimumCoverageLink == null) {
			try {
				_minimumCoverageLink = new HyperLinkLabel(
				        "Minimum Coverage Rules", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T013E.htm");
				_minimumCoverageLink.setName("_minimumCoverageLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _minimumCoverageLink;
	}

	private HyperLinkLabel getAnnualReproposalLink() {

		if (_annualReproposalLink == null) {
			try {
				_annualReproposalLink = new HyperLinkLabel(
				        "Annual Statement Projections", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T065E.htm");
				_annualReproposalLink.setName("_annualReproposalLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _annualReproposalLink;
	}

	private HyperLinkLabel getReproposalLink() {

		if (_reproposalLink == null) {
			try {
				_reproposalLink = new HyperLinkLabel("Reproposals", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T065E.htm");
				_reproposalLink.setName("_reproposalLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _reproposalLink;
	}

	private HyperLinkLabel getJointPlanProcessingLink() {

		if (_jointPlanProcessingLink == null) {
			try {
				_jointPlanProcessingLink = new HyperLinkLabel(
				        "Joint Plan Processing", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T088X.htm");
				_jointPlanProcessingLink.setName("_jointPlanProcessingLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _jointPlanProcessingLink;
	}

	private HyperLinkLabel getCashValueLink() {

		if (_cashValueLink == null) {
			try {
				_cashValueLink = new HyperLinkLabel(
				        "Cash Value per Thousand dollars", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T066X.htm#CSH_VAL_PER_THOUS");
				_cashValueLink.setName("_cashValueLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _cashValueLink;
	}

	private HyperLinkLabel getMortalityFactorsLink() {

		if (_mortalityFactorsLink == null) {
			try {
				_mortalityFactorsLink = new HyperLinkLabel(
				        "Canadian Mortality Factor", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T071X.htm");
				_mortalityFactorsLink.setName("_mortalityFactorsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _mortalityFactorsLink;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("planProcessingChk", getPlanProcessing());
		compMap.put("planProcessingLink", getPlanProcessingLink());
		compMap.put("costAverageSpecChk", getCostAverageSpec());
		compMap.put("costAverageSpecLink", getCostAverageSpecLink());
		compMap.put("loanSpecChk", getLoanSpec());
		compMap.put("loanSpecLink", getLoanSpecLink());
		compMap.put("preferredLoanSpecChk", getPreferredLoanSpec());
		compMap.put("preferredLoanSpecLink", getPreferredLoanSpecLink());
		compMap.put("loanLimitsChk", getLoanLimits());
		compMap.put("loanLimitsLink", getLoanLimitsLink());
		compMap.put("surrenderWithdrawalChk", getSurrenderWithdrawal());
		compMap.put("surrenderWithdrawalLink", getSurrenderWithdrawalLink());
		compMap.put("increaseDecreaseLimitsChk", getIncreaseDecreaseLimits());
		compMap.put("increaseDecreaseLimitsLink",
		        getIncreaseDecreaseLimitsLink());
		compMap.put("reinStatementChk", getReinStatement());
		compMap.put("reinStatementLink", getReinStatementLink());
		compMap.put("minimumCoverageChk", getMinimumCoverage());
		compMap.put("minimumCoverageLink", getMinimumCoverageLink());
		compMap.put("annualReproposalChk", getAnnualReproposal());
		compMap.put("annualReproposalLink", getAnnualReproposalLink());
		compMap.put("reproposalChk", getReproposal());
		compMap.put("reproposalLink", getReproposalLink());
		compMap.put("jointPlanProcessingChk", getJointPlanProcessing());
		compMap.put("jointPlanProcessingLink", getJointPlanProcessingLink());
		compMap.put("cashValueChk", getCashValue());
		compMap.put("cashValueLink", getCashValueLink());
		compMap.put("mortalityFactorsChk", getMortalityFactors());
		compMap.put("mortalityFactorsLink", getMortalityFactorsLink());
		return compMap;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("ULC_PlanFeature");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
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
				        .add((PLAN_PROCESSING + "-1-" + PLAN_PROCESSING + "- -B-U"));
			} else {
				tables
				        .remove((PLAN_PROCESSING + "-1-" + PLAN_PROCESSING + "- -B-U"));
			}
		} else if (checkBox.equals(_loanSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((LOAN_SPEC + "-1-" + LOAN_SPEC + "- -B-U"));
			} else {
				tables.remove((LOAN_SPEC + "-1-" + LOAN_SPEC + "- -B-U"));
			}
		} else if (checkBox.equals(_loanLimits)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((LOAN_LIMITS + "-1-" + LOAN_LIMITS + "- -B-U"));
			} else {
				tables.remove((LOAN_LIMITS + "-1-" + LOAN_LIMITS + "- -B-U"));
			}
		} else if (checkBox.equals(_increaseDecreaseLimits)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((INCREASE_DECREASE_LIMITS + "-1-"
				        + INCREASE_DECREASE_LIMITS + "- -B-U"));
			} else {
				tables.remove((INCREASE_DECREASE_LIMITS + "-1-"
				        + INCREASE_DECREASE_LIMITS + "- -B-U"));
			}
		} else if (checkBox.equals(_minimumCoverage)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((MINIMUM_COVERAGE + "-1-" + MINIMUM_COVERAGE + "- -B-U"));
			} else {
				tables
				        .remove((MINIMUM_COVERAGE + "-1-" + MINIMUM_COVERAGE + "- -B-U"));
			}
		} else if (checkBox.equals(_surrenderWithdrawal)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((SURRENDER_WITHDRAWAL + "-1-"
				                + SURRENDER_WITHDRAWAL + "- -B-U"));
			} else {
				tables.remove((SURRENDER_WITHDRAWAL + "-1-"
				        + SURRENDER_WITHDRAWAL + "- -B-U"));
			}
		} else if (checkBox.equals(_preferredLoanSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PREFERRED_LOAN_SPEC + "-1-" + PREFERRED_LOAN_SPEC + "- -B-U"));
			} else {
				tables.remove((PREFERRED_LOAN_SPEC + "-1-"
				        + PREFERRED_LOAN_SPEC + "- -B-U"));
			}
		} else if (checkBox.equals(_jointPlanProcessing)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((JOINT_PLAN_PROCESSING + "-1-"
				        + JOINT_PLAN_PROCESSING + "- -B-U"));
			} else {
				tables.remove((JOINT_PLAN_PROCESSING + "-1-"
				        + JOINT_PLAN_PROCESSING + "- -B-U"));
			}
		} else if (checkBox.equals(_reinStatement)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((REIN_STATEMENT + "-1-" + REIN_STATEMENT + "- -B-U"));
			} else {
				tables
				        .remove((REIN_STATEMENT + "-1-" + REIN_STATEMENT + "- -B-U"));
			}
		} else if (checkBox.equals(_annualReproposal)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((REPROPOSAL + "-1-" + REPROPOSAL + "- -B-U"));
			} else {
				tables.remove((REPROPOSAL + "-1-" + REPROPOSAL + "- -B-U"));
			}
		} else if (checkBox.equals(_reproposal)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((REPROPOSAL + "-1-" + REPROPOSAL + "-Z-B-U"));
			} else {
				tables.remove((REPROPOSAL + "-1-" + REPROPOSAL + "-Z-B-U"));
			}
		} else if (checkBox.equals(_costAverageSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((COST_AVERAGE_SPEC + "-1-" + COST_AVERAGE_SPEC + "- -B-U"));
			} else {
				tables
				        .remove((COST_AVERAGE_SPEC + "-1-" + COST_AVERAGE_SPEC + "- -B-U"));
			}
		} else if (checkBox.equals(_cashValue)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((CASH_VALUE + "-1-" + CASH_VALUE + "- -B-U"));
			} else {
				tables.remove((CASH_VALUE + "-1-" + CASH_VALUE + "- -B-U"));
			}
		} else if (checkBox.equals(_mortalityFactors)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((MORTALITY_FACTORS + "-1-" + MORTALITY_FACTORS + "- -B-U"));
			} else {
				tables
				        .remove((MORTALITY_FACTORS + "-1-" + MORTALITY_FACTORS + "- -B-U"));
			}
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

		getAnnualReproposal().setSelected(false);
		getCostAverageSpec().setSelected(false);
		getMinimumCoverage().setSelected(false);
		getPreferredLoanSpec().setSelected(false);
		getReinStatement().setSelected(false);
		getReproposal().setSelected(false);
		getIncreaseDecreaseLimits().setSelected(false);
		getJointPlanProcessing().setSelected(false);
		getLoanLimits().setSelected(false);
		getLoanSpec().setSelected(false);
		getPlanProcessing().setSelected(false);
		getSurrenderWithdrawal().setSelected(false);
		getCashValue().setSelected(false);
		getMortalityFactors().setSelected(false);

	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			ULC_PlanFeature aULC_PlanFeature;

			aULC_PlanFeature = new ULC_PlanFeature();
			frame.setContentPane(aULC_PlanFeature);
			frame.setSize(aULC_PlanFeature.getSize());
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
