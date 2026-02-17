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

import javax.swing.JComboBox;
import javax.swing.JPanel;

import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.DateValidation;

/* Modifications: T0091, ENH961 */

/**
 * Class RowsPanel
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class RowsPanel implements ItemListener {

	private JPanel _rowsPanel;

	private JPanel _row0;

	private JPanel _row1;

	private JPanel _row2;

	private JPanel _row3;

	private JPanel _row4;

	private JComboBox _rowsCompanyCode0 = null;

	private JComboBox _rowsCompanyCode1 = null;

	private JComboBox _rowsCompanyCode2 = null;

	private JComboBox _rowsCompanyCode3 = null;

	private JComboBox _rowsCompanyCode4 = null;

	private JComboBox _rowsEEDay0 = null;

	private JComboBox _rowsEEDay1 = null;

	private JComboBox _rowsEEDay2 = null;

	private JComboBox _rowsEEDay3 = null;

	private JComboBox _rowsEEDay4 = null;

	private JComboBox _rowsEEMonth0 = null;

	private JComboBox _rowsEEMonth1 = null;

	private JComboBox _rowsEEMonth2 = null;

	private JComboBox _rowsEEMonth3 = null;

	private JComboBox _rowsEEMonth4 = null;

	private JComboBox _rowsEEYear0 = null;

	private JComboBox _rowsEEYear1 = null;

	private JComboBox _rowsEEYear2 = null;

	private JComboBox _rowsEEYear3 = null;

	private JComboBox _rowsEEYear4 = null;

	private JComboBox _rowsESDay0 = null;

	private JComboBox _rowsESDay1 = null;

	private JComboBox _rowsESDay2 = null;

	private JComboBox _rowsESDay3 = null;

	private JComboBox _rowsESDay4 = null;

	private JComboBox _rowsESMonth0 = null;

	private JComboBox _rowsESMonth1 = null;

	private JComboBox _rowsESMonth2 = null;

	private JComboBox _rowsESMonth3 = null;

	private JComboBox _rowsESMonth4 = null;

	private JComboBox _rowsESYear0 = null;

	private JComboBox _rowsESYear1 = null;

	private JComboBox _rowsESYear2 = null;

	private JComboBox _rowsESYear3 = null;

	private JComboBox _rowsESYear4 = null;

	private JComboBox _rowsFrequency0 = null;

	private JComboBox _rowsFrequency1 = null;

	private JComboBox _rowsFrequency2 = null;

	private JComboBox _rowsFrequency3 = null;

	private JComboBox _rowsFrequency4 = null;

	private JComboBox _rowsLOB0 = null;

	private JComboBox _rowsLOB1 = null;

	private JComboBox _rowsLOB2 = null;

	private JComboBox _rowsLOB3 = null;

	private JComboBox _rowsLOB4 = null;

	private JComboBox _rowsProductCode0 = null;

	private JComboBox _rowsProductCode1 = null;

	private JComboBox _rowsProductCode2 = null;

	private JComboBox _rowsProductCode3 = null;

	private JComboBox _rowsProductCode4 = null;

	private DateValidation dv;

	private DBNew db;

	/**
	 * Constructor RowsPanel
	 */

	public RowsPanel() {
		super();
		db = null;
		initialize();
	}

	/**
	 * Constructor RowsPanel
	 * 
	 * @param db
	 */

	public RowsPanel(DBNew db) {
		super();
		this.db = db;
		initialize();
	}

	private JComboBox getCompanyCode0() {

		if (_rowsCompanyCode0 == null) {
			try {
				_rowsCompanyCode0 = new JComboBox();
				_rowsCompanyCode0.setName("CompanyCode0");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsCompanyCode0;
	}

	private JComboBox getCompanyCode1() {

		if (_rowsCompanyCode1 == null) {
			try {
				_rowsCompanyCode1 = new JComboBox();
				_rowsCompanyCode1.setName("CompanyCode1");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsCompanyCode1;
	}

	private JComboBox getCompanyCode2() {

		if (_rowsCompanyCode2 == null) {
			try {
				_rowsCompanyCode2 = new JComboBox();
				_rowsCompanyCode2.setName("CompanyCode2");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsCompanyCode2;
	}

	private JComboBox getCompanyCode3() {

		if (_rowsCompanyCode3 == null) {
			try {
				_rowsCompanyCode3 = new JComboBox();
				_rowsCompanyCode3.setName("CompanyCode3");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsCompanyCode3;
	}

	private JComboBox getCompanyCode4() {

		if (_rowsCompanyCode4 == null) {
			try {
				_rowsCompanyCode4 = new JComboBox();
				_rowsCompanyCode4.setName("CompanyCode4");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsCompanyCode4;
	}

	private JComboBox getEEDay0() {

		if (_rowsEEDay0 == null) {
			try {
				_rowsEEDay0 = new JComboBox();
				_rowsEEDay0.setName("EEDay0");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsEEDay0;
	}

	private JComboBox getEEDay1() {

		if (_rowsEEDay1 == null) {
			try {
				_rowsEEDay1 = new JComboBox();
				_rowsEEDay1.setName("EEDay1");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsEEDay1;
	}

	private JComboBox getEEDay2() {

		if (_rowsEEDay2 == null) {
			try {
				_rowsEEDay2 = new JComboBox();
				_rowsEEDay2.setName("EEDay2");
			} catch (java.lang.Throwable _rowsExc) {

				handleException(_rowsExc);
			}
		}
		return _rowsEEDay2;
	}

	private JComboBox getEEDay3() {

		if (_rowsEEDay3 == null) {
			try {
				_rowsEEDay3 = new JComboBox();
				_rowsEEDay3.setName("EEDay3");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsEEDay3;
	}

	private JComboBox getEEDay4() {

		if (_rowsEEDay4 == null) {
			try {
				_rowsEEDay4 = new JComboBox();
				_rowsEEDay4.setName("EEDay4");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsEEDay4;
	}

	private JComboBox getEEMonth0() {

		if (_rowsEEMonth0 == null) {
			try {
				_rowsEEMonth0 = new JComboBox();
				_rowsEEMonth0.setName("EEMonth0");
				_rowsEEMonth0.addItemListener(this);
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsEEMonth0;
	}

	private JComboBox getEEMonth1() {

		if (_rowsEEMonth1 == null) {
			try {
				_rowsEEMonth1 = new JComboBox();
				_rowsEEMonth1.setName("EEMonth1");
				_rowsEEMonth1.addItemListener(this);
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsEEMonth1;
	}

	private JComboBox getEEMonth2() {

		if (_rowsEEMonth2 == null) {
			try {
				_rowsEEMonth2 = new JComboBox();
				_rowsEEMonth2.setName("EEMonth2");
				_rowsEEMonth2.addItemListener(this);
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsEEMonth2;
	}

	private JComboBox getEEMonth3() {

		if (_rowsEEMonth3 == null) {
			try {
				_rowsEEMonth3 = new JComboBox();
				_rowsEEMonth3.setName("EEMonth3");
				_rowsEEMonth3.addItemListener(this);
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsEEMonth3;
	}

	private JComboBox getEEMonth4() {

		if (_rowsEEMonth4 == null) {
			try {
				_rowsEEMonth4 = new JComboBox();
				_rowsEEMonth4.setName("EEMonth4");
				_rowsEEMonth4.addItemListener(this);
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsEEMonth4;
	}

	private JComboBox getEEYear0() {

		if (_rowsEEYear0 == null) {
			try {
				_rowsEEYear0 = new JComboBox();
				_rowsEEYear0.setName("EEYear0");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsEEYear0;
	}

	private JComboBox getEEYear1() {

		if (_rowsEEYear1 == null) {
			try {
				_rowsEEYear1 = new JComboBox();
				_rowsEEYear1.setName("EEYear1");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsEEYear1;
	}

	private JComboBox getEEYear2() {

		if (_rowsEEYear2 == null) {
			try {
				_rowsEEYear2 = new JComboBox();
				_rowsEEYear2.setName("EEYear2");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsEEYear2;
	}

	private JComboBox getEEYear3() {

		if (_rowsEEYear3 == null) {
			try {
				_rowsEEYear3 = new JComboBox();
				_rowsEEYear3.setName("EEYear3");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsEEYear3;
	}

	private JComboBox getEEYear4() {

		if (_rowsEEYear4 == null) {
			try {
				_rowsEEYear4 = new JComboBox();
				_rowsEEYear4.setName("EEYear4");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsEEYear4;
	}

	private JComboBox getESDay0() {

		if (_rowsESDay0 == null) {
			try {
				_rowsESDay0 = new JComboBox();
				_rowsESDay0.setName("ESDay0");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsESDay0;
	}

	private JComboBox getESDay1() {

		if (_rowsESDay1 == null) {
			try {
				_rowsESDay1 = new JComboBox();
				_rowsESDay1.setName("ESDay1");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsESDay1;
	}

	private JComboBox getESDay2() {

		if (_rowsESDay2 == null) {
			try {
				_rowsESDay2 = new JComboBox();
				_rowsESDay2.setName("ESDay2");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsESDay2;
	}

	private JComboBox getESDay3() {

		if (_rowsESDay3 == null) {
			try {
				_rowsESDay3 = new JComboBox();
				_rowsESDay3.setName("ESDay3");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsESDay3;
	}

	private JComboBox getESDay4() {

		if (_rowsESDay4 == null) {
			try {
				_rowsESDay4 = new JComboBox();
				_rowsESDay4.setName("ESDay4");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsESDay4;
	}

	private JComboBox getESMonth0() {

		if (_rowsESMonth0 == null) {
			try {
				_rowsESMonth0 = new JComboBox();
				_rowsESMonth0.setName("ESMonth0");
				_rowsESMonth0.addItemListener(this);
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsESMonth0;
	}

	private JComboBox getESMonth1() {

		if (_rowsESMonth1 == null) {
			try {
				_rowsESMonth1 = new JComboBox();
				_rowsESMonth1.setName("ESMonth1");
				_rowsESMonth1.addItemListener(this);
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsESMonth1;
	}

	private JComboBox getESMonth2() {

		if (_rowsESMonth2 == null) {
			try {
				_rowsESMonth2 = new JComboBox();
				_rowsESMonth2.setName("ESMonth2");
				_rowsESMonth2.addItemListener(this);
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsESMonth2;
	}

	private JComboBox getESMonth3() {

		if (_rowsESMonth3 == null) {
			try {
				_rowsESMonth3 = new JComboBox();
				_rowsESMonth3.setName("ESMonth3");
				_rowsESMonth3.addItemListener(this);
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsESMonth3;
	}

	private JComboBox getESMonth4() {

		if (_rowsESMonth4 == null) {
			try {
				_rowsESMonth4 = new JComboBox();
				_rowsESMonth4.setName("ESMonth4");
				_rowsESMonth4.addItemListener(this);
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsESMonth4;
	}

	private JComboBox getESYear0() {

		if (_rowsESYear0 == null) {
			try {
				_rowsESYear0 = new JComboBox();
				_rowsESYear0.setName("ESYear0");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsESYear0;
	}

	private JComboBox getESYear1() {

		if (_rowsESYear1 == null) {
			try {
				_rowsESYear1 = new JComboBox();
				_rowsESYear1.setName("ESYear1");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsESYear1;
	}

	private JComboBox getESYear2() {

		if (_rowsESYear2 == null) {
			try {
				_rowsESYear2 = new JComboBox();
				_rowsESYear2.setName("ESYear2");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsESYear2;
	}

	private JComboBox getESYear3() {

		if (_rowsESYear3 == null) {
			try {
				_rowsESYear3 = new JComboBox();
				_rowsESYear3.setName("ESYear3");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsESYear3;
	}

	private JComboBox getESYear4() {

		if (_rowsESYear4 == null) {
			try {
				_rowsESYear4 = new JComboBox();
				_rowsESYear4.setName("ESYear4");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsESYear4;
	}

	private JComboBox getFrequency0() {

		if (_rowsFrequency0 == null) {
			try {
				_rowsFrequency0 = new JComboBox();
				_rowsFrequency0.setName("Frequency0");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsFrequency0;
	}

	private JComboBox getFrequency1() {

		if (_rowsFrequency1 == null) {
			try {
				_rowsFrequency1 = new JComboBox();
				_rowsFrequency1.setName("Frequency1");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsFrequency1;
	}

	private JComboBox getFrequency2() {

		if (_rowsFrequency2 == null) {
			try {
				_rowsFrequency2 = new JComboBox();
				_rowsFrequency2.setName("Frequency2");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsFrequency2;
	}

	private JComboBox getFrequency3() {

		if (_rowsFrequency3 == null) {
			try {
				_rowsFrequency3 = new JComboBox();
				_rowsFrequency3.setName("Frequency3");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsFrequency3;
	}

	private JComboBox getFrequency4() {

		if (_rowsFrequency4 == null) {
			try {
				_rowsFrequency4 = new JComboBox();
				_rowsFrequency4.setName("Frequency4");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsFrequency4;
	}

	private JComboBox getLOB0() {

		if (_rowsLOB0 == null) {
			try {
				_rowsLOB0 = new JComboBox();
				_rowsLOB0.setName("LOB0");
				_rowsLOB0.addItem("LINE OF BUSINESS");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsLOB0;
	}

	private JComboBox getLOB1() {

		if (_rowsLOB1 == null) {
			try {
				_rowsLOB1 = new JComboBox();
				_rowsLOB1.setName("LOB1");
				_rowsLOB1.addItem("LINE OF BUSINESS");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsLOB1;
	}

	private JComboBox getLOB2() {

		if (_rowsLOB2 == null) {
			try {
				_rowsLOB2 = new JComboBox();
				_rowsLOB2.setName("LOB2");
				_rowsLOB2.addItem("LINE OF BUSINESS");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsLOB2;
	}

	private JComboBox getLOB3() {

		if (_rowsLOB3 == null) {
			try {
				_rowsLOB3 = new JComboBox();
				_rowsLOB3.setName("LOB3");
				_rowsLOB3.addItem("LINE OF BUSINESS");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsLOB3;
	}

	private JComboBox getLOB4() {

		if (_rowsLOB4 == null) {
			try {
				_rowsLOB4 = new JComboBox();
				_rowsLOB4.setName("LOB4");
				_rowsLOB4.addItem("LINE OF BUSINESS");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsLOB4;
	}

	private JComboBox getProductCode0() {

		if (_rowsProductCode0 == null) {
			try {
				_rowsProductCode0 = new JComboBox();
				_rowsProductCode0.setName("ProductCode0");
				_rowsProductCode0.addItem("PRODUCT");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsProductCode0;
	}

	private JComboBox getProductCode1() {

		if (_rowsProductCode1 == null) {
			try {
				_rowsProductCode1 = new JComboBox();
				_rowsProductCode1.setName("ProductCode1");
				_rowsProductCode1.addItem("PRODUCT");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsProductCode1;
	}

	private JComboBox getProductCode2() {

		if (_rowsProductCode2 == null) {
			try {
				_rowsProductCode2 = new JComboBox();
				_rowsProductCode2.setName("ProductCode2");
				_rowsProductCode2.addItem("PRODUCT");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsProductCode2;
	}

	private JComboBox getProductCode3() {

		if (_rowsProductCode3 == null) {
			try {
				_rowsProductCode3 = new JComboBox();
				_rowsProductCode3.setName("ProductCode3");
				_rowsProductCode3.addItem("PRODUCT");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsProductCode3;
	}

	private JComboBox getProductCode4() {

		if (_rowsProductCode4 == null) {
			try {
				_rowsProductCode4 = new JComboBox();
				_rowsProductCode4.setName("ProductCode4");
				_rowsProductCode4.addItem("PRODUCT");
			} catch (java.lang.Throwable _rowsExc) {
				handleException(_rowsExc);
			}
		}
		return _rowsProductCode4;
	}

	private void handleException(java.lang.Throwable exception) {
	}

	private void initialize() {
		try {
			get_rowsPanel();
			fillValues();
			setCurrentValues();
		} catch (java.lang.Throwable _rowsExc) {
			handleException(_rowsExc);
		}
	}

	protected JPanel get_rowsPanel() {
		if (_rowsPanel == null) {
			_rowsPanel = PanelBuilderFactory.createPanelWithEmptyBorder(
			        getClass().getResource("RowsPanel.pls.txt"), initMap());
			_rowsPanel.setName("RowsPanel");
		}
		return _rowsPanel;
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

	/**
	 * Method fillValues
	 */

	public void fillValues() {

		dv = new DateValidation();

		for (int i = 1; i < 13; i++) {
			if (i < 10) {
				_rowsESMonth0.addItem("0" + i);
				_rowsESMonth1.addItem("0" + i);
				_rowsESMonth2.addItem("0" + i);
				_rowsESMonth3.addItem("0" + i);
				_rowsESMonth4.addItem("0" + i);

				_rowsEEMonth0.addItem("0" + i);
				_rowsEEMonth1.addItem("0" + i);
				_rowsEEMonth2.addItem("0" + i);
				_rowsEEMonth3.addItem("0" + i);
				_rowsEEMonth4.addItem("0" + i);
			} else {
				_rowsESMonth0.addItem("" + i);
				_rowsESMonth1.addItem("" + i);
				_rowsESMonth2.addItem("" + i);
				_rowsESMonth3.addItem("" + i);
				_rowsESMonth4.addItem("" + i);

				_rowsEEMonth0.addItem("" + i);
				_rowsEEMonth1.addItem("" + i);
				_rowsEEMonth2.addItem("" + i);
				_rowsEEMonth3.addItem("" + i);
				_rowsEEMonth4.addItem("" + i);
			}
		}
		for (int i = dv.getYear() - 5; i < dv.getYear() + 5; i++) {
			_rowsESYear0.addItem("" + i);
			_rowsESYear1.addItem("" + i);
			_rowsESYear2.addItem("" + i);
			_rowsESYear3.addItem("" + i);
			_rowsESYear4.addItem("" + i);

			_rowsEEYear0.addItem("" + i);
			_rowsEEYear1.addItem("" + i);
			_rowsEEYear2.addItem("" + i);
			_rowsEEYear3.addItem("" + i);
			_rowsEEYear4.addItem("" + i);
		}

	}

	/**
	 * Method setCurrentValues
	 */

	public void setCurrentValues() {

		_rowsESYear0.setSelectedIndex(5);
		_rowsESYear1.setSelectedIndex(5);
		_rowsESYear2.setSelectedIndex(5);
		_rowsESYear3.setSelectedIndex(5);
		_rowsESYear4.setSelectedIndex(5);

		_rowsEEYear0.setSelectedIndex(5);
		_rowsEEYear1.setSelectedIndex(5);
		_rowsEEYear2.setSelectedIndex(5);
		_rowsEEYear3.setSelectedIndex(5);
		_rowsEEYear4.setSelectedIndex(5);

		_rowsESMonth0.setSelectedIndex(dv.getMonth() - 1);
		_rowsESMonth1.setSelectedIndex(dv.getMonth() - 1);
		_rowsESMonth2.setSelectedIndex(dv.getMonth() - 1);
		_rowsESMonth3.setSelectedIndex(dv.getMonth() - 1);
		_rowsESMonth4.setSelectedIndex(dv.getMonth() - 1);

		_rowsEEMonth0.setSelectedIndex(dv.getMonth() - 1);
		_rowsEEMonth1.setSelectedIndex(dv.getMonth() - 1);
		_rowsEEMonth2.setSelectedIndex(dv.getMonth() - 1);
		_rowsEEMonth3.setSelectedIndex(dv.getMonth() - 1);
		_rowsEEMonth4.setSelectedIndex(dv.getMonth() - 1);

		int dayno = dv.getDay() - 1;

		_rowsEEDay0.setSelectedIndex(dayno);
		_rowsEEDay1.setSelectedIndex(dayno);
		_rowsEEDay2.setSelectedIndex(dayno);
		_rowsEEDay3.setSelectedIndex(dayno);
		_rowsEEDay4.setSelectedIndex(dayno);

		_rowsESDay0.setSelectedIndex(dayno);
		_rowsESDay1.setSelectedIndex(dayno);
		_rowsESDay2.setSelectedIndex(dayno);
		_rowsESDay3.setSelectedIndex(dayno);
		_rowsESDay4.setSelectedIndex(dayno);
	}

	/**
	 * Method itemStateChanged
	 * 
	 * @param e
	 */

	public void itemStateChanged(ItemEvent e) {

		JComboBox obj = (JComboBox) e.getSource();

		if (e.getStateChange() == ItemEvent.SELECTED) {
			if (obj.equals(_rowsCompanyCode0)) {
				String selComp = (String) _rowsCompanyCode0.getSelectedItem();

				if (!selComp.equals("COMPANY")) {
					parseData(db.getData("PRODUCT_CODE&BILLING_FREQUENCY",
					        selComp.substring(0, 3)), 0);
				} else {
					_rowsProductCode0.removeAllItems();
					_rowsProductCode0.addItem("PRODUCT");
					_rowsLOB0.removeAllItems();
					_rowsLOB0.addItem("LINE OF BUSINESS");
				}
			} else if (obj.equals(_rowsCompanyCode1)) {

				String selComp = (String) _rowsCompanyCode1.getSelectedItem();

				if (!selComp.equals("COMPANY")) {
					parseData(db.getData("PRODUCT_CODE&BILLING_FREQUENCY",
					        selComp.substring(0, 3)), 1);
				} else {
					_rowsProductCode1.removeAllItems();
					_rowsProductCode1.addItem("PRODUCT");
					_rowsLOB1.removeAllItems();
					_rowsLOB1.addItem("LINE OF BUSINESS");
				}
			} else if (obj.equals(_rowsCompanyCode2)) {
				String selComp = (String) _rowsCompanyCode2.getSelectedItem();

				if (!selComp.equals("COMPANY")) {
					parseData(db.getData("PRODUCT_CODE&BILLING_FREQUENCY",
					        selComp.substring(0, 3)), 2);
				} else {
					_rowsProductCode2.removeAllItems();
					_rowsProductCode2.addItem("PRODUCT");
					_rowsLOB2.removeAllItems();
					_rowsLOB2.addItem("LINE OF BUSINESS");
				}
			} else if (obj.equals(_rowsCompanyCode3)) {
				String selComp = (String) _rowsCompanyCode3.getSelectedItem();

				if (!selComp.equals("COMPANY")) {
					parseData(db.getData("PRODUCT_CODE&BILLING_FREQUENCY",
					        selComp.substring(0, 3)), 3);
				} else {
					_rowsProductCode3.removeAllItems();
					_rowsProductCode3.addItem("PRODUCT");
					_rowsLOB3.removeAllItems();
					_rowsLOB3.addItem("LINE OF BUSINESS");
				}
			} else if (obj.equals(_rowsCompanyCode4)) {

				String selComp = (String) _rowsCompanyCode4.getSelectedItem();

				if (!selComp.equals("COMPANY")) {
					parseData(db.getData("PRODUCT_CODE&BILLING_FREQUENCY",
					        selComp.substring(0, 3)), 4);
				} else {
					_rowsProductCode4.removeAllItems();
					_rowsProductCode4.addItem("PRODUCT");
					_rowsLOB4.removeAllItems();
					_rowsLOB4.addItem("LINE OF BUSINESS");
				}

			}
		}

		if (obj.equals(_rowsESMonth0)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_rowsESDay0, dv.getDays(temp));
			}
		} else if (obj.equals(_rowsESMonth1)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_rowsESDay1, dv.getDays(temp));
			}
		} else if (obj.equals(_rowsESMonth2)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_rowsESDay2, dv.getDays(temp));
			}
		} else if (obj.equals(_rowsESMonth3)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_rowsESDay3, dv.getDays(temp));
			}
		} else if (obj.equals(_rowsESMonth4)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_rowsESDay4, dv.getDays(temp));
			}
		} else if (obj.equals(_rowsEEMonth0)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_rowsEEDay0, dv.getDays(temp));
			}
		} else if (obj.equals(_rowsEEMonth1)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_rowsEEDay1, dv.getDays(temp));
			}
		} else if (obj.equals(_rowsEEMonth2)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_rowsEEDay2, dv.getDays(temp));
			}
		} else if (obj.equals(_rowsEEMonth3)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_rowsEEDay3, dv.getDays(temp));
			}
		} else if (obj.equals(_rowsEEMonth4)) {
			if (e.getStateChange() == ItemEvent.SELECTED) {
				int temp = Integer.parseInt((String) obj.getSelectedItem());

				fillDays(_rowsEEDay4, dv.getDays(temp));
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

		_rowsCompanyCode0.setSelectedIndex(0);
		_rowsCompanyCode1.setSelectedIndex(0);
		_rowsCompanyCode2.setSelectedIndex(0);
		_rowsCompanyCode3.setSelectedIndex(0);
		_rowsCompanyCode4.setSelectedIndex(0);

		_rowsProductCode0.setSelectedIndex(0);
		_rowsProductCode1.setSelectedIndex(0);
		_rowsProductCode2.setSelectedIndex(0);
		_rowsProductCode3.setSelectedIndex(0);
		_rowsProductCode4.setSelectedIndex(0);

		_rowsLOB0.setSelectedIndex(0);
		_rowsLOB1.setSelectedIndex(0);
		_rowsLOB2.setSelectedIndex(0);
		_rowsLOB3.setSelectedIndex(0);
		_rowsLOB4.setSelectedIndex(0);

		_rowsFrequency0.setSelectedIndex(0);
		_rowsFrequency1.setSelectedIndex(0);
		_rowsFrequency2.setSelectedIndex(0);
		_rowsFrequency3.setSelectedIndex(0);
		_rowsFrequency4.setSelectedIndex(0);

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

				CscModalDialog.showInfo(msg, "Billing Wizard");
				db.resetFields();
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

		if (firstToken.equalsIgnoreCase("PRODUCT_CODE")) {

			if (no == 0) {
				_rowsProductCode0.removeAllItems();

				while (tabTokenizer.hasMoreTokens()) {
					_rowsProductCode0.addItem(tabTokenizer.nextToken());
				}

				for (int k = 0; k < _rowsProductCode0.getItemCount(); k++) {
					if (((String) _rowsProductCode0.getItemAt(k)).trim()
					        .startsWith("*")) {
						_rowsProductCode0.insertItemAt(_rowsProductCode0
						        .getItemAt(k), 1);
						_rowsProductCode0.removeItemAt(k + 1);
					}
				}

			}
			if (no == 1) {
				_rowsProductCode1.removeAllItems();

				while (tabTokenizer.hasMoreTokens()) {
					_rowsProductCode1.addItem(tabTokenizer.nextToken());
				}

				for (int k = 0; k < _rowsProductCode1.getItemCount(); k++) {
					if (((String) _rowsProductCode1.getItemAt(k)).trim()
					        .startsWith("*")) {
						_rowsProductCode1.insertItemAt(_rowsProductCode1
						        .getItemAt(k), 1);
						_rowsProductCode1.removeItemAt(k + 1);
					}
				}
			}
			if (no == 2) {
				_rowsProductCode2.removeAllItems();

				while (tabTokenizer.hasMoreTokens()) {
					_rowsProductCode2.addItem(tabTokenizer.nextToken());
				}

				for (int k = 0; k < _rowsProductCode2.getItemCount(); k++) {
					if (((String) _rowsProductCode2.getItemAt(k)).trim()
					        .startsWith("*")) {
						_rowsProductCode2.insertItemAt(_rowsProductCode2
						        .getItemAt(k), 1);
						_rowsProductCode2.removeItemAt(k + 1);
					}
				}
			}
			if (no == 3) {
				_rowsProductCode3.removeAllItems();

				while (tabTokenizer.hasMoreTokens()) {
					_rowsProductCode3.addItem(tabTokenizer.nextToken());
				}

				for (int k = 0; k < _rowsProductCode3.getItemCount(); k++) {
					if (((String) _rowsProductCode3.getItemAt(k)).trim()
					        .startsWith("*")) {
						_rowsProductCode3.insertItemAt(_rowsProductCode3
						        .getItemAt(k), 1);
						_rowsProductCode3.removeItemAt(k + 1);
					}
				}
			}
			if (no == 4) {
				_rowsProductCode4.removeAllItems();

				while (tabTokenizer.hasMoreTokens()) {
					_rowsProductCode4.addItem(tabTokenizer.nextToken());
				}

				for (int k = 0; k < _rowsProductCode4.getItemCount(); k++) {
					if (((String) _rowsProductCode4.getItemAt(k)).trim()
					        .startsWith("*")) {
						_rowsProductCode4.insertItemAt(_rowsProductCode4
						        .getItemAt(k), 1);
						_rowsProductCode4.removeItemAt(k + 1);
					}
				}
			}

		}
		if (firstToken.equalsIgnoreCase("LOB_CODE")) {
			if (no == 0) {
				_rowsLOB0.removeAllItems();
				while (tabTokenizer.hasMoreTokens()) {
					_rowsLOB0.addItem(tabTokenizer.nextToken());
				}
			}
			if (no == 1) {
				_rowsLOB1.removeAllItems();
				while (tabTokenizer.hasMoreTokens()) {
					_rowsLOB1.addItem(tabTokenizer.nextToken());
				}
			}
			if (no == 2) {
				_rowsLOB2.removeAllItems();
				while (tabTokenizer.hasMoreTokens()) {
					_rowsLOB2.addItem(tabTokenizer.nextToken());
				}
			}
			if (no == 3) {
				_rowsLOB3.removeAllItems();
				while (tabTokenizer.hasMoreTokens()) {
					_rowsLOB3.addItem(tabTokenizer.nextToken());
				}
			}
			if (no == 4) {
				_rowsLOB4.removeAllItems();
				while (tabTokenizer.hasMoreTokens()) {
					_rowsLOB4.addItem(tabTokenizer.nextToken());
				}
			}

		}

	}

	public JPanel getComponent(int j) {
		return (JPanel) _rowsPanel.getComponent(j);
	}

	public JPanel getRow(int j) {
		JPanel row = PanelBuilderFactory.createPanelWithEmptyBorder(getClass()
		        .getResource("RowsPanel_Row.pls.txt"), initRowMap(j));

		return row;
	}

	private Map<String, Object> initRowMap(int j) {
		Map<String, Object> compMap = new HashMap<String, Object>();

		if (j == 0) {
			compMap.put("compCodeCombo", getCompanyCode0());
			compMap.put("prodCodeCombo", getProductCode0());
			compMap.put("lobCombo", getLOB0());
			compMap.put("frequencyCombo", getFrequency0());
			compMap.put("esdateMMCombo", getESMonth0());
			compMap.put("eedateMMCombo", getEEMonth0());
			compMap.put("esdateDDCombo", getESDay0());
			compMap.put("eedateDDCombo", getEEDay0());
			compMap.put("esdateYYYYCombo", getESYear0());
			compMap.put("eedateYYYYCombo", getEEYear0());
		}

		else if (j == 1) {
			compMap.put("compCodeCombo", getCompanyCode1());
			compMap.put("prodCodeCombo", getProductCode1());
			compMap.put("lobCombo", getLOB1());
			compMap.put("frequencyCombo", getFrequency1());
			compMap.put("esdateMMCombo", getESMonth1());
			compMap.put("eedateMMCombo", getEEMonth1());
			compMap.put("esdateDDCombo", getESDay1());
			compMap.put("eedateDDCombo", getEEDay1());
			compMap.put("esdateYYYYCombo", getESYear1());
			compMap.put("eedateYYYYCombo", getEEYear1());
		}

		if (j == 2) {
			compMap.put("compCodeCombo", getCompanyCode2());
			compMap.put("prodCodeCombo", getProductCode2());
			compMap.put("lobCombo", getLOB2());
			compMap.put("frequencyCombo", getFrequency2());
			compMap.put("esdateMMCombo", getESMonth2());
			compMap.put("eedateMMCombo", getEEMonth2());
			compMap.put("esdateDDCombo", getESDay2());
			compMap.put("eedateDDCombo", getEEDay2());
			compMap.put("esdateYYYYCombo", getESYear2());
			compMap.put("eedateYYYYCombo", getEEYear2());
		}

		if (j == 3) {
			compMap.put("compCodeCombo", getCompanyCode3());
			compMap.put("prodCodeCombo", getProductCode3());
			compMap.put("lobCombo", getLOB3());
			compMap.put("frequencyCombo", getFrequency3());
			compMap.put("esdateMMCombo", getESMonth3());
			compMap.put("eedateMMCombo", getEEMonth3());
			compMap.put("esdateDDCombo", getESDay3());
			compMap.put("eedateDDCombo", getEEDay3());
			compMap.put("esdateYYYYCombo", getESYear3());
			compMap.put("eedateYYYYCombo", getEEYear3());
		}

		if (j == 4) {
			compMap.put("compCodeCombo", getCompanyCode4());
			compMap.put("prodCodeCombo", getProductCode4());
			compMap.put("lobCombo", getLOB4());
			compMap.put("frequencyCombo", getFrequency4());
			compMap.put("esdateMMCombo", getESMonth4());
			compMap.put("eedateMMCombo", getEEMonth4());
			compMap.put("esdateDDCombo", getESDay4());
			compMap.put("eedateDDCombo", getEEDay4());
			compMap.put("esdateYYYYCombo", getESYear4());
			compMap.put("eedateYYYYCombo", getEEYear4());
		}

		return compMap;
	}
}
