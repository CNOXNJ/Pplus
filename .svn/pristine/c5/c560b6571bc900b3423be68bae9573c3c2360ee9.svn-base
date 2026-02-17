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

import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;
import com.csc.fsg.life.pw.client.wizards.clone.IWizardOptionalPanel;

/* Modifications: T0091 */

/**
 * Class PAY_PlanFeature
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PAY_PlanFeature extends JPanel implements ItemListener,
        IWizardOptionalPanel {

	private JCheckBox _costAverageSpec = null;

	private JCheckBox _benefitDesc = null;

	private JCheckBox _purchaseAssump = null;

	private JCheckBox _purchaseAssumpAge = null;

	private JCheckBox _availBenefitDesc = null;

	private JCheckBox _guarFloor = null;

	private JPanel _mainPanel = null;

	private HyperLinkLabel _costAverageSpecLink = null;

	private HyperLinkLabel _benefitDescLink = null;

	private HyperLinkLabel _purchaseAssumpLink = null;

	private HyperLinkLabel _purchaseAssumpAgeLink = null;

	private HyperLinkLabel _availBenefitDescLink = null;

	private HyperLinkLabel _guarFloorLink = null;

	public static final String COST_AVE_SPEC = "T0C5X";

	public static final String BENEFIT_DESC = "TW15X";

	public static final String PURCHASE_ASSUMP = "TW54X";

	public static final String PURCHASE_ASSUMP_AGE = "TW56X";

	public static final String AVAIL_BENEFIT_DESC = "TW57X";

	public static final String GUAR_FLOOR = "TW30X";

	public static final String PURCHASE_RATES = "TW58X";

	private StringBuffer tableNames = null;

	private static Log _log = PWClientLogManager.getLog();

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	/**
	 * Constructor PAY_PlanFeature
	 */

	public PAY_PlanFeature() {

		super();
		initialize();
	}

	/**
	 * Constructor PAY_PlanFeature
	 *
	 * @param applet
	 */

	public PAY_PlanFeature(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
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

	private JCheckBox getBenefitDesc() {

		if (_benefitDesc == null) {
			try {
				_benefitDesc = new JCheckBox();
				_benefitDesc.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _benefitDesc;
	}

	private JCheckBox getPurchaseAssump() {

		if (_purchaseAssump == null) {
			try {
				_purchaseAssump = new JCheckBox();
				_purchaseAssump.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _purchaseAssump;
	}

	private JCheckBox getPurchaseAssumpAge() {

		if (_purchaseAssumpAge == null) {
			try {
				_purchaseAssumpAge = new JCheckBox();
				_purchaseAssumpAge.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _purchaseAssumpAge;
	}

	private JCheckBox getAvailBenefitDesc() {

		if (_availBenefitDesc == null) {
			try {
				_availBenefitDesc = new JCheckBox();
				_availBenefitDesc.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _availBenefitDesc;
	}

	private JCheckBox getGuarFloor() {

		if (_guarFloor == null) {
			try {
				_guarFloor = new JCheckBox();
				_guarFloor.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _guarFloor;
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

	private HyperLinkLabel getBenefitDescLink() {

		if (_benefitDescLink == null) {
			try {
				_benefitDescLink = new HyperLinkLabel("Benefit Descriptors",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TW15X.htm");
				_benefitDescLink.setName("_benefitDescLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _benefitDescLink;
	}

	private HyperLinkLabel getPurchaseAssumpLink() {

		if (_purchaseAssumpLink == null) {
			try {
				_purchaseAssumpLink = new HyperLinkLabel(
				        "Purchase Assumptions", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TW54X.htm");
				_purchaseAssumpLink.setName("_purchaseAssumpLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _purchaseAssumpLink;
	}

	private HyperLinkLabel getPurchaseAssumpAgeLink() {

		if (_purchaseAssumpAgeLink == null) {
			try {
				_purchaseAssumpAgeLink = new HyperLinkLabel(
				        "Purchase Assumptions Age", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TW56X.htm");
				_purchaseAssumpAgeLink.setName("_purchaseAssumpAgeLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _purchaseAssumpAgeLink;
	}

	private HyperLinkLabel getAvailBenefitDescLink() {

		if (_availBenefitDescLink == null) {
			try {
				_availBenefitDescLink = new HyperLinkLabel(
				        "Available Benefit Descriptors", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TW57X.htm");
				_availBenefitDescLink.setName("_availBenefitDescLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _availBenefitDescLink;
	}

	private HyperLinkLabel getGuarFloorLink() {

		if (_guarFloorLink == null) {
			try {
				_guarFloorLink = new HyperLinkLabel("Guaranteed Floor",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TW30X.htm");
				_guarFloorLink.setName("_guarFloorLink ");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _guarFloorLink;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("PAY_PlanFeature.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("costAverageSpecChk", getCostAverageSpec());
		compMap.put("costAverageSpecLink", getCostAverageSpecLink());
		compMap.put("benefitDescChk", getBenefitDesc());
		compMap.put("benefitDescLink", getBenefitDescLink());
		compMap.put("purchaseAssumpChk", getPurchaseAssump());
		compMap.put("purchaseAssumpLink", getPurchaseAssumpLink());
		compMap.put("purchaseAssumpAgeChk", getPurchaseAssumpAge());
		compMap.put("purchaseAssumpAgeLink", getPurchaseAssumpAgeLink());
		compMap.put("availBenefitDescChk", getAvailBenefitDesc());
		compMap.put("availBenefitDescLink", getAvailBenefitDescLink());
		compMap.put("guarFloorChk", getGuarFloor());
		compMap.put("guarFloorLink", getGuarFloorLink());
		return compMap;
	}

	private void handleException(Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("PAY_PlanFeature");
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

		if (checkBox.equals(_costAverageSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((COST_AVE_SPEC + "-1-" + COST_AVE_SPEC + "- -B-A"));
			} else {
				tables
				        .remove((COST_AVE_SPEC + "-1-" + COST_AVE_SPEC + "- -B-A"));
			}
		} else if (checkBox.equals(_benefitDesc)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((BENEFIT_DESC + "-1-" + BENEFIT_DESC + "- -W-A"));
			} else {
				tables.remove((BENEFIT_DESC + "-1-" + BENEFIT_DESC + "- -W-A"));
			}
		} else if (checkBox.equals(_purchaseAssump)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PURCHASE_ASSUMP + "-1-" + PURCHASE_ASSUMP + "- -W-A"));
			} else {
				tables
				        .remove((PURCHASE_ASSUMP + "-1-" + PURCHASE_ASSUMP + "- -W-A"));
			}
		} else if (checkBox.equals(_purchaseAssumpAge)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((PURCHASE_ASSUMP_AGE + "-1-" + PURCHASE_ASSUMP_AGE + "- -W-A"));
			} else {
				tables.remove((PURCHASE_ASSUMP_AGE + "-1-"
				        + PURCHASE_ASSUMP_AGE + "- -W-A"));
			}
		} else if (checkBox.equals(_availBenefitDesc)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((AVAIL_BENEFIT_DESC + "-1-" + AVAIL_BENEFIT_DESC + "- -W-A"));
				tables
				        .add((AVAIL_BENEFIT_DESC + "-2-" + PURCHASE_RATES + "- -W-A"));
			} else {
				tables
				        .remove((AVAIL_BENEFIT_DESC + "-1-"
				                + AVAIL_BENEFIT_DESC + "- -W-A"));
				tables
				        .remove((AVAIL_BENEFIT_DESC + "-2-" + PURCHASE_RATES + "- -W-A"));
			}
		} else if (checkBox.equals(_guarFloor)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((GUAR_FLOOR + "-1-" + GUAR_FLOOR + "- -W-A"));
			} else {
				tables.remove((GUAR_FLOOR + "-1-" + GUAR_FLOOR + "- -W-A"));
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
		getCostAverageSpec().setSelected(false);
		getBenefitDesc().setSelected(false);
		getPurchaseAssump().setSelected(false);
		getPurchaseAssumpAge().setSelected(false);
		getAvailBenefitDesc().setSelected(false);
		getGuarFloor().setSelected(false);
	}

	public String getCategory() {
		return "Plan Feature";
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(String[] args) {

		try {
			JFrame frame = new JFrame();
			PAY_PlanFeature aClonePlan;

			aClonePlan = new PAY_PlanFeature();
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
