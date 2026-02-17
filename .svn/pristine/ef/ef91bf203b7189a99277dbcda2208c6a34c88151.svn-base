/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.awt.Component;
import java.awt.event.*;
import java.io.*;
import java.util.*;

import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.common.util.*;

/**
 * Class EntireTableFilter
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/* Modifications: T0091, ENH961 ,T0120*/

public class EntireTableFilter extends EntireTableFilterGUI {

	public static final String FILTER_TYPE = Constants.ENTIRE_TABLE;

	// public static final String FILTER_SERVLET = "servlet/EntireTableServlet";

	public static final int VERTICAL_STRUT_SIZE = 8;

	public static final int COMPANY = 0;

	public static final int TABLE = 1;

	private static final String PROMPT_ENVIRONMENT = "Environment";

	private static final String PROMPT_COMPANY = "Company";

	private static final String PROMPT_TABLE = "Table";

	private static final char _delim = '\t';

	private static NVPair _companyPrompt = new NVPair(PROMPT_COMPANY, null);

	private static NVPair _tablePrompt = new NVPair(PROMPT_TABLE, null);

	private String _schema;

	private String _company;

	private static Log _log = PWClientLogManager.getLog();

	private HttpComm _httpComm;
	
	private int mode = AppletConstants.VIEW_WITH_CHANGES;	


	/**
	 * Constructor EntireTableFilter
	 * 
	 * @param parent
	 * @param httpComm
	 * @throws IOException
	 */

	public EntireTableFilter(ProductWizardApplet parent, HttpComm httpComm)
	         {

		super(parent);
		_httpComm = httpComm;

		initComponents(_parent.getAuthorizedEnvironments());
	}

	private void appendToComboBox(JComboBox combo, NVPair[] nvp) {

		if (nvp != null) {
			for (NVPair element : nvp) {
				combo.addItem(element);
			}

			combo.setEnabled(true);
		}
	}

	public void resetFilters() {
		if (_environments != null) {
			if (_environments.getSelectedIndex() > 0)
				_environments.setSelectedIndex(0);
		}
	}

	private NVPair[] getCompanies(String schema) {

		StringBuffer sb = new StringBuffer(4096);
		NVPair results[] = null;

		try {
			if (mode == AppletConstants.VIEW_WITH_CHANGES) {
				_httpComm.addFormParameter("merged_view", "true");
			}
			_httpComm.addFormParameter("environment", schema);
			_httpComm.addFormParameter(Actions.ACTION,
			        Actions.EntireTableAction);
			int rc = _httpComm.postForm(sb, false);

			if (rc == 200) {
				results = parseData(sb);
				//results = applyCompLvlSecurity(schema, results);
			}
			// rpy
			else{
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
			}
		} catch (Exception e) {
			results = null;
			CscModalDialog.showError("Error getting companies", "Communication Error");
		}

		return results;
	}

	/**
	 * Method getComponent
	 * 
	 * @return
	 */

	public Component getComponent() {
		return _scrollPane;
	}

	private NVPair[] getParameters() {

		ArrayList<NVPair> al = new ArrayList<NVPair>();

		int viewMode = _parent.getViewMode();

		al.add(new NVPair("filter", FILTER_TYPE));
		al.add(new NVPair("changes", _parent.getViewMode(viewMode)));

		if (_company != null) {
			al.add(new NVPair("company", _company));
		}

		if (_tables.getModel().getSize() > 0) {
			String tableStr = obArrayToString(_tables);
			al.add(new NVPair("table", tableStr));
		}

		NVPair nvp[] = new NVPair[al.size()];

		for (int i = 0; i < al.size(); i++) {
			nvp[i] = al.get(i);
		}

		return nvp;
	}

	private NVPair[] getTables(String schema, String company) {

		StringBuffer sb = new StringBuffer(4096);
		NVPair results[] = null;

		try {
			if (mode == AppletConstants.VIEW_WITH_CHANGES) {		
				_httpComm.addFormParameter("merged_view", "true");
			}
			_httpComm.addFormParameter("environment", schema);
			_httpComm.addFormParameter("company", company);
			_httpComm.addFormParameter(Actions.ACTION,
			        Actions.EntireTableAction);
			int rc = _httpComm.postForm(sb, false);

			if (rc == 200) {
				results = parseData(sb);
			} else {
				CscModalDialog.showError(_httpComm.getMessage(), "Communication Error");
			}
		} catch (Exception e) {
			results = null;
			CscModalDialog.showError("Error getting tables", "Communication Error");
		}

		return results;
	}

