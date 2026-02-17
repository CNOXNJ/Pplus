/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards;

import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTextField;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.DateValidation;
import com.csc.fsg.life.pw.client.util.WizardCustomDocument;

/* Modifications: T0091, ENH961 */

/**
 * Class PacRows
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PacRows implements ItemListener {

	private JTextField _prAPDate0 = null;

	private JTextField _prAPDate1 = null;

	private JTextField _prAPDate2 = null;

	private JTextField _prAPDate3 = null;

	private JTextField _prAPDate4 = null;

	private JComboBox _prCompanyCode0 = null;

	private JComboBox _prCompanyCode1 = null;

	private JComboBox _prCompanyCode2 = null;

	private JComboBox _prCompanyCode3 = null;

	private JComboBox _prCompanyCode4 = null;

	private JCheckBox _prCP0 = null;

	private JCheckBox _prCP1 = null;

	private JCheckBox _prCP2 = null;

	private JCheckBox _prCP3 = null;

	private JCheckBox _prCP4 = null;

	private JComboBox _prEEDay0 = null;

	private JComboBox _prEEDay1 = null;

	private JComboBox _prEEDay2 = null;

	private JComboBox _prEEDay3 = null;

	private JComboBox _prEEDay4 = null;

	private JComboBox _prEEMonth0 = null;

	private JComboBox _prEEMonth1 = null;

	private JComboBox _prEEMonth2 = null;

	private JComboBox _prEEMonth3 = null;

	private JComboBox _prEEMonth4 = null;

	private JComboBox _prEEYear0 = null;

	private JComboBox _prEEYear1 = null;

	private JComboBox _prEEYear2 = null;

	private JComboBox _prEEYear3 = null;

	private JComboBox _prEEYear4 = null;

	private JComboBox _prESDay0 = null;

	private JComboBox _prESDay1 = null;

	private JComboBox _prESDay2 = null;

	private JComboBox _prESDay3 = null;

	private JComboBox _prESDay4 = null;

	private JComboBox _prESMonth0 = null;

	private JComboBox _prESMonth1 = null;

	private JComboBox _prESMonth2 = null;

	private JComboBox _prESMonth3 = null;

	private JComboBox _prESMonth4 = null;

	private JComboBox _prESYear0 = null;

	private JComboBox _prESYear1 = null;

	private JComboBox _prESYear2 = null;

	private JComboBox _prESYear3 = null;

	private JComboBox _prESYear4 = null;

	private JComboBox _prLOB0 = null;

	private JComboBox _prLOB1 = null;

	private JComboBox _prLOB2 = null;

	private JComboBox _prLOB3 = null;

	private JComboBox _prLOB4 = null;

	private JComboBox _prPlanName0 = null;

	private JComboBox _prPlanName1 = null;

	private JComboBox _prPlanName2 = null;

	private JComboBox _prPlanName3 = null;

	private JComboBox _prPlanName4 = null;

	private JComboBox _prProductCode0 = null;

	private JComboBox _prProductCode1 = null;

	private JComboBox _prProductCode2 = null;

	private JComboBox _prProductCode3 = null;

	private JComboBox _prProductCode4 = null;

	private JPanel _row0 = null;

	private JPanel _row1 = null;

	private JPanel _row2 = null;

	private JPanel _row3 = null;

	private JPanel _row4 = null;

	private DateValidation dv = null;

	private PacPanel pac = null;

	private WizardCustomDocument doc = null;

	private JPanel _prPanel;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor PacRows
	 * 
	 * @param papp
	 * @param pac
	 */

	public PacRows(ProductWizardApplet papp, PacPanel pac) {

		super();
		this.pac = pac;
		initialize();
	}

	private JTextField getAPDate0() {

		if (_prAPDate0 == null) {
			try {
				doc = new WizardCustomDocument(
				        WizardCustomDocument.NUMERIC_DATA, 4);
				_prAPDate0 = new JTextField();
				_prAPDate0.setName("APDate0");
				_prAPDate0.setEnabled(false);
				_prAPDate0.setDocument(doc);
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prAPDate0;
	}

	private JTextField getAPDate1() {

		if (_prAPDate1 == null) {
			try {
				doc = new WizardCustomDocument(
				        WizardCustomDocument.NUMERIC_DATA, 4);
				_prAPDate1 = new JTextField();
				_prAPDate1.setName("APDate1");
				_prAPDate1.setEnabled(false);
				_prAPDate1.setDocument(doc);
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prAPDate1;
	}

	private JTextField getAPDate2() {

		if (_prAPDate2 == null) {
			try {
				doc = new WizardCustomDocument(
				        WizardCustomDocument.NUMERIC_DATA, 4);
				_prAPDate2 = new JTextField();
				_prAPDate2.setName("APDate2");
				_prAPDate2.setEnabled(false);
				_prAPDate2.setDocument(doc);
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prAPDate2;
	}

	private JTextField getAPDate3() {

		if (_prAPDate3 == null) {
			try {
				doc = new WizardCustomDocument(
				        WizardCustomDocument.NUMERIC_DATA, 4);
				_prAPDate3 = new JTextField();
				_prAPDate3.setName("APDate3");
				_prAPDate3.setEnabled(false);
				_prAPDate3.setDocument(doc);
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prAPDate3;
	}

	private JTextField getAPDate4() {

		if (_prAPDate4 == null) {
			try {
				doc = new WizardCustomDocument(
				        WizardCustomDocument.NUMERIC_DATA, 4);
				_prAPDate4 = new JTextField();
				_prAPDate4.setName("APDate4");
				_prAPDate4.setEnabled(false);
				_prAPDate4.setDocument(doc);
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prAPDate4;
	}

	private JComboBox getCompanyCode0() {

		if (_prCompanyCode0 == null) {
			try {
				_prCompanyCode0 = new JComboBox();
				_prCompanyCode0.setName("CompanyCode0");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prCompanyCode0;
	}

	private JComboBox getCompanyCode1() {

		if (_prCompanyCode1 == null) {
			try {
				_prCompanyCode1 = new JComboBox();
				_prCompanyCode1.setName("CompanyCode1");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prCompanyCode1;
	}

	private JComboBox getCompanyCode2() {

		if (_prCompanyCode2 == null) {
			try {
				_prCompanyCode2 = new JComboBox();
				_prCompanyCode2.setName("CompanyCode2");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prCompanyCode2;
	}

	private JComboBox getCompanyCode3() {

		if (_prCompanyCode3 == null) {
			try {
				_prCompanyCode3 = new JComboBox();
				_prCompanyCode3.setName("CompanyCode3");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prCompanyCode3;
	}

	private JComboBox getCompanyCode4() {

		if (_prCompanyCode4 == null) {
			try {
				_prCompanyCode4 = new JComboBox();
				_prCompanyCode4.setName("CompanyCode4");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prCompanyCode4;
	}

	private JCheckBox getCP0() {

		if (_prCP0 == null) {
			try {
				_prCP0 = new JCheckBox();
				_prCP0.setName("CP0");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prCP0;
	}

	private JCheckBox getCP1() {

		if (_prCP1 == null) {
			try {
				_prCP1 = new JCheckBox();
				_prCP1.setName("CP1");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prCP1;
	}

	private JCheckBox getCP2() {

		if (_prCP2 == null) {
			try {
				_prCP2 = new JCheckBox();
				_prCP2.setName("CP2");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prCP2;
	}

	private JCheckBox getCP3() {

		if (_prCP3 == null) {
			try {
				_prCP3 = new JCheckBox();
				_prCP3.setName("CP3");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prCP3;
	}

	private JCheckBox getCP4() {

		if (_prCP4 == null) {
			try {
				_prCP4 = new JCheckBox();
				_prCP4.setName("CP4");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prCP4;
	}

	private JComboBox getEEMonth0() {

		if (_prEEMonth0 == null) {
			try {
				_prEEMonth0 = new JComboBox();
				_prEEMonth0.setName("EEMonth0");
				_prEEMonth0.addItemListener(this);
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prEEMonth0;
	}

	private JComboBox getEEMonth1() {

		if (_prEEMonth1 == null) {
			try {
				_prEEMonth1 = new JComboBox();
				_prEEMonth1.setName("EEMonth1");
				_prEEMonth1.addItemListener(this);
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prEEMonth1;
	}

	private JComboBox getEEMonth2() {

		if (_prEEMonth2 == null) {
			try {
				_prEEMonth2 = new JComboBox();
				_prEEMonth2.setName("EEMonth2");
				_prEEMonth2.addItemListener(this);
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prEEMonth2;
	}

	private JComboBox getEEMonth3() {

		if (_prEEMonth3 == null) {
			try {
				_prEEMonth3 = new JComboBox();
				_prEEMonth3.setName("EEMonth3");
				_prEEMonth3.addItemListener(this);
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prEEMonth3;
	}

	private JComboBox getEEMonth4() {

		if (_prEEMonth4 == null) {
			try {
				_prEEMonth4 = new JComboBox();
				_prEEMonth4.setName("EEMonth4");
				_prEEMonth4.addItemListener(this);
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prEEMonth4;
	}

	private JComboBox getEEDay0() {

		if (_prEEDay0 == null) {
			try {
				_prEEDay0 = new JComboBox();
				_prEEDay0.setName("EEDay0");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prEEDay0;
	}

	private JComboBox getEEDay1() {

		if (_prEEDay1 == null) {
			try {
				_prEEDay1 = new JComboBox();
				_prEEDay1.setName("EEDay1");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prEEDay1;
	}

	private JComboBox getEEDay2() {

		if (_prEEDay2 == null) {
			try {
				_prEEDay2 = new JComboBox();
				_prEEDay2.setName("EEDay2");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prEEDay2;
	}

	private JComboBox getEEDay3() {

		if (_prEEDay3 == null) {
			try {
				_prEEDay3 = new JComboBox();
				_prEEDay3.setName("EEDay3");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prEEDay3;
	}

	private JComboBox getEEDay4() {

		if (_prEEDay4 == null) {
			try {
				_prEEDay4 = new JComboBox();
				_prEEDay4.setName("EEDay4");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prEEDay4;
	}

	private JComboBox getEEYear0() {

		if (_prEEYear0 == null) {
			try {
				_prEEYear0 = new JComboBox();
				_prEEYear0.setName("EEYear0");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prEEYear0;
	}

	private JComboBox getEEYear1() {

		if (_prEEYear1 == null) {
			try {
				_prEEYear1 = new JComboBox();
				_prEEYear1.setName("EEYear1");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prEEYear1;
	}

	private JComboBox getEEYear2() {

		if (_prEEYear2 == null) {
			try {
				_prEEYear2 = new JComboBox();
				_prEEYear2.setName("EEYear2");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prEEYear2;
	}

	private JComboBox getEEYear3() {

		if (_prEEYear3 == null) {
			try {
				_prEEYear3 = new JComboBox();
				_prEEYear3.setName("EEYear3");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prEEYear3;
	}

	private JComboBox getEEYear4() {

		if (_prEEYear4 == null) {
			try {
				_prEEYear4 = new JComboBox();
				_prEEYear4.setName("EEYear4");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prEEYear4;
	}

	private JComboBox getESDay0() {

		if (_prESDay0 == null) {
			try {
				_prESDay0 = new JComboBox();
				_prESDay0.setName("ESDay0");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prESDay0;
	}

	private JComboBox getESDay1() {

		if (_prESDay1 == null) {
			try {
				_prESDay1 = new JComboBox();
				_prESDay1.setName("ESDay1");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prESDay1;
	}

	private JComboBox getESDay2() {

		if (_prESDay2 == null) {
			try {
				_prESDay2 = new JComboBox();
				_prESDay2.setName("ESDay2");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prESDay2;
	}

	private JComboBox getESDay3() {

		if (_prESDay3 == null) {
			try {
				_prESDay3 = new JComboBox();
				_prESDay3.setName("ESDay3");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prESDay3;
	}

	private JComboBox getESDay4() {

		if (_prESDay4 == null) {
			try {
				_prESDay4 = new JComboBox();
				_prESDay4.setName("ESDay4");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prESDay4;
	}

	private JComboBox getESMonth0() {

		if (_prESMonth0 == null) {
			try {
				_prESMonth0 = new JComboBox();
				_prESMonth0.setName("ESMonth0");
				_prESMonth0.addItemListener(this);
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prESMonth0;
	}

	private JComboBox getESMonth1() {

		if (_prESMonth1 == null) {
			try {
				_prESMonth1 = new JComboBox();
				_prESMonth1.setName("ESMonth1");
				_prESMonth1.addItemListener(this);
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prESMonth1;
	}

	private JComboBox getESMonth2() {

		if (_prESMonth2 == null) {
			try {
				_prESMonth2 = new JComboBox();
				_prESMonth2.setName("ESMonth2");
				_prESMonth2.addItemListener(this);
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prESMonth2;
	}

	private JComboBox getESMonth3() {

		if (_prESMonth3 == null) {
			try {
				_prESMonth3 = new JComboBox();
				_prESMonth3.setName("ESMonth3");
				_prESMonth3.addItemListener(this);
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prESMonth3;
	}

	private JComboBox getESMonth4() {

		if (_prESMonth4 == null) {
			try {
				_prESMonth4 = new JComboBox();
				_prESMonth4.setName("ESMonth4");
				_prESMonth4.addItemListener(this);
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prESMonth4;
	}

	private JComboBox getESYear0() {

		if (_prESYear0 == null) {
			try {
				_prESYear0 = new JComboBox();
				_prESYear0.setName("ESYear0");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prESYear0;
	}

	private JComboBox getESYear1() {

		if (_prESYear1 == null) {
			try {
				_prESYear1 = new JComboBox();
				_prESYear1.setName("ESYear1");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prESYear1;
	}

	private JComboBox getESYear2() {

		if (_prESYear2 == null) {
			try {
				_prESYear2 = new JComboBox();
				_prESYear2.setName("ESYear2");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prESYear2;
	}

	private JComboBox getESYear3() {

		if (_prESYear3 == null) {
			try {
				_prESYear3 = new JComboBox();
				_prESYear3.setName("ESYear3");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prESYear3;
	}

	private JComboBox getESYear4() {

		if (_prESYear4 == null) {
			try {
				_prESYear4 = new JComboBox();
				_prESYear4.setName("ESYear4");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prESYear4;
	}

	private JComboBox getLOB0() {

		if (_prLOB0 == null) {
			try {
				_prLOB0 = new JComboBox();
				_prLOB0.setName("LOB0");
				_prLOB0.addItem("LINE OF BUSINESS");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prLOB0;
	}

	private JComboBox getLOB1() {

		if (_prLOB1 == null) {
			try {
				_prLOB1 = new JComboBox();
				_prLOB1.setName("LOB1");
				_prLOB1.addItem("LINE OF BUSINESS");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prLOB1;
	}

	private JComboBox getLOB2() {

		if (_prLOB2 == null) {
			try {
				_prLOB2 = new JComboBox();
				_prLOB2.setName("LOB2");
				_prLOB2.addItem("LINE OF BUSINESS");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prLOB2;
	}

	private JComboBox getLOB3() {

		if (_prLOB3 == null) {
			try {
				_prLOB3 = new JComboBox();
				_prLOB3.setName("LOB3");
				_prLOB3.addItem("LINE OF BUSINESS");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prLOB3;
	}

	private JComboBox getLOB4() {

		if (_prLOB4 == null) {
			try {
				_prLOB4 = new JComboBox();
				_prLOB4.setName("LOB4");
				_prLOB4.addItem("LINE OF BUSINESS");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prLOB4;
	}

	private JComboBox getPlanName0() {

		if (_prPlanName0 == null) {
			try {
				_prPlanName0 = new JComboBox();
				_prPlanName0.setName("PlanName0");
				_prPlanName0.addItem("PLAN");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prPlanName0;
	}

	private JComboBox getPlanName1() {

		if (_prPlanName1 == null) {
			try {
				_prPlanName1 = new JComboBox();
				_prPlanName1.setName("PlanName1");
				_prPlanName1.addItem("PLAN");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prPlanName1;
	}

	private JComboBox getPlanName2() {

		if (_prPlanName2 == null) {
			try {
				_prPlanName2 = new JComboBox();
				_prPlanName2.setName("PlanName2");
				_prPlanName2.addItem("PLAN");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prPlanName2;
	}

	private JComboBox getPlanName3() {

		if (_prPlanName3 == null) {
			try {
				_prPlanName3 = new JComboBox();
				_prPlanName3.setName("PlanName3");
				_prPlanName3.addItem("PLAN");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prPlanName3;
	}

	private JComboBox getPlanName4() {

		if (_prPlanName4 == null) {
			try {
				_prPlanName4 = new JComboBox();
				_prPlanName4.setName("PlanName4");
				_prPlanName4.addItem("PLAN");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prPlanName4;
	}

	private JComboBox getProductCode0() {

		if (_prProductCode0 == null) {
			try {
				_prProductCode0 = new JComboBox();
				_prProductCode0.setName("ProductCode0");
				_prProductCode0.addItem("PRODUCT");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prProductCode0;
	}

	private JComboBox getProductCode1() {

		if (_prProductCode1 == null) {
			try {
				_prProductCode1 = new JComboBox();
				_prProductCode1.setName("ProductCode1");
				_prProductCode1.addItem("PRODUCT");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prProductCode1;
	}

	private JComboBox getProductCode2() {

		if (_prProductCode2 == null) {
			try {
				_prProductCode2 = new JComboBox();
				_prProductCode2.setName("ProductCode2");
				_prProductCode2.addItem("PRODUCT");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prProductCode2;
	}

	private JComboBox getProductCode3() {

		if (_prProductCode3 == null) {
			try {
				_prProductCode3 = new JComboBox();
				_prProductCode3.setName("ProductCode3");
				_prProductCode3.addItem("PRODUCT");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prProductCode3;
	}

	private JComboBox getProductCode4() {

		if (_prProductCode4 == null) {
			try {
				_prProductCode4 = new JComboBox();
				_prProductCode4.setName("ProductCode4");
				_prProductCode4.addItem("PRODUCT");
			} catch (java.lang.Throwable _prExc) {
				handleException(_prExc);
			}
		}
		return _prProductCode4;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			get_prPanel();
			fillValues();
			setCurrentValues();
		} catch (java.lang.Throwable _prExc) {
			handleException(_prExc);
		}
	}

	protected JPanel get_prPanel() {
		if (_prPanel == null) {
			_prPanel = PanelBuilderFactory.createPanelWithEmptyBorder(
			        getClass().getResource("RowsPanel.pls.txt"), initMap());
			_prPanel.setName("PrPanel");
		}
		return _prPanel;
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("row0", get_row0());
		compMap.put("row1", get_row1());
		compMap.put("row2", get_row2());
		compMap.put("row3", get_row3());
		compMap.put("row4", get_row4());

		return compMap;
	}

	private JPanel get_row0() {
		if (_row0 == null) {
			_row0 = getRow(0);
		}
		return _row0;
	}

	private JPanel get_row1() {
		if (_row1 == null) {
			_row1 = getRow(1);
		}
		return _row1;
	}

	private JPanel get_row2() {
		if (_row2 == null) {
			_row2 = getRow(2);
		}
		return _row2;
	}

	private JPanel get_row3() {
		if (_row3 == null) {
			_row3 = getRow(3);
		}
		return _row3;
	}

	private JPanel get_row4() {
		if (_row4 == null) {
			_row4 = getRow(4);
		}
		return _row4;
	}

	public JPanel getRow(int j) {
		JPanel row = PanelBuilderFactory.createPanelWithEmptyBorder(getClass()
		        .getResource("PacRows_Row.pls.txt"), initRowMap(j));

		return row;
	}

	private Map<String, Object> initRowMap(int j) {
		Map<String, Object> compMap = new HashMap<String, Object>();

		if (j == 0) {
			compMap.put("compCodeCombo", getCompanyCode0());
			compMap.put("prodCodeCombo", getProductCode0());
			compMap.put("lobCombo", getLOB0());
			compMap.put("planCombo", getPlanName0());
			compMap.put("esdateMMCombo", getESMonth0());
			compMap.put("eedateMMCombo", getEEMonth0());
			compMap.put("esdateDDCombo", getESDay0());
			compMap.put("eedateDDCombo", getEEDay0());
			compMap.put("esdateYYYYCombo", getESYear0());
			compMap.put("eedateYYYYCombo", getEEYear0());
			compMap.put("credPymtCBox", getCP0());
			compMap.put("annPacPymtDateText", getAPDate0());
		}

		else if (j == 1) {
			compMap.put("compCodeCombo", getCompanyCode1());
			compMap.put("prodCodeCombo", getProductCode1());
			compMap.put("lobCombo", getLOB1());
			compMap.put("planCombo", getPlanName1());
			compMap.put("esdateMMCombo", getESMonth1());
			compMap.put("eedateMMCombo", getEEMonth1());
			compMap.put("esdateDDCombo", getESDay1());
			compMap.put("eedateDDCombo", getEEDay1());
			compMap.put("esdateYYYYCombo", getESYear1());
			compMap.put("eedateYYYYCombo", getEEYear1());
			compMap.put("credPymtCBox", getCP1());
			compMap.put("annPacPymtDateText", getAPDate1());
		}

		if (j == 2) {
			compMap.put("compCodeCombo", getCompanyCode2());
			compMap.put("prodCodeCombo", getProductCode2());
			compMap.put("lobCombo", getLOB2());
			compMap.put("planCombo", getPlanName2());
			compMap.put("esdateMMCombo", getESMonth2());
			compMap.put("eedateMMCombo", getEEMonth2());
			compMap.put("esdateDDCombo", getESDay2());
			compMap.put("eedateDDCombo", getEEDay2());
			compMap.put("esdateYYYYCombo", getESYear2());
			compMap.put("eedateYYYYCombo", getEEYear2());
			compMap.put("credPymtCBox", getCP2());
			compMap.put("annPacPymtDateText", getAPDate2());
		}

		if (j == 3) {
			compMap.put("compCodeCombo", getCompanyCode3());
			compMap.put("prodCodeCombo", getProductCode3());
			compMap.put("lobCombo", getLOB3());
			compMap.put("planCombo", getPlanName3());
			compMap.put("esdateMMCombo", getESMonth3());
			compMap.put("eedateMMCombo", getEEMonth3());
			compMap.put("esdateDDCombo", getESDay3());
			compMap.put("eedateDDCombo", getEEDay3());
			compMap.put("esdateYYYYCombo", getESYear3());
			compMap.put("eedateYYYYCombo", getEEYear3());
			compMap.put("credPymtCBox", getCP3());
			compMap.put("annPacPymtDateText", getAPDate3());
		}

		if (j == 4) {
			compMap.put("compCodeCombo", getCompanyCode4());
			compMap.put("prodCodeCombo", getProductCode4());
			compMap.put("lobCombo", getLOB4());
			compMap.put("planCombo", getPlanName4());
			compMap.put("esdateMMCombo", getESMonth4());
			compMap.put("eedateMMCombo", getEEMonth4());
			compMap.put("esdateDDCombo", getESDay4());
			compMap.put("eedateDDCombo", getEEDay4());
			compMap.put("esdateYYYYCombo", getESYear4());
			compMap.put("eedateYYYYCombo", getEEYear4());
			compMap.put("credPymtCBox", getCP4());
			compMap.put("annPacPymtDateText", getAPDate4());
		}

		return compMap;
	}

	/**
	 * Method fillValues
	 */

	public void fillValues() {

		dv = new DateValidation();

		for (int i = 1; i < 13; i++) {
			if (i < 10) {
				_prESMonth0.addItem("0" + i);
				_prESMonth1.addItem("0" + i);
				_prESMonth2.addItem("0" + i);
				_prESMonth3.addItem("0" + i);
				_prESMonth4.addItem("0" + i);

				_prEEMonth0.addItem("0" + i);
				_prEEMonth1.addItem("0" + i);
				_prEEMonth2.addItem("0" + i);
				_prEEMonth3.addItem("0" + i);
				_prEEMonth4.addItem("0" + i);
			} else {
				_prESMonth0.addItem("" + i);
				_prESMonth1.addItem("" + i);
				_prESMonth2.addItem("" + i);
				_prESMonth3.addItem("" + i);
				_prESMonth4.addItem("" + i);

				_prEEMonth0.addItem("" + i);
				_prEEMonth1.addItem("" + i);
				_prEEMonth2.addItem("" + i);
				_prEEMonth3.addItem("" + i);
				_prEEMonth4.addItem("" + i);
			}
		}
		for (int i = dv.getYear() - 5; i < dv.getYear() + 5; i++) {
			_prESYear0.addItem("" + i);
			_prESYear1.addItem("" + i);
			_prESYear2.addItem("" + i);
			_prESYear3.addItem("" + i);
			_prESYear4.addItem("" + i);

			_prEEYear0.addItem("" + i);
			_prEEYear1.addItem("" + i);
			_prEEYear2.addItem("" + i);
			_prEEYear3.addItem("" + i);
			_prEEYear4.addItem("" + i);
		}

	}

	/**
	 * Method setCurrentValues
	 */

	public void setCurrentValues() {

		_prESYear0.setSelectedIndex(5);
		_prESYear1.setSelectedIndex(5);
		_prESYear2.setSelectedIndex(5);
		_prESYear3.setSelectedIndex(5);
		_prESYear4.setSelectedIndex(5);

		_prEEYear0.setSelectedIndex(5);
		_prEEYear1.setSelectedIndex(5);
		_prEEYear2.setSelectedIndex(5);
		_prEEYear3.setSelectedIndex(5);
		_prEEYear4.setSelectedIndex(5);

		_prESMonth0.setSelectedIndex(dv.getMonth() - 1);
		_prESMonth1.setSelectedIndex(dv.getMonth() - 1);
		_prESMonth2.setSelectedIndex(dv.getMonth() - 1);
		_prESMonth3.setSelectedIndex(dv.getMonth() - 1);
		_prESMonth4.setSelectedIndex(dv.getMonth() - 1);

		_prEEMonth0.setSelectedIndex(dv.getMonth() - 1);
		_prEEMonth1.setSelectedIndex(dv.getMonth() - 1);
		_prEEMonth2.setSelectedIndex(dv.getMonth() - 1);
		_prEEMonth3.setSelectedIndex(dv.getMonth() - 1);
		_prEEMonth4.setSelectedIndex(dv.getMonth() - 1);

		int dayno = dv.getDay() - 1;

		_prEEDay0.setSelectedIndex(dayno);
		_prEEDay1.setSelectedIndex(dayno);
		_prEEDay2.setSelectedIndex(dayno);
		_prEEDay3.setSelectedIndex(dayno);
		_prEEDay4.setSelectedIndex(dayno);

		_prESDay0.setSelectedIndex(dayno);
		_prESDay1.setSelectedIndex(dayno);
		_prESDay2.setSelectedIndex(dayno);
		_prESDay3.setSelectedIndex(dayno);
		_prESDay4.setSelectedIndex(dayno);
	}

	/**
	 * Method itemStateChanged
	 * 
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) {

		JComboBox obj = (JComboBox) e.getSource();

		if (e.getStateChange() == ItemEvent.SELECTED) {
			if (obj.equals(_prCompanyCode0)) {
				String selComp = (String) _prCompanyCode0.getSelectedItem();

				if (!selComp.equals("COMPANY")) {
					parseData(pac.getData("PRODUCT_CODE", selComp.substring(0,
					        3)), 0);
				} else {
					_prProductCode0.removeItemListener(this);
					_prProductCode0.removeAllItems();
					_prProductCode0.addItem("PRODUCT");
					_prLOB0.removeAllItems();
					_prLOB0.addItem("LINE OF BUSINESS");

					_prPlanName0.removeAllItems();
					_prPlanName0.addItem("PLAN");
					_prAPDate0.setText("");
					_prAPDate0.setEnabled(false);
					_prCP0.setSelected(false);
				}
			} else if (obj.equals(_prCompanyCode1)) {
				String selComp = (String) _prCompanyCode1.getSelectedItem();

				if (!selComp.equals("COMPANY")) {
					parseData(pac.getData("PRODUCT_CODE", selComp.substring(0,
					        3)), 1);
				} else {
					_prProductCode1.removeItemListener(this);
					_prProductCode1.removeAllItems();
					_prProductCode1.addItem("PRODUCT");
					_prLOB1.removeAllItems();
					_prLOB1.addItem("LINE OF BUSINESS");

					_prPlanName1.removeAllItems();
					_prPlanName1.addItem("PLAN");
					_prAPDate1.setText("");
					_prAPDate1.setEnabled(false);
					_prCP1.setSelected(false);
				}

			} else if (obj.equals(_prCompanyCode2)) {
				String selComp = (String) _prCompanyCode2.getSelectedItem();

				if (!selComp.equals("COMPANY")) {
					parseData(pac.getData("PRODUCT_CODE", selComp.substring(0,
					        3)), 2);
				} else {
					_prProductCode2.removeItemListener(this);
					_prProductCode2.removeAllItems();
					_prProductCode2.addItem("PRODUCT");
					_prLOB2.removeAllItems();
					_prLOB2.addItem("LINE OF BUSINESS");

					_prPlanName2.removeAllItems();
					_prPlanName2.addItem("PLAN");
					_prAPDate2.setText("");
					_prAPDate2.setEnabled(false);
					_prCP2.setSelected(false);
				}
			} else if (obj.equals(_prCompanyCode3)) {
				String selComp = (String) _prCompanyCode3.getSelectedItem();

				if (!selComp.equals("COMPANY")) {
					parseData(pac.getData("PRODUCT_CODE", selComp.substring(0,
					        3)), 3);
				} else {
					_prProductCode3.removeItemListener(this);
					_prProductCode3.removeAllItems();
					_prProductCode3.addItem("PRODUCT");
					_prLOB3.removeAllItems();
					_prLOB3.addItem("LINE OF BUSINESS");

					_prPlanName3.removeAllItems();
					_prPlanName3.addItem("PLAN");
					_prAPDate3.setText("");
					_prAPDate3.setEnabled(false);
					_prCP3.setSelected(false);
				}
			} else if (obj.equals(_prCompanyCode4)) {
				String selComp = (String) _prCompanyCode4.getSelectedItem();

				if (!selComp.equals("COMPANY")) {
					parseData(pac.getData("PRODUCT_CODE", selComp.substring(0,
					        3)), 4);
				} else {
					_prProductCode4.removeItemListener(this);
					_prProductCode4.removeAllItems();
					_prProductCode4.addItem("PRODUCT");
					_prLOB4.removeAllItems();
					_prLOB4.addItem("LINE OF BUSINESS");

					_prPlanName4.removeAllItems();
					_prPlanName4.addItem("PLAN");
					_prAPDate4.setText("");
					_prAPDate4.setEnabled(false);
					_prCP4.setSelected(false);
				}
			} else if (obj.equals(_prProductCode0)) {
				String selComp = ((String) _prCompanyCode0.getSelectedItem())
				        .substring(0, 3)
				        + "\t";
				String selProd = (String) _prProductCode0.getSelectedItem();

				if (!selProd.equals("PRODUCT")) {
					_prCP0.setSelected(false);
					_prAPDate0.setText("");
					_prAPDate0.setEnabled(false);

					if (selProd.substring(0, 1).equals("A")) {
						_prAPDate0.setEnabled(true);
					}
					if (selProd.substring(0, 1).equals("*")) {
						selProd = "**";
					}
					parseData(pac.getData("PLAN_CODE", selComp
					        + selProd.substring(0, 2)), 0);
				} else {
					_prPlanName0.removeAllItems();
					_prPlanName0.addItem("PLAN");
					_prAPDate0.setText("");
					_prAPDate0.setEnabled(false);
					_prCP0.setSelected(false);
				}

			} else if (obj.equals(_prProductCode1)) {

				String selComp = ((String) _prCompanyCode1.getSelectedItem())
				        .substring(0, 3)
				        + "\t";
				String selProd = (String) _prProductCode1.getSelectedItem();

				if (!selProd.equals("PRODUCT")) {
					_prCP1.setSelected(false);
					_prAPDate1.setText("");
					_prAPDate1.setEnabled(false);

					if (selProd.substring(0, 1).equals("A")) {
						_prAPDate1.setEnabled(true);
					}
					if (selProd.substring(0, 1).equals("*")) {
						selProd = "**";
					}

					parseData(pac.getData("PLAN_CODE", selComp
					        + selProd.substring(0, 2)), 1);
				} else {
					_prPlanName1.removeAllItems();
					_prPlanName1.addItem("PLAN");
					_prAPDate1.setText("");
					_prAPDate1.setEnabled(false);
					_prCP1.setSelected(false);
				}

			} else if (obj.equals(_prProductCode2)) {

				String selComp = ((String) _prCompanyCode2.getSelectedItem())
				        .substring(0, 3)
				        + "\t";
				String selProd = (String) _prProductCode2.getSelectedItem();

				if (!selProd.equals("PRODUCT")) {
					_prCP2.setSelected(false);
					_prAPDate2.setText("");
					_prAPDate2.setEnabled(false);

					if (selProd.substring(0, 1).equals("A")) {
						_prAPDate2.setEnabled(true);
					}
					if (selProd.substring(0, 1).equals("*")) {
						selProd = "**";
					}
					parseData(pac.getData("PLAN_CODE", selComp
					        + selProd.substring(0, 2)), 2);
				} else {
					_prPlanName2.removeAllItems();
					_prPlanName2.addItem("PLAN");
					_prAPDate2.setText("");
					_prAPDate2.setEnabled(false);
					_prCP2.setSelected(false);
				}

			} else if (obj.equals(_prProductCode3)) {
				String selComp = ((String) _prCompanyCode3.getSelectedItem())
				        .substring(0, 3)
				        + "\t";
				String selProd = (String) _prProductCode3.getSelectedItem();

				if (!selProd.equals("PRODUCT")) {
					_prCP3.setSelected(false);
					_prAPDate3.setText("");
					_prAPDate3.setEnabled(false);

					if (selProd.substring(0, 1).equals("A")) {
						_prAPDate3.setEnabled(true);
					}
					if (selProd.substring(0, 1).equals("*")) {
						selProd = "**";
					}
					parseData(pac.getData("PLAN_CODE", selComp
					        + selProd.substring(0, 2)), 3);
				} else {
					_prPlanName3.removeAllItems();
					_prPlanName3.addItem("PLAN");
					_prAPDate3.setText("");
					_prAPDate3.setEnabled(false);
					_prCP3.setSelected(false);
				}

			} else if (obj.equals(_prProductCode4)) {
				String selComp = ((String) _prCompanyCode4.getSelectedItem())
				        .substring(0, 3)
				        + "\t";
				String selProd = (String) _prProductCode4.getSelectedItem();

				if (!selProd.equals("PRODUCT")) {
					_prCP4.setSelected(false);
					_prAPDate4.setText("");
					_prAPDate4.setEnabled(false);

					if (selProd.substring(0, 1).equals("A")) {
						_prAPDate4.setEnabled(true);
					}
					if (selProd.substring(0, 1).equals("*")) {
						selProd = "**";
					}
					parseData(pac.getData("PLAN_CODE", selComp
					        + selProd.substring(0, 2)), 4);
				} else {
					_prPlanName4.removeAllItems();
					_prPlanName4.addItem("PLAN");
					_prAPDate4.setText("");
					_prAPDate4.setEnabled(false);
					_prCP4.setSelected(false);
				}
			}

		}

		if (obj.equals(_prESMonth0)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_prESDay0, dv.getDays(temp));
			}
		} else if (obj.equals(_prESMonth1)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_prESDay1, dv.getDays(temp));
			}
		} else if (obj.equals(_prESMonth2)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_prESDay2, dv.getDays(temp));
			}
		} else if (obj.equals(_prESMonth3)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_prESDay3, dv.getDays(temp));
			}
		} else if (obj.equals(_prESMonth4)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_prESDay4, dv.getDays(temp));
			}
		} else if (obj.equals(_prEEMonth0)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_prEEDay0, dv.getDays(temp));
			}
		} else if (obj.equals(_prEEMonth1)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_prEEDay1, dv.getDays(temp));
			}
		} else if (obj.equals(_prEEMonth2)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_prEEDay2, dv.getDays(temp));
			}
		} else if (obj.equals(_prEEMonth3)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_prEEDay3, dv.getDays(temp));
			}
		} else if (obj.equals(_prEEMonth4)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_prEEDay4, dv.getDays(temp));
			}
		}

	}

	/**
	 * Method fillDays
	 * 
	 * @param cbx
	 * @param days
	 */

	public void fillDays(JComboBox cbx, int days) {

		cbx.removeAllItems();

		for (int i = 1; i <= days; i++) {
			if (i < 10) {
				cbx.addItem("0" + i);
			} else {
				cbx.addItem("" + i);
			}
		}

	}

	/**
	 * Method resetFields
	 */

	public void resetFields() {

		_prCompanyCode0.setSelectedIndex(0);
		_prCompanyCode1.setSelectedIndex(0);
		_prCompanyCode2.setSelectedIndex(0);
		_prCompanyCode3.setSelectedIndex(0);
		_prCompanyCode4.setSelectedIndex(0);

		_prProductCode0.setSelectedIndex(0);
		_prProductCode1.setSelectedIndex(0);
		_prProductCode2.setSelectedIndex(0);
		_prProductCode3.setSelectedIndex(0);
		_prProductCode4.setSelectedIndex(0);

		_prLOB0.setSelectedIndex(0);
		_prLOB1.setSelectedIndex(0);
		_prLOB2.setSelectedIndex(0);
		_prLOB3.setSelectedIndex(0);
		_prLOB4.setSelectedIndex(0);

		_prPlanName0.setSelectedIndex(0);
		_prPlanName1.setSelectedIndex(0);
		_prPlanName2.setSelectedIndex(0);
		_prPlanName3.setSelectedIndex(0);
		_prPlanName4.setSelectedIndex(0);

		_prAPDate0.setText("");
		_prAPDate1.setText("");
		_prAPDate2.setText("");
		_prAPDate3.setText("");
		_prAPDate4.setText("");

		_prCP0.setSelected(false);
		_prCP1.setSelected(false);
		_prCP2.setSelected(false);
		_prCP3.setSelected(false);
		_prCP4.setSelected(false);

		setCurrentValues();

	}

	/**
	 * Method parseData
	 * 
	 * @param res
	 * @param no
	 */

	public void parseData(String res, int no) {

		StringTokenizer lineTokenizer = new StringTokenizer(res, "\n");

		while (lineTokenizer.hasMoreTokens()) {
			String nxtToken = lineTokenizer.nextToken();

			if (nxtToken.equals("Error!")) {
				String msg = lineTokenizer.nextToken();

				CscModalDialog.showInfo(msg, "PAC Billing Wizard");
				pac.resetFields();
				break;
			}
			putData(nxtToken, no);
		}

	}

	/**
	 * Method putData
	 * 
	 * @param list
	 * @param no
	 */

	public void putData(String list, int no) {

		StringTokenizer tabTokenizer = new StringTokenizer(list, "\t");
		String firstToken = tabTokenizer.nextToken();

		if (firstToken.equalsIgnoreCase("PLAN_CODE")) {
			if (no == 0) {
				_prPlanName0.removeAllItems();
				while (tabTokenizer.hasMoreTokens()) {
					_prPlanName0.addItem(tabTokenizer.nextToken());
				}
			}
			if (no == 1) {
				_prPlanName1.removeAllItems();
				while (tabTokenizer.hasMoreTokens()) {
					_prPlanName1.addItem(tabTokenizer.nextToken());
				}
			}
			if (no == 2) {
				_prPlanName2.removeAllItems();
				while (tabTokenizer.hasMoreTokens()) {
					_prPlanName2.addItem(tabTokenizer.nextToken());
				}
			}
			if (no == 3) {
				_prPlanName3.removeAllItems();
				while (tabTokenizer.hasMoreTokens()) {
					_prPlanName3.addItem(tabTokenizer.nextToken());
				}
			}
			if (no == 4) {
				_prPlanName4.removeAllItems();
				while (tabTokenizer.hasMoreTokens()) {
					_prPlanName4.addItem(tabTokenizer.nextToken());
				}
			}

		}
		if (firstToken.equalsIgnoreCase("PRODUCT_CODE")) {
			if (no == 0) {
				_prProductCode0.removeAllItems();

				while (tabTokenizer.hasMoreTokens()) {
					_prProductCode0.addItem(tabTokenizer.nextToken());
				}

				for (int k = 0; k < _prProductCode0.getItemCount(); k++) {
					if (((String) _prProductCode0.getItemAt(k)).trim()
					        .startsWith("*")) {
						_prProductCode0.insertItemAt(_prProductCode0
						        .getItemAt(k), 1);
						_prProductCode0.removeItemAt(k + 1);
					}
				}
				_prProductCode0.addItemListener(this);
			}
			if (no == 1) {
				_prProductCode1.removeAllItems();

				while (tabTokenizer.hasMoreTokens()) {
					_prProductCode1.addItem(tabTokenizer.nextToken());
				}

				for (int k = 0; k < _prProductCode1.getItemCount(); k++) {
					if (((String) _prProductCode1.getItemAt(k)).trim()
					        .startsWith("*")) {
						_prProductCode1.insertItemAt(_prProductCode1
						        .getItemAt(k), 1);
						_prProductCode1.removeItemAt(k + 1);
					}
				}
				_prProductCode1.addItemListener(this);
			}
			if (no == 2) {
				_prProductCode2.removeAllItems();

				while (tabTokenizer.hasMoreTokens()) {
					_prProductCode2.addItem(tabTokenizer.nextToken());
				}

				for (int k = 0; k < _prProductCode2.getItemCount(); k++) {
					if (((String) _prProductCode2.getItemAt(k)).trim()
					        .startsWith("*")) {
						_prProductCode2.insertItemAt(_prProductCode2
						        .getItemAt(k), 1);
						_prProductCode2.removeItemAt(k + 1);
					}
				}
				_prProductCode2.addItemListener(this);
			}
			if (no == 3) {
				_prProductCode3.removeAllItems();

				while (tabTokenizer.hasMoreTokens()) {
					_prProductCode3.addItem(tabTokenizer.nextToken());
				}

				for (int k = 0; k < _prProductCode3.getItemCount(); k++) {
					if (((String) _prProductCode3.getItemAt(k)).trim()
					        .startsWith("*")) {
						_prProductCode3.insertItemAt(_prProductCode3
						        .getItemAt(k), 1);
						_prProductCode3.removeItemAt(k + 1);
					}
				}
				_prProductCode3.addItemListener(this);
			}
			if (no == 4) {
				_prProductCode4.removeAllItems();

				while (tabTokenizer.hasMoreTokens()) {
					_prProductCode4.addItem(tabTokenizer.nextToken());
				}

				for (int k = 0; k < _prProductCode4.getItemCount(); k++) {
					if (((String) _prProductCode4.getItemAt(k)).trim()
					        .startsWith("*")) {
						_prProductCode4.insertItemAt(_prProductCode4
						        .getItemAt(k), 1);
						_prProductCode4.removeItemAt(k + 1);
					}
				}
				_prProductCode4.addItemListener(this);
			}

		}
		if (firstToken.equalsIgnoreCase("LOB_CODE")) {
			if (no == 0) {
				_prLOB0.removeAllItems();
				while (tabTokenizer.hasMoreTokens()) {
					_prLOB0.addItem(tabTokenizer.nextToken());
				}
			}
			if (no == 1) {
				_prLOB1.removeAllItems();
				while (tabTokenizer.hasMoreTokens()) {
					_prLOB1.addItem(tabTokenizer.nextToken());
				}
			}
			if (no == 2) {
				_prLOB2.removeAllItems();
				while (tabTokenizer.hasMoreTokens()) {
					_prLOB2.addItem(tabTokenizer.nextToken());
				}
			}
			if (no == 3) {
				_prLOB3.removeAllItems();
				while (tabTokenizer.hasMoreTokens()) {
					_prLOB3.addItem(tabTokenizer.nextToken());
				}
			}
			if (no == 4) {
				_prLOB4.removeAllItems();
				while (tabTokenizer.hasMoreTokens()) {
					_prLOB4.addItem(tabTokenizer.nextToken());
				}
			}
		}
	}

	public JPanel getComponent(int j) {
		return (JPanel) _prPanel.getComponent(j);
	}
}
