/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi;

import java.awt.Component;
import java.awt.event.*;
import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.*;

import javax.swing.*;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.common.util.DataException;
import com.csc.fsg.life.pw.client.*;
import com.csc.fsg.life.pw.client.util.*;
import com.csc.fsg.life.pw.common.*;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.NVPair;

/* Modifications: T0103 , V-E190, V-E105, T0091, ENH961, WMABASEIXI-2013  */

/**
 * Class SummaryFilter
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class SummaryFilter extends SummaryFilterGUI {

	public static final String FILTER_TYPE = "planSummary";

	// public static final String FILTER_SERVLET =
	// "servlet/SummaryFilterSpecServlet";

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

	public static final int DECL_INT_RATE_EFF_DATE = 7;

	private static final String PROMPT_ENVIRONMENT = "Environment";

	private static final String PROMPT_COMPANY = "Company";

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
	
	public static final int DECL_INT_RATE_EFF_DATE = 10;
	
	private static final char _delim = '\t';

	private String loaninfo = null;

	private String deathben = null;

	private String lapseNFO = null;

	private String modeprem = null;

	private String guarcashvalue = null;

	private String charges = null;

	private String geninfo = null;

	private String costofins = null;

	private String guideline = null;

	private String payload = null;

	private String targetinfo = null;

	private static Log _log = PWClientLogManager.getLog();

	private HttpComm _httpComm;

	private static SimpleDateFormat _format1;

	private static SimpleDateFormat _format2;

	private static SimpleDateFormat _format3;

	private static SimpleDateFormat _format4;

	ActionListener cboxActionListener = new ActionListener() {

		public void actionPerformed(ActionEvent e) {

			if (getgeninfoCbox().isSelected() || getloaninfoCbox().isSelected()
			        || getdeathbenCbox().isSelected()
			        || getlapseNFOCbox().isSelected()
			        || getmodepremCbox().isSelected()
			        || getguarcashvalueCbox().isSelected()
			        || getchargesCbox().isSelected()
			        || getcostofinsCbox().isSelected()
			        || getguidelineCbox().isSelected()
			        || getpayloadCbox().isSelected()
			        || gettargetinfoCbox().isSelected()
			        || gettargetinfoCbox().isSelected()) {
				getalltheaboveCbox().setSelected(false);
			}
		}
	};

	static {
		_format1 = new SimpleDateFormat("MM-dd-yyyy");
		_format2 = new SimpleDateFormat("MM/dd/yyyy");
		_format3 = new SimpleDateFormat("yyyyMMdd");
		_format4 = new SimpleDateFormat("yyyy-MM-dd");
		_format1.setLenient(false);
		_format2.setLenient(false);
		_format3.setLenient(false);
		_format4.setLenient(false);
	}

	/**
	 * Constructor SummaryFilter
	 * 
	 * @param parent
	 * @param httpComm
	 * @throws IOException
	 */

	public SummaryFilter(ProductWizardApplet parent, HttpComm httpComm)
	         {

		super(parent);
		_httpComm = httpComm;
		planCriteria = new PlanCriteriaTO();
		initComponents(_parent.getAuthorizedEnvironments());

	}

	private String addFormParms(StringBuffer sb, NVPair[] parms) {
		try {
			sb.append("?");
			sb.append(URLEncoder.encode("environment", "UTF-8"));
			sb.append("=");
			sb.append(URLEncoder.encode(planCriteria.getEnvironment(), "UTF-8"));
			if (parms != null) {
				for (NVPair parm : parms) {
					String name = parm.getName();
					String value = parm.getValue();

					sb.append("&");
					sb.append(URLEncoder.encode(name, "UTF-8"));
					sb.append("=");
					sb.append(URLEncoder.encode(value, "UTF-8"));
				}
			}
		} catch (UnsupportedEncodingException ex) {
			_log.error(ex.getMessage(), ex);
		}
		return sb.toString();
	}

	private void appendToComboBox(JComboBox combo, NVPair[] nvp) {

		if (nvp != null) {
			for (NVPair element : nvp) {
				combo.addItem(element);
			}

			combo.setEnabled(true);
		}
	}

	private String convertDate(String s) {

		String dateString = null;

		try {
			Date date = parseDate(s);
			java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat(
			        "yyyy-MM-dd");

			dateString = formatter.format(date);
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
		}
		return dateString;
	}

	private void dispatch(NVPair[] parms) {

		try {
			URL url = getURLObject(_parent.getServerUrl(), HttpComm.urlSuffix, parms);
			if(!get_saveCheckBox().isSelected())
				planClientData.getEnvironmentsCombo().setSelectedIndex(0);
			_parent.sendBrowserRequest(url, "Plan Summary");
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			CscModalDialog.showError("Error writing summary",
			        "Communication Error");
		}

	}

	public void resetFilters() {
		if (planClientData.getEnvironmentsCombo() != null) {
			if (planClientData.getEnvironmentsCombo().getSelectedIndex() > 0)
				planClientData.getEnvironmentsCombo().setSelectedIndex(0);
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
			_httpComm.addFormParameter(Actions.ACTION, Actions.SummaryFilterSpecAction);
			int rc = _httpComm.postForm(sb, false);
			
			if (rc == 200) {
				results = parseData(sb);
				//if (planCriteria.getCompanyCode() == null)
				//	results = applyCompLvlSecurity(planCriteria.getEnvironment(), results);
			}
			else{
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
			}
		} catch (Exception e) {
			results = null;
			CscModalDialog.showError(getNextPlanKeyErrorMessage(),
					"Communication Error");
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
		
		// refactor plan key.
    	al.add(new NVPair(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream()));
    	al.add(new NVPair(com.csc.fsg.life.pw.common.util.Constants.INC_RES, "true"));
 		al.add(new NVPair(Actions.ACTION, Actions.PlanSummaryAction));
		String declIntRateEffDate = getAsOfDate();
		al.add(new NVPair("declIntRateEffDate",	convertDate(declIntRateEffDate)));
		setAdditionalParameters(al);
		
		NVPair nvp[] = new NVPair[al.size()];
		
		for (int i = 0; i < al.size(); i++) {
			nvp[i] = al.get(i);
		}
		
		return nvp;
	}
	
	private URL getURLObject(String serverURL, String file, NVPair[] parms)
	        throws MalformedURLException {

		StringBuffer sb = new StringBuffer().append(serverURL).append(file);
		String completeURL = addFormParms(sb, parms);
		URL urlObject = new URL(completeURL);

		_log.debug("urlObject.toString " + urlObject.toString());

		return urlObject;
	}

	// TT wma SPR 6168 - handle reset selections (i.e. selection index == 0)
	private void initComponents(Vector<EnvironmentElement> env) {

		EnvironmentElement prompt = new EnvironmentElement(0,
				PlanClientDO.ENVIRONMENT_PROMPT, "");

		planClientData.getEnvironmentsCombo().addItem(prompt);

		for (int i = 0; i < env.size(); i++) {
			planClientData.getEnvironmentsCombo().addItem(env.elementAt(i));
		}

		planClientData.getEnvironmentsCombo().setEditable(false);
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

				resetComboBox(DECL_INT_RATE_EFF_DATE);

				if (planClientData.getEnvironmentsCombo().getSelectedIndex() > 0) {
					_openButton.setEnabled(false);
					EnvironmentElement env = (EnvironmentElement) planClientData.getEnvironmentsCombo()
					        .getSelectedItem();
					String environment = env.getSchema();
					// refactor plan key.
					planCriteria.setEnvironment(environment);
					NVPair[] planKeyPairs = getNextPlanKey();
					appendToComboBox(planClientData.getCompanyCodesCombo(), planKeyPairs);
				} else {
					if (planClientData.getEnvironmentsCombo().getSelectedIndex() == 0)
						planCriteria.setEnvironment("");
					_openButton.setEnabled(false);
				}
			}
		};

		planClientData.getEnvironmentsCombo().addActionListener(al);

		planClientData.getCompanyCodesCombo().setEditable(false);
		resetComboBox(PlanClientDO.COMPANY_CODE_INDEX);

		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				resetComboBox(PlanClientDO.PRODUCT_CODE_INDEX);
				/*
				resetComboBox(PRODUCT);
				resetComboBox(PLAN);
				resetComboBox(STATE);
				resetComboBox(LOB);
				resetComboBox(PLAN_EFF_DATE);
				*/

				resetComboBox(DECL_INT_RATE_EFF_DATE);

				if (planClientData.getCompanyCodesCombo().getSelectedIndex() > 0) {
					_openButton.setEnabled(false);
					NVPair p = (NVPair) planClientData.getCompanyCodesCombo().getSelectedItem();
					planCriteria.setCompanyCode(p.getValue());
					NVPair[] planKeyPairs = getNextPlanKey();
					appendToComboBox(planClientData.getProductCodesCombo(), planKeyPairs);
				} else if (planClientData.getCompanyCodesCombo().getSelectedIndex() == 0) {
					planCriteria.setCompanyCode("");
				}
			}
		};

		planClientData.getCompanyCodesCombo().addActionListener(al);

		planClientData.getCompanyCodesCombo().setEditable(false);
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

				resetComboBox(DECL_INT_RATE_EFF_DATE);

				if (planClientData.getProductCodesCombo().getSelectedIndex() > 0) {
					_openButton.setEnabled(false);
					NVPair p = (NVPair) planClientData.getProductCodesCombo().getSelectedItem();
					planCriteria.setProductCode(p.getValue());
					enableCheckBoxes(planCriteria.getProductCode());
					NVPair[] planKeyPairs = getNextPlanKey();
					appendToComboBox(planClientData.getPlanCodesCombo(), planKeyPairs);
				} else if (planClientData.getProductCodesCombo().getSelectedIndex() == 0) {
					planCriteria.setProductCode("");
				}
			}
		};

		planClientData.getProductCodesCombo().addActionListener(al);

		planClientData.getPlanCodesCombo().setEditable(false);

		resetComboBox(PlanClientDO.PLAN_CODE_INDEX);
		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				resetComboBox(PlanClientDO.ISSUE_STATE_INDEX);
				/*
				resetComboBox(STATE);
				resetComboBox(LOB);
				resetComboBox(PLAN_EFF_DATE);
				*/

				resetComboBox(DECL_INT_RATE_EFF_DATE);

				if (planClientData.getPlanCodesCombo().getSelectedIndex() > 0) {
					_openButton.setEnabled(false);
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

		planClientData.getIssueStatesCombo().setEditable(false);

		resetComboBox(PlanClientDO.ISSUE_STATE_INDEX);
		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				resetComboBox(PlanClientDO.LINE_OF_BUSINESS_INDEX);
				/*
				resetComboBox(LOB);
				resetComboBox(PLAN_EFF_DATE);
				*/
				
				resetComboBox(DECL_INT_RATE_EFF_DATE);
				
				if (planClientData.getIssueStatesCombo().getSelectedIndex() > 0) {
					_openButton.setEnabled(false);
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
		
		planClientData.getLinesOfBusinessCombo().setEditable(false);

		resetComboBox(PlanClientDO.LINE_OF_BUSINESS_INDEX);
		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {
				resetComboBox(PlanClientDO.EFFECTIVE_DATE_INDEX);
				/*
				resetComboBox(PLAN_EFF_DATE);
				*/
				
				resetComboBox(DECL_INT_RATE_EFF_DATE);
				
				if (planClientData.getLinesOfBusinessCombo().getSelectedIndex() > 0) {
					_openButton.setEnabled(false);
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
		
		planClientData.getEffectiveDatesCombo().setEditable(false);
		
		resetComboBox(PlanClientDO.EFFECTIVE_DATE_INDEX);
		al = new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				resetComboBox(DECL_INT_RATE_EFF_DATE);
				
				if (planClientData.getEffectiveDatesCombo().getSelectedIndex() > 0) {
					
					NVPair p = (NVPair) planClientData.getEffectiveDatesCombo().getSelectedItem();
					planCriteria.setEffectiveDate(p.getValue());
					JComponentUtil.setEnabled(_asOfDateChooser, true);
					_openButton.setEnabled(true);

				} else if (planClientData.getEffectiveDatesCombo().getSelectedIndex() == 0) {
					planCriteria.setEffectiveDate("");
				}
			}
		};
		
		planClientData.getEffectiveDatesCombo().addActionListener(al);
		

		JComponentUtil.setEnabled(_asOfDateChooser, false);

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

		chargesCbox.addActionListener(this.cboxActionListener);
		costofinsCbox.addActionListener(this.cboxActionListener);
		deathbenCbox.addActionListener(this.cboxActionListener);
		geninfoCbox.addActionListener(this.cboxActionListener);
		guarcashvalueCbox.addActionListener(this.cboxActionListener);
		guidelineCbox.addActionListener(this.cboxActionListener);
		lapseNFOCbox.addActionListener(this.cboxActionListener);
		loaninfoCbox.addActionListener(this.cboxActionListener);
		modepremCbox.addActionListener(this.cboxActionListener);
		payloadCbox.addActionListener(this.cboxActionListener);
		targetinfoCbox.addActionListener(this.cboxActionListener);

		cboxActionListener = new ActionListener() {

			public void actionPerformed(ActionEvent e) {

				NVPair p = (NVPair) planClientData.getProductCodesCombo().getSelectedItem();
				String product = p.getValue().substring(0, 1);

				if (getalltheaboveCbox().isSelected()) {
					if (product.equals("T")) {
						getgeninfoCbox().setSelected(true);
						getloaninfoCbox().setSelected(true);
						getdeathbenCbox().setSelected(true);
						getlapseNFOCbox().setSelected(true);
						getmodepremCbox().setSelected(true);
						getguarcashvalueCbox().setSelected(true);
						getchargesCbox().setSelected(true);
					} else if (product.equals("U")) {
						getgeninfoCbox().setSelected(true);
						getcostofinsCbox().setSelected(true);
						getguidelineCbox().setSelected(true);
						getpayloadCbox().setSelected(true);
						getloaninfoCbox().setSelected(true);
						gettargetinfoCbox().setSelected(true);
						getchargesCbox().setSelected(true);
					} else if (product.equals("A")) {
						getgeninfoCbox().setSelected(true);
						getloaninfoCbox().setSelected(true);
						getchargesCbox().setSelected(true);
					}
				} // end of if
				else {
					if (product.equals("T")) {
						getgeninfoCbox().setSelected(false);
						getloaninfoCbox().setSelected(false);
						getdeathbenCbox().setSelected(false);
						getlapseNFOCbox().setSelected(false);
						getmodepremCbox().setSelected(false);
						getguarcashvalueCbox().setSelected(false);
						getchargesCbox().setSelected(false);
					} else if (product.equals("U")) {
						getgeninfoCbox().setSelected(false);
						getcostofinsCbox().setSelected(false);
						getguidelineCbox().setSelected(false);
						getpayloadCbox().setSelected(false);
						getloaninfoCbox().setSelected(false);
						gettargetinfoCbox().setSelected(false);
						getchargesCbox().setSelected(false);
					} else if (product.equals("A")) {
						getgeninfoCbox().setSelected(false);
						getloaninfoCbox().setSelected(false);
						getchargesCbox().setSelected(false);
					}
				} // end of else
			}
		};

		alltheaboveCbox.addActionListener(cboxActionListener);

		alltheaboveCbox.addActionListener(this.cboxActionListener);

	}

	private void openEnvFrame() {

		if ((planClientData.getEnvironmentsCombo().getSelectedIndex() > 0)
				&& (planClientData.getCompanyCodesCombo().getSelectedIndex() > 0)
				&& (planClientData.getProductCodesCombo().getSelectedIndex() > 0)
				&& (planClientData.getPlanCodesCombo().getSelectedIndex() > 0)
				&& (planClientData.getIssueStatesCombo().getSelectedIndex() > 0)
				&& (planClientData.getLinesOfBusinessCombo().getSelectedIndex() > 0)
				&& (planClientData.getEffectiveDatesCombo().getSelectedIndex() > 0)) {
			if (getParameters() != null) {
				dispatch(getParameters());
			}
		}
	}

	// private boolean isDeclIntRateEffDateValid(String s) {
	//		
	// boolean isValid = true;
	//		
	// try {
	// Date date = parseDate(s);
	// Calendar outCal = null;
	//			
	// if (null != date) {
	// outCal = Calendar.getInstance();
	// outCal.setTime(date);
	// }
	// if (outCal == null) {
	// isValid = false;
	// }
	// } catch (DataException de) {
	// isValid = false;
	// }
	// return isValid;
	// }

	private NVPair[] parseData(StringBuffer sb) throws IOException {

		String s;
		BufferedReader br = null;
		ArrayList<NVPair> al = new ArrayList<NVPair>();

		try {
			br = new BufferedReader(new StringReader(sb.toString()));

			while ((s = br.readLine()) != null) {
				int start = 0;
				int end = s.indexOf(_delim);

				_log.debug("summary filter record: " + s);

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

	private Date parseDate(String value) throws DataException {

		try {
			if (value.indexOf("/") != -1) {
				return _format2.parse(value);
			} else if (value.indexOf("-") != -1) {
				return _format4.parse(value);
			} else {
				return _format3.parse(value);
			}
		} catch (Exception e) {
			throw new DataException("\"" + value + "\" is not a valid date");
		}
	}

	private void resetComboBox(int planKeyIndex) {
		switch (planKeyIndex) {
		case PlanClientDO.COMPANY_CODE_INDEX:
			planCriteria.setCompanyCode(null);
			planClientData.resetCompanyCodesCombo();
			break;
		case PlanClientDO.PRODUCT_CODE_INDEX:
			planCriteria.setProductCode(null);
			planClientData.resetProductCodesCombo();
			// WMABASEIXI-2013 - reset check boxes
			enableCheckBoxes(null);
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

			case DECL_INT_RATE_EFF_DATE:
				Date now = new Date();
				_asOfDateChooser.setDate(now);
				JComponentUtil.setEnabled(_asOfDateChooser, false);
				break;

		}
	}

	private void setAdditionalParameters(ArrayList<NVPair> al) {
		initializeParams();
		setSelectedParamsTrue();
		al.add(new NVPair("loaninfo", loaninfo));
		al.add(new NVPair("deathben", deathben));
		al.add(new NVPair("lapseNFO", lapseNFO));
		al.add(new NVPair("modeprem", modeprem));
		al.add(new NVPair("guarcashvalue", guarcashvalue));
		al.add(new NVPair("charges", charges));
		al.add(new NVPair("geninfo", geninfo));
		al.add(new NVPair("costofins", costofins));
		al.add(new NVPair("guideline", guideline));
		al.add(new NVPair("payload", payload));
		al.add(new NVPair("targetinfo", targetinfo));
	}

	private void initializeParams() {
		loaninfo = "false";
		deathben = "false";
		lapseNFO = "false";
		modeprem = "false";
		guarcashvalue = "false";
		charges = "false";
		geninfo = "false";
		costofins = "false";
		guideline = "false";
		payload = "false";
		targetinfo = "false";
	}

	private void setSelectedParamsTrue() {

		if (getchargesCbox().isSelected()) {
			charges = "true";
		}
		if (getcostofinsCbox().isSelected()) {
			costofins = "true";
		}
		if (getdeathbenCbox().isSelected()) {
			deathben = "true";
		}
		if (getgeninfoCbox().isSelected()) {
			geninfo = "true";
		}
		if (getguarcashvalueCbox().isSelected()) {
			guarcashvalue = "true";
		}
		if (getguidelineCbox().isSelected()) {
			guideline = "true";
		}
		if (getlapseNFOCbox().isSelected()) {
			lapseNFO = "true";
		}
		if (getloaninfoCbox().isSelected()) {
			loaninfo = "true";
		}
		if (getmodepremCbox().isSelected()) {
			modeprem = "true";
		}
		if (getpayloadCbox().isSelected()) {
			payload = "true";
		}
		if (gettargetinfoCbox().isSelected()) {
			targetinfo = "true";
		}
	}

	private void enableCheckBoxes(String product) {
		// WMABASEIXI-2013 - reset check boxes
		if ( product == null ) {
			getgeninfoCbox().setEnabled(false);
			getloaninfoCbox().setEnabled(false);
			getchargesCbox().setEnabled(false);
			getalltheaboveCbox().setEnabled(false);
			getdeathbenCbox().setEnabled(false);
			getlapseNFOCbox().setEnabled(false);
			getmodepremCbox().setEnabled(false);
			getguarcashvalueCbox().setEnabled(false);
			getcostofinsCbox().setEnabled(false);
			getguidelineCbox().setEnabled(false);
			getpayloadCbox().setEnabled(false);
			gettargetinfoCbox().setEnabled(false);
			getgeninfoCbox().setSelected(false);
			getdeathbenCbox().setSelected(false);
			getcostofinsCbox().setSelected(false);
			getloaninfoCbox().setSelected(false);
			getchargesCbox().setSelected(false);
			getguidelineCbox().setSelected(false);
			getmodepremCbox().setSelected(false);
			getlapseNFOCbox().setSelected(false);
			getpayloadCbox().setSelected(false);
			getguarcashvalueCbox().setSelected(false);
			gettargetinfoCbox().setSelected(false);
			getalltheaboveCbox().setSelected(false);
			return;
		}
		
		String prefix = product.substring(0, 1);
		String suffix = product.substring(1, 2);
		if (prefix.equals("A")) {
			if (suffix.equals("5")) {
				getgeninfoCbox().setEnabled(false);
				getloaninfoCbox().setEnabled(false);
				getchargesCbox().setEnabled(false);
				getalltheaboveCbox().setEnabled(false);
				getdeathbenCbox().setEnabled(false);
				getlapseNFOCbox().setEnabled(false);
				getmodepremCbox().setEnabled(false);
				getguarcashvalueCbox().setEnabled(false);
				getcostofinsCbox().setEnabled(false);
				getguidelineCbox().setEnabled(false);
				getpayloadCbox().setEnabled(false);
				gettargetinfoCbox().setEnabled(false);
				getgeninfoCbox().setSelected(false);
				getdeathbenCbox().setSelected(false);
				getcostofinsCbox().setSelected(false);
				getloaninfoCbox().setSelected(false);
				getchargesCbox().setSelected(false);
				getguidelineCbox().setSelected(false);
				getmodepremCbox().setSelected(false);
				getlapseNFOCbox().setSelected(false);
				getpayloadCbox().setSelected(false);
				getguarcashvalueCbox().setSelected(false);
				gettargetinfoCbox().setSelected(false);
				getalltheaboveCbox().setSelected(false);
			} else {
				getgeninfoCbox().setEnabled(true);
				getloaninfoCbox().setEnabled(true);
				getchargesCbox().setEnabled(true);
				getalltheaboveCbox().setEnabled(true);
				getdeathbenCbox().setEnabled(false);
				getlapseNFOCbox().setEnabled(false);
				getmodepremCbox().setEnabled(false);
				getguarcashvalueCbox().setEnabled(false);
				getcostofinsCbox().setEnabled(false);
				getguidelineCbox().setEnabled(false);
				getpayloadCbox().setEnabled(false);
				gettargetinfoCbox().setEnabled(false);
				getgeninfoCbox().setSelected(false);
				getdeathbenCbox().setSelected(false);
				getcostofinsCbox().setSelected(false);
				getloaninfoCbox().setSelected(false);
				getchargesCbox().setSelected(false);
				getguidelineCbox().setSelected(false);
				getmodepremCbox().setSelected(false);
				getlapseNFOCbox().setSelected(false);
				getpayloadCbox().setSelected(false);
				getguarcashvalueCbox().setSelected(false);
				gettargetinfoCbox().setSelected(false);
				getalltheaboveCbox().setSelected(false);
			}
		} else if (prefix.equals("T")) {
			getgeninfoCbox().setEnabled(true);
			getloaninfoCbox().setEnabled(true);
			getdeathbenCbox().setEnabled(true);
			getlapseNFOCbox().setEnabled(true);
			getmodepremCbox().setEnabled(true);
			getguarcashvalueCbox().setEnabled(true);
			getchargesCbox().setEnabled(true);
			getalltheaboveCbox().setEnabled(true);
			gettargetinfoCbox().setEnabled(false);
			getguidelineCbox().setEnabled(false);
			getpayloadCbox().setEnabled(false);
			getcostofinsCbox().setEnabled(false);
			getgeninfoCbox().setSelected(false);
			getdeathbenCbox().setSelected(false);
			getcostofinsCbox().setSelected(false);
			getloaninfoCbox().setSelected(false);
			getchargesCbox().setSelected(false);
			getguidelineCbox().setSelected(false);
			getmodepremCbox().setSelected(false);
			getlapseNFOCbox().setSelected(false);
			getpayloadCbox().setSelected(false);
			getguarcashvalueCbox().setSelected(false);
			gettargetinfoCbox().setSelected(false);
			getalltheaboveCbox().setSelected(false);
		} else if (prefix.equals("U")) {
			getgeninfoCbox().setEnabled(true);
			getcostofinsCbox().setEnabled(true);
			getguidelineCbox().setEnabled(true);
			getpayloadCbox().setEnabled(true);
			getloaninfoCbox().setEnabled(true);
			gettargetinfoCbox().setEnabled(true);
			getchargesCbox().setEnabled(true);
			getalltheaboveCbox().setEnabled(true);
			getdeathbenCbox().setEnabled(false);
			getlapseNFOCbox().setEnabled(false);
			getmodepremCbox().setEnabled(false);
			getguarcashvalueCbox().setEnabled(false);
			getgeninfoCbox().setSelected(false);
			getdeathbenCbox().setSelected(false);
			getcostofinsCbox().setSelected(false);
			getloaninfoCbox().setSelected(false);
			getchargesCbox().setSelected(false);
			getguidelineCbox().setSelected(false);
			getmodepremCbox().setSelected(false);
			getlapseNFOCbox().setSelected(false);
			getpayloadCbox().setSelected(false);
			getguarcashvalueCbox().setSelected(false);
			gettargetinfoCbox().setSelected(false);
			getalltheaboveCbox().setSelected(false);
		}
	}

} // end of class

