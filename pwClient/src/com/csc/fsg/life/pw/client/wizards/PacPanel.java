/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards;

import java.awt.*;
import java.awt.event.*;
import java.net.*;
import java.util.*;

import javax.swing.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.PolicyConstants;

/* Modifications: T0091, T0111, ENH961, WMABASEIXI-2220, CCCV-E814, WMABASEIXI-3860 ,T0120*/
// CCCV-E814 - use dispose to close frame

/**
 * Class PacPanel
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PacPanel implements ActionListener {

	private JScrollPane _ppScroll;

	private JPanel _ppPanel;

	private JPanel _ppColHeadPane;

	private HyperLinkLabel _ppCompCode = null;

	private HyperLinkLabel _ppExtrEndate1 = null;

	private HyperLinkLabel _ppExtrStdate = null;

	private HyperLinkLabel _ppPlanName = null;

	private HyperLinkLabel _ppProdCode1 = null;

	private HyperLinkLabel _ppLOB = null;

	private HyperLinkLabel _ppCPL1 = null;

	private HyperLinkLabel _ppCPL2 = null;

	private HyperLinkLabel _ppAnnPAC = null;

	private HyperLinkLabel _ppPymtDate;

	private JComboBox _ppProjectNameChoice = null;

	private JPanel _ppCommandPanel;

//	private JButton _ppBackBut = null;
	
	private JButton _ppCancelBut = null;

	private JButton _ppFinishBut = null;

	private JScrollPane _ppMainScroll = null;

	private JButton _ppMoreRows = null;

//	private JButton _ppNextBut = null;

	private JButton _ppResetBut = null;

//	private WizardCustomDocument doc;

	private PacRows rp[] = new PacRows[40];

	private int panelCount = 1;

	private PACInternalFrame inter = null;

	public ProductWizardApplet pApplet = null;

	private String projectName = null;

	private Vector<String> compCode = new Vector<String>();

	private StringTokenizer lineTokenizer = null;

	private StringTokenizer tabTokenizer = null;

	private DateValidation dv = null;

	private StringBuffer sendData = new StringBuffer("");

	private String url = null;

	private JPanel _ppMainPanel;

	private JTextPane _topTextPane;

	private JTextPane _ppProjNameTextPane;

	// public static final char ASTERISK = '*';

	// public static final char HIGHVALUE =
	// Constants.HIGHVALUES_1_BYTE.charAt(0);

	// public static final char CONCHAR = '|';

	private static Log _log = PWClientLogManager.getLog();

	private static String helpPath = ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T016X.htm";

	/**
	 * Constructor PacPanel
	 *
	 * @param papp
	 * @param interlob
	 */

	public PacPanel(ProductWizardApplet papp, PACInternalFrame interlob) {

		super();
		pApplet = papp;
		inter = interlob;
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

	private JPanel getColHeadPane() {

		if (_ppColHeadPane == null) {
			try {
				_ppColHeadPane = PanelBuilderFactory.createPanel(getClass()
				        .getResource("PacPanel_Header.pls.txt"),
				        initHeaderMap());
				_ppColHeadPane.setName("ColHeadPane");
				_ppColHeadPane.setVisible(true);
			} catch (java.lang.Throwable _ppExc) {
				handleException(_ppExc);
			}
		}
		return _ppColHeadPane;
	}

	private Map<String, Object> initHeaderMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("compCodeLbl", getCompCode());
		compMap.put("prodCodeLbl", getProdCode1());
		compMap.put("planLbl", getPlanName());
		compMap.put("lobLbl", getLOB());
		compMap.put("esdateLbl", getExtrStdate());
		compMap.put("eedateLbl", getExtrEndate1());
		// compMap.put("creditLbl", getCPL(1));
		compMap.put("pymtLbl", getCPL(2));
		// compMap.put("annPacLbl", getPACPAY(1));
		compMap.put("pymtDateLbl", getPACPAY(2));

		return compMap;
	}

	private HyperLinkLabel getCompCode() {

		if (_ppCompCode == null) {
			try {
				_ppCompCode = new HyperLinkLabel("Company Code", pApplet,
				        helpPath+"#COMPANY_CODE");
				_ppCompCode.setName("CompCode");
			} catch (java.lang.Throwable _ppExc) {

				handleException(_ppExc);
			}
		}
		return _ppCompCode;
	}

	private HyperLinkLabel getExtrEndate1() {

		if (_ppExtrEndate1 == null) {
			try {
				_ppExtrEndate1 = new HyperLinkLabel("Extract End Date",
				        pApplet,
				        helpPath+"#EXTRACT_DATE");
				_ppExtrEndate1.setName("ExtrEndate1");
			} catch (java.lang.Throwable _ppExc) {
				handleException(_ppExc);
			}
		}
		return _ppExtrEndate1;
	}

	private HyperLinkLabel getExtrStdate() {

		if (_ppExtrStdate == null) {
			try {
				_ppExtrStdate = new HyperLinkLabel("Extract Start Date",
				        pApplet,
				        helpPath+"#EXTRACT_DATE");
				_ppExtrStdate.setName("ExtrStdate");
			} catch (java.lang.Throwable _ppExc) {
				handleException(_ppExc);
			}
		}
		return _ppExtrStdate;
	}

	private HyperLinkLabel getLOB() {

		if (_ppLOB == null) {
			try {
				_ppLOB = new HyperLinkLabel("Line of Business", pApplet,
				        helpPath+"#LOB_CODE");
				_ppLOB.setName("LOB1");
			} catch (java.lang.Throwable _ppExc) {

				handleException(_ppExc);
			}
		}
		return _ppLOB;
	}

	private HyperLinkLabel getCPL(int i) {

		if (i == 1) {
			if (_ppCPL1 == null) {
				try {
					_ppCPL1 = new HyperLinkLabel("Credit", pApplet,
					        helpPath+"#PMT_CR_IND");
					_ppCPL1.setName("CPL1");
				} catch (java.lang.Throwable _ppExc) {
					handleException(_ppExc);
				}
			}
			return _ppCPL1;
		}

		else if (i == 2) {
			if (_ppCPL2 == null) {
				try {
					_ppCPL2 = new HyperLinkLabel("Credit Payment", pApplet,
					        helpPath+"#PMT_CR_IND");
					_ppCPL2.setName("CPL2");
				} catch (java.lang.Throwable _ppExc) {
					handleException(_ppExc);
				}
			}
			return _ppCPL2;
		} else
			return null;
	}

	private HyperLinkLabel getPACPAY(int i) {

		if (i == 1) {
			if (_ppAnnPAC == null) {
				try {
					_ppAnnPAC = new HyperLinkLabel("Ann PAC", pApplet,
					        helpPath+"#PAC_PAY_EXT_DT");
					_ppAnnPAC.setName("PACPAY1");
				} catch (java.lang.Throwable _ppExc) {
					handleException(_ppExc);
				}
			}
			return _ppAnnPAC;
		} else if (i == 2) {
			if (_ppPymtDate == null) {
				try {
					_ppPymtDate = new HyperLinkLabel("Ann PAC Payment Date",
					        pApplet,
					        helpPath+"#PAC_PAY_EXT_DT");
					_ppPymtDate.setName("PACPAY2");
				} catch (java.lang.Throwable _ppExc) {
					handleException(_ppExc);
				}
			}
			return _ppPymtDate;
		} else
			return null;
	}

	private HyperLinkLabel getPlanName() {

		if (_ppPlanName == null) {
			try {
				_ppPlanName = new HyperLinkLabel("Plan Name", pApplet,
				        helpPath+"#PLAN_CODE");
				_ppPlanName.setName("PlanName");
			} catch (java.lang.Throwable _ppExc) {
				handleException(_ppExc);
			}
		}
		return _ppPlanName;
	}

	private HyperLinkLabel getProdCode1() {

		if (_ppProdCode1 == null) {
			try {
				_ppProdCode1 = new HyperLinkLabel("Product Code", pApplet,
				        helpPath+"#PRODUCT_PREFIX");
				_ppProdCode1.setName("ProdCode1");
			} catch (java.lang.Throwable _ppExc) {
				handleException(_ppExc);
			}
		}
		return _ppProdCode1;
	}