	private void initComponents(Vector<EnvironmentElement> env) {

		String[] etViewOptions = new String[AppletConstants.viewOptions.length];

		for (int lc = 0; lc < (AppletConstants.viewOptions.length); lc++) {
			etViewOptions[lc] = AppletConstants.viewOptions[lc];
		}

		DefaultComboBoxModel defComboMdl = new DefaultComboBoxModel(
		        etViewOptions);

		_views.setActionCommand("VIEW");
		_views.setModel(defComboMdl);
		_parent.setViewMode(AppletConstants.VIEW_WITH_CHANGES);

		EnvironmentElement prompt = new EnvironmentElement(0,
		        PROMPT_ENVIRONMENT, "");

		_environments.addItem(prompt);

		for (int i = 0; i < env.size(); i++) {
			_environments.addItem(env.elementAt(i));
		}

		_environments.setEditable(false);
		_environments.setSelectedIndex(0);

		ActionListener al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				String s = (String) _views.getSelectedItem();

				if (s.equals("RULES WITH CHANGES")) {
					mode = AppletConstants.VIEW_WITH_CHANGES;
					// repaint();

				} else if (s.equals("RULES")) {
					mode = AppletConstants.VIEW_WITHOUT_CHANGES;
					// repaint();
				}
				_parent.setViewMode(mode);

				resetComboBox(COMPANY);
				resetComboBox(TABLE);
				_openButton.setEnabled(false);

				if (_environments.getSelectedIndex() > 0) {
					EnvironmentElement env = (EnvironmentElement) _environments
					        .getSelectedItem();

					_schema = env.getSchema();
					NVPair companies[] = getCompanies(_schema);

					appendToComboBox(_companies, companies);
				}
			}
		};

		_environments.addActionListener(al);

		_companies.setEditable(false);

		resetComboBox(COMPANY);
		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				resetComboBox(TABLE);
				_openButton.setEnabled(false);

				if (_companies.getSelectedIndex() > 0) {
					NVPair p = (NVPair) _companies.getSelectedItem();

					_company = p.getValue();
					NVPair tables[] = getTables(_schema, _company);
				

					listTables(tables);
				}
			}
		};

		_companies.addActionListener(al);

		resetComboBox(TABLE);

		_tables.getSelectionModel().addListSelectionListener(
		        new ListSelectionListener() {
			        public void valueChanged(ListSelectionEvent le) {
			        	if(_tables.getSelectedIndex() > -1 &&
			        			(_tables.getSelectedValue().toString().equals("All Tables"))){
			        		_tables.setSelectedIndex(0);
			        	}
			        	_openButton.setEnabled(_tables.getSelectedIndex() > -1);
			        }
		        }
		);

		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				if (e.getSource() == _views) {
					JComboBox viewCombo = (JComboBox) e.getSource();
					String s = (String) viewCombo.getSelectedItem();

					_environments.setSelectedIndex(0);

					if (s.equals("RULES WITH CHANGES")) {
						mode = AppletConstants.VIEW_WITH_CHANGES;
						// repaint();

					} else {
						if (s.equals("RULES")) {
							mode = AppletConstants.VIEW_WITHOUT_CHANGES;
							// repaint();
						}
						_parent.setViewMode(mode);
					}
				}
			}
		};
		_views.addActionListener(al);

		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				openEnvFrame();
			}
		};

		_openButton.setEnabled(false);
		_openButton.addActionListener(al);
		_openButton.addKeyListener(new java.awt.event.KeyAdapter() {

			public void keyPressed(java.awt.event.KeyEvent ke) {

				if (ke.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER) {
					if (_openButton.isEnabled()) {
						openEnvFrame();
					}
				}
			}
		});

	}

	private void openEnvFrame() {
		if (_environments.getSelectedIndex() > 0) {
			EnvironmentElement env = (EnvironmentElement) _environments
			        .getSelectedItem();
			
			_parent.setViewMode(mode);
			_parent.addEnvironmentFrame(FILTER_TYPE, env, getParameters());
		//	applyRuleLvlSecurity();
			if (!_saveCBox.isSelected()) {		
				_environments.setSelectedIndex(0);
			}
		}
	}

	private NVPair[] parseData(StringBuffer sb) throws IOException {

		String s;
		BufferedReader br = null;
		ArrayList<NVPair> al = new ArrayList<NVPair>();

		try {
			br = new BufferedReader(new StringReader(sb.toString()));

			while ((s = br.readLine()) != null) {
				int start = 0;
				int end = s.indexOf(_delim);

				_log.debug("entire table filter record: " + s);

				String name = s.substring(start, end);

				start = ++end;
				String value = s.substring(start);

				al.add(new NVPair(name, value));
			}
		} finally {
			if (br != null) {
				br.close();
			}
		}

		NVPair nvp[] = new NVPair[al.size()];

		for (int i = 0; i < al.size(); i++) {
			nvp[i] = al.get(i);
		}

		return nvp;
	}

	private String obArrayToString(JList _tables) {

		Object[] ob = _tables.getSelectedValues();
		if ((ob == null) || (ob.length <= 0)) {
			return "None";
		}

		StringBuffer sb = new StringBuffer();

		for (int i = 0; i < ob.length; i++) {
			if (!ob[i].toString().trim().equals("All Tables")) {
				sb.append(((NVPair)ob[i]).getValue() + "\t");
			} else {
				sb.setLength(0);
				Enumeration enum1 = ((DefaultListModel)_tables.getModel()).elements();
				while (enum1.hasMoreElements()) {
					Object ob2 = enum1.nextElement();
					if(ob2 instanceof NVPair)
						sb.append(((NVPair)ob2).getValue() + "\t");
				}
				break;
			}
		}
		return sb.toString();
	}
	
	private void resetComboBox(int item) {

		switch (item) {

			case COMPANY:
				_company = null;
				_companies.removeAllItems();
				_companies.addItem(_companyPrompt);
				_companies.setEnabled(false);
				break;
			case TABLE:
				((DefaultListModel) _tables.getModel()).removeAllElements();
				break;
		}
	}

	private void listTables(NVPair[] nvp) {
		try {
			ArrayList<NVPair> al = new ArrayList<NVPair>();
			for (NVPair element : nvp) {
				al.add(element);
			}
	
			((DefaultListModel) _tables.getModel()).removeAllElements();
			int size = al.size();
	
			if (size > 0) {
				((DefaultListModel) _tables.getModel()).addElement("All Tables");
			}
			for (int i = 0; i < size; i++) {
				((DefaultListModel) _tables.getModel()).addElement(al.get(i));
			}
			//this will select the first element. 
			if (size > 0) {
				_tables.setSelectedIndex(0);
			}
		} catch (Exception io) {
			_log.error(io.getMessage(), io);
		}
	} 

	private List<String> parseTableList(String _table){
		List<String> tableList = new ArrayList<String>();
		StringTokenizer tkn = new StringTokenizer(_table, "\t");
		while (tkn.hasMoreTokens()) {
			String s = tkn.nextToken().trim();
			if (s.length() > 0) {
				if (!tableList.contains(s)) {
					tableList.add(s);
				}
			}
		}
		return tableList;
	}

