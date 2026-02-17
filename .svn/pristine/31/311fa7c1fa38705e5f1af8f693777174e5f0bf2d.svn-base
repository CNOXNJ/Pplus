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
 * Class ActionDeleteRows
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

/* Modifications: ENH961 */

public class ActionDeleteRows extends AbstractAction {

	private ProductWizardApplet _applet;

	private static Log _log = PWClientLogManager.getLog();

	/**
	 * Constructor ActionDeleteRows
	 * 
	 * @param text
	 * @param applet
	 */

	public ActionDeleteRows(String text, ProductWizardApplet applet) {

		super(text);
		setEnabled(true);
		_applet = applet;
	}

	/**
	 * Constructor ActionDeleteRows
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 */

	public ActionDeleteRows(String text, Icon icon, ProductWizardApplet applet) {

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
		String sourceSchema = ef.getEnvironmentElement().getSchema();
		String filterType = ef.getFilterType();
		String targetSchema = ef.getPromotionTarget();
		CscTable table = ef.getTable();
		CscTree tree = ef.getTree();
		String project = null;
		String product = null;
		String company = null;

		try {
			HttpComm httpComm = _applet.getHttpComm();

			if ((targetSchema != null)
			        && filterType.equalsIgnoreCase("Promotion")) {
				httpComm.addFormParameter("TargetEnv", targetSchema);
			}

			httpComm.addFormParameter("Environment", sourceSchema);

			CscTreeNode node = (CscTreeNode) tree
			        .getLastSelectedPathComponent();

			if (node.isAnyTable()) {
				httpComm.addFormParameter("Table", node.getTableId());
			}

			if (node.isTableSubset()) {
				httpComm.addFormParameter("Subset", node.getTableSubset());
				httpComm.addFormParameter("Table", node.getTableId());
			}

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
			//}
			if (table != null) {
				int[] rows = table.getSelectedRows();

				if ((rows != null) && (rows.length > 0)) {
					for (int i = 0; i < rows.length; i++) {
						if (i == 0) {
							indices.append("" + rows[i]);
						} else {
							indices.append("\t" + rows[i]);
						}
					}

					httpComm.addFormParameter("RowIndex", indices.toString());
					httpComm.addFormParameter("ROWFLAG", "TABLE");
					httpComm.addFormParameter("OPERATION", "DELETE");
					httpComm.addFormParameter("Project", project);
					httpComm.addFormParameter("Company", company);
					httpComm.addFormParameter("Product", product);
					httpComm.addFormParameter(Actions.ACTION,
					        Actions.ExcludeAction);

					int rc = httpComm.postForm(new StringBuffer(), false);

					if (rc == 200) {
						CscTableModel model = (CscTableModel) table.getModel();
						int currentIndex = 0;

						for (int row : rows) {
							model.deleteRow(row - currentIndex);
							currentIndex++;
						}
						table.clearSelection();
						CscModalDialog.showInfo("Selected Rows Deleted Successfully.","Delete Rows");
					} else {
						CscModalDialog.handleErrorResponse(rc, httpComm, "Action Failed");
					}
				} else {
					CscModalDialog.showError("Please Select Rows to delete ", "Error");
				}
			}
		} catch (Exception ex) {
			_log.error(ex.getMessage(), ex);
		}
	}
}
