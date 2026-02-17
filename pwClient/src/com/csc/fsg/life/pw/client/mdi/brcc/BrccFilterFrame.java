/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.mdi.brcc;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.beans.PropertyChangeEvent;
import java.beans.VetoableChangeListener;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.StringTokenizer;

import javax.swing.JComboBox;
import javax.swing.JInternalFrame;
import javax.swing.JScrollPane;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.DateValidation;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.client.util.ImageLoader;
import com.csc.fsg.life.pw.common.stream.MapStream;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.BrccConstants;
import com.csc.fsg.life.pw.common.util.Constants;
import com.csc.fsg.life.pw.common.util.NVPair;

/**
 * Class BrccFilterFrame
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/* Modifications: T0103, V-E190, V-E105, T0091, ENH961 */

public class BrccFilterFrame extends JInternalFrame implements
        VetoableChangeListener {

	private JScrollPane filterScrollPane = null;

	ICategoryInfo icategoryinfo;

	private HttpComm _httpComm;

	private static Log _log = PWClientLogManager.getLog();

	private ProductWizardApplet _parent;

	private BrccFilterPanel filterPanel;

	NVPair[] nvpListValues;

	NVPair[] nvp;

	BrccPanelEventHandler brccEHandler;

	private static SimpleDateFormat _format1;

	private static SimpleDateFormat _format2;

	private static SimpleDateFormat _format3;

	// private static SimpleDateFormat _format4;

	static {
		_format1 = new SimpleDateFormat("MM-dd-yyyy");
		_format2 = new SimpleDateFormat("MM/dd/yyyy");
		_format3 = new SimpleDateFormat("yyyyMMdd");
		// _format4 = new SimpleDateFormat("yyyy-MM-dd");

		_format1.setLenient(false);
		_format2.setLenient(false);
		_format3.setLenient(false);
		// _format4.setLenient(false);

	}

	/**
	 * Method vetoableChange
	 * 
	 * @param event
	 */

	public void vetoableChange(PropertyChangeEvent event) {
	}

	/**
	 * Constructor BrccFilterFrame
	 * 
	 * @param icategoryinfo
	 * @param parent
	 * @param httpComm
	 * @throws IOException
	 */

	public BrccFilterFrame(ICategoryInfo icategoryinfo,
	        ProductWizardApplet parent, HttpComm httpComm)  {

		super("", true, true, true, true);
		this.icategoryinfo = icategoryinfo;
		_parent = parent;
		_httpComm = httpComm;

		String tooltip = parseToolTip();

		nvpListValues = getDisplayValuesForList();

		/* Creating object of the subject class */
		brccEHandler = new BrccPanelEventHandler();
		filterPanel = new BrccFilterPanel(tooltip, nvpListValues, icategoryinfo);
		filterPanel.get_goButton().addActionListener(brccEHandler);
		filterPanel.getcmbSDuration().addActionListener(brccEHandler);
		filterPanel.getcmbStartAge().addActionListener(brccEHandler);
		filterPanel.getChkFaceAmt().addActionListener(brccEHandler);
		filterPanel.getcmbPEDMonth().addItemListener(brccEHandler);

		getFilterFrame();
		enableDisableFilterPanelComponents();

	}

	private void enableDisableFilterPanelComponents() {

		ArrayList<ArrayList<String>> mnemonicCBName = icategoryinfo.getMnemonicCBName();

		ArrayList<String> mnemonic = mnemonicCBName.get(0);

		disableAllFilterPanelComponents();

		for (int i = 0; i < mnemonic.size(); i++) {

			if (mnemonic.get(i).equals(BrccConstants.U_MLTY)) // 1
			{
				filterPanel.getlstSpecialClass().setEnabled(true);
				filterPanel.getlstPremiumClass().setEnabled(true);
				filterPanel.getlstSex().setEnabled(true);

				filterPanel.getcmbStartAge().setEnabled(true);
				filterPanel.getcmbEndAge().setEnabled(true);
				filterPanel.getcmbSDuration().setEnabled(true);
				filterPanel.getcmbEDuration().setEnabled(true);

				enableFilterPanelPEDate();
				filterPanel.getTextFaceAmt().setEnabled(true);
				filterPanel.getChkFaceAmt().setEnabled(true);
			} else // 2
			if (mnemonic.get(i).equals(BrccConstants.U_SURRDS)) {
				filterPanel.getlstSpecialClass().setEnabled(true);
				filterPanel.getlstPremiumClass().setEnabled(true);
				filterPanel.getlstTransactionCode().setEnabled(true);
				filterPanel.getlstPolicyType().setEnabled(true);
				filterPanel.getlstSex().setEnabled(true);

				// SPR 2416
				filterPanel.getcmbStartAge().setEnabled(true);
				filterPanel.getcmbEndAge().setEnabled(true);
				filterPanel.getcmbSDuration().setEnabled(true);
				filterPanel.getcmbSDurationMonths().setEnabled(true);
				filterPanel.getcmbEDuration().setEnabled(true);
				filterPanel.getcmbEDurationMonths().setEnabled(true);
				// SPR 2416

				enableFilterPanelPEDate();
				filterPanel.getTextFaceAmt().setEnabled(true);
				filterPanel.getChkFaceAmt().setEnabled(true);
			} else // 3
			if (mnemonic.get(i).equals(BrccConstants.A_SURRND)) {
				filterPanel.getlstTransactionCode().setEnabled(true);

				filterPanel.getcmbStartAge().setEnabled(true);
				filterPanel.getcmbEndAge().setEnabled(true);
				filterPanel.getcmbSDuration().setEnabled(true);
				filterPanel.getcmbEDuration().setEnabled(true);

				enableFilterPanelPEDate();
			} else // 4
			if (mnemonic.get(i).equals(BrccConstants.U_TGTS)) {
				filterPanel.getlstSpecialClass().setEnabled(true);
				filterPanel.getlstPremiumClass().setEnabled(true);
				filterPanel.getlstPolicyType().setEnabled(true);
				filterPanel.getlstSex().setEnabled(true);

				filterPanel.getcmbStartAge().setEnabled(true);
				filterPanel.getcmbEndAge().setEnabled(true);
				filterPanel.getcmbSDuration().setEnabled(true);
				filterPanel.getcmbEDuration().setEnabled(true);

				enableFilterPanelPEDate();
				filterPanel.getTextFaceAmt().setEnabled(true);
				filterPanel.getChkFaceAmt().setEnabled(true);
			} else // 5
			if (mnemonic.get(i).equals(BrccConstants.T_PRM)) {
				filterPanel.getlstSpecialClass().setEnabled(true);
				filterPanel.getlstPremiumClass().setEnabled(true);
				filterPanel.getlstSex().setEnabled(true);

				filterPanel.getcmbStartAge().setEnabled(true);
				filterPanel.getcmbEndAge().setEnabled(true);
				filterPanel.getcmbSDuration().setEnabled(true);
				filterPanel.getcmbEDuration().setEnabled(true);

				enableFilterPanelPEDate();
				filterPanel.getTextFaceAmt().setEnabled(true);
				filterPanel.getChkFaceAmt().setEnabled(true);
			} else // 6
			if (mnemonic.get(i).equals(BrccConstants.T_DVNDS)) {
				filterPanel.getlstSpecialClass().setEnabled(true);
				filterPanel.getlstPremiumClass().setEnabled(true);
				filterPanel.getlstTransactionCode().setEnabled(true);
				filterPanel.getlstSex().setEnabled(true);

				filterPanel.getcmbStartAge().setEnabled(true);
				filterPanel.getcmbEndAge().setEnabled(true);
				filterPanel.getcmbSDuration().setEnabled(true);
				filterPanel.getcmbEDuration().setEnabled(true);

				enableFilterPanelPEDate();

			} else // 7
			if (mnemonic.get(i).equals(BrccConstants.U_LOADS_RISK)) {
				filterPanel.getlstSpecialClass().setEnabled(true);
				filterPanel.getlstSex().setEnabled(true);

				filterPanel.getcmbStartAge().setEnabled(true);
				filterPanel.getcmbEndAge().setEnabled(true);
				filterPanel.getcmbSDuration().setEnabled(true);
				filterPanel.getcmbSDurationMonths().setEnabled(true);
				filterPanel.getcmbEDuration().setEnabled(true);
				filterPanel.getcmbEDurationMonths().setEnabled(true);

				enableFilterPanelPEDate();
				filterPanel.getTextFaceAmt().setEnabled(true);
				filterPanel.getChkFaceAmt().setEnabled(true);
			} else // 8
			if (mnemonic.get(i).equals(BrccConstants.U_LOADS_ANNY)) {
				filterPanel.getlstPremiumClass().setEnabled(true);

				filterPanel.getcmbStartAge().setEnabled(true);
				filterPanel.getcmbEndAge().setEnabled(true);
				filterPanel.getcmbSDuration().setEnabled(true);
				filterPanel.getcmbEDuration().setEnabled(true);

				enableFilterPanelPEDate();
				filterPanel.getTextFaceAmt().setEnabled(true);
				filterPanel.getChkFaceAmt().setEnabled(true);
			} else // 9
			if (mnemonic.get(i)
			        .equals(BrccConstants.U_LOADS_INCREASE)) {
				filterPanel.getcmbStartAge().setEnabled(true);
				filterPanel.getcmbEndAge().setEnabled(true);

				enableFilterPanelPEDate();
				filterPanel.getTextFaceAmt().setEnabled(true);
				filterPanel.getChkFaceAmt().setEnabled(true);
			} else // 10
			if (mnemonic.get(i).equals(BrccConstants.U_TG_TAMRA)) {
				filterPanel.getlstSpecialClass().setEnabled(true);
				filterPanel.getlstPremiumClass().setEnabled(true);
				filterPanel.getlstPolicyType().setEnabled(true);
				filterPanel.getlstSex().setEnabled(true);
				filterPanel.getlstCalcType().setEnabled(true);

				filterPanel.getcmbStartAge().setEnabled(true);
				filterPanel.getcmbEndAge().setEnabled(true);
				filterPanel.getcmbSDuration().setEnabled(true);
				filterPanel.getcmbSDurationMonths().setEnabled(true);
				filterPanel.getcmbEDuration().setEnabled(true);
				filterPanel.getcmbEDurationMonths().setEnabled(true);

				enableFilterPanelPEDate();
				filterPanel.getTextFaceAmt().setEnabled(true);
				filterPanel.getChkFaceAmt().setEnabled(true);
			} else // 11
			if (mnemonic.get(i).equals(BrccConstants.U_PG_TAMRA)
			        || mnemonic.get(i)
			                .equals(BrccConstants.U_PG_TAMRA_ADMIN_SALES)) {
				filterPanel.getlstSpecialClass().setEnabled(true);
				filterPanel.getlstPremiumClass().setEnabled(true);
				filterPanel.getlstTransactionCode().setEnabled(true);
				filterPanel.getlstPolicyType().setEnabled(true);
				filterPanel.getlstSex().setEnabled(true);
				filterPanel.getlstCalcType().setEnabled(true);

				filterPanel.getcmbStartAge().setEnabled(true);
				filterPanel.getcmbEndAge().setEnabled(true);
				filterPanel.getcmbSDuration().setEnabled(true);
				filterPanel.getcmbSDurationMonths().setEnabled(true);
				filterPanel.getcmbEDuration().setEnabled(true);
				filterPanel.getcmbEDurationMonths().setEnabled(true);

				enableFilterPanelPEDate();
				filterPanel.getTextFaceAmt().setEnabled(true);
				filterPanel.getChkFaceAmt().setEnabled(true);
			} else // 12
			if (mnemonic.get(i).equals(BrccConstants.T_CSH_VAL)) {
				filterPanel.getlstSpecialClass().setEnabled(true);
				filterPanel.getlstPremiumClass().setEnabled(true);
				filterPanel.getlstSex().setEnabled(true);

				filterPanel.getcmbStartAge().setEnabled(true);
				filterPanel.getcmbEndAge().setEnabled(true);
				filterPanel.getcmbSDuration().setEnabled(true);
				filterPanel.getcmbEDuration().setEnabled(true);

				enableFilterPanelPEDate();
				filterPanel.getTextFaceAmt().setEnabled(true);
				filterPanel.getChkFaceAmt().setEnabled(true);
			} else // 13
			if (mnemonic.get(i).equals(BrccConstants.U_LOADS)) {
				filterPanel.getlstSpecialClass().setEnabled(true);
				filterPanel.getlstPremiumClass().setEnabled(true);
				filterPanel.getlstSex().setEnabled(true);

				filterPanel.getcmbStartAge().setEnabled(true);
				filterPanel.getcmbEndAge().setEnabled(true);
				filterPanel.getcmbSDuration().setEnabled(true);
				filterPanel.getcmbSDurationMonths().setEnabled(true);
				filterPanel.getcmbEDuration().setEnabled(true);
				filterPanel.getcmbEDurationMonths().setEnabled(true);

				enableFilterPanelPEDate();
				filterPanel.getTextFaceAmt().setEnabled(true);
				filterPanel.getChkFaceAmt().setEnabled(true);
			}
		}
	}

	private void enableFilterPanelPEDate() {

		filterPanel.getcmbPEDDay().setEnabled(true);
		filterPanel.getcmbPEDMonth().setEnabled(true);
		filterPanel.getcmbPEDYear().setEnabled(true);
	}

	private void disableAllFilterPanelComponents() {

		filterPanel.getlstSpecialClass().setEnabled(false);
		filterPanel.getlstPremiumClass().setEnabled(false);
		filterPanel.getlstTransactionCode().setEnabled(false);
		filterPanel.getlstPolicyType().setEnabled(false);
		filterPanel.getlstSex().setEnabled(false);
		filterPanel.getlstCalcType().setEnabled(false);

		filterPanel.getcmbStartAge().setEnabled(false);
		filterPanel.getcmbEndAge().setEnabled(false);
		filterPanel.getcmbSDuration().setEnabled(false);
		filterPanel.getcmbSDurationMonths().setEnabled(false);
		filterPanel.getcmbEDuration().setEnabled(false);
		filterPanel.getcmbEDurationMonths().setEnabled(false);

		filterPanel.getcmbPEDDay().setEnabled(false);
		filterPanel.getcmbPEDMonth().setEnabled(false);
		filterPanel.getcmbPEDYear().setEnabled(false);

		filterPanel.getChkFaceAmt().setEnabled(false);
		filterPanel.getTextFaceAmt().setEnabled(false);
	}

	/**
	 * Method getFilterFrame
	 */

	public void getFilterFrame() {

		String title = "Business Rule Continuity Check: "
		        + parseTitle(getPlanInfo());
		setTitle(title);
		setFrameIcon(ImageLoader.getFrameIcon());
		getContentPane().add(getFilterComponents());
		pack();
		setVisible(true);
	}

	/**
	 * Method getFilterComponents
	 * 
	 * @return
	 */

	public JScrollPane getFilterComponents() {

		if (filterScrollPane == null) {
			try {
				filterScrollPane = new JScrollPane(
				        filterPanel.getFilterPanel(),
				        JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
				        JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
				filterScrollPane.setName("FilterScroll");
			} catch (java.lang.Throwable exception) {
				_log.error(exception.getMessage(), exception);
			}
		}
		return filterScrollPane;
	}

	/**
	 * Method getPlanInfo
	 * 
	 * @return
	 */

	public NVPair[] getPlanInfo() {
		return icategoryinfo.getPlanInfo();
	}

	/**
	 * Method parseTitle
	 * 
	 * @param nvpair
	 * @return
	 */

	public String parseTitle(NVPair[] nvpair) {
		// refactor plan key.
		String planCriteriaStream = nvpair[0].getValue();
//		String planKey = new PlanCriteriaTO(new MapStream(planCriteriaStream)).getPlanKey("|");
		StringBuffer sb = new StringBuffer(80);
		PlanCriteriaTO planCriteria = new PlanCriteriaTO(new MapStream(planCriteriaStream));
		if ( planCriteria.getCompanyCode().length() > 0 )
			sb.append(planCriteria.getCompanyCode()).append(", ");
		if ( planCriteria.getProductCode().length() > 0 )
			sb.append(planCriteria.getProductCode()).append(", ");
		if ( planCriteria.getPlanCode().length() > 0 )
			sb.append(planCriteria.getPlanCode()).append(", ");
		if ( planCriteria.getIssueState().length() > 0 )
			sb.append(planCriteria.getIssueState()).append(", ");
		if ( planCriteria.getLineOfBusiness().length() > 0 )
			sb.append(planCriteria.getLineOfBusiness()).append(", ");
		if ( planCriteria.getEffectiveDate().length() > 0 )
			sb.append(planCriteria.getEffectiveDate()).append(", ");
		if ( planCriteria.getPlanType().length() > 0 )
			sb.append(planCriteria.getPlanType());

		int index = sb.lastIndexOf(",");
		if (index!=-1){
			sb = sb.deleteCharAt(index);
			int index2 = sb.lastIndexOf(" ");
			if (index2!=-1)
				sb = sb.deleteCharAt(index2);
		}
		String environment = "";
		if( planCriteria.getEnvironment()!=null && planCriteria.getEnvironment().length() > 0)
			environment = planCriteria.getEnvironment().trim() + " ";
		return environment + "[" + sb.toString() + "]";
		
//		return "[" + planKey + "]";

		/*
		String parseString = "";
		for (int i = 0; i < nvpair.length; i++) {
			if (i == 0) {
				parseString += nvpair[i].getValue() + "[";
			} else {
				parseString += nvpair[i].getValue() + ",";
			}
		}
		return parseString.substring(0, (parseString.length() - 1)) + "]";
		*/
	}

	/**
	 * Method parseToolTip
	 * 
	 * @return
	 */

	public String parseToolTip() {

		String category = icategoryinfo.getSelectedCategory();
		String[] filters = icategoryinfo.getSelectedFilterNames();
		String toolTip = "<html><font size='-1' ><table border='0'  CELLPADDING=0 CELLSPACING=0>";

		toolTip += "<tr><th>" + category + "</th></tr>";
		for (String filter : filters) {
			toolTip += "<TR><TD>" + filter + "</TD></TR>";
		}
		toolTip += "</font></table></html>";
		return toolTip;
	}

	private NVPair[] parseData(StringBuffer sb)  {

		ArrayList<NVPair> al = new ArrayList<NVPair>();
		NVPair[] nvp = null;

		try {
			StringTokenizer st = new StringTokenizer(sb.toString(),
			        Constants.SPIPE);
			int j = 1;
			int tokens = st.countTokens();

			while (j < tokens) {
				StringTokenizer st1 = new StringTokenizer(st.nextToken(),
				        Constants.STAB);
				String ddlname = "";

				if (st1.hasMoreElements()) {
					ddlname = (String) st1.nextElement();
				}

				while (st1.hasMoreElements()) {
					String nvString = (String) st1.nextElement();

					nvString = nvString.replace('~', '-');
					al.add(new NVPair(ddlname, nvString));
				}
				j++;
			}
			nvp = new NVPair[al.size()];
			for (int i = 0; i < al.size(); i++) {
				nvp[i] = al.get(i);
			}
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
		} 

		return nvp;
	}

	private NVPair[] getDisplayValuesForList() {

		StringBuffer sb = new StringBuffer(4096);

		try {

			nvp = getPlanInfo();
			// refactor plan key.
			_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, nvp[0].getValue());
			/*
			_httpComm.addFormParameter("environment", nvp[0].getValue());
			_httpComm.addFormParameter("company", nvp[1].getValue());
			_httpComm.addFormParameter("product", nvp[2].getValue());
			_httpComm.addFormParameter("plan_code", nvp[3].getValue());
			_httpComm.addFormParameter("lob", nvp[4].getValue());
			_httpComm.addFormParameter("issue_state", nvp[5].getValue());
			_httpComm.addFormParameter("eff_date", nvp[6].getValue());
			*/
			_httpComm.addFormParameter("OPERATION", BrccConstants.AVLOAD);
			_httpComm.addFormParameter(BrccConstants.SPL_CLASS,
			        BrccConstants.SPL_CLASS);
			_httpComm.addFormParameter(BrccConstants.PRM_CLASS,
			        BrccConstants.PRM_CLASS);
			_httpComm.addFormParameter(BrccConstants.TRX_CODE,
			        BrccConstants.TRX_CODE);
			_httpComm.addFormParameter(BrccConstants.POL_TYPE,
			        BrccConstants.POL_TYPE);
			_httpComm.addFormParameter(BrccConstants.SEX, BrccConstants.SEX);
			_httpComm.addFormParameter(BrccConstants.CALC_TYPE,
			        BrccConstants.CALC_TYPE);
			_httpComm.addFormParameter(com.csc.fsg.life.pw.common.util.Constants.INC_RES, "true");
  			_httpComm.addFormParameter(Actions.ACTION, Actions.BrccAction);
			int rc = _httpComm.postForm(sb, false);

			if (rc == 200) {
				nvpListValues = parseData(sb);
			}
			// rpy
			else{
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
			}
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			nvpListValues = null;
			CscModalDialog.showError( "Error getting DDL values", "Communication Error");
		}

		return nvpListValues;

	}

	private void loadReqParameterValues() {

		try {
			if (filterPanel.getPolEffDate().equals("")) {
				CscModalDialog.showError("Policy Effective Date cannot be blank",
				        "Input Validation Date");
			} else if ((filterPanel.getChkFaceAmt().isEnabled())
			        && (!filterPanel.getChkFaceAmt().isSelected() && (isPolFaceAmtValid(filterPanel
			                .getTextFaceAmt().getText()) == false))) {
				CscModalDialog.showError("Invalid Policy Face Amount",
				        "Input Validation Amount");
			} else if ((filterPanel.getChkFaceAmt().isEnabled())
			        && (!filterPanel.getChkFaceAmt().isSelected() && ((filterPanel
			                .getTextFaceAmt().getText() == "") || (filterPanel
			                .getTextFaceAmt().getText() == null)))) {
				CscModalDialog.showError("Invalid Policy Face Amount",
						"Input Validation Amount");
			}
			// SPR 2419
			else // SPR 2443
			if ((filterPanel.getTextFaceAmt().isEnabled() && !filterPanel
			        .getChkFaceAmt().isSelected())
			        && (filterPanel.getTextFaceAmt().getText().indexOf(".") > -1)
			        && (filterPanel.getTextFaceAmt().getText()
			                .substring(
			                        0,
			                        filterPanel.getTextFaceAmt().getText()
			                                .indexOf(".")).length() > 9)) {
				CscModalDialog.showError("Face Amount Invalid. \n Hint: Valid Face Amount : 999999999.99",
				                "Input Validation");
			} else if ((filterPanel.getTextFaceAmt().isEnabled() && !filterPanel
			        .getChkFaceAmt().isSelected())
			        && (filterPanel.getTextFaceAmt().getText().indexOf(".") > -1)
			        && (filterPanel.getTextFaceAmt().getText()
			                .substring(filterPanel.getTextFaceAmt().getText()
			                        .indexOf(".") + 1)).length() > 2) {
				CscModalDialog.showError( "Face Amount cannot have more than 2 decimal places",
				        "Input Validation");
			} else if ((filterPanel.getTextFaceAmt().isEnabled() && !filterPanel
			        .getChkFaceAmt().isSelected())
			        && (filterPanel.getTextFaceAmt().getText().length() > 9)
			        && (filterPanel.getTextFaceAmt().getText().indexOf(".") == -1)) {
				CscModalDialog.showError( "Face Amount cannot be more than 9 digits",
				        "Input Validation");
			}
			// SPR 2443
			else if (filterPanel.getlstPremiumClass().isEnabled()
			        && (filterPanel.getlstPremiumClass().getSelectedIndex() == -1)) {
				CscModalDialog.showError("Premium Class is required", "Input Validation");
			} else if (filterPanel.getlstTransactionCode().isEnabled()
			        && (filterPanel.getlstTransactionCode().getSelectedIndex() == -1)) {
				CscModalDialog.showError( "Transaction Code is required", "Input Validation");
			} else if (filterPanel.getlstPolicyType().isEnabled()
			        && (filterPanel.getlstPolicyType().getSelectedIndex() == -1)) {
				CscModalDialog.showError( "Policy Type is required", "Input Validation");
			} else if (filterPanel.getlstSex().isEnabled()
			        && (filterPanel.getlstSex().getSelectedIndex() == -1)) {
				CscModalDialog.showError("Sex Code is required","Input Validation");
			} else if (filterPanel.getlstCalcType().isEnabled()
			        && (filterPanel.getlstCalcType().getSelectedIndex() == -1)) {
				CscModalDialog.showError("Calculation Type is required", "Input Validation");
			}
			// SPR 2419
			else {
				_parent.sendBrowserRequest(getURLObject(_parent.getServerUrl(), HttpComm.urlSuffix, getParameters()), "BRCC");
			}
		} catch (Exception e) {
			_log.error(e.getMessage(), e);
			CscModalDialog.showError("Error while writing report", "Communication Error");
		}
	}

	private String getString(Object[] obj) {

		StringBuffer sBTemp = new StringBuffer();

		if ((obj != null) && (obj.length > 0)) {
			for (int l = 0; l < obj.length; l++) {
				StringTokenizer st = new StringTokenizer((String) obj[l], "-");

				for (int i = 0; i < st.countTokens(); i++) {
					sBTemp.append((String) st.nextElement());
					i = st.countTokens();
				}

				if (l < (obj.length - 1)) {
					sBTemp.append('\t');
				}

			}
		}
		return sBTemp.toString();
	}

	/**
	 * Class BrccPanelEventHandler
	 * 
	 * @author CSC-FSG,E.Hartford
	 * @version PW 2.0 , 09-24-2002
	 */

	class BrccPanelEventHandler implements ActionListener, ItemListener {

		public void itemStateChanged(ItemEvent ie) {

			Object obj = ie.getSource();

			if (ie.getSource() == filterPanel.getcmbPEDMonth()) {
				if (ie.getStateChange() == ItemEvent.SELECTED) {
					int temp = Integer.parseInt((String) ((JComboBox) obj)
					        .getSelectedItem());

					filterPanel.getcmbPEDDay().removeAllItems();
					DateValidation dv = new DateValidation();

					for (int i = 1; i <= dv.getDays(temp); i++) {
						if (i < 10) {
							filterPanel.getcmbPEDDay().addItem("0" + i);
						} else {
							filterPanel.getcmbPEDDay().addItem("" + i);
						}
					}
				}
			}
		}

		public void actionPerformed(ActionEvent e) {

			if (e.getSource() == filterPanel.getcmbStartAge()) {
				filterPanel.getcmbEndAge().removeAllItems();
				if (!filterPanel.getcmbStartAge().getSelectedItem().toString()
				        .equals("999")) {
					int i = Integer.parseInt(filterPanel.getcmbStartAge()
					        .getSelectedItem().toString());

					for (; i < 132; i++) {
						filterPanel.getcmbEndAge().addItem(
						        String.valueOf(i));
					}
					filterPanel.getcmbEndAge().addItem("999");

				} else {
					filterPanel.getcmbEndAge().addItem("999");
				}

			}
			if (e.getSource() == filterPanel.getcmbSDuration()) {
				filterPanel.getcmbEDuration().removeAllItems();
				if (!filterPanel.getcmbSDuration().getSelectedItem().toString()
				        .equals("999")) {
					int i = Integer.parseInt(filterPanel.getcmbSDuration()
					        .getSelectedItem().toString());

					for (; i < 132; i++) {
						filterPanel.getcmbEDuration().addItem(
						        String.valueOf(i));
					}
					filterPanel.getcmbEDuration().addItem("999");

				} else {
					filterPanel.getcmbEDuration().addItem("999");
				}
			}

			if (e.getSource() == filterPanel.getChkFaceAmt()) {
				if (filterPanel.getTextFaceAmt().isEnabled()) {
					filterPanel.getTextFaceAmt().setText("");
					filterPanel.getTextFaceAmt().setEnabled(false);
				} else {
					filterPanel.getTextFaceAmt().setEnabled(true);
				}

			}

			if (e.getSource() == filterPanel.get_goButton()) {
				loadReqParameterValues();
			}

		}

	}

	/**
	 * Method isPolFaceAmtValid
	 * 
	 * @param amt
	 * @return
	 */

	public boolean isPolFaceAmtValid(String amt) {

		char checkChar;
		boolean isValid = true;

		amt = amt.trim();

		if (amt.equals("")) {
			return false;
		} else if (amt.length() > 0) {
			for (int i = 0; (i < amt.length()) && isValid; i++) {
				checkChar = amt.charAt(i);
				if (!Character.isDigit(checkChar) && (checkChar != '.')) {
					isValid = false;
				}
			} // end for
		}
		return isValid;
	} // end isPolFaceAmtValid

	private URL getURLObject(String serverURL, String urlSuffix, NVPair[] parms)
	        throws MalformedURLException, UnsupportedEncodingException {

		StringBuffer sb = new StringBuffer().append(serverURL)
		        .append(urlSuffix);
		String completeURL = addFormParms(sb, parms);
		URL urlObject = new URL(completeURL);

		_log.debug("urlObject.toString " + urlObject.toString());

		return urlObject;
	}

	private String addFormParms(StringBuffer sb, NVPair[] parms)
	        throws UnsupportedEncodingException {

		sb.append("?");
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
		return sb.toString();
	}

	private NVPair[] getParameters() {

		ArrayList<NVPair> al = new ArrayList<NVPair>();
		NVPair totalnvp[] = null;
		// refactor plan key.
	   	al.add(new NVPair(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, nvp[0].getValue()));
	   	/*
		al.add(new NVPair("environment", nvp[0].getValue()));
		al.add(new NVPair("company", nvp[1].getValue()));
		al.add(new NVPair("product", nvp[2].getValue()));
		al.add(new NVPair("plan_code", nvp[3].getValue()));
		al.add(new NVPair("lob", nvp[4].getValue()));
		al.add(new NVPair("issue_state", nvp[5].getValue()));
		al.add(new NVPair("eff_date", nvp[6].getValue()));
		*/
		al.add(new NVPair("OPERATION", BrccConstants.BRCCPROCESS));
		al.add(new NVPair(BrccConstants.SPL_CLASS, getString(filterPanel
		        .getlstSpecialClass().getSelectedValues())));
		al.add(new NVPair(BrccConstants.PRM_CLASS, getString(filterPanel
		        .getlstPremiumClass().getSelectedValues())));
		al.add(new NVPair(BrccConstants.TRX_CODE, getString(filterPanel
		        .getlstTransactionCode().getSelectedValues())));
		al.add(new NVPair(BrccConstants.POL_TYPE, getString(filterPanel
		        .getlstPolicyType().getSelectedValues())));
		al.add(new NVPair(BrccConstants.SEX, getString(filterPanel.getlstSex()
		        .getSelectedValues())));
		al.add(new NVPair(BrccConstants.CALC_TYPE, getString(filterPanel
		        .getlstCalcType().getSelectedValues())));
		al.add(new NVPair("polEffDate", filterPanel.getPolEffDate()));

		if (filterPanel.getChkFaceAmt().isSelected()) {
			al.add(new NVPair("polFaceAmt", "***HV"));
		} else {
			al.add(new NVPair("polFaceAmt", filterPanel.getTextFaceAmt()
			        .getText()));
		}
		al.add(new NVPair("start_age", filterPanel.getcmbStartAge()
		        .getSelectedItem().toString()));
		al.add(new NVPair("end_age", filterPanel.getcmbEndAge()
		        .getSelectedItem().toString()));
		al.add(new NVPair("start_duration", filterPanel.getcmbSDuration()
		        .getSelectedItem().toString()));
		al.add(new NVPair("start_dur_month", filterPanel
		        .getcmbSDurationMonths().getSelectedItem().toString()));
		al.add(new NVPair("end_duration", filterPanel.getcmbEDuration()
		        .getSelectedItem().toString()));
		al.add(new NVPair("end_dur_month", filterPanel.getcmbEDurationMonths()
		        .getSelectedItem().toString()));

		// al.add( new
		// NVPair("selected_filters",getString(icategoryinfo.getSelectedFilters())));
		// al.add( new
		// NVPair("checkbox_selected",getString(icategoryinfo.getCheckboxSelected())));

		ArrayList<ArrayList<String>> mnemonicAl = icategoryinfo.getMnemonicCBName();

		al.add(new NVPair("selected_filters",
		        getValuesFromAL(mnemonicAl.get(0))));

		al.add(new NVPair("checkbox_selected",
		        getValuesFromAL(mnemonicAl.get(1))));

		al.add(new NVPair(Actions.ACTION, Actions.BrccAction));
		al.add(new NVPair("INC_RES", "true"));
		totalnvp = new NVPair[al.size()];

		for (int i = 0; i < al.size(); i++) {
			totalnvp[i] = al.get(i);
		}

		return totalnvp;
	}

	/**
	 * Method getValuesFromAL
	 * 
	 * @param al
	 * @return
	 */

	public String getValuesFromAL(java.util.ArrayList<String> al) {

		String key = "";

		for (int i = 0; i < al.size(); i++) {
			key += al.get(i).toString() + Constants.STAB;
		}

		if (key.length() > 0) {
			key = key.substring(0, key.length() - 1);
		}

		return key;
	}

	// private String convertDate(String s) {
	//		
	// String dateString = null;
	//		
	// try {
	// Date date = parseDate(s);
	// java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat(
	// "yyyy-MM-dd");
	//			
	// dateString = formatter.format(date);
	// } catch (Exception e) {
	// e.printStackTrace();
	// }
	// return dateString;
	// }

}
