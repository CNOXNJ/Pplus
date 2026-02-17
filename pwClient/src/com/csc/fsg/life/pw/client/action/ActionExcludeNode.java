/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Icon;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeModel;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;

/**
 * Class ActionExcludeNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
/* Modifications: ENH961 */

public class ActionExcludeNode extends AbstractAction {

	private ProductWizardApplet _applet;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionExcludeNode
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionExcludeNode(String text, ProductWizardApplet applet) {

		super(text);
		setEnabled(true);
		_applet = applet;
	}

	/**
	 * Constructor ActionExcludeNode
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionExcludeNode(String text, Icon icon, ProductWizardApplet applet) {

		super(text, icon);
		setEnabled(false);
		_applet = applet;
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	public void actionPerformed(ActionEvent e) {

		StringBuffer indices = new StringBuffer();
		EnvironmentFrame ef = _applet.getCurrentFrame();
		String filterType = ef.getFilterType();
		String sourceSchema = ef.getEnvironmentElement().getSchema();
		String targetSchema = ef.getPromotionTarget();

		CscTree tree = ef.getTree();

		try {
			// SPR 9
			int chosenOption = CscModalDialog.askYesNo("Do you want to exclude the selected node from the package?", "Exclude Node", CscModalDialog.QUESTION_MESSAGE);
			if (chosenOption == CscModalDialog.OPTION_YES) {
				if (tree != null) {
					Object path[] = tree.getSelectionPath().getPath();
					HttpComm httpComm = _applet.getHttpComm();
					CscTreeNode node = (CscTreeNode) tree
					        .getLastSelectedPathComponent();
					String tableId = null;

					// carl - rules for excluding nodes should be the same as
					// deleting nodes
					if ((node.getLevel() == 2) || (node.getLevel() == 3)
					        || (node.isCommonTable()) || (node.getLevel() == 4)) {
						// continue;
					} else {
 						String msg = "Exclude is only allowed at project, company and product levels\nfor plan-oriented tables.";
						if (ClientConfig.getInstance().isCompDesigner())
							msg = "Exclude is only allowed at project and company levels";
						CscModalDialog.showError(msg, "Error");
						return;
					}

					if (node.isAnyTable()) {
						tableId = (node.getTableId()).trim();
						if (!(tableId.equals("000") || tableId.equals("00X"))) {
							httpComm.addFormParameter("Table", node
							        .getTableId());
						} else {
							CscModalDialog.showError("Exclude not allowed on T000X/T000XA", "Error");
							return;
						}
					}

					if (node.isTableSubset()) {
						tableId = (node.getTableId()).trim();
						if (!(tableId.equals("000") || tableId.equals("00X"))) {
							httpComm.addFormParameter("Subset", node
							        .getTableSubset());
							httpComm.addFormParameter("Table", node
							        .getTableId());
						} else {
							CscModalDialog.showError("Exclude not allowed on T000X/T000XA", "Error");
							return;
						}
					}
					if ((path != null) && (path.length > 0)) {
						if (path.length > 2) {
							for (int i = 0; i < path.length; i++) {
								if (i == 0) {
									indices.append("" + path[i]);
								} else {
									indices.append("\t" + path[i]);
								}
							}

							if ((targetSchema != null)
							        && filterType.equalsIgnoreCase("Promotion")) {
								httpComm.addFormParameter("TargetEnv",
								        targetSchema);
							}

							httpComm.addFormParameter("Environment",
							        sourceSchema);
							httpComm.addFormParameter("FilterType", filterType);

							httpComm.addFormParameter("RowIndex", indices
							        .toString());
							httpComm.addFormParameter("ROWFLAG", "TREE");
							httpComm.addFormParameter("OPERATION", "EXCLUDE");
							StringBuffer resultMsg = new StringBuffer();
							httpComm.addFormParameter(Actions.ACTION,
							        Actions.ExcludeAction);
							int rc = httpComm.postForm(resultMsg, false);

							String resultMsgStr = resultMsg.toString();

							if (rc == 200) {
								CscTreeModel model = (CscTreeModel) tree
								        .getModel();
								model.removeNodeFromParent(node);
								CscModalDialog.showInfo(resultMsgStr, "Exclude Node");
								ef.cleanupTable();		//remove table view from right						
							} else {
								CscModalDialog.showError(httpComm.getMessage(), "Exclude Node Error");
							}
						} else {
							CscModalDialog.showError("Package can not be excluded ", "Exclude Node Error");
						}
					}
				}
			}
		} catch (Exception ex) {
			CscModalDialog.showError(ex.getMessage(), "Error Message");
			_log.error(ex.getMessage(), ex);
		}
	}
}
