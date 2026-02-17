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

/* Modifications: T0091, T0111 , ENH961, WMABASEIXI-2220, CCCV-E814, WMABASEIXI-3860 ,T0120*/
// CCCV-E814 - use dispose to close frame

/**
 * Class DBNew
 *
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class DBNew implements ActionListener {

	private JPanel _DBNewPanel = null;

	private JScrollPane _DBNewScroll = null;

	private JPanel _DBNewCommandPanel = null;

	private JPanel _DBNewColHeadPane = null;

	private HyperLinkLabel _DBNewCompCode = null;

	private HyperLinkLabel _DBNewProdCode1 = null;

	private HyperLinkLabel _DBNewLOB1 = null;

	private HyperLinkLabel _DBNewFreq = null;

	private HyperLinkLabel _DBNewExtrStdate = null;

	private HyperLinkLabel _DBNewExtrEndate1 = null;

	private JComboBox _DBNewProjectNameChoice = null;

	private JScrollPane _DBNewMainScroll = null;

	private JPanel _DBNewMainPanel = null;

	private JButton _DBNewMoreRows = null;

//	private JButton _DBNewBackBut = null;

	private JButton _DBNewFinishBut = null;

//	private JButton _DBNewNextBut = null;

	private JButton _DBNewResetBut = null;
	private JButton _DBNewCancelButton = null;

	private int panelCount = 1;

	private RowsPanel rp[] = new RowsPanel[40];

	private Vector<String> CompCode = new Vector<String>();

	private Vector<String> Freq = new Vector<String>();

	private StringTokenizer lineTokenizer = null;

	private StringTokenizer tabTokenizer = null;

	private DateValidation dv = null;

	private DBInternalFrame inter = null;

	public ProductWizardApplet pApplet = null;

	private String projectName = null;

	private StringBuffer sendData = new StringBuffer("");

//	private WizardCustomDocument doc;

	private String url = null;

	private JTextPane _topTextPane;

	private JTextPane _DBNewProjNameTextPane;

	// public static final char ASTERISK = '*';

	// public static final char HIGHVALUE =
	// Constants.HIGHVALUES_1_BYTE.charAt(0);

	// public static final char CONCHAR = '|';

	// public static final byte QUES = (byte) 0x3f;

	// public static final char DUPHIGHVALUE = (char) QUES;

	private static Log _log = PWClientLogManager.getLog();

	private static String helpPath = ClientConfig.getInstance().getBusinessRulesHelpPathURL()+"T018X.htm";

	/**
	 * Constructor DBNew
	 */

	public DBNew() {
		super();
		initialize();
	}

	/**
	 * Constructor DBNew
	 *
	 * @param papp
	 * @param lg
	 * @param interlob
	 */

	public DBNew(ProductWizardApplet papp, DBInternalFrame interlob) {

		super();
		pApplet = papp;
		inter = interlob;
		initialize();
	}

	/**
	 * @return Returns the _DBNewScroll.
	 */
	public JScrollPane getDBNewScroll() {
		if (_DBNewScroll == null) {
			_DBNewScroll = new JScrollPane(getDBNewPanel());
		}
		return _DBNewScroll;
	}

	/**
	 * @return Returns the _DBNewPanel.
	 */
	public JPanel getDBNewPanel() {
		if (_DBNewPanel == null) {
			_DBNewPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("DBNew.pls.txt"), initMap());
		}
		return _DBNewPanel;
	}

	private Map<String, Object> initMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("topTextPane", getTopTextPane());

		compMap.put("projNameTextPane", getProjectNameTextPane());
		compMap.put("projNameCombo", getProjectNameChoice());
