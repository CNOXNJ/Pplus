
package com.csc.fsg.life.pw.client.tree.action;

import java.awt.event.ActionEvent;
import java.util.Enumeration;

import javax.swing.AbstractAction;
import javax.swing.Icon;
import javax.swing.tree.TreePath;

import org.apache.commons.logging.Log;

import com.csc.fsg.life.pw.client.ClientConfig;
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
import com.csc.fsg.life.pw.client.util.SelectOneDialog;
import com.csc.fsg.life.pw.common.rules.SpecialHandling;
import com.csc.fsg.life.pw.common.stream.ListStream;

/* Modifications: ENH961, WMABASEIXI-3778 */

public class ActionCreateSubset extends AbstractAction {

	ProductWizardApplet _applet;
	CscTree _tree;
	ICscTree _itree;
	CscTreeNode _node = null;

	private static Log _log = PWClientLogManager.getLog();
	
	public ActionCreateSubset(String text, ProductWizardApplet applet,
	        CscTree tree, CscTreeNode node) {
		super(text);
		init(applet, tree, node);
	}

	public ActionCreateSubset(String text, Icon icon,
	        ProductWizardApplet applet, CscTree tree, CscTreeNode node) {
		super(text, icon);
		init(applet, tree, node);
	}

	private void init(ProductWizardApplet applet, CscTree tree, CscTreeNode node) {

		_applet = applet;
		_tree = tree;
		_itree = tree.getCscTreeInterface();
		_node = node;
	}

	public void actionPerformed(ActionEvent e) {

		String tableName = selectTable();
		if (tableName==null) 
			return;

		String tableId = tableName.substring(tableName.length() - 4, tableName.length() - 1);
		
		StringBuffer results = new StringBuffer();
		
		String _newSubsetName = null;
		
		// WMABASEIXI-3778 - add loop logic to retry on duplicate error
		while (true) {
			
			if (_newSubsetName!=null)
				_newSubsetName = selectSubset("'"+_newSubsetName+"' already exists. Please enter a unique subset name: ");
			else
				_newSubsetName = selectSubset("Please enter the new subset name:");
			
			if (_newSubsetName==null) 
				break;
			
			results.setLength(0);
			boolean isUniqueSubset = isUniqueSubset(tableId, _newSubsetName, results);
			
			if (isUniqueSubset){
				
				CscTreeNode newNode = new CscTreeNode(_tree);
				newNode.setType(CscTreeNode.NODE_ORPHAN_TABLE_SUBSET);
				newNode.setCompanyCode(_node.getCompanyCode());
				newNode.setProductPrefix(_node.getProductPrefix().charAt(0));
				newNode.setTableId(tableId);
				newNode.setName(tableName);
				newNode.setTableVariance(" ");
				newNode.setNewlyAdded();
				newNode.setNodeId("99999");
				newNode.setTableSubset(_newSubsetName);	
				// WMABASEIXI-4699 - set authorities
				newNode.setInquiryAuthority(true);
				newNode.setUpdateAuthority(true);
				String s[] = results.toString().split("\t");
				if (s.length>1)
					newNode.setDisplay(s[1]);
				
				CscModalDialog.showInfo("The subset '"+ _newSubsetName+"' was created successfully.","Create New Subset Successful");
			  	 attachOrphanNode(newNode,tableName);
				_tree.getSelectionModel().setSelectionPath( new TreePath(newNode.getPath()));
				_tree.onMouseDblClk();
				break;
			}else{
				if (results.toString().equals("Error"))
					break;
			}
		}
	}

	private String selectSubset(String msg) {
        CscInputDialog dialog = null;
        if ( ClientConfig.getInstance().isCompDesigner() )
            dialog = new CscInputDialog(_applet, msg, "Create New Subset", true, 1, 3, 4, null, true);
        else		
        	dialog = new CscInputDialog(_applet, msg, "Create New Subset", true, 1, 16, 17, null, true);

        String _newSubsetName = dialog.show();
		return _newSubsetName;
	}

