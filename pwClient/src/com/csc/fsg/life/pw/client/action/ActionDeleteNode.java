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

import com.csc.fsg.life.pw.client.PWClientLogManager;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeModel;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;

/* Modifications: T0103, ENH961, WMABASEIXI-2525 */

/**
 * Class ActionDeleteNode
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionDeleteNode extends AbstractAction {

	private ProductWizardApplet _applet;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionDeleteNode
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionDeleteNode(String text, ProductWizardApplet applet) {

		super(text);
		setEnabled(true);
		_applet = applet;
	}

	/**
	 * Constructor ActionDeleteNode
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionDeleteNode(String text, Icon icon, ProductWizardApplet applet) {

		super(text, icon);
		setEnabled(true);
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
		String sourceSchema = ef.getEnvironmentElement().getSchema();
		String targetSchema = ef.getPromotionTarget();
		String filterType = ef.getFilterType();
		CscTree tree = ef.getTree();

		int chosenOption = CscModalDialog.askYesNo("Do you want to delete the selected node?",
				 "Delete Node", CscModalDialog.QUESTION_MESSAGE);
		if (chosenOption == CscModalDialog.OPTION_YES) {
			try {
				if (tree != null) {
					Object path[] = tree.getSelectionPath().getPath();
					HttpComm httpComm = _applet.getHttpComm();

					CscTreeNode node = (CscTreeNode) tree
					        .getLastSelectedPathComponent();

					if ((node.getLevel() == 2) || (node.getLevel() == 3)
					        || node.isCommonTable() // cee - should be able to
					        // delete/exclude common
					        // tables
					        || (node.getLevel() == 4)) {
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
								        && filterType
								                .equalsIgnoreCase("Promotion")) {
									httpComm.addFormParameter("TargetEnv",
									        targetSchema);
								}

								httpComm.addFormParameter("RowIndex", indices
								        .toString());

								httpComm.addFormParameter("ROWFLAG", "TREE");
								httpComm
								        .addFormParameter("OPERATION", "DELETE");
								httpComm.addFormParameter("changes", ef
								        .getViewMode());
								httpComm.addFormParameter("Environment",
								        sourceSchema);

								// T0103: Don't send zero length tableids or subsets
								String tableId = node.getTableId();
								if (tableId != null && tableId.length() > 0)
									httpComm.addFormParameter("Table", tableId);

								String subsetId = node.getTableSubset();
								if (subsetId != null && subsetId.length() > 0)
									httpComm.addFormParameter("Subset",
									        subsetId);
								httpComm.addFormParameter(Actions.ACTION,
								        Actions.ExcludeAction);

								StringBuffer resultMsg = new StringBuffer();
								int rc = httpComm.postForm(resultMsg, false);

								String resultMsgStr = resultMsg.toString();

								if (rc == 200) {

									CscTreeModel model = (CscTreeModel) tree
									        .getModel();
									model.removeNodeFromParent(node);
									ef.cleanupTable();
									// WMABASEIXI-2525 - reset changes only tab
									_applet.getToolsFrame().resetChangesOnly();
									CscModalDialog.showInfo(resultMsgStr, "Delete Node");
								} else {
									CscModalDialog.showError(httpComm.getMessage(), "Delete Node Error");
								}
							} else {
								CscModalDialog.showError("Package cannot be Deleted ", "Delete Node Error");
							}
						}
					} else {
						CscModalDialog.showError("Delete is only allowed at project, company and product levels\nfor plan-oriented tables.",
								"Changes Only");
						return;
					}
				}
			} catch (Exception ex) {
				CscModalDialog.showError(ex.getMessage(), "Delete Node");
				_log.error(ex.getMessage(), ex);
			}
		}
	}
}
