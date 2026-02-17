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
 * Class TLR_RiderInfo
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class TLR_RiderInfo extends JPanel implements ItemListener {

	private JCheckBox _riderPlanPointers = null;

	private JCheckBox _riderAvailability = null;

	private JCheckBox _riderPlanProcessing = null;

	private HyperLinkLabel _riderPlanPointersLbl = null;

	private HyperLinkLabel _riderAvailabilityLbl = null;

	private HyperLinkLabel _riderPlanProcessingLbl = null;

	private static final String RIDER_PLAN_POINTERS = "TT06T";

	private static final String RIDER_AVAILABILITY = "T007X";

	private static final String RIDER_PLAN_PROCESSING = "TTB1T";

	private StringBuffer tableNames = null;

	private ArrayList<String> tables;

	private ProductWizardApplet _applet = null;

	private JPanel _mainPanel = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor TLR_RiderInfo
	 */

	public TLR_RiderInfo() {

		super();
		initialize();
	}

	/**
	 * Constructor TLR_RiderInfo
	 *
	 * @param applet
	 */

	public TLR_RiderInfo(ProductWizardApplet applet) {

		super();
		_applet = applet;
		initialize();
	}

	private JCheckBox getRiderPlanPointers() {

		if (_riderPlanPointers == null) {
			try {
				_riderPlanPointers = new JCheckBox();
				_riderPlanPointers.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _riderPlanPointers;
	}

	private JCheckBox getRiderAvailability() {

		if (_riderAvailability == null) {
			try {
				_riderAvailability = new JCheckBox();
				_riderAvailability.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _riderAvailability;
	}

	private JCheckBox getRiderPlanProcessing() {

		if (_riderPlanProcessing == null) {
			try {
				_riderPlanProcessing = new JCheckBox();
				_riderPlanProcessing.addItemListener(this);
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return _riderPlanProcessing;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			tables = new ArrayList<String>();
			setName("TLR_RiderInfo");
			add(getMainPanel());
		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}

	}

	private HyperLinkLabel getRiderPlanPointersLbl() {

		if (_riderPlanPointersLbl == null) {
			try {
				_riderPlanPointersLbl = new HyperLinkLabel(
				        "Rider Benefit Type", _applet,
				        ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT06T.htm");

				_riderPlanPointersLbl.setName("_riderPlanPointersLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _riderPlanPointersLbl;
	}

	private HyperLinkLabel getRiderAvailabilityLbl() {

		if (_riderAvailabilityLbl == null) {
			try {
				_riderAvailabilityLbl = new HyperLinkLabel("Riders Available",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TT07T.htm");

				_riderAvailabilityLbl.setName("riderAvailabilityLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _riderAvailabilityLbl;
	}

	private HyperLinkLabel getRiderPlanProcessingLbl() {

		if (_riderPlanProcessingLbl == null) {
			try {
				_riderPlanProcessingLbl = new HyperLinkLabel("Plan Limits,",
				        _applet, ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"TTB1T.htm");

				_riderPlanProcessingLbl.setName("riderPlanProcessingLbl");
			} catch (java.lang.Throwable exc) {
				handleException(exc);
			}
		}
		return _riderPlanProcessingLbl;
	}

	private Map<String, Object> initMap() {

		Map<String, Object> compMap = new HashMap<String, Object>();
		compMap.put("riderTypeChk", getRiderPlanPointers());
		compMap.put("riderTypeLink", getRiderPlanPointersLbl());
		compMap.put("riderAvailableChk", getRiderAvailability());
		compMap.put("riderAvailableLink", getRiderAvailabilityLbl());
		compMap.put("planLimitsChk", getRiderPlanProcessing());
		compMap.put("planLimitsLink", getRiderPlanProcessingLbl());

		return compMap;
	}

	public JPanel getMainPanel() {
		if (_mainPanel == null) {
			_mainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("TLR_RiderInfo.pls.txt"), initMap());
		}
		return _mainPanel;
	}

	/**
	 * Method itemStateChanged
	 *
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) { // WMA TT SPR# 273

		JCheckBox checkBox = (JCheckBox) e.getSource();

		if (checkBox.equals(_riderPlanPointers)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((RIDER_PLAN_POINTERS + "-1-" + RIDER_PLAN_POINTERS + "- -R-T"));
			} else {
				tables.remove((RIDER_PLAN_POINTERS + "-1-"
				        + RIDER_PLAN_POINTERS + "- -R-T"));
			}
		} else if (checkBox.equals(_riderAvailability)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables
				        .add((RIDER_AVAILABILITY + "-1-" + RIDER_AVAILABILITY + "- -R-T"));
			} else {
				tables
				        .remove((RIDER_AVAILABILITY + "-1-"
				                + RIDER_AVAILABILITY + "- -R-T"));
			}
		} else if (checkBox.equals(_riderPlanProcessing)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				tables.add((RIDER_PLAN_PROCESSING + "-1-"
				        + RIDER_PLAN_PROCESSING + "- -R-T"));
			} else {
				tables.remove((RIDER_PLAN_PROCESSING + "-1-"
				        + RIDER_PLAN_PROCESSING + "- -R-T"));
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

		getRiderAvailability().setSelected(false);
		getRiderPlanPointers().setSelected(false);
		getRiderPlanProcessing().setSelected(false);
	}

	/**
	 * Method main
	 *
	 * @param args
	 */

	public static void main(java.lang.String[] args) {

		try {
			JFrame frame = new JFrame();
			TLR_RiderInfo aTLR_RiderInfo;

			aTLR_RiderInfo = new TLR_RiderInfo();
			frame.setContentPane(aTLR_RiderInfo);
			frame.setSize(aTLR_RiderInfo.getSize());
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