	private String selectTable() 
	{
	
		Object[] options = null;

		if (ClientConfig.getInstance().isCompDesigner())
			options = SpecialHandling.getCDSubsetTables().toArray();
		else{	
		// V1 SPR 44 - Ask server for table options
			try {
				HttpComm httpComm = _applet.getHttpComm();
				httpComm.addFormParameter("environment", _itree.getSchema());
				// WMABASEIXI-4699 - pass company
				httpComm.addFormParameter("company", _node.getCompanyCode());
				httpComm.addFormParameter("productPrefix", _node.getProductPrefix());
				httpComm.addFormParameter("subsetTables", "true");
				httpComm.addFormParameter(Actions.ACTION, Actions.ListTablesAction);
				StringBuffer results = new StringBuffer();
	
				int rc = httpComm.postForm(results, false);
	
				if (rc == 200 && results.length() != 0) {
					String response = results.toString();
					if (response.endsWith("\n"))
						response = response.substring(0, response.length() - 1);
					ListStream ls = new ListStream();
					ls.fromStream(response);
					options = ls.getList().toArray();
					if ( options == null || options.length == 0 ) {
						CscModalDialog.showInfo("You do not have permission to create any table subsets.", "Insufficient Permission");
						return null;
					}
				} else {
					CscModalDialog.showError(httpComm.getMessage(),"Create Subset");
					return null; 
				}
	
			} catch (Exception exception) {
				_log.error("Create Subset Error", exception);
				CscModalDialog.showError(exception.getMessage(),"Create Subset");
				return null; 
			}
		}
		SelectOneDialog dlg = new SelectOneDialog(_applet, "Select Subset",	"Select the subset you want to create:", options);
		dlg.setVisible(true);
		return dlg.getUserResponse();
	}
	
	private boolean isUniqueSubset(String tableId,String subset,StringBuffer results){

		HttpComm _httpComm = _applet.getHttpComm();
		_httpComm.addFormParameter("environment", _itree.getSchema());
		_httpComm.addFormParameter("company_code", _node.getCompanyCode());
		_httpComm.addFormParameter("product_prefix", _node.getProductPrefix());
		_httpComm.addFormParameter("table_id",tableId);
		_httpComm.addFormParameter("table_subset", subset);
		_httpComm.addFormParameter("project_name", _itree.getProject());
		_httpComm.addFormParameter("user_id", _applet.getUserId());
		_httpComm.addFormParameter(Actions.ACTION, Actions.SubsetExistsCheckAction);

		try {
			int rc = _httpComm.postForm(results, false);
			
			if (rc!=200){
				results.setLength(0);
				results.append("Error");
				CscModalDialog.handleErrorResponse(rc, _httpComm, "Create Subset Error");
			}else{
				if (results.toString().trim().startsWith("success")) 
					return true;
			}
		} catch (Exception exp) {
			_log.error(exp.getMessage(), exp);
		}
		return false;
	}
	
	private void attachOrphanNode(CscTreeNode oNode,String tableName){
		boolean attached = false;
		Enumeration enum1 = _node.children();
		while (enum1.hasMoreElements()){
			CscTreeNode cNode = (CscTreeNode)enum1.nextElement();
			if (cNode.isOrphanGroup() && cNode.getTableId().equals(oNode.getTableId())){
				((CscTreeModel) _tree.getModel()).insertNodeInto(oNode, cNode, 0);
				attached = true;
				break;
			}
		}
		
		if (!attached){
			CscTreeNode newNode = new CscTreeNode(_tree);
			newNode.setType(CscTreeNode.NODE_ORPHAN_GROUP);
			newNode.setCompanyCode(oNode.getCompanyCode());
			newNode.setProductPrefix(oNode.getProductPrefix().charAt(0));
			newNode.setDisplay(oNode.getDisplay());
			newNode.setTableId(oNode.getTableId());
			newNode.setName(tableName);
			// WMABASEIXI-4699 - set authorities
			newNode.setInquiryAuthority(true);
			newNode.setUpdateAuthority(true);
			((CscTreeModel) _tree.getModel()).insertNodeInto(newNode, _node, 0);
			((CscTreeModel) _tree.getModel()).insertNodeInto(oNode, newNode, 0);
		}
		
	}


}
