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
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;

/* Modifications: T0091 */

/**
 * Class TLR_PlanFeature
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TLR_PlanFeature extends JPanel implements ItemListener {

	private JCheckBox _formsDescription = null;

	private JCheckBox _statCompany = null;

	private JCheckBox _commissionSpec = null;

	private JCheckBox _declaredDividends = null;

	private JCheckBox _jointPlanProcessing = null;

	public static final String FORMS_DESC = "TT82T";

	public static final String STATUATORY_COMPANY = "TT84T";

	public static final String JOINT_PLAN_PROCESSING = "T088X";

	public static final String COMMISSION_SPEC = "TTB5T";

	public static final String DECLARED_DIVIDENDS = "TTB4T";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private JPanel _mainPanel;

	private HyperLinkLabel _formsDescriptionLbl;

	private HyperLinkLabel _statCompanyLbl;

	private HyperLinkLabel _commissionSpecLbl;

	private HyperLinkLabel _decalredDividendsLbl;

	private HyperLinkLabel _jointPlanProcessingLbl;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor TLR_PlanFeature
	 */

	public TLR_PlanFeature() {

		super();
		initialize();
	}

	/**
	 * Constructor TLR_PlanFeature
	 *
	 * @param applet
	 */

	public TLR_PlanFeature(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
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

	private JCheckBox getDeclaredDividends() {

		if (_declaredDividends == null) {
			try {
				_declaredDividends = new JCheckBox();
				_declaredDividends.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _declaredDividends;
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

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("TLR_PlanFeature.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("policyFormsChk", getFormsDescription());
		compMap.put("policyFormsLink", getFormsDescriptionLbl());
		compMap.put("statCompaniesChk", getStatCompany());
		compMap.put("statCompaniesLink", getStatCompanyLbl());
		compMap.put("tradCommChk", getCommissionSpec());
		compMap.put("tradCommLink", getCommissionSpecLbl());
		compMap.put("dividendAmtChk", getDeclaredDividends());
		compMap.put("dividendAmtLink", getDeclaredDividendsLbl());
		compMap.put("jointPlanProcessingChk", getJointPlanProcessing());
		compMap.put("jointPlanProcessingLink", getJointPlanProcessingLbl());
		return compMap;
	}

	private HyperLinkLabel getFormsDescriptionLbl() {

		if (_formsDescriptionLbl == null) {
			try {
				_formsDescriptionLbl = new HyperLinkLabel("Policy Forms",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT82T.htm");
				_formsDescriptionLbl.setName("formsDescriptionLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _formsDescriptionLbl;
	}

	private HyperLinkLabel getStatCompanyLbl() {

		if (_statCompanyLbl == null) {
			try {
				_statCompanyLbl = new HyperLinkLabel("Statuatory Companies",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT84T.htm");
				_statCompanyLbl.setName("statCompanyLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _statCompanyLbl;
	}

	private HyperLinkLabel getCommissionSpecLbl() {

		if (_commissionSpecLbl == null) {
			try {
				_commissionSpecLbl = new HyperLinkLabel(
				        "Traditional Commission", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TTB5T.htm");
				_commissionSpecLbl.setName("commissionSpecLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _commissionSpecLbl;
	}

	private HyperLinkLabel getDeclaredDividendsLbl() {

		if (_decalredDividendsLbl == null) {
			try {
				_decalredDividendsLbl = new HyperLinkLabel("Dividend Amounts",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TTB4T.htm");
				_decalredDividendsLbl.setName("decalredDividendsLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _decalredDividendsLbl;
	}

	private HyperLinkLabel getJointPlanProcessingLbl() {

		if (_jointPlanProcessingLbl == null) {
			try {
				_jointPlanProcessingLbl = new HyperLinkLabel(
				        "Joint Plan Processing", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT88T.htm");

				_jointPlanProcessingLbl.setName("jointPlanProcessingLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _jointPlanProcessingLbl;
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("TLR_PlanFeature");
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

		if (checkBox.equals(_formsDescription)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((FORMS_DESC + "-1-" + FORMS_DESC + "- -R-T"));
			} else {
				tables.remove((FORMS_DESC + "-1-" + FORMS_DESC + "- -R-T"));
			}
		} else if (checkBox.equals(_statCompany)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((STATUATORY_COMPANY + "-1-" + STATUATORY_COMPANY + "- -R-T"));
			} else {
				tables
				        .remove((STATUATORY_COMPANY + "-1-"
				                + STATUATORY_COMPANY + "- -R-T"));
			}
		} else if (checkBox.equals(_jointPlanProcessing)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((JOINT_PLAN_PROCESSING + "-1-"
				        + JOINT_PLAN_PROCESSING + "- -R-T"));
			} else {
				tables.remove((JOINT_PLAN_PROCESSING + "-1-"
				        + JOINT_PLAN_PROCESSING + "- -R-T"));
			}
		} else if (checkBox.equals(_declaredDividends)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((DECLARED_DIVIDENDS + "-1-" + DECLARED_DIVIDENDS + "-D-R-T"));
			} else {
				tables
				        .remove((DECLARED_DIVIDENDS + "-1-"
				                + DECLARED_DIVIDENDS + "-D-R-T"));
			}
		} else if (checkBox.equals(_commissionSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((COMMISSION_SPEC + "-1-" + COMMISSION_SPEC + "- -R-T"));
			} else {
				tables
				        .remove((COMMISSION_SPEC + "-1-" + COMMISSION_SPEC + "- -R-T"));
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

		getCommissionSpec().setSelected(false);
		getDeclaredDividends().setSelected(false);
		getFormsDescription().setSelected(false);
		getJointPlanProcessing().setSelected(false);
		getStatCompany().setSelected(false);
	}
}
