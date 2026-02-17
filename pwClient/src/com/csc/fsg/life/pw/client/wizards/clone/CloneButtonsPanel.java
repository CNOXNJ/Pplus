/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.wizards.clone;

/* Modifications: ENH761 */
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JPanel;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.layout.PanelBuilderFactory;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.client.util.TaskFrame;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;

/* Modifications: T0103, T0091, ENH961 */

/**
 * This panel is used to navigate the screens for clone a plan or clone a rider
 */

public class CloneButtonsPanel implements ActionListener {

	/** used to go to the next screen */

	private JButton _next = null;

	/** used to reset the screen */

	private JButton _reset = null;

	private JPanel _buttonPanel = null;

	/** used to go to the previous screen */

	private JButton _back = null;

	/** used to finish the process */

	private JButton _finish = null;

	/** used to cancel the process */

	private JButton _cancel = null;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor CloneButtonsPanel
	 */

	public CloneButtonsPanel() {

		super();
		initialize();
	}

	public JButton getBackBtn() {

		if (_back == null) {
			try {
				_back = new JButton("Back");
				_back.setEnabled(false);
				_back.addActionListener(this);
			} catch (Throwable th) {
				printExceptionTrace(th);
			}
		}
		return _back;
	}

	/**
	 * @return JButton
	 */

	public JButton getFinishBtn() {

		if (_finish == null) {
			try {
				_finish = new JButton("Finish");
				_finish.setEnabled(false);
				_finish.addActionListener(this);
			} catch (Throwable th) {
				printExceptionTrace(th);
			}
		}
		return _finish;
	}
	
	/**
	 * @return JButton
	 */
	
	private JButton getCancelBtn() {
		if (_cancel == null) {
			try {
				_cancel = new JButton("Cancel");
				_cancel.setEnabled(true);
				_cancel.setActionCommand("Cancel");
				_cancel.addActionListener(this);
			} catch (java.lang.Throwable _cancel) {
				handleException(_cancel);
			}
		}
		return _cancel;
	}

	/**
	 * @return JButton
	 */

	public JButton getNextBtn() {

		if (_next == null) {
			try {
				_next = new JButton("Next");
				_next.setEnabled(false);
				_next.addActionListener(this);
			} catch (Throwable th) {
				printExceptionTrace(th);
			}
		}
		return _next;
	}

	/**
	 * @return JButton
	 */

	public JButton getResetBtn() {

		if (_reset == null) {
			try {
				_reset = new JButton("Reset");
				_reset.setEnabled(true);
				_reset.addActionListener(this);
			} catch (Throwable th) {
				printExceptionTrace(th);
			}
		}
		return _reset;
	}

	private void initialize() {

		try {
			get_buttonPanel();

		} catch (Throwable th) {
			printExceptionTrace(th);
		}
	}

	protected JPanel get_buttonPanel() {
		if (_buttonPanel == null) {
			Map<String, Object> compMap = new HashMap<String, Object>();

			compMap.put("resetButton", getResetBtn());
			compMap.put("backButton", getBackBtn());
			compMap.put("nextButton", getNextBtn());
			compMap.put("cancelButton", getCancelBtn());
			compMap.put("finishButton", getFinishBtn());

			_buttonPanel = PanelBuilderFactory.createPanel(getClass()
			        .getResource("ResetNextBackFinish.pls.txt"), compMap);
		}
		return _buttonPanel;
	}

	/**
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {
	}

	/**
	 * @param t
	 */

	protected void printExceptionTrace(Throwable t) {
		_log.error(t.getMessage(), t);
	}

	/**
	 * @param editFlags
	 * @return
	 */

	protected String getEdits(Hashtable<String, Boolean> editFlags) {

		StringBuffer sb = new StringBuffer();
		boolean flag = false;
		Enumeration<String> e = editFlags.keys();
		String key;

		while (e.hasMoreElements()) {
			key = e.nextElement();
			flag = editFlags.get(key).booleanValue();
			if (!flag) {
				sb.append("No options were selected under the ").append(key)
				        .append(" Section").append("\n");
			}
		}
		return sb.toString();
	}

	/**
	 * @param _applet
	 * @param clone
	 * @param tableNames
	 * @exception Exception
	 */

