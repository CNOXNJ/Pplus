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
import com.csc.fsg.life.pw.client.table.CscTable;
import com.csc.fsg.life.pw.client.table.CscTableModel;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.util.Actions;
import com.csc.fsg.life.pw.client.util.CscModalDialog;
import com.csc.fsg.life.pw.client.util.HttpComm;

/**
 * Class ActionExcludeRows
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */
/* Modifications: ENH961 */

public class ActionExcludeRows extends AbstractAction {

	private ProductWizardApplet _applet;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionExcludeRows
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionExcludeRows(String text, ProductWizardApplet applet) {

		super(text);
		setEnabled(true);
		_applet = applet;
	}

	/**
	 * Constructor ActionExcludeRows
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionExcludeRows(String text, Icon icon, ProductWizardApplet applet) {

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

		// SPR 9
		int chosenOption = CscModalDialog.askYesNo("Do you want to exclude the selected row(s) from the package?",
				"Exclude Row(s)", CscModalDialog.QUESTION_MESSAGE);
		if (chosenOption == CscModalDialog.OPTION_YES) {
			StringBuffer indices = new StringBuffer();

			EnvironmentFrame ef = _applet.getCurrentFrame();
			String sourceSchema = ef.getEnvironmentElement().getSchema();
			String targetSchema = ef.getPromotionTarget();
			String filterType = ef.getFilterType();

			String project = null;
			String company = null;
			String product = null;

			CscTable table = ef.getTable();
			CscTree tree = ef.getTree();

			CscTreeNode node = (CscTreeNode) tree
			        .getLastSelectedPathComponent();

			try {
				String tableId = null;
				HttpComm httpComm = _applet.getHttpComm();

				if (node.isAnyTable()) {
					tableId = (node.getTableId()).trim();
					if (!(tableId.equals("000") || tableId.equals("00X"))) {
						httpComm.addFormParameter("Table", node.getTableId());
					} else {
						CscModalDialog.showError("Exclude is not allowed to T000X and T000XA table rows.",
								"Error");
						return;
					}
				}

				if (node.isTableSubset()) {
					tableId = (node.getTableId()).trim();
					if (!(tableId.equals("000") || tableId.equals("00X"))) {
						httpComm.addFormParameter("Subset", node
						        .getTableSubset());
						httpComm.addFormParameter("Table", node.getTableId());
					} else {
						CscModalDialog.showError("Exclude is not allowed to T000X and T000XA table rows.",
						"Error");
						return;
					}
				}

				if ((targetSchema != null)
				        && filterType.equalsIgnoreCase("Promotion")) {
					httpComm.addFormParameter("TargetEnv", targetSchema);
				}

				httpComm.addFormParameter("Environment", sourceSchema);
				httpComm.addFormParameter("FilterType", filterType);

			//	if (tree != null) {
					Object path[] = tree.getSelectionPath().getPath();

					for (int i = 2; i < path.length; i++) {
						switch (i) {

							case 2:
								project = "" + path[i];
								break;
							case 3:
								company = "" + path[i];
								break;
							case 4:
								product = "" + path[i];
								break;
							default:
								break;
						}
					}
			//	}

				/*
				 * CscTreeNode node =
				 * (CscTreeNode)tree.getLastSelectedPathComponent();
				 * if(node.isAnyTable())
				 * httpComm.addFormParameter("Table",node.getTableId());
				 * if(node.isTableSubset()) {
				 * httpComm.addFormParameter("Subset",node.getTableSubset());
				 * httpComm.addFormParameter("Table",node.getTableId()); }
				 */

				if (table != null) {
					int[] selectedRows = table.getSelectedRows();

					if ((selectedRows != null) && (selectedRows.length > 0)) {
						for (int i = 0; i < selectedRows.length; i++) {
							if (i == 0) {
								indices.append("" + selectedRows[i]);
							} else {
								indices.append("\t" + selectedRows[i]);
							}
						}

						httpComm.addFormParameter("RowIndex", indices
						        .toString());
						httpComm.addFormParameter("ROWFLAG", "TABLE");
						httpComm.addFormParameter("OPERATION", "EXCLUDE");

						httpComm.addFormParameter("Project", project);
						httpComm.addFormParameter("Company", company);
						httpComm.addFormParameter("Product", product);

						StringBuffer resultMsg = new StringBuffer();
						httpComm.addFormParameter(Actions.ACTION,
						        Actions.ExcludeAction);
						int rc = httpComm.postForm(resultMsg, false);

						if (rc == 200) {
							CscTableModel model = (CscTableModel) table
							        .getModel();
							int currentIndex = 0;
							for (int selectedRow : selectedRows) {
								model.deleteRow(selectedRow - currentIndex);
								currentIndex++;
							}
							table.clearSelection();
							CscModalDialog.showInfo(resultMsg.toString(), "Exclude Row(s)");
						} else {
							CscModalDialog.showError(httpComm.getMessage(), "Exclude Row(s) Error");
						}

					} else {
						CscModalDialog.showError("Please Select Rows to Exclude ", "Exclude Row(s) Error");
					}
				}
			} catch (Exception ex) {
				CscModalDialog.showError(ex.getMessage(), "Exclude Row(s) Error");
				_log.error(ex.getMessage(), ex);
			}
		}
	}
}
