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
 * Class AC_NewBusiness
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class AC_NewBusiness extends JPanel implements ItemListener {

	private JCheckBox _planBenifit = null;

	private JCheckBox _requirements = null;

	private JCheckBox _requirementMnemonic = null;

	private HyperLinkLabel _planBenifitLink = null;

	private HyperLinkLabel _requirementsLink = null;

	private HyperLinkLabel _requirementMnemonicLink = null;

	public static final String PLAN_BENIFIT = "TE04Z";

	public static final String REQUIREMENTS = "TEC5Z";

	public static final String REQUIREMENT_MNEMONIC = "TED7Z";

	private JPanel _mainPanel = null;

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor AC_NewBusiness
	 */

	public AC_NewBusiness() {

		super();
		initialize();
	}

	/**
	 * Constructor AC_NewBusiness
	 *
	 * @param applet
	 */

	public AC_NewBusiness(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getPlanBenifit() {

		if (_planBenifit == null) {
			try {
				_planBenifit = new JCheckBox();
				_planBenifit.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _planBenifit;
	}

	private JCheckBox getRequirements() {

		if (_requirements == null) {
			try {
				_requirements = new JCheckBox();
				_requirements.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _requirements;
	}

	private JCheckBox getRequirementMnemonic() {

		if (_requirementMnemonic == null) {
			try {
				_requirementMnemonic = new JCheckBox();
				_requirementMnemonic.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _requirementMnemonic;
	}

	private HyperLinkLabel getPlanBenifitLink() {

		if (_planBenifitLink == null) {
			try {
				_planBenifitLink = new HyperLinkLabel(
				        "Underwriting Requirements", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TE04Z.htm");
				_planBenifitLink.setName("_planBenifitLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _planBenifitLink;
	}

	private HyperLinkLabel getRequirementsLink() {

		if (_requirementsLink == null) {
			try {
				_requirementsLink = new HyperLinkLabel("Replacement Codes",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TEC5Z.htm");
				_requirementsLink.setName("_requirementsLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _requirementsLink;
	}

	private HyperLinkLabel getRequirementMnemonicLink() {

		if (_requirementMnemonicLink == null) {
			try {
				_requirementMnemonicLink = new HyperLinkLabel("Restrict Code",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TED7Z.htm");
				_requirementMnemonicLink.setName("_requirementMnemonicLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _requirementMnemonicLink;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("AC_NewBusiness.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("underRqtChk", getPlanBenifit());
		compMap.put("underRqtLink", getPlanBenifitLink());
		compMap.put("rpCodeChk", getRequirements());
		compMap.put("rpCodeLink", getRequirementsLink());
		compMap.put("rstCodeChk", getRequirementMnemonic());
		compMap.put("rstCodeLink", getRequirementMnemonicLink());
		return compMap;
	}

	private void handleException(Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("AC_NewBusiness");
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

		if (checkBox.equals(_planBenifit)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((PLAN_BENIFIT + "-1-" + PLAN_BENIFIT + "- -B-A"));
			} else {
				tables.remove((PLAN_BENIFIT + "-1-" + PLAN_BENIFIT + "- -B-A"));
			}
		} else if (checkBox.equals(_requirements)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((REQUIREMENTS + "-1-" + REQUIREMENTS + "-M-B-A"));
				tables.add((REQUIREMENTS + "-1-" + REQUIREMENTS + "-F-B-A"));
			} else {
				tables.remove((REQUIREMENTS + "-1-" + REQUIREMENTS + "-M-B-A"));
				tables.remove((REQUIREMENTS + "-1-" + REQUIREMENTS + "-F-B-A"));
			}
		} else if (checkBox.equals(_requirementMnemonic)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((REQUIREMENT_MNEMONIC + "-1-"
				                + REQUIREMENT_MNEMONIC + "- -B-A"));
			} else {
				tables.remove((REQUIREMENT_MNEMONIC + "-1-"
				        + REQUIREMENT_MNEMONIC + "- -B-A"));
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

		getPlanBenifit().setSelected(false);
		getRequirements().setSelected(false);
		getRequirementMnemonic().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(String[] args) {

		try {
			JFrame frame = new JFrame();
			AC_NewBusiness aTLC_Tax;

			aTLC_Tax = new AC_NewBusiness();
			frame.setContentPane(aTLC_Tax);
			frame.setSize(aTLC_Tax.getSize());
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