	protected void save(ProductWizardApplet _applet, CloneCommonScr clone,
	        String tableNames) throws Exception {

		StringBuffer sb = new StringBuffer();
		HttpComm _httpComm = _applet.getHttpComm();

		// refactor plan key.
		_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, clone.getPlanCriteria().toStream());
		_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_NEW_STREAM_KEY, clone.getPlanCriteriaNew().toStream());
		/*
		_httpComm.addFormParameter("environment", clone.getPlanCriteria().getEnvironment());
		_httpComm.addFormParameter("OLD_COMPANY", clone.getPlanCriteria().getCompanyCode());
		_httpComm.addFormParameter("OLD_PRODUCT", clone.getPlanCriteria().getProductCode());
		_httpComm.addFormParameter("OLD_PLAN", clone.getPlanCriteria().getPlanCode());
		_httpComm.addFormParameter("OLD_ISSUE_STATE", clone.getPlanCriteria().getIssueState());
		_httpComm.addFormParameter("OLD_LOB", clone.getPlanCriteria().getLineOfBusiness());
		_httpComm.addFormParameter("OLD_EFFDATE", clone.getPlanCriteria().getEffectiveDate());
		_httpComm.addFormParameter("NEW_ENVIRONMENT",clone.getPlanCriteriaNew().getEnvironment());
		_httpComm.addFormParameter("COMPANY_CODE", clone.getPlanCriteriaNew().getCompanyCode());
		_httpComm.addFormParameter("PRODUCT_PREFIX",clone.getPlanCriteriaNew().getProductPrefix());
		_httpComm.addFormParameter("PRODUCT_SUFFIX",clone.getPlanCriteriaNew().getProductSuffix());
		_httpComm.addFormParameter("PLAN_CODE", clone.getPlanCriteriaNew().getPlanCode());
		_httpComm.addFormParameter("ISSUE_STATE",clone.getPlanCriteriaNew().getIssueState());
		_httpComm.addFormParameter("LINE_OF_BUSINESS",clone.getPlanCriteriaNew().getLineOfBusiness());
		_httpComm.addFormParameter("EFFECTIVE_DATE",clone.getPlanCriteriaNew().getEffectiveDate());
		_httpComm.addFormParameter("PROJECT_NAME", clone.getPlanCriteriaNew().getProject());
		_httpComm.addFormParameter("PLAN_TYPE", clone.getPlanCriteriaNew().getPlanType());
		_httpComm.addFormParameter("USER_ID", _applet.getUserId());
		*/
		_httpComm.addFormParameter("TYPE", "SAVE");
		_httpComm.addFormParameter("PROJECT_NAME", clone.getNewProject());

		_httpComm.addFormParameter("SUBSET", clone.getNewTableSubset());
		_httpComm.addFormParameter("USER_ID", _applet.getUserId());
		_httpComm.addFormParameter("PLAN_NAME", clone.getPlanName());
		_httpComm.addFormParameter("NEW_SUBSETS", clone.isNewSubset());
		if (tableNames != null) {
			_httpComm.addFormParameter("CHANGED_TABLES", tableNames);
		}
		_httpComm.addFormParameter(Actions.ACTION, Actions.ClonePlanAction);
		// ENH961 - use TaskFrame
		//int rc = _httpComm.postForm(sb, false);

		TaskFrame dlg = new TaskFrame(_applet, "Clone Plan", _httpComm);
		dlg.setVisible(true);
	}

	/**
	 * @param _applet
	 * @param _clone
	 * @return
	 */

	protected boolean doesPlanExist(ProductWizardApplet _applet,
	        CloneCommonScr _clone) {

		boolean status = true;

		// _clonePlan = _firstScreen.getClonePlan();
		StringBuffer sb = new StringBuffer();

		PlanCriteriaTO planCriteria = _clone.getPlanCriteriaNew();
		planCriteria.setEffectiveDate(_clone.getNewEffDate());
		try {
			HttpComm _httpComm = _applet.getHttpComm();
			_httpComm.addFormParameter(PlanCriteriaTO.PLAN_CRITERIA_STREAM_KEY, planCriteria.toStream());
			/*
			_httpComm.addFormParameter("environment",_clone.getNewEnvironment());
			_httpComm.addFormParameter("company", _clone.getNewCompany());
			_httpComm.addFormParameter("product", _clone.getProductPrefix()
			        .trim()
			        + _clone.getProductSuffix().trim());
			_httpComm.addFormParameter("plan_code", _clone.getNewPlnCode()
			        .trim());
			_httpComm.addFormParameter("issue_state", _clone.getNewIssueState()
			        .trim());
			_httpComm.addFormParameter("lob", _clone.getNewLob().trim());
			_httpComm
			        .addFormParameter("effDate", _clone.getNewEffDate().trim());
			_httpComm.addFormParameter("planType", _clone.planType);
			*/
			_httpComm.addFormParameter(Actions.ACTION, Actions.CloneAction);
			int rc = _httpComm.postForm(sb, false);
			int value = Integer.parseInt(sb.toString().trim());

			if (rc == 200) {
				if (value != 0) {
					status = false;
				}

			}
			// rpy
			else {
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Action Error");
			}
		} catch (Exception e) {
			CscModalDialog.showError("Exception while checking the Existance of the New plan:\n"
			                + e.getMessage(), "Clone Wizard");
			_log.error(e.getMessage(), e);
			status = false;
		}
		return status;
	}

	protected void handleException(java.lang.Throwable exception) {
		_log.error(exception.getMessage(), exception);
	}

}
