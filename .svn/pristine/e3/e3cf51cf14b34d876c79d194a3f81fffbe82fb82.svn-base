/*
 * THIS PROGRAM IS THE PROPERTY OF CSC FINANCIAL SERVICES GROUP. IT MAY NOT BE
 * COPIED IN WHOLE OR IN PART WITHOUT THE EXPRESS WRITTEN CONSENT OF CSC
 * FINANCIAL SERVICES GROUP.
 */

package com.csc.fsg.life.pw.client.tree.action;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.Icon;
import javax.swing.tree.TreePath;

import com.csc.fsg.life.pw.client.ClientConfig;
import com.csc.fsg.life.pw.client.ProductWizardApplet;
import com.csc.fsg.life.pw.client.mdi.EnvironmentFrame;
import com.csc.fsg.life.pw.client.table.CscTable;
import com.csc.fsg.life.pw.client.table.CscTableModel;
import com.csc.fsg.life.pw.client.table.Row;
import com.csc.fsg.life.pw.client.tree.CscTree;
import com.csc.fsg.life.pw.client.tree.CscTreeNode;
import com.csc.fsg.life.pw.client.tree.ICscTree;
import com.csc.fsg.life.pw.common.transferobjects.PlanCriteriaTO;
import com.csc.fsg.life.pw.common.util.Constants;

/* Modifications: ENH885 , PPLUSBASEIXX-2788*/

/**
 * Class ActionWhereUsed
 * 
 * @author CSC-FSG,E.Hartford
 * @version PW 2.0 , 09-24-2002
 */

public class ActionWhereUsed extends AbstractAction {

	ProductWizardApplet _applet;

	CscTree _tree;

	ICscTree _itree;

	/**
	 * Constructor ActionWhereUsed
	 * 
	 * @param text
	 * @param applet
	 * @param tree
	 */

	public ActionWhereUsed(String text, ProductWizardApplet applet, CscTree tree) {

		super(text);
		init(applet, tree);
	}

	/**
	 * Constructor ActionWhereUsed
	 * 
	 * @param text
	 * @param icon
	 * @param applet
	 * @param tree
	 */

	public ActionWhereUsed(String text, Icon icon, ProductWizardApplet applet,
	        CscTree tree) {

		super(text, icon);
		init(applet, tree);
	}

	private void init(ProductWizardApplet applet, CscTree tree) {

		_applet = applet;
		_tree = tree;
		_itree = (_tree == null) ? null : tree.getCscTreeInterface(); // WMA
		// TT
		// SPR#
		// 208-214
		setEnabled(false);
	}

	/**
	 * Method actionPerformed
	 * 
	 * @param e
	 */

	// ENH885 - handle both tree view and ET table view cases
	public void actionPerformed(ActionEvent e) {

		TreePath path = _tree.getSelectionPath();

		if (path != null) {
			CscTreeNode node = (CscTreeNode) path.getLastPathComponent();
			PlanCriteriaTO planCriteria = null;
			EnvironmentFrame ef = _applet.getCurrentFrame();
			if ( ef.isEntireTableView() ) {
				CscTable table = ef.getTable();
				CscTableModel model = (CscTableModel) table.getModel();
				
				int rows[] = table.getSelectedRows();
				if ((rows != null) && (rows.length == 1)) {
					Row row = model.getRow(rows[0]);
					int colnum = table.getColumn(Constants.TABLE_SUBSET);
					if ( colnum != -1 ) {
						String subset = row.getColumn(colnum).toString();
						
						String productPrefix = "";
						colnum = table.getColumn(Constants.PRODUCT_PREFIX);
						if ( colnum != -1 ) {
							productPrefix = row.getColumn(colnum).toString();
						}
						
						String companyCode = _applet.getCurrentCompanyCode();
						if(ClientConfig.getInstance().isCompDesigner()){
							productPrefix = "C";
							companyCode = row.getColumn(table.getColumn(Constants.COMPANY_CODE)).toString();
						}
							
						planCriteria = new PlanCriteriaTO();
						planCriteria.setCompanyCode(companyCode);
						planCriteria.setProductPrefix(productPrefix);
						planCriteria.setTablePtrId(table.getId());
						planCriteria.setTablePtrSubset(subset);
						if(ClientConfig.getInstance().isCompDesigner()){
							planCriteria.setPlanType("D");
							planCriteria.setPlanCode("CD");
						}
					}
				}				
			} else {
				planCriteria = new PlanCriteriaTO(node.getPlanRow());
				if(ClientConfig.getInstance().isCompDesigner()){
					planCriteria.setPlanType("D");
					planCriteria.setPlanCode("CD");
				}
			}
			if ( planCriteria != null )
				ef.whereUsed(planCriteria, node.getDisplay());
		}
	}
}