//	private void applyRuleLvlSecurity() {
//
//		User user = _parent.getUser();
//		String envSchema = _parent.getCurrentFrame().getSchema();
//		List<String> tableList = parseTableList(obArrayToString(_tables));
//		String company = ((NVPair) _companies.getSelectedItem()).getValue();
//		Boolean enable = true;
//		for(String tableId : tableList ){
//			tableId = getTableIdFromDDL(tableId);
//			if (!user.isPermitted(envSchema, company, tableId, PolicyConstants.UPDATE))
//				enable = false;
//		}
//		_parent.getCurrentFrame().setProjectsComboEnabled(enable);
//	}

	/**
	 * Method getTableIdFromDDL
	 * 
	 * @param ddlName
	 * @return
	 */

	public static String getTableIdFromDDL(String ddlName) {

		_log.debug("ET Clicked on ddl  : " + ddlName);
		String tableId = null;

		if ((ddlName != null) && (ddlName.length() > 0)) {
			int length = ddlName.length();

			tableId = ddlName.substring((length - 4), (length - 1));
		}
		return tableId;
	}

//	private NVPair[] applyCompLvlSecurity(String envSchema, NVPair[] results) {
//
//		if ((results == null) || (results.length == 0)) {
//			return null;
//		}
//	//	User user = _parent.getUser();
//		ArrayList<NVPair> al = new ArrayList<NVPair>();
//
//		for (NVPair result : results) {
//		//	if (user.isPermitted(envSchema, result.getValue(),
//			  //      PolicyConstants.VIEW)) {
//				al.add(result);
//			//}
//			// if (user.getAuthority(envSchema, results[i].getValue()) != 0) {
//			// al.add(results[i]);
//			// }
//		}
//		if (al.size() == 0) {
//			return null;
//		}
//		NVPair nvp[] = new NVPair[al.size()];
//
//		for (int i = 0; i < al.size(); i++) {
//			nvp[i] = al.get(i);
//		}
//
//		return nvp;
//	}
}
