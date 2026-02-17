/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards;

import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JViewport;
import javax.swing.JTextPane;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HyperLinkLabel;
import com.csc.fsg.life.pw.client.util.WizardCustomDocument;

/* Modifications: T0091, ENH961, CCCV-E814 */
// CCCV-E814 - use dispose to close frame

/**
 * Class LobScr1
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class LobScr1 implements ActionListener {

	private JScrollPane _lob1Scroll = null;

	private JPanel _lob1Panel = null;

	private JScrollPane _lob1MainScroll = null;

	private JPanel _lob1MainPanel = null;

	private JComboBox _lob1ProjNameCombo = null;

	private HyperLinkLabel _lob1CompanyCodeLink = null;

	private JComboBox _lob1CompanyCodeCombo = null;

	private HyperLinkLabel _lob1LobNameLink = null;

	private JTextField _lob1LobNameText = null;

	private HyperLinkLabel _lob1AbbrLobNameLink = null;

	private JTextField _lob1AbbrLobNameText = null;

	private HyperLinkLabel _lob1LobCodeLink = null;

	private JTextField _lob1LobCodeText = null;

	private HyperLinkLabel _lob1AnnTypeLink = null;

	private JComboBox _lob1AnnTypeCombo = null;

	private HyperLinkLabel _lob1AnnOriginLink = null;

	private JComboBox _lob1AnnOriginCombo = null;

	private HyperLinkLabel _lob1QualIndLink = null;

	private JComboBox _lob1QualIndCombo = null;

	private HyperLinkLabel _lob1GroupIndLink = null;

	private JComboBox _lob1GroupIndCombo = null;

	private HyperLinkLabel _lob1PensionIndLink = null;

	private JComboBox _lob1PensionIndCombo = null;

	private JPanel _lob1CommandPanel = null;

	private JButton _lob1BackBut = null;
	
	private JButton _lob1CancelButton = null;

	private JButton _lob1FinishBut = null;

	private JButton _lob1NextBut = null;

	private JButton _lob1ResetBut = null;

	private JTextPane _lob1TopTextPane = null;

	private JTextPane _lob1BottomTextPane = null;

	private JTextPane _lob1AnnOriginTextPane = null;

	private JTextPane _lob1QualIndTextPane = null;

	private String _projectName = null;

	private String _companyName = null;

	public String _lobName = null;

	private String _lobAbbrName = null;

	private String _lobCode = null;

	private String _annuityType = null;

	private String _annuityOrigin = null;

	private String _qualificationIndicator = null;

	private String _groupIndicator = null;

	private String _pensionIndicator = null;

	private WizardCustomDocument doc;

	private boolean checkStatus = false;

	private LOBInternalFrame _inter = null;

	private ProductWizardApplet _parent = null;

	private String url = null;

	// public static final char ASTERISK = '*';

	// public static final char HIGHVALUE =
	// Constants.HIGHVALUES_1_BYTE.charAt(0);

	// public static final char CONCHAR = '|';

	private static Log _log = PWClientLogManager.getLog();

	private static String helpPath = ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T008X.htm";

	/**
	 * Constructor LobScr1
	 */

	public LobScr1() {
		super();
		initialize();
	}

	/**
	 * Constructor LobScr1
	 *
	 * @param papp
	 * @param lg
	 * @param interlob
	 */

	public LobScr1(ProductWizardApplet papp, LOBInternalFrame interlob) {

		super();
		_parent = papp;
		_inter = interlob;
		initialize();
	}

	/**
	 * Method setURL
	 *
	 * @param url
	 */

	public void setURL(String url) {
		this.url = url;
	}

	/**
	 * Method getURL
	 *
	 * @return
	 */

	public String getURL() {

		StringTokenizer remhash = new StringTokenizer(url, "#");

		return remhash.nextToken().trim();
	}

	/**
	 * @return Returns the _lob1Panel.
	 */
	public JPanel get_lob1Panel() {
		if (_lob1Panel == null) {
			_lob1Panel = PanelBuilderFactory.createPanel(getClass()
					.getResource("LobScr1.pls.txt"), initMap());
		}
		return _lob1Panel;
	}

	protected Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("topTextPane", getTopTextPane());
		compMap.put("mainPanel", getMainScroll());
		compMap.put("bottomTextPane", getBottomTextPane());
		compMap.put("commandPanel", getCommandPanel());

		return compMap;
	}

	/**
	 * @return Returns the _lob1Scroll.
	 */
	public JScrollPane get_lob1Scroll() {
		if (_lob1Scroll == null) {
			_lob1Scroll = new JScrollPane(get_lob1Panel());
		}
		return _lob1Scroll;
	}

	protected JLabel getAbbrLobNameLink() {

		if (_lob1AbbrLobNameLink == null) {
			try {
				_lob1AbbrLobNameLink = new HyperLinkLabel(
						"Abbreviated Line Of Business Name", _parent,
						helpPath+"#LOB_NM_ABBRV");
				_lob1AbbrLobNameLink.setName("Abe_Lob_Name_Lbl");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1AbbrLobNameLink;
	}

	protected JLabel getAnnTypeLink() {

		if (_lob1AnnTypeLink == null) {
			try {
				_lob1AnnTypeLink = new HyperLinkLabel("Annuity Type", _parent,
				        helpPath+"#ANNUITY_TYPE");
				_lob1AnnTypeLink.setName("AnnTypeLink");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1AnnTypeLink;
	}

	/**
	 * Method getAnnuityType
	 *
	 * @return
	 */

	public JComboBox getAnnuityType() {

		if (_lob1AnnTypeCombo == null) {
			try {
				_lob1AnnTypeCombo = new JComboBox();
				_lob1AnnTypeCombo.setName("ANNUITY_TYPE");
				_lob1AnnTypeCombo.setDoubleBuffered(true);
				_lob1AnnTypeCombo.setEditable(false);
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1AnnTypeCombo;
	}

	protected JLabel getAnnOriginLink() {

		if (_lob1AnnOriginLink == null) {
			try {
				_lob1AnnOriginLink = new HyperLinkLabel("Annuity Origin",
						_parent,
						helpPath+"#DEFERRED_IMMED_IND");
				_lob1AnnOriginLink.setName("AnnOriginLink");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1AnnOriginLink;
	}

	/**
	 * Method getAnnuityOrigin
	 *
	 * @return
	 */

	public JComboBox getAnnuityOrigin() {

		if (_lob1AnnOriginCombo == null) {
			try {
				_lob1AnnOriginCombo = new JComboBox();
				_lob1AnnOriginCombo.setName("ANNUITY_ORIGIN");
				_lob1AnnOriginCombo.setDoubleBuffered(true);
				_lob1AnnOriginCombo.setEditable(false);
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1AnnOriginCombo;
	}

	protected JButton getBackBut() {

		if (_lob1BackBut == null) {
			try {
				_lob1BackBut = new JButton("Back");
				_lob1BackBut.setName("BackBut");
				_lob1BackBut.setEnabled(false);
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1BackBut;
	}

	private JButton getCancelBut() {

		if (_lob1CancelButton == null) {
			try {
				_lob1CancelButton = new JButton("Cancel");
				_lob1CancelButton.setName("CancelBut");
				_lob1CancelButton.setActionCommand("Cancel");
				_lob1CancelButton.addActionListener(this);
			} catch (java.lang.Throwable _lob1Exc) {

				handleException(_lob1Exc);
			}
		}
		return _lob1CancelButton;
	}

	protected JLabel getLobNameLink() {

		if (_lob1LobNameLink == null) {
			try {
				_lob1LobNameLink = new HyperLinkLabel("Line of Business Name",
						_parent,
						helpPath+"#LOB_NAME");
				_lob1LobNameLink.setName("LobNameLink");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1LobNameLink;
	}

	/**
	 * Method getCompanyCode
	 *
	 * @return
	 */

	public JComboBox getCompanyCode() {

		if (_lob1CompanyCodeCombo == null) {
			try {
				_lob1CompanyCodeCombo = new JComboBox();
				_lob1CompanyCodeCombo.setName("COMPANY_CODE");
				_lob1CompanyCodeCombo.setEditable(false);
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1CompanyCodeCombo;
	}

	protected JButton getFinishBut() {

		if (_lob1FinishBut == null) {
			try {
				_lob1FinishBut = new JButton("Finish");
				_lob1FinishBut.setName("FinishBut");
				_lob1FinishBut.setEnabled(false);
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1FinishBut;
	}

	/**
	 * Method getGroupIndicator
	 *
	 * @return
	 */

	public JComboBox getGroupIndicator() {

		if (_lob1GroupIndCombo == null) {
			try {
				_lob1GroupIndCombo = new JComboBox();
				_lob1GroupIndCombo.setName("GROUP_INDICATOR");
				_lob1GroupIndCombo.setDoubleBuffered(true);
				_lob1GroupIndCombo.setEditable(false);
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1GroupIndCombo;
	}

	protected JLabel getGroupIndLink() {

		if (_lob1GroupIndLink == null) {
			try {
				_lob1GroupIndLink = new HyperLinkLabel(
						"Individual/Group Indicator", _parent,
						helpPath+"#GROUP_INDICATOR");
				_lob1GroupIndLink.setName("GroupIndLink");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1GroupIndLink;
	}

	protected JTextField getLobCode() {

		if (_lob1LobCodeText == null) {
			doc = new WizardCustomDocument(
					WizardCustomDocument.ALPHANUMERIC_DATA, 3);
			try {
				_lob1LobCodeText = new JTextField();
				_lob1LobCodeText.setName("LOB_CODE");
				_lob1LobCodeText.setDocument(doc);
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1LobCodeText;
	}

	protected JLabel getLobCodeLink() {

		if (_lob1LobCodeLink == null) {
			try {
				_lob1LobCodeLink = new HyperLinkLabel("Line of Business Code",
						_parent,
						helpPath+"#LOB_CODE");
				_lob1LobCodeLink.setName("Lob_Code_Lbl");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1LobCodeLink;
	}

	/**
	 * Method getLOB_NAME
	 *
	 * @return
	 */

	public JTextField getLobName() {

		if (_lob1LobNameText == null) {
			doc = new WizardCustomDocument(
					WizardCustomDocument.ALPHANUMERIC_DATA, 25);
			try {
				_lob1LobNameText = new JTextField();
				_lob1LobNameText.setName("LOB_NAME");
				_lob1LobNameText.setDocument(doc);
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1LobNameText;
	}

	protected JTextField getAbbrLobName() {

		if (_lob1AbbrLobNameText == null) {
			doc = new WizardCustomDocument(
					WizardCustomDocument.ALPHANUMERIC_DATA, 10);
			try {
				_lob1AbbrLobNameText = new JTextField();
				_lob1AbbrLobNameText.setName("LOB_NM_ABBRV");
				_lob1AbbrLobNameText.setDocument(doc);
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1AbbrLobNameText;
	}

	protected JTextPane getQualIndTextPane() {
		if (_lob1QualIndTextPane == null) {
			_lob1QualIndTextPane = new JTextPane();
			_lob1QualIndTextPane
					.setText("The calculation of gain due to a distribution is based on the contract having a qualified or non-qualified tax status. ");
			_lob1QualIndTextPane.setEditable(false);
		}

		return _lob1QualIndTextPane;
	}

	protected JTextPane getAnnOriginTextPane() {
		if (_lob1AnnOriginTextPane == null) {
			_lob1AnnOriginTextPane = new JTextPane();
			_lob1AnnOriginTextPane
					.setText("If this Line of Business is for Annuity products, select the origin of the annuity product");
			_lob1AnnOriginTextPane.setEditable(false);
		}

		return _lob1AnnOriginTextPane;
	}

	protected JTextPane getBottomTextPane() {
		if (_lob1BottomTextPane == null) {
			_lob1BottomTextPane = new JTextPane();
			_lob1BottomTextPane
					.setText("Once you have completed answering all the above questions, select 'Next' to view the 'Information' page that will guide you to other wizards or tables that may need updating.");
			_lob1BottomTextPane.setEditable(false);
		}
		return _lob1BottomTextPane;
	}

	protected JTextPane getTopTextPane() {
		if (_lob1TopTextPane == null) {
			_lob1TopTextPane = new JTextPane();
			_lob1TopTextPane
					.setText("Please answer the following Line Of Business questions to update the Line Of Business Table(T008X)");
			_lob1TopTextPane.setEditable(false);
		}
		return _lob1TopTextPane;
	}

	protected JScrollPane getMainScroll() {

		if (_lob1MainScroll == null) {
			try {
				_lob1MainScroll = new JScrollPane(getLob1MainPanel());
				_lob1MainScroll.setName("MainScroll");
				_lob1MainScroll.getViewport().setScrollMode(
						JViewport.BACKINGSTORE_SCROLL_MODE);
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1MainScroll;
	}

	protected JButton getNextBut() {

		if (_lob1NextBut == null) {
			try {
				_lob1NextBut = new JButton("Next");
				_lob1NextBut.setName("NextBut");
				_lob1NextBut.setEnabled(true);
				_lob1NextBut.addActionListener(this);
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1NextBut;
	}

	protected JPanel getLob1MainPanel() {

		if (_lob1MainPanel == null) {
			try {
				_lob1MainPanel = PanelBuilderFactory.createPanel(getClass()
						.getResource("LobScr1_Main.pls.txt"), initMainMap());
				_lob1MainPanel.setName("PanelInScroll");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1MainPanel;
	}

	protected Map<String, Object> initMainMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("projNameCombo", getProjNameCombo());

		compMap.put("compCodeLbl", getCompanyCodeLink());
		compMap.put("compCodeCombo", getCompanyCode());

		compMap.put("lobNameLbl", getLobNameLink());
		compMap.put("lobNameText", getLobName());

		compMap.put("abbrNameLbl", getAbbrLobNameLink());
		compMap.put("abbrNameText", getAbbrLobName());

		compMap.put("lobCodeLbl", getLobCodeLink());
		compMap.put("lobCodeText", getLobCode());

		compMap.put("annTypeLbl", getAnnTypeLink());
		compMap.put("annTypeCombo", getAnnuityType());

		compMap.put("annOriginTextPane", getAnnOriginTextPane());
		compMap.put("annOriginLbl", getAnnOriginLink());
		compMap.put("annOriginCombo", getAnnuityOrigin());

		compMap.put("qualIndTextPane", getQualIndTextPane());
		compMap.put("qualIndLbl", getQualIndLink());
		compMap.put("qualIndCombo", getQualIndicator());

		compMap.put("groupIndLbl", getGroupIndLink());
		compMap.put("groupIndCombo", getGroupIndicator());

		compMap.put("pensionIndLbl", getPensionIndLink());
		compMap.put("pensionIndCombo", getPensionIndicator());

		return compMap;
	}

	protected JPanel getCommandPanel() {

		if (_lob1CommandPanel == null) {
			try {
				_lob1CommandPanel = PanelBuilderFactory.createPanel(getClass()
						.getResource("ResetNextBackFinish.pls.txt"),
						initCommandMap());
				_lob1CommandPanel.setName("ButtonPanel");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1CommandPanel;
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

	protected JLabel getPensionIndLink() {

		if (_lob1PensionIndLink == null) {
			try {
				_lob1PensionIndLink = new HyperLinkLabel("Pension Indicator",
						_parent,
						helpPath+"#PENSION_INDICATOR");
				_lob1PensionIndLink.setName("PensionIndLink");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1PensionIndLink;
	}

	/**
	 * Method getPensionIndicator
	 *
	 * @return
	 */

	public JComboBox getPensionIndicator() {

		if (_lob1PensionIndCombo == null) {
			try {
				_lob1PensionIndCombo = new JComboBox();
				_lob1PensionIndCombo.setName("PENSION_INDICATOR");
				_lob1PensionIndCombo.setDoubleBuffered(true);
				_lob1PensionIndCombo.setEditable(false);
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1PensionIndCombo;
	}

	protected JLabel getCompanyCodeLink() {

		if (_lob1CompanyCodeLink == null) {
			try {
				_lob1CompanyCodeLink = new HyperLinkLabel("Processing Company",
						_parent,
						helpPath+"#COMPANY_CODE");
				_lob1CompanyCodeLink.setName("CompanyCodeLink");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1CompanyCodeLink;
	}

	/**
	 * Method getPROJECT_NAME_CMB
	 *
	 * @return
	 */

	public JComboBox getProjNameCombo() {

		if (_lob1ProjNameCombo == null) {
			try {
				_lob1ProjNameCombo = new JComboBox();
				_lob1ProjNameCombo.setName("PROJECT_NAME_CMB");
				_lob1ProjNameCombo.setEditable(true);
				// WMA TT SPR# 618 - use custom editor for project name
				_lob1ProjNameCombo.setEditor(new CscProjectComboBoxEditor());
				_lob1ProjNameCombo.addItemListener(new ItemListener() {
					public void itemStateChanged(ItemEvent e) {
						if ((e != null)
								&& (e.getStateChange() == ItemEvent.SELECTED)) {
							JComboBox cb = (JComboBox) e.getSource();
							String newItem = ((String) cb.getSelectedItem())
									.trim().toUpperCase();
							cb.setSelectedItem(newItem);
						}
					}
				});

			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1ProjNameCombo;
	}

	/**
	 * Method getQualIndicator
	 *
	 * @return
	 */

	public JComboBox getQualIndicator() {

		if (_lob1QualIndCombo == null) {
			try {
				_lob1QualIndCombo = new JComboBox();
				_lob1QualIndCombo.setName("QUAL_IND");
				_lob1QualIndCombo.setDoubleBuffered(true);
				_lob1QualIndCombo.setEditable(false);
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1QualIndCombo;
	}

	protected JButton getResetBut() {

		if (_lob1ResetBut == null) {
			try {
				_lob1ResetBut = new JButton("Reset");
				_lob1ResetBut.setName("ResetBut");
				_lob1ResetBut.setEnabled(true);
				_lob1ResetBut.addActionListener(this);
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1ResetBut;
	}

	protected JLabel getQualIndLink() {

		if (_lob1QualIndLink == null) {
			try {
				_lob1QualIndLink = new HyperLinkLabel(
						"Tax Qualification Indicator", _parent,
						helpPath+"#QUAL_IND");
				_lob1QualIndLink.setName("QualIndLink");
			} catch (java.lang.Throwable _lob1Exc) {
				handleException(_lob1Exc);
			}
		}
		return _lob1QualIndLink;
	}

	protected void initialize() {

		try {
			get_lob1Scroll();
		} catch (java.lang.Throwable _lob1Exc) {
			handleException(_lob1Exc);
		}

	}

	/**
	 * Method actionPerformed
	 *
	 * @param e
	 */

	public void actionPerformed(java.awt.event.ActionEvent e) {

		try {
			if (e.getActionCommand().equals("Next")) {
				boolean b = checkData();

				if (b) {
					_inter.getMainScroll().setViewportView(
							_inter.getLob2().get_lob2Panel());
				}
			} else if (e.getActionCommand().equals("Reset")) {
				clearFields();
			}else if (e.getActionCommand().equals("Cancel")) {
				int userResponse = CscModalDialog.askYesNo("Do you want to cancel the wizard?", "Cancel Wizard", CscModalDialog.QUESTION_MESSAGE);

				if (userResponse == CscModalDialog.OPTION_YES) {
					_inter.dispose();
					_inter = null;
				}
			}

		} catch (java.lang.Throwable _lob1Exc) {
			handleException(_lob1Exc);
		}
	}

	/**
	 * Method clearFields
	 */

	public void clearFields() {

		_lob1ProjNameCombo.setSelectedIndex(-1);
		_lob1CompanyCodeCombo.setSelectedIndex(0);
		_lob1LobNameText.setText("");
		_lob1AbbrLobNameText.setText("");
		_lob1LobCodeText.setText("");
		_lob1GroupIndCombo.setSelectedIndex(0);

		for (int k = 0; k < _lob1QualIndCombo.getItemCount(); k++) {
			if (((String) _lob1QualIndCombo.getItemAt(k)).trim()
					.startsWith("N")) {
				_lob1QualIndCombo.setSelectedIndex(k);
			}
		}

		for (int k = 0; k < _lob1AnnTypeCombo.getItemCount(); k++) {
			if (((String) _lob1AnnTypeCombo.getItemAt(k)).trim()
					.startsWith("*")) {
				_lob1AnnTypeCombo.setSelectedIndex(k);
			}
		}

		for (int k = 0; k < _lob1AnnOriginCombo.getItemCount(); k++) {
			if (((String) _lob1AnnOriginCombo.getItemAt(k)).trim().startsWith(
					"D")) {
				_lob1AnnOriginCombo.setSelectedIndex(k);
			}
		}

		for (int k = 0; k < _lob1PensionIndCombo.getItemCount(); k++) {
			if (((String) _lob1PensionIndCombo.getItemAt(k)).trim().startsWith(
					"N")) {
				_lob1PensionIndCombo.setSelectedIndex(k);
			}
		}
	}

	/**
	 * Method getLobName
	 *
	 * @return
	 */

	public String getLobNameStr() {
		return _lobName;
	}

	/**
	 * Method checkData
	 *
	 * @return
	 */

	public boolean checkData() {

		try {
			_companyName = (String) _lob1CompanyCodeCombo.getSelectedItem();
			_lobName = _lob1LobNameText.getText();
			_lobAbbrName = _lob1AbbrLobNameText.getText();
			_lobCode = _lob1LobCodeText.getText();
			_annuityType = (String) _lob1AnnTypeCombo.getSelectedItem();
			_annuityOrigin = (String) _lob1AnnOriginCombo.getSelectedItem();
			_qualificationIndicator = (String) _lob1QualIndCombo
					.getSelectedItem();
			_groupIndicator = (String) _lob1GroupIndCombo.getSelectedItem();
			_pensionIndicator = (String) _lob1PensionIndCombo.getSelectedItem();

			_projectName = (String) _lob1ProjNameCombo.getSelectedItem();
			if (_projectName == null || _projectName.length() == 0) {
				CscModalDialog.showInfo("Please Enter or Select Project Name", "LOB Wizard");
				return false;
			}

			if (((_lobName == null) || (_lobName.trim()).equals(""))) {
				checkStatus = false;
				CscModalDialog.showInfo("Please Enter Line of Business Name", "LOB Wizard");
			} else if (((_lobAbbrName == null) || (_lobAbbrName.trim())
					.equals(""))) {
				checkStatus = false;
				CscModalDialog.showInfo("Please Enter Abbreviated Line of Business Name ",
						"LOB Wizard");
			} else if (((_lobCode == null) || (_lobCode.trim()).equals(""))) {
				checkStatus = false;
				CscModalDialog.showInfo("Please Enter Line of Business Code ", "LOB Wizard");
			} else if (checkLOB_CODE(_lobCode)) {
				checkStatus = false;
				CscModalDialog.showError("Line of Business Code already exists ", "LOB Wizard");
			} else {
				checkStatus = true;
			}
		} catch (java.lang.Throwable _lob1Exc) {
			handleException(_lob1Exc);
		}

		// SpecialHandling sp = SpecialHandling.getInstance();
		//
		// if (sp.convertAsterisksToHighValues("T008X", "COMPANY_CODE")) {
		// _companyName = _companyName.replace(ASTERISK, CONCHAR);
		// }
		//
		// if (sp.convertAsterisksToHighValues("T008X", "LOB_CODE")) {
		// _lobCode = _lobCode.replace(ASTERISK, CONCHAR);
		// }
		//
		// if (sp.convertAsterisksToHighValues("T008X", "LOB_NAME")) {
		// _lobName = _lobName.replace(ASTERISK, CONCHAR);
		// }
		//
		// if (sp.convertAsterisksToHighValues("T008X", "LOB_NM_ABBRV")) {
		// _lobAbbrName = _lobAbbrName.replace(ASTERISK, CONCHAR);
		// }
		//
		// if (sp.convertAsterisksToHighValues("T008X", "QUAL_IND")) {
		// _qualificationIndicator = _qualificationIndicator.replace(ASTERISK,
		// CONCHAR);
		// }
		//
		// if (sp.convertAsterisksToHighValues("T008X", "GROUP_INDICATOR")) {
		// _groupIndicator = _groupIndicator.replace(ASTERISK, CONCHAR);
		// }
		//
		// if (sp.convertAsterisksToHighValues("T008X", "PENSION_INDICATOR")) {
		// _pensionIndicator = _pensionIndicator.replace(ASTERISK, CONCHAR);
		// }
		//
		// if (sp.convertAsterisksToHighValues("T008X", "ANNUITY_TYPE")) {
		// _annuityType = _annuityType.replace(ASTERISK, CONCHAR);
		// }

		return checkStatus;
	}

	/**
	 * Method checkLOB_CODE
	 *
	 * @param _lobCode
	 * @return
	 */

	public boolean checkLOB_CODE(String _lobCode) {

		Vector<String> vec = null;

		try {
			vec = _inter.getLobCodes();
		} catch (java.lang.Throwable _lob1Exc) {
			handleException(_lob1Exc);
		}
		return vec.contains(_lobCode);
	}

	/**
	 * Method sendData
	 *
	 * @return
	 */

	public String sendData() {

		String data = "ENVIRONMENT" + "\t" + "user1" + "\t" + "PROJECT_NAME"
				+ "\t" + _projectName + "\t" + "COMPANY_CODE" + "\t"
				+ getCode(_companyName) + "\t" + "LOB_CODE" + "\t" + _lobCode
				+ "\t" + "LOB_NAME" + "\t" + _lobName + "\t" + "LOB_NM_ABBRV"
				+ "\t" + _lobAbbrName + "\t" + "QUAL_IND" + "\t"
				+ getCode(_qualificationIndicator) + "\t" + "GROUP_INDICATOR"
				+ "\t" + getCode(_groupIndicator) + "\t" + "PENSION_INDICATOR"
				+ "\t" + getCode(_pensionIndicator) + "\t" + "ANNUITY_TYPE"
				+ "\t" + getCode(_annuityType) + "\t" + "DEFERRED_IMMED_IND"
				+ "\t" + getCode(_annuityOrigin);

		String schema = _inter.getEnvSchema();
		String company = _inter.getActiveCompany();
		WizardController wc = new WizardController(_parent);
		return wc.sendData(schema, company, "T008X", data, null);
	}

	protected String getCode(String allowableValue) {

		StringTokenizer t = new StringTokenizer(allowableValue, "-");
		String code = t.nextToken();

		return code;
	}

	/**
	 * Method getEnvName
	 *
	 * @return
	 */

	public String getEnvName() {
		return _parent.getCurrentFrame().getEnvironmentElement().getName();
	}

	/**
	 * Method getUserId
	 *
	 * @return
	 */

	public String getUserId() {
		return _parent.getUserId();
	}

	/**
	 * Method saveToWIP
	 *
	 * @return
	 */

	public boolean saveToWIP() {

		String msg = "";

		try {
			msg = sendData();
			msg = msg.trim();
			if (msg.compareTo("Success") == 0) {
				CscModalDialog.showInfo("Data sent to WIP successfully.", "LOB Wizard");
				return true;
			} else {
				CscModalDialog.showInfo(msg, "LOB Wizard");
				return false;
			}
		} catch (Exception ex) {
			CscModalDialog.showError(ex.getMessage(), "LOB Wizard");
			handleException(ex);
		}
		return true;

	}

	protected void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

}
