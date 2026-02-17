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

/* Modifications: T0091 */

/**
 * Class FundAddlTblUpdtPage
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class FundAddlTblUpdtPage implements ActionListener {

	private JScrollPane _tblUpdScroll = null;

	private JPanel _tblUpdPanel = null;

	private JButton _tblUpdResetBut = null;

	private JButton _tblUpdBackBut = null;
	
	private JButton _tblUpdCancelBut = null;

	private JButton _tblUpdFinishBut = null;

	private JScrollPane _tblUpdMainScroll = null;

	private JPanel _tblUpdPanelInScroll = null;

	private FundInternalFrame _inter = null;

	private JTextPane _topTextPane;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor FundAddlTblUpdtPage
	 */

	public FundAddlTblUpdtPage() {
		super();
		initialize();
	}

	/**
	 * Constructor FundAddlTblUpdtPage
	 * 
	 * @param papp
	 * @param lg
	 * @param interlob
	 */

	public FundAddlTblUpdtPage(ProductWizardApplet papp,
	        FundInternalFrame interlob) {
		super();
		_inter = interlob;
		initialize();
	}

	private JButton getResetBut() {

		if (_tblUpdResetBut == null) {
			try {
				_tblUpdResetBut = new JButton("Reset");
				_tblUpdResetBut.setName("ResetBut");
				_tblUpdResetBut.setEnabled(false);
			} catch (java.lang.Throwable _tblUpdExc) {
				handleException(_tblUpdExc);
			}
		}
		return _tblUpdResetBut;
	}

	private JButton getBackBut() {

		if (_tblUpdBackBut == null) {
			try {
				_tblUpdBackBut = new JButton("Back");
				_tblUpdBackBut.setName("BackBut");
				_tblUpdBackBut.addActionListener(this);
			} catch (java.lang.Throwable _tblUpdExc) {
				handleException(_tblUpdExc);
			}
		}
		return _tblUpdBackBut;
	}

	/**
	 * Method getCancelBut
	 *
	 * @return
	 */
	private JButton getCancelBut() {

		if (_tblUpdCancelBut == null) {
			try {
				_tblUpdCancelBut = new JButton("Cancel");
				_tblUpdCancelBut.setName("CancelBut");
				_tblUpdCancelBut.setEnabled(true);
				_tblUpdCancelBut.setToolTipText("Cancel your changes and Exit the Wizard");
				_tblUpdCancelBut.addActionListener(this);
			} catch (java.lang.Throwable _tblUpdExc) {
				handleException(_tblUpdExc);
			}
		}
		return _tblUpdCancelBut;
	}

	
	private JButton getFinishBut() {

		if (_tblUpdFinishBut == null) {
			try {
				_tblUpdFinishBut = new JButton("Finish");
				_tblUpdFinishBut.setName("FinishBut");
				_tblUpdFinishBut.setEnabled(false);
			} catch (java.lang.Throwable _tblUpdExc) {
				handleException(_tblUpdExc);
			}
		}
		return _tblUpdFinishBut;
	}

	private JScrollPane getMainScroll() {

		if (_tblUpdMainScroll == null) {
			try {
				_tblUpdMainScroll = new JScrollPane(getPanelInScroll());
				_tblUpdMainScroll.setName("MainScroll");
				_tblUpdMainScroll
				        .setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
			} catch (java.lang.Throwable _tblUpdExc) {
				handleException(_tblUpdExc);
			}
		}
		return _tblUpdMainScroll;
	}

	private JPanel getPanelInScroll() {

		if (_tblUpdPanelInScroll == null) {
			try {
				Map<String, Object> compMap = new HashMap<String, Object>();
				compMap.put("topTextPane", getTopTextPane());

				_tblUpdPanelInScroll = PanelBuilderFactory.createPanel(
				        getClass().getResource(
				                "FundAddTblUpdtPage_Main.pls.txt"), compMap);
				_tblUpdPanelInScroll.setName("PanelInScroll");
			} catch (java.lang.Throwable _tblUpdExc) {
				handleException(_tblUpdExc);
			}
		}
		return _tblUpdPanelInScroll;
	}

	private JTextPane getTopTextPane() {
		if (_topTextPane == null) {
			_topTextPane = new JTextPane();
			_topTextPane
			        .setText(" The following is informational only and will identify other tables that may need to be updated when adding a fund. "
			                + "\n This information will need to be updated in the Tree View. ");
			_topTextPane.setEditable(false);
		}
		return _topTextPane;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			get_tblUpdScroll();
		} catch (java.lang.Throwable _tblUpdExc) {
			handleException(_tblUpdExc);
		}
	}

	protected JScrollPane get_tblUpdScroll() {
		if (_tblUpdScroll == null) {
			_tblUpdScroll = new JScrollPane(get_tblUpdPanel());
		}
		return _tblUpdScroll;
	}

	protected JPanel get_tblUpdPanel() {
		if (_tblUpdPanel == null) {
			Map<String, Object> compMap = new HashMap<String, Object>();

			compMap.put("mainScroll", getMainScroll());
			compMap.put("commandPanel", getCommandPanel());

			_tblUpdPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("FundAddTblUpdtPage.pls.txt"), compMap);
		}
		return _tblUpdPanel;
	}

	protected JPanel getCommandPanel() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("resetButton", getResetBut());
		compMap.put("backButton", getBackBut());
		compMap.put("cancelButton", getCancelBut());
		compMap.put("finishButton", getFinishBut());

		return PanelBuilderFactory.createPanel(getClass().getResource(
		        "ResetBackFinish.pls.txt"), compMap);
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param ae
	 */

	public void actionPerformed(ActionEvent ae) {
		_inter.getMainScroll().setViewportView(
		        _inter.getMainPage().getFundPanel());
	}

}
