/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.awt.Color;

import javax.swing.border.EtchedBorder;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;

/**
 * Class CriteriaPanel
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class CriteriaPanel extends javax.swing.JPanel {

	private javax.swing.JLabel ivjCriteriaLbl = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor CriteriaPanel
	 */

	public CriteriaPanel() {

		super();
		initialize();
	}

	/**
	 * Method getCriteriaLbl
	 * 
	 * @return
	 */

	public javax.swing.JLabel getCriteriaLbl() {

		if (ivjCriteriaLbl == null) {
			try {
				ivjCriteriaLbl = new javax.swing.JLabel("   Filter Criteria");
				ivjCriteriaLbl.setName("CriteriaLbl");
				ivjCriteriaLbl.setBounds(10, 5, 95, 18);
				ivjCriteriaLbl.setForeground(Color.blue.darker().darker());
				ivjCriteriaLbl.setBorder(new EtchedBorder(EtchedBorder.RAISED));
			} catch (java.lang.Throwable ivjExc) {
				handleException(ivjExc);
			}
		}
		return ivjCriteriaLbl;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			setName("CriteriaPanel");
			setLayout(null);
			setSize(447, 34);
			add(getCriteriaLbl(), getCriteriaLbl().getName());

		} catch (java.lang.Throwable ivjExc) {
			handleException(ivjExc);
		}

	}

}
