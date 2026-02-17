/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Vector;

import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListModel;
import javax.swing.JComboBox;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.AppletConstants;
import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.client.util.PlanClientDO;
import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.EnvironmentElement;
import com.csc.fsg.life.pw.common.PolicyConstants;
import com.csc.fsg.life.pw.common.User;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.NVPair;

/* Modifications: CCCV-D993, T0103, T0091, ENH961, CCC-SEC, WMABASEIXI-3671 */
// WMABASEIXI-3671 - remove enable/disable tabs

/**
 * Class PlanFilter
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class PlanFilter extends PlanFilterGUI {

	public static final String FILTER_TYPE = "plan";

	// public static final String FILTER_SERVLET =
	// "servlet/PlanFilterSpecServlet";

	public static final int VERTICAL_STRUT_SIZE = 8;

	// refactor plan key.
	private PlanCriteriaTO planCriteria;
	/*
	public static final int COMPANY = 0;

	public static final int PRODUCT = 1;

	public static final int PLAN = 2;

	public static final int LOB = 3;

	public static final int STATE = 4;

	public static final int PLAN_EFF_DATE = 5;

	private static final String PROMPT_ENVIRONMENT = "Environment";

	protected static final String PROMPT_COMPANY = "Company";

	private static final String PROMPT_PRODUCT = "Product";

	private static final String PROMPT_PLANCODE = "Plan Code";

	private static final String PROMPT_LOB = "Line of Business";

	private static final String PROMPT_ISSUE_STATE = "Issue State";

	private static final String PROMPT_PLAN_EFFDATE = "Plan Effective Date";

	private static final char _delim = '\t';

	private static NVPair _companyPrompt = new NVPair(PROMPT_COMPANY, null);

	private static NVPair _productPrompt = new NVPair(PROMPT_PRODUCT, null);

	private static NVPair _planCodePrompt = new NVPair(PROMPT_PLANCODE, null);

	private static NVPair _issueStatePrompt = new NVPair(PROMPT_ISSUE_STATE,
	        null);

	private static NVPair _lobPrompt = new NVPair(PROMPT_LOB, null);

	private static NVPair _planEffDatePrompt = new NVPair(PROMPT_PLAN_EFFDATE,
	        null);

	private String _schema;

	private String _company;

	private String _product;

	private String _plan;

	private String _lob;

	private String _state;

	private String _effDate;
	*/
	
	private static final char _delim = '\t';

	private static Log _log = PWClientLogManager.getLog();

	private HttpComm _httpComm;

	private int mode = AppletConstants.VIEW_WITH_CHANGES;

	/**
	 * Constructor PlanFilter
	 * 
	 * @param parent
	 * @param httpComm
	 * @throws IOException
	 */

	public PlanFilter(ProductWizardApplet parent, HttpComm httpComm)
	        {
		super(parent);

		_parent = parent;
		_httpComm = httpComm;
		planCriteria = new PlanCriteriaTO();
		if (mode == AppletConstants.VIEW_WITH_CHANGES) 
			planCriteria.setViewChanges(true);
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

	private String getNextPlanKeyErrorMessage() {
		String s = null;
		if (planCriteria.getCompanyCode() == null)
			s = "Error getting companies";
		else if (planCriteria.getProductCode() == null)
			s = "Error getting products";
		else if (planCriteria.getPlanCode() == null)
			s = "Error getting plans";
		else if (planCriteria.getIssueState() == null)
			s = "Error getting issue states";
		else if (planCriteria.getLineOfBusiness() == null)
			s = "Error getting LOBs";
		else if (planCriteria.getEffectiveDate() == null)
			s = "Error getting plan effective dates";
		return s;
	}
	
	private NVPair[] getNextPlanKey() {
		StringBuffer sb = new StringBuffer(4096);
		NVPair results[] = null;
		try {
			_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
			_httpComm.addFormParameter(Actions.ACTION, Actions.PlanFilterSpecAction);
			int rc = _httpComm.postForm(sb, false);
			
			if (rc == 200) {
				results = parseData(sb);
				//if (planCriteria.getCompanyCode() == null || planCriteria.getCompanyCode().trim().length() == 0  )
					//results = applyCompLvlSecurity(planCriteria.getEnvironment(), results);
			}else {
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
			}
		} catch (Exception e) {
			results = null;
			CscModalDialog.showError(getNextPlanKeyErrorMessage(),
					"Communication Error");
		}
		return results;
	}

//	private NVPair[] applyCompLvlSecurity(String envSchema, NVPair[] results) {
//
//		if ((results == null) || (results.length == 0)) {
//			return null;
//		}
//		User user = _parent.getUser();
//		ArrayList<NVPair> al = new ArrayList<NVPair>();
//
//		for (NVPair result : results) {
//			// if (user.getAuthority(envSchema, results[i].getValue()) != 0) {
//			// al.add(results[i]);
//			// }
//			if (user.isPermitted(envSchema, result.getValue(),
//			        PolicyConstants.VIEW)) {
//				al.add(result);
//			}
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

	/**
	 * Method getComponent
	 * 
	 * @return
	 */

	public Component getComponent() {
		return scrollPane;
	}


	private NVPair[] getParameters() {

		ArrayList<NVPair> al = new ArrayList<NVPair>();

		al.add(new NVPair("filter", FILTER_TYPE));

		// refactor plan key.
		if (projectsList.getModel().getSize() > 0) {
			String projectStr = obArrayToString(projectsList.getSelectedValues());
			if ( "None".equals(projectStr) )
				planCriteria.setProjects("");
			else
				planCriteria.setProjects(projectStr);
		}
    	al.add(new NVPair(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream()));
 		/*
		al.add(new NVPair("changes", _parent.getViewMode(_parent.getViewMode())));
		if (_company != null) {
			al.add(new NVPair("company", _company));
		}

		if (_product != null) {
			al.add(new NVPair("product", _product));
		}

		if (_plan != null) {
			al.add(new NVPair("plan_code", _plan));
		}

		// CCCV-D993 - state should come before lob
		if (_state != null) {
			al.add(new NVPair("issue_state", _state));
		}

		if (_lob != null) {
			al.add(new NVPair("lob", _lob));
		}

		if (_effDate != null) {
			al.add(new NVPair("eff_date", _effDate));
		}

		String projectStr = null;

		if (projectsList.getModel().getSize() > 0) {
			projectStr = obArrayToString(projectsList.getSelectedValues());
		} else {
			projectStr = "None";
		}

		if (!projectStr.equals("All Projects")) {
			al.add(new NVPair("Projects", projectStr));
		} else {
			al.add(new NVPair("Projects", "None"));
		}
		*/

		al.add(new NVPair("orphans", ""+_orphanCBox.isSelected()));
		// al.add(new
		// NVPair("Tables",obArrayToString(busRuleList.getSelectedValues())));
		// al.add(new
		// NVPair("UserIds",obArrayToString(userIdList.getSelectedValues())));

		NVPair nvp[] = new NVPair[al.size()];

		for (int i = 0; i < al.size(); i++) {
			nvp[i] = al.get(i);
		}

		return nvp;
	}


	private void listProjects(String _schema) {

		try {
			ArrayList<String> al = _parent.getProjects(_schema);

			((DefaultListModel) projectsList.getModel()).removeAllElements();
			int size = al.size();

			if (size > 0) {
				((DefaultListModel) projectsList.getModel())
				        .addElement("All Projects");
			}
			for (int i = 0; i < size; i++) {
				((DefaultListModel) projectsList.getModel()).addElement(al
				        .get(i));
			}
		} catch (Exception io) {
			_log.error(io.getMessage(), io);
		}

	}

	private void clearLists() {
		((DefaultListModel) projectsList.getModel()).removeAllElements();
	}

	public void resetFilters() {
		if (planClientData.getEnvironmentsCombo() != null) {
			if (planClientData.getEnvironmentsCombo().getSelectedIndex() > 0)
				planClientData.getEnvironmentsCombo().setSelectedIndex(0);
		}
	}

	// TT wma SPR 6168 - handle reset selections (i.e. selection index == 0)
	private void initComponents(Vector<EnvironmentElement> env) {

		EnvironmentElement prompt = new EnvironmentElement(0,
				PlanClientDO.ENVIRONMENT_PROMPT, "", "", "", "");

		planClientData.getEnvironmentsCombo().addItem(prompt);

		for (int i = 0; i < env.size(); i++) {
			planClientData.getEnvironmentsCombo().addItem(env.elementAt(i));
		}

		planClientData.getEnvironmentsCombo().setSelectedIndex(0);

		ActionListener al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				resetComboBox(PlanClientDO.COMPANY_CODE_INDEX);
				/*
				resetComboBox(COMPANY);
				resetComboBox(PRODUCT);
				resetComboBox(PLAN);
				resetComboBox(STATE);
				resetComboBox(LOB);
				resetComboBox(PLAN_EFF_DATE);
				*/

				String s = (String) _views.getSelectedItem();

				if (s.equals("RULES WITH CHANGES")) {
					mode = AppletConstants.VIEW_WITH_CHANGES;
					scrollPane.repaint();

				} else {
					mode = AppletConstants.VIEW_WITHOUT_CHANGES;
					projectsList.clearSelection();
					scrollPane.repaint();
				}

				_parent.setViewMode(mode);

				if (planClientData.getEnvironmentsCombo().getSelectedIndex() > 0) {
					// _openButton.setEnabled(true);
					EnvironmentElement env = (EnvironmentElement) planClientData.getEnvironmentsCombo()
					        .getSelectedItem();

					String environment = env.getSchema();
					planCriteria.setEnvironment(environment);

					_log.debug("Schema " + environment);

					// refactor plan key.
					NVPair[] planKeyPairs = getNextPlanKey();
					if ((planKeyPairs != null)) {
						_openButton.setEnabled(true);
					}

					if ((planKeyPairs != null)) {
						appendToComboBox(planClientData.getCompanyCodesCombo(), planKeyPairs);

						clearLists();

						if (mode != AppletConstants.VIEW_WITHOUT_CHANGES) {
							listProjects(environment);
							projectsList.setSelectedIndex(0);
						}

						_parent.setViewMode(mode);

					} else {
						clearLists();
					}
				} else {
					if (planClientData.getEnvironmentsCombo().getSelectedIndex() == 0)
						planCriteria.setEnvironment("");
					_openButton.setEnabled(false);
					clearLists();
				}
			}
		};

		planClientData.getEnvironmentsCombo().addActionListener(al);

		DefaultComboBoxModel defComboMdl = new DefaultComboBoxModel(
		        AppletConstants.viewOptions);

		_views.setActionCommand("VIEW");
		_views.setModel(defComboMdl);

		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				if ((e.getActionCommand() != null)
				        && e.getActionCommand().trim().equals("VIEW")) {

					JComboBox viewCombo = (JComboBox) e.getSource();
					String s = (String) viewCombo.getSelectedItem();

					planClientData.getEnvironmentsCombo().setSelectedIndex(0);

					if (s.equals("RULES WITH CHANGES")) {
						planCriteria.setViewChanges(true);
						mode = AppletConstants.VIEW_WITH_CHANGES;
						clearLists();
						scrollPane.repaint();

					} else {
						planCriteria.setViewChanges(false);
						mode = AppletConstants.VIEW_WITHOUT_CHANGES;
						clearLists();
						scrollPane.repaint();
					}

					_parent.setViewMode(mode);

				}
			}
		};

		_views.addActionListener(al);
		_views.setSelectedIndex(0);

		resetComboBox(PlanClientDO.COMPANY_CODE_INDEX);
		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				if (!ClientConfig.getInstance().isCompDesigner())
			        	resetComboBox(PlanClientDO.PRODUCT_CODE_INDEX);
				/*
				resetComboBox(PRODUCT);
				resetComboBox(PLAN);
				resetComboBox(STATE);
				resetComboBox(LOB);
				resetComboBox(PLAN_EFF_DATE);
				*/

				if (planClientData.getCompanyCodesCombo().getSelectedIndex() > 0) {
					NVPair p = (NVPair) planClientData.getCompanyCodesCombo().getSelectedItem();
					planCriteria.setCompanyCode(p.getValue());
					
					if (ClientConfig.getInstance().isCompDesigner()){
						_orphanCBox.setEnabled(true);
					}else{					
						NVPair[] planKeyPairs = getNextPlanKey();
						appendToComboBox(planClientData.getProductCodesCombo(), planKeyPairs);
					}
				} else if (planClientData.getCompanyCodesCombo().getSelectedIndex() == 0) {
					planCriteria.setCompanyCode("");
					if (ClientConfig.getInstance().isCompDesigner()){
						_orphanCBox.setSelected(false);
						_orphanCBox.setEnabled(false);
					}
				}
			}
		};

		planClientData.getCompanyCodesCombo().addActionListener(al);

	if (!ClientConfig.getInstance().isCompDesigner()){
		resetComboBox(PlanClientDO.PRODUCT_CODE_INDEX);
		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				resetComboBox(PlanClientDO.PLAN_CODE_INDEX);
				/*
				resetComboBox(PLAN);
				resetComboBox(STATE);
				resetComboBox(LOB);
				resetComboBox(PLAN_EFF_DATE);
				*/

				if (planClientData.getProductCodesCombo().getSelectedIndex() > 0) {
					NVPair p = (NVPair) planClientData.getProductCodesCombo().getSelectedItem();
					planCriteria.setProductCode(p.getValue());
					NVPair[] planKeyPairs = getNextPlanKey();
					appendToComboBox(planClientData.getPlanCodesCombo(), planKeyPairs);
					_orphanCBox.setEnabled(true);
				} else {
					if (planClientData.getProductCodesCombo().getSelectedIndex() == 0)
						planCriteria.setProductCode("");
					_orphanCBox.setSelected(false);
					_orphanCBox.setEnabled(false);
				}
			}
		};
		planClientData.getProductCodesCombo().addActionListener(al);

		resetComboBox(PlanClientDO.PLAN_CODE_INDEX);
		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				resetComboBox(PlanClientDO.ISSUE_STATE_INDEX);
				/*
				resetComboBox(STATE);
				resetComboBox(LOB);
				resetComboBox(PLAN_EFF_DATE);
				*/

				if (planClientData.getPlanCodesCombo().getSelectedIndex() > 0) {
					NVPair p = (NVPair) planClientData.getPlanCodesCombo().getSelectedItem();
					planCriteria.setPlanCode(p.getValue());
					NVPair[] planKeyPairs = getNextPlanKey();
					appendToComboBox(planClientData.getIssueStatesCombo(), planKeyPairs);
				} else if (planClientData.getPlanCodesCombo().getSelectedIndex() == 0) {
					planCriteria.setPlanCode("");
				}
			}
		};
		planClientData.getPlanCodesCombo().addActionListener(al);

		resetComboBox(PlanClientDO.ISSUE_STATE_INDEX);
		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				resetComboBox(PlanClientDO.LINE_OF_BUSINESS_INDEX);
				/*
				resetComboBox(LOB);
				resetComboBox(PLAN_EFF_DATE);
				*/
				
				if (planClientData.getIssueStatesCombo().getSelectedIndex() > 0) {
					NVPair p = (NVPair) planClientData.getIssueStatesCombo().getSelectedItem();
					planCriteria.setIssueState(p.getValue());
					NVPair[] planKeyPairs = getNextPlanKey();
					appendToComboBox(planClientData.getLinesOfBusinessCombo(), planKeyPairs);
				} else if (planClientData.getIssueStatesCombo().getSelectedIndex() == 0) {
					planCriteria.setIssueState("");
				}
			}
		};
		planClientData.getIssueStatesCombo().addActionListener(al);
		
		resetComboBox(PlanClientDO.LINE_OF_BUSINESS_INDEX);
		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				resetComboBox(PlanClientDO.EFFECTIVE_DATE_INDEX);
				/*
				resetComboBox(PLAN_EFF_DATE);
				*/
				
				if (planClientData.getLinesOfBusinessCombo().getSelectedIndex() > 0) {
					NVPair p = (NVPair) planClientData.getLinesOfBusinessCombo().getSelectedItem();
					planCriteria.setLineOfBusiness(p.getValue());
					NVPair[] planKeyPairs = getNextPlanKey();
					appendToComboBox(planClientData.getEffectiveDatesCombo(), planKeyPairs);
				} else if (planClientData.getLinesOfBusinessCombo().getSelectedIndex() == 0) {
					planCriteria.setLineOfBusiness("");
				}
			}
		};
		planClientData.getLinesOfBusinessCombo().addActionListener(al);
		
		resetComboBox(PlanClientDO.EFFECTIVE_DATE_INDEX);
		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				
			
				
				if (planClientData.getEffectiveDatesCombo().getSelectedIndex() > 0) {
					NVPair p = (NVPair) planClientData.getEffectiveDatesCombo().getSelectedItem();
					planCriteria.setEffectiveDate(p.getValue());
				} else if (planClientData.getEffectiveDatesCombo().getSelectedIndex() == 0) {
					planCriteria.setEffectiveDate("");
				}
			}
		};
		planClientData.getEffectiveDatesCombo().addActionListener(al);
		
		}
		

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

	/**
	 * Method openEnvFrame
	 */

	public void openEnvFrame() {

		if (planClientData.getEnvironmentsCombo().getSelectedIndex() > 0) {
			EnvironmentElement env = (EnvironmentElement) planClientData.getEnvironmentsCombo()
			        .getSelectedItem();

			_parent.setViewMode(mode);
			_parent.addEnvironmentFrame(FILTER_TYPE, env, getParameters());

			if (!_saveCBox.isSelected()) {
				planClientData.getEnvironmentsCombo().setSelectedIndex(0);
			}
		}
	}

	private NVPair[] parseData(StringBuffer sb) throws IOException {
		return parseData(sb, false);
	}

	private NVPair[] parseData(StringBuffer sb, boolean convertDate)
	        throws IOException {

		String s;
		BufferedReader br = null;
		ArrayList<NVPair> al = new ArrayList<NVPair>();

		try {
			br = new BufferedReader(new StringReader(sb.toString()));

			while ((s = br.readLine()) != null) {
				int start = 0;
				int end = s.indexOf(_delim);

				_log.debug("plan filter record: " + s);

				String name = s.substring(start, end);

				start = ++end;
				String value = s.substring(start);

				if (convertDate) {
					name = name.substring(5, 7) + "/" + name.substring(8) + "/"
					        + name.substring(0, 4);
				}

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

	private void resetComboBox(int item) {

		switch (item) {
		case PlanClientDO.COMPANY_CODE_INDEX:
			planCriteria.setCompanyCode(null);
			planClientData.resetCompanyCodesCombo();
			break;
		case PlanClientDO.PRODUCT_CODE_INDEX:
			planCriteria.setProductCode(null);
			planClientData.resetProductCodesCombo();
			break;
		case PlanClientDO.PLAN_CODE_INDEX:
			planCriteria.setPlanCode(null);
			planClientData.resetPlanCodesCombo();
				break;
		case PlanClientDO.LINE_OF_BUSINESS_INDEX:
			planCriteria.setLineOfBusiness(null);
			planClientData.resetLinesOfBusinessCombo();
			break;
		case PlanClientDO.ISSUE_STATE_INDEX:
			planCriteria.setIssueState(null);
			planClientData.resetIssueStatesCombo();
			break;
		case PlanClientDO.EFFECTIVE_DATE_INDEX:
			planCriteria.setEffectiveDate(null);
			planClientData.resetEffectiveDatesCombo();
			break;
		}
	}

	/**
	 * Method returnJPanel
	 * 
	 * @return
	 */

	public JPanel returnJPanel() {

		JPanel jpanl = new JPanel();

		return jpanl;
	}

	/**
	 * Method makeStrDelimited
	 * 
	 * @param objArr
	 * @param delim
	 * @return
	 */

	public String makeStrDelimited(Object[] objArr, String delim) {

		StringBuffer delimitedSb = new StringBuffer();

		for (Object element : objArr) {
			delimitedSb.append((String) element);
			delimitedSb.append(delim);

		}
		return delimitedSb.toString();
	}

	private String obArrayToString(Object[] ob) {

		if ((ob == null) || (ob.length <= 0)) {
			return "None";
		}

		StringBuffer sb = new StringBuffer();

		for (int i = 0; i < ob.length; i++) {
			if (!ob[i].toString().trim().equals("All Projects")) {
				sb.append(ob[i] + "\t");
			} else {
				sb.setLength(0);
				sb.append("None");
				break;
			}
		}
		return sb.toString();
	}
}
