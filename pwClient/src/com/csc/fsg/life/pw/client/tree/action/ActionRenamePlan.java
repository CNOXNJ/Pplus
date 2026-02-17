/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Icon;
import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeModel;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.tree.ICscTree;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.CscInputDialog;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;
import com.csc.fsg.life.pw.common.transferobjects.PlanTO;

/* Modifications: T0103, ENH961, WMABASEIXI-3778 */

/**
 * Class ActionRenamePlan
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionRenamePlan extends AbstractAction {

	ProductWizardApplet _applet;

	CscTree _tree;

	ICscTree _itree;

	CscTreeNode _node;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionRenamePlan
	 * 
	 * @param text
	 * @param applet
	 * @param tree
	 * @param node
	 */

	public ActionRenamePlan(String text, ProductWizardApplet applet,
	        CscTree tree, CscTreeNode node) {

		super(text);
		init(applet, tree, node);
	}

	/**
	 * Constructor ActionRenamePlan
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 * @param tree
	 * @param node
	 */

	public ActionRenamePlan(String text, Icon icon, ProductWizardApplet applet,
	        CscTree tree, CscTreeNode node) {

		super(text, icon);
		init(applet, tree, node);
	}

	private void init(ProductWizardApplet applet, CscTree tree, CscTreeNode node) {

		_applet = applet;
		_tree = tree;
		_itree = tree.getCscTreeInterface();
		_node = node;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		_tree.renamePlan(_node);

		String newPlanName = null;
		// WMABASEIXI-3778 - add loop logic to retry on certain errors
		String prompt = "Please enter the new plan name:";
		String value = _node.getDisplay();
		while (true) {
			CscInputDialog dialog = new CscInputDialog(_applet,
			        prompt, "Rename Plan", false, 1,
			        30,15, value, false);
			newPlanName = dialog.show();
	
			_log.debug("Plan name " + newPlanName);
			/** SPR 4890-Show message if plan name is empty or same as old plan name*/
			
			if (newPlanName == null){
				return;
			}
			if (newPlanName.trim().length()==0){
				prompt = "Name cannot be zero length.  Please enter the new plan name:";
				value = "";
			} else if( _node.getDisplay().equals(newPlanName.trim())){
				prompt = "'" + newPlanName.trim() + "' is the current plan name.  Please enter a new plan name:";
				value = "";
			} else {
				break;
			}
		}
		
		HttpComm httpComm = _applet.getHttpComm();

		// refactor plan key.
		PlanTO plan = new PlanTO(_node.getPlanRow());
		String environment = _applet.getCurrentFrame().getEnvironmentElement().getEnvironmentSchema();
		plan.setEnvironment(environment);
		plan.setPlanName(newPlanName);
		/*
		String environment = _applet.getCurrentFrame().getEnvironmentElement().getEnvironmentSchema();
		String company = _node.getCompanyCode();
		String product = _node.getProduct();
		String planCode = _node.getPlanCode();
		String planType = _node.getPlanType();
		String lob = _node.getLOB();
		String issueState = _node.getIssueState();
		String effectiveDate = _node.getEffectiveDate();
		*/

		StringBuffer results = new StringBuffer();
		try {
			// refactor plan key.
			httpComm.addFormParameter(PlanTO.PLAN_STREAM_KEY, plan.toStream());
			/*
			httpComm.addFormParameter("ENVIRONMENT", environment);
			httpComm.addFormParameter("COMPANY", company);
			httpComm.addFormParameter("PRODUCT", product);
			httpComm.addFormParameter("PLAN", planCode);
			httpComm.addFormParameter("PLAN_TYPE", planType);
			httpComm.addFormParameter("LOB", lob);
			httpComm.addFormParameter("ISSUE_STATE", issueState);
			httpComm.addFormParameter("EFFECTIVE_DATE", effectiveDate);
			httpComm.addFormParameter("PLAN_NAME", newPlanName);
			*/
			httpComm.addFormParameter(Actions.ACTION, Actions.PlanNameAction);

			int rc = httpComm.postForm(results, false);

			if (rc != 200) {
				CscModalDialog.showError(httpComm.getMessage(),"Rename Plan");
			} else {
				_node.setDisplay(newPlanName.trim());
				((CscTreeModel) _tree.getModel()).nodeChanged(_node);
				CscModalDialog.showInfo(results.toString(),"Rename Plan");
			}

		} catch (Exception ex) {
			CscModalDialog.showError(ex.getMessage(),"Exception");
		}
	}

}
