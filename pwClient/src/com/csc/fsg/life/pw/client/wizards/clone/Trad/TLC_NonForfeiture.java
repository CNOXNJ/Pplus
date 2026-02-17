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
 * Class TLC_NonForfeiture
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TLC_NonForfeiture extends JPanel implements ItemListener {

	private JCheckBox _conservation = null;

	private JCheckBox _mortality = null;

	private JCheckBox _policyFees = null;

	private HyperLinkLabel _conservationLink = null;

	private HyperLinkLabel _mortalityLink = null;

	private HyperLinkLabel _policyFeesLink = null;

	private JPanel _mainPanel = null;

	public static final String CONSERVATION = "TT81T";

	public static final String MORTALITY_FACTORS = "T071X";

	public static final String POLICY_FEES = "TT76T";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor TLC_NonForfeiture
	 */

	public TLC_NonForfeiture() {

		super();
		initialize();
	}

	/**
	 * Constructor TLC_NonForfeiture
	 *
	 * @param applet
	 */

	public TLC_NonForfeiture(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getConservation() {

		if (_conservation == null) {
			try {
				_conservation = new JCheckBox();
				_conservation.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _conservation;
	}

	private JCheckBox getMortality() {

		if (_mortality == null) {
			try {
				_mortality = new JCheckBox();
				_mortality.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _mortality;
	}

	private JCheckBox getPolicyFees() {

		if (_policyFees == null) {
			try {
				_policyFees = new JCheckBox();
				_policyFees.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _policyFees;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("TLC_NonForfeiture");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("TLC_NonForfeiture.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private HyperLinkLabel getConservationLink() {

		if (_conservationLink == null) {
			try {
				_conservationLink = new HyperLinkLabel("Lapsation/NFO",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT81T.htm");
				_conservationLink.setName("_conservationLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _conservationLink;
	}

	private HyperLinkLabel getMortalityLink() {

		if (_mortalityLink == null) {
			try {
				_mortalityLink = new HyperLinkLabel("Tabular Method", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T071X.htm");
				_mortalityLink.setName("_mortalityLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _mortalityLink;
	}

	private HyperLinkLabel getPolicyFeesLink() {

		if (_policyFeesLink == null) {
			try {
				_policyFeesLink = new HyperLinkLabel("Calculated Method",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT76T.htm");
				_policyFeesLink.setName("_policyFeesLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _policyFeesLink;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("conservationChk", getConservation());
		compMap.put("conservationLink", getConservationLink());
		compMap.put("mortalityChk", getMortality());
		compMap.put("mortalityLink", getMortalityLink());
		compMap.put("policyFeesChk", getPolicyFees());
		compMap.put("policyFeesLink", getPolicyFeesLink());
		return compMap;
	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) { // WMA TT SPR# 273

		JCheckBox checkBox = (JCheckBox) e.getSource();

		if (checkBox.equals(_conservation)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((CONSERVATION + "-1-" + CONSERVATION + "- -B-T"));
			} else {
				tables.remove((CONSERVATION + "-1-" + CONSERVATION + "- -B-T"));
			}
		} else if (checkBox.equals(_mortality)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((MORTALITY_FACTORS + "-1-" + MORTALITY_FACTORS + "- -B-T"));
			} else {
				tables
				        .remove((MORTALITY_FACTORS + "-1-" + MORTALITY_FACTORS + "- -B-T"));
			}
		} else if (checkBox.equals(_policyFees)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((POLICY_FEES + "-1-" + POLICY_FEES + "- -B-T"));
			} else {
				tables.remove((POLICY_FEES + "-1-" + POLICY_FEES + "- -B-T"));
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

		getConservation().setSelected(false);
		getMortality().setSelected(false);
		getPolicyFees().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			TLC_NonForfeiture aTLC_NonForfeiture;

			aTLC_NonForfeiture = new TLC_NonForfeiture();
			frame.setContentPane(aTLC_NonForfeiture);
			frame.setSize(aTLC_NonForfeiture.getSize());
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