//	private JButton getBackBut() {
//
//		if (_ppBackBut == null) {
//			try {
//				_ppBackBut = new JButton("<Back");
//				_ppBackBut.setName("BackBut");
//				_ppBackBut.setEnabled(false);
//			} catch (java.lang.Throwable _ppExc) {
//				handleException(_ppExc);
//			}
//		}
//		return _ppBackBut;
//	}

	private JButton getFinishBut() {

		if (_ppFinishBut == null) {
			try {
				_ppFinishBut = new JButton("Finish");
				_ppFinishBut.setName("FinishBut");
				_ppFinishBut.setActionCommand("Finish");
				_ppFinishBut.addActionListener(this);
			} catch (java.lang.Throwable _ppExc) {
				handleException(_ppExc);
			}
		}
		return _ppFinishBut;
	}

	private JScrollPane getMainScroll() {

		if (_ppMainScroll == null) {
			try {
				_ppMainScroll = new JScrollPane(getMainPanel());
				_ppMainScroll.setName("MainScroll");
				_ppMainScroll.setColumnHeaderView(getColHeadPane());
			} catch (java.lang.Throwable _ppExc) {
				handleException(_ppExc);
			}
		}
		return _ppMainScroll;
	}

	private JPanel getMainPanel() {
		if (_ppMainPanel == null) {
			Map<String, Object> compMap = new HashMap<String, Object>();
			compMap.put("firstPanel", getPacRows().get_prPanel());

			_ppMainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("PacPanel_Main.pls.txt"), compMap);
			_ppMainPanel.setName("PanelInScroll");
		}
		return _ppMainPanel;
	}

	private PacRows getPacRows() {
		rp[panelCount] = new PacRows(pApplet, this);
		return rp[panelCount];
	}

	private JButton getAddRowsButton() {

		if (_ppMoreRows == null) {
			try {
				_ppMoreRows = new JButton("Add 5 More Rows");
				_ppMoreRows.setName("MoreRows");
				_ppMoreRows.setActionCommand("Add");
				_ppMoreRows.addActionListener(this);
			} catch (java.lang.Throwable _ppExc) {
				handleException(_ppExc);
			}
		}
		return _ppMoreRows;
	}

