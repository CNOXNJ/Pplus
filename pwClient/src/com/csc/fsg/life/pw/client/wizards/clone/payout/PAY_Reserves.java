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
 * Class PAY_Reserves
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PAY_Reserves extends JPanel implements ItemListener,
        IWizardOptionalPanel {

	private JCheckBox _reserveSpec = null;

	private HyperLinkLabel _reserveSpecLink = null;

	private JPanel _mainPanel = null;

	public static final String RESERVES_PLAN_SPEC = "TW67X";

	public static final String RESERVES_AGE_ADJUST = "TW48X";

	public static final String RESERVES_MORTALITY = "TW68X";

	public static final String RESERVES_INT_ASSUMPTION = "TW69X";

	public static final String RESERVES_FACTOR = "TW70X";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor PAY_Reserves
	 */

	public PAY_Reserves() {

		super();
		initialize();
	}

	/**
	 * Constructor PAY_Reserves
	 *
	 * @param applet
	 */

	public PAY_Reserves(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getReserveSpec() {

		if (_reserveSpec == null) {
			try {
				_reserveSpec = new JCheckBox();
				_reserveSpec.addItemListener(this);
			} catch (Throwable ivjExc) {

				handleException(ivjExc);
			}
		}
		return _reserveSpec;
	}

	private void handleException(Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("PAY_Reserves");
		} catch (Throwable ivjExc) {
			handleException(ivjExc);
		}
	}

	private HyperLinkLabel getReserveSpecLink() {
		if (_reserveSpecLink == null) {
			try {
				_reserveSpecLink = new HyperLinkLabel("Reserve", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TW47X.htm");
				_reserveSpecLink.setName("_reserveSpecLink");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _reserveSpecLink;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("PAY_Reserves.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("reserveSpecChk", getReserveSpec());
		compMap.put("reserveSpecLink", getReserveSpecLink());
		return compMap;
	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) { // WMA TT SPR# 273

		JCheckBox checkBox = (JCheckBox) e.getSource();

		if (checkBox.equals(_reserveSpec)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((RESERVES_PLAN_SPEC + "-1-" + RESERVES_PLAN_SPEC + "- -W-A"));
				tables
				        .add((RESERVES_PLAN_SPEC + "-2-" + RESERVES_MORTALITY + "-M-W-A"));
				tables
				        .add((RESERVES_PLAN_SPEC + "-2-" + RESERVES_MORTALITY + "-F-W-A"));
				tables.add((RESERVES_PLAN_SPEC + "-2-"
				        + RESERVES_INT_ASSUMPTION + "- -W-A"));
				tables
				        .add((RESERVES_PLAN_SPEC + "-2-" + RESERVES_AGE_ADJUST + "- -W-A"));
				tables
				        .add((RESERVES_PLAN_SPEC + "-2-" + RESERVES_FACTOR + "-M-W-A"));
				tables
				        .add((RESERVES_PLAN_SPEC + "-2-" + RESERVES_FACTOR + "-F-W-A"));
			} else {
				tables
				        .remove((RESERVES_PLAN_SPEC + "-1-"
				                + RESERVES_PLAN_SPEC + "- -W-A"));
				tables
				        .remove((RESERVES_PLAN_SPEC + "-2-"
				                + RESERVES_MORTALITY + "-M-W-A"));
				tables
				        .remove((RESERVES_PLAN_SPEC + "-2-"
				                + RESERVES_MORTALITY + "-F-W-A"));
				tables.remove((RESERVES_PLAN_SPEC + "-2-"
				        + RESERVES_INT_ASSUMPTION + "- -W-A"));
				tables
				        .remove((RESERVES_PLAN_SPEC + "-2-"
				                + RESERVES_AGE_ADJUST + "- -W-A"));
				tables
				        .remove((RESERVES_PLAN_SPEC + "-2-" + RESERVES_FACTOR + "-M-W-A"));
				tables
				        .remove((RESERVES_PLAN_SPEC + "-2-" + RESERVES_FACTOR + "-F-W-A"));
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

		getReserveSpec().setSelected(false);
	}

	public String getCategory() {
		return "Reserves";
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(String[] args) {

		try {
			JFrame frame = new JFrame();
			PAY_Reserves aTLC_Tax;

			aTLC_Tax = new PAY_Reserves();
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
