/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

import javax.swing.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;

/* Modifications: T0091, CCCV-E814 */
// CCCV-E814 - use dispose to close frame

/**
 * Class LobScr2
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class LobScr2 implements ActionListener {

	private JScrollPane _lob2Scroll = null;

	private JPanel _lob2Panel = null;

	private JScrollPane _lob2MainScroll = null;

	private JPanel _lob2MainPanel = null;

	private JPanel _lob2CommandPanel = null;

	private JButton _lob2FinishBut = null;

	private JButton _lob2BackBut = null;

	private JButton _lob2NextBut = null;

	private JButton _lob2ResetBut = null;
	
	private JButton _lob2CancelBut = null;

	private LOBInternalFrame _inter = null;

	private JTextPane _lob2TopTextPane;

	private JTextPane _lob2MainTextPane;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor LobScr2
	 */

	public LobScr2() {
		super();
		initialize();
	}

	/**
	 * Constructor LobScr2
	 * 
	 * @param pApp
	 * @param lg
	 * @param lobinter
	 */

	public LobScr2(ProductWizardApplet pApp, LOBInternalFrame lobinter) {

		super();
		_inter = lobinter;
		initialize();
	}

	/**
	 * @return Returns the _lob2Scroll.
	 */
	public JScrollPane get_lob2Scroll() {
		if (_lob2Scroll == null) {
			_lob2Scroll = new JScrollPane(get_lob2Panel());
		}
		return _lob2Scroll;
	}

	/**
	 * @return Returns the _lob1Panel.
	 */
	public JPanel get_lob2Panel() {
		if (_lob2Panel == null) {
			_lob2Panel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("LobScr2.pls.txt"), initMap());
		}
		return _lob2Panel;
	}

	protected Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("mainPanel", getMainScroll());
		compMap.put("commandPanel", getCommandPanel());

		return compMap;
	}

	protected JPanel getCommandPanel() {

		if (_lob2CommandPanel == null) {
			try {
				_lob2CommandPanel = PanelBuilderFactory.createPanel(getClass()
				        .getResource("ResetNextBackFinish.pls.txt"),
				        initCommandMap());
				_lob2CommandPanel.setName("ButtonPanel");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob2CommandPanel;
	}

	protected Map<String, Object> initCommandMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("resetButton", getResetBut());
		compMap.put("nextButton", getNextBut());
		compMap.put("backButton", getBackBut());
		compMap.put("cancelButton", getCancelBut());
		compMap.put("finishButton", getFinishBut());

		return compMap;
	}

	private JButton getBackBut() {

		if (_lob2BackBut == null) {
			try {
				_lob2BackBut = new JButton("Back");
				_lob2BackBut.setName("BackBut");
				_lob2BackBut.addActionListener(this);
			} catch (Throwable _lob2Exc) {
				handleException(_lob2Exc);
			}
		}
		return _lob2BackBut;
	}

	private JButton getFinishBut() {

		if (_lob2FinishBut == null) {
			try {
				_lob2FinishBut = new JButton("Finish");
				_lob2FinishBut.setName("FinishBut");
				_lob2FinishBut.setActionCommand("Finish");
				_lob2FinishBut.addActionListener(this);
				_lob2FinishBut.setEnabled(true);
			} catch (Throwable _lob2Exc) {
				handleException(_lob2Exc);
			}
		}
		return _lob2FinishBut;
	}

	private JScrollPane getMainScroll() {

		if (_lob2MainScroll == null) {
			try {
				_lob2MainScroll = new JScrollPane(getLob2MainPanel());
				_lob2MainScroll.setName("MainScroll");
				_lob2MainScroll
				        .setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			} catch (Throwable _lob2Exc) {
				handleException(_lob2Exc);
			}
		}
		return _lob2MainScroll;
	}

	protected JPanel getLob2MainPanel() {

		if (_lob2MainPanel == null) {
			try {
				Map<String, Object> compMap = new HashMap<String, Object>();

				compMap.put("topTextPane", getTopTextPane());
				compMap.put("lobNameLbl", new JLabel(_inter.getLob1()
				        .getLobNameStr()));
				compMap.put("mainTextPane", getMainTextPane());

				_lob2MainPanel = PanelBuilderFactory.createPanel(getClass()
				        .getResource("LobScr2_Main.pls.txt"), compMap);
				_lob2MainPanel.setName("PanelInScroll");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob2MainPanel;
	}

	private JTextPane getMainTextPane() {
		if (_lob2MainTextPane == null) {
			_lob2MainTextPane = new JTextPane();
			_lob2MainTextPane
			        .setText("1. If this Line of Business is an Annuity and the Plan Processing rules vary for this Line of Business, go to the Tree View and update the Plan Processing table (TA04F). "
			                + "\n\n2. If BILLING varies by this Line of Business, go to the PAC Wizard and/or Billing Wizard, or, go to the Tree View and update the PAC table(T016X) and/or the Billing table(T018X)."
			                + "\n\n3. If PREMIUM TAX or WITHHOLDING varies by this Line of Business go to the Tree View and update the appropriate table based on product type: "
			                + " (UL and Trad - T015X)    (Annuity - TAB6F and TWX1)     "
			                + "\n        If the Line of Business being added is a Universal Life or Traditional product, update the premium tax table (T015X). "
			                + "\n        If the Line of Business being added is an Annuity product, update the withholding tax Rate Schedule table (TWX1). "
			                + "\n\n4. If ACCOUNTING varies by this Line of Business, go to the Accounting wizard or the Tree View and update the Accounting table (T014X). "
			                + "\n\n5. If AVAILABLE FUNDS vary by this Line of Business, go to the Tree View and update the available Funds table (T010X). "
			                + "\n\n6. If RESERVES vary by this Line of Business, go to the Reservers Wizard or the Tree View and update the Reserves Plan Specification table (TA59F). ");
			_lob2MainTextPane.setEditable(false);
		}
		return _lob2MainTextPane;
	}

	private JTextPane getTopTextPane() {
		if (_lob2TopTextPane == null) {
			_lob2TopTextPane = new JTextPane();
			_lob2TopTextPane
			        .setText("The following is informational only and will guide you to other Wizards (tables) that may need to be updated when adding a Line of Business. "
			                + "\n\nIf Wizards are not available, information will need to be updated in the Tree View.");
			_lob2TopTextPane.setEditable(false);
		}
		return _lob2TopTextPane;
	}

	private JButton getNextBut() {

		if (_lob2NextBut == null) {
			try {
				_lob2NextBut = new JButton("Next");
				_lob2NextBut.setName("NextBut");
				_lob2NextBut.setEnabled(false);
			} catch (Throwable _lob2Exc) {
				handleException(_lob2Exc);
			}
		}
		return _lob2NextBut;
	}

	private JButton getResetBut() {

		if (_lob2ResetBut == null) {
			try {
				_lob2ResetBut = new JButton("Reset");
				_lob2ResetBut.setName("ResetBut");
				_lob2ResetBut.setEnabled(false);
			} catch (Throwable _lob2Exc) {
				handleException(_lob2Exc);
			}
		}
		return _lob2ResetBut;
	}
	
	private JButton getCancelBut() {

		if (_lob2CancelBut == null) {
			try {
				_lob2CancelBut = new JButton("Cancel");
				_lob2CancelBut.setName("CancelBut");
				_lob2CancelBut.setEnabled(false);
			} catch (Throwable _lob2Exc) {
				handleException(_lob2Exc);
			}
		}
		return _lob2CancelBut;
	}

	private void initialize() {

		try {
			get_lob2Scroll();
		} catch (Throwable _lob2Exc) {
			handleException(_lob2Exc);
		}
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		try {
			if (e.getActionCommand().equals("Back")) {
				_inter.getMainScroll().setViewportView(
				        _inter.getLob1().get_lob1Panel());
			} else if (e.getActionCommand().equals("Finish")) {
				boolean success = (_inter.getLob1()).saveToWIP();

				if (success) {
					_inter.dispose();
					_inter = null;
				} else {
					_inter.getMainScroll().setViewportView(
					        _inter.getLob1().get_lob1Panel());
				}

			}
		} catch (Throwable _lob2Exc) {
			handleException(_lob2Exc);
		}

	}

	private void handleException(Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

}