//		compMap.put("projNameText", getProjectNameText());

		compMap.put("mainPanel", getMainScroll());

		compMap.put("addRowsButton", getAddRowsButton());
		compMap.put("commandPanel", getCommandPanel());

		return compMap;
	}

	private JTextPane getTopTextPane() {
		if (_topTextPane == null) {
			_topTextPane = new JTextPane();
			_topTextPane
			        .setText(" The purpose of the Direct Billing wizard is to provide automation in the entry of Direct Bill Extract Dates. "
			                + "\n Each entry may vary by Company Code, Product Code, Line of Business and Frequency. "
			                + "\n It will create a range of Direct Bill Extract Dates between and including the Extract Start Date and Extract End Date.  ");
			_topTextPane.setEditable(false);
		}
		return _topTextPane;
	}

	private JPanel getCommandPanel() {

		if (_DBNewCommandPanel == null) {
			Map<String, Object> compMap = new HashMap<String, Object>();

			compMap.put("resetButton", getResetBut());
			compMap.put("cancelButton", getCancelBut());
//			compMap.put("nextButton", getNextBut());
//			compMap.put("backButton", getBackBut());
			compMap.put("finishButton", getFinishBut());

			_DBNewCommandPanel = PanelBuilderFactory.createPanel(getClass()
					.getResource("ResetCancelFinish.pls.txt"), compMap);
		}

		return _DBNewCommandPanel;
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

	private HyperLinkLabel getCompCode() {

		if (_DBNewCompCode == null) {
			try {
				_DBNewCompCode = new HyperLinkLabel("Company Code", pApplet,
				        helpPath+"#COMPANY_CODE");
				_DBNewCompCode.setName("CompCode");
			} catch (java.lang.Throwable _DBNewExc) {

				handleException(_DBNewExc);
			}
		}
		return _DBNewCompCode;
	}

	private HyperLinkLabel getLOB1() {

		if (_DBNewLOB1 == null) {
			try {
				_DBNewLOB1 = new HyperLinkLabel("Line of Business", pApplet,
				        helpPath+"#LOB_CODE");
				_DBNewLOB1.setName("LOB1");
			} catch (java.lang.Throwable _DBNewExc) {

				handleException(_DBNewExc);
			}
		}
		return _DBNewLOB1;
	}

	private HyperLinkLabel getFreq() {

		if (_DBNewFreq == null) {
			try {
				_DBNewFreq = new HyperLinkLabel("Frequency", pApplet,
				        helpPath+"#BILLING_FREQUENCY");
				_DBNewFreq.setName("Freq");
			} catch (java.lang.Throwable _DBNewExc) {
				handleException(_DBNewExc);
			}
		}
		return _DBNewFreq;
	}

	private HyperLinkLabel getProdCode1() {

		if (_DBNewProdCode1 == null) {
			try {
				_DBNewProdCode1 = new HyperLinkLabel("Product Code", pApplet,
				        helpPath+"#PRODUCT_PREFIX");
				_DBNewProdCode1.setName("ProdCode1");
			} catch (java.lang.Throwable _DBNewExc) {
				handleException(_DBNewExc);
			}
		}
		return _DBNewProdCode1;
	}

//	private JButton getBackBut() {
//
//		if (_DBNewBackBut == null) {
//			try {
//				_DBNewBackBut = new JButton("<Back");
//				_DBNewBackBut.setName("BackBut");
//				_DBNewBackBut.setEnabled(false);
//			} catch (java.lang.Throwable _DBNewExc) {
//				handleException(_DBNewExc);
//			}
//		}
//		return _DBNewBackBut;
//	}

	private JButton getFinishBut() {

		if (_DBNewFinishBut == null) {
			try {
				_DBNewFinishBut = new JButton("Finish");
				_DBNewFinishBut.setName("FinishBut");
				_DBNewFinishBut.setActionCommand("Finish");
				_DBNewFinishBut.addActionListener(this);
			} catch (java.lang.Throwable _DBNewExc) {
				handleException(_DBNewExc);
			}
		}
		return _DBNewFinishBut;
	}

	private JButton getAddRowsButton() {

		if (_DBNewMoreRows == null) {
			try {
				_DBNewMoreRows = new JButton("Add 5 More Rows");
				_DBNewMoreRows.setName("MoreRows");
				_DBNewMoreRows.setActionCommand("Add");
				_DBNewMoreRows.addActionListener(this);
			} catch (java.lang.Throwable _DBNewExc) {
				handleException(_DBNewExc);
			}
		}
		return _DBNewMoreRows;
	}

//	private JButton getNextBut() {
//
//		if (_DBNewNextBut == null) {
//			try {
//				_DBNewNextBut = new JButton("Next");
//				_DBNewNextBut.setName("NextBut");
//				_DBNewNextBut.setEnabled(false);
//			} catch (java.lang.Throwable _DBNewExc) {
//				handleException(_DBNewExc);
//			}
//		}
//		return _DBNewNextBut;
//	}

	private HyperLinkLabel getExtrEndate1() {

		if (_DBNewExtrEndate1 == null) {
			try {
				_DBNewExtrEndate1 = new HyperLinkLabel("Extract End Date",
				        pApplet,
				        helpPath+"#EXTRACT_DATE");
				_DBNewExtrEndate1.setName("ExtrEndate1");
			} catch (java.lang.Throwable _DBNewExc) {
				handleException(_DBNewExc);
			}
		}
		return _DBNewExtrEndate1;
	}

	private HyperLinkLabel getExtrStdate() {

		if (_DBNewExtrStdate == null) {
			try {
				_DBNewExtrStdate = new HyperLinkLabel("Extract Start Date",
				        pApplet,
				        helpPath+"#EXTRACT_DATE");
				_DBNewExtrStdate.setName("ExtrStdate");
			} catch (java.lang.Throwable _DBNewExc) {
				handleException(_DBNewExc);
			}
		}
		return _DBNewExtrStdate;
	}

	private JScrollPane getMainScroll() {

		if (_DBNewMainScroll == null) {
			try {
				_DBNewMainScroll = new JScrollPane();
				_DBNewMainScroll.setName("MainScroll");
				_DBNewMainScroll.setAutoscrolls(true);
				_DBNewMainScroll.setColumnHeaderView(getColHeadPane());
				_DBNewMainScroll.setViewportView(getMainPanel());
			} catch (java.lang.Throwable _DBNewExc) {
				handleException(_DBNewExc);
			}
		}
		return _DBNewMainScroll;
	}

	private JPanel getMainPanel() {
		if (_DBNewMainPanel == null) {
			Map<String, Object> compMap = new HashMap<String, Object>();
			compMap.put("firstPanel", getRowsPanel().get_rowsPanel());

			_DBNewMainPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("DBNew_Main.pls.txt"), compMap);
			_DBNewMainPanel.setName("PanelInScroll");
		}
		return _DBNewMainPanel;
	}

	private RowsPanel getRowsPanel() {
		rp[panelCount] = new RowsPanel(this);
		return rp[panelCount];
	}

	public JTextPane getProjectNameTextPane() {
		if (_DBNewProjNameTextPane == null) {
			_DBNewProjNameTextPane = new JTextPane();
			_DBNewProjNameTextPane
			        .setText("Select the Project Name that will be used to identify the changes being added to the Work in Progress File by this Wizard or Enter a New Project Name");
			_DBNewProjNameTextPane.setEditable(false);
		}

		return _DBNewProjNameTextPane;
	}

	/**
	 * Method getProjectNameChoice
	 *
	 * @return
	 */

	public JComboBox getProjectNameChoice() {

		if (_DBNewProjectNameChoice == null) {
			try {
				_DBNewProjectNameChoice = new JComboBox();
				_DBNewProjectNameChoice.setName("ProjectNameChoice");
				_DBNewProjectNameChoice.setEditable(true);
				_DBNewProjectNameChoice.setEditor(new CscProjectComboBoxEditor());
				_DBNewProjectNameChoice.addItemListener(new ItemListener() {
					public void itemStateChanged(ItemEvent e) {
						if ((e != null) && (e.getStateChange() == ItemEvent.SELECTED)) {
							JComboBox cb = (JComboBox) e.getSource();
							String newItem = ((String) cb.getSelectedItem()).trim()
							        .toUpperCase();
								cb.setSelectedItem(newItem);
						}
					}
				});
			} catch (java.lang.Throwable _DBNewExc) {

				handleException(_DBNewExc);
			}
		}
		return _DBNewProjectNameChoice;
	}

	private JButton getResetBut() {

		if (_DBNewResetBut == null) {
			try {
				_DBNewResetBut = new JButton("Reset");
				_DBNewResetBut.setName("ResetBut");
				_DBNewResetBut.setActionCommand("Reset");
				_DBNewResetBut.addActionListener(this);
			} catch (java.lang.Throwable _DBNewExc) {

				handleException(_DBNewExc);
			}
		}
		return _DBNewResetBut;
	}

	private JButton getCancelBut() {

		if (_DBNewCancelButton == null) {
			try {
				_DBNewCancelButton = new JButton("Cancel");
				_DBNewCancelButton.setName("CancelBut");
				_DBNewCancelButton.setActionCommand("Cancel");
				_DBNewCancelButton.addActionListener(this);
			} catch (java.lang.Throwable _DBNewExc) {

				handleException(_DBNewExc);
			}
		}
		return _DBNewCancelButton;
	}
	private void initialize() {

		try {
			dv = new DateValidation();
			getDBNewScroll();
		} catch (java.lang.Throwable _DBNewExc) {
			handleException(_DBNewExc);
		}
	}

	private JPanel getColHeadPane() {

		if (_DBNewColHeadPane == null) {
			try {
				_DBNewColHeadPane = PanelBuilderFactory.createPanel(getClass()
				        .getResource("DBNew_Header.pls.txt"), initHeaderMap());
				_DBNewColHeadPane.setName("ColHeadPane");
				_DBNewColHeadPane.setVisible(true);
			} catch (java.lang.Throwable _DBNewExc) {
				handleException(_DBNewExc);
			}
		}
		return _DBNewColHeadPane;
	}

	private Map<String, Object> initHeaderMap() {
		Map<String, Object> compMap = new HashMap<String, Object>();

		compMap.put("compCodeLbl", getCompCode());
		compMap.put("prodCodeLbl", getProdCode1());
		compMap.put("lobLbl", getLOB1());
		compMap.put("frequencyLbl", getFreq());
		compMap.put("esdateLbl", getExtrStdate());
		compMap.put("eedateLbl", getExtrEndate1());

		return compMap;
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
				String msg = sendData();

				msg = msg.trim();

				if (msg.compareTo("Success!") == 0) {
					CscModalDialog.showInfo("Data sent to WIP successfully.", "Direct Billing Wizard");
				} else {
					// WMABASEIXI-2220 - use showError
					CscModalDialog.showError(msg, "Errors While Sending to WIP.");
				}
				inter.dispose();
				inter = null;
			} else {
				CscModalDialog.showInfo("Atleast One Row should be selected ", "Direct Billing Wizard");
			}
		} else if (ae.getActionCommand().equals("Add")) {
			rp[panelCount] = new RowsPanel(this);
			Object cc = PanelBuilderFactory.createCellConstraints(1, 2 * panelCount - 1);
			getMainPanel().add(rp[panelCount].get_rowsPanel(), cc);
			putDataIntoFields();
		} else if (ae.getActionCommand().equals("Reset")) {
			resetFields();
		}else if(ae.getActionCommand().equals("Cancel")){
			int userResponse = CscModalDialog.askYesNo("Do you want to cancel the wizard?", "Cancel Wizard", CscModalDialog.QUESTION_MESSAGE);

			if (userResponse == CscModalDialog.OPTION_YES) {
				inter.dispose();
				inter = null;
			}		
		}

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
		} catch (java.lang.Throwable _DBNewExc) {
			handleException(_DBNewExc);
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
			field0.addItem("COMPANY");
			String temp = null;

			for (int i = 0; i < CompCode.size(); i++) {
				temp = CompCode.elementAt(i);
		//		if (isAuthorized(temp)) {
					field0.addItem(temp);
			//	}
			}

			field0.addItemListener(rp[panelCount]);
			JComboBox field3 = (JComboBox) rows.getComponent(3);

			for (int i = 0; i < Freq.size(); i++) {
				field3.addItem(Freq.elementAt(i));
			}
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
//		        compName.trim(), "018", PolicyConstants.UPDATE))
//			return true;
//		return false;
//		// int auth = pApplet.getUser().getAuthority(inter.getEnvSchema(),
//		// compName.trim(), "018");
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
			String st = tabTokenizer.nextToken();

			if (st.equalsIgnoreCase("Project_Name")) {
				while (tabTokenizer.hasMoreTokens()) {
					st = tabTokenizer.nextToken();
					getProjectNameChoice().addItem(st);
					getProjectNameChoice().setSelectedIndex(-1);
				}
			} else if ((st).trim().equalsIgnoreCase("COMPANY_CODE")) {
				while (tabTokenizer.hasMoreTokens()) {
					st = tabTokenizer.nextToken();
					if(st.indexOf('-')!= -1){
						CompCode.add(st);
					}
				}
			} else if (st.equalsIgnoreCase("BILLING_FREQUENCY")) {
				while (tabTokenizer.hasMoreTokens()) {
					st = tabTokenizer.nextToken();
					Freq.add(st);
				}
			} else if (st.equalsIgnoreCase("HELP")) {
				st = tabTokenizer.nextToken();
				setURL(st);
			}

		} catch (java.lang.Throwable _DBNewExc) {
			handleException(_DBNewExc);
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
			CscModalDialog.showInfo("Enter Project Name","Direct Billing Wizard");
			return false;
		}

		int dates[] = new int[6];
		String[] data = null;
		Container rows = null;
		JComboBox jc = null;
		Object oc = null;
		int userRowNo[]=new int[(panelCount-1)*5];
		int userRows=0;
		for (int pCount = 0; pCount < panelCount-1; pCount++) {
			
			for (int rowCount = 0; rowCount < 5; rowCount++) {

				rows = rp[pCount+1].getComponent(rowCount);
				data = new String[10];

				for (int colCount = 0; colCount < 10; colCount++) {
					jc = (JComboBox) rows.getComponent(colCount);
					oc = jc.getSelectedItem();

					if (colCount == 0) {
						if (oc.equals("COMPANY")) {
							break;
						} else {
							String val = oc.toString();

							// if (sp.convertAsterisksToHighValues("T018X",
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

							// if (sp.convertAsterisksToHighValues("T018X",
							// "PRODUCT_PREFIX")) {
							// prep = prep.replace(ASTERISK, CONCHAR);
							// }

							// if (sp.convertAsterisksToHighValues("T018X",
							// "PRODUCT_SUFFIX")) {
							// pres = pres.replace(ASTERISK, CONCHAR);
							// }

							data[colCount] = "PRODUCT_PREFIX\t" + prep
									+ "\tPRODUCT_SUFFIX\t" + pres;

						}
					}

					if (colCount == 2) {
						if (oc.equals("LINE OF BUSINESS")) {
							break;
						} else {
							String val = oc.toString();

							// if (sp.convertAsterisksToHighValues("T018X",
							// "LOB_CODE")) {
							// val = val.replace(ASTERISK, CONCHAR);
							// }

							StringTokenizer hyphen = new StringTokenizer(val,
									"-");

							data[colCount] = "LOB_CODE\t" + hyphen.nextToken();
						}
					}

					if (colCount == 3) {
						if (oc.equals("FREQUENCY")) {
							break;
						} else {
							String val = oc.toString();

							// if (sp.convertAsterisksToHighValues("T018X",
							// "BILLING_FREQUENCY")) {
							// val = val.replace(ASTERISK, CONCHAR);
							// }

							StringTokenizer hyphen = new StringTokenizer(val,
									"-");

							data[colCount] = "FREQUENCY\t" + hyphen.nextToken();
						}
					}

					if (colCount == 9) {

						for (int dateCount = 0; dateCount < 6; dateCount++) {

							String temp = (String) ((JComboBox) rows
									.getComponent(colCount - dateCount)).getSelectedItem();

							switch (dateCount) {

								case 0:
									data[9] = "EYEAR\t" + temp;
									break;

								case 1:
									data[8] = "EDATE\t" + temp;
									break;
									
								case 2:
									data[7] = "EMONTH\t" + temp;
									break;
									
								case 3:
									data[6] = "STYEAR\t" + temp;
									break;

								case 4:
									data[5] = "STDATE\t" + temp;
									break;

								case 5:
									data[4] = "STMONTH\t" + temp;
									break;
							}

							dates[dateCount] = Integer.parseInt(temp);
						}

						boolean isDataCorrect = false;

						isDataCorrect = dv.isGreater(new GregorianCalendar(dates[0],
								dates[2], dates[1]), new GregorianCalendar(
								dates[3], dates[5], dates[4]));

						if (isDataCorrect == false) {	
							isDataCorrect = dv.isEqual(new GregorianCalendar(dates[0],
									dates[2], dates[1]),new GregorianCalendar(
									dates[3],dates[5], dates[4]));			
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
								CscModalDialog.showInfo("Row "+ (userRowNo[i]+1) + " has same key as Row "+ ((pCount*5)+ rowCount+1), "Direct Billing Wizard");
								sendData=new StringBuffer("");
								return false;
							}						
						} else {
							CscModalDialog.showInfo("Invalid Date Selection: End Date should be greater than Start Date in Row "
											+ ((pCount*5)+ rowCount+1), "Direct Billing Wizard");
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
	 * Method sendData
	 *
	 * @return
	 */

	public String sendData() {

		String schema = inter.getEnvSchema();
		String company = inter.getActiveCompany();
		WizardController wc = new WizardController(pApplet);
		return wc.sendData(schema, company, "T018X", getSendData(),
		        getProjectName());
		// StringBuffer results = new StringBuffer();
		//
		// try {
		//
		// if (schema != null && company != null) {
		// httpComm = pApplet.getHttpComm();
		// httpComm.addFormParameter("envschema", schema);
		// httpComm.addFormParameter("activeCompany", company);
		// httpComm.addFormParameter("tabid", "T018X");
		// httpComm.addFormParameter("toDo", "Save");
		// httpComm.addFormParameter("userid", pApplet.getUserId());
		// httpComm.addFormParameter("projectName", getProjectName());
		// httpComm.addFormParameter("sendData", getSendData());
		// httpComm.postForm("servlet/BaseWizardServlet", results, false);
		// }
		// } catch (Throwable t) {
		// handleException(t);
		// }
		//
		// return results.toString();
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
	 * Method getSendData
	 *
	 * @return
	 */

	public String getSendData() {
		return sendData.toString();
	}

	private void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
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
		return wc.getFieldData(schema, company, "T018X", field, params);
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
		return CompCode;
	}
}
