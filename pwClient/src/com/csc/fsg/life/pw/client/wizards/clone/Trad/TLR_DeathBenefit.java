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
 * Class TLR_DeathBenefit
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TLR_DeathBenefit extends JPanel implements ItemListener {

	private JCheckBox _spouseDBUValues = null;

	private JCheckBox _childDBUValues = null;

	public static final String DEATH_BENEFIT_UNIT_VALUES = "T085X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private HyperLinkLabel _spouseDBUVLbl;

	private HyperLinkLabel _childDBUVLbl;

	private JPanel _mainPanel;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor TLR_DeathBenefit
	 */

	public TLR_DeathBenefit() {

		super();
		initialize();
	}

	/**
	 * Constructor TLR_DeathBenefit
	 *
	 * @param applet
	 */

	public TLR_DeathBenefit(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private JCheckBox getSpouseDBUValues() {

		if (_spouseDBUValues == null) {
			try {
				_spouseDBUValues = new JCheckBox();
				_spouseDBUValues.addItemListener(this);

			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _spouseDBUValues;
	}

	private JCheckBox getChildDBUValues() {

		if (_childDBUValues == null) {
			try {
				_childDBUValues = new JCheckBox();
				_childDBUValues.addItemListener(this);

			} catch (java.lang.Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _childDBUValues;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("TLR_DeathBenefit.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private HyperLinkLabel getSpouseDBUVLink() {

		if (_spouseDBUVLbl == null) {
			try {
				_spouseDBUVLbl = new HyperLinkLabel(
				        "Death Benefit Unit Values", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TTB8T.htm");
				_spouseDBUVLbl.setName("spouseDBUVLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _spouseDBUVLbl;
	}

	private HyperLinkLabel getChildDBULink() {

		if (_childDBUVLbl == null) {
			try {
				_childDBUVLbl = new HyperLinkLabel("Death Benefit Unit Values",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TTB8T.htm");

				_childDBUVLbl.setName("childDBUVLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _childDBUVLbl;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("deathBenefitUnitValueChk", getSpouseDBUValues());
		compMap.put("deathBenefitUnitValueLink", getSpouseDBUVLink());
		compMap.put("deathBenefitUnitValueChildChk", getChildDBUValues());
		compMap.put("deathBenefitUnitValueChildLink", getChildDBULink());
		return compMap;
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("TLR_DeathBenefit");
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

		if (checkBox.equals(_spouseDBUValues)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((DEATH_BENEFIT_UNIT_VALUES + "-1-"
				        + DEATH_BENEFIT_UNIT_VALUES + "-A-R-T"));
			} else {
				tables.remove((DEATH_BENEFIT_UNIT_VALUES + "-1-"
				        + DEATH_BENEFIT_UNIT_VALUES + "-A-R-T"));
			}
		} else if (checkBox.equals(_childDBUValues)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((DEATH_BENEFIT_UNIT_VALUES + "-1-"
				        + DEATH_BENEFIT_UNIT_VALUES + "- -R-T"));
			} else {
				tables.remove((DEATH_BENEFIT_UNIT_VALUES + "-1-"
				        + DEATH_BENEFIT_UNIT_VALUES + "- -R-T"));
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

		getSpouseDBUValues().setSelected(false);
		getChildDBUValues().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			TLR_DeathBenefit aDeathBenefit;

			aDeathBenefit = new TLR_DeathBenefit();
			frame.setContentPane(aDeathBenefit);
			frame.setSize(aDeathBenefit.getSize());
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
