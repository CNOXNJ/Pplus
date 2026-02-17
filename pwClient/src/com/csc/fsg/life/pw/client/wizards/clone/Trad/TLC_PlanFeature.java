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

import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;

/* Modifications: T0091 */

/**
 * Class TLC_PlanFeature
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TLC_PlanFeature extends JPanel implements ItemListener {

	private JCheckBox _planProcessing = null;

	private JCheckBox _increaseDecreaseLimits = null;

	private JCheckBox _loanSpec = null;

	private JCheckBox _loanLimits = null;

	private JCheckBox _cashValue = null;

	private JCheckBox _formsDescription = null;

	private JCheckBox _statCompany = null;

	private JCheckBox _jointPlanProcessing = null;

	private JCheckBox _dividendSpec = null;

	private JCheckBox _commissionSpec = null;

	private JCheckBox _deathBenifit = null;

	private JCheckBox _dividendPolicy = null;

	private JCheckBox _priorityUsage = null;

	private HyperLinkLabel _planProcessingLink = null;

	private HyperLinkLabel _increaseDecreaseLimitsLink = null;

	private HyperLinkLabel _loanSpecLink = null;

	private HyperLinkLabel _loanLimitsLink = null;

	private HyperLinkLabel _cashValueLink = null;

	private HyperLinkLabel _formsDescriptionLink = null;

	private HyperLinkLabel _statCompanyLink = null;

	private HyperLinkLabel _jointPlanProcessingLink = null;

	private HyperLinkLabel _dividendSpecLink = null;

	private HyperLinkLabel _commissionSpecLink = null;

	private HyperLinkLabel _deathBenifitLink = null;

	private HyperLinkLabel _dividendPolicyLink = null;

	private HyperLinkLabel _priorityUsageLink = null;

	public static final String PLAN_PROCESSING = "TT04T";

	public static final String INCREASE_DECREASE_LIMITS = "T036X";

	public static final String LOAN_SPEC = "T038X";

	public static final String LOAN_LIMITS = "T039X";

	public static final String CASH_VALUE = "T066X";

	public static final String FORMS_DESC = "TT82T";

	public static final String STATUATORY_COMPANY = "TT84T";

	public static final String JOINT_PLAN_PROCESSING = "T088X";

	public static final String DIVIDEND_SPEC = "TTB3T";

	public static final String COMMISSION_SPEC = "TTB5T";

	public static final String DEATH_BENIFIT = "T085X";

	public static final String DIVIDEND_COST_POLICY = "TTC1T";

	public static final String PRIORITY_USAGE = "TTC7T";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private JPanel _mainPanel = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor TLC_PlanFeature
	 */

	public TLC_PlanFeature() {

		super();
		initialize();
	}

	/**
	 * Constructor TLC_PlanFeature
	 *
	 * @param applet
	 */

	public TLC_PlanFeature(ProductWizardApplet applet) {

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

	private JCheckBox getFormsDescription() {

		if (_formsDescription == null) {
			try {
				_formsDescription = new JCheckBox();
				_formsDescription.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _formsDescription;
	}

	private JCheckBox getStatCompany() {

		if (_statCompany == null) {
			try {
				_statCompany = new JCheckBox();
				_statCompany.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _statCompany;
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

	private JCheckBox getDividendSpec() {

		if (_dividendSpec == null) {
			try {
				_dividendSpec = new JCheckBox();
				_dividendSpec.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _dividendSpec;
	}

	private JCheckBox getCommissionSpec() {

		if (_commissionSpec == null) {
			try {
				_commissionSpec = new JCheckBox();
				_commissionSpec.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _commissionSpec;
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

	private JCheckBox getDividendPolicy() {

		if (_dividendPolicy == null) {
			try {
				_dividendPolicy = new JCheckBox();
				_dividendPolicy.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _dividendPolicy;
	}

	private JCheckBox getPriorityUsage() {

		if (_priorityUsage == null) {
			try {
				_priorityUsage = new JCheckBox();
				_priorityUsage.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _priorityUsage;
	}

	private HyperLinkLabel getPlanProcessingLink() {

		if (_planProcessingLink == null) {
			try {
				_planProcessingLink = new HyperLinkLabel(
				        "Plan Processing Features", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT04T.htm");
				_planProcessingLink.setName("_planProcessingLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _planProcessingLink;
	}

	private HyperLinkLabel getIncreaseDecreaseLimitsLink() {

		if (_increaseDecreaseLimitsLink == null) {
			try {
				_increaseDecreaseLimitsLink = new HyperLinkLabel(
				        "Face Amount Increase/Decrease", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T036X.htm");
				_increaseDecreaseLimitsLink
				        .setName("_increaseDecreaseLimitsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _increaseDecreaseLimitsLink;
	}

	private HyperLinkLabel getLoanSpecLink() {

		if (_loanSpecLink == null) {
			try {
				_loanSpecLink = new HyperLinkLabel("Loan Processing", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT38T.htm");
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
				_loanLimitsLink = new HyperLinkLabel("Loan Limit Rules",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT39T.htm");
				_loanLimitsLink.setName("_loanLimitsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _loanLimitsLink;
	}

	private HyperLinkLabel getCashValueLink() {

		if (_cashValueLink == null) {
			try {
				_cashValueLink = new HyperLinkLabel("Guaranteed Cash Values",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT66T.htm");
				_cashValueLink.setName("_cashValueLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _cashValueLink;
	}

	private HyperLinkLabel getFormsDescriptionLink() {

		if (_formsDescriptionLink == null) {
			try {
				_formsDescriptionLink = new HyperLinkLabel("Policy Forms",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT82T.htm");
				_formsDescriptionLink.setName("_formsDescriptionLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _formsDescriptionLink;
	}

	private HyperLinkLabel getStatCompanyLink() {

		if (_statCompanyLink == null) {
			try {
				_statCompanyLink = new HyperLinkLabel("Statuatory Companies",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT84T.htm");
				_statCompanyLink.setName("_statCompanyLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _statCompanyLink;
	}

	private HyperLinkLabel getJointPlanProcessingLink() {

		if (_jointPlanProcessingLink == null) {
			try {
				_jointPlanProcessingLink = new HyperLinkLabel(
				        "Joint Plan Processing", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT88T.htm");
				
				_jointPlanProcessingLink.setName("_jointPlanProcessingLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _jointPlanProcessingLink;
	}

	private HyperLinkLabel getDividendSpecLink() {

		if (_dividendSpecLink == null) {
			try {
				_dividendSpecLink = new HyperLinkLabel("Dividend Options",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TTB3T.htm");
				_dividendSpecLink.setName("_dividendSpecLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _dividendSpecLink;
	}

	private HyperLinkLabel getCommissionSpecLink() {

		if (_commissionSpecLink == null) {
			try {
				_commissionSpecLink = new HyperLinkLabel(
				        "Traditional Commission", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TTB5T.htm");
				_commissionSpecLink.setName("_commissionSpecLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _commissionSpecLink;
	}

	private HyperLinkLabel getDividendPolicyLink() {

		if (_dividendPolicyLink == null) {
			try {
				_dividendPolicyLink = new HyperLinkLabel(
				        "Dividend Transaction", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TTC1T.htm");

				_dividendPolicyLink.setName("_dividendPolicyLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _dividendPolicyLink;
	}

	private HyperLinkLabel getDeathBenifitLink() {

		if (_deathBenifitLink == null) {
			try {
				_deathBenifitLink = new HyperLinkLabel("Death Benefit",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TTB8T.htm");

				_deathBenifitLink.setName("_deathBenifitLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _deathBenifitLink;
	}

	private HyperLinkLabel getPriorityUsageLink() {

		if (_priorityUsageLink == null) {
			try {
				_priorityUsageLink = new HyperLinkLabel("Order of Prioriy",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TTC7T.htm");

				_priorityUsageLink.setName("_priorityUsageLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _priorityUsageLink;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("planProcessingChk", getPlanProcessing());
		compMap.put("planProcessingLink", getPlanProcessingLink());
		compMap.put("increaseDecreaseLimitsChk", getIncreaseDecreaseLimits());
		compMap.put("increaseDecreaseLimitsLink",
		        getIncreaseDecreaseLimitsLink());
		compMap.put("loanSpecChk", getLoanSpec());
		compMap.put("loanSpecLink", getLoanSpecLink());
		compMap.put("loanLimitsChk", getLoanLimits());
		compMap.put("loanLimitsLink", getLoanLimitsLink());
		compMap.put("cashValueChk", getCashValue());
		compMap.put("cashValueLink", getCashValueLink());
		compMap.put("formsDescriptionChk", getFormsDescription());
		compMap.put("formsDescriptionLink", getFormsDescriptionLink());
		compMap.put("statCompanyChk", getStatCompany());
		compMap.put("statCompanyLink", getStatCompanyLink());
		compMap.put("jointPlanProcessingChk", getJointPlanProcessing());
		compMap.put("jointPlanProcessingLink", getJointPlanProcessingLink());
		compMap.put("dividendSpecChk", getDividendSpec());
		compMap.put("dividendSpecLink", getDividendSpecLink());
		compMap.put("commissionSpecChk", getCommissionSpec());
		compMap.put("commissionSpecLink", getCommissionSpecLink());
		compMap.put("dividendPolicyChk", getDividendPolicy());
		compMap.put("dividendPolicyLink", getDividendPolicyLink());
		compMap.put("deathBenifitChk", getDeathBenifit());
		compMap.put("deathBenifitLink", getDeathBenifitLink());
		compMap.put("priorityUsageChk", getPriorityUsage());
		compMap.put("priorityUsageLink", getPriorityUsageLink());
		return compMap;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("TLC_PlanFeature.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("TLC_PlanFeature");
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
				        .add((PLAN_PROCESSING + "-1-" + PLAN_PROCESSING + "- -B-T"));
			} else {
				tables
				        .remove((PLAN_PROCESSING + "-1-" + PLAN_PROCESSING + "- -B-T"));
			}
		} else if (checkBox.equals(_loanSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((LOAN_SPEC + "-1-" + LOAN_SPEC + "- -B-T"));
			} else {
				tables.remove((LOAN_SPEC + "-1-" + LOAN_SPEC + "- -B-T"));
			}
		} else if (checkBox.equals(_loanLimits)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((LOAN_LIMITS + "-1-" + LOAN_LIMITS + "- -B-T"));
			} else {
				tables.remove((LOAN_LIMITS + "-1-" + LOAN_LIMITS + "- -B-T"));
			}
		} else if (checkBox.equals(_increaseDecreaseLimits)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((INCREASE_DECREASE_LIMITS + "-1-"
				        + INCREASE_DECREASE_LIMITS + "- -B-T"));
			} else {
				tables.remove((INCREASE_DECREASE_LIMITS + "-1-"
				        + INCREASE_DECREASE_LIMITS + "- -B-T"));
			}
		} else if (checkBox.equals(_cashValue)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((CASH_VALUE + "-1-" + CASH_VALUE + "- -B-T"));
			} else {
				tables.remove((CASH_VALUE + "-1-" + CASH_VALUE + "- -B-T"));
			}
		} else if (checkBox.equals(_formsDescription)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((FORMS_DESC + "-1-" + FORMS_DESC + "- -B-T"));
			} else {
				tables.remove((FORMS_DESC + "-1-" + FORMS_DESC + "- -B-T"));
			}
		} else if (checkBox.equals(_statCompany)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((STATUATORY_COMPANY + "-1-" + STATUATORY_COMPANY + "- -B-T"));
			} else {
				tables
				        .remove((STATUATORY_COMPANY + "-1-"
				                + STATUATORY_COMPANY + "- -B-T"));
			}
		} else if (checkBox.equals(_jointPlanProcessing)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((JOINT_PLAN_PROCESSING + "-1-"
				        + JOINT_PLAN_PROCESSING + "- -B-T"));
			} else {
				tables.remove((JOINT_PLAN_PROCESSING + "-1-"
				        + JOINT_PLAN_PROCESSING + "- -B-T"));
			}
		} else if (checkBox.equals(_dividendSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((DIVIDEND_SPEC + "-1-" + DIVIDEND_SPEC + "- -B-T"));
			} else {
				tables
				        .remove((DIVIDEND_SPEC + "-1-" + DIVIDEND_SPEC + "- -B-T"));
			}
		} else if (checkBox.equals(_commissionSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((COMMISSION_SPEC + "-1-" + COMMISSION_SPEC + "- -B-T"));
			} else {
				tables
				        .remove((COMMISSION_SPEC + "-1-" + COMMISSION_SPEC + "- -B-T"));
			}
		} else if (checkBox.equals(_deathBenifit)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((DEATH_BENIFIT + "-1-" + DEATH_BENIFIT + "- -B-T"));
			} else {
				tables
				        .remove((DEATH_BENIFIT + "-1-" + DEATH_BENIFIT + "- -B-T"));
			}
		} else if (checkBox.equals(_dividendPolicy)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((DIVIDEND_COST_POLICY + "-1-"
				                + DIVIDEND_COST_POLICY + "- -B-T"));
			} else {
				tables.remove((DIVIDEND_COST_POLICY + "-1-"
				        + DIVIDEND_COST_POLICY + "- -B-T"));
			}
		} else if (checkBox.equals(_priorityUsage)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PRIORITY_USAGE + "-1-" + PRIORITY_USAGE + "- -B-T"));
			} else {
				tables
				        .remove((PRIORITY_USAGE + "-1-" + PRIORITY_USAGE + "- -B-T"));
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

		getCashValue().setSelected(false);
		getCommissionSpec().setSelected(false);
		getDeathBenifit().setSelected(false);
		getDividendPolicy().setSelected(false);
		getDividendSpec().setSelected(false);
		getFormsDescription().setSelected(false);
		getIncreaseDecreaseLimits().setSelected(false);
		getJointPlanProcessing().setSelected(false);
		getLoanLimits().setSelected(false);
		getLoanSpec().setSelected(false);
		getPlanProcessing().setSelected(false);
		getPriorityUsage().setSelected(false);
		getStatCompany().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			TLC_PlanFeature aTLC_PlanFeature;

			aTLC_PlanFeature = new TLC_PlanFeature();
			frame.setContentPane(aTLC_PlanFeature);
			frame.setSize(aTLC_PlanFeature.getSize());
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