//	private JButton getNextBut() {
//
//		if (_ppNextBut == null) {
//			try {
//				_ppNextBut = new JButton("Next");
//				_ppNextBut.setName("NextBut");
//				_ppNextBut.setEnabled(false);
//			} catch (java.lang.Throwable _ppExc) {
//				handleException(_ppExc);
//			}
//		}
//		return _ppNextBut;
//	}

	private JTextPane getTopTextPane() {
		if (_topTextPane == null) {
			_topTextPane = new JTextPane();
			_topTextPane
			        .setText(" The purpose of the PAC wizard is to provide automation in the entry of PAC Extract Dates. "
			                + "\n Each entry may vary by Company Code, Product Code, Line of Business and Frequency. "
			                + "\n It will create a range of PAC Extract Dates between and including the Extract Start Date and Extract End Date.  ");
			_topTextPane.setEditable(false);
		}
		return _topTextPane;
	}

	public JTextPane getProjectNameTextPane() {
		if (_ppProjNameTextPane == null) {
			_ppProjNameTextPane = new JTextPane();
			_ppProjNameTextPane
			        .setText("Select the Project Name that will be used to identify the changes being added to the Work in Progress File by this Wizard or Enter a New Project Name");
			_ppProjNameTextPane.setEditable(false);
		}

		return _ppProjNameTextPane;
	}

	private JComboBox getProjectNameChoice() {

		if (_ppProjectNameChoice == null) {
			try {
				_ppProjectNameChoice = new JComboBox();
				_ppProjectNameChoice.setName("ProjectNameChoice");
				_ppProjectNameChoice.setEditable(true);
				_ppProjectNameChoice.setEditor(new CscProjectComboBoxEditor());
				_ppProjectNameChoice.addItemListener(new ItemListener() {
					public void itemStateChanged(ItemEvent e) {
						if ((e != null) && (e.getStateChange() == ItemEvent.SELECTED)) {
							JComboBox cb = (JComboBox) e.getSource();
							String newItem = ((String) cb.getSelectedItem()).trim()
							        .toUpperCase();
								cb.setSelectedItem(newItem);
						}
					}
				});
			} catch (java.lang.Throwable _ppExc) {
				handleException(_ppExc);
			}
		}
		return _ppProjectNameChoice;
	}

	private JButton getResetBut() {

		if (_ppResetBut == null) {
			try {
				_ppResetBut = new JButton("Reset");
				_ppResetBut.setName("ResetBut");
				_ppResetBut.setActionCommand("Reset");
				_ppResetBut.addActionListener(this);
			} catch (java.lang.Throwable _ppExc) {
				handleException(_ppExc);
			}
		}
		return _ppResetBut;
	}
	private JButton getCancelBut() {

		if (_ppCancelBut == null) {
			try {
				_ppCancelBut = new JButton("Cancel");
				_ppCancelBut.setName("CancelBut");
				_ppCancelBut.setActionCommand("Cancel");
				_ppCancelBut.addActionListener(this);
			} catch (java.lang.Throwable _DBNewExc) {

				handleException(_DBNewExc);
			}
		}
		return _ppCancelBut;
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

	private void initialize() {

		try {
			dv = new DateValidation();
			getPPScroll();
		} catch (java.lang.Throwable _ppExc) {
			handleException(_ppExc);
		}
	}

	/**
	 * @return Returns the _ppScroll.
	 */
	public JScrollPane getPPScroll() {
		if (_ppScroll == null) {
			_ppScroll = new JScrollPane(getPPPanel());
		}
		return _ppScroll;
	}

	private JPanel getPPPanel() {
		if (_ppPanel == null) {
			_ppPanel = PanelBuilderFactory.createPanel(getClass().getResource(
			        "PacPanel.pls.txt"), initMap());
		}
		return _ppPanel;
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("topTextPane", getTopTextPane());

		compMap.put("projNameTextPane", getProjectNameTextPane());
		compMap.put("projNameCombo", getProjectNameChoice());
		compMap.put("mainPanel", getMainScroll());

		compMap.put("addRowsButton", getAddRowsButton());
		compMap.put("commandPanel", getCommandPanel());

		return compMap;
	}

	private JPanel getCommandPanel() {

		if (_ppCommandPanel == null) {
			Map<String, Object> compMap = new HashMap<String, Object>();

			compMap.put("resetButton", getResetBut());
			compMap.put("cancelButton", getCancelBut());
//			compMap.put("backButton", getBackBut());
//			compMap.put("nextButton", getNextBut());
			compMap.put("finishButton", getFinishBut());

			_ppCommandPanel = PanelBuilderFactory.createPanel(getClass()
					.getResource("ResetCancelFinish.pls.txt"), compMap);
		}

		return _ppCommandPanel;
	}

	/**
	 * Method actionPerformed
	 *
	 * @param ae
	 */

	public void actionPerformed(ActionEvent ae) {

		if (ae.getActionCommand().equals("Finish")) {
			if (!prepareData()) {
				return;
			}

			if (!(sendData.toString().equals(""))) {
				String msg = sendData().trim();

				if (msg.compareTo("Success!") == 0) {
					CscModalDialog.showInfo("Data sent to WIP successfully.",
							"PAC Billing Wizard");
				} else {
					// WMABASEIXI-2220 - use showError
					CscModalDialog.showError(msg, "Errors While Sending to WIP.");
				}
				inter.dispose();
				inter = null;
			} else {
				CscModalDialog.showInfo("Atleast One Row should be selected ",
						"PAC Billing Wizard");
			}
		}

		else if (ae.getActionCommand().equals("Add")) {
			rp[panelCount] = new PacRows(pApplet, this);
			Object cc = PanelBuilderFactory.createCellConstraints(1, 2 * panelCount - 1);
			getMainPanel().add(rp[panelCount].get_prPanel(), cc);
			putDataIntoFields();
		}

		else if (ae.getActionCommand().equals("Reset")) {
			resetFields();
		}else if(ae.getActionCommand().equals("Cancel")) {
			int userResponse = CscModalDialog.askYesNo("Do you want to cancel the wizard?", "Cancel Wizard", CscModalDialog.QUESTION_MESSAGE);

			if (userResponse == CscModalDialog.OPTION_YES) {
				inter.dispose();
				inter = null;
			}
		}
	}

	/**
	 * Method getProjectName
	 *
	 * @return
	 */

	public String getProjectName() {
		return projectName;
	}

	/**
	 * Method parseData
	 *
	 * @param data
	 * @return
	 */

	public String parseData(String data) {

		boolean toPut = true;

		try {
			lineTokenizer = new StringTokenizer(data, "\n");
			while (lineTokenizer.hasMoreTokens()) {
				String nxtToken = lineTokenizer.nextToken();

				if (nxtToken.equals("Error!")) {
					String msg = "Error While getting the Data."
					        + lineTokenizer.nextToken();

					toPut = false;
					return msg;
				}
				putDataIntoVector(nxtToken);
			}

			if (toPut) {
				putDataIntoFields();
			}
		} catch (java.lang.Throwable _ppExc) {
			handleException(_ppExc);
		}
		return "SUCCESS";
	}

	/**
	 * Method putDataIntoFields
	 */

	public void putDataIntoFields() {

		for (int j = 0; j < 5; j++) {
			Container rows = rp[panelCount].getComponent(j);
			JComboBox field0 = (JComboBox) rows.getComponent(0);
			/** SPR 4658 - Company Names appearing more than once in Company Code drop-down*/
			field0.removeAllItems();
			String temp = null;

			field0.addItem("COMPANY");
			for (int i = 0; i < compCode.size(); i++) {
				temp = compCode.elementAt(i);
			//	if (isAuthorized(temp)) {
					field0.addItem(temp);
			//	}
			}

			field0.addItemListener(rp[panelCount]);
		}
		panelCount++;
	}

//	private boolean isAuthorized(String compName) {
//
//		int index = compName.indexOf("-");
//
//		if (index != -1) {
//			compName = compName.substring(0, index);
//		}
//
//		if (pApplet.getUser().isPermitted(inter.getEnvSchema(),
//		        compName.trim(), "016", PolicyConstants.UPDATE))
//			return true;
//
//		return false;
//		// int auth = pApplet.getUser().getAuthority(inter.getEnvSchema(),
//		// compName.trim(), "016");
//		//
//		// if ((auth == 0) || (auth == 1)) {
//		// return false;
//		// }
//		// return true;
//	}

	/**
	 * Method putDataIntoVector
	 *
	 * @param list
	 */

	public void putDataIntoVector(String list) {

		try {

			tabTokenizer = new StringTokenizer(list, "\t");

			if (tabTokenizer.countTokens() < 0) {
				return;
			}

			String st = tabTokenizer.nextToken();

			if (st.equalsIgnoreCase("Project_Name")) {
				while (tabTokenizer.hasMoreTokens()) {
					getProjectNameChoice().addItem(tabTokenizer.nextToken());
					getProjectNameChoice().setSelectedIndex(-1);
				}
			} else if ((st).trim().equalsIgnoreCase("COMPANY_CODE")) {
				while (tabTokenizer.hasMoreTokens()) {
					st=tabTokenizer.nextToken();
					if(st.indexOf('-')!= -1){
						compCode.add(st);	
					}					
				}
			} else if (st.equalsIgnoreCase("HELP")) {
				while (tabTokenizer.hasMoreTokens()) {
					setURL(tabTokenizer.nextToken());
				}
			}
		} catch (Throwable t) {
			handleException(t);
		}

	}

	/**
	 * Method prepareData
	 *
	 * @return
	 */

	public boolean prepareData() {
		projectName = (String) getProjectNameChoice().getSelectedItem();
		if (projectName == null || projectName.equals("")) {
			CscModalDialog.showInfo("Enter Project Name", "PAC Billing Wizard");
			return false;
		}

		int dates[] = new int[6];
		String[] data = null;
		Container rows = null;
		JComboBox jc = null;
		Object oc = null;
		int userRows=0;
		int userRowNo[]=new int[(panelCount-1)*5];

		for (int pCount = 0; pCount < panelCount-1; pCount++) {
			for (int rowCount = 0; rowCount < 5; rowCount++) {
				rows = rp[pCount+1].getComponent(rowCount);
				data = new String[12];

				JCheckBox cPay = (JCheckBox) rows.getComponent(10);
				JTextField pacPay = (JTextField) rows.getComponent(11);

				if (cPay.isSelected()) {
					data[10] = "CR_IND\tY";
					if (pacPay.getText().equals("")) {
						data[11] = "PAY_DATE\t0";
					} else {
						data[11] = "PAY_DATE\t" + pacPay.getText();
					}
				} else {
					data[10] = "CR_IND\tN";
					data[11] = "PAY_DATE\t0";
				}

				for (int colCount = 0; colCount < 10; colCount++) {
					jc = (JComboBox) rows.getComponent(colCount);
					oc = jc.getSelectedItem();

					if (colCount == 0) {
						if (oc.equals("COMPANY")) {
							break;
						} else {
							String val = oc.toString();

							// if (sp.convertAsterisksToHighValues("T016X",
							// "COMPANY_CODE")) {
							// val = val.replace(ASTERISK, CONCHAR);
							// }
							StringTokenizer hyphen = new StringTokenizer(val,
									"-");

							data[colCount] = "COMPANY_CODE\t" + hyphen.nextToken();
						}
					}

					if (colCount == 1) {
						if (oc.equals("PRODUCT")) {
							break;
						} else {
							String val = oc.toString();
							StringTokenizer hyphen = new StringTokenizer(val,
									"-");
							String preSuf = hyphen.nextToken();

							if (preSuf.length() == 1) {
								preSuf = "**";
							}
							String prep = preSuf.substring(0, 1);
							String pres = preSuf.substring(1, 2);

							// if (sp.convertAsterisksToHighValues("T016X",
							// "PRODUCT_PREFIX")) {
							// prep = prep.replace(ASTERISK, CONCHAR);
							// }
							// if (sp.convertAsterisksToHighValues("T016X",
							// "PRODUCT_SUFFIX")) {
							// pres = pres.replace(ASTERISK, CONCHAR);
							// }
							data[colCount] = "PRODUCT_PREFIX\t" + prep
									+ "\tPRODUCT_SUFFIX\t" + pres;
						}
					}

					if (colCount == 2) {
						if (oc.equals("PLAN")) {
							break;
						} else {
							String val = oc.toString();

							// if (sp.convertAsterisksToHighValues("T016X",
							// "PLAN_CODE")) {
							// val = val.replace(ASTERISK, CONCHAR);
							// }
							StringTokenizer hyphen = new StringTokenizer(val,
									"-");

							data[colCount] = "PLAN_NAME\t" + hyphen.nextToken();
						}
					}

					if (colCount == 3) {
						if (oc.equals("LINE OF BUSINESS")) {
							break;
						} else {
							String val = oc.toString();

							// if (sp.convertAsterisksToHighValues("T016X",
							// "LOB_CODE")) {
							// val = val.replace(ASTERISK, CONCHAR);
							// }
							StringTokenizer hyphen = new StringTokenizer(val,
									"-");

							data[colCount] = "LOB_CODE\t" + hyphen.nextToken();
						}
					}

					if (colCount == 9) {

						for (int l = 0; l < 6; l++) {
							String temp = (String) ((JComboBox) rows
									.getComponent(colCount - l)).getSelectedItem();

							switch (l) {

								case 0:
									data[9] = "EYEAR\t" + temp;
									break;
								case 1:
									data[8] = "EMONTH\t" + temp;
									break;
								case 2:
									data[7] = "EDATE\t" + temp;
									break;
								case 3:
									data[6] = "STYEAR\t" + temp;
									break;
								case 4:
									data[5] = "STMONTH\t" + temp;
									break;
								case 5:
									data[4] = "STDATE\t" + temp;
									break;
							}
							dates[l] = Integer.parseInt(temp);
						}

						boolean isDataCorrect = false;

						isDataCorrect = dv.isGreater(new GregorianCalendar(dates[0],
								dates[2], dates[1]), new GregorianCalendar(
								dates[3], dates[5], dates[4]));
						if (isDataCorrect == false) {
							isDataCorrect = dv.isEqual(new GregorianCalendar(dates[0],
									dates[2], dates[1]), new GregorianCalendar(
									dates[3], dates[5], dates[4]));
						}

						if (isDataCorrect) {
							StringBuffer newData= new StringBuffer("");
							for (String element : data) {
								newData.append(element + "\t");
							}
							int start=0;
							int end=sendData.indexOf("\n");
							int i=0;
							for( i=0; i<userRows; i++){									
								if(newData.toString().equalsIgnoreCase(sendData.substring(start, end).toString())){
									break;
								}
								start=end+1;
								end=sendData.indexOf("\n", start);
							}
							if(end==-1){
								sendData.append(newData);
								sendData.append("\n");
								userRowNo[userRows]=rowCount+(pCount*5);
								userRows++;
							}else{
								CscModalDialog.showInfo("Row "+ (userRowNo[i]+1) + " has same key as Row "+
													((pCount*5)+ rowCount+1), "Direct Billing Wizard");
								sendData=new StringBuffer("");
								return false;
							}
						} else {
							CscModalDialog.showInfo("Invalid Date Selection: End Date should be greater than Start Date in Row "
											+ ((pCount*5)+ rowCount+1),
									"PAC Billing Wizard");
							sendData=new StringBuffer("");
							return false;
						}
					}

				}

			}
		}
		return true;
	}

	/**
	 * Method resetFields
	 */

	public void resetFields() {

		for (int panCount = 1; panCount < panelCount; panCount++) {
			rp[panCount].resetFields();
		}
		panelCount = 1;
		for (int component = getMainPanel().getComponentCount() - 1; component > 0; component--) {
			getMainPanel().remove(component);
		}
		putDataIntoFields();
	}

	/**
	 * Method sendData
	 *
	 * @return
	 */

	public String sendData() {

		String schema = inter.getEnvSchema();
		String company = inter.getActiveCompany();
		WizardController wc = new WizardController(pApplet);
		return wc.sendData(schema, company, "T016X", getSendData(),
		        getProjectName());

	}

	/**
	 * Method getSendData
	 *
	 * @return
	 */

	public String getSendData() {
		return sendData.toString();
	}

	/**
	 * Method getData
	 *
	 * @param field
	 * @param params
	 * @return
	 */

	public String getData(String field, String params) {

		String schema = inter.getEnvSchema();
		String company = inter.getActiveCompany();
		WizardController wc = new WizardController(pApplet);
		return wc.getFieldData(schema, company, "T016X", field, params);
	}

	/**
	 * Method showDoc
	 *
	 * @param urlAtt
	 */

	public void showDoc(String urlAtt) {
		// WMABASEIXI-3860 - call showHelpDocument
		pApplet.showHelpDocument(getURL() + urlAtt.trim());
	}

	
	public Vector<String> getCompanyCodes() {
		return compCode;
	}
}
